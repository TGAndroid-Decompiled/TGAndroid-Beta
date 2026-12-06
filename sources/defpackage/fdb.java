package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fdb implements RequestDelegate {
    public final long a;
    public final i46 b;
    public final vdb c;

    public fdb(vdb vdbVar, long j, i46 i46Var) {
        this.c = vdbVar;
        this.a = j;
        this.b = i46Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new b89(this, tLObject, this.a, this.b, (byte) 11));
    }
}
