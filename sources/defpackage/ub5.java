package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ub5 implements zkc {
    public final byte a;
    public final xe5 b;

    public ub5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                } else {
                    xe5Var.getClass();
                }
                bm.f3(new lb5(xe5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    xi7.s1(xe5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
