package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bf7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TLRPC.Dialog c;

    public bf7(yg7 yg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                if (d21.a) {
                    ue4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (yg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) yg7Var.R.f(dialog.id);
                    if (dialog2 == null) {
                        if (d21.a) {
                            ue4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        oj7 messagesStorage = yg7Var.getMessagesStorage();
                        messagesStorage.a.c(new yt6(messagesStorage, dialog.id, new bf7(yg7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (d21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        z00.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        yg7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yg7Var.U0.e(dialog.id);
                return;
            default:
                yg7Var.V(3, dialog.id, false);
                return;
        }
    }
}
