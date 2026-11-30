package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b38 implements RequestDelegate {
    public final byte a;
    public final g48 b;

    public b38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                g48Var.getClass();
                hl.d3(new qf7(g48Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                g48Var.getClass();
                hl.d3(new co7(g48Var, tL_error, (byte) 27));
                return;
            case 2:
                g48Var.getClass();
                hl.d3(new x28(g48Var, (byte) 5));
                return;
            default:
                hl.d3(new co7(g48Var, tLObject, (byte) 26));
                return;
        }
    }
}
