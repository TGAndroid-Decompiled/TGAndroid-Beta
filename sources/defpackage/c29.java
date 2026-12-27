package defpackage;

import android.content.Context;
public final class c29 implements Runnable {
    public final byte a;
    public final j29 b;

    public c29(j29 j29Var, byte b) {
        this.a = b;
        this.b = j29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j29 j29Var = this.b;
        switch (b) {
            case 0:
                Context context = j29Var.getContext();
                g31.u(context, "https://" + kq7.w1(j29Var.S1).S2 + "/nft/" + j29Var.x2.slug);
                return;
            case 1:
                try {
                    j29Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                j29Var.i2.c(j29Var.E2);
                return;
            default:
                j29Var.I2[0].setVisibility(8);
                return;
        }
    }
}
