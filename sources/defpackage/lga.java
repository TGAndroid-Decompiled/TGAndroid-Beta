package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lga implements RequestDelegate {
    public final Runnable a;
    public final mga b;

    public lga(mga mgaVar, Runnable runnable) {
        this.b = mgaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new hq9(this, tLObject, this.a, (byte) 19));
    }
}
