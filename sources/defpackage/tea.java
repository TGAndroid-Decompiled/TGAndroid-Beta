package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tea implements Runnable {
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

    public tea(mj7 mj7Var, TLRPC.User user, int i, boolean z, TLRPC.UserFull userFull, ArrayList arrayList, HashMap hashMap, int i2, boolean z2) {
        this.a = (byte) 2;
        this.b = mj7Var;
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
                rga rgaVar = (rga) zg0Var;
                tr3 tr3Var = rgaVar.getMessagesStorage().a;
                ArrayList arrayList = this.c;
                boolean z = this.d;
                int i2 = this.e;
                boolean z2 = this.h;
                tr3Var.b(new tea(rgaVar, arrayList, z ? 1 : 0, i2, (TLRPC.Message) tLObject2, z2 ? 1 : 0, (TLRPC.Message) tLObject, (bb7) obj, this.s, (byte) 1));
                return;
            case 1:
                rga rgaVar2 = (rga) zg0Var;
                am7 messagesStorage = rgaVar2.getMessagesStorage();
                ArrayList arrayList2 = this.c;
                boolean z3 = this.d;
                messagesStorage.n1(arrayList2, true, false, false, 0, false, z3 ? 1 : 0, 0L);
                int i3 = this.e;
                boolean z4 = this.h;
                int i4 = this.s;
                bm.f3(new bfa(rgaVar2, i3, (TLRPC.Message) tLObject2, z4 ? 1 : 0, z3 ? 1 : 0, (TLRPC.Message) tLObject, (bb7) obj, i4));
                return;
            default:
                mj7 mj7Var = (mj7) zg0Var;
                TLRPC.User user = (TLRPC.User) tLObject2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) tLObject;
                HashMap hashMap = (HashMap) obj;
                uo6 uo6Var = mj7Var.d1;
                LongSparseIntArray longSparseIntArray = mj7Var.z0;
                long currentTimeMillis = System.currentTimeMillis() - mj7Var.k1.get(user.id, 0L);
                if (user.bot) {
                    i = 5000;
                } else {
                    i = 60000;
                }
                if (currentTimeMillis > i) {
                    mj7Var.f3(user, this.e, this.d, null);
                }
                if (userFull != null) {
                    if (uo6Var.f(user.id) == null) {
                        uo6Var.k(user.id, userFull);
                        mj7Var.l4.N(user.id);
                        e7b.v(mj7Var.currentAccount, false).N(userFull);
                        int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                        if (userFull.blocked) {
                            if (indexOfKey < 0) {
                                longSparseIntArray.put(user.id, 1);
                                mj7Var.getNotificationCenter().k(46, new Object[0]);
                            }
                        } else if (indexOfKey >= 0) {
                            longSparseIntArray.removeAt(indexOfKey);
                            mj7Var.getNotificationCenter().k(46, new Object[0]);
                        }
                    }
                    mj7Var.getNotificationCenter().k(70, Long.valueOf(user.id), userFull);
                }
                mj7Var.getNotificationCenter().k(71, Long.valueOf(user.id), this.c, hashMap, Integer.valueOf(this.s), Boolean.valueOf(this.h));
                return;
        }
    }

    public tea(rga rgaVar, ArrayList arrayList, int i, int i2, TLRPC.Message message, int i3, TLRPC.Message message2, bb7 bb7Var, int i4, byte b) {
        this.a = b;
        this.b = rgaVar;
        this.c = arrayList;
        this.d = i;
        this.e = i2;
        this.f = message;
        this.h = i3;
        this.n = message2;
        this.r = bb7Var;
        this.s = i4;
    }
}
