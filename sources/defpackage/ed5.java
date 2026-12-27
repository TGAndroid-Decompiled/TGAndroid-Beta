package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ed5 implements RequestDelegate {
    public final byte a;
    public final jhe b;

    public ed5(jhe jheVar, byte b) {
        this.a = b;
        this.b = jheVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 3));
                return;
            default:
                an.h3(new rx2(jheVar, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
