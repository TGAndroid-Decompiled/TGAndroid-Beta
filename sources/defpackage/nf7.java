package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nf7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TLRPC.Dialog c;

    public nf7(kh7 kh7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                if (e21.a) {
                    ef4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (kh7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) kh7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (e21.a) {
                            ef4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        ak7 messagesStorage = kh7Var.getMessagesStorage();
                        messagesStorage.a.b(new ku6(messagesStorage, dialog.id, new nf7(kh7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (e21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        a10.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        kh7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                kh7Var.W0.e(dialog.id);
                return;
            default:
                kh7Var.V(3, dialog.id, false);
                return;
        }
    }
}
