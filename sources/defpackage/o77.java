package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o77 extends xp {
    public final u77 c;

    public o77(u77 u77Var) {
        this.c = u77Var;
    }

    @Override
    public final int i(int i) {
        u77 u77Var = this.c;
        k77 k77Var = u77Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = k77Var.J(i2);
            if (J instanceof TLRPC.TL_inlineBotSwitchPM) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (k77Var.I() != null || k77Var.V != null) {
                i = i2;
            }
            n77 n77Var = u77Var.d;
            n77Var.z1();
            return n77Var.R.get(i);
        }
        return 100;
    }
}
