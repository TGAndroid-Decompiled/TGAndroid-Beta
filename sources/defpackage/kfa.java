package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kfa implements RequestDelegate {
    public final String a;
    public final mfa b;

    public kfa(mfa mfaVar, String str) {
        this.b = mfaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new mda(this, this.a, (byte) 2));
    }
}
