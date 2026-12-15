package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qo0 implements RequestDelegate {
    public final byte a;
    public final qmc b;
    public final qmc c;

    public qo0(qmc qmcVar, qmc qmcVar2, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = qmcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new fy6(tL_error, this.b, this.c));
                return;
            default:
                bm.f3(new yf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
