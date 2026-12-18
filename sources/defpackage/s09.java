package defpackage;

import android.content.Context;
public final class s09 implements Runnable {
    public final byte a;
    public final z09 b;

    public s09(z09 z09Var, byte b) {
        this.a = b;
        this.b = z09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z09 z09Var = this.b;
        switch (b) {
            case 0:
                Context context = z09Var.getContext();
                l21.u(context, "https://" + ep7.s1(z09Var.S1).S2 + "/nft/" + z09Var.x2.slug);
                return;
            case 1:
                try {
                    z09Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                z09Var.i2.c(z09Var.E2);
                return;
            default:
                z09Var.I2[0].setVisibility(8);
                return;
        }
    }
}
