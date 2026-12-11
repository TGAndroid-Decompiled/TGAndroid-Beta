package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lda implements Runnable {
    public final byte a;
    public final zg0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public lda(li7 li7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = li7Var;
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
        zg0 zg0Var = this.b;
        switch (b) {
            case 0:
                ifa ifaVar = (ifa) zg0Var;
                cr3 cr3Var = ifaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                cr3Var.b(new lda(ifaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (ca7) obj, this.s, (byte) 1));
                return;
            case 1:
                ifa ifaVar2 = (ifa) zg0Var;
                zk7 messagesStorage = ifaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.l1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                am.f3(new sda(ifaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (ca7) obj, i4));
                return;
            default:
                li7 li7Var = (li7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                vn6 vn6Var = li7Var.d1;
                LongSparseIntArray longSparseIntArray = li7Var.z0;
                long currentTimeMillis = System.currentTimeMillis() - li7Var.k1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    li7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (vn6Var.f(user.id) == null) {
                        vn6Var.k(user.id, userFull);
                        li7Var.l4.N(user.id);
                        o5b.v(li7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                li7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            li7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    li7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                li7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public lda(ifa ifaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, ca7 ca7Var, int i4, byte b) {
        this.a = b;
        this.b = ifaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = ca7Var;
        this.s = i4;
    }
}
