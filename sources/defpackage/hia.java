package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hia implements RequestDelegate {
    public final Runnable a;
    public final iia b;

    public hia(iia iiaVar, Runnable runnable) {
        this.b = iiaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new za9(this, tLObject, this.a, (byte) 25));
    }
}
