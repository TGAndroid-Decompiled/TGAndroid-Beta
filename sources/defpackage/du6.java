package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class du6 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final uv7 d;

    public du6(uv7 uv7Var, int i, int i2, byte b) {
        this.a = b;
        this.d = uv7Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                nm.h3(new y01((MediaController) uv7Var, this.b, tL_error, tLObject, this.c, (byte) 2));
                return;
            case 1:
                gj7 gj7Var = (gj7) uv7Var;
                LongSparseIntArray longSparseIntArray = gj7Var.U0;
                int i = 0;
                if (tL_error == null) {
                    fid fidVar = (fid) tLObject;
                    if (fidVar instanceof jid) {
                        nm.h3(new ir1(gj7Var, fidVar, this.b, this.c, (byte) 7));
                        return;
                    }
                    if (fidVar instanceof iid) {
                        kid kidVar = fidVar.intermediate_state;
                        gj7Var.a1(kidVar.pts, kidVar.date, kidVar.qts, true);
                    }
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i2 = 0; i2 < fidVar.users.size(); i2++) {
                        qzc qzcVar = fidVar.users.get(i2);
                        xo6Var.k(qzcVar.id, qzcVar);
                    }
                    for (int i3 = 0; i3 < fidVar.chats.size(); i3++) {
                        tub tubVar = fidVar.chats.get(i3);
                        xo6Var2.k(tubVar.id, tubVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    if (!fidVar.other_updates.isEmpty()) {
                        while (i < fidVar.other_updates.size()) {
                            zsc zscVar = fidVar.other_updates.get(i);
                            if (zscVar instanceof uvc) {
                                arrayList.add((uvc) zscVar);
                                fidVar.other_updates.remove(i);
                            } else {
                                if (gj7.Z1(zscVar) == 2) {
                                    long W1 = gj7.W1(zscVar);
                                    int i4 = longSparseIntArray.get(W1);
                                    if (i4 == 0 && (i4 = gj7Var.getMessagesStorage().P(W1)) != 0) {
                                        longSparseIntArray.put(W1, i4);
                                    }
                                    if (i4 != 0 && gj7.X1(zscVar) <= i4) {
                                        fidVar.other_updates.remove(i);
                                    }
                                }
                                i++;
                            }
                            i--;
                            i++;
                        }
                    }
                    nm.h3(new d77(gj7Var, fidVar, (byte) 3));
                    gj7Var.getMessagesStorage().a.b(new i35(gj7Var, fidVar, arrayList, xo6Var, xo6Var2, (byte) 23));
                    return;
                }
                gj7Var.d2 = false;
                gj7Var.getConnectionsManager().setIsUpdating(false);
                tg4.b("received: isUpdating = false");
                return;
            default:
                nm.h3(new rna((uqa) uv7Var, tL_error, this.b, this.c, tLObject, (byte) 0));
                return;
        }
    }
}
