package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ed5 implements vpc {
    public final byte a;
    public final jg5 b;

    public ed5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                } else {
                    jg5Var.getClass();
                }
                bm.g3(new wc5(jg5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    pk7.u1(jg5Var.j1.a).b4(updates, false);
                    return;
                }
                return;
        }
    }
}
