package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class b95 implements RequestDelegate {
    public final byte a;
    public final w7f b;

    public b95(w7f w7fVar, byte b) {
        this.a = b;
        this.b = w7fVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 3));
                return;
            default:
                nm.h3(new yu2(w7fVar, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
