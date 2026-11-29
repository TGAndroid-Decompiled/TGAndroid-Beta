package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class i0a implements Runnable {
    public final byte a;
    public final p0a b;
    public final long c;

    public i0a(p0a p0aVar, long j, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                zj6 zj6Var = p0aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) zj6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    p0aVar.getMessagesController().S.l(dialog.id);
                }
                p0aVar.getMessagesStorage().a.c(new i0a(p0aVar, j2, (byte) 1));
                nh7 messagesStorage = p0aVar.getMessagesStorage();
                messagesStorage.a.c(new mf7(messagesStorage, 1, j2, (byte) 0));
                p0aVar.getNotificationCenter().k(3, new Object[0]);
                p0aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                hm.c3(new i0a(p0aVar, j, (byte) 2));
                return;
            case 2:
                nr7 notificationsController = p0aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                p0aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                p0aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
