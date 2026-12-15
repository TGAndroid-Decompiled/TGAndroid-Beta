package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oab implements RequestDelegate {
    public final byte a;
    public final vbb b;

    public oab(vbb vbbVar, byte b) {
        this.a = b;
        this.b = vbbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vbb vbbVar = this.b;
        switch (b) {
            case 0:
                vbbVar.j0(tLObject);
                return;
            default:
                vbbVar.k0(tLObject);
                return;
        }
    }
}
