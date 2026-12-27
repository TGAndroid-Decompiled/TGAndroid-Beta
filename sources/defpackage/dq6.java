package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dq6 implements RequestDelegate {
    public final byte a;
    public final lq6 b;

    public dq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    lq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    lq6Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof ukc) {
                    ukc ukcVar = (ukc) tLObject;
                    lq6Var.getMessagesController().d4(ukcVar.pts, -1, ukcVar.pts_count);
                    return;
                }
                lq6Var.getClass();
                return;
        }
    }
}
