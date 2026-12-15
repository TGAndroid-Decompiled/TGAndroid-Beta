package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ts7 implements RequestDelegate {
    public final byte a;
    public final pt7 b;

    public ts7(pt7 pt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new il7(pt7Var, tLObject, (byte) 10));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    pt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    pt7Var.getClass();
                    return;
                }
        }
    }
}
