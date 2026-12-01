package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b48 implements RequestDelegate {
    public final byte a;
    public final h58 b;

    public b48(h58 h58Var, byte b) {
        this.a = b;
        this.b = h58Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        h58 h58Var = this.b;
        switch (b) {
            case 0:
                h58Var.getClass();
                gl.d3(new yg7(h58Var, tL_error, tLObject, (byte) 21));
                return;
            case 1:
                h58Var.getClass();
                gl.d3(new bp7(h58Var, tL_error, (byte) 26));
                return;
            case 2:
                h58Var.getClass();
                gl.d3(new x38(h58Var, (byte) 5));
                return;
            default:
                gl.d3(new bp7(h58Var, tLObject, (byte) 25));
                return;
        }
    }
}
