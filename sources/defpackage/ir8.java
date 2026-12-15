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
public final class ir8 implements vmc {
    public final byte a;
    public final Object b;

    public ir8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir8.b(java.lang.Object, java.lang.Object):void");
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
        dba dbaVar = (dba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        cba cbaVar = dbaVar.X1;
        cba cbaVar2 = dbaVar.W1;
        TLRPC.User user = dbaVar.P1;
        cba cbaVar3 = dbaVar.V1;
        if (cbaVar3 != null) {
            ArrayList arrayList2 = cbaVar3.d;
            if (cbaVar2 != null) {
                ArrayList arrayList3 = cbaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ilc.h(dbaVar.a).e()));
                arrayList.add(kic.G(3, bm.M(64.0f)));
                int i5 = 29;
                if (cbaVar != null && !TextUtils.isEmpty(cbaVar.c.q)) {
                    ArrayList arrayList4 = cbaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(si3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(si3.d(tLObject)));
                            kic x = kic.x(tLObject);
                            if (si3.d(tLObject) == si3.d(dbaVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (cbaVar.f) {
                        arrayList.add(kic.p(29));
                        arrayList.add(kic.p(29));
                        arrayList.add(kic.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(kic.k(dbaVar.U1));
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
                                if (bf2.V(dbaVar.O1)) {
                                    i4 = 2131752485;
                                } else {
                                    i4 = 2131749220;
                                }
                                arrayList.add(kic.s(ki6.M0(i4, null)));
                                hashSet.add(Long.valueOf(si3.d(user)));
                                kic x2 = kic.x(user);
                                if (si3.d(user) == si3.d(dbaVar.R1)) {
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
                            if (bf2.V(dbaVar.O1)) {
                                i3 = 2131752485;
                            } else {
                                i3 = 2131749220;
                            }
                            arrayList.add(kic.s(ki6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject2)));
                        kic x3 = kic.x(tLObject2);
                        if (si3.d(tLObject2) == si3.d(dbaVar.R1)) {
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
                if (cbaVar3.f) {
                    arrayList.add(kic.p(i10));
                    arrayList.add(kic.p(i10));
                    arrayList.add(kic.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(si3.d(user)))) {
                    if (bf2.V(dbaVar.O1)) {
                        i2 = 2131752248;
                    } else {
                        i2 = 2131749149;
                    }
                    arrayList.add(kic.s(ki6.M0(i2, null)));
                    hashSet.add(Long.valueOf(si3.d(user)));
                    kic x4 = kic.x(user);
                    if (si3.d(user) == si3.d(dbaVar.R1)) {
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
                            if (bf2.V(dbaVar.O1)) {
                                i = 2131752248;
                            } else {
                                i = 2131749149;
                            }
                            arrayList.add(kic.s(ki6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(si3.d(tLObject3)));
                        kic x5 = kic.x(tLObject3);
                        if (si3.d(tLObject3) == si3.d(dbaVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && cbaVar2.f) {
                    arrayList.add(kic.p(i10));
                    arrayList.add(kic.p(i10));
                    arrayList.add(kic.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        iba ibaVar = (iba) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        x6b x6bVar = ibaVar.P1;
        if (x6bVar == null) {
            return;
        }
        ArrayList arrayList2 = x6bVar.l;
        arrayList.add(kic.F(bm.M(16.0f)));
        if (x6bVar.i && arrayList2.isEmpty()) {
            kic q = kic.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            kic q2 = kic.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            kic q3 = kic.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            kic q4 = kic.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            kic q5 = kic.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            kic q6 = kic.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            kic q7 = kic.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            kic q8 = kic.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            kic q9 = kic.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(ibaVar.O1))) {
                    int i5 = l35.b;
                    kic M = kic.M(l35.class);
                    M.v = 1;
                    M.A = 0;
                    M.H = savedStarGift;
                    M.r = true;
                    M.f = true;
                    M.s = false;
                    HashSet hashSet = ibaVar.Q1;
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
            if (x6bVar.i || !x6bVar.j) {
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
                    kic q10 = kic.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(kic.F(bm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        m0b m0bVar = (m0b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        LinearLayout linearLayout = m0bVar.P1;
        if (linearLayout != null) {
            arrayList.add(kic.k(linearLayout));
        }
        LinearLayout linearLayout2 = m0bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(kic.k(linearLayout2));
        }
    }

    private final void f(Object obj, Object obj2) {
        String str;
        a1b a1bVar = (a1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        ArrayList arrayList2 = a1bVar.U1;
        boolean z = a1bVar.l2;
        pf0 pf0Var = a1bVar.X1;
        ArrayList arrayList3 = a1bVar.S1;
        ArrayList arrayList4 = a1bVar.R1;
        pf0 pf0Var2 = a1bVar.W1;
        pf0 pf0Var3 = a1bVar.V1;
        ArrayList arrayList5 = a1bVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(kic.F(bm.M(315.0f)));
            int i = 0;
            pf0Var3.a = 0;
            pf0Var3.b();
            pf0Var2.a = 0;
            pf0Var2.b();
            pf0Var.a = 0;
            pf0Var.b();
            int i2 = a1bVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(kic.g(bm.V2(ki6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(kic.g(bm.V2(ki6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(kic.g(bm.V2(ki6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(kic.g(bm.V2(ki6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(x0b.i(i2, new w0b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        x8b x8bVar = (x8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        arrayList.add(kic.k(x8bVar.O1));
        arrayList.add(kic.v(ki6.M0(2131743770, null)));
        ArrayList r = g7b.v(x8bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!x8bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = y8b.b;
                    kic M = kic.M(y8b.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = ki6.H(' ', "StarsCount", (int) j);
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
            boolean z = x8bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747487;
                } else {
                    i = 2131747478;
                }
                String M0 = ki6.M0(i, null);
                int i7 = u8b.b;
                kic M2 = kic.M(u8b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !x8bVar.T1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(kic.p(31));
            arrayList.add(kic.p(31));
            arrayList.add(kic.p(31));
        }
        arrayList.add(kic.k(x8bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        b9b b9bVar = (b9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        vjc vjcVar = (vjc) obj2;
        long j = b9bVar.O1;
        ms0 ms0Var = b9bVar.P1;
        arrayList.add(kic.m(ms0Var));
        boolean z = b9bVar.U1;
        if (z) {
            arrayList.add(kic.v(ki6.M0(2131743770, null)));
        }
        ArrayList w = g7b.v(b9bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !b9bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(y8b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747478;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(kic.k(ms0Var));
                    arrayList.add(kic.v(ki6.M0(2131743770, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(y8b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(y8b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = b9bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747487;
                            }
                            String M0 = ki6.M0(i5, null);
                            int i9 = u8b.b;
                            kic M = kic.M(u8b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !b9bVar.W1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        b9bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = b9bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747487;
                        }
                        String M02 = ki6.M0(i5, null);
                        int i10 = u8b.b;
                        kic M2 = kic.M(u8b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !b9bVar.W1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(y8b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(kic.p(31));
                arrayList.add(kic.p(31));
                arrayList.add(kic.p(31));
            }
        }
        arrayList.add(kic.k(b9bVar.Q1));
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
                vjc vjcVar = (vjc) obj2;
                hbb hbbVar = ((jr8) obj3).P1;
                if (hbbVar != null) {
                    arrayList.add(kic.F(bm.M(12.0f)));
                    arrayList.add(kic.h(0, 0, hbbVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                fs8 fs8Var = (fs8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                vjc vjcVar2 = (vjc) obj2;
                String M0 = ki6.M0(2131754261, null);
                kic kicVar = new kic(2);
                kicVar.m = M0;
                kicVar.k = 2131623947;
                arrayList2.add(kicVar);
                kic i9 = kic.i(1, ki6.M0(2131754262, null));
                i9.N(fs8Var.n);
                arrayList2.add(i9);
                arrayList2.add(kic.D(2, null));
                if (fs8Var.n) {
                    arrayList2.add(kic.v(ki6.M0(2131746519, null)));
                    int[] a = uwa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) fs8Var.getMessagesController().n4.Q1.f());
                    ld8 ld8Var = new ld8((byte) 9);
                    twa twaVar = new twa();
                    twaVar.c = a;
                    twaVar.d = (byte) 20;
                    twaVar.e = ld8Var;
                    fs8Var.b.d((int) Utilities.k(fs8Var.r, 10000L, 0L), twaVar, new ob7(fs8Var, (byte) 18));
                    arrayList2.add(kic.j(3, fs8Var.b));
                    if (fs8Var.r > 0) {
                        str = fs8Var.b0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(kic.D(4, str));
                    TLRPC.Chat M02 = fs8Var.getMessagesController().M0(Long.valueOf(fs8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        fs8Var.c.setLink(fs8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList2.add(kic.v(ki6.M0(2131752353, null)));
                        arrayList2.add(kic.j(5, fs8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                js8 js8Var = (js8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                vjc vjcVar3 = (vjc) obj2;
                ArrayList arrayList4 = js8Var.e;
                ArrayList arrayList5 = js8Var.n;
                if (js8Var.d == null) {
                    arrayList3.add(kic.q(-1, 7));
                    arrayList3.add(kic.q(-2, 7));
                    arrayList3.add(kic.q(-3, 7));
                    js8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(js8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(kic.s(ki6.M0(2131745362, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        kic kicVar2 = new kic(33);
                        kicVar2.H = (db7) obj4;
                        arrayList3.add(kicVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(kic.s(ki6.M0(2131745363, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        kic kicVar3 = new kic(33);
                        kicVar3.H = (db7) obj5;
                        arrayList3.add(kicVar3);
                    }
                }
                if (js8Var.w || ((js8Var.N && !js8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !js8Var.s))) {
                    arrayList3.add(kic.q(js8Var.M * 3, 7));
                    arrayList3.add(kic.q((js8Var.M * 3) + 1, 7));
                    arrayList3.add(kic.q((js8Var.M * 3) + 2, 7));
                }
                js8Var.R = arrayList3.isEmpty();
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
                k55 k55Var = profileActivity.j7;
                k55Var.c((Bitmap) obj2);
                em0.d(k55Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                i39 i39Var = (i39) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                vjc vjcVar4 = (vjc) obj2;
                cyb cybVar = i39Var.c;
                opa opaVar = i39Var.a;
                x6b x6bVar = i39Var.e;
                if (x6bVar != null) {
                    if ((!x6bVar.e || x6bVar.g != 783) && x6bVar.l.size() <= 0) {
                        x6b x6bVar2 = i39Var.e;
                        if (x6bVar2.j && !x6bVar2.i) {
                            return;
                        }
                    }
                    x6b x6bVar3 = i39Var.e;
                    if (x6bVar3 != null && (i3 = x6bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    x6b x6bVar4 = i39Var.e;
                    if (x6bVar4 != null) {
                        ArrayList arrayList7 = x6bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = i39Var.d;
                            int i14 = l35.b;
                            kic M = kic.M(l35.class);
                            M.v = 1;
                            M.A = 0;
                            M.H = savedStarGift;
                            M.r = true;
                            M.f = false;
                            M.s = z6;
                            if (i39Var.h && (i39Var.e != opaVar.d || savedStarGift.pinned_to_top)) {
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
                        x6b x6bVar5 = i39Var.e;
                        if (x6bVar5.i || !x6bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    kic q = kic.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (opaVar.d == i39Var.e) {
                        arrayList6.add(kic.F(bm.M(20.0f)));
                        if (opaVar.c == ilc.h(i39Var.b).e()) {
                            int i16 = gyb.t6;
                            int u0 = gyb.u0(i16, cybVar);
                            String M03 = ki6.M0(2131746313, null);
                            int M2 = bm.M(24.0f);
                            int i17 = j39.b;
                            kic M3 = kic.M(j39.class);
                            M3.m = M03;
                            M3.A = 17;
                            M3.C = u0;
                            M3.B = 14.0f;
                            M3.i = M2;
                            M3.k = 0;
                            M3.r = false;
                            M3.H = cybVar;
                            M3.I = Integer.valueOf(i16);
                            arrayList6.add(M3);
                        }
                        arrayList6.add(kic.F(bm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(kic.F(bm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (i39Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, kic.F(bm.M(f)));
                    }
                    if (i39Var.f.getSpanCount() != max) {
                        bm.f3(new u29(i39Var, max, (byte) 1));
                    }
                    opaVar.s();
                    opaVar.post(new o29(opaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                a59 a59Var = (a59) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!a59Var.T && !a59Var.S) {
                    a59Var.H = bitmap2;
                    a59Var.n.invalidate();
                    a59Var.d();
                    a59Var.F.c(bitmap3);
                    a59Var.h.post(new w49(a59Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                w79 w79Var = (w79) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = w79Var.e;
                w79Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    w79Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        w79Var.b.serializeToStream(serializedData);
                        oj7.s1(w79Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                w79Var.d = z5;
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
                qk9 qk9Var = (qk9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                vjc vjcVar5 = (vjc) obj2;
                akc akcVar = qk9Var.f;
                rk9 rk9Var = qk9Var.w;
                ArrayList arrayList11 = rk9Var.n1;
                sp0 sp0Var = qk9Var.h;
                if (sp0Var.getMeasuredHeight() <= 0) {
                    sp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), Integer.MIN_VALUE));
                }
                kic F = kic.F(sp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((sp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = qk9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || qk9Var.c != null || qk9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || qk9Var.c != null) {
                        Context context = qk9Var.getContext();
                        int i19 = gyb.F6;
                        int i20 = rk9.r1;
                        yl5 yl5Var = new yl5(context, i19, 21, 0, 0, false, false, rk9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = qk9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            yl5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = qk9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                yl5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        izb.h(gyb.b5, rk9Var.H0, yl5Var);
                        kic k = kic.k(yl5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (qk9Var.b != null) {
                        for (int i21 = 0; i21 < qk9Var.b.options.size(); i21++) {
                            kic kicVar4 = new kic(30);
                            kicVar4.m = qk9Var.b.options.get(i21).text;
                            kicVar4.k = 2131232069;
                            kicVar4.d = i21;
                            arrayList10.add(kicVar4);
                            measuredHeight += 50;
                        }
                    } else if (qk9Var.c != null) {
                        for (int i22 = 0; i22 < qk9Var.c.options.size(); i22++) {
                            kic kicVar5 = new kic(30);
                            kicVar5.m = qk9Var.c.options.get(i22).text;
                            kicVar5.k = 2131232069;
                            kicVar5.d = i22;
                            arrayList10.add(kicVar5);
                            measuredHeight += 50;
                        }
                    } else if (qk9Var.d != null) {
                        if (qk9Var.n == null) {
                            Context context2 = qk9Var.getContext();
                            int i23 = rk9.r1;
                            pk9 pk9Var = new pk9(qk9Var, context2, rk9Var.H0);
                            qk9Var.n = pk9Var;
                            pk9Var.setShowLimitWhenNear(100);
                        }
                        zw3 zw3Var = qk9Var.n.d;
                        if (qk9Var.d.optional) {
                            i4 = 2131745876;
                        } else {
                            i4 = 2131745882;
                        }
                        zw3Var.setHint(ki6.M0(i4, null));
                        kic k2 = kic.k(qk9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = rk9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745878;
                            } else {
                                i5 = 2131745881;
                            }
                            arrayList10.add(kic.E(ki6.M0(i5, null)));
                        } else if (si3.D(j2)) {
                            arrayList10.add(kic.E(ki6.M0(2131745877, null)));
                        } else if (bf2.V(oj7.s1(rk9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(kic.E(ki6.M0(2131745880, null)));
                        } else {
                            arrayList10.add(kic.E(ki6.M0(2131745879, null)));
                        }
                        if (qk9Var.r == null) {
                            o61 o61Var = new o61(rk9Var.H0, qk9Var.getContext(), true);
                            qk9Var.s = o61Var;
                            o61Var.i(ki6.M0(2131745875, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(qk9Var.getContext());
                            qk9Var.r = frameLayout;
                            izb.h(gyb.b5, rk9Var.H0, frameLayout);
                            qk9Var.r.addView(qk9Var.s, l3f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(qk9Var.getContext());
                            izb.h(gyb.X6, rk9Var.H0, view);
                            qk9Var.r.addView(view, l3f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        o61 o61Var2 = qk9Var.s;
                        if (!qk9Var.d.optional && TextUtils.isEmpty(qk9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        o61Var2.setEnabled(z2);
                        qk9Var.s.setOnClickListener(new su8(qk9Var, (byte) 10));
                        kic k3 = kic.k(qk9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((kic) o40.h(1, arrayList10)).j = true;
                    if (rk9Var.k1 && qk9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(qk9Var.getContext());
                        Drawable mutate = qk9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        izb.x(frameLayout2, mutate, gyb.V6, rk9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        izb.x(frameLayout2, colorDrawable, gyb.U6, rk9Var.H0, PorterDuff.Mode.SRC_IN);
                        lp2 lp2Var = new lp2(colorDrawable, mutate, 0, 0);
                        lp2Var.x = true;
                        frameLayout2.setBackground(lp2Var);
                        id6 id6Var = new id6(qk9Var.getContext(), null);
                        id6Var.setTextSize(1, 14.0f);
                        id6Var.setText(bm.K2(ki6.M0(2131745873, null), rk9Var.H0, null));
                        izb.X(id6Var, gyb.u6, rk9Var.H0);
                        id6Var.setGravity(17);
                        frameLayout2.addView(id6Var, l3f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        kic k4 = kic.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (akcVar != null) {
                    int i24 = rk9.r1;
                    if (rk9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        akcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    akcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                km9 km9Var = (km9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                vjc vjcVar6 = (vjc) obj2;
                am9 am9Var = km9Var.d;
                ArrayList arrayList13 = am9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(l35.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (am9Var.y || !am9Var.z) {
                    kic q2 = kic.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    kic q3 = kic.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    kic q4 = kic.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (am9Var.e.isEmpty()) {
                        kic q5 = kic.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        kic q6 = kic.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        kic q7 = kic.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        kic q8 = kic.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        kic q9 = kic.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        kic q10 = kic.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        kic q11 = kic.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        kic q12 = kic.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        kic q13 = kic.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        kic q14 = kic.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        kic q15 = kic.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        kic q16 = kic.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !am9Var.y) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                km9Var.A0(z3);
                return;
            case 11:
                jm9 jm9Var = (jm9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                vjc vjcVar7 = (vjc) obj2;
                im9 im9Var = jm9Var.P1;
                if (im9Var != null) {
                    x6b x6bVar6 = im9Var.b;
                    am9 am9Var2 = im9Var.c;
                    if (x6bVar6 != null && am9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(jm9Var.a).getCurrentTime();
                        arrayList14.add(kic.u(-1, ki6.M0(2131749704, null)));
                        ArrayList arrayList15 = x6bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            i27++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (!jm9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) && !y18.p(savedStarGift2.gift)) {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                kic i28 = l35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i28.g = z4;
                                arrayList14.add(i28);
                                i26++;
                                z7 = false;
                            }
                        }
                        if (!x6bVar6.i && x6bVar6.j) {
                            if (z7) {
                                arrayList14.add(kic.g(ki6.M0(2131749703, null)));
                            }
                        } else {
                            int i29 = i26 % 3;
                            int i30 = 6 - i29;
                            for (int i31 = 0; i31 < i30; i31++) {
                                kic q17 = kic.q((i31 - i29) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (am9Var2.f > 0 || jm9Var.e2) {
                            jm9Var.e2 = true;
                            String M04 = ki6.M0(2131749706, null);
                            kic kicVar6 = new kic(42);
                            kicVar6.d = -2;
                            kicVar6.p = M04;
                            arrayList14.add(kicVar6);
                            HorizontalScrollView horizontalScrollView = jm9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(kic.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = am9Var2.e;
                            int size7 = arrayList16.size();
                            int i32 = 0;
                            while (i32 < size7) {
                                Object obj10 = arrayList16.get(i32);
                                i32++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj10;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList14.add(l35.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (am9Var2.y || !am9Var2.z) {
                                kic q18 = kic.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                kic q19 = kic.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                kic q20 = kic.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                kic q21 = kic.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                kic q22 = kic.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                kic q23 = kic.q(15, 35);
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
                vjc vjcVar8 = (vjc) obj2;
                ((ArrayList) obj).add(kic.k(((jk5) obj3).P1));
                return;
            case 13:
                tn9 tn9Var = (tn9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                vjc vjcVar9 = (vjc) obj2;
                arrayList17.add(kic.j(1, tn9Var.R1));
                arrayList17.add(kic.j(3, tn9Var.U1));
                if (tn9Var.Z1 != null) {
                    arrayList17.add(kic.j(2, tn9Var.S1));
                    return;
                }
                return;
            case 14:
                mr9.R3((mr9[]) obj3, (ArrayList) obj, (vjc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                m3a m3aVar = (m3a) obj3;
                m3aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                m3aVar.e = paint;
                Bitmap bitmap4 = m3aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                m3aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                m3aVar.f = new Matrix();
                k55 k55Var2 = m3aVar.h;
                k55Var2.c((Bitmap) obj2);
                em0.d(k55Var2, m3aVar.s);
                ViewGroup viewGroup = m3aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                vjc vjcVar10 = (vjc) obj2;
                ((ArrayList) obj).add(kic.k(((jk5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                cba cbaVar = (cba) obj3;
                ArrayList arrayList18 = cbaVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i33 = cbaVar.a;
                ArrayList arrayList19 = cbaVar.d;
                if (tL_error4 != null) {
                    if (cbaVar.r) {
                        arrayList19.clear();
                        cbaVar.r = false;
                    }
                    cbaVar.h = true;
                    cbaVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                oj7.s1(i33).k4(channels_channelparticipants.users, false);
                oj7.s1(i33).d4(channels_channelparticipants.chats, false);
                if (cbaVar.r) {
                    arrayList19.clear();
                    cbaVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i34 = 0;
                while (i34 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i34);
                    i34++;
                    TLObject b2 = oj7.s1(i33).b2(si3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    cbaVar.h = true;
                }
                cbaVar.f = false;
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
                lba lbaVar = (lba) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                vjc vjcVar11 = (vjc) obj2;
                int i35 = lbaVar.S1;
                xfb xfbVar = lbaVar.Q1;
                if (xfbVar != null) {
                    arrayList21.add(kic.F(bm.M(16.0f)));
                    ArrayList arrayList22 = xfbVar.i;
                    int size11 = arrayList22.size();
                    int i36 = i35;
                    int i37 = 0;
                    while (i37 < size11) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        db7 db7Var = (db7) obj13;
                        int i38 = yhb.c;
                        kic M4 = kic.M(yhb.class);
                        M4.v = 1;
                        M4.A = 0;
                        M4.H = db7Var;
                        if (db7Var != null && (storyItem = db7Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        M4.C = j;
                        M4.f = true;
                        M4.w = i35;
                        M4.N(lbaVar.R1.containsKey(Integer.valueOf(db7Var.f1())));
                        M4.v = 1;
                        arrayList21.add(M4);
                        i36--;
                        if (i36 == 0) {
                            i36 = i35;
                        }
                    }
                    if (xfbVar.k() || !xfbVar.r) {
                        while (true) {
                            if (i36 <= 0) {
                                i6 = i35;
                            } else {
                                i6 = i36;
                            }
                            if (i8 < i6) {
                                i8++;
                                kic q24 = kic.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(kic.F(bm.M(68.0f)));
                    return;
                }
                return;
            case 22:
                tga tgaVar = (tga) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    tgaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                vjc vjcVar12 = (vjc) obj2;
                ((cla) obj3).c0((ArrayList) obj);
                return;
            case 24:
                e(obj, obj2);
                return;
            case 25:
                f(obj, obj2);
                return;
            case 26:
                ((m9b) obj3).G0((ArrayList) obj, (vjc) obj2);
                return;
            case 27:
                g(obj, obj2);
                return;
            case 28:
                h(obj, obj2);
                return;
            default:
                c9b c9bVar = (c9b) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                vjc vjcVar13 = (vjc) obj2;
                arrayList23.add(kic.v(ki6.M0(2131743770, null)));
                ArrayList w = g7b.v(c9bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i39 = 0;
                    int i40 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !c9bVar.Q1) {
                            i39++;
                        } else {
                            arrayList23.add(y8b.i(i8, i40, tL_starsTopupOption));
                            i40++;
                        }
                        i8++;
                    }
                    boolean z8 = c9bVar.Q1;
                    if (!z8 && i39 > 0) {
                        if (z8) {
                            i7 = 2131747487;
                        } else {
                            i7 = 2131747478;
                        }
                        String M05 = ki6.M0(i7, null);
                        int i41 = u8b.b;
                        kic M5 = kic.M(u8b.class);
                        M5.d = -1;
                        M5.m = M05;
                        M5.f = !c9bVar.Q1;
                        M5.r = true;
                        arrayList23.add(M5);
                    }
                } else {
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                    arrayList23.add(kic.p(31));
                }
                arrayList23.add(kic.k(c9bVar.O1));
                return;
        }
    }
}
