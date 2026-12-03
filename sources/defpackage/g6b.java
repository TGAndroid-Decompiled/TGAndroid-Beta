package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g6b implements RequestDelegate {
    public final byte a;
    public final o7b b;

    public g6b(o7b o7bVar, byte b) {
        this.a = b;
        this.b = o7bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o7b o7bVar = this.b;
        switch (b) {
            case 0:
                o7bVar.i0(tLObject);
                return;
            default:
                o7bVar.j0(tLObject);
                return;
        }
    }
}
