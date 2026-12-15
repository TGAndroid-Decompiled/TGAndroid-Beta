package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pc5 implements jmc {
    public final byte a;
    public final sf5 b;

    public pc5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ij7.s1(sf5Var.j1.a).Z3(updates, false);
                } else {
                    sf5Var.getClass();
                }
                bm.f3(new ic5(sf5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ij7.s1(sf5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
