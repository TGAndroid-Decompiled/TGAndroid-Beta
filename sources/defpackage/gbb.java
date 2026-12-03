package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gbb implements RequestDelegate {
    public final long a;
    public final s36 b;
    public final wbb c;

    public gbb(wbb wbbVar, long j, s36 s36Var) {
        this.c = wbbVar;
        this.a = j;
        this.b = s36Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new i69(this, tLObject, this.a, this.b, (byte) 11));
    }
}
