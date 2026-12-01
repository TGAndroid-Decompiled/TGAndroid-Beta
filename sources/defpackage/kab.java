package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kab implements RequestDelegate {
    public final long a;
    public final y26 b;
    public final abb c;

    public kab(abb abbVar, long j, y26 y26Var) {
        this.c = abbVar;
        this.a = j;
        this.b = y26Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new m59(this, tLObject, this.a, this.b, (byte) 11));
    }
}
