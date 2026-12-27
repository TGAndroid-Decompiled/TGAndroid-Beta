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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class hc2 implements jhe {
    public final byte a;
    public final Object b;

    public hc2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        lp7 lp7Var;
        int i2;
        final ffa ffaVar = (ffa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        ArrayList arrayList2 = ffaVar.V;
        ArrayList arrayList3 = ffaVar.b0;
        int i3 = ffaVar.T;
        int i4 = 0;
        if (TextUtils.isEmpty(ffaVar.h0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = qo6.M0(2131745301, null);
                    if (ffaVar.a0) {
                        i2 = 2131744896;
                    } else {
                        i2 = 2131744895;
                    }
                    arrayList.add(lce.t(M0, qo6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ffa ffaVar2 = ffaVar;
                            switch (b) {
                                case 0:
                                    ffaVar2.a0 = !ffaVar2.a0;
                                    ffaVar2.O(true);
                                    if (ffaVar2.a0) {
                                        an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    ffaVar2.Z = !ffaVar2.Z;
                                    ffaVar2.O(true);
                                    if (ffaVar2.Z) {
                                        an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(lce.s(qo6.M0(2131745301, null)));
                }
                int size = arrayList3.size();
                if (!ffaVar.a0) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    lce x = lce.x((TLObject) arrayList3.get(i5));
                    x.J = true;
                    arrayList.add(x);
                }
            }
            HashMap hashMap = kq7.w1(i3).W4;
            if (hashMap == null) {
                lp7Var = null;
            } else {
                lp7Var = (lp7) hashMap.get(0L);
            }
            if (lp7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = lp7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(chat.id));
                        if (yg2.r0(chat) && (O0 == null || yg2.r0(O0))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(lce.s(qo6.M0(2131745273, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(lce.x((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(lce.p(30));
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            arrayList.add(lce.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = ffaVar.W;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat O02 = kq7.w1(i3).O0(Long.valueOf(chat2.id));
            if (yg2.r0(chat2) && (O02 == null || yg2.r0(O02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = ffaVar.X;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat O03 = kq7.w1(i3).O0(Long.valueOf(chat3.id));
            if (yg2.r0(chat3) && (O03 == null || yg2.r0(O03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = ffaVar.Y;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat O04 = kq7.w1(i3).O0(Long.valueOf(chat4.id));
            if (yg2.r0(chat4) && (O04 == null || yg2.r0(O04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M02 = qo6.M0(2131745376, null);
                if (ffaVar.Z) {
                    i = 2131744896;
                } else {
                    i = 2131744895;
                }
                arrayList.add(lce.t(M02, qo6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ffa ffaVar2 = ffaVar;
                        switch (b) {
                            case 0:
                                ffaVar2.a0 = !ffaVar2.a0;
                                ffaVar2.O(true);
                                if (ffaVar2.a0) {
                                    an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                ffaVar2.Z = !ffaVar2.Z;
                                ffaVar2.O(true);
                                if (ffaVar2.Z) {
                                    an.x1(ffaVar2.j0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(lce.s(qo6.M0(2131745376, null)));
            }
            int size7 = arrayList6.size();
            if (!ffaVar.Z && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(lce.x((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(lce.s(qo6.M0(2131745318, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                lce lceVar = new lce(33);
                lceVar.H = (vh7) obj8;
                arrayList.add(lceVar);
            }
            if (ffaVar.e0) {
                arrayList.add(lce.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        dfa dfaVar = (dfa) ((yr3) this.b);
        zp3 zp3Var = dfaVar.M0;
        an.x1(zp3Var.getParentActivity().getCurrentFocus());
        y66 L = y66.L(zp3Var, (pc9) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            y66 M = L.M();
            M.b(2131231249, qo6.M0(2131753710, null), new sq1(L, (byte) 8), false);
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
            L.b(2131232103, qo6.M0(2131744701, null), new s30(L, M, (byte) 11), false);
        }
        L.b(2131232200, qo6.M0(2131754939, null), new l69(dfaVar, zp3Var, dfaVar.N0, L, (byte) 13), false);
        L.b(2131232083, qo6.M0(2131745796, null), new l69(dfaVar, zp3Var, tL_sponsoredPeer, L, (byte) 14), false);
        L.k();
        L.b(2131232102, qo6.M0(2131745884, null), new zc9(dfaVar, zp3Var, L, (byte) 22), false);
        if (qo6.a0) {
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
        n34 n34Var = (n34) this.b;
        String str = (String) obj;
        y34 y34Var = n34Var.s;
        y34Var.k1 = str;
        y34Var.l1 = ((Integer) obj2).intValue();
        n34Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        j94 j94Var = (j94) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        s84 s84Var = j94Var.V1;
        if (s84Var != null && (s84Var.getDrawable() instanceof yv2)) {
            yv2 yv2Var = (yv2) j94Var.V1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            zv2 zv2Var = yv2Var.c;
            if (zv2Var.a != intValue) {
                zv2 zv2Var2 = yv2Var.g;
                if (zv2Var2 != null) {
                    yv2Var.c = zv2Var2;
                    zv2Var = zv2Var2;
                }
                if (zv2Var.a != intValue) {
                    zv2Var = new zv2(intValue, zv2Var.b ? 1 : 0);
                }
                yv2Var.g = zv2Var;
                go goVar = yv2Var.e;
                if (goVar != null) {
                    goVar.f(true, 0.0f);
                }
            }
            zv2 zv2Var3 = yv2Var.d;
            if (zv2Var3.a != intValue2) {
                zv2 zv2Var4 = yv2Var.h;
                if (zv2Var4 != null) {
                    yv2Var.d = zv2Var4;
                    zv2Var3 = zv2Var4;
                }
                if (zv2Var3.a != intValue2) {
                    zv2Var3 = new zv2(intValue2, zv2Var3.b ? 1 : 0);
                }
                yv2Var.h = zv2Var3;
                go goVar2 = yv2Var.f;
                if (goVar2 != null) {
                    goVar2.f(true, 0.0f);
                }
            }
            yv2Var.invalidateSelf();
            String str2 = (String) j94Var.V1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                p24.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) aw2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) aw2.a.get(num2.intValue());
                }
                sb.append(str3);
                p24.j.put(str2, sb.toString());
            }
            p24.r();
        }
    }

    private final void f(Object obj, Object obj2) {
        j84 j84Var = (j84) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        ArrayList arrayList2 = j84Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            c84 c84Var = (c84) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = c84Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != j84Var.d) {
                    z = false;
                }
                int i2 = l84.b;
                lce M = lce.M(l84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z;
                arrayList.add(M);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = c84Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != j84Var.d) {
                        z = false;
                    }
                    arrayList.add(l84.i(stickerSetCovered, c84Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        e94 e94Var = (e94) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = e94Var.I;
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
                if (tL_messages_stickerSet.set.id != e94Var.d) {
                    z2 = false;
                }
                int i2 = l84.b;
                lce M = lce.M(l84.class);
                long j = tL_messages_stickerSet.set.id;
                M.d = (int) ((j >>> 32) ^ j);
                M.C = j;
                M.H = tL_messages_stickerSet;
                M.e = z2;
                arrayList.add(M);
            }
        }
        ArrayList arrayList3 = e94Var.N;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            c84 c84Var = (c84) obj4;
            TLRPC.StickerSet stickerSet = c84Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = c84Var.a;
                if (stickerSet.id == e94Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(l84.i(stickerSetCovered, c84Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        ca4 ca4Var = (ca4) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        String M0 = qo6.M0(2131743438, null);
        int i = 2;
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.k = 2131624311;
        arrayList.add(lceVar);
        lce i2 = lce.i(1, qo6.M0(2131743441, null));
        i2.N(ca4Var.c);
        arrayList.add(i2);
        if (ca4Var.c) {
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131743437, null)));
            eq3 eq3Var = new eq3(ca4Var, (byte) 7);
            int i3 = aa4.b;
            lce M = lce.M(aa4.class);
            M.d = 2;
            M.H = eq3Var;
            if (!ca4Var.e) {
                if (ca4Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            M.A = i;
            arrayList.add(M);
            arrayList.add(lce.E(qo6.M0(2131743436, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        zp5 zp5Var = (zp5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        wde wdeVar = (wde) obj2;
        arrayList.add(lce.k(zp5Var.S1));
        arrayList.add(le4.i(qo6.M0(2131750790, null), qo6.M0(2131750791, null), 2131232187));
        arrayList.add(le4.i(qo6.M0(2131750788, null), an.I2(an.S2(qo6.M0(2131750789, null), -1, 0, new g24(zp5Var, (byte) 15), null), true), 2131232087));
        arrayList.add(le4.i(qo6.M0(2131750786, null), qo6.M0(2131750787, null), 2131231920));
        arrayList.add(le4.i(qo6.M0(2131750784, null), qo6.M0(2131750785, null), 2131231822));
        arrayList.add(lce.F(an.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        lce j;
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
        pw1 pw1Var = null;
        String str = null;
        boolean z11 = true;
        int i8 = 0;
        switch (this.a) {
            case 0:
                nc2 nc2Var = (nc2) this.b;
                ArrayList arrayList = (ArrayList) obj;
                wde wdeVar = (wde) obj2;
                ArrayList arrayList2 = nc2Var.J;
                lod lodVar = nc2Var.e;
                if (lodVar != null && nc2Var.f != null) {
                    arrayList.add(lce.j(1, lodVar));
                    arrayList.add(lce.l(2, nc2Var.f));
                    int i9 = nc2Var.c0;
                    if (i9 == 1 || i9 == 0 || nc2Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) nc2Var.K.get(i10)).booleanValue()) {
                                j = lce.l(i10 + 100, view);
                            } else {
                                j = lce.j(i10 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cd2 cd2Var = (cd2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    x51.b0(cd2Var).g0(tL_error, false);
                }
                an.F2(cd2Var.o0);
                an.F2(cd2Var.l0);
                an.F2(cd2Var.n0);
                return;
            case 2:
                fj2 fj2Var = (fj2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    fj2Var.getMessagesController().f4(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                an.i3(new ij2((hk2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                lk2 lk2Var = (lk2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                wde wdeVar2 = (wde) obj2;
                wdeVar2.J = true;
                arrayList3.add(lce.l(-5, lk2Var.U1));
                TL_account.TL_connectedBot tL_connectedBot = lk2Var.R1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        arrayList3.add(lce.v(qo6.M0(2131745115, null)));
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(lce.f(qo6.M0(2131745112, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(lce.f(qo6.M0(2131745111, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(lce.f(qo6.M0(2131745113, null), qo6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(lce.E(null));
                    }
                    wdeVar2.V();
                    arrayList3.add(lce.v(qo6.M0(2131752762, null)));
                    lce y = lce.y(-1, qo6.M0(2131752724, null));
                    y.N(lk2Var.Z1);
                    arrayList3.add(y);
                    int i11 = lk2.e2;
                    lce y2 = lce.y(-2, qo6.M0(2131752719, null));
                    y2.N(!lk2Var.Z1);
                    arrayList3.add(y2);
                    wdeVar2.U();
                    arrayList3.add(lce.E(null));
                    o71 o71Var = lk2Var.T1;
                    if (o71Var != null) {
                        o71Var.a(arrayList3, wdeVar2, true);
                    }
                    arrayList3.add(lce.E(qo6.M0(2131752761, null)));
                    return;
                }
                return;
            case 5:
                final uk2 uk2Var = (uk2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                wde wdeVar3 = (wde) obj2;
                LongSparseArray longSparseArray = uk2Var.R;
                String M0 = qo6.M0(2131752726, null);
                String M02 = qo6.M0(2131752725, null);
                lce lceVar = new lce(2);
                lceVar.m = M0;
                lceVar.p = M02;
                lceVar.n = "tg_superplaceholders_android_2";
                lceVar.o = "🤖🏝️";
                lceVar.A = 120;
                arrayList4.add(lceVar);
                if (uk2Var.Q != null) {
                    wdeVar3.V();
                    long j2 = uk2Var.Q.id;
                    lce lceVar2 = new lce(13);
                    lceVar2.y = j2;
                    lceVar2.N(true);
                    lceVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            uk2 uk2Var2 = uk2Var;
                            switch (b) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var2.N;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var2.N;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = uk2Var2.N;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(lceVar2);
                    wdeVar3.U();
                    z = true;
                } else {
                    wdeVar3.V();
                    arrayList4.add(lce.k(uk2Var.e));
                    longSparseArray.clear();
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < uk2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) uk2Var.d.d.get(i12);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                long j3 = user.id;
                                z3 = z13;
                                String str2 = uk2Var.H;
                                lce lceVar3 = new lce(13);
                                lceVar3.y = j3;
                                lceVar3.o = str2;
                                arrayList4.add(lceVar3);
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
                    for (int i13 = 0; i13 < uk2Var.d.e.size(); i13++) {
                        TLObject tLObject2 = (TLObject) uk2Var.d.e.get(i13);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = uk2Var.H;
                                lce lceVar4 = new lce(13);
                                lceVar4.y = j4;
                                lceVar4.o = str3;
                                arrayList4.add(lceVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(uk2Var.f.getText().toString()) || uk2Var.d.e() || uk2Var.y)) {
                        arrayList4.add(lce.k(uk2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = uk2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    wdeVar3.U();
                }
                arrayList4.add(lce.E(qo6.M0(2131752758, null)));
                wdeVar3.V();
                lce v = lce.v(qo6.M0(2131752762, null));
                if (uk2Var.Q != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                v.g = z4;
                arrayList4.add(v);
                lce y3 = lce.y(-1, qo6.M0(2131752724, null));
                y3.N(uk2Var.M);
                if (uk2Var.Q != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                y3.g = z5;
                arrayList4.add(y3);
                lce y4 = lce.y(-2, qo6.M0(2131752719, null));
                y4.N(!uk2Var.M);
                if (uk2Var.Q != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                y4.g = z6;
                arrayList4.add(y4);
                wdeVar3.U();
                arrayList4.add(lce.E(null));
                o71 o71Var2 = uk2Var.w;
                if (uk2Var.Q != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                o71Var2.a(arrayList4, wdeVar3, z7);
                arrayList4.add(lce.E(qo6.M0(2131752761, null)));
                if (uk2Var.Q != null) {
                    wdeVar3.V();
                    arrayList4.add(lce.v(qo6.M0(2131752751, null)));
                    String M03 = qo6.M0(2131752738, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = uk2Var.N;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    lce o = lce.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = uk2Var.N;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.N(z8);
                    o.f = !uk2Var.T;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            uk2 uk2Var2 = uk2Var;
                            switch (b2) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = uk2Var2.N;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (uk2Var.T) {
                        lce A = lce.A(-5, qo6.M0(2131752740, null));
                        A.N(z14);
                        A.g = false;
                        A.i = z14 ? 1 : 0;
                        arrayList4.add(A);
                        lce A2 = lce.A(-6, qo6.M0(2131752739, null));
                        A2.N(uk2Var.N.reply);
                        A2.i = z14 ? 1 : 0;
                        arrayList4.add(A2);
                        lce A3 = lce.A(-7, qo6.M0(2131752741, null));
                        A3.N(uk2Var.N.read_messages);
                        A3.i = z14 ? 1 : 0;
                        arrayList4.add(A3);
                        lce A4 = lce.A(-8, qo6.M0(2131752742, null));
                        A4.N(uk2Var.N.delete_sent_messages);
                        A4.i = z14 ? 1 : 0;
                        arrayList4.add(A4);
                        lce A5 = lce.A(-9, qo6.M0(2131752743, null));
                        A5.N(uk2Var.N.delete_received_messages);
                        A5.i = z14 ? 1 : 0;
                        arrayList4.add(A5);
                    }
                    String M04 = qo6.M0(2131752734, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = uk2Var.N;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    lce o2 = lce.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = uk2Var.N;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.N(z9);
                    o2.f = !uk2Var.U;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            uk2 uk2Var2 = uk2Var;
                            switch (b2) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = uk2Var2.N;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (uk2Var.U) {
                        lce A6 = lce.A(-11, qo6.M0(2131752736, null));
                        A6.N(uk2Var.N.edit_name);
                        A6.i = 1;
                        arrayList4.add(A6);
                        lce A7 = lce.A(-12, qo6.M0(2131752737, null));
                        A7.N(uk2Var.N.edit_bio);
                        A7.i = 1;
                        arrayList4.add(A7);
                        lce A8 = lce.A(-13, qo6.M0(2131752735, null));
                        A8.N(uk2Var.N.edit_profile_photo);
                        A8.i = 1;
                        arrayList4.add(A8);
                        lce A9 = lce.A(-14, qo6.M0(2131752733, null));
                        A9.N(uk2Var.N.edit_username);
                        A9.i = 1;
                        arrayList4.add(A9);
                    }
                    String M05 = qo6.M0(2131752750, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = uk2Var.N;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    lce o3 = lce.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = uk2Var.N;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.N(z10);
                    o3.f = !uk2Var.V;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            uk2 uk2Var2 = uk2Var;
                            switch (b2) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = uk2Var2.N;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (uk2Var.V) {
                        lce A10 = lce.A(-16, qo6.M0(2131752745, null));
                        A10.N(uk2Var.N.view_gifts);
                        A10.i = 1;
                        arrayList4.add(A10);
                        lce A11 = lce.A(-17, qo6.M0(2131752749, null));
                        A11.N(uk2Var.N.sell_gifts);
                        A11.i = 1;
                        arrayList4.add(A11);
                        lce A12 = lce.A(-18, qo6.M0(2131752748, null));
                        A12.N(uk2Var.N.change_gift_settings);
                        A12.i = 1;
                        arrayList4.add(A12);
                        lce A13 = lce.A(-19, qo6.M0(2131752747, null));
                        A13.N(uk2Var.N.transfer_and_upgrade_gifts);
                        A13.i = 1;
                        arrayList4.add(A13);
                        lce A14 = lce.A(-20, qo6.M0(2131752746, null));
                        A14.N(uk2Var.N.transfer_stars);
                        A14.i = 1;
                        arrayList4.add(A14);
                    }
                    lce o4 = lce.o(-21, qo6.M0(2131752732, null), "");
                    o4.N(uk2Var.N.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            uk2 uk2Var2 = uk2Var;
                            switch (b2) {
                                case 0:
                                    uk2Var2.Q = null;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = uk2Var2.N;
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
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = uk2Var2.N;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-14, true, new nk2(uk2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = uk2Var2.N;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        uk2Var2.c.j3.O(true);
                                        uk2Var2.i0(true);
                                        return;
                                    }
                                    uk2Var2.h0(-17, true, new nk2(uk2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = uk2Var2.N;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    uk2Var2.c.j3.O(true);
                                    uk2Var2.i0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    wdeVar3.U();
                    arrayList4.add(lce.D(-4, null));
                    arrayList4.add(lce.D(-5, null));
                    arrayList4.add(lce.D(-6, null));
                    arrayList4.add(lce.D(-7, null));
                    return;
                }
                return;
            case 6:
                ((us4) this.b).Z(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                ur2 ur2Var = (ur2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                wde wdeVar4 = (wde) obj2;
                arrayList5.add(lce.G(0, an.M(12.0f)));
                arrayList5.add(lce.j(1, ur2Var.T1));
                arrayList5.add(lce.G(2, an.M(12.0f)));
                arrayList5.add(lce.u(3, qo6.M0(2131751870, null)));
                ur2Var.W1 = arrayList5.size();
                String M06 = qo6.M0(2131751869, null);
                boolean z15 = ur2Var.V1;
                if (z15) {
                    i3 = 2131751868;
                } else {
                    i3 = 2131751867;
                }
                lce z16 = lce.z(151, M06, qo6.M0(i3, null));
                z16.N(!ur2Var.S1);
                arrayList5.add(z16);
                String M07 = qo6.M0(2131751873, null);
                if (z15) {
                    i4 = 2131751872;
                } else {
                    i4 = 2131751871;
                }
                lce z17 = lce.z(150, M07, qo6.M0(i4, null));
                z17.N(ur2Var.S1);
                arrayList5.add(z17);
                arrayList5.add(lce.D(6, qo6.M0(2131751874, null)));
                return;
            case 8:
                wde wdeVar5 = (wde) obj2;
                ((ArrayList) obj).add(lce.j(0, ((js2) this.b).R1));
                return;
            case 9:
                wde wdeVar6 = (wde) obj2;
                ((us2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                ty2 ty2Var = (ty2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                wde wdeVar7 = (wde) obj2;
                TLRPC.User b2 = ty2Var.getMessagesController().b2(Long.valueOf(ty2Var.L));
                arrayList6.add(lce.k(ty2Var.Z));
                arrayList6.add(lce.k(ty2Var.b));
                arrayList6.add(lce.k(ty2Var.c));
                if (TextUtils.isEmpty(ty2Var.j0())) {
                    arrayList6.add(lce.E(an.L2(an.X2(qo6.M0(2131748043, null)), zfe.k(b2, true), "%1$s")));
                } else if (ty2Var.O) {
                    arrayList6.add(lce.E(an.X2(qo6.a0("MobileVisibleInfo", null, 2131748042, zfe.k(b2, true)))));
                } else {
                    arrayList6.add(lce.E(null));
                }
                if (ty2Var.M && ty2Var.O) {
                    lce i14 = lce.i(2, qo6.M0(2131754440, null));
                    i14.N(ty2Var.b0);
                    arrayList6.add(i14);
                    arrayList6.add(lce.E(qo6.a0(null, null, 2131754439, zfe.k(b2, true))));
                }
                arrayList6.add(lce.k(ty2Var.d));
                arrayList6.add(lce.E(qo6.M0(2131754387, null)));
                if (!ty2Var.M) {
                    TLRPC.UserFull c2 = ty2Var.getMessagesController().c2(ty2Var.L);
                    if (c2 != null && c2.birthday == null) {
                        arrayList6.add(lce.k(ty2Var.J));
                    }
                    arrayList6.add(lce.k(ty2Var.y));
                    arrayList6.add(lce.k(ty2Var.H));
                    if (b2 != null && (userProfilePhoto = b2.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(lce.k(ty2Var.I));
                    }
                    arrayList6.add(lce.E(null));
                    lce e = lce.e(1, qo6.M0(2131751475, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(lce.E(null));
                if (ty2Var.c0) {
                    an.h3(new jy2(ty2Var, b2, (byte) 0));
                    ty2Var.c0 = false;
                    an.i3(new hy2(ty2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((h13) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                d13 d13Var = (d13) this.b;
                CharSequence charSequence = (CharSequence) obj;
                qhe qheVar = (qhe) obj2;
                h13 h13Var = d13Var.a;
                f13 f13Var = h13Var.l;
                if (f13Var != null) {
                    String join = TextUtils.join("", h13Var.o);
                    if (qheVar != null) {
                        pw1Var = new pw1(d13Var, qheVar, (byte) 14);
                    }
                    f13Var.q(charSequence, join, pw1Var);
                    if (qheVar == null) {
                        h13Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                h33 h33Var = (h33) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                wde wdeVar8 = (wde) obj2;
                ArrayList arrayList8 = h33Var.U1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = an.M(13.0f) + ((an.q.y - a.getCurrentActionBarHeight()) - an.M(68.0f));
                    int M2 = an.M(88.0f) + h33Var.f2;
                    arrayList7.add(lce.G(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) h33Var.T1.get((String) obj3)) {
                            if (TextUtils.isEmpty(h33Var.W1) || yka.X0(tL_help_country, an.N3(h33Var.W1).toLowerCase())) {
                                i15 -= an.M(44.0f);
                                boolean containsKey = h33Var.d2.containsKey(tL_help_country.iso2);
                                int i17 = g33.b;
                                lce M3 = lce.M(g33.class);
                                M3.m = tL_help_country.iso2;
                                M3.H = tL_help_country;
                                M3.e = containsKey;
                                arrayList7.add(M3);
                            }
                        }
                    }
                    arrayList7.add(lce.G(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                b63 b63Var = (b63) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                wde wdeVar9 = (wde) obj2;
                arrayList9.add(lce.k(b63Var.R1));
                arrayList9.add(lce.E(null));
                ArrayList arrayList10 = b63Var.U1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    arrayList9.add(lce.v(qo6.M0(2131749131, null)));
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User b22 = kq7.w1(b63Var.a).b2(l);
                        if (b22 != null) {
                            int i18 = ila.b;
                            lce M4 = lce.M(ila.class);
                            M4.H = b22;
                            M4.N(b63Var.V1.contains(l));
                            arrayList9.add(M4);
                            i8++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                q63 q63Var = (q63) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                wde wdeVar10 = (wde) obj2;
                t1 t1Var = q63Var.a2;
                t1 t1Var2 = t1Var;
                if (t1Var == null) {
                    Context context = q63Var.getContext();
                    krd krdVar = q63Var.K0;
                    t1 t1Var3 = new t1((byte) 6, context, false);
                    t1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624341, 112, 112, null);
                    imageView.d();
                    t1Var3.addView((View) imageView, tzg.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(an.o());
                    textView.setText(qo6.a0(null, null, 2131743887, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    qsd.X(textView, ord.A6, krdVar);
                    t1Var3.addView(textView, tzg.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    qsd.X(textView2, ord.d5, krdVar);
                    textView2.setText(qo6.a0(null, null, 2131742681, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    t1Var3.addView(textView2, tzg.t(-2, -2, 1, 28, 0, 28, 17));
                    q63Var.a2 = t1Var3;
                    t1Var2 = t1Var3;
                }
                arrayList11.add(lce.k(t1Var2));
                arrayList11.add(lce.E(null));
                arrayList11.add(lce.v(qo6.M0(2131742876, null)));
                String str4 = q63Var.V1;
                String M08 = qo6.M0(2131742877, null);
                int i19 = p63.b;
                lce M5 = lce.M(p63.class);
                M5.m = str4;
                M5.o = M08;
                M5.j = false;
                M5.g = false;
                arrayList11.add(M5);
                SpannableStringBuilder spannableStringBuilder = q63Var.X1;
                String M09 = qo6.M0(2131742878, null);
                lce M6 = lce.M(p63.class);
                M6.m = spannableStringBuilder;
                M6.o = M09;
                M6.j = true;
                M6.g = false;
                arrayList11.add(M6);
                if (q63Var.Z1) {
                    if (q63Var.R1) {
                        i5 = 2131742873;
                    } else {
                        i5 = 2131742874;
                    }
                    str = qo6.M0(i5, null);
                }
                arrayList11.add(lce.E(str));
                return;
            case 16:
                l93 l93Var = (l93) this.b;
                coc cocVar = (coc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    de9.r(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.b(new k93(l93Var, cocVar, (byte) 0));
                    return;
                }
            case 17:
                zp3 zp3Var = (zp3) this.b;
                Long l2 = (Long) obj2;
                zp3Var.U1 = (Long) obj;
                zp3Var.y5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final rq3 rq3Var = (rq3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                wde wdeVar11 = (wde) obj2;
                int i20 = rq3Var.T;
                eq3 eq3Var = rq3Var.n0;
                qq3 qq3Var = rq3Var.W;
                ArrayList arrayList13 = rq3Var.Z;
                boolean z18 = rq3Var.V;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(rq3Var.k0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(rq3Var.X);
                    arrayList14.addAll(rq3Var.Y);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z18) {
                            String M010 = qo6.M0(2131745384, null);
                            if (rq3Var.b0) {
                                i7 = 2131744896;
                            } else {
                                i7 = 2131744895;
                            }
                            arrayList12.add(lce.t(M010, qo6.M0(i7, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b3 = r2;
                                    rq3 rq3Var2 = rq3Var;
                                    switch (b3) {
                                        case 0:
                                            rq3Var2.b0 = !rq3Var2.b0;
                                            rq3Var2.O(true);
                                            return;
                                        default:
                                            rq3Var2.a0 = !rq3Var2.a0;
                                            rq3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(lce.s(qo6.M0(2131745384, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!rq3Var.b0 && !arrayList13.isEmpty() && !z18) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            lce x = lce.x((TLObject) arrayList14.get(i21));
                            x.u = true;
                            x.I = eq3Var;
                            arrayList12.add(x);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z18) {
                        arrayList12.add(lce.s(qo6.M0(2131745318, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            lce lceVar5 = new lce(33);
                            lceVar5.H = (vh7) obj4;
                            arrayList12.add(lceVar5);
                        }
                        if (rq3Var.h0) {
                            arrayList12.add(lce.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = q57.e0(i20).p1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User b23 = kq7.w1(i20).b2(Long.valueOf(dm3.n(((t9c) arrayList15.get(i22)).peer)));
                        if (b23 != null && b23.bot) {
                            arrayList16.add(b23);
                        }
                    }
                }
                rq3Var.d0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z18) {
                    if (arrayList16.size() > 5) {
                        String M011 = qo6.M0(2131745382, null);
                        if (rq3Var.a0) {
                            i6 = 2131744896;
                        } else {
                            i6 = 2131744895;
                        }
                        arrayList12.add(lce.t(M011, qo6.M0(i6, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b3 = r2;
                                rq3 rq3Var2 = rq3Var;
                                switch (b3) {
                                    case 0:
                                        rq3Var2.b0 = !rq3Var2.b0;
                                        rq3Var2.O(true);
                                        return;
                                    default:
                                        rq3Var2.a0 = !rq3Var2.a0;
                                        rq3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(lce.s(qo6.M0(2131745382, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || rq3Var.a0); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            lce x2 = lce.x(user3);
                            x2.r = true;
                            x2.u = true;
                            x2.I = eq3Var;
                            arrayList12.add(x2);
                        }
                        i23++;
                    }
                }
                hashSet.clear();
                rq3Var.e0 = arrayList12.size();
                ArrayList arrayList17 = qq3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z18) {
                        arrayList12.add(lce.s(qo6.M0(2131745381, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            lce x3 = lce.x(user4);
                            x3.r = true;
                            x3.s = true;
                            x3.u = true;
                            x3.I = eq3Var;
                            arrayList12.add(x3);
                            i25 = 1;
                        }
                        i8++;
                    }
                    if (qq3Var.c || !qq3Var.e) {
                        arrayList12.add(lce.p(29));
                        arrayList12.add(lce.p(29));
                        arrayList12.add(lce.p(29));
                    }
                    i8 = i25;
                } else if (qq3Var.c || !qq3Var.e) {
                    if (!z18) {
                        arrayList12.add(lce.p(30));
                    }
                    arrayList12.add(lce.p(29));
                    arrayList12.add(lce.p(29));
                    arrayList12.add(lce.p(29));
                    arrayList12.add(lce.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(lce.E(rq3Var.c0));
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
                h34 h34Var = (h34) this.b;
                String str5 = (String) obj;
                y34 y34Var = h34Var.r;
                y34Var.k1 = str5;
                y34Var.l1 = ((Integer) obj2).intValue();
                h34Var.c.G(str5);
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
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.D0 = !((Boolean) obj2).booleanValue();
                MediaController x4 = MediaController.x();
                boolean z19 = fragmentContextView.c0;
                x7 x7Var = fragmentContextView.L;
                float floatValue = ((Float) obj).floatValue();
                x7Var.getClass();
                x4.k0(z19, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
