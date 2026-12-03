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
public final class ba2 implements iic {
    public final byte a;
    public final Object b;

    public ba2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        ag7 ag7Var;
        int i2;
        final t2a t2aVar = (t2a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        ArrayList arrayList2 = t2aVar.S;
        ArrayList arrayList3 = t2aVar.Y;
        int i3 = t2aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(t2aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = of6.M0(2131745454, null);
                    if (t2aVar.X) {
                        i2 = 2131745055;
                    } else {
                        i2 = 2131745054;
                    }
                    arrayList.add(bec.t(M0, of6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            t2a t2aVar2 = t2aVar;
                            switch (b) {
                                case 0:
                                    t2aVar2.X = !t2aVar2.X;
                                    t2aVar2.O(true);
                                    if (t2aVar2.X) {
                                        ol.u1(t2aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    t2aVar2.W = !t2aVar2.W;
                                    t2aVar2.O(true);
                                    if (t2aVar2.W) {
                                        ol.u1(t2aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(bec.s(of6.M0(2131745454, null)));
                }
                int size = arrayList3.size();
                if (!t2aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    bec x = bec.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = yg7.s1(i3).O4;
            if (hashMap == null) {
                ag7Var = null;
            } else {
                ag7Var = (ag7) hashMap.get(0L);
            }
            if (ag7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = ag7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = yg7.s1(i3).M0(Long.valueOf(chat.id));
                        if (ne2.r0(chat) && (M02 == null || ne2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(bec.s(of6.M0(2131745426, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(bec.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(bec.p(30));
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            arrayList.add(bec.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = t2aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = yg7.s1(i3).M0(Long.valueOf(chat2.id));
            if (ne2.r0(chat2) && (M03 == null || ne2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = t2aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = yg7.s1(i3).M0(Long.valueOf(chat3.id));
            if (ne2.r0(chat3) && (M04 == null || ne2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = t2aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = yg7.s1(i3).M0(Long.valueOf(chat4.id));
            if (ne2.r0(chat4) && (M05 == null || ne2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = of6.M0(2131745529, null);
                if (t2aVar.W) {
                    i = 2131745055;
                } else {
                    i = 2131745054;
                }
                arrayList.add(bec.t(M06, of6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        t2a t2aVar2 = t2aVar;
                        switch (b) {
                            case 0:
                                t2aVar2.X = !t2aVar2.X;
                                t2aVar2.O(true);
                                if (t2aVar2.X) {
                                    ol.u1(t2aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                t2aVar2.W = !t2aVar2.W;
                                t2aVar2.O(true);
                                if (t2aVar2.W) {
                                    ol.u1(t2aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(bec.s(of6.M0(2131745529, null)));
            }
            int size7 = arrayList6.size();
            if (!t2aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(bec.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(bec.s(of6.M0(2131745471, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                bec becVar = new bec(33);
                becVar.H = (s87) obj8;
                arrayList.add(becVar);
            }
            if (t2aVar.b0) {
                arrayList.add(bec.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        r2a r2aVar = (r2a) ((qn3) this.b);
        rl3 rl3Var = r2aVar.J0;
        ol.u1(rl3Var.getParentActivity().getCurrentFocus());
        by5 L = by5.L(rl3Var, (k09) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            by5 M = L.M();
            M.b(2131231246, of6.M0(2131753741, null), new wo1(L, (byte) 11), false);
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
            L.b(2131232096, of6.M0(2131744891, null), new z10(L, M, (byte) 11), false);
        }
        L.b(2131232193, of6.M0(2131754939, null), new uu8(r2aVar, rl3Var, r2aVar.K0, L, (byte) 14), false);
        L.b(2131232076, of6.M0(2131745948, null), new uu8(r2aVar, rl3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232095, of6.M0(2131746034, null), new hs9(r2aVar, rl3Var, L, (byte) 10), false);
        if (of6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        L.Y(i);
        L.j0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        ry3 ry3Var = (ry3) this.b;
        String str = (String) obj;
        cz3 cz3Var = ry3Var.s;
        cz3Var.h1 = str;
        cz3Var.i1 = ((Integer) obj2).intValue();
        ry3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        r44 r44Var = (r44) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        a44 a44Var = r44Var.S1;
        if (a44Var != null && (a44Var.getDrawable() instanceof ct2)) {
            ct2 ct2Var = (ct2) r44Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            dt2 dt2Var = ct2Var.c;
            if (dt2Var.a != intValue) {
                dt2 dt2Var2 = ct2Var.g;
                if (dt2Var2 != null) {
                    ct2Var.c = dt2Var2;
                    dt2Var = dt2Var2;
                }
                if (dt2Var.a != intValue) {
                    dt2Var = new dt2(intValue, dt2Var.b ? 1 : 0);
                }
                ct2Var.g = dt2Var;
                tm tmVar = ct2Var.e;
                if (tmVar != null) {
                    tmVar.e(true, 0.0f);
                }
            }
            dt2 dt2Var3 = ct2Var.d;
            if (dt2Var3.a != intValue2) {
                dt2 dt2Var4 = ct2Var.h;
                if (dt2Var4 != null) {
                    ct2Var.d = dt2Var4;
                    dt2Var3 = dt2Var4;
                }
                if (dt2Var3.a != intValue2) {
                    dt2Var3 = new dt2(intValue2, dt2Var3.b ? 1 : 0);
                }
                ct2Var.h = dt2Var3;
                tm tmVar2 = ct2Var.f;
                if (tmVar2 != null) {
                    tmVar2.e(true, 0.0f);
                }
            }
            ct2Var.invalidateSelf();
            String str2 = (String) r44Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                sx3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) et2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) et2.a.get(num2.intValue());
                }
                sb.append(str3);
                sx3.j.put(str2, sb.toString());
            }
            sx3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        r34 r34Var = (r34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        ArrayList arrayList2 = r34Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            k34 k34Var = (k34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = k34Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != r34Var.d) {
                    z = false;
                }
                int i2 = t34.b;
                bec L = bec.L(t34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = k34Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != r34Var.d) {
                        z = false;
                    }
                    arrayList.add(t34.i(stickerSetCovered, k34Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        m44 m44Var = (m44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = m44Var.F;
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
                if (tL_messages_stickerSet.set.id != m44Var.d) {
                    z2 = false;
                }
                int i2 = t34.b;
                bec L = bec.L(t34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z2;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = m44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            k34 k34Var = (k34) obj4;
            TLRPC.StickerSet stickerSet = k34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = k34Var.a;
                if (stickerSet.id == m44Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(t34.i(stickerSetCovered, k34Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        k54 k54Var = (k54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        String M0 = of6.M0(2131743630, null);
        int i = 2;
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.k = 2131624296;
        arrayList.add(becVar);
        bec i2 = bec.i(1, of6.M0(2131743633, null));
        i2.M(k54Var.c);
        arrayList.add(i2);
        if (k54Var.c) {
            arrayList.add(bec.D(null));
            arrayList.add(bec.v(of6.M0(2131743629, null)));
            wl3 wl3Var = new wl3(k54Var, (byte) 7);
            int i3 = i54.b;
            bec L = bec.L(i54.class);
            L.d = 2;
            L.H = wl3Var;
            if (!k54Var.e) {
                if (k54Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            L.A = i;
            arrayList.add(L);
            arrayList.add(bec.D(of6.M0(2131743628, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        qh5 qh5Var = (qh5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        kfc kfcVar = (kfc) obj2;
        arrayList.add(bec.k(qh5Var.P1));
        arrayList.add(k94.i(of6.M0(2131750824, null), of6.M0(2131750825, null), 2131232180));
        arrayList.add(k94.i(of6.M0(2131750822, null), ol.E2(ol.O2(of6.M0(2131750823, null), -1, 0, new xx3(qh5Var, (byte) 13), null), true), 2131232080));
        arrayList.add(k94.i(of6.M0(2131750820, null), of6.M0(2131750821, null), 2131231914));
        arrayList.add(k94.i(of6.M0(2131750818, null), of6.M0(2131750819, null), 2131231816));
        arrayList.add(bec.E(ol.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        bec j;
        int i;
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i3;
        int i4;
        TLRPC.UserProfilePhoto userProfilePhoto;
        int i5;
        int i6;
        int i7;
        ty1 ty1Var = null;
        String str = null;
        boolean z11 = true;
        int i8 = 0;
        switch (this.a) {
            case 0:
                ha2 ha2Var = (ha2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                ArrayList arrayList2 = ha2Var.G;
                tqb tqbVar = ha2Var.e;
                if (tqbVar != null && ha2Var.f != null) {
                    arrayList.add(bec.j(1, tqbVar));
                    arrayList.add(bec.l(2, ha2Var.f));
                    int i9 = ha2Var.Z;
                    if (i9 == 1 || i9 == 0 || ha2Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) ha2Var.H.get(i10)).booleanValue()) {
                                j = bec.l(i10 + 100, view);
                            } else {
                                j = bec.j(i10 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ua2 ua2Var = (ua2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b41.b0(ua2Var).g0(tL_error, false);
                }
                ol.C2(ua2Var.k0);
                ol.C2(ua2Var.h0);
                ol.C2(ua2Var.j0);
                return;
            case 2:
                qg2 qg2Var = (qg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qg2Var.getMessagesController().X3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ol.e3(new sg2((rh2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                th2 th2Var = (th2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                kfc kfcVar2 = (kfc) obj2;
                kfcVar2.G = true;
                arrayList3.add(bec.l(-5, th2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = th2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        cq1.o(2131745274, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(bec.f(of6.M0(2131745271, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(bec.f(of6.M0(2131745270, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(bec.f(of6.M0(2131745272, null), of6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(bec.D(null));
                    }
                    kfcVar2.V();
                    arrayList3.add(bec.v(of6.M0(2131752792, null)));
                    bec y = bec.y(-1, of6.M0(2131752754, null));
                    y.M(th2Var.W1);
                    arrayList3.add(y);
                    int i11 = th2.b2;
                    bec y2 = bec.y(-2, of6.M0(2131752749, null));
                    y2.M(!th2Var.W1);
                    arrayList3.add(y2);
                    kfcVar2.U();
                    arrayList3.add(bec.D(null));
                    s51 s51Var = th2Var.Q1;
                    if (s51Var != null) {
                        s51Var.a(arrayList3, kfcVar2, true);
                    }
                    arrayList3.add(bec.D(of6.M0(2131752791, null)));
                    return;
                }
                return;
            case 5:
                final bi2 bi2Var = (bi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                kfc kfcVar3 = (kfc) obj2;
                LongSparseArray longSparseArray = bi2Var.O;
                String M0 = of6.M0(2131752756, null);
                String M02 = of6.M0(2131752755, null);
                bec becVar = new bec(2);
                becVar.m = M0;
                becVar.p = M02;
                becVar.n = "tg_superplaceholders_android_2";
                becVar.o = "🤖🏝️";
                becVar.A = 120;
                arrayList4.add(becVar);
                if (bi2Var.N != null) {
                    kfcVar3.V();
                    long j2 = bi2Var.N.id;
                    bec becVar2 = new bec(13);
                    becVar2.y = j2;
                    becVar2.M(true);
                    becVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            bi2 bi2Var2 = bi2Var;
                            switch (b) {
                                case 0:
                                    bi2Var2.N = null;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = bi2Var2.K;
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
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = bi2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-14, true, new vh2(bi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = bi2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-17, true, new vh2(bi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = bi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(becVar2);
                    kfcVar3.U();
                    z = true;
                } else {
                    kfcVar3.V();
                    arrayList4.add(bec.k(bi2Var.e));
                    longSparseArray.clear();
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < bi2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) bi2Var.d.d.get(i12);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                long j3 = user.id;
                                z3 = z13;
                                String str2 = bi2Var.E;
                                bec becVar3 = new bec(13);
                                becVar3.y = j3;
                                becVar3.o = str2;
                                arrayList4.add(becVar3);
                                longSparseArray.put(user.id, user);
                                z12 = z3;
                                i12++;
                                z11 = z3;
                            }
                        }
                        z3 = z11;
                        i12++;
                        z11 = z3;
                    }
                    z = z11;
                    for (int i13 = 0; i13 < bi2Var.d.e.size(); i13++) {
                        TLObject tLObject2 = (TLObject) bi2Var.d.e.get(i13);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = bi2Var.E;
                                bec becVar4 = new bec(13);
                                becVar4.y = j4;
                                becVar4.o = str3;
                                arrayList4.add(becVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(bi2Var.f.getText().toString()) || bi2Var.d.e() || bi2Var.y)) {
                        arrayList4.add(bec.k(bi2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = bi2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    kfcVar3.U();
                }
                arrayList4.add(bec.D(of6.M0(2131752788, null)));
                kfcVar3.V();
                bec v = bec.v(of6.M0(2131752792, null));
                if (bi2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                bec y3 = bec.y(-1, of6.M0(2131752754, null));
                y3.M(bi2Var.J);
                if (bi2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                bec y4 = bec.y(-2, of6.M0(2131752749, null));
                y4.M(!bi2Var.J);
                if (bi2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                kfcVar3.U();
                arrayList4.add(bec.D(null));
                s51 s51Var2 = bi2Var.w;
                if (bi2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                s51Var2.a(arrayList4, kfcVar3, z7);
                arrayList4.add(bec.D(of6.M0(2131752791, null)));
                if (bi2Var.N != null) {
                    kfcVar3.V();
                    arrayList4.add(bec.v(of6.M0(2131752781, null)));
                    String M03 = of6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = bi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    bec o = bec.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = bi2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.M(z8);
                    o.f = !bi2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            bi2 bi2Var2 = bi2Var;
                            switch (b2) {
                                case 0:
                                    bi2Var2.N = null;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = bi2Var2.K;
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
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-14, true, new vh2(bi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bi2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-17, true, new vh2(bi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = bi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (bi2Var.Q) {
                        bec A = bec.A(-5, of6.M0(2131752770, null));
                        A.M(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        bec A2 = bec.A(-6, of6.M0(2131752769, null));
                        A2.M(bi2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        bec A3 = bec.A(-7, of6.M0(2131752771, null));
                        A3.M(bi2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        bec A4 = bec.A(-8, of6.M0(2131752772, null));
                        A4.M(bi2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        bec A5 = bec.A(-9, of6.M0(2131752773, null));
                        A5.M(bi2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = of6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = bi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    bec o2 = bec.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = bi2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.M(z9);
                    o2.f = !bi2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            bi2 bi2Var2 = bi2Var;
                            switch (b2) {
                                case 0:
                                    bi2Var2.N = null;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bi2Var2.K;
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
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-14, true, new vh2(bi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-17, true, new vh2(bi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = bi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (bi2Var.R) {
                        bec A6 = bec.A(-11, of6.M0(2131752766, null));
                        A6.M(bi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        bec A7 = bec.A(-12, of6.M0(2131752767, null));
                        A7.M(bi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        bec A8 = bec.A(-13, of6.M0(2131752765, null));
                        A8.M(bi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        bec A9 = bec.A(-14, of6.M0(2131752763, null));
                        A9.M(bi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = of6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = bi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    bec o3 = bec.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = bi2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.M(z10);
                    o3.f = !bi2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            bi2 bi2Var2 = bi2Var;
                            switch (b2) {
                                case 0:
                                    bi2Var2.N = null;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bi2Var2.K;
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
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-14, true, new vh2(bi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-17, true, new vh2(bi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = bi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (bi2Var.S) {
                        bec A10 = bec.A(-16, of6.M0(2131752775, null));
                        A10.M(bi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        bec A11 = bec.A(-17, of6.M0(2131752779, null));
                        A11.M(bi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        bec A12 = bec.A(-18, of6.M0(2131752778, null));
                        A12.M(bi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        bec A13 = bec.A(-19, of6.M0(2131752777, null));
                        A13.M(bi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        bec A14 = bec.A(-20, of6.M0(2131752776, null));
                        A14.M(bi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    bec o4 = bec.o(-21, of6.M0(2131752762, null), "");
                    o4.M(bi2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            bi2 bi2Var2 = bi2Var;
                            switch (b2) {
                                case 0:
                                    bi2Var2.N = null;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = bi2Var2.K;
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
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = bi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-14, true, new vh2(bi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = bi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        bi2Var2.c.g3.O(true);
                                        bi2Var2.a0(true);
                                        return;
                                    }
                                    bi2Var2.Z(-17, true, new vh2(bi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = bi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    bi2Var2.c.g3.O(true);
                                    bi2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    kfcVar3.U();
                    arrayList4.add(bec.C(-4, null));
                    arrayList4.add(bec.C(-5, null));
                    arrayList4.add(bec.C(-6, null));
                    arrayList4.add(bec.C(-7, null));
                    return;
                }
                return;
            case 6:
                ((sp4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                zo2 zo2Var = (zo2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                kfc kfcVar4 = (kfc) obj2;
                arrayList5.add(bec.F(0, ol.M(12.0f)));
                arrayList5.add(bec.j(1, zo2Var.Q1));
                arrayList5.add(bec.F(2, ol.M(12.0f)));
                arrayList5.add(bec.u(3, of6.M0(2131751904, null)));
                zo2Var.T1 = arrayList5.size();
                String M06 = of6.M0(2131751903, null);
                boolean z15 = zo2Var.S1;
                if (z15) {
                    i3 = 2131751902;
                } else {
                    i3 = 2131751901;
                }
                bec z16 = bec.z(151, M06, of6.M0(i3, null));
                z16.M(!zo2Var.P1);
                arrayList5.add(z16);
                String M07 = of6.M0(2131751907, null);
                if (z15) {
                    i4 = 2131751906;
                } else {
                    i4 = 2131751905;
                }
                bec z17 = bec.z(150, M07, of6.M0(i4, null));
                z17.M(zo2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(bec.C(6, of6.M0(2131751908, null)));
                return;
            case 8:
                kfc kfcVar5 = (kfc) obj2;
                ((ArrayList) obj).add(bec.j(0, ((op2) this.b).O1));
                return;
            case 9:
                kfc kfcVar6 = (kfc) obj2;
                ((yp2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                yv2 yv2Var = (yv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                kfc kfcVar7 = (kfc) obj2;
                TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
                arrayList6.add(bec.k(yv2Var.W));
                arrayList6.add(bec.k(yv2Var.b));
                arrayList6.add(bec.k(yv2Var.c));
                if (TextUtils.isEmpty(yv2Var.b0())) {
                    arrayList6.add(bec.D(ol.H2(ol.T2(of6.M0(2131748152, null)), lhc.k(X1, true), "%1$s")));
                } else if (yv2Var.L) {
                    arrayList6.add(bec.D(ol.T2(of6.a0("MobileVisibleInfo", null, 2131748151, lhc.k(X1, true)))));
                } else {
                    arrayList6.add(bec.D(null));
                }
                if (yv2Var.J && yv2Var.L) {
                    bec i14 = bec.i(2, of6.M0(2131754440, null));
                    i14.M(yv2Var.Y);
                    arrayList6.add(i14);
                    arrayList6.add(bec.D(of6.a0(null, null, 2131754439, lhc.k(X1, true))));
                }
                arrayList6.add(bec.k(yv2Var.d));
                arrayList6.add(bec.D(of6.M0(2131754387, null)));
                if (!yv2Var.J) {
                    TLRPC.UserFull Y1 = yv2Var.getMessagesController().Y1(yv2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(bec.k(yv2Var.G));
                    }
                    arrayList6.add(bec.k(yv2Var.y));
                    arrayList6.add(bec.k(yv2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(bec.k(yv2Var.F));
                    }
                    arrayList6.add(bec.D(null));
                    bec e = bec.e(1, of6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(bec.D(null));
                if (yv2Var.Z) {
                    ol.d3(new ov2(yv2Var, X1, (byte) 0));
                    yv2Var.Z = false;
                    ol.e3(new mv2(yv2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((oy2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                ky2 ky2Var = (ky2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                pic picVar = (pic) obj2;
                oy2 oy2Var = ky2Var.a;
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    String join = TextUtils.join("", oy2Var.o);
                    if (picVar != null) {
                        ty1Var = new ty1(ky2Var, picVar, (byte) 12);
                    }
                    my2Var.E(charSequence, join, ty1Var);
                    if (picVar == null) {
                        oy2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                o03 o03Var = (o03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                kfc kfcVar8 = (kfc) obj2;
                ArrayList arrayList8 = o03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = ol.M(13.0f) + ((ol.q.y - a.getCurrentActionBarHeight()) - ol.M(68.0f));
                    int M2 = ol.M(88.0f) + o03Var.c2;
                    arrayList7.add(bec.F(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) o03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(o03Var.T1) || d8a.W0(tL_help_country, ol.J3(o03Var.T1).toLowerCase())) {
                                i15 -= ol.M(44.0f);
                                boolean containsKey = o03Var.a2.containsKey(tL_help_country.iso2);
                                int i17 = n03.b;
                                bec L = bec.L(n03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(bec.F(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                g33 g33Var = (g33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                kfc kfcVar9 = (kfc) obj2;
                arrayList9.add(bec.k(g33Var.O1));
                arrayList9.add(bec.D(null));
                ArrayList arrayList10 = g33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    cq1.o(2131749235, null, arrayList9);
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User X12 = yg7.s1(g33Var.a).X1(l);
                        if (X12 != null) {
                            int i18 = n8a.b;
                            bec L2 = bec.L(n8a.class);
                            L2.H = X12;
                            L2.M(g33Var.S1.contains(l));
                            arrayList9.add(L2);
                            i8++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                v33 v33Var = (v33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                kfc kfcVar10 = (kfc) obj2;
                u1 u1Var = v33Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = v33Var.getContext();
                    rtb rtbVar = v33Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, sye.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(ol.o());
                    textView.setText(of6.a0(null, null, 2131744077, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    uub.X(textView, wtb.G6, rtbVar);
                    u1Var3.addView(textView, sye.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    uub.X(textView2, wtb.j5, rtbVar);
                    textView2.setText(of6.a0(null, null, 2131742874, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, sye.t(-2, -2, 1, 28, 0, 28, 17));
                    v33Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(bec.k(u1Var2));
                arrayList11.add(bec.D(null));
                arrayList11.add(bec.v(of6.M0(2131743069, null)));
                String str4 = v33Var.S1;
                String M08 = of6.M0(2131743070, null);
                int i19 = u33.b;
                bec L3 = bec.L(u33.class);
                L3.m = str4;
                L3.o = M08;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = v33Var.U1;
                String M09 = of6.M0(2131743071, null);
                bec L4 = bec.L(u33.class);
                L4.m = spannableStringBuilder;
                L4.o = M09;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                if (v33Var.W1) {
                    if (v33Var.O1) {
                        i5 = 2131743066;
                    } else {
                        i5 = 2131743067;
                    }
                    str = of6.M0(i5, null);
                }
                arrayList11.add(bec.D(str));
                return;
            case 16:
                r63 r63Var = (r63) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    cn9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.c(new q63(r63Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                rl3 rl3Var = (rl3) this.b;
                Long l2 = (Long) obj2;
                rl3Var.R1 = (Long) obj;
                rl3Var.q5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final jm3 jm3Var = (jm3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                kfc kfcVar11 = (kfc) obj2;
                int i20 = jm3Var.Q;
                wl3 wl3Var = jm3Var.k0;
                im3 im3Var = jm3Var.T;
                ArrayList arrayList13 = jm3Var.W;
                boolean z18 = jm3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(jm3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(jm3Var.U);
                    arrayList14.addAll(jm3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = of6.M0(2131745537, null);
                            if (jm3Var.Y) {
                                i7 = 2131745055;
                            } else {
                                i7 = 2131745054;
                            }
                            arrayList12.add(bec.t(M010, of6.M0(i7, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    jm3 jm3Var2 = jm3Var;
                                    switch (b2) {
                                        case 0:
                                            jm3Var2.Y = !jm3Var2.Y;
                                            jm3Var2.O(true);
                                            return;
                                        default:
                                            jm3Var2.X = !jm3Var2.X;
                                            jm3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(bec.s(of6.M0(2131745537, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!jm3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            bec x = bec.x((TLObject) arrayList14.get(i21));
                            x.u = true;
                            x.I = wl3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(bec.s(of6.M0(2131745471, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            bec becVar5 = new bec(33);
                            becVar5.H = (s87) obj4;
                            arrayList12.add(becVar5);
                        }
                        if (jm3Var.e0) {
                            arrayList12.add(bec.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = gw6.d0(i20).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User X13 = yg7.s1(i20).X1(Long.valueOf(uh3.n(((TLRPC.TL_topPeer) arrayList15.get(i22)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                jm3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = of6.M0(2131745535, null);
                        if (jm3Var.X) {
                            i6 = 2131745055;
                        } else {
                            i6 = 2131745054;
                        }
                        arrayList12.add(bec.t(M011, of6.M0(i6, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                jm3 jm3Var2 = jm3Var;
                                switch (b2) {
                                    case 0:
                                        jm3Var2.Y = !jm3Var2.Y;
                                        jm3Var2.O(true);
                                        return;
                                    default:
                                        jm3Var2.X = !jm3Var2.X;
                                        jm3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(bec.s(of6.M0(2131745535, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || jm3Var.X); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            bec x2 = bec.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = wl3Var;
                            arrayList12.add(x2);
                        }
                        i23++;
                    }
                }
                hashSet.clear();
                jm3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = im3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(bec.s(of6.M0(2131745534, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            bec x3 = bec.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = wl3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i8++;
                    }
                    if (im3Var.c || !im3Var.e) {
                        arrayList12.add(bec.p(29));
                        arrayList12.add(bec.p(29));
                        arrayList12.add(bec.p(29));
                    }
                    i8 = i25;
                } else if (im3Var.c || !im3Var.e) {
                    if (!z18) {
                        arrayList12.add(bec.p(30));
                    }
                    arrayList12.add(bec.p(29));
                    arrayList12.add(bec.p(29));
                    arrayList12.add(bec.p(29));
                    arrayList12.add(bec.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(bec.D(jm3Var.Z));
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
                ly3 ly3Var = (ly3) this.b;
                String str5 = (String) obj;
                cz3 cz3Var = ly3Var.r;
                cz3Var.h1 = str5;
                cz3Var.i1 = ((Integer) obj2).intValue();
                ly3Var.c.G(str5);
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
                v7 v7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                y5.n0(z19, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
