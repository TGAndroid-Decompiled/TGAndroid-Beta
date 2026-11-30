package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class v9a implements RequestDelegate {
    public final Runnable a;
    public final w9a b;

    public v9a(w9a w9aVar, Runnable runnable) {
        this.b = w9aVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new hp9(this, tLObject, this.a, (byte) 15));
    }
}
