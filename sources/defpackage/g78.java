package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g78 implements RequestDelegate {
    public final byte a;
    public final m88 b;

    public g78(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var2 = this.b;
                m88Var2.getClass();
                am.f3(new fi7(m88Var2, tL_error, tLObject, false, (byte) 24));
                return;
            case 1:
                m88Var.getClass();
                am.f3(new m38(m88Var, tL_error, (byte) 9));
                return;
            case 2:
                m88Var.getClass();
                am.f3(new c78(m88Var, (byte) 5));
                return;
            default:
                am.f3(new m38(m88Var, tLObject, (byte) 8));
                return;
        }
    }
}
