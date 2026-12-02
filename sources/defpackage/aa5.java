package defpackage;

import org.telegram.tgnet.TLRPC;
public final class aa5 implements jic {
    public final byte a;
    public final ed5 b;

    public aa5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                } else {
                    ed5Var.getClass();
                }
                ol.d3(new r95(ed5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    zg7.s1(ed5Var.j1.a).X3(updates, false);
                    return;
                }
                return;
        }
    }
}
