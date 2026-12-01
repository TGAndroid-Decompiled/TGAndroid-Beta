package defpackage;

import android.content.Context;
public final class up8 implements Runnable {
    public final byte a;
    public final bq8 b;

    public up8(bq8 bq8Var, byte b) {
        this.a = b;
        this.b = bq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bq8 bq8Var = this.b;
        switch (b) {
            case 0:
                Context context = bq8Var.getContext();
                y01.u(context, "https://" + fg7.s1(bq8Var.P1).N2 + "/nft/" + bq8Var.u2.slug);
                return;
            case 1:
                try {
                    bq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bq8Var.f2.c(bq8Var.B2);
                return;
            default:
                bq8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
