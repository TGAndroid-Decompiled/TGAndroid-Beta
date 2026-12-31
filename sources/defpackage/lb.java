package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class lb implements View.OnClickListener {
    public final byte a;
    public final byte b;
    public final Object c;

    public lb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        yjf yjfVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        tp9 W2;
        wp9 q;
        boolean z13;
        String M0;
        int i;
        int i2;
        iqb O0;
        s8d s8dVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z14;
        String G;
        String G2;
        int i3;
        int i4;
        boolean z15;
        byte b = this.a;
        String str = "";
        kmc kmcVar = null;
        r6 = null;
        flc flcVar = null;
        kmcVar = null;
        byte b2 = this.b;
        Object obj = this.c;
        boolean z16 = true;
        char c = 1;
        switch (b) {
            case 0:
                mb mbVar = (mb) obj;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            mbVar.Z1 = !mbVar.Z1;
                        }
                    } else {
                        mbVar.Y1 = !mbVar.Y1;
                    }
                } else {
                    mbVar.X1 = !mbVar.X1;
                }
                mbVar.R1.O(true);
                mbVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((dv1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                e61 e61Var = ((wz1) obj).h;
                if (e61Var != null) {
                    e61Var.h(b2);
                    return;
                }
                return;
            case 3:
                a16 a16Var = (a16) obj;
                a16Var.U.dismiss();
                int i5 = a16Var.g0;
                if (i5 >= 0) {
                    e71 e71Var = a16Var.h0;
                    int[] iArr = e71Var.c;
                    if (!e71Var.b) {
                        e71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = oia.q().getInt(loa.k(i6, "keep_media_type_"), e71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    oia.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    x06 x06Var = a16Var.i0;
                    if (x06Var != null) {
                        x06Var.a(b2);
                        return;
                    }
                    return;
                }
                x06 x06Var2 = a16Var.i0;
                if (x06Var2 != null) {
                    x06Var2.a(b2);
                    return;
                }
                return;
            case 4:
                x68 x68Var = (x68) obj;
                e68 e68Var = x68Var.H1;
                x68Var.W0 = b2;
                if (b2 == 1) {
                    x68Var.m0 = x68Var.k0;
                } else if (b2 == 4) {
                    x68Var.m0 = x68Var.l0;
                } else if (b2 == 2) {
                    x68Var.m0 = x68Var.i0;
                } else if (b2 == 3) {
                    x68Var.m0 = x68Var.j0;
                } else {
                    x68Var.m0 = x68Var.h0;
                }
                m2a m2aVar = (m2a) view.getTag();
                PhotoViewer.q0().U1(null, x68Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(x68Var.n1);
                    PhotoViewer.q0().k1(arrayList, 0, e68Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(x68Var.p1);
                    PhotoViewer.q0().k1(arrayList2, 0, e68Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(x68Var.q1);
                    PhotoViewer.q0().k1(arrayList3, 0, e68Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = x68Var.m1;
                    q0.k1(arrayList4, arrayList4.indexOf(m2aVar), e68Var);
                    return;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = x68Var.o1;
                    q02.k1(arrayList5, arrayList5.indexOf(m2aVar), e68Var);
                    return;
                }
            case 5:
                qr8 qr8Var = ((or8) obj).b;
                if (qr8Var.r && (yjfVar = qr8Var.f) != null) {
                    yjfVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final b82 b82Var = (b82) ((tm9) obj).a.b;
                wue wueVar = b82Var.c;
                om9 om9Var = b82Var.N;
                hm0 V2 = om9Var.V2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    om9Var.y3();
                                    return;
                                }
                                return;
                            }
                            if (V2 != null) {
                                wjc wjcVar = V2.b;
                                if (wjcVar instanceof flc) {
                                    flcVar = (flc) wjcVar;
                                }
                            }
                            Context context = b82Var.getContext();
                            if (flcVar != null && !TextUtils.isEmpty(flcVar.source)) {
                                str = flcVar.source;
                            }
                            b82.o0(context, str, new mw1(b82Var, flcVar, (byte) 7), wueVar);
                            return;
                        }
                        tp9 tp9Var = om9Var.t4;
                        if (tp9Var == null && (W2 = om9Var.W2()) != null && W2.getModel() != null) {
                            View findFocus = om9Var.findFocus();
                            if ((findFocus instanceof gk9) && (q = W2.q((gk9) findFocus)) != null) {
                                kmcVar = q.b;
                            }
                            if (kmcVar != null) {
                                om9Var.k2(W2);
                                if (W2.L.add(kmcVar)) {
                                    W2.w.invalidate();
                                    W2.v();
                                }
                                tp9Var = W2;
                            }
                        }
                        if (tp9Var != null && tp9Var.getModel() != null && !tp9Var.L.isEmpty()) {
                            om9Var.Q4(tp9Var);
                            return;
                        } else {
                            om9Var.W1(cq9.t(2, 2));
                            return;
                        }
                    }
                    wx5 wx5Var = b82Var.W;
                    if (wx5Var != null) {
                        wx5Var.v();
                    }
                    final wx5 I = wx5.I(b82Var, wueVar, view);
                    I.h0 = true;
                    if (V2 != null && V2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, rf6.M0(2131753952, null), new o72(b82Var, V2, (byte) 1));
                    if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, rf6.M0(2131753959, null), new o72(b82Var, V2, (byte) 2));
                    if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, rf6.M0(2131753956, null), new o72(b82Var, V2, (byte) 3));
                    if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, rf6.M0(2131753954, null), new o72(b82Var, V2, (byte) 4));
                    if (V2 != null && (V2.b instanceof mkc)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, rf6.M0(2131753940, null), new v72(om9Var, (byte) 1));
                    boolean q2 = om9Var.q2();
                    boolean t2 = om9Var.t2();
                    if (q2 || t2) {
                        I.k();
                        if (q2) {
                            I.b(2131231575, rf6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    wx5 wx5Var2 = I;
                                    b82 b82Var2 = b82Var;
                                    switch (b3) {
                                        case 0:
                                            b82Var2.N.w3(false);
                                            wx5Var2.v();
                                            return;
                                        default:
                                            b82Var2.N.w3(true);
                                            wx5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (t2) {
                            I.b(2131231576, rf6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    wx5 wx5Var2 = I;
                                    b82 b82Var2 = b82Var;
                                    switch (b3) {
                                        case 0:
                                            b82Var2.N.w3(false);
                                            wx5Var2.v();
                                            return;
                                        default:
                                            b82Var2.N.w3(true);
                                            wx5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    b82Var.W = I;
                    return;
                }
                int i7 = b82Var.M;
                wx5 wx5Var2 = b82Var.W;
                if (wx5Var2 != null) {
                    wx5Var2.v();
                }
                wx5 J = wx5.J(b82Var, wueVar, view, true);
                J.h0 = true;
                wx5 M = J.M();
                if (!gg7.w1(i7).I4() && !zhf.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, rf6.M0(2131753710, null), new po1(J, (byte) 1), false);
                M.k();
                b82Var.d0(M, V2, new TLObject(), 2131231568, rf6.M0(2131753983, null), oia.S0 + 2, J);
                b82Var.d0(M, V2, new TLObject(), 2131231569, rf6.M0(2131753982, null), oia.S0 + 1, J);
                b82Var.d0(M, V2, new TLObject(), 2131231570, rf6.M0(2131753981, null), oia.S0, J);
                b82Var.d0(M, V2, new TLObject(), 2131231571, rf6.M0(2131753980, null), oia.S0 - 1, J);
                b82Var.d0(M, V2, new TLObject(), 2131231572, rf6.M0(2131753979, null), oia.S0 - 2, J);
                b82Var.d0(M, V2, new TLObject(), 2131231573, rf6.M0(2131753978, null), oia.S0 - 3, J);
                if (V2 != null && om9.H3(V2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                xk9 xk9Var = new xk9(b82Var.getContext(), 2131231568);
                xk9Var.a(z);
                J.i(z2, 0, xk9Var, rf6.M0(2131753984, null), new y20(J, M, (byte) 5));
                if (V2 != null && (V2.b instanceof ilc)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, rf6.M0(2131753941, null), new o72(b82Var, V2, (byte) 5));
                if (V2 != null && (V2.b instanceof dkc)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, rf6.M0(2131753949, null), new o72(b82Var, V2, (byte) 6));
                if (V2 != null && (V2.b instanceof mlc)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                xk9 xk9Var2 = new xk9(b82Var.getContext(), 2131231589);
                xk9Var2.a(z);
                J.i(z5, 0, xk9Var2, rf6.M0(2131753950, null), new o72(b82Var, V2, (byte) 7));
                if (V2 != null && (V2.b instanceof llc)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, rf6.M0(2131754008, null), new o72(b82Var, V2, (byte) 8));
                if (V2 != null && (V2.b instanceof tkc)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                xk9 xk9Var3 = new xk9(b82Var.getContext(), 2131231564);
                xk9Var3.a(z);
                J.i(z7, 0, xk9Var3, rf6.M0(2131753985, null), new o72(b82Var, V2, (byte) 9));
                J.c0();
                b82Var.W = J;
                return;
            default:
                final tla tlaVar = (tla) obj;
                rja rjaVar = tlaVar.N;
                gla glaVar = tlaVar.K;
                wue wueVar2 = tlaVar.u1;
                long j = tlaVar.c1;
                SparseArray[] sparseArrayArr = tlaVar.S0;
                e eVar = tlaVar.k1;
                if (b2 == 101) {
                    if (!tla.n0(tlaVar.getSelectedTab()) && tlaVar.getSelectedTab() != 13) {
                        if (tlaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((ox9) arrayList6.get(i8)).a;
                                if (glaVar.x.contains(Long.valueOf(j2))) {
                                    arrayList7.add(Long.valueOf(j2));
                                }
                            }
                            if (!arrayList7.isEmpty()) {
                                Long l = (Long) arrayList7.get(0);
                                long longValue = l.longValue();
                                if (longValue == eVar.getUserConfig().e()) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                int i9 = (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1));
                                z14 = z15;
                                if (i9 < 0) {
                                    iqb O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    s8d b22 = eVar.getMessagesController().b2(l);
                                    z14 = z15;
                                    if (b22 != null) {
                                        if (iif.u(b22)) {
                                            str = rf6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = iif.r(b22);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = rf6.a0(null, null, i4, str);
                            } else {
                                G = rf6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = rf6.a0(null, null, i3, str);
                            } else {
                                G2 = rf6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            bfVar.X = G2;
                            alertDialog$Builder.j(rf6.M0(2131745852, null), new te() {
                                @Override
                                public final void q(bf bfVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    tla tlaVar2 = tlaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = tlaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, tlaVar2.c1);
                                            j41.b0(eVar2).Q(2131624068, 36, rf6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            tlaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                tlaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            tlaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            eVar.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        }
                        if (nth.B(j)) {
                            encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                            s8dVar = null;
                            O0 = null;
                        } else if (nth.D(j)) {
                            s8dVar = eVar.getMessagesController().b2(Long.valueOf(j));
                            O0 = null;
                            encryptedChat = null;
                        } else {
                            O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                            s8dVar = null;
                            encryptedChat = null;
                        }
                        sk.y(eVar, s8dVar, O0, encryptedChat, null, tlaVar.V0, null, tlaVar.S0, null, 0, 0, null, new xia(tlaVar, (byte) 14), null, tlaVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (tlaVar.p0() && rjaVar != null && rjaVar.getCurrentList() != null) {
                            f8b currentList = rjaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                e0d e0dVar = ((z77) sparseArrayArr[0].valueAt(i10)).l;
                                if (e0dVar != null) {
                                    arrayList8.add(e0dVar.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = rf6.M0(i2, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M02;
                                bfVar2.X = rf6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(rf6.M0(2131751521, null), new da8(tlaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), new qba((byte) 8));
                                bfVar2.show();
                                bfVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            e0d e0dVar2 = ((z77) sparseArrayArr[0].valueAt(i11)).l;
                            if (e0dVar2 != null) {
                                arrayList9.add(e0dVar2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = rf6.M0(i, null);
                            bf bfVar3 = alertDialog$Builder3.a;
                            bfVar3.V = M03;
                            bfVar3.X = rf6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(rf6.M0(2131751521, null), new te() {
                                @Override
                                public final void q(bf bfVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    tla tlaVar2 = tlaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = tlaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList82, tlaVar2.c1);
                                            j41.b0(eVar2).Q(2131624068, 36, rf6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            tlaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                tlaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            tlaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(rf6.M0(2131752532, null), new qba((byte) 9));
                            bfVar3.show();
                            bfVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (tlaVar.X0 != null) {
                        gg7 messagesController = eVar.getMessagesController();
                        t8d t8dVar = tlaVar.X0;
                        messagesController.getClass();
                        if (gg7.S2(t8dVar)) {
                            wj5 wj5Var = tlaVar.t1;
                            if (wj5Var != null) {
                                wj5Var.v(rf6.M0(2131750452, null));
                                tlaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (tlaVar.W0 != null) {
                        iqb O03 = eVar.getMessagesController().O0(Long.valueOf(tlaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            wj5 wj5Var2 = tlaVar.t1;
                            if (wj5Var2 != null) {
                                if (gd2.T(O03) && !O03.megagroup) {
                                    M0 = rf6.M0(2131750454, null);
                                } else {
                                    M0 = rf6.M0(2131750453, null);
                                }
                                wj5Var2.v(M0);
                                tlaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (tlaVar.h0()) {
                        wj5 wj5Var3 = tlaVar.t1;
                        if (wj5Var3 != null) {
                            wj5Var3.v(rf6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            tlaVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    jl3 jl3Var = new jl3(bundle);
                    jl3Var.H2 = new yia(tlaVar);
                    eVar.presentFragment(jl3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        z77 z77Var = (z77) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = z77.E0(z77Var.k);
                        if (nth.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (nth.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            iqb O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", z77Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        wu1 wu1Var = new wu1(bundle2);
                        wu1Var.k8 = z77Var.j1();
                        long j3 = tlaVar.d;
                        if (j3 != 0) {
                            xq4.a(wu1Var, vi7.a(E0, j3));
                            bundle2.putInt("message_id", z77Var.j1());
                        }
                        eVar.presentFragment(wu1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (tlaVar.getClosestTab() == 8) {
                        lka lkaVar = tlaVar.S;
                        if (lkaVar != null && lkaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((z77) sparseArrayArr[0].valueAt(i12)).j1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            tlaVar.h1(arrayList10, z16);
                            tlaVar.E(false);
                            return;
                        }
                        return;
                    }
                    px9 J1 = eVar.getMessagesController().J1();
                    ArrayList arrayList11 = J1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((ox9) arrayList11.get(i13)).a;
                        if (glaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!J1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new z76(33, eVar.getCurrentAccount(), null, tlaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            wka[] wkaVarArr = tlaVar.b0;
                            if (i14 < wkaVarArr.length) {
                                wka wkaVar = wkaVarArr[i14];
                                if (wkaVar.y == 11) {
                                    wkaVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    tlaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
