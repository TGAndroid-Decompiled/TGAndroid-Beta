package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lj4 implements RequestDelegate {
    public final byte a;
    public final ik4 b;

    public lj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new nj4(ik4Var, tLObject, (byte) 2));
                return;
            default:
                ik4Var.getClass();
                nm.h3(new oj4(ik4Var, tL_error, tLObject, (byte) 0));
                return;
        }
    }
}
