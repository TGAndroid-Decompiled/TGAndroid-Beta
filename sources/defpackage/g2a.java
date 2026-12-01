package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class g2a implements Runnable {
    public final byte a;
    public final n2a b;
    public final long c;

    public g2a(n2a n2aVar, long j, byte b) {
        this.a = b;
        this.b = n2aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        n2a n2aVar = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = n2aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    n2aVar.getMessagesController().S.l(dialog.id);
                }
                n2aVar.getMessagesStorage().a.c(new g2a(n2aVar, j2, (byte) 1));
                ui7 messagesStorage = n2aVar.getMessagesStorage();
                messagesStorage.a.c(new sg7(messagesStorage, 1, j2, (byte) 0));
                n2aVar.getNotificationCenter().k(3, new Object[0]);
                n2aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                gl.d3(new g2a(n2aVar, j, (byte) 2));
                return;
            case 2:
                lt7 notificationsController = n2aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                n2aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                n2aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
