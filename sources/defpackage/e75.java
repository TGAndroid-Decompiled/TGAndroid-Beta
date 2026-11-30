package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e75 implements zec {
    public final byte a;
    public final ha5 b;

    public e75(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ha5 ha5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                } else {
                    ha5Var.getClass();
                }
                gl.d3(new w65(ha5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ce7.s1(ha5Var.n1.a).Y3(updates, false);
                    return;
                }
                return;
        }
    }
}
