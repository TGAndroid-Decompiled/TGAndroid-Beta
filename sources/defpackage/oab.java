package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oab implements RequestDelegate {
    public final long a;
    public final y26 b;
    public final ebb c;

    public oab(ebb ebbVar, long j, y26 y26Var) {
        this.c = ebbVar;
        this.a = j;
        this.b = y26Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new r59(this, tLObject, this.a, this.b, (byte) 11));
    }
}
