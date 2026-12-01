package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tm6 implements RequestDelegate {
    public final byte a;
    public final in6 b;

    public tm6(in6 in6Var, byte b) {
        this.a = b;
        this.b = in6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        in6 in6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new c96(in6Var, tL_error, (byte) 26));
                return;
            default:
                gl.d3(new sm6(in6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
