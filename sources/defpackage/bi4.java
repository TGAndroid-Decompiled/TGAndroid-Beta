package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bi4 implements RequestDelegate {
    public final byte a;
    public final zi4 b;

    public bi4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new di4(zi4Var, tLObject, (byte) 0));
                return;
            default:
                zi4Var.getClass();
                bm.f3(new nx2(zi4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
