package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cx0 implements RequestDelegate {
    public final byte a;
    public final dx0 b;

    public cx0(dx0 dx0Var, byte b) {
        this.a = b;
        this.b = dx0Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dx0 dx0Var = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = dx0Var.d;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(ix0Var.I).Y3((TLRPC.TL_updates) tLObject, false);
                }
                gl.d3(new hw0(ix0Var, (byte) 16));
                return;
            default:
                gl.d3(new fv0(dx0Var, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
