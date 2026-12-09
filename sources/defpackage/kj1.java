package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kj1 implements RequestDelegate {
    public final byte a;
    public final rj1 b;

    public kj1(rj1 rj1Var, byte b) {
        this.a = b;
        this.b = rj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rj1 rj1Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new i41(rj1Var, tLObject, (byte) 27));
                return;
            case 1:
                bm.f3(new i41(rj1Var, tL_error, (byte) 26));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    bm.f3(new ij1(rj1Var, (byte) 3));
                    return;
                }
                return;
            default:
                bm.f3(new cw0(rj1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
