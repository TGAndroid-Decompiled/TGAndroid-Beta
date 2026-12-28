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
    public final byte a = 2;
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
                sy6 sy6Var = (sy6) this.d;
                boolean z2 = this.b;
                ArrayList arrayList6 = (ArrayList) this.h;
                xo6 xo6Var = (xo6) this.n;
                long j = this.c;
                sy6Var.getMessagesController().q4((ArrayList) this.e, z2);
                sy6Var.getMessagesController().j4((ArrayList) this.f, z2);
                int size = arrayList6.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    xa7 xa7Var = (xa7) arrayList6.get(i);
                    SparseArray sparseArray = (SparseArray) xo6Var.f(xa7.E0(xa7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(xa7Var.j1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            xa7 xa7Var2 = (xa7) arrayList.get(i2);
                            xa7Var2.C = xa7Var;
                            xa7Var2.m();
                            ibc ibcVar = xa7Var2.k.action;
                            if (ibcVar instanceof pdc) {
                                xa7Var2.r0(null, null);
                            } else if (ibcVar instanceof kcc) {
                                xa7Var2.n0(null);
                            } else if (ibcVar instanceof kdc) {
                                xa7Var2.q0(null, false);
                            } else if (ibcVar instanceof ldc) {
                                xa7Var2.q0(null, z);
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
                    sy6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList6, xo6Var);
                    return;
                }
                return;
            case 2:
                a77 a77Var = (a77) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                ewb ewbVar = (ewb) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                c77 c77Var = (c77) this.h;
                a77Var.getClass();
                if (tL_error == null) {
                    qad qadVar = (qad) tLObject;
                    if (ewbVar == null && z4) {
                        a77Var.a.put(j2, qadVar);
                    }
                }
                c77Var.run(tLObject, tL_error);
                return;
            case 3:
                o5b o5bVar = (o5b) this.d;
                w7f w7fVar = (w7f) this.e;
                afd afdVar = (afd) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (!o5bVar.e) {
                    o5b.c("NO_BALANCE");
                    w7fVar.a(Boolean.FALSE, null);
                    return;
                }
                o5bVar.f(afdVar, starGift, j3, tL_textWithEntities, z5, w7fVar);
                return;
            default:
                i0f i0fVar = (i0f) this.d;
                e0f e0fVar = (e0f) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (i0fVar) {
                    arrayList2 = e0fVar.b;
                    arrayList3 = e0fVar.d;
                    arrayList4 = e0fVar.c;
                    str = e0fVar.e;
                }
                if (tLObject2 instanceof ied) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList7 = ((ied) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList7.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((a8f) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), yye.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList7.get(i3)), str);
                    }
                } else {
                    if (tL_error2 != null) {
                        if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                            int i4 = 0;
                            while (i4 < arrayList2.size()) {
                                int intValue = ((Integer) arrayList2.get(i4)).intValue();
                                a8f a8fVar = (a8f) arrayList3.get(i4);
                                ArrayList arrayList8 = arrayList3;
                                String str2 = str;
                                yye.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new uze(i0fVar, a8fVar, z6, intValue, str2, j4, (byte) 1));
                                i4++;
                                arrayList3 = arrayList8;
                                str = str2;
                                arrayList4 = arrayList4;
                            }
                        } else {
                            arrayList5 = arrayList3;
                            if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                                i0fVar.M(j4, false);
                                yv7.e().k(302, 1, ki6.M0(2131743395, null));
                            } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                                yv7.e().k(302, 1, ki6.M0(2131743396, null));
                            }
                        }
                    } else {
                        arrayList5 = arrayList3;
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((a8f) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, e0fVar.e);
                    }
                }
                synchronized (i0fVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public ku0(sy6 sy6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, xo6 xo6Var, long j) {
        this.d = sy6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = xo6Var;
        this.c = j;
    }

    public ku0(a77 a77Var, TLRPC.TL_error tL_error, TLObject tLObject, ewb ewbVar, boolean z, long j, c77 c77Var) {
        this.d = a77Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = ewbVar;
        this.b = z;
        this.c = j;
        this.h = c77Var;
    }

    public ku0(o5b o5bVar, w7f w7fVar, afd afdVar, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = o5bVar;
        this.e = w7fVar;
        this.f = afdVar;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public ku0(i0f i0fVar, e0f e0fVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = i0fVar;
        this.f = e0fVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
