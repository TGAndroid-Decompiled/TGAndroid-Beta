package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class lfa implements Runnable {
    public final byte a;
    public final tfa b;
    public final long c;

    public lfa(tfa tfaVar, long j, byte b) {
        this.a = b;
        this.b = tfaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                fv6 fv6Var = tfaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    tfaVar.getMessagesController().X.l(dialog.id);
                }
                tfaVar.getMessagesStorage().a.b(new lfa(tfaVar, j2, (byte) 1));
                at7 messagesStorage = tfaVar.getMessagesStorage();
                messagesStorage.a.b(new cr7(messagesStorage, 1, j2, (byte) 0));
                tfaVar.getNotificationCenter().k(3, new Object[0]);
                tfaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                an.h3(new lfa(tfaVar, j, (byte) 2));
                return;
            case 2:
                c58 notificationsController = tfaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                tfaVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                tfaVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
