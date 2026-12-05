package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cea implements RequestDelegate {
    public final Runnable a;
    public final dea b;

    public cea(dea deaVar, Runnable runnable) {
        this.b = deaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new ts9(this, tLObject, this.a, (byte) 16));
    }
}
