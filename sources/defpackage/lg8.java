package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lg8 implements RequestDelegate {
    public final byte a;
    public final rh8 b;

    public lg8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.getClass();
                an.h3(new m98(rh8Var, tL_error, tLObject, (byte) 2));
                return;
            case 1:
                rh8Var.getClass();
                an.h3(new y18(rh8Var, tL_error, (byte) 25));
                return;
            case 2:
                rh8Var.getClass();
                an.h3(new hg8(rh8Var, (byte) 4));
                return;
            default:
                an.h3(new y18(rh8Var, tLObject, (byte) 24));
                return;
        }
    }
}
