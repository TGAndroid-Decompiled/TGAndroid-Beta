package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qpa implements RequestDelegate {
    public final vhd a;
    public final rpa b;

    public qpa(rpa rpaVar, vhd vhdVar) {
        this.b = rpaVar;
        this.a = vhdVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new l69(this, tL_error, this.a, tLObject, (byte) 18));
    }
}
