package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l24 extends xp {
    public final a54 c;

    public l24(a54 a54Var) {
        this.c = a54Var;
    }

    @Override
    public final int i(int i) {
        a54 a54Var = this.c;
        v44 v44Var = a54Var.A0;
        mf9 adapter = a54Var.E0.getAdapter();
        s44 s44Var = a54Var.z0;
        if (adapter == s44Var) {
            if (i == 0) {
                return s44Var.d;
            }
            if (i == s44Var.s || (s44Var.h.get(i) != null && !(s44Var.h.get(i) instanceof TLRPC.Document))) {
                return s44Var.d;
            }
            return 1;
        } else if (i != v44Var.y && (v44Var.r.get(i) == null || (v44Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return s44Var.d;
        }
    }
}
