package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q88 implements RequestDelegate {
    public final byte a;
    public final u98 b;

    public q88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                u98Var.getClass();
                nm.h3(new o28(u98Var, tL_error, tLObject, (byte) 1));
                return;
            case 1:
                u98Var.getClass();
                nm.h3(new wu7(u98Var, tL_error, (byte) 22));
                return;
            case 2:
                u98Var.getClass();
                nm.h3(new m88(u98Var, (byte) 4));
                return;
            default:
                nm.h3(new wu7(u98Var, tLObject, (byte) 21));
                return;
        }
    }
}
