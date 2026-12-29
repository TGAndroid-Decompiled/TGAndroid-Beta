package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class un6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public un6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.b;
        long[] jArr = (long[]) this.c;
        nyc nycVar = (nyc) this.d;
        int i = (int) jArr[1];
        mk7Var.getSendMessagesHelper().c0(i);
        mk7Var.getSendMessagesHelper().h0(i, false);
        ex7 notificationCenter = mk7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(nycVar.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ex7.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        mk7Var.getNotificationCenter().k(ex7.K, Integer.valueOf(i), Integer.valueOf(nycVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        mk7 mk7Var = (mk7) this.b;
        TLObject tLObject = (TLObject) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        sp6 sp6Var = mk7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof koc) {
                    koc kocVar = (koc) arrayList2.get(i);
                    if (!faf.d((koc) sp6Var.f(longValue), kocVar)) {
                        if (kocVar != null && !(kocVar instanceof loc)) {
                            sp6Var.k(longValue, kocVar);
                        } else {
                            sp6Var.l(longValue);
                        }
                        z = true;
                    }
                    l2d c2 = mk7Var.c2(longValue);
                    if (c2 != null) {
                        if (faf.a(c2, kocVar)) {
                            mk7Var.getMessagesStorage().r2(c2, true);
                        }
                    } else {
                        cn7 messagesStorage = mk7Var.getMessagesStorage();
                        messagesStorage.a.b(new oj6(messagesStorage, longValue, kocVar, (byte) 12));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            mk7Var.getNotificationCenter().k(ex7.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        mk7 mk7Var = (mk7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        sp6 sp6Var = mk7Var.W;
        ArrayList arrayList = mk7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                g0c g0cVar = (g0c) sp6Var.f(keyAt);
                if (g0cVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((g0c) arrayList.get(i2)).id == keyAt) {
                            sp6Var.k(keyAt, (g0c) arrayList.get(i2));
                            g0cVar = (g0c) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (g0cVar == null) {
                    boolean z2 = z21.a;
                    mk7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = g0cVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    g0cVar.unread_count = valueAt;
                    boolean z3 = z21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            mk7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = mk7Var.m0();
                            }
                        }
                    } else if (!g0cVar.unread_mark && valueAt != 0) {
                        mk7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = mk7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                g0c g0cVar2 = (g0c) sp6Var.f(longSparseIntArray2.keyAt(i4));
                if (g0cVar2 != null) {
                    g0cVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (mk7Var.s0.contains(Long.valueOf(g0cVar2.id))) {
                        mk7Var.getNotificationCenter().k(ex7.g1, Long.valueOf(g0cVar2.id), 0L, Integer.valueOf(g0cVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            sj7[] sj7VarArr = mk7Var.Q;
                            if (i5 >= sj7VarArr.length) {
                                break;
                            }
                            sj7 sj7Var = sj7VarArr[i5];
                            if (sj7Var != null && (sj7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = mk7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            mk7Var.m5(null);
            mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
        }
        mk7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            mk7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un6.run():void");
    }
}
