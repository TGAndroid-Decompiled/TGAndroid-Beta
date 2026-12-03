package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hbb implements RequestDelegate {
    public final long a;
    public final u36 b;
    public final xbb c;

    public hbb(xbb xbbVar, long j, u36 u36Var) {
        this.c = xbbVar;
        this.a = j;
        this.b = u36Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new j69(this, tLObject, this.a, this.b, (byte) 11));
    }
}
