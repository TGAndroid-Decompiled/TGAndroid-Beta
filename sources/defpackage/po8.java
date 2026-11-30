package defpackage;

import android.content.Context;
public final class po8 implements Runnable {
    public final byte a;
    public final wo8 b;

    public po8(wo8 wo8Var, byte b) {
        this.a = b;
        this.b = wo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wo8 wo8Var = this.b;
        switch (b) {
            case 0:
                Context context = wo8Var.getContext();
                n01.u(context, "https://" + ef7.s1(wo8Var.T1).N2 + "/nft/" + wo8Var.y2.slug);
                return;
            case 1:
                try {
                    wo8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                wo8Var.j2.c(wo8Var.F2);
                return;
            default:
                wo8Var.J2[0].setVisibility(8);
                return;
        }
    }
}
