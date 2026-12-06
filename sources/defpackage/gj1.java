package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gj1 implements RequestDelegate {
    public final byte a;
    public final nj1 b;

    public gj1(nj1 nj1Var, byte b) {
        this.a = b;
        this.b = nj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nj1 nj1Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new d41(nj1Var, tLObject, (byte) 26));
                return;
            case 1:
                ul.e3(new d41(nj1Var, tL_error, (byte) 25));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ul.e3(new ej1(nj1Var, (byte) 3));
                    return;
                }
                return;
            default:
                ul.e3(new xv0(nj1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
