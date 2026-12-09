package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ffa implements RequestDelegate {
    public final String a;
    public final hfa b;

    public ffa(hfa hfaVar, String str) {
        this.b = hfaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new wx9(this, this.a, (byte) 19));
    }
}
