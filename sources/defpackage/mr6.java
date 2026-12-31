package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class mr6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final ss7 d;

    public mr6(ss7 ss7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = ss7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                pm.h3(new o01((MediaController) ss7Var, this.b, jxbVar, tLObject, this.c, (byte) 2));
                return;
            case 1:
                gg7 gg7Var = (gg7) ss7Var;
                LongSparseIntArray longSparseIntArray = gg7Var.U0;
                int i = 0;
                if (jxbVar == null) {
                    utd utdVar = (utd) tLObject;
                    if (utdVar instanceof ytd) {
                        pm.h3(new rq1(gg7Var, utdVar, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (utdVar instanceof xtd) {
                        ztd ztdVar = utdVar.intermediate_state;
                        gg7Var.a1(ztdVar.pts, ztdVar.date, ztdVar.qts, true);
                    }
                    bm6 bm6Var = new bm6();
                    bm6 bm6Var2 = new bm6();
                    for (int i2 = 0; i2 < utdVar.users.size(); i2++) {
                        s8d s8dVar = utdVar.users.get(i2);
                        bm6Var.k(s8dVar.id, s8dVar);
                    }
                    for (int i3 = 0; i3 < utdVar.chats.size(); i3++) {
                        iqb iqbVar = utdVar.chats.get(i3);
                        bm6Var2.k(iqbVar.id, iqbVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!utdVar.other_updates.isEmpty()) {
                        while (i < utdVar.other_updates.size()) {
                            a2d a2dVar = utdVar.other_updates.get(i);
                            if (a2dVar instanceof v4d) {
                                arrayList.add((v4d) a2dVar);
                                utdVar.other_updates.remove(i);
                            } else {
                                if (gg7.Z1(a2dVar) == 2) {
                                    long W1 = gg7.W1(a2dVar);
                                    int i4 = longSparseIntArray.get(W1);
                                    if (i4 == 0 && (i4 = gg7Var.getMessagesStorage().Q(W1)) != 0) {
                                        longSparseIntArray.put(W1, i4);
                                    }
                                    if (i4 != 0 && gg7.X1(a2dVar) <= i4) {
                                        utdVar.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    pm.h3(new a27(gg7Var, utdVar, (byte) 6));
                    gg7Var.getMessagesStorage().a.b(new t05(gg7Var, utdVar, arrayList, bm6Var, bm6Var2, (byte) 23));
                    return;
                }
                gg7Var.d2 = false;
                gg7Var.getConnectionsManager().setIsUpdating(false);
                qe4.b("received: isUpdating = false");
                return;
            default:
                pm.h3(new aja((tla) ss7Var, jxbVar, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
