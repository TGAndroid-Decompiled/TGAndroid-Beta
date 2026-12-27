package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class una implements Runnable {
    public final byte a;
    public final ii0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public una(kq7 kq7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = kq7Var;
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
        ii0 ii0Var = this.b;
        switch (b) {
            case 0:
                wpa wpaVar = (wpa) ii0Var;
                jv3 jv3Var = wpaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                jv3Var.b(new una(wpaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (vh7) obj, this.s, (byte) 1));
                return;
            case 1:
                wpa wpaVar2 = (wpa) ii0Var;
                at7 messagesStorage = wpaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.o1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                an.h3(new goa(wpaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (vh7) obj, i4));
                return;
            default:
                kq7 kq7Var = (kq7) ii0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                fv6 fv6Var = kq7Var.g1;
                LongSparseIntArray longSparseIntArray = kq7Var.C0;
                long currentTimeMillis = System.currentTimeMillis() - kq7Var.n1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    kq7Var.k3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (fv6Var.f(user.id) == null) {
                        fv6Var.k(user.id, userFull);
                        kq7Var.o4.O(user.id);
                        sgb.v(kq7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                kq7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            kq7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    kq7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                kq7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public una(wpa wpaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, vh7 vh7Var, int i4, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = vh7Var;
        this.s = i4;
    }
}
