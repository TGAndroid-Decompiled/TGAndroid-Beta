package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bz5 implements RequestDelegate {
    public final byte a;
    public final dz5 b;

    public bz5(dz5 dz5Var, byte b) {
        this.a = b;
        this.b = dz5Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dz5 dz5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mj4(dz5Var, tL_error, tLObject, (byte) 28));
                return;
            default:
                bm.f3(new pj5(dz5Var, tL_error, (byte) 15));
                return;
        }
    }
}
