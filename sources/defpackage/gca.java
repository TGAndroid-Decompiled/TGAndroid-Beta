package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gca implements RequestDelegate {
    public final Runnable a;
    public final hca b;

    public gca(hca hcaVar, Runnable runnable) {
        this.b = hcaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new sr9(this, tLObject, this.a, (byte) 15));
    }
}
