package defpackage;

import android.animation.AnimatorSet;
import android.graphics.Point;
import android.view.Window;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class egc implements a24 {
    public static final long[] d = {128, 64, 32, 16, 8, 4, 2, 1};
    public boolean a;
    public int b;
    public final Object c;

    public egc(MessageDigest messageDigest, int i) {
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
        l34 l34Var;
        ty1 ty1Var;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        if (chatActivityEnterView.m4) {
            if ((chatActivityEnterView.o4 || (ty1Var = chatActivityEnterView.F0) == null || ty1Var.length() <= 0) && (l34Var = chatActivityEnterView.V0.z0) != null && l34Var.b() > 0 && !chatActivityEnterView.Z3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        int i;
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
        rpa rpaVar = chatActivityEnterView.b2;
        if (a()) {
            AnimatorSet animatorSet = chatActivityEnterView.q4;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            chatActivityEnterView.t4 = true;
            this.a = chatActivityEnterView.o4;
            chatActivityEnterView.o4 = true;
            op7.e().k(op7.j1, 1);
            int height = ((((rpaVar.getHeight() - hm.m) - hm.n) - hm.L(6.0f)) - a.getCurrentActionBarHeight()) - chatActivityEnterView.getHeight();
            chatActivityEnterView.s4 = height;
            if (chatActivityEnterView.G2 == 2) {
                int L = hm.L(175.0f);
                Point point = hm.q;
                if (point.x > point.y) {
                    i = chatActivityEnterView.n3;
                } else {
                    i = chatActivityEnterView.m3;
                }
                chatActivityEnterView.s4 = Math.min(height, L + i);
            }
            if (chatActivityEnterView.Q7 == null) {
                chatActivityEnterView.V0.getLayoutParams().height = chatActivityEnterView.s4;
            }
            chatActivityEnterView.V0.setLayerType(2, null);
            rpaVar.requestLayout();
            if (chatActivityEnterView.i6) {
                rpaVar.setForeground(new ac1(chatActivityEnterView));
            }
            this.b = (int) chatActivityEnterView.getTranslationY();
            xz1 xz1Var = chatActivityEnterView.O3;
            if (xz1Var != null) {
                xz1Var.Y0();
            }
        }
    }

    public final long d(kc3 kc3Var, boolean z, boolean z2, int i) {
        int i2;
        byte[] bArr = (byte[]) this.c;
        if (!this.a) {
            if (!kc3Var.c(bArr, 0, 1, z)) {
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
                okb.g("No valid varint length mask found");
                return 0L;
            }
        }
        int i5 = this.b;
        if (i5 > i) {
            this.a = false;
            return -2L;
        }
        if (i5 != 1) {
            kc3Var.c(bArr, 1, i5 - 1, false);
        }
        this.a = false;
        return b(this.b, z2, bArr);
    }

    public egc(FrameLayout frameLayout) {
        this.c = frameLayout;
    }

    public egc(Window window) {
        this.c = new lrb(new WeakReference(window), (byte) 27);
    }

    public egc(nv4 nv4Var, boolean z, int i) {
        this.c = nv4Var;
        this.a = z;
        this.b = i;
    }

    public egc() {
        this.c = new byte[8];
    }
}
