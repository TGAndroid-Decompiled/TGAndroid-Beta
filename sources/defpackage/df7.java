package defpackage;

import org.telegram.tgnet.TLRPC;
public final class df7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TLRPC.Dialog c;

    public df7(ah7 ah7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                if (e21.a) {
                    ve4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ah7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ah7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (e21.a) {
                            ve4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        pj7 messagesStorage = ah7Var.getMessagesStorage();
                        messagesStorage.a.b(new au6(messagesStorage, dialog.id, new df7(ah7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (e21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        a10.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        ah7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ah7Var.W0.e(dialog.id);
                return;
            default:
                ah7Var.V(3, dialog.id, false);
                return;
        }
    }
}
