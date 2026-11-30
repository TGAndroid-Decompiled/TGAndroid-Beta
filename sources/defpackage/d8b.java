package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d8b implements RequestDelegate {
    public final long a;
    public final gfc b;
    public final s8b c;

    public d8b(s8b s8bVar, long j, gfc gfcVar) {
        this.c = s8bVar;
        this.a = j;
        this.b = gfcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new h39(this, tLObject, this.a, this.b, (byte) 12));
    }
}
