package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jfa implements RequestDelegate {
    public final w0e a;
    public final mfa b;

    public jfa(mfa mfaVar, w0e w0eVar) {
        this.b = mfaVar;
        this.a = w0eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new xx8(this, tLObject, this.a, tL_error, (byte) 17));
    }
}
