package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pab implements RequestDelegate {
    public final long a;
    public final vhc b;
    public final ebb c;

    public pab(ebb ebbVar, long j, vhc vhcVar) {
        this.c = ebbVar;
        this.a = j;
        this.b = vhcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new r59(this, tLObject, this.a, this.b, (byte) 12));
    }
}
