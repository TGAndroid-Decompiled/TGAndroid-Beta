package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h97 extends kq {
    public final l97 c;

    public h97(l97 l97Var) {
        this.c = l97Var;
    }

    @Override
    public final int i(int i) {
        l97 l97Var = this.c;
        d97 d97Var = l97Var.f;
        if (i != 0) {
            int i2 = i - 1;
            Object J = d97Var.J(i2);
            if (J instanceof e4c) {
                return 100;
            }
            if (J instanceof TLRPC.Document) {
                return 20;
            }
            if (d97Var.I() != null || d97Var.Y != null) {
                i = i2;
            }
            g97 g97Var = l97Var.d;
            g97Var.z1();
            return g97Var.R.get(i);
        }
        return 100;
    }
}
