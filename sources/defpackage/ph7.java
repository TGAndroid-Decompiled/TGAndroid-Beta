package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ph7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TLRPC.Dialog c;

    public ph7(mj7 mj7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = dialog;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    cg4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (mj7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) mj7Var.T.f(dialog.id);
                    if (dialog2 == null) {
                        if (o21.a) {
                            cg4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        am7 messagesStorage = mj7Var.getMessagesStorage();
                        messagesStorage.a.b(new iw6(messagesStorage, dialog.id, new ph7(mj7Var, dialog, (byte) 2), (byte) 19));
                        return;
                    }
                    if (o21.a) {
                        StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                        sb.append(dialog.id);
                        sb.append(" current dialog top message ");
                        o40.q(dialog2.top_message, sb);
                    }
                    if (dialog2.top_message == 0) {
                        mj7Var.V(3, dialog.id, false);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mj7Var.W0.e(dialog.id);
                return;
            default:
                mj7Var.V(3, dialog.id, false);
                return;
        }
    }
}
