package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bh7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TLRPC.Dialog c;

    public bh7(xi7 xi7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    mf4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (xi7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) xi7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (o21.a) {
                            mf4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        ml7 messagesStorage = xi7Var.getMessagesStorage();
                        messagesStorage.a.b(new vv6(messagesStorage, dialog.id, new bh7(xi7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        k10.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        xi7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xi7Var.W0.e(dialog.id);
                return;
            default:
                xi7Var.V(3, dialog.id, false);
                return;
        }
    }
}
