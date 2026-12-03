package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oa2 implements RequestDelegate {
    public final byte a;
    public final va2 b;

    public oa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ko1(va2Var, tL_error, tLObject, (byte) 16));
                return;
            case 1:
                pl.e3(new qa2(va2Var, (byte) 1));
                return;
            default:
                va2Var.getClass();
                pl.e3(new qa2(va2Var, (byte) 4));
                return;
        }
    }
}
