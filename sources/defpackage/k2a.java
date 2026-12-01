package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class k2a implements Runnable {
    public final byte a;
    public final r2a b;
    public final long c;

    public k2a(r2a r2aVar, long j, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = r2aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    r2aVar.getMessagesController().S.l(dialog.id);
                }
                r2aVar.getMessagesStorage().a.c(new k2a(r2aVar, j2, (byte) 1));
                vi7 messagesStorage = r2aVar.getMessagesStorage();
                messagesStorage.a.c(new sg7(messagesStorage, 1, j2, (byte) 0));
                r2aVar.getNotificationCenter().k(3, new Object[0]);
                r2aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                gl.d3(new k2a(r2aVar, j, (byte) 2));
                return;
            case 2:
                pt7 notificationsController = r2aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                r2aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                r2aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
