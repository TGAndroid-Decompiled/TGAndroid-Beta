package defpackage;

import android.content.Context;
public final class mq8 implements Runnable {
    public final byte a;
    public final sq8 b;

    public mq8(sq8 sq8Var, byte b) {
        this.a = b;
        this.b = sq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sq8 sq8Var = this.b;
        switch (b) {
            case 0:
                Context context = sq8Var.getContext();
                j4h.u(context, "https://" + gg7.w1(sq8Var.S1).S2 + "/nft/" + sq8Var.x2.slug);
                return;
            case 1:
                try {
                    sq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                sq8Var.i2.c(sq8Var.E2);
                return;
            default:
                sq8Var.I2[0].setVisibility(8);
                return;
        }
    }
}
