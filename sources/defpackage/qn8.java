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
import java.util.HashMap;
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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class qn8 implements iic {
    public final byte a;
    public final Object b;

    public qn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn8.b(java.lang.Object, java.lang.Object):void");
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
        m7a m7aVar = (m7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        l7a l7aVar = m7aVar.X1;
        l7a l7aVar2 = m7aVar.W1;
        TLRPC.User user = m7aVar.P1;
        l7a l7aVar3 = m7aVar.V1;
        if (l7aVar3 != null) {
            ArrayList arrayList2 = l7aVar3.d;
            if (l7aVar2 != null) {
                ArrayList arrayList3 = l7aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(xgc.h(m7aVar.a).e()));
                arrayList.add(bec.F(3, ol.M(64.0f)));
                int i5 = 29;
                if (l7aVar != null && !TextUtils.isEmpty(l7aVar.c.q)) {
                    ArrayList arrayList4 = l7aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(uh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(uh3.d(tLObject)));
                            bec x = bec.x(tLObject);
                            if (uh3.d(tLObject) == uh3.d(m7aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (l7aVar.f) {
                        arrayList.add(bec.p(29));
                        arrayList.add(bec.p(29));
                        arrayList.add(bec.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(bec.k(m7aVar.U1));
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
                        if (uh3.d((TLObject) obj4) == uh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(uh3.d(user)))) {
                                if (ne2.V(m7aVar.O1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(bec.s(of6.M0(i4, null)));
                                hashSet.add(Long.valueOf(uh3.d(user)));
                                bec x2 = bec.x(user);
                                if (uh3.d(user) == uh3.d(m7aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject2)))) {
                        if (z) {
                            if (ne2.V(m7aVar.O1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(bec.s(of6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject2)));
                        bec x3 = bec.x(tLObject2);
                        if (uh3.d(tLObject2) == uh3.d(m7aVar.R1)) {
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
                if (l7aVar3.f) {
                    arrayList.add(bec.p(i10));
                    arrayList.add(bec.p(i10));
                    arrayList.add(bec.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(uh3.d(user)))) {
                    if (ne2.V(m7aVar.O1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(bec.s(of6.M0(i2, null)));
                    hashSet.add(Long.valueOf(uh3.d(user)));
                    bec x4 = bec.x(user);
                    if (uh3.d(user) == uh3.d(m7aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject3)))) {
                        if (z2) {
                            if (ne2.V(m7aVar.O1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(bec.s(of6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject3)));
                        bec x5 = bec.x(tLObject3);
                        if (uh3.d(tLObject3) == uh3.d(m7aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && l7aVar2.f) {
                    arrayList.add(bec.p(i10));
                    arrayList.add(bec.p(i10));
                    arrayList.add(bec.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        l7a l7aVar = (l7a) this.b;
        ArrayList arrayList = l7aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = l7aVar.a;
        ArrayList arrayList2 = l7aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (l7aVar.r) {
                arrayList2.clear();
                l7aVar.r = false;
            }
            l7aVar.h = true;
            l7aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        yg7.s1(i).i4(channels_channelparticipants.users, false);
        yg7.s1(i).b4(channels_channelparticipants.chats, false);
        if (l7aVar.r) {
            arrayList2.clear();
            l7aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = yg7.s1(i).b2(uh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            l7aVar.h = true;
        }
        l7aVar.f = false;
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
        r7a r7aVar = (r7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        s2b s2bVar = r7aVar.P1;
        if (s2bVar == null) {
            return;
        }
        ArrayList arrayList2 = s2bVar.l;
        arrayList.add(bec.E(ol.M(16.0f)));
        if (s2bVar.i && arrayList2.isEmpty()) {
            bec q = bec.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            bec q2 = bec.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            bec q3 = bec.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            bec q4 = bec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            bec q5 = bec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            bec q6 = bec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            bec q7 = bec.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            bec q8 = bec.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            bec q9 = bec.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(r7aVar.O1))) {
                    int i5 = z05.b;
                    bec L = bec.L(z05.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = r7aVar.Q1;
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
            if (s2bVar.i || !s2bVar.j) {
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
                    bec q10 = bec.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(bec.E(ol.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        u7a u7aVar = (u7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        int i2 = u7aVar.S1;
        pbb pbbVar = u7aVar.Q1;
        if (pbbVar == null) {
            return;
        }
        arrayList.add(bec.E(ol.M(16.0f)));
        ArrayList arrayList2 = pbbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            s87 s87Var = (s87) obj3;
            int i6 = ldb.c;
            bec L = bec.L(ldb.class);
            L.v = 1;
            L.A = 0;
            L.H = s87Var;
            if (s87Var != null && (storyItem = s87Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            L.C = j;
            L.f = true;
            L.w = i2;
            L.M(u7aVar.R1.containsKey(Integer.valueOf(s87Var.e1())));
            L.v = 1;
            arrayList.add(L);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (pbbVar.k() || !pbbVar.r) {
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
                bec q = bec.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(bec.E(ol.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        String str;
        xwa xwaVar = (xwa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        ArrayList arrayList2 = xwaVar.U1;
        boolean z = xwaVar.l2;
        df0 df0Var = xwaVar.X1;
        ArrayList arrayList3 = xwaVar.S1;
        ArrayList arrayList4 = xwaVar.R1;
        df0 df0Var2 = xwaVar.W1;
        df0 df0Var3 = xwaVar.V1;
        ArrayList arrayList5 = xwaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(bec.E(ol.M(315.0f)));
            int i = 0;
            df0Var3.a = 0;
            df0Var3.b();
            df0Var2.a = 0;
            df0Var2.b();
            df0Var.a = 0;
            df0Var.b();
            int i2 = xwaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(bec.g(ol.T2(of6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(bec.g(ol.T2(of6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(bec.g(ol.T2(of6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) df0Var2.b(), (TL_stars.starGiftAttributeModel) df0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(bec.g(ol.T2(of6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(uwa.i(i2, new twa((TL_stars.starGiftAttributeBackdrop) df0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) df0Var.b())));
                }
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        int i;
        String e;
        q4b q4bVar = (q4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        arrayList.add(bec.k(q4bVar.O1));
        arrayList.add(bec.v(of6.M0(2131743853, null)));
        ArrayList r = b3b.v(q4bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!q4bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = r4b.b;
                    bec L = bec.L(r4b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = of6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = aj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = q4bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747559;
                } else {
                    i = 2131747550;
                }
                String M0 = of6.M0(i, null);
                int i7 = n4b.b;
                bec L2 = bec.L(n4b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !q4bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
        }
        arrayList.add(bec.k(q4bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        u4b u4bVar = (u4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        long j = u4bVar.O1;
        as0 as0Var = u4bVar.P1;
        arrayList.add(bec.m(as0Var));
        boolean z = u4bVar.U1;
        if (z) {
            cq1.o(2131743853, null, arrayList);
        }
        ArrayList w = b3b.v(u4bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !u4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(r4b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747550;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(bec.k(as0Var));
                    arrayList.add(bec.v(of6.M0(2131743853, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(r4b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(r4b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = u4bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747559;
                            }
                            String M0 = of6.M0(i5, null);
                            int i9 = n4b.b;
                            bec L = bec.L(n4b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !u4bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        u4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = u4bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747559;
                        }
                        String M02 = of6.M0(i5, null);
                        int i10 = n4b.b;
                        bec L2 = bec.L(n4b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !u4bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(r4b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(bec.p(31));
                arrayList.add(bec.p(31));
                arrayList.add(bec.p(31));
            }
        }
        arrayList.add(bec.k(u4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        v4b v4bVar = (v4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        cq1.o(2131743853, null, arrayList);
        ArrayList w = b3b.v(v4bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !v4bVar.Q1) {
                    i2++;
                } else {
                    arrayList.add(r4b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = v4bVar.Q1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747559;
                } else {
                    i = 2131747550;
                }
                String M0 = of6.M0(i, null);
                int i5 = n4b.b;
                bec L = bec.L(n4b.class);
                L.d = -1;
                L.m = M0;
                L.f = !v4bVar.Q1;
                L.r = true;
                arrayList.add(L);
            }
        } else {
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
            arrayList.add(bec.p(31));
        }
        arrayList.add(bec.k(v4bVar.O1));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        int i;
        float f;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        ArrayList arrayList;
        h55 h55Var;
        String str2;
        String str3;
        boolean z6;
        byte b = this.a;
        char c = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                return;
            case 1:
                no8 no8Var = (no8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                String M0 = of6.M0(2131754261, null);
                bec becVar = new bec(2);
                becVar.m = M0;
                becVar.k = 2131623947;
                arrayList2.add(becVar);
                bec i6 = bec.i(1, of6.M0(2131754262, null));
                i6.M(no8Var.n);
                arrayList2.add(i6);
                arrayList2.add(bec.C(2, null));
                if (no8Var.n) {
                    cq1.o(2131746591, null, arrayList2);
                    int[] a = tsa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) no8Var.getMessagesController().l4.R1.f());
                    yf8 yf8Var = new yf8((byte) 3);
                    ssa ssaVar = new ssa();
                    ssaVar.c = a;
                    ssaVar.d = (byte) 20;
                    ssaVar.e = yf8Var;
                    no8Var.b.d((int) Utilities.k(no8Var.r, 10000L, 0L), ssaVar, new km7(no8Var, (byte) 17));
                    arrayList2.add(bec.j(3, no8Var.b));
                    if (no8Var.r > 0) {
                        str = no8Var.a0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(bec.C(4, str));
                    TLRPC.Chat M02 = no8Var.getMessagesController().M0(Long.valueOf(no8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ne2.K(M02, false))) {
                        no8Var.c.setLink(no8Var.getMessagesController().N2 + "/" + ne2.K(M02, false) + "?direct");
                        arrayList2.add(bec.v(of6.M0(2131752351, null)));
                        arrayList2.add(bec.j(5, no8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ro8 ro8Var = (ro8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                kfc kfcVar2 = (kfc) obj2;
                ArrayList arrayList4 = ro8Var.e;
                ArrayList arrayList5 = ro8Var.n;
                if (ro8Var.d == null) {
                    arrayList3.add(bec.q(-1, 7));
                    arrayList3.add(bec.q(-2, 7));
                    arrayList3.add(bec.q(-3, 7));
                    ro8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(ro8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(bec.s(of6.M0(2131745437, null)));
                    }
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj4 = arrayList4.get(i7);
                        i7++;
                        bec becVar2 = new bec(33);
                        becVar2.H = (s87) obj4;
                        arrayList3.add(becVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(bec.s(of6.M0(2131745438, null)));
                    }
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList5.get(i8);
                        i8++;
                        bec becVar3 = new bec(33);
                        becVar3.H = (s87) obj5;
                        arrayList3.add(becVar3);
                    }
                }
                if (ro8Var.w || ((ro8Var.N && !ro8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !ro8Var.s))) {
                    arrayList3.add(bec.q(ro8Var.M * 3, 7));
                    arrayList3.add(bec.q((ro8Var.M * 3) + 1, 7));
                    arrayList3.add(bec.q((ro8Var.M * 3) + 2, 7));
                }
                ro8Var.R = arrayList3.isEmpty();
                return;
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    return;
                }
                return;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                Bitmap bitmap = (Bitmap) obj;
                RectF rectF = ProfileActivity.Z6;
                w25 w25Var = profileActivity.Q6;
                w25Var.a((Bitmap) obj2);
                rl0.d(w25Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                return;
            case 5:
                jz8 jz8Var = (jz8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                kfc kfcVar3 = (kfc) obj2;
                rtb rtbVar = jz8Var.c;
                qla qlaVar = jz8Var.a;
                s2b s2bVar = jz8Var.e;
                if (s2bVar != null) {
                    if ((!s2bVar.e || s2bVar.g != 783) && s2bVar.l.size() <= 0) {
                        s2b s2bVar2 = jz8Var.e;
                        if (s2bVar2.j && !s2bVar2.i) {
                            return;
                        }
                    }
                    s2b s2bVar3 = jz8Var.e;
                    if (s2bVar3 != null && (i3 = s2bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    s2b s2bVar4 = jz8Var.e;
                    if (s2bVar4 != null) {
                        ArrayList arrayList7 = s2bVar4.l;
                        int size3 = arrayList7.size();
                        int i9 = 0;
                        while (true) {
                            int i10 = 3;
                            while (i9 < size3) {
                                Object obj6 = arrayList7.get(i9);
                                i9++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z7 = jz8Var.d;
                                int i11 = z05.b;
                                bec L = bec.L(z05.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z7;
                                if (jz8Var.h && (jz8Var.e != qlaVar.d || savedStarGift.pinned_to_top)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                L.h = z;
                                arrayList6.add(L);
                                i10--;
                                if (i10 == 0) {
                                    break;
                                }
                            }
                            s2b s2bVar5 = jz8Var.e;
                            if (s2bVar5.i || !s2bVar5.j) {
                                int i12 = 0;
                                while (true) {
                                    if (i10 <= 0) {
                                        i2 = 3;
                                    } else {
                                        i2 = i10;
                                    }
                                    if (i12 < i2) {
                                        i12++;
                                        bec q = bec.q(i12, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (qlaVar.d == jz8Var.e) {
                        arrayList6.add(bec.E(ol.M(20.0f)));
                        if (qlaVar.c == xgc.h(jz8Var.b).e()) {
                            int i13 = wtb.z6;
                            int v0 = wtb.v0(i13, rtbVar);
                            String M03 = of6.M0(2131746385, null);
                            int M = ol.M(24.0f);
                            int i14 = kz8.b;
                            bec L2 = bec.L(kz8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = rtbVar;
                            L2.I = Integer.valueOf(i13);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(bec.E(ol.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(bec.E(ol.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (jz8Var.I) {
                            f = 42.0f;
                        } else {
                            f = 12.0f;
                        }
                        arrayList6.add(0, bec.E(ol.M(f)));
                    }
                    if (jz8Var.f.getSpanCount() != max) {
                        ol.d3(new uy8(jz8Var, max, (byte) 1));
                    }
                    qlaVar.p();
                    qlaVar.post(new oy8(qlaVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                b19 b19Var = (b19) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!b19Var.T && !b19Var.S) {
                    b19Var.H = bitmap2;
                    b19Var.n.invalidate();
                    b19Var.d();
                    b19Var.F.a(bitmap3);
                    b19Var.h.post(new x09(b19Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 7:
                y39 y39Var = (y39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = y39Var.e;
                y39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    y39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        y39Var.b.serializeToStream(serializedData);
                        yg7.s1(y39Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                if (shareThemeBackdrops != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y39Var.d = z2;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i15 = 0;
                while (i15 < size4) {
                    Object obj7 = arrayList9.get(i15);
                    i15++;
                    ((Runnable) obj7).run();
                }
                return;
            case 8:
                wg9 wg9Var = (wg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                kfc kfcVar4 = (kfc) obj2;
                pfc pfcVar = wg9Var.f;
                xg9 xg9Var = wg9Var.w;
                ArrayList arrayList11 = xg9Var.n1;
                gp0 gp0Var = wg9Var.h;
                if (gp0Var.getMeasuredHeight() <= 0) {
                    gp0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(120.0f), Integer.MIN_VALUE));
                }
                bec E = bec.E(gp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((gp0Var.getMeasuredHeight() / ol.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = wg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || wg9Var.c != null || wg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || wg9Var.c != null) {
                        Context context = wg9Var.getContext();
                        int i16 = wtb.L6;
                        int i17 = xg9.r1;
                        fj5 fj5Var = new fj5(context, i16, 21, 0, 0, false, false, xg9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = wg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            fj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = wg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                fj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        uub.h(wtb.h5, xg9Var.H0, fj5Var);
                        bec k = bec.k(fj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (wg9Var.b != null) {
                        for (int i18 = 0; i18 < wg9Var.b.options.size(); i18++) {
                            bec becVar4 = new bec(30);
                            becVar4.m = wg9Var.b.options.get(i18).text;
                            becVar4.k = 2131232067;
                            becVar4.d = i18;
                            arrayList10.add(becVar4);
                            measuredHeight += 50;
                        }
                    } else if (wg9Var.c != null) {
                        for (int i19 = 0; i19 < wg9Var.c.options.size(); i19++) {
                            bec becVar5 = new bec(30);
                            becVar5.m = wg9Var.c.options.get(i19).text;
                            becVar5.k = 2131232067;
                            becVar5.d = i19;
                            arrayList10.add(becVar5);
                            measuredHeight += 50;
                        }
                    } else if (wg9Var.d != null) {
                        if (wg9Var.n == null) {
                            Context context2 = wg9Var.getContext();
                            int i20 = xg9.r1;
                            vg9 vg9Var = new vg9(wg9Var, context2, xg9Var.H0);
                            wg9Var.n = vg9Var;
                            vg9Var.setShowLimitWhenNear(100);
                        }
                        aw3 aw3Var = wg9Var.n.d;
                        if (wg9Var.d.optional) {
                            i4 = 2131745950;
                        } else {
                            i4 = 2131745956;
                        }
                        aw3Var.setHint(of6.M0(i4, null));
                        bec k2 = bec.k(wg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = xg9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745952;
                            } else {
                                i5 = 2131745955;
                            }
                            arrayList10.add(bec.D(of6.M0(i5, null)));
                        } else if (uh3.D(j)) {
                            arrayList10.add(bec.D(of6.M0(2131745951, null)));
                        } else if (ne2.V(yg7.s1(xg9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(bec.D(of6.M0(2131745954, null)));
                        } else {
                            arrayList10.add(bec.D(of6.M0(2131745953, null)));
                        }
                        if (wg9Var.r == null) {
                            a61 a61Var = new a61(xg9Var.H0, wg9Var.getContext(), true);
                            wg9Var.s = a61Var;
                            a61Var.i(of6.M0(2131745949, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(wg9Var.getContext());
                            wg9Var.r = frameLayout;
                            uub.h(wtb.h5, xg9Var.H0, frameLayout);
                            wg9Var.r.addView(wg9Var.s, sye.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(wg9Var.getContext());
                            uub.h(wtb.d7, xg9Var.H0, view);
                            wg9Var.r.addView(view, sye.a(-1.0f, 1.0f / ol.p, 48));
                        }
                        a61 a61Var2 = wg9Var.s;
                        if (!wg9Var.d.optional && TextUtils.isEmpty(wg9Var.n.getText())) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        a61Var2.setEnabled(z3);
                        wg9Var.s.setOnClickListener(new ws8(wg9Var, (byte) 6));
                        bec k3 = bec.k(wg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((bec) z00.g(1, arrayList10)).j = true;
                    if (xg9Var.k1 && wg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(wg9Var.getContext());
                        Drawable mutate = wg9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        uub.x(frameLayout2, mutate, wtb.b7, xg9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        uub.x(frameLayout2, colorDrawable, wtb.a7, xg9Var.H0, PorterDuff.Mode.SRC_IN);
                        po2 po2Var = new po2(colorDrawable, mutate, 0, 0);
                        po2Var.x = true;
                        frameLayout2.setBackground(po2Var);
                        ma6 ma6Var = new ma6(wg9Var.getContext(), null);
                        ma6Var.setTextSize(1, 14.0f);
                        ma6Var.setText(ol.I2(of6.M0(2131745947, null), xg9Var.H0, null));
                        uub.X(ma6Var, wtb.A6, xg9Var.H0);
                        ma6Var.setGravity(17);
                        frameLayout2.addView(ma6Var, sye.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        bec k4 = bec.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pfcVar != null) {
                    int i21 = xg9.r1;
                    if (xg9Var.b.getMeasuredHeight() - ol.m < ol.M(measuredHeight)) {
                        pfcVar.f3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    pfcVar.f3.j1(true);
                    return;
                }
                return;
            case 9:
                xi9 xi9Var = (xi9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                kfc kfcVar5 = (kfc) obj2;
                oi9 oi9Var = xi9Var.e;
                ArrayList arrayList13 = oi9Var.e;
                int size5 = arrayList13.size();
                int i22 = 0;
                while (i22 < size5) {
                    Object obj8 = arrayList13.get(i22);
                    i22++;
                    arrayList12.add(z05.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (oi9Var.z || !oi9Var.A) {
                    bec q2 = bec.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    bec q3 = bec.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    bec q4 = bec.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (oi9Var.e.isEmpty()) {
                        bec q5 = bec.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        bec q6 = bec.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        bec q7 = bec.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        bec q8 = bec.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        bec q9 = bec.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        bec q10 = bec.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        bec q11 = bec.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        bec q12 = bec.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        bec q13 = bec.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        bec q14 = bec.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        bec q15 = bec.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        bec q16 = bec.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !oi9Var.z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                xi9Var.t0(z4);
                return;
            case 10:
                wi9 wi9Var = (wi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                kfc kfcVar6 = (kfc) obj2;
                vi9 vi9Var = wi9Var.P1;
                if (vi9Var != null) {
                    s2b s2bVar6 = vi9Var.b;
                    oi9 oi9Var2 = vi9Var.c;
                    if (s2bVar6 != null && oi9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(wi9Var.a).getCurrentTime();
                        arrayList14.add(bec.u(-1, of6.M0(2131749708, null)));
                        ArrayList arrayList15 = s2bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z8 = true;
                        int i23 = 0;
                        int i24 = 0;
                        while (i24 < size6) {
                            Object obj9 = arrayList15.get(i24);
                            i24++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (wi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || fy7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                bec i25 = z05.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i25.g = z5;
                                arrayList14.add(i25);
                                i23++;
                                c = c2;
                                z8 = false;
                            }
                        }
                        if (!s2bVar6.i && s2bVar6.j) {
                            if (z8) {
                                arrayList14.add(bec.g(of6.M0(2131749707, null)));
                            }
                        } else {
                            int i26 = i23 % 3;
                            int i27 = 6 - i26;
                            for (int i28 = 0; i28 < i27; i28++) {
                                bec q17 = bec.q((i28 - i26) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (oi9Var2.f > 0 || wi9Var.a2) {
                            wi9Var.a2 = true;
                            String M04 = of6.M0(2131749710, null);
                            bec becVar6 = new bec(42);
                            becVar6.d = -2;
                            becVar6.p = M04;
                            arrayList14.add(becVar6);
                            HorizontalScrollView horizontalScrollView = wi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(bec.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = oi9Var2.e;
                            int size7 = arrayList16.size();
                            int i29 = 0;
                            while (i29 < size7) {
                                Object obj10 = arrayList16.get(i29);
                                i29++;
                                arrayList14.add(z05.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (oi9Var2.z || !oi9Var2.A) {
                                bec q18 = bec.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                bec q19 = bec.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                bec q20 = bec.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                bec q21 = bec.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                bec q22 = bec.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                bec q23 = bec.q(15, 35);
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
            case 11:
                kfc kfcVar7 = (kfc) obj2;
                ((ArrayList) obj).add(bec.k(((qh5) obj3).P1));
                return;
            case 12:
                fk9 fk9Var = (fk9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                kfc kfcVar8 = (kfc) obj2;
                arrayList17.add(bec.j(1, fk9Var.R1));
                arrayList17.add(bec.j(3, fk9Var.U1));
                if (fk9Var.Z1 != null) {
                    arrayList17.add(bec.j(2, fk9Var.S1));
                    return;
                }
                return;
            case 13:
                xn9.R3((xn9[]) obj3, (ArrayList) obj, (kfc) obj2);
                return;
            case 14:
                b(obj, obj2);
                return;
            case 15:
                vz9 vz9Var = (vz9) obj3;
                vz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                vz9Var.e = paint;
                Bitmap bitmap4 = vz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                vz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                vz9Var.f = new Matrix();
                w25 w25Var2 = vz9Var.h;
                w25Var2.a((Bitmap) obj2);
                rl0.d(w25Var2, vz9Var.s);
                ViewGroup viewGroup = vz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 16:
                kfc kfcVar9 = (kfc) obj2;
                ((ArrayList) obj).add(bec.k(((qh5) obj3).P1));
                return;
            case 17:
                c(obj, obj2);
                return;
            case 18:
                d(obj, obj2);
                return;
            case 19:
                e(obj, obj2);
                return;
            case 20:
                f(obj, obj2);
                return;
            case 21:
                cda cdaVar = (cda) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    cdaVar.getMessagesController().X3(updates, false);
                    return;
                }
                return;
            case 22:
                kfc kfcVar10 = (kfc) obj2;
                ((fha) obj3).b0((ArrayList) obj);
                return;
            case 23:
                jwa jwaVar = (jwa) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                kfc kfcVar11 = (kfc) obj2;
                LinearLayout linearLayout = jwaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(bec.k(linearLayout));
                }
                LinearLayout linearLayout2 = jwaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(bec.k(linearLayout2));
                    return;
                }
                return;
            case 24:
                g(obj, obj2);
                return;
            case 25:
                ((e5b) obj3).F0((ArrayList) obj, (kfc) obj2);
                return;
            case 26:
                h(obj, obj2);
                return;
            case 27:
                i(obj, obj2);
                return;
            case 28:
                j(obj, obj2);
                return;
            default:
                b5b b5bVar = (b5b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                kfc kfcVar12 = (kfc) obj2;
                boolean z9 = b5bVar.e;
                int i30 = b5bVar.d;
                long j2 = b5bVar.f;
                int i31 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                int i32 = b5bVar.c;
                if (i31 != 0) {
                    iu0 g = iu0.g(i32);
                    ArrayList arrayList20 = g.k(j2).a[i30];
                    int size8 = arrayList20.size();
                    int i33 = 0;
                    while (i33 < size8) {
                        Object obj11 = arrayList20.get(i33);
                        i33++;
                        int i34 = y4b.b;
                        bec L3 = bec.L(y4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i30]) {
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        arrayList19.add(bec.q(arrayList19.size(), 7));
                        return;
                    }
                    return;
                }
                b3b v = b3b.v(i32, z9);
                ArrayList[] arrayListArr = v.q;
                if (z9 && i55.c(i32)) {
                    if (b5bVar.n == null) {
                        b5bVar.n = new h8c();
                    }
                    b5bVar.r = c.D(i32).y();
                    ArrayList arrayList21 = arrayListArr[i30];
                    h8c h8cVar = b5bVar.n;
                    h55 h55Var2 = i55.b[i32];
                    String y = c.D(i32).y();
                    HashSet hashSet = h8cVar.a;
                    HashSet hashSet2 = h8cVar.a;
                    HashMap hashMap = h8cVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    h8cVar.b(4, new ArrayList(hashSet2));
                    String str4 = "earnings:";
                    if (h55Var2 != null && h55Var2.g == null && System.currentTimeMillis() - h55Var2.e <= 600000 && i30 != 1) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.id = "earnings:" + h55Var2.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = h55Var2.c;
                        wallettransaction.date = h55Var2.d;
                        wallettransaction.peer = new e8c(y);
                        arrayList19.add(g8c.i(wallettransaction, h8cVar));
                    }
                    HashSet e2 = i55.e(i32);
                    int size9 = arrayList21.size();
                    int i35 = 0;
                    while (i35 < size9) {
                        Object obj12 = arrayList21.get(i35);
                        i35++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                        String str5 = starsTransaction.id;
                        if (str5 != null && ((e2.contains(str5) || (h55Var2 != null && starsTransaction.id.equals(h55Var2.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str4);
                            if (h55Var2 != null) {
                                arrayList = arrayList21;
                                if (starsTransaction.id.equals(h55Var2.g)) {
                                    str3 = h55Var2.b;
                                    sb.append(str3);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    wallettransaction2.pending = z6;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    h55Var = h55Var2;
                                    str2 = str4;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new e8c(y);
                                    arrayList19.add(g8c.i(wallettransaction2, h8cVar));
                                }
                            } else {
                                arrayList = arrayList21;
                            }
                            str3 = starsTransaction.id;
                            sb.append(str3);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending) {
                            }
                            z6 = false;
                            wallettransaction2.pending = z6;
                            wallettransaction2.failed = starsTransaction.failed;
                            h55Var = h55Var2;
                            str2 = str4;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new e8c(y);
                            arrayList19.add(g8c.i(wallettransaction2, h8cVar));
                        } else {
                            arrayList = arrayList21;
                            h55Var = h55Var2;
                            str2 = str4;
                            int i36 = y4b.b;
                            bec L4 = bec.L(y4b.class);
                            L4.H = starsTransaction;
                            L4.r = false;
                            arrayList19.add(L4);
                        }
                        arrayList21 = arrayList;
                        h55Var2 = h55Var;
                        str4 = str2;
                    }
                } else {
                    ArrayList arrayList22 = arrayListArr[i30];
                    int size10 = arrayList22.size();
                    int i37 = 0;
                    while (i37 < size10) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        int i38 = y4b.b;
                        bec L5 = bec.L(y4b.class);
                        L5.H = (TL_stars.StarsTransaction) obj13;
                        L5.r = false;
                        arrayList19.add(L5);
                    }
                }
                if (!v.u[i30]) {
                    arrayList19.add(bec.q(arrayList19.size(), 7));
                    arrayList19.add(bec.q(arrayList19.size(), 7));
                    arrayList19.add(bec.q(arrayList19.size(), 7));
                    return;
                }
                return;
        }
    }
}
