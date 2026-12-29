package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dha implements RequestDelegate {
    public final String a;
    public final fha b;

    public dha(fha fhaVar, String str) {
        this.b = fhaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new t8a(this, this.a, (byte) 7));
    }
}
