package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
public final class in6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public in6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        boolean z;
        gj7 gj7Var = (gj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        xo6 xo6Var = gj7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof slc) {
                    slc slcVar = (slc) arrayList2.get(i);
                    if (!n6f.d((slc) xo6Var.f(longValue), slcVar)) {
                        if (slcVar != null && !(slcVar instanceof tlc)) {
                            xo6Var.k(longValue, slcVar);
                        } else {
                            xo6Var.l(longValue);
                        }
                        z = true;
                    }
                    rzc c2 = gj7Var.c2(longValue);
                    if (c2 != null) {
                        if (n6f.a(c2, slcVar)) {
                            gj7Var.getMessagesStorage().q2(c2, true);
                        }
                    } else {
                        xl7 messagesStorage = gj7Var.getMessagesStorage();
                        messagesStorage.a.b(new ti6(messagesStorage, longValue, slcVar, (byte) 12));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            gj7Var.getNotificationCenter().k(yv7.o3, new Object[0]);
        }
    }

    private final void b() {
        ze[] zeVarArr = (ze[]) this.b;
        boolean[] zArr = (boolean[]) this.c;
        e eVar = (e) this.d;
        ze zeVar = zeVarArr[0];
        if (zeVar == null) {
            return;
        }
        zeVar.setOnCancelListener(new lp1(zArr, (byte) 4));
        eVar.showDialog(zeVarArr[0]);
    }

    private final void c() {
        ((gj7) this.b).getNotificationCenter().k(yv7.O2, (zie) this.c, (yie) this.d);
    }

    private final void d() {
        boolean z;
        gj7 gj7Var = (gj7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        xo6 xo6Var = gj7Var.W;
        ArrayList arrayList = gj7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                yxb yxbVar = (yxb) xo6Var.f(keyAt);
                if (yxbVar == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((yxb) arrayList.get(i2)).id == keyAt) {
                            xo6Var.k(keyAt, (yxb) arrayList.get(i2));
                            yxbVar = (yxb) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (yxbVar == null) {
                    boolean z2 = y21.a;
                    gj7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = yxbVar.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    yxbVar.unread_count = valueAt;
                    boolean z3 = y21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            gj7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = gj7Var.m0();
                            }
                        }
                    } else if (!yxbVar.unread_mark && valueAt != 0) {
                        gj7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = gj7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                yxb yxbVar2 = (yxb) xo6Var.f(longSparseIntArray2.keyAt(i4));
                if (yxbVar2 != null) {
                    yxbVar2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (gj7Var.s0.contains(Long.valueOf(yxbVar2.id))) {
                        gj7Var.getNotificationCenter().k(yv7.g1, Long.valueOf(yxbVar2.id), 0L, Integer.valueOf(yxbVar2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            ni7[] ni7VarArr = gj7Var.Q;
                            if (i5 >= ni7VarArr.length) {
                                break;
                            }
                            ni7 ni7Var = ni7VarArr[i5];
                            if (ni7Var != null && (ni7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = gj7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            gj7Var.o5(null);
            gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
        }
        gj7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            gj7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in6.run():void");
    }

    public in6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }
}
