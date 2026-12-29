package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cha implements RequestDelegate {
    public final t3e a;
    public final fha b;

    public cha(fha fhaVar, t3e t3eVar) {
        this.b = fhaVar;
        this.a = t3eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pz8(this, tLObject, this.a, tL_error, (byte) 18));
    }
}
