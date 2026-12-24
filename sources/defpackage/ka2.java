package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class ka2 implements vpc {
    public final byte a;
    public final Object b;

    public ka2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        qj7 qj7Var;
        int i2;
        final d8a d8aVar = (d8a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        ArrayList arrayList2 = d8aVar.S;
        ArrayList arrayList3 = d8aVar.Y;
        int i3 = d8aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(d8aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = wi6.M0(2131745329, null);
                    if (d8aVar.X) {
                        i2 = 2131744924;
                    } else {
                        i2 = 2131744923;
                    }
                    arrayList.add(ykc.t(M0, wi6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            d8a d8aVar2 = d8aVar;
                            switch (b) {
                                case 0:
                                    d8aVar2.X = !d8aVar2.X;
                                    d8aVar2.O(true);
                                    if (d8aVar2.X) {
                                        bm.x1(d8aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    d8aVar2.W = !d8aVar2.W;
                                    d8aVar2.O(true);
                                    if (d8aVar2.W) {
                                        bm.x1(d8aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(ykc.s(wi6.M0(2131745329, null)));
                }
                int size = arrayList3.size();
                if (!d8aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    ykc x = ykc.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = pk7.u1(i3).S4;
            if (hashMap == null) {
                qj7Var = null;
            } else {
                qj7Var = (qj7) hashMap.get(0L);
            }
            if (qj7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = qj7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = pk7.u1(i3).M0(Long.valueOf(chat.id));
                        if (bf2.r0(chat) && (M02 == null || bf2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(ykc.s(wi6.M0(2131745301, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(ykc.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(ykc.p(30));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = d8aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = pk7.u1(i3).M0(Long.valueOf(chat2.id));
            if (bf2.r0(chat2) && (M03 == null || bf2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = d8aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = pk7.u1(i3).M0(Long.valueOf(chat3.id));
            if (bf2.r0(chat3) && (M04 == null || bf2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = d8aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = pk7.u1(i3).M0(Long.valueOf(chat4.id));
            if (bf2.r0(chat4) && (M05 == null || bf2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = wi6.M0(2131745404, null);
                if (d8aVar.W) {
                    i = 2131744924;
                } else {
                    i = 2131744923;
                }
                arrayList.add(ykc.t(M06, wi6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        d8a d8aVar2 = d8aVar;
                        switch (b) {
                            case 0:
                                d8aVar2.X = !d8aVar2.X;
                                d8aVar2.O(true);
                                if (d8aVar2.X) {
                                    bm.x1(d8aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                d8aVar2.W = !d8aVar2.W;
                                d8aVar2.O(true);
                                if (d8aVar2.W) {
                                    bm.x1(d8aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(ykc.s(wi6.M0(2131745404, null)));
            }
            int size7 = arrayList6.size();
            if (!d8aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(ykc.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(ykc.s(wi6.M0(2131745346, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                ykc ykcVar = new ykc(33);
                ykcVar.H = (fc7) obj8;
                arrayList.add(ykcVar);
            }
            if (d8aVar.b0) {
                arrayList.add(ykc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        b8a b8aVar = (b8a) ((mo3) this.b);
        om3 om3Var = b8aVar.J0;
        bm.x1(om3Var.getParentActivity().getCurrentFocus());
        g16 L = g16.L(om3Var, (d69) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            g16 M = L.M();
            M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 7), false);
            M.k();
            if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                M.p(13, -1, tL_sponsoredPeer.sponsor_info);
            }
            if (!TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
                if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                    M.k();
                }
                M.p(13, -1, tL_sponsoredPeer.additional_info);
            }
            L.b(2131232102, wi6.M0(2131744729, null), new j20(L, M, (byte) 11), false);
        }
        L.b(2131232199, wi6.M0(2131754939, null), new zz8(b8aVar, om3Var, b8aVar.K0, L, (byte) 13), false);
        L.b(2131232082, wi6.M0(2131745824, null), new zz8(b8aVar, om3Var, tL_sponsoredPeer, L, (byte) 14), false);
        L.k();
        L.b(2131232101, wi6.M0(2131745912, null), new za9(b8aVar, om3Var, L, (byte) 20), false);
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        L.Y(i);
        L.q0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        qz3 qz3Var = (qz3) this.b;
        String str = (String) obj;
        b04 b04Var = qz3Var.s;
        b04Var.h1 = str;
        b04Var.i1 = ((Integer) obj2).intValue();
        qz3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        n54 n54Var = (n54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        w44 w44Var = n54Var.S1;
        if (w44Var != null && (w44Var.getDrawable() instanceof vt2)) {
            vt2 vt2Var = (vt2) n54Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            wt2 wt2Var = vt2Var.c;
            if (wt2Var.a != intValue) {
                wt2 wt2Var2 = vt2Var.g;
                if (wt2Var2 != null) {
                    vt2Var.c = wt2Var2;
                    wt2Var = wt2Var2;
                }
                if (wt2Var.a != intValue) {
                    wt2Var = new wt2(intValue, wt2Var.b ? 1 : 0);
                }
                vt2Var.g = wt2Var;
                gn gnVar = vt2Var.e;
                if (gnVar != null) {
                    gnVar.f(true, 0.0f);
                }
            }
            wt2 wt2Var3 = vt2Var.d;
            if (wt2Var3.a != intValue2) {
                wt2 wt2Var4 = vt2Var.h;
                if (wt2Var4 != null) {
                    vt2Var.d = wt2Var4;
                    wt2Var3 = wt2Var4;
                }
                if (wt2Var3.a != intValue2) {
                    wt2Var3 = new wt2(intValue2, wt2Var3.b ? 1 : 0);
                }
                vt2Var.h = wt2Var3;
                gn gnVar2 = vt2Var.f;
                if (gnVar2 != null) {
                    gnVar2.f(true, 0.0f);
                }
            }
            vt2Var.invalidateSelf();
            String str2 = (String) n54Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                sy3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) xt2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) xt2.a.get(num2.intValue());
                }
                sb.append(str3);
                sy3.j.put(str2, sb.toString());
            }
            sy3.r();
        }
    }

    private final void f(Object obj, Object obj2) {
        n44 n44Var = (n44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        ArrayList arrayList2 = n44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            g44 g44Var = (g44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g44Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != n44Var.d) {
                    z = false;
                }
                int i2 = p44.b;
                ykc M = ykc.M(p44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = g44Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != n44Var.d) {
                        z = false;
                    }
                    arrayList.add(p44.i(stickerSetCovered, g44Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        i54 i54Var = (i54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = i54Var.F;
        int size = arrayList2.size();
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList2.get(i);
            i++;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj3;
            if (longSparseIntArray.indexOfKey(tL_messages_stickerSet.set.id) < 0) {
                longSparseIntArray.append(tL_messages_stickerSet.set.id, 1);
                if (tL_messages_stickerSet.set.id != i54Var.d) {
                    z2 = false;
                }
                int i2 = p44.b;
                ykc M = ykc.M(p44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z2;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = i54Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            g44 g44Var = (g44) obj4;
            TLRPC.StickerSet stickerSet = g44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = g44Var.a;
                if (stickerSet.id == i54Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(p44.i(stickerSetCovered, g44Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        g64 g64Var = (g64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        String M0 = wi6.M0(2131743466, null);
        int i = 2;
        ykc ykcVar = new ykc(2);
        ykcVar.m = M0;
        ykcVar.k = 2131624298;
        arrayList.add(ykcVar);
        ykc i2 = ykc.i(1, wi6.M0(2131743469, null));
        i2.N(g64Var.c);
        arrayList.add(i2);
        if (g64Var.c) {
            arrayList.add(ykc.E(null));
            arrayList.add(ykc.v(wi6.M0(2131743465, null)));
            zh3 zh3Var = new zh3(g64Var, (byte) 8);
            int i3 = e64.b;
            ykc M = ykc.M(e64.class);
            M.d = 2;
            M.H = zh3Var;
            if (!g64Var.e) {
                if (g64Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            M.A = i;
            arrayList.add(M);
            arrayList.add(ykc.E(wi6.M0(2131743464, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        uk5 uk5Var = (uk5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jmc jmcVar = (jmc) obj2;
        arrayList.add(ykc.k(uk5Var.P1));
        arrayList.add(fa4.i(wi6.M0(2131750823, null), wi6.M0(2131750824, null), 2131232186));
        arrayList.add(fa4.i(wi6.M0(2131750821, null), bm.H2(bm.R2(wi6.M0(2131750822, null), -1, 0, new nz3(uk5Var, (byte) 11), null), true), 2131232086));
        arrayList.add(fa4.i(wi6.M0(2131750819, null), wi6.M0(2131750820, null), 2131231919));
        arrayList.add(fa4.i(wi6.M0(2131750817, null), wi6.M0(2131750818, null), 2131231821));
        arrayList.add(ykc.F(bm.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ykc j;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i4;
        int i5;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int i6;
        int i7;
        int i8;
        nx1 nx1Var = null;
        String str = null;
        boolean z11 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                qa2 qa2Var = (qa2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                jmc jmcVar = (jmc) obj2;
                ArrayList arrayList2 = qa2Var.G;
                kxb kxbVar = qa2Var.e;
                if (kxbVar != null && qa2Var.f != null) {
                    arrayList.add(ykc.j(1, kxbVar));
                    arrayList.add(ykc.l(2, qa2Var.f));
                    int i10 = qa2Var.Z;
                    if (i10 == 1 || i10 == 0 || qa2Var.a) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            View view = (View) arrayList2.get(i11);
                            if (((Boolean) qa2Var.H.get(i11)).booleanValue()) {
                                j = ykc.l(i11 + 100, view);
                            } else {
                                j = ykc.j(i11 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                eb2 eb2Var = (eb2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    j41.b0(eb2Var).g0(tL_error, false);
                }
                bm.F2(eb2Var.l0);
                bm.F2(eb2Var.i0);
                bm.F2(eb2Var.k0);
                return;
            case 2:
                hh2 hh2Var = (hh2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    hh2Var.getMessagesController().b4(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                bm.h3(new kh2((ji2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                ni2 ni2Var = (ni2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                jmc jmcVar2 = (jmc) obj2;
                jmcVar2.G = true;
                arrayList3.add(ykc.l(-5, ni2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = ni2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(ykc.v(wi6.M0(2131745143, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(ykc.f(wi6.M0(2131745140, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(ykc.f(wi6.M0(2131745139, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(ykc.f(wi6.M0(2131745141, null), wi6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(ykc.E(null));
                    }
                    jmcVar2.V();
                    arrayList3.add(ykc.v(wi6.M0(2131752794, null)));
                    ykc y = ykc.y(-1, wi6.M0(2131752756, null));
                    y.N(ni2Var.W1);
                    arrayList3.add(y);
                    int i12 = ni2.b2;
                    ykc y2 = ykc.y(-2, wi6.M0(2131752751, null));
                    y2.N(!ni2Var.W1);
                    arrayList3.add(y2);
                    jmcVar2.U();
                    arrayList3.add(ykc.E(null));
                    a61 a61Var = ni2Var.Q1;
                    if (a61Var != null) {
                        a61Var.a(arrayList3, jmcVar2, true);
                    }
                    arrayList3.add(ykc.E(wi6.M0(2131752793, null)));
                    return;
                }
                return;
            case 5:
                final wi2 wi2Var = (wi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                jmc jmcVar3 = (jmc) obj2;
                LongSparseArray longSparseArray = wi2Var.O;
                String M0 = wi6.M0(2131752758, null);
                String M02 = wi6.M0(2131752757, null);
                ykc ykcVar = new ykc(2);
                ykcVar.m = M0;
                ykcVar.p = M02;
                ykcVar.n = "tg_superplaceholders_android_2";
                ykcVar.o = "🤖🏝️";
                ykcVar.A = 120;
                arrayList4.add(ykcVar);
                if (wi2Var.N != null) {
                    jmcVar3.V();
                    long j2 = wi2Var.N.id;
                    ykc ykcVar2 = new ykc(13);
                    ykcVar2.y = j2;
                    ykcVar2.N(true);
                    ykcVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            wi2 wi2Var2 = wi2Var;
                            switch (b) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var2.K;
                                    if (tL_businessBotRights.reply && tL_businessBotRights.read_messages && tL_businessBotRights.delete_received_messages && tL_businessBotRights.delete_sent_messages) {
                                        tL_businessBotRights.delete_sent_messages = false;
                                        tL_businessBotRights.delete_received_messages = false;
                                        tL_businessBotRights.read_messages = false;
                                        tL_businessBotRights.reply = false;
                                    } else {
                                        tL_businessBotRights.delete_sent_messages = true;
                                        tL_businessBotRights.delete_received_messages = true;
                                        tL_businessBotRights.read_messages = true;
                                        tL_businessBotRights.reply = true;
                                    }
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(ykcVar2);
                    jmcVar3.U();
                    z = true;
                } else {
                    jmcVar3.V();
                    arrayList4.add(ykc.k(wi2Var.e));
                    longSparseArray.clear();
                    int i13 = 0;
                    boolean z12 = false;
                    while (i13 < wi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) wi2Var.d.d.get(i13);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                i3 = i13;
                                long j3 = user.id;
                                String str2 = wi2Var.E;
                                z3 = z13;
                                ykc ykcVar3 = new ykc(13);
                                ykcVar3.y = j3;
                                ykcVar3.o = str2;
                                arrayList4.add(ykcVar3);
                                longSparseArray.put(user.id, user);
                                z12 = z3;
                                i13 = i3 + 1;
                                z11 = z3;
                            }
                        }
                        z3 = z11;
                        i3 = i13;
                        i13 = i3 + 1;
                        z11 = z3;
                    }
                    z = z11;
                    for (int i14 = 0; i14 < wi2Var.d.e.size(); i14++) {
                        TLObject tLObject2 = (TLObject) wi2Var.d.e.get(i14);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = wi2Var.E;
                                ykc ykcVar4 = new ykc(13);
                                ykcVar4.y = j4;
                                ykcVar4.o = str3;
                                arrayList4.add(ykcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(wi2Var.f.getText().toString()) || wi2Var.d.e() || wi2Var.y)) {
                        arrayList4.add(ykc.k(wi2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = wi2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    jmcVar3.U();
                }
                arrayList4.add(ykc.E(wi6.M0(2131752790, null)));
                jmcVar3.V();
                ykc v = ykc.v(wi6.M0(2131752794, null));
                if (wi2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                ykc y3 = ykc.y(-1, wi6.M0(2131752756, null));
                y3.N(wi2Var.J);
                if (wi2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                ykc y4 = ykc.y(-2, wi6.M0(2131752751, null));
                y4.N(!wi2Var.J);
                if (wi2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                jmcVar3.U();
                arrayList4.add(ykc.E(null));
                a61 a61Var2 = wi2Var.w;
                if (wi2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                a61Var2.a(arrayList4, jmcVar3, z7);
                arrayList4.add(ykc.E(wi6.M0(2131752793, null)));
                if (wi2Var.N != null) {
                    jmcVar3.V();
                    arrayList4.add(ykc.v(wi6.M0(2131752783, null)));
                    String M03 = wi6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    ykc o = ykc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.N(z8);
                    o.f = !wi2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wi2 wi2Var2 = wi2Var;
                            switch (b2) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (tL_businessBotRights3.reply && tL_businessBotRights3.read_messages && tL_businessBotRights3.delete_received_messages && tL_businessBotRights3.delete_sent_messages) {
                                        tL_businessBotRights3.delete_sent_messages = false;
                                        tL_businessBotRights3.delete_received_messages = false;
                                        tL_businessBotRights3.read_messages = false;
                                        tL_businessBotRights3.reply = false;
                                    } else {
                                        tL_businessBotRights3.delete_sent_messages = true;
                                        tL_businessBotRights3.delete_received_messages = true;
                                        tL_businessBotRights3.read_messages = true;
                                        tL_businessBotRights3.reply = true;
                                    }
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (wi2Var.Q) {
                        ykc A = ykc.A(-5, wi6.M0(2131752772, null));
                        A.N(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        ykc A2 = ykc.A(-6, wi6.M0(2131752771, null));
                        A2.N(wi2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        ykc A3 = ykc.A(-7, wi6.M0(2131752773, null));
                        A3.N(wi2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        ykc A4 = ykc.A(-8, wi6.M0(2131752774, null));
                        A4.N(wi2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        ykc A5 = ykc.A(-9, wi6.M0(2131752775, null));
                        A5.N(wi2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = wi6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    ykc o2 = ykc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.N(z9);
                    o2.f = !wi2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wi2 wi2Var2 = wi2Var;
                            switch (b2) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (wi2Var.R) {
                        ykc A6 = ykc.A(-11, wi6.M0(2131752768, null));
                        A6.N(wi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        ykc A7 = ykc.A(-12, wi6.M0(2131752769, null));
                        A7.N(wi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        ykc A8 = ykc.A(-13, wi6.M0(2131752767, null));
                        A8.N(wi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        ykc A9 = ykc.A(-14, wi6.M0(2131752765, null));
                        A9.N(wi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = wi6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = wi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    ykc o3 = ykc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = wi2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.N(z10);
                    o3.f = !wi2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wi2 wi2Var2 = wi2Var;
                            switch (b2) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (wi2Var.S) {
                        ykc A10 = ykc.A(-16, wi6.M0(2131752777, null));
                        A10.N(wi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        ykc A11 = ykc.A(-17, wi6.M0(2131752781, null));
                        A11.N(wi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        ykc A12 = ykc.A(-18, wi6.M0(2131752780, null));
                        A12.N(wi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        ykc A13 = ykc.A(-19, wi6.M0(2131752779, null));
                        A13.N(wi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        ykc A14 = ykc.A(-20, wi6.M0(2131752778, null));
                        A14.N(wi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    ykc o4 = ykc.o(-21, wi6.M0(2131752764, null), "");
                    o4.N(wi2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wi2 wi2Var2 = wi2Var;
                            switch (b2) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.reply && tL_businessBotRights32.read_messages && tL_businessBotRights32.delete_received_messages && tL_businessBotRights32.delete_sent_messages) {
                                        tL_businessBotRights32.delete_sent_messages = false;
                                        tL_businessBotRights32.delete_received_messages = false;
                                        tL_businessBotRights32.read_messages = false;
                                        tL_businessBotRights32.reply = false;
                                    } else {
                                        tL_businessBotRights32.delete_sent_messages = true;
                                        tL_businessBotRights32.delete_received_messages = true;
                                        tL_businessBotRights32.read_messages = true;
                                        tL_businessBotRights32.reply = true;
                                    }
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.g3.O(true);
                                        wi2Var2.a0(true);
                                        return;
                                    }
                                    wi2Var2.Z(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.g3.O(true);
                                    wi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    jmcVar3.U();
                    arrayList4.add(ykc.D(-4, null));
                    arrayList4.add(ykc.D(-5, null));
                    arrayList4.add(ykc.D(-6, null));
                    arrayList4.add(ykc.D(-7, null));
                    return;
                }
                return;
            case 6:
                ((xq4) this.b).k0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                tp2 tp2Var = (tp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                jmc jmcVar4 = (jmc) obj2;
                arrayList5.add(ykc.G(0, bm.M(12.0f)));
                arrayList5.add(ykc.j(1, tp2Var.Q1));
                arrayList5.add(ykc.G(2, bm.M(12.0f)));
                arrayList5.add(ykc.u(3, wi6.M0(2131751903, null)));
                tp2Var.T1 = arrayList5.size();
                String M06 = wi6.M0(2131751902, null);
                boolean z15 = tp2Var.S1;
                if (z15) {
                    i4 = 2131751901;
                } else {
                    i4 = 2131751900;
                }
                ykc z16 = ykc.z(151, M06, wi6.M0(i4, null));
                z16.N(!tp2Var.P1);
                arrayList5.add(z16);
                String M07 = wi6.M0(2131751906, null);
                if (z15) {
                    i5 = 2131751905;
                } else {
                    i5 = 2131751904;
                }
                ykc z17 = ykc.z(150, M07, wi6.M0(i5, null));
                z17.N(tp2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(ykc.D(6, wi6.M0(2131751907, null)));
                return;
            case 8:
                jmc jmcVar5 = (jmc) obj2;
                ((ArrayList) obj).add(ykc.j(0, ((hq2) this.b).O1));
                return;
            case 9:
                jmc jmcVar6 = (jmc) obj2;
                ((rq2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                qw2 qw2Var = (qw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                jmc jmcVar7 = (jmc) obj2;
                TLRPC.User Z1 = qw2Var.getMessagesController().Z1(Long.valueOf(qw2Var.I));
                arrayList6.add(ykc.k(qw2Var.W));
                arrayList6.add(ykc.k(qw2Var.b));
                arrayList6.add(ykc.k(qw2Var.c));
                if (TextUtils.isEmpty(qw2Var.b0())) {
                    arrayList6.add(ykc.E(bm.K2(bm.W2(wi6.M0(2131748071, null)), moc.k(Z1, true), "%1$s")));
                } else if (qw2Var.L) {
                    arrayList6.add(ykc.E(bm.W2(wi6.a0("MobileVisibleInfo", null, 2131748070, moc.k(Z1, true)))));
                } else {
                    arrayList6.add(ykc.E(null));
                }
                if (qw2Var.J && qw2Var.L) {
                    ykc i15 = ykc.i(2, wi6.M0(2131754440, null));
                    i15.N(qw2Var.Y);
                    arrayList6.add(i15);
                    arrayList6.add(ykc.E(wi6.a0(null, null, 2131754439, moc.k(Z1, true))));
                }
                arrayList6.add(ykc.k(qw2Var.d));
                arrayList6.add(ykc.E(wi6.M0(2131754387, null)));
                if (!qw2Var.J) {
                    TLRPC.UserFull a2 = qw2Var.getMessagesController().a2(qw2Var.I);
                    if (a2 != null && a2.birthday == null) {
                        arrayList6.add(ykc.k(qw2Var.G));
                    }
                    arrayList6.add(ykc.k(qw2Var.y));
                    arrayList6.add(ykc.k(qw2Var.E));
                    if (Z1 != null && (userProfilePhoto = Z1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(ykc.k(qw2Var.F));
                    }
                    arrayList6.add(ykc.E(null));
                    ykc e = ykc.e(1, wi6.M0(2131751508, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(ykc.E(null));
                if (qw2Var.Z) {
                    bm.g3(new gw2(qw2Var, Z1, (byte) 0));
                    qw2Var.Z = false;
                    bm.h3(new ew2(qw2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((fz2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                bz2 bz2Var = (bz2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                cqc cqcVar = (cqc) obj2;
                fz2 fz2Var = bz2Var.a;
                dz2 dz2Var = fz2Var.l;
                if (dz2Var != null) {
                    String join = TextUtils.join("", fz2Var.o);
                    if (cqcVar != null) {
                        nx1Var = new nx1(bz2Var, cqcVar, (byte) 13);
                    }
                    dz2Var.i(charSequence, join, nx1Var);
                    if (cqcVar == null) {
                        fz2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                f13 f13Var = (f13) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                jmc jmcVar8 = (jmc) obj2;
                ArrayList arrayList8 = f13Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = bm.M(13.0f) + ((bm.q.y - a.getCurrentActionBarHeight()) - bm.M(68.0f));
                    int M2 = bm.M(88.0f) + f13Var.c2;
                    arrayList7.add(ykc.G(0, M2));
                    int i16 = M - M2;
                    int size = arrayList8.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj3 = arrayList8.get(i17);
                        i17++;
                        for (TLRPC.TL_help_country tL_help_country : (List) f13Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(f13Var.T1) || pda.X0(tL_help_country, bm.M3(f13Var.T1).toLowerCase())) {
                                i16 -= bm.M(44.0f);
                                boolean containsKey = f13Var.a2.containsKey(tL_help_country.iso2);
                                int i18 = e13.b;
                                ykc M3 = ykc.M(e13.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(ykc.G(1, Math.max(0, i16)));
                    return;
                }
                return;
            case 14:
                y33 y33Var = (y33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                jmc jmcVar9 = (jmc) obj2;
                arrayList9.add(ykc.k(y33Var.O1));
                arrayList9.add(ykc.E(null));
                ArrayList arrayList10 = y33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(ykc.v(wi6.M0(2131749161, null)));
                    while (i9 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i9);
                        l.getClass();
                        TLRPC.User Z12 = pk7.u1(y33Var.a).Z1(l);
                        if (Z12 != null) {
                            int i19 = zda.b;
                            ykc M4 = ykc.M(zda.class);
                            M4.H = Z12;
                            M4.N(y33Var.S1.contains(l));
                            arrayList9.add(M4);
                            i9++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                n43 n43Var = (n43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                jmc jmcVar10 = (jmc) obj2;
                u1 u1Var = n43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = n43Var.getContext();
                    k0c k0cVar = n43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624328, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, n6f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    textView.setText(wi6.a0(null, null, 2131743915, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    r1c.X(textView, p0c.A6, k0cVar);
                    u1Var3.addView(textView, n6f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    r1c.X(textView2, p0c.d5, k0cVar);
                    textView2.setText(wi6.a0(null, null, 2131742709, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, n6f.t(-2, -2, 1, 28, 0, 28, 17));
                    n43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(ykc.k(u1Var2));
                arrayList11.add(ykc.E(null));
                arrayList11.add(ykc.v(wi6.M0(2131742904, null)));
                String str4 = n43Var.S1;
                String M08 = wi6.M0(2131742905, null);
                int i20 = m43.b;
                ykc M5 = ykc.M(m43.class);
                M5.m = str4;
                M5.o = M08;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = n43Var.U1;
                String M09 = wi6.M0(2131742906, null);
                ykc M6 = ykc.M(m43.class);
                M6.m = spannableStringBuilder;
                M6.o = M09;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                if (n43Var.W1) {
                    if (n43Var.O1) {
                        i6 = 2131742901;
                    } else {
                        i6 = 2131742902;
                    }
                    str = wi6.M0(i6, null);
                }
                arrayList11.add(ykc.E(str));
                return;
            case 16:
                i73 i73Var = (i73) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    nu9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new h73(i73Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                om3 om3Var = (om3) this.b;
                Long l2 = (Long) obj2;
                om3Var.R1 = (Long) obj;
                om3Var.r5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final fn3 fn3Var = (fn3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                jmc jmcVar11 = (jmc) obj2;
                int i21 = fn3Var.Q;
                zh3 zh3Var = fn3Var.k0;
                en3 en3Var = fn3Var.T;
                ArrayList arrayList13 = fn3Var.W;
                boolean z18 = fn3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(fn3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(fn3Var.U);
                    arrayList14.addAll(fn3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = wi6.M0(2131745412, null);
                            if (fn3Var.Y) {
                                i8 = 2131744924;
                            } else {
                                i8 = 2131744923;
                            }
                            arrayList12.add(ykc.t(M010, wi6.M0(i8, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    fn3 fn3Var2 = fn3Var;
                                    switch (b2) {
                                        case 0:
                                            fn3Var2.Y = !fn3Var2.Y;
                                            fn3Var2.O(true);
                                            return;
                                        default:
                                            fn3Var2.X = !fn3Var2.X;
                                            fn3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(ykc.s(wi6.M0(2131745412, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!fn3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i22 = 0; i22 < size2; i22++) {
                            ykc x = ykc.x((TLObject) arrayList14.get(i22));
                            x.u = true;
                            x.I = zh3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(ykc.s(wi6.M0(2131745346, null)));
                        int size3 = arrayList13.size();
                        while (i9 < size3) {
                            Object obj4 = arrayList13.get(i9);
                            i9++;
                            ykc ykcVar5 = new ykc(33);
                            ykcVar5.H = (fc7) obj4;
                            arrayList12.add(ykcVar5);
                        }
                        if (fn3Var.e0) {
                            arrayList12.add(ykc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = uz6.e0(i21).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                        TLRPC.User Z13 = pk7.u1(i21).Z1(Long.valueOf(qi3.n(((TLRPC.TL_topPeer) arrayList15.get(i23)).peer)));
                        if (Z13 != null && Z13.bot) {
                            arrayList16.add(Z13);
                        }
                    }
                }
                fn3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = wi6.M0(2131745410, null);
                        if (fn3Var.X) {
                            i7 = 2131744924;
                        } else {
                            i7 = 2131744923;
                        }
                        arrayList12.add(ykc.t(M011, wi6.M0(i7, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                fn3 fn3Var2 = fn3Var;
                                switch (b2) {
                                    case 0:
                                        fn3Var2.Y = !fn3Var2.Y;
                                        fn3Var2.O(true);
                                        return;
                                    default:
                                        fn3Var2.X = !fn3Var2.X;
                                        fn3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(ykc.s(wi6.M0(2131745410, null)));
                    }
                    for (int i24 = 0; i24 < arrayList16.size() && (i24 < 5 || fn3Var.X); i24++) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i24);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            ykc x2 = ykc.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = zh3Var;
                            arrayList12.add(x2);
                        }
                    }
                }
                hashSet.clear();
                fn3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = en3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(ykc.s(wi6.M0(2131745409, null)));
                    }
                    int i25 = 0;
                    while (i9 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i9);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            ykc x3 = ykc.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = zh3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i9++;
                    }
                    if (en3Var.c || !en3Var.e) {
                        arrayList12.add(ykc.p(29));
                        arrayList12.add(ykc.p(29));
                        arrayList12.add(ykc.p(29));
                    }
                    i9 = i25;
                } else if (en3Var.c || !en3Var.e) {
                    if (!z18) {
                        arrayList12.add(ykc.p(30));
                    }
                    arrayList12.add(ykc.p(29));
                    arrayList12.add(ykc.p(29));
                    arrayList12.add(ykc.p(29));
                    arrayList12.add(ykc.p(29));
                }
                if (i9 != 0) {
                    arrayList12.add(ykc.E(fn3Var.Z));
                    return;
                }
                return;
            case 20:
                b(obj, obj2);
                return;
            case 21:
                c(obj, obj2);
                return;
            case 22:
                jz3 jz3Var = (jz3) this.b;
                String str5 = (String) obj;
                b04 b04Var = jz3Var.r;
                b04Var.h1 = str5;
                b04Var.i1 = ((Integer) obj2).intValue();
                jz3Var.c.G(str5);
                return;
            case 23:
                d(obj, obj2);
                return;
            case 24:
                e(obj, obj2);
                return;
            case 25:
                f(obj, obj2);
                return;
            case 26:
                g(obj, obj2);
                return;
            case 27:
                h(obj, obj2);
                return;
            case 28:
                i(obj, obj2);
                return;
            default:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.W0;
                fragmentContextView.A0 = !((Boolean) obj2).booleanValue();
                MediaController y5 = MediaController.y();
                boolean z19 = fragmentContextView.W;
                x7 x7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                y5.k0(z19, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
