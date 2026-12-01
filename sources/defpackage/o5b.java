package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o5b implements RequestDelegate {
    public final byte a;
    public final w6b b;

    public o5b(w6b w6bVar, byte b) {
        this.a = b;
        this.b = w6bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w6b w6bVar = this.b;
        switch (b) {
            case 0:
                w6bVar.i0(tLObject);
                return;
            default:
                w6bVar.j0(tLObject);
                return;
        }
    }
}
