package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hn0 implements RequestDelegate {
    public final byte a;
    public final ngc b;
    public final ngc c;

    public hn0(ngc ngcVar, ngc ngcVar2, byte b) {
        this.a = b;
        this.b = ngcVar;
        this.c = ngcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hl.d3(new ju6(tL_error, this.b, this.c));
                return;
            default:
                hl.d3(new xb7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
