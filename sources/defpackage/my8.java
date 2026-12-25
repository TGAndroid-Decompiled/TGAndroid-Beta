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
public final class my8 implements vwc {
    public final byte a;
    public final Object b;

    public my8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        qba qbaVar = (qba) this.b;
        qbaVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        qbaVar.e = paint;
        Bitmap bitmap = qbaVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        qbaVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        qbaVar.f = new Matrix();
        eb5 eb5Var = qbaVar.h;
        eb5Var.b((Bitmap) obj2);
        un0.d(eb5Var, qbaVar.s);
        ViewGroup viewGroup = qbaVar.H;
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
        mja mjaVar = (mja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        lja ljaVar = mjaVar.a2;
        lja ljaVar2 = mjaVar.Z1;
        TLRPC.User user = mjaVar.S1;
        lja ljaVar3 = mjaVar.Y1;
        if (ljaVar3 != null) {
            ArrayList arrayList2 = ljaVar3.d;
            if (ljaVar2 != null) {
                ArrayList arrayList3 = ljaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(yuc.h(mjaVar.a).e()));
                arrayList.add(yrc.G(3, cn.M(64.0f)));
                int i5 = 29;
                if (ljaVar != null && !TextUtils.isEmpty(ljaVar.c.q)) {
                    ArrayList arrayList4 = ljaVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(im3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(im3.d(tLObject)));
                            yrc x = yrc.x(tLObject);
                            if (im3.d(tLObject) == im3.d(mjaVar.U1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.N(z7);
                            arrayList.add(x);
                        }
                    }
                    if (ljaVar.f) {
                        arrayList.add(yrc.p(29));
                        arrayList.add(yrc.p(29));
                        arrayList.add(yrc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(yrc.k(mjaVar.X1));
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
                        if (im3.d((TLObject) obj4) == im3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(im3.d(user)))) {
                                if (fh2.V(mjaVar.R1)) {
                                    i4 = 2131752453;
                                } else {
                                    i4 = 2131749141;
                                }
                                arrayList.add(yrc.s(uo6.M0(i4, null)));
                                hashSet.add(Long.valueOf(im3.d(user)));
                                yrc x2 = yrc.x(user);
                                if (im3.d(user) == im3.d(mjaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(im3.d(tLObject2)))) {
                        if (z) {
                            if (fh2.V(mjaVar.R1)) {
                                i3 = 2131752453;
                            } else {
                                i3 = 2131749141;
                            }
                            arrayList.add(yrc.s(uo6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(im3.d(tLObject2)));
                        yrc x3 = yrc.x(tLObject2);
                        if (im3.d(tLObject2) == im3.d(mjaVar.U1)) {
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
                if (ljaVar3.f) {
                    arrayList.add(yrc.p(i10));
                    arrayList.add(yrc.p(i10));
                    arrayList.add(yrc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(im3.d(user)))) {
                    if (fh2.V(mjaVar.R1)) {
                        i2 = 2131752213;
                    } else {
                        i2 = 2131749070;
                    }
                    arrayList.add(yrc.s(uo6.M0(i2, null)));
                    hashSet.add(Long.valueOf(im3.d(user)));
                    yrc x4 = yrc.x(user);
                    if (im3.d(user) == im3.d(mjaVar.U1)) {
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
                    if (!hashSet.contains(Long.valueOf(im3.d(tLObject3)))) {
                        if (z2) {
                            if (fh2.V(mjaVar.R1)) {
                                i = 2131752213;
                            } else {
                                i = 2131749070;
                            }
                            arrayList.add(yrc.s(uo6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(im3.d(tLObject3)));
                        yrc x5 = yrc.x(tLObject3);
                        if (im3.d(tLObject3) == im3.d(mjaVar.U1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.N(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && ljaVar2.f) {
                    arrayList.add(yrc.p(i10));
                    arrayList.add(yrc.p(i10));
                    arrayList.add(yrc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        lja ljaVar = (lja) this.b;
        ArrayList arrayList = ljaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = ljaVar.a;
        ArrayList arrayList2 = ljaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (ljaVar.r) {
                arrayList2.clear();
                ljaVar.r = false;
            }
            ljaVar.h = true;
            ljaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        cq7.w1(i).p4(channels_channelparticipants.users, false);
        cq7.w1(i).i4(channels_channelparticipants.chats, false);
        if (ljaVar.r) {
            arrayList2.clear();
            ljaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = cq7.w1(i).f2(im3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            ljaVar.h = true;
        }
        ljaVar.f = false;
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
        sja sjaVar = (sja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        qfb qfbVar = sjaVar.S1;
        if (qfbVar == null) {
            return;
        }
        ArrayList arrayList2 = qfbVar.l;
        arrayList.add(yrc.F(cn.M(16.0f)));
        if (qfbVar.i && arrayList2.isEmpty()) {
            yrc q = yrc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            yrc q2 = yrc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            yrc q3 = yrc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            yrc q4 = yrc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            yrc q5 = yrc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            yrc q6 = yrc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            yrc q7 = yrc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            yrc q8 = yrc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            yrc q9 = yrc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(sjaVar.R1))) {
                    yrc j2 = t85.j(savedStarGift, true, false);
                    HashSet hashSet = sjaVar.T1;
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
            if (qfbVar.i || !qfbVar.j) {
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
                    yrc q10 = yrc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(yrc.F(cn.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        vja vjaVar = (vja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        int i2 = vjaVar.V1;
        nob nobVar = vjaVar.T1;
        if (nobVar == null) {
            return;
        }
        arrayList.add(yrc.F(cn.M(16.0f)));
        ArrayList arrayList2 = nobVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            qh7 qh7Var = (qh7) obj3;
            int i6 = sqb.c;
            yrc M = yrc.M(sqb.class);
            M.v = 1;
            M.A = 0;
            M.H = qh7Var;
            if (qh7Var != null && (storyItem = qh7Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            M.C = j;
            M.f = true;
            M.w = i2;
            M.N(vjaVar.U1.containsKey(Integer.valueOf(qh7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (nobVar.k() || !nobVar.r) {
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
                yrc q = yrc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(yrc.F(cn.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        jtc jtcVar = (jtc) obj2;
        ((rta) this.b).i0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        c9b c9bVar = (c9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        LinearLayout linearLayout = c9bVar.S1;
        if (linearLayout != null) {
            arrayList.add(yrc.k(linearLayout));
        }
        LinearLayout linearLayout2 = c9bVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(yrc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        String str;
        q9b q9bVar = (q9b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        ArrayList arrayList2 = q9bVar.X1;
        boolean z = q9bVar.o2;
        bh0 bh0Var = q9bVar.a2;
        ArrayList arrayList3 = q9bVar.V1;
        ArrayList arrayList4 = q9bVar.U1;
        bh0 bh0Var2 = q9bVar.Z1;
        bh0 bh0Var3 = q9bVar.Y1;
        ArrayList arrayList5 = q9bVar.W1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(yrc.F(cn.M(315.0f)));
            int i = 0;
            bh0Var3.a = 0;
            bh0Var3.e();
            bh0Var2.a = 0;
            bh0Var2.e();
            bh0Var.a = 0;
            bh0Var.e();
            int i2 = q9bVar.d2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(yrc.g(cn.W2(uo6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(yrc.g(cn.W2(uo6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(yrc.g(cn.W2(uo6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) bh0Var2.e(), (TL_stars.starGiftAttributeModel) bh0Var.e())));
                }
            } else if (i2 == 2) {
                arrayList.add(yrc.g(cn.W2(uo6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(n9b.i(i2, new m9b((TL_stars.starGiftAttributeBackdrop) bh0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) bh0Var.e())));
                }
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((eib) this.b).N0((ArrayList) obj, (jtc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        int i;
        String e;
        ohb ohbVar = (ohb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        arrayList.add(yrc.k(ohbVar.R1));
        arrayList.add(yrc.v(uo6.M0(2131743663, null)));
        ArrayList r = zfb.v(ohbVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!ohbVar.W1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = phb.b;
                    yrc M = yrc.M(phb.class);
                    M.d = i4;
                    M.A = i3;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = uo6.H(' ', "StarsCount", (int) j);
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
            boolean z = ohbVar.W1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747410;
                } else {
                    i = 2131747401;
                }
                String M0 = uo6.M0(i, null);
                int i7 = lhb.b;
                yrc M2 = yrc.M(lhb.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = !ohbVar.W1;
                M2.r = true;
                arrayList.add(M2);
            }
        } else {
            arrayList.add(yrc.p(31));
            arrayList.add(yrc.p(31));
            arrayList.add(yrc.p(31));
        }
        arrayList.add(yrc.k(ohbVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        thb thbVar = (thb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jtc jtcVar = (jtc) obj2;
        long j = thbVar.R1;
        zt0 zt0Var = thbVar.S1;
        arrayList.add(yrc.m(zt0Var));
        boolean z = thbVar.X1;
        if (z) {
            arrayList.add(yrc.v(uo6.M0(2131743663, null)));
        }
        ArrayList w = zfb.v(thbVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !thbVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(phb.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747401;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(yrc.k(zt0Var));
                    arrayList.add(yrc.v(uo6.M0(2131743663, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(phb.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(phb.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = thbVar.Z1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747410;
                            }
                            String M0 = uo6.M0(i5, null);
                            int i9 = lhb.b;
                            yrc M = yrc.M(lhb.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = !thbVar.Z1;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        thbVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = thbVar.Z1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747410;
                        }
                        String M02 = uo6.M0(i5, null);
                        int i10 = lhb.b;
                        yrc M2 = yrc.M(lhb.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = !thbVar.Z1;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(phb.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(yrc.p(31));
                arrayList.add(yrc.p(31));
                arrayList.add(yrc.p(31));
            }
        }
        arrayList.add(yrc.k(thbVar.T1));
    }

    @Override
    public final void a(java.lang.Object r30, java.lang.Object r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my8.a(java.lang.Object, java.lang.Object):void");
    }
}
