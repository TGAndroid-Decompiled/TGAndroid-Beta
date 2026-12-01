package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nab implements RequestDelegate {
    public final long a;
    public final z26 b;
    public final dbb c;

    public nab(dbb dbbVar, long j, z26 z26Var) {
        this.c = dbbVar;
        this.a = j;
        this.b = z26Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new p59(this, tLObject, this.a, this.b, (byte) 11));
    }
}
