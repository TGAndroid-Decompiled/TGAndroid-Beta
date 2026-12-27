package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tc2 implements RequestDelegate {
    public final byte a;
    public final cd2 b;

    public tc2(cd2 cd2Var, byte b) {
        this.a = b;
        this.b = cd2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dr1(cd2Var, tL_error, tLObject, (byte) 14));
                return;
            case 1:
                an.h3(new vc2(cd2Var, (byte) 2));
                return;
            default:
                cd2Var.getClass();
                an.h3(new vc2(cd2Var, (byte) 3));
                return;
        }
    }
}
