package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class na2 implements RequestDelegate {
    public final byte a;
    public final ua2 b;

    public na2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new no1(ua2Var, tL_error, tLObject, (byte) 16));
                return;
            case 1:
                pl.e3(new pa2(ua2Var, (byte) 1));
                return;
            default:
                ua2Var.getClass();
                pl.e3(new pa2(ua2Var, (byte) 4));
                return;
        }
    }
}
