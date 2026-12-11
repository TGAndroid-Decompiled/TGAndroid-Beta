package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kp6 implements RequestDelegate {
    public final byte a;
    public final zp6 b;

    public kp6(zp6 zp6Var, byte b) {
        this.a = b;
        this.b = zp6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zp6 zp6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new jn6(zp6Var, tL_error, (byte) 2));
                return;
            default:
                am.f3(new jp6(zp6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
