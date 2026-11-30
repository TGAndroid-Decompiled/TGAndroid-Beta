package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j4b implements RequestDelegate {
    public final byte a;
    public final q5b b;

    public j4b(q5b q5bVar, byte b) {
        this.a = b;
        this.b = q5bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.h0(tLObject);
                return;
            default:
                q5bVar.i0(tLObject);
                return;
        }
    }
}
