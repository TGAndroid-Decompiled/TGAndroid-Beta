package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cca implements RequestDelegate {
    public final String a;
    public final eca b;

    public cca(eca ecaVar, String str) {
        this.b = ecaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new bca(this, this.a, (byte) 0));
    }
}
