package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nfa implements RequestDelegate {
    public final Runnable a;
    public final ofa b;

    public nfa(ofa ofaVar, Runnable runnable) {
        this.b = ofaVar;
        this.a = runnable;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new d89(this, tLObject, this.a, (byte) 26));
    }
}
