package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cl1 implements RequestDelegate {
    public final byte a;
    public final ll1 b;

    public cl1(ll1 ll1Var, byte b) {
        this.a = b;
        this.b = ll1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ll1 ll1Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new h31(ll1Var, tLObject, (byte) 29));
                return;
            case 1:
                cn.g3(new h31(ll1Var, tL_error, (byte) 28));
                return;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    cn.g3(new bl1(ll1Var, (byte) 5));
                    return;
                }
                return;
            default:
                cn.g3(new ky0(ll1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
