package defpackage;

import android.content.Context;
public final class iq8 implements Runnable {
    public final byte a;
    public final pq8 b;

    public iq8(pq8 pq8Var, byte b) {
        this.a = b;
        this.b = pq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq8 pq8Var = this.b;
        switch (b) {
            case 0:
                Context context = pq8Var.getContext();
                k11.u(context, "https://" + yg7.s1(pq8Var.P1).N2 + "/nft/" + pq8Var.u2.slug);
                return;
            case 1:
                try {
                    pq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pq8Var.f2.c(pq8Var.B2);
                return;
            default:
                pq8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
