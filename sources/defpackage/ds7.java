package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ds7 implements RequestDelegate {
    public final byte a;
    public final zs7 b;

    public ds7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new sk7(zs7Var, tLObject, (byte) 10));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    zs7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    zs7Var.getClass();
                    return;
                }
        }
    }
}
