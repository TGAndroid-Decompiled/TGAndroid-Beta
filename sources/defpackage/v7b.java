package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v7b implements RequestDelegate {
    public final byte a;
    public final c9b b;

    public v7b(c9b c9bVar, byte b) {
        this.a = b;
        this.b = c9bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c9b c9bVar = this.b;
        switch (b) {
            case 0:
                c9bVar.i0(tLObject);
                return;
            default:
                c9bVar.j0(tLObject);
                return;
        }
    }
}
