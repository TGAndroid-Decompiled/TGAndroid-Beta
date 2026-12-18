package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cf8 implements RequestDelegate {
    public final byte a;
    public final lg8 b;

    public cf8(lg8 lg8Var, byte b) {
        this.a = b;
        this.b = lg8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lg8 lg8Var = this.b;
        switch (b) {
            case 0:
                lg8Var.getClass();
                cm.f3(new ln7(lg8Var, tL_error, tLObject, (byte) 28));
                return;
            case 1:
                lg8Var.getClass();
                cm.f3(new j18(lg8Var, tL_error, (byte) 22));
                return;
            case 2:
                lg8Var.getClass();
                cm.f3(new ye8(lg8Var, (byte) 5));
                return;
            default:
                cm.f3(new j18(lg8Var, tLObject, (byte) 21));
                return;
        }
    }
}
