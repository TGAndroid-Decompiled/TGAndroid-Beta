package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mfb implements RequestDelegate {
    public final long a;
    public final xmc b;
    public final bgb c;

    public mfb(bgb bgbVar, long j, xmc xmcVar) {
        this.c = bgbVar;
        this.a = j;
        this.b = xmcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ba9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
