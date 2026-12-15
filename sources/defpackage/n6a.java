package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class n6a implements Runnable {
    public final byte a;
    public final v6a b;
    public final long c;

    public n6a(v6a v6aVar, long j, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                wo6 wo6Var = v6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) wo6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    v6aVar.getMessagesController().U.l(dialog.id);
                }
                v6aVar.getMessagesStorage().a.b(new n6a(v6aVar, j2, (byte) 1));
                cm7 messagesStorage = v6aVar.getMessagesStorage();
                messagesStorage.a.b(new fk7(messagesStorage, 1, j2, (byte) 0));
                v6aVar.getNotificationCenter().k(3, new Object[0]);
                v6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.f3(new n6a(v6aVar, j, (byte) 2));
                return;
            case 2:
                sx7 notificationsController = v6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                v6aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                v6aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
