package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ho0 implements RequestDelegate {
    public final byte a;
    public final rfc b;
    public final rfc c;

    public ho0(rfc rfcVar, rfc rfcVar2, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = rfcVar2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                hm.c3(new bu6(tL_error, this.b, this.c));
                return;
            default:
                hm.c3(new rb7(tL_error, this.b, tLObject, this.c, (byte) 9));
                return;
        }
    }
}
