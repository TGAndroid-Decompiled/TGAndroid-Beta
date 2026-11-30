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
public final class t82 implements zec {
    public final byte a;
    public final Object b;

    public t82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        int i;
        ed7 ed7Var;
        int i2;
        final uz9 uz9Var = (uz9) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        ArrayList arrayList2 = uz9Var.S;
        ArrayList arrayList3 = uz9Var.Y;
        int i3 = uz9Var.Q;
        int i4 = 0;
        if (TextUtils.isEmpty(uz9Var.e0)) {
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                if (arrayList3.size() > 5) {
                    String M0 = sc6.M0(2131745459, null);
                    if (uz9Var.X) {
                        i2 = 2131745060;
                    } else {
                        i2 = 2131745059;
                    }
                    arrayList.add(tac.s(M0, sc6.M0(i2, null), new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            uz9 uz9Var2 = uz9Var;
                            switch (b) {
                                case 0:
                                    uz9Var2.X = !uz9Var2.X;
                                    uz9Var2.O(true);
                                    if (uz9Var2.X) {
                                        gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                                default:
                                    uz9Var2.W = !uz9Var2.W;
                                    uz9Var2.O(true);
                                    if (uz9Var2.W) {
                                        gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                        return;
                                    }
                                    return;
                            }
                        }
                    }));
                } else {
                    arrayList.add(tac.r(sc6.M0(2131745459, null)));
                }
                int size = arrayList3.size();
                if (!uz9Var.X) {
                    size = Math.min(5, size);
                }
                for (int i5 = 0; i5 < size; i5++) {
                    tac w = tac.w((TLObject) arrayList3.get(i5));
                    w.J = true;
                    arrayList.add(w);
                }
            }
            HashMap hashMap = ce7.s1(i3).O4;
            if (hashMap == null) {
                ed7Var = null;
            } else {
                ed7Var = (ed7) hashMap.get(0L);
            }
            if (ed7Var != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = ed7Var.b;
                int size2 = arrayList5.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj3 = arrayList5.get(i6);
                    i6++;
                    TLObject tLObject = (TLObject) obj3;
                    if (tLObject instanceof TLRPC.Chat) {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        TLRPC.Chat M02 = ce7.s1(i3).M0(Long.valueOf(chat.id));
                        if (fd2.r0(chat) && (M02 == null || fd2.r0(M02))) {
                            arrayList4.add(chat);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    arrayList.add(tac.r(sc6.M0(2131745431, null)));
                }
                int size3 = arrayList4.size();
                while (i4 < size3) {
                    Object obj4 = arrayList4.get(i4);
                    i4++;
                    arrayList.add(tac.w((TLRPC.Chat) obj4));
                }
                return;
            }
            arrayList.add(tac.p(30));
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            arrayList.add(tac.p(29));
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = uz9Var.T;
        int size4 = arrayList7.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList7.get(i7);
            i7++;
            TLRPC.Chat chat2 = (TLRPC.Chat) obj5;
            TLRPC.Chat M03 = ce7.s1(i3).M0(Long.valueOf(chat2.id));
            if (fd2.r0(chat2) && (M03 == null || fd2.r0(M03))) {
                arrayList6.add(chat2);
            }
        }
        ArrayList arrayList8 = uz9Var.U;
        int size5 = arrayList8.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList8.get(i8);
            i8++;
            TLRPC.Chat chat3 = (TLRPC.Chat) obj6;
            TLRPC.Chat M04 = ce7.s1(i3).M0(Long.valueOf(chat3.id));
            if (fd2.r0(chat3) && (M04 == null || fd2.r0(M04))) {
                arrayList6.add(chat3);
            }
        }
        ArrayList arrayList9 = uz9Var.V;
        int size6 = arrayList9.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj7 = arrayList9.get(i9);
            i9++;
            TLRPC.Chat chat4 = (TLRPC.Chat) obj7;
            TLRPC.Chat M05 = ce7.s1(i3).M0(Long.valueOf(chat4.id));
            if (fd2.r0(chat4) && (M05 == null || fd2.r0(M05))) {
                arrayList6.add(chat4);
            }
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList6.size() > 5 && !arrayList2.isEmpty()) {
                String M06 = sc6.M0(2131745534, null);
                if (uz9Var.W) {
                    i = 2131745060;
                } else {
                    i = 2131745059;
                }
                arrayList.add(tac.s(M06, sc6.M0(i, null), new View.OnClickListener() {
                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        uz9 uz9Var2 = uz9Var;
                        switch (b) {
                            case 0:
                                uz9Var2.X = !uz9Var2.X;
                                uz9Var2.O(true);
                                if (uz9Var2.X) {
                                    gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                            default:
                                uz9Var2.W = !uz9Var2.W;
                                uz9Var2.O(true);
                                if (uz9Var2.W) {
                                    gl.u1(uz9Var2.g0.getParentActivity().getCurrentFocus());
                                    return;
                                }
                                return;
                        }
                    }
                }));
            } else {
                arrayList.add(tac.r(sc6.M0(2131745534, null)));
            }
            int size7 = arrayList6.size();
            if (!uz9Var.W && !arrayList2.isEmpty()) {
                size7 = Math.min(5, size7);
            }
            for (int i10 = 0; i10 < size7; i10++) {
                arrayList.add(tac.w((TLObject) arrayList6.get(i10)));
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(tac.r(sc6.M0(2131745476, null)));
            int size8 = arrayList2.size();
            while (i4 < size8) {
                Object obj8 = arrayList2.get(i4);
                i4++;
                tac tacVar = new tac(33);
                tacVar.H = (y57) obj8;
                arrayList.add(tacVar);
            }
            if (uz9Var.b0) {
                arrayList.add(tac.p(1));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) obj2;
        sz9 sz9Var = (sz9) ((dm3) this.b);
        dk3 dk3Var = sz9Var.J0;
        gl.u1(dk3Var.getParentActivity().getCurrentFocus());
        gv5 L = gv5.L(dk3Var, (hx8) obj);
        if (!TextUtils.isEmpty(tL_sponsoredPeer.sponsor_info) || !TextUtils.isEmpty(tL_sponsoredPeer.additional_info)) {
            gv5 M = L.M();
            M.b(2131231246, sc6.M0(2131753741, null), new xn1(L, (byte) 11), false);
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
            L.b(2131232096, sc6.M0(2131744897, null), new b10(L, M, (byte) 10), false);
        }
        L.b(2131232193, sc6.M0(2131754939, null), new rr8(sz9Var, dk3Var, sz9Var.K0, L, (byte) 14), false);
        L.b(2131232076, sc6.M0(2131745953, null), new rr8(sz9Var, dk3Var, tL_sponsoredPeer, L, (byte) 15), false);
        L.k();
        L.b(2131232095, sc6.M0(2131746039, null), new hp9(sz9Var, dk3Var, L, (byte) 10), false);
        if (sc6.a0) {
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
        xw3 xw3Var = (xw3) this.b;
        String str = (String) obj;
        ix3 ix3Var = xw3Var.s;
        ix3Var.l1 = str;
        ix3Var.m1 = ((Integer) obj2).intValue();
        xw3Var.c.D(str);
    }

    private final void e(Object obj, Object obj2) {
        String str;
        x24 x24Var = (x24) this.b;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        g24 g24Var = x24Var.S1;
        if (g24Var != null && (g24Var.getDrawable() instanceof qr2)) {
            qr2 qr2Var = (qr2) x24Var.S1.getDrawable();
            int intValue = num.intValue();
            int intValue2 = num2.intValue();
            rr2 rr2Var = qr2Var.c;
            if (rr2Var.a != intValue) {
                rr2 rr2Var2 = qr2Var.g;
                if (rr2Var2 != null) {
                    qr2Var.c = rr2Var2;
                    rr2Var = rr2Var2;
                }
                if (rr2Var.a != intValue) {
                    rr2Var = new rr2(intValue, rr2Var.b ? 1 : 0);
                }
                qr2Var.g = rr2Var;
                lm lmVar = qr2Var.e;
                if (lmVar != null) {
                    lmVar.e(true, 0.0f);
                }
            }
            rr2 rr2Var3 = qr2Var.d;
            if (rr2Var3.a != intValue2) {
                rr2 rr2Var4 = qr2Var.h;
                if (rr2Var4 != null) {
                    qr2Var.d = rr2Var4;
                    rr2Var3 = rr2Var4;
                }
                if (rr2Var3.a != intValue2) {
                    rr2Var3 = new rr2(intValue2, rr2Var3.b ? 1 : 0);
                }
                qr2Var.h = rr2Var3;
                lm lmVar2 = qr2Var.f;
                if (lmVar2 != null) {
                    lmVar2.e(true, 0.0f);
                }
            }
            qr2Var.invalidateSelf();
            String str2 = (String) x24Var.S1.getTag();
            if (num.intValue() == -1 && num2.intValue() == -1) {
                yv3.j.remove(str2);
            } else {
                StringBuilder sb = new StringBuilder();
                String str3 = "";
                if (num.intValue() < 0) {
                    str = "";
                } else {
                    str = (String) sr2.a.get(num.intValue());
                }
                sb.append(str);
                sb.append("\u200d");
                if (num2.intValue() >= 0) {
                    str3 = (String) sr2.a.get(num2.intValue());
                }
                sb.append(str3);
                yv3.j.put(str2, sb.toString());
            }
            yv3.q();
        }
    }

    private final void f(Object obj, Object obj2) {
        x14 x14Var = (x14) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        ArrayList arrayList2 = x14Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            q14 q14Var = (q14) obj3;
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q14Var.b;
            boolean z = true;
            if (tL_messages_stickerSet != null) {
                if (tL_messages_stickerSet.set.id != x14Var.d) {
                    z = false;
                }
                int i2 = z14.b;
                tac K = tac.K(z14.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z;
                arrayList.add(K);
            } else {
                TLRPC.StickerSetCovered stickerSetCovered = q14Var.a;
                if (stickerSetCovered != null) {
                    if (stickerSetCovered.set.id != x14Var.d) {
                        z = false;
                    }
                    arrayList.add(z14.i(stickerSetCovered, q14Var, z));
                }
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        boolean z;
        s24 s24Var = (s24) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
        ArrayList arrayList2 = s24Var.F;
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
                if (tL_messages_stickerSet.set.id != s24Var.d) {
                    z2 = false;
                }
                int i2 = z14.b;
                tac K = tac.K(z14.class);
                long j = tL_messages_stickerSet.set.id;
                K.d = (int) ((j >>> 32) ^ j);
                K.C = j;
                K.H = tL_messages_stickerSet;
                K.e = z2;
                arrayList.add(K);
            }
        }
        ArrayList arrayList3 = s24Var.K;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList3.get(i3);
            i3++;
            q14 q14Var = (q14) obj4;
            TLRPC.StickerSet stickerSet = q14Var.c;
            if (longSparseIntArray.indexOfKey(stickerSet.id) < 0) {
                longSparseIntArray.append(stickerSet.id, 1);
                TLRPC.StickerSetCovered stickerSetCovered = q14Var.a;
                if (stickerSet.id == s24Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(z14.i(stickerSetCovered, q14Var, z));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        q34 q34Var = (q34) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        String M0 = sc6.M0(2131743636, null);
        int i = 2;
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.k = 2131624296;
        arrayList.add(tacVar);
        tac i2 = tac.i(1, sc6.M0(2131743639, null));
        i2.L(q34Var.c);
        arrayList.add(i2);
        if (q34Var.c) {
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131743635, null)));
            ik3 ik3Var = new ik3(q34Var, (byte) 7);
            int i3 = o34.b;
            tac K = tac.K(o34.class);
            K.d = 2;
            K.H = ik3Var;
            if (!q34Var.e) {
                if (q34Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
            }
            K.A = i;
            arrayList.add(K);
            arrayList.add(tac.C(sc6.M0(2131743634, null)));
        }
    }

    private final void i(Object obj, Object obj2) {
        ve5 ve5Var = (ve5) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ccc cccVar = (ccc) obj2;
        arrayList.add(tac.k(ve5Var.T1));
        arrayList.add(s74.i(sc6.M0(2131750824, null), sc6.M0(2131750825, null), 2131232180));
        arrayList.add(s74.i(sc6.M0(2131750822, null), gl.E2(gl.O2(sc6.M0(2131750823, null), -1, 0, new uw3(ve5Var, (byte) 11), null), true), 2131232080));
        arrayList.add(s74.i(sc6.M0(2131750820, null), sc6.M0(2131750821, null), 2131231914));
        arrayList.add(s74.i(sc6.M0(2131750818, null), sc6.M0(2131750819, null), 2131231816));
        arrayList.add(tac.D(gl.M(68.0f)));
    }

    @Override
    public final void a(Object obj, Object obj2) {
        tac j;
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
                z82 z82Var = (z82) this.b;
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                ArrayList arrayList2 = z82Var.G;
                lnb lnbVar = z82Var.e;
                if (lnbVar != null && z82Var.f != null) {
                    arrayList.add(tac.j(1, lnbVar));
                    arrayList.add(tac.l(2, z82Var.f));
                    int i9 = z82Var.Z;
                    if (i9 == 1 || i9 == 0 || z82Var.a) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            View view = (View) arrayList2.get(i10);
                            if (((Boolean) z82Var.H.get(i10)).booleanValue()) {
                                j = tac.l(i10 + 100, view);
                            } else {
                                j = tac.j(i10 + 100, view);
                            }
                            arrayList.add(j);
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                m92 m92Var = (m92) this.b;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(m92Var).g0(tL_error, false);
                }
                gl.C2(m92Var.k0);
                gl.C2(m92Var.h0);
                gl.C2(m92Var.j0);
                return;
            case 2:
                jf2 jf2Var = (jf2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    jf2Var.getMessagesController().Y3(updates, false);
                    return;
                }
                return;
            case 3:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                gl.e3(new lf2((kg2) this.b, (byte) 1), 1000L);
                return;
            case 4:
                mg2 mg2Var = (mg2) this.b;
                ArrayList arrayList3 = (ArrayList) obj;
                ccc cccVar2 = (ccc) obj2;
                cccVar2.G = true;
                arrayList3.add(tac.l(-5, mg2Var.V1));
                TL_account.TL_connectedBot tL_connectedBot = mg2Var.S1;
                if (tL_connectedBot != null) {
                    if (TLObject.hasFlag(tL_connectedBot.flags, 1) || TLObject.hasFlag(tL_connectedBot.flags, 2) || TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                        dp1.o(2131745279, null, arrayList3);
                        if (TLObject.hasFlag(tL_connectedBot.flags, 1)) {
                            arrayList3.add(tac.f(sc6.M0(2131745276, null), tL_connectedBot.device, 1));
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, 4)) {
                            i = 2;
                            arrayList3.add(tac.f(sc6.M0(2131745275, null), tL_connectedBot.location, 2));
                        } else {
                            i = 2;
                        }
                        if (TLObject.hasFlag(tL_connectedBot.flags, i)) {
                            arrayList3.add(tac.f(sc6.M0(2131745277, null), sc6.x(tL_connectedBot.date, false), 3));
                        }
                        arrayList3.add(tac.C(null));
                    }
                    cccVar2.V();
                    arrayList3.add(tac.u(sc6.M0(2131752792, null)));
                    tac x = tac.x(-1, sc6.M0(2131752754, null));
                    x.L(mg2Var.a2);
                    arrayList3.add(x);
                    int i11 = mg2.f2;
                    tac x2 = tac.x(-2, sc6.M0(2131752749, null));
                    x2.L(!mg2Var.a2);
                    arrayList3.add(x2);
                    cccVar2.U();
                    arrayList3.add(tac.C(null));
                    v41 v41Var = mg2Var.U1;
                    if (v41Var != null) {
                        v41Var.a(arrayList3, cccVar2, true);
                    }
                    arrayList3.add(tac.C(sc6.M0(2131752791, null)));
                    return;
                }
                return;
            case 5:
                final vg2 vg2Var = (vg2) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                ccc cccVar3 = (ccc) obj2;
                LongSparseArray longSparseArray = vg2Var.O;
                String M0 = sc6.M0(2131752756, null);
                String M02 = sc6.M0(2131752755, null);
                tac tacVar = new tac(2);
                tacVar.m = M0;
                tacVar.p = M02;
                tacVar.n = "tg_superplaceholders_android_2";
                tacVar.o = "🤖🏝️";
                tacVar.A = 120;
                arrayList4.add(tacVar);
                if (vg2Var.N != null) {
                    cccVar3.V();
                    long j2 = vg2Var.N.id;
                    tac tacVar2 = new tac(13);
                    tacVar2.y = j2;
                    tacVar2.L(true);
                    tacVar2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b = r2;
                            vg2 vg2Var2 = vg2Var;
                            switch (b) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var2.K;
                                    if (tL_businessBotRights2.edit_name && tL_businessBotRights2.edit_bio && tL_businessBotRights2.edit_profile_photo && tL_businessBotRights2.edit_username) {
                                        tL_businessBotRights2.edit_username = false;
                                        tL_businessBotRights2.edit_profile_photo = false;
                                        tL_businessBotRights2.edit_bio = false;
                                        tL_businessBotRights2.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var2.K;
                                    if (tL_businessBotRights3.view_gifts && tL_businessBotRights3.sell_gifts && tL_businessBotRights3.change_gift_settings && tL_businessBotRights3.transfer_and_upgrade_gifts && tL_businessBotRights3.transfer_stars) {
                                        tL_businessBotRights3.transfer_stars = false;
                                        tL_businessBotRights3.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights3.change_gift_settings = false;
                                        tL_businessBotRights3.sell_gifts = false;
                                        tL_businessBotRights3.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = vg2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(tacVar2);
                    cccVar3.U();
                    z = true;
                } else {
                    cccVar3.V();
                    arrayList4.add(tac.k(vg2Var.e));
                    longSparseArray.clear();
                    int i12 = 0;
                    boolean z12 = false;
                    while (i12 < vg2Var.d.d.size()) {
                        TLObject tLObject = (TLObject) vg2Var.d.d.get(i12);
                        if (tLObject instanceof TLRPC.User) {
                            TLRPC.User user = (TLRPC.User) tLObject;
                            if (user.bot) {
                                boolean z13 = z11;
                                long j3 = user.id;
                                z3 = z13;
                                String str2 = vg2Var.E;
                                tac tacVar3 = new tac(13);
                                tacVar3.y = j3;
                                tacVar3.o = str2;
                                arrayList4.add(tacVar3);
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
                    for (int i13 = 0; i13 < vg2Var.d.e.size(); i13++) {
                        TLObject tLObject2 = (TLObject) vg2Var.d.e.get(i13);
                        if (tLObject2 instanceof TLRPC.User) {
                            TLRPC.User user2 = (TLRPC.User) tLObject2;
                            if (user2.bot) {
                                long j4 = user2.id;
                                String str3 = vg2Var.E;
                                tac tacVar4 = new tac(13);
                                tacVar4.y = j4;
                                tacVar4.o = str3;
                                arrayList4.add(tacVar4);
                                longSparseArray.put(user2.id, user2);
                                z12 = z;
                            }
                        }
                    }
                    if (longSparseArray.size() <= 0 && (!TextUtils.isEmpty(vg2Var.f.getText().toString()) || vg2Var.d.e() || vg2Var.y)) {
                        arrayList4.add(tac.k(vg2Var.n));
                        z2 = z;
                    } else {
                        z2 = z12;
                    }
                    View view2 = vg2Var.h;
                    if (z2) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    view2.setVisibility(i2);
                    cccVar3.U();
                }
                arrayList4.add(tac.C(sc6.M0(2131752788, null)));
                cccVar3.V();
                tac u = tac.u(sc6.M0(2131752792, null));
                if (vg2Var.N != null) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                u.g = z4;
                arrayList4.add(u);
                tac x3 = tac.x(-1, sc6.M0(2131752754, null));
                x3.L(vg2Var.J);
                if (vg2Var.N != null) {
                    z5 = z;
                } else {
                    z5 = false;
                }
                x3.g = z5;
                arrayList4.add(x3);
                tac x4 = tac.x(-2, sc6.M0(2131752749, null));
                x4.L(!vg2Var.J);
                if (vg2Var.N != null) {
                    z6 = z;
                } else {
                    z6 = false;
                }
                x4.g = z6;
                arrayList4.add(x4);
                cccVar3.U();
                arrayList4.add(tac.C(null));
                v41 v41Var2 = vg2Var.w;
                if (vg2Var.N != null) {
                    z7 = z;
                } else {
                    z7 = false;
                }
                v41Var2.a(arrayList4, cccVar3, z7);
                arrayList4.add(tac.C(sc6.M0(2131752791, null)));
                if (vg2Var.N != null) {
                    cccVar3.V();
                    arrayList4.add(tac.u(sc6.M0(2131752781, null)));
                    String M03 = sc6.M0(2131752768, null);
                    StringBuilder sb = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights = vg2Var.K;
                    sb.append((tL_businessBotRights.reply ? 1 : 0) + 1 + (tL_businessBotRights.read_messages ? 1 : 0) + (tL_businessBotRights.delete_sent_messages ? 1 : 0) + (tL_businessBotRights.delete_received_messages ? 1 : 0));
                    sb.append("/5");
                    tac o = tac.o(-4, M03, sb.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights2 = vg2Var.K;
                    if (tL_businessBotRights2.reply && tL_businessBotRights2.read_messages && tL_businessBotRights2.delete_received_messages && tL_businessBotRights2.delete_sent_messages) {
                        z8 = z;
                    } else {
                        z8 = false;
                    }
                    o.L(z8);
                    o.f = !vg2Var.Q;
                    boolean z14 = z;
                    final byte b = z14 ? (byte) 1 : (byte) 0;
                    o.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            vg2 vg2Var2 = vg2Var;
                            switch (b2) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
                                    if (tL_businessBotRights32.view_gifts && tL_businessBotRights32.sell_gifts && tL_businessBotRights32.change_gift_settings && tL_businessBotRights32.transfer_and_upgrade_gifts && tL_businessBotRights32.transfer_stars) {
                                        tL_businessBotRights32.transfer_stars = false;
                                        tL_businessBotRights32.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights32.change_gift_settings = false;
                                        tL_businessBotRights32.sell_gifts = false;
                                        tL_businessBotRights32.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights4 = vg2Var2.K;
                                    tL_businessBotRights4.manage_stories = !tL_businessBotRights4.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o);
                    if (vg2Var.Q) {
                        tac z15 = tac.z(-5, sc6.M0(2131752770, null));
                        z15.L(z14);
                        z15.g = false;
                        z15.i = z14 ? 1 : 0;
                        arrayList4.add(z15);
                        tac z16 = tac.z(-6, sc6.M0(2131752769, null));
                        z16.L(vg2Var.K.reply);
                        z16.i = z14 ? 1 : 0;
                        arrayList4.add(z16);
                        tac z17 = tac.z(-7, sc6.M0(2131752771, null));
                        z17.L(vg2Var.K.read_messages);
                        z17.i = z14 ? 1 : 0;
                        arrayList4.add(z17);
                        tac z18 = tac.z(-8, sc6.M0(2131752772, null));
                        z18.L(vg2Var.K.delete_sent_messages);
                        z18.i = z14 ? 1 : 0;
                        arrayList4.add(z18);
                        tac z19 = tac.z(-9, sc6.M0(2131752773, null));
                        z19.L(vg2Var.K.delete_received_messages);
                        z19.i = z14 ? 1 : 0;
                        arrayList4.add(z19);
                    }
                    String M04 = sc6.M0(2131752764, null);
                    StringBuilder sb2 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights3 = vg2Var.K;
                    sb2.append((tL_businessBotRights3.edit_name ? 1 : 0) + (tL_businessBotRights3.edit_bio ? 1 : 0) + (tL_businessBotRights3.edit_profile_photo ? 1 : 0) + (tL_businessBotRights3.edit_username ? 1 : 0));
                    sb2.append("/4");
                    tac o2 = tac.o(-10, M04, sb2.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights4 = vg2Var.K;
                    if (tL_businessBotRights4.edit_name && tL_businessBotRights4.edit_bio && tL_businessBotRights4.edit_profile_photo && tL_businessBotRights4.edit_username) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    o2.L(z9);
                    o2.f = !vg2Var.R;
                    o2.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            vg2 vg2Var2 = vg2Var;
                            switch (b2) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = vg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o2);
                    if (vg2Var.R) {
                        tac z20 = tac.z(-11, sc6.M0(2131752766, null));
                        z20.L(vg2Var.K.edit_name);
                        z20.i = 1;
                        arrayList4.add(z20);
                        tac z21 = tac.z(-12, sc6.M0(2131752767, null));
                        z21.L(vg2Var.K.edit_bio);
                        z21.i = 1;
                        arrayList4.add(z21);
                        tac z22 = tac.z(-13, sc6.M0(2131752765, null));
                        z22.L(vg2Var.K.edit_profile_photo);
                        z22.i = 1;
                        arrayList4.add(z22);
                        tac z23 = tac.z(-14, sc6.M0(2131752763, null));
                        z23.L(vg2Var.K.edit_username);
                        z23.i = 1;
                        arrayList4.add(z23);
                    }
                    String M05 = sc6.M0(2131752780, null);
                    StringBuilder sb3 = new StringBuilder();
                    TL_account.TL_businessBotRights tL_businessBotRights5 = vg2Var.K;
                    sb3.append((tL_businessBotRights5.view_gifts ? 1 : 0) + (tL_businessBotRights5.sell_gifts ? 1 : 0) + (tL_businessBotRights5.change_gift_settings ? 1 : 0) + (tL_businessBotRights5.transfer_and_upgrade_gifts ? 1 : 0) + (tL_businessBotRights5.transfer_stars ? 1 : 0));
                    sb3.append("/5");
                    tac o3 = tac.o(-15, M05, sb3.toString());
                    TL_account.TL_businessBotRights tL_businessBotRights6 = vg2Var.K;
                    if (tL_businessBotRights6.view_gifts && tL_businessBotRights6.sell_gifts && tL_businessBotRights6.change_gift_settings && tL_businessBotRights6.transfer_and_upgrade_gifts && tL_businessBotRights6.transfer_stars) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    o3.L(z10);
                    o3.f = !vg2Var.S;
                    o3.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            vg2 vg2Var2 = vg2Var;
                            switch (b2) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = vg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o3);
                    if (vg2Var.S) {
                        tac z24 = tac.z(-16, sc6.M0(2131752775, null));
                        z24.L(vg2Var.K.view_gifts);
                        z24.i = 1;
                        arrayList4.add(z24);
                        tac z25 = tac.z(-17, sc6.M0(2131752779, null));
                        z25.L(vg2Var.K.sell_gifts);
                        z25.i = 1;
                        arrayList4.add(z25);
                        tac z26 = tac.z(-18, sc6.M0(2131752778, null));
                        z26.L(vg2Var.K.change_gift_settings);
                        z26.i = 1;
                        arrayList4.add(z26);
                        tac z27 = tac.z(-19, sc6.M0(2131752777, null));
                        z27.L(vg2Var.K.transfer_and_upgrade_gifts);
                        z27.i = 1;
                        arrayList4.add(z27);
                        tac z28 = tac.z(-20, sc6.M0(2131752776, null));
                        z28.L(vg2Var.K.transfer_stars);
                        z28.i = 1;
                        arrayList4.add(z28);
                    }
                    tac o4 = tac.o(-21, sc6.M0(2131752762, null), "");
                    o4.L(vg2Var.K.manage_stories);
                    o4.E = new View.OnClickListener() {
                        @Override
                        public final void onClick(View view22) {
                            byte b2 = b;
                            vg2 vg2Var2 = vg2Var;
                            switch (b2) {
                                case 0:
                                    vg2Var2.N = null;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 1:
                                    TL_account.TL_businessBotRights tL_businessBotRights32 = vg2Var2.K;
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
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                                case 2:
                                    TL_account.TL_businessBotRights tL_businessBotRights22 = vg2Var2.K;
                                    if (tL_businessBotRights22.edit_name && tL_businessBotRights22.edit_bio && tL_businessBotRights22.edit_profile_photo && tL_businessBotRights22.edit_username) {
                                        tL_businessBotRights22.edit_username = false;
                                        tL_businessBotRights22.edit_profile_photo = false;
                                        tL_businessBotRights22.edit_bio = false;
                                        tL_businessBotRights22.edit_name = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-14, true, new og2(vg2Var2, (byte) 2));
                                    return;
                                case 3:
                                    TL_account.TL_businessBotRights tL_businessBotRights322 = vg2Var2.K;
                                    if (tL_businessBotRights322.view_gifts && tL_businessBotRights322.sell_gifts && tL_businessBotRights322.change_gift_settings && tL_businessBotRights322.transfer_and_upgrade_gifts && tL_businessBotRights322.transfer_stars) {
                                        tL_businessBotRights322.transfer_stars = false;
                                        tL_businessBotRights322.transfer_and_upgrade_gifts = false;
                                        tL_businessBotRights322.change_gift_settings = false;
                                        tL_businessBotRights322.sell_gifts = false;
                                        tL_businessBotRights322.view_gifts = false;
                                        vg2Var2.c.g3.O(true);
                                        vg2Var2.Y(true);
                                        return;
                                    }
                                    vg2Var2.X(-17, true, new og2(vg2Var2, (byte) 1));
                                    return;
                                default:
                                    TL_account.TL_businessBotRights tL_businessBotRights42 = vg2Var2.K;
                                    tL_businessBotRights42.manage_stories = !tL_businessBotRights42.manage_stories;
                                    vg2Var2.c.g3.O(true);
                                    vg2Var2.Y(true);
                                    return;
                            }
                        }
                    };
                    arrayList4.add(o4);
                    cccVar3.U();
                    arrayList4.add(tac.B(-4, null));
                    arrayList4.add(tac.B(-5, null));
                    arrayList4.add(tac.B(-6, null));
                    arrayList4.add(tac.B(-7, null));
                    return;
                }
                return;
            case 6:
                ((rn4) this.b).a0(((Boolean) obj2).booleanValue(), false, (((Float) obj).floatValue() * 2.3f) + 0.2f);
                return;
            case 7:
                tn2 tn2Var = (tn2) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ccc cccVar4 = (ccc) obj2;
                arrayList5.add(tac.E(0, gl.M(12.0f)));
                arrayList5.add(tac.j(1, tn2Var.U1));
                arrayList5.add(tac.E(2, gl.M(12.0f)));
                arrayList5.add(tac.t(3, sc6.M0(2131751904, null)));
                tn2Var.X1 = arrayList5.size();
                String M06 = sc6.M0(2131751903, null);
                boolean z29 = tn2Var.W1;
                if (z29) {
                    i3 = 2131751902;
                } else {
                    i3 = 2131751901;
                }
                tac y = tac.y(151, M06, sc6.M0(i3, null));
                y.L(!tn2Var.T1);
                arrayList5.add(y);
                String M07 = sc6.M0(2131751907, null);
                if (z29) {
                    i4 = 2131751906;
                } else {
                    i4 = 2131751905;
                }
                tac y2 = tac.y(150, M07, sc6.M0(i4, null));
                y2.L(tn2Var.T1);
                arrayList5.add(y2);
                arrayList5.add(tac.B(6, sc6.M0(2131751908, null)));
                return;
            case 8:
                ccc cccVar5 = (ccc) obj2;
                ((ArrayList) obj).add(tac.j(0, ((ho2) this.b).S1));
                return;
            case 9:
                ccc cccVar6 = (ccc) obj2;
                ((ro2) this.b).w.c((ArrayList) obj);
                return;
            case 10:
                lu2 lu2Var = (lu2) this.b;
                ArrayList arrayList6 = (ArrayList) obj;
                ccc cccVar7 = (ccc) obj2;
                TLRPC.User X1 = lu2Var.getMessagesController().X1(Long.valueOf(lu2Var.I));
                arrayList6.add(tac.k(lu2Var.W));
                arrayList6.add(tac.k(lu2Var.b));
                arrayList6.add(tac.k(lu2Var.c));
                if (TextUtils.isEmpty(lu2Var.Z())) {
                    arrayList6.add(tac.C(gl.H2(gl.T2(sc6.M0(2131748155, null)), cec.k(X1, true), "%1$s")));
                } else if (lu2Var.L) {
                    arrayList6.add(tac.C(gl.T2(sc6.a0("MobileVisibleInfo", null, 2131748154, cec.k(X1, true)))));
                } else {
                    arrayList6.add(tac.C(null));
                }
                if (lu2Var.J && lu2Var.L) {
                    tac i14 = tac.i(2, sc6.M0(2131754440, null));
                    i14.L(lu2Var.Y);
                    arrayList6.add(i14);
                    arrayList6.add(tac.C(sc6.a0(null, null, 2131754439, cec.k(X1, true))));
                }
                arrayList6.add(tac.k(lu2Var.d));
                arrayList6.add(tac.C(sc6.M0(2131754387, null)));
                if (!lu2Var.J) {
                    TLRPC.UserFull Y1 = lu2Var.getMessagesController().Y1(lu2Var.I);
                    if (Y1 != null && Y1.birthday == null) {
                        arrayList6.add(tac.k(lu2Var.G));
                    }
                    arrayList6.add(tac.k(lu2Var.y));
                    arrayList6.add(tac.k(lu2Var.E));
                    if (X1 != null && (userProfilePhoto = X1.photo) != null && userProfilePhoto.personal) {
                        arrayList6.add(tac.k(lu2Var.F));
                    }
                    arrayList6.add(tac.C(null));
                    tac e = tac.e(1, sc6.M0(2131751509, null));
                    e.s = true;
                    arrayList6.add(e);
                }
                arrayList6.add(tac.C(null));
                if (lu2Var.Z) {
                    gl.d3(new bu2(lu2Var, X1, (byte) 0));
                    lu2Var.Z = false;
                    gl.e3(new zt2(lu2Var, (byte) 1), 200L);
                    return;
                }
                return;
            case 11:
                ((ax2) this.b).f((Bitmap) obj, (Bitmap) obj2);
                return;
            case 12:
                ww2 ww2Var = (ww2) this.b;
                CharSequence charSequence = (CharSequence) obj;
                gfc gfcVar = (gfc) obj2;
                ax2 ax2Var = ww2Var.a;
                yw2 yw2Var = ax2Var.l;
                if (yw2Var != null) {
                    String join = TextUtils.join("", ax2Var.o);
                    if (gfcVar != null) {
                        ux1Var = new ux1(ww2Var, gfcVar, (byte) 12);
                    }
                    yw2Var.F(charSequence, join, ux1Var);
                    if (gfcVar == null) {
                        ax2Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 13:
                az2 az2Var = (az2) this.b;
                ArrayList arrayList7 = (ArrayList) obj;
                ccc cccVar8 = (ccc) obj2;
                ArrayList arrayList8 = az2Var.V1;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int M = gl.M(13.0f) + ((gl.q.y - a.getCurrentActionBarHeight()) - gl.M(68.0f));
                    int M2 = gl.M(88.0f) + az2Var.g2;
                    arrayList7.add(tac.E(0, M2));
                    int i15 = M - M2;
                    int size = arrayList8.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj3 = arrayList8.get(i16);
                        i16++;
                        for (TLRPC.TL_help_country tL_help_country : (List) az2Var.U1.get((String) obj3)) {
                            if (TextUtils.isEmpty(az2Var.X1) || e5a.c1(tL_help_country, gl.J3(az2Var.X1).toLowerCase())) {
                                i15 -= gl.M(44.0f);
                                boolean containsKey = az2Var.e2.containsKey(tL_help_country.iso2);
                                int i17 = zy2.b;
                                tac K = tac.K(zy2.class);
                                K.m = tL_help_country.iso2;
                                K.H = tL_help_country;
                                K.e = containsKey;
                                arrayList7.add(K);
                            }
                        }
                    }
                    arrayList7.add(tac.E(1, Math.max(0, i15)));
                    return;
                }
                return;
            case 14:
                s13 s13Var = (s13) this.b;
                ArrayList arrayList9 = (ArrayList) obj;
                ccc cccVar9 = (ccc) obj2;
                arrayList9.add(tac.k(s13Var.S1));
                arrayList9.add(tac.C(null));
                ArrayList arrayList10 = s13Var.V1;
                if (arrayList10 != null && !arrayList10.isEmpty()) {
                    dp1.o(2131749235, null, arrayList9);
                    while (i8 < arrayList10.size()) {
                        Long l = (Long) arrayList10.get(i8);
                        l.getClass();
                        TLRPC.User X12 = ce7.s1(s13Var.a).X1(l);
                        if (X12 != null) {
                            int i18 = o5a.b;
                            tac K2 = tac.K(o5a.class);
                            K2.H = X12;
                            K2.L(s13Var.W1.contains(l));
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
                h23 h23Var = (h23) this.b;
                ArrayList arrayList11 = (ArrayList) obj;
                ccc cccVar10 = (ccc) obj2;
                u1 u1Var = h23Var.b2;
                u1 u1Var2 = u1Var;
                if (u1Var == null) {
                    Context context = h23Var.getContext();
                    kqb kqbVar = h23Var.J0;
                    u1 u1Var3 = new u1((byte) 6, context, false);
                    u1Var3.setOrientation(1);
                    ?? imageView = new ImageView(context);
                    imageView.setAutoRepeat(true);
                    imageView.f(2131624326, 112, 112, null);
                    imageView.d();
                    u1Var3.addView((View) imageView, que.t(112, 112, 49, 0, 24, 0, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(gl.o());
                    textView.setText(sc6.a0(null, null, 2131744083, new Object[0]));
                    textView.setTextSize(1, 20.0f);
                    nrb.X(textView, pqb.G6, kqbVar);
                    u1Var3.addView(textView, que.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(1);
                    nrb.X(textView2, pqb.j5, kqbVar);
                    textView2.setText(sc6.a0(null, null, 2131742880, new Object[0]));
                    textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
                    u1Var3.addView(textView2, que.t(-2, -2, 1, 28, 0, 28, 17));
                    h23Var.b2 = u1Var3;
                    u1Var2 = u1Var3;
                }
                arrayList11.add(tac.k(u1Var2));
                arrayList11.add(tac.C(null));
                arrayList11.add(tac.u(sc6.M0(2131743075, null)));
                String str4 = h23Var.W1;
                String M08 = sc6.M0(2131743076, null);
                int i19 = g23.b;
                tac K3 = tac.K(g23.class);
                K3.m = str4;
                K3.o = M08;
                K3.j = false;
                K3.g = false;
                arrayList11.add(K3);
                SpannableStringBuilder spannableStringBuilder = h23Var.Y1;
                String M09 = sc6.M0(2131743077, null);
                tac K4 = tac.K(g23.class);
                K4.m = spannableStringBuilder;
                K4.o = M09;
                K4.j = true;
                K4.g = false;
                arrayList11.add(K4);
                if (h23Var.a2) {
                    if (h23Var.S1) {
                        i5 = 2131743072;
                    } else {
                        i5 = 2131743073;
                    }
                    str = sc6.M0(i5, null);
                }
                arrayList11.add(tac.C(str));
                return;
            case 16:
                b53 b53Var = (b53) this.b;
                TL_wallet.currencyRates currencyrates = (TL_wallet.currencyRates) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (tL_error4 != null) {
                    ck9.s(tL_error4.text, new StringBuilder("[gram-wallet] failed to load currency rates: "));
                    return;
                } else {
                    Utilities.d.c(new a53(b53Var, currencyrates, (byte) 0));
                    return;
                }
            case 17:
                dk3 dk3Var = (dk3) this.b;
                Long l2 = (Long) obj2;
                dk3Var.R1 = (Long) obj;
                dk3Var.p5();
                return;
            case 18:
                e eVar = (e) obj;
                Long l3 = (Long) obj2;
                ((Runnable) this.b).run();
                return;
            case 19:
                final wk3 wk3Var = (wk3) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                ccc cccVar11 = (ccc) obj2;
                int i20 = wk3Var.Q;
                ik3 ik3Var = wk3Var.k0;
                vk3 vk3Var = wk3Var.T;
                ArrayList arrayList13 = wk3Var.W;
                boolean z30 = wk3Var.S;
                HashSet hashSet = new HashSet();
                if (!TextUtils.isEmpty(wk3Var.h0)) {
                    ArrayList arrayList14 = new ArrayList();
                    arrayList14.addAll(wk3Var.U);
                    arrayList14.addAll(wk3Var.V);
                    if (!arrayList14.isEmpty()) {
                        if (arrayList14.size() > 5 && !arrayList13.isEmpty() && !z30) {
                            String M010 = sc6.M0(2131745542, null);
                            if (wk3Var.Y) {
                                i7 = 2131745060;
                            } else {
                                i7 = 2131745059;
                            }
                            arrayList12.add(tac.s(M010, sc6.M0(i7, null), new View.OnClickListener() {
                                @Override
                                public final void onClick(View view3) {
                                    byte b2 = r2;
                                    wk3 wk3Var2 = wk3Var;
                                    switch (b2) {
                                        case 0:
                                            wk3Var2.Y = !wk3Var2.Y;
                                            wk3Var2.O(true);
                                            return;
                                        default:
                                            wk3Var2.X = !wk3Var2.X;
                                            wk3Var2.O(true);
                                            return;
                                    }
                                }
                            }));
                        } else {
                            arrayList12.add(tac.r(sc6.M0(2131745542, null)));
                        }
                        int size2 = arrayList14.size();
                        if (!wk3Var.Y && !arrayList13.isEmpty() && !z30) {
                            size2 = Math.min(5, size2);
                        }
                        for (int i21 = 0; i21 < size2; i21++) {
                            tac w = tac.w((TLObject) arrayList14.get(i21));
                            w.u = true;
                            w.I = ik3Var;
                            arrayList12.add(w);
                        }
                    }
                    if (!arrayList13.isEmpty() && !z30) {
                        arrayList12.add(tac.r(sc6.M0(2131745476, null)));
                        int size3 = arrayList13.size();
                        while (i8 < size3) {
                            Object obj4 = arrayList13.get(i8);
                            i8++;
                            tac tacVar5 = new tac(33);
                            tacVar5.H = (y57) obj4;
                            arrayList12.add(tacVar5);
                        }
                        if (wk3Var.e0) {
                            arrayList12.add(tac.p(1));
                            return;
                        }
                        return;
                    }
                    return;
                }
                ArrayList arrayList15 = ot6.d0(i20).m1;
                ArrayList arrayList16 = new ArrayList();
                if (arrayList15 != null) {
                    for (int i22 = 0; i22 < arrayList15.size(); i22++) {
                        TLRPC.User X13 = ce7.s1(i20).X1(Long.valueOf(fg3.n(((TLRPC.TL_topPeer) arrayList15.get(i22)).peer)));
                        if (X13 != null && X13.bot) {
                            arrayList16.add(X13);
                        }
                    }
                }
                wk3Var.a0 = arrayList12.size();
                if (!arrayList16.isEmpty() && !z30) {
                    if (arrayList16.size() > 5) {
                        String M011 = sc6.M0(2131745540, null);
                        if (wk3Var.X) {
                            i6 = 2131745060;
                        } else {
                            i6 = 2131745059;
                        }
                        arrayList12.add(tac.s(M011, sc6.M0(i6, null), new View.OnClickListener() {
                            @Override
                            public final void onClick(View view3) {
                                byte b2 = r2;
                                wk3 wk3Var2 = wk3Var;
                                switch (b2) {
                                    case 0:
                                        wk3Var2.Y = !wk3Var2.Y;
                                        wk3Var2.O(true);
                                        return;
                                    default:
                                        wk3Var2.X = !wk3Var2.X;
                                        wk3Var2.O(true);
                                        return;
                                }
                            }
                        }));
                    } else {
                        arrayList12.add(tac.r(sc6.M0(2131745540, null)));
                    }
                    int i23 = 0;
                    for (int i24 = 5; i23 < arrayList16.size() && (i23 < i24 || wk3Var.X); i24 = 5) {
                        TLRPC.User user3 = (TLRPC.User) arrayList16.get(i23);
                        if (!hashSet.contains(Long.valueOf(user3.id))) {
                            hashSet.add(Long.valueOf(user3.id));
                            tac w2 = tac.w(user3);
                            w2.r = true;
                            w2.u = true;
                            w2.I = ik3Var;
                            arrayList12.add(w2);
                        }
                        i23++;
                    }
                }
                hashSet.clear();
                wk3Var.b0 = arrayList12.size();
                ArrayList arrayList17 = vk3Var.h;
                if (!arrayList17.isEmpty()) {
                    if (!z30) {
                        arrayList12.add(tac.r(sc6.M0(2131745539, null)));
                    }
                    int i25 = 0;
                    while (i8 < arrayList17.size()) {
                        TLRPC.User user4 = (TLRPC.User) arrayList17.get(i8);
                        if (!hashSet.contains(Long.valueOf(user4.id))) {
                            hashSet.add(Long.valueOf(user4.id));
                            tac w3 = tac.w(user4);
                            w3.r = true;
                            w3.s = true;
                            w3.u = true;
                            w3.I = ik3Var;
                            arrayList12.add(w3);
                            i25 = 1;
                        }
                        i8++;
                    }
                    if (vk3Var.c || !vk3Var.e) {
                        arrayList12.add(tac.p(29));
                        arrayList12.add(tac.p(29));
                        arrayList12.add(tac.p(29));
                    }
                    i8 = i25;
                } else if (vk3Var.c || !vk3Var.e) {
                    if (!z30) {
                        arrayList12.add(tac.p(30));
                    }
                    arrayList12.add(tac.p(29));
                    arrayList12.add(tac.p(29));
                    arrayList12.add(tac.p(29));
                    arrayList12.add(tac.p(29));
                }
                if (i8 != 0) {
                    arrayList12.add(tac.C(wk3Var.Z));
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
                qw3 qw3Var = (qw3) this.b;
                String str5 = (String) obj;
                ix3 ix3Var = qw3Var.r;
                ix3Var.l1 = str5;
                ix3Var.m1 = ((Integer) obj2).intValue();
                qw3Var.c.G(str5);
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
                z31.p0(z32, (floatValue * 2.8f) + 0.2f);
                return;
        }
    }
}
