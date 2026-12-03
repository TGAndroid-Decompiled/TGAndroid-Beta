package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rca implements RequestDelegate {
    public final String a;
    public final tca b;

    public rca(tca tcaVar, String str) {
        this.b = tcaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new jca(this, this.a, (byte) 1));
    }
}
