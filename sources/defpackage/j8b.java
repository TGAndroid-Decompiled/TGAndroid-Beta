package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j8b implements RequestDelegate {
    public final long a;
    public final t16 b;
    public final z8b c;

    public j8b(z8b z8bVar, long j, t16 t16Var) {
        this.c = z8bVar;
        this.a = j;
        this.b = t16Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new o39(this, tLObject, this.a, this.b, (byte) 11));
    }
}
