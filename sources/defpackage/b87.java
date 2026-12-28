package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b87 extends kq {
    public final f87 c;

    public b87(f87 f87Var) {
        this.c = f87Var;
    }

    @Override
    public final int i(int i) {
        f87 f87Var = this.c;
        x77 x77Var = f87Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = x77Var.J(i2);
            if (J instanceof n1c) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (x77Var.I() != null || x77Var.Y != null) {
                i = i2;
            }
            a87 a87Var = f87Var.d;
            a87Var.z1();
            return a87Var.R.get(i);
        }
        return 100;
    }
}
