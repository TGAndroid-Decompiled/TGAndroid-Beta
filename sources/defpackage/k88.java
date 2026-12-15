package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class k88 implements RequestDelegate {
    public final byte a;
    public final r98 b;

    public k88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                r98 r98Var2 = this.b;
                r98Var2.getClass();
                bm.f3(new fj7(r98Var2, tL_error, tLObject, false, (byte) 26));
                return;
            case 1:
                r98Var.getClass();
                bm.f3(new g28(r98Var, tL_error, (byte) 10));
                return;
            case 2:
                r98Var.getClass();
                bm.f3(new g88(r98Var, (byte) 5));
                return;
            default:
                bm.f3(new g28(r98Var, tLObject, (byte) 9));
                return;
        }
    }
}
