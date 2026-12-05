package defpackage;

import android.content.Context;
public final class sr8 implements Runnable {
    public final byte a;
    public final zr8 b;

    public sr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                Context context = zr8Var.getContext();
                l11.u(context, "https://" + kh7.s1(zr8Var.P1).P2 + "/nft/" + zr8Var.u2.slug);
                return;
            case 1:
                try {
                    zr8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                zr8Var.f2.c(zr8Var.B2);
                return;
            default:
                zr8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
