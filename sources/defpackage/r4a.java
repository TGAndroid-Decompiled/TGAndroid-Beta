package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class r4a implements Runnable {
    public final byte a;
    public final z4a b;
    public final long c;

    public r4a(z4a z4aVar, long j, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                qm6 qm6Var = z4aVar.getMessagesController().T;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) qm6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    z4aVar.getMessagesController().U.l(dialog.id);
                }
                z4aVar.getMessagesStorage().a.b(new r4a(z4aVar, j2, (byte) 1));
                gk7 messagesStorage = z4aVar.getMessagesStorage();
                messagesStorage.a.b(new hi7(messagesStorage, 1, j2, (byte) 0));
                z4aVar.getNotificationCenter().k(3, new Object[0]);
                z4aVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                ul.e3(new r4a(z4aVar, j, (byte) 2));
                return;
            case 2:
                xv7 notificationsController = z4aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                z4aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                z4aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
