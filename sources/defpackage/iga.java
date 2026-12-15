package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iga implements RequestDelegate {
    public final String a;
    public final kga b;

    public iga(kga kgaVar, String str) {
        this.b = kgaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new wy9(this, this.a, (byte) 20));
    }
}
