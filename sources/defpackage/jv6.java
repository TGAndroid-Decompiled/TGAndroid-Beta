package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jv6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final ax7 d;

    public jv6(ax7 ax7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = ax7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ax7 ax7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                nm.h3(new z01((MediaController) ax7Var, this.b, tL_error, tLObject, this.c, (byte) 2));
                return;
            case 1:
                mk7 mk7Var = (mk7) ax7Var;
                LongSparseIntArray longSparseIntArray = mk7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    zkd zkdVar = (zkd) tLObject;
                    if (zkdVar instanceof dld) {
                        nm.h3(new kr1(mk7Var, zkdVar, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (zkdVar instanceof cld) {
                        eld eldVar = zkdVar.intermediate_state;
                        mk7Var.a1(eldVar.pts, eldVar.date, eldVar.qts, true);
                    }
                    sp6 sp6Var = new sp6();
                    sp6 sp6Var2 = new sp6();
                    for (int i2 = 0; i2 < zkdVar.users.size(); i2++) {
                        k2d k2dVar = zkdVar.users.get(i2);
                        sp6Var.k(k2dVar.id, k2dVar);
                    }
                    for (int i3 = 0; i3 < zkdVar.chats.size(); i3++) {
                        bxb bxbVar = zkdVar.chats.get(i3);
                        sp6Var2.k(bxbVar.id, bxbVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!zkdVar.other_updates.isEmpty()) {
                        while (i < zkdVar.other_updates.size()) {
                            rvc rvcVar = zkdVar.other_updates.get(i);
                            if (rvcVar instanceof nyc) {
                                arrayList.add((nyc) rvcVar);
                                zkdVar.other_updates.remove(i);
                            } else {
                                if (mk7.Z1(rvcVar) == 2) {
                                    long W1 = mk7.W1(rvcVar);
                                    int i4 = longSparseIntArray.get(W1);
                                    if (i4 == 0 && (i4 = mk7Var.getMessagesStorage().Q(W1)) != 0) {
                                        longSparseIntArray.put(W1, i4);
                                    }
                                    if (i4 != 0 && mk7.X1(rvcVar) <= i4) {
                                        zkdVar.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    nm.h3(new y57(mk7Var, zkdVar, (byte) 6));
                    mk7Var.getMessagesStorage().a.b(new j35(mk7Var, zkdVar, arrayList, sp6Var, sp6Var2, (byte) 23));
                    return;
                }
                mk7Var.d2 = false;
                mk7Var.getConnectionsManager().setIsUpdating(false);
                ug4.b("received: isUpdating = false");
                return;
            default:
                nm.h3(new mpa((nsa) ax7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
