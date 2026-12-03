package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sca implements RequestDelegate {
    public final String a;
    public final uca b;

    public sca(uca ucaVar, String str) {
        this.b = ucaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new kca(this, this.a, (byte) 1));
    }
}
