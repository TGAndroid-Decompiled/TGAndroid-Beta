package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class t07 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final r28 d;

    public t07(r28 r28Var, int i, int i2, byte b) {
        this.a = b;
        this.d = r28Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        r28 r28Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cn.g3(new e21((MediaController) r28Var, this.b, tL_error, tLObject, this.c, (byte) 2));
                return;
            case 1:
                cq7 cq7Var = (cq7) r28Var;
                LongSparseIntArray longSparseIntArray = cq7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        cn.g3(new ys1(cq7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        cq7Var.a1(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    jv6 jv6Var = new jv6();
                    jv6 jv6Var2 = new jv6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        jv6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        jv6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (cq7.Z1(update) == 2) {
                                    long W1 = cq7.W1(update);
                                    int i4 = longSparseIntArray.get(W1);
                                    if (i4 == 0 && (i4 = cq7Var.getMessagesStorage().O(W1)) != 0) {
                                        longSparseIntArray.put(W1, i4);
                                    }
                                    if (i4 != 0 && cq7.X1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    cn.g3(new td7(cq7Var, updates_difference, (byte) 8));
                    cq7Var.getMessagesStorage().a.b(new m75(cq7Var, updates_difference, arrayList, jv6Var, jv6Var2, (byte) 23));
                    return;
                }
                cq7Var.d2 = false;
                cq7Var.getConnectionsManager().setIsUpdating(false);
                rk4.b("received: isUpdating = false");
                return;
            default:
                cn.g3(new ixa((a1b) r28Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
