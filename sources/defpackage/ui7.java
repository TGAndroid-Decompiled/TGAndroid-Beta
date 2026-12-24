package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ui7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TLRPC.Dialog c;

    public ui7(pk7 pk7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                if (l21.a) {
                    zf4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (pk7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) pk7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (l21.a) {
                            zf4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        en7 messagesStorage = pk7Var.getMessagesStorage();
                        messagesStorage.a.b(new kx6(messagesStorage, dialog.id, new ui7(pk7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (l21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        o40.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        pk7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pk7Var.W0.e(dialog.id);
                return;
            default:
                pk7Var.V(3, dialog.id, false);
                return;
        }
    }
}
