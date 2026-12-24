package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fkb implements RequestDelegate {
    public final byte a;
    public final llb b;

    public fkb(llb llbVar, byte b) {
        this.a = b;
        this.b = llbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        llb llbVar = this.b;
        switch (b) {
            case 0:
                llbVar.p0(tLObject);
                return;
            default:
                llbVar.q0(tLObject);
                return;
        }
    }
}
