package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j3b implements RequestDelegate {
    public final byte a;
    public final q4b b;

    public j3b(q4b q4bVar, byte b) {
        this.a = b;
        this.b = q4bVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        q4b q4bVar = this.b;
        switch (b) {
            case 0:
                q4bVar.i0(tLObject);
                return;
            default:
                q4bVar.j0(tLObject);
                return;
        }
    }
}
