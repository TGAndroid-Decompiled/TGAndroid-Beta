package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ng4 implements RequestDelegate {
    public final byte a;
    public final lh4 b;

    public ng4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new h14(lh4Var, tLObject, (byte) 27));
                return;
            default:
                lh4Var.getClass();
                gl.d3(new kw2(lh4Var, tL_error, tLObject, (byte) 29));
                return;
        }
    }
}
