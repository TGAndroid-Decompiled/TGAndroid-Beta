package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b24 extends kp {
    public final r44 c;

    public b24(r44 r44Var) {
        this.c = r44Var;
    }

    @Override
    public final int i(int i) {
        r44 r44Var = this.c;
        m44 m44Var = r44Var.A0;
        sc9 adapter = r44Var.E0.getAdapter();
        j44 j44Var = r44Var.z0;
        if (adapter == j44Var) {
            if (i == 0) {
                return j44Var.d;
            }
            if (i == j44Var.s || (j44Var.h.get(i) != null && !(j44Var.h.get(i) instanceof TLRPC.Document))) {
                return j44Var.d;
            }
            return 1;
        } else if (i != m44Var.y && (m44Var.r.get(i) == null || (m44Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return j44Var.d;
        }
    }
}
