package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kj1 implements RequestDelegate {
    public final byte a;
    public final sj1 b;

    public kj1(sj1 sj1Var, byte b) {
        this.a = b;
        this.b = sj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sj1 sj1Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new i41(sj1Var, tLObject, (byte) 27));
                return;
            case 1:
                bm.f3(new i41(sj1Var, tL_error, (byte) 26));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new jj1(sj1Var, (byte) 5));
                    return;
                }
                return;
            default:
                bm.f3(new xw0(sj1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
