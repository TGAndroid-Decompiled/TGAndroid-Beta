package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mpa implements RequestDelegate {
    public final rbd a;
    public final npa b;

    public mpa(npa npaVar, rbd rbdVar) {
        this.b = npaVar;
        this.a = rbdVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new zc9(this, tL_error, this.a, (byte) 26));
    }
}
