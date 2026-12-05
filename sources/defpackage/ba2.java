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
public final class ba2 implements yjc {
    public final byte a;
    public final Object b;

    public ba2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        mg7 mg7Var;
        int i2;
        final b4a b4aVar = (b4a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        ArrayList arrayList2 = b4aVar.S;
        ArrayList arrayList3 = b4aVar.Y;
        int i3 = b4aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(b4aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = ag6.M0(2131745411, null);
                    if (b4aVar.X) {
                        i2 = 2131745012;
                    } else {
                        i2 = 2131745011;
                    }
                    arrayList.add(rfc.t(M0, ag6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b4a b4aVar2 = b4aVar;
                            switch (b) {
                                case 0:
                                    b4aVar2.X = !b4aVar2.X;
                                    b4aVar2.O(true);
                                    if (b4aVar2.X) {
                                        pl.v1(b4aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    b4aVar2.W = !b4aVar2.W;
                                    b4aVar2.O(true);
                                    if (b4aVar2.W) {
                                        pl.v1(b4aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(rfc.s(ag6.M0(2131745411, null)));
                }
                int size = arrayList3.size();
                if (!b4aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    rfc x = rfc.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = kh7.s1(i3).Q4;
            if (hashMap == null) {
                mg7Var = null;
            } else {
                mg7Var = (mg7) hashMap.get(0L);
            }
            if (mg7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = mg7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = kh7.s1(i3).M0(Long.valueOf(chat.id));
                        if (ne2.r0(chat) && (M02 == null || ne2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(rfc.s(ag6.M0(2131745383, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(rfc.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(rfc.p(30));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            arrayList.add(rfc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = b4aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = kh7.s1(i3).M0(Long.valueOf(chat2.id));
            if (ne2.r0(chat2) && (M03 == null || ne2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = b4aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = kh7.s1(i3).M0(Long.valueOf(chat3.id));
            if (ne2.r0(chat3) && (M04 == null || ne2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = b4aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = kh7.s1(i3).M0(Long.valueOf(chat4.id));
            if (ne2.r0(chat4) && (M05 == null || ne2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = ag6.M0(2131745486, null);
                if (b4aVar.W) {
                    i = 2131745012;
                } else {
                    i = 2131745011;
                }
                arrayList.add(rfc.t(M06, ag6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b4a b4aVar2 = b4aVar;
                        switch (b) {
                            case 0:
                                b4aVar2.X = !b4aVar2.X;
                                b4aVar2.O(true);
                                if (b4aVar2.X) {
                                    pl.v1(b4aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                b4aVar2.W = !b4aVar2.W;
                                b4aVar2.O(true);
                                if (b4aVar2.W) {
                                    pl.v1(b4aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(rfc.s(ag6.M0(2131745486, null)));
            }
            int size7 = arrayList6.size();
            if (!b4aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(rfc.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(rfc.s(ag6.M0(2131745428, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                rfc rfcVar = new rfc(33);
                rfcVar.H = (e97) obj8;
                arrayList.add(rfcVar);
            }
            if (b4aVar.b0) {
                arrayList.add(rfc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        z3a z3aVar = (z3a) ((qn3) this.b);
        rl3 rl3Var = z3aVar.J0;
        pl.v1(rl3Var.getParentActivity().getCurrentFocus());
        ny5 L = ny5.L(rl3Var, (t19) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            ny5 M = L.M();
            M.b(2131231246, ag6.M0(2131753741, null), new oo1(L, (byte) 11), false);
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
            L.b(2131232096, ag6.M0(2131744846, null), new a20(L, M, (byte) 11), false);
        }
        L.b(2131232193, ag6.M0(2131754939, null), new bw8(z3aVar, rl3Var, z3aVar.K0, L, (byte) 14), false);
        L.b(2131232076, ag6.M0(2131745906, null), new bw8(z3aVar, rl3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232095, ag6.M0(2131745994, null), new ts9(z3aVar, rl3Var, L, (byte) 11), false);
        if (ag6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        L.Y(i);
        L.p0 = true;
        L.t = false;
        L.c0();
    }

    private final void d(Object obj, Object obj2) {
        ty3 ty3Var = (ty3) this.b;
        String str = (String) obj;
        ez3 ez3Var = ty3Var.s;
        ez3Var.h1 = str;
        ez3Var.i1 = ((Integer) obj2).intValue();
        ty3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        s44 s44Var = (s44) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        b44 b44Var = s44Var.S1;
        if (b44Var != null && (b44Var.getDrawable() instanceof dt2)) {
            dt2 dt2Var = (dt2) s44Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            et2 et2Var = dt2Var.c;
            if (et2Var.a != intValue) {
                et2 et2Var2 = dt2Var.g;
                if (et2Var2 != null) {
                    dt2Var.c = et2Var2;
                    et2Var = et2Var2;
                }
                if (et2Var.a != intValue) {
                    et2Var = new et2(intValue, et2Var.b ? 1 : 0);
                }
                dt2Var.g = et2Var;
                um umVar = dt2Var.e;
                if (umVar != null) {
                    umVar.e(true, 0.0f);
                }
            }
            et2 et2Var3 = dt2Var.d;
            if (et2Var3.a != intValue2) {
                et2 et2Var4 = dt2Var.h;
                if (et2Var4 != null) {
                    dt2Var.d = et2Var4;
                    et2Var3 = et2Var4;
                }
                if (et2Var3.a != intValue2) {
                    et2Var3 = new et2(intValue2, et2Var3.b ? 1 : 0);
                }
                dt2Var.h = et2Var3;
                um umVar2 = dt2Var.f;
                if (umVar2 != null) {
                    umVar2.e(true, 0.0f);
                }
            }
            dt2Var.invalidateSelf();
            String str2 = (String) s44Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                ux3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) ft2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) ft2.a.get(num2.intValue());
                }
                sb.append(str3);
                ux3.j.put(str2, sb.toString());
            }
            ux3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        s34 s34Var = (s34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        ArrayList arrayList2 = s34Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            l34 l34Var = (l34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = l34Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != s34Var.d) {
                    z = false;
                }
                int i2 = u34.b;
                rfc L = rfc.L(u34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = l34Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != s34Var.d) {
                        z = false;
                    }
                    arrayList.add(u34.i(stickerSetCovered, l34Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        n44 n44Var = (n44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = n44Var.F;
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
                if (tL_messages_stickerSet.set.id != n44Var.d) {
                    z2 = false;
                }
                int i2 = u34.b;
                rfc L = rfc.L(u34.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z2;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = n44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            l34 l34Var = (l34) obj4;
            TLRPC.StickerSet stickerSet = l34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = l34Var.a;
                if (stickerSet.id == n44Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(u34.i(stickerSetCovered, l34Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        l54 l54Var = (l54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        String M0 = ag6.M0(2131743585, null);
        int i = 2;
        rfc rfcVar = new rfc(2);
        rfcVar.m = M0;
        rfcVar.k = 2131624296;
        arrayList.add(rfcVar);
        rfc i2 = rfc.i(1, ag6.M0(2131743588, null));
        i2.M(l54Var.c);
        arrayList.add(i2);
        if (l54Var.c) {
            arrayList.add(rfc.D(null));
            arrayList.add(rfc.v(ag6.M0(2131743584, null)));
            wl3 wl3Var = new wl3(l54Var, (byte) 7);
            int i3 = j54.b;
            rfc L = rfc.L(j54.class);
            L.d = 2;
            L.H = wl3Var;
            if (!l54Var.e) {
                if (l54Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            L.A = i;
            arrayList.add(L);
            arrayList.add(rfc.D(ag6.M0(2131743583, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ai5 ai5Var = (ai5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ahc ahcVar = (ahc) obj2;
        arrayList.add(rfc.k(ai5Var.P1));
        arrayList.add(k94.i(ag6.M0(2131750824, null), ag6.M0(2131750825, null), 2131232180));
        arrayList.add(k94.i(ag6.M0(2131750822, null), pl.F2(pl.P2(ag6.M0(2131750823, null), -1, 0, new zx3(ai5Var, (byte) 13), null), true), 2131232080));
        arrayList.add(k94.i(ag6.M0(2131750820, null), ag6.M0(2131750821, null), 2131231914));
        arrayList.add(k94.i(ag6.M0(2131750818, null), ag6.M0(2131750819, null), 2131231816));
        arrayList.add(rfc.E(pl.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        rfc j;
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
                ahc ahcVar = (ahc) obj2;
                ArrayList arrayList2 = ha2Var.G;
                hsb hsbVar = ha2Var.e;
                if (hsbVar != null && ha2Var.f != null) {
                    arrayList.add(rfc.j(1, hsbVar));
                    arrayList.add(rfc.l(2, ha2Var.f));
                    int i9 = ha2Var.Z;
                    if (i9 == 1 || i9 == 0 || ha2Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) ha2Var.H.get(i10)).booleanValue()) {
                                j = rfc.l(i10 + 100, view);
                            } else {
                                j = rfc.j(i10 + 100, view);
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
                    c41.b0(ua2Var).g0(tL_error, false);
                }
                pl.D2(ua2Var.k0);
                pl.D2(ua2Var.h0);
                pl.D2(ua2Var.j0);
                return;
            case 2:
                qg2 qg2Var = (qg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qg2Var.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                pl.f3(new sg2((rh2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                th2 th2Var = (th2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ahc ahcVar2 = (ahc) obj2;
                ahcVar2.G = true;
                arrayList3.add(rfc.l(-5, th2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = th2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        cq1.p(2131745231, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(rfc.f(ag6.M0(2131745228, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(rfc.f(ag6.M0(2131745227, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(rfc.f(ag6.M0(2131745229, null), ag6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(rfc.D(null));
                    }
                    ahcVar2.V();
                    arrayList3.add(rfc.v(ag6.M0(2131752792, null)));
                    rfc y = rfc.y(-1, ag6.M0(2131752754, null));
                    y.M(th2Var.W1);
                    arrayList3.add(y);
                    int i11 = th2.b2;
                    rfc y2 = rfc.y(-2, ag6.M0(2131752749, null));
                    y2.M(!th2Var.W1);
                    arrayList3.add(y2);
                    ahcVar2.U();
                    arrayList3.add(rfc.D(null));
                    t51 t51Var = th2Var.Q1;
                    if (t51Var != null) {
                        t51Var.a(arrayList3, ahcVar2, true);
                    }
                    arrayList3.add(rfc.D(ag6.M0(2131752791, null)));
                    return;
                }
                return;
            case 5:
                final bi2 bi2Var = (bi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ahc ahcVar3 = (ahc) obj2;
                LongSparseArray longSparseArray = bi2Var.O;
                String M0 = ag6.M0(2131752756, null);
                String M02 = ag6.M0(2131752755, null);
                rfc rfcVar = new rfc(2);
                rfcVar.m = M0;
                rfcVar.p = M02;
                rfcVar.n = "tg_superplaceholders_android_2";
                rfcVar.o = "🤖🏝️";
                rfcVar.A = 120;
                arrayList4.add(rfcVar);
                if (bi2Var.N != null) {
                    ahcVar3.V();
                    long j2 = bi2Var.N.id;
                    rfc rfcVar2 = new rfc(13);
                    rfcVar2.y = j2;
                    rfcVar2.M(true);
                    rfcVar2.E = new View.OnClickListener() {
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
                    arrayList4.add(rfcVar2);
                    ahcVar3.U();
                    z = true;
                } else {
                    ahcVar3.V();
                    arrayList4.add(rfc.k(bi2Var.e));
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
                                rfc rfcVar3 = new rfc(13);
                                rfcVar3.y = j3;
                                rfcVar3.o = str2;
                                arrayList4.add(rfcVar3);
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
                                rfc rfcVar4 = new rfc(13);
                                rfcVar4.y = j4;
                                rfcVar4.o = str3;
                                arrayList4.add(rfcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(bi2Var.f.getText().toString()) || bi2Var.d.e() || bi2Var.y)) {
                        arrayList4.add(rfc.k(bi2Var.n));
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
                    ahcVar3.U();
                }
                arrayList4.add(rfc.D(ag6.M0(2131752788, null)));
                ahcVar3.V();
                rfc v = rfc.v(ag6.M0(2131752792, null));
                if (bi2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                rfc y3 = rfc.y(-1, ag6.M0(2131752754, null));
                y3.M(bi2Var.J);
                if (bi2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                rfc y4 = rfc.y(-2, ag6.M0(2131752749, null));
                y4.M(!bi2Var.J);
                if (bi2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                ahcVar3.U();
                arrayList4.add(rfc.D(null));
                t51 t51Var2 = bi2Var.w;
                if (bi2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                t51Var2.a(arrayList4, ahcVar3, z7);
                arrayList4.add(rfc.D(ag6.M0(2131752791, null)));
                if (bi2Var.N != null) {
                    ahcVar3.V();
                    arrayList4.add(rfc.v(ag6.M0(2131752781, null)));
                    String M03 = ag6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = bi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    rfc o = rfc.o(-4, M03, sb.toString());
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
                        rfc A = rfc.A(-5, ag6.M0(2131752770, null));
                        A.M(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        rfc A2 = rfc.A(-6, ag6.M0(2131752769, null));
                        A2.M(bi2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        rfc A3 = rfc.A(-7, ag6.M0(2131752771, null));
                        A3.M(bi2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        rfc A4 = rfc.A(-8, ag6.M0(2131752772, null));
                        A4.M(bi2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        rfc A5 = rfc.A(-9, ag6.M0(2131752773, null));
                        A5.M(bi2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ag6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = bi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    rfc o2 = rfc.o(-10, M04, sb2.toString());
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
                        rfc A6 = rfc.A(-11, ag6.M0(2131752766, null));
                        A6.M(bi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        rfc A7 = rfc.A(-12, ag6.M0(2131752767, null));
                        A7.M(bi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        rfc A8 = rfc.A(-13, ag6.M0(2131752765, null));
                        A8.M(bi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        rfc A9 = rfc.A(-14, ag6.M0(2131752763, null));
                        A9.M(bi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ag6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = bi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    rfc o3 = rfc.o(-15, M05, sb3.toString());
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
                        rfc A10 = rfc.A(-16, ag6.M0(2131752775, null));
                        A10.M(bi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        rfc A11 = rfc.A(-17, ag6.M0(2131752779, null));
                        A11.M(bi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        rfc A12 = rfc.A(-18, ag6.M0(2131752778, null));
                        A12.M(bi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        rfc A13 = rfc.A(-19, ag6.M0(2131752777, null));
                        A13.M(bi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        rfc A14 = rfc.A(-20, ag6.M0(2131752776, null));
                        A14.M(bi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    rfc o4 = rfc.o(-21, ag6.M0(2131752762, null), "");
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
                    ahcVar3.U();
                    arrayList4.add(rfc.C(-4, null));
                    arrayList4.add(rfc.C(-5, null));
                    arrayList4.add(rfc.C(-6, null));
                    arrayList4.add(rfc.C(-7, null));
                    return;
                }
                return;
            case 6:
                ((cq4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                ap2 ap2Var = (ap2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ahc ahcVar4 = (ahc) obj2;
                arrayList5.add(rfc.F(0, pl.M(12.0f)));
                arrayList5.add(rfc.j(1, ap2Var.Q1));
                arrayList5.add(rfc.F(2, pl.M(12.0f)));
                arrayList5.add(rfc.u(3, ag6.M0(2131751904, null)));
                ap2Var.T1 = arrayList5.size();
                String M06 = ag6.M0(2131751903, null);
                boolean z15 = ap2Var.S1;
                if (z15) {
                    i3 = 2131751902;
                } else {
                    i3 = 2131751901;
                }
                rfc z16 = rfc.z(151, M06, ag6.M0(i3, null));
                z16.M(!ap2Var.P1);
                arrayList5.add(z16);
                String M07 = ag6.M0(2131751907, null);
                if (z15) {
                    i4 = 2131751906;
                } else {
                    i4 = 2131751905;
                }
                rfc z17 = rfc.z(150, M07, ag6.M0(i4, null));
                z17.M(ap2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(rfc.C(6, ag6.M0(2131751908, null)));
                return;
            case 8:
                ahc ahcVar5 = (ahc) obj2;
                ((ArrayList) obj).add(rfc.j(0, ((pp2) this.b).O1));
                return;
            case 9:
                ahc ahcVar6 = (ahc) obj2;
                ((zp2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                yv2 yv2Var = (yv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                ahc ahcVar7 = (ahc) obj2;
                TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
                arrayList6.add(rfc.k(yv2Var.W));
                arrayList6.add(rfc.k(yv2Var.b));
                arrayList6.add(rfc.k(yv2Var.c));
                if (TextUtils.isEmpty(yv2Var.b0())) {
                    arrayList6.add(rfc.D(pl.I2(pl.U2(ag6.M0(2131748152, null)), bjc.k(X1, true), "%1$s")));
                } else if (yv2Var.L) {
                    arrayList6.add(rfc.D(pl.U2(ag6.a0("MobileVisibleInfo", null, 2131748151, bjc.k(X1, true)))));
                } else {
                    arrayList6.add(rfc.D(null));
                }
                if (yv2Var.J && yv2Var.L) {
                    rfc i14 = rfc.i(2, ag6.M0(2131754440, null));
                    i14.M(yv2Var.Y);
                    arrayList6.add(i14);
                    arrayList6.add(rfc.D(ag6.a0(null, null, 2131754439, bjc.k(X1, true))));
                }
                arrayList6.add(rfc.k(yv2Var.d));
                arrayList6.add(rfc.D(ag6.M0(2131754387, null)));
                if (!yv2Var.J) {
                    TLRPC.UserFull Y1 = yv2Var.getMessagesController().Y1(yv2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(rfc.k(yv2Var.G));
                    }
                    arrayList6.add(rfc.k(yv2Var.y));
                    arrayList6.add(rfc.k(yv2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(rfc.k(yv2Var.F));
                    }
                    arrayList6.add(rfc.D(null));
                    rfc e = rfc.e(1, ag6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(rfc.D(null));
                if (yv2Var.Z) {
                    pl.e3(new ov2(yv2Var, X1, (byte) 0));
                    yv2Var.Z = false;
                    pl.f3(new mv2(yv2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((oy2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                ky2 ky2Var = (ky2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                fkc fkcVar = (fkc) obj2;
                oy2 oy2Var = ky2Var.a;
                my2 my2Var = oy2Var.l;
                if (my2Var != null) {
                    String join = TextUtils.join("", oy2Var.o);
                    if (fkcVar != null) {
                        ty1Var = new ty1(ky2Var, fkcVar, (byte) 12);
                    }
                    my2Var.F(charSequence, join, ty1Var);
                    if (fkcVar == null) {
                        oy2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                o03 o03Var = (o03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ahc ahcVar8 = (ahc) obj2;
                ArrayList arrayList8 = o03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = pl.M(13.0f) + ((pl.q.y - a.getCurrentActionBarHeight()) - pl.M(68.0f));
                    int M2 = pl.M(88.0f) + o03Var.c2;
                    arrayList7.add(rfc.F(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) o03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(o03Var.T1) || l9a.W0(tL_help_country, pl.K3(o03Var.T1).toLowerCase())) {
                                i15 -= pl.M(44.0f);
                                boolean containsKey = o03Var.a2.containsKey(tL_help_country.iso2);
                                int i17 = n03.b;
                                rfc L = rfc.L(n03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(rfc.F(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                g33 g33Var = (g33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                ahc ahcVar9 = (ahc) obj2;
                arrayList9.add(rfc.k(g33Var.O1));
                arrayList9.add(rfc.D(null));
                ArrayList arrayList10 = g33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    cq1.p(2131749235, null, arrayList9);
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User X12 = kh7.s1(g33Var.a).X1(l);
                        if (X12 != null) {
                            int i18 = v9a.b;
                            rfc L2 = rfc.L(v9a.class);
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
                ahc ahcVar10 = (ahc) obj2;
                u1 u1Var = v33Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = v33Var.getContext();
                    hvb hvbVar = v33Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, j0f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    textView.setText(ag6.a0(null, null, 2131744032, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    jwb.X(textView, lvb.G6, hvbVar);
                    u1Var3.addView(textView, j0f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    jwb.X(textView2, lvb.j5, hvbVar);
                    textView2.setText(ag6.a0(null, null, 2131742829, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, j0f.t(-2, -2, 1, 28, 0, 28, 17));
                    v33Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(rfc.k(u1Var2));
                arrayList11.add(rfc.D(null));
                arrayList11.add(rfc.v(ag6.M0(2131743024, null)));
                String str4 = v33Var.S1;
                String M08 = ag6.M0(2131743025, null);
                int i19 = u33.b;
                rfc L3 = rfc.L(u33.class);
                L3.m = str4;
                L3.o = M08;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = v33Var.U1;
                String M09 = ag6.M0(2131743026, null);
                rfc L4 = rfc.L(u33.class);
                L4.m = spannableStringBuilder;
                L4.o = M09;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                if (v33Var.W1) {
                    if (v33Var.O1) {
                        i5 = 2131743021;
                    } else {
                        i5 = 2131743022;
                    }
                    str = ag6.M0(i5, null);
                }
                arrayList11.add(rfc.D(str));
                return;
            case 16:
                r63 r63Var = (r63) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    io9.r(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new q63(r63Var, currencyrates, (byte) 0));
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
                ahc ahcVar11 = (ahc) obj2;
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
                            String M010 = ag6.M0(2131745494, null);
                            if (jm3Var.Y) {
                                i7 = 2131745012;
                            } else {
                                i7 = 2131745011;
                            }
                            arrayList12.add(rfc.t(M010, ag6.M0(i7, null), new View.OnClickListener() {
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
                            arrayList12.add(rfc.s(ag6.M0(2131745494, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!jm3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            rfc x = rfc.x((TLObject) arrayList14.get(i21));
                            x.u = true;
                            x.I = wl3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(rfc.s(ag6.M0(2131745428, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            rfc rfcVar5 = new rfc(33);
                            rfcVar5.H = (e97) obj4;
                            arrayList12.add(rfcVar5);
                        }
                        if (jm3Var.e0) {
                            arrayList12.add(rfc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = sw6.d0(i20).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User X13 = kh7.s1(i20).X1(Long.valueOf(uh3.n(((TLRPC.TL_topPeer) arrayList15.get(i22)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                jm3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = ag6.M0(2131745492, null);
                        if (jm3Var.X) {
                            i6 = 2131745012;
                        } else {
                            i6 = 2131745011;
                        }
                        arrayList12.add(rfc.t(M011, ag6.M0(i6, null), new View.OnClickListener() {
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
                        arrayList12.add(rfc.s(ag6.M0(2131745492, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || jm3Var.X); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            rfc x2 = rfc.x(user3);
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
                        arrayList12.add(rfc.s(ag6.M0(2131745491, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            rfc x3 = rfc.x(user4);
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
                        arrayList12.add(rfc.p(29));
                        arrayList12.add(rfc.p(29));
                        arrayList12.add(rfc.p(29));
                    }
                    i8 = i25;
                } else if (im3Var.c || !im3Var.e) {
                    if (!z18) {
                        arrayList12.add(rfc.p(30));
                    }
                    arrayList12.add(rfc.p(29));
                    arrayList12.add(rfc.p(29));
                    arrayList12.add(rfc.p(29));
                    arrayList12.add(rfc.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(rfc.D(jm3Var.Z));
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
                ny3 ny3Var = (ny3) this.b;
                String str5 = (String) obj;
                ez3 ez3Var = ny3Var.r;
                ez3Var.h1 = str5;
                ez3Var.i1 = ((Integer) obj2).intValue();
                ny3Var.c.G(str5);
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
                MediaController z19 = MediaController.z();
                boolean z20 = fragmentContextView.W;
                w7 w7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                w7Var.getClass();
                z19.o0(z20, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
