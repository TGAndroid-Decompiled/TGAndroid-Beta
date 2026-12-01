package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h14 extends xo {
    public final x34 c;

    public h14(x34 x34Var) {
        this.c = x34Var;
    }

    @Override
    public final int i(int i) {
        x34 x34Var = this.c;
        s34 s34Var = x34Var.A0;
        bc9 adapter = x34Var.E0.getAdapter();
        p34 p34Var = x34Var.z0;
        if (adapter == p34Var) {
            if (i == 0) {
                return p34Var.d;
            }
            if (i == p34Var.s || (p34Var.h.get(i) != null && !(p34Var.h.get(i) instanceof TLRPC.Document))) {
                return p34Var.d;
            }
            return 1;
        } else if (i != s34Var.y && (s34Var.r.get(i) == null || (s34Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return p34Var.d;
        }
    }
}
