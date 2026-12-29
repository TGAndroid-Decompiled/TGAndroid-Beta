package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ia8 implements RequestDelegate {
    public final byte a;
    public final mb8 b;

    public ia8(mb8 mb8Var, byte b) {
        this.a = b;
        this.b = mb8Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        mb8 mb8Var = this.b;
        switch (b) {
            case 0:
                mb8Var.getClass();
                nm.h3(new s28(mb8Var, tL_error, tLObject, (byte) 4));
                return;
            case 1:
                mb8Var.getClass();
                nm.h3(new lv7(mb8Var, tL_error, (byte) 27));
                return;
            case 2:
                mb8Var.getClass();
                nm.h3(new ea8(mb8Var, (byte) 4));
                return;
            default:
                nm.h3(new lv7(mb8Var, tLObject, (byte) 26));
                return;
        }
    }
}
