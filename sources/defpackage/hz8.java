package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
public final class hz8 implements jhe {
    public final byte a;
    public final Object b;

    public hz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        ica icaVar = (ica) this.b;
        icaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        icaVar.e = paint;
        Bitmap bitmap = icaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        icaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        icaVar.f = new Matrix();
        ab5 ab5Var = icaVar.h;
        ab5Var.b((Bitmap) obj2);
        rn0.d(ab5Var, icaVar.s);
        ViewGroup viewGroup = icaVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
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
        gka gkaVar = (gka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        fka fkaVar = gkaVar.a2;
        fka fkaVar2 = gkaVar.Z1;
        TLRPC.User user = gkaVar.S1;
        fka fkaVar3 = gkaVar.Y1;
        if (fkaVar3 != null) {
            ArrayList arrayList2 = fkaVar3.d;
            if (fkaVar2 != null) {
                ArrayList arrayList3 = fkaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(mfe.h(gkaVar.a).e()));
                arrayList.add(lce.G(3, an.M(64.0f)));
                int i5 = 29;
                if (fkaVar != null && !TextUtils.isEmpty(fkaVar.c.q)) {
                    ArrayList arrayList4 = fkaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(dm3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(dm3.d(tLObject)));
                            lce x = lce.x(tLObject);
                            if (dm3.d(tLObject) == dm3.d(gkaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (fkaVar.f) {
                        arrayList.add(lce.p(29));
                        arrayList.add(lce.p(29));
                        arrayList.add(lce.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(lce.k(gkaVar.X1));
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
                        if (dm3.d((TLObject) obj4) == dm3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(dm3.d(user)))) {
                                if (yg2.V(gkaVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749141;
                                }
                                arrayList.add(lce.s(qo6.M0(i4, null)));
                                hashSet.add(Long.valueOf(dm3.d(user)));
                                lce x2 = lce.x(user);
                                if (dm3.d(user) == dm3.d(gkaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(dm3.d(tLObject2)))) {
                        if (z) {
                            if (yg2.V(gkaVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749141;
                            }
                            arrayList.add(lce.s(qo6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(dm3.d(tLObject2)));
                        lce x3 = lce.x(tLObject2);
                        if (dm3.d(tLObject2) == dm3.d(gkaVar.U1)) {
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
                if (fkaVar3.f) {
                    arrayList.add(lce.p(i10));
                    arrayList.add(lce.p(i10));
                    arrayList.add(lce.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(dm3.d(user)))) {
                    if (yg2.V(gkaVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749070;
                    }
                    arrayList.add(lce.s(qo6.M0(i2, null)));
                    hashSet.add(Long.valueOf(dm3.d(user)));
                    lce x4 = lce.x(user);
                    if (dm3.d(user) == dm3.d(gkaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(dm3.d(tLObject3)))) {
                        if (z2) {
                            if (yg2.V(gkaVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749070;
                            }
                            arrayList.add(lce.s(qo6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(dm3.d(tLObject3)));
                        lce x5 = lce.x(tLObject3);
                        if (dm3.d(tLObject3) == dm3.d(gkaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && fkaVar2.f) {
                    arrayList.add(lce.p(i10));
                    arrayList.add(lce.p(i10));
                    arrayList.add(lce.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        fka fkaVar = (fka) this.b;
        ArrayList arrayList = fkaVar.e;
        oic oicVar = (oic) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = fkaVar.a;
        ArrayList arrayList2 = fkaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (fkaVar.r) {
                arrayList2.clear();
                fkaVar.r = false;
            }
            fkaVar.h = true;
            fkaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        kq7.w1(i).q4(oicVar.users, false);
        kq7.w1(i).j4(oicVar.chats, false);
        if (fkaVar.r) {
            arrayList2.clear();
            fkaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = oicVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = kq7.w1(i).f2(dm3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (oicVar.participants.size() < 30) {
            fkaVar.h = true;
        }
        fkaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        mka mkaVar = (mka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        jgb jgbVar = mkaVar.S1;
        if (jgbVar == null) {
            return;
        }
        ArrayList arrayList2 = jgbVar.l;
        arrayList.add(lce.F(an.M(16.0f)));
        if (jgbVar.i && arrayList2.isEmpty()) {
            lce q = lce.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            lce q2 = lce.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            lce q3 = lce.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            lce q4 = lce.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            lce q5 = lce.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            lce q6 = lce.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            lce q7 = lce.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            lce q8 = lce.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            lce q9 = lce.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(mkaVar.R1))) {
                    lce j2 = q85.j(savedStarGift, true, false);
                    HashSet hashSet = mkaVar.T1;
                    int i5 = savedStarGift.msg_id;
                    if (i5 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i5;
                    }
                    j2.N(hashSet.contains(Long.valueOf(j)));
                    j2.v = 1;
                    arrayList.add(j2);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (jgbVar.i || !jgbVar.j) {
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
                    lce q10 = lce.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(lce.F(an.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        pka pkaVar = (pka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        int i2 = pkaVar.V1;
        fpb fpbVar = pkaVar.T1;
        if (fpbVar == null) {
            return;
        }
        arrayList.add(lce.F(an.M(16.0f)));
        ArrayList arrayList2 = fpbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            vh7 vh7Var = (vh7) obj3;
            int i6 = krb.c;
            lce M = lce.M(krb.class);
            M.v = 1;
            M.A = 0;
            M.H = vh7Var;
            if (vh7Var != null && (storyItem = vh7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(pkaVar.U1.containsKey(Integer.valueOf(vh7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (fpbVar.k() || !fpbVar.r) {
            while (true) {
                if (i4 <= 0) {
                    i = i2;
                } else {
                    i = i4;
                }
                if (i3 >= i) {
                    break;
                }
                i3++;
                lce q = lce.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(lce.F(an.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        wde wdeVar = (wde) obj2;
        ((jua) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        u9b u9bVar = (u9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        LinearLayout linearLayout = u9bVar.S1;
        if (linearLayout != null) {
            arrayList.add(lce.k(linearLayout));
        }
        LinearLayout linearLayout2 = u9bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(lce.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        iab iabVar = (iab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        ArrayList arrayList2 = iabVar.X1;
        boolean z = iabVar.o2;
        yg0 yg0Var = iabVar.a2;
        ArrayList arrayList3 = iabVar.V1;
        ArrayList arrayList4 = iabVar.U1;
        yg0 yg0Var2 = iabVar.Z1;
        yg0 yg0Var3 = iabVar.Y1;
        ArrayList arrayList5 = iabVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(lce.F(an.M(315.0f)));
            int i = 0;
            yg0Var3.a = 0;
            yg0Var3.e();
            yg0Var2.a = 0;
            yg0Var2.e();
            yg0Var.a = 0;
            yg0Var.e();
            int i2 = iabVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(lce.g(an.X2(qo6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(lce.g(an.X2(qo6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(lce.g(an.X2(qo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) yg0Var2.e(), (TL_stars.starGiftAttributeModel) yg0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(lce.g(an.X2(qo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(fab.i(i2, new eab((TL_stars.starGiftAttributeBackdrop) yg0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) yg0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((wib) this.b).N0((ArrayList) obj, (wde) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        hib hibVar = (hib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        arrayList.add(lce.k(hibVar.R1));
        arrayList.add(lce.v(qo6.M0(2131743663, null)));
        ArrayList r = sgb.v(hibVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!hibVar.W1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = iib.b;
                    lce M = lce.M(iib.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = qo6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = vk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    M.n = e;
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = hibVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747410;
                } else {
                    i = 2131747401;
                }
                String M0 = qo6.M0(i, null);
                int i7 = eib.b;
                lce M2 = lce.M(eib.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !hibVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(lce.p(31));
            arrayList.add(lce.p(31));
            arrayList.add(lce.p(31));
        }
        arrayList.add(lce.k(hibVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        lib libVar = (lib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        long j = libVar.R1;
        vt0 vt0Var = libVar.S1;
        arrayList.add(lce.m(vt0Var));
        boolean z = libVar.X1;
        if (z) {
            arrayList.add(lce.v(qo6.M0(2131743663, null)));
        }
        ArrayList w = sgb.v(libVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !libVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(iib.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747401;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(lce.k(vt0Var));
                    arrayList.add(lce.v(qo6.M0(2131743663, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(iib.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(iib.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = libVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747410;
                            }
                            String M0 = qo6.M0(i5, null);
                            int i9 = eib.b;
                            lce M = lce.M(eib.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !libVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        libVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = libVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747410;
                        }
                        String M02 = qo6.M0(i5, null);
                        int i10 = eib.b;
                        lce M2 = lce.M(eib.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !libVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(iib.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(lce.p(31));
                arrayList.add(lce.p(31));
                arrayList.add(lce.p(31));
            }
        }
        arrayList.add(lce.k(libVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz8.a(java.lang.Object, java.lang.Object):void");
    }
}
