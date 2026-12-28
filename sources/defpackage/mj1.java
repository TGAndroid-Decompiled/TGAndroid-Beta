package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mj1 implements RequestDelegate {
    public final byte a;
    public final uj1 b;

    public mj1(uj1 uj1Var, byte b) {
        this.a = b;
        this.b = uj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uj1 uj1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new z11(uj1Var, tLObject, (byte) 29));
                return;
            case 1:
                if (emb.d(hqb.boolTrue, tLObject)) {
                    nm.h3(new lj1(uj1Var, (byte) 5));
                    return;
                }
                return;
            case 2:
                nm.h3(new z11(uj1Var, tL_error, (byte) 28));
                return;
            default:
                nm.h3(new fx0(uj1Var, tL_error, tLObject, (byte) 19));
                return;
        }
    }
}
