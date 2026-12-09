package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lp6 implements RequestDelegate {
    public final byte a;
    public final aq6 b;

    public lp6(aq6 aq6Var, byte b) {
        this.a = b;
        this.b = aq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6(aq6Var, tL_error, (byte) 1));
                return;
            default:
                bm.f3(new kp6(aq6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
