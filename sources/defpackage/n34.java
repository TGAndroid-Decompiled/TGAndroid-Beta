package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n34 extends kq {
    public final t54 c;

    public n34(t54 t54Var) {
        this.c = t54Var;
    }

    @Override
    public final int i(int i) {
        t54 t54Var = this.c;
        o54 o54Var = t54Var.D0;
        of9 adapter = t54Var.H0.getAdapter();
        l54 l54Var = t54Var.C0;
        if (adapter == l54Var) {
            if (i == 0) {
                return l54Var.d;
            }
            if (i == l54Var.s || (l54Var.h.get(i) != null && !(l54Var.h.get(i) instanceof TLRPC.Document))) {
                return l54Var.d;
            }
            return 1;
        } else if (i != o54Var.y && (o54Var.r.get(i) == null || (o54Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return l54Var.d;
        }
    }
}
