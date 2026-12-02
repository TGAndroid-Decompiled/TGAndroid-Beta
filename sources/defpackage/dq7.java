package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dq7 implements RequestDelegate {
    public final byte a;
    public final xq7 b;

    public dq7(xq7 xq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new sp7(xq7Var, tLObject, (byte) 3));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    xq7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    xq7Var.getClass();
                    return;
                }
        }
    }
}
