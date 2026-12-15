package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mfb implements RequestDelegate {
    public final long a;
    public final f86 b;
    public final cgb c;

    public mfb(cgb cgbVar, long j, f86 f86Var) {
        this.c = cgbVar;
        this.a = j;
        this.b = f86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ca9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
