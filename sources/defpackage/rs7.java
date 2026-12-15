package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rs7 implements RequestDelegate {
    public final byte a;
    public final nt7 b;

    public rs7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gl7(nt7Var, tLObject, (byte) 10));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    nt7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    nt7Var.getClass();
                    return;
                }
        }
    }
}
