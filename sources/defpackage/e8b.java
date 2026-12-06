package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e8b implements RequestDelegate {
    public final byte a;
    public final l9b b;

    public e8b(l9b l9bVar, byte b) {
        this.a = b;
        this.b = l9bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                l9bVar.i0(tLObject);
                return;
            default:
                l9bVar.j0(tLObject);
                return;
        }
    }
}
