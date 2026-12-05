package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ja5 implements yjc {
    public final byte a;
    public final nd5 b;

    public ja5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    kh7.s1(nd5Var.j1.a).Z3(updates, false);
                } else {
                    nd5Var.getClass();
                }
                pl.e3(new aa5(nd5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    kh7.s1(nd5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
