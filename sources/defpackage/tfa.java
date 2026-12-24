package defpackage;

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
public final class tfa implements Runnable {
    public final byte a;
    public final bga b;
    public final long c;

    public tfa(bga bgaVar, long j, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        bga bgaVar = this.b;
        switch (b) {
            case 0:
                mv6 mv6Var = bgaVar.getMessagesController().W;
                long j2 = this.c;
                TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var.f(j2);
                if (dialog != null) {
                    dialog.unread_count = 0;
                    bgaVar.getMessagesController().X.l(dialog.id);
                }
                bgaVar.getMessagesStorage().a.b(new tfa(bgaVar, j2, (byte) 1));
                et7 messagesStorage = bgaVar.getMessagesStorage();
                messagesStorage.a.b(new hr7(messagesStorage, 1, j2, (byte) 0));
                bgaVar.getNotificationCenter().k(3, new Object[0]);
                bgaVar.getNotificationCenter().k(44, Long.valueOf(j2), Boolean.FALSE, null);
                return;
            case 1:
                cn.g3(new tfa(bgaVar, j, (byte) 2));
                return;
            case 2:
                h58 notificationsController = bgaVar.getNotificationsController();
                long j3 = this.c;
                notificationsController.L(null, j3, 0, Integer.MAX_VALUE, false);
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray(1);
                longSparseIntArray.put(j3, 0);
                bgaVar.getNotificationsController().J(longSparseIntArray);
                return;
            default:
                bgaVar.getMessagesController().V(0, j, false);
                return;
        }
    }
}
