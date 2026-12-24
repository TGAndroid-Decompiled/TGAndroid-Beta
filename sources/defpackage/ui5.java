package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ui5 implements dyc {
    public final byte a;
    public final yl5 b;

    public ui5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    pq7.v1(yl5Var.m1.a).d4(updates, false);
                } else {
                    yl5Var.getClass();
                }
                cn.g3(new ni5(yl5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    pq7.v1(yl5Var.m1.a).d4(updates, false);
                    return;
                }
                return;
        }
    }
}
