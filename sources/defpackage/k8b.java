package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k8b implements RequestDelegate {
    public final long a;
    public final rfc b;
    public final z8b c;

    public k8b(z8b z8bVar, long j, rfc rfcVar) {
        this.c = z8bVar;
        this.a = j;
        this.b = rfcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new o39(this, tLObject, this.a, this.b, (byte) 12));
    }
}
