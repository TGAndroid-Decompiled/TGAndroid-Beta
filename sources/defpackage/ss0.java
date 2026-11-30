package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ss0 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ss0(at0 at0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = at0Var;
        this.e = tL_error;
        this.f = twoStepVerificationActivity;
        this.h = activity;
        this.b = z;
        this.c = j;
        this.n = tLObject;
    }

    @Override
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        ArrayList arrayList5;
        switch (this.a) {
            case 0:
                ((at0) this.d).s0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                qu6 qu6Var = (qu6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                ik6 ik6Var = (ik6) this.n;
                long j = this.c;
                qu6Var.getMessagesController().j4((ArrayList) this.e, z2);
                qu6Var.getMessagesController().c4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    a77 a77Var = (a77) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) ik6Var.f(a77.B0(a77Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(a77Var.e1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            a77 a77Var2 = (a77) arrayList.get(i2);
                            a77Var2.C = a77Var;
                            a77Var2.m();
                            TLRPC.MessageAction messageAction = a77Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                a77Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                a77Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                a77Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                a77Var2.p0(null, z);
                            }
                            i2++;
                            z = true;
                        }
                        z3 = true;
                    }
                    i++;
                    z = true;
                }
                if (z3) {
                    qu6Var.getNotificationCenter().k(56, Long.valueOf(j), arrayList6, ik6Var);
                    return;
                }
                return;
            case 2:
                a37 a37Var = (a37) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                c37 c37Var = (c37) this.h;
                a37Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        a37Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                c37Var.run(tLObject, tL_error);
                return;
            case 3:
                e1b e1bVar = (e1b) this.d;
                ggc ggcVar = (ggc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!e1bVar.e) {
                    e1b.c("NO_BALANCE");
                    ggcVar.a(Boolean.FALSE, null);
                    return;
                }
                e1bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, ggcVar);
                return;
            default:
                y8c y8cVar = (y8c) this.d;
                u8c u8cVar = (u8c) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (y8cVar) {
                    arrayList2 = u8cVar.b;
                    arrayList3 = u8cVar.d;
                    arrayList4 = u8cVar.c;
                    str = u8cVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((kgc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), p7c.M0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                kgc kgcVar = (kgc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                p7c.E0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new l8c(y8cVar, kgcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                y8cVar.K(j4, false);
                                lq7.e().k(296, 1, xd6.M0(2131743593, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                lq7.e().k(296, 1, xd6.M0(2131743594, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((kgc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, u8cVar.e);
                    }
                }
                synchronized (y8cVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public ss0(qu6 qu6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, ik6 ik6Var, long j) {
        this.d = qu6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = ik6Var;
        this.c = j;
    }

    public ss0(a37 a37Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, c37 c37Var) {
        this.d = a37Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = c37Var;
    }

    public ss0(e1b e1bVar, ggc ggcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = e1bVar;
        this.e = ggcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public ss0(y8c y8cVar, u8c u8cVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = y8cVar;
        this.f = u8cVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
