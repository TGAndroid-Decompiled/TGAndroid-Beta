package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
public final class j9a implements Runnable {
    public final byte a;
    public final jh0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public j9a(gg7 gg7Var, s8d s8dVar, int i, boolean z, t8d t8dVar, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = gg7Var;
        this.f = s8dVar;
        this.e = i;
        this.d = z;
        this.n = t8dVar;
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
        jh0 jh0Var = this.b;
        switch (b) {
            case 0:
                hba hbaVar = (hba) jh0Var;
                tq3 tq3Var = hbaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                tq3Var.b(new j9a(hbaVar, arrayList, z ? 1 : 0, i2, (fac) tLObject2, z2 ? 1 : 0, (fac) tLObject, (z77) obj, this.s, (byte) 1));
                return;
            case 1:
                hba hbaVar2 = (hba) jh0Var;
                wi7 messagesStorage = hbaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.p1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                pm.h3(new t9a(hbaVar2, i3, (fac) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (fac) tLObject, (z77) obj, i4));
                return;
            default:
                gg7 gg7Var = (gg7) jh0Var;
                s8d s8dVar = (s8d) tLObject2;
                t8d t8dVar = (t8d) tLObject;
                HashMap hashMap = (HashMap) obj;
                bm6 bm6Var = gg7Var.g1;
                LongSparseIntArray longSparseIntArray = gg7Var.C0;
                long currentTimeMillis = System.currentTimeMillis() - gg7Var.n1.get(s8dVar.id, 0L);
                if (s8dVar.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    gg7Var.i3(s8dVar, this.e, this.d, null);
                }
                if (t8dVar != null) {
                    if (bm6Var.f(s8dVar.id) == null) {
                        bm6Var.k(s8dVar.id, t8dVar);
                        gg7Var.o4.X(s8dVar.id);
                        l0b.v(gg7Var.currentAccount, false).N(t8dVar);
                        int indexOfKey = longSparseIntArray.indexOfKey(s8dVar.id);
                        if (t8dVar.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(s8dVar.id, 1);
                                gg7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            gg7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    gg7Var.getNotificationCenter().k(70, Long.valueOf(s8dVar.id), t8dVar);
                }
                gg7Var.getNotificationCenter().k(71, Long.valueOf(s8dVar.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public j9a(hba hbaVar, ArrayList arrayList, int i, int i2, fac facVar, int i3, fac facVar2, z77 z77Var, int i4, byte b) {
        this.a = b;
        this.b = hbaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = facVar;
        this.h = i3;
        this.n = facVar2;
        this.r = z77Var;
        this.s = i4;
    }
}
