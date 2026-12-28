package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mdb implements RequestDelegate {
    public final long a;
    public final r66 b;
    public final deb c;

    public mdb(deb debVar, long j, r66 r66Var) {
        this.c = debVar;
        this.a = j;
        this.b = r66Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new o99(this, tLObject, this.a, this.b, (byte) 11));
    }
}
