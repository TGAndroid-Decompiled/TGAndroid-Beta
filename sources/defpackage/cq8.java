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
public final class cq8 implements qkc {
    public final byte a;
    public final Object b;

    public cq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq8.b(java.lang.Object, java.lang.Object):void");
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
        s9a s9aVar = (s9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        r9a r9aVar = s9aVar.X1;
        r9a r9aVar2 = s9aVar.W1;
        TLRPC.User user = s9aVar.P1;
        r9a r9aVar3 = s9aVar.V1;
        if (r9aVar3 != null) {
            ArrayList arrayList2 = r9aVar3.d;
            if (r9aVar2 != null) {
                ArrayList arrayList3 = r9aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(djc.h(s9aVar.a).e()));
                arrayList.add(ggc.F(3, am.M(64.0f)));
                int i5 = 29;
                if (r9aVar != null && !TextUtils.isEmpty(r9aVar.c.q)) {
                    ArrayList arrayList4 = r9aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fi3.d(tLObject)));
                            ggc x = ggc.x(tLObject);
                            if (fi3.d(tLObject) == fi3.d(s9aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (r9aVar.f) {
                        arrayList.add(ggc.p(29));
                        arrayList.add(ggc.p(29));
                        arrayList.add(ggc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ggc.k(s9aVar.U1));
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
                        if (fi3.d((TLObject) obj4) == fi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fi3.d(user)))) {
                                if (ve2.V(s9aVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749229;
                                }
                                arrayList.add(ggc.s(jh6.M0(i4, null)));
                                hashSet.add(Long.valueOf(fi3.d(user)));
                                ggc x2 = ggc.x(user);
                                if (fi3.d(user) == fi3.d(s9aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(fi3.d(tLObject2)))) {
                        if (z) {
                            if (ve2.V(s9aVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749229;
                            }
                            arrayList.add(ggc.s(jh6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fi3.d(tLObject2)));
                        ggc x3 = ggc.x(tLObject2);
                        if (fi3.d(tLObject2) == fi3.d(s9aVar.R1)) {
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
                if (r9aVar3.f) {
                    arrayList.add(ggc.p(i10));
                    arrayList.add(ggc.p(i10));
                    arrayList.add(ggc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(fi3.d(user)))) {
                    if (ve2.V(s9aVar.O1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749158;
                    }
                    arrayList.add(ggc.s(jh6.M0(i2, null)));
                    hashSet.add(Long.valueOf(fi3.d(user)));
                    ggc x4 = ggc.x(user);
                    if (fi3.d(user) == fi3.d(s9aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(fi3.d(tLObject3)))) {
                        if (z2) {
                            if (ve2.V(s9aVar.O1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749158;
                            }
                            arrayList.add(ggc.s(jh6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fi3.d(tLObject3)));
                        ggc x5 = ggc.x(tLObject3);
                        if (fi3.d(tLObject3) == fi3.d(s9aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && r9aVar2.f) {
                    arrayList.add(ggc.p(i10));
                    arrayList.add(ggc.p(i10));
                    arrayList.add(ggc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        x9a x9aVar = (x9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        f5b f5bVar = x9aVar.P1;
        if (f5bVar == null) {
            return;
        }
        ArrayList arrayList2 = f5bVar.l;
        arrayList.add(ggc.E(am.M(16.0f)));
        if (f5bVar.i && arrayList2.isEmpty()) {
            ggc q = ggc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ggc q2 = ggc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ggc q3 = ggc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ggc q4 = ggc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ggc q5 = ggc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ggc q6 = ggc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ggc q7 = ggc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ggc q8 = ggc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ggc q9 = ggc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(x9aVar.O1))) {
                    int i5 = t25.b;
                    ggc L = ggc.L(t25.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = x9aVar.Q1;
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
            if (f5bVar.i || !f5bVar.j) {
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
                    ggc q10 = ggc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ggc.E(am.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        String str;
        kza kzaVar = (kza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        ArrayList arrayList2 = kzaVar.U1;
        boolean z = kzaVar.l2;
        of0 of0Var = kzaVar.X1;
        ArrayList arrayList3 = kzaVar.S1;
        ArrayList arrayList4 = kzaVar.R1;
        of0 of0Var2 = kzaVar.W1;
        of0 of0Var3 = kzaVar.V1;
        ArrayList arrayList5 = kzaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(ggc.E(am.M(315.0f)));
            int i = 0;
            of0Var3.a = 0;
            of0Var3.b();
            of0Var2.a = 0;
            of0Var2.b();
            of0Var.a = 0;
            of0Var.b();
            int i2 = kzaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(ggc.g(am.V2(jh6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(ggc.g(am.V2(jh6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(ggc.g(am.V2(jh6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) of0Var2.b(), (TL_stars.starGiftAttributeModel) of0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(ggc.g(am.V2(jh6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(hza.i(i2, new gza((TL_stars.starGiftAttributeBackdrop) of0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) of0Var.b())));
                }
            }
        }
    }

    private final void f(Object obj, Object obj2) {
        ((t7b) this.b).G0((ArrayList) obj, (rhc) obj2);
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        e7b e7bVar = (e7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        arrayList.add(ggc.k(e7bVar.O1));
        arrayList.add(ggc.v(jh6.M0(2131743786, null)));
        ArrayList r = o5b.v(e7bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!e7bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = f7b.b;
                    ggc L = ggc.L(f7b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = jh6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = e7bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747503;
                } else {
                    i = 2131747494;
                }
                String M0 = jh6.M0(i, null);
                int i7 = b7b.b;
                ggc L2 = ggc.L(b7b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !e7bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(ggc.p(31));
            arrayList.add(ggc.p(31));
            arrayList.add(ggc.p(31));
        }
        arrayList.add(ggc.k(e7bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        i7b i7bVar = (i7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        long j = i7bVar.O1;
        ms0 ms0Var = i7bVar.P1;
        arrayList.add(ggc.m(ms0Var));
        boolean z = i7bVar.U1;
        if (z) {
            arrayList.add(ggc.v(jh6.M0(2131743786, null)));
        }
        ArrayList w = o5b.v(i7bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !i7bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(f7b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747494;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ggc.k(ms0Var));
                    arrayList.add(ggc.v(jh6.M0(2131743786, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(f7b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(f7b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = i7bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747503;
                            }
                            String M0 = jh6.M0(i5, null);
                            int i9 = b7b.b;
                            ggc L = ggc.L(b7b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !i7bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        i7bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = i7bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747503;
                        }
                        String M02 = jh6.M0(i5, null);
                        int i10 = b7b.b;
                        ggc L2 = ggc.L(b7b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !i7bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(f7b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(ggc.p(31));
                arrayList.add(ggc.p(31));
                arrayList.add(ggc.p(31));
            }
        }
        arrayList.add(ggc.k(i7bVar.Q1));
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
        float f = 12.0f;
        int i8 = 0;
        boolean z5 = true;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                o9b o9bVar = ((dq8) obj3).P1;
                if (o9bVar != null) {
                    arrayList.add(ggc.E(am.M(12.0f)));
                    arrayList.add(ggc.h(0, 0, o9bVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                zq8 zq8Var = (zq8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                rhc rhcVar2 = (rhc) obj2;
                String M0 = jh6.M0(2131754261, null);
                ggc ggcVar = new ggc(2);
                ggcVar.m = M0;
                ggcVar.k = 2131623947;
                arrayList2.add(ggcVar);
                ggc i9 = ggc.i(1, jh6.M0(2131754262, null));
                i9.M(zq8Var.n);
                arrayList2.add(i9);
                arrayList2.add(ggc.C(2, null));
                if (zq8Var.n) {
                    arrayList2.add(ggc.v(jh6.M0(2131746535, null)));
                    int[] a = gva.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zq8Var.getMessagesController().n4.R1.f());
                    dc8 dc8Var = new dc8((byte) 8);
                    fva fvaVar = new fva();
                    fvaVar.c = a;
                    fvaVar.d = (byte) 20;
                    fvaVar.e = dc8Var;
                    zq8Var.b.d((int) Utilities.k(zq8Var.r, 10000L, 0L), fvaVar, new vn7(zq8Var, (byte) 16));
                    arrayList2.add(ggc.j(3, zq8Var.b));
                    if (zq8Var.r > 0) {
                        str = zq8Var.b0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(ggc.C(4, str));
                    TLRPC.Chat M02 = zq8Var.getMessagesController().M0(Long.valueOf(zq8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ve2.K(M02, false))) {
                        zq8Var.c.setLink(zq8Var.getMessagesController().P2 + "/" + ve2.K(M02, false) + "?direct");
                        arrayList2.add(ggc.v(jh6.M0(2131752353, null)));
                        arrayList2.add(ggc.j(5, zq8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                dr8 dr8Var = (dr8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                rhc rhcVar3 = (rhc) obj2;
                ArrayList arrayList4 = dr8Var.e;
                ArrayList arrayList5 = dr8Var.n;
                if (dr8Var.d == null) {
                    arrayList3.add(ggc.q(-1, 7));
                    arrayList3.add(ggc.q(-2, 7));
                    arrayList3.add(ggc.q(-3, 7));
                    dr8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(dr8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(ggc.s(jh6.M0(2131745378, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        ggc ggcVar2 = new ggc(33);
                        ggcVar2.H = (ca7) obj4;
                        arrayList3.add(ggcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(ggc.s(jh6.M0(2131745379, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        ggc ggcVar3 = new ggc(33);
                        ggcVar3.H = (ca7) obj5;
                        arrayList3.add(ggcVar3);
                    }
                }
                if (dr8Var.w || ((dr8Var.N && !dr8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !dr8Var.s))) {
                    arrayList3.add(ggc.q(dr8Var.M * 3, 7));
                    arrayList3.add(ggc.q((dr8Var.M * 3) + 1, 7));
                    arrayList3.add(ggc.q((dr8Var.M * 3) + 2, 7));
                }
                dr8Var.R = arrayList3.isEmpty();
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.G0(true);
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                Bitmap bitmap = (Bitmap) obj;
                RectF rectF = ProfileActivity.s7;
                r45 r45Var = profileActivity.j7;
                r45Var.b((Bitmap) obj2);
                em0.d(r45Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                z19 z19Var = (z19) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rhc rhcVar4 = (rhc) obj2;
                ewb ewbVar = z19Var.c;
                aoa aoaVar = z19Var.a;
                f5b f5bVar = z19Var.e;
                if (f5bVar != null) {
                    if ((!f5bVar.e || f5bVar.g != 783) && f5bVar.l.size() <= 0) {
                        f5b f5bVar2 = z19Var.e;
                        if (f5bVar2.j && !f5bVar2.i) {
                            return;
                        }
                    }
                    f5b f5bVar3 = z19Var.e;
                    if (f5bVar3 != null && (i3 = f5bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    f5b f5bVar4 = z19Var.e;
                    if (f5bVar4 != null) {
                        ArrayList arrayList7 = f5bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = z19Var.d;
                            int i14 = t25.b;
                            ggc L = ggc.L(t25.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z6;
                            if (z19Var.h && (z19Var.e != aoaVar.d || savedStarGift.pinned_to_top)) {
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
                        f5b f5bVar5 = z19Var.e;
                        if (f5bVar5.i || !f5bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    ggc q = ggc.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (aoaVar.d == z19Var.e) {
                        arrayList6.add(ggc.E(am.M(20.0f)));
                        if (aoaVar.c == djc.h(z19Var.b).e()) {
                            int i16 = jwb.z6;
                            int w0 = jwb.w0(i16, ewbVar);
                            String M03 = jh6.M0(2131746329, null);
                            int M = am.M(24.0f);
                            int i17 = a29.b;
                            ggc L2 = ggc.L(a29.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = w0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = ewbVar;
                            L2.I = Integer.valueOf(i16);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(ggc.E(am.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(ggc.E(am.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (z19Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, ggc.E(am.M(f)));
                    }
                    if (z19Var.f.getSpanCount() != max) {
                        am.f3(new l19(z19Var, max, (byte) 1));
                    }
                    aoaVar.s();
                    aoaVar.post(new f19(aoaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                s39 s39Var = (s39) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!s39Var.T && !s39Var.S) {
                    s39Var.H = bitmap2;
                    s39Var.n.invalidate();
                    s39Var.d();
                    s39Var.F.b(bitmap3);
                    s39Var.h.post(new o39(s39Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                p69 p69Var = (p69) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = p69Var.e;
                p69Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    p69Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        p69Var.b.serializeToStream(serializedData);
                        li7.s1(p69Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                p69Var.d = z5;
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
                jj9 jj9Var = (jj9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                rhc rhcVar5 = (rhc) obj2;
                whc whcVar = jj9Var.f;
                kj9 kj9Var = jj9Var.w;
                ArrayList arrayList11 = kj9Var.n1;
                sp0 sp0Var = jj9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(am.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(120.0f), Integer.MIN_VALUE));
                }
                ggc E = ggc.E(sp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / am.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = jj9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || jj9Var.c != null || jj9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || jj9Var.c != null) {
                        Context context = jj9Var.getContext();
                        int i19 = jwb.L6;
                        int i20 = kj9.r1;
                        yk5 yk5Var = new yk5(context, i19, 21, 0, 0, false, false, kj9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = jj9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            yk5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = jj9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                yk5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        hxb.h(jwb.h5, kj9Var.H0, yk5Var);
                        ggc k = ggc.k(yk5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (jj9Var.b != null) {
                        for (int i21 = 0; i21 < jj9Var.b.options.size(); i21++) {
                            ggc ggcVar4 = new ggc(30);
                            ggcVar4.m = jj9Var.b.options.get(i21).text;
                            ggcVar4.k = 2131232069;
                            ggcVar4.d = i21;
                            arrayList10.add(ggcVar4);
                            measuredHeight += 50;
                        }
                    } else if (jj9Var.c != null) {
                        for (int i22 = 0; i22 < jj9Var.c.options.size(); i22++) {
                            ggc ggcVar5 = new ggc(30);
                            ggcVar5.m = jj9Var.c.options.get(i22).text;
                            ggcVar5.k = 2131232069;
                            ggcVar5.d = i22;
                            arrayList10.add(ggcVar5);
                            measuredHeight += 50;
                        }
                    } else if (jj9Var.d != null) {
                        if (jj9Var.n == null) {
                            Context context2 = jj9Var.getContext();
                            int i23 = kj9.r1;
                            ij9 ij9Var = new ij9(jj9Var, context2, kj9Var.H0);
                            jj9Var.n = ij9Var;
                            ij9Var.setShowLimitWhenNear(100);
                        }
                        iw3 iw3Var = jj9Var.n.d;
                        if (jj9Var.d.optional) {
                            i4 = 2131745892;
                        } else {
                            i4 = 2131745898;
                        }
                        iw3Var.setHint(jh6.M0(i4, null));
                        ggc k2 = ggc.k(jj9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = kj9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745894;
                            } else {
                                i5 = 2131745897;
                            }
                            arrayList10.add(ggc.D(jh6.M0(i5, null)));
                        } else if (fi3.D(j2)) {
                            arrayList10.add(ggc.D(jh6.M0(2131745893, null)));
                        } else if (ve2.V(li7.s1(kj9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(ggc.D(jh6.M0(2131745896, null)));
                        } else {
                            arrayList10.add(ggc.D(jh6.M0(2131745895, null)));
                        }
                        if (jj9Var.r == null) {
                            l61 l61Var = new l61(kj9Var.H0, jj9Var.getContext(), true);
                            jj9Var.s = l61Var;
                            l61Var.i(jh6.M0(2131745891, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(jj9Var.getContext());
                            jj9Var.r = frameLayout;
                            hxb.h(jwb.h5, kj9Var.H0, frameLayout);
                            jj9Var.r.addView(jj9Var.s, b1f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(jj9Var.getContext());
                            hxb.h(jwb.d7, kj9Var.H0, view);
                            jj9Var.r.addView(view, b1f.a(-1.0f, 1.0f / am.p, 48));
                        }
                        l61 l61Var2 = jj9Var.s;
                        if (!jj9Var.d.optional && TextUtils.isEmpty(jj9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        l61Var2.setEnabled(z2);
                        jj9Var.s.setOnClickListener(new mt8(jj9Var, (byte) 10));
                        ggc k3 = ggc.k(jj9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((ggc) j10.g(1, arrayList10)).j = true;
                    if (kj9Var.k1 && jj9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(jj9Var.getContext());
                        Drawable mutate = jj9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        hxb.x(frameLayout2, mutate, jwb.b7, kj9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        hxb.x(frameLayout2, colorDrawable, jwb.a7, kj9Var.H0, PorterDuff.Mode.SRC_IN);
                        zo2 zo2Var = new zo2(colorDrawable, mutate, 0, 0);
                        zo2Var.x = true;
                        frameLayout2.setBackground(zo2Var);
                        hc6 hc6Var = new hc6(jj9Var.getContext(), null);
                        hc6Var.setTextSize(1, 14.0f);
                        hc6Var.setText(am.K2(jh6.M0(2131745889, null), kj9Var.H0, null));
                        hxb.X(hc6Var, jwb.A6, kj9Var.H0);
                        hc6Var.setGravity(17);
                        frameLayout2.addView(hc6Var, b1f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        ggc k4 = ggc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (whcVar != null) {
                    int i24 = kj9.r1;
                    if (kj9Var.b.getMeasuredHeight() - am.m < am.M(measuredHeight)) {
                        whcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    whcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                bl9 bl9Var = (bl9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                rhc rhcVar6 = (rhc) obj2;
                sk9 sk9Var = bl9Var.d;
                ArrayList arrayList13 = sk9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (sk9Var.y || !sk9Var.z) {
                    ggc q2 = ggc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    ggc q3 = ggc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    ggc q4 = ggc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (sk9Var.e.isEmpty()) {
                        ggc q5 = ggc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        ggc q6 = ggc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        ggc q7 = ggc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        ggc q8 = ggc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        ggc q9 = ggc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        ggc q10 = ggc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        ggc q11 = ggc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        ggc q12 = ggc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        ggc q13 = ggc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        ggc q14 = ggc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        ggc q15 = ggc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        ggc q16 = ggc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !sk9Var.y) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bl9Var.B0(z3);
                return;
            case 11:
                al9 al9Var = (al9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                rhc rhcVar7 = (rhc) obj2;
                zk9 zk9Var = al9Var.P1;
                if (zk9Var != null) {
                    f5b f5bVar6 = zk9Var.b;
                    sk9 sk9Var2 = zk9Var.c;
                    if (f5bVar6 != null && sk9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(al9Var.a).getCurrentTime();
                        arrayList14.add(ggc.u(-1, jh6.M0(2131749711, null)));
                        ArrayList arrayList15 = f5bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            i27++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!al9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) && !q08.p(savedStarGift2.gift)) {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                ggc i28 = t25.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i28.g = z4;
                                arrayList14.add(i28);
                                i26++;
                                z7 = false;
                            }
                        }
                        if (!f5bVar6.i && f5bVar6.j) {
                            if (z7) {
                                arrayList14.add(ggc.g(jh6.M0(2131749710, null)));
                            }
                        } else {
                            int i29 = i26 % 3;
                            int i30 = 6 - i29;
                            for (int i31 = 0; i31 < i30; i31++) {
                                ggc q17 = ggc.q((i31 - i29) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (sk9Var2.f > 0 || al9Var.a2) {
                            al9Var.a2 = true;
                            String M04 = jh6.M0(2131749713, null);
                            ggc ggcVar6 = new ggc(42);
                            ggcVar6.d = -2;
                            ggcVar6.p = M04;
                            arrayList14.add(ggcVar6);
                            HorizontalScrollView horizontalScrollView = al9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(ggc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = sk9Var2.e;
                            int size7 = arrayList16.size();
                            int i32 = 0;
                            while (i32 < size7) {
                                Object obj10 = arrayList16.get(i32);
                                i32++;
                                arrayList14.add(t25.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (sk9Var2.y || !sk9Var2.z) {
                                ggc q18 = ggc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                ggc q19 = ggc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                ggc q20 = ggc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                ggc q21 = ggc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                ggc q22 = ggc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                ggc q23 = ggc.q(15, 35);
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
                rhc rhcVar8 = (rhc) obj2;
                ((ArrayList) obj).add(ggc.k(((jj5) obj3).P1));
                return;
            case 13:
                jm9 jm9Var = (jm9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                rhc rhcVar9 = (rhc) obj2;
                arrayList17.add(ggc.j(1, jm9Var.R1));
                arrayList17.add(ggc.j(3, jm9Var.U1));
                if (jm9Var.Z1 != null) {
                    arrayList17.add(ggc.j(2, jm9Var.S1));
                    return;
                }
                return;
            case 14:
                cq9.R3((cq9[]) obj3, (ArrayList) obj, (rhc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                a2a a2aVar = (a2a) obj3;
                a2aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                a2aVar.e = paint;
                Bitmap bitmap4 = a2aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                a2aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                a2aVar.f = new Matrix();
                r45 r45Var2 = a2aVar.h;
                r45Var2.b((Bitmap) obj2);
                em0.d(r45Var2, a2aVar.s);
                ViewGroup viewGroup = a2aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                rhc rhcVar10 = (rhc) obj2;
                ((ArrayList) obj).add(ggc.k(((jj5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                r9a r9aVar = (r9a) obj3;
                ArrayList arrayList18 = r9aVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i33 = r9aVar.a;
                ArrayList arrayList19 = r9aVar.d;
                if (tL_error4 != null) {
                    if (r9aVar.r) {
                        arrayList19.clear();
                        r9aVar.r = false;
                    }
                    r9aVar.h = true;
                    r9aVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                li7.s1(i33).k4(channels_channelparticipants.users, false);
                li7.s1(i33).d4(channels_channelparticipants.chats, false);
                if (r9aVar.r) {
                    arrayList19.clear();
                    r9aVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i34 = 0;
                while (i34 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i34);
                    i34++;
                    TLObject b2 = li7.s1(i33).b2(fi3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    r9aVar.h = true;
                }
                r9aVar.f = false;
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
                aaa aaaVar = (aaa) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                rhc rhcVar11 = (rhc) obj2;
                int i35 = aaaVar.S1;
                feb febVar = aaaVar.Q1;
                if (febVar != null) {
                    arrayList21.add(ggc.E(am.M(16.0f)));
                    ArrayList arrayList22 = febVar.i;
                    int size11 = arrayList22.size();
                    int i36 = i35;
                    int i37 = 0;
                    while (i37 < size11) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        ca7 ca7Var = (ca7) obj13;
                        int i38 = agb.c;
                        ggc L3 = ggc.L(agb.class);
                        L3.v = 1;
                        L3.A = 0;
                        L3.H = ca7Var;
                        if (ca7Var != null && (storyItem = ca7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        L3.C = j;
                        L3.f = true;
                        L3.w = i35;
                        L3.M(aaaVar.R1.containsKey(Integer.valueOf(ca7Var.f1())));
                        L3.v = 1;
                        arrayList21.add(L3);
                        i36--;
                        if (i36 == 0) {
                            i36 = i35;
                        }
                    }
                    if (febVar.k() || !febVar.r) {
                        while (true) {
                            if (i36 <= 0) {
                                i6 = i35;
                            } else {
                                i6 = i36;
                            }
                            if (i8 < i6) {
                                i8++;
                                ggc q24 = ggc.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(ggc.E(am.M(68.0f)));
                    return;
                }
                return;
            case 22:
                ifa ifaVar = (ifa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ifaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                rhc rhcVar12 = (rhc) obj2;
                ((mja) obj3).c0((ArrayList) obj);
                return;
            case 24:
                wya wyaVar = (wya) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                rhc rhcVar13 = (rhc) obj2;
                LinearLayout linearLayout = wyaVar.P1;
                if (linearLayout != null) {
                    arrayList23.add(ggc.k(linearLayout));
                }
                LinearLayout linearLayout2 = wyaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList23.add(ggc.k(linearLayout2));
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
                j7b j7bVar = (j7b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                rhc rhcVar14 = (rhc) obj2;
                arrayList24.add(ggc.v(jh6.M0(2131743786, null)));
                ArrayList w = o5b.v(j7bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i39 = 0;
                    int i40 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !j7bVar.Q1) {
                            i39++;
                        } else {
                            arrayList24.add(f7b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = j7bVar.Q1;
                    if (!z8 && i39 > 0) {
                        if (z8) {
                            i7 = 2131747503;
                        } else {
                            i7 = 2131747494;
                        }
                        String M05 = jh6.M0(i7, null);
                        int i41 = b7b.b;
                        ggc L4 = ggc.L(b7b.class);
                        L4.d = -1;
                        L4.m = M05;
                        L4.f = !j7bVar.Q1;
                        L4.r = true;
                        arrayList24.add(L4);
                    }
                } else {
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                    arrayList24.add(ggc.p(31));
                }
                arrayList24.add(ggc.k(j7bVar.O1));
                return;
        }
    }
}
