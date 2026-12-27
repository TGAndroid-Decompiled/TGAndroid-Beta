package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class die implements r74 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public Object c;

    public die(MessageDigest messageDigest, int i) {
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
        b94 b94Var;
        p02 p02Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.p4) {
            if ((chatActivityEnterView.r4 || (p02Var = chatActivityEnterView.I0) == null || p02Var.length() <= 0) && (b94Var = chatActivityEnterView.Y0.C0) != null && b94Var.b() > 0 && !chatActivityEnterView.c4) {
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
        b6b b6bVar = chatActivityEnterView.e2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.t4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.w4 = true;
            this.a = chatActivityEnterView.r4;
            chatActivityEnterView.r4 = true;
            e38.e().k(e38.l1, 1);
            int height = ((((b6bVar.getHeight() - an.m) - an.n) - an.M(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.v4 = height;
            if (chatActivityEnterView.J2 == 2) {
                int M = an.M(175.0f);
                Point point = an.q;
                if (point.x > point.y) {
                    i = chatActivityEnterView.q3;
                } else {
                    i = chatActivityEnterView.p3;
                }
                chatActivityEnterView.v4 = Math.min(height, M + i);
            }
            if (chatActivityEnterView.d9 == null) {
                chatActivityEnterView.Y0.getLayoutParams().height = chatActivityEnterView.v4;
            }
            chatActivityEnterView.Y0.setLayerType(2, null);
            b6bVar.requestLayout();
            if (chatActivityEnterView.l6) {
                b6bVar.setForeground(new wd1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            t12 t12Var = chatActivityEnterView.R3;
            if (t12Var != null) {
                t12Var.H0();
            }
        }
    }

    public final long e(pg3 pg3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!pg3Var.d(bArr, 0, 1, z)) {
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
                dld.b("No valid varint length mask found");
                return 0L;
            }
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            pg3Var.d(bArr, 1, i5 - 1, false);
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

    public die(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public die() {
        this.c = new byte[8];
    }
}
