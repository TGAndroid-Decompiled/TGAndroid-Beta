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
public final class cn8 implements ohc {
    public final byte a;
    public final Object b;

    public cn8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(java.lang.Object r12, java.lang.Object r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn8.b(java.lang.Object, java.lang.Object):void");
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
        x6a x6aVar = (x6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        w6a w6aVar = x6aVar.X1;
        w6a w6aVar2 = x6aVar.W1;
        TLRPC.User user = x6aVar.P1;
        w6a w6aVar3 = x6aVar.V1;
        if (w6aVar3 != null) {
            ArrayList arrayList2 = w6aVar3.d;
            if (w6aVar2 != null) {
                ArrayList arrayList3 = w6aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(dgc.h(x6aVar.a).e()));
                arrayList.add(hdc.F(3, gl.M(64.0f)));
                int i5 = 29;
                if (w6aVar != null && !TextUtils.isEmpty(w6aVar.c.q)) {
                    ArrayList arrayList4 = w6aVar.d;
                    int size = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj3 = arrayList4.get(i6);
                        i6++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(bh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(bh3.d(tLObject)));
                            hdc x = hdc.x(tLObject);
                            if (bh3.d(tLObject) == bh3.d(x6aVar.R1)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            x.M(z7);
                            arrayList.add(x);
                        }
                    }
                    if (w6aVar.f) {
                        arrayList.add(hdc.p(29));
                        arrayList.add(hdc.p(29));
                        arrayList.add(hdc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(hdc.k(x6aVar.U1));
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
                        if (bh3.d((TLObject) obj4) == bh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(bh3.d(user)))) {
                                if (ae2.V(x6aVar.O1)) {
                                    i4 = 2131752483;
                                } else {
                                    i4 = 2131749245;
                                }
                                arrayList.add(hdc.s(ue6.M0(i4, null)));
                                hashSet.add(Long.valueOf(bh3.d(user)));
                                hdc x2 = hdc.x(user);
                                if (bh3.d(user) == bh3.d(x6aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject2)))) {
                        if (z) {
                            if (ae2.V(x6aVar.O1)) {
                                i3 = 2131752483;
                            } else {
                                i3 = 2131749245;
                            }
                            arrayList.add(hdc.s(ue6.M0(i3, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject2)));
                        hdc x3 = hdc.x(tLObject2);
                        if (bh3.d(tLObject2) == bh3.d(x6aVar.R1)) {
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
                if (w6aVar3.f) {
                    arrayList.add(hdc.p(i10));
                    arrayList.add(hdc.p(i10));
                    arrayList.add(hdc.p(i10));
                }
                if (user != null && !hashSet.contains(Long.valueOf(bh3.d(user)))) {
                    if (ae2.V(x6aVar.O1)) {
                        i2 = 2131752246;
                    } else {
                        i2 = 2131749174;
                    }
                    arrayList.add(hdc.s(ue6.M0(i2, null)));
                    hashSet.add(Long.valueOf(bh3.d(user)));
                    hdc x4 = hdc.x(user);
                    if (bh3.d(user) == bh3.d(x6aVar.R1)) {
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
                    if (!hashSet.contains(Long.valueOf(bh3.d(tLObject3)))) {
                        if (z2) {
                            if (ae2.V(x6aVar.O1)) {
                                i = 2131752246;
                            } else {
                                i = 2131749174;
                            }
                            arrayList.add(hdc.s(ue6.M0(i, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(bh3.d(tLObject3)));
                        hdc x5 = hdc.x(tLObject3);
                        if (bh3.d(tLObject3) == bh3.d(x6aVar.R1)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        x5.M(z3);
                        arrayList.add(x5);
                    }
                }
                if (!arrayList3.isEmpty() && w6aVar2.f) {
                    arrayList.add(hdc.p(i10));
                    arrayList.add(hdc.p(i10));
                    arrayList.add(hdc.p(i10));
                }
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        w6a w6aVar = (w6a) this.b;
        ArrayList arrayList = w6aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = w6aVar.a;
        ArrayList arrayList2 = w6aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (w6aVar.r) {
                arrayList2.clear();
                w6aVar.r = false;
            }
            w6aVar.h = true;
            w6aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        fg7.s1(i).j4(channels_channelparticipants.users, false);
        fg7.s1(i).c4(channels_channelparticipants.chats, false);
        if (w6aVar.r) {
            arrayList2.clear();
            w6aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = fg7.s1(i).b2(bh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            w6aVar.h = true;
        }
        w6aVar.f = false;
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
        d7a d7aVar = (d7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        a2b a2bVar = d7aVar.P1;
        if (a2bVar == null) {
            return;
        }
        ArrayList arrayList2 = a2bVar.l;
        arrayList.add(hdc.E(gl.M(16.0f)));
        if (a2bVar.i && arrayList2.isEmpty()) {
            hdc q = hdc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            hdc q2 = hdc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            hdc q3 = hdc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            hdc q4 = hdc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            hdc q5 = hdc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            hdc q6 = hdc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            hdc q7 = hdc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            hdc q8 = hdc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            hdc q9 = hdc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(d7aVar.O1))) {
                    int i5 = f05.b;
                    hdc L = hdc.L(f05.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = d7aVar.Q1;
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
            if (a2bVar.i || !a2bVar.j) {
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
                    hdc q10 = hdc.q(i2, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(hdc.E(gl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        int i;
        long j;
        TL_stories.StoryItem storyItem;
        g7a g7aVar = (g7a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        int i2 = g7aVar.S1;
        xab xabVar = g7aVar.Q1;
        if (xabVar == null) {
            return;
        }
        arrayList.add(hdc.E(gl.M(16.0f)));
        ArrayList arrayList2 = xabVar.i;
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = i2;
        int i5 = 0;
        while (i5 < size) {
            Object obj3 = arrayList2.get(i5);
            i5++;
            z77 z77Var = (z77) obj3;
            int i6 = tcb.c;
            hdc L = hdc.L(tcb.class);
            L.v = 1;
            L.A = 0;
            L.H = z77Var;
            if (z77Var != null && (storyItem = z77Var.l) != null) {
                j = storyItem.id;
            } else {
                j = -1;
            }
            L.C = j;
            L.f = true;
            L.w = i2;
            L.M(g7aVar.R1.containsKey(Integer.valueOf(z77Var.e1())));
            L.v = 1;
            arrayList.add(L);
            i4--;
            if (i4 == 0) {
                i4 = i2;
            }
        }
        if (xabVar.k() || !xabVar.r) {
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
                hdc q = hdc.q(i3, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(hdc.E(gl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        String str;
        fwa fwaVar = (fwa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        ArrayList arrayList2 = fwaVar.U1;
        boolean z = fwaVar.l2;
        qe0 qe0Var = fwaVar.X1;
        ArrayList arrayList3 = fwaVar.S1;
        ArrayList arrayList4 = fwaVar.R1;
        qe0 qe0Var2 = fwaVar.W1;
        qe0 qe0Var3 = fwaVar.V1;
        ArrayList arrayList5 = fwaVar.T1;
        if (arrayList5 != null && arrayList4 != null && arrayList3 != null) {
            arrayList.add(hdc.E(gl.M(315.0f)));
            int i = 0;
            qe0Var3.a = 0;
            qe0Var3.b();
            qe0Var2.a = 0;
            qe0Var2.b();
            qe0Var.a = 0;
            qe0Var.b();
            int i2 = fwaVar.a2.s;
            if (i2 == 0) {
                String str2 = "GiftPreviewCountModels";
                if (!z) {
                    str = "GiftPreviewCountModels";
                } else {
                    str = "GiftPreviewCountModelsCrafting";
                }
                arrayList.add(hdc.g(gl.T2(ue6.H(',', str, arrayList5.size()))));
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList5.get(i3);
                    i3++;
                    arrayList.add(cwa.i(i2, new bwa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
                }
                if (!arrayList2.isEmpty()) {
                    if (z) {
                        str2 = "GiftPreviewCountModelsCrafting2";
                    }
                    arrayList.add(hdc.g(gl.T2(ue6.H(',', str2, arrayList5.size()))));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj4 = arrayList2.get(i);
                        i++;
                        arrayList.add(cwa.i(i2, new bwa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
                    }
                }
            } else if (i2 == 1) {
                arrayList.add(hdc.g(gl.T2(ue6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
                int size3 = arrayList4.size();
                while (i < size3) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    arrayList.add(cwa.i(i2, new bwa((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) qe0Var2.b(), (TL_stars.starGiftAttributeModel) qe0Var.b())));
                }
            } else if (i2 == 2) {
                arrayList.add(hdc.g(gl.T2(ue6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
                int size4 = arrayList3.size();
                while (i < size4) {
                    Object obj6 = arrayList3.get(i);
                    i++;
                    arrayList.add(cwa.i(i2, new bwa((TL_stars.starGiftAttributeBackdrop) qe0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) qe0Var.b())));
                }
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        int i;
        String e;
        y3b y3bVar = (y3b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        arrayList.add(hdc.k(y3bVar.O1));
        arrayList.add(hdc.v(ue6.M0(2131743857, null)));
        ArrayList r = j2b.v(y3bVar.a, false).r();
        if (r != null && !r.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < r.size(); i4++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i4);
                if (!y3bVar.T1 && tL_starsGiftOption.extended) {
                    i2++;
                } else {
                    int i5 = i3 + 1;
                    int i6 = z3b.b;
                    hdc L = hdc.L(z3b.class);
                    L.d = i4;
                    L.A = i3;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = ue6.H(' ', "StarsCount", (int) j);
                    if (tL_starsGiftOption.loadingStorePrice) {
                        e = null;
                    } else {
                        e = ni0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    }
                    L.n = e;
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i3 = i5;
                }
            }
            boolean z = y3bVar.T1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747562;
                } else {
                    i = 2131747553;
                }
                String M0 = ue6.M0(i, null);
                int i7 = v3b.b;
                hdc L2 = hdc.L(v3b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = !y3bVar.T1;
                L2.r = true;
                arrayList.add(L2);
            }
        } else {
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
        }
        arrayList.add(hdc.k(y3bVar.P1));
    }

    private final void i(Object obj, Object obj2) {
        c4b c4bVar = (c4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        long j = c4bVar.O1;
        or0 or0Var = c4bVar.P1;
        arrayList.add(hdc.m(or0Var));
        boolean z = c4bVar.U1;
        if (z) {
            pp1.o(2131743857, null, arrayList);
        }
        ArrayList w = j2b.v(c4bVar.a, false).w();
        if (z) {
            if (w != null && !w.isEmpty()) {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !c4bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(z3b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                int i5 = 2131747553;
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(hdc.k(or0Var));
                    arrayList.add(hdc.v(ue6.M0(2131743857, null)));
                    int i6 = 0;
                    for (int i7 = 0; i7 < w.size(); i7++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i7);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(z3b.i(i7, i3, tL_starsTopupOption2));
                            i6++;
                            i3++;
                        }
                    }
                    if (i6 == 0) {
                        int i8 = 0;
                        while (i8 < w.size()) {
                            arrayList.add(z3b.i(i8, i3, (TL_stars.TL_starsTopupOption) w.get(i8)));
                            i8++;
                            i3++;
                        }
                        boolean z3 = c4bVar.W1;
                        if (!z3 && i2 > 0) {
                            if (z3) {
                                i5 = 2131747562;
                            }
                            String M0 = ue6.M0(i5, null);
                            int i9 = v3b.b;
                            hdc L = hdc.L(v3b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = !c4bVar.W1;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        c4bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z4 = c4bVar.W1;
                    if (!z4 && i2 > 0) {
                        if (z4) {
                            i5 = 2131747562;
                        }
                        String M02 = ue6.M0(i5, null);
                        int i10 = v3b.b;
                        hdc L2 = hdc.L(v3b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = !c4bVar.W1;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i11 = 0;
                    while (i11 < w.size()) {
                        arrayList.add(z3b.i(i11, i3, (TL_stars.TL_starsTopupOption) w.get(i11)));
                        i11++;
                        i3++;
                    }
                }
            } else {
                arrayList.add(hdc.p(31));
                arrayList.add(hdc.p(31));
                arrayList.add(hdc.p(31));
            }
        }
        arrayList.add(hdc.k(c4bVar.Q1));
    }

    private final void j(Object obj, Object obj2) {
        int i;
        d4b d4bVar = (d4b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        qec qecVar = (qec) obj2;
        pp1.o(2131743857, null, arrayList);
        ArrayList w = j2b.v(d4bVar.a, false).w();
        if (w != null && !w.isEmpty()) {
            int i2 = 0;
            int i3 = 1;
            for (int i4 = 0; i4 < w.size(); i4++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                if (tL_starsTopupOption.extended && !d4bVar.Q1) {
                    i2++;
                } else {
                    arrayList.add(z3b.i(i4, i3, tL_starsTopupOption));
                    i3++;
                }
            }
            boolean z = d4bVar.Q1;
            if (!z && i2 > 0) {
                if (z) {
                    i = 2131747562;
                } else {
                    i = 2131747553;
                }
                String M0 = ue6.M0(i, null);
                int i5 = v3b.b;
                hdc L = hdc.L(v3b.class);
                L.d = -1;
                L.m = M0;
                L.f = !d4bVar.Q1;
                L.r = true;
                arrayList.add(L);
            }
        } else {
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
            arrayList.add(hdc.p(31));
        }
        arrayList.add(hdc.k(d4bVar.O1));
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
        HashSet hashSet;
        int i6;
        String str2;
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
                zn8 zn8Var = (zn8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                qec qecVar = (qec) obj2;
                String M0 = ue6.M0(2131754261, null);
                hdc hdcVar = new hdc(2);
                hdcVar.m = M0;
                hdcVar.k = 2131623947;
                arrayList2.add(hdcVar);
                hdc i7 = hdc.i(1, ue6.M0(2131754262, null));
                i7.M(zn8Var.n);
                arrayList2.add(i7);
                arrayList2.add(hdc.C(2, null));
                if (zn8Var.n) {
                    pp1.o(2131746594, null, arrayList2);
                    int[] a = bsa.a(new int[]{0, 10, 50, 100, 200, 250, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) zn8Var.getMessagesController().l4.Q1.f());
                    af8 af8Var = new af8((byte) 4);
                    asa asaVar = new asa();
                    asaVar.c = a;
                    asaVar.d = (byte) 20;
                    asaVar.e = af8Var;
                    zn8Var.b.d((int) Utilities.k(zn8Var.r, 10000L, 0L), asaVar, new vl7(zn8Var, (byte) 17));
                    arrayList2.add(hdc.j(3, zn8Var.b));
                    if (zn8Var.r > 0) {
                        str = zn8Var.a0();
                    } else {
                        str = null;
                    }
                    arrayList2.add(hdc.C(4, str));
                    TLRPC.Chat M02 = zn8Var.getMessagesController().M0(Long.valueOf(zn8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ae2.K(M02, false))) {
                        zn8Var.c.setLink(zn8Var.getMessagesController().N2 + "/" + ae2.K(M02, false) + "?direct");
                        arrayList2.add(hdc.v(ue6.M0(2131752351, null)));
                        arrayList2.add(hdc.j(5, zn8Var.c));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                do8 do8Var = (do8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                qec qecVar2 = (qec) obj2;
                ArrayList arrayList4 = do8Var.e;
                ArrayList arrayList5 = do8Var.n;
                if (do8Var.d == null) {
                    arrayList3.add(hdc.q(-1, 7));
                    arrayList3.add(hdc.q(-2, 7));
                    arrayList3.add(hdc.q(-3, 7));
                    do8Var.R = false;
                    return;
                }
                boolean isEmpty = TextUtils.isEmpty(do8Var.x);
                if (isEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList3.add(hdc.s(ue6.M0(2131745440, null)));
                    }
                    int size = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj4 = arrayList4.get(i8);
                        i8++;
                        hdc hdcVar2 = new hdc(33);
                        hdcVar2.H = (z77) obj4;
                        arrayList3.add(hdcVar2);
                    }
                } else {
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(hdc.s(ue6.M0(2131745441, null)));
                    }
                    int size2 = arrayList5.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj5 = arrayList5.get(i9);
                        i9++;
                        hdc hdcVar3 = new hdc(33);
                        hdcVar3.H = (z77) obj5;
                        arrayList3.add(hdcVar3);
                    }
                }
                if (do8Var.w || ((do8Var.N && !do8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !do8Var.s))) {
                    arrayList3.add(hdc.q(do8Var.M * 3, 7));
                    arrayList3.add(hdc.q((do8Var.M * 3) + 1, 7));
                    arrayList3.add(hdc.q((do8Var.M * 3) + 2, 7));
                }
                do8Var.R = arrayList3.isEmpty();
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
                c25 c25Var = profileActivity.Q6;
                c25Var.a((Bitmap) obj2);
                fl0.d(c25Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                return;
            case 5:
                ty8 ty8Var = (ty8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                qec qecVar3 = (qec) obj2;
                atb atbVar = ty8Var.c;
                cla claVar = ty8Var.a;
                a2b a2bVar = ty8Var.e;
                if (a2bVar != null) {
                    if ((!a2bVar.e || a2bVar.g != 783) && a2bVar.l.size() <= 0) {
                        a2b a2bVar2 = ty8Var.e;
                        if (a2bVar2.j && !a2bVar2.i) {
                            return;
                        }
                    }
                    a2b a2bVar3 = ty8Var.e;
                    if (a2bVar3 != null && (i3 = a2bVar3.n) != 0) {
                        i = Math.min(3, i3);
                    } else {
                        i = 3;
                    }
                    int max = Math.max(1, i);
                    a2b a2bVar4 = ty8Var.e;
                    if (a2bVar4 != null) {
                        ArrayList arrayList7 = a2bVar4.l;
                        int size3 = arrayList7.size();
                        int i10 = 0;
                        while (true) {
                            int i11 = 3;
                            while (i10 < size3) {
                                Object obj6 = arrayList7.get(i10);
                                i10++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z7 = ty8Var.d;
                                int i12 = f05.b;
                                hdc L = hdc.L(f05.class);
                                L.v = 1;
                                L.A = 0;
                                L.H = savedStarGift;
                                L.r = true;
                                L.f = false;
                                L.s = z7;
                                if (ty8Var.h && (ty8Var.e != claVar.d || savedStarGift.pinned_to_top)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                L.h = z;
                                arrayList6.add(L);
                                i11--;
                                if (i11 == 0) {
                                    break;
                                }
                            }
                            a2b a2bVar5 = ty8Var.e;
                            if (a2bVar5.i || !a2bVar5.j) {
                                int i13 = 0;
                                while (true) {
                                    if (i11 <= 0) {
                                        i2 = 3;
                                    } else {
                                        i2 = i11;
                                    }
                                    if (i13 < i2) {
                                        i13++;
                                        hdc q = hdc.q(i13, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (claVar.d == ty8Var.e) {
                        arrayList6.add(hdc.E(gl.M(20.0f)));
                        if (claVar.c == dgc.h(ty8Var.b).e()) {
                            int i14 = etb.z6;
                            int v0 = etb.v0(i14, atbVar);
                            String M03 = ue6.M0(2131746388, null);
                            int M = gl.M(24.0f);
                            int i15 = uy8.b;
                            hdc L2 = hdc.L(uy8.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = atbVar;
                            L2.I = Integer.valueOf(i14);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(hdc.E(gl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(hdc.E(gl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        if (ty8Var.I) {
                            f = 42.0f;
                        } else {
                            f = 12.0f;
                        }
                        arrayList6.add(0, hdc.E(gl.M(f)));
                    }
                    if (ty8Var.f.getSpanCount() != max) {
                        gl.d3(new ey8(ty8Var, max, (byte) 1));
                    }
                    claVar.p();
                    claVar.post(new yx8(claVar, (byte) 3));
                    return;
                }
                return;
            case 6:
                l09 l09Var = (l09) obj3;
                Bitmap bitmap2 = (Bitmap) obj;
                Bitmap bitmap3 = (Bitmap) obj2;
                if (!l09Var.T && !l09Var.S) {
                    l09Var.H = bitmap2;
                    l09Var.n.invalidate();
                    l09Var.d();
                    l09Var.F.a(bitmap3);
                    l09Var.h.post(new h09(l09Var, (byte) 1));
                    return;
                }
                bitmap2.recycle();
                bitmap3.recycle();
                return;
            case 7:
                i39 i39Var = (i39) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ArrayList arrayList8 = i39Var.e;
                i39Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    i39Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        i39Var.b.serializeToStream(serializedData);
                        fg7.s1(i39Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                if (shareThemeBackdrops != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i39Var.d = z2;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i16 = 0;
                while (i16 < size4) {
                    Object obj7 = arrayList9.get(i16);
                    i16++;
                    ((Runnable) obj7).run();
                }
                return;
            case 8:
                hg9 hg9Var = (hg9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                qec qecVar4 = (qec) obj2;
                vec vecVar = hg9Var.f;
                ig9 ig9Var = hg9Var.w;
                ArrayList arrayList11 = ig9Var.n1;
                uo0 uo0Var = hg9Var.h;
                if (uo0Var.getMeasuredHeight() <= 0) {
                    uo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), Integer.MIN_VALUE));
                }
                hdc E = hdc.E(uo0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((uo0Var.getMeasuredHeight() / gl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = hg9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || hg9Var.c != null || hg9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || hg9Var.c != null) {
                        Context context = hg9Var.getContext();
                        int i17 = etb.L6;
                        int i18 = ig9.r1;
                        li5 li5Var = new li5(context, i17, 21, 0, 0, false, false, ig9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = hg9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            li5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = hg9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                li5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        cub.h(etb.h5, ig9Var.H0, li5Var);
                        hdc k = hdc.k(li5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (hg9Var.b != null) {
                        for (int i19 = 0; i19 < hg9Var.b.options.size(); i19++) {
                            hdc hdcVar4 = new hdc(30);
                            hdcVar4.m = hg9Var.b.options.get(i19).text;
                            hdcVar4.k = 2131232067;
                            hdcVar4.d = i19;
                            arrayList10.add(hdcVar4);
                            measuredHeight += 50;
                        }
                    } else if (hg9Var.c != null) {
                        for (int i20 = 0; i20 < hg9Var.c.options.size(); i20++) {
                            hdc hdcVar5 = new hdc(30);
                            hdcVar5.m = hg9Var.c.options.get(i20).text;
                            hdcVar5.k = 2131232067;
                            hdcVar5.d = i20;
                            arrayList10.add(hdcVar5);
                            measuredHeight += 50;
                        }
                    } else if (hg9Var.d != null) {
                        if (hg9Var.n == null) {
                            Context context2 = hg9Var.getContext();
                            int i21 = ig9.r1;
                            gg9 gg9Var = new gg9(hg9Var, context2, ig9Var.H0);
                            hg9Var.n = gg9Var;
                            gg9Var.setShowLimitWhenNear(100);
                        }
                        gv3 gv3Var = hg9Var.n.d;
                        if (hg9Var.d.optional) {
                            i4 = 2131745953;
                        } else {
                            i4 = 2131745959;
                        }
                        gv3Var.setHint(ue6.M0(i4, null));
                        hdc k2 = hdc.k(hg9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = ig9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            if (arrayList11.size() > 1) {
                                i5 = 2131745955;
                            } else {
                                i5 = 2131745958;
                            }
                            arrayList10.add(hdc.D(ue6.M0(i5, null)));
                        } else if (bh3.D(j)) {
                            arrayList10.add(hdc.D(ue6.M0(2131745954, null)));
                        } else if (ae2.V(fg7.s1(ig9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(hdc.D(ue6.M0(2131745957, null)));
                        } else {
                            arrayList10.add(hdc.D(ue6.M0(2131745956, null)));
                        }
                        if (hg9Var.r == null) {
                            o51 o51Var = new o51(ig9Var.H0, hg9Var.getContext(), true);
                            hg9Var.s = o51Var;
                            o51Var.i(ue6.M0(2131745952, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(hg9Var.getContext());
                            hg9Var.r = frameLayout;
                            cub.h(etb.h5, ig9Var.H0, frameLayout);
                            hg9Var.r.addView(hg9Var.s, vxe.d(-1, 48.0f, 119, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(hg9Var.getContext());
                            cub.h(etb.d7, ig9Var.H0, view);
                            hg9Var.r.addView(view, vxe.a(-1.0f, 1.0f / gl.p, 48));
                        }
                        o51 o51Var2 = hg9Var.s;
                        if (!hg9Var.d.optional && TextUtils.isEmpty(hg9Var.n.getText())) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        o51Var2.setEnabled(z3);
                        hg9Var.s.setOnClickListener(new is8(hg9Var, (byte) 6));
                        hdc k3 = hdc.k(hg9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += 112;
                    }
                    ((hdc) m00.g(1, arrayList10)).j = true;
                    if (ig9Var.k1 && hg9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(hg9Var.getContext());
                        Drawable mutate = hg9Var.getContext().getResources().getDrawable(2131231235).mutate();
                        cub.x(frameLayout2, mutate, etb.b7, ig9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        cub.x(frameLayout2, colorDrawable, etb.a7, ig9Var.H0, PorterDuff.Mode.SRC_IN);
                        co2 co2Var = new co2(colorDrawable, mutate, 0, 0);
                        co2Var.x = true;
                        frameLayout2.setBackground(co2Var);
                        t96 t96Var = new t96(hg9Var.getContext(), null);
                        t96Var.setTextSize(1, 14.0f);
                        t96Var.setText(gl.I2(ue6.M0(2131745950, null), ig9Var.H0, null));
                        cub.X(t96Var, etb.A6, ig9Var.H0);
                        t96Var.setGravity(17);
                        frameLayout2.addView(t96Var, vxe.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        hdc k4 = hdc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (vecVar != null) {
                    int i22 = ig9.r1;
                    if (ig9Var.b.getMeasuredHeight() - gl.m < gl.M(measuredHeight)) {
                        vecVar.f3.j1(false);
                        return;
                    }
                    Collections.reverse(arrayList10);
                    vecVar.f3.j1(true);
                    return;
                }
                return;
            case 9:
                ii9 ii9Var = (ii9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                qec qecVar5 = (qec) obj2;
                zh9 zh9Var = ii9Var.e;
                ArrayList arrayList13 = zh9Var.e;
                int size5 = arrayList13.size();
                int i23 = 0;
                while (i23 < size5) {
                    Object obj8 = arrayList13.get(i23);
                    i23++;
                    arrayList12.add(f05.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (zh9Var.z || !zh9Var.A) {
                    hdc q2 = hdc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    hdc q3 = hdc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    hdc q4 = hdc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (zh9Var.e.isEmpty()) {
                        hdc q5 = hdc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        hdc q6 = hdc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        hdc q7 = hdc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        hdc q8 = hdc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        hdc q9 = hdc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        hdc q10 = hdc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        hdc q11 = hdc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        hdc q12 = hdc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        hdc q13 = hdc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        hdc q14 = hdc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        hdc q15 = hdc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        hdc q16 = hdc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                if (arrayList12.isEmpty() && !zh9Var.z) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                ii9Var.t0(z4);
                return;
            case 10:
                hi9 hi9Var = (hi9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                qec qecVar6 = (qec) obj2;
                gi9 gi9Var = hi9Var.P1;
                if (gi9Var != null) {
                    a2b a2bVar6 = gi9Var.b;
                    zh9 zh9Var2 = gi9Var.c;
                    if (a2bVar6 != null && zh9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(hi9Var.a).getCurrentTime();
                        arrayList14.add(hdc.u(-1, ue6.M0(2131749708, null)));
                        ArrayList arrayList15 = a2bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z8 = true;
                        int i24 = 0;
                        int i25 = 0;
                        while (i25 < size6) {
                            Object obj9 = arrayList15.get(i25);
                            i25++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (hi9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || qx7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                if (savedStarGift2.can_craft_at <= currentTime) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                hdc i26 = f05.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i26.g = z5;
                                arrayList14.add(i26);
                                i24++;
                                c = c2;
                                z8 = false;
                            }
                        }
                        if (!a2bVar6.i && a2bVar6.j) {
                            if (z8) {
                                arrayList14.add(hdc.g(ue6.M0(2131749707, null)));
                            }
                        } else {
                            int i27 = i24 % 3;
                            int i28 = 6 - i27;
                            for (int i29 = 0; i29 < i28; i29++) {
                                hdc q17 = hdc.q((i29 - i27) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        }
                        if (zh9Var2.f > 0 || hi9Var.a2) {
                            hi9Var.a2 = true;
                            String M04 = ue6.M0(2131749710, null);
                            hdc hdcVar6 = new hdc(42);
                            hdcVar6.d = -2;
                            hdcVar6.p = M04;
                            arrayList14.add(hdcVar6);
                            HorizontalScrollView horizontalScrollView = hi9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(hdc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = zh9Var2.e;
                            int size7 = arrayList16.size();
                            int i30 = 0;
                            while (i30 < size7) {
                                Object obj10 = arrayList16.get(i30);
                                i30++;
                                arrayList14.add(f05.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (zh9Var2.z || !zh9Var2.A) {
                                hdc q18 = hdc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                hdc q19 = hdc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                hdc q20 = hdc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                hdc q21 = hdc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                hdc q22 = hdc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                hdc q23 = hdc.q(15, 35);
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
                qec qecVar7 = (qec) obj2;
                ((ArrayList) obj).add(hdc.k(((wg5) obj3).P1));
                return;
            case 12:
                qj9 qj9Var = (qj9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                qec qecVar8 = (qec) obj2;
                arrayList17.add(hdc.j(1, qj9Var.R1));
                arrayList17.add(hdc.j(3, qj9Var.U1));
                if (qj9Var.Z1 != null) {
                    arrayList17.add(hdc.j(2, qj9Var.S1));
                    return;
                }
                return;
            case 13:
                in9.Q3((in9[]) obj3, (ArrayList) obj, (qec) obj2);
                return;
            case 14:
                b(obj, obj2);
                return;
            case 15:
                gz9 gz9Var = (gz9) obj3;
                gz9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                gz9Var.e = paint;
                Bitmap bitmap4 = gz9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap4, tileMode, tileMode);
                gz9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                gz9Var.f = new Matrix();
                c25 c25Var2 = gz9Var.h;
                c25Var2.a((Bitmap) obj2);
                fl0.d(c25Var2, gz9Var.s);
                ViewGroup viewGroup = gz9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    return;
                }
                return;
            case 16:
                qec qecVar9 = (qec) obj2;
                ((ArrayList) obj).add(hdc.k(((wg5) obj3).P1));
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
                oca ocaVar = (oca) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ocaVar.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 22:
                qec qecVar10 = (qec) obj2;
                ((rga) obj3).b0((ArrayList) obj);
                return;
            case 23:
                rva rvaVar = (rva) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                qec qecVar11 = (qec) obj2;
                LinearLayout linearLayout = rvaVar.P1;
                if (linearLayout != null) {
                    arrayList18.add(hdc.k(linearLayout));
                }
                LinearLayout linearLayout2 = rvaVar.Q1;
                if (linearLayout2 != null) {
                    arrayList18.add(hdc.k(linearLayout2));
                    return;
                }
                return;
            case 24:
                g(obj, obj2);
                return;
            case 25:
                ((m4b) obj3).F0((ArrayList) obj, (qec) obj2);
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
                j4b j4bVar = (j4b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                qec qecVar12 = (qec) obj2;
                boolean z9 = j4bVar.e;
                int i31 = j4bVar.d;
                long j2 = j4bVar.f;
                int i32 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                int i33 = j4bVar.c;
                if (i32 != 0) {
                    wt0 g = wt0.g(i33);
                    ArrayList arrayList20 = g.k(j2).a[i31];
                    int size8 = arrayList20.size();
                    int i34 = 0;
                    while (i34 < size8) {
                        Object obj11 = arrayList20.get(i34);
                        i34++;
                        int i35 = g4b.b;
                        hdc L3 = hdc.L(g4b.class);
                        L3.H = (TL_stars.StarsTransaction) obj11;
                        L3.r = true;
                        arrayList19.add(L3);
                    }
                    if (!g.k(j2).e[i31]) {
                        arrayList19.add(hdc.q(arrayList19.size(), 7));
                        arrayList19.add(hdc.q(arrayList19.size(), 7));
                        arrayList19.add(hdc.q(arrayList19.size(), 7));
                        return;
                    }
                    return;
                }
                j2b v = j2b.v(i33, z9);
                ArrayList[] arrayListArr = v.q;
                if (z9 && o45.c(i33)) {
                    if (j4bVar.n == null) {
                        j4bVar.n = new p7c();
                    }
                    j4bVar.r = c.D(i33).y();
                    ArrayList arrayList21 = arrayListArr[i31];
                    p7c p7cVar = j4bVar.n;
                    n45 n45Var = o45.b[i33];
                    String y = c.D(i33).y();
                    HashSet hashSet2 = p7cVar.a;
                    HashSet hashSet3 = p7cVar.a;
                    HashMap hashMap = p7cVar.b;
                    hashSet2.clear();
                    hashMap.clear();
                    if (y != null && !y.isEmpty()) {
                        hashSet3.add(y);
                    }
                    hashMap.clear();
                    p7cVar.b(4, new ArrayList(hashSet3));
                    if (n45Var != null && n45Var.g == null && System.currentTimeMillis() - n45Var.e <= 600000 && i31 != 1) {
                        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                        wallettransaction.id = "earnings:" + n45Var.b;
                        wallettransaction.pending = true;
                        wallettransaction.amount = n45Var.c;
                        wallettransaction.date = n45Var.d;
                        wallettransaction.peer = new m7c(y);
                        arrayList19.add(o7c.i(wallettransaction, p7cVar));
                    }
                    HashSet e2 = o45.e(i33);
                    int size9 = arrayList21.size();
                    int i36 = 0;
                    while (i36 < size9) {
                        Object obj12 = arrayList21.get(i36);
                        i36++;
                        TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                        String str3 = starsTransaction.id;
                        if (str3 != null && ((e2.contains(str3) || (n45Var != null && starsTransaction.id.equals(n45Var.g))) && starsTransaction.amount != null)) {
                            TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                            StringBuilder sb = new StringBuilder("earnings:");
                            if (n45Var != null) {
                                arrayList = arrayList21;
                                if (starsTransaction.id.equals(n45Var.g)) {
                                    str2 = n45Var.b;
                                    sb.append(str2);
                                    wallettransaction2.id = sb.toString();
                                    if (!starsTransaction.pending && !starsTransaction.failed) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    wallettransaction2.pending = z6;
                                    wallettransaction2.failed = starsTransaction.failed;
                                    hashSet = e2;
                                    i6 = size9;
                                    wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                    wallettransaction2.date = starsTransaction.date;
                                    wallettransaction2.peer = new m7c(y);
                                    arrayList19.add(o7c.i(wallettransaction2, p7cVar));
                                }
                            } else {
                                arrayList = arrayList21;
                            }
                            str2 = starsTransaction.id;
                            sb.append(str2);
                            wallettransaction2.id = sb.toString();
                            if (!starsTransaction.pending) {
                            }
                            z6 = false;
                            wallettransaction2.pending = z6;
                            wallettransaction2.failed = starsTransaction.failed;
                            hashSet = e2;
                            i6 = size9;
                            wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                            wallettransaction2.date = starsTransaction.date;
                            wallettransaction2.peer = new m7c(y);
                            arrayList19.add(o7c.i(wallettransaction2, p7cVar));
                        } else {
                            arrayList = arrayList21;
                            hashSet = e2;
                            i6 = size9;
                            int i37 = g4b.b;
                            hdc L4 = hdc.L(g4b.class);
                            L4.H = starsTransaction;
                            L4.r = false;
                            arrayList19.add(L4);
                        }
                        arrayList21 = arrayList;
                        e2 = hashSet;
                        size9 = i6;
                    }
                } else {
                    ArrayList arrayList22 = arrayListArr[i31];
                    int size10 = arrayList22.size();
                    int i38 = 0;
                    while (i38 < size10) {
                        Object obj13 = arrayList22.get(i38);
                        i38++;
                        int i39 = g4b.b;
                        hdc L5 = hdc.L(g4b.class);
                        L5.H = (TL_stars.StarsTransaction) obj13;
                        L5.r = false;
                        arrayList19.add(L5);
                    }
                }
                if (!v.u[i31]) {
                    arrayList19.add(hdc.q(arrayList19.size(), 7));
                    arrayList19.add(hdc.q(arrayList19.size(), 7));
                    arrayList19.add(hdc.q(arrayList19.size(), 7));
                    return;
                }
                return;
        }
    }
}
