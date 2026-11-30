package defpackage;

import android.content.Context;
public final class hn8 implements Runnable {
    public final byte a;
    public final on8 b;

    public hn8(on8 on8Var, byte b) {
        this.a = b;
        this.b = on8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        on8 on8Var = this.b;
        switch (b) {
            case 0:
                Context context = on8Var.getContext();
                n01.u(context, "https://" + ce7.s1(on8Var.T1).N2 + "/nft/" + on8Var.y2.slug);
                return;
            case 1:
                try {
                    on8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                on8Var.j2.c(on8Var.F2);
                return;
            default:
                on8Var.J2[0].setVisibility(8);
                return;
        }
    }
}
