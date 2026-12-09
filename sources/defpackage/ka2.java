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
public final class ka2 implements zkc {
    public final byte a;
    public final Object b;

    public ka2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        zh7 zh7Var;
        int i2;
        final f5a f5aVar = (f5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        ArrayList arrayList2 = f5aVar.S;
        ArrayList arrayList3 = f5aVar.Y;
        int i3 = f5aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(f5aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = kh6.M0(2131745403, null);
                    if (f5aVar.X) {
                        i2 = 2131745004;
                    } else {
                        i2 = 2131745003;
                    }
                    arrayList.add(sgc.t(M0, kh6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            f5a f5aVar2 = f5aVar;
                            switch (b) {
                                case 0:
                                    f5aVar2.X = !f5aVar2.X;
                                    f5aVar2.O(true);
                                    if (f5aVar2.X) {
                                        bm.w1(f5aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    f5aVar2.W = !f5aVar2.W;
                                    f5aVar2.O(true);
                                    if (f5aVar2.W) {
                                        bm.w1(f5aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(sgc.s(kh6.M0(2131745403, null)));
                }
                int size = arrayList3.size();
                if (!f5aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    sgc x = sgc.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = xi7.s1(i3).S4;
            if (hashMap == null) {
                zh7Var = null;
            } else {
                zh7Var = (zh7) hashMap.get(0L);
            }
            if (zh7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = zh7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = xi7.s1(i3).M0(Long.valueOf(chat.id));
                        if (we2.r0(chat) && (M02 == null || we2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(sgc.s(kh6.M0(2131745375, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(sgc.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(sgc.p(30));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = f5aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = xi7.s1(i3).M0(Long.valueOf(chat2.id));
            if (we2.r0(chat2) && (M03 == null || we2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = f5aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = xi7.s1(i3).M0(Long.valueOf(chat3.id));
            if (we2.r0(chat3) && (M04 == null || we2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = f5aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = xi7.s1(i3).M0(Long.valueOf(chat4.id));
            if (we2.r0(chat4) && (M05 == null || we2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = kh6.M0(2131745478, null);
                if (f5aVar.W) {
                    i = 2131745004;
                } else {
                    i = 2131745003;
                }
                arrayList.add(sgc.t(M06, kh6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        f5a f5aVar2 = f5aVar;
                        switch (b) {
                            case 0:
                                f5aVar2.X = !f5aVar2.X;
                                f5aVar2.O(true);
                                if (f5aVar2.X) {
                                    bm.w1(f5aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                f5aVar2.W = !f5aVar2.W;
                                f5aVar2.O(true);
                                if (f5aVar2.W) {
                                    bm.w1(f5aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(sgc.s(kh6.M0(2131745478, null)));
            }
            int size7 = arrayList6.size();
            if (!f5aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(sgc.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(sgc.s(kh6.M0(2131745420, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                sgc sgcVar = new sgc(33);
                sgcVar.H = (pa7) obj8;
                arrayList.add(sgcVar);
            }
            if (f5aVar.b0) {
                arrayList.add(sgc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        d5a d5aVar = (d5a) ((zn3) this.b);
        bm3 bm3Var = d5aVar.J0;
        bm.w1(bm3Var.getParentActivity().getCurrentFocus());
        wz5 L = wz5.L(bm3Var, (m39) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            wz5 M = L.M();
            M.b(2131231246, kh6.M0(2131753741, null), new zo1(L, (byte) 7), false);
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
            L.b(2131232098, kh6.M0(2131744838, null), new k20(L, M, (byte) 11), false);
        }
        L.b(2131232195, kh6.M0(2131754939, null), new nx8(d5aVar, bm3Var, d5aVar.K0, L, (byte) 14), false);
        L.b(2131232078, kh6.M0(2131745898, null), new nx8(d5aVar, bm3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232097, kh6.M0(2131745986, null), new zt9(d5aVar, bm3Var, L, (byte) 11), false);
        if (kh6.a0) {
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
        bz3 bz3Var = (bz3) this.b;
        String str = (String) obj;
        mz3 mz3Var = bz3Var.s;
        mz3Var.h1 = str;
        mz3Var.i1 = ((Integer) obj2).intValue();
        bz3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        a54 a54Var = (a54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        j44 j44Var = a54Var.S1;
        if (j44Var != null && (j44Var.getDrawable() instanceof mt2)) {
            mt2 mt2Var = (mt2) a54Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            nt2 nt2Var = mt2Var.c;
            if (nt2Var.a != intValue) {
                nt2 nt2Var2 = mt2Var.g;
                if (nt2Var2 != null) {
                    mt2Var.c = nt2Var2;
                    nt2Var = nt2Var2;
                }
                if (nt2Var.a != intValue) {
                    nt2Var = new nt2(intValue, nt2Var.b ? 1 : 0);
                }
                mt2Var.g = nt2Var;
                gn gnVar = mt2Var.e;
                if (gnVar != null) {
                    gnVar.e(true, 0.0f);
                }
            }
            nt2 nt2Var3 = mt2Var.d;
            if (nt2Var3.a != intValue2) {
                nt2 nt2Var4 = mt2Var.h;
                if (nt2Var4 != null) {
                    mt2Var.d = nt2Var4;
                    nt2Var3 = nt2Var4;
                }
                if (nt2Var3.a != intValue2) {
                    nt2Var3 = new nt2(intValue2, nt2Var3.b ? 1 : 0);
                }
                mt2Var.h = nt2Var3;
                gn gnVar2 = mt2Var.f;
                if (gnVar2 != null) {
                    gnVar2.e(true, 0.0f);
                }
            }
            mt2Var.invalidateSelf();
            String str2 = (String) a54Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                dy3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) ot2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) ot2.a.get(num2.intValue());
                }
                sb.append(str3);
                dy3.j.put(str2, sb.toString());
            }
            dy3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        a44 a44Var = (a44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        ArrayList arrayList2 = a44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            t34 t34Var = (t34) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = t34Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != a44Var.d) {
                    z = false;
                }
                int i2 = c44.b;
                sgc L = sgc.L(c44.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z;
                arrayList.add(L);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = t34Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != a44Var.d) {
                        z = false;
                    }
                    arrayList.add(c44.i(stickerSetCovered, t34Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        v44 v44Var = (v44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = v44Var.F;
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
                if (tL_messages_stickerSet.set.id != v44Var.d) {
                    z2 = false;
                }
                int i2 = c44.b;
                sgc L = sgc.L(c44.class);
                long j = tL_messages_stickerSet.set.id;
                L.d = (int) ((j >>> 32) ^ j);
                L.C = j;
                L.H = tL_messages_stickerSet;
                L.e = z2;
                arrayList.add(L);
            }
        }
        ArrayList arrayList3 = v44Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            t34 t34Var = (t34) obj4;
            TLRPC.StickerSet stickerSet = t34Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = t34Var.a;
                if (stickerSet.id == v44Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(c44.i(stickerSetCovered, t34Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        t54 t54Var = (t54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        String M0 = kh6.M0(2131743577, null);
        int i = 2;
        sgc sgcVar = new sgc(2);
        sgcVar.m = M0;
        sgcVar.k = 2131624297;
        arrayList.add(sgcVar);
        sgc i2 = sgc.i(1, kh6.M0(2131743580, null));
        i2.M(t54Var.c);
        arrayList.add(i2);
        if (t54Var.c) {
            arrayList.add(sgc.D(null));
            arrayList.add(sgc.v(kh6.M0(2131743576, null)));
            gm3 gm3Var = new gm3(t54Var, (byte) 7);
            int i3 = r54.b;
            sgc L = sgc.L(r54.class);
            L.d = 2;
            L.H = gm3Var;
            if (!t54Var.e) {
                if (t54Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            L.A = i;
            arrayList.add(L);
            arrayList.add(sgc.D(kh6.M0(2131743575, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        kj5 kj5Var = (kj5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        bic bicVar = (bic) obj2;
        arrayList.add(sgc.k(kj5Var.P1));
        arrayList.add(s94.i(kh6.M0(2131750825, null), kh6.M0(2131750826, null), 2131232182));
        arrayList.add(s94.i(kh6.M0(2131750823, null), bm.G2(bm.Q2(kh6.M0(2131750824, null), -1, 0, new ux3(kj5Var, (byte) 15), null), true), 2131232082));
        arrayList.add(s94.i(kh6.M0(2131750821, null), kh6.M0(2131750822, null), 2131231915));
        arrayList.add(s94.i(kh6.M0(2131750819, null), kh6.M0(2131750820, null), 2131231817));
        arrayList.add(sgc.E(bm.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        sgc j;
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
        xx1 xx1Var = null;
        String str = null;
        boolean z11 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                qa2 qa2Var = (qa2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                ArrayList arrayList2 = qa2Var.G;
                ktb ktbVar = qa2Var.e;
                if (ktbVar != null && qa2Var.f != null) {
                    arrayList.add(sgc.j(1, ktbVar));
                    arrayList.add(sgc.l(2, qa2Var.f));
                    int i10 = qa2Var.Z;
                    if (i10 == 1 || i10 == 0 || qa2Var.a) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            View view = (View) arrayList2.get(i11);
                            if (((Boolean) qa2Var.H.get(i11)).booleanValue()) {
                                j = sgc.l(i11 + 100, view);
                            } else {
                                j = sgc.j(i11 + 100, view);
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
                    m41.b0(eb2Var).g0(tL_error, false);
                }
                bm.E2(eb2Var.k0);
                bm.E2(eb2Var.h0);
                bm.E2(eb2Var.j0);
                return;
            case 2:
                zg2 zg2Var = (zg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    zg2Var.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                bm.g3(new bh2((ai2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                ci2 ci2Var = (ci2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                bic bicVar2 = (bic) obj2;
                bicVar2.G = true;
                arrayList3.add(sgc.l(-5, ci2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = ci2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(sgc.v(kh6.M0(2131745223, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(sgc.f(kh6.M0(2131745220, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(sgc.f(kh6.M0(2131745219, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(sgc.f(kh6.M0(2131745221, null), kh6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(sgc.D(null));
                    }
                    bicVar2.V();
                    arrayList3.add(sgc.v(kh6.M0(2131752793, null)));
                    sgc y = sgc.y(-1, kh6.M0(2131752755, null));
                    y.M(ci2Var.W1);
                    arrayList3.add(y);
                    int i12 = ci2.b2;
                    sgc y2 = sgc.y(-2, kh6.M0(2131752750, null));
                    y2.M(!ci2Var.W1);
                    arrayList3.add(y2);
                    bicVar2.U();
                    arrayList3.add(sgc.D(null));
                    d61 d61Var = ci2Var.Q1;
                    if (d61Var != null) {
                        d61Var.a(arrayList3, bicVar2, true);
                    }
                    arrayList3.add(sgc.D(kh6.M0(2131752792, null)));
                    return;
                }
                return;
            case 5:
                final ki2 ki2Var = (ki2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                bic bicVar3 = (bic) obj2;
                LongSparseArray longSparseArray = ki2Var.O;
                String M0 = kh6.M0(2131752757, null);
                String M02 = kh6.M0(2131752756, null);
                sgc sgcVar = new sgc(2);
                sgcVar.m = M0;
                sgcVar.p = M02;
                sgcVar.n = "tg_superplaceholders_android_2";
                sgcVar.o = "🤖🏝️";
                sgcVar.A = 120;
                arrayList4.add(sgcVar);
                if (ki2Var.N != null) {
                    bicVar3.V();
                    long j2 = ki2Var.N.id;
                    sgc sgcVar2 = new sgc(13);
                    sgcVar2.y = j2;
                    sgcVar2.M(true);
                    sgcVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            ki2 ki2Var2 = ki2Var;
                            switch (b) {
                                case 0:
                                    ki2Var2.N = null;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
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
                                    ki2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = ki2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-14, true, new ei2(ki2Var2, (byte) 2));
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
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-17, true, new ei2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = ki2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(sgcVar2);
                    bicVar3.U();
                    z = true;
                } else {
                    bicVar3.V();
                    arrayList4.add(sgc.k(ki2Var.e));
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
                                sgc sgcVar3 = new sgc(13);
                                sgcVar3.y = j3;
                                sgcVar3.o = str2;
                                arrayList4.add(sgcVar3);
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
                                sgc sgcVar4 = new sgc(13);
                                sgcVar4.y = j4;
                                sgcVar4.o = str3;
                                arrayList4.add(sgcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(ki2Var.f.getText().toString()) || ki2Var.d.e() || ki2Var.y)) {
                        arrayList4.add(sgc.k(ki2Var.n));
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
                    bicVar3.U();
                }
                arrayList4.add(sgc.D(kh6.M0(2131752789, null)));
                bicVar3.V();
                sgc v = sgc.v(kh6.M0(2131752793, null));
                if (ki2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                sgc y3 = sgc.y(-1, kh6.M0(2131752755, null));
                y3.M(ki2Var.J);
                if (ki2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                sgc y4 = sgc.y(-2, kh6.M0(2131752750, null));
                y4.M(!ki2Var.J);
                if (ki2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                bicVar3.U();
                arrayList4.add(sgc.D(null));
                d61 d61Var2 = ki2Var.w;
                if (ki2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                d61Var2.a(arrayList4, bicVar3, z7);
                arrayList4.add(sgc.D(kh6.M0(2131752792, null)));
                if (ki2Var.N != null) {
                    bicVar3.V();
                    arrayList4.add(sgc.v(kh6.M0(2131752782, null)));
                    String M03 = kh6.M0(2131752769, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = ki2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    sgc o = sgc.o(-4, M03, sb.toString());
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
                                    ki2Var2.a0(true);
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
                                    ki2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-14, true, new ei2(ki2Var2, (byte) 2));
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
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-17, true, new ei2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = ki2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (ki2Var.Q) {
                        sgc A = sgc.A(-5, kh6.M0(2131752771, null));
                        A.M(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        sgc A2 = sgc.A(-6, kh6.M0(2131752770, null));
                        A2.M(ki2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        sgc A3 = sgc.A(-7, kh6.M0(2131752772, null));
                        A3.M(ki2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        sgc A4 = sgc.A(-8, kh6.M0(2131752773, null));
                        A4.M(ki2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        sgc A5 = sgc.A(-9, kh6.M0(2131752774, null));
                        A5.M(ki2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = kh6.M0(2131752765, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = ki2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    sgc o2 = sgc.o(-10, M04, sb2.toString());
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
                                    ki2Var2.a0(true);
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
                                    ki2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-14, true, new ei2(ki2Var2, (byte) 2));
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
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-17, true, new ei2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (ki2Var.R) {
                        sgc A6 = sgc.A(-11, kh6.M0(2131752767, null));
                        A6.M(ki2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        sgc A7 = sgc.A(-12, kh6.M0(2131752768, null));
                        A7.M(ki2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        sgc A8 = sgc.A(-13, kh6.M0(2131752766, null));
                        A8.M(ki2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        sgc A9 = sgc.A(-14, kh6.M0(2131752764, null));
                        A9.M(ki2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = kh6.M0(2131752781, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = ki2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    sgc o3 = sgc.o(-15, M05, sb3.toString());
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
                                    ki2Var2.a0(true);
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
                                    ki2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-14, true, new ei2(ki2Var2, (byte) 2));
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
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-17, true, new ei2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (ki2Var.S) {
                        sgc A10 = sgc.A(-16, kh6.M0(2131752776, null));
                        A10.M(ki2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        sgc A11 = sgc.A(-17, kh6.M0(2131752780, null));
                        A11.M(ki2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        sgc A12 = sgc.A(-18, kh6.M0(2131752779, null));
                        A12.M(ki2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        sgc A13 = sgc.A(-19, kh6.M0(2131752778, null));
                        A13.M(ki2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        sgc A14 = sgc.A(-20, kh6.M0(2131752777, null));
                        A14.M(ki2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    sgc o4 = sgc.o(-21, kh6.M0(2131752763, null), "");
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
                                    ki2Var2.a0(true);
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
                                    ki2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = ki2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        ki2Var2.c.h3.O(true);
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-14, true, new ei2(ki2Var2, (byte) 2));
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
                                        ki2Var2.a0(true);
                                        return;
                                    }
                                    ki2Var2.Z(-17, true, new ei2(ki2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = ki2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    ki2Var2.c.h3.O(true);
                                    ki2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    bicVar3.U();
                    arrayList4.add(sgc.C(-4, null));
                    arrayList4.add(sgc.C(-5, null));
                    arrayList4.add(sgc.C(-6, null));
                    arrayList4.add(sgc.C(-7, null));
                    return;
                }
                return;
            case 6:
                ((kt4) this.b).H(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                jp2 jp2Var = (jp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                bic bicVar4 = (bic) obj2;
                arrayList5.add(sgc.F(0, bm.M(12.0f)));
                arrayList5.add(sgc.j(1, jp2Var.Q1));
                arrayList5.add(sgc.F(2, bm.M(12.0f)));
                arrayList5.add(sgc.u(3, kh6.M0(2131751905, null)));
                jp2Var.T1 = arrayList5.size();
                String M06 = kh6.M0(2131751904, null);
                boolean z15 = jp2Var.S1;
                if (z15) {
                    i4 = 2131751903;
                } else {
                    i4 = 2131751902;
                }
                sgc z16 = sgc.z(151, M06, kh6.M0(i4, null));
                z16.M(!jp2Var.P1);
                arrayList5.add(z16);
                String M07 = kh6.M0(2131751908, null);
                if (z15) {
                    i5 = 2131751907;
                } else {
                    i5 = 2131751906;
                }
                sgc z17 = sgc.z(150, M07, kh6.M0(i5, null));
                z17.M(jp2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(sgc.C(6, kh6.M0(2131751909, null)));
                return;
            case 8:
                bic bicVar5 = (bic) obj2;
                ((ArrayList) obj).add(sgc.j(0, ((yp2) this.b).O1));
                return;
            case 9:
                bic bicVar6 = (bic) obj2;
                ((iq2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                iw2 iw2Var = (iw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                bic bicVar7 = (bic) obj2;
                TLRPC.User X1 = iw2Var.getMessagesController().X1(Long.valueOf(iw2Var.I));
                arrayList6.add(sgc.k(iw2Var.W));
                arrayList6.add(sgc.k(iw2Var.b));
                arrayList6.add(sgc.k(iw2Var.c));
                if (TextUtils.isEmpty(iw2Var.b0())) {
                    arrayList6.add(sgc.D(bm.J2(bm.V2(kh6.M0(2131748144, null)), bkc.k(X1, true), "%1$s")));
                } else if (iw2Var.L) {
                    arrayList6.add(sgc.D(bm.V2(kh6.a0("MobileVisibleInfo", null, 2131748143, bkc.k(X1, true)))));
                } else {
                    arrayList6.add(sgc.D(null));
                }
                if (iw2Var.J && iw2Var.L) {
                    sgc i15 = sgc.i(2, kh6.M0(2131754440, null));
                    i15.M(iw2Var.Y);
                    arrayList6.add(i15);
                    arrayList6.add(sgc.D(kh6.a0(null, null, 2131754439, bkc.k(X1, true))));
                }
                arrayList6.add(sgc.k(iw2Var.d));
                arrayList6.add(sgc.D(kh6.M0(2131754387, null)));
                if (!iw2Var.J) {
                    TLRPC.UserFull Y1 = iw2Var.getMessagesController().Y1(iw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(sgc.k(iw2Var.G));
                    }
                    arrayList6.add(sgc.k(iw2Var.y));
                    arrayList6.add(sgc.k(iw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(sgc.k(iw2Var.F));
                    }
                    arrayList6.add(sgc.D(null));
                    sgc e = sgc.e(1, kh6.M0(2131751510, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(sgc.D(null));
                if (iw2Var.Z) {
                    bm.f3(new yv2(iw2Var, X1, (byte) 0));
                    iw2Var.Z = false;
                    bm.g3(new wv2(iw2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((yy2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                uy2 uy2Var = (uy2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                glc glcVar = (glc) obj2;
                yy2 yy2Var = uy2Var.a;
                wy2 wy2Var = yy2Var.l;
                if (wy2Var != null) {
                    String join = TextUtils.join("", yy2Var.o);
                    if (glcVar != null) {
                        xx1Var = new xx1(uy2Var, glcVar, (byte) 13);
                    }
                    wy2Var.w(charSequence, join, xx1Var);
                    if (glcVar == null) {
                        yy2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                y03 y03Var = (y03) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                bic bicVar8 = (bic) obj2;
                ArrayList arrayList8 = y03Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = bm.M(13.0f) + ((bm.q.y - a.getCurrentActionBarHeight()) - bm.M(68.0f));
                    int M2 = bm.M(88.0f) + y03Var.c2;
                    arrayList7.add(sgc.F(0, M2));
                    int i16 = M - M2;
                    int size = arrayList8.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj3 = arrayList8.get(i17);
                        i17++;
                        for (TLRPC.TL_help_country tL_help_country : (List) y03Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(y03Var.T1) || raa.W0(tL_help_country, bm.L3(y03Var.T1).toLowerCase())) {
                                i16 -= bm.M(44.0f);
                                boolean containsKey = y03Var.a2.containsKey(tL_help_country.iso2);
                                int i18 = x03.b;
                                sgc L = sgc.L(x03.class);
                                L.m = tL_help_country.iso2;
                                L.H = tL_help_country;
                                L.e = containsKey;
                                arrayList7.add(L);
                            }
                        }
                    }
                    arrayList7.add(sgc.F(1, Math.max(0, i16)));
                    return;
                }
                return;
            case 14:
                r33 r33Var = (r33) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                bic bicVar9 = (bic) obj2;
                arrayList9.add(sgc.k(r33Var.O1));
                arrayList9.add(sgc.D(null));
                ArrayList arrayList10 = r33Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(sgc.v(kh6.M0(2131749227, null)));
                    while (i9 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i9);
                        l.getClass();
                        TLRPC.User X12 = xi7.s1(r33Var.a).X1(l);
                        if (X12 != null) {
                            int i19 = bba.b;
                            sgc L2 = sgc.L(bba.class);
                            L2.H = X12;
                            L2.M(r33Var.S1.contains(l));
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
                g43 g43Var = (g43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                bic bicVar10 = (bic) obj2;
                u1 u1Var = g43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = g43Var.getContext();
                    iwb iwbVar = g43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624327, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, k1f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    textView.setText(kh6.a0(null, null, 2131744024, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    lxb.X(textView, nwb.G6, iwbVar);
                    u1Var3.addView(textView, k1f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    lxb.X(textView2, nwb.j5, iwbVar);
                    textView2.setText(kh6.a0(null, null, 2131742821, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, k1f.t(-2, -2, 1, 28, 0, 28, 17));
                    g43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(sgc.k(u1Var2));
                arrayList11.add(sgc.D(null));
                arrayList11.add(sgc.v(kh6.M0(2131743016, null)));
                String str4 = g43Var.S1;
                String M08 = kh6.M0(2131743017, null);
                int i20 = f43.b;
                sgc L3 = sgc.L(f43.class);
                L3.m = str4;
                L3.o = M08;
                L3.j = false;
                L3.g = false;
                arrayList11.add(L3);
                SpannableStringBuilder spannableStringBuilder = g43Var.U1;
                String M09 = kh6.M0(2131743018, null);
                sgc L4 = sgc.L(f43.class);
                L4.m = spannableStringBuilder;
                L4.o = M09;
                L4.j = true;
                L4.g = false;
                arrayList11.add(L4);
                if (g43Var.W1) {
                    if (g43Var.O1) {
                        i6 = 2131743013;
                    } else {
                        i6 = 2131743014;
                    }
                    str = kh6.M0(i6, null);
                }
                arrayList11.add(sgc.D(str));
                return;
            case 16:
                b73 b73Var = (b73) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    op9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new a73(b73Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                bm3 bm3Var = (bm3) this.b;
                Long l2 = (Long) obj2;
                bm3Var.R1 = (Long) obj;
                bm3Var.q5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final tm3 tm3Var = (tm3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                bic bicVar11 = (bic) obj2;
                int i21 = tm3Var.Q;
                gm3 gm3Var = tm3Var.k0;
                sm3 sm3Var = tm3Var.T;
                ArrayList arrayList13 = tm3Var.W;
                boolean z18 = tm3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(tm3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(tm3Var.U);
                    arrayList14.addAll(tm3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = kh6.M0(2131745486, null);
                            if (tm3Var.Y) {
                                i8 = 2131745004;
                            } else {
                                i8 = 2131745003;
                            }
                            arrayList12.add(sgc.t(M010, kh6.M0(i8, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    tm3 tm3Var2 = tm3Var;
                                    switch (b2) {
                                        case 0:
                                            tm3Var2.Y = !tm3Var2.Y;
                                            tm3Var2.O(true);
                                            return;
                                        default:
                                            tm3Var2.X = !tm3Var2.X;
                                            tm3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(sgc.s(kh6.M0(2131745486, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!tm3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i22 = 0; i22 < size2; i22++) {
                            sgc x = sgc.x((TLObject) arrayList14.get(i22));
                            x.u = true;
                            x.I = gm3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(sgc.s(kh6.M0(2131745420, null)));
                        int size3 = arrayList13.size();
                        while (i9 < size3) {
                            Object obj4 = arrayList13.get(i9);
                            i9++;
                            sgc sgcVar5 = new sgc(33);
                            sgcVar5.H = (pa7) obj4;
                            arrayList12.add(sgcVar5);
                        }
                        if (tm3Var.e0) {
                            arrayList12.add(sgc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = dy6.d0(i21).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                        TLRPC.User X13 = xi7.s1(i21).X1(Long.valueOf(gi3.n(((TLRPC.TL_topPeer) arrayList15.get(i23)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                tm3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = kh6.M0(2131745484, null);
                        if (tm3Var.X) {
                            i7 = 2131745004;
                        } else {
                            i7 = 2131745003;
                        }
                        arrayList12.add(sgc.t(M011, kh6.M0(i7, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                tm3 tm3Var2 = tm3Var;
                                switch (b2) {
                                    case 0:
                                        tm3Var2.Y = !tm3Var2.Y;
                                        tm3Var2.O(true);
                                        return;
                                    default:
                                        tm3Var2.X = !tm3Var2.X;
                                        tm3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(sgc.s(kh6.M0(2131745484, null)));
                    }
                    for (int i24 = 0; i24 < arrayList16.size() && (i24 < 5 || tm3Var.X); i24++) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i24);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            sgc x2 = sgc.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = gm3Var;
                            arrayList12.add(x2);
                        }
                    }
                }
                hashSet.clear();
                tm3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = sm3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(sgc.s(kh6.M0(2131745483, null)));
                    }
                    int i25 = 0;
                    while (i9 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i9);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            sgc x3 = sgc.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = gm3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i9++;
                    }
                    if (sm3Var.c || !sm3Var.e) {
                        arrayList12.add(sgc.p(29));
                        arrayList12.add(sgc.p(29));
                        arrayList12.add(sgc.p(29));
                    }
                    i9 = i25;
                } else if (sm3Var.c || !sm3Var.e) {
                    if (!z18) {
                        arrayList12.add(sgc.p(30));
                    }
                    arrayList12.add(sgc.p(29));
                    arrayList12.add(sgc.p(29));
                    arrayList12.add(sgc.p(29));
                    arrayList12.add(sgc.p(29));
                }
                if (i9 != 0) {
                    arrayList12.add(sgc.D(tm3Var.Z));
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
                vy3 vy3Var = (vy3) this.b;
                String str5 = (String) obj;
                mz3 mz3Var = vy3Var.r;
                mz3Var.h1 = str5;
                mz3Var.i1 = ((Integer) obj2).intValue();
                vy3Var.c.G(str5);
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
                x7 x7Var = fragmentContextView.I;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                z19.o0(z20, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
