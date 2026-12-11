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
public final class ia2 implements qkc {
    public final byte a;
    public final Object b;

    public ia2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        lh7 lh7Var;
        int i2;
        final x4a x4aVar = (x4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        ArrayList arrayList2 = x4aVar.S;
        ArrayList arrayList3 = x4aVar.Y;
        int i3 = x4aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(x4aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = jh6.M0(2131745395, null);
                    if (x4aVar.X) {
                        i2 = 2131744990;
                    } else {
                        i2 = 2131744989;
                    }
                    arrayList.add(ggc.t(M0, jh6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            x4a x4aVar2 = x4aVar;
                            switch (b) {
                                case 0:
                                    x4aVar2.X = !x4aVar2.X;
                                    x4aVar2.O(true);
                                    if (x4aVar2.X) {
                                        am.w1(x4aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    x4aVar2.W = !x4aVar2.W;
                                    x4aVar2.O(true);
                                    if (x4aVar2.W) {
                                        am.w1(x4aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(ggc.s(jh6.M0(2131745395, null)));
                }
                int size = arrayList3.size();
                if (!x4aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    ggc x = ggc.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = li7.s1(i3).S4;
            if (hashMap == null) {
                lh7Var = null;
            } else {
                lh7Var = (lh7) hashMap.get(0L);
            }
            if (lh7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = lh7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = li7.s1(i3).M0(Long.valueOf(chat.id));
                        if (ve2.r0(chat) && (M02 == null || ve2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(ggc.s(jh6.M0(2131745367, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(ggc.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(ggc.p(30));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = x4aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = li7.s1(i3).M0(Long.valueOf(chat2.id));
            if (ve2.r0(chat2) && (M03 == null || ve2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = x4aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = li7.s1(i3).M0(Long.valueOf(chat3.id));
            if (ve2.r0(chat3) && (M04 == null || ve2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = x4aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = li7.s1(i3).M0(Long.valueOf(chat4.id));
            if (ve2.r0(chat4) && (M05 == null || ve2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = jh6.M0(2131745470, null);
                if (x4aVar.W) {
                    i = 2131744990;
                } else {
                    i = 2131744989;
                }
                arrayList.add(ggc.t(M06, jh6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        x4a x4aVar2 = x4aVar;
                        switch (b) {
                            case 0:
                                x4aVar2.X = !x4aVar2.X;
                                x4aVar2.O(true);
                                if (x4aVar2.X) {
                                    am.w1(x4aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                x4aVar2.W = !x4aVar2.W;
                                x4aVar2.O(true);
                                if (x4aVar2.W) {
                                    am.w1(x4aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(ggc.s(jh6.M0(2131745470, null)));
            }
            int size7 = arrayList6.size();
            if (!x4aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(ggc.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(ggc.s(jh6.M0(2131745412, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                ggc ggcVar = new ggc(33);
                ggcVar.H = (ca7) obj8;
                arrayList.add(ggcVar);
            }
            if (x4aVar.b0) {
                arrayList.add(ggc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        v4a v4aVar = (v4a) ((yn3) this.b);
        am3 am3Var = v4aVar.J0;
        am.w1(am3Var.getParentActivity().getCurrentFocus());
        uz5 L = uz5.L(am3Var, (b39) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            uz5 M = L.M();
            M.b(2131231246, jh6.M0(2131753742, null), new vo1(L, (byte) 7), false);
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
            L.b(2131232098, jh6.M0(2131744824, null), new j20(L, M, (byte) 11), false);
        }
        L.b(2131232195, jh6.M0(2131754939, null), new ex8(v4aVar, am3Var, v4aVar.K0, L, (byte) 14), false);
        L.b(2131232078, jh6.M0(2131745890, null), new ex8(v4aVar, am3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232097, jh6.M0(2131745978, null), new ep9(v4aVar, am3Var, L, (byte) 12), false);
        if (jh6.a0) {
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
        zy3 zy3Var = (zy3) this.b;
        String str = (String) obj;
        kz3 kz3Var = zy3Var.s;
        kz3Var.h1 = str;
        kz3Var.i1 = ((Integer) obj2).intValue();
        zy3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        y44 y44Var = (y44) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        h44 h44Var = y44Var.S1;
        if (h44Var != null && (h44Var.getDrawable() instanceof lt2)) {
            lt2 lt2Var = (lt2) y44Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            mt2 mt2Var = lt2Var.c;
            if (mt2Var.a != intValue) {
                mt2 mt2Var2 = lt2Var.g;
                if (mt2Var2 != null) {
                    lt2Var.c = mt2Var2;
                    mt2Var = mt2Var2;
                }
                if (mt2Var.a != intValue) {
                    mt2Var = new mt2(intValue, mt2Var.b ? 1 : 0);
                }
                lt2Var.g = mt2Var;
                fn fnVar = lt2Var.e;
                if (fnVar != null) {
                    fnVar.e(true, 0.0f);
                }
            }
            mt2 mt2Var3 = lt2Var.d;
            if (mt2Var3.a != intValue2) {
                mt2 mt2Var4 = lt2Var.h;
                if (mt2Var4 != null) {
                    lt2Var.d = mt2Var4;
                    mt2Var3 = mt2Var4;
                }
                if (mt2Var3.a != intValue2) {
                    mt2Var3 = new mt2(intValue2, mt2Var3.b ? 1 : 0);
                }
                lt2Var.h = mt2Var3;
                fn fnVar2 = lt2Var.f;
                if (fnVar2 != null) {
                    fnVar2.e(true, 0.0f);
                }
            }
            lt2Var.invalidateSelf();
            String str2 = (String) y44Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                ay3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) nt2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) nt2.a.get(num2.intValue());
                }
                sb.append(str3);
                ay3.j.put(str2, sb.toString());
            }
            ay3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        y34 y34Var = (y34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        ArrayList arrayList2 = y34Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            r34 r34Var = (r34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = r34Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != y34Var.d) {
                    z = false;
                }
                int i2 = a44.b;
                ggc L = ggc.L(a44.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = r34Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != y34Var.d) {
                        z = false;
                    }
                    arrayList.add(a44.i(stickerSetCovered, r34Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        t44 t44Var = (t44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = t44Var.F;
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
                if (tL_messages_stickerSet.set.id != t44Var.d) {
                    z2 = false;
                }
                int i2 = a44.b;
                ggc L = ggc.L(a44.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z2;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = t44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            r34 r34Var = (r34) obj4;
            TLRPC.StickerSet stickerSet = r34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = r34Var.a;
                if (stickerSet.id == t44Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(a44.i(stickerSetCovered, r34Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        r54 r54Var = (r54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        String M0 = jh6.M0(2131743563, null);
        int i = 2;
        ggc ggcVar = new ggc(2);
        ggcVar.m = M0;
        ggcVar.k = 2131624297;
        arrayList.add(ggcVar);
        ggc i2 = ggc.i(1, jh6.M0(2131743566, null));
        i2.M(r54Var.c);
        arrayList.add(i2);
        if (r54Var.c) {
            arrayList.add(ggc.D(null));
            arrayList.add(ggc.v(jh6.M0(2131743562, null)));
            fm3 fm3Var = new fm3(r54Var, (byte) 7);
            int i3 = p54.b;
            ggc L = ggc.L(p54.class);
            L.d = 2;
            L.H = fm3Var;
            if (!r54Var.e) {
                if (r54Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            L.A = i;
            arrayList.add(L);
            arrayList.add(ggc.D(jh6.M0(2131743561, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        jj5 jj5Var = (jj5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        rhc rhcVar = (rhc) obj2;
        arrayList.add(ggc.k(jj5Var.P1));
        arrayList.add(r94.i(jh6.M0(2131750826, null), jh6.M0(2131750827, null), 2131232182));
        arrayList.add(r94.i(jh6.M0(2131750824, null), am.G2(am.Q2(jh6.M0(2131750825, null), -1, 0, new fy3(jj5Var, (byte) 13), null), true), 2131232082));
        arrayList.add(r94.i(jh6.M0(2131750822, null), jh6.M0(2131750823, null), 2131231915));
        arrayList.add(r94.i(jh6.M0(2131750820, null), jh6.M0(2131750821, null), 2131231817));
        arrayList.add(ggc.E(am.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ggc j;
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
        tx1 tx1Var = null;
        String str = null;
        boolean z11 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                oa2 oa2Var = (oa2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                rhc rhcVar = (rhc) obj2;
                ArrayList arrayList2 = oa2Var.G;
                ftb ftbVar = oa2Var.e;
                if (ftbVar != null && oa2Var.f != null) {
                    arrayList.add(ggc.j(1, ftbVar));
                    arrayList.add(ggc.l(2, oa2Var.f));
                    int i10 = oa2Var.Z;
                    if (i10 == 1 || i10 == 0 || oa2Var.a) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            View view = (View) arrayList2.get(i11);
                            if (((Boolean) oa2Var.H.get(i11)).booleanValue()) {
                                j = ggc.l(i11 + 100, view);
                            } else {
                                j = ggc.j(i11 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cb2 cb2Var = (cb2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(cb2Var).g0(tL_error, false);
                }
                am.E2(cb2Var.k0);
                am.E2(cb2Var.h0);
                am.E2(cb2Var.j0);
                return;
            case 2:
                yg2 yg2Var = (yg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    yg2Var.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                am.g3(new ah2((zh2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                bi2 bi2Var = (bi2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                rhc rhcVar2 = (rhc) obj2;
                rhcVar2.G = true;
                arrayList3.add(ggc.l(-5, bi2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = bi2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(ggc.v(jh6.M0(2131745209, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(ggc.f(jh6.M0(2131745206, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(ggc.f(jh6.M0(2131745205, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(ggc.f(jh6.M0(2131745207, null), jh6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(ggc.D(null));
                    }
                    rhcVar2.V();
                    arrayList3.add(ggc.v(jh6.M0(2131752794, null)));
                    ggc y = ggc.y(-1, jh6.M0(2131752756, null));
                    y.M(bi2Var.W1);
                    arrayList3.add(y);
                    int i12 = bi2.b2;
                    ggc y2 = ggc.y(-2, jh6.M0(2131752751, null));
                    y2.M(!bi2Var.W1);
                    arrayList3.add(y2);
                    rhcVar2.U();
                    arrayList3.add(ggc.D(null));
                    d61 d61Var = bi2Var.Q1;
                    if (d61Var != null) {
                        d61Var.a(arrayList3, rhcVar2, true);
                    }
                    arrayList3.add(ggc.D(jh6.M0(2131752793, null)));
                    return;
                }
                return;
            case 5:
                final ki2 ki2Var = (ki2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                rhc rhcVar3 = (rhc) obj2;
                LongSparseArray longSparseArray = ki2Var.O;
                String M0 = jh6.M0(2131752758, null);
                String M02 = jh6.M0(2131752757, null);
                ggc ggcVar = new ggc(2);
                ggcVar.m = M0;
                ggcVar.p = M02;
                ggcVar.n = "tg_superplaceholders_android_2";
                ggcVar.o = "🤖🏝️";
                ggcVar.A = 120;
                arrayList4.add(ggcVar);
                if (ki2Var.N != null) {
                    rhcVar3.V();
                    long j2 = ki2Var.N.id;
                    ggc ggcVar2 = new ggc(13);
                    ggcVar2.y = j2;
                    ggcVar2.M(true);
                    ggcVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            ki2 ki2Var2 = ki2Var;
                            switch (b) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = ki2Var2.K;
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
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = ki2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-14, true, new di2(ki2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ki2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-17, true, new di2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = ki2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(ggcVar2);
                    rhcVar3.U();
                    z = true;
                } else {
                    rhcVar3.V();
                    arrayList4.add(ggc.k(ki2Var.e));
                    longSparseArray.clear();
                    int i13 = 0;
                    boolean z12 = false;
                    while (i13 < ki2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) ki2Var.d.d.get(i13);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                i3 = i13;
                                long j3 = user.id;
                                String str2 = ki2Var.E;
                                z3 = z13;
                                ggc ggcVar3 = new ggc(13);
                                ggcVar3.y = j3;
                                ggcVar3.o = str2;
                                arrayList4.add(ggcVar3);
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
                    for (int i14 = 0; i14 < ki2Var.d.e.size(); i14++) {
                        TLObject tLObject2 = (TLObject) ki2Var.d.e.get(i14);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = ki2Var.E;
                                ggc ggcVar4 = new ggc(13);
                                ggcVar4.y = j4;
                                ggcVar4.o = str3;
                                arrayList4.add(ggcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(ki2Var.f.getText().toString()) || ki2Var.d.e() || ki2Var.y)) {
                        arrayList4.add(ggc.k(ki2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = ki2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    rhcVar3.U();
                }
                arrayList4.add(ggc.D(jh6.M0(2131752790, null)));
                rhcVar3.V();
                ggc v = ggc.v(jh6.M0(2131752794, null));
                if (ki2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                ggc y3 = ggc.y(-1, jh6.M0(2131752756, null));
                y3.M(ki2Var.J);
                if (ki2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                ggc y4 = ggc.y(-2, jh6.M0(2131752751, null));
                y4.M(!ki2Var.J);
                if (ki2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                rhcVar3.U();
                arrayList4.add(ggc.D(null));
                d61 d61Var2 = ki2Var.w;
                if (ki2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                d61Var2.a(arrayList4, rhcVar3, z7);
                arrayList4.add(ggc.D(jh6.M0(2131752793, null)));
                if (ki2Var.N != null) {
                    rhcVar3.V();
                    arrayList4.add(ggc.v(jh6.M0(2131752783, null)));
                    String M03 = jh6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = ki2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    ggc o = ggc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = ki2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.M(z8);
                    o.f = !ki2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            ki2 ki2Var2 = ki2Var;
                            switch (b2) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = ki2Var2.K;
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
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-14, true, new di2(ki2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ki2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-17, true, new di2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = ki2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (ki2Var.Q) {
                        ggc A = ggc.A(-5, jh6.M0(2131752772, null));
                        A.M(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        ggc A2 = ggc.A(-6, jh6.M0(2131752771, null));
                        A2.M(ki2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        ggc A3 = ggc.A(-7, jh6.M0(2131752773, null));
                        A3.M(ki2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        ggc A4 = ggc.A(-8, jh6.M0(2131752774, null));
                        A4.M(ki2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        ggc A5 = ggc.A(-9, jh6.M0(2131752775, null));
                        A5.M(ki2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = jh6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = ki2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    ggc o2 = ggc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = ki2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.M(z9);
                    o2.f = !ki2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            ki2 ki2Var2 = ki2Var;
                            switch (b2) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ki2Var2.K;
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
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-14, true, new di2(ki2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ki2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-17, true, new di2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (ki2Var.R) {
                        ggc A6 = ggc.A(-11, jh6.M0(2131752768, null));
                        A6.M(ki2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        ggc A7 = ggc.A(-12, jh6.M0(2131752769, null));
                        A7.M(ki2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        ggc A8 = ggc.A(-13, jh6.M0(2131752767, null));
                        A8.M(ki2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        ggc A9 = ggc.A(-14, jh6.M0(2131752765, null));
                        A9.M(ki2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = jh6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = ki2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    ggc o3 = ggc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = ki2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.M(z10);
                    o3.f = !ki2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            ki2 ki2Var2 = ki2Var;
                            switch (b2) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ki2Var2.K;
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
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-14, true, new di2(ki2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ki2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-17, true, new di2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (ki2Var.S) {
                        ggc A10 = ggc.A(-16, jh6.M0(2131752777, null));
                        A10.M(ki2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        ggc A11 = ggc.A(-17, jh6.M0(2131752781, null));
                        A11.M(ki2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        ggc A12 = ggc.A(-18, jh6.M0(2131752780, null));
                        A12.M(ki2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        ggc A13 = ggc.A(-19, jh6.M0(2131752779, null));
                        A13.M(ki2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        ggc A14 = ggc.A(-20, jh6.M0(2131752778, null));
                        A14.M(ki2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    ggc o4 = ggc.o(-21, jh6.M0(2131752764, null), "");
                    o4.M(ki2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            ki2 ki2Var2 = ki2Var;
                            switch (b2) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = ki2Var2.K;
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
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-14, true, new di2(ki2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = ki2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.b0(true);
                                        return;
                                    }
                                    ki2Var2.a0(-17, true, new di2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    rhcVar3.U();
                    arrayList4.add(ggc.C(-4, null));
                    arrayList4.add(ggc.C(-5, null));
                    arrayList4.add(ggc.C(-6, null));
                    arrayList4.add(ggc.C(-7, null));
                    return;
                }
                return;
            case 6:
                ((it4) this.b).H(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                jp2 jp2Var = (jp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                rhc rhcVar4 = (rhc) obj2;
                arrayList5.add(ggc.F(0, am.M(12.0f)));
                arrayList5.add(ggc.j(1, jp2Var.Q1));
                arrayList5.add(ggc.F(2, am.M(12.0f)));
                arrayList5.add(ggc.u(3, jh6.M0(2131751906, null)));
                jp2Var.T1 = arrayList5.size();
                String M06 = jh6.M0(2131751905, null);
                boolean z15 = jp2Var.S1;
                if (z15) {
                    i4 = 2131751904;
                } else {
                    i4 = 2131751903;
                }
                ggc z16 = ggc.z(151, M06, jh6.M0(i4, null));
                z16.M(!jp2Var.P1);
                arrayList5.add(z16);
                String M07 = jh6.M0(2131751909, null);
                if (z15) {
                    i5 = 2131751908;
                } else {
                    i5 = 2131751907;
                }
                ggc z17 = ggc.z(150, M07, jh6.M0(i5, null));
                z17.M(jp2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(ggc.C(6, jh6.M0(2131751910, null)));
                return;
            case 8:
                rhc rhcVar5 = (rhc) obj2;
                ((ArrayList) obj).add(ggc.j(0, ((xp2) this.b).O1));
                return;
            case 9:
                rhc rhcVar6 = (rhc) obj2;
                ((hq2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                gw2 gw2Var = (gw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                rhc rhcVar7 = (rhc) obj2;
                TLRPC.User X1 = gw2Var.getMessagesController().X1(Long.valueOf(gw2Var.I));
                arrayList6.add(ggc.k(gw2Var.W));
                arrayList6.add(ggc.k(gw2Var.b));
                arrayList6.add(ggc.k(gw2Var.c));
                if (TextUtils.isEmpty(gw2Var.c0())) {
                    arrayList6.add(ggc.D(am.J2(am.V2(jh6.M0(2131748136, null)), rjc.k(X1, true), "%1$s")));
                } else if (gw2Var.L) {
                    arrayList6.add(ggc.D(am.V2(jh6.a0("MobileVisibleInfo", null, 2131748135, rjc.k(X1, true)))));
                } else {
                    arrayList6.add(ggc.D(null));
                }
                if (gw2Var.J && gw2Var.L) {
                    ggc i15 = ggc.i(2, jh6.M0(2131754440, null));
                    i15.M(gw2Var.Y);
                    arrayList6.add(i15);
                    arrayList6.add(ggc.D(jh6.a0(null, null, 2131754439, rjc.k(X1, true))));
                }
                arrayList6.add(ggc.k(gw2Var.d));
                arrayList6.add(ggc.D(jh6.M0(2131754387, null)));
                if (!gw2Var.J) {
                    TLRPC.UserFull Y1 = gw2Var.getMessagesController().Y1(gw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(ggc.k(gw2Var.G));
                    }
                    arrayList6.add(ggc.k(gw2Var.y));
                    arrayList6.add(ggc.k(gw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(ggc.k(gw2Var.F));
                    }
                    arrayList6.add(ggc.D(null));
                    ggc e = ggc.e(1, jh6.M0(2131751511, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(ggc.D(null));
                if (gw2Var.Z) {
                    am.f3(new wv2(gw2Var, X1, (byte) 0));
                    gw2Var.Z = false;
                    am.g3(new uv2(gw2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((vy2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                ry2 ry2Var = (ry2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                xkc xkcVar = (xkc) obj2;
                vy2 vy2Var = ry2Var.a;
                ty2 ty2Var = vy2Var.l;
                if (ty2Var != null) {
                    String join = TextUtils.join("", vy2Var.o);
                    if (xkcVar != null) {
                        tx1Var = new tx1(ry2Var, xkcVar, (byte) 13);
                    }
                    ty2Var.w(charSequence, join, tx1Var);
                    if (xkcVar == null) {
                        vy2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                v03 v03Var = (v03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                rhc rhcVar8 = (rhc) obj2;
                ArrayList arrayList8 = v03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = am.M(13.0f) + ((am.q.y - a.getCurrentActionBarHeight()) - am.M(68.0f));
                    int M2 = am.M(88.0f) + v03Var.c2;
                    arrayList7.add(ggc.F(0, M2));
                    int i16 = M - M2;
                    int size = arrayList8.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj3 = arrayList8.get(i17);
                        i17++;
                        for (TLRPC.TL_help_country tL_help_country : (List) v03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(v03Var.T1) || jaa.W0(tL_help_country, am.L3(v03Var.T1).toLowerCase())) {
                                i16 -= am.M(44.0f);
                                boolean containsKey = v03Var.a2.containsKey(tL_help_country.iso2);
                                int i18 = u03.b;
                                ggc L = ggc.L(u03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(ggc.F(1, Math.max(0, i16)));
                    return;
                }
                return;
            case 14:
                p33 p33Var = (p33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                rhc rhcVar9 = (rhc) obj2;
                arrayList9.add(ggc.k(p33Var.O1));
                arrayList9.add(ggc.D(null));
                ArrayList arrayList10 = p33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(ggc.v(jh6.M0(2131749219, null)));
                    while (i9 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i9);
                        l.getClass();
                        TLRPC.User X12 = li7.s1(p33Var.a).X1(l);
                        if (X12 != null) {
                            int i19 = uaa.b;
                            ggc L2 = ggc.L(uaa.class);
                            L2.H = X12;
                            L2.M(p33Var.S1.contains(l));
                            arrayList9.add(L2);
                            i9++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                e43 e43Var = (e43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                rhc rhcVar10 = (rhc) obj2;
                u1 u1Var = e43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = e43Var.getContext();
                    ewb ewbVar = e43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624327, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, b1f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(am.o());
                    textView.setText(jh6.a0(null, null, 2131744010, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    hxb.X(textView, jwb.G6, ewbVar);
                    u1Var3.addView(textView, b1f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    hxb.X(textView2, jwb.j5, ewbVar);
                    textView2.setText(jh6.a0(null, null, 2131742807, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, b1f.t(-2, -2, 1, 28, 0, 28, 17));
                    e43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(ggc.k(u1Var2));
                arrayList11.add(ggc.D(null));
                arrayList11.add(ggc.v(jh6.M0(2131743002, null)));
                String str4 = e43Var.S1;
                String M08 = jh6.M0(2131743003, null);
                int i20 = d43.b;
                ggc L3 = ggc.L(d43.class);
                L3.m = str4;
                L3.o = M08;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = e43Var.U1;
                String M09 = jh6.M0(2131743004, null);
                ggc L4 = ggc.L(d43.class);
                L4.m = spannableStringBuilder;
                L4.o = M09;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                if (e43Var.W1) {
                    if (e43Var.O1) {
                        i6 = 2131742999;
                    } else {
                        i6 = 2131743000;
                    }
                    str = jh6.M0(i6, null);
                }
                arrayList11.add(ggc.D(str));
                return;
            case 16:
                z63 z63Var = (z63) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    gp9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new y63(z63Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                am3 am3Var = (am3) this.b;
                Long l2 = (Long) obj2;
                am3Var.R1 = (Long) obj;
                am3Var.r5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final sm3 sm3Var = (sm3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                rhc rhcVar11 = (rhc) obj2;
                int i21 = sm3Var.Q;
                fm3 fm3Var = sm3Var.k0;
                rm3 rm3Var = sm3Var.T;
                ArrayList arrayList13 = sm3Var.W;
                boolean z18 = sm3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(sm3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(sm3Var.U);
                    arrayList14.addAll(sm3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = jh6.M0(2131745478, null);
                            if (sm3Var.Y) {
                                i8 = 2131744990;
                            } else {
                                i8 = 2131744989;
                            }
                            arrayList12.add(ggc.t(M010, jh6.M0(i8, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    sm3 sm3Var2 = sm3Var;
                                    switch (b2) {
                                        case 0:
                                            sm3Var2.Y = !sm3Var2.Y;
                                            sm3Var2.O(true);
                                            return;
                                        default:
                                            sm3Var2.X = !sm3Var2.X;
                                            sm3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(ggc.s(jh6.M0(2131745478, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!sm3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i22 = 0; i22 < size2; i22++) {
                            ggc x = ggc.x((TLObject) arrayList14.get(i22));
                            x.u = true;
                            x.I = fm3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(ggc.s(jh6.M0(2131745412, null)));
                        int size3 = arrayList13.size();
                        while (i9 < size3) {
                            Object obj4 = arrayList13.get(i9);
                            i9++;
                            ggc ggcVar5 = new ggc(33);
                            ggcVar5.H = (ca7) obj4;
                            arrayList12.add(ggcVar5);
                        }
                        if (sm3Var.e0) {
                            arrayList12.add(ggc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = rx6.d0(i21).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                        TLRPC.User X13 = li7.s1(i21).X1(Long.valueOf(fi3.n(((TLRPC.TL_topPeer) arrayList15.get(i23)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                sm3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = jh6.M0(2131745476, null);
                        if (sm3Var.X) {
                            i7 = 2131744990;
                        } else {
                            i7 = 2131744989;
                        }
                        arrayList12.add(ggc.t(M011, jh6.M0(i7, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                sm3 sm3Var2 = sm3Var;
                                switch (b2) {
                                    case 0:
                                        sm3Var2.Y = !sm3Var2.Y;
                                        sm3Var2.O(true);
                                        return;
                                    default:
                                        sm3Var2.X = !sm3Var2.X;
                                        sm3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(ggc.s(jh6.M0(2131745476, null)));
                    }
                    for (int i24 = 0; i24 < arrayList16.size() && (i24 < 5 || sm3Var.X); i24++) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i24);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            ggc x2 = ggc.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = fm3Var;
                            arrayList12.add(x2);
                        }
                    }
                }
                hashSet.clear();
                sm3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = rm3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(ggc.s(jh6.M0(2131745475, null)));
                    }
                    int i25 = 0;
                    while (i9 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i9);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            ggc x3 = ggc.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = fm3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i9++;
                    }
                    if (rm3Var.c || !rm3Var.e) {
                        arrayList12.add(ggc.p(29));
                        arrayList12.add(ggc.p(29));
                        arrayList12.add(ggc.p(29));
                    }
                    i9 = i25;
                } else if (rm3Var.c || !rm3Var.e) {
                    if (!z18) {
                        arrayList12.add(ggc.p(30));
                    }
                    arrayList12.add(ggc.p(29));
                    arrayList12.add(ggc.p(29));
                    arrayList12.add(ggc.p(29));
                    arrayList12.add(ggc.p(29));
                }
                if (i9 != 0) {
                    arrayList12.add(ggc.D(sm3Var.Z));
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
                ty3 ty3Var = (ty3) this.b;
                String str5 = (String) obj;
                kz3 kz3Var = ty3Var.r;
                kz3Var.h1 = str5;
                kz3Var.i1 = ((Integer) obj2).intValue();
                ty3Var.c.G(str5);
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
                y5.l0(z19, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
