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
public final class u82 implements ggc {
    public final byte a;
    public final Object b;

    public u82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        ge7 ge7Var;
        int i2;
        final b1a b1aVar = (b1a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        ArrayList arrayList2 = b1aVar.S;
        ArrayList arrayList3 = b1aVar.Y;
        int i3 = b1aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(b1aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = xd6.M0(2131745459, null);
                    if (b1aVar.X) {
                        i2 = 2131745060;
                    } else {
                        i2 = 2131745059;
                    }
                    arrayList.add(acc.s(M0, xd6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b1a b1aVar2 = b1aVar;
                            switch (b) {
                                case 0:
                                    b1aVar2.X = !b1aVar2.X;
                                    b1aVar2.O(true);
                                    if (b1aVar2.X) {
                                        hl.u1(b1aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    b1aVar2.W = !b1aVar2.W;
                                    b1aVar2.O(true);
                                    if (b1aVar2.W) {
                                        hl.u1(b1aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(acc.r(xd6.M0(2131745459, null)));
                }
                int size = arrayList3.size();
                if (!b1aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    acc w = acc.w((TLObject) arrayList3.get(i5));
                    w.J = true;
                    arrayList.add(w);
                }
            }
            HashMap hashMap = ef7.s1(i3).O4;
            if (hashMap == null) {
                ge7Var = null;
            } else {
                ge7Var = (ge7) hashMap.get(0L);
            }
            if (ge7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = ge7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = ef7.s1(i3).M0(Long.valueOf(chat.id));
                        if (gd2.r0(chat) && (M02 == null || gd2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(acc.r(xd6.M0(2131745431, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(acc.w((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(acc.p(30));
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            arrayList.add(acc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = b1aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = ef7.s1(i3).M0(Long.valueOf(chat2.id));
            if (gd2.r0(chat2) && (M03 == null || gd2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = b1aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = ef7.s1(i3).M0(Long.valueOf(chat3.id));
            if (gd2.r0(chat3) && (M04 == null || gd2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = b1aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = ef7.s1(i3).M0(Long.valueOf(chat4.id));
            if (gd2.r0(chat4) && (M05 == null || gd2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = xd6.M0(2131745534, null);
                if (b1aVar.W) {
                    i = 2131745060;
                } else {
                    i = 2131745059;
                }
                arrayList.add(acc.s(M06, xd6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b1a b1aVar2 = b1aVar;
                        switch (b) {
                            case 0:
                                b1aVar2.X = !b1aVar2.X;
                                b1aVar2.O(true);
                                if (b1aVar2.X) {
                                    hl.u1(b1aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                b1aVar2.W = !b1aVar2.W;
                                b1aVar2.O(true);
                                if (b1aVar2.W) {
                                    hl.u1(b1aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(acc.r(xd6.M0(2131745534, null)));
            }
            int size7 = arrayList6.size();
            if (!b1aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(acc.w((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(acc.r(xd6.M0(2131745476, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                acc accVar = new acc(33);
                accVar.H = (a77) obj8;
                arrayList.add(accVar);
            }
            if (b1aVar.b0) {
                arrayList.add(acc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        z0a z0aVar = (z0a) ((fm3) this.b);
        gk3 gk3Var = z0aVar.J0;
        hl.u1(gk3Var.getParentActivity().getCurrentFocus());
        jw5 L = jw5.L(gk3Var, (qy8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            jw5 M = L.M();
            M.b(2131231246, xd6.M0(2131753741, null), new xn1(L, (byte) 11), false);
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
            L.b(2131232096, xd6.M0(2131744897, null), new b10(L, M, (byte) 11), false);
        }
        L.b(2131232193, xd6.M0(2131754939, null), new at8(z0aVar, gk3Var, z0aVar.K0, L, (byte) 14), false);
        L.b(2131232076, xd6.M0(2131745953, null), new at8(z0aVar, gk3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232095, xd6.M0(2131746039, null), new oq9(z0aVar, gk3Var, L, (byte) 10), false);
        if (xd6.a0) {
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
        ax3 ax3Var = (ax3) this.b;
        String str = (String) obj;
        lx3 lx3Var = ax3Var.s;
        lx3Var.l1 = str;
        lx3Var.m1 = ((Integer) obj2).intValue();
        ax3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        a34 a34Var = (a34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        j24 j24Var = a34Var.S1;
        if (j24Var != null && (j24Var.getDrawable() instanceof rr2)) {
            rr2 rr2Var = (rr2) a34Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            sr2 sr2Var = rr2Var.c;
            if (sr2Var.a != intValue) {
                sr2 sr2Var2 = rr2Var.g;
                if (sr2Var2 != null) {
                    rr2Var.c = sr2Var2;
                    sr2Var = sr2Var2;
                }
                if (sr2Var.a != intValue) {
                    sr2Var = new sr2(intValue, sr2Var.b ? 1 : 0);
                }
                rr2Var.g = sr2Var;
                mm mmVar = rr2Var.e;
                if (mmVar != null) {
                    mmVar.e(true, 0.0f);
                }
            }
            sr2 sr2Var3 = rr2Var.d;
            if (sr2Var3.a != intValue2) {
                sr2 sr2Var4 = rr2Var.h;
                if (sr2Var4 != null) {
                    rr2Var.d = sr2Var4;
                    sr2Var3 = sr2Var4;
                }
                if (sr2Var3.a != intValue2) {
                    sr2Var3 = new sr2(intValue2, sr2Var3.b ? 1 : 0);
                }
                rr2Var.h = sr2Var3;
                mm mmVar2 = rr2Var.f;
                if (mmVar2 != null) {
                    mmVar2.e(true, 0.0f);
                }
            }
            rr2Var.invalidateSelf();
            String str2 = (String) a34Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                bw3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) tr2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) tr2.a.get(num2.intValue());
                }
                sb.append(str3);
                bw3.j.put(str2, sb.toString());
            }
            bw3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        a24 a24Var = (a24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        ArrayList arrayList2 = a24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            t14 t14Var = (t14) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t14Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != a24Var.d) {
                    z = false;
                }
                int i2 = c24.b;
                acc K = acc.K(c24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = t14Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != a24Var.d) {
                        z = false;
                    }
                    arrayList.add(c24.i(stickerSetCovered, t14Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        v24 v24Var = (v24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = v24Var.F;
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
                if (tL_messages_stickerSet.set.id != v24Var.d) {
                    z2 = false;
                }
                int i2 = c24.b;
                acc K = acc.K(c24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z2;
                arrayList.add(K);
            }
        }
        ArrayList arrayList3 = v24Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            t14 t14Var = (t14) obj4;
            TLRPC.StickerSet stickerSet = t14Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = t14Var.a;
                if (stickerSet.id == v24Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(c24.i(stickerSetCovered, t14Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        t34 t34Var = (t34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        String M0 = xd6.M0(2131743636, null);
        int i = 2;
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.k = 2131624296;
        arrayList.add(accVar);
        acc i2 = acc.i(1, xd6.M0(2131743639, null));
        i2.L(t34Var.c);
        arrayList.add(i2);
        if (t34Var.c) {
            arrayList.add(acc.C(null));
            arrayList.add(acc.u(xd6.M0(2131743635, null)));
            lk3 lk3Var = new lk3(t34Var, (byte) 7);
            int i3 = r34.b;
            acc K = acc.K(r34.class);
            K.d = 2;
            K.H = lk3Var;
            if (!t34Var.e) {
                if (t34Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            K.A = i;
            arrayList.add(K);
            arrayList.add(acc.C(xd6.M0(2131743634, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        zf5 zf5Var = (zf5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        jdc jdcVar = (jdc) obj2;
        arrayList.add(acc.k(zf5Var.T1));
        arrayList.add(u74.i(xd6.M0(2131750824, null), xd6.M0(2131750825, null), 2131232180));
        arrayList.add(u74.i(xd6.M0(2131750822, null), hl.E2(hl.O2(xd6.M0(2131750823, null), -1, 0, new xw3(zf5Var, (byte) 11), null), true), 2131232080));
        arrayList.add(u74.i(xd6.M0(2131750820, null), xd6.M0(2131750821, null), 2131231914));
        arrayList.add(u74.i(xd6.M0(2131750818, null), xd6.M0(2131750819, null), 2131231816));
        arrayList.add(acc.D(hl.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        acc j;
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
        ux1 ux1Var = null;
        String str = null;
        boolean z11 = true;
        int i8 = 0;
        switch (this.a) {
            case 0:
                a92 a92Var = (a92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                jdc jdcVar = (jdc) obj2;
                ArrayList arrayList2 = a92Var.G;
                tob tobVar = a92Var.e;
                if (tobVar != null && a92Var.f != null) {
                    arrayList.add(acc.j(1, tobVar));
                    arrayList.add(acc.l(2, a92Var.f));
                    int i9 = a92Var.Z;
                    if (i9 == 1 || i9 == 0 || a92Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) a92Var.H.get(i10)).booleanValue()) {
                                j = acc.l(i10 + 100, view);
                            } else {
                                j = acc.j(i10 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                n92 n92Var = (n92) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(n92Var).g0(tL_error, false);
                }
                hl.C2(n92Var.k0);
                hl.C2(n92Var.h0);
                hl.C2(n92Var.j0);
                return;
            case 2:
                kf2 kf2Var = (kf2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    kf2Var.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                hl.e3(new mf2((lg2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                ng2 ng2Var = (ng2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                jdc jdcVar2 = (jdc) obj2;
                jdcVar2.G = true;
                arrayList3.add(acc.l(-5, ng2Var.V1));
                TL_account.TL_connectedBot tL_connectedBot = ng2Var.S1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        dp1.o(2131745279, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(acc.f(xd6.M0(2131745276, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(acc.f(xd6.M0(2131745275, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(acc.f(xd6.M0(2131745277, null), xd6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(acc.C(null));
                    }
                    jdcVar2.V();
                    arrayList3.add(acc.u(xd6.M0(2131752792, null)));
                    acc x = acc.x(-1, xd6.M0(2131752754, null));
                    x.L(ng2Var.a2);
                    arrayList3.add(x);
                    int i11 = ng2.f2;
                    acc x2 = acc.x(-2, xd6.M0(2131752749, null));
                    x2.L(!ng2Var.a2);
                    arrayList3.add(x2);
                    jdcVar2.U();
                    arrayList3.add(acc.C(null));
                    v41 v41Var = ng2Var.U1;
                    if (v41Var != null) {
                        v41Var.a(arrayList3, jdcVar2, true);
                    }
                    arrayList3.add(acc.C(xd6.M0(2131752791, null)));
                    return;
                }
                return;
            case 5:
                final wg2 wg2Var = (wg2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                jdc jdcVar3 = (jdc) obj2;
                LongSparseArray longSparseArray = wg2Var.O;
                String M0 = xd6.M0(2131752756, null);
                String M02 = xd6.M0(2131752755, null);
                acc accVar = new acc(2);
                accVar.m = M0;
                accVar.p = M02;
                accVar.n = "tg_superplaceholders_android_2";
                accVar.o = "🤖🏝️";
                accVar.A = 120;
                arrayList4.add(accVar);
                if (wg2Var.N != null) {
                    jdcVar3.V();
                    long j2 = wg2Var.N.id;
                    acc accVar2 = new acc(13);
                    accVar2.y = j2;
                    accVar2.L(true);
                    accVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            wg2 wg2Var2 = wg2Var;
                            switch (b) {
                                case 0:
                                    wg2Var2.N = null;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = wg2Var2.K;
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
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = wg2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-14, true, new pg2(wg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wg2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-17, true, new pg2(wg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wg2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(accVar2);
                    jdcVar3.U();
                    z = true;
                } else {
                    jdcVar3.V();
                    arrayList4.add(acc.k(wg2Var.e));
                    longSparseArray.clear();
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < wg2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) wg2Var.d.d.get(i12);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                long j3 = user.id;
                                z3 = z13;
                                String str2 = wg2Var.E;
                                acc accVar3 = new acc(13);
                                accVar3.y = j3;
                                accVar3.o = str2;
                                arrayList4.add(accVar3);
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
                    for (int i13 = 0; i13 < wg2Var.d.e.size(); i13++) {
                        TLObject tLObject2 = (TLObject) wg2Var.d.e.get(i13);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = wg2Var.E;
                                acc accVar4 = new acc(13);
                                accVar4.y = j4;
                                accVar4.o = str3;
                                arrayList4.add(accVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(wg2Var.f.getText().toString()) || wg2Var.d.e() || wg2Var.y)) {
                        arrayList4.add(acc.k(wg2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = wg2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    jdcVar3.U();
                }
                arrayList4.add(acc.C(xd6.M0(2131752788, null)));
                jdcVar3.V();
                acc u = acc.u(xd6.M0(2131752792, null));
                if (wg2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                u.g = z4;
                arrayList4.add(u);
                acc x3 = acc.x(-1, xd6.M0(2131752754, null));
                x3.L(wg2Var.J);
                if (wg2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                x3.g = z5;
                arrayList4.add(x3);
                acc x4 = acc.x(-2, xd6.M0(2131752749, null));
                x4.L(!wg2Var.J);
                if (wg2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                x4.g = z6;
                arrayList4.add(x4);
                jdcVar3.U();
                arrayList4.add(acc.C(null));
                v41 v41Var2 = wg2Var.w;
                if (wg2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                v41Var2.a(arrayList4, jdcVar3, z7);
                arrayList4.add(acc.C(xd6.M0(2131752791, null)));
                if (wg2Var.N != null) {
                    jdcVar3.V();
                    arrayList4.add(acc.u(xd6.M0(2131752781, null)));
                    String M03 = xd6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = wg2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    acc o = acc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = wg2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.L(z8);
                    o.f = !wg2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wg2 wg2Var2 = wg2Var;
                            switch (b2) {
                                case 0:
                                    wg2Var2.N = null;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wg2Var2.K;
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
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-14, true, new pg2(wg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wg2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-17, true, new pg2(wg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wg2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (wg2Var.Q) {
                        acc z15 = acc.z(-5, xd6.M0(2131752770, null));
                        z15.L(z14);
                        z15.g = false;
                        z15.i = z14 ? 1 : 0;
                        arrayList4.add(z15);
                        acc z16 = acc.z(-6, xd6.M0(2131752769, null));
                        z16.L(wg2Var.K.reply);
                        z16.i = z14 ? 1 : 0;
                        arrayList4.add(z16);
                        acc z17 = acc.z(-7, xd6.M0(2131752771, null));
                        z17.L(wg2Var.K.read_messages);
                        z17.i = z14 ? 1 : 0;
                        arrayList4.add(z17);
                        acc z18 = acc.z(-8, xd6.M0(2131752772, null));
                        z18.L(wg2Var.K.delete_sent_messages);
                        z18.i = z14 ? 1 : 0;
                        arrayList4.add(z18);
                        acc z19 = acc.z(-9, xd6.M0(2131752773, null));
                        z19.L(wg2Var.K.delete_received_messages);
                        z19.i = z14 ? 1 : 0;
                        arrayList4.add(z19);
                    }
                    String M04 = xd6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = wg2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    acc o2 = acc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = wg2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.L(z9);
                    o2.f = !wg2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wg2 wg2Var2 = wg2Var;
                            switch (b2) {
                                case 0:
                                    wg2Var2.N = null;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wg2Var2.K;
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
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-14, true, new pg2(wg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-17, true, new pg2(wg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (wg2Var.R) {
                        acc z20 = acc.z(-11, xd6.M0(2131752766, null));
                        z20.L(wg2Var.K.edit_name);
                        z20.i = 1;
                        arrayList4.add(z20);
                        acc z21 = acc.z(-12, xd6.M0(2131752767, null));
                        z21.L(wg2Var.K.edit_bio);
                        z21.i = 1;
                        arrayList4.add(z21);
                        acc z22 = acc.z(-13, xd6.M0(2131752765, null));
                        z22.L(wg2Var.K.edit_profile_photo);
                        z22.i = 1;
                        arrayList4.add(z22);
                        acc z23 = acc.z(-14, xd6.M0(2131752763, null));
                        z23.L(wg2Var.K.edit_username);
                        z23.i = 1;
                        arrayList4.add(z23);
                    }
                    String M05 = xd6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = wg2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    acc o3 = acc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = wg2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.L(z10);
                    o3.f = !wg2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wg2 wg2Var2 = wg2Var;
                            switch (b2) {
                                case 0:
                                    wg2Var2.N = null;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wg2Var2.K;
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
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-14, true, new pg2(wg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-17, true, new pg2(wg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (wg2Var.S) {
                        acc z24 = acc.z(-16, xd6.M0(2131752775, null));
                        z24.L(wg2Var.K.view_gifts);
                        z24.i = 1;
                        arrayList4.add(z24);
                        acc z25 = acc.z(-17, xd6.M0(2131752779, null));
                        z25.L(wg2Var.K.sell_gifts);
                        z25.i = 1;
                        arrayList4.add(z25);
                        acc z26 = acc.z(-18, xd6.M0(2131752778, null));
                        z26.L(wg2Var.K.change_gift_settings);
                        z26.i = 1;
                        arrayList4.add(z26);
                        acc z27 = acc.z(-19, xd6.M0(2131752777, null));
                        z27.L(wg2Var.K.transfer_and_upgrade_gifts);
                        z27.i = 1;
                        arrayList4.add(z27);
                        acc z28 = acc.z(-20, xd6.M0(2131752776, null));
                        z28.L(wg2Var.K.transfer_stars);
                        z28.i = 1;
                        arrayList4.add(z28);
                    }
                    acc o4 = acc.o(-21, xd6.M0(2131752762, null), "");
                    o4.L(wg2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wg2 wg2Var2 = wg2Var;
                            switch (b2) {
                                case 0:
                                    wg2Var2.N = null;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wg2Var2.K;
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
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-14, true, new pg2(wg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wg2Var2.c.g3.O(true);
                                        wg2Var2.Z(true);
                                        return;
                                    }
                                    wg2Var2.Y(-17, true, new pg2(wg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wg2Var2.c.g3.O(true);
                                    wg2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    jdcVar3.U();
                    arrayList4.add(acc.B(-4, null));
                    arrayList4.add(acc.B(-5, null));
                    arrayList4.add(acc.B(-6, null));
                    arrayList4.add(acc.B(-7, null));
                    return;
                }
                return;
            case 6:
                ((wn4) this.b).a0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                un2 un2Var = (un2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                jdc jdcVar4 = (jdc) obj2;
                arrayList5.add(acc.E(0, hl.M(12.0f)));
                arrayList5.add(acc.j(1, un2Var.U1));
                arrayList5.add(acc.E(2, hl.M(12.0f)));
                arrayList5.add(acc.t(3, xd6.M0(2131751904, null)));
                un2Var.X1 = arrayList5.size();
                String M06 = xd6.M0(2131751903, null);
                boolean z29 = un2Var.W1;
                if (z29) {
                    i3 = 2131751902;
                } else {
                    i3 = 2131751901;
                }
                acc y = acc.y(151, M06, xd6.M0(i3, null));
                y.L(!un2Var.T1);
                arrayList5.add(y);
                String M07 = xd6.M0(2131751907, null);
                if (z29) {
                    i4 = 2131751906;
                } else {
                    i4 = 2131751905;
                }
                acc y2 = acc.y(150, M07, xd6.M0(i4, null));
                y2.L(un2Var.T1);
                arrayList5.add(y2);
                arrayList5.add(acc.B(6, xd6.M0(2131751908, null)));
                return;
            case 8:
                jdc jdcVar5 = (jdc) obj2;
                ((ArrayList) obj).add(acc.j(0, ((io2) this.b).S1));
                return;
            case 9:
                jdc jdcVar6 = (jdc) obj2;
                ((so2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                mu2 mu2Var = (mu2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                jdc jdcVar7 = (jdc) obj2;
                TLRPC.User X1 = mu2Var.getMessagesController().X1(Long.valueOf(mu2Var.I));
                arrayList6.add(acc.k(mu2Var.W));
                arrayList6.add(acc.k(mu2Var.b));
                arrayList6.add(acc.k(mu2Var.c));
                if (TextUtils.isEmpty(mu2Var.a0())) {
                    arrayList6.add(acc.C(hl.H2(hl.T2(xd6.M0(2131748155, null)), jfc.k(X1, true), "%1$s")));
                } else if (mu2Var.L) {
                    arrayList6.add(acc.C(hl.T2(xd6.a0("MobileVisibleInfo", null, 2131748154, jfc.k(X1, true)))));
                } else {
                    arrayList6.add(acc.C(null));
                }
                if (mu2Var.J && mu2Var.L) {
                    acc i14 = acc.i(2, xd6.M0(2131754440, null));
                    i14.L(mu2Var.Y);
                    arrayList6.add(i14);
                    arrayList6.add(acc.C(xd6.a0(null, null, 2131754439, jfc.k(X1, true))));
                }
                arrayList6.add(acc.k(mu2Var.d));
                arrayList6.add(acc.C(xd6.M0(2131754387, null)));
                if (!mu2Var.J) {
                    TLRPC.UserFull Y1 = mu2Var.getMessagesController().Y1(mu2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(acc.k(mu2Var.G));
                    }
                    arrayList6.add(acc.k(mu2Var.y));
                    arrayList6.add(acc.k(mu2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(acc.k(mu2Var.F));
                    }
                    arrayList6.add(acc.C(null));
                    acc e = acc.e(1, xd6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(acc.C(null));
                if (mu2Var.Z) {
                    hl.d3(new bu2(mu2Var, X1, (byte) 0));
                    mu2Var.Z = false;
                    hl.e3(new zt2(mu2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((cx2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                yw2 yw2Var = (yw2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                ngc ngcVar = (ngc) obj2;
                cx2 cx2Var = yw2Var.a;
                ax2 ax2Var = cx2Var.l;
                if (ax2Var != null) {
                    String join = TextUtils.join("", cx2Var.o);
                    if (ngcVar != null) {
                        ux1Var = new ux1(yw2Var, ngcVar, (byte) 12);
                    }
                    ax2Var.F(charSequence, join, ux1Var);
                    if (ngcVar == null) {
                        cx2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                cz2 cz2Var = (cz2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                jdc jdcVar8 = (jdc) obj2;
                ArrayList arrayList8 = cz2Var.V1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = hl.M(13.0f) + ((hl.q.y - a.getCurrentActionBarHeight()) - hl.M(68.0f));
                    int M2 = hl.M(88.0f) + cz2Var.g2;
                    arrayList7.add(acc.E(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) cz2Var.U1.get((String) obj3)) {
                            if (TextUtils.isEmpty(cz2Var.X1) || l6a.c1(tL_help_country, hl.J3(cz2Var.X1).toLowerCase())) {
                                i15 -= hl.M(44.0f);
                                boolean containsKey = cz2Var.e2.containsKey(tL_help_country.iso2);
                                int i17 = bz2.b;
                                acc K = acc.K(bz2.class);
                                K.m = tL_help_country.iso2;
                                K.H = tL_help_country;
                                K.e = containsKey;
                                arrayList7.add(K);
                            }
                        }
                    }
                    arrayList7.add(acc.E(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                t13 t13Var = (t13) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                jdc jdcVar9 = (jdc) obj2;
                arrayList9.add(acc.k(t13Var.S1));
                arrayList9.add(acc.C(null));
                ArrayList arrayList10 = t13Var.V1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    dp1.o(2131749235, null, arrayList9);
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User X12 = ef7.s1(t13Var.a).X1(l);
                        if (X12 != null) {
                            int i18 = v6a.b;
                            acc K2 = acc.K(v6a.class);
                            K2.H = X12;
                            K2.L(t13Var.W1.contains(l));
                            arrayList9.add(K2);
                            i8++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                i23 i23Var = (i23) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                jdc jdcVar10 = (jdc) obj2;
                u1 u1Var = i23Var.b2;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = i23Var.getContext();
                    trb trbVar = i23Var.J0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, rwe.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hl.o());
                    textView.setText(xd6.a0(null, null, 2131744083, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    vsb.X(textView, xrb.G6, trbVar);
                    u1Var3.addView(textView, rwe.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    vsb.X(textView2, xrb.j5, trbVar);
                    textView2.setText(xd6.a0(null, null, 2131742880, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, rwe.t(-2, -2, 1, 28, 0, 28, 17));
                    i23Var.b2 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(acc.k(u1Var2));
                arrayList11.add(acc.C(null));
                arrayList11.add(acc.u(xd6.M0(2131743075, null)));
                String str4 = i23Var.W1;
                String M08 = xd6.M0(2131743076, null);
                int i19 = h23.b;
                acc K3 = acc.K(h23.class);
                K3.m = str4;
                K3.o = M08;
                K3.j = false;
                K3.g = false;
                arrayList11.add(K3);
                SpannableStringBuilder spannableStringBuilder = i23Var.Y1;
                String M09 = xd6.M0(2131743077, null);
                acc K4 = acc.K(h23.class);
                K4.m = spannableStringBuilder;
                K4.o = M09;
                K4.j = true;
                K4.g = false;
                arrayList11.add(K4);
                if (i23Var.a2) {
                    if (i23Var.S1) {
                        i5 = 2131743072;
                    } else {
                        i5 = 2131743073;
                    }
                    str = xd6.M0(i5, null);
                }
                arrayList11.add(acc.C(str));
                return;
            case 16:
                d53 d53Var = (d53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    jl9.r(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.c(new c53(d53Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                gk3 gk3Var = (gk3) this.b;
                Long l2 = (Long) obj2;
                gk3Var.R1 = (Long) obj;
                gk3Var.p5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final yk3 yk3Var = (yk3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                jdc jdcVar11 = (jdc) obj2;
                int i20 = yk3Var.Q;
                lk3 lk3Var = yk3Var.k0;
                xk3 xk3Var = yk3Var.T;
                ArrayList arrayList13 = yk3Var.W;
                boolean z30 = yk3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(yk3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(yk3Var.U);
                    arrayList14.addAll(yk3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z30) {
                            String M010 = xd6.M0(2131745542, null);
                            if (yk3Var.Y) {
                                i7 = 2131745060;
                            } else {
                                i7 = 2131745059;
                            }
                            arrayList12.add(acc.s(M010, xd6.M0(i7, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    yk3 yk3Var2 = yk3Var;
                                    switch (b2) {
                                        case 0:
                                            yk3Var2.Y = !yk3Var2.Y;
                                            yk3Var2.O(true);
                                            return;
                                        default:
                                            yk3Var2.X = !yk3Var2.X;
                                            yk3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(acc.r(xd6.M0(2131745542, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!yk3Var.Y && !arrayList13.isEmpty() && !z30) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            acc w = acc.w((TLObject) arrayList14.get(i21));
                            w.u = true;
                            w.I = lk3Var;
                            arrayList12.add(w);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z30) {
                        arrayList12.add(acc.r(xd6.M0(2131745476, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            acc accVar5 = new acc(33);
                            accVar5.H = (a77) obj4;
                            arrayList12.add(accVar5);
                        }
                        if (yk3Var.e0) {
                            arrayList12.add(acc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = qu6.d0(i20).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User X13 = ef7.s1(i20).X1(Long.valueOf(ig3.n(((TLRPC.TL_topPeer) arrayList15.get(i22)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                yk3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z30) {
                    if (arrayList16.size() > 5) {
                        String M011 = xd6.M0(2131745540, null);
                        if (yk3Var.X) {
                            i6 = 2131745060;
                        } else {
                            i6 = 2131745059;
                        }
                        arrayList12.add(acc.s(M011, xd6.M0(i6, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                yk3 yk3Var2 = yk3Var;
                                switch (b2) {
                                    case 0:
                                        yk3Var2.Y = !yk3Var2.Y;
                                        yk3Var2.O(true);
                                        return;
                                    default:
                                        yk3Var2.X = !yk3Var2.X;
                                        yk3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(acc.r(xd6.M0(2131745540, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || yk3Var.X); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            acc w2 = acc.w(user3);
                            w2.r = true;
                            w2.u = true;
                            w2.I = lk3Var;
                            arrayList12.add(w2);
                        }
                        i23++;
                    }
                }
                hashSet.clear();
                yk3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = xk3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z30) {
                        arrayList12.add(acc.r(xd6.M0(2131745539, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            acc w3 = acc.w(user4);
                            w3.r = true;
                            w3.s = true;
                            w3.u = true;
                            w3.I = lk3Var;
                            arrayList12.add(w3);
                            i25 = 1;
                        }
                        i8++;
                    }
                    if (xk3Var.c || !xk3Var.e) {
                        arrayList12.add(acc.p(29));
                        arrayList12.add(acc.p(29));
                        arrayList12.add(acc.p(29));
                    }
                    i8 = i25;
                } else if (xk3Var.c || !xk3Var.e) {
                    if (!z30) {
                        arrayList12.add(acc.p(30));
                    }
                    arrayList12.add(acc.p(29));
                    arrayList12.add(acc.p(29));
                    arrayList12.add(acc.p(29));
                    arrayList12.add(acc.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(acc.C(yk3Var.Z));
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
                tw3 tw3Var = (tw3) this.b;
                String str5 = (String) obj;
                lx3 lx3Var = tw3Var.r;
                lx3Var.l1 = str5;
                lx3Var.m1 = ((Integer) obj2).intValue();
                tw3Var.c.G(str5);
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
                MediaController z31 = MediaController.z();
                boolean z32 = fragmentContextView.W;
                v7 v7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z31.o0(z32, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
