package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jn4 implements RequestDelegate {
    public final byte a;
    public final go4 b;

    public jn4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ln4(go4Var, tLObject, (byte) 2));
                return;
            default:
                go4Var.getClass();
                cn.g3(new x33(go4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
