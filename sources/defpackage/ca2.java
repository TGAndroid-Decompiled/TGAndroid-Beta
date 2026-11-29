package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ca2 implements RequestDelegate {
    public final byte a;
    public final ja2 b;

    public ca2(ja2 ja2Var, byte b) {
        this.a = b;
        this.b = ja2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ja2 ja2Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new oo1(ja2Var, tL_error, tLObject));
                return;
            case 1:
                hm.c3(new ea2(ja2Var, (byte) 1));
                return;
            default:
                ja2Var.getClass();
                hm.c3(new ea2(ja2Var, (byte) 4));
                return;
        }
    }
}
