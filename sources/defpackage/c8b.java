package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c8b implements RequestDelegate {
    public final long a;
    public final y06 b;
    public final s8b c;

    public c8b(s8b s8bVar, long j, y06 y06Var) {
        this.c = s8bVar;
        this.a = j;
        this.b = y06Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new h39(this, tLObject, this.a, this.b, (byte) 11));
    }
}
