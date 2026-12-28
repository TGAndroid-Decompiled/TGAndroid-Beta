package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pfa implements RequestDelegate {
    public final t9e a;
    public final qfa b;

    public pfa(qfa qfaVar, t9e t9eVar) {
        this.b = qfaVar;
        this.a = t9eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new xx8(this, tL_error, this.a, tLObject, (byte) 18));
    }
}
