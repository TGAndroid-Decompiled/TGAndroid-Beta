package defpackage;

import org.telegram.tgnet.TLRPC;
public final class je7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TLRPC.Dialog c;

    public je7(fg7 fg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                if (r11.a) {
                    zd4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (fg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) fg7Var.R.f(dialog.id);
                    if (dialog2 == null) {
                        if (r11.a) {
                            zd4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        ui7 messagesStorage = fg7Var.getMessagesStorage();
                        messagesStorage.a.c(new ft6(messagesStorage, dialog.id, new je7(fg7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (r11.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        m00.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        fg7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fg7Var.U0.e(dialog.id);
                return;
            default:
                fg7Var.V(3, dialog.id, false);
                return;
        }
    }
}
