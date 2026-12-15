package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uc5 implements vmc {
    public final byte a;
    public final xf5 b;

    public uc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    oj7.s1(xf5Var.j1.a).Z3(updates, false);
                } else {
                    xf5Var.getClass();
                }
                bm.f3(new nc5(xf5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    oj7.s1(xf5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
