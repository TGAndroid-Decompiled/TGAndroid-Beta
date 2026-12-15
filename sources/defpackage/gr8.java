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
public final class gr8 implements smc {
    public final byte a;
    public final Object b;

    public gr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gr8.b(java.lang.Object, java.lang.Object):void");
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
        bba bbaVar = (bba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        aba abaVar = bbaVar.X1;
        aba abaVar2 = bbaVar.W1;
        TLRPC.User user = bbaVar.P1;
        aba abaVar3 = bbaVar.V1;
        if (abaVar3 != null) {
            ArrayList arrayList2 = abaVar3.d;
            if (abaVar2 != null) {
                ArrayList arrayList3 = abaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(glc.h(bbaVar.a).e()));
                arrayList.add(iic.G(3, bm.M(64.0f)));
                int i5 = 29;
                if (abaVar != null && !TextUtils.isEmpty(abaVar.c.q)) {
                    ArrayList arrayList4 = abaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(si3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(si3.d(tLObject)));
                            iic x = iic.x(tLObject);
                            if (si3.d(tLObject) == si3.d(bbaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (abaVar.f) {
                        arrayList.add(iic.p(29));
                        arrayList.add(iic.p(29));
                        arrayList.add(iic.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(iic.k(bbaVar.U1));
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
                                if (bf2.V(bbaVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749220;
                                }
                                arrayList.add(iic.s(ii6.M0(i4, null)));
                                hashSet.add(Long.valueOf(si3.d(user)));
                                iic x2 = iic.x(user);
                                if (si3.d(user) == si3.d(bbaVar.R1)) {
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
                            if (bf2.V(bbaVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749220;
                            }
                            arrayList.add(iic.s(ii6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject2)));
                        iic x3 = iic.x(tLObject2);
                        if (si3.d(tLObject2) == si3.d(bbaVar.R1)) {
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
                if (abaVar3.f) {
                    arrayList.add(iic.p(i10));
                    arrayList.add(iic.p(i10));
                    arrayList.add(iic.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(si3.d(user)))) {
                    if (bf2.V(bbaVar.O1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749149;
                    }
                    arrayList.add(iic.s(ii6.M0(i2, null)));
                    hashSet.add(Long.valueOf(si3.d(user)));
                    iic x4 = iic.x(user);
                    if (si3.d(user) == si3.d(bbaVar.R1)) {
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
                            if (bf2.V(bbaVar.O1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749149;
                            }
                            arrayList.add(iic.s(ii6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject3)));
                        iic x5 = iic.x(tLObject3);
                        if (si3.d(tLObject3) == si3.d(bbaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && abaVar2.f) {
                    arrayList.add(iic.p(i10));
                    arrayList.add(iic.p(i10));
                    arrayList.add(iic.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        gba gbaVar = (gba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        v6b v6bVar = gbaVar.P1;
        if (v6bVar == null) {
            return;
        }
        ArrayList arrayList2 = v6bVar.l;
        arrayList.add(iic.F(bm.M(16.0f)));
        if (v6bVar.i && arrayList2.isEmpty()) {
            iic q = iic.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            iic q2 = iic.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            iic q3 = iic.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            iic q4 = iic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            iic q5 = iic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            iic q6 = iic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            iic q7 = iic.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            iic q8 = iic.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            iic q9 = iic.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(gbaVar.O1))) {
                    int i5 = j35.b;
                    iic M = iic.M(j35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = gbaVar.Q1;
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
            if (v6bVar.i || !v6bVar.j) {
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
                    iic q10 = iic.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(iic.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        k0b k0bVar = (k0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        LinearLayout linearLayout = k0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(iic.k(linearLayout));
        }
        LinearLayout linearLayout2 = k0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(iic.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        String str;
        y0b y0bVar = (y0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        ArrayList arrayList2 = y0bVar.U1;
        boolean z = y0bVar.l2;
        pf0 pf0Var = y0bVar.X1;
        ArrayList arrayList3 = y0bVar.S1;
        ArrayList arrayList4 = y0bVar.R1;
        pf0 pf0Var2 = y0bVar.W1;
        pf0 pf0Var3 = y0bVar.V1;
        ArrayList arrayList5 = y0bVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(iic.F(bm.M(315.0f)));
            int i = 0;
            pf0Var3.a = 0;
            pf0Var3.b();
            pf0Var2.a = 0;
            pf0Var2.b();
            pf0Var.a = 0;
            pf0Var.b();
            int i2 = y0bVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(iic.g(bm.V2(ii6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(iic.g(bm.V2(ii6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(iic.g(bm.V2(ii6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(iic.g(bm.V2(ii6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(v0b.i(i2, new u0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        u8b u8bVar = (u8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        arrayList.add(iic.k(u8bVar.O1));
        arrayList.add(iic.v(ii6.M0(2131743770, null)));
        ArrayList r = e7b.v(u8bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!u8bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = v8b.b;
                    iic M = iic.M(v8b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = ii6.H(' ', "StarsCount", (int) j);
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
            boolean z = u8bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747487;
                } else {
                    i = 2131747478;
                }
                String M0 = ii6.M0(i, null);
                int i7 = r8b.b;
                iic M2 = iic.M(r8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !u8bVar.T1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(iic.p(31));
            arrayList.add(iic.p(31));
            arrayList.add(iic.p(31));
        }
        arrayList.add(iic.k(u8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        z8b z8bVar = (z8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        long j = z8bVar.O1;
        ms0 ms0Var = z8bVar.P1;
        arrayList.add(iic.m(ms0Var));
        boolean z = z8bVar.U1;
        if (z) {
            arrayList.add(iic.v(ii6.M0(2131743770, null)));
        }
        ArrayList w = e7b.v(z8bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !z8bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(v8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747478;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(iic.k(ms0Var));
                    arrayList.add(iic.v(ii6.M0(2131743770, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(v8b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(v8b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = z8bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747487;
                            }
                            String M0 = ii6.M0(i5, null);
                            int i9 = r8b.b;
                            iic M = iic.M(r8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !z8bVar.W1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        z8bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = z8bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747487;
                        }
                        String M02 = ii6.M0(i5, null);
                        int i10 = r8b.b;
                        iic M2 = iic.M(r8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !z8bVar.W1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(v8b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(iic.p(31));
                arrayList.add(iic.p(31));
                arrayList.add(iic.p(31));
            }
        }
        arrayList.add(iic.k(z8bVar.Q1));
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
                tjc tjcVar = (tjc) obj2;
                fbb fbbVar = ((hr8) obj3).P1;
                if (fbbVar != null) {
                    arrayList.add(iic.F(bm.M(12.0f)));
                    arrayList.add(iic.h(0, 0, fbbVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                ds8 ds8Var = (ds8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                tjc tjcVar2 = (tjc) obj2;
                String M0 = ii6.M0(2131754261, null);
                iic iicVar = new iic(2);
                iicVar.m = M0;
                iicVar.k = 2131623947;
                arrayList2.add(iicVar);
                iic i9 = iic.i(1, ii6.M0(2131754262, null));
                i9.N(ds8Var.n);
                arrayList2.add(i9);
                arrayList2.add(iic.D(2, null));
                if (ds8Var.n) {
                    arrayList2.add(iic.v(ii6.M0(2131746519, null)));
                    int[] a = swa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) ds8Var.getMessagesController().n4.Q1.f());
                    jd8 jd8Var = new jd8((byte) 9);
                    rwa rwaVar = new rwa();
                    rwaVar.c = a;
                    rwaVar.d = (byte) 20;
                    rwaVar.e = jd8Var;
                    ds8Var.b.d((int) Utilities.k(ds8Var.r, 10000L, 0L), rwaVar, new mb7(ds8Var, (byte) 18));
                    arrayList2.add(iic.j(3, ds8Var.b));
                    if (ds8Var.r > 0) {
                        str = ds8Var.b0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(iic.D(4, str));
                    TLRPC.Chat M02 = ds8Var.getMessagesController().M0(Long.valueOf(ds8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        ds8Var.c.setLink(ds8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(iic.v(ii6.M0(2131752353, null)));
                        arrayList2.add(iic.j(5, ds8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hs8 hs8Var = (hs8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                tjc tjcVar3 = (tjc) obj2;
                ArrayList arrayList4 = hs8Var.e;
                ArrayList arrayList5 = hs8Var.n;
                if (hs8Var.d == null) {
                    arrayList3.add(iic.q(-1, 7));
                    arrayList3.add(iic.q(-2, 7));
                    arrayList3.add(iic.q(-3, 7));
                    hs8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(hs8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(iic.s(ii6.M0(2131745362, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        iic iicVar2 = new iic(33);
                        iicVar2.H = (bb7) obj4;
                        arrayList3.add(iicVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(iic.s(ii6.M0(2131745363, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        iic iicVar3 = new iic(33);
                        iicVar3.H = (bb7) obj5;
                        arrayList3.add(iicVar3);
                    }
                }
                if (hs8Var.w || ((hs8Var.N && !hs8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !hs8Var.s))) {
                    arrayList3.add(iic.q(hs8Var.M * 3, 7));
                    arrayList3.add(iic.q((hs8Var.M * 3) + 1, 7));
                    arrayList3.add(iic.q((hs8Var.M * 3) + 2, 7));
                }
                hs8Var.R = arrayList3.isEmpty();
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
                i55 i55Var = profileActivity.j7;
                i55Var.c((Bitmap) obj2);
                em0.d(i55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                g39 g39Var = (g39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                tjc tjcVar4 = (tjc) obj2;
                ayb aybVar = g39Var.c;
                mpa mpaVar = g39Var.a;
                v6b v6bVar = g39Var.e;
                if (v6bVar != null) {
                    if ((!v6bVar.e || v6bVar.g != 783) && v6bVar.l.size() <= 0) {
                        v6b v6bVar2 = g39Var.e;
                        if (v6bVar2.j && !v6bVar2.i) {
                            return;
                        }
                    }
                    v6b v6bVar3 = g39Var.e;
                    if (v6bVar3 != null && (i3 = v6bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    v6b v6bVar4 = g39Var.e;
                    if (v6bVar4 != null) {
                        ArrayList arrayList7 = v6bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = g39Var.d;
                            int i14 = j35.b;
                            iic M = iic.M(j35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z6;
                            if (g39Var.h && (g39Var.e != mpaVar.d || savedStarGift.pinned_to_top)) {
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
                        v6b v6bVar5 = g39Var.e;
                        if (v6bVar5.i || !v6bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    iic q = iic.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (mpaVar.d == g39Var.e) {
                        arrayList6.add(iic.F(bm.M(20.0f)));
                        if (mpaVar.c == glc.h(g39Var.b).e()) {
                            int i16 = eyb.t6;
                            int u0 = eyb.u0(i16, aybVar);
                            String M03 = ii6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i17 = h39.b;
                            iic M3 = iic.M(h39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = aybVar;
                            M3.I = Integer.valueOf(i16);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(iic.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(iic.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (g39Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, iic.F(bm.M(f)));
                    }
                    if (g39Var.f.getSpanCount() != max) {
                        bm.f3(new s29(g39Var, max, (byte) 1));
                    }
                    mpaVar.s();
                    mpaVar.post(new m29(mpaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                y49 y49Var = (y49) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!y49Var.T && !y49Var.S) {
                    y49Var.H = bitmap2;
                    y49Var.n.invalidate();
                    y49Var.d();
                    y49Var.F.c(bitmap3);
                    y49Var.h.post(new u49(y49Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                u79 u79Var = (u79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = u79Var.e;
                u79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    u79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        u79Var.b.serializeToStream(serializedData);
                        mj7.s1(u79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                u79Var.d = z5;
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
                ok9 ok9Var = (ok9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                tjc tjcVar5 = (tjc) obj2;
                yjc yjcVar = ok9Var.f;
                pk9 pk9Var = ok9Var.w;
                ArrayList arrayList11 = pk9Var.n1;
                sp0 sp0Var = ok9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                }
                iic F = iic.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ok9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ok9Var.c != null || ok9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ok9Var.c != null) {
                        Context context = ok9Var.getContext();
                        int i19 = eyb.F6;
                        int i20 = pk9.r1;
                        wl5 wl5Var = new wl5(context, i19, 21, 0, 0, false, false, pk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ok9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            wl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ok9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                wl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        gzb.h(eyb.b5, pk9Var.H0, wl5Var);
                        iic k = iic.k(wl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (ok9Var.b != null) {
                        for (int i21 = 0; i21 < ok9Var.b.options.size(); i21++) {
                            iic iicVar4 = new iic(30);
                            iicVar4.m = ok9Var.b.options.get(i21).text;
                            iicVar4.k = 2131232069;
                            iicVar4.d = i21;
                            arrayList10.add(iicVar4);
                            measuredHeight += 50;
                        }
                    } else if (ok9Var.c != null) {
                        for (int i22 = 0; i22 < ok9Var.c.options.size(); i22++) {
                            iic iicVar5 = new iic(30);
                            iicVar5.m = ok9Var.c.options.get(i22).text;
                            iicVar5.k = 2131232069;
                            iicVar5.d = i22;
                            arrayList10.add(iicVar5);
                            measuredHeight += 50;
                        }
                    } else if (ok9Var.d != null) {
                        if (ok9Var.n == null) {
                            Context context2 = ok9Var.getContext();
                            int i23 = pk9.r1;
                            nk9 nk9Var = new nk9(ok9Var, context2, pk9Var.H0);
                            ok9Var.n = nk9Var;
                            nk9Var.setShowLimitWhenNear(100);
                        }
                        zw3 zw3Var = ok9Var.n.d;
                        if (ok9Var.d.optional) {
                            i4 = 2131745876;
                        } else {
                            i4 = 2131745882;
                        }
                        zw3Var.setHint(ii6.M0(i4, null));
                        iic k2 = iic.k(ok9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = pk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745878;
                            } else {
                                i5 = 2131745881;
                            }
                            arrayList10.add(iic.E(ii6.M0(i5, null)));
                        } else if (si3.D(j2)) {
                            arrayList10.add(iic.E(ii6.M0(2131745877, null)));
                        } else if (bf2.V(mj7.s1(pk9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(iic.E(ii6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(iic.E(ii6.M0(2131745879, null)));
                        }
                        if (ok9Var.r == null) {
                            o61 o61Var = new o61(pk9Var.H0, ok9Var.getContext(), true);
                            ok9Var.s = o61Var;
                            o61Var.i(ii6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ok9Var.getContext());
                            ok9Var.r = frameLayout;
                            gzb.h(eyb.b5, pk9Var.H0, frameLayout);
                            ok9Var.r.addView(ok9Var.s, j3f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ok9Var.getContext());
                            gzb.h(eyb.X6, pk9Var.H0, view);
                            ok9Var.r.addView(view, j3f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        o61 o61Var2 = ok9Var.s;
                        if (!ok9Var.d.optional && TextUtils.isEmpty(ok9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                        ok9Var.s.setOnClickListener(new qu8(ok9Var, (byte) 10));
                        iic k3 = iic.k(ok9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((iic) o40.h(1, arrayList10)).j = true;
                    if (pk9Var.k1 && ok9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ok9Var.getContext());
                        Drawable mutate = ok9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        gzb.x(frameLayout2, mutate, eyb.V6, pk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        gzb.x(frameLayout2, colorDrawable, eyb.U6, pk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        gd6 gd6Var = new gd6(ok9Var.getContext(), null);
                        gd6Var.setTextSize(1, 14.0f);
                        gd6Var.setText(bm.K2(ii6.M0(2131745873, null), pk9Var.H0, null));
                        gzb.X(gd6Var, eyb.u6, pk9Var.H0);
                        gd6Var.setGravity(17);
                        frameLayout2.addView(gd6Var, j3f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        iic k4 = iic.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (yjcVar != null) {
                    int i24 = pk9.r1;
                    if (pk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        yjcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    yjcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                im9 im9Var = (im9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                tjc tjcVar6 = (tjc) obj2;
                yl9 yl9Var = im9Var.d;
                ArrayList arrayList13 = yl9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(j35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (yl9Var.y || !yl9Var.z) {
                    iic q2 = iic.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    iic q3 = iic.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    iic q4 = iic.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (yl9Var.e.isEmpty()) {
                        iic q5 = iic.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        iic q6 = iic.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        iic q7 = iic.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        iic q8 = iic.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        iic q9 = iic.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        iic q10 = iic.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        iic q11 = iic.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        iic q12 = iic.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        iic q13 = iic.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        iic q14 = iic.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        iic q15 = iic.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        iic q16 = iic.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !yl9Var.y) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                im9Var.A0(z3);
                return;
            case 11:
                hm9 hm9Var = (hm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                tjc tjcVar7 = (tjc) obj2;
                gm9 gm9Var = hm9Var.P1;
                if (gm9Var != null) {
                    v6b v6bVar6 = gm9Var.b;
                    yl9 yl9Var2 = gm9Var.c;
                    if (v6bVar6 != null && yl9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(hm9Var.a).getCurrentTime();
                        arrayList14.add(iic.u(-1, ii6.M0(2131749704, null)));
                        ArrayList arrayList15 = v6bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            i27++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!hm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !w18.p(savedStarGift2.gift)) {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                iic i28 = j35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i28.g = z4;
                                arrayList14.add(i28);
                                i26++;
                                z7 = false;
                            }
                        }
                        if (!v6bVar6.i && v6bVar6.j) {
                            if (z7) {
                                arrayList14.add(iic.g(ii6.M0(2131749703, null)));
                            }
                        } else {
                            int i29 = i26 % 3;
                            int i30 = 6 - i29;
                            for (int i31 = 0; i31 < i30; i31++) {
                                iic q17 = iic.q((i31 - i29) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (yl9Var2.f > 0 || hm9Var.e2) {
                            hm9Var.e2 = true;
                            String M04 = ii6.M0(2131749706, null);
                            iic iicVar6 = new iic(42);
                            iicVar6.d = -2;
                            iicVar6.p = M04;
                            arrayList14.add(iicVar6);
                            HorizontalScrollView horizontalScrollView = hm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(iic.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = yl9Var2.e;
                            int size7 = arrayList16.size();
                            int i32 = 0;
                            while (i32 < size7) {
                                Object obj10 = arrayList16.get(i32);
                                i32++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(j35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (yl9Var2.y || !yl9Var2.z) {
                                iic q18 = iic.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                iic q19 = iic.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                iic q20 = iic.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                iic q21 = iic.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                iic q22 = iic.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                iic q23 = iic.q(15, 35);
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
                tjc tjcVar8 = (tjc) obj2;
                ((ArrayList) obj).add(iic.k(((hk5) obj3).P1));
                return;
            case 13:
                rn9 rn9Var = (rn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                tjc tjcVar9 = (tjc) obj2;
                arrayList17.add(iic.j(1, rn9Var.R1));
                arrayList17.add(iic.j(3, rn9Var.U1));
                if (rn9Var.Z1 != null) {
                    arrayList17.add(iic.j(2, rn9Var.S1));
                    return;
                }
                return;
            case 14:
                kr9.R3((kr9[]) obj3, (ArrayList) obj, (tjc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                k3a k3aVar = (k3a) obj3;
                k3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                k3aVar.e = paint;
                Bitmap bitmap4 = k3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                k3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                k3aVar.f = new Matrix();
                i55 i55Var2 = k3aVar.h;
                i55Var2.c((Bitmap) obj2);
                em0.d(i55Var2, k3aVar.s);
                ViewGroup viewGroup = k3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                tjc tjcVar10 = (tjc) obj2;
                ((ArrayList) obj).add(iic.k(((hk5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                aba abaVar = (aba) obj3;
                ArrayList arrayList18 = abaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i33 = abaVar.a;
                ArrayList arrayList19 = abaVar.d;
                if (tL_error4 != null) {
                    if (abaVar.r) {
                        arrayList19.clear();
                        abaVar.r = false;
                    }
                    abaVar.h = true;
                    abaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                mj7.s1(i33).k4(channels_channelparticipants.users, false);
                mj7.s1(i33).d4(channels_channelparticipants.chats, false);
                if (abaVar.r) {
                    arrayList19.clear();
                    abaVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i34 = 0;
                while (i34 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i34);
                    i34++;
                    TLObject b2 = mj7.s1(i33).b2(si3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    abaVar.h = true;
                }
                abaVar.f = false;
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
                jba jbaVar = (jba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                tjc tjcVar11 = (tjc) obj2;
                int i35 = jbaVar.S1;
                vfb vfbVar = jbaVar.Q1;
                if (vfbVar != null) {
                    arrayList21.add(iic.F(bm.M(16.0f)));
                    ArrayList arrayList22 = vfbVar.i;
                    int size11 = arrayList22.size();
                    int i36 = i35;
                    int i37 = 0;
                    while (i37 < size11) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        bb7 bb7Var = (bb7) obj13;
                        int i38 = whb.c;
                        iic M4 = iic.M(whb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = bb7Var;
                        if (bb7Var != null && (storyItem = bb7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        M4.C = j;
                        M4.f = true;
                        M4.w = i35;
                        M4.N(jbaVar.R1.containsKey(Integer.valueOf(bb7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i36--;
                        if (i36 == 0) {
                            i36 = i35;
                        }
                    }
                    if (vfbVar.k() || !vfbVar.r) {
                        while (true) {
                            if (i36 <= 0) {
                                i6 = i35;
                            } else {
                                i6 = i36;
                            }
                            if (i8 < i6) {
                                i8++;
                                iic q24 = iic.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(iic.F(bm.M(68.0f)));
                    return;
                }
                return;
            case 22:
                rga rgaVar = (rga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    rgaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                tjc tjcVar12 = (tjc) obj2;
                ((ala) obj3).c0((ArrayList) obj);
                return;
            case 24:
                e(obj, obj2);
                return;
            case 25:
                f(obj, obj2);
                return;
            case 26:
                ((k9b) obj3).G0((ArrayList) obj, (tjc) obj2);
                return;
            case 27:
                g(obj, obj2);
                return;
            case 28:
                h(obj, obj2);
                return;
            default:
                a9b a9bVar = (a9b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                tjc tjcVar13 = (tjc) obj2;
                arrayList23.add(iic.v(ii6.M0(2131743770, null)));
                ArrayList w = e7b.v(a9bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i39 = 0;
                    int i40 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !a9bVar.Q1) {
                            i39++;
                        } else {
                            arrayList23.add(v8b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = a9bVar.Q1;
                    if (!z8 && i39 > 0) {
                        if (z8) {
                            i7 = 2131747487;
                        } else {
                            i7 = 2131747478;
                        }
                        String M05 = ii6.M0(i7, null);
                        int i41 = r8b.b;
                        iic M5 = iic.M(r8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = !a9bVar.Q1;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                } else {
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                    arrayList23.add(iic.p(31));
                }
                arrayList23.add(iic.k(a9bVar.O1));
                return;
        }
    }
}
