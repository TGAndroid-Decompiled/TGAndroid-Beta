package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aj1 implements RequestDelegate {
    public final byte a;
    public final hj1 b;

    public aj1(hj1 hj1Var, byte b) {
        this.a = b;
        this.b = hj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hj1 hj1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y31(hj1Var, tLObject, (byte) 26));
                return;
            case 1:
                pl.e3(new y31(hj1Var, tL_error, (byte) 25));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(new yi1(hj1Var, (byte) 3));
                    return;
                }
                return;
            default:
                pl.e3(new sv0(hj1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
