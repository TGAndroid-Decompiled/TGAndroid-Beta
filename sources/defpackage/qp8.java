package defpackage;

import android.content.Context;
public final class qp8 implements Runnable {
    public final byte a;
    public final xp8 b;

    public qp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                Context context = xp8Var.getContext();
                y01.u(context, "https://" + fg7.s1(xp8Var.P1).N2 + "/nft/" + xp8Var.u2.slug);
                return;
            case 1:
                try {
                    xp8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                xp8Var.f2.c(xp8Var.B2);
                return;
            default:
                xp8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
