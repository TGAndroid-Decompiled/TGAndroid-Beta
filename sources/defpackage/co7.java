package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class co7 implements RequestDelegate {
    public final byte a;
    public final qo7 b;

    public co7(qo7 qo7Var, byte b) {
        this.a = b;
        this.b = qo7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new vn7(qo7Var, tLObject, (byte) 3));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    qo7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
