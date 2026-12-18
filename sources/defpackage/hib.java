package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hib implements RequestDelegate {
    public final byte a;
    public final njb b;

    public hib(njb njbVar, byte b) {
        this.a = b;
        this.b = njbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        njb njbVar = this.b;
        switch (b) {
            case 0:
                njbVar.p0(tLObject);
                return;
            default:
                njbVar.q0(tLObject);
                return;
        }
    }
}
