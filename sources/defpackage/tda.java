package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tda implements Runnable {
    public final byte a;
    public final ph0 b;
    public final ArrayList c;
    public final boolean d;
    public final int e;
    public final TLObject f;
    public final boolean h;
    public final TLObject n;
    public final Object r;
    public final int s;

    public tda(gj7 gj7Var, qzc qzcVar, int i, boolean z, rzc rzcVar, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = gj7Var;
        this.f = qzcVar;
        this.e = i;
        this.d = z;
        this.n = rzcVar;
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
        ph0 ph0Var = this.b;
        switch (b) {
            case 0:
                vfa vfaVar = (vfa) ph0Var;
                is3 is3Var = vfaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                is3Var.b(new tda(vfaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, this.s, (byte) 1));
                return;
            case 1:
                vfa vfaVar2 = (vfa) ph0Var;
                xl7 messagesStorage = vfaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.o1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                nm.h3(new fea(vfaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (xa7) obj, i4));
                return;
            default:
                gj7 gj7Var = (gj7) ph0Var;
                qzc qzcVar = (qzc) tLObject2;
                rzc rzcVar = (rzc) tLObject;
                HashMap hashMap = (HashMap) obj;
                xo6 xo6Var = gj7Var.g1;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                long currentTimeMillis = System.currentTimeMillis() - gj7Var.n1.get(qzcVar.id, 0L);
                if (qzcVar.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    gj7Var.k3(qzcVar, this.e, this.d, null);
                }
                if (rzcVar != null) {
                    if (xo6Var.f(qzcVar.id) == null) {
                        xo6Var.k(qzcVar.id, rzcVar);
                        gj7Var.o4.O(qzcVar.id);
                        o5b.v(gj7Var.currentAccount, false).N(rzcVar);
                        int indexOfKey = longSparseIntArray.indexOfKey(qzcVar.id);
                        if (rzcVar.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(qzcVar.id, 1);
                                gj7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            gj7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    gj7Var.getNotificationCenter().k(70, Long.valueOf(qzcVar.id), rzcVar);
                }
                gj7Var.getNotificationCenter().k(71, Long.valueOf(qzcVar.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public tda(vfa vfaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, xa7 xa7Var, int i4, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = xa7Var;
        this.s = i4;
    }
}
