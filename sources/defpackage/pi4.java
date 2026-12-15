package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pi4 implements RequestDelegate {
    public final byte a;
    public final mj4 b;

    public pi4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new z24(mj4Var, tLObject, (byte) 28));
                return;
            default:
                mj4Var.getClass();
                bm.f3(new g33(mj4Var, tL_error, tLObject, (byte) 27));
                return;
        }
    }
}
