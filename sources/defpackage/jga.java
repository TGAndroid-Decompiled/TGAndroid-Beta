package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jga implements RequestDelegate {
    public final Runnable a;
    public final kga b;

    public jga(kga kgaVar, Runnable runnable) {
        this.b = kgaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new fq9(this, tLObject, this.a, (byte) 19));
    }
}
