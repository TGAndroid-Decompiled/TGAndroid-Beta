package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v64 extends xq {
    public final j94 c;

    public v64(j94 j94Var) {
        this.c = j94Var;
    }

    @Override
    public final int i(int i) {
        j94 j94Var = this.c;
        e94 e94Var = j94Var.D0;
        to9 adapter = j94Var.H0.getAdapter();
        b94 b94Var = j94Var.C0;
        if (adapter == b94Var) {
            if (i == 0) {
                return b94Var.d;
            }
            if (i == b94Var.s || (b94Var.h.get(i) != null && !(b94Var.h.get(i) instanceof TLRPC.Document))) {
                return b94Var.d;
            }
            return 1;
        } else if (i != e94Var.y && (e94Var.r.get(i) == null || (e94Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return b94Var.d;
        }
    }
}
