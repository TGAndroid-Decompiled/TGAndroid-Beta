package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ns7 implements RequestDelegate {
    public final byte a;
    public final jt7 b;

    public ns7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new cl7(jt7Var, tLObject, (byte) 9));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    jt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    jt7Var.getClass();
                    return;
                }
        }
    }
}
