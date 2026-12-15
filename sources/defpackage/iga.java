package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iga implements RequestDelegate {
    public final Runnable a;
    public final jga b;

    public iga(jga jgaVar, Runnable runnable) {
        this.b = jgaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new eq9(this, tLObject, this.a, (byte) 19));
    }
}
