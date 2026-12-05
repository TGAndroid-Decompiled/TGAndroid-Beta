package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fe6 implements RequestDelegate {
    public final byte a;
    public final ie6 b;

    public fe6(ie6 ie6Var, byte b) {
        this.a = b;
        this.b = ie6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ie6 ie6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.Updates) {
                    kh7.s1(ie6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                pl.e3(new yw5(this.b, tLObject, tL_error, false, (byte) 15));
                return;
            case 2:
                int i = ie6Var.e;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7.s1(i).k4(updates.users, false);
                    kh7.s1(i).d4(updates.chats, false);
                    kh7.s1(i).Z3(updates, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    pl.e3(new ge6(ie6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof TLRPC.Updates) {
                    kh7.s1(ie6Var.e).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }
}
