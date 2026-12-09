package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hy5 implements RequestDelegate {
    public final byte a;
    public final jy5 b;

    public hy5(jy5 jy5Var, byte b) {
        this.a = b;
        this.b = jy5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jy5 jy5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ii4(jy5Var, tL_error, tLObject, (byte) 29));
                return;
            default:
                bm.f3(new ui5(jy5Var, tL_error, (byte) 16));
                return;
        }
    }
}
