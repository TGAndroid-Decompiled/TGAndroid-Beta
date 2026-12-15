package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class cu6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final qv7 d;

    public cu6(qv7 qv7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = qv7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qv7 qv7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                bm.f3(new q01((MediaController) qv7Var, this.b, tL_error, tLObject, this.c));
                return;
            case 1:
                oj7 oj7Var = (oj7) qv7Var;
                LongSparseIntArray longSparseIntArray = oj7Var.R0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        bm.f3(new ir1(oj7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        oj7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    wo6 wo6Var = new wo6();
                    wo6 wo6Var2 = new wo6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        wo6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        wo6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (oj7.V1(update) == 2) {
                                    long S1 = oj7.S1(update);
                                    int i4 = longSparseIntArray.get(S1);
                                    if (i4 == 0 && (i4 = oj7Var.getMessagesStorage().O(S1)) != 0) {
                                        longSparseIntArray.put(S1, i4);
                                    }
                                    if (i4 != 0 && oj7.T1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    bm.f3(new df7(oj7Var, updates_difference, (byte) 15));
                    oj7Var.getMessagesStorage().a.b(new o25(oj7Var, updates_difference, arrayList, wo6Var, wo6Var2, (byte) 23));
                    return;
                }
                oj7Var.a2 = false;
                oj7Var.getConnectionsManager().setIsUpdating(false);
                cg4.b("received: isUpdating = false");
                return;
            default:
                bm.f3(new uoa((tsa) qv7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
