package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kpa implements RequestDelegate {
    public final y8d a;
    public final npa b;

    public kpa(npa npaVar, y8d y8dVar) {
        this.b = npaVar;
        this.a = y8dVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new l69(this, tLObject, this.a, tL_error, (byte) 17));
    }
}
