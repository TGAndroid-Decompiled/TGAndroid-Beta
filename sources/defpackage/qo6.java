package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
public final class qo6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final ap7 d;

    public qo6(ap7 ap7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = ap7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                String[] strArr = MediaController.W1;
                gl.d3(new iz0((MediaController) ap7Var, this.b, tL_error, tLObject, this.c));
                return;
            case 1:
                ce7 ce7Var = (ce7) ap7Var;
                LongSparseIntArray longSparseIntArray = ce7Var.P0;
                int i = 0;
                if (tL_error == null) {
                    TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) tLObject;
                    if (updates_difference instanceof TLRPC.TL_updates_differenceTooLong) {
                        gl.d3(new cq1(ce7Var, updates_difference, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                        TLRPC.TL_updates_state tL_updates_state = updates_difference.intermediate_state;
                        ce7Var.Y0(tL_updates_state.pts, tL_updates_state.date, tL_updates_state.qts, true);
                    }
                    ej6 ej6Var = new ej6();
                    ej6 ej6Var2 = new ej6();
                    for (int i2 = 0; i2 < updates_difference.users.size(); i2++) {
                        TLRPC.User user = updates_difference.users.get(i2);
                        ej6Var.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < updates_difference.chats.size(); i3++) {
                        TLRPC.Chat chat = updates_difference.chats.get(i3);
                        ej6Var2.k(chat.id, chat);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!updates_difference.other_updates.isEmpty()) {
                        while (i < updates_difference.other_updates.size()) {
                            TLRPC.Update update = updates_difference.other_updates.get(i);
                            if (update instanceof TL_update.TL_updateMessageID) {
                                arrayList.add((TL_update.TL_updateMessageID) update);
                                updates_difference.other_updates.remove(i);
                            } else {
                                if (ce7.V1(update) == 2) {
                                    long S1 = ce7.S1(update);
                                    int i4 = longSparseIntArray.get(S1);
                                    if (i4 == 0 && (i4 = ce7Var.getMessagesStorage().O(S1)) != 0) {
                                        longSparseIntArray.put(S1, i4);
                                    }
                                    if (i4 != 0 && ce7.T1(update) <= i4) {
                                        updates_difference.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    gl.d3(new ro6(ce7Var, updates_difference, (byte) 20));
                    ce7Var.getMessagesStorage().a.c(new qx4(ce7Var, updates_difference, arrayList, ej6Var, ej6Var2, (byte) 22));
                    return;
                }
                ce7Var.Y1 = false;
                ce7Var.getConnectionsManager().setIsUpdating(false);
                yc4.b("received: isUpdating = false");
                return;
            default:
                gl.d3(new uha((sla) ap7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
