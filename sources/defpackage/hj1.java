package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hj1 implements RequestDelegate {
    public final byte a;
    public final pj1 b;

    public hj1(pj1 pj1Var, byte b) {
        this.a = b;
        this.b = pj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pj1 pj1Var = this.b;
        switch (b) {
            case 0:
                am.f3(new i41(pj1Var, tLObject, (byte) 27));
                return;
            case 1:
                am.f3(new i41(pj1Var, tL_error, (byte) 26));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    am.f3(new gj1(pj1Var, (byte) 5));
                    return;
                }
                return;
            default:
                am.f3(new xw0(pj1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
