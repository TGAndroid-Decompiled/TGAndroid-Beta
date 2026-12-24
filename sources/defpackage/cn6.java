package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cn6 implements RequestDelegate {
    public final byte a;
    public final fn6 b;

    public cn6(fn6 fn6Var, byte b) {
        this.a = b;
        this.b = fn6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fn6 fn6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(fn6Var.e).d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                cn.g3(new k56(fn6Var, tLObject, tL_error, (byte) 19));
                return;
            case 2:
                int i = fn6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(i).o4(updates.users, false);
                    pq7.v1(i).h4(updates.chats, false);
                    pq7.v1(i).d4(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    cn.g3(new dn6(fn6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    pq7.v1(fn6Var.e).d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
