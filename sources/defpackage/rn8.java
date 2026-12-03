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
public final class rn8 implements jic {
    public final byte a;
    public final Object b;

    public rn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn8.b(java.lang.Object, java.lang.Object):void");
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
        n7a n7aVar = (n7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        m7a m7aVar = n7aVar.X1;
        m7a m7aVar2 = n7aVar.W1;
        TLRPC.User user = n7aVar.P1;
        m7a m7aVar3 = n7aVar.V1;
        if (m7aVar3 != null) {
            ArrayList arrayList2 = m7aVar3.d;
            if (m7aVar2 != null) {
                ArrayList arrayList3 = m7aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ygc.h(n7aVar.a).e()));
                arrayList.add(cec.F(3, pl.M(64.0f)));
                int i5 = 29;
                if (m7aVar != null && !TextUtils.isEmpty(m7aVar.c.q)) {
                    ArrayList arrayList4 = m7aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(vh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(vh3.d(tLObject)));
                            cec x = cec.x(tLObject);
                            if (vh3.d(tLObject) == vh3.d(n7aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (m7aVar.f) {
                        arrayList.add(cec.p(29));
                        arrayList.add(cec.p(29));
                        arrayList.add(cec.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(cec.k(n7aVar.U1));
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
                        if (vh3.d((TLObject) obj4) == vh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(vh3.d(user)))) {
                                if (oe2.V(n7aVar.O1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(cec.s(qf6.M0(i4, null)));
                                hashSet.add(Long.valueOf(vh3.d(user)));
                                cec x2 = cec.x(user);
                                if (vh3.d(user) == vh3.d(n7aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(vh3.d(tLObject2)))) {
                        if (z) {
                            if (oe2.V(n7aVar.O1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(cec.s(qf6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(vh3.d(tLObject2)));
                        cec x3 = cec.x(tLObject2);
                        if (vh3.d(tLObject2) == vh3.d(n7aVar.R1)) {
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
                if (m7aVar3.f) {
                    arrayList.add(cec.p(i10));
                    arrayList.add(cec.p(i10));
                    arrayList.add(cec.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(vh3.d(user)))) {
                    if (oe2.V(n7aVar.O1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(cec.s(qf6.M0(i2, null)));
                    hashSet.add(Long.valueOf(vh3.d(user)));
                    cec x4 = cec.x(user);
                    if (vh3.d(user) == vh3.d(n7aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(vh3.d(tLObject3)))) {
                        if (z2) {
                            if (oe2.V(n7aVar.O1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(cec.s(qf6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(vh3.d(tLObject3)));
                        cec x5 = cec.x(tLObject3);
                        if (vh3.d(tLObject3) == vh3.d(n7aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && m7aVar2.f) {
                    arrayList.add(cec.p(i10));
                    arrayList.add(cec.p(i10));
                    arrayList.add(cec.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        m7a m7aVar = (m7a) this.b;
        ArrayList arrayList = m7aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = m7aVar.a;
        ArrayList arrayList2 = m7aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (m7aVar.r) {
                arrayList2.clear();
                m7aVar.r = false;
            }
            m7aVar.h = true;
            m7aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ah7.s1(i).k4(channels_channelparticipants.users, false);
        ah7.s1(i).d4(channels_channelparticipants.chats, false);
        if (m7aVar.r) {
            arrayList2.clear();
            m7aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ah7.s1(i).b2(vh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            m7aVar.h = true;
        }
        m7aVar.f = false;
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
        s7a s7aVar = (s7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        t2b t2bVar = s7aVar.P1;
        if (t2bVar == null) {
            return;
        }
        ArrayList arrayList2 = t2bVar.l;
        arrayList.add(cec.E(pl.M(16.0f)));
        if (t2bVar.i && arrayList2.isEmpty()) {
            cec q = cec.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            cec q2 = cec.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            cec q3 = cec.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            cec q4 = cec.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            cec q5 = cec.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            cec q6 = cec.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            cec q7 = cec.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            cec q8 = cec.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            cec q9 = cec.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(s7aVar.O1))) {
                    int i5 = b15.b;
                    cec L = cec.L(b15.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = s7aVar.Q1;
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
            if (t2bVar.i || !t2bVar.j) {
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
                    cec q10 = cec.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(cec.E(pl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        v7a v7aVar = (v7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        int i2 = v7aVar.S1;
        qbb qbbVar = v7aVar.Q1;
        if (qbbVar == null) {
            return;
        }
        arrayList.add(cec.E(pl.M(16.0f)));
        ArrayList arrayList2 = qbbVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            u87 u87Var = (u87) obj3;
            int i6 = mdb.c;
            cec L = cec.L(mdb.class);
            L.v = 1;
            L.A = 0;
            L.H = u87Var;
            if (u87Var != null && (storyItem = u87Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            L.C = j;
            L.f = true;
            L.w = i2;
            L.M(v7aVar.R1.containsKey(Integer.valueOf(u87Var.f1())));
            L.v = 1;
            arrayList.add(L);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (qbbVar.k() || !qbbVar.r) {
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
                cec q = cec.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(cec.E(pl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        String str;
        ywa ywaVar = (ywa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        ArrayList arrayList2 = ywaVar.U1;
        boolean z = ywaVar.l2;
        ef0 ef0Var = ywaVar.X1;
        ArrayList arrayList3 = ywaVar.S1;
        ArrayList arrayList4 = ywaVar.R1;
        ef0 ef0Var2 = ywaVar.W1;
        ef0 ef0Var3 = ywaVar.V1;
        ArrayList arrayList5 = ywaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(cec.E(pl.M(315.0f)));
            int i = 0;
            ef0Var3.a = 0;
            ef0Var3.b();
            ef0Var2.a = 0;
            ef0Var2.b();
            ef0Var.a = 0;
            ef0Var.b();
            int i2 = ywaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(cec.g(pl.U2(qf6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(cec.g(pl.U2(qf6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(cec.g(pl.U2(qf6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) ef0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(cec.g(pl.U2(qf6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(vwa.i(i2, new uwa((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ef0Var.b())));
                }
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        int i;
        String e;
        r4b r4bVar = (r4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        arrayList.add(cec.k(r4bVar.O1));
        arrayList.add(cec.v(qf6.M0(2131743851, null)));
        ArrayList r = c3b.v(r4bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!r4bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = s4b.b;
                    cec L = cec.L(s4b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = qf6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = bj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = r4bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747559;
                } else {
                    i = 2131747550;
                }
                String M0 = qf6.M0(i, null);
                int i7 = o4b.b;
                cec L2 = cec.L(o4b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !r4bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
        }
        arrayList.add(cec.k(r4bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        v4b v4bVar = (v4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        long j = v4bVar.O1;
        bs0 bs0Var = v4bVar.P1;
        arrayList.add(cec.m(bs0Var));
        boolean z = v4bVar.U1;
        if (z) {
            arrayList.add(cec.v(qf6.M0(2131743851, null)));
        }
        ArrayList w = c3b.v(v4bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !v4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(s4b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747550;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(cec.k(bs0Var));
                    arrayList.add(cec.v(qf6.M0(2131743851, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(s4b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(s4b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = v4bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747559;
                            }
                            String M0 = qf6.M0(i5, null);
                            int i9 = o4b.b;
                            cec L = cec.L(o4b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !v4bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        v4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = v4bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747559;
                        }
                        String M02 = qf6.M0(i5, null);
                        int i10 = o4b.b;
                        cec L2 = cec.L(o4b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !v4bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(s4b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(cec.p(31));
                arrayList.add(cec.p(31));
                arrayList.add(cec.p(31));
            }
        }
        arrayList.add(cec.k(v4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        w4b w4bVar = (w4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        lfc lfcVar = (lfc) obj2;
        arrayList.add(cec.v(qf6.M0(2131743851, null)));
        ArrayList w = c3b.v(w4bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !w4bVar.Q1) {
                    i2++;
                } else {
                    arrayList.add(s4b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = w4bVar.Q1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747559;
                } else {
                    i = 2131747550;
                }
                String M0 = qf6.M0(i, null);
                int i5 = o4b.b;
                cec L = cec.L(o4b.class);
                L.d = -1;
                L.m = M0;
                L.f = !w4bVar.Q1;
                L.r = true;
                arrayList.add(L);
            }
        } else {
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
            arrayList.add(cec.p(31));
        }
        arrayList.add(cec.k(w4bVar.O1));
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
        j55 j55Var;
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
                oo8 oo8Var = (oo8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                String M0 = qf6.M0(2131754261, null);
                cec cecVar = new cec(2);
                cecVar.m = M0;
                cecVar.k = 2131623947;
                arrayList2.add(cecVar);
                cec i6 = cec.i(1, qf6.M0(2131754262, null));
                i6.M(oo8Var.n);
                arrayList2.add(i6);
                arrayList2.add(cec.C(2, null));
                if (oo8Var.n) {
                    arrayList2.add(cec.v(qf6.M0(2131746591, null)));
                    int[] a = usa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) oo8Var.getMessagesController().n4.R1.f());
                    zf8 zf8Var = new zf8((byte) 3);
                    tsa tsaVar = new tsa();
                    tsaVar.c = a;
                    tsaVar.d = (byte) 20;
                    tsaVar.e = zf8Var;
                    oo8Var.b.d((int) Utilities.k(oo8Var.r, 10000L, 0L), tsaVar, new lm7(oo8Var, (byte) 17));
                    arrayList2.add(cec.j(3, oo8Var.b));
                    if (oo8Var.r > 0) {
                        str = oo8Var.a0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(cec.C(4, str));
                    TLRPC.Chat M02 = oo8Var.getMessagesController().M0(Long.valueOf(oo8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(oe2.K(M02, false))) {
                        oo8Var.c.setLink(oo8Var.getMessagesController().P2 + "/" + oe2.K(M02, false) + "?direct");
                        arrayList2.add(cec.v(qf6.M0(2131752351, null)));
                        arrayList2.add(cec.j(5, oo8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                so8 so8Var = (so8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                lfc lfcVar2 = (lfc) obj2;
                ArrayList arrayList4 = so8Var.e;
                ArrayList arrayList5 = so8Var.n;
                if (so8Var.d == null) {
                    arrayList3.add(cec.q(-1, 7));
                    arrayList3.add(cec.q(-2, 7));
                    arrayList3.add(cec.q(-3, 7));
                    so8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(so8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(cec.s(qf6.M0(2131745435, null)));
                    }
                    int size = arrayList4.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj4 = arrayList4.get(i7);
                        i7++;
                        cec cecVar2 = new cec(33);
                        cecVar2.H = (u87) obj4;
                        arrayList3.add(cecVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(cec.s(qf6.M0(2131745436, null)));
                    }
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj5 = arrayList5.get(i8);
                        i8++;
                        cec cecVar3 = new cec(33);
                        cecVar3.H = (u87) obj5;
                        arrayList3.add(cecVar3);
                    }
                }
                if (so8Var.w || ((so8Var.N && !so8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !so8Var.s))) {
                    arrayList3.add(cec.q(so8Var.M * 3, 7));
                    arrayList3.add(cec.q((so8Var.M * 3) + 1, 7));
                    arrayList3.add(cec.q((so8Var.M * 3) + 2, 7));
                }
                so8Var.R = arrayList3.isEmpty();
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
                RectF rectF = ProfileActivity.a7;
                y25 y25Var = profileActivity.R6;
                y25Var.a((Bitmap) obj2);
                sl0.d(y25Var, profileActivity.fragmentView);
                profileActivity.S6.d();
                return;
            case 5:
                lz8 lz8Var = (lz8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                lfc lfcVar3 = (lfc) obj2;
                stb stbVar = lz8Var.c;
                sla slaVar = lz8Var.a;
                t2b t2bVar = lz8Var.e;
                if (t2bVar != null) {
                    if ((!t2bVar.e || t2bVar.g != 783) && t2bVar.l.size() <= 0) {
                        t2b t2bVar2 = lz8Var.e;
                        if (t2bVar2.j && !t2bVar2.i) {
                            return;
                        }
                    }
                    t2b t2bVar3 = lz8Var.e;
                    if (t2bVar3 != null && (i3 = t2bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    t2b t2bVar4 = lz8Var.e;
                    if (t2bVar4 != null) {
                        ArrayList arrayList7 = t2bVar4.l;
                        int size3 = arrayList7.size();
                        int i9 = 0;
                        while (true) {
                            int i10 = 3;
                            while (i9 < size3) {
                                Object obj6 = arrayList7.get(i9);
                                i9++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z7 = lz8Var.d;
                                int i11 = b15.b;
                                cec L = cec.L(b15.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z7;
                                if (lz8Var.h && (lz8Var.e != slaVar.d || savedStarGift.pinned_to_top)) {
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
                            t2b t2bVar5 = lz8Var.e;
                            if (t2bVar5.i || !t2bVar5.j) {
                                int i12 = 0;
                                while (true) {
                                    if (i10 <= 0) {
                                        i2 = 3;
                                    } else {
                                        i2 = i10;
                                    }
                                    if (i12 < i2) {
                                        i12++;
                                        cec q = cec.q(i12, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (slaVar.d == lz8Var.e) {
                        arrayList6.add(cec.E(pl.M(20.0f)));
                        if (slaVar.c == ygc.h(lz8Var.b).e()) {
                            int i13 = wtb.z6;
                            int v0 = wtb.v0(i13, stbVar);
                            String M03 = qf6.M0(2131746385, null);
                            int M = pl.M(24.0f);
                            int i14 = mz8.b;
                            cec L2 = cec.L(mz8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = stbVar;
                            L2.I = Integer.valueOf(i13);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(cec.E(pl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(cec.E(pl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (lz8Var.J) {
                            f = 42.0f;
                        } else {
                            f = 12.0f;
                        }
                        arrayList6.add(0, cec.E(pl.M(f)));
                    }
                    if (lz8Var.f.getSpanCount() != max) {
                        pl.e3(new wy8(lz8Var, max, (byte) 1));
                    }
                    slaVar.r();
                    slaVar.post(new qy8(slaVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                c19 c19Var = (c19) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!c19Var.T && !c19Var.S) {
                    c19Var.H = bitmap2;
                    c19Var.n.invalidate();
                    c19Var.d();
                    c19Var.F.a(bitmap3);
                    c19Var.h.post(new y09(c19Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 7:
                z39 z39Var = (z39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = z39Var.e;
                z39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    z39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        z39Var.b.serializeToStream(serializedData);
                        ah7.s1(z39Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                if (shareThemeBackdrops != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z39Var.d = z2;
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
                xg9 xg9Var = (xg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                lfc lfcVar4 = (lfc) obj2;
                qfc qfcVar = xg9Var.f;
                yg9 yg9Var = xg9Var.w;
                ArrayList arrayList11 = yg9Var.n1;
                hp0 hp0Var = xg9Var.h;
                if (hp0Var.getMeasuredHeight() <= 0) {
                    hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), Integer.MIN_VALUE));
                }
                cec E = cec.E(hp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((hp0Var.getMeasuredHeight() / pl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = xg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || xg9Var.c != null || xg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || xg9Var.c != null) {
                        Context context = xg9Var.getContext();
                        int i16 = wtb.L6;
                        int i17 = yg9.r1;
                        hj5 hj5Var = new hj5(context, i16, 21, 0, 0, false, false, yg9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = xg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            hj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = xg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                hj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        uub.h(wtb.h5, yg9Var.H0, hj5Var);
                        cec k = cec.k(hj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (xg9Var.b != null) {
                        for (int i18 = 0; i18 < xg9Var.b.options.size(); i18++) {
                            cec cecVar4 = new cec(30);
                            cecVar4.m = xg9Var.b.options.get(i18).text;
                            cecVar4.k = 2131232067;
                            cecVar4.d = i18;
                            arrayList10.add(cecVar4);
                            measuredHeight += 50;
                        }
                    } else if (xg9Var.c != null) {
                        for (int i19 = 0; i19 < xg9Var.c.options.size(); i19++) {
                            cec cecVar5 = new cec(30);
                            cecVar5.m = xg9Var.c.options.get(i19).text;
                            cecVar5.k = 2131232067;
                            cecVar5.d = i19;
                            arrayList10.add(cecVar5);
                            measuredHeight += 50;
                        }
                    } else if (xg9Var.d != null) {
                        if (xg9Var.n == null) {
                            Context context2 = xg9Var.getContext();
                            int i20 = yg9.r1;
                            wg9 wg9Var = new wg9(xg9Var, context2, yg9Var.H0);
                            xg9Var.n = wg9Var;
                            wg9Var.setShowLimitWhenNear(100);
                        }
                        bw3 bw3Var = xg9Var.n.d;
                        if (xg9Var.d.optional) {
                            i4 = 2131745948;
                        } else {
                            i4 = 2131745954;
                        }
                        bw3Var.setHint(qf6.M0(i4, null));
                        cec k2 = cec.k(xg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = yg9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745950;
                            } else {
                                i5 = 2131745953;
                            }
                            arrayList10.add(cec.D(qf6.M0(i5, null)));
                        } else if (vh3.D(j)) {
                            arrayList10.add(cec.D(qf6.M0(2131745949, null)));
                        } else if (oe2.V(ah7.s1(yg9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(cec.D(qf6.M0(2131745952, null)));
                        } else {
                            arrayList10.add(cec.D(qf6.M0(2131745951, null)));
                        }
                        if (xg9Var.r == null) {
                            b61 b61Var = new b61(yg9Var.H0, xg9Var.getContext(), true);
                            xg9Var.s = b61Var;
                            b61Var.i(qf6.M0(2131745947, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(xg9Var.getContext());
                            xg9Var.r = frameLayout;
                            uub.h(wtb.h5, yg9Var.H0, frameLayout);
                            xg9Var.r.addView(xg9Var.s, sye.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(xg9Var.getContext());
                            uub.h(wtb.d7, yg9Var.H0, view);
                            xg9Var.r.addView(view, sye.a(-1.0f, 1.0f / pl.p, 48));
                        }
                        b61 b61Var2 = xg9Var.s;
                        if (!xg9Var.d.optional && TextUtils.isEmpty(xg9Var.n.getText())) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        b61Var2.setEnabled(z3);
                        xg9Var.s.setOnClickListener(new xs8(xg9Var, (byte) 6));
                        cec k3 = cec.k(xg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((cec) a10.g(1, arrayList10)).j = true;
                    if (yg9Var.k1 && xg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(xg9Var.getContext());
                        Drawable mutate = xg9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        uub.x(frameLayout2, mutate, wtb.b7, yg9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        uub.x(frameLayout2, colorDrawable, wtb.a7, yg9Var.H0, PorterDuff.Mode.SRC_IN);
                        qo2 qo2Var = new qo2(colorDrawable, mutate, 0, 0);
                        qo2Var.x = true;
                        frameLayout2.setBackground(qo2Var);
                        oa6 oa6Var = new oa6(xg9Var.getContext(), null);
                        oa6Var.setTextSize(1, 14.0f);
                        oa6Var.setText(pl.J2(qf6.M0(2131745945, null), yg9Var.H0, null));
                        uub.X(oa6Var, wtb.A6, yg9Var.H0);
                        oa6Var.setGravity(17);
                        frameLayout2.addView(oa6Var, sye.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        cec k4 = cec.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (qfcVar != null) {
                    int i21 = yg9.r1;
                    if (yg9Var.b.getMeasuredHeight() - pl.m < pl.M(measuredHeight)) {
                        qfcVar.f3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    qfcVar.f3.j1(true);
                    return;
                }
                return;
            case 9:
                yi9 yi9Var = (yi9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                lfc lfcVar5 = (lfc) obj2;
                pi9 pi9Var = yi9Var.e;
                ArrayList arrayList13 = pi9Var.e;
                int size5 = arrayList13.size();
                int i22 = 0;
                while (i22 < size5) {
                    Object obj8 = arrayList13.get(i22);
                    i22++;
                    arrayList12.add(b15.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (pi9Var.z || !pi9Var.A) {
                    cec q2 = cec.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    cec q3 = cec.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    cec q4 = cec.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (pi9Var.e.isEmpty()) {
                        cec q5 = cec.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        cec q6 = cec.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        cec q7 = cec.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        cec q8 = cec.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        cec q9 = cec.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        cec q10 = cec.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        cec q11 = cec.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        cec q12 = cec.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        cec q13 = cec.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        cec q14 = cec.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        cec q15 = cec.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        cec q16 = cec.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !pi9Var.z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                yi9Var.t0(z4);
                return;
            case 10:
                xi9 xi9Var = (xi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                lfc lfcVar6 = (lfc) obj2;
                wi9 wi9Var = xi9Var.P1;
                if (wi9Var != null) {
                    t2b t2bVar6 = wi9Var.b;
                    pi9 pi9Var2 = wi9Var.c;
                    if (t2bVar6 != null && pi9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(xi9Var.a).getCurrentTime();
                        arrayList14.add(cec.u(-1, qf6.M0(2131749708, null)));
                        ArrayList arrayList15 = t2bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z8 = true;
                        int i23 = 0;
                        int i24 = 0;
                        while (i24 < size6) {
                            Object obj9 = arrayList15.get(i24);
                            i24++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (xi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || gy7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                cec i25 = b15.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i25.g = z5;
                                arrayList14.add(i25);
                                i23++;
                                c = c2;
                                z8 = false;
                            }
                        }
                        if (!t2bVar6.i && t2bVar6.j) {
                            if (z8) {
                                arrayList14.add(cec.g(qf6.M0(2131749707, null)));
                            }
                        } else {
                            int i26 = i23 % 3;
                            int i27 = 6 - i26;
                            for (int i28 = 0; i28 < i27; i28++) {
                                cec q17 = cec.q((i28 - i26) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (pi9Var2.f > 0 || xi9Var.a2) {
                            xi9Var.a2 = true;
                            String M04 = qf6.M0(2131749710, null);
                            cec cecVar6 = new cec(42);
                            cecVar6.d = -2;
                            cecVar6.p = M04;
                            arrayList14.add(cecVar6);
                            HorizontalScrollView horizontalScrollView = xi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(cec.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = pi9Var2.e;
                            int size7 = arrayList16.size();
                            int i29 = 0;
                            while (i29 < size7) {
                                Object obj10 = arrayList16.get(i29);
                                i29++;
                                arrayList14.add(b15.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (pi9Var2.z || !pi9Var2.A) {
                                cec q18 = cec.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                cec q19 = cec.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                cec q20 = cec.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                cec q21 = cec.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                cec q22 = cec.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                cec q23 = cec.q(15, 35);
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
                lfc lfcVar7 = (lfc) obj2;
                ((ArrayList) obj).add(cec.k(((sh5) obj3).P1));
                return;
            case 12:
                gk9 gk9Var = (gk9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                lfc lfcVar8 = (lfc) obj2;
                arrayList17.add(cec.j(1, gk9Var.R1));
                arrayList17.add(cec.j(3, gk9Var.U1));
                if (gk9Var.Z1 != null) {
                    arrayList17.add(cec.j(2, gk9Var.S1));
                    return;
                }
                return;
            case 13:
                xn9.R3((xn9[]) obj3, (ArrayList) obj, (lfc) obj2);
                return;
            case 14:
                b(obj, obj2);
                return;
            case 15:
                wz9 wz9Var = (wz9) obj3;
                wz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                wz9Var.e = paint;
                Bitmap bitmap4 = wz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                wz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                wz9Var.f = new Matrix();
                y25 y25Var2 = wz9Var.h;
                y25Var2.a((Bitmap) obj2);
                sl0.d(y25Var2, wz9Var.s);
                ViewGroup viewGroup = wz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 16:
                lfc lfcVar9 = (lfc) obj2;
                ((ArrayList) obj).add(cec.k(((sh5) obj3).P1));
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
                dda ddaVar = (dda) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ddaVar.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 22:
                lfc lfcVar10 = (lfc) obj2;
                ((gha) obj3).b0((ArrayList) obj);
                return;
            case 23:
                kwa kwaVar = (kwa) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                lfc lfcVar11 = (lfc) obj2;
                LinearLayout linearLayout = kwaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(cec.k(linearLayout));
                }
                LinearLayout linearLayout2 = kwaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(cec.k(linearLayout2));
                    return;
                }
                return;
            case 24:
                g(obj, obj2);
                return;
            case 25:
                ((f5b) obj3).F0((ArrayList) obj, (lfc) obj2);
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
                c5b c5bVar = (c5b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                lfc lfcVar12 = (lfc) obj2;
                boolean z9 = c5bVar.e;
                int i30 = c5bVar.d;
                long j2 = c5bVar.f;
                int i31 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                int i32 = c5bVar.c;
                if (i31 != 0) {
                    ju0 g = ju0.g(i32);
                    ArrayList arrayList20 = g.k(j2).a[i30];
                    int size8 = arrayList20.size();
                    int i33 = 0;
                    while (i33 < size8) {
                        Object obj11 = arrayList20.get(i33);
                        i33++;
                        int i34 = z4b.b;
                        cec L3 = cec.L(z4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i30]) {
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        arrayList19.add(cec.q(arrayList19.size(), 7));
                        return;
                    }
                    return;
                }
                c3b v = c3b.v(i32, z9);
                ArrayList[] arrayListArr = v.q;
                if (z9 && k55.c(i32)) {
                    if (c5bVar.n == null) {
                        c5bVar.n = new i8c();
                    }
                    c5bVar.r = c.D(i32).y();
                    ArrayList arrayList21 = arrayListArr[i30];
                    i8c i8cVar = c5bVar.n;
                    j55 j55Var2 = k55.b[i32];
                    String y = c.D(i32).y();
                    HashSet hashSet = i8cVar.a;
                    HashSet hashSet2 = i8cVar.a;
                    HashMap hashMap = i8cVar.b;
                    hashSet.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet2.add(y);
                    }
                    hashMap.clear();
                    i8cVar.b(4, new ArrayList(hashSet2));
                    String str4 = "earnings:";
                    if (j55Var2 != null && j55Var2.g == null && System.currentTimeMillis() - j55Var2.e <= 600000 && i30 != 1) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.id = "earnings:" + j55Var2.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = j55Var2.c;
                        wallettransaction.date = j55Var2.d;
                        wallettransaction.peer = new f8c(y);
                        arrayList19.add(h8c.i(wallettransaction, i8cVar));
                    }
                    HashSet e2 = k55.e(i32);
                    int size9 = arrayList21.size();
                    int i35 = 0;
                    while (i35 < size9) {
                        Object obj12 = arrayList21.get(i35);
                        i35++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                        String str5 = starsTransaction.id;
                        if (str5 != null && ((e2.contains(str5) || (j55Var2 != null && starsTransaction.id.equals(j55Var2.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder(str4);
                            if (j55Var2 != null) {
                                arrayList = arrayList21;
                                if (starsTransaction.id.equals(j55Var2.g)) {
                                    str3 = j55Var2.b;
                                    sb.append(str3);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    wallettransaction2.pending = z6;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    j55Var = j55Var2;
                                    str2 = str4;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new f8c(y);
                                    arrayList19.add(h8c.i(wallettransaction2, i8cVar));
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
                            j55Var = j55Var2;
                            str2 = str4;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new f8c(y);
                            arrayList19.add(h8c.i(wallettransaction2, i8cVar));
                        } else {
                            arrayList = arrayList21;
                            j55Var = j55Var2;
                            str2 = str4;
                            int i36 = z4b.b;
                            cec L4 = cec.L(z4b.class);
                            L4.H = starsTransaction;
                            L4.r = false;
                            arrayList19.add(L4);
                        }
                        arrayList21 = arrayList;
                        j55Var2 = j55Var;
                        str4 = str2;
                    }
                } else {
                    ArrayList arrayList22 = arrayListArr[i30];
                    int size10 = arrayList22.size();
                    int i37 = 0;
                    while (i37 < size10) {
                        Object obj13 = arrayList22.get(i37);
                        i37++;
                        int i38 = z4b.b;
                        cec L5 = cec.L(z4b.class);
                        L5.H = (TL_stars.StarsTransaction) obj13;
                        L5.r = false;
                        arrayList19.add(L5);
                    }
                }
                if (!v.u[i30]) {
                    arrayList19.add(cec.q(arrayList19.size(), 7));
                    arrayList19.add(cec.q(arrayList19.size(), 7));
                    arrayList19.add(cec.q(arrayList19.size(), 7));
                    return;
                }
                return;
        }
    }
}
