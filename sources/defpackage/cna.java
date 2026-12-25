package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cna implements Runnable {
    public final byte a;
    public final li0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public cna(cq7 cq7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = cq7Var;
        this.f = user;
        this.e = i;
        this.d = z;
        this.n = userFull;
        this.c = arrayList;
        this.r = hashMap;
        this.s = i2;
        this.h = z2;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        Object obj = this.r;
        TLObject tLObject = this.n;
        TLObject tLObject2 = this.f;
        li0 li0Var = this.b;
        switch (b) {
            case 0:
                epa epaVar = (epa) li0Var;
                nv3 nv3Var = epaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                nv3Var.b(new cna(epaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (qh7) obj, this.s, (byte) 1));
                return;
            case 1:
                epa epaVar2 = (epa) li0Var;
                qs7 messagesStorage = epaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.n1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                cn.g3(new ona(epaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (qh7) obj, i4));
                return;
            default:
                cq7 cq7Var = (cq7) li0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                jv6 jv6Var = cq7Var.g1;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                long currentTimeMillis = System.currentTimeMillis() - cq7Var.n1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    cq7Var.k3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (jv6Var.f(user.id) == null) {
                        jv6Var.k(user.id, userFull);
                        cq7Var.o4.N(user.id);
                        zfb.v(cq7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                cq7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            cq7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    cq7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                cq7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public cna(epa epaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, qh7 qh7Var, int i4, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = qh7Var;
        this.s = i4;
    }
}
