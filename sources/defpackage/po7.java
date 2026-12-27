package defpackage;

import org.telegram.tgnet.TLRPC;
public final class po7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TLRPC.Dialog c;

    public po7(kq7 kq7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                if (a41.a) {
                    mk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (kq7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) kq7Var.W.f(dialog.id);
                    if (dialog2 == null) {
                        if (a41.a) {
                            mk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        at7 messagesStorage = kq7Var.getMessagesStorage();
                        messagesStorage.a.b(new zo6(messagesStorage, dialog.id, new po7(kq7Var, dialog, (byte) 2), (byte) 21));
                        return;
                    }
                    if (a41.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        w50.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        kq7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kq7Var.Z0.e(dialog.id);
                return;
            default:
                kq7Var.V(3, dialog.id, false);
                return;
        }
    }
}
