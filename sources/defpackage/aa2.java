package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aa2 implements RequestDelegate {
    public final byte a;
    public final ha2 b;

    public aa2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new co1(ha2Var, tL_error, tLObject));
                return;
            case 1:
                gl.d3(new ca2(ha2Var, (byte) 1));
                return;
            default:
                ha2Var.getClass();
                gl.d3(new ca2(ha2Var, (byte) 4));
                return;
        }
    }
}
