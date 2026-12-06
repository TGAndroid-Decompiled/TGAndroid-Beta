package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rh6 implements RequestDelegate {
    public final byte a;
    public final zh6 b;

    public rh6(zh6 zh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    zh6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    zh6Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            default:
                if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zh6Var.getMessagesController().X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    return;
                }
                zh6Var.getClass();
                return;
        }
    }
}
