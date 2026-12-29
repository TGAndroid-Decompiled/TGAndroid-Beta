package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eha implements RequestDelegate {
    public final m6e a;
    public final fha b;

    public eha(fha fhaVar, m6e m6eVar) {
        this.b = fhaVar;
        this.a = m6eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new e49(this, tL_error, this.a, (byte) 27));
    }
}
