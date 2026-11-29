package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class tl8 implements kfc {
    public final byte a;
    public final Object b;

    public tl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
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
        u4a u4aVar = (u4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        t4a t4aVar = u4aVar.b2;
        t4a t4aVar2 = u4aVar.a2;
        TLRPC.User user = u4aVar.T1;
        t4a t4aVar3 = u4aVar.Z1;
        if (t4aVar3 != null) {
            ArrayList arrayList2 = t4aVar3.d;
            if (t4aVar2 != null) {
                ArrayList arrayList3 = t4aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(aec.h(u4aVar.a).e()));
                arrayList.add(ebc.E(3, hm.L(64.0f)));
                int i5 = 29;
                if (t4aVar != null && !TextUtils.isEmpty(t4aVar.c.q)) {
                    ArrayList arrayList4 = t4aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fh3.d(tLObject)));
                            ebc w = ebc.w(tLObject);
                            if (fh3.d(tLObject) == fh3.d(u4aVar.V1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            w.L(z7);
                            arrayList.add(w);
                        }
                    }
                    if (t4aVar.f) {
                        arrayList.add(ebc.p(29));
                        arrayList.add(ebc.p(29));
                        arrayList.add(ebc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ebc.k(u4aVar.Y1));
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
                        if (fh3.d((TLObject) obj4) == fh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fh3.d(user)))) {
                                if (de2.V(u4aVar.S1)) {
                                    i4 = 2131752459;
                                } else {
                                    i4 = 2131749221;
                                }
                                arrayList.add(ebc.r(nd6.M0(i4, null)));
                                hashSet.add(Long.valueOf(fh3.d(user)));
                                ebc w2 = ebc.w(user);
                                if (fh3.d(user) == fh3.d(u4aVar.V1)) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                w2.L(z6);
                                arrayList.add(w2);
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
                    if (!hashSet.contains(Long.valueOf(fh3.d(tLObject2)))) {
                        if (z) {
                            if (de2.V(u4aVar.S1)) {
                                i3 = 2131752459;
                            } else {
                                i3 = 2131749221;
                            }
                            arrayList.add(ebc.r(nd6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fh3.d(tLObject2)));
                        ebc w3 = ebc.w(tLObject2);
                        if (fh3.d(tLObject2) == fh3.d(u4aVar.V1)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        w3.L(z5);
                        arrayList.add(w3);
                    }
                    i5 = i9;
                }
                int i10 = i5;
                if (t4aVar3.f) {
                    arrayList.add(ebc.p(i10));
                    arrayList.add(ebc.p(i10));
                    arrayList.add(ebc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(fh3.d(user)))) {
                    if (de2.V(u4aVar.S1)) {
                        i2 = 2131752222;
                    } else {
                        i2 = 2131749150;
                    }
                    arrayList.add(ebc.r(nd6.M0(i2, null)));
                    hashSet.add(Long.valueOf(fh3.d(user)));
                    ebc w4 = ebc.w(user);
                    if (fh3.d(user) == fh3.d(u4aVar.V1)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    w4.L(z4);
                    arrayList.add(w4);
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
                    if (!hashSet.contains(Long.valueOf(fh3.d(tLObject3)))) {
                        if (z2) {
                            if (de2.V(u4aVar.S1)) {
                                i = 2131752222;
                            } else {
                                i = 2131749150;
                            }
                            arrayList.add(ebc.r(nd6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fh3.d(tLObject3)));
                        ebc w5 = ebc.w(tLObject3);
                        if (fh3.d(tLObject3) == fh3.d(u4aVar.V1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w5.L(z3);
                        arrayList.add(w5);
                    }
                }
                if (!arrayList3.isEmpty() && t4aVar2.f) {
                    arrayList.add(ebc.p(i10));
                    arrayList.add(ebc.p(i10));
                    arrayList.add(ebc.p(i10));
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        t4a t4aVar = (t4a) this.b;
        ArrayList arrayList = t4aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t4aVar.a;
        ArrayList arrayList2 = t4aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t4aVar.r) {
                arrayList2.clear();
                t4aVar.r = false;
            }
            t4aVar.h = true;
            t4aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ye7.t1(i).k4(channels_channelparticipants.users, false);
        ye7.t1(i).d4(channels_channelparticipants.chats, false);
        if (t4aVar.r) {
            arrayList2.clear();
            t4aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject c2 = ye7.t1(i).c2(fh3.n(channelParticipant.peer));
            if (c2 != null) {
                arrayList2.add(c2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t4aVar.h = true;
        }
        t4aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void d(Object obj, Object obj2) {
        int i;
        long j;
        z4a z4aVar = (z4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        vza vzaVar = z4aVar.T1;
        if (vzaVar == null) {
            return;
        }
        ArrayList arrayList2 = vzaVar.l;
        arrayList.add(ebc.D(hm.L(16.0f)));
        if (vzaVar.i && arrayList2.isEmpty()) {
            ebc q = ebc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ebc q2 = ebc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ebc q3 = ebc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ebc q4 = ebc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ebc q5 = ebc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ebc q6 = ebc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ebc q7 = ebc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ebc q8 = ebc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ebc q9 = ebc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z4aVar.S1))) {
                    int i5 = kz4.b;
                    ebc K = ebc.K(kz4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = z4aVar.U1;
                    int i6 = savedStarGift.msg_id;
                    if (i6 == 0) {
                        j = savedStarGift.saved_id;
                    } else {
                        j = i6;
                    }
                    K.L(hashSet.contains(Long.valueOf(j)));
                    K.v = 1;
                    arrayList.add(K);
                    i3--;
                    if (i3 == 0) {
                        i3 = 3;
                    }
                }
            }
            if (vzaVar.i || !vzaVar.j) {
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
                    ebc q10 = ebc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        c5a c5aVar = (c5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        int i2 = c5aVar.W1;
        s8b s8bVar = c5aVar.U1;
        if (s8bVar == null) {
            return;
        }
        arrayList.add(ebc.D(hm.L(16.0f)));
        ArrayList arrayList2 = s8bVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            s67 s67Var = (s67) obj3;
            int i6 = pab.c;
            ebc K = ebc.K(pab.class);
            K.v = 1;
            K.A = 0;
            K.H = s67Var;
            if (s67Var != null && (storyItem = s67Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            K.C = j;
            K.f = true;
            K.w = i2;
            K.L(c5aVar.V1.containsKey(Integer.valueOf(s67Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (s8bVar.k() || !s8bVar.r) {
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
                ebc q = ebc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        String str;
        bua buaVar = (bua) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        ArrayList arrayList2 = buaVar.Y1;
        boolean z = buaVar.p2;
        gf0 gf0Var = buaVar.b2;
        ArrayList arrayList3 = buaVar.W1;
        ArrayList arrayList4 = buaVar.V1;
        gf0 gf0Var2 = buaVar.a2;
        gf0 gf0Var3 = buaVar.Z1;
        ArrayList arrayList5 = buaVar.X1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(ebc.D(hm.L(315.0f)));
            int i = 0;
            gf0Var3.a = 0;
            gf0Var3.b();
            gf0Var2.a = 0;
            gf0Var2.b();
            gf0Var.a = 0;
            gf0Var.b();
            int i2 = buaVar.e2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(ebc.g(hm.S2(nd6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(ebc.g(hm.S2(nd6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(ebc.g(hm.S2(nd6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) gf0Var2.b(), (TL_stars.starGiftAttributeModel) gf0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(ebc.g(hm.S2(nd6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(yta.i(i2, new xta((TL_stars.starGiftAttributeBackdrop) gf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) gf0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        t1b t1bVar = (t1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        arrayList.add(ebc.k(t1bVar.S1));
        arrayList.add(ebc.u(nd6.M0(2131743835, null)));
        ArrayList r = e0b.v(t1bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!t1bVar.X1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = u1b.b;
                    ebc K = ebc.K(u1b.class);
                    K.d = i4;
                    K.A = i3;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = nd6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = dj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    K.n = e;
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i3 = i5;
                }
            }
            boolean z = t1bVar.X1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747540;
                } else {
                    i = 2131747531;
                }
                String M0 = nd6.M0(i, null);
                int i7 = q1b.b;
                ebc K2 = ebc.K(q1b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = !t1bVar.X1;
                K2.r = true;
                arrayList.add(K2);
            }
        } else {
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
        }
        arrayList.add(ebc.k(t1bVar.T1));
    }

    private final void h(Object obj, Object obj2) {
        x1b x1bVar = (x1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        long j = x1bVar.S1;
        ds0 ds0Var = x1bVar.T1;
        arrayList.add(ebc.m(ds0Var));
        boolean z = x1bVar.Y1;
        if (z) {
            bq1.o(2131743835, null, arrayList);
        }
        ArrayList w = e0b.v(x1bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !x1bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(u1b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747531;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ebc.k(ds0Var));
                    arrayList.add(ebc.u(nd6.M0(2131743835, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(u1b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(u1b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = x1bVar.a2;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747540;
                            }
                            String M0 = nd6.M0(i5, null);
                            int i9 = q1b.b;
                            ebc K = ebc.K(q1b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = !x1bVar.a2;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        x1bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = x1bVar.a2;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747540;
                        }
                        String M02 = nd6.M0(i5, null);
                        int i10 = q1b.b;
                        ebc K2 = ebc.K(q1b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = !x1bVar.a2;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(u1b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(ebc.p(31));
                arrayList.add(ebc.p(31));
                arrayList.add(ebc.p(31));
            }
        }
        arrayList.add(ebc.k(x1bVar.U1));
    }

    private final void i(Object obj, Object obj2) {
        int i;
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        bq1.o(2131743835, null, arrayList);
        ArrayList w = e0b.v(y1bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !y1bVar.U1) {
                    i2++;
                } else {
                    arrayList.add(u1b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = y1bVar.U1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747540;
                } else {
                    i = 2131747531;
                }
                String M0 = nd6.M0(i, null);
                int i5 = q1b.b;
                ebc K = ebc.K(q1b.class);
                K.d = -1;
                K.m = M0;
                K.f = !y1bVar.U1;
                K.r = true;
                arrayList.add(K);
            }
        } else {
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
            arrayList.add(ebc.p(31));
        }
        arrayList.add(ebc.k(y1bVar.S1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        int i2;
        String str;
        boolean z;
        e2b e2bVar = (e2b) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        boolean z2 = e2bVar.e;
        int i3 = e2bVar.d;
        long j = e2bVar.f;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i5 = e2bVar.c;
        if (i4 != 0) {
            ku0 g = ku0.g(i5);
            ArrayList arrayList3 = g.k(j).a[i3];
            int size = arrayList3.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                int i7 = b2b.b;
                ebc K = ebc.K(b2b.class);
                K.H = (TL_stars.StarsTransaction) obj3;
                K.r = true;
                arrayList2.add(K);
            }
            if (!g.k(j).e[i3]) {
                arrayList2.add(ebc.q(arrayList2.size(), 7));
                arrayList2.add(ebc.q(arrayList2.size(), 7));
                arrayList2.add(ebc.q(arrayList2.size(), 7));
                return;
            }
            return;
        }
        e0b v = e0b.v(i5, z2);
        ArrayList[] arrayListArr = v.q;
        if (z2 && r35.c(i5)) {
            if (e2bVar.n == null) {
                e2bVar.n = new l5c();
            }
            e2bVar.r = c.C(i5).x();
            ArrayList arrayList4 = arrayListArr[i3];
            l5c l5cVar = e2bVar.n;
            q35 q35Var = r35.b[i5];
            String x = c.C(i5).x();
            HashSet hashSet = l5cVar.a;
            HashSet hashSet2 = l5cVar.a;
            HashMap hashMap = l5cVar.b;
            hashSet.clear();
            hashMap.clear();
            if (x != null && !x.isEmpty()) {
                hashSet2.add(x);
            }
            hashMap.clear();
            l5cVar.b(4, new ArrayList(hashSet2));
            if (q35Var != null && q35Var.g == null && System.currentTimeMillis() - q35Var.e <= 600000 && i3 != 1) {
                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                wallettransaction.id = "earnings:" + q35Var.b;
                wallettransaction.pending = true;
                wallettransaction.amount = q35Var.c;
                wallettransaction.date = q35Var.d;
                wallettransaction.peer = new i5c(x);
                arrayList2.add(k5c.i(wallettransaction, l5cVar));
            }
            HashSet e = r35.e(i5);
            int size2 = arrayList4.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj4 = arrayList4.get(i8);
                i8++;
                TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                String str2 = starsTransaction.id;
                if (str2 != null && ((e.contains(str2) || (q35Var != null && starsTransaction.id.equals(q35Var.g))) && starsTransaction.amount != null)) {
                    TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                    StringBuilder sb = new StringBuilder("earnings:");
                    if (q35Var != null) {
                        arrayList = arrayList4;
                        if (starsTransaction.id.equals(q35Var.g)) {
                            str = q35Var.b;
                            sb.append(str);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending && !starsTransaction.failed) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wallettransaction2.pending = z;
                            wallettransaction2.failed = starsTransaction.failed;
                            i2 = i3;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new i5c(x);
                            arrayList2.add(k5c.i(wallettransaction2, l5cVar));
                        }
                    } else {
                        arrayList = arrayList4;
                    }
                    str = starsTransaction.id;
                    sb.append(str);
                    wallettransaction2.id = sb.toString();
                    if (!starsTransaction.pending) {
                    }
                    z = false;
                    wallettransaction2.pending = z;
                    wallettransaction2.failed = starsTransaction.failed;
                    i2 = i3;
                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                    wallettransaction2.date = starsTransaction.date;
                    wallettransaction2.peer = new i5c(x);
                    arrayList2.add(k5c.i(wallettransaction2, l5cVar));
                } else {
                    arrayList = arrayList4;
                    i2 = i3;
                    int i9 = b2b.b;
                    ebc K2 = ebc.K(b2b.class);
                    K2.H = starsTransaction;
                    K2.r = false;
                    arrayList2.add(K2);
                }
                i3 = i2;
                arrayList4 = arrayList;
            }
            i = i3;
        } else {
            i = i3;
            ArrayList arrayList5 = arrayListArr[i];
            int size3 = arrayList5.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj5 = arrayList5.get(i10);
                i10++;
                int i11 = b2b.b;
                ebc K3 = ebc.K(b2b.class);
                K3.H = (TL_stars.StarsTransaction) obj5;
                K3.r = false;
                arrayList2.add(K3);
            }
        }
        if (!v.u[i]) {
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
            arrayList2.add(ebc.q(arrayList2.size(), 7));
        }
    }

    @Override
    public final void a(java.lang.Object r29, java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl8.a(java.lang.Object, java.lang.Object):void");
    }
}
