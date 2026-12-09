package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
public final class mq8 implements zkc {
    public final byte a;
    public final Object b;

    public mq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq8.b(java.lang.Object, java.lang.Object):void");
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        int i4;
        boolean z6;
        boolean z7;
        aaa aaaVar = (aaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        z9a z9aVar = aaaVar.X1;
        z9a z9aVar2 = aaaVar.W1;
        TLRPC.User user = aaaVar.P1;
        z9a z9aVar3 = aaaVar.V1;
        if (z9aVar3 != null) {
            ArrayList arrayList2 = z9aVar3.d;
            if (z9aVar2 != null) {
                ArrayList arrayList3 = z9aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(njc.h(aaaVar.a).e()));
                arrayList.add(sgc.F(3, bm.M(64.0f)));
                int i5 = 29;
                if (z9aVar != null && !TextUtils.isEmpty(z9aVar.c.q)) {
                    ArrayList arrayList4 = z9aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gi3.d(tLObject)));
                            sgc x = sgc.x(tLObject);
                            if (gi3.d(tLObject) == gi3.d(aaaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (z9aVar.f) {
                        arrayList.add(sgc.p(29));
                        arrayList.add(sgc.p(29));
                        arrayList.add(sgc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(sgc.k(aaaVar.U1));
                        return;
                    }
                    return;
                }
                if (user != null) {
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i7);
                        i7++;
                        if (gi3.d((TLObject) obj4) == gi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(gi3.d(user)))) {
                                if (we2.V(aaaVar.O1)) {
                                    i4 = 2131752484;
                                } else {
                                    i4 = 2131749237;
                                }
                                arrayList.add(sgc.s(kh6.M0(i4, null)));
                                hashSet.add(Long.valueOf(gi3.d(user)));
                                sgc x2 = sgc.x(user);
                                if (gi3.d(user) == gi3.d(aaaVar.R1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.M(z6);
                                arrayList.add(x2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj5 = arrayList2.get(i8);
                    i8++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i9 = i5;
                    if (!hashSet.contains(Long.valueOf(gi3.d(tLObject2)))) {
                        if (z) {
                            if (we2.V(aaaVar.O1)) {
                                i3 = 2131752484;
                            } else {
                                i3 = 2131749237;
                            }
                            arrayList.add(sgc.s(kh6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gi3.d(tLObject2)));
                        sgc x3 = sgc.x(tLObject2);
                        if (gi3.d(tLObject2) == gi3.d(aaaVar.R1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.M(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (z9aVar3.f) {
                    arrayList.add(sgc.p(i10));
                    arrayList.add(sgc.p(i10));
                    arrayList.add(sgc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(gi3.d(user)))) {
                    if (we2.V(aaaVar.O1)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131749166;
                    }
                    arrayList.add(sgc.s(kh6.M0(i2, null)));
                    hashSet.add(Long.valueOf(gi3.d(user)));
                    sgc x4 = sgc.x(user);
                    if (gi3.d(user) == gi3.d(aaaVar.R1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.M(z4);
                    arrayList.add(x4);
                    z2 = false;
                } else {
                    z2 = true;
                }
                int size4 = arrayList3.size();
                int i11 = 0;
                while (i11 < size4) {
                    Object obj6 = arrayList3.get(i11);
                    i11++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gi3.d(tLObject3)))) {
                        if (z2) {
                            if (we2.V(aaaVar.O1)) {
                                i = 2131752247;
                            } else {
                                i = 2131749166;
                            }
                            arrayList.add(sgc.s(kh6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gi3.d(tLObject3)));
                        sgc x5 = sgc.x(tLObject3);
                        if (gi3.d(tLObject3) == gi3.d(aaaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && z9aVar2.f) {
                    arrayList.add(sgc.p(i10));
                    arrayList.add(sgc.p(i10));
                    arrayList.add(sgc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        faa faaVar = (faa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        j5b j5bVar = faaVar.P1;
        if (j5bVar == null) {
            return;
        }
        ArrayList arrayList2 = j5bVar.l;
        arrayList.add(sgc.E(bm.M(16.0f)));
        if (j5bVar.i && arrayList2.isEmpty()) {
            sgc q = sgc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            sgc q2 = sgc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            sgc q3 = sgc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            sgc q4 = sgc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            sgc q5 = sgc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            sgc q6 = sgc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            sgc q7 = sgc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            sgc q8 = sgc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            sgc q9 = sgc.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 3;
            int i4 = 0;
            while (i4 < size) {
                Object obj3 = arrayList2.get(i4);
                i4++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!savedStarGift.collection_id.contains(Integer.valueOf(faaVar.O1))) {
                    int i5 = t25.b;
                    sgc L = sgc.L(t25.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = faaVar.Q1;
                    int i6 = savedStarGift.msg_id;
                    if (i6 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i6;
                    }
                    L.M(hashSet.contains(Long.valueOf(j)));
                    L.v = 1;
                    arrayList.add(L);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (j5bVar.i || !j5bVar.j) {
                while (true) {
                    if (i3 <= 0) {
                        i = 3;
                    } else {
                        i = i3;
                    }
                    if (i2 >= i) {
                        break;
                    }
                    i2++;
                    sgc q10 = sgc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(sgc.E(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        String str;
        qza qzaVar = (qza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        ArrayList arrayList2 = qzaVar.U1;
        boolean z = qzaVar.l2;
        of0 of0Var = qzaVar.X1;
        ArrayList arrayList3 = qzaVar.S1;
        ArrayList arrayList4 = qzaVar.R1;
        of0 of0Var2 = qzaVar.W1;
        of0 of0Var3 = qzaVar.V1;
        ArrayList arrayList5 = qzaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(sgc.E(bm.M(315.0f)));
            int i = 0;
            of0Var3.a = 0;
            of0Var3.b();
            of0Var2.a = 0;
            of0Var2.b();
            of0Var.a = 0;
            of0Var.b();
            int i2 = qzaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(sgc.g(bm.V2(kh6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(sgc.g(bm.V2(kh6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(sgc.g(bm.V2(kh6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) of0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(sgc.g(bm.V2(kh6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(nza.i(i2, new mza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) of0Var.b())));
                }
            }
        }
    }

    private final void f(Object obj, Object obj2) {
        ((y7b) this.b).F0((ArrayList) obj, (bic) obj2);
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        i7b i7bVar = (i7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        arrayList.add(sgc.k(i7bVar.O1));
        arrayList.add(sgc.v(kh6.M0(2131743800, null)));
        ArrayList r = s5b.v(i7bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!i7bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = j7b.b;
                    sgc L = sgc.L(j7b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = kh6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = lj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = i7bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747511;
                } else {
                    i = 2131747502;
                }
                String M0 = kh6.M0(i, null);
                int i7 = f7b.b;
                sgc L2 = sgc.L(f7b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !i7bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(sgc.p(31));
            arrayList.add(sgc.p(31));
            arrayList.add(sgc.p(31));
        }
        arrayList.add(sgc.k(i7bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        m7b m7bVar = (m7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        long j = m7bVar.O1;
        ls0 ls0Var = m7bVar.P1;
        arrayList.add(sgc.m(ls0Var));
        boolean z = m7bVar.U1;
        if (z) {
            arrayList.add(sgc.v(kh6.M0(2131743800, null)));
        }
        ArrayList w = s5b.v(m7bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !m7bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(j7b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747502;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(sgc.k(ls0Var));
                    arrayList.add(sgc.v(kh6.M0(2131743800, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(j7b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(j7b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = m7bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747511;
                            }
                            String M0 = kh6.M0(i5, null);
                            int i9 = f7b.b;
                            sgc L = sgc.L(f7b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !m7bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        m7bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = m7bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747511;
                        }
                        String M02 = kh6.M0(i5, null);
                        int i10 = f7b.b;
                        sgc L2 = sgc.L(f7b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !m7bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(j7b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(sgc.p(31));
                arrayList.add(sgc.p(31));
                arrayList.add(sgc.p(31));
            }
        }
        arrayList.add(sgc.k(m7bVar.Q1));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        boolean z4;
        int i6;
        long j;
        TL_stories.StoryItem storyItem;
        int i7;
        byte b = this.a;
        int i8 = 0;
        float f = 12.0f;
        boolean z5 = true;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                t9b t9bVar = ((nq8) obj3).P1;
                if (t9bVar != null) {
                    arrayList.add(sgc.E(bm.M(12.0f)));
                    arrayList.add(sgc.h(0, 0, t9bVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                jr8 jr8Var = (jr8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                bic bicVar2 = (bic) obj2;
                String M0 = kh6.M0(2131754261, null);
                sgc sgcVar = new sgc(2);
                sgcVar.m = M0;
                sgcVar.k = 2131623947;
                arrayList2.add(sgcVar);
                sgc i9 = sgc.i(1, kh6.M0(2131754262, null));
                i9.M(jr8Var.n);
                arrayList2.add(i9);
                arrayList2.add(sgc.C(2, null));
                if (jr8Var.n) {
                    arrayList2.add(sgc.v(kh6.M0(2131746543, null)));
                    int[] a = mva.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) jr8Var.getMessagesController().n4.S1.f());
                    mc8 mc8Var = new mc8((byte) 8);
                    lva lvaVar = new lva();
                    lvaVar.c = a;
                    lvaVar.d = (byte) 20;
                    lvaVar.e = mc8Var;
                    jr8Var.b.d((int) Utilities.k(jr8Var.r, 10000L, 0L), lvaVar, new io7(jr8Var, (byte) 16));
                    arrayList2.add(sgc.j(3, jr8Var.b));
                    if (jr8Var.r > 0) {
                        str = jr8Var.a0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(sgc.C(4, str));
                    TLRPC.Chat M02 = jr8Var.getMessagesController().M0(Long.valueOf(jr8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(we2.K(M02, false))) {
                        jr8Var.c.setLink(jr8Var.getMessagesController().P2 + "/" + we2.K(M02, false) + "?direct");
                        arrayList2.add(sgc.v(kh6.M0(2131752352, null)));
                        arrayList2.add(sgc.j(5, jr8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                nr8 nr8Var = (nr8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                bic bicVar3 = (bic) obj2;
                ArrayList arrayList4 = nr8Var.e;
                ArrayList arrayList5 = nr8Var.n;
                if (nr8Var.d == null) {
                    arrayList3.add(sgc.q(-1, 7));
                    arrayList3.add(sgc.q(-2, 7));
                    arrayList3.add(sgc.q(-3, 7));
                    nr8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(nr8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(sgc.s(kh6.M0(2131745386, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        sgc sgcVar2 = new sgc(33);
                        sgcVar2.H = (pa7) obj4;
                        arrayList3.add(sgcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(sgc.s(kh6.M0(2131745387, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        sgc sgcVar3 = new sgc(33);
                        sgcVar3.H = (pa7) obj5;
                        arrayList3.add(sgcVar3);
                    }
                }
                if (nr8Var.w || ((nr8Var.N && !nr8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !nr8Var.s))) {
                    arrayList3.add(sgc.q(nr8Var.M * 3, 7));
                    arrayList3.add(sgc.q((nr8Var.M * 3) + 1, 7));
                    arrayList3.add(sgc.q((nr8Var.M * 3) + 2, 7));
                }
                nr8Var.R = arrayList3.isEmpty();
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                Bitmap bitmap = (Bitmap) obj;
                RectF rectF = ProfileActivity.s7;
                r45 r45Var = profileActivity.j7;
                r45Var.b((Bitmap) obj2);
                dm0.d(r45Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                k29 k29Var = (k29) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                bic bicVar4 = (bic) obj2;
                iwb iwbVar = k29Var.c;
                goa goaVar = k29Var.a;
                j5b j5bVar = k29Var.e;
                if (j5bVar != null) {
                    if ((!j5bVar.e || j5bVar.g != 783) && j5bVar.l.size() <= 0) {
                        j5b j5bVar2 = k29Var.e;
                        if (j5bVar2.j && !j5bVar2.i) {
                            return;
                        }
                    }
                    j5b j5bVar3 = k29Var.e;
                    if (j5bVar3 != null && (i3 = j5bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    j5b j5bVar4 = k29Var.e;
                    if (j5bVar4 != null) {
                        ArrayList arrayList7 = j5bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = k29Var.d;
                            int i14 = t25.b;
                            sgc L = sgc.L(t25.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z6;
                            if (k29Var.h && (k29Var.e != goaVar.d || savedStarGift.pinned_to_top)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            L.h = z;
                            arrayList6.add(L);
                            i12--;
                            if (i12 == 0) {
                                i12 = 3;
                            }
                        }
                        j5b j5bVar5 = k29Var.e;
                        if (j5bVar5.i || !j5bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    sgc q = sgc.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (goaVar.d == k29Var.e) {
                        arrayList6.add(sgc.E(bm.M(20.0f)));
                        if (goaVar.c == njc.h(k29Var.b).e()) {
                            int i16 = nwb.z6;
                            int w0 = nwb.w0(i16, iwbVar);
                            String M03 = kh6.M0(2131746337, null);
                            int M = bm.M(24.0f);
                            int i17 = l29.b;
                            sgc L2 = sgc.L(l29.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = w0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = iwbVar;
                            L2.I = Integer.valueOf(i16);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(sgc.E(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(sgc.E(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (k29Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, sgc.E(bm.M(f)));
                    }
                    if (k29Var.f.getSpanCount() != max) {
                        bm.f3(new w19(k29Var, max, (byte) 1));
                    }
                    goaVar.s();
                    goaVar.post(new q19(goaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                d49 d49Var = (d49) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!d49Var.T && !d49Var.S) {
                    d49Var.H = bitmap2;
                    d49Var.n.invalidate();
                    d49Var.d();
                    d49Var.F.b(bitmap3);
                    d49Var.h.post(new z39(d49Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                z69 z69Var = (z69) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = z69Var.e;
                z69Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    z69Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        z69Var.b.serializeToStream(serializedData);
                        xi7.s1(z69Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                z69Var.d = z5;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj7 = arrayList9.get(i18);
                    i18++;
                    ((Runnable) obj7).run();
                }
                return;
            case 9:
                sj9 sj9Var = (sj9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                bic bicVar5 = (bic) obj2;
                gic gicVar = sj9Var.f;
                tj9 tj9Var = sj9Var.w;
                ArrayList arrayList11 = tj9Var.n1;
                rp0 rp0Var = sj9Var.h;
                if (rp0Var.getMeasuredHeight() <= 0) {
                    rp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                }
                sgc E = sgc.E(rp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((rp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = sj9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || sj9Var.c != null || sj9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || sj9Var.c != null) {
                        Context context = sj9Var.getContext();
                        int i19 = nwb.L6;
                        int i20 = tj9.r1;
                        zk5 zk5Var = new zk5(context, i19, 21, 0, 0, false, false, tj9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = sj9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            zk5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = sj9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                zk5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        lxb.h(nwb.h5, tj9Var.H0, zk5Var);
                        sgc k = sgc.k(zk5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (sj9Var.b != null) {
                        for (int i21 = 0; i21 < sj9Var.b.options.size(); i21++) {
                            sgc sgcVar4 = new sgc(30);
                            sgcVar4.m = sj9Var.b.options.get(i21).text;
                            sgcVar4.k = 2131232069;
                            sgcVar4.d = i21;
                            arrayList10.add(sgcVar4);
                            measuredHeight += 50;
                        }
                    } else if (sj9Var.c != null) {
                        for (int i22 = 0; i22 < sj9Var.c.options.size(); i22++) {
                            sgc sgcVar5 = new sgc(30);
                            sgcVar5.m = sj9Var.c.options.get(i22).text;
                            sgcVar5.k = 2131232069;
                            sgcVar5.d = i22;
                            arrayList10.add(sgcVar5);
                            measuredHeight += 50;
                        }
                    } else if (sj9Var.d != null) {
                        if (sj9Var.n == null) {
                            Context context2 = sj9Var.getContext();
                            int i23 = tj9.r1;
                            rj9 rj9Var = new rj9(sj9Var, context2, tj9Var.H0);
                            sj9Var.n = rj9Var;
                            rj9Var.setShowLimitWhenNear(100);
                        }
                        kw3 kw3Var = sj9Var.n.d;
                        if (sj9Var.d.optional) {
                            i4 = 2131745900;
                        } else {
                            i4 = 2131745906;
                        }
                        kw3Var.setHint(kh6.M0(i4, null));
                        sgc k2 = sgc.k(sj9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = tj9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745902;
                            } else {
                                i5 = 2131745905;
                            }
                            arrayList10.add(sgc.D(kh6.M0(i5, null)));
                        } else if (gi3.D(j2)) {
                            arrayList10.add(sgc.D(kh6.M0(2131745901, null)));
                        } else if (we2.V(xi7.s1(tj9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(sgc.D(kh6.M0(2131745904, null)));
                        } else {
                            arrayList10.add(sgc.D(kh6.M0(2131745903, null)));
                        }
                        if (sj9Var.r == null) {
                            l61 l61Var = new l61(tj9Var.H0, sj9Var.getContext(), true);
                            sj9Var.s = l61Var;
                            l61Var.i(kh6.M0(2131745899, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(sj9Var.getContext());
                            sj9Var.r = frameLayout;
                            lxb.h(nwb.h5, tj9Var.H0, frameLayout);
                            sj9Var.r.addView(sj9Var.s, k1f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(sj9Var.getContext());
                            lxb.h(nwb.d7, tj9Var.H0, view);
                            sj9Var.r.addView(view, k1f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        l61 l61Var2 = sj9Var.s;
                        if (!sj9Var.d.optional && TextUtils.isEmpty(sj9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        l61Var2.setEnabled(z2);
                        sj9Var.s.setOnClickListener(new zt8(sj9Var, (byte) 9));
                        sgc k3 = sgc.k(sj9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((sgc) k10.g(1, arrayList10)).j = true;
                    if (tj9Var.k1 && sj9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(sj9Var.getContext());
                        Drawable mutate = sj9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        lxb.x(frameLayout2, mutate, nwb.b7, tj9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        lxb.x(frameLayout2, colorDrawable, nwb.a7, tj9Var.H0, PorterDuff.Mode.SRC_IN);
                        zo2 zo2Var = new zo2(colorDrawable, mutate, 0, 0);
                        zo2Var.x = true;
                        frameLayout2.setBackground(zo2Var);
                        ic6 ic6Var = new ic6(sj9Var.getContext(), null);
                        ic6Var.setTextSize(1, 14.0f);
                        ic6Var.setText(bm.K2(kh6.M0(2131745897, null), tj9Var.H0, null));
                        lxb.X(ic6Var, nwb.A6, tj9Var.H0);
                        ic6Var.setGravity(17);
                        frameLayout2.addView(ic6Var, k1f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        sgc k4 = sgc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (gicVar != null) {
                    int i24 = tj9.r1;
                    if (tj9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        gicVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    gicVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                jl9 jl9Var = (jl9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                bic bicVar6 = (bic) obj2;
                al9 al9Var = jl9Var.d;
                ArrayList arrayList13 = al9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (al9Var.z || !al9Var.A) {
                    sgc q2 = sgc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    sgc q3 = sgc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    sgc q4 = sgc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (al9Var.e.isEmpty()) {
                        sgc q5 = sgc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        sgc q6 = sgc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        sgc q7 = sgc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        sgc q8 = sgc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        sgc q9 = sgc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        sgc q10 = sgc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        sgc q11 = sgc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        sgc q12 = sgc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        sgc q13 = sgc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        sgc q14 = sgc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        sgc q15 = sgc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        sgc q16 = sgc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !al9Var.z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                jl9Var.v0(z3);
                return;
            case 11:
                il9 il9Var = (il9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                bic bicVar7 = (bic) obj2;
                hl9 hl9Var = il9Var.P1;
                if (hl9Var != null) {
                    j5b j5bVar6 = hl9Var.b;
                    al9 al9Var2 = hl9Var.c;
                    if (j5bVar6 != null && al9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(il9Var.a).getCurrentTime();
                        arrayList14.add(sgc.u(-1, kh6.M0(2131749710, null)));
                        ArrayList arrayList15 = j5bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z7 = true;
                        int i26 = 0;
                        int i27 = 0;
                        while (i26 < size6) {
                            Object obj9 = arrayList15.get(i26);
                            int i28 = i26 + 1;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (il9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || b18.o(savedStarGift2.gift)) {
                                i26 = i28;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                sgc i29 = t25.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i29.g = z4;
                                arrayList14.add(i29);
                                i27++;
                                i26 = i28;
                                z7 = false;
                            }
                        }
                        if (!j5bVar6.i && j5bVar6.j) {
                            if (z7) {
                                arrayList14.add(sgc.g(kh6.M0(2131749709, null)));
                            }
                        } else {
                            int i30 = i27 % 3;
                            int i31 = 6 - i30;
                            for (int i32 = 0; i32 < i31; i32++) {
                                sgc q17 = sgc.q((i32 - i30) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (al9Var2.f > 0 || il9Var.a2) {
                            il9Var.a2 = true;
                            String M04 = kh6.M0(2131749712, null);
                            sgc sgcVar6 = new sgc(42);
                            sgcVar6.d = -2;
                            sgcVar6.p = M04;
                            arrayList14.add(sgcVar6);
                            HorizontalScrollView horizontalScrollView = il9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(sgc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = al9Var2.e;
                            int size7 = arrayList16.size();
                            int i33 = 0;
                            while (i33 < size7) {
                                Object obj10 = arrayList16.get(i33);
                                i33++;
                                arrayList14.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (al9Var2.z || !al9Var2.A) {
                                sgc q18 = sgc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                sgc q19 = sgc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                sgc q20 = sgc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                sgc q21 = sgc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                sgc q22 = sgc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                sgc q23 = sgc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
                bic bicVar8 = (bic) obj2;
                ((ArrayList) obj).add(sgc.k(((kj5) obj3).P1));
                return;
            case 13:
                rm9 rm9Var = (rm9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                bic bicVar9 = (bic) obj2;
                arrayList17.add(sgc.j(1, rm9Var.R1));
                arrayList17.add(sgc.j(3, rm9Var.U1));
                if (rm9Var.Z1 != null) {
                    arrayList17.add(sgc.j(2, rm9Var.S1));
                    return;
                }
                return;
            case 14:
                jq9.R3((jq9[]) obj3, (ArrayList) obj, (bic) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                j2a j2aVar = (j2a) obj3;
                j2aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                j2aVar.e = paint;
                Bitmap bitmap4 = j2aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                j2aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                j2aVar.f = new Matrix();
                r45 r45Var2 = j2aVar.h;
                r45Var2.b((Bitmap) obj2);
                dm0.d(r45Var2, j2aVar.s);
                ViewGroup viewGroup = j2aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                bic bicVar10 = (bic) obj2;
                ((ArrayList) obj).add(sgc.k(((kj5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                z9a z9aVar = (z9a) obj3;
                ArrayList arrayList18 = z9aVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i34 = z9aVar.a;
                ArrayList arrayList19 = z9aVar.d;
                if (tL_error4 != null) {
                    if (z9aVar.r) {
                        arrayList19.clear();
                        z9aVar.r = false;
                    }
                    z9aVar.h = true;
                    z9aVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                xi7.s1(i34).k4(channels_channelparticipants.users, false);
                xi7.s1(i34).d4(channels_channelparticipants.chats, false);
                if (z9aVar.r) {
                    arrayList19.clear();
                    z9aVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i35 = 0;
                while (i35 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i35);
                    i35++;
                    TLObject b2 = xi7.s1(i34).b2(gi3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    z9aVar.h = true;
                }
                z9aVar.f = false;
                int size10 = arrayList18.size();
                while (i8 < size10) {
                    Object obj12 = arrayList18.get(i8);
                    i8++;
                    ((Runnable) obj12).run();
                }
                return;
            case 20:
                d(obj, obj2);
                return;
            case 21:
                iaa iaaVar = (iaa) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                bic bicVar11 = (bic) obj2;
                int i36 = iaaVar.S1;
                keb kebVar = iaaVar.Q1;
                if (kebVar != null) {
                    arrayList21.add(sgc.E(bm.M(16.0f)));
                    ArrayList arrayList22 = kebVar.i;
                    int size11 = arrayList22.size();
                    int i37 = i36;
                    int i38 = 0;
                    while (i38 < size11) {
                        Object obj13 = arrayList22.get(i38);
                        i38++;
                        pa7 pa7Var = (pa7) obj13;
                        int i39 = fgb.c;
                        sgc L3 = sgc.L(fgb.class);
                        L3.v = 1;
                        L3.A = 0;
                        L3.H = pa7Var;
                        if (pa7Var != null && (storyItem = pa7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        L3.C = j;
                        L3.f = true;
                        L3.w = i36;
                        L3.M(iaaVar.R1.containsKey(Integer.valueOf(pa7Var.f1())));
                        L3.v = 1;
                        arrayList21.add(L3);
                        i37--;
                        if (i37 == 0) {
                            i37 = i36;
                        }
                    }
                    if (kebVar.k() || !kebVar.r) {
                        while (true) {
                            if (i37 <= 0) {
                                i6 = i36;
                            } else {
                                i6 = i37;
                            }
                            if (i8 < i6) {
                                i8++;
                                sgc q24 = sgc.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(sgc.E(bm.M(68.0f)));
                    return;
                }
                return;
            case 22:
                qfa qfaVar = (qfa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qfaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                bic bicVar12 = (bic) obj2;
                ((tja) obj3).b0((ArrayList) obj);
                return;
            case 24:
                cza czaVar = (cza) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                bic bicVar13 = (bic) obj2;
                LinearLayout linearLayout = czaVar.P1;
                if (linearLayout != null) {
                    arrayList23.add(sgc.k(linearLayout));
                }
                LinearLayout linearLayout2 = czaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList23.add(sgc.k(linearLayout2));
                    return;
                }
                return;
            case 25:
                e(obj, obj2);
                return;
            case 26:
                f(obj, obj2);
                return;
            case 27:
                g(obj, obj2);
                return;
            case 28:
                h(obj, obj2);
                return;
            default:
                o7b o7bVar = (o7b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                bic bicVar14 = (bic) obj2;
                arrayList24.add(sgc.v(kh6.M0(2131743800, null)));
                ArrayList w = s5b.v(o7bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i40 = 1;
                    int i41 = 0;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !o7bVar.Q1) {
                            i41++;
                        } else {
                            arrayList24.add(j7b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = o7bVar.Q1;
                    if (!z8 && i41 > 0) {
                        if (z8) {
                            i7 = 2131747511;
                        } else {
                            i7 = 2131747502;
                        }
                        String M05 = kh6.M0(i7, null);
                        int i42 = f7b.b;
                        sgc L4 = sgc.L(f7b.class);
                        L4.d = -1;
                        L4.m = M05;
                        L4.f = !o7bVar.Q1;
                        L4.r = true;
                        arrayList24.add(L4);
                    }
                } else {
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                    arrayList24.add(sgc.p(31));
                }
                arrayList24.add(sgc.k(o7bVar.O1));
                return;
        }
    }
}
