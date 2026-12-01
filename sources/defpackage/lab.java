package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lab implements RequestDelegate {
    public final long a;
    public final phc b;
    public final abb c;

    public lab(abb abbVar, long j, phc phcVar) {
        this.c = abbVar;
        this.a = j;
        this.b = phcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new m59(this, tLObject, this.a, this.b, (byte) 12));
    }
}
