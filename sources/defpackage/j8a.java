package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class j8a implements Runnable {
    public final byte a;
    public final q8a b;
    public final long c;

    public j8a(q8a q8aVar, long j, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                kp6 kp6Var = q8aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    q8aVar.getMessagesController().U.l(dialog.id);
                }
                q8aVar.getMessagesStorage().a.b(new j8a(q8aVar, j2, (byte) 1));
                en7 messagesStorage = q8aVar.getMessagesStorage();
                messagesStorage.a.b(new gl7(messagesStorage, 1, j2, (byte) 0));
                q8aVar.getNotificationCenter().k(3, new Object[0]);
                q8aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.g3(new j8a(q8aVar, j, (byte) 2));
                return;
            case 2:
                vy7 notificationsController = q8aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                q8aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                q8aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
