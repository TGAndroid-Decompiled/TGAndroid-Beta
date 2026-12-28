package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ndb implements RequestDelegate {
    public final long a;
    public final d8f b;
    public final deb c;

    public ndb(deb debVar, long j, d8f d8fVar) {
        this.c = debVar;
        this.a = j;
        this.b = d8fVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new o99(this, tLObject, this.a, this.b, (byte) 12));
    }
}
