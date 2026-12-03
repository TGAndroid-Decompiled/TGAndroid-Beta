package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hbb implements RequestDelegate {
    public final long a;
    public final pic b;
    public final wbb c;

    public hbb(wbb wbbVar, long j, pic picVar) {
        this.c = wbbVar;
        this.a = j;
        this.b = picVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new i69(this, tLObject, this.a, this.b, (byte) 12));
    }
}
