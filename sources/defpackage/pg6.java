package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pg6 implements RequestDelegate {
    public final byte a;
    public final sg6 b;

    public pg6(sg6 sg6Var, byte b) {
        this.a = b;
        this.b = sg6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sg6 sg6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    oj7.s1(sg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new uz5(sg6Var, tLObject, tL_error, (byte) 16));
                return;
            case 2:
                int i = sg6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    oj7.s1(i).k4(updates.users, false);
                    oj7.s1(i).d4(updates.chats, false);
                    oj7.s1(i).Z3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new qg6(sg6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    oj7.s1(sg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
