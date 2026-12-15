package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qo0 implements RequestDelegate {
    public final byte a;
    public final xmc b;
    public final xmc c;

    public qo0(xmc xmcVar, xmc xmcVar2, byte b) {
        this.a = b;
        this.b = xmcVar;
        this.c = xmcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new iy6(tL_error, this.b, this.c));
                return;
            default:
                bm.f3(new bg7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
