package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k04 extends yo {
    public final a34 c;

    public k04(a34 a34Var) {
        this.c = a34Var;
    }

    @Override
    public final int i(int i) {
        a34 a34Var = this.c;
        v24 v24Var = a34Var.A0;
        xa9 adapter = a34Var.E0.getAdapter();
        s24 s24Var = a34Var.z0;
        if (adapter == s24Var) {
            if (i == 0) {
                return s24Var.d;
            }
            if (i == s24Var.s || (s24Var.h.get(i) != null && !(s24Var.h.get(i) instanceof TLRPC.Document))) {
                return s24Var.d;
            }
            return 1;
        } else if (i != v24Var.y && (v24Var.r.get(i) == null || (v24Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return s24Var.d;
        }
    }
}
