package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pf6 implements RequestDelegate {
    public final byte a;
    public final sf6 b;

    public pf6(sf6 sf6Var, byte b) {
        this.a = b;
        this.b = sf6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sf6 sf6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    xi7.s1(sf6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                bm.f3(new ry5(this.b, tLObject, tL_error, false, (byte) 14));
                return;
            case 2:
                int i = sf6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7.s1(i).k4(updates.users, false);
                    xi7.s1(i).d4(updates.chats, false);
                    xi7.s1(i).Z3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    bm.f3(new qf6(sf6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    xi7.s1(sf6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
