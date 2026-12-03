package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pw5 implements RequestDelegate {
    public final byte a;
    public final sw5 b;

    public pw5(sw5 sw5Var, byte b) {
        this.a = b;
        this.b = sw5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sw5 sw5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new qw5(sw5Var, tL_error, tLObject, (byte) 0));
                return;
            default:
                pl.e3(new pk5(sw5Var, tL_error, (byte) 11));
                return;
        }
    }
}
