package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rc5 implements qmc {
    public final byte a;
    public final uf5 b;

    public rc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    lj7.s1(uf5Var.j1.a).Z3(updates, false);
                } else {
                    uf5Var.getClass();
                }
                bm.f3(new kc5(uf5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    lj7.s1(uf5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
