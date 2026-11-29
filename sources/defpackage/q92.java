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
public final class q92 implements kfc {
    public final byte a;
    public final Object b;

    public q92(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        ae7 ae7Var;
        int i2;
        final c0a c0aVar = (c0a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        ArrayList arrayList2 = c0aVar.S;
        ArrayList arrayList3 = c0aVar.Y;
        int i3 = c0aVar.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(c0aVar.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = nd6.M0(2131745435, null);
                    if (c0aVar.X) {
                        i2 = 2131745036;
                    } else {
                        i2 = 2131745035;
                    }
                    arrayList.add(ebc.s(M0, nd6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            c0a c0aVar2 = c0aVar;
                            switch (b) {
                                case 0:
                                    c0aVar2.X = !c0aVar2.X;
                                    c0aVar2.O(true);
                                    if (c0aVar2.X) {
                                        hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    c0aVar2.W = !c0aVar2.W;
                                    c0aVar2.O(true);
                                    if (c0aVar2.W) {
                                        hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(ebc.r(nd6.M0(2131745435, null)));
                }
                int size = arrayList3.size();
                if (!c0aVar.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    ebc w = ebc.w((TLObject) arrayList3.get(i5));
                    w.J = true;
                    arrayList.add(w);
                }
            }
            HashMap hashMap = ye7.t1(i3).P4;
            if (hashMap == null) {
                ae7Var = null;
            } else {
                ae7Var = (ae7) hashMap.get(0L);
            }
            if (ae7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = ae7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat N0 = ye7.t1(i3).N0(Long.valueOf(chat.id));
                        if (de2.r0(chat) && (N0 == null || de2.r0(N0))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(ebc.r(nd6.M0(2131745407, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(ebc.w((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(ebc.p(30));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            arrayList.add(ebc.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = c0aVar.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat N02 = ye7.t1(i3).N0(Long.valueOf(chat2.id));
            if (de2.r0(chat2) && (N02 == null || de2.r0(N02))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = c0aVar.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat N03 = ye7.t1(i3).N0(Long.valueOf(chat3.id));
            if (de2.r0(chat3) && (N03 == null || de2.r0(N03))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = c0aVar.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat N04 = ye7.t1(i3).N0(Long.valueOf(chat4.id));
            if (de2.r0(chat4) && (N04 == null || de2.r0(N04))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M02 = nd6.M0(2131745510, null);
                if (c0aVar.W) {
                    i = 2131745036;
                } else {
                    i = 2131745035;
                }
                arrayList.add(ebc.s(M02, nd6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        c0a c0aVar2 = c0aVar;
                        switch (b) {
                            case 0:
                                c0aVar2.X = !c0aVar2.X;
                                c0aVar2.O(true);
                                if (c0aVar2.X) {
                                    hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                c0aVar2.W = !c0aVar2.W;
                                c0aVar2.O(true);
                                if (c0aVar2.W) {
                                    hm.t1(c0aVar2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(ebc.r(nd6.M0(2131745510, null)));
            }
            int size7 = arrayList6.size();
            if (!c0aVar.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(ebc.w((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(ebc.r(nd6.M0(2131745452, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                ebc ebcVar = new ebc(33);
                ebcVar.H = (s67) obj8;
                arrayList.add(ebcVar);
            }
            if (c0aVar.b0) {
                arrayList.add(ebc.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        a0a a0aVar = (a0a) ((an3) this.b);
        bl3 bl3Var = a0aVar.J0;
        hm.t1(bl3Var.getParentActivity().getCurrentFocus());
        bw5 J = bw5.J(bl3Var, (rx8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            bw5 K = J.K();
            K.b(2131231244, nd6.M0(2131753717, null), new vo1(J, (byte) 11), false);
            K.j();
            if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                K.o(13, -1, tL_sponsoredPeer.sponsor_info);
            }
            if (!TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
                if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info)) {
                    K.j();
                }
                K.o(13, -1, tL_sponsoredPeer.additional_info);
            }
            J.b(2131232094, nd6.M0(2131744873, null), new b20(J, K, (byte) 9), false);
        }
        J.b(2131232191, nd6.M0(2131754939, null), new as8(a0aVar, bl3Var, a0aVar.K0, J, (byte) 13), false);
        J.b(2131232074, nd6.M0(2131745929, null), new as8(a0aVar, bl3Var, tL_sponsoredPeer, J, (byte) 14), false);
        J.j();
        J.b(2131232093, nd6.M0(2131746015, null), new cu9(a0aVar, bl3Var, J, (byte) 4), false);
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        J.W(i);
        J.e0 = true;
        J.t = false;
        J.a0();
    }

    private final void d(Object obj, Object obj2) {
        ux3 ux3Var = (ux3) this.b;
        String str = (String) obj;
        fy3 fy3Var = ux3Var.s;
        fy3Var.l1 = str;
        fy3Var.m1 = ((Integer) obj2).intValue();
        ux3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        t34 t34Var = (t34) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        c34 c34Var = t34Var.S1;
        if (c34Var != null && (c34Var.getDrawable() instanceof ns2)) {
            ns2 ns2Var = (ns2) t34Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            os2 os2Var = ns2Var.c;
            if (os2Var.a != intValue) {
                os2 os2Var2 = ns2Var.g;
                if (os2Var2 != null) {
                    ns2Var.c = os2Var2;
                    os2Var = os2Var2;
                }
                if (os2Var.a != intValue) {
                    os2Var = new os2(intValue, os2Var.b ? 1 : 0);
                }
                ns2Var.g = os2Var;
                mn mnVar = ns2Var.e;
                if (mnVar != null) {
                    mnVar.e(true, 0.0f);
                }
            }
            os2 os2Var3 = ns2Var.d;
            if (os2Var3.a != intValue2) {
                os2 os2Var4 = ns2Var.h;
                if (os2Var4 != null) {
                    ns2Var.d = os2Var4;
                    os2Var3 = os2Var4;
                }
                if (os2Var3.a != intValue2) {
                    os2Var3 = new os2(intValue2, os2Var3.b ? 1 : 0);
                }
                ns2Var.h = os2Var3;
                mn mnVar2 = ns2Var.f;
                if (mnVar2 != null) {
                    mnVar2.e(true, 0.0f);
                }
            }
            ns2Var.invalidateSelf();
            String str2 = (String) t34Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                uw3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) ps2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) ps2.a.get(num2.intValue());
                }
                sb.append(str3);
                uw3.j.put(str2, sb.toString());
            }
            uw3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        t24 t24Var = (t24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        ArrayList arrayList2 = t24Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            m24 m24Var = (m24) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = m24Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != t24Var.d) {
                    z = false;
                }
                int i2 = v24.b;
                ebc K = ebc.K(v24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = m24Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != t24Var.d) {
                        z = false;
                    }
                    arrayList.add(v24.i(stickerSetCovered, m24Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        o34 o34Var = (o34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = o34Var.F;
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
                if (tL_messages_stickerSet.set.id != o34Var.d) {
                    z2 = false;
                }
                int i2 = v24.b;
                ebc K = ebc.K(v24.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z2;
                arrayList.add(K);
            }
        }
        ArrayList arrayList3 = o34Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            m24 m24Var = (m24) obj4;
            TLRPC.StickerSet stickerSet = m24Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = m24Var.a;
                if (stickerSet.id == o34Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(v24.i(stickerSetCovered, m24Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        m44 m44Var = (m44) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        String M0 = nd6.M0(2131743612, null);
        int i = 2;
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.k = 2131624294;
        arrayList.add(ebcVar);
        ebc i2 = ebc.i(1, nd6.M0(2131743615, null));
        i2.L(m44Var.c);
        arrayList.add(i2);
        if (m44Var.c) {
            arrayList.add(ebc.C(null));
            arrayList.add(ebc.u(nd6.M0(2131743611, null)));
            gl3 gl3Var = new gl3(m44Var, (byte) 7);
            int i3 = k44.b;
            ebc K = ebc.K(k44.class);
            K.d = 2;
            K.H = gl3Var;
            if (!m44Var.e) {
                if (m44Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            K.A = i;
            arrayList.add(K);
            arrayList.add(ebc.C(nd6.M0(2131743610, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        qf5 qf5Var = (qf5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ncc nccVar = (ncc) obj2;
        arrayList.add(ebc.k(qf5Var.T1));
        arrayList.add(m84.i(nd6.M0(2131750800, null), nd6.M0(2131750801, null), 2131232178));
        arrayList.add(m84.i(nd6.M0(2131750798, null), hm.D2(hm.N2(nd6.M0(2131750799, null), -1, 0, new zw3(qf5Var, (byte) 13), null), true), 2131232078));
        arrayList.add(m84.i(nd6.M0(2131750796, null), nd6.M0(2131750797, null), 2131231912));
        arrayList.add(m84.i(nd6.M0(2131750794, null), nd6.M0(2131750795, null), 2131231814));
        arrayList.add(ebc.D(hm.L(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        ebc j;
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
        ox1 ox1Var = null;
        String str = null;
        boolean z11 = true;
        int i9 = 0;
        switch (this.a) {
            case 0:
                w92 w92Var = (w92) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                ArrayList arrayList2 = w92Var.G;
                xnb xnbVar = w92Var.e;
                if (xnbVar != null && w92Var.f != null) {
                    arrayList.add(ebc.j(1, xnbVar));
                    arrayList.add(ebc.l(2, w92Var.f));
                    int i10 = w92Var.Z;
                    if (i10 == 1 || i10 == 0 || w92Var.a) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            View view = (View) arrayList2.get(i11);
                            if (((Boolean) w92Var.H.get(i11)).booleanValue()) {
                                j = ebc.l(i11 + 100, view);
                            } else {
                                j = ebc.j(i11 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ja2 ja2Var = (ja2) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d41.b0(ja2Var).g0(tL_error, false);
                }
                hm.B2(ja2Var.k0);
                hm.B2(ja2Var.h0);
                hm.B2(ja2Var.j0);
                return;
            case 2:
                gg2 gg2Var = (gg2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    gg2Var.getMessagesController().Z3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                hm.d3(new ig2((hh2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                jh2 jh2Var = (jh2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ncc nccVar2 = (ncc) obj2;
                nccVar2.G = true;
                arrayList3.add(ebc.l(-5, jh2Var.V1));
                TL_account.TL_connectedBot tL_connectedBot = jh2Var.S1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        bq1.o(2131745255, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(ebc.f(nd6.M0(2131745252, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(ebc.f(nd6.M0(2131745251, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(ebc.f(nd6.M0(2131745253, null), nd6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(ebc.C(null));
                    }
                    nccVar2.V();
                    arrayList3.add(ebc.u(nd6.M0(2131752768, null)));
                    ebc x = ebc.x(-1, nd6.M0(2131752730, null));
                    x.L(jh2Var.a2);
                    arrayList3.add(x);
                    int i12 = jh2.f2;
                    ebc x2 = ebc.x(-2, nd6.M0(2131752725, null));
                    x2.L(!jh2Var.a2);
                    arrayList3.add(x2);
                    nccVar2.U();
                    arrayList3.add(ebc.C(null));
                    u51 u51Var = jh2Var.U1;
                    if (u51Var != null) {
                        u51Var.a(arrayList3, nccVar2, true);
                    }
                    arrayList3.add(ebc.C(nd6.M0(2131752767, null)));
                    return;
                }
                return;
            case 5:
                final sh2 sh2Var = (sh2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ncc nccVar3 = (ncc) obj2;
                LongSparseArray longSparseArray = sh2Var.O;
                String M0 = nd6.M0(2131752732, null);
                String M02 = nd6.M0(2131752731, null);
                ebc ebcVar = new ebc(2);
                ebcVar.m = M0;
                ebcVar.p = M02;
                ebcVar.n = "tg_superplaceholders_android_2";
                ebcVar.o = "🤖🏝️";
                ebcVar.A = 120;
                arrayList4.add(ebcVar);
                if (sh2Var.N != null) {
                    nccVar3.V();
                    long j2 = sh2Var.N.id;
                    ebc ebcVar2 = new ebc(13);
                    ebcVar2.y = j2;
                    ebcVar2.L(true);
                    ebcVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            sh2 sh2Var2 = sh2Var;
                            switch (b) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = sh2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(ebcVar2);
                    nccVar3.U();
                    z = true;
                } else {
                    nccVar3.V();
                    arrayList4.add(ebc.k(sh2Var.e));
                    longSparseArray.clear();
                    int i13 = 0;
                    boolean z12 = false;
                    while (i13 < sh2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) sh2Var.d.d.get(i13);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                i3 = i13;
                                long j3 = user.id;
                                String str2 = sh2Var.E;
                                z3 = z13;
                                ebc ebcVar3 = new ebc(13);
                                ebcVar3.y = j3;
                                ebcVar3.o = str2;
                                arrayList4.add(ebcVar3);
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
                    for (int i14 = 0; i14 < sh2Var.d.e.size(); i14++) {
                        TLObject tLObject2 = (TLObject) sh2Var.d.e.get(i14);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = sh2Var.E;
                                ebc ebcVar4 = new ebc(13);
                                ebcVar4.y = j4;
                                ebcVar4.o = str3;
                                arrayList4.add(ebcVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(sh2Var.f.getText().toString()) || sh2Var.d.e() || sh2Var.y)) {
                        arrayList4.add(ebc.k(sh2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = sh2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    nccVar3.U();
                }
                arrayList4.add(ebc.C(nd6.M0(2131752764, null)));
                nccVar3.V();
                ebc u = ebc.u(nd6.M0(2131752768, null));
                if (sh2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                u.g = z4;
                arrayList4.add(u);
                ebc x3 = ebc.x(-1, nd6.M0(2131752730, null));
                x3.L(sh2Var.J);
                if (sh2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                x3.g = z5;
                arrayList4.add(x3);
                ebc x4 = ebc.x(-2, nd6.M0(2131752725, null));
                x4.L(!sh2Var.J);
                if (sh2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                x4.g = z6;
                arrayList4.add(x4);
                nccVar3.U();
                arrayList4.add(ebc.C(null));
                u51 u51Var2 = sh2Var.w;
                if (sh2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                u51Var2.a(arrayList4, nccVar3, z7);
                arrayList4.add(ebc.C(nd6.M0(2131752767, null)));
                if (sh2Var.N != null) {
                    nccVar3.V();
                    arrayList4.add(ebc.u(nd6.M0(2131752757, null)));
                    String M03 = nd6.M0(2131752744, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = sh2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    ebc o = ebc.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = sh2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.L(z8);
                    o.f = !sh2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            sh2 sh2Var2 = sh2Var;
                            switch (b2) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = sh2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (sh2Var.Q) {
                        ebc z15 = ebc.z(-5, nd6.M0(2131752746, null));
                        z15.L(z14);
                        z15.g = false;
                        z15.i = z14 ? 1 : 0;
                        arrayList4.add(z15);
                        ebc z16 = ebc.z(-6, nd6.M0(2131752745, null));
                        z16.L(sh2Var.K.reply);
                        z16.i = z14 ? 1 : 0;
                        arrayList4.add(z16);
                        ebc z17 = ebc.z(-7, nd6.M0(2131752747, null));
                        z17.L(sh2Var.K.read_messages);
                        z17.i = z14 ? 1 : 0;
                        arrayList4.add(z17);
                        ebc z18 = ebc.z(-8, nd6.M0(2131752748, null));
                        z18.L(sh2Var.K.delete_sent_messages);
                        z18.i = z14 ? 1 : 0;
                        arrayList4.add(z18);
                        ebc z19 = ebc.z(-9, nd6.M0(2131752749, null));
                        z19.L(sh2Var.K.delete_received_messages);
                        z19.i = z14 ? 1 : 0;
                        arrayList4.add(z19);
                    }
                    String M04 = nd6.M0(2131752740, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = sh2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    ebc o2 = ebc.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = sh2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.L(z9);
                    o2.f = !sh2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            sh2 sh2Var2 = sh2Var;
                            switch (b2) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = sh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (sh2Var.R) {
                        ebc z20 = ebc.z(-11, nd6.M0(2131752742, null));
                        z20.L(sh2Var.K.edit_name);
                        z20.i = 1;
                        arrayList4.add(z20);
                        ebc z21 = ebc.z(-12, nd6.M0(2131752743, null));
                        z21.L(sh2Var.K.edit_bio);
                        z21.i = 1;
                        arrayList4.add(z21);
                        ebc z22 = ebc.z(-13, nd6.M0(2131752741, null));
                        z22.L(sh2Var.K.edit_profile_photo);
                        z22.i = 1;
                        arrayList4.add(z22);
                        ebc z23 = ebc.z(-14, nd6.M0(2131752739, null));
                        z23.L(sh2Var.K.edit_username);
                        z23.i = 1;
                        arrayList4.add(z23);
                    }
                    String M05 = nd6.M0(2131752756, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = sh2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    ebc o3 = ebc.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = sh2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.L(z10);
                    o3.f = !sh2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            sh2 sh2Var2 = sh2Var;
                            switch (b2) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = sh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (sh2Var.S) {
                        ebc z24 = ebc.z(-16, nd6.M0(2131752751, null));
                        z24.L(sh2Var.K.view_gifts);
                        z24.i = 1;
                        arrayList4.add(z24);
                        ebc z25 = ebc.z(-17, nd6.M0(2131752755, null));
                        z25.L(sh2Var.K.sell_gifts);
                        z25.i = 1;
                        arrayList4.add(z25);
                        ebc z26 = ebc.z(-18, nd6.M0(2131752754, null));
                        z26.L(sh2Var.K.change_gift_settings);
                        z26.i = 1;
                        arrayList4.add(z26);
                        ebc z27 = ebc.z(-19, nd6.M0(2131752753, null));
                        z27.L(sh2Var.K.transfer_and_upgrade_gifts);
                        z27.i = 1;
                        arrayList4.add(z27);
                        ebc z28 = ebc.z(-20, nd6.M0(2131752752, null));
                        z28.L(sh2Var.K.transfer_stars);
                        z28.i = 1;
                        arrayList4.add(z28);
                    }
                    ebc o4 = ebc.o(-21, nd6.M0(2131752738, null), "");
                    o4.L(sh2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            sh2 sh2Var2 = sh2Var;
                            switch (b2) {
                                case 0:
                                    sh2Var2.N = null;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = sh2Var2.K;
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
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = sh2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-14, true, new lh2(sh2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = sh2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        sh2Var2.c.g3.O(true);
                                        sh2Var2.a0(true);
                                        return;
                                    }
                                    sh2Var2.Z(-17, true, new lh2(sh2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = sh2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    sh2Var2.c.g3.O(true);
                                    sh2Var2.a0(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    nccVar3.U();
                    arrayList4.add(ebc.B(-4, null));
                    arrayList4.add(ebc.B(-5, null));
                    arrayList4.add(ebc.B(-6, null));
                    arrayList4.add(ebc.B(-7, null));
                    return;
                }
                return;
            case 6:
                ((do4) this.b).c0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                qo2 qo2Var = (qo2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ncc nccVar4 = (ncc) obj2;
                arrayList5.add(ebc.E(0, hm.L(12.0f)));
                arrayList5.add(ebc.j(1, qo2Var.U1));
                arrayList5.add(ebc.E(2, hm.L(12.0f)));
                arrayList5.add(ebc.t(3, nd6.M0(2131751880, null)));
                qo2Var.X1 = arrayList5.size();
                String M06 = nd6.M0(2131751879, null);
                boolean z29 = qo2Var.W1;
                if (z29) {
                    i4 = 2131751878;
                } else {
                    i4 = 2131751877;
                }
                ebc y = ebc.y(151, M06, nd6.M0(i4, null));
                y.L(!qo2Var.T1);
                arrayList5.add(y);
                String M07 = nd6.M0(2131751883, null);
                if (z29) {
                    i5 = 2131751882;
                } else {
                    i5 = 2131751881;
                }
                ebc y2 = ebc.y(150, M07, nd6.M0(i5, null));
                y2.L(qo2Var.T1);
                arrayList5.add(y2);
                arrayList5.add(ebc.B(6, nd6.M0(2131751884, null)));
                return;
            case 8:
                ncc nccVar5 = (ncc) obj2;
                ((ArrayList) obj).add(ebc.j(0, ((ep2) this.b).S1));
                return;
            case 9:
                ncc nccVar6 = (ncc) obj2;
                ((op2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                hv2 hv2Var = (hv2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                ncc nccVar7 = (ncc) obj2;
                TLRPC.User Y1 = hv2Var.getMessagesController().Y1(Long.valueOf(hv2Var.I));
                arrayList6.add(ebc.k(hv2Var.W));
                arrayList6.add(ebc.k(hv2Var.b));
                arrayList6.add(ebc.k(hv2Var.c));
                if (TextUtils.isEmpty(hv2Var.b0())) {
                    arrayList6.add(ebc.C(hm.G2(hm.S2(nd6.M0(2131748131, null)), nec.k(Y1, true), "%1$s")));
                } else if (hv2Var.L) {
                    arrayList6.add(ebc.C(hm.S2(nd6.a0("MobileVisibleInfo", null, 2131748130, nec.k(Y1, true)))));
                } else {
                    arrayList6.add(ebc.C(null));
                }
                if (hv2Var.J && hv2Var.L) {
                    ebc i15 = ebc.i(2, nd6.M0(2131754440, null));
                    i15.L(hv2Var.Y);
                    arrayList6.add(i15);
                    arrayList6.add(ebc.C(nd6.a0(null, null, 2131754439, nec.k(Y1, true))));
                }
                arrayList6.add(ebc.k(hv2Var.d));
                arrayList6.add(ebc.C(nd6.M0(2131754387, null)));
                if (!hv2Var.J) {
                    TLRPC.UserFull Z1 = hv2Var.getMessagesController().Z1(hv2Var.I);
                    if (Z1 != null && Z1.birthday == null) {
                        arrayList6.add(ebc.k(hv2Var.G));
                    }
                    arrayList6.add(ebc.k(hv2Var.y));
                    arrayList6.add(ebc.k(hv2Var.E));
                    if (Y1 != null && (userProfilePhoto = Y1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(ebc.k(hv2Var.F));
                    }
                    arrayList6.add(ebc.C(null));
                    ebc e = ebc.e(1, nd6.M0(2131751485, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(ebc.C(null));
                if (hv2Var.Z) {
                    hm.c3(new xu2(hv2Var, Y1, (byte) 0));
                    hv2Var.Z = false;
                    hm.d3(new vu2(hv2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((xx2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                tx2 tx2Var = (tx2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                rfc rfcVar = (rfc) obj2;
                xx2 xx2Var = tx2Var.a;
                vx2 vx2Var = xx2Var.l;
                if (vx2Var != null) {
                    String join = TextUtils.join("", xx2Var.o);
                    if (rfcVar != null) {
                        ox1Var = new ox1(tx2Var, rfcVar, (byte) 13);
                    }
                    vx2Var.m(charSequence, join, ox1Var);
                    if (rfcVar == null) {
                        xx2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                xz2 xz2Var = (xz2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ncc nccVar8 = (ncc) obj2;
                ArrayList arrayList8 = xz2Var.V1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int L = hm.L(13.0f) + ((hm.q.y - a.getCurrentActionBarHeight()) - hm.L(68.0f));
                    int L2 = hm.L(88.0f) + xz2Var.g2;
                    arrayList7.add(ebc.E(0, L2));
                    int i16 = L - L2;
                    int size = arrayList8.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj3 = arrayList8.get(i17);
                        i17++;
                        for (TLRPC.TL_help_country tL_help_country : (List) xz2Var.U1.get((String) obj3)) {
                            if (TextUtils.isEmpty(xz2Var.X1) || l5a.c1(tL_help_country, hm.I3(xz2Var.X1).toLowerCase())) {
                                i16 -= hm.L(44.0f);
                                boolean containsKey = xz2Var.e2.containsKey(tL_help_country.iso2);
                                int i18 = wz2.b;
                                ebc K = ebc.K(wz2.class);
                                K.m = tL_help_country.iso2;
                                K.H = tL_help_country;
                                K.e = containsKey;
                                arrayList7.add(K);
                            }
                        }
                    }
                    arrayList7.add(ebc.E(1, Math.max(0, i16)));
                    return;
                }
                return;
            case 14:
                p23 p23Var = (p23) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                ncc nccVar9 = (ncc) obj2;
                arrayList9.add(ebc.k(p23Var.S1));
                arrayList9.add(ebc.C(null));
                ArrayList arrayList10 = p23Var.V1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    bq1.o(2131749211, null, arrayList9);
                    while (i9 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i9);
                        l.getClass();
                        TLRPC.User Y12 = ye7.t1(p23Var.a).Y1(l);
                        if (Y12 != null) {
                            int i19 = v5a.b;
                            ebc K2 = ebc.K(v5a.class);
                            K2.H = Y12;
                            K2.L(p23Var.W1.contains(l));
                            arrayList9.add(K2);
                            i9++;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 15:
                e33 e33Var = (e33) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                ncc nccVar10 = (ncc) obj2;
                u1 u1Var = e33Var.b2;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = e33Var.getContext();
                    wqb wqbVar = e33Var.J0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624324, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, dve.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(hm.o());
                    textView.setText(nd6.a0(null, null, 2131744059, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    asb.X(textView, brb.G6, wqbVar);
                    u1Var3.addView(textView, dve.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    asb.X(textView2, brb.j5, wqbVar);
                    textView2.setText(nd6.a0(null, null, 2131742856, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, dve.t(-2, -2, 1, 28, 0, 28, 17));
                    e33Var.b2 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(ebc.k(u1Var2));
                arrayList11.add(ebc.C(null));
                arrayList11.add(ebc.u(nd6.M0(2131743051, null)));
                String str4 = e33Var.W1;
                String M08 = nd6.M0(2131743052, null);
                int i20 = d33.b;
                ebc K3 = ebc.K(d33.class);
                K3.m = str4;
                K3.o = M08;
                K3.j = false;
                K3.g = false;
                arrayList11.add(K3);
                SpannableStringBuilder spannableStringBuilder = e33Var.Y1;
                String M09 = nd6.M0(2131743053, null);
                ebc K4 = ebc.K(d33.class);
                K4.m = spannableStringBuilder;
                K4.o = M09;
                K4.j = true;
                K4.g = false;
                arrayList11.add(K4);
                if (e33Var.a2) {
                    if (e33Var.S1) {
                        i6 = 2131743048;
                    } else {
                        i6 = 2131743049;
                    }
                    str = nd6.M0(i6, null);
                }
                arrayList11.add(ebc.C(str));
                return;
            case 16:
                z53 z53Var = (z53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    mk9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.c(new y53(z53Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                bl3 bl3Var = (bl3) this.b;
                Long l2 = (Long) obj2;
                bl3Var.R1 = (Long) obj;
                bl3Var.q5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final tl3 tl3Var = (tl3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                ncc nccVar11 = (ncc) obj2;
                int i21 = tl3Var.Q;
                gl3 gl3Var = tl3Var.k0;
                sl3 sl3Var = tl3Var.T;
                ArrayList arrayList13 = tl3Var.W;
                boolean z30 = tl3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(tl3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(tl3Var.U);
                    arrayList14.addAll(tl3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z30) {
                            String M010 = nd6.M0(2131745518, null);
                            if (tl3Var.Y) {
                                i8 = 2131745036;
                            } else {
                                i8 = 2131745035;
                            }
                            arrayList12.add(ebc.s(M010, nd6.M0(i8, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    tl3 tl3Var2 = tl3Var;
                                    switch (b2) {
                                        case 0:
                                            tl3Var2.Y = !tl3Var2.Y;
                                            tl3Var2.O(true);
                                            return;
                                        default:
                                            tl3Var2.X = !tl3Var2.X;
                                            tl3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(ebc.r(nd6.M0(2131745518, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!tl3Var.Y && !arrayList13.isEmpty() && !z30) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i22 = 0; i22 < size2; i22++) {
                            ebc w = ebc.w((TLObject) arrayList14.get(i22));
                            w.u = true;
                            w.I = gl3Var;
                            arrayList12.add(w);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z30) {
                        arrayList12.add(ebc.r(nd6.M0(2131745452, null)));
                        int size3 = arrayList13.size();
                        while (i9 < size3) {
                            Object obj4 = arrayList13.get(i9);
                            i9++;
                            ebc ebcVar5 = new ebc(33);
                            ebcVar5.H = (s67) obj4;
                            arrayList12.add(ebcVar5);
                        }
                        if (tl3Var.e0) {
                            arrayList12.add(ebc.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = iu6.d0(i21).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                        TLRPC.User Y13 = ye7.t1(i21).Y1(Long.valueOf(fh3.n(((TLRPC.TL_topPeer) arrayList15.get(i23)).peer)));
                        if (Y13 != null && Y13.bot) {
                            arrayList16.add(Y13);
                        }
                    }
                }
                tl3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z30) {
                    if (arrayList16.size() > 5) {
                        String M011 = nd6.M0(2131745516, null);
                        if (tl3Var.X) {
                            i7 = 2131745036;
                        } else {
                            i7 = 2131745035;
                        }
                        arrayList12.add(ebc.s(M011, nd6.M0(i7, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                tl3 tl3Var2 = tl3Var;
                                switch (b2) {
                                    case 0:
                                        tl3Var2.Y = !tl3Var2.Y;
                                        tl3Var2.O(true);
                                        return;
                                    default:
                                        tl3Var2.X = !tl3Var2.X;
                                        tl3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(ebc.r(nd6.M0(2131745516, null)));
                    }
                    for (int i24 = 0; i24 < arrayList16.size() && (i24 < 5 || tl3Var.X); i24++) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i24);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            ebc w2 = ebc.w(user3);
                            w2.r = true;
                            w2.u = true;
                            w2.I = gl3Var;
                            arrayList12.add(w2);
                        }
                    }
                }
                hashSet.clear();
                tl3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = sl3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z30) {
                        arrayList12.add(ebc.r(nd6.M0(2131745515, null)));
                    }
                    int i25 = 0;
                    while (i9 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i9);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            ebc w3 = ebc.w(user4);
                            w3.r = true;
                            w3.s = true;
                            w3.u = true;
                            w3.I = gl3Var;
                            arrayList12.add(w3);
                            i25 = 1;
                        }
                        i9++;
                    }
                    if (sl3Var.c || !sl3Var.e) {
                        arrayList12.add(ebc.p(29));
                        arrayList12.add(ebc.p(29));
                        arrayList12.add(ebc.p(29));
                    }
                    i9 = i25;
                } else if (sl3Var.c || !sl3Var.e) {
                    if (!z30) {
                        arrayList12.add(ebc.p(30));
                    }
                    arrayList12.add(ebc.p(29));
                    arrayList12.add(ebc.p(29));
                    arrayList12.add(ebc.p(29));
                    arrayList12.add(ebc.p(29));
                }
                if (i9 != 0) {
                    arrayList12.add(ebc.C(tl3Var.Z));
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
                ox3 ox3Var = (ox3) this.b;
                String str5 = (String) obj;
                fy3 fy3Var = ox3Var.r;
                fy3Var.l1 = str5;
                fy3Var.m1 = ((Integer) obj2).intValue();
                ox3Var.c.G(str5);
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
