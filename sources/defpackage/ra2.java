package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ra2 implements RequestDelegate {
    public final byte a;
    public final ab2 b;

    public ra2(ab2 ab2Var, byte b) {
        this.a = b;
        this.b = ab2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ab2 ab2Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new up1(ab2Var, tL_error, tLObject, (byte) 14));
                return;
            case 1:
                nm.h3(new ta2(ab2Var, (byte) 2));
                return;
            default:
                ab2Var.getClass();
                nm.h3(new ta2(ab2Var, (byte) 3));
                return;
        }
    }
}
