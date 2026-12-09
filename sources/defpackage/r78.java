package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r78 implements RequestDelegate {
    public final byte a;
    public final w88 b;

    public r78(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                w88Var.getClass();
                bm.f3(new sj7(w88Var, tL_error, tLObject, (byte) 22));
                return;
            case 1:
                w88Var.getClass();
                bm.f3(new y38(w88Var, tL_error, (byte) 9));
                return;
            case 2:
                w88Var.getClass();
                bm.f3(new n78(w88Var, (byte) 5));
                return;
            default:
                bm.f3(new y38(w88Var, tLObject, (byte) 8));
                return;
        }
    }
}
