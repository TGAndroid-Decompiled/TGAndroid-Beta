package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l88 implements RequestDelegate {
    public final byte a;
    public final s98 b;

    public l88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                s98 s98Var2 = this.b;
                s98Var2.getClass();
                bm.f3(new gj7(s98Var2, tL_error, tLObject, false, (byte) 26));
                return;
            case 1:
                s98Var.getClass();
                bm.f3(new h28(s98Var, tL_error, (byte) 10));
                return;
            case 2:
                s98Var.getClass();
                bm.f3(new h88(s98Var, (byte) 5));
                return;
            default:
                bm.f3(new h28(s98Var, tLObject, (byte) 9));
                return;
        }
    }
}
