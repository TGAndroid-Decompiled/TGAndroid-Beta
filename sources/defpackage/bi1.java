package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bi1 implements RequestDelegate {
    public final byte a;
    public final ii1 b;

    public bi1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new a31(ii1Var, tLObject, (byte) 26));
                return;
            case 1:
                gl.d3(new a31(ii1Var, tL_error, (byte) 25));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    gl.d3(new zh1(ii1Var, (byte) 3));
                    return;
                }
                return;
            default:
                gl.d3(new tu0(ii1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
