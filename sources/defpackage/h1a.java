package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class h1a implements Runnable {
    public final byte a;
    public final o1a b;
    public final long c;

    public h1a(o1a o1aVar, long j, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                ik6 ik6Var = o1aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ik6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    o1aVar.getMessagesController().S.l(dialog.id);
                }
                o1aVar.getMessagesStorage().a.c(new h1a(o1aVar, j2, (byte) 1));
                uh7 messagesStorage = o1aVar.getMessagesStorage();
                messagesStorage.a.c(new sf7(messagesStorage, 1, j2, (byte) 0));
                o1aVar.getNotificationCenter().k(3, new Object[0]);
                o1aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                hl.d3(new h1a(o1aVar, j, (byte) 2));
                return;
            case 2:
                ls7 notificationsController = o1aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                o1aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                o1aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
