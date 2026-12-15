package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gz5 implements RequestDelegate {
    public final byte a;
    public final iz5 b;

    public gz5(iz5 iz5Var, byte b) {
        this.a = b;
        this.b = iz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        iz5 iz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new pj4(iz5Var, tL_error, tLObject, (byte) 28));
                return;
            default:
                bm.f3(new uj5(iz5Var, tL_error, (byte) 15));
                return;
        }
    }
}
