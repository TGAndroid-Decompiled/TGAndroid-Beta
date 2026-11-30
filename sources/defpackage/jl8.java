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
public final class jl8 implements zec {
    public final byte a;
    public final Object b;

    public jl8(Object obj, byte b) {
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
        m4a m4aVar = (m4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        l4a l4aVar = m4aVar.b2;
        l4a l4aVar2 = m4aVar.a2;
        TLRPC.User user = m4aVar.T1;
        l4a l4aVar3 = m4aVar.Z1;
        if (l4aVar3 != null) {
            ArrayList arrayList2 = l4aVar3.d;
            if (l4aVar2 != null) {
                ArrayList arrayList3 = l4aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(pdc.h(m4aVar.a).e()));
                arrayList.add(tac.E(3, gl.M(64.0f)));
                int i5 = 29;
                if (l4aVar != null && !TextUtils.isEmpty(l4aVar.c.q)) {
                    ArrayList arrayList4 = l4aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fg3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fg3.d(tLObject)));
                            tac w = tac.w(tLObject);
                            if (fg3.d(tLObject) == fg3.d(m4aVar.V1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            w.L(z7);
                            arrayList.add(w);
                        }
                    }
                    if (l4aVar.f) {
                        arrayList.add(tac.p(29));
                        arrayList.add(tac.p(29));
                        arrayList.add(tac.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(tac.k(m4aVar.Y1));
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
                        if (fg3.d((TLObject) obj4) == fg3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(fg3.d(user)))) {
                                if (fd2.V(m4aVar.S1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(tac.r(sc6.M0(i4, null)));
                                hashSet.add(Long.valueOf(fg3.d(user)));
                                tac w2 = tac.w(user);
                                if (fg3.d(user) == fg3.d(m4aVar.V1)) {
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
                    if (!hashSet.contains(Long.valueOf(fg3.d(tLObject2)))) {
                        if (z) {
                            if (fd2.V(m4aVar.S1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(tac.r(sc6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fg3.d(tLObject2)));
                        tac w3 = tac.w(tLObject2);
                        if (fg3.d(tLObject2) == fg3.d(m4aVar.V1)) {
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
                if (l4aVar3.f) {
                    arrayList.add(tac.p(i10));
                    arrayList.add(tac.p(i10));
                    arrayList.add(tac.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(fg3.d(user)))) {
                    if (fd2.V(m4aVar.S1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(tac.r(sc6.M0(i2, null)));
                    hashSet.add(Long.valueOf(fg3.d(user)));
                    tac w4 = tac.w(user);
                    if (fg3.d(user) == fg3.d(m4aVar.V1)) {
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
                    if (!hashSet.contains(Long.valueOf(fg3.d(tLObject3)))) {
                        if (z2) {
                            if (fd2.V(m4aVar.S1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(tac.r(sc6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fg3.d(tLObject3)));
                        tac w5 = tac.w(tLObject3);
                        if (fg3.d(tLObject3) == fg3.d(m4aVar.V1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        w5.L(z3);
                        arrayList.add(w5);
                    }
                }
                if (!arrayList3.isEmpty() && l4aVar2.f) {
                    arrayList.add(tac.p(i10));
                    arrayList.add(tac.p(i10));
                    arrayList.add(tac.p(i10));
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        l4a l4aVar = (l4a) this.b;
        ArrayList arrayList = l4aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = l4aVar.a;
        ArrayList arrayList2 = l4aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (l4aVar.r) {
                arrayList2.clear();
                l4aVar.r = false;
            }
            l4aVar.h = true;
            l4aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ce7.s1(i).j4(channels_channelparticipants.users, false);
        ce7.s1(i).c4(channels_channelparticipants.chats, false);
        if (l4aVar.r) {
            arrayList2.clear();
            l4aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ce7.s1(i).b2(fg3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            l4aVar.h = true;
        }
        l4aVar.f = false;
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
        s4a s4aVar = (s4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        nza nzaVar = s4aVar.T1;
        if (nzaVar == null) {
            return;
        }
        ArrayList arrayList2 = nzaVar.l;
        arrayList.add(tac.D(gl.M(16.0f)));
        if (nzaVar.i && arrayList2.isEmpty()) {
            tac q = tac.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            tac q2 = tac.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            tac q3 = tac.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            tac q4 = tac.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            tac q5 = tac.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            tac q6 = tac.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            tac q7 = tac.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            tac q8 = tac.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            tac q9 = tac.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(s4aVar.S1))) {
                    int i5 = oy4.b;
                    tac K = tac.K(oy4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = s4aVar.U1;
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
            if (nzaVar.i || !nzaVar.j) {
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
                    tac q10 = tac.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        v4a v4aVar = (v4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        int i2 = v4aVar.W1;
        l8b l8bVar = v4aVar.U1;
        if (l8bVar == null) {
            return;
        }
        arrayList.add(tac.D(gl.M(16.0f)));
        ArrayList arrayList2 = l8bVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            y57 y57Var = (y57) obj3;
            int i6 = hab.c;
            tac K = tac.K(hab.class);
            K.v = 1;
            K.A = 0;
            K.H = y57Var;
            if (y57Var != null && (storyItem = y57Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            K.C = j;
            K.f = true;
            K.w = i2;
            K.L(v4aVar.V1.containsKey(Integer.valueOf(y57Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (l8bVar.k() || !l8bVar.r) {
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
                tac q = tac.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        String str;
        sta staVar = (sta) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        ArrayList arrayList2 = staVar.Y1;
        boolean z = staVar.p2;
        ge0 ge0Var = staVar.b2;
        ArrayList arrayList3 = staVar.W1;
        ArrayList arrayList4 = staVar.V1;
        ge0 ge0Var2 = staVar.a2;
        ge0 ge0Var3 = staVar.Z1;
        ArrayList arrayList5 = staVar.X1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(tac.D(gl.M(315.0f)));
            int i = 0;
            ge0Var3.a = 0;
            ge0Var3.b();
            ge0Var2.a = 0;
            ge0Var2.b();
            ge0Var.a = 0;
            ge0Var.b();
            int i2 = staVar.e2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(tac.g(gl.T2(sc6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(tac.g(gl.T2(sc6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(tac.g(gl.T2(sc6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) ge0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(tac.g(gl.T2(sc6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(pta.i(i2, new ota((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ge0Var.b())));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        int i;
        String e;
        n1b n1bVar = (n1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        arrayList.add(tac.k(n1bVar.S1));
        arrayList.add(tac.u(sc6.M0(2131743859, null)));
        ArrayList r = wza.v(n1bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!n1bVar.X1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = o1b.b;
                    tac K = tac.K(o1b.class);
                    K.d = i4;
                    K.A = i3;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = sc6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = di0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    K.n = e;
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i3 = i5;
                }
            }
            boolean z = n1bVar.X1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = sc6.M0(i, null);
                int i7 = k1b.b;
                tac K2 = tac.K(k1b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = !n1bVar.X1;
                K2.r = true;
                arrayList.add(K2);
            }
        } else {
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
        }
        arrayList.add(tac.k(n1bVar.T1));
    }

    private final void h(Object obj, Object obj2) {
        r1b r1bVar = (r1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        long j = r1bVar.S1;
        dr0 dr0Var = r1bVar.T1;
        arrayList.add(tac.m(dr0Var));
        boolean z = r1bVar.Y1;
        if (z) {
            dp1.o(2131743859, null, arrayList);
        }
        ArrayList w = wza.v(r1bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !r1bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(o1b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747555;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(tac.k(dr0Var));
                    arrayList.add(tac.u(sc6.M0(2131743859, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(o1b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(o1b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = r1bVar.a2;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747564;
                            }
                            String M0 = sc6.M0(i5, null);
                            int i9 = k1b.b;
                            tac K = tac.K(k1b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = !r1bVar.a2;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        r1bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = r1bVar.a2;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747564;
                        }
                        String M02 = sc6.M0(i5, null);
                        int i10 = k1b.b;
                        tac K2 = tac.K(k1b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = !r1bVar.a2;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(o1b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(tac.p(31));
                arrayList.add(tac.p(31));
                arrayList.add(tac.p(31));
            }
        }
        arrayList.add(tac.k(r1bVar.U1));
    }

    private final void i(Object obj, Object obj2) {
        int i;
        s1b s1bVar = (s1b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        dp1.o(2131743859, null, arrayList);
        ArrayList w = wza.v(s1bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !s1bVar.U1) {
                    i2++;
                } else {
                    arrayList.add(o1b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = s1bVar.U1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747564;
                } else {
                    i = 2131747555;
                }
                String M0 = sc6.M0(i, null);
                int i5 = k1b.b;
                tac K = tac.K(k1b.class);
                K.d = -1;
                K.m = M0;
                K.f = !s1bVar.U1;
                K.r = true;
                arrayList.add(K);
            }
        } else {
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
            arrayList.add(tac.p(31));
        }
        arrayList.add(tac.k(s1bVar.S1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        int i2;
        String str;
        boolean z;
        y1b y1bVar = (y1b) this.b;
        ArrayList arrayList2 = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        boolean z2 = y1bVar.e;
        int i3 = y1bVar.d;
        long j = y1bVar.f;
        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i5 = y1bVar.c;
        if (i4 != 0) {
            kt0 g = kt0.g(i5);
            ArrayList arrayList3 = g.k(j).a[i3];
            int size = arrayList3.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj3 = arrayList3.get(i6);
                i6++;
                int i7 = v1b.b;
                tac K = tac.K(v1b.class);
                K.H = (TL_stars.StarsTransaction) obj3;
                K.r = true;
                arrayList2.add(K);
            }
            if (!g.k(j).e[i3]) {
                arrayList2.add(tac.q(arrayList2.size(), 7));
                arrayList2.add(tac.q(arrayList2.size(), 7));
                arrayList2.add(tac.q(arrayList2.size(), 7));
                return;
            }
            return;
        }
        wza v = wza.v(i5, z2);
        ArrayList[] arrayListArr = v.q;
        if (z2 && w25.c(i5)) {
            if (y1bVar.n == null) {
                y1bVar.n = new b5c();
            }
            y1bVar.r = c.C(i5).x();
            ArrayList arrayList4 = arrayListArr[i3];
            b5c b5cVar = y1bVar.n;
            v25 v25Var = w25.b[i5];
            String x = c.C(i5).x();
            HashSet hashSet = b5cVar.a;
            HashSet hashSet2 = b5cVar.a;
            HashMap hashMap = b5cVar.b;
            hashSet.clear();
            hashMap.clear();
            if (x != null && !x.isEmpty()) {
                hashSet2.add(x);
            }
            hashMap.clear();
            b5cVar.b(4, new ArrayList(hashSet2));
            if (v25Var != null && v25Var.g == null && System.currentTimeMillis() - v25Var.e <= 600000 && i3 != 1) {
                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                wallettransaction.id = "earnings:" + v25Var.b;
                wallettransaction.pending = true;
                wallettransaction.amount = v25Var.c;
                wallettransaction.date = v25Var.d;
                wallettransaction.peer = new y4c(x);
                arrayList2.add(a5c.i(wallettransaction, b5cVar));
            }
            HashSet e = w25.e(i5);
            int size2 = arrayList4.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj4 = arrayList4.get(i8);
                i8++;
                TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj4;
                String str2 = starsTransaction.id;
                if (str2 != null && ((e.contains(str2) || (v25Var != null && starsTransaction.id.equals(v25Var.g))) && starsTransaction.amount != null)) {
                    TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                    StringBuilder sb = new StringBuilder("earnings:");
                    if (v25Var != null) {
                        arrayList = arrayList4;
                        if (starsTransaction.id.equals(v25Var.g)) {
                            str = v25Var.b;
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
                            wallettransaction2.peer = new y4c(x);
                            arrayList2.add(a5c.i(wallettransaction2, b5cVar));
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
                    wallettransaction2.peer = new y4c(x);
                    arrayList2.add(a5c.i(wallettransaction2, b5cVar));
                } else {
                    arrayList = arrayList4;
                    i2 = i3;
                    int i9 = v1b.b;
                    tac K2 = tac.K(v1b.class);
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
                int i11 = v1b.b;
                tac K3 = tac.K(v1b.class);
                K3.H = (TL_stars.StarsTransaction) obj5;
                K3.r = false;
                arrayList2.add(K3);
            }
        }
        if (!v.u[i]) {
            arrayList2.add(tac.q(arrayList2.size(), 7));
            arrayList2.add(tac.q(arrayList2.size(), 7));
            arrayList2.add(tac.q(arrayList2.size(), 7));
        }
    }

    @Override
    public final void a(java.lang.Object r29, java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl8.a(java.lang.Object, java.lang.Object):void");
    }
}
