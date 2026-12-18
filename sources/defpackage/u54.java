package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u54 extends zp {
    public final i84 c;

    public u54(i84 i84Var) {
        this.c = i84Var;
    }

    @Override
    public final int i(int i) {
        i84 i84Var = this.c;
        d84 d84Var = i84Var.D0;
        gn9 adapter = i84Var.H0.getAdapter();
        a84 a84Var = i84Var.C0;
        if (adapter == a84Var) {
            if (i == 0) {
                return a84Var.d;
            }
            if (i == a84Var.s || (a84Var.h.get(i) != null && !(a84Var.h.get(i) instanceof TLRPC.Document))) {
                return a84Var.d;
            }
            return 1;
        } else if (i != d84Var.y && (d84Var.r.get(i) == null || (d84Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return a84Var.d;
        }
    }
}
