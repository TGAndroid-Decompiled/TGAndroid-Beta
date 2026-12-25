package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class tea implements Runnable {
    public final byte a;
    public final bfa b;
    public final long c;

    public tea(bfa bfaVar, long j, byte b) {
        this.a = b;
        this.b = bfaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bfa bfaVar = this.b;
        switch (b) {
            case 0:
                jv6 jv6Var = bfaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    bfaVar.getMessagesController().X.l(dialog.id);
                }
                bfaVar.getMessagesStorage().a.b(new tea(bfaVar, j2, (byte) 1));
                qs7 messagesStorage = bfaVar.getMessagesStorage();
                messagesStorage.a.b(new tq7(messagesStorage, 1, j2, (byte) 0));
                bfaVar.getNotificationCenter().k(3, new Object[0]);
                bfaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                cn.g3(new tea(bfaVar, j, (byte) 2));
                return;
            case 2:
                t48 notificationsController = bfaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                bfaVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                bfaVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
