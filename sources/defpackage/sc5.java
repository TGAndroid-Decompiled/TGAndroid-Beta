package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sc5 implements smc {
    public final byte a;
    public final vf5 b;

    public sc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    mj7.s1(vf5Var.j1.a).Z3(updates, false);
                } else {
                    vf5Var.getClass();
                }
                bm.f3(new lc5(vf5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    mj7.s1(vf5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
