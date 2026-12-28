package defpackage;

import android.content.Context;
public final class st8 implements Runnable {
    public final byte a;
    public final xt8 b;

    public st8(xt8 xt8Var, byte b) {
        this.a = b;
        this.b = xt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xt8 xt8Var = this.b;
        switch (b) {
            case 0:
                Context context = xt8Var.getContext();
                e21.u(context, "https://" + gj7.w1(xt8Var.S1).S2 + "/nft/" + xt8Var.x2.slug);
                return;
            case 1:
                try {
                    xt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                xt8Var.i2.c(xt8Var.E2);
                return;
            default:
                xt8Var.I2[0].setVisibility(8);
                return;
        }
    }
}
