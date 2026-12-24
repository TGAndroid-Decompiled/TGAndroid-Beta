package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ik6 implements RequestDelegate {
    public final byte a;
    public final qk6 b;

    public ik6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    qk6Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    qk6Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    qk6Var.getMessagesController().Z3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                qk6Var.getClass();
                return;
        }
    }
}
