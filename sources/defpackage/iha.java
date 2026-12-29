package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iha implements RequestDelegate {
    public final qce a;
    public final jha b;

    public iha(jha jhaVar, qce qceVar) {
        this.b = jhaVar;
        this.a = qceVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pz8(this, tL_error, this.a, tLObject));
    }
}
