package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dca implements RequestDelegate {
    public final String a;
    public final fca b;

    public dca(fca fcaVar, String str) {
        this.b = fcaVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new vba(this, this.a, (byte) 1));
    }
}
