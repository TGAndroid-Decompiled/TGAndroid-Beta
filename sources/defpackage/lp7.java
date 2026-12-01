package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lp7 implements RequestDelegate {
    public final byte a;
    public final gq7 b;

    public lp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new cp7(gq7Var, tLObject, (byte) 2));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    gq7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
