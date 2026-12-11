package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ua2 implements RequestDelegate {
    public final byte a;
    public final cb2 b;

    public ua2(cb2 cb2Var, byte b) {
        this.a = b;
        this.b = cb2Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 0:
                am.f3(new wo1(cb2Var, tL_error, tLObject, (byte) 15));
                return;
            case 1:
                am.f3(new wa2(cb2Var, (byte) 1));
                return;
            default:
                cb2Var.getClass();
                am.f3(new wa2(cb2Var, (byte) 4));
                return;
        }
    }
}
