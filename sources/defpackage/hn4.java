package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hn4 implements RequestDelegate {
    public final byte a;
    public final eo4 b;

    public hn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new jn4(eo4Var, tLObject, (byte) 2));
                return;
            default:
                eo4Var.getClass();
                cn.g3(new v33(eo4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
