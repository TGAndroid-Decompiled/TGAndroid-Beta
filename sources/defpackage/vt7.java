package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vt7 implements RequestDelegate {
    public final byte a;
    public final su7 b;

    public vt7(su7 su7Var, byte b) {
        this.a = b;
        this.b = su7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new im7(su7Var, tLObject, (byte) 12));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    su7Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    su7Var.getClass();
                    return;
                }
        }
    }
}
