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
                if (tLObject instanceof ezc) {
                    gj7.w1(sg6Var.e).f4((ezc) tLObject, false);
                    return;
                }
                return;
            case 1:
                nm.h3(new oz5(sg6Var, tLObject, tL_error, (byte) 19));
                return;
            case 2:
                int i = sg6Var.e;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(i).q4(ezcVar.users, false);
                    gj7.w1(i).j4(ezcVar.chats, false);
                    gj7.w1(i).f4(ezcVar, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    nm.h3(new qg6(sg6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof ezc) {
                    gj7.w1(sg6Var.e).f4((ezc) tLObject, false);
                    return;
                }
                return;
        }
    }
}
