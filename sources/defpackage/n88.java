package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n88 implements RequestDelegate {
    public final byte a;
    public final u98 b;

    public n88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98 u98Var2 = this.b;
                u98Var2.getClass();
                bm.f3(new ij7(u98Var2, tL_error, tLObject, false, (byte) 26));
                return;
            case 1:
                u98Var.getClass();
                bm.f3(new k28(u98Var, tL_error, (byte) 10));
                return;
            case 2:
                u98Var.getClass();
                bm.f3(new j88(u98Var, (byte) 5));
                return;
            default:
                bm.f3(new k28(u98Var, tLObject, (byte) 9));
                return;
        }
    }
}
