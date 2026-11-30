package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f8a implements Runnable {
    public final byte a;
    public final rf0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public f8a(ce7 ce7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = ce7Var;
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
        rf0 rf0Var = this.b;
        switch (b) {
            case 0:
                eaa eaaVar = (eaa) rf0Var;
                dp3 dp3Var = eaaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                dp3Var.c(new f8a(eaaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (y57) obj, this.s, (byte) 1));
                return;
            case 1:
                eaa eaaVar2 = (eaa) rf0Var;
                rg7 messagesStorage = eaaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.k1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                gl.d3(new m8a(eaaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (y57) obj, i4));
                return;
            default:
                ce7 ce7Var = (ce7) rf0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                ej6 ej6Var = ce7Var.b1;
                LongSparseIntArray longSparseIntArray = ce7Var.x0;
                long currentTimeMillis = System.currentTimeMillis() - ce7Var.i1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    ce7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (ej6Var.f(user.id) == null) {
                        ej6Var.k(user.id, userFull);
                        ce7Var.j4.M(user.id);
                        wza.v(ce7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                ce7Var.getNotificationCenter().k(44, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            ce7Var.getNotificationCenter().k(44, new Object[0]);
                        }
                    }
                    ce7Var.getNotificationCenter().k(68, Long.valueOf(user.id), userFull);
                }
                ce7Var.getNotificationCenter().k(69, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public f8a(eaa eaaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, y57 y57Var, int i4, byte b) {
        this.a = b;
        this.b = eaaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = y57Var;
        this.s = i4;
    }
}
