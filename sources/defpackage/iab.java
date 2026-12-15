package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iab implements RequestDelegate {
    public final byte a;
    public final pbb b;

    public iab(pbb pbbVar, byte b) {
        this.a = b;
        this.b = pbbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pbb pbbVar = this.b;
        switch (b) {
            case 0:
                pbbVar.j0(tLObject);
                return;
            default:
                pbbVar.k0(tLObject);
                return;
        }
    }
}
