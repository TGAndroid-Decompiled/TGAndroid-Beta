package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uw6 implements RequestDelegate {
    public final byte a;
    public final jx6 b;

    public uw6(jx6 jx6Var, byte b) {
        this.a = b;
        this.b = jx6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jx6 jx6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dt6(jx6Var, tL_error, (byte) 10));
                return;
            default:
                an.h3(new tw6(jx6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
