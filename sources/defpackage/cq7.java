package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cq7 implements RequestDelegate {
    public final byte a;
    public final wq7 b;

    public cq7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new rp7(wq7Var, tLObject, (byte) 3));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    wq7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    wq7Var.getClass();
                    return;
                }
        }
    }
}
