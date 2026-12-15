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
public final class fr8 implements qmc {
    public final byte a;
    public final Object b;

    public fr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fr8.b(java.lang.Object, java.lang.Object):void");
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
        aba abaVar = (aba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        zaa zaaVar = abaVar.X1;
        zaa zaaVar2 = abaVar.W1;
        TLRPC.User user = abaVar.P1;
        zaa zaaVar3 = abaVar.V1;
        if (zaaVar3 != null) {
            ArrayList arrayList2 = zaaVar3.d;
            if (zaaVar2 != null) {
                ArrayList arrayList3 = zaaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(dlc.h(abaVar.a).e()));
                arrayList.add(gic.G(3, bm.M(64.0f)));
                int i5 = 29;
                if (zaaVar != null && !TextUtils.isEmpty(zaaVar.c.q)) {
                    ArrayList arrayList4 = zaaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(si3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(si3.d(tLObject)));
                            gic x = gic.x(tLObject);
                            if (si3.d(tLObject) == si3.d(abaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (zaaVar.f) {
                        arrayList.add(gic.p(29));
                        arrayList.add(gic.p(29));
                        arrayList.add(gic.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(gic.k(abaVar.U1));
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
                        if (si3.d((TLObject) obj4) == si3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(si3.d(user)))) {
                                if (bf2.V(abaVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749220;
                                }
                                arrayList.add(gic.s(hi6.M0(i4, null)));
                                hashSet.add(Long.valueOf(si3.d(user)));
                                gic x2 = gic.x(user);
                                if (si3.d(user) == si3.d(abaVar.R1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                x2.N(z6);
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
                    if (!hashSet.contains(Long.valueOf(si3.d(tLObject2)))) {
                        if (z) {
                            if (bf2.V(abaVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749220;
                            }
                            arrayList.add(gic.s(hi6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject2)));
                        gic x3 = gic.x(tLObject2);
                        if (si3.d(tLObject2) == si3.d(abaVar.R1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        x3.N(z5);
                        arrayList.add(x3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (zaaVar3.f) {
                    arrayList.add(gic.p(i10));
                    arrayList.add(gic.p(i10));
                    arrayList.add(gic.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(si3.d(user)))) {
                    if (bf2.V(abaVar.O1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749149;
                    }
                    arrayList.add(gic.s(hi6.M0(i2, null)));
                    hashSet.add(Long.valueOf(si3.d(user)));
                    gic x4 = gic.x(user);
                    if (si3.d(user) == si3.d(abaVar.R1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    x4.N(z4);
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
                    if (!hashSet.contains(Long.valueOf(si3.d(tLObject3)))) {
                        if (z2) {
                            if (bf2.V(abaVar.O1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749149;
                            }
                            arrayList.add(gic.s(hi6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject3)));
                        gic x5 = gic.x(tLObject3);
                        if (si3.d(tLObject3) == si3.d(abaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && zaaVar2.f) {
                    arrayList.add(gic.p(i10));
                    arrayList.add(gic.p(i10));
                    arrayList.add(gic.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        fba fbaVar = (fba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        u6b u6bVar = fbaVar.P1;
        if (u6bVar == null) {
            return;
        }
        ArrayList arrayList2 = u6bVar.l;
        arrayList.add(gic.F(bm.M(16.0f)));
        if (u6bVar.i && arrayList2.isEmpty()) {
            gic q = gic.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            gic q2 = gic.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            gic q3 = gic.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            gic q4 = gic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            gic q5 = gic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            gic q6 = gic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            gic q7 = gic.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            gic q8 = gic.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            gic q9 = gic.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(fbaVar.O1))) {
                    int i5 = i35.b;
                    gic M = gic.M(i35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = fbaVar.Q1;
                    int i6 = savedStarGift.msg_id;
                    if (i6 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i6;
                    }
                    M.N(hashSet.contains(Long.valueOf(j)));
                    M.v = 1;
                    arrayList.add(M);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (u6bVar.i || !u6bVar.j) {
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
                    gic q10 = gic.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(gic.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        j0b j0bVar = (j0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        LinearLayout linearLayout = j0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(gic.k(linearLayout));
        }
        LinearLayout linearLayout2 = j0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(gic.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        String str;
        x0b x0bVar = (x0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        ArrayList arrayList2 = x0bVar.U1;
        boolean z = x0bVar.l2;
        pf0 pf0Var = x0bVar.X1;
        ArrayList arrayList3 = x0bVar.S1;
        ArrayList arrayList4 = x0bVar.R1;
        pf0 pf0Var2 = x0bVar.W1;
        pf0 pf0Var3 = x0bVar.V1;
        ArrayList arrayList5 = x0bVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(gic.F(bm.M(315.0f)));
            int i = 0;
            pf0Var3.a = 0;
            pf0Var3.b();
            pf0Var2.a = 0;
            pf0Var2.b();
            pf0Var.a = 0;
            pf0Var.b();
            int i2 = x0bVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(gic.g(bm.V2(hi6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(u0b.i(i2, new t0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(gic.g(bm.V2(hi6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(u0b.i(i2, new t0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(gic.g(bm.V2(hi6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(u0b.i(i2, new t0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(gic.g(bm.V2(hi6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(u0b.i(i2, new t0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        t8b t8bVar = (t8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        arrayList.add(gic.k(t8bVar.O1));
        arrayList.add(gic.v(hi6.M0(2131743770, null)));
        ArrayList r = d7b.v(t8bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!t8bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = u8b.b;
                    gic M = gic.M(u8b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = hi6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    M.n = e;
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = t8bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747487;
                } else {
                    i = 2131747478;
                }
                String M0 = hi6.M0(i, null);
                int i7 = q8b.b;
                gic M2 = gic.M(q8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !t8bVar.T1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(gic.p(31));
            arrayList.add(gic.p(31));
            arrayList.add(gic.p(31));
        }
        arrayList.add(gic.k(t8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        y8b y8bVar = (y8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rjc rjcVar = (rjc) obj2;
        long j = y8bVar.O1;
        ms0 ms0Var = y8bVar.P1;
        arrayList.add(gic.m(ms0Var));
        boolean z = y8bVar.U1;
        if (z) {
            arrayList.add(gic.v(hi6.M0(2131743770, null)));
        }
        ArrayList w = d7b.v(y8bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !y8bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(u8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747478;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(gic.k(ms0Var));
                    arrayList.add(gic.v(hi6.M0(2131743770, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(u8b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(u8b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = y8bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747487;
                            }
                            String M0 = hi6.M0(i5, null);
                            int i9 = q8b.b;
                            gic M = gic.M(q8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !y8bVar.W1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        y8bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = y8bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747487;
                        }
                        String M02 = hi6.M0(i5, null);
                        int i10 = q8b.b;
                        gic M2 = gic.M(q8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !y8bVar.W1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(u8b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(gic.p(31));
                arrayList.add(gic.p(31));
                arrayList.add(gic.p(31));
            }
        }
        arrayList.add(gic.k(y8bVar.Q1));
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
                rjc rjcVar = (rjc) obj2;
                ebb ebbVar = ((gr8) obj3).P1;
                if (ebbVar != null) {
                    arrayList.add(gic.F(bm.M(12.0f)));
                    arrayList.add(gic.h(0, 0, ebbVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                cs8 cs8Var = (cs8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                rjc rjcVar2 = (rjc) obj2;
                String M0 = hi6.M0(2131754261, null);
                gic gicVar = new gic(2);
                gicVar.m = M0;
                gicVar.k = 2131623947;
                arrayList2.add(gicVar);
                gic i9 = gic.i(1, hi6.M0(2131754262, null));
                i9.N(cs8Var.n);
                arrayList2.add(i9);
                arrayList2.add(gic.D(2, null));
                if (cs8Var.n) {
                    arrayList2.add(gic.v(hi6.M0(2131746519, null)));
                    int[] a = rwa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) cs8Var.getMessagesController().n4.Q1.f());
                    id8 id8Var = new id8((byte) 9);
                    qwa qwaVar = new qwa();
                    qwaVar.c = a;
                    qwaVar.d = (byte) 20;
                    qwaVar.e = id8Var;
                    cs8Var.b.d((int) Utilities.k(cs8Var.r, 10000L, 0L), qwaVar, new lb7(cs8Var, (byte) 18));
                    arrayList2.add(gic.j(3, cs8Var.b));
                    if (cs8Var.r > 0) {
                        str = cs8Var.b0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(gic.D(4, str));
                    TLRPC.Chat M02 = cs8Var.getMessagesController().M0(Long.valueOf(cs8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        cs8Var.c.setLink(cs8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(gic.v(hi6.M0(2131752353, null)));
                        arrayList2.add(gic.j(5, cs8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                gs8 gs8Var = (gs8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                rjc rjcVar3 = (rjc) obj2;
                ArrayList arrayList4 = gs8Var.e;
                ArrayList arrayList5 = gs8Var.n;
                if (gs8Var.d == null) {
                    arrayList3.add(gic.q(-1, 7));
                    arrayList3.add(gic.q(-2, 7));
                    arrayList3.add(gic.q(-3, 7));
                    gs8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(gs8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(gic.s(hi6.M0(2131745362, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        gic gicVar2 = new gic(33);
                        gicVar2.H = (ab7) obj4;
                        arrayList3.add(gicVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(gic.s(hi6.M0(2131745363, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        gic gicVar3 = new gic(33);
                        gicVar3.H = (ab7) obj5;
                        arrayList3.add(gicVar3);
                    }
                }
                if (gs8Var.w || ((gs8Var.N && !gs8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !gs8Var.s))) {
                    arrayList3.add(gic.q(gs8Var.M * 3, 7));
                    arrayList3.add(gic.q((gs8Var.M * 3) + 1, 7));
                    arrayList3.add(gic.q((gs8Var.M * 3) + 2, 7));
                }
                gs8Var.R = arrayList3.isEmpty();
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
                h55 h55Var = profileActivity.j7;
                h55Var.c((Bitmap) obj2);
                em0.d(h55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                f39 f39Var = (f39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                rjc rjcVar4 = (rjc) obj2;
                yxb yxbVar = f39Var.c;
                lpa lpaVar = f39Var.a;
                u6b u6bVar = f39Var.e;
                if (u6bVar != null) {
                    if ((!u6bVar.e || u6bVar.g != 783) && u6bVar.l.size() <= 0) {
                        u6b u6bVar2 = f39Var.e;
                        if (u6bVar2.j && !u6bVar2.i) {
                            return;
                        }
                    }
                    u6b u6bVar3 = f39Var.e;
                    if (u6bVar3 != null && (i3 = u6bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    u6b u6bVar4 = f39Var.e;
                    if (u6bVar4 != null) {
                        ArrayList arrayList7 = u6bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = f39Var.d;
                            int i14 = i35.b;
                            gic M = gic.M(i35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z6;
                            if (f39Var.h && (f39Var.e != lpaVar.d || savedStarGift.pinned_to_top)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            M.h = z;
                            arrayList6.add(M);
                            i12--;
                            if (i12 == 0) {
                                i12 = 3;
                            }
                        }
                        u6b u6bVar5 = f39Var.e;
                        if (u6bVar5.i || !u6bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    gic q = gic.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (lpaVar.d == f39Var.e) {
                        arrayList6.add(gic.F(bm.M(20.0f)));
                        if (lpaVar.c == dlc.h(f39Var.b).e()) {
                            int i16 = cyb.t6;
                            int u0 = cyb.u0(i16, yxbVar);
                            String M03 = hi6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i17 = g39.b;
                            gic M3 = gic.M(g39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = yxbVar;
                            M3.I = Integer.valueOf(i16);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(gic.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(gic.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (f39Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, gic.F(bm.M(f)));
                    }
                    if (f39Var.f.getSpanCount() != max) {
                        bm.f3(new r29(f39Var, max, (byte) 1));
                    }
                    lpaVar.s();
                    lpaVar.post(new l29(lpaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                x49 x49Var = (x49) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!x49Var.T && !x49Var.S) {
                    x49Var.H = bitmap2;
                    x49Var.n.invalidate();
                    x49Var.d();
                    x49Var.F.c(bitmap3);
                    x49Var.h.post(new t49(x49Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                t79 t79Var = (t79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = t79Var.e;
                t79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    t79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        t79Var.b.serializeToStream(serializedData);
                        lj7.s1(t79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                t79Var.d = z5;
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
                nk9 nk9Var = (nk9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                rjc rjcVar5 = (rjc) obj2;
                wjc wjcVar = nk9Var.f;
                ok9 ok9Var = nk9Var.w;
                ArrayList arrayList11 = ok9Var.n1;
                sp0 sp0Var = nk9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                }
                gic F = gic.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = nk9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || nk9Var.c != null || nk9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || nk9Var.c != null) {
                        Context context = nk9Var.getContext();
                        int i19 = cyb.F6;
                        int i20 = ok9.r1;
                        vl5 vl5Var = new vl5(context, i19, 21, 0, 0, false, false, ok9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = nk9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            vl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = nk9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                vl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        ezb.h(cyb.b5, ok9Var.H0, vl5Var);
                        gic k = gic.k(vl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (nk9Var.b != null) {
                        for (int i21 = 0; i21 < nk9Var.b.options.size(); i21++) {
                            gic gicVar4 = new gic(30);
                            gicVar4.m = nk9Var.b.options.get(i21).text;
                            gicVar4.k = 2131232069;
                            gicVar4.d = i21;
                            arrayList10.add(gicVar4);
                            measuredHeight += 50;
                        }
                    } else if (nk9Var.c != null) {
                        for (int i22 = 0; i22 < nk9Var.c.options.size(); i22++) {
                            gic gicVar5 = new gic(30);
                            gicVar5.m = nk9Var.c.options.get(i22).text;
                            gicVar5.k = 2131232069;
                            gicVar5.d = i22;
                            arrayList10.add(gicVar5);
                            measuredHeight += 50;
                        }
                    } else if (nk9Var.d != null) {
                        if (nk9Var.n == null) {
                            Context context2 = nk9Var.getContext();
                            int i23 = ok9.r1;
                            mk9 mk9Var = new mk9(nk9Var, context2, ok9Var.H0);
                            nk9Var.n = mk9Var;
                            mk9Var.setShowLimitWhenNear(100);
                        }
                        yw3 yw3Var = nk9Var.n.d;
                        if (nk9Var.d.optional) {
                            i4 = 2131745876;
                        } else {
                            i4 = 2131745882;
                        }
                        yw3Var.setHint(hi6.M0(i4, null));
                        gic k2 = gic.k(nk9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = ok9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745878;
                            } else {
                                i5 = 2131745881;
                            }
                            arrayList10.add(gic.E(hi6.M0(i5, null)));
                        } else if (si3.D(j2)) {
                            arrayList10.add(gic.E(hi6.M0(2131745877, null)));
                        } else if (bf2.V(lj7.s1(ok9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(gic.E(hi6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(gic.E(hi6.M0(2131745879, null)));
                        }
                        if (nk9Var.r == null) {
                            o61 o61Var = new o61(ok9Var.H0, nk9Var.getContext(), true);
                            nk9Var.s = o61Var;
                            o61Var.i(hi6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(nk9Var.getContext());
                            nk9Var.r = frameLayout;
                            ezb.h(cyb.b5, ok9Var.H0, frameLayout);
                            nk9Var.r.addView(nk9Var.s, h3f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(nk9Var.getContext());
                            ezb.h(cyb.X6, ok9Var.H0, view);
                            nk9Var.r.addView(view, h3f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        o61 o61Var2 = nk9Var.s;
                        if (!nk9Var.d.optional && TextUtils.isEmpty(nk9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                        nk9Var.s.setOnClickListener(new pu8(nk9Var, (byte) 10));
                        gic k3 = gic.k(nk9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((gic) o40.h(1, arrayList10)).j = true;
                    if (ok9Var.k1 && nk9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(nk9Var.getContext());
                        Drawable mutate = nk9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        ezb.x(frameLayout2, mutate, cyb.V6, ok9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        ezb.x(frameLayout2, colorDrawable, cyb.U6, ok9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        fd6 fd6Var = new fd6(nk9Var.getContext(), null);
                        fd6Var.setTextSize(1, 14.0f);
                        fd6Var.setText(bm.K2(hi6.M0(2131745873, null), ok9Var.H0, null));
                        ezb.X(fd6Var, cyb.u6, ok9Var.H0);
                        fd6Var.setGravity(17);
                        frameLayout2.addView(fd6Var, h3f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        gic k4 = gic.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (wjcVar != null) {
                    int i24 = ok9.r1;
                    if (ok9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        wjcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    wjcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                hm9 hm9Var = (hm9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                rjc rjcVar6 = (rjc) obj2;
                xl9 xl9Var = hm9Var.d;
                ArrayList arrayList13 = xl9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(i35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (xl9Var.y || !xl9Var.z) {
                    gic q2 = gic.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    gic q3 = gic.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    gic q4 = gic.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (xl9Var.e.isEmpty()) {
                        gic q5 = gic.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        gic q6 = gic.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        gic q7 = gic.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        gic q8 = gic.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        gic q9 = gic.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        gic q10 = gic.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        gic q11 = gic.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        gic q12 = gic.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        gic q13 = gic.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        gic q14 = gic.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        gic q15 = gic.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        gic q16 = gic.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !xl9Var.y) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                hm9Var.A0(z3);
                return;
            case 11:
                gm9 gm9Var = (gm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                rjc rjcVar7 = (rjc) obj2;
                fm9 fm9Var = gm9Var.P1;
                if (fm9Var != null) {
                    u6b u6bVar6 = fm9Var.b;
                    xl9 xl9Var2 = fm9Var.c;
                    if (u6bVar6 != null && xl9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(gm9Var.a).getCurrentTime();
                        arrayList14.add(gic.u(-1, hi6.M0(2131749704, null)));
                        ArrayList arrayList15 = u6bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            i27++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!gm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !v18.p(savedStarGift2.gift)) {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                gic i28 = i35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i28.g = z4;
                                arrayList14.add(i28);
                                i26++;
                                z7 = false;
                            }
                        }
                        if (!u6bVar6.i && u6bVar6.j) {
                            if (z7) {
                                arrayList14.add(gic.g(hi6.M0(2131749703, null)));
                            }
                        } else {
                            int i29 = i26 % 3;
                            int i30 = 6 - i29;
                            for (int i31 = 0; i31 < i30; i31++) {
                                gic q17 = gic.q((i31 - i29) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (xl9Var2.f > 0 || gm9Var.e2) {
                            gm9Var.e2 = true;
                            String M04 = hi6.M0(2131749706, null);
                            gic gicVar6 = new gic(42);
                            gicVar6.d = -2;
                            gicVar6.p = M04;
                            arrayList14.add(gicVar6);
                            HorizontalScrollView horizontalScrollView = gm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(gic.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = xl9Var2.e;
                            int size7 = arrayList16.size();
                            int i32 = 0;
                            while (i32 < size7) {
                                Object obj10 = arrayList16.get(i32);
                                i32++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(i35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (xl9Var2.y || !xl9Var2.z) {
                                gic q18 = gic.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                gic q19 = gic.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                gic q20 = gic.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                gic q21 = gic.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                gic q22 = gic.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                gic q23 = gic.q(15, 35);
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
                rjc rjcVar8 = (rjc) obj2;
                ((ArrayList) obj).add(gic.k(((gk5) obj3).P1));
                return;
            case 13:
                qn9 qn9Var = (qn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                rjc rjcVar9 = (rjc) obj2;
                arrayList17.add(gic.j(1, qn9Var.R1));
                arrayList17.add(gic.j(3, qn9Var.U1));
                if (qn9Var.Z1 != null) {
                    arrayList17.add(gic.j(2, qn9Var.S1));
                    return;
                }
                return;
            case 14:
                jr9.R3((jr9[]) obj3, (ArrayList) obj, (rjc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                j3a j3aVar = (j3a) obj3;
                j3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                j3aVar.e = paint;
                Bitmap bitmap4 = j3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                j3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                j3aVar.f = new Matrix();
                h55 h55Var2 = j3aVar.h;
                h55Var2.c((Bitmap) obj2);
                em0.d(h55Var2, j3aVar.s);
                ViewGroup viewGroup = j3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                rjc rjcVar10 = (rjc) obj2;
                ((ArrayList) obj).add(gic.k(((gk5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                zaa zaaVar = (zaa) obj3;
                ArrayList arrayList18 = zaaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i33 = zaaVar.a;
                ArrayList arrayList19 = zaaVar.d;
                if (tL_error4 != null) {
                    if (zaaVar.r) {
                        arrayList19.clear();
                        zaaVar.r = false;
                    }
                    zaaVar.h = true;
                    zaaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                lj7.s1(i33).k4(channels_channelparticipants.users, false);
                lj7.s1(i33).d4(channels_channelparticipants.chats, false);
                if (zaaVar.r) {
                    arrayList19.clear();
                    zaaVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i34 = 0;
                while (i34 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i34);
                    i34++;
                    TLObject b2 = lj7.s1(i33).b2(si3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    zaaVar.h = true;
                }
                zaaVar.f = false;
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
                iba ibaVar = (iba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                rjc rjcVar11 = (rjc) obj2;
                int i35 = ibaVar.S1;
                ufb ufbVar = ibaVar.Q1;
                if (ufbVar != null) {
                    arrayList21.add(gic.F(bm.M(16.0f)));
                    ArrayList arrayList22 = ufbVar.i;
                    int size11 = arrayList22.size();
                    int i36 = i35;
                    int i37 = 0;
                    while (i37 < size11) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        ab7 ab7Var = (ab7) obj13;
                        int i38 = thb.c;
                        gic M4 = gic.M(thb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = ab7Var;
                        if (ab7Var != null && (storyItem = ab7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        M4.C = j;
                        M4.f = true;
                        M4.w = i35;
                        M4.N(ibaVar.R1.containsKey(Integer.valueOf(ab7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i36--;
                        if (i36 == 0) {
                            i36 = i35;
                        }
                    }
                    if (ufbVar.k() || !ufbVar.r) {
                        while (true) {
                            if (i36 <= 0) {
                                i6 = i35;
                            } else {
                                i6 = i36;
                            }
                            if (i8 < i6) {
                                i8++;
                                gic q24 = gic.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(gic.F(bm.M(68.0f)));
                    return;
                }
                return;
            case 22:
                qga qgaVar = (qga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qgaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                rjc rjcVar12 = (rjc) obj2;
                ((zka) obj3).c0((ArrayList) obj);
                return;
            case 24:
                e(obj, obj2);
                return;
            case 25:
                f(obj, obj2);
                return;
            case 26:
                ((j9b) obj3).G0((ArrayList) obj, (rjc) obj2);
                return;
            case 27:
                g(obj, obj2);
                return;
            case 28:
                h(obj, obj2);
                return;
            default:
                z8b z8bVar = (z8b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                rjc rjcVar13 = (rjc) obj2;
                arrayList23.add(gic.v(hi6.M0(2131743770, null)));
                ArrayList w = d7b.v(z8bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i39 = 0;
                    int i40 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !z8bVar.Q1) {
                            i39++;
                        } else {
                            arrayList23.add(u8b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = z8bVar.Q1;
                    if (!z8 && i39 > 0) {
                        if (z8) {
                            i7 = 2131747487;
                        } else {
                            i7 = 2131747478;
                        }
                        String M05 = hi6.M0(i7, null);
                        int i41 = q8b.b;
                        gic M5 = gic.M(q8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = !z8bVar.Q1;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                } else {
                    arrayList23.add(gic.p(31));
                    arrayList23.add(gic.p(31));
                    arrayList23.add(gic.p(31));
                    arrayList23.add(gic.p(31));
                    arrayList23.add(gic.p(31));
                }
                arrayList23.add(gic.k(z8bVar.O1));
                return;
        }
    }
}
