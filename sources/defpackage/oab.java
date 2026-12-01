package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oab implements RequestDelegate {
    public final long a;
    public final shc b;
    public final dbb c;

    public oab(dbb dbbVar, long j, shc shcVar) {
        this.c = dbbVar;
        this.a = j;
        this.b = shcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new p59(this, tLObject, this.a, this.b, (byte) 12));
    }
}
