package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b74 extends zq {
    public final p94 c;

    public b74(p94 p94Var) {
        this.c = p94Var;
    }

    @Override
    public final int i(int i) {
        p94 p94Var = this.c;
        k94 k94Var = p94Var.D0;
        zo9 adapter = p94Var.H0.getAdapter();
        h94 h94Var = p94Var.C0;
        if (adapter == h94Var) {
            if (i == 0) {
                return h94Var.d;
            }
            if (i == h94Var.s || (h94Var.h.get(i) != null && !(h94Var.h.get(i) instanceof TLRPC.Document))) {
                return h94Var.d;
            }
            return 1;
        } else if (i != k94Var.y && (k94Var.r.get(i) == null || (k94Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return h94Var.d;
        }
    }
}
