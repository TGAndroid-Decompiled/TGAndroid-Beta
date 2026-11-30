package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sk6 implements RequestDelegate {
    public final byte a;
    public final hl6 b;

    public sk6(hl6 hl6Var, byte b) {
        this.a = b;
        this.b = hl6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hl6 hl6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new c76(hl6Var, tL_error, (byte) 26));
                return;
            default:
                gl.d3(new rk6(hl6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
