package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cc6 implements RequestDelegate {
    public final byte a;
    public final fc6 b;

    public cc6(fc6 fc6Var, byte b) {
        this.a = b;
        this.b = fc6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fc6 fc6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(fc6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                hl.d3(new ou5(fc6Var, tLObject, tL_error, (byte) 15));
                return;
            case 2:
                int i = fc6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(i).j4(updates.users, false);
                    ef7.s1(i).c4(updates.chats, false);
                    ef7.s1(i).Y3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    hl.d3(new dc6(fc6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    ef7.s1(fc6Var.e).Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
