package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f48 implements RequestDelegate {
    public final byte a;
    public final l58 b;

    public f48(l58 l58Var, byte b) {
        this.a = b;
        this.b = l58Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        l58 l58Var = this.b;
        switch (b) {
            case 0:
                l58Var.getClass();
                gl.d3(new ah7(l58Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                l58Var.getClass();
                gl.d3(new cp7(l58Var, tL_error, (byte) 27));
                return;
            case 2:
                l58Var.getClass();
                gl.d3(new b48(l58Var, (byte) 5));
                return;
            default:
                gl.d3(new cp7(l58Var, tLObject, (byte) 26));
                return;
        }
    }
}
