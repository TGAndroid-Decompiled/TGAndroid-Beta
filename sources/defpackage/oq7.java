package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oq7 implements RequestDelegate {
    public final byte a;
    public final lr7 b;

    public oq7(lr7 lr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new mj7(lr7Var, tLObject, (byte) 7));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    lr7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    lr7Var.getClass();
                    return;
                }
        }
    }
}
