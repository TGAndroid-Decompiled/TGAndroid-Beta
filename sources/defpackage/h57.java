package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h57 extends mq {
    public final l57 c;

    public h57(l57 l57Var) {
        this.c = l57Var;
    }

    @Override
    public final int i(int i) {
        l57 l57Var = this.c;
        d57 d57Var = l57Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = d57Var.J(i2);
            if (J instanceof hzb) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (d57Var.I() != null || d57Var.Y != null) {
                i = i2;
            }
            g57 g57Var = l57Var.d;
            g57Var.z1();
            return g57Var.R.get(i);
        }
        return 100;
    }
}
