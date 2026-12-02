package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cf7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TLRPC.Dialog c;

    public cf7(zg7 zg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                if (d21.a) {
                    ve4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (zg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) zg7Var.R.f(dialog.id);
                    if (dialog2 == null) {
                        if (d21.a) {
                            ve4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        pj7 messagesStorage = zg7Var.getMessagesStorage();
                        messagesStorage.a.c(new zt6(messagesStorage, dialog.id, new cf7(zg7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (d21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        z00.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        zg7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zg7Var.U0.e(dialog.id);
                return;
            default:
                zg7Var.V(3, dialog.id, false);
                return;
        }
    }
}
