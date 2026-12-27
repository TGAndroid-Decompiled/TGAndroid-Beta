package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k56 implements RequestDelegate {
    public final byte a;
    public final m56 b;

    public k56(m56 m56Var, byte b) {
        this.a = b;
        this.b = m56Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        m56 m56Var = this.b;
        switch (b) {
            case 0:
                an.h3(new c56(m56Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                an.h3(new xe5(m56Var, tL_error, (byte) 24));
                return;
        }
    }
}
