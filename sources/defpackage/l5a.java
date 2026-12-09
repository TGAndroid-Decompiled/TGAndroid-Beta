package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class l5a implements Runnable {
    public final byte a;
    public final t5a b;
    public final long c;

    public l5a(t5a t5aVar, long j, byte b) {
        this.a = b;
        this.b = t5aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        t5a t5aVar = this.b;
        switch (b) {
            case 0:
                wn6 wn6Var = t5aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    t5aVar.getMessagesController().U.l(dialog.id);
                }
                t5aVar.getMessagesStorage().a.b(new l5a(t5aVar, j2, (byte) 1));
                ml7 messagesStorage = t5aVar.getMessagesStorage();
                messagesStorage.a.b(new nj7(messagesStorage, 1, j2, (byte) 0));
                t5aVar.getNotificationCenter().k(3, new Object[0]);
                t5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.f3(new l5a(t5aVar, j, (byte) 2));
                return;
            case 2:
                cx7 notificationsController = t5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                t5aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                t5aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
