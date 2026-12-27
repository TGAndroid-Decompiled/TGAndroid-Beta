package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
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
        qhe qheVar;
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
        c3a W2;
        f3a q;
        boolean z13;
        String M0;
        int i;
        int i2;
        TLRPC.Chat O0;
        TLRPC.User user;
        TLRPC.EncryptedChat encryptedChat;
        boolean z14;
        String G;
        String G2;
        int i3;
        int i4;
        boolean z15;
        byte b = this.a;
        String str = "";
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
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
                mbVar.z0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((yx1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                t71 t71Var = ((u22) obj).h;
                if (t71Var != null) {
                    t71Var.d(b2);
                    return;
                }
                return;
            case 3:
                ha6 ha6Var = (ha6) obj;
                ha6Var.U.dismiss();
                int i5 = ha6Var.g0;
                if (i5 >= 0) {
                    t81 t81Var = ha6Var.h0;
                    int[] iArr = t81Var.c;
                    if (!t81Var.b) {
                        t81Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = pxa.q().getInt(ayb.i(i6, "keep_media_type_"), t81.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    pxa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    ea6 ea6Var = ha6Var.i0;
                    if (ea6Var != null) {
                        ea6Var.a(b2);
                        return;
                    }
                    return;
                }
                ea6 ea6Var2 = ha6Var.i0;
                if (ea6Var2 != null) {
                    ea6Var2.a(b2);
                    return;
                }
                return;
            case 4:
                rh8 rh8Var = (rh8) obj;
                ug8 ug8Var = rh8Var.H1;
                rh8Var.W0 = b2;
                if (b2 == 1) {
                    rh8Var.m0 = rh8Var.k0;
                } else if (b2 == 4) {
                    rh8Var.m0 = rh8Var.l0;
                } else if (b2 == 2) {
                    rh8Var.m0 = rh8Var.i0;
                } else if (b2 == 3) {
                    rh8Var.m0 = rh8Var.j0;
                } else {
                    rh8Var.m0 = rh8Var.h0;
                }
                mga mgaVar = (mga) view.getTag();
                PhotoViewer.s0().U1(null, rh8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rh8Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, ug8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(rh8Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, ug8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rh8Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, ug8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = rh8Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(mgaVar), ug8Var);
                    return;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = rh8Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(mgaVar), ug8Var);
                    return;
                }
            case 5:
                j39 j39Var = ((h39) obj).b;
                if (j39Var.r && (qheVar = j39Var.f) != null) {
                    qheVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final ib2 ib2Var = (ib2) ((zz9) obj).a.a;
                krd krdVar = ib2Var.c;
                uz9 uz9Var = ib2Var.N;
                jn0 V2 = uz9Var.V2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    uz9Var.y3();
                                    return;
                                }
                                return;
                            }
                            if (V2 != null) {
                                TL_iv.PageBlock pageBlock = V2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = ib2Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            ib2.p0(context, str, new pw1(ib2Var, pageblockmath, (byte) 8), krdVar);
                            return;
                        }
                        c3a c3aVar = uz9Var.t4;
                        if (c3aVar == null && (W2 = uz9Var.W2()) != null && W2.getModel() != null) {
                            View findFocus = uz9Var.findFocus();
                            if ((findFocus instanceof ix9) && (q = W2.q((ix9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                uz9Var.k2(W2);
                                if (W2.L.add(pagetablecell)) {
                                    W2.w.invalidate();
                                    W2.v();
                                }
                                c3aVar = W2;
                            }
                        }
                        if (c3aVar != null && c3aVar.getModel() != null && !c3aVar.L.isEmpty()) {
                            uz9Var.Q4(c3aVar);
                            return;
                        } else {
                            uz9Var.W1(p3a.t(2, 2));
                            return;
                        }
                    }
                    y66 y66Var = ib2Var.W;
                    if (y66Var != null) {
                        y66Var.v();
                    }
                    final y66 I = y66.I(ib2Var, krdVar, view);
                    I.h0 = true;
                    if (V2 != null && V2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, qo6.M0(2131753952, null), new ua2(ib2Var, V2, (byte) 1));
                    if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, qo6.M0(2131753959, null), new ua2(ib2Var, V2, (byte) 2));
                    if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, qo6.M0(2131753956, null), new ua2(ib2Var, V2, (byte) 3));
                    if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, qo6.M0(2131753954, null), new ua2(ib2Var, V2, (byte) 4));
                    if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, qo6.M0(2131753940, null), new bb2(uz9Var, (byte) 1));
                    boolean q2 = uz9Var.q2();
                    boolean t2 = uz9Var.t2();
                    if (q2 || t2) {
                        I.k();
                        if (q2) {
                            I.b(2131231575, qo6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    y66 y66Var2 = I;
                                    ib2 ib2Var2 = ib2Var;
                                    switch (b3) {
                                        case 0:
                                            ib2Var2.N.w3(false);
                                            y66Var2.v();
                                            return;
                                        default:
                                            ib2Var2.N.w3(true);
                                            y66Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (t2) {
                            I.b(2131231576, qo6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    y66 y66Var2 = I;
                                    ib2 ib2Var2 = ib2Var;
                                    switch (b3) {
                                        case 0:
                                            ib2Var2.N.w3(false);
                                            y66Var2.v();
                                            return;
                                        default:
                                            ib2Var2.N.w3(true);
                                            y66Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    ib2Var.W = I;
                    return;
                }
                int i7 = ib2Var.M;
                y66 y66Var2 = ib2Var.W;
                if (y66Var2 != null) {
                    y66Var2.v();
                }
                y66 J = y66.J(ib2Var, krdVar, view, true);
                J.h0 = true;
                y66 M = J.M();
                if (!kq7.w1(i7).K4() && !mfe.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, qo6.M0(2131753710, null), new sq1(J, (byte) 1), false);
                M.k();
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading1(), 2131231568, qo6.M0(2131753983, null), pxa.S0 + 2, J);
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading2(), 2131231569, qo6.M0(2131753982, null), pxa.S0 + 1, J);
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading3(), 2131231570, qo6.M0(2131753981, null), pxa.S0, J);
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading4(), 2131231571, qo6.M0(2131753980, null), pxa.S0 - 1, J);
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading5(), 2131231572, qo6.M0(2131753979, null), pxa.S0 - 2, J);
                ib2Var.d0(M, V2, new TL_iv.pageBlockHeading6(), 2131231573, qo6.M0(2131753978, null), pxa.S0 - 3, J);
                if (V2 != null && uz9.H3(V2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                cy9 cy9Var = new cy9(ib2Var.getContext(), 2131231568);
                cy9Var.a(z);
                J.i(z2, 0, cy9Var, qo6.M0(2131753984, null), new s30(J, M, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, qo6.M0(2131753941, null), new ua2(ib2Var, V2, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, qo6.M0(2131753949, null), new ua2(ib2Var, V2, (byte) 6));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cy9 cy9Var2 = new cy9(ib2Var.getContext(), 2131231589);
                cy9Var2.a(z);
                J.i(z5, 0, cy9Var2, qo6.M0(2131753950, null), new ua2(ib2Var, V2, (byte) 7));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, qo6.M0(2131754008, null), new ua2(ib2Var, V2, (byte) 8));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                cy9 cy9Var3 = new cy9(ib2Var.getContext(), 2131231564);
                cy9Var3.a(z);
                J.i(z7, 0, cy9Var3, qo6.M0(2131753985, null), new ua2(ib2Var, V2, (byte) 9));
                J.c0();
                ib2Var.W = J;
                return;
            default:
                final s1b s1bVar = (s1b) obj;
                tya tyaVar = s1bVar.N;
                d1b d1bVar = s1bVar.K;
                krd krdVar2 = s1bVar.u1;
                long j = s1bVar.c1;
                SparseArray[] sparseArrayArr = s1bVar.S0;
                e eVar = s1bVar.k1;
                if (b2 == 101) {
                    if (!s1b.m0(s1bVar.getSelectedTab()) && s1bVar.getSelectedTab() != 13) {
                        if (s1bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((hba) arrayList6.get(i8)).a;
                                if (d1bVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    TLRPC.User b22 = eVar.getMessagesController().b2(l);
                                    z14 = z15;
                                    if (b22 != null) {
                                        if (zfe.u(b22)) {
                                            str = qo6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = zfe.r(b22);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = qo6.a0(null, null, i4, str);
                            } else {
                                G = qo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = qo6.a0(null, null, i3, str);
                            } else {
                                G2 = qo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            dfVar.X = G2;
                            alertDialog$Builder.j(qo6.M0(2131745885, null), new ve() {
                                @Override
                                public final void o(df dfVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    s1b s1bVar2 = s1bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = s1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, s1bVar2.c1);
                                            x51.b0(eVar2).Q(2131624068, 36, qo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            s1bVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                s1bVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            s1bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            eVar.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        }
                        if (dm3.B(j)) {
                            encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            O0 = null;
                        } else if (dm3.D(j)) {
                            user = eVar.getMessagesController().b2(Long.valueOf(j));
                            O0 = null;
                            encryptedChat = null;
                        } else {
                            O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        dl.y(eVar, user, O0, encryptedChat, null, s1bVar.V0, null, s1bVar.S0, null, 0, 0, null, new yxa(s1bVar, (byte) 14), null, s1bVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (s1bVar.o0() && tyaVar != null && tyaVar.getCurrentList() != null) {
                            zob currentList = tyaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((vh7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = qo6.M0(i2, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M02;
                                dfVar2.X = qo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(qo6.M0(2131751521, null), new fl8(s1bVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), new oga((byte) 9));
                                dfVar2.show();
                                dfVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((vh7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = qo6.M0(i, null);
                            df dfVar3 = alertDialog$Builder3.a;
                            dfVar3.V = M03;
                            dfVar3.X = qo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(qo6.M0(2131751521, null), new ve() {
                                @Override
                                public final void o(df dfVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    s1b s1bVar2 = s1bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = s1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList82, s1bVar2.c1);
                                            x51.b0(eVar2).Q(2131624068, 36, qo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            s1bVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                s1bVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            s1bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(qo6.M0(2131752532, null), new oga((byte) 10));
                            dfVar3.show();
                            dfVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (s1bVar.X0 != null) {
                        kq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = s1bVar.X0;
                        messagesController.getClass();
                        if (kq7.U2(userFull)) {
                            ns5 ns5Var = s1bVar.t1;
                            if (ns5Var != null) {
                                ns5Var.v(qo6.M0(2131750452, null));
                                s1bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (s1bVar.W0 != null) {
                        TLRPC.Chat O03 = eVar.getMessagesController().O0(Long.valueOf(s1bVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ns5 ns5Var2 = s1bVar.t1;
                            if (ns5Var2 != null) {
                                if (yg2.T(O03) && !O03.megagroup) {
                                    M0 = qo6.M0(2131750454, null);
                                } else {
                                    M0 = qo6.M0(2131750453, null);
                                }
                                ns5Var2.v(M0);
                                s1bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (s1bVar.g0()) {
                        ns5 ns5Var3 = s1bVar.t1;
                        if (ns5Var3 != null) {
                            ns5Var3.v(qo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            s1bVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    zp3 zp3Var = new zp3(bundle);
                    zp3Var.H2 = new zxa(s1bVar);
                    eVar.presentFragment(zp3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        vh7 vh7Var = (vh7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = vh7.E0(vh7Var.k);
                        if (dm3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (dm3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", vh7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        rx1 rx1Var = new rx1(bundle2);
                        rx1Var.k8 = vh7Var.i1();
                        long j3 = s1bVar.d;
                        if (j3 != 0) {
                            jx4.a(rx1Var, zs7.a(E0, j3));
                            bundle2.putInt("message_id", vh7Var.i1());
                        }
                        eVar.presentFragment(rx1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (s1bVar.getClosestTab() == 8) {
                        c0b c0bVar = s1bVar.S;
                        if (c0bVar != null && c0bVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((vh7) sparseArrayArr[0].valueAt(i12)).i1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            s1bVar.g1(arrayList10, z16);
                            s1bVar.E(false);
                            return;
                        }
                        return;
                    }
                    iba J1 = eVar.getMessagesController().J1();
                    ArrayList arrayList11 = J1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((hba) arrayList11.get(i13)).a;
                        if (d1bVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!J1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new kh6(33, eVar.getCurrentAccount(), null, s1bVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            o0b[] o0bVarArr = s1bVar.b0;
                            if (i14 < o0bVarArr.length) {
                                o0b o0bVar = o0bVarArr[i14];
                                if (o0bVar.y == 11) {
                                    o0bVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    s1bVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
