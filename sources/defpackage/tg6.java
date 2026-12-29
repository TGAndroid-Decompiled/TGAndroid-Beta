package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tg6 implements RequestDelegate {
    public final byte a;
    public final wg6 b;

    public tg6(wg6 wg6Var, byte b) {
        this.a = b;
        this.b = wg6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wg6 wg6Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof y1d) {
                    mk7.w1(wg6Var.e).d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 1:
                nm.h3(new hz5(wg6Var, tLObject, tL_error, (byte) 20));
                return;
            case 2:
                int i = wg6Var.e;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(i).o4(y1dVar.users, false);
                    mk7.w1(i).h4(y1dVar.chats, false);
                    mk7.w1(i).d4(y1dVar, false);
                    return;
                } else if (tL_error != null && "GROUPCALL_ALREADY_DISCARDED".equalsIgnoreCase(tL_error.text)) {
                    nm.h3(new ug6(wg6Var, (byte) 7));
                    return;
                } else {
                    return;
                }
            default:
                if (tLObject instanceof y1d) {
                    mk7.w1(wg6Var.e).d4((y1d) tLObject, false);
                    return;
                }
                return;
        }
    }
}
