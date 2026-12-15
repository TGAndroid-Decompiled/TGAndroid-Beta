package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qi4 implements RequestDelegate {
    public final byte a;
    public final nj4 b;

    public qi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new a34(nj4Var, tLObject, (byte) 28));
                return;
            default:
                nj4Var.getClass();
                bm.f3(new g33(nj4Var, tL_error, tLObject, (byte) 27));
                return;
        }
    }
}
