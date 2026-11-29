package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tt0 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public tt0(au0 au0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = au0Var;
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
                ((au0) this.d).t0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                iu6 iu6Var = (iu6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                zj6 zj6Var = (zj6) this.n;
                long j = this.c;
                iu6Var.getMessagesController().k4((ArrayList) this.e, z2);
                iu6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    s67 s67Var = (s67) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) zj6Var.f(s67.B0(s67Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(s67Var.e1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            s67 s67Var2 = (s67) arrayList.get(i2);
                            s67Var2.C = s67Var;
                            s67Var2.m();
                            TLRPC.MessageAction messageAction = s67Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                s67Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                s67Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                s67Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                s67Var2.p0(null, z);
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
                    iu6Var.getNotificationCenter().k(56, Long.valueOf(j), arrayList6, zj6Var);
                    return;
                }
                return;
            case 2:
                s27 s27Var = (s27) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                u27 u27Var = (u27) this.h;
                s27Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        s27Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                u27Var.run(tLObject, tL_error);
                return;
            case 3:
                e0b e0bVar = (e0b) this.d;
                kfc kfcVar = (kfc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!e0bVar.e) {
                    e0b.c("NO_BALANCE");
                    kfcVar.a(Boolean.FALSE, null);
                    return;
                }
                e0bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, kfcVar);
                return;
            default:
                b8c b8cVar = (b8c) this.d;
                x7c x7cVar = (x7c) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (b8cVar) {
                    arrayList2 = x7cVar.b;
                    arrayList3 = x7cVar.d;
                    arrayList4 = x7cVar.c;
                    str = x7cVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((ofc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), s6c.M0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                ofc ofcVar = (ofc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                s6c.E0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new o7c(b8cVar, ofcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                b8cVar.K(j4, false);
                                op7.e().k(296, 1, nd6.M0(2131743569, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                op7.e().k(296, 1, nd6.M0(2131743570, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((ofc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, x7cVar.e);
                    }
                }
                synchronized (b8cVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public tt0(iu6 iu6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, zj6 zj6Var, long j) {
        this.d = iu6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = zj6Var;
        this.c = j;
    }

    public tt0(s27 s27Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, u27 u27Var) {
        this.d = s27Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = u27Var;
    }

    public tt0(e0b e0bVar, kfc kfcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = e0bVar;
        this.e = kfcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public tt0(b8c b8cVar, x7c x7cVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = b8cVar;
        this.f = x7cVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
