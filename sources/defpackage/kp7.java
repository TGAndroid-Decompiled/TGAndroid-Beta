package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kp7 implements RequestDelegate {
    public final byte a;
    public final dq7 b;

    public kp7(dq7 dq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new bp7(dq7Var, tLObject, (byte) 2));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    dq7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
