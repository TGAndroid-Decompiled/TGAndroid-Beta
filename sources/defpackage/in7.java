package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class in7 implements RequestDelegate {
    public final byte a;
    public final zn7 b;

    public in7(zn7 zn7Var, byte b) {
        this.a = b;
        this.b = zn7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zn7 zn7Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new an7(zn7Var, tLObject, (byte) 2));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    zn7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
