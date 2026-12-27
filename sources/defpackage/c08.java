package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c08 implements RequestDelegate {
    public final byte a;
    public final y08 b;

    public c08(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                an.h3(new vq7(y08Var, tLObject, (byte) 22));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    y08Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    y08Var.getClass();
                    return;
                }
        }
    }
}
