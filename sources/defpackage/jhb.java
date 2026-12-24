package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jhb implements RequestDelegate {
    public final long a;
    public final cqc b;
    public final yhb c;

    public jhb(yhb yhbVar, long j, cqc cqcVar) {
        this.c = yhbVar;
        this.a = j;
        this.b = cqcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zb9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
