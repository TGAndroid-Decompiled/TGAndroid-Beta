package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hq6 implements RequestDelegate {
    public final byte a;
    public final wq6 b;

    public hq6(wq6 wq6Var, byte b) {
        this.a = b;
        this.b = wq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wq6 wq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new oo6(wq6Var, tL_error, (byte) 1));
                return;
            default:
                bm.f3(new gq6(wq6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
