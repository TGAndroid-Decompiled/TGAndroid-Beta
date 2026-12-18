package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nh5 implements rvc {
    public final byte a;
    public final rk5 b;

    public nh5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ep7.s1(rk5Var.m1.a).Z3(updates, false);
                } else {
                    rk5Var.getClass();
                }
                cm.f3(new gh5(rk5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ep7.s1(rk5Var.m1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
