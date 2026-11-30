package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class a0a implements Runnable {
    public final byte a;
    public final h0a b;
    public final long c;

    public a0a(h0a h0aVar, long j, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                ej6 ej6Var = h0aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) ej6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    h0aVar.getMessagesController().S.l(dialog.id);
                }
                h0aVar.getMessagesStorage().a.c(new a0a(h0aVar, j2, (byte) 1));
                rg7 messagesStorage = h0aVar.getMessagesStorage();
                messagesStorage.a.c(new qe7(messagesStorage, 1, j2, (byte) 0));
                h0aVar.getNotificationCenter().k(3, new Object[0]);
                h0aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                gl.d3(new a0a(h0aVar, j, (byte) 2));
                return;
            case 2:
                dr7 notificationsController = h0aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                h0aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                h0aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
