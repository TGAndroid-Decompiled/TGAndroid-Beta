package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ud6 implements RequestDelegate {
    public final byte a;
    public final xd6 b;

    public ud6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    zg7.s1(xd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                ol.d3(new pw5(this.b, tLObject, tL_error, false, (byte) 14));
                return;
            case 2:
                int i = xd6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    zg7.s1(i).i4(updates.users, false);
                    zg7.s1(i).b4(updates.chats, false);
                    zg7.s1(i).X3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    ol.d3(new vd6(xd6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    zg7.s1(xd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
