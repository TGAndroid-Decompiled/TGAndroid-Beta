package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n5b implements RequestDelegate {
    public final byte a;
    public final v6b b;

    public n5b(v6b v6bVar, byte b) {
        this.a = b;
        this.b = v6bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        v6b v6bVar = this.b;
        switch (b) {
            case 0:
                v6bVar.h0(tLObject);
                return;
            default:
                v6bVar.i0(tLObject);
                return;
        }
    }
}
