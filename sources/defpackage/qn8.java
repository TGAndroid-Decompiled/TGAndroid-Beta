package defpackage;

import android.content.Context;
public final class qn8 implements Runnable {
    public final byte a;
    public final wn8 b;

    public qn8(wn8 wn8Var, byte b) {
        this.a = b;
        this.b = wn8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wn8 wn8Var = this.b;
        switch (b) {
            case 0:
                Context context = wn8Var.getContext();
                m11.u(context, "https://" + ye7.t1(wn8Var.T1).N2 + "/nft/" + wn8Var.y2.slug);
                return;
            case 1:
                try {
                    wn8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                wn8Var.j2.c(wn8Var.F2);
                return;
            default:
                wn8Var.J2[0].setVisibility(8);
                return;
        }
    }
}
