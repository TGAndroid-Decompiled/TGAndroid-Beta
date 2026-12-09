package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class beb implements RequestDelegate {
    public final long a;
    public final o56 b;
    public final reb c;

    public beb(reb rebVar, long j, o56 o56Var) {
        this.c = rebVar;
        this.a = j;
        this.b = o56Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new g99(this, tLObject, this.a, this.b, (byte) 11));
    }
}
