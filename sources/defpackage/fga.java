package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fga implements RequestDelegate {
    public final Runnable a;
    public final gga b;

    public fga(gga ggaVar, Runnable runnable) {
        this.b = ggaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new aq9(this, tLObject, this.a, (byte) 19));
    }
}
