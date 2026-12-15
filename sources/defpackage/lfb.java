package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lfb implements RequestDelegate {
    public final long a;
    public final e86 b;
    public final bgb c;

    public lfb(bgb bgbVar, long j, e86 e86Var) {
        this.c = bgbVar;
        this.a = j;
        this.b = e86Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new ba9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
