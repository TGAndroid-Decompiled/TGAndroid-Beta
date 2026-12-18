package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qma implements Runnable {
    public final byte a;
    public final kh0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public qma(ep7 ep7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ep7Var;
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
        kh0 kh0Var = this.b;
        switch (b) {
            case 0:
                noa noaVar = (noa) kh0Var;
                iu3 iu3Var = noaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                iu3Var.b(new qma(noaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (ug7) obj, this.s, (byte) 1));
                return;
            case 1:
                noa noaVar2 = (noa) kh0Var;
                sr7 messagesStorage = noaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.n1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                cm.f3(new xma(noaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (ug7) obj, i4));
                return;
            default:
                ep7 ep7Var = (ep7) kh0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                cu6 cu6Var = ep7Var.g1;
                LongSparseIntArray longSparseIntArray = ep7Var.C0;
                long currentTimeMillis = System.currentTimeMillis() - ep7Var.n1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    ep7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (cu6Var.f(user.id) == null) {
                        cu6Var.k(user.id, userFull);
                        ep7Var.o4.N(user.id);
                        afb.v(ep7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ep7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ep7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    ep7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                ep7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public qma(noa noaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, ug7 ug7Var, int i4, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = ug7Var;
        this.s = i4;
    }
}
