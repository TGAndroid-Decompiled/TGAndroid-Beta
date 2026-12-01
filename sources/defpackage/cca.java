package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cca implements RequestDelegate {
    public final Runnable a;
    public final dca b;

    public cca(dca dcaVar, Runnable runnable) {
        this.b = dcaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new ls9(this, tLObject, this.a, (byte) 14));
    }
}
