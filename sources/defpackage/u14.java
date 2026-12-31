package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u14 extends mq {
    public final w34 c;

    public u14(w34 w34Var) {
        this.c = w34Var;
    }

    @Override
    public final int i(int i) {
        w34 w34Var = this.c;
        s34 s34Var = w34Var.D0;
        vb9 adapter = w34Var.H0.getAdapter();
        p34 p34Var = w34Var.C0;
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
