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
public final class o92 implements lhc {
    public final byte a;
    public final Object b;

    public o92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        hf7 hf7Var;
        int i2;
        final d2a d2aVar = (d2a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        ArrayList arrayList2 = d2aVar.S;
        ArrayList arrayList3 = d2aVar.Y;
        int i3 = d2aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(d2aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = ve6.M0(2131745459, null);
                    if (d2aVar.X) {
                        i2 = 2131745060;
                    } else {
                        i2 = 2131745059;
                    }
                    arrayList.add(fdc.t(M0, ve6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            d2a d2aVar2 = d2aVar;
                            switch (b) {
                                case 0:
                                    d2aVar2.X = !d2aVar2.X;
                                    d2aVar2.O(true);
                                    if (d2aVar2.X) {
                                        gl.u1(d2aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    d2aVar2.W = !d2aVar2.W;
                                    d2aVar2.O(true);
                                    if (d2aVar2.W) {
                                        gl.u1(d2aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(fdc.s(ve6.M0(2131745459, null)));
                }
                int size = arrayList3.size();
                if (!d2aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    fdc x = fdc.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = fg7.s1(i3).O4;
            if (hashMap == null) {
                hf7Var = null;
            } else {
                hf7Var = (hf7) hashMap.get(0L);
            }
            if (hf7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = hf7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = fg7.s1(i3).M0(Long.valueOf(chat.id));
                        if (ae2.r0(chat) && (M02 == null || ae2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(fdc.s(ve6.M0(2131745431, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(fdc.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(fdc.p(30));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            arrayList.add(fdc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = d2aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = fg7.s1(i3).M0(Long.valueOf(chat2.id));
            if (ae2.r0(chat2) && (M03 == null || ae2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = d2aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = fg7.s1(i3).M0(Long.valueOf(chat3.id));
            if (ae2.r0(chat3) && (M04 == null || ae2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = d2aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = fg7.s1(i3).M0(Long.valueOf(chat4.id));
            if (ae2.r0(chat4) && (M05 == null || ae2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = ve6.M0(2131745534, null);
                if (d2aVar.W) {
                    i = 2131745060;
                } else {
                    i = 2131745059;
                }
                arrayList.add(fdc.t(M06, ve6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        d2a d2aVar2 = d2aVar;
                        switch (b) {
                            case 0:
                                d2aVar2.X = !d2aVar2.X;
                                d2aVar2.O(true);
                                if (d2aVar2.X) {
                                    gl.u1(d2aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                d2aVar2.W = !d2aVar2.W;
                                d2aVar2.O(true);
                                if (d2aVar2.W) {
                                    gl.u1(d2aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(fdc.s(ve6.M0(2131745534, null)));
            }
            int size7 = arrayList6.size();
            if (!d2aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(fdc.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(fdc.s(ve6.M0(2131745476, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                fdc fdcVar = new fdc(33);
                fdcVar.H = (a87) obj8;
                arrayList.add(fdcVar);
            }
            if (d2aVar.b0) {
                arrayList.add(fdc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        b2a b2aVar = (b2a) ((ym3) this.b);
        yk3 yk3Var = b2aVar.J0;
        gl.u1(yk3Var.getParentActivity().getCurrentFocus());
        ix5 L = ix5.L(yk3Var, (tz8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            ix5 M = L.M();
            M.b(2131231246, ve6.M0(2131753741, null), new jo1(L, (byte) 11), false);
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
            L.b(2131232096, ve6.M0(2131744897, null), new m10(L, M, (byte) 11), false);
        }
        L.b(2131232193, ve6.M0(2131754939, null), new du8(b2aVar, yk3Var, b2aVar.K0, L, (byte) 14), false);
        L.b(2131232076, ve6.M0(2131745953, null), new du8(b2aVar, yk3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232095, ve6.M0(2131746039, null), new os9(b2aVar, yk3Var, L, (byte) 9), false);
        if (ve6.a0) {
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
        yx3 yx3Var = (yx3) this.b;
        String str = (String) obj;
        jy3 jy3Var = yx3Var.s;
        jy3Var.h1 = str;
        jy3Var.i1 = ((Integer) obj2).intValue();
        yx3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        x34 x34Var = (x34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        g34 g34Var = x34Var.S1;
        if (g34Var != null && (g34Var.getDrawable() instanceof ks2)) {
            ks2 ks2Var = (ks2) x34Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            ls2 ls2Var = ks2Var.c;
            if (ls2Var.a != intValue) {
                ls2 ls2Var2 = ks2Var.g;
                if (ls2Var2 != null) {
                    ks2Var.c = ls2Var2;
                    ls2Var = ls2Var2;
                }
                if (ls2Var.a != intValue) {
                    ls2Var = new ls2(intValue, ls2Var.b ? 1 : 0);
                }
                ks2Var.g = ls2Var;
                lm lmVar = ks2Var.e;
                if (lmVar != null) {
                    lmVar.e(true, 0.0f);
                }
            }
            ls2 ls2Var3 = ks2Var.d;
            if (ls2Var3.a != intValue2) {
                ls2 ls2Var4 = ks2Var.h;
                if (ls2Var4 != null) {
                    ks2Var.d = ls2Var4;
                    ls2Var3 = ls2Var4;
                }
                if (ls2Var3.a != intValue2) {
                    ls2Var3 = new ls2(intValue2, ls2Var3.b ? 1 : 0);
                }
                ks2Var.h = ls2Var3;
                lm lmVar2 = ks2Var.f;
                if (lmVar2 != null) {
                    lmVar2.e(true, 0.0f);
                }
            }
            ks2Var.invalidateSelf();
            String str2 = (String) x34Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                zw3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) ms2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) ms2.a.get(num2.intValue());
                }
                sb.append(str3);
                zw3.j.put(str2, sb.toString());
            }
            zw3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        x24 x24Var = (x24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        ArrayList arrayList2 = x24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            q24 q24Var = (q24) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q24Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != x24Var.d) {
                    z = false;
                }
                int i2 = z24.b;
                fdc L = fdc.L(z24.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = q24Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != x24Var.d) {
                        z = false;
                    }
                    arrayList.add(z24.i(stickerSetCovered, q24Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        s34 s34Var = (s34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = s34Var.F;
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
                if (tL_messages_stickerSet.set.id != s34Var.d) {
                    z2 = false;
                }
                int i2 = z24.b;
                fdc L = fdc.L(z24.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z2;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = s34Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            q24 q24Var = (q24) obj4;
            TLRPC.StickerSet stickerSet = q24Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = q24Var.a;
                if (stickerSet.id == s34Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(z24.i(stickerSetCovered, q24Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        q44 q44Var = (q44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        String M0 = ve6.M0(2131743636, null);
        int i = 2;
        fdc fdcVar = new fdc(2);
        fdcVar.m = M0;
        fdcVar.k = 2131624296;
        arrayList.add(fdcVar);
        fdc i2 = fdc.i(1, ve6.M0(2131743639, null));
        i2.M(q44Var.c);
        arrayList.add(i2);
        if (q44Var.c) {
            arrayList.add(fdc.D(null));
            arrayList.add(fdc.v(ve6.M0(2131743635, null)));
            dl3 dl3Var = new dl3(q44Var, (byte) 7);
            int i3 = o44.b;
            fdc L = fdc.L(o44.class);
            L.d = 2;
            L.H = dl3Var;
            if (!q44Var.e) {
                if (q44Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            L.A = i;
            arrayList.add(L);
            arrayList.add(fdc.D(ve6.M0(2131743634, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        xg5 xg5Var = (xg5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        oec oecVar = (oec) obj2;
        arrayList.add(fdc.k(xg5Var.P1));
        arrayList.add(q84.i(ve6.M0(2131750824, null), ve6.M0(2131750825, null), 2131232180));
        arrayList.add(q84.i(ve6.M0(2131750822, null), gl.E2(gl.O2(ve6.M0(2131750823, null), -1, 0, new px3(xg5Var, (byte) 12), null), true), 2131232080));
        arrayList.add(q84.i(ve6.M0(2131750820, null), ve6.M0(2131750821, null), 2131231914));
        arrayList.add(q84.i(ve6.M0(2131750818, null), ve6.M0(2131750819, null), 2131231816));
        arrayList.add(fdc.E(gl.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        fdc j;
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
        gy1 gy1Var = null;
        String str = null;
        boolean z11 = true;
        int i8 = 0;
        switch (this.a) {
            case 0:
                u92 u92Var = (u92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                ArrayList arrayList2 = u92Var.G;
                zpb zpbVar = u92Var.e;
                if (zpbVar != null && u92Var.f != null) {
                    arrayList.add(fdc.j(1, zpbVar));
                    arrayList.add(fdc.l(2, u92Var.f));
                    int i9 = u92Var.Z;
                    if (i9 == 1 || i9 == 0 || u92Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) u92Var.H.get(i10)).booleanValue()) {
                                j = fdc.l(i10 + 100, view);
                            } else {
                                j = fdc.j(i10 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ha2 ha2Var = (ha2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    p31.b0(ha2Var).g0(tL_error, false);
                }
                gl.C2(ha2Var.k0);
                gl.C2(ha2Var.h0);
                gl.C2(ha2Var.j0);
                return;
            case 2:
                dg2 dg2Var = (dg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    dg2Var.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                gl.e3(new fg2((eh2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                gh2 gh2Var = (gh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                oec oecVar2 = (oec) obj2;
                oecVar2.G = true;
                arrayList3.add(fdc.l(-5, gh2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = gh2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        pp1.o(2131745279, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(fdc.f(ve6.M0(2131745276, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(fdc.f(ve6.M0(2131745275, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(fdc.f(ve6.M0(2131745277, null), ve6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(fdc.D(null));
                    }
                    oecVar2.V();
                    arrayList3.add(fdc.v(ve6.M0(2131752792, null)));
                    fdc y = fdc.y(-1, ve6.M0(2131752754, null));
                    y.M(gh2Var.W1);
                    arrayList3.add(y);
                    int i11 = gh2.b2;
                    fdc y2 = fdc.y(-2, ve6.M0(2131752749, null));
                    y2.M(!gh2Var.W1);
                    arrayList3.add(y2);
                    oecVar2.U();
                    arrayList3.add(fdc.D(null));
                    g51 g51Var = gh2Var.Q1;
                    if (g51Var != null) {
                        g51Var.a(arrayList3, oecVar2, true);
                    }
                    arrayList3.add(fdc.D(ve6.M0(2131752791, null)));
                    return;
                }
                return;
            case 5:
                final oh2 oh2Var = (oh2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                oec oecVar3 = (oec) obj2;
                LongSparseArray longSparseArray = oh2Var.O;
                String M0 = ve6.M0(2131752756, null);
                String M02 = ve6.M0(2131752755, null);
                fdc fdcVar = new fdc(2);
                fdcVar.m = M0;
                fdcVar.p = M02;
                fdcVar.n = "tg_superplaceholders_android_2";
                fdcVar.o = "🤖🏝️";
                fdcVar.A = 120;
                arrayList4.add(fdcVar);
                if (oh2Var.N != null) {
                    oecVar3.V();
                    long j2 = oh2Var.N.id;
                    fdc fdcVar2 = new fdc(13);
                    fdcVar2.y = j2;
                    fdcVar2.M(true);
                    fdcVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            oh2 oh2Var2 = oh2Var;
                            switch (b) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-14, true, new ih2(oh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-17, true, new ih2(oh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = oh2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(fdcVar2);
                    oecVar3.U();
                    z = true;
                } else {
                    oecVar3.V();
                    arrayList4.add(fdc.k(oh2Var.e));
                    longSparseArray.clear();
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < oh2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) oh2Var.d.d.get(i12);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                long j3 = user.id;
                                z3 = z13;
                                String str2 = oh2Var.E;
                                fdc fdcVar3 = new fdc(13);
                                fdcVar3.y = j3;
                                fdcVar3.o = str2;
                                arrayList4.add(fdcVar3);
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
                    for (int i13 = 0; i13 < oh2Var.d.e.size(); i13++) {
                        TLObject tLObject2 = (TLObject) oh2Var.d.e.get(i13);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = oh2Var.E;
                                fdc fdcVar4 = new fdc(13);
                                fdcVar4.y = j4;
                                fdcVar4.o = str3;
                                arrayList4.add(fdcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(oh2Var.f.getText().toString()) || oh2Var.d.e() || oh2Var.y)) {
                        arrayList4.add(fdc.k(oh2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = oh2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    oecVar3.U();
                }
                arrayList4.add(fdc.D(ve6.M0(2131752788, null)));
                oecVar3.V();
                fdc v = fdc.v(ve6.M0(2131752792, null));
                if (oh2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                fdc y3 = fdc.y(-1, ve6.M0(2131752754, null));
                y3.M(oh2Var.J);
                if (oh2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                fdc y4 = fdc.y(-2, ve6.M0(2131752749, null));
                y4.M(!oh2Var.J);
                if (oh2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                oecVar3.U();
                arrayList4.add(fdc.D(null));
                g51 g51Var2 = oh2Var.w;
                if (oh2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                g51Var2.a(arrayList4, oecVar3, z7);
                arrayList4.add(fdc.D(ve6.M0(2131752791, null)));
                if (oh2Var.N != null) {
                    oecVar3.V();
                    arrayList4.add(fdc.v(ve6.M0(2131752781, null)));
                    String M03 = ve6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = oh2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    fdc o = fdc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = oh2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.M(z8);
                    o.f = !oh2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            oh2 oh2Var2 = oh2Var;
                            switch (b2) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-14, true, new ih2(oh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-17, true, new ih2(oh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = oh2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (oh2Var.Q) {
                        fdc A = fdc.A(-5, ve6.M0(2131752770, null));
                        A.M(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        fdc A2 = fdc.A(-6, ve6.M0(2131752769, null));
                        A2.M(oh2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        fdc A3 = fdc.A(-7, ve6.M0(2131752771, null));
                        A3.M(oh2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        fdc A4 = fdc.A(-8, ve6.M0(2131752772, null));
                        A4.M(oh2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        fdc A5 = fdc.A(-9, ve6.M0(2131752773, null));
                        A5.M(oh2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ve6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = oh2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    fdc o2 = fdc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = oh2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.M(z9);
                    o2.f = !oh2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            oh2 oh2Var2 = oh2Var;
                            switch (b2) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-14, true, new ih2(oh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-17, true, new ih2(oh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = oh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (oh2Var.R) {
                        fdc A6 = fdc.A(-11, ve6.M0(2131752766, null));
                        A6.M(oh2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        fdc A7 = fdc.A(-12, ve6.M0(2131752767, null));
                        A7.M(oh2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        fdc A8 = fdc.A(-13, ve6.M0(2131752765, null));
                        A8.M(oh2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        fdc A9 = fdc.A(-14, ve6.M0(2131752763, null));
                        A9.M(oh2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ve6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = oh2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    fdc o3 = fdc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = oh2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.M(z10);
                    o3.f = !oh2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            oh2 oh2Var2 = oh2Var;
                            switch (b2) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-14, true, new ih2(oh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-17, true, new ih2(oh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = oh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (oh2Var.S) {
                        fdc A10 = fdc.A(-16, ve6.M0(2131752775, null));
                        A10.M(oh2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        fdc A11 = fdc.A(-17, ve6.M0(2131752779, null));
                        A11.M(oh2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        fdc A12 = fdc.A(-18, ve6.M0(2131752778, null));
                        A12.M(oh2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        fdc A13 = fdc.A(-19, ve6.M0(2131752777, null));
                        A13.M(oh2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        fdc A14 = fdc.A(-20, ve6.M0(2131752776, null));
                        A14.M(oh2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    fdc o4 = fdc.o(-21, ve6.M0(2131752762, null), "");
                    o4.M(oh2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            oh2 oh2Var2 = oh2Var;
                            switch (b2) {
                                case 0:
                                    oh2Var2.N = null;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = oh2Var2.K;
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
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = oh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-14, true, new ih2(oh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = oh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        oh2Var2.c.g3.O(true);
                                        oh2Var2.Z(true);
                                        return;
                                    }
                                    oh2Var2.Y(-17, true, new ih2(oh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = oh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    oh2Var2.c.g3.O(true);
                                    oh2Var2.Z(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    oecVar3.U();
                    arrayList4.add(fdc.C(-4, null));
                    arrayList4.add(fdc.C(-5, null));
                    arrayList4.add(fdc.C(-6, null));
                    arrayList4.add(fdc.C(-7, null));
                    return;
                }
                return;
            case 6:
                ((ap4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                mo2 mo2Var = (mo2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                oec oecVar4 = (oec) obj2;
                arrayList5.add(fdc.F(0, gl.M(12.0f)));
                arrayList5.add(fdc.j(1, mo2Var.Q1));
                arrayList5.add(fdc.F(2, gl.M(12.0f)));
                arrayList5.add(fdc.u(3, ve6.M0(2131751904, null)));
                mo2Var.T1 = arrayList5.size();
                String M06 = ve6.M0(2131751903, null);
                boolean z15 = mo2Var.S1;
                if (z15) {
                    i3 = 2131751902;
                } else {
                    i3 = 2131751901;
                }
                fdc z16 = fdc.z(151, M06, ve6.M0(i3, null));
                z16.M(!mo2Var.P1);
                arrayList5.add(z16);
                String M07 = ve6.M0(2131751907, null);
                if (z15) {
                    i4 = 2131751906;
                } else {
                    i4 = 2131751905;
                }
                fdc z17 = fdc.z(150, M07, ve6.M0(i4, null));
                z17.M(mo2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(fdc.C(6, ve6.M0(2131751908, null)));
                return;
            case 8:
                oec oecVar5 = (oec) obj2;
                ((ArrayList) obj).add(fdc.j(0, ((bp2) this.b).O1));
                return;
            case 9:
                oec oecVar6 = (oec) obj2;
                ((lp2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                fv2 fv2Var = (fv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                oec oecVar7 = (oec) obj2;
                TLRPC.User X1 = fv2Var.getMessagesController().X1(Long.valueOf(fv2Var.I));
                arrayList6.add(fdc.k(fv2Var.W));
                arrayList6.add(fdc.k(fv2Var.b));
                arrayList6.add(fdc.k(fv2Var.c));
                if (TextUtils.isEmpty(fv2Var.a0())) {
                    arrayList6.add(fdc.D(gl.H2(gl.T2(ve6.M0(2131748155, null)), ogc.k(X1, true), "%1$s")));
                } else if (fv2Var.L) {
                    arrayList6.add(fdc.D(gl.T2(ve6.a0("MobileVisibleInfo", null, 2131748154, ogc.k(X1, true)))));
                } else {
                    arrayList6.add(fdc.D(null));
                }
                if (fv2Var.J && fv2Var.L) {
                    fdc i14 = fdc.i(2, ve6.M0(2131754440, null));
                    i14.M(fv2Var.Y);
                    arrayList6.add(i14);
                    arrayList6.add(fdc.D(ve6.a0(null, null, 2131754439, ogc.k(X1, true))));
                }
                arrayList6.add(fdc.k(fv2Var.d));
                arrayList6.add(fdc.D(ve6.M0(2131754387, null)));
                if (!fv2Var.J) {
                    TLRPC.UserFull Y1 = fv2Var.getMessagesController().Y1(fv2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(fdc.k(fv2Var.G));
                    }
                    arrayList6.add(fdc.k(fv2Var.y));
                    arrayList6.add(fdc.k(fv2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(fdc.k(fv2Var.F));
                    }
                    arrayList6.add(fdc.D(null));
                    fdc e = fdc.e(1, ve6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(fdc.D(null));
                if (fv2Var.Z) {
                    gl.d3(new vu2(fv2Var, X1, (byte) 0));
                    fv2Var.Z = false;
                    gl.e3(new tu2(fv2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((vx2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                rx2 rx2Var = (rx2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                shc shcVar = (shc) obj2;
                vx2 vx2Var = rx2Var.a;
                tx2 tx2Var = vx2Var.l;
                if (tx2Var != null) {
                    String join = TextUtils.join("", vx2Var.o);
                    if (shcVar != null) {
                        gy1Var = new gy1(rx2Var, shcVar, (byte) 12);
                    }
                    tx2Var.E(charSequence, join, gy1Var);
                    if (shcVar == null) {
                        vx2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                vz2 vz2Var = (vz2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                oec oecVar8 = (oec) obj2;
                ArrayList arrayList8 = vz2Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = gl.M(13.0f) + ((gl.q.y - a.getCurrentActionBarHeight()) - gl.M(68.0f));
                    int M2 = gl.M(88.0f) + vz2Var.c2;
                    arrayList7.add(fdc.F(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) vz2Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(vz2Var.T1) || o7a.W0(tL_help_country, gl.J3(vz2Var.T1).toLowerCase())) {
                                i15 -= gl.M(44.0f);
                                boolean containsKey = vz2Var.a2.containsKey(tL_help_country.iso2);
                                int i17 = uz2.b;
                                fdc L = fdc.L(uz2.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(fdc.F(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                n23 n23Var = (n23) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                oec oecVar9 = (oec) obj2;
                arrayList9.add(fdc.k(n23Var.O1));
                arrayList9.add(fdc.D(null));
                ArrayList arrayList10 = n23Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    pp1.o(2131749235, null, arrayList9);
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User X12 = fg7.s1(n23Var.a).X1(l);
                        if (X12 != null) {
                            int i18 = y7a.b;
                            fdc L2 = fdc.L(y7a.class);
                            L2.H = X12;
                            L2.M(n23Var.S1.contains(l));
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
                c33 c33Var = (c33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                oec oecVar10 = (oec) obj2;
                u1 u1Var = c33Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = c33Var.getContext();
                    ysb ysbVar = c33Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, uxe.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    textView.setText(ve6.a0(null, null, 2131744083, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    aub.X(textView, ctb.G6, ysbVar);
                    u1Var3.addView(textView, uxe.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    aub.X(textView2, ctb.j5, ysbVar);
                    textView2.setText(ve6.a0(null, null, 2131742880, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, uxe.t(-2, -2, 1, 28, 0, 28, 17));
                    c33Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(fdc.k(u1Var2));
                arrayList11.add(fdc.D(null));
                arrayList11.add(fdc.v(ve6.M0(2131743075, null)));
                String str4 = c33Var.S1;
                String M08 = ve6.M0(2131743076, null);
                int i19 = b33.b;
                fdc L3 = fdc.L(b33.class);
                L3.m = str4;
                L3.o = M08;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = c33Var.U1;
                String M09 = ve6.M0(2131743077, null);
                fdc L4 = fdc.L(b33.class);
                L4.m = spannableStringBuilder;
                L4.o = M09;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                if (c33Var.W1) {
                    if (c33Var.O1) {
                        i5 = 2131743072;
                    } else {
                        i5 = 2131743073;
                    }
                    str = ve6.M0(i5, null);
                }
                arrayList11.add(fdc.D(str));
                return;
            case 16:
                y53 y53Var = (y53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    mm9.r(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.c(new x53(y53Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                yk3 yk3Var = (yk3) this.b;
                Long l2 = (Long) obj2;
                yk3Var.R1 = (Long) obj;
                yk3Var.p5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final ql3 ql3Var = (ql3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                oec oecVar11 = (oec) obj2;
                int i20 = ql3Var.Q;
                dl3 dl3Var = ql3Var.k0;
                pl3 pl3Var = ql3Var.T;
                ArrayList arrayList13 = ql3Var.W;
                boolean z18 = ql3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(ql3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(ql3Var.U);
                    arrayList14.addAll(ql3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = ve6.M0(2131745542, null);
                            if (ql3Var.Y) {
                                i7 = 2131745060;
                            } else {
                                i7 = 2131745059;
                            }
                            arrayList12.add(fdc.t(M010, ve6.M0(i7, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    ql3 ql3Var2 = ql3Var;
                                    switch (b2) {
                                        case 0:
                                            ql3Var2.Y = !ql3Var2.Y;
                                            ql3Var2.O(true);
                                            return;
                                        default:
                                            ql3Var2.X = !ql3Var2.X;
                                            ql3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(fdc.s(ve6.M0(2131745542, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!ql3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            fdc x = fdc.x((TLObject) arrayList14.get(i21));
                            x.u = true;
                            x.I = dl3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(fdc.s(ve6.M0(2131745476, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            fdc fdcVar5 = new fdc(33);
                            fdcVar5.H = (a87) obj4;
                            arrayList12.add(fdcVar5);
                        }
                        if (ql3Var.e0) {
                            arrayList12.add(fdc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = ov6.d0(i20).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User X13 = fg7.s1(i20).X1(Long.valueOf(bh3.n(((TLRPC.TL_topPeer) arrayList15.get(i22)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                ql3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = ve6.M0(2131745540, null);
                        if (ql3Var.X) {
                            i6 = 2131745060;
                        } else {
                            i6 = 2131745059;
                        }
                        arrayList12.add(fdc.t(M011, ve6.M0(i6, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                ql3 ql3Var2 = ql3Var;
                                switch (b2) {
                                    case 0:
                                        ql3Var2.Y = !ql3Var2.Y;
                                        ql3Var2.O(true);
                                        return;
                                    default:
                                        ql3Var2.X = !ql3Var2.X;
                                        ql3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(fdc.s(ve6.M0(2131745540, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || ql3Var.X); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            fdc x2 = fdc.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = dl3Var;
                            arrayList12.add(x2);
                        }
                        i23++;
                    }
                }
                hashSet.clear();
                ql3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = pl3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(fdc.s(ve6.M0(2131745539, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            fdc x3 = fdc.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = dl3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i8++;
                    }
                    if (pl3Var.c || !pl3Var.e) {
                        arrayList12.add(fdc.p(29));
                        arrayList12.add(fdc.p(29));
                        arrayList12.add(fdc.p(29));
                    }
                    i8 = i25;
                } else if (pl3Var.c || !pl3Var.e) {
                    if (!z18) {
                        arrayList12.add(fdc.p(30));
                    }
                    arrayList12.add(fdc.p(29));
                    arrayList12.add(fdc.p(29));
                    arrayList12.add(fdc.p(29));
                    arrayList12.add(fdc.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(fdc.D(ql3Var.Z));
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
                sx3 sx3Var = (sx3) this.b;
                String str5 = (String) obj;
                jy3 jy3Var = sx3Var.r;
                jy3Var.h1 = str5;
                jy3Var.i1 = ((Integer) obj2).intValue();
                sx3Var.c.G(str5);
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
                v7 v7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                v7Var.getClass();
                z19.o0(z20, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
