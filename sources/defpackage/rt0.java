package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rt0 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public rt0(zt0 zt0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = zt0Var;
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
                ((zt0) this.d).t0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                iw6 iw6Var = (iw6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                bm6 bm6Var = (bm6) this.n;
                long j = this.c;
                iw6Var.getMessagesController().k4((ArrayList) this.e, z2);
                iw6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    u87 u87Var = (u87) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(u87Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(u87Var.f1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            u87 u87Var2 = (u87) arrayList.get(i2);
                            u87Var2.C = u87Var;
                            u87Var2.m();
                            TLRPC.MessageAction messageAction = u87Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                u87Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                u87Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                u87Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                u87Var2.p0(null, z);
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
                    iw6Var.getNotificationCenter().k(56, Long.valueOf(j), arrayList6, bm6Var);
                    return;
                }
                return;
            case 2:
                t47 t47Var = (t47) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                v47 v47Var = (v47) this.h;
                t47Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        t47Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                v47Var.run(tLObject, tL_error);
                return;
            case 3:
                c3b c3bVar = (c3b) this.d;
                jic jicVar = (jic) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!c3bVar.e) {
                    c3b.c("NO_BALANCE");
                    jicVar.a(Boolean.FALSE, null);
                    return;
                }
                c3bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, jicVar);
                return;
            default:
                zac zacVar = (zac) this.d;
                vac vacVar = (vac) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (zacVar) {
                    arrayList2 = vacVar.b;
                    arrayList3 = vacVar.d;
                    arrayList4 = vacVar.c;
                    str = vacVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((nic) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), p9c.G0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                nic nicVar = (nic) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                p9c.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new mac(zacVar, nicVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                zacVar.K(j4, false);
                                es7.e().k(296, 1, qf6.M0(2131743585, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                es7.e().k(296, 1, qf6.M0(2131743586, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((nic) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, vacVar.e);
                    }
                }
                synchronized (zacVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public rt0(iw6 iw6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, bm6 bm6Var, long j) {
        this.d = iw6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = bm6Var;
        this.c = j;
    }

    public rt0(t47 t47Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, v47 v47Var) {
        this.d = t47Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = v47Var;
    }

    public rt0(c3b c3bVar, jic jicVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = c3bVar;
        this.e = jicVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public rt0(zac zacVar, vac vacVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = zacVar;
        this.f = vacVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
