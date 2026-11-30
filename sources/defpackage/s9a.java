package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s9a implements RequestDelegate {
    public final String a;
    public final u9a b;

    public s9a(u9a u9aVar, String str) {
        this.b = u9aVar;
        this.a = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new ep9(this, this.a, (byte) 29));
    }
}
