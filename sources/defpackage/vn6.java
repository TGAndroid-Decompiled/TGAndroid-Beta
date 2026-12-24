package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vn6(ko6 ko6Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.b = ko6Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        boolean z;
        pk7 pk7Var = (pk7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        kp6 kp6Var = pk7Var.T;
        ArrayList arrayList = pk7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) kp6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            kp6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (dialog == null) {
                    boolean z2 = l21.a;
                    pk7Var.d0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = l21.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            pk7Var.r2(keyAt, 0L, null);
                            if (!z) {
                                z = pk7Var.l0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        pk7Var.r2(keyAt, 0L, null);
                        if (!z) {
                            z = pk7Var.l0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) kp6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (pk7Var.p0.contains(Long.valueOf(dialog2.id))) {
                        pk7Var.getNotificationCenter().k(xw7.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            vj7[] vj7VarArr = pk7Var.N;
                            if (i5 >= vj7VarArr.length) {
                                break;
                            }
                            vj7 vj7Var = vj7VarArr[i5];
                            if (vj7Var != null && (vj7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = pk7Var.l0();
                        }
                    }
                }
            }
        }
        if (z) {
            pk7Var.k5(null);
            pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
        }
        pk7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            pk7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vn6.run():void");
    }

    public vn6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
