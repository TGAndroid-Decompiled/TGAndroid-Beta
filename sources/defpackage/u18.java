package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class u18 implements RequestDelegate {
    public final byte a;
    public final z28 b;

    public u18(z28 z28Var, byte b) {
        this.a = b;
        this.b = z28Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        z28 z28Var = this.b;
        switch (b) {
            case 0:
                z28Var.getClass();
                gl.d3(new oe7(z28Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                z28Var.getClass();
                gl.d3(new an7(z28Var, tL_error, (byte) 26));
                return;
            case 2:
                z28Var.getClass();
                gl.d3(new q18(z28Var, (byte) 5));
                return;
            default:
                gl.d3(new an7(z28Var, tLObject, (byte) 25));
                return;
        }
    }
}
