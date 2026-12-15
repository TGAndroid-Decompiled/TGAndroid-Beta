package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nfb implements RequestDelegate {
    public final long a;
    public final zmc b;
    public final cgb c;

    public nfb(cgb cgbVar, long j, zmc zmcVar) {
        this.c = cgbVar;
        this.a = j;
        this.b = zmcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ca9(this, tLObject, this.a, this.b, (byte) 12));
    }
}
