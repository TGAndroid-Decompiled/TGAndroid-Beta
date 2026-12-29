package defpackage;

import android.content.Context;
public final class kv8 implements Runnable {
    public final byte a;
    public final pv8 b;

    public kv8(pv8 pv8Var, byte b) {
        this.a = b;
        this.b = pv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pv8 pv8Var = this.b;
        switch (b) {
            case 0:
                Context context = pv8Var.getContext();
                f21.u(context, "https://" + mk7.w1(pv8Var.S1).S2 + "/nft/" + pv8Var.x2.slug);
                return;
            case 1:
                try {
                    pv8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pv8Var.i2.c(pv8Var.E2);
                return;
            default:
                pv8Var.I2[0].setVisibility(8);
                return;
        }
    }
}
