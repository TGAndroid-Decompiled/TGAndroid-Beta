package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class kp6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final kp7 d;

    public kp6(kp7 kp7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = kp7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                hm.c3(new h01((MediaController) kp7Var, this.b, tL_error, tLObject, this.c));
                return;
            case 1:
                ye7 ye7Var = (ye7) kp7Var;
                LongSparseIntArray longSparseIntArray = ye7Var.P0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        hm.c3(new ar1(ye7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        ye7Var.Z0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    zj6 zj6Var = new zj6();
                    zj6 zj6Var2 = new zj6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        zj6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        zj6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (ye7.W1(update) == 2) {
                                    long T1 = ye7.T1(update);
                                    int i4 = longSparseIntArray.get(T1);
                                    if (i4 == 0 && (i4 = ye7Var.getMessagesStorage().O(T1)) != 0) {
                                        longSparseIntArray.put(T1, i4);
                                    }
                                    if (i4 != 0 && ye7.U1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    hm.c3(new mp6(ye7Var, updates_difference, (byte) 21));
                    ye7Var.getMessagesStorage().a.c(new my4(ye7Var, updates_difference, arrayList, zj6Var, zj6Var2, (byte) 22));
                    return;
                }
                ye7Var.Y1 = false;
                ye7Var.getConnectionsManager().setIsUpdating(false);
                fd4.b("received: isUpdating = false");
                return;
            default:
                hm.c3(new cia((zla) kp7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
