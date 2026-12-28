package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
public final class s5a implements Runnable {
    public final byte a;
    public final y5a b;
    public final long c;

    public s5a(y5a y5aVar, long j, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                xo6 xo6Var = y5aVar.getMessagesController().W;
                long j2 = this.c;
                yxb yxbVar = (yxb) xo6Var.f(j2);
                if (yxbVar != null) {
                    yxbVar.unread_count = 0;
                    y5aVar.getMessagesController().X.l(yxbVar.id);
                }
                y5aVar.getMessagesStorage().a.b(new s5a(y5aVar, j2, (byte) 1));
                xl7 messagesStorage = y5aVar.getMessagesStorage();
                messagesStorage.a.b(new wj7(messagesStorage, 1, j2, (byte) 0));
                y5aVar.getNotificationCenter().k(3, new Object[0]);
                y5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                nm.h3(new s5a(y5aVar, j, (byte) 2));
                return;
            case 2:
                xx7 notificationsController = y5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                y5aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                y5aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
