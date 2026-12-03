package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ba5 implements jic {
    public final byte a;
    public final fd5 b;

    public ba5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                } else {
                    fd5Var.getClass();
                }
                pl.e3(new s95(fd5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ah7.s1(fd5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
