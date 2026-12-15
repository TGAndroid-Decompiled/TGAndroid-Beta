package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a87 extends yp {
    public final g87 c;

    public a87(g87 g87Var) {
        this.c = g87Var;
    }

    @Override
    public final int i(int i) {
        g87 g87Var = this.c;
        w77 w77Var = g87Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = w77Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (w77Var.I() != null || w77Var.V != null) {
                i = i2;
            }
            z77 z77Var = g87Var.d;
            z77Var.z1();
            return z77Var.R.get(i);
        }
        return 100;
    }
}
