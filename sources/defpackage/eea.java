package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class eea implements Runnable {
    public final byte a;
    public final lea b;
    public final long c;

    public eea(lea leaVar, long j, byte b) {
        this.a = b;
        this.b = leaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lea leaVar = this.b;
        switch (b) {
            case 0:
                cu6 cu6Var = leaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) cu6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    leaVar.getMessagesController().X.l(dialog.id);
                }
                leaVar.getMessagesStorage().a.b(new eea(leaVar, j2, (byte) 1));
                sr7 messagesStorage = leaVar.getMessagesStorage();
                messagesStorage.a.b(new vp7(messagesStorage, 1, j2, (byte) 0));
                leaVar.getNotificationCenter().k(3, new Object[0]);
                leaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                cm.f3(new eea(leaVar, j, (byte) 2));
                return;
            case 2:
                t38 notificationsController = leaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                leaVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                leaVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
