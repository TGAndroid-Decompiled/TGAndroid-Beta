package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uq7 implements RequestDelegate {
    public final byte a;
    public final rr7 b;

    public uq7(rr7 rr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new sj7(rr7Var, tLObject, (byte) 7));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    rr7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    rr7Var.getClass();
                    return;
                }
        }
    }
}
