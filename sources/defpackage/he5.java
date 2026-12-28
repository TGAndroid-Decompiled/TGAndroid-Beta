package defpackage;

import org.telegram.tgnet.TLRPC;
public final class he5 implements w7f {
    public final byte a;
    public final mg5 b;

    public he5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        ezc ezcVar = (ezc) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (ezcVar != null) {
                    gj7.w1(mg5Var.m1.a).f4(ezcVar, false);
                } else {
                    mg5Var.getClass();
                }
                nm.h3(new ae5(mg5Var, (byte) 10));
                return;
            default:
                if (ezcVar != null) {
                    gj7.w1(mg5Var.m1.a).f4(ezcVar, false);
                    return;
                }
                return;
        }
    }
}
