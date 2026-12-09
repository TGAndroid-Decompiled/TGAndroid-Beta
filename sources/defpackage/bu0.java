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
    public final byte a = 1;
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
                ((ju0) this.d).t0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                dy6 dy6Var = (dy6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                wn6 wn6Var = (wn6) this.n;
                long j = this.c;
                dy6Var.getMessagesController().k4((ArrayList) this.e, z2);
                dy6Var.getMessagesController().d4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    pa7 pa7Var = (pa7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) wn6Var.f(pa7.B0(pa7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(pa7Var.f1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            pa7 pa7Var2 = (pa7) arrayList.get(i2);
                            pa7Var2.C = pa7Var;
                            pa7Var2.m();
                            TLRPC.MessageAction messageAction = pa7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                pa7Var2.q0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                pa7Var2.m0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                pa7Var2.p0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                pa7Var2.p0(null, z);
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
                    dy6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, wn6Var);
                    return;
                }
                return;
            case 2:
                n67 n67Var = (n67) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                p67 p67Var = (p67) this.h;
                n67Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        n67Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                p67Var.run(tLObject, tL_error);
                return;
            case 3:
                s5b s5bVar = (s5b) this.d;
                zkc zkcVar = (zkc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!s5bVar.e) {
                    s5b.c("NO_BALANCE");
                    zkcVar.a(Boolean.FALSE, null);
                    return;
                }
                s5bVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, zkcVar);
                return;
            default:
                ndc ndcVar = (ndc) this.d;
                jdc jdcVar = (jdc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (ndcVar) {
                    arrayList2 = jdcVar.b;
                    arrayList3 = jdcVar.d;
                    arrayList4 = jdcVar.c;
                    str = jdcVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((dlc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), dcc.H0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                dlc dlcVar = (dlc) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                dcc.y0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new zcc(ndcVar, dlcVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                ndcVar.L(j4, false);
                                dv7.e().k(298, 1, kh6.M0(2131743534, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                dv7.e().k(298, 1, kh6.M0(2131743535, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((dlc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, jdcVar.e);
                    }
                }
                synchronized (ndcVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public bu0(dy6 dy6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, wn6 wn6Var, long j) {
        this.d = dy6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = wn6Var;
        this.c = j;
    }

    public bu0(n67 n67Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, p67 p67Var) {
        this.d = n67Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = p67Var;
    }

    public bu0(s5b s5bVar, zkc zkcVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = s5bVar;
        this.e = zkcVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public bu0(ndc ndcVar, jdc jdcVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = ndcVar;
        this.f = jdcVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
