package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class d5a implements Runnable {
    public final byte a;
    public final l5a b;
    public final long c;

    public d5a(l5a l5aVar, long j, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                vn6 vn6Var = l5aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    l5aVar.getMessagesController().U.l(dialog.id);
                }
                l5aVar.getMessagesStorage().a.b(new d5a(l5aVar, j2, (byte) 1));
                zk7 messagesStorage = l5aVar.getMessagesStorage();
                messagesStorage.a.b(new bj7(messagesStorage, 1, j2, (byte) 0));
                l5aVar.getNotificationCenter().k(3, new Object[0]);
                l5aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                am.f3(new d5a(l5aVar, j, (byte) 2));
                return;
            case 2:
                pw7 notificationsController = l5aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                l5aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                l5aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
