package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dz5 implements RequestDelegate {
    public final byte a;
    public final fz5 b;

    public dz5(fz5 fz5Var, byte b) {
        this.a = b;
        this.b = fz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fz5 fz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new oj4(fz5Var, tL_error, tLObject, (byte) 28));
                return;
            default:
                bm.f3(new rj5(fz5Var, tL_error, (byte) 15));
                return;
        }
    }
}
