package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fca implements RequestDelegate {
    public final Runnable a;
    public final gca b;

    public fca(gca gcaVar, Runnable runnable) {
        this.b = gcaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new os9(this, tLObject, this.a, (byte) 14));
    }
}
