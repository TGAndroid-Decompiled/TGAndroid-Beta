package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hn0 implements RequestDelegate {
    public final byte a;
    public final gfc b;
    public final gfc c;

    public hn0(gfc gfcVar, gfc gfcVar2, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = gfcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl.d3(new ht6(tL_error, this.b, this.c));
                return;
            default:
                gl.d3(new va7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
