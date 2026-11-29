package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m8a implements Runnable {
    public final byte a;
    public final rg0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public m8a(ye7 ye7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ye7Var;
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
        rg0 rg0Var = this.b;
        switch (b) {
            case 0:
                jaa jaaVar = (jaa) rg0Var;
                aq3 aq3Var = jaaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                aq3Var.c(new m8a(jaaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (s67) obj, this.s, (byte) 1));
                return;
            case 1:
                jaa jaaVar2 = (jaa) rg0Var;
                nh7 messagesStorage = jaaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.k1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                hm.c3(new t8a(jaaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (s67) obj, i4));
                return;
            default:
                ye7 ye7Var = (ye7) rg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                zj6 zj6Var = ye7Var.b1;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                long currentTimeMillis = System.currentTimeMillis() - ye7Var.i1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    ye7Var.g3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (zj6Var.f(user.id) == null) {
                        zj6Var.k(user.id, userFull);
                        ye7Var.j4.M(user.id);
                        e0b.v(ye7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ye7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ye7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ye7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ye7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public m8a(jaa jaaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, s67 s67Var, int i4, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = s67Var;
        this.s = i4;
    }
}
