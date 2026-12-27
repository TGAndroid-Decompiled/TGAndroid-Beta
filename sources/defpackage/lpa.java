package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lpa implements RequestDelegate {
    public final String a;
    public final npa b;

    public lpa(npa npaVar, String str) {
        this.b = npaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new tja(this, this.a, (byte) 5));
    }
}
