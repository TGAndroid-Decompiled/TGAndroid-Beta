package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cq0 implements RequestDelegate {
    public final byte a;
    public final qhe b;
    public final qhe c;

    public cq0(qhe qheVar, qhe qheVar2, byte b) {
        this.a = b;
        this.b = qheVar;
        this.c = qheVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                an.h3(new h57(tL_error, this.b, this.c));
                return;
            default:
                an.h3(new dm7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
