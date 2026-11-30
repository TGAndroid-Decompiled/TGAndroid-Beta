package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h04 extends yo {
    public final x24 c;

    public h04(x24 x24Var) {
        this.c = x24Var;
    }

    @Override
    public final int i(int i) {
        x24 x24Var = this.c;
        s24 s24Var = x24Var.A0;
        r99 adapter = x24Var.E0.getAdapter();
        p24 p24Var = x24Var.z0;
        if (adapter == p24Var) {
            if (i == 0) {
                return p24Var.d;
            }
            if (i == p24Var.s || (p24Var.h.get(i) != null && !(p24Var.h.get(i) instanceof TLRPC.Document))) {
                return p24Var.d;
            }
            return 1;
        } else if (i != s24Var.y && (s24Var.r.get(i) == null || (s24Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return p24Var.d;
        }
    }
}
