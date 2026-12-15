package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lh7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TLRPC.Dialog c;

    public lh7(ij7 ij7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    zf4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ij7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ij7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (o21.a) {
                            zf4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        wl7 messagesStorage = ij7Var.getMessagesStorage();
                        messagesStorage.a.b(new ew6(messagesStorage, dialog.id, new lh7(ij7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        o40.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        ij7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ij7Var.W0.e(dialog.id);
                return;
            default:
                ij7Var.V(3, dialog.id, false);
                return;
        }
    }
}
