package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ax6 implements RequestDelegate {
    public final byte a;
    public final qx6 b;

    public ax6(qx6 qx6Var, byte b) {
        this.a = b;
        this.b = qx6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qx6 qx6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new kt6(qx6Var, tL_error, (byte) 10));
                return;
            default:
                cn.g3(new zw6(qx6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
