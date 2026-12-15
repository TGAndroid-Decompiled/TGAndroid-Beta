package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ng6 implements RequestDelegate {
    public final byte a;
    public final qg6 b;

    public ng6(qg6 qg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    mj7.s1(qg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new sz5(qg6Var, tLObject, tL_error, (byte) 16));
                return;
            case 2:
                int i = qg6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    mj7.s1(i).k4(updates.users, false);
                    mj7.s1(i).d4(updates.chats, false);
                    mj7.s1(i).Z3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new og6(qg6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    mj7.s1(qg6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
