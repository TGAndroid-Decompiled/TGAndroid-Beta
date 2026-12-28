package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ep0 implements RequestDelegate {
    public final byte a;
    public final d8f b;
    public final d8f c;

    public ep0(d8f d8fVar, d8f d8fVar2, byte b) {
        this.a = b;
        this.b = d8fVar;
        this.c = d8fVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                nm.h3(new jy6(tL_error, this.b, this.c));
                return;
            default:
                nm.h3(new cf7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
