package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class td6 implements RequestDelegate {
    public final byte a;
    public final wd6 b;

    public td6(wd6 wd6Var, byte b) {
        this.a = b;
        this.b = wd6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wd6 wd6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(wd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                ol.d3(new ow5(this.b, tLObject, tL_error, false, (byte) 14));
                return;
            case 2:
                int i = wd6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7.s1(i).i4(updates.users, false);
                    yg7.s1(i).b4(updates.chats, false);
                    yg7.s1(i).X3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    ol.d3(new ud6(wd6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    yg7.s1(wd6Var.e).X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
