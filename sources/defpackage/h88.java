package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h88 implements RequestDelegate {
    public final byte a;
    public final o98 b;

    public h88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                o98 o98Var2 = this.b;
                o98Var2.getClass();
                bm.f3(new cj7(o98Var2, tL_error, tLObject, false, (byte) 26));
                return;
            case 1:
                o98Var.getClass();
                bm.f3(new p48(o98Var, tL_error, (byte) 9));
                return;
            case 2:
                o98Var.getClass();
                bm.f3(new d88(o98Var, (byte) 5));
                return;
            default:
                bm.f3(new p48(o98Var, tLObject, (byte) 8));
                return;
        }
    }
}
