package defpackage;

import android.content.Context;
public final class rv8 implements Runnable {
    public final byte a;
    public final yv8 b;

    public rv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                Context context = yv8Var.getContext();
                s11.u(context, "https://" + pk7.u1(yv8Var.P1).P2 + "/nft/" + yv8Var.u2.slug);
                return;
            case 1:
                try {
                    yv8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                yv8Var.f2.c(yv8Var.B2);
                return;
            default:
                yv8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
