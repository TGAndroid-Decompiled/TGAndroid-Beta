package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f95 implements ohc {
    public final byte a;
    public final jc5 b;

    public f95(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    fg7.s1(jc5Var.j1.a).Y3(updates, false);
                } else {
                    jc5Var.getClass();
                }
                gl.d3(new w85(jc5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    fg7.s1(jc5Var.j1.a).Y3(updates, false);
                    return;
                }
                return;
        }
    }
}
