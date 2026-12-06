package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pa5 implements fkc {
    public final byte a;
    public final td5 b;

    public pa5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        td5 td5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    qh7.s1(td5Var.j1.a).Z3(updates, false);
                } else {
                    td5Var.getClass();
                }
                ul.e3(new ga5(td5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    qh7.s1(td5Var.j1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
