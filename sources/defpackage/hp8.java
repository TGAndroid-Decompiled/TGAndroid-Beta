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
public final class hp8 implements fkc {
    public final byte a;
    public final Object b;

    public hp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp8.b(java.lang.Object, java.lang.Object):void");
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
        f9a f9aVar = (f9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        e9a e9aVar = f9aVar.X1;
        e9a e9aVar2 = f9aVar.W1;
        TLRPC.User user = f9aVar.P1;
        e9a e9aVar3 = f9aVar.V1;
        if (e9aVar3 != null) {
            ArrayList arrayList2 = e9aVar3.d;
            if (e9aVar2 != null) {
                ArrayList arrayList3 = e9aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(uic.h(f9aVar.a).e()));
                arrayList.add(yfc.F(3, ul.M(64.0f)));
                int i5 = 29;
                if (e9aVar != null && !TextUtils.isEmpty(e9aVar.c.q)) {
                    ArrayList arrayList4 = e9aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(ai3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(ai3.d(tLObject)));
                            yfc x = yfc.x(tLObject);
                            if (ai3.d(tLObject) == ai3.d(f9aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (e9aVar.f) {
                        arrayList.add(yfc.p(29));
                        arrayList.add(yfc.p(29));
                        arrayList.add(yfc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(yfc.k(f9aVar.U1));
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
                        if (ai3.d((TLObject) obj4) == ai3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(ai3.d(user)))) {
                                if (se2.V(f9aVar.O1)) {
                                    i4 = 2131752484;
                                } else {
                                    i4 = 2131749246;
                                }
                                arrayList.add(yfc.s(fg6.M0(i4, null)));
                                hashSet.add(Long.valueOf(ai3.d(user)));
                                yfc x2 = yfc.x(user);
                                if (ai3.d(user) == ai3.d(f9aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(ai3.d(tLObject2)))) {
                        if (z) {
                            if (se2.V(f9aVar.O1)) {
                                i3 = 2131752484;
                            } else {
                                i3 = 2131749246;
                            }
                            arrayList.add(yfc.s(fg6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(ai3.d(tLObject2)));
                        yfc x3 = yfc.x(tLObject2);
                        if (ai3.d(tLObject2) == ai3.d(f9aVar.R1)) {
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
                if (e9aVar3.f) {
                    arrayList.add(yfc.p(i10));
                    arrayList.add(yfc.p(i10));
                    arrayList.add(yfc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(ai3.d(user)))) {
                    if (se2.V(f9aVar.O1)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131749175;
                    }
                    arrayList.add(yfc.s(fg6.M0(i2, null)));
                    hashSet.add(Long.valueOf(ai3.d(user)));
                    yfc x4 = yfc.x(user);
                    if (ai3.d(user) == ai3.d(f9aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(ai3.d(tLObject3)))) {
                        if (z2) {
                            if (se2.V(f9aVar.O1)) {
                                i = 2131752247;
                            } else {
                                i = 2131749175;
                            }
                            arrayList.add(yfc.s(fg6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(ai3.d(tLObject3)));
                        yfc x5 = yfc.x(tLObject3);
                        if (ai3.d(tLObject3) == ai3.d(f9aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && e9aVar2.f) {
                    arrayList.add(yfc.p(i10));
                    arrayList.add(yfc.p(i10));
                    arrayList.add(yfc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        k9a k9aVar = (k9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        o4b o4bVar = k9aVar.P1;
        if (o4bVar == null) {
            return;
        }
        ArrayList arrayList2 = o4bVar.l;
        arrayList.add(yfc.E(ul.M(16.0f)));
        if (o4bVar.i && arrayList2.isEmpty()) {
            yfc q = yfc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            yfc q2 = yfc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            yfc q3 = yfc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            yfc q4 = yfc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            yfc q5 = yfc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            yfc q6 = yfc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            yfc q7 = yfc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            yfc q8 = yfc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            yfc q9 = yfc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(k9aVar.O1))) {
                    int i5 = p15.b;
                    yfc L = yfc.L(p15.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = k9aVar.Q1;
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
            if (o4bVar.i || !o4bVar.j) {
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
                    yfc q10 = yfc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(yfc.E(ul.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        String str;
        vya vyaVar = (vya) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        ArrayList arrayList2 = vyaVar.U1;
        boolean z = vyaVar.l2;
        jf0 jf0Var = vyaVar.X1;
        ArrayList arrayList3 = vyaVar.S1;
        ArrayList arrayList4 = vyaVar.R1;
        jf0 jf0Var2 = vyaVar.W1;
        jf0 jf0Var3 = vyaVar.V1;
        ArrayList arrayList5 = vyaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(yfc.E(ul.M(315.0f)));
            int i = 0;
            jf0Var3.a = 0;
            jf0Var3.b();
            jf0Var2.a = 0;
            jf0Var2.b();
            jf0Var.a = 0;
            jf0Var.b();
            int i2 = vyaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(yfc.g(ul.U2(fg6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(sya.i(i2, new rya((TL_stars.starGiftAttributeBackdrop) jf0Var3.b(), (TL_stars.starGiftAttributePattern) jf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(yfc.g(ul.U2(fg6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(sya.i(i2, new rya((TL_stars.starGiftAttributeBackdrop) jf0Var3.b(), (TL_stars.starGiftAttributePattern) jf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(yfc.g(ul.U2(fg6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(sya.i(i2, new rya((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) jf0Var2.b(), (TL_stars.starGiftAttributeModel) jf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(yfc.g(ul.U2(fg6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(sya.i(i2, new rya((TL_stars.starGiftAttributeBackdrop) jf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) jf0Var.b())));
                }
            }
        }
    }

    private final void f(Object obj, Object obj2) {
        ((c7b) this.b).F0((ArrayList) obj, (hhc) obj2);
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        m6b m6bVar = (m6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        arrayList.add(yfc.k(m6bVar.O1));
        arrayList.add(yfc.v(fg6.M0(2131743809, null)));
        ArrayList r = x4b.v(m6bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!m6bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = n6b.b;
                    yfc L = yfc.L(n6b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = fg6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = gj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = m6bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747520;
                } else {
                    i = 2131747511;
                }
                String M0 = fg6.M0(i, null);
                int i7 = j6b.b;
                yfc L2 = yfc.L(j6b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !m6bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(yfc.p(31));
            arrayList.add(yfc.p(31));
            arrayList.add(yfc.p(31));
        }
        arrayList.add(yfc.k(m6bVar.P1));
    }

    private final void h(Object obj, Object obj2) {
        q6b q6bVar = (q6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        hhc hhcVar = (hhc) obj2;
        long j = q6bVar.O1;
        gs0 gs0Var = q6bVar.P1;
        arrayList.add(yfc.m(gs0Var));
        boolean z = q6bVar.U1;
        if (z) {
            arrayList.add(yfc.v(fg6.M0(2131743809, null)));
        }
        ArrayList w = x4b.v(q6bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !q6bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(n6b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747511;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(yfc.k(gs0Var));
                    arrayList.add(yfc.v(fg6.M0(2131743809, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(n6b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(n6b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = q6bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747520;
                            }
                            String M0 = fg6.M0(i5, null);
                            int i9 = j6b.b;
                            yfc L = yfc.L(j6b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !q6bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        q6bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = q6bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747520;
                        }
                        String M02 = fg6.M0(i5, null);
                        int i10 = j6b.b;
                        yfc L2 = yfc.L(j6b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !q6bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(n6b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(yfc.p(31));
                arrayList.add(yfc.p(31));
                arrayList.add(yfc.p(31));
            }
        }
        arrayList.add(yfc.k(q6bVar.Q1));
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
                hhc hhcVar = (hhc) obj2;
                x8b x8bVar = ((ip8) obj3).P1;
                if (x8bVar != null) {
                    arrayList.add(yfc.E(ul.M(12.0f)));
                    arrayList.add(yfc.h(0, 0, x8bVar));
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 2:
                eq8 eq8Var = (eq8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                String M0 = fg6.M0(2131754261, null);
                yfc yfcVar = new yfc(2);
                yfcVar.m = M0;
                yfcVar.k = 2131623947;
                arrayList2.add(yfcVar);
                yfc i9 = yfc.i(1, fg6.M0(2131754262, null));
                i9.M(eq8Var.n);
                arrayList2.add(i9);
                arrayList2.add(yfc.C(2, null));
                if (eq8Var.n) {
                    arrayList2.add(yfc.v(fg6.M0(2131746552, null)));
                    int[] a = pua.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) eq8Var.getMessagesController().n4.S1.f());
                    hb8 hb8Var = new hb8((byte) 8);
                    oua ouaVar = new oua();
                    ouaVar.c = a;
                    ouaVar.d = (byte) 20;
                    ouaVar.e = hb8Var;
                    eq8Var.b.d((int) Utilities.k(eq8Var.r, 10000L, 0L), ouaVar, new cn7(eq8Var, (byte) 16));
                    arrayList2.add(yfc.j(3, eq8Var.b));
                    if (eq8Var.r > 0) {
                        str = eq8Var.a0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(yfc.C(4, str));
                    TLRPC.Chat M02 = eq8Var.getMessagesController().M0(Long.valueOf(eq8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(se2.K(M02, false))) {
                        eq8Var.c.setLink(eq8Var.getMessagesController().P2 + "/" + se2.K(M02, false) + "?direct");
                        arrayList2.add(yfc.v(fg6.M0(2131752352, null)));
                        arrayList2.add(yfc.j(5, eq8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                iq8 iq8Var = (iq8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                hhc hhcVar3 = (hhc) obj2;
                ArrayList arrayList4 = iq8Var.e;
                ArrayList arrayList5 = iq8Var.n;
                if (iq8Var.d == null) {
                    arrayList3.add(yfc.q(-1, 7));
                    arrayList3.add(yfc.q(-2, 7));
                    arrayList3.add(yfc.q(-3, 7));
                    iq8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(iq8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(yfc.s(fg6.M0(2131745395, null)));
                    }
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj4 = arrayList4.get(i10);
                        i10++;
                        yfc yfcVar2 = new yfc(33);
                        yfcVar2.H = (k97) obj4;
                        arrayList3.add(yfcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(yfc.s(fg6.M0(2131745396, null)));
                    }
                    int size2 = arrayList5.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj5 = arrayList5.get(i11);
                        i11++;
                        yfc yfcVar3 = new yfc(33);
                        yfcVar3.H = (k97) obj5;
                        arrayList3.add(yfcVar3);
                    }
                }
                if (iq8Var.w || ((iq8Var.N && !iq8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !iq8Var.s))) {
                    arrayList3.add(yfc.q(iq8Var.M * 3, 7));
                    arrayList3.add(yfc.q((iq8Var.M * 3) + 1, 7));
                    arrayList3.add(yfc.q((iq8Var.M * 3) + 2, 7));
                }
                iq8Var.R = arrayList3.isEmpty();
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
                m35 m35Var = profileActivity.j7;
                m35Var.b((Bitmap) obj2);
                yl0.d(m35Var, profileActivity.fragmentView);
                profileActivity.k7.d();
                return;
            case 6:
                b19 b19Var = (b19) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                hhc hhcVar4 = (hhc) obj2;
                nvb nvbVar = b19Var.c;
                mna mnaVar = b19Var.a;
                o4b o4bVar = b19Var.e;
                if (o4bVar != null) {
                    if ((!o4bVar.e || o4bVar.g != 783) && o4bVar.l.size() <= 0) {
                        o4b o4bVar2 = b19Var.e;
                        if (o4bVar2.j && !o4bVar2.i) {
                            return;
                        }
                    }
                    o4b o4bVar3 = b19Var.e;
                    if (o4bVar3 != null && (i3 = o4bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    o4b o4bVar4 = b19Var.e;
                    if (o4bVar4 != null) {
                        ArrayList arrayList7 = o4bVar4.l;
                        int size3 = arrayList7.size();
                        int i12 = 3;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj6 = arrayList7.get(i13);
                            i13++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z6 = b19Var.d;
                            int i14 = p15.b;
                            yfc L = yfc.L(p15.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z6;
                            if (b19Var.h && (b19Var.e != mnaVar.d || savedStarGift.pinned_to_top)) {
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
                        o4b o4bVar5 = b19Var.e;
                        if (o4bVar5.i || !o4bVar5.j) {
                            int i15 = 0;
                            while (true) {
                                if (i12 <= 0) {
                                    i2 = 3;
                                } else {
                                    i2 = i12;
                                }
                                if (i15 < i2) {
                                    i15++;
                                    yfc q = yfc.q(i15, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (mnaVar.d == b19Var.e) {
                        arrayList6.add(yfc.E(ul.M(20.0f)));
                        if (mnaVar.c == uic.h(b19Var.b).e()) {
                            int i16 = svb.z6;
                            int w0 = svb.w0(i16, nvbVar);
                            String M03 = fg6.M0(2131746346, null);
                            int M = ul.M(24.0f);
                            int i17 = c19.b;
                            yfc L2 = yfc.L(c19.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = w0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = nvbVar;
                            L2.I = Integer.valueOf(i16);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(yfc.E(ul.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(yfc.E(ul.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (b19Var.J) {
                            f = 42.0f;
                        }
                        arrayList6.add(0, yfc.E(ul.M(f)));
                    }
                    if (b19Var.f.getSpanCount() != max) {
                        ul.e3(new n09(b19Var, max, (byte) 1));
                    }
                    mnaVar.s();
                    mnaVar.post(new h09(mnaVar, (byte) 3));
                    return;
                }
                return;
            case 7:
                s29 s29Var = (s29) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!s29Var.T && !s29Var.S) {
                    s29Var.H = bitmap2;
                    s29Var.n.invalidate();
                    s29Var.d();
                    s29Var.F.b(bitmap3);
                    s29Var.h.post(new o29(s29Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 8:
                s59 s59Var = (s59) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = s59Var.e;
                s59Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    s59Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        s59Var.b.serializeToStream(serializedData);
                        qh7.s1(s59Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                if (shareThemeBackdrops == null) {
                    z5 = false;
                }
                s59Var.d = z5;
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
                ni9 ni9Var = (ni9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                hhc hhcVar5 = (hhc) obj2;
                mhc mhcVar = ni9Var.f;
                oi9 oi9Var = ni9Var.w;
                ArrayList arrayList11 = oi9Var.n1;
                mp0 mp0Var = ni9Var.h;
                if (mp0Var.getMeasuredHeight() <= 0) {
                    mp0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(120.0f), Integer.MIN_VALUE));
                }
                yfc E = yfc.E(mp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((mp0Var.getMeasuredHeight() / ul.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ni9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ni9Var.c != null || ni9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ni9Var.c != null) {
                        Context context = ni9Var.getContext();
                        int i19 = svb.L6;
                        int i20 = oi9.r1;
                        vj5 vj5Var = new vj5(context, i19, 21, 0, 0, false, false, oi9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ni9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            vj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ni9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                vj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        qwb.h(svb.h5, oi9Var.H0, vj5Var);
                        yfc k = yfc.k(vj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (ni9Var.b != null) {
                        for (int i21 = 0; i21 < ni9Var.b.options.size(); i21++) {
                            yfc yfcVar4 = new yfc(30);
                            yfcVar4.m = ni9Var.b.options.get(i21).text;
                            yfcVar4.k = 2131232067;
                            yfcVar4.d = i21;
                            arrayList10.add(yfcVar4);
                            measuredHeight += 50;
                        }
                    } else if (ni9Var.c != null) {
                        for (int i22 = 0; i22 < ni9Var.c.options.size(); i22++) {
                            yfc yfcVar5 = new yfc(30);
                            yfcVar5.m = ni9Var.c.options.get(i22).text;
                            yfcVar5.k = 2131232067;
                            yfcVar5.d = i22;
                            arrayList10.add(yfcVar5);
                            measuredHeight += 50;
                        }
                    } else if (ni9Var.d != null) {
                        if (ni9Var.n == null) {
                            Context context2 = ni9Var.getContext();
                            int i23 = oi9.r1;
                            mi9 mi9Var = new mi9(ni9Var, context2, oi9Var.H0);
                            ni9Var.n = mi9Var;
                            mi9Var.setShowLimitWhenNear(100);
                        }
                        gw3 gw3Var = ni9Var.n.d;
                        if (ni9Var.d.optional) {
                            i4 = 2131745909;
                        } else {
                            i4 = 2131745915;
                        }
                        gw3Var.setHint(fg6.M0(i4, null));
                        yfc k2 = yfc.k(ni9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = oi9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745911;
                            } else {
                                i5 = 2131745914;
                            }
                            arrayList10.add(yfc.D(fg6.M0(i5, null)));
                        } else if (ai3.D(j2)) {
                            arrayList10.add(yfc.D(fg6.M0(2131745910, null)));
                        } else if (se2.V(qh7.s1(oi9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(yfc.D(fg6.M0(2131745913, null)));
                        } else {
                            arrayList10.add(yfc.D(fg6.M0(2131745912, null)));
                        }
                        if (ni9Var.r == null) {
                            g61 g61Var = new g61(oi9Var.H0, ni9Var.getContext(), true);
                            ni9Var.s = g61Var;
                            g61Var.i(fg6.M0(2131745908, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ni9Var.getContext());
                            ni9Var.r = frameLayout;
                            qwb.h(svb.h5, oi9Var.H0, frameLayout);
                            ni9Var.r.addView(ni9Var.s, n0f.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ni9Var.getContext());
                            qwb.h(svb.d7, oi9Var.H0, view);
                            ni9Var.r.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 48));
                        }
                        g61 g61Var2 = ni9Var.s;
                        if (!ni9Var.d.optional && TextUtils.isEmpty(ni9Var.n.getText())) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        g61Var2.setEnabled(z2);
                        ni9Var.s.setOnClickListener(new gu8(ni9Var, (byte) 7));
                        yfc k3 = yfc.k(ni9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((yfc) f10.g(1, arrayList10)).j = true;
                    if (oi9Var.k1 && ni9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ni9Var.getContext());
                        Drawable mutate = ni9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        qwb.x(frameLayout2, mutate, svb.b7, oi9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        qwb.x(frameLayout2, colorDrawable, svb.a7, oi9Var.H0, PorterDuff.Mode.SRC_IN);
                        uo2 uo2Var = new uo2(colorDrawable, mutate, 0, 0);
                        uo2Var.x = true;
                        frameLayout2.setBackground(uo2Var);
                        db6 db6Var = new db6(ni9Var.getContext(), null);
                        db6Var.setTextSize(1, 14.0f);
                        db6Var.setText(ul.J2(fg6.M0(2131745906, null), oi9Var.H0, null));
                        qwb.X(db6Var, svb.A6, oi9Var.H0);
                        db6Var.setGravity(17);
                        frameLayout2.addView(db6Var, n0f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        yfc k4 = yfc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (mhcVar != null) {
                    int i24 = oi9.r1;
                    if (oi9Var.b.getMeasuredHeight() - ul.m < ul.M(measuredHeight)) {
                        mhcVar.g3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    mhcVar.g3.j1(true);
                    return;
                }
                return;
            case 10:
                pk9 pk9Var = (pk9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                hhc hhcVar6 = (hhc) obj2;
                gk9 gk9Var = pk9Var.e;
                ArrayList arrayList13 = gk9Var.e;
                int size5 = arrayList13.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList13.get(i25);
                    i25++;
                    arrayList12.add(p15.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (gk9Var.z || !gk9Var.A) {
                    yfc q2 = yfc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    yfc q3 = yfc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    yfc q4 = yfc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (gk9Var.e.isEmpty()) {
                        yfc q5 = yfc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        yfc q6 = yfc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        yfc q7 = yfc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        yfc q8 = yfc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        yfc q9 = yfc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        yfc q10 = yfc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        yfc q11 = yfc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        yfc q12 = yfc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        yfc q13 = yfc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        yfc q14 = yfc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        yfc q15 = yfc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        yfc q16 = yfc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !gk9Var.z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                pk9Var.t0(z3);
                return;
            case 11:
                ok9 ok9Var = (ok9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                hhc hhcVar7 = (hhc) obj2;
                nk9 nk9Var = ok9Var.P1;
                if (nk9Var != null) {
                    o4b o4bVar6 = nk9Var.b;
                    gk9 gk9Var2 = nk9Var.c;
                    if (o4bVar6 != null && gk9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(ok9Var.a).getCurrentTime();
                        arrayList14.add(yfc.u(-1, fg6.M0(2131749709, null)));
                        ArrayList arrayList15 = o4bVar6.l;
                        int size6 = arrayList15.size();
                        int i26 = 0;
                        boolean z7 = true;
                        int i27 = 0;
                        while (i27 < size6) {
                            Object obj9 = arrayList15.get(i27);
                            int i28 = i27 + 1;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            if (ok9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || wz7.o(savedStarGift2.gift)) {
                                i27 = i28;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                yfc i29 = p15.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i29.g = z4;
                                arrayList14.add(i29);
                                i26++;
                                i27 = i28;
                                z7 = false;
                            }
                        }
                        if (!o4bVar6.i && o4bVar6.j) {
                            if (z7) {
                                arrayList14.add(yfc.g(fg6.M0(2131749708, null)));
                            }
                        } else {
                            int i30 = i26 % 3;
                            int i31 = 6 - i30;
                            for (int i32 = 0; i32 < i31; i32++) {
                                yfc q17 = yfc.q((i32 - i30) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (gk9Var2.f > 0 || ok9Var.a2) {
                            ok9Var.a2 = true;
                            String M04 = fg6.M0(2131749711, null);
                            yfc yfcVar6 = new yfc(42);
                            yfcVar6.d = -2;
                            yfcVar6.p = M04;
                            arrayList14.add(yfcVar6);
                            HorizontalScrollView horizontalScrollView = ok9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(yfc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = gk9Var2.e;
                            int size7 = arrayList16.size();
                            int i33 = 0;
                            while (i33 < size7) {
                                Object obj10 = arrayList16.get(i33);
                                i33++;
                                arrayList14.add(p15.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (gk9Var2.z || !gk9Var2.A) {
                                yfc q18 = yfc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                yfc q19 = yfc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                yfc q20 = yfc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                yfc q21 = yfc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                yfc q22 = yfc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                yfc q23 = yfc.q(15, 35);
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
                hhc hhcVar8 = (hhc) obj2;
                ((ArrayList) obj).add(yfc.k(((gi5) obj3).P1));
                return;
            case 13:
                xl9 xl9Var = (xl9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                hhc hhcVar9 = (hhc) obj2;
                arrayList17.add(yfc.j(1, xl9Var.R1));
                arrayList17.add(yfc.j(3, xl9Var.U1));
                if (xl9Var.Z1 != null) {
                    arrayList17.add(yfc.j(2, xl9Var.S1));
                    return;
                }
                return;
            case 14:
                op9.R3((op9[]) obj3, (ArrayList) obj, (hhc) obj2);
                return;
            case 15:
                b(obj, obj2);
                return;
            case 16:
                o1a o1aVar = (o1a) obj3;
                o1aVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                o1aVar.e = paint;
                Bitmap bitmap4 = o1aVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                o1aVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                o1aVar.f = new Matrix();
                m35 m35Var2 = o1aVar.h;
                m35Var2.b((Bitmap) obj2);
                yl0.d(m35Var2, o1aVar.s);
                ViewGroup viewGroup = o1aVar.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 17:
                hhc hhcVar10 = (hhc) obj2;
                ((ArrayList) obj).add(yfc.k(((gi5) obj3).P1));
                return;
            case 18:
                c(obj, obj2);
                return;
            case 19:
                e9a e9aVar = (e9a) obj3;
                ArrayList arrayList18 = e9aVar.e;
                TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                int i34 = e9aVar.a;
                ArrayList arrayList19 = e9aVar.d;
                if (tL_error4 != null) {
                    if (e9aVar.r) {
                        arrayList19.clear();
                        e9aVar.r = false;
                    }
                    e9aVar.h = true;
                    e9aVar.f = false;
                    int size8 = arrayList18.size();
                    while (i8 < size8) {
                        Object obj11 = arrayList18.get(i8);
                        i8++;
                        ((Runnable) obj11).run();
                    }
                    return;
                }
                qh7.s1(i34).k4(channels_channelparticipants.users, false);
                qh7.s1(i34).d4(channels_channelparticipants.chats, false);
                if (e9aVar.r) {
                    arrayList19.clear();
                    e9aVar.r = false;
                }
                ArrayList<TLRPC.ChannelParticipant> arrayList20 = channels_channelparticipants.participants;
                int size9 = arrayList20.size();
                int i35 = 0;
                while (i35 < size9) {
                    TLRPC.ChannelParticipant channelParticipant = arrayList20.get(i35);
                    i35++;
                    TLObject b2 = qh7.s1(i34).b2(ai3.n(channelParticipant.peer));
                    if (b2 != null) {
                        arrayList19.add(b2);
                    }
                }
                if (channels_channelparticipants.participants.size() < 30) {
                    e9aVar.h = true;
                }
                e9aVar.f = false;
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
                n9a n9aVar = (n9a) obj3;
                ArrayList arrayList21 = (ArrayList) obj;
                hhc hhcVar11 = (hhc) obj2;
                int i36 = n9aVar.S1;
                odb odbVar = n9aVar.Q1;
                if (odbVar != null) {
                    arrayList21.add(yfc.E(ul.M(16.0f)));
                    ArrayList arrayList22 = odbVar.i;
                    int size11 = arrayList22.size();
                    int i37 = i36;
                    int i38 = 0;
                    while (i38 < size11) {
                        Object obj13 = arrayList22.get(i38);
                        i38++;
                        k97 k97Var = (k97) obj13;
                        int i39 = kfb.c;
                        yfc L3 = yfc.L(kfb.class);
                        L3.v = 1;
                        L3.A = 0;
                        L3.H = k97Var;
                        if (k97Var != null && (storyItem = k97Var.l) != null) {
                            j = storyItem.id;
                        } else {
                            j = -1;
                        }
                        L3.C = j;
                        L3.f = true;
                        L3.w = i36;
                        L3.M(n9aVar.R1.containsKey(Integer.valueOf(k97Var.f1())));
                        L3.v = 1;
                        arrayList21.add(L3);
                        i37--;
                        if (i37 == 0) {
                            i37 = i36;
                        }
                    }
                    if (odbVar.k() || !odbVar.r) {
                        while (true) {
                            if (i37 <= 0) {
                                i6 = i36;
                            } else {
                                i6 = i37;
                            }
                            if (i8 < i6) {
                                i8++;
                                yfc q24 = yfc.q(i8, 34);
                                q24.v = 1;
                                arrayList21.add(q24);
                            }
                        }
                    }
                    arrayList21.add(yfc.E(ul.M(68.0f)));
                    return;
                }
                return;
            case 22:
                vea veaVar = (vea) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    veaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 23:
                hhc hhcVar12 = (hhc) obj2;
                ((yia) obj3).b0((ArrayList) obj);
                return;
            case 24:
                gya gyaVar = (gya) obj3;
                ArrayList arrayList23 = (ArrayList) obj;
                hhc hhcVar13 = (hhc) obj2;
                LinearLayout linearLayout = gyaVar.P1;
                if (linearLayout != null) {
                    arrayList23.add(yfc.k(linearLayout));
                }
                LinearLayout linearLayout2 = gyaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList23.add(yfc.k(linearLayout2));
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
                r6b r6bVar = (r6b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                hhc hhcVar14 = (hhc) obj2;
                arrayList24.add(yfc.v(fg6.M0(2131743809, null)));
                ArrayList w = x4b.v(r6bVar.a, false).w();
                if (w != null && !w.isEmpty()) {
                    int i40 = 0;
                    int i41 = 1;
                    while (i8 < w.size()) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i8);
                        if (tL_starsTopupOption.extended && !r6bVar.Q1) {
                            i40++;
                        } else {
                            arrayList24.add(n6b.i(i8, i41, tL_starsTopupOption));
                            i41++;
                        }
                        i8++;
                    }
                    boolean z8 = r6bVar.Q1;
                    if (!z8 && i40 > 0) {
                        if (z8) {
                            i7 = 2131747520;
                        } else {
                            i7 = 2131747511;
                        }
                        String M05 = fg6.M0(i7, null);
                        int i42 = j6b.b;
                        yfc L4 = yfc.L(j6b.class);
                        L4.d = -1;
                        L4.m = M05;
                        L4.f = !r6bVar.Q1;
                        L4.r = true;
                        arrayList24.add(L4);
                    }
                } else {
                    arrayList24.add(yfc.p(31));
                    arrayList24.add(yfc.p(31));
                    arrayList24.add(yfc.p(31));
                    arrayList24.add(yfc.p(31));
                    arrayList24.add(yfc.p(31));
                }
                arrayList24.add(yfc.k(r6bVar.O1));
                return;
        }
    }
}
