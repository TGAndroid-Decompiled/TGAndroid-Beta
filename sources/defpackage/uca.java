package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uca implements RequestDelegate {
    public final Runnable a;
    public final vca b;

    public uca(vca vcaVar, Runnable runnable) {
        this.b = vcaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new hs9(this, tLObject, this.a, (byte) 15));
    }
}
