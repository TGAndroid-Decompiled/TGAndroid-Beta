package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c24 extends lp {
    public final s44 c;

    public c24(s44 s44Var) {
        this.c = s44Var;
    }

    @Override
    public final int i(int i) {
        s44 s44Var = this.c;
        n44 n44Var = s44Var.A0;
        yd9 adapter = s44Var.E0.getAdapter();
        k44 k44Var = s44Var.z0;
        if (adapter == k44Var) {
            if (i == 0) {
                return k44Var.d;
            }
            if (i == k44Var.s || (k44Var.h.get(i) != null && !(k44Var.h.get(i) instanceof TLRPC.Document))) {
                return k44Var.d;
            }
            return 1;
        } else if (i != n44Var.y && (n44Var.r.get(i) == null || (n44Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return k44Var.d;
        }
    }
}
