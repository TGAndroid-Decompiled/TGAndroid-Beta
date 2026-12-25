package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qi5 implements vwc {
    public final byte a;
    public final ul5 b;

    public qi5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ul5 ul5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                } else {
                    ul5Var.getClass();
                }
                cn.g3(new ji5(ul5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    cq7.w1(ul5Var.m1.a).e4(updates, false);
                    return;
                }
                return;
        }
    }
}
