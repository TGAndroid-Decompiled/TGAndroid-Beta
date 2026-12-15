package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class k6a implements Runnable {
    public final byte a;
    public final s6a b;
    public final long c;

    public k6a(s6a s6aVar, long j, byte b) {
        this.a = b;
        this.b = s6aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s6a s6aVar = this.b;
        switch (b) {
            case 0:
                to6 to6Var = s6aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    s6aVar.getMessagesController().U.l(dialog.id);
                }
                s6aVar.getMessagesStorage().a.b(new k6a(s6aVar, j2, (byte) 1));
                zl7 messagesStorage = s6aVar.getMessagesStorage();
                messagesStorage.a.b(new ck7(messagesStorage, 1, j2, (byte) 0));
                s6aVar.getNotificationCenter().k(3, new Object[0]);
                s6aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                bm.f3(new k6a(s6aVar, j, (byte) 2));
                return;
            case 2:
                px7 notificationsController = s6aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                s6aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                s6aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
