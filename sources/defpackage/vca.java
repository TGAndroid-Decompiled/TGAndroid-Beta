package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vca implements RequestDelegate {
    public final Runnable a;
    public final wca b;

    public vca(wca wcaVar, Runnable runnable) {
        this.b = wcaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new is9(this, tLObject, this.a, (byte) 15));
    }
}
