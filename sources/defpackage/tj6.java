package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tj6 implements RequestDelegate {
    public final byte a;
    public final bk6 b;

    public tj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    bk6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    bk6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    bk6Var.getMessagesController().X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                bk6Var.getClass();
                return;
        }
    }
}
