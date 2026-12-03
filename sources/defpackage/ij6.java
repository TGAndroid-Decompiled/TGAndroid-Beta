package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ij6 implements RequestDelegate {
    public final byte a;
    public final jj6 b;
    public final String c;
    public final String d;

    public ij6(jj6 jj6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = jj6Var;
        this.c = str;
        this.d = str2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ol.d3(new fj6(this.b, tL_error, this.c, this.d, tLObject));
                return;
            default:
                ol.d3(new fj6(this.b, tL_error, tLObject, this.c, this.d));
                return;
        }
    }
}
