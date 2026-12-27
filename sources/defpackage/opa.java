package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class opa implements RequestDelegate {
    public final Runnable a;
    public final ppa b;

    public opa(ppa ppaVar, Runnable runnable) {
        this.b = ppaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new zc9(this, tLObject, this.a, (byte) 27));
    }
}
