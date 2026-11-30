package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gc7 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TLRPC.Dialog c;

    public gc7(ce7 ce7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                if (g11.a) {
                    yc4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ce7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ce7Var.R.f(dialog.id);
                    if (dialog2 == null) {
                        if (g11.a) {
                            yc4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        rg7 messagesStorage = ce7Var.getMessagesStorage();
                        messagesStorage.a.c(new fr6(messagesStorage, dialog.id, new gc7(ce7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (g11.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        b00.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        ce7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ce7Var.U0.e(dialog.id);
                return;
            default:
                ce7Var.V(3, dialog.id, false);
                return;
        }
    }
}
