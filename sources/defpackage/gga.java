package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gga implements RequestDelegate {
    public final String a;
    public final iga b;

    public gga(iga igaVar, String str) {
        this.b = igaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new uy9(this, this.a, (byte) 20));
    }
}
