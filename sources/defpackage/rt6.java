package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class rt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rt6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }

    private final void a() {
        ((kq7) this.b).getNotificationCenter().k(e38.O2, (nrd) this.c, (mrd) this.d);
    }

    private final void b() {
        boolean z;
        kq7 kq7Var = (kq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        fv6 fv6Var = kq7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!zfe.d((TL_account.RequirementToContact) fv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            fv6Var.k(longValue, requirementToContact);
                        } else {
                            fv6Var.l(longValue);
                        }
                        z = true;
                    }
                    TLRPC.UserFull c2 = kq7Var.c2(longValue);
                    if (c2 != null) {
                        if (zfe.a(c2, requirementToContact)) {
                            kq7Var.getMessagesStorage().q2(c2, true);
                        }
                    } else {
                        at7 messagesStorage = kq7Var.getMessagesStorage();
                        messagesStorage.a.b(new zo6(messagesStorage, longValue, requirementToContact, (byte) 10));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            kq7Var.getNotificationCenter().k(e38.o3, new Object[0]);
        }
    }

    private final void c() {
        df[] dfVarArr = (df[]) this.b;
        boolean[] zArr = (boolean[]) this.c;
        e eVar = (e) this.d;
        df dfVar = dfVarArr[0];
        if (dfVar == null) {
            return;
        }
        dfVar.setOnCancelListener(new wq1(zArr, (byte) 4));
        eVar.showDialog(dfVarArr[0]);
    }

    private final void d() {
        boolean z;
        kq7 kq7Var = (kq7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        fv6 fv6Var = kq7Var.W;
        ArrayList arrayList = kq7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) fv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            fv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (dialog == null) {
                    boolean z2 = a41.a;
                    kq7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = a41.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            kq7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = kq7Var.m0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        kq7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = kq7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) fv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (kq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        kq7Var.getNotificationCenter().k(e38.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            qp7[] qp7VarArr = kq7Var.Q;
                            if (i5 >= qp7VarArr.length) {
                                break;
                            }
                            qp7 qp7Var = qp7VarArr[i5];
                            if (qp7Var != null && (qp7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = kq7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            kq7Var.o5(null);
            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
        }
        kq7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            kq7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rt6.run():void");
    }

    public rt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
