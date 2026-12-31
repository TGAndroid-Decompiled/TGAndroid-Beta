package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class m1a implements Runnable {
    public final byte a;
    public final t1a b;
    public final long c;

    public m1a(t1a t1aVar, long j, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = t1aVar.getMessagesController().W;
                long j2 = this.c;
                qub qubVar = (qub) bm6Var.f(j2);
                if (qubVar != null) {
                    qubVar.unread_count = 0;
                    t1aVar.getMessagesController().X.l(qubVar.id);
                }
                t1aVar.getMessagesStorage().a.b(new m1a(t1aVar, j2, (byte) 1));
                wi7 messagesStorage = t1aVar.getMessagesStorage();
                messagesStorage.a.b(new xg7(messagesStorage, 1, j2, (byte) 0));
                t1aVar.getNotificationCenter().k(3, new Object[0]);
                t1aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                pm.h3(new m1a(t1aVar, j, (byte) 2));
                return;
            case 2:
                vu7 notificationsController = t1aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.O(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t1aVar.getNotificationsController().M(longSparseIntArray);
                return;
            default:
                t1aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
