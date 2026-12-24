package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class dv6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final tw7 d;

    public dv6(tw7 tw7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = tw7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                bm.g3(new n01((MediaController) tw7Var, this.b, tL_error, tLObject, this.c, (byte) 2));
                return;
            case 1:
                pk7 pk7Var = (pk7) tw7Var;
                LongSparseIntArray longSparseIntArray = pk7Var.R0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        bm.g3(new cr1(pk7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        pk7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    kp6 kp6Var = new kp6();
                    kp6 kp6Var2 = new kp6();
                    for (int i = 0; i < updates_difference.users.size(); i++) {
                        TLRPC.User user = updates_difference.users.get(i);
                        kp6Var.k(user.id, user);
                    }
                    for (int i2 = 0; i2 < updates_difference.chats.size(); i2++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i2);
                        kp6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        int i3 = 0;
                        while (i3 < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i3);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i3);
                            } else {
                                if (pk7.X1(update) == 2) {
                                    long U1 = pk7.U1(update);
                                    int i4 = longSparseIntArray.get(U1);
                                    if (i4 == 0 && (i4 = pk7Var.getMessagesStorage().O(U1)) != 0) {
                                        longSparseIntArray.put(U1, i4);
                                    }
                                    if (i4 != 0 && pk7.V1(update) <= i4) {
                                        updates_difference.other_updates.remove(i3);
                                    }
                                }
                                i3++;
                            }
                            i3--;
                            i3++;
                        }
                    }
                    bm.g3(new uf7(pk7Var, updates_difference, (byte) 0));
                    pk7Var.getMessagesStorage().a.b(new n25(pk7Var, updates_difference, arrayList, kp6Var, kp6Var2, (byte) 23));
                    return;
                }
                pk7Var.a2 = false;
                pk7Var.getConnectionsManager().setIsUpdating(false);
                zf4.b("received: isUpdating = false");
                return;
            default:
                bm.g3(new sqa((kua) tw7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
