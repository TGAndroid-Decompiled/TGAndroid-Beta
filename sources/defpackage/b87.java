package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b87 extends yp {
    public final h87 c;

    public b87(h87 h87Var) {
        this.c = h87Var;
    }

    @Override
    public final int i(int i) {
        h87 h87Var = this.c;
        x77 x77Var = h87Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = x77Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (x77Var.I() != null || x77Var.V != null) {
                i = i2;
            }
            a87 a87Var = h87Var.d;
            a87Var.z1();
            return a87Var.R.get(i);
        }
        return 100;
    }
}
