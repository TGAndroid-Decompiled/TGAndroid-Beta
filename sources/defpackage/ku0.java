package defpackage;

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ku0 implements Runnable {
    public final byte a = 3;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public ku0(ru0 ru0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = ru0Var;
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
                ((ru0) this.d).B0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                zz6 zz6Var = (zz6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                sp6 sp6Var = (sp6) this.n;
                long j = this.c;
                zz6Var.getMessagesController().o4((ArrayList) this.e, z2);
                zz6Var.getMessagesController().h4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    dc7 dc7Var = (dc7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(dc7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(dc7Var.j1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            dc7 dc7Var2 = (dc7) arrayList.get(i2);
                            dc7Var2.C = dc7Var;
                            dc7Var2.m();
                            aec aecVar = dc7Var2.k.action;
                            if (aecVar instanceof hgc) {
                                dc7Var2.r0(null, null);
                            } else if (aecVar instanceof cfc) {
                                dc7Var2.n0(null);
                            } else if (aecVar instanceof cgc) {
                                dc7Var2.q0(null, false);
                            } else if (aecVar instanceof dgc) {
                                dc7Var2.q0(null, z);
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
                    zz6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, sp6Var);
                    return;
                }
                return;
            case 2:
                h87 h87Var = (h87) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                myb mybVar = (myb) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                j87 j87Var = (j87) this.h;
                h87Var.getClass();
                if (tL_error == null) {
                    kdd kddVar = (kdd) tLObject;
                    if (mybVar == null && z4) {
                        h87Var.a.put(j2, kddVar);
                    }
                }
                j87Var.run(tLObject, tL_error);
                return;
            case 3:
                h7b h7bVar = (h7b) this.d;
                nbf nbfVar = (nbf) this.e;
                uhd uhdVar = (uhd) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!h7bVar.e) {
                    h7b.c("NO_BALANCE");
                    nbfVar.a(Boolean.FALSE, null);
                    return;
                }
                h7bVar.f(uhdVar, starGift, j3, tL_textWithEntities, z5, nbfVar);
                return;
            default:
                x3f x3fVar = (x3f) this.d;
                t3f t3fVar = (t3f) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (x3fVar) {
                    arrayList2 = t3fVar.b;
                    arrayList3 = t3fVar.d;
                    arrayList4 = t3fVar.c;
                    str = t3fVar.e;
                }
                if (tLObject2 instanceof chd) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((chd) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((rbf) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), h2f.L0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                rbf rbfVar = (rbf) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                h2f.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new c3f(x3fVar, rbfVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                x3fVar.U(j4, false);
                                ex7.e().k(302, 1, fj6.M0(2131743361, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                ex7.e().k(302, 1, fj6.M0(2131743362, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((rbf) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, t3fVar.e);
                    }
                }
                synchronized (x3fVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public ku0(zz6 zz6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, sp6 sp6Var, long j) {
        this.d = zz6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = sp6Var;
        this.c = j;
    }

    public ku0(h87 h87Var, TLRPC.TL_error tL_error, TLObject tLObject, myb mybVar, boolean z, long j, j87 j87Var) {
        this.d = h87Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = mybVar;
        this.b = z;
        this.c = j;
        this.h = j87Var;
    }

    public ku0(h7b h7bVar, nbf nbfVar, uhd uhdVar, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = h7bVar;
        this.e = nbfVar;
        this.f = uhdVar;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public ku0(x3f x3fVar, t3f t3fVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = x3fVar;
        this.f = t3fVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
