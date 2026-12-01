package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class qq6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final kr7 d;

    public qq6(kr7 kr7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = kr7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                gl.d3(new tz0((MediaController) kr7Var, this.b, tL_error, tLObject, this.c));
                return;
            case 1:
                fg7 fg7Var = (fg7) kr7Var;
                LongSparseIntArray longSparseIntArray = fg7Var.P0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        gl.d3(new oq1(fg7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        fg7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    fl6 fl6Var = new fl6();
                    fl6 fl6Var2 = new fl6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        fl6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        fl6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (fg7.V1(update) == 2) {
                                    long S1 = fg7.S1(update);
                                    int i4 = longSparseIntArray.get(S1);
                                    if (i4 == 0 && (i4 = fg7Var.getMessagesStorage().O(S1)) != 0) {
                                        longSparseIntArray.put(S1, i4);
                                    }
                                    if (i4 != 0 && fg7.T1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    gl.d3(new sq6(fg7Var, updates_difference, (byte) 20));
                    fg7Var.getMessagesStorage().a.c(new hz4(fg7Var, updates_difference, arrayList, fl6Var, fl6Var2, (byte) 22));
                    return;
                }
                fg7Var.Y1 = false;
                fg7Var.getConnectionsManager().setIsUpdating(false);
                zd4.b("received: isUpdating = false");
                return;
            default:
                gl.d3(new hka((foa) kr7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
