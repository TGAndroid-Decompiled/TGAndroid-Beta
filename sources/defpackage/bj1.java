package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bj1 implements RequestDelegate {
    public final byte a;
    public final ij1 b;

    public bj1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new y31(ij1Var, tLObject, (byte) 26));
                return;
            case 1:
                pl.e3(new y31(ij1Var, tL_error, (byte) 25));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pl.e3(new zi1(ij1Var, (byte) 3));
                    return;
                }
                return;
            default:
                pl.e3(new sv0(ij1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
