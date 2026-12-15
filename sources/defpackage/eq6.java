package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eq6 implements RequestDelegate {
    public final byte a;
    public final tq6 b;

    public eq6(tq6 tq6Var, byte b) {
        this.a = b;
        this.b = tq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tq6 tq6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new lo6(tq6Var, tL_error, (byte) 1));
                return;
            default:
                bm.f3(new dq6(tq6Var, tL_error, tLObject, (byte) 1));
                return;
        }
    }
}
