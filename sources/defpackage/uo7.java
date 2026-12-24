package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uo7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TLRPC.Dialog c;

    public uo7(pq7 pq7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                if (g41.a) {
                    tk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (pq7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) pq7Var.W.f(dialog.id);
                    if (dialog2 == null) {
                        if (g41.a) {
                            tk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        et7 messagesStorage = pq7Var.getMessagesStorage();
                        messagesStorage.a.b(new gp6(messagesStorage, dialog.id, new uo7(pq7Var, dialog, (byte) 2), (byte) 21));
                        return;
                    }
                    if (g41.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        y50.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        pq7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pq7Var.Z0.e(dialog.id);
                return;
            default:
                pq7Var.V(3, dialog.id, false);
                return;
        }
    }
}
