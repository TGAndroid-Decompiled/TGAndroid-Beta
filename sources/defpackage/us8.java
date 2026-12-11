package defpackage;

import android.content.Context;
public final class us8 implements Runnable {
    public final byte a;
    public final bt8 b;

    public us8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                Context context = bt8Var.getContext();
                v11.u(context, "https://" + li7.s1(bt8Var.P1).P2 + "/nft/" + bt8Var.u2.slug);
                return;
            case 1:
                try {
                    bt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bt8Var.f2.c(bt8Var.B2);
                return;
            default:
                bt8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
