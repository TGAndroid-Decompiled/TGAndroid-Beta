package defpackage;

import android.content.Context;
public final class tp8 implements Runnable {
    public final byte a;
    public final aq8 b;

    public tp8(aq8 aq8Var, byte b) {
        this.a = b;
        this.b = aq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aq8 aq8Var = this.b;
        switch (b) {
            case 0:
                Context context = aq8Var.getContext();
                y01.u(context, "https://" + fg7.s1(aq8Var.P1).N2 + "/nft/" + aq8Var.u2.slug);
                return;
            case 1:
                try {
                    aq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                aq8Var.f2.c(aq8Var.B2);
                return;
            default:
                aq8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
