package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g24 extends qp {
    public final w44 c;

    public g24(w44 w44Var) {
        this.c = w44Var;
    }

    @Override
    public final int i(int i) {
        w44 w44Var = this.c;
        r44 r44Var = w44Var.A0;
        ie9 adapter = w44Var.E0.getAdapter();
        o44 o44Var = w44Var.z0;
        if (adapter == o44Var) {
            if (i == 0) {
                return o44Var.d;
            }
            if (i == o44Var.s || (o44Var.h.get(i) != null && !(o44Var.h.get(i) instanceof TLRPC.Document))) {
                return o44Var.d;
            }
            return 1;
        } else if (i != r44Var.y && (r44Var.r.get(i) == null || (r44Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return o44Var.d;
        }
    }
}
