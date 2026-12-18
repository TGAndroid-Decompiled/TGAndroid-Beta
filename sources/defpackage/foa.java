package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class foa implements RequestDelegate {
    public final Runnable a;
    public final goa b;

    public foa(goa goaVar, Runnable runnable) {
        this.b = goaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new es9(this, tLObject, this.a, (byte) 22));
    }
}
