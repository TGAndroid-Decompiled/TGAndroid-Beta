package defpackage;

import android.content.Context;
public final class ut8 implements Runnable {
    public final byte a;
    public final bu8 b;

    public ut8(bu8 bu8Var, byte b) {
        this.a = b;
        this.b = bu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bu8 bu8Var = this.b;
        switch (b) {
            case 0:
                Context context = bu8Var.getContext();
                v11.u(context, "https://" + ij7.s1(bu8Var.P1).P2 + "/nft/" + bu8Var.u2.slug);
                return;
            case 1:
                try {
                    bu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bu8Var.f2.c(bu8Var.B2);
                return;
            default:
                bu8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
