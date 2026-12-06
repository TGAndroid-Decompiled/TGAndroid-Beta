package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cx5 implements RequestDelegate {
    public final byte a;
    public final fx5 b;

    public cx5(fx5 fx5Var, byte b) {
        this.a = b;
        this.b = fx5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fx5 fx5Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new dx5(fx5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                ul.e3(new uh5(fx5Var, tL_error, (byte) 13));
                return;
        }
    }
}
