package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d14 extends yp {
    public final t34 c;

    public d14(t34 t34Var) {
        this.c = t34Var;
    }

    @Override
    public final int i(int i) {
        t34 t34Var = this.c;
        o34 o34Var = t34Var.A0;
        aa9 adapter = t34Var.E0.getAdapter();
        l34 l34Var = t34Var.z0;
        if (adapter == l34Var) {
            if (i == 0) {
                return l34Var.d;
            }
            if (i == l34Var.s || (l34Var.h.get(i) != null && !(l34Var.h.get(i) instanceof TLRPC.Document))) {
                return l34Var.d;
            }
            return 1;
        } else if (i != o34Var.y && (o34Var.r.get(i) == null || (o34Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return l34Var.d;
        }
    }
}
