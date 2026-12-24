package defpackage;

import android.content.Context;
public final class f29 implements Runnable {
    public final byte a;
    public final n29 b;

    public f29(n29 n29Var, byte b) {
        this.a = b;
        this.b = n29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n29 n29Var = this.b;
        switch (b) {
            case 0:
                Context context = n29Var.getContext();
                m31.u(context, "https://" + pq7.v1(n29Var.S1).S2 + "/nft/" + n29Var.x2.slug);
                return;
            case 1:
                try {
                    n29Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                n29Var.i2.c(n29Var.E2);
                return;
            default:
                n29Var.I2[0].setVisibility(8);
                return;
        }
    }
}
