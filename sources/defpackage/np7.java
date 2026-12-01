package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class np7 implements RequestDelegate {
    public final byte a;
    public final hq7 b;

    public np7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new cp7(hq7Var, tLObject, (byte) 3));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    hq7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    hq7Var.getClass();
                    return;
                }
        }
    }
}
