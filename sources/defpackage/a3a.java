package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class a3a implements Runnable {
    public final byte a;
    public final h3a b;
    public final long c;

    public a3a(h3a h3aVar, long j, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                am6 am6Var = h3aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) am6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    h3aVar.getMessagesController().S.l(dialog.id);
                }
                h3aVar.getMessagesStorage().a.c(new a3a(h3aVar, j2, (byte) 1));
                pj7 messagesStorage = h3aVar.getMessagesStorage();
                messagesStorage.a.c(new mh7(messagesStorage, 1, j2, (byte) 0));
                h3aVar.getNotificationCenter().k(3, new Object[0]);
                h3aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                ol.d3(new a3a(h3aVar, j, (byte) 2));
                return;
            case 2:
                fu7 notificationsController = h3aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                h3aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                h3aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
