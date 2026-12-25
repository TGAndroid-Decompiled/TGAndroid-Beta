package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
public final class vt6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vt6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        cq7 cq7Var = (cq7) this.b;
        long[] jArr = (long[]) this.c;
        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.d;
        int i = (int) jArr[1];
        cq7Var.getSendMessagesHelper().c0(i);
        cq7Var.getSendMessagesHelper().h0(i, false);
        v28 notificationCenter = cq7Var.getNotificationCenter();
        Integer valueOf = Integer.valueOf(i);
        Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
        Long valueOf3 = Long.valueOf(jArr[0]);
        Boolean bool = Boolean.FALSE;
        notificationCenter.k(v28.J, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
        cq7Var.getNotificationCenter().k(v28.K, Integer.valueOf(i), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
    }

    private final void b() {
        boolean z;
        cq7 cq7Var = (cq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = (ArrayList) this.c;
        jv6 jv6Var = cq7Var.b5;
        if (tLObject instanceof Vector) {
            ArrayList<T> arrayList2 = ((Vector) tLObject).objects;
            z = false;
            for (int i = 0; i < Math.min(arrayList.size(), arrayList2.size()); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (arrayList2.get(i) instanceof TL_account.RequirementToContact) {
                    TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList2.get(i);
                    if (!lvc.d((TL_account.RequirementToContact) jv6Var.f(longValue), requirementToContact)) {
                        if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                            jv6Var.k(longValue, requirementToContact);
                        } else {
                            jv6Var.l(longValue);
                        }
                        z = true;
                    }
                    TLRPC.UserFull c2 = cq7Var.c2(longValue);
                    if (c2 != null) {
                        if (lvc.a(c2, requirementToContact)) {
                            cq7Var.getMessagesStorage().p2(c2, true);
                        }
                    } else {
                        qs7 messagesStorage = cq7Var.getMessagesStorage();
                        messagesStorage.a.b(new dp6(messagesStorage, longValue, requirementToContact, (byte) 10));
                    }
                    z = true;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            cq7Var.getNotificationCenter().k(v28.o3, new Object[0]);
        }
    }

    private final void c() {
        boolean z;
        cq7 cq7Var = (cq7) this.b;
        LongSparseIntArray longSparseIntArray = (LongSparseIntArray) this.c;
        LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) this.d;
        jv6 jv6Var = cq7Var.W;
        ArrayList arrayList = cq7Var.y;
        if (longSparseIntArray != null) {
            z = false;
            for (int i = 0; i < longSparseIntArray.size(); i++) {
                long keyAt = longSparseIntArray.keyAt(i);
                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var.f(keyAt);
                if (dialog == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((TLRPC.Dialog) arrayList.get(i2)).id == keyAt) {
                            jv6Var.k(keyAt, (TLRPC.Dialog) arrayList.get(i2));
                            dialog = (TLRPC.Dialog) arrayList.get(i2);
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (dialog == null) {
                    boolean z2 = e41.a;
                    cq7Var.g0.put(keyAt, longSparseIntArray.valueAt(i));
                } else {
                    int i3 = dialog.unread_count;
                    int valueAt = longSparseIntArray.valueAt(i);
                    dialog.unread_count = valueAt;
                    boolean z3 = e41.a;
                    if (i3 != 0) {
                        if (valueAt == 0) {
                            cq7Var.t2(keyAt, 0L, null);
                            if (!z) {
                                z = cq7Var.m0();
                            }
                        }
                    } else if (!dialog.unread_mark && valueAt != 0) {
                        cq7Var.t2(keyAt, 0L, null);
                        if (!z) {
                            z = cq7Var.m0();
                        }
                    }
                }
            }
        } else {
            z = false;
        }
        if (longSparseIntArray2 != null) {
            for (int i4 = 0; i4 < longSparseIntArray2.size(); i4++) {
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var.f(longSparseIntArray2.keyAt(i4));
                if (dialog2 != null) {
                    dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i4);
                    if (cq7Var.s0.contains(Long.valueOf(dialog2.id))) {
                        cq7Var.getNotificationCenter().k(v28.g1, Long.valueOf(dialog2.id), 0L, Integer.valueOf(dialog2.unread_mentions_count));
                    }
                    if (!z) {
                        int i5 = 0;
                        while (true) {
                            ip7[] ip7VarArr = cq7Var.Q;
                            if (i5 >= ip7VarArr.length) {
                                break;
                            }
                            ip7 ip7Var = ip7VarArr[i5];
                            if (ip7Var != null && (ip7Var.g & 32) != 0) {
                                z = true;
                                break;
                            }
                            i5++;
                        }
                        if (!z) {
                            z = cq7Var.m0();
                        }
                    }
                }
            }
        }
        if (z) {
            cq7Var.n5(null);
            cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
        }
        cq7Var.getNotificationCenter().k(2, 256);
        if (longSparseIntArray != null) {
            cq7Var.getNotificationsController().J(longSparseIntArray);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt6.run():void");
    }

    public vt6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
    }
}
