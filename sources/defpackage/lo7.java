package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lo7 implements RequestDelegate {
    public final byte a;
    public final ep7 b;

    public lo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new co7(ep7Var, tLObject, (byte) 3));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ep7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
