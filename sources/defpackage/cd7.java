package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cd7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLRPC.Dialog c;

    public cd7(ye7 ye7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                if (f21.a) {
                    fd4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ye7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ye7Var.R.f(dialog.id);
                    if (dialog2 == null) {
                        if (f21.a) {
                            fd4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        nh7 messagesStorage = ye7Var.getMessagesStorage();
                        messagesStorage.a.c(new as6(messagesStorage, dialog.id, new cd7(ye7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (f21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        b10.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        ye7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ye7Var.U0.e(dialog.id);
                return;
            default:
                ye7Var.V(3, dialog.id, false);
                return;
        }
    }
}
