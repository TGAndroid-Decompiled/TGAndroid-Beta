package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fga implements RequestDelegate {
    public final String a;
    public final hga b;

    public fga(hga hgaVar, String str) {
        this.b = hgaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ty9(this, this.a, (byte) 20));
    }
}
