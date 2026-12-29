package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c95 implements RequestDelegate {
    public final byte a;
    public final nbf b;

    public c95(nbf nbfVar, byte b) {
        this.a = b;
        this.b = nbfVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 1));
                return;
            case 1:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 3));
                return;
            default:
                nm.h3(new zu2(nbfVar, tLObject, tL_error, (byte) 2));
                return;
        }
    }
}
