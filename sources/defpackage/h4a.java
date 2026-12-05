package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class h4a implements Runnable {
    public final byte a;
    public final p4a b;
    public final long c;

    public h4a(p4a p4aVar, long j, byte b) {
        this.a = b;
        this.b = p4aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p4a p4aVar = this.b;
        switch (b) {
            case 0:
                lm6 lm6Var = p4aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p4aVar.getMessagesController().U.l(dialog.id);
                }
                p4aVar.getMessagesStorage().a.b(new h4a(p4aVar, j2, (byte) 1));
                ak7 messagesStorage = p4aVar.getMessagesStorage();
                messagesStorage.a.b(new bi7(messagesStorage, 1, j2, (byte) 0));
                p4aVar.getNotificationCenter().k(3, new Object[0]);
                p4aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                pl.e3(new h4a(p4aVar, j, (byte) 2));
                return;
            case 2:
                qv7 notificationsController = p4aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p4aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                p4aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
