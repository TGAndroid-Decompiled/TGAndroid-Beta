package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nj1 implements RequestDelegate {
    public final byte a;
    public final vj1 b;

    public nj1(vj1 vj1Var, byte b) {
        this.a = b;
        this.b = vj1Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vj1 vj1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new a21(vj1Var, tLObject, (byte) 29));
                return;
            case 1:
                if (mob.d(psb.boolTrue, tLObject)) {
                    nm.h3(new mj1(vj1Var, (byte) 5));
                    return;
                }
                return;
            case 2:
                nm.h3(new a21(vj1Var, tL_error, (byte) 28));
                return;
            default:
                nm.h3(new kw0(vj1Var, tL_error, tLObject, (byte) 20));
                return;
        }
    }
}
