package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gfb implements RequestDelegate {
    public final long a;
    public final u66 b;
    public final xfb c;

    public gfb(xfb xfbVar, long j, u66 u66Var) {
        this.c = xfbVar;
        this.a = j;
        this.b = u66Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new hb9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
