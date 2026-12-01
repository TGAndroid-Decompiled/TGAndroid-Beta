package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg6 implements RequestDelegate {
    public final byte a;
    public final pg6 b;

    public hg6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    pg6Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    pg6Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pg6Var.getMessagesController().W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                pg6Var.getClass();
                return;
        }
    }
}
