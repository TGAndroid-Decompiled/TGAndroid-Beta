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
public final class mz8 implements dyc {
    public final byte a;
    public final Object b;

    public mz8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        qca qcaVar = (qca) this.b;
        qcaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        qcaVar.e = paint;
        Bitmap bitmap = qcaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        qcaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        qcaVar.f = new Matrix();
        gb5 gb5Var = qcaVar.h;
        gb5Var.b((Bitmap) obj2);
        vn0.d(gb5Var, qcaVar.s);
        ViewGroup viewGroup = qcaVar.H;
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
        nka nkaVar = (nka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        mka mkaVar = nkaVar.a2;
        mka mkaVar2 = nkaVar.Z1;
        TLRPC.User user = nkaVar.S1;
        mka mkaVar3 = nkaVar.Y1;
        if (mkaVar3 != null) {
            ArrayList arrayList2 = mkaVar3.d;
            if (mkaVar2 != null) {
                ArrayList arrayList3 = mkaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(hwc.h(nkaVar.a).e()));
                arrayList.add(htc.G(3, cn.M(64.0f)));
                int i5 = 29;
                if (mkaVar != null && !TextUtils.isEmpty(mkaVar.c.q)) {
                    ArrayList arrayList4 = mkaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(km3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(km3.d(tLObject)));
                            htc x = htc.x(tLObject);
                            if (km3.d(tLObject) == km3.d(nkaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (mkaVar.f) {
                        arrayList.add(htc.p(29));
                        arrayList.add(htc.p(29));
                        arrayList.add(htc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(htc.k(nkaVar.X1));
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
                        if (km3.d((TLObject) obj4) == km3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(km3.d(user)))) {
                                if (hh2.V(nkaVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749138;
                                }
                                arrayList.add(htc.s(xo6.M0(i4, null)));
                                hashSet.add(Long.valueOf(km3.d(user)));
                                htc x2 = htc.x(user);
                                if (km3.d(user) == km3.d(nkaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(km3.d(tLObject2)))) {
                        if (z) {
                            if (hh2.V(nkaVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749138;
                            }
                            arrayList.add(htc.s(xo6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(km3.d(tLObject2)));
                        htc x3 = htc.x(tLObject2);
                        if (km3.d(tLObject2) == km3.d(nkaVar.U1)) {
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
                if (mkaVar3.f) {
                    arrayList.add(htc.p(i10));
                    arrayList.add(htc.p(i10));
                    arrayList.add(htc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(km3.d(user)))) {
                    if (hh2.V(nkaVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749067;
                    }
                    arrayList.add(htc.s(xo6.M0(i2, null)));
                    hashSet.add(Long.valueOf(km3.d(user)));
                    htc x4 = htc.x(user);
                    if (km3.d(user) == km3.d(nkaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(km3.d(tLObject3)))) {
                        if (z2) {
                            if (hh2.V(nkaVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749067;
                            }
                            arrayList.add(htc.s(xo6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(km3.d(tLObject3)));
                        htc x5 = htc.x(tLObject3);
                        if (km3.d(tLObject3) == km3.d(nkaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && mkaVar2.f) {
                    arrayList.add(htc.p(i10));
                    arrayList.add(htc.p(i10));
                    arrayList.add(htc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        mka mkaVar = (mka) this.b;
        ArrayList arrayList = mkaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = mkaVar.a;
        ArrayList arrayList2 = mkaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (mkaVar.r) {
                arrayList2.clear();
                mkaVar.r = false;
            }
            mkaVar.h = true;
            mkaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        pq7.v1(i).o4(channels_channelparticipants.users, false);
        pq7.v1(i).h4(channels_channelparticipants.chats, false);
        if (mkaVar.r) {
            arrayList2.clear();
            mkaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject e2 = pq7.v1(i).e2(km3.n(channelParticipant.peer));
            if (e2 != null) {
                arrayList2.add(e2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            mkaVar.h = true;
        }
        mkaVar.f = false;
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
        tka tkaVar = (tka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        pgb pgbVar = tkaVar.S1;
        if (pgbVar == null) {
            return;
        }
        ArrayList arrayList2 = pgbVar.l;
        arrayList.add(htc.F(cn.M(16.0f)));
        if (pgbVar.i && arrayList2.isEmpty()) {
            htc q = htc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            htc q2 = htc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            htc q3 = htc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            htc q4 = htc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            htc q5 = htc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            htc q6 = htc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            htc q7 = htc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            htc q8 = htc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            htc q9 = htc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(tkaVar.R1))) {
                    htc j2 = v85.j(savedStarGift, true, false);
                    HashSet hashSet = tkaVar.T1;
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
            if (pgbVar.i || !pgbVar.j) {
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
                    htc q10 = htc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(htc.F(cn.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        xka xkaVar = (xka) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        int i2 = xkaVar.V1;
        mpb mpbVar = xkaVar.T1;
        if (mpbVar == null) {
            return;
        }
        arrayList.add(htc.F(cn.M(16.0f)));
        ArrayList arrayList2 = mpbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            fi7 fi7Var = (fi7) obj3;
            int i6 = rrb.c;
            htc M = htc.M(rrb.class);
            M.v = 1;
            M.A = 0;
            M.H = fi7Var;
            if (fi7Var != null && (storyItem = fi7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(xkaVar.U1.containsKey(Integer.valueOf(fi7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (mpbVar.k() || !mpbVar.r) {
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
                htc q = htc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(htc.F(cn.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        suc sucVar = (suc) obj2;
        ((rua) this.b).i0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        bab babVar = (bab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        LinearLayout linearLayout = babVar.S1;
        if (linearLayout != null) {
            arrayList.add(htc.k(linearLayout));
        }
        LinearLayout linearLayout2 = babVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(htc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        pab pabVar = (pab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        ArrayList arrayList2 = pabVar.X1;
        boolean z = pabVar.o2;
        bh0 bh0Var = pabVar.a2;
        ArrayList arrayList3 = pabVar.V1;
        ArrayList arrayList4 = pabVar.U1;
        bh0 bh0Var2 = pabVar.Z1;
        bh0 bh0Var3 = pabVar.Y1;
        ArrayList arrayList5 = pabVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(htc.F(cn.M(315.0f)));
            int i = 0;
            bh0Var3.a = 0;
            bh0Var3.e();
            bh0Var2.a = 0;
            bh0Var2.e();
            bh0Var.a = 0;
            bh0Var.e();
            int i2 = pabVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(htc.g(cn.W2(xo6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(htc.g(cn.W2(xo6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(htc.g(cn.W2(xo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) bh0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(htc.g(cn.W2(xo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(mab.i(i2, new lab((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) bh0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((djb) this.b).N0((ArrayList) obj, (suc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        nib nibVar = (nib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        arrayList.add(htc.k(nibVar.R1));
        arrayList.add(htc.v(xo6.M0(2131743660, null)));
        ArrayList r = ygb.v(nibVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!nibVar.W1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = oib.b;
                    htc M = htc.M(oib.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = xo6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = yk0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    M.n = e;
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i3 = i5;
                }
            }
            boolean z = nibVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747407;
                } else {
                    i = 2131747398;
                }
                String M0 = xo6.M0(i, null);
                int i7 = kib.b;
                htc M2 = htc.M(kib.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !nibVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(htc.p(31));
            arrayList.add(htc.p(31));
            arrayList.add(htc.p(31));
        }
        arrayList.add(htc.k(nibVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        sib sibVar = (sib) this.b;
        ArrayList arrayList = (ArrayList) obj;
        suc sucVar = (suc) obj2;
        long j = sibVar.R1;
        au0 au0Var = sibVar.S1;
        arrayList.add(htc.m(au0Var));
        boolean z = sibVar.X1;
        if (z) {
            arrayList.add(htc.v(xo6.M0(2131743660, null)));
        }
        ArrayList w = ygb.v(sibVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !sibVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(oib.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747398;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(htc.k(au0Var));
                    arrayList.add(htc.v(xo6.M0(2131743660, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(oib.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(oib.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = sibVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747407;
                            }
                            String M0 = xo6.M0(i5, null);
                            int i9 = kib.b;
                            htc M = htc.M(kib.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !sibVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        sibVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = sibVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747407;
                        }
                        String M02 = xo6.M0(i5, null);
                        int i10 = kib.b;
                        htc M2 = htc.M(kib.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !sibVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(oib.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(htc.p(31));
                arrayList.add(htc.p(31));
                arrayList.add(htc.p(31));
            }
        }
        arrayList.add(htc.k(sibVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz8.a(java.lang.Object, java.lang.Object):void");
    }
}
