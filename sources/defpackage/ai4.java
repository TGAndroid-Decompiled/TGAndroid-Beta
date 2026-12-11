package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ai4 implements RequestDelegate {
    public final byte a;
    public final yi4 b;

    public ai4(yi4 yi4Var, byte b) {
        this.a = b;
        this.b = yi4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yi4 yi4Var = this.b;
        switch (b) {
            case 0:
                am.f3(new ci4(yi4Var, tLObject, (byte) 0));
                return;
            default:
                yi4Var.getClass();
                am.f3(new d13(yi4Var, tL_error, tLObject, (byte) 28));
                return;
        }
    }
}
