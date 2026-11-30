package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i85 implements ggc {
    public final byte a;
    public final lb5 b;

    public i85(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lb5 lb5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ef7.s1(lb5Var.n1.a).Y3(updates, false);
                } else {
                    lb5Var.getClass();
                }
                hl.d3(new z75(lb5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ef7.s1(lb5Var.n1.a).Y3(updates, false);
                    return;
                }
                return;
        }
    }
}
