package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kg6 implements RequestDelegate {
    public final byte a;
    public final ng6 b;

    public kg6(ng6 ng6Var, byte b) {
        this.a = b;
        this.b = ng6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ng6 ng6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ij7.s1(ng6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new pz5(ng6Var, tLObject, tL_error, (byte) 16));
                return;
            case 2:
                int i = ng6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ij7.s1(i).k4(updates.users, false);
                    ij7.s1(i).d4(updates.chats, false);
                    ij7.s1(i).Z3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new lg6(ng6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ij7.s1(ng6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
