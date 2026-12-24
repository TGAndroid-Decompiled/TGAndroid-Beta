package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ihb implements RequestDelegate {
    public final long a;
    public final r86 b;
    public final yhb c;

    public ihb(yhb yhbVar, long j, r86 r86Var) {
        this.c = yhbVar;
        this.a = j;
        this.b = r86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zb9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
