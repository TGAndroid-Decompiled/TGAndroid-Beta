package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class g08 implements RequestDelegate {
    public final byte a;
    public final c18 b;

    public g08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ar7(c18Var, tLObject, (byte) 22));
                return;
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    c18Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    c18Var.getClass();
                    return;
                }
        }
    }
}
