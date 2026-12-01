package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uv5 implements RequestDelegate {
    public final byte a;
    public final xv5 b;

    public uv5(xv5 xv5Var, byte b) {
        this.a = b;
        this.b = xv5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xv5 xv5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new vv5(xv5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                gl.d3(new uj5(xv5Var, tL_error, (byte) 11));
                return;
        }
    }
}
