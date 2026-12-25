package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sz7 implements RequestDelegate {
    public final byte a;
    public final o08 b;

    public sz7(o08 o08Var, byte b) {
        this.a = b;
        this.b = o08Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new wq7(o08Var, tLObject, (byte) 21));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    o08Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    o08Var.getClass();
                    return;
                }
        }
    }
}
