package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bu0 implements Runnable {
    public final byte a = 2;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bu0(ju0 ju0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = ju0Var;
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
                ((ju0) this.d).u0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                rx6 rx6Var = (rx6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                vn6 vn6Var = (vn6) this.n;
                long j = this.c;
                rx6Var.getMessagesController().k4((ArrayList) this.e, z2);
                rx6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    ca7 ca7Var = (ca7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) vn6Var.f(ca7.B0(ca7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(ca7Var.f1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            ca7 ca7Var2 = (ca7) arrayList.get(i2);
                            ca7Var2.C = ca7Var;
                            ca7Var2.m();
                            TLRPC.MessageAction messageAction = ca7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                ca7Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                ca7Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                ca7Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                ca7Var2.p0(null, z);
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
                    rx6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, vn6Var);
                    return;
                }
                return;
            case 2:
                b67 b67Var = (b67) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                d67 d67Var = (d67) this.h;
                b67Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        b67Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                d67Var.run(tLObject, tL_error);
                return;
            case 3:
                o5b o5bVar = (o5b) this.d;
                qkc qkcVar = (qkc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!o5bVar.e) {
                    o5b.c("NO_BALANCE");
                    qkcVar.a(Boolean.FALSE, null);
                    return;
                }
                o5bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, qkcVar);
                return;
            default:
                hdc hdcVar = (hdc) this.d;
                ddc ddcVar = (ddc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (hdcVar) {
                    arrayList2 = ddcVar.b;
                    arrayList3 = ddcVar.d;
                    arrayList4 = ddcVar.c;
                    str = ddcVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((ukc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), xbc.H0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                ukc ukcVar = (ukc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                xbc.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new tcc(hdcVar, ukcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                hdcVar.L(j4, false);
                                ru7.e().k(298, 1, jh6.M0(2131743520, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                ru7.e().k(298, 1, jh6.M0(2131743521, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((ukc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, ddcVar.e);
                    }
                }
                synchronized (hdcVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public bu0(rx6 rx6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, vn6 vn6Var, long j) {
        this.d = rx6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = vn6Var;
        this.c = j;
    }

    public bu0(b67 b67Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, d67 d67Var) {
        this.d = b67Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = d67Var;
    }

    public bu0(o5b o5bVar, qkc qkcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = o5bVar;
        this.e = qkcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public bu0(hdc hdcVar, ddc ddcVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = hdcVar;
        this.f = ddcVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
