package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bh6 implements RequestDelegate {
    public final byte a;
    public final jh6 b;

    public bh6(jh6 jh6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    jh6Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    jh6Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    jh6Var.getMessagesController().V3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                jh6Var.getClass();
                return;
        }
    }
}
