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
    public final byte a = 2;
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
                sw6 sw6Var = (sw6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                lm6 lm6Var = (lm6) this.n;
                long j = this.c;
                sw6Var.getMessagesController().k4((ArrayList) this.e, z2);
                sw6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    e97 e97Var = (e97) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(e97Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(e97Var.f1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            e97 e97Var2 = (e97) arrayList.get(i2);
                            e97Var2.C = e97Var;
                            e97Var2.m();
                            TLRPC.MessageAction messageAction = e97Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                e97Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                e97Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                e97Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                e97Var2.p0(null, z);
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
                    sw6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, lm6Var);
                    return;
                }
                return;
            case 2:
                d57 d57Var = (d57) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                f57 f57Var = (f57) this.h;
                d57Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        d57Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                f57Var.run(tLObject, tL_error);
                return;
            case 3:
                o4b o4bVar = (o4b) this.d;
                yjc yjcVar = (yjc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!o4bVar.e) {
                    o4b.c("NO_BALANCE");
                    yjcVar.a(Boolean.FALSE, null);
                    return;
                }
                o4bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, yjcVar);
                return;
            default:
                ncc nccVar = (ncc) this.d;
                jcc jccVar = (jcc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (nccVar) {
                    arrayList2 = jccVar.b;
                    arrayList3 = jccVar.d;
                    arrayList4 = jccVar.c;
                    str = jccVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((ckc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), dbc.H0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                ckc ckcVar = (ckc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                dbc.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new zbc(nccVar, ckcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                nccVar.L(j4, false);
                                rt7.e().k(298, 1, ag6.M0(2131743542, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                rt7.e().k(298, 1, ag6.M0(2131743543, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((ckc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, jccVar.e);
                    }
                }
                synchronized (nccVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public rt0(sw6 sw6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, lm6 lm6Var, long j) {
        this.d = sw6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = lm6Var;
        this.c = j;
    }

    public rt0(d57 d57Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, f57 f57Var) {
        this.d = d57Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = f57Var;
    }

    public rt0(o4b o4bVar, yjc yjcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = o4bVar;
        this.e = yjcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public rt0(ncc nccVar, jcc jccVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = nccVar;
        this.f = jccVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
