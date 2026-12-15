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
public final class cr8 implements jmc {
    public final byte a;
    public final Object b;

    public cr8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr8.b(java.lang.Object, java.lang.Object):void");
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
        xaa xaaVar = (xaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        waa waaVar = xaaVar.X1;
        waa waaVar2 = xaaVar.W1;
        TLRPC.User user = xaaVar.P1;
        waa waaVar3 = xaaVar.V1;
        if (waaVar3 != null) {
            ArrayList arrayList2 = waaVar3.d;
            if (waaVar2 != null) {
                ArrayList arrayList3 = waaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wkc.h(xaaVar.a).e()));
                arrayList.add(zhc.G(3, bm.M(64.0f)));
                int i5 = 29;
                if (waaVar != null && !TextUtils.isEmpty(waaVar.c.q)) {
                    ArrayList arrayList4 = waaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(ri3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(ri3.d(tLObject)));
                            zhc x = zhc.x(tLObject);
                            if (ri3.d(tLObject) == ri3.d(xaaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (waaVar.f) {
                        arrayList.add(zhc.p(29));
                        arrayList.add(zhc.p(29));
                        arrayList.add(zhc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zhc.k(xaaVar.U1));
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
                        if (ri3.d((TLObject) obj4) == ri3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(ri3.d(user)))) {
                                if (bf2.V(xaaVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749220;
                                }
                                arrayList.add(zhc.s(fi6.M0(i4, null)));
                                hashSet.add(Long.valueOf(ri3.d(user)));
                                zhc x2 = zhc.x(user);
                                if (ri3.d(user) == ri3.d(xaaVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(ri3.d(tLObject2)))) {
                        if (z) {
                            if (bf2.V(xaaVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749220;
                            }
                            arrayList.add(zhc.s(fi6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(ri3.d(tLObject2)));
                        zhc x3 = zhc.x(tLObject2);
                        if (ri3.d(tLObject2) == ri3.d(xaaVar.R1)) {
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
                if (waaVar3.f) {
                    arrayList.add(zhc.p(i10));
                    arrayList.add(zhc.p(i10));
                    arrayList.add(zhc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(ri3.d(user)))) {
                    if (bf2.V(xaaVar.O1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749149;
                    }
                    arrayList.add(zhc.s(fi6.M0(i2, null)));
                    hashSet.add(Long.valueOf(ri3.d(user)));
                    zhc x4 = zhc.x(user);
                    if (ri3.d(user) == ri3.d(xaaVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(ri3.d(tLObject3)))) {
                        if (z2) {
                            if (bf2.V(xaaVar.O1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749149;
                            }
                            arrayList.add(zhc.s(fi6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(ri3.d(tLObject3)));
                        zhc x5 = zhc.x(tLObject3);
                        if (ri3.d(tLObject3) == ri3.d(xaaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && waaVar2.f) {
                    arrayList.add(zhc.p(i10));
                    arrayList.add(zhc.p(i10));
                    arrayList.add(zhc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        cba cbaVar = (cba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        r6b r6bVar = cbaVar.P1;
        if (r6bVar == null) {
            return;
        }
        ArrayList arrayList2 = r6bVar.l;
        arrayList.add(zhc.F(bm.M(16.0f)));
        if (r6bVar.i && arrayList2.isEmpty()) {
            zhc q = zhc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zhc q2 = zhc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zhc q3 = zhc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zhc q4 = zhc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zhc q5 = zhc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zhc q6 = zhc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zhc q7 = zhc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zhc q8 = zhc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zhc q9 = zhc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(cbaVar.O1))) {
                    int i5 = g35.b;
                    zhc M = zhc.M(g35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = cbaVar.Q1;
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
            if (r6bVar.i || !r6bVar.j) {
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
                    zhc q10 = zhc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zhc.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        g0b g0bVar = (g0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        LinearLayout linearLayout = g0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(zhc.k(linearLayout));
        }
        LinearLayout linearLayout2 = g0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(zhc.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        String str;
        u0b u0bVar = (u0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        ArrayList arrayList2 = u0bVar.U1;
        boolean z = u0bVar.l2;
        pf0 pf0Var = u0bVar.X1;
        ArrayList arrayList3 = u0bVar.S1;
        ArrayList arrayList4 = u0bVar.R1;
        pf0 pf0Var2 = u0bVar.W1;
        pf0 pf0Var3 = u0bVar.V1;
        ArrayList arrayList5 = u0bVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(zhc.F(bm.M(315.0f)));
            int i = 0;
            pf0Var3.a = 0;
            pf0Var3.b();
            pf0Var2.a = 0;
            pf0Var2.b();
            pf0Var.a = 0;
            pf0Var.b();
            int i2 = u0bVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(zhc.g(bm.V2(fi6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(zhc.g(bm.V2(fi6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(zhc.g(bm.V2(fi6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(zhc.g(bm.V2(fi6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(r0b.i(i2, new q0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        q8b q8bVar = (q8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        arrayList.add(zhc.k(q8bVar.O1));
        arrayList.add(zhc.v(fi6.M0(2131743770, null)));
        ArrayList r = a7b.v(q8bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!q8bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = r8b.b;
                    zhc M = zhc.M(r8b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = fi6.H(' ', "StarsCount", (int) j);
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
            boolean z = q8bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747487;
                } else {
                    i = 2131747478;
                }
                String M0 = fi6.M0(i, null);
                int i7 = n8b.b;
                zhc M2 = zhc.M(n8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !q8bVar.T1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(zhc.p(31));
            arrayList.add(zhc.p(31));
            arrayList.add(zhc.p(31));
        }
        arrayList.add(zhc.k(q8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        v8b v8bVar = (v8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kjc kjcVar = (kjc) obj2;
        long j = v8bVar.O1;
        ms0 ms0Var = v8bVar.P1;
        arrayList.add(zhc.m(ms0Var));
        boolean z = v8bVar.U1;
        if (z) {
            arrayList.add(zhc.v(fi6.M0(2131743770, null)));
        }
        ArrayList w = a7b.v(v8bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !v8bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(r8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747478;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zhc.k(ms0Var));
                    arrayList.add(zhc.v(fi6.M0(2131743770, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(r8b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(r8b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = v8bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747487;
                            }
                            String M0 = fi6.M0(i5, null);
                            int i9 = n8b.b;
                            zhc M = zhc.M(n8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !v8bVar.W1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        v8bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = v8bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747487;
                        }
                        String M02 = fi6.M0(i5, null);
                        int i10 = n8b.b;
                        zhc M2 = zhc.M(n8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !v8bVar.W1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(r8b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(zhc.p(31));
                arrayList.add(zhc.p(31));
                arrayList.add(zhc.p(31));
            }
        }
        arrayList.add(zhc.k(v8bVar.Q1));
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
                kjc kjcVar = (kjc) obj2;
                bbb bbbVar = ((dr8) obj3).P1;
                if (bbbVar != null) {
                    arrayList.add(zhc.F(bm.M(12.0f)));
                    arrayList.add(zhc.h(0, 0, bbbVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                zr8 zr8Var = (zr8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                kjc kjcVar2 = (kjc) obj2;
                String M0 = fi6.M0(2131754261, null);
                zhc zhcVar = new zhc(2);
                zhcVar.m = M0;
                zhcVar.k = 2131623947;
                arrayList2.add(zhcVar);
                zhc i9 = zhc.i(1, fi6.M0(2131754262, null));
                i9.N(zr8Var.n);
                arrayList2.add(i9);
                arrayList2.add(zhc.D(2, null));
                if (zr8Var.n) {
                    arrayList2.add(zhc.v(fi6.M0(2131746519, null)));
                    int[] a = owa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zr8Var.getMessagesController().n4.Q1.f());
                    fd8 fd8Var = new fd8((byte) 9);
                    nwa nwaVar = new nwa();
                    nwaVar.c = a;
                    nwaVar.d = (byte) 20;
                    nwaVar.e = fd8Var;
                    zr8Var.b.d((int) Utilities.k(zr8Var.r, 10000L, 0L), nwaVar, new lc7(zr8Var, (byte) 17));
                    arrayList2.add(zhc.j(3, zr8Var.b));
                    if (zr8Var.r > 0) {
                        str = zr8Var.b0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(zhc.D(4, str));
                    TLRPC.Chat M02 = zr8Var.getMessagesController().M0(Long.valueOf(zr8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        zr8Var.c.setLink(zr8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(zhc.v(fi6.M0(2131752353, null)));
                        arrayList2.add(zhc.j(5, zr8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ds8 ds8Var = (ds8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                kjc kjcVar3 = (kjc) obj2;
                ArrayList arrayList4 = ds8Var.e;
                ArrayList arrayList5 = ds8Var.n;
                if (ds8Var.d == null) {
                    arrayList3.add(zhc.q(-1, 7));
                    arrayList3.add(zhc.q(-2, 7));
                    arrayList3.add(zhc.q(-3, 7));
                    ds8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(ds8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(zhc.s(fi6.M0(2131745362, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        zhc zhcVar2 = new zhc(33);
                        zhcVar2.H = (xa7) obj4;
                        arrayList3.add(zhcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(zhc.s(fi6.M0(2131745363, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        zhc zhcVar3 = new zhc(33);
                        zhcVar3.H = (xa7) obj5;
                        arrayList3.add(zhcVar3);
                    }
                }
                if (ds8Var.w || ((ds8Var.N && !ds8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !ds8Var.s))) {
                    arrayList3.add(zhc.q(ds8Var.M * 3, 7));
                    arrayList3.add(zhc.q((ds8Var.M * 3) + 1, 7));
                    arrayList3.add(zhc.q((ds8Var.M * 3) + 2, 7));
                }
                ds8Var.R = arrayList3.isEmpty();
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
                f55 f55Var = profileActivity.j7;
                f55Var.c((Bitmap) obj2);
                em0.d(f55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                c39 c39Var = (c39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                kjc kjcVar4 = (kjc) obj2;
                rxb rxbVar = c39Var.c;
                ipa ipaVar = c39Var.a;
                r6b r6bVar = c39Var.e;
                if (r6bVar != null) {
                    if ((!r6bVar.e || r6bVar.g != 783) && r6bVar.l.size() <= 0) {
                        r6b r6bVar2 = c39Var.e;
                        if (r6bVar2.j && !r6bVar2.i) {
                            return;
                        }
                    }
                    r6b r6bVar3 = c39Var.e;
                    if (r6bVar3 != null && (i3 = r6bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    r6b r6bVar4 = c39Var.e;
                    if (r6bVar4 != null) {
                        ArrayList arrayList7 = r6bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = c39Var.d;
                            int i14 = g35.b;
                            zhc M = zhc.M(g35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z6;
                            if (c39Var.h && (c39Var.e != ipaVar.d || savedStarGift.pinned_to_top)) {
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
                        r6b r6bVar5 = c39Var.e;
                        if (r6bVar5.i || !r6bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    zhc q = zhc.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (ipaVar.d == c39Var.e) {
                        arrayList6.add(zhc.F(bm.M(20.0f)));
                        if (ipaVar.c == wkc.h(c39Var.b).e()) {
                            int i16 = vxb.t6;
                            int u0 = vxb.u0(i16, rxbVar);
                            String M03 = fi6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i17 = d39.b;
                            zhc M3 = zhc.M(d39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = rxbVar;
                            M3.I = Integer.valueOf(i16);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(zhc.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(zhc.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (c39Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, zhc.F(bm.M(f)));
                    }
                    if (c39Var.f.getSpanCount() != max) {
                        bm.f3(new o29(c39Var, max, (byte) 1));
                    }
                    ipaVar.s();
                    ipaVar.post(new i29(ipaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                u49 u49Var = (u49) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!u49Var.T && !u49Var.S) {
                    u49Var.H = bitmap2;
                    u49Var.n.invalidate();
                    u49Var.d();
                    u49Var.F.c(bitmap3);
                    u49Var.h.post(new q49(u49Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                q79 q79Var = (q79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = q79Var.e;
                q79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    q79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        q79Var.b.serializeToStream(serializedData);
                        ij7.s1(q79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                q79Var.d = z5;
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
                kk9 kk9Var = (kk9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                kjc kjcVar5 = (kjc) obj2;
                pjc pjcVar = kk9Var.f;
                lk9 lk9Var = kk9Var.w;
                ArrayList arrayList11 = lk9Var.n1;
                sp0 sp0Var = kk9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                }
                zhc F = zhc.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = kk9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || kk9Var.c != null || kk9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || kk9Var.c != null) {
                        Context context = kk9Var.getContext();
                        int i19 = vxb.F6;
                        int i20 = lk9.r1;
                        tl5 tl5Var = new tl5(context, i19, 21, 0, 0, false, false, lk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = kk9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            tl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = kk9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                tl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        xyb.h(vxb.b5, lk9Var.H0, tl5Var);
                        zhc k = zhc.k(tl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (kk9Var.b != null) {
                        for (int i21 = 0; i21 < kk9Var.b.options.size(); i21++) {
                            zhc zhcVar4 = new zhc(30);
                            zhcVar4.m = kk9Var.b.options.get(i21).text;
                            zhcVar4.k = 2131232069;
                            zhcVar4.d = i21;
                            arrayList10.add(zhcVar4);
                            measuredHeight += 50;
                        }
                    } else if (kk9Var.c != null) {
                        for (int i22 = 0; i22 < kk9Var.c.options.size(); i22++) {
                            zhc zhcVar5 = new zhc(30);
                            zhcVar5.m = kk9Var.c.options.get(i22).text;
                            zhcVar5.k = 2131232069;
                            zhcVar5.d = i22;
                            arrayList10.add(zhcVar5);
                            measuredHeight += 50;
                        }
                    } else if (kk9Var.d != null) {
                        if (kk9Var.n == null) {
                            Context context2 = kk9Var.getContext();
                            int i23 = lk9.r1;
                            jk9 jk9Var = new jk9(kk9Var, context2, lk9Var.H0);
                            kk9Var.n = jk9Var;
                            jk9Var.setShowLimitWhenNear(100);
                        }
                        ww3 ww3Var = kk9Var.n.d;
                        if (kk9Var.d.optional) {
                            i4 = 2131745876;
                        } else {
                            i4 = 2131745882;
                        }
                        ww3Var.setHint(fi6.M0(i4, null));
                        zhc k2 = zhc.k(kk9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = lk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745878;
                            } else {
                                i5 = 2131745881;
                            }
                            arrayList10.add(zhc.E(fi6.M0(i5, null)));
                        } else if (ri3.D(j2)) {
                            arrayList10.add(zhc.E(fi6.M0(2131745877, null)));
                        } else if (bf2.V(ij7.s1(lk9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(zhc.E(fi6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(zhc.E(fi6.M0(2131745879, null)));
                        }
                        if (kk9Var.r == null) {
                            o61 o61Var = new o61(lk9Var.H0, kk9Var.getContext(), true);
                            kk9Var.s = o61Var;
                            o61Var.i(fi6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(kk9Var.getContext());
                            kk9Var.r = frameLayout;
                            xyb.h(vxb.b5, lk9Var.H0, frameLayout);
                            kk9Var.r.addView(kk9Var.s, x2f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(kk9Var.getContext());
                            xyb.h(vxb.X6, lk9Var.H0, view);
                            kk9Var.r.addView(view, x2f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        o61 o61Var2 = kk9Var.s;
                        if (!kk9Var.d.optional && TextUtils.isEmpty(kk9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                        kk9Var.s.setOnClickListener(new mu8(kk9Var, (byte) 10));
                        zhc k3 = zhc.k(kk9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((zhc) o40.h(1, arrayList10)).j = true;
                    if (lk9Var.k1 && kk9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(kk9Var.getContext());
                        Drawable mutate = kk9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        xyb.x(frameLayout2, mutate, vxb.V6, lk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        xyb.x(frameLayout2, colorDrawable, vxb.U6, lk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        dd6 dd6Var = new dd6(kk9Var.getContext(), null);
                        dd6Var.setTextSize(1, 14.0f);
                        dd6Var.setText(bm.K2(fi6.M0(2131745873, null), lk9Var.H0, null));
                        xyb.X(dd6Var, vxb.u6, lk9Var.H0);
                        dd6Var.setGravity(17);
                        frameLayout2.addView(dd6Var, x2f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        zhc k4 = zhc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pjcVar != null) {
                    int i24 = lk9.r1;
                    if (lk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        pjcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    pjcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                em9 em9Var = (em9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                kjc kjcVar6 = (kjc) obj2;
                ul9 ul9Var = em9Var.d;
                ArrayList arrayList13 = ul9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(g35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (ul9Var.y || !ul9Var.z) {
                    zhc q2 = zhc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    zhc q3 = zhc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    zhc q4 = zhc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (ul9Var.e.isEmpty()) {
                        zhc q5 = zhc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        zhc q6 = zhc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        zhc q7 = zhc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        zhc q8 = zhc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        zhc q9 = zhc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        zhc q10 = zhc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        zhc q11 = zhc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        zhc q12 = zhc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        zhc q13 = zhc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        zhc q14 = zhc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        zhc q15 = zhc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        zhc q16 = zhc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !ul9Var.y) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                em9Var.A0(z3);
                return;
            case 11:
                dm9 dm9Var = (dm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                kjc kjcVar7 = (kjc) obj2;
                cm9 cm9Var = dm9Var.P1;
                if (cm9Var != null) {
                    r6b r6bVar6 = cm9Var.b;
                    ul9 ul9Var2 = cm9Var.c;
                    if (r6bVar6 != null && ul9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(dm9Var.a).getCurrentTime();
                        arrayList14.add(zhc.u(-1, fi6.M0(2131749704, null)));
                        ArrayList arrayList15 = r6bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            i27++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!dm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !s18.p(savedStarGift2.gift)) {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                zhc i28 = g35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i28.g = z4;
                                arrayList14.add(i28);
                                i26++;
                                z7 = false;
                            }
                        }
                        if (!r6bVar6.i && r6bVar6.j) {
                            if (z7) {
                                arrayList14.add(zhc.g(fi6.M0(2131749703, null)));
                            }
                        } else {
                            int i29 = i26 % 3;
                            int i30 = 6 - i29;
                            for (int i31 = 0; i31 < i30; i31++) {
                                zhc q17 = zhc.q((i31 - i29) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (ul9Var2.f > 0 || dm9Var.e2) {
                            dm9Var.e2 = true;
                            String M04 = fi6.M0(2131749706, null);
                            zhc zhcVar6 = new zhc(42);
                            zhcVar6.d = -2;
                            zhcVar6.p = M04;
                            arrayList14.add(zhcVar6);
                            HorizontalScrollView horizontalScrollView = dm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(zhc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = ul9Var2.e;
                            int size7 = arrayList16.size();
                            int i32 = 0;
                            while (i32 < size7) {
                                Object obj10 = arrayList16.get(i32);
                                i32++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(g35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (ul9Var2.y || !ul9Var2.z) {
                                zhc q18 = zhc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                zhc q19 = zhc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                zhc q20 = zhc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                zhc q21 = zhc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                zhc q22 = zhc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                zhc q23 = zhc.q(15, 35);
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
                kjc kjcVar8 = (kjc) obj2;
                ((ArrayList) obj).add(zhc.k(((ek5) obj3).P1));
                return;
            case 13:
                nn9 nn9Var = (nn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                kjc kjcVar9 = (kjc) obj2;
                arrayList17.add(zhc.j(1, nn9Var.R1));
                arrayList17.add(zhc.j(3, nn9Var.U1));
                if (nn9Var.Z1 != null) {
                    arrayList17.add(zhc.j(2, nn9Var.S1));
                    return;
                }
                return;
            case 14:
                gr9.R3((gr9[]) obj3, (ArrayList) obj, (kjc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                g3a g3aVar = (g3a) obj3;
                g3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                g3aVar.e = paint;
                Bitmap bitmap4 = g3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                g3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                g3aVar.f = new Matrix();
                f55 f55Var2 = g3aVar.h;
                f55Var2.c((Bitmap) obj2);
                em0.d(f55Var2, g3aVar.s);
                ViewGroup viewGroup = g3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                kjc kjcVar10 = (kjc) obj2;
                ((ArrayList) obj).add(zhc.k(((ek5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                waa waaVar = (waa) obj3;
                ArrayList arrayList18 = waaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i33 = waaVar.a;
                ArrayList arrayList19 = waaVar.d;
                if (tL_error4 != null) {
                    if (waaVar.r) {
                        arrayList19.clear();
                        waaVar.r = false;
                    }
                    waaVar.h = true;
                    waaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                ij7.s1(i33).k4(channels_channelparticipants.users, false);
                ij7.s1(i33).d4(channels_channelparticipants.chats, false);
                if (waaVar.r) {
                    arrayList19.clear();
                    waaVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i34 = 0;
                while (i34 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i34);
                    i34++;
                    TLObject b2 = ij7.s1(i33).b2(ri3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    waaVar.h = true;
                }
                waaVar.f = false;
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
                fba fbaVar = (fba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                kjc kjcVar11 = (kjc) obj2;
                int i35 = fbaVar.S1;
                rfb rfbVar = fbaVar.Q1;
                if (rfbVar != null) {
                    arrayList21.add(zhc.F(bm.M(16.0f)));
                    ArrayList arrayList22 = rfbVar.i;
                    int size11 = arrayList22.size();
                    int i36 = i35;
                    int i37 = 0;
                    while (i37 < size11) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        xa7 xa7Var = (xa7) obj13;
                        int i38 = mhb.c;
                        zhc M4 = zhc.M(mhb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = xa7Var;
                        if (xa7Var != null && (storyItem = xa7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        M4.C = j;
                        M4.f = true;
                        M4.w = i35;
                        M4.N(fbaVar.R1.containsKey(Integer.valueOf(xa7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i36--;
                        if (i36 == 0) {
                            i36 = i35;
                        }
                    }
                    if (rfbVar.k() || !rfbVar.r) {
                        while (true) {
                            if (i36 <= 0) {
                                i6 = i35;
                            } else {
                                i6 = i36;
                            }
                            if (i8 < i6) {
                                i8++;
                                zhc q24 = zhc.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(zhc.F(bm.M(68.0f)));
                    return;
                }
                return;
            case 22:
                nga ngaVar = (nga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ngaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                kjc kjcVar12 = (kjc) obj2;
                ((wka) obj3).c0((ArrayList) obj);
                return;
            case 24:
                e(obj, obj2);
                return;
            case 25:
                f(obj, obj2);
                return;
            case 26:
                ((g9b) obj3).G0((ArrayList) obj, (kjc) obj2);
                return;
            case 27:
                g(obj, obj2);
                return;
            case 28:
                h(obj, obj2);
                return;
            default:
                w8b w8bVar = (w8b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                kjc kjcVar13 = (kjc) obj2;
                arrayList23.add(zhc.v(fi6.M0(2131743770, null)));
                ArrayList w = a7b.v(w8bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i39 = 0;
                    int i40 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !w8bVar.Q1) {
                            i39++;
                        } else {
                            arrayList23.add(r8b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = w8bVar.Q1;
                    if (!z8 && i39 > 0) {
                        if (z8) {
                            i7 = 2131747487;
                        } else {
                            i7 = 2131747478;
                        }
                        String M05 = fi6.M0(i7, null);
                        int i41 = n8b.b;
                        zhc M5 = zhc.M(n8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = !w8bVar.Q1;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                } else {
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                    arrayList23.add(zhc.p(31));
                }
                arrayList23.add(zhc.k(w8bVar.O1));
                return;
        }
    }
}
