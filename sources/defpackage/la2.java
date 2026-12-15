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
public final class la2 implements smc {
    public final byte a;
    public final Object b;

    public la2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        mi7 mi7Var;
        int i2;
        final f6a f6aVar = (f6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        ArrayList arrayList2 = f6aVar.S;
        ArrayList arrayList3 = f6aVar.Y;
        int i3 = f6aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(f6aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = ii6.M0(2131745379, null);
                    if (f6aVar.X) {
                        i2 = 2131744974;
                    } else {
                        i2 = 2131744973;
                    }
                    arrayList.add(iic.t(M0, ii6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            f6a f6aVar2 = f6aVar;
                            switch (b) {
                                case 0:
                                    f6aVar2.X = !f6aVar2.X;
                                    f6aVar2.O(true);
                                    if (f6aVar2.X) {
                                        bm.w1(f6aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    f6aVar2.W = !f6aVar2.W;
                                    f6aVar2.O(true);
                                    if (f6aVar2.W) {
                                        bm.w1(f6aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(iic.s(ii6.M0(2131745379, null)));
                }
                int size = arrayList3.size();
                if (!f6aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    iic x = iic.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = mj7.s1(i3).S4;
            if (hashMap == null) {
                mi7Var = null;
            } else {
                mi7Var = (mi7) hashMap.get(0L);
            }
            if (mi7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = mi7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = mj7.s1(i3).M0(Long.valueOf(chat.id));
                        if (bf2.r0(chat) && (M02 == null || bf2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(iic.s(ii6.M0(2131745351, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(iic.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(iic.p(30));
            arrayList.add(iic.p(29));
            arrayList.add(iic.p(29));
            arrayList.add(iic.p(29));
            arrayList.add(iic.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = f6aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = mj7.s1(i3).M0(Long.valueOf(chat2.id));
            if (bf2.r0(chat2) && (M03 == null || bf2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = f6aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = mj7.s1(i3).M0(Long.valueOf(chat3.id));
            if (bf2.r0(chat3) && (M04 == null || bf2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = f6aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = mj7.s1(i3).M0(Long.valueOf(chat4.id));
            if (bf2.r0(chat4) && (M05 == null || bf2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = ii6.M0(2131745454, null);
                if (f6aVar.W) {
                    i = 2131744974;
                } else {
                    i = 2131744973;
                }
                arrayList.add(iic.t(M06, ii6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        f6a f6aVar2 = f6aVar;
                        switch (b) {
                            case 0:
                                f6aVar2.X = !f6aVar2.X;
                                f6aVar2.O(true);
                                if (f6aVar2.X) {
                                    bm.w1(f6aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                f6aVar2.W = !f6aVar2.W;
                                f6aVar2.O(true);
                                if (f6aVar2.W) {
                                    bm.w1(f6aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(iic.s(ii6.M0(2131745454, null)));
            }
            int size7 = arrayList6.size();
            if (!f6aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(iic.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(iic.s(ii6.M0(2131745396, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                iic iicVar = new iic(33);
                iicVar.H = (bb7) obj8;
                arrayList.add(iicVar);
            }
            if (f6aVar.b0) {
                arrayList.add(iic.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        d6a d6aVar = (d6a) ((lo3) this.b);
        om3 om3Var = d6aVar.J0;
        bm.w1(om3Var.getParentActivity().getCurrentFocus());
        t06 L = t06.L(om3Var, (h49) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            t06 M = L.M();
            M.b(2131231246, ii6.M0(2131753742, null), new uo1(L, (byte) 7), false);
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
            L.b(2131232098, ii6.M0(2131744808, null), new j20(L, M, (byte) 11), false);
        }
        L.b(2131232195, ii6.M0(2131754939, null), new gy8(d6aVar, om3Var, d6aVar.K0, L, (byte) 15), false);
        L.b(2131232078, ii6.M0(2131745874, null), new gy8(d6aVar, om3Var, tL_sponsoredPeer, L, (byte) 16), false);
        L.k();
        L.b(2131232097, ii6.M0(2131745962, null), new fq9((Object) d6aVar, (Object) om3Var, L, (byte) 14), false);
        if (ii6.a0) {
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
        p54 p54Var = (p54) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        y44 y44Var = p54Var.S1;
        if (y44Var != null && (y44Var.getDrawable() instanceof xt2)) {
            xt2 xt2Var = (xt2) p54Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            yt2 yt2Var = xt2Var.c;
            if (yt2Var.a != intValue) {
                yt2 yt2Var2 = xt2Var.g;
                if (yt2Var2 != null) {
                    xt2Var.c = yt2Var2;
                    yt2Var = yt2Var2;
                }
                if (yt2Var.a != intValue) {
                    yt2Var = new yt2(intValue, yt2Var.b ? 1 : 0);
                }
                xt2Var.g = yt2Var;
                gn gnVar = xt2Var.e;
                if (gnVar != null) {
                    gnVar.e(true, 0.0f);
                }
            }
            yt2 yt2Var3 = xt2Var.d;
            if (yt2Var3.a != intValue2) {
                yt2 yt2Var4 = xt2Var.h;
                if (yt2Var4 != null) {
                    xt2Var.d = yt2Var4;
                    yt2Var3 = yt2Var4;
                }
                if (yt2Var3.a != intValue2) {
                    yt2Var3 = new yt2(intValue2, yt2Var3.b ? 1 : 0);
                }
                xt2Var.h = yt2Var3;
                gn gnVar2 = xt2Var.f;
                if (gnVar2 != null) {
                    gnVar2.e(true, 0.0f);
                }
            }
            xt2Var.invalidateSelf();
            String str2 = (String) p54Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                ry3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) zt2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) zt2.a.get(num2.intValue());
                }
                sb.append(str3);
                ry3.j.put(str2, sb.toString());
            }
            ry3.r();
        }
    }

    private final void f(Object obj, Object obj2) {
        p44 p44Var = (p44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        ArrayList arrayList2 = p44Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            i44 i44Var = (i44) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = i44Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != p44Var.d) {
                    z = false;
                }
                int i2 = r44.b;
                iic M = iic.M(r44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = i44Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != p44Var.d) {
                        z = false;
                    }
                    arrayList.add(r44.i(stickerSetCovered, i44Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        k54 k54Var = (k54) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = k54Var.F;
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
                if (tL_messages_stickerSet.set.id != k54Var.d) {
                    z2 = false;
                }
                int i2 = r44.b;
                iic M = iic.M(r44.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z2;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = k54Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            i44 i44Var = (i44) obj4;
            TLRPC.StickerSet stickerSet = i44Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = i44Var.a;
                if (stickerSet.id == k54Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(r44.i(stickerSetCovered, i44Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        i64 i64Var = (i64) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        String M0 = ii6.M0(2131743547, null);
        int i = 2;
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.k = 2131624297;
        arrayList.add(iicVar);
        iic i2 = iic.i(1, ii6.M0(2131743550, null));
        i2.N(i64Var.c);
        arrayList.add(i2);
        if (i64Var.c) {
            arrayList.add(iic.E(null));
            arrayList.add(iic.v(ii6.M0(2131743546, null)));
            bi3 bi3Var = new bi3(i64Var, (byte) 8);
            int i3 = g64.b;
            iic M = iic.M(g64.class);
            M.d = 2;
            M.H = bi3Var;
            if (!i64Var.e) {
                if (i64Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            M.A = i;
            arrayList.add(M);
            arrayList.add(iic.E(ii6.M0(2131743545, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        hk5 hk5Var = (hk5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        tjc tjcVar = (tjc) obj2;
        arrayList.add(iic.k(hk5Var.P1));
        arrayList.add(ia4.i(ii6.M0(2131750826, null), ii6.M0(2131750827, null), 2131232182));
        arrayList.add(ia4.i(ii6.M0(2131750824, null), bm.G2(bm.Q2(ii6.M0(2131750825, null), -1, 0, new wy3(hk5Var, (byte) 13), null), true), 2131232082));
        arrayList.add(ia4.i(ii6.M0(2131750822, null), ii6.M0(2131750823, null), 2131231915));
        arrayList.add(ia4.i(ii6.M0(2131750820, null), ii6.M0(2131750821, null), 2131231817));
        arrayList.add(iic.F(bm.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        iic j;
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
        ux1 ux1Var = null;
        String str = null;
        boolean z11 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                ra2 ra2Var = (ra2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                ArrayList arrayList2 = ra2Var.G;
                cvb cvbVar = ra2Var.e;
                if (cvbVar != null && ra2Var.f != null) {
                    arrayList.add(iic.j(1, cvbVar));
                    arrayList.add(iic.l(2, ra2Var.f));
                    int i10 = ra2Var.Z;
                    if (i10 == 1 || i10 == 0 || ra2Var.a) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            View view = (View) arrayList2.get(i11);
                            if (((Boolean) ra2Var.H.get(i11)).booleanValue()) {
                                j = iic.l(i11 + 100, view);
                            } else {
                                j = iic.j(i11 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fb2 fb2Var = (fb2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(fb2Var).g0(tL_error, false);
                }
                bm.E2(fb2Var.k0);
                bm.E2(fb2Var.h0);
                bm.E2(fb2Var.j0);
                return;
            case 2:
                hh2 hh2Var = (hh2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    hh2Var.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                bm.g3(new kh2((ji2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                ni2 ni2Var = (ni2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                tjc tjcVar2 = (tjc) obj2;
                tjcVar2.G = true;
                arrayList3.add(iic.l(-5, ni2Var.R1));
                TL_account.TL_connectedBot tL_connectedBot = ni2Var.O1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(iic.v(ii6.M0(2131745193, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(iic.f(ii6.M0(2131745190, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(iic.f(ii6.M0(2131745189, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(iic.f(ii6.M0(2131745191, null), ii6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(iic.E(null));
                    }
                    tjcVar2.V();
                    arrayList3.add(iic.v(ii6.M0(2131752794, null)));
                    iic y = iic.y(-1, ii6.M0(2131752756, null));
                    y.N(ni2Var.W1);
                    arrayList3.add(y);
                    int i12 = ni2.b2;
                    iic y2 = iic.y(-2, ii6.M0(2131752751, null));
                    y2.N(!ni2Var.W1);
                    arrayList3.add(y2);
                    tjcVar2.U();
                    arrayList3.add(iic.E(null));
                    d61 d61Var = ni2Var.Q1;
                    if (d61Var != null) {
                        d61Var.a(arrayList3, tjcVar2, true);
                    }
                    arrayList3.add(iic.E(ii6.M0(2131752793, null)));
                    return;
                }
                return;
            case 5:
                final wi2 wi2Var = (wi2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                tjc tjcVar3 = (tjc) obj2;
                LongSparseArray longSparseArray = wi2Var.O;
                String M0 = ii6.M0(2131752758, null);
                String M02 = ii6.M0(2131752757, null);
                iic iicVar = new iic(2);
                iicVar.m = M0;
                iicVar.p = M02;
                iicVar.n = "tg_superplaceholders_android_2";
                iicVar.o = "🤖🏝️";
                iicVar.A = 120;
                arrayList4.add(iicVar);
                if (wi2Var.N != null) {
                    tjcVar3.V();
                    long j2 = wi2Var.N.id;
                    iic iicVar2 = new iic(13);
                    iicVar2.y = j2;
                    iicVar2.N(true);
                    iicVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            wi2 wi2Var2 = wi2Var;
                            switch (b) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = wi2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(iicVar2);
                    tjcVar3.U();
                    z = true;
                } else {
                    tjcVar3.V();
                    arrayList4.add(iic.k(wi2Var.e));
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
                                iic iicVar3 = new iic(13);
                                iicVar3.y = j3;
                                iicVar3.o = str2;
                                arrayList4.add(iicVar3);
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
                                iic iicVar4 = new iic(13);
                                iicVar4.y = j4;
                                iicVar4.o = str3;
                                arrayList4.add(iicVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(wi2Var.f.getText().toString()) || wi2Var.d.e() || wi2Var.y)) {
                        arrayList4.add(iic.k(wi2Var.n));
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
                    tjcVar3.U();
                }
                arrayList4.add(iic.E(ii6.M0(2131752790, null)));
                tjcVar3.V();
                iic v = iic.v(ii6.M0(2131752794, null));
                if (wi2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                iic y3 = iic.y(-1, ii6.M0(2131752756, null));
                y3.N(wi2Var.J);
                if (wi2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                iic y4 = iic.y(-2, ii6.M0(2131752751, null));
                y4.N(!wi2Var.J);
                if (wi2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                tjcVar3.U();
                arrayList4.add(iic.E(null));
                d61 d61Var2 = wi2Var.w;
                if (wi2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                d61Var2.a(arrayList4, tjcVar3, z7);
                arrayList4.add(iic.E(ii6.M0(2131752793, null)));
                if (wi2Var.N != null) {
                    tjcVar3.V();
                    arrayList4.add(iic.v(ii6.M0(2131752783, null)));
                    String M03 = ii6.M0(2131752770, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = wi2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    iic o = iic.o(-4, M03, sb.toString());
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = wi2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = wi2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (wi2Var.Q) {
                        iic A = iic.A(-5, ii6.M0(2131752772, null));
                        A.N(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        iic A2 = iic.A(-6, ii6.M0(2131752771, null));
                        A2.N(wi2Var.K.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        iic A3 = iic.A(-7, ii6.M0(2131752773, null));
                        A3.N(wi2Var.K.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        iic A4 = iic.A(-8, ii6.M0(2131752774, null));
                        A4.N(wi2Var.K.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        iic A5 = iic.A(-9, ii6.M0(2131752775, null));
                        A5.N(wi2Var.K.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = ii6.M0(2131752766, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = wi2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    iic o2 = iic.o(-10, M04, sb2.toString());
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (wi2Var.R) {
                        iic A6 = iic.A(-11, ii6.M0(2131752768, null));
                        A6.N(wi2Var.K.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        iic A7 = iic.A(-12, ii6.M0(2131752769, null));
                        A7.N(wi2Var.K.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        iic A8 = iic.A(-13, ii6.M0(2131752767, null));
                        A8.N(wi2Var.K.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        iic A9 = iic.A(-14, ii6.M0(2131752765, null));
                        A9.N(wi2Var.K.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = ii6.M0(2131752782, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = wi2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    iic o3 = iic.o(-15, M05, sb3.toString());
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (wi2Var.S) {
                        iic A10 = iic.A(-16, ii6.M0(2131752777, null));
                        A10.N(wi2Var.K.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        iic A11 = iic.A(-17, ii6.M0(2131752781, null));
                        A11.N(wi2Var.K.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        iic A12 = iic.A(-18, ii6.M0(2131752780, null));
                        A12.N(wi2Var.K.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        iic A13 = iic.A(-19, ii6.M0(2131752779, null));
                        A13.N(wi2Var.K.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        iic A14 = iic.A(-20, ii6.M0(2131752778, null));
                        A14.N(wi2Var.K.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    iic o4 = iic.o(-21, ii6.M0(2131752764, null), "");
                    o4.N(wi2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            wi2 wi2Var2 = wi2Var;
                            switch (b2) {
                                case 0:
                                    wi2Var2.N = null;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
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
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = wi2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-14, true, new pi2(wi2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = wi2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        wi2Var2.c.h3.O(true);
                                        wi2Var2.b0(true);
                                        return;
                                    }
                                    wi2Var2.a0(-17, true, new pi2(wi2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = wi2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    wi2Var2.c.h3.O(true);
                                    wi2Var2.b0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    tjcVar3.U();
                    arrayList4.add(iic.D(-4, null));
                    arrayList4.add(iic.D(-5, null));
                    arrayList4.add(iic.D(-6, null));
                    arrayList4.add(iic.D(-7, null));
                    return;
                }
                return;
            case 6:
                ((yt4) this.b).T(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                vp2 vp2Var = (vp2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                tjc tjcVar4 = (tjc) obj2;
                arrayList5.add(iic.G(0, bm.M(12.0f)));
                arrayList5.add(iic.j(1, vp2Var.Q1));
                arrayList5.add(iic.G(2, bm.M(12.0f)));
                arrayList5.add(iic.u(3, ii6.M0(2131751906, null)));
                vp2Var.T1 = arrayList5.size();
                String M06 = ii6.M0(2131751905, null);
                boolean z15 = vp2Var.S1;
                if (z15) {
                    i4 = 2131751904;
                } else {
                    i4 = 2131751903;
                }
                iic z16 = iic.z(151, M06, ii6.M0(i4, null));
                z16.N(!vp2Var.P1);
                arrayList5.add(z16);
                String M07 = ii6.M0(2131751909, null);
                if (z15) {
                    i5 = 2131751908;
                } else {
                    i5 = 2131751907;
                }
                iic z17 = iic.z(150, M07, ii6.M0(i5, null));
                z17.N(vp2Var.P1);
                arrayList5.add(z17);
                arrayList5.add(iic.D(6, ii6.M0(2131751910, null)));
                return;
            case 8:
                tjc tjcVar5 = (tjc) obj2;
                ((ArrayList) obj).add(iic.j(0, ((jq2) this.b).O1));
                return;
            case 9:
                tjc tjcVar6 = (tjc) obj2;
                ((tq2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                tw2 tw2Var = (tw2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                tjc tjcVar7 = (tjc) obj2;
                TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
                arrayList6.add(iic.k(tw2Var.W));
                arrayList6.add(iic.k(tw2Var.b));
                arrayList6.add(iic.k(tw2Var.c));
                if (TextUtils.isEmpty(tw2Var.c0())) {
                    arrayList6.add(iic.E(bm.J2(bm.V2(ii6.M0(2131748120, null)), tlc.k(X1, true), "%1$s")));
                } else if (tw2Var.L) {
                    arrayList6.add(iic.E(bm.V2(ii6.a0("MobileVisibleInfo", null, 2131748119, tlc.k(X1, true)))));
                } else {
                    arrayList6.add(iic.E(null));
                }
                if (tw2Var.J && tw2Var.L) {
                    iic i15 = iic.i(2, ii6.M0(2131754440, null));
                    i15.N(tw2Var.Y);
                    arrayList6.add(i15);
                    arrayList6.add(iic.E(ii6.a0(null, null, 2131754439, tlc.k(X1, true))));
                }
                arrayList6.add(iic.k(tw2Var.d));
                arrayList6.add(iic.E(ii6.M0(2131754387, null)));
                if (!tw2Var.J) {
                    TLRPC.UserFull Y1 = tw2Var.getMessagesController().Y1(tw2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(iic.k(tw2Var.G));
                    }
                    arrayList6.add(iic.k(tw2Var.y));
                    arrayList6.add(iic.k(tw2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(iic.k(tw2Var.F));
                    }
                    arrayList6.add(iic.E(null));
                    iic e = iic.e(1, ii6.M0(2131751511, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(iic.E(null));
                if (tw2Var.Z) {
                    bm.f3(new iw2(tw2Var, X1, (byte) 0));
                    tw2Var.Z = false;
                    bm.g3(new gw2(tw2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((iz2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                ez2 ez2Var = (ez2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                zmc zmcVar = (zmc) obj2;
                iz2 iz2Var = ez2Var.a;
                gz2 gz2Var = iz2Var.l;
                if (gz2Var != null) {
                    String join = TextUtils.join("", iz2Var.o);
                    if (zmcVar != null) {
                        ux1Var = new ux1(ez2Var, zmcVar, (byte) 13);
                    }
                    gz2Var.i(charSequence, join, ux1Var);
                    if (zmcVar == null) {
                        iz2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                i13 i13Var = (i13) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                tjc tjcVar8 = (tjc) obj2;
                ArrayList arrayList8 = i13Var.R1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = bm.M(13.0f) + ((bm.q.y - a.getCurrentActionBarHeight()) - bm.M(68.0f));
                    int M2 = bm.M(88.0f) + i13Var.c2;
                    arrayList7.add(iic.G(0, M2));
                    int i16 = M - M2;
                    int size = arrayList8.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj3 = arrayList8.get(i17);
                        i17++;
                        for (TLRPC.TL_help_country tL_help_country : (List) i13Var.Q1.get((String) obj3)) {
                            if (TextUtils.isEmpty(i13Var.T1) || sba.W0(tL_help_country, bm.L3(i13Var.T1).toLowerCase())) {
                                i16 -= bm.M(44.0f);
                                boolean containsKey = i13Var.a2.containsKey(tL_help_country.iso2);
                                int i18 = h13.b;
                                iic M3 = iic.M(h13.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(iic.G(1, Math.max(0, i16)));
                    return;
                }
                return;
            case 14:
                c43 c43Var = (c43) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                tjc tjcVar9 = (tjc) obj2;
                arrayList9.add(iic.k(c43Var.O1));
                arrayList9.add(iic.E(null));
                ArrayList arrayList10 = c43Var.R1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(iic.v(ii6.M0(2131749210, null)));
                    while (i9 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i9);
                        l.getClass();
                        TLRPC.User X12 = mj7.s1(c43Var.a).X1(l);
                        if (X12 != null) {
                            int i19 = cca.b;
                            iic M4 = iic.M(cca.class);
                            M4.H = X12;
                            M4.N(c43Var.S1.contains(l));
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
                r43 r43Var = (r43) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                tjc tjcVar10 = (tjc) obj2;
                u1 u1Var = r43Var.X1;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = r43Var.getContext();
                    ayb aybVar = r43Var.H0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624327, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, j3f.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    textView.setText(ii6.a0(null, null, 2131743994, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    gzb.X(textView, eyb.A6, aybVar);
                    u1Var3.addView(textView, j3f.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    gzb.X(textView2, eyb.d5, aybVar);
                    textView2.setText(ii6.a0(null, null, 2131742790, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, j3f.t(-2, -2, 1, 28, 0, 28, 17));
                    r43Var.X1 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(iic.k(u1Var2));
                arrayList11.add(iic.E(null));
                arrayList11.add(iic.v(ii6.M0(2131742985, null)));
                String str4 = r43Var.S1;
                String M08 = ii6.M0(2131742986, null);
                int i20 = q43.b;
                iic M5 = iic.M(q43.class);
                M5.m = str4;
                M5.o = M08;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = r43Var.U1;
                String M09 = ii6.M0(2131742987, null);
                iic M6 = iic.M(q43.class);
                M6.m = spannableStringBuilder;
                M6.o = M09;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                if (r43Var.W1) {
                    if (r43Var.O1) {
                        i6 = 2131742982;
                    } else {
                        i6 = 2131742983;
                    }
                    str = ii6.M0(i6, null);
                }
                arrayList11.add(iic.E(str));
                return;
            case 16:
                n73 n73Var = (n73) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    qs9.r(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new m73(n73Var, currencyrates, (byte) 0));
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
                tjc tjcVar11 = (tjc) obj2;
                int i21 = fn3Var.Q;
                bi3 bi3Var = fn3Var.k0;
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
                            String M010 = ii6.M0(2131745462, null);
                            if (fn3Var.Y) {
                                i8 = 2131744974;
                            } else {
                                i8 = 2131744973;
                            }
                            arrayList12.add(iic.t(M010, ii6.M0(i8, null), new View.OnClickListener() {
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
                            arrayList12.add(iic.s(ii6.M0(2131745462, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!fn3Var.Y && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i22 = 0; i22 < size2; i22++) {
                            iic x = iic.x((TLObject) arrayList14.get(i22));
                            x.u = true;
                            x.I = bi3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(iic.s(ii6.M0(2131745396, null)));
                        int size3 = arrayList13.size();
                        while (i9 < size3) {
                            Object obj4 = arrayList13.get(i9);
                            i9++;
                            iic iicVar5 = new iic(33);
                            iicVar5.H = (bb7) obj4;
                            arrayList12.add(iicVar5);
                        }
                        if (fn3Var.e0) {
                            arrayList12.add(iic.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = qy6.d0(i21).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                        TLRPC.User X13 = mj7.s1(i21).X1(Long.valueOf(si3.n(((TLRPC.TL_topPeer) arrayList15.get(i23)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                fn3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = ii6.M0(2131745460, null);
                        if (fn3Var.X) {
                            i7 = 2131744974;
                        } else {
                            i7 = 2131744973;
                        }
                        arrayList12.add(iic.t(M011, ii6.M0(i7, null), new View.OnClickListener() {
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
                        arrayList12.add(iic.s(ii6.M0(2131745460, null)));
                    }
                    for (int i24 = 0; i24 < arrayList16.size() && (i24 < 5 || fn3Var.X); i24++) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i24);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            iic x2 = iic.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = bi3Var;
                            arrayList12.add(x2);
                        }
                    }
                }
                hashSet.clear();
                fn3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = en3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(iic.s(ii6.M0(2131745459, null)));
                    }
                    int i25 = 0;
                    while (i9 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i9);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            iic x3 = iic.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = bi3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i9++;
                    }
                    if (en3Var.c || !en3Var.e) {
                        arrayList12.add(iic.p(29));
                        arrayList12.add(iic.p(29));
                        arrayList12.add(iic.p(29));
                    }
                    i9 = i25;
                } else if (en3Var.c || !en3Var.e) {
                    if (!z18) {
                        arrayList12.add(iic.p(30));
                    }
                    arrayList12.add(iic.p(29));
                    arrayList12.add(iic.p(29));
                    arrayList12.add(iic.p(29));
                    arrayList12.add(iic.p(29));
                }
                if (i9 != 0) {
                    arrayList12.add(iic.E(fn3Var.Z));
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
                kz3 kz3Var = (kz3) this.b;
                String str5 = (String) obj;
                b04 b04Var = kz3Var.r;
                b04Var.h1 = str5;
                b04Var.i1 = ((Integer) obj2).intValue();
                kz3Var.c.G(str5);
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
