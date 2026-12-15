package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oh7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final TLRPC.Dialog c;

    public oh7(lj7 lj7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    bg4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (lj7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) lj7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (o21.a) {
                            bg4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        zl7 messagesStorage = lj7Var.getMessagesStorage();
                        messagesStorage.a.b(new hw6(messagesStorage, dialog.id, new oh7(lj7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        o40.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        lj7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                lj7Var.W0.e(dialog.id);
                return;
            default:
                lj7Var.V(3, dialog.id, false);
                return;
        }
    }
}
