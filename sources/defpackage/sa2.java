package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sa2 implements RequestDelegate {
    public final byte a;
    public final bb2 b;

    public sa2(bb2 bb2Var, byte b) {
        this.a = b;
        this.b = bb2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bb2 bb2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ip1(bb2Var, tL_error, tLObject, (byte) 15));
                return;
            case 1:
                nm.h3(new ua2(bb2Var, (byte) 2));
                return;
            default:
                bb2Var.getClass();
                nm.h3(new ua2(bb2Var, (byte) 3));
                return;
        }
    }
}
