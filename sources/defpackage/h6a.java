package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class h6a implements Runnable {
    public final byte a;
    public final p6a b;
    public final long c;

    public h6a(p6a p6aVar, long j, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                ro6 ro6Var = p6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ro6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p6aVar.getMessagesController().U.l(dialog.id);
                }
                p6aVar.getMessagesStorage().a.b(new h6a(p6aVar, j2, (byte) 1));
                wl7 messagesStorage = p6aVar.getMessagesStorage();
                messagesStorage.a.b(new bk7(messagesStorage, 1, j2, (byte) 0));
                p6aVar.getNotificationCenter().k(3, new Object[0]);
                p6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.f3(new h6a(p6aVar, j, (byte) 2));
                return;
            case 2:
                mx7 notificationsController = p6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p6aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                p6aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
