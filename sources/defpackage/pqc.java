package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Point;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class pqc implements v34 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public Object c;

    public pqc(MessageDigest messageDigest, int i) {
        ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        this.c = messageDigest;
        this.b = i;
    }

    public static long b(int i, boolean z, byte[] bArr) {
        long j = bArr[0] & 255;
        if (z) {
            j &= ~d[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (bArr[i2] & 255);
        }
        return j;
    }

    public final boolean a() {
        f54 f54Var;
        ty1 ty1Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.m4) {
            if ((chatActivityEnterView.o4 || (ty1Var = chatActivityEnterView.F0) == null || ty1Var.length() <= 0) && (f54Var = chatActivityEnterView.V0.z0) != null && f54Var.b() > 0 && !chatActivityEnterView.Z3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean c(Bitmap bitmap) {
        Bitmap bitmap2;
        int i;
        if (this.a) {
            WeakReference weakReference = (WeakReference) this.c;
            if (weakReference != null) {
                bitmap2 = (Bitmap) weakReference.get();
            } else {
                bitmap2 = null;
            }
            if (bitmap2 == bitmap) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    i = bitmap.getGenerationId();
                } else {
                    i = 0;
                }
                if (i == this.b) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final void d() {
        int i;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        oya oyaVar = chatActivityEnterView.b2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.t4 = true;
            this.a = chatActivityEnterView.o4;
            chatActivityEnterView.o4 = true;
            xw7.e().k(xw7.l1, 1);
            int height = ((((oyaVar.getHeight() - bm.m) - bm.n) - bm.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.s4 = height;
            if (chatActivityEnterView.G2 == 2) {
                int M = bm.M(175.0f);
                Point point = bm.q;
                if (point.x > point.y) {
                    i = chatActivityEnterView.n3;
                } else {
                    i = chatActivityEnterView.m3;
                }
                chatActivityEnterView.s4 = Math.min(height, M + i);
            }
            if (chatActivityEnterView.G7 == null) {
                chatActivityEnterView.V0.getLayoutParams().height = chatActivityEnterView.s4;
            }
            chatActivityEnterView.V0.setLayerType(2, null);
            oyaVar.requestLayout();
            if (chatActivityEnterView.i6) {
                oyaVar.setForeground(new jc1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                xz1Var.M0();
            }
        }
    }

    public final long e(sd3 sd3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!sd3Var.c(bArr, 0, 1, z)) {
                return -1L;
            }
            int i3 = bArr[0] & 255;
            int i4 = 0;
            while (true) {
                if (i4 < 8) {
                    if ((d[i4] & i3) != 0) {
                        i2 = i4 + 1;
                        break;
                    }
                    i4++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            this.b = i2;
            if (i2 != -1) {
                this.a = true;
            } else {
                cub.b("No valid varint length mask found");
                return 0L;
            }
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            sd3Var.c(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public final void f(Bitmap bitmap) {
        WeakReference weakReference;
        int i;
        if (bitmap != null) {
            weakReference = new WeakReference(bitmap);
        } else {
            weakReference = null;
        }
        this.c = weakReference;
        if (bitmap != null && !bitmap.isRecycled()) {
            i = bitmap.getGenerationId();
        } else {
            i = 0;
        }
        this.b = i;
        this.a = true;
    }

    public pqc() {
        this.c = new byte[8];
    }
}
