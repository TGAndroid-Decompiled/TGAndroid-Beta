package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class et0 implements Runnable {
    public final byte a = 4;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public et0(mt0 mt0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = mt0Var;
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
                ((mt0) this.d).s0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                ov6 ov6Var = (ov6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                gl6 gl6Var = (gl6) this.n;
                long j = this.c;
                ov6Var.getMessagesController().j4((ArrayList) this.e, z2);
                ov6Var.getMessagesController().c4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    a87 a87Var = (a87) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(a87Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(a87Var.e1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            a87 a87Var2 = (a87) arrayList.get(i2);
                            a87Var2.C = a87Var;
                            a87Var2.m();
                            TLRPC.MessageAction messageAction = a87Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                a87Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                a87Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                a87Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                a87Var2.p0(null, z);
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
                    ov6Var.getNotificationCenter().k(56, Long.valueOf(j), arrayList6, gl6Var);
                    return;
                }
                return;
            case 2:
                z37 z37Var = (z37) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                b47 b47Var = (b47) this.h;
                z37Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        z37Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                b47Var.run(tLObject, tL_error);
                return;
            case 3:
                i2b i2bVar = (i2b) this.d;
                lhc lhcVar = (lhc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!i2bVar.e) {
                    i2b.c("NO_BALANCE");
                    lhcVar.a(Boolean.FALSE, null);
                    return;
                }
                i2bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, lhcVar);
                return;
            default:
                dac dacVar = (dac) this.d;
                z9c z9cVar = (z9c) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (dacVar) {
                    arrayList2 = z9cVar.b;
                    arrayList3 = z9cVar.d;
                    arrayList4 = z9cVar.c;
                    str = z9cVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((phc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), u8c.G0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                phc phcVar = (phc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                u8c.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new q9c(dacVar, phcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                dacVar.K(j4, false);
                                nr7.e().k(296, 1, ve6.M0(2131743593, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                nr7.e().k(296, 1, ve6.M0(2131743594, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((phc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, z9cVar.e);
                    }
                }
                synchronized (dacVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public et0(ov6 ov6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, gl6 gl6Var, long j) {
        this.d = ov6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = gl6Var;
        this.c = j;
    }

    public et0(z37 z37Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, b47 b47Var) {
        this.d = z37Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = b47Var;
    }

    public et0(i2b i2bVar, lhc lhcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = i2bVar;
        this.e = lhcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public et0(dac dacVar, z9c z9cVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = dacVar;
        this.f = z9cVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
