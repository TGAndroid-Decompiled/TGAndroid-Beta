package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ibb implements RequestDelegate {
    public final long a;
    public final qic b;
    public final xbb c;

    public ibb(xbb xbbVar, long j, qic qicVar) {
        this.c = xbbVar;
        this.a = j;
        this.b = qicVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new j69(this, tLObject, this.a, this.b, (byte) 12));
    }
}
