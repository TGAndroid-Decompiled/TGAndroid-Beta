package defpackage;

import android.content.Context;
public final class au8 implements Runnable {
    public final byte a;
    public final hu8 b;

    public au8(hu8 hu8Var, byte b) {
        this.a = b;
        this.b = hu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hu8 hu8Var = this.b;
        switch (b) {
            case 0:
                Context context = hu8Var.getContext();
                v11.u(context, "https://" + oj7.s1(hu8Var.P1).P2 + "/nft/" + hu8Var.u2.slug);
                return;
            case 1:
                try {
                    hu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                hu8Var.f2.c(hu8Var.B2);
                return;
            default:
                hu8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
