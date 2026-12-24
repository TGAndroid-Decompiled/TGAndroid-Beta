package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class i17 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final f38 d;

    public i17(f38 f38Var, int i, int i2, byte b) {
        this.a = b;
        this.d = f38Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cn.g3(new g21((MediaController) f38Var, this.b, tL_error, tLObject, this.c, (byte) 2));
                return;
            case 1:
                pq7 pq7Var = (pq7) f38Var;
                LongSparseIntArray longSparseIntArray = pq7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        cn.g3(new at1(pq7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        pq7Var.Z0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    mv6 mv6Var = new mv6();
                    mv6 mv6Var2 = new mv6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        mv6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        mv6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (pq7.Y1(update) == 2) {
                                    long V1 = pq7.V1(update);
                                    int i4 = longSparseIntArray.get(V1);
                                    if (i4 == 0 && (i4 = pq7Var.getMessagesStorage().O(V1)) != 0) {
                                        longSparseIntArray.put(V1, i4);
                                    }
                                    if (i4 != 0 && pq7.W1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    cn.g3(new fe7(pq7Var, updates_difference, (byte) 9));
                    pq7Var.getMessagesStorage().a.b(new p75(pq7Var, updates_difference, arrayList, mv6Var, mv6Var2, (byte) 23));
                    return;
                }
                pq7Var.d2 = false;
                pq7Var.getConnectionsManager().setIsUpdating(false);
                tk4.b("received: isUpdating = false");
                return;
            default:
                cn.g3(new jya((a2b) f38Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
