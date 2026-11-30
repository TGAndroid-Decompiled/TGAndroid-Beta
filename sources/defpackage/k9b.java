package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k9b implements RequestDelegate {
    public final long a;
    public final ngc b;
    public final z9b c;

    public k9b(z9b z9bVar, long j, ngc ngcVar) {
        this.c = z9bVar;
        this.a = j;
        this.b = ngcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new n49(this, tLObject, this.a, this.b, (byte) 12));
    }
}
