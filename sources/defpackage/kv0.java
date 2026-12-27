package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class kv0 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public kv0(rv0 rv0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = rv0Var;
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
                ((rv0) this.d).B0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                q57 q57Var = (q57) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                fv6 fv6Var = (fv6) this.n;
                long j = this.c;
                q57Var.getMessagesController().q4((ArrayList) this.e, z2);
                q57Var.getMessagesController().j4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    vh7 vh7Var = (vh7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(vh7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(vh7Var.i1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            vh7 vh7Var2 = (vh7) arrayList.get(i2);
                            vh7Var2.C = vh7Var;
                            vh7Var2.m();
                            TLRPC.MessageAction messageAction = vh7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                vh7Var2.r0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                vh7Var2.n0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                vh7Var2.q0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                vh7Var2.q0(null, z);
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
                    q57Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, fv6Var);
                    return;
                }
                return;
            case 2:
                yd7 yd7Var = (yd7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                ae7 ae7Var = (ae7) this.h;
                yd7Var.getClass();
                if (tL_error == null) {
                    clc clcVar = (clc) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        yd7Var.a.put(j2, clcVar);
                    }
                }
                ae7Var.run(tLObject, tL_error);
                return;
            case 3:
                sgb sgbVar = (sgb) this.d;
                jhe jheVar = (jhe) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!sgbVar.e) {
                    sgb.c("NO_BALANCE");
                    jheVar.a(Boolean.FALSE, null);
                    return;
                }
                sgbVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, jheVar);
                return;
            default:
                l9e l9eVar = (l9e) this.d;
                h9e h9eVar = (h9e) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (l9eVar) {
                    arrayList2 = h9eVar.b;
                    arrayList3 = h9eVar.d;
                    arrayList4 = h9eVar.c;
                    str = h9eVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((nhe) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), a8e.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                nhe nheVar = (nhe) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                a8e.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new x8e(l9eVar, nheVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                l9eVar.M(j4, false);
                                e38.e().k(302, 1, qo6.M0(2131743395, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                e38.e().k(302, 1, qo6.M0(2131743396, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((nhe) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, h9eVar.e);
                    }
                }
                synchronized (l9eVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public kv0(q57 q57Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, fv6 fv6Var, long j) {
        this.d = q57Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = fv6Var;
        this.c = j;
    }

    public kv0(yd7 yd7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, ae7 ae7Var) {
        this.d = yd7Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = ae7Var;
    }

    public kv0(sgb sgbVar, jhe jheVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = sgbVar;
        this.e = jheVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public kv0(l9e l9eVar, h9e h9eVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = l9eVar;
        this.f = h9eVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
