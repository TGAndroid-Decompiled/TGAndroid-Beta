package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class j2a implements Runnable {
    public final byte a;
    public final q2a b;
    public final long c;

    public j2a(q2a q2aVar, long j, byte b) {
        this.a = b;
        this.b = q2aVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        q2a q2aVar = this.b;
        switch (b) {
            case 0:
                gl6 gl6Var = q2aVar.getMessagesController().R;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) gl6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    q2aVar.getMessagesController().S.l(dialog.id);
                }
                q2aVar.getMessagesStorage().a.c(new j2a(q2aVar, j2, (byte) 1));
                vi7 messagesStorage = q2aVar.getMessagesStorage();
                messagesStorage.a.c(new tg7(messagesStorage, 1, j2, (byte) 0));
                q2aVar.getNotificationCenter().k(3, new Object[0]);
                q2aVar.getNotificationCenter().k(42, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                gl.d3(new j2a(q2aVar, j, (byte) 2));
                return;
            case 2:
                ot7 notificationsController = q2aVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                q2aVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                q2aVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
