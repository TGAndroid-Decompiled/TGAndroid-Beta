package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kq6 implements RequestDelegate {
    public final byte a;
    public final sq6 b;

    public kq6(sq6 sq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    sq6Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    sq6Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    sq6Var.getMessagesController().b4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                sq6Var.getClass();
                return;
        }
    }
}
