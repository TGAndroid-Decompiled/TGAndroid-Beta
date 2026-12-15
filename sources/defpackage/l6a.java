package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class l6a implements Runnable {
    public final byte a;
    public final t6a b;
    public final long c;

    public l6a(t6a t6aVar, long j, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                uo6 uo6Var = t6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) uo6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    t6aVar.getMessagesController().U.l(dialog.id);
                }
                t6aVar.getMessagesStorage().a.b(new l6a(t6aVar, j2, (byte) 1));
                am7 messagesStorage = t6aVar.getMessagesStorage();
                messagesStorage.a.b(new dk7(messagesStorage, 1, j2, (byte) 0));
                t6aVar.getNotificationCenter().k(3, new Object[0]);
                t6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.f3(new l6a(t6aVar, j, (byte) 2));
                return;
            case 2:
                qx7 notificationsController = t6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t6aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                t6aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
