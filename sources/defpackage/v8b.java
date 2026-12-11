package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v8b implements RequestDelegate {
    public final byte a;
    public final cab b;

    public v8b(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                cabVar.j0(tLObject);
                return;
            default:
                cabVar.k0(tLObject);
                return;
        }
    }
}
