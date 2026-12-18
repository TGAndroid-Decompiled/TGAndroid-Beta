package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ty7 implements RequestDelegate {
    public final byte a;
    public final pz7 b;

    public ty7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new dq7(pz7Var, tLObject, (byte) 20));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    pz7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    pz7Var.getClass();
                    return;
                }
        }
    }
}
