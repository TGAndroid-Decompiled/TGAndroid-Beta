package defpackage;

import android.content.Context;
public final class g19 implements Runnable {
    public final byte a;
    public final n19 b;

    public g19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                Context context = n19Var.getContext();
                k31.u(context, "https://" + cq7.w1(n19Var.S1).S2 + "/nft/" + n19Var.x2.slug);
                return;
            case 1:
                try {
                    n19Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                n19Var.i2.c(n19Var.E2);
                return;
            default:
                n19Var.I2[0].setVisibility(8);
                return;
        }
    }
}
