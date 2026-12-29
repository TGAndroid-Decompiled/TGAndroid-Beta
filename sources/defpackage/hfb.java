package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hfb implements RequestDelegate {
    public final long a;
    public final ubf b;
    public final xfb c;

    public hfb(xfb xfbVar, long j, ubf ubfVar) {
        this.c = xfbVar;
        this.a = j;
        this.b = ubfVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new hb9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
