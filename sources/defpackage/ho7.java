package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ho7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final TLRPC.Dialog c;

    public ho7(cq7 cq7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                if (e41.a) {
                    rk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (cq7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) cq7Var.W.f(dialog.id);
                    if (dialog2 == null) {
                        if (e41.a) {
                            rk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        qs7 messagesStorage = cq7Var.getMessagesStorage();
                        messagesStorage.a.b(new dp6(messagesStorage, dialog.id, new ho7(cq7Var, dialog, (byte) 2), (byte) 21));
                        return;
                    }
                    if (e41.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        y50.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        cq7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cq7Var.Z0.e(dialog.id);
                return;
            default:
                cq7Var.V(3, dialog.id, false);
                return;
        }
    }
}
