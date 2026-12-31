package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class dk6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dk6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.b;
        long[] jArr = (long[]) this.c;
        v4d v4dVar = (v4d) this.d;
        int i = (int) jArr[1];
        gg7Var.getSendMessagesHelper().c0(i);
        gg7Var.getSendMessagesHelper().h0(i, false);
        ws7 notificationCenter = gg7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(v4dVar.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(ws7.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        gg7Var.getNotificationCenter().k(ws7.K, Integer.valueOf(i), Integer.valueOf(v4dVar.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        gg7 gg7Var = (gg7) this.b;
        TLObject tLObject = (TLObject) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        bm6 bm6Var = gg7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof nrc) {
                    nrc nrcVar = (nrc) arrayList2.get(i);
                    if (!iif.d((nrc) bm6Var.f(longValue), nrcVar)) {
                        if (nrcVar != null && !(nrcVar instanceof orc)) {
                            bm6Var.k(longValue, nrcVar);
                        } else {
                            bm6Var.l(longValue);
                        }
                        z = true;
                    }
                    t8d c2 = gg7Var.c2(longValue);
                    if (c2 != null) {
                        if (iif.a(c2, nrcVar)) {
                            gg7Var.getMessagesStorage().r2(c2, true);
                        }
                    } else {
                        wi7 messagesStorage = gg7Var.getMessagesStorage();
                        messagesStorage.a.b(new ag6(messagesStorage, longValue, nrcVar, (byte) 12));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            gg7Var.getNotificationCenter().k(ws7.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        gg7 gg7Var = (gg7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        bm6 bm6Var = gg7Var.W;
        ArrayList arrayList = gg7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                qub qubVar = (qub) bm6Var.f(keyAt);
                if (qubVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((qub) arrayList.get(i2)).id == keyAt) {
                            bm6Var.k(keyAt, (qub) arrayList.get(i2));
                            qubVar = (qub) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (qubVar == null) {
                    boolean z2 = n21.a;
                    gg7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = qubVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    qubVar.unread_count = valueAt;
                    boolean z3 = n21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            gg7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = gg7Var.m0();
                            }
                        }
                    } else if (!qubVar.unread_mark && valueAt != 0) {
                        gg7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = gg7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                qub qubVar2 = (qub) bm6Var.f(longSparseIntArray2.keyAt(i4));
                if (qubVar2 != null) {
                    qubVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (gg7Var.s0.contains(Long.valueOf(qubVar2.id))) {
                        gg7Var.getNotificationCenter().k(ws7.g1, Long.valueOf(qubVar2.id), 0L, Integer.valueOf(qubVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            mf7[] mf7VarArr = gg7Var.Q;
                            if (i5 >= mf7VarArr.length) {
                                break;
                            }
                            mf7 mf7Var = mf7VarArr[i5];
                            if (mf7Var != null && (mf7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = gg7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            gg7Var.m5(null);
            gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
        }
        gg7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            gg7Var.getNotificationsController().M(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk6.run():void");
    }
}
