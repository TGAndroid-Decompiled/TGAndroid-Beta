package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qt0 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public qt0(yt0 yt0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = yt0Var;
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
                ((yt0) this.d).t0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                gw6 gw6Var = (gw6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                zl6 zl6Var = (zl6) this.n;
                long j = this.c;
                gw6Var.getMessagesController().i4((ArrayList) this.e, z2);
                gw6Var.getMessagesController().b4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    s87 s87Var = (s87) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(s87Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(s87Var.e1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            s87 s87Var2 = (s87) arrayList.get(i2);
                            s87Var2.C = s87Var;
                            s87Var2.m();
                            TLRPC.MessageAction messageAction = s87Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                s87Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                s87Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                s87Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                s87Var2.p0(null, z);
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
                    gw6Var.getNotificationCenter().k(56, Long.valueOf(j), arrayList6, zl6Var);
                    return;
                }
                return;
            case 2:
                r47 r47Var = (r47) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                t47 t47Var = (t47) this.h;
                r47Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        r47Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                t47Var.run(tLObject, tL_error);
                return;
            case 3:
                b3b b3bVar = (b3b) this.d;
                iic iicVar = (iic) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!b3bVar.e) {
                    b3b.c("NO_BALANCE");
                    iicVar.a(Boolean.FALSE, null);
                    return;
                }
                b3bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, iicVar);
                return;
            default:
                yac yacVar = (yac) this.d;
                uac uacVar = (uac) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (yacVar) {
                    arrayList2 = uacVar.b;
                    arrayList3 = uacVar.d;
                    arrayList4 = uacVar.c;
                    str = uacVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((mic) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), o9c.G0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                mic micVar = (mic) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                o9c.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new lac(yacVar, micVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                yacVar.K(j4, false);
                                ds7.e().k(296, 1, of6.M0(2131743587, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                ds7.e().k(296, 1, of6.M0(2131743588, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((mic) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, uacVar.e);
                    }
                }
                synchronized (yacVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public qt0(gw6 gw6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, zl6 zl6Var, long j) {
        this.d = gw6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = zl6Var;
        this.c = j;
    }

    public qt0(r47 r47Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, t47 t47Var) {
        this.d = r47Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = t47Var;
    }

    public qt0(b3b b3bVar, iic iicVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = b3bVar;
        this.e = iicVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public qt0(yac yacVar, uac uacVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = yacVar;
        this.f = uacVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
