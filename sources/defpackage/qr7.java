package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qr7 implements RequestDelegate {
    public final byte a;
    public final ms7 b;

    public qr7(ms7 ms7Var, byte b) {
        this.a = b;
        this.b = ms7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                am.f3(new fk7(ms7Var, tLObject, (byte) 10));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ms7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    ms7Var.getClass();
                    return;
                }
        }
    }
}
