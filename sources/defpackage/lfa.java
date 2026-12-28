package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lfa implements RequestDelegate {
    public final p3e a;
    public final mfa b;

    public lfa(mfa mfaVar, p3e p3eVar) {
        this.b = mfaVar;
        this.a = p3eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new d89(this, tL_error, this.a, (byte) 25));
    }
}
