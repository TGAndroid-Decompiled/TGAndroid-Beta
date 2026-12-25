package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ov0 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ov0(vv0 vv0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = vv0Var;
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
                ((vv0) this.d).B0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                i57 i57Var = (i57) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                jv6 jv6Var = (jv6) this.n;
                long j = this.c;
                i57Var.getMessagesController().p4((ArrayList) this.e, z2);
                i57Var.getMessagesController().i4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    qh7 qh7Var = (qh7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(qh7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(qh7Var.i1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            qh7 qh7Var2 = (qh7) arrayList.get(i2);
                            qh7Var2.C = qh7Var;
                            qh7Var2.m();
                            TLRPC.MessageAction messageAction = qh7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                qh7Var2.r0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                qh7Var2.n0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                qh7Var2.q0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                qh7Var2.q0(null, z);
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
                    i57Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, jv6Var);
                    return;
                }
                return;
            case 2:
                qd7 qd7Var = (qd7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                sd7 sd7Var = (sd7) this.h;
                qd7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        qd7Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                sd7Var.run(tLObject, tL_error);
                return;
            case 3:
                zfb zfbVar = (zfb) this.d;
                vwc vwcVar = (vwc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!zfbVar.e) {
                    zfb.c("NO_BALANCE");
                    vwcVar.a(Boolean.FALSE, null);
                    return;
                }
                zfbVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, vwcVar);
                return;
            default:
                yoc yocVar = (yoc) this.d;
                uoc uocVar = (uoc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (yocVar) {
                    arrayList2 = uocVar.b;
                    arrayList3 = uocVar.d;
                    arrayList4 = uocVar.c;
                    str = uocVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((zwc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), onc.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                zwc zwcVar = (zwc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                onc.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new koc(yocVar, zwcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                yocVar.L(j4, false);
                                v28.e().k(302, 1, uo6.M0(2131743395, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                v28.e().k(302, 1, uo6.M0(2131743396, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((zwc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, uocVar.e);
                    }
                }
                synchronized (yocVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public ov0(i57 i57Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, jv6 jv6Var, long j) {
        this.d = i57Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = jv6Var;
        this.c = j;
    }

    public ov0(qd7 qd7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, sd7 sd7Var) {
        this.d = qd7Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = sd7Var;
    }

    public ov0(zfb zfbVar, vwc vwcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = zfbVar;
        this.e = vwcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public ov0(yoc yocVar, uoc uocVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = yocVar;
        this.f = uocVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
