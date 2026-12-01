package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k5b implements RequestDelegate {
    public final byte a;
    public final s6b b;

    public k5b(s6b s6bVar, byte b) {
        this.a = b;
        this.b = s6bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s6b s6bVar = this.b;
        switch (b) {
            case 0:
                s6bVar.h0(tLObject);
                return;
            default:
                s6bVar.i0(tLObject);
                return;
        }
    }
}
