package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class o7a implements Runnable {
    public final byte a;
    public final t7a b;
    public final long c;

    public o7a(t7a t7aVar, long j, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                sp6 sp6Var = t7aVar.getMessagesController().W;
                long j2 = this.c;
                g0c g0cVar = (g0c) sp6Var.f(j2);
                if (g0cVar != null) {
                    g0cVar.unread_count = 0;
                    t7aVar.getMessagesController().X.l(g0cVar.id);
                }
                t7aVar.getMessagesStorage().a.b(new o7a(t7aVar, j2, (byte) 1));
                cn7 messagesStorage = t7aVar.getMessagesStorage();
                messagesStorage.a.b(new cl7(messagesStorage, 1, j2, (byte) 0));
                t7aVar.getNotificationCenter().k(3, new Object[0]);
                t7aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                nm.h3(new o7a(t7aVar, j, (byte) 2));
                return;
            case 2:
                dz7 notificationsController = t7aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t7aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                t7aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
