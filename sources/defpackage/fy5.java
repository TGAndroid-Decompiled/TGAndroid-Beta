package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fy5 implements RequestDelegate {
    public final byte a;
    public final hy5 b;

    public fy5(hy5 hy5Var, byte b) {
        this.a = b;
        this.b = hy5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hy5 hy5Var = this.b;
        switch (b) {
            case 0:
                am.f3(new qi4(hy5Var, tL_error, tLObject, (byte) 28));
                return;
            default:
                am.f3(new ti5(hy5Var, tL_error, (byte) 16));
                return;
        }
    }
}
