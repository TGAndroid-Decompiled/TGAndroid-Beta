package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jfb implements RequestDelegate {
    public final long a;
    public final qmc b;
    public final yfb c;

    public jfb(yfb yfbVar, long j, qmc qmcVar) {
        this.c = yfbVar;
        this.a = j;
        this.b = qmcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new y99(this, tLObject, this.a, this.b, (byte) 12));
    }
}
