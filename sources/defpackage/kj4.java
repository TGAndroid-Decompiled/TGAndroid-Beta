package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kj4 implements RequestDelegate {
    public final byte a;
    public final hk4 b;

    public kj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new mj4(hk4Var, tLObject, (byte) 2));
                return;
            default:
                hk4Var.getClass();
                nm.h3(new u03(hk4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
