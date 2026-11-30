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
public final class hb implements View.OnClickListener {
    public final byte a;
    public final byte b;
    public final Object c;

    public hb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        gfc gfcVar;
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
        fo9 Q2;
        io9 q;
        boolean z13;
        String M0;
        int i;
        int i2;
        TLRPC.Chat M02;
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
        r5 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        byte b2 = this.b;
        Object obj = this.c;
        boolean z16 = true;
        char c = 1;
        switch (b) {
            case 0:
                ib ibVar = (ib) obj;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            ibVar.a2 = !ibVar.a2;
                        }
                    } else {
                        ibVar.Z1 = !ibVar.Z1;
                    }
                } else {
                    ibVar.Y1 = !ibVar.Y1;
                }
                ibVar.S1.O(true);
                ibVar.E0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((iv1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                x41 x41Var = ((yz1) obj).h;
                if (x41Var != null) {
                    x41Var.h(b2);
                    return;
                }
                return;
            case 3:
                py5 py5Var = (py5) obj;
                py5Var.R.dismiss();
                int i5 = py5Var.d0;
                if (i5 >= 0) {
                    x51 x51Var = py5Var.e0;
                    int[] iArr = x51Var.c;
                    if (!x51Var.b) {
                        x51Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = kha.q().getInt(ck9.k(i6, "keep_media_type_"), x51.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    kha.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    my5 my5Var = py5Var.f0;
                    if (my5Var != null) {
                        my5Var.a(b2);
                        return;
                    }
                    return;
                }
                my5 my5Var2 = py5Var.f0;
                if (my5Var2 != null) {
                    my5Var2.a(b2);
                    return;
                }
                return;
            case 4:
                z28 z28Var = (z28) obj;
                d28 d28Var = z28Var.E1;
                z28Var.T0 = b2;
                if (b2 == 1) {
                    z28Var.j0 = z28Var.h0;
                } else if (b2 == 4) {
                    z28Var.j0 = z28Var.i0;
                } else if (b2 == 2) {
                    z28Var.j0 = z28Var.f0;
                } else if (b2 == 3) {
                    z28Var.j0 = z28Var.g0;
                } else {
                    z28Var.j0 = z28Var.e0;
                }
                z0a z0aVar = (z0a) view.getTag();
                PhotoViewer.q0().T1(null, z28Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(z28Var.k1);
                    PhotoViewer.q0().j1(arrayList, 0, d28Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(z28Var.m1);
                    PhotoViewer.q0().j1(arrayList2, 0, d28Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(z28Var.n1);
                    PhotoViewer.q0().j1(arrayList3, 0, d28Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = z28Var.j1;
                    q0.j1(arrayList4, arrayList4.indexOf(z0aVar), d28Var);
                    return;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = z28Var.l1;
                    q02.j1(arrayList5, arrayList5.indexOf(z0aVar), d28Var);
                    return;
                }
            case 5:
                no8 no8Var = ((lo8) obj).b;
                if (no8Var.r && (gfcVar = no8Var.f) != null) {
                    gfcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final b82 b82Var = ((cl9) obj).a.a;
                kqb kqbVar = b82Var.a;
                xk9 xk9Var = b82Var.r;
                mk0 P2 = xk9Var.P2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    xk9Var.s3();
                                    return;
                                }
                                return;
                            }
                            if (P2 != null) {
                                TL_iv.PageBlock pageBlock = P2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = b82Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            b82.W(context, str, new ux1(b82Var, pageblockmath, (byte) 6), kqbVar);
                            return;
                        }
                        fo9 fo9Var = xk9Var.q4;
                        if (fo9Var == null && (Q2 = xk9Var.Q2()) != null && Q2.getModel() != null) {
                            View findFocus = xk9Var.findFocus();
                            if ((findFocus instanceof mi9) && (q = Q2.q((mi9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                xk9Var.e2(Q2);
                                if (Q2.I.add(pagetablecell)) {
                                    Q2.w.invalidate();
                                    Q2.v();
                                }
                                fo9Var = Q2;
                            }
                        }
                        if (fo9Var != null && fo9Var.getModel() != null && !fo9Var.I.isEmpty()) {
                            xk9Var.K4(fo9Var);
                            return;
                        } else {
                            xk9Var.Q1(so9.t(2, 2));
                            return;
                        }
                    }
                    gv5 gv5Var = b82Var.I;
                    if (gv5Var != null) {
                        gv5Var.v();
                    }
                    final gv5 I = gv5.I(b82Var, kqbVar, view);
                    I.b0 = true;
                    if (P2 != null && P2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, sc6.M0(2131753984, null), new m72(b82Var, P2, (byte) 1));
                    if (P2 != null && P2.b() && !P2.a() && !P2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, sc6.M0(2131753991, null), new m72(b82Var, P2, (byte) 2));
                    if (P2 != null && P2.b() && !P2.a() && P2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, sc6.M0(2131753988, null), new m72(b82Var, P2, (byte) 3));
                    if (P2 != null && P2.b() && P2.a() && !P2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, sc6.M0(2131753986, null), new m72(b82Var, P2, (byte) 4));
                    if (P2 != null && (P2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, sc6.M0(2131753972, null), new s72(xk9Var, (byte) 1));
                    boolean k2 = xk9Var.k2();
                    boolean n2 = xk9Var.n2();
                    if (k2 || n2) {
                        I.k();
                        if (k2) {
                            I.b(2131231572, sc6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    gv5 gv5Var2 = I;
                                    b82 b82Var2 = b82Var;
                                    switch (b3) {
                                        case 0:
                                            b82Var2.r.q3(false);
                                            gv5Var2.v();
                                            return;
                                        default:
                                            b82Var2.r.q3(true);
                                            gv5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (n2) {
                            I.b(2131231573, sc6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    gv5 gv5Var2 = I;
                                    b82 b82Var2 = b82Var;
                                    switch (b3) {
                                        case 0:
                                            b82Var2.r.q3(false);
                                            gv5Var2.v();
                                            return;
                                        default:
                                            b82Var2.r.q3(true);
                                            gv5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.f0 = true;
                    I.c0();
                    b82Var.I = I;
                    return;
                }
                int i7 = b82Var.n;
                gv5 gv5Var2 = b82Var.I;
                if (gv5Var2 != null) {
                    gv5Var2.v();
                }
                gv5 J = gv5.J(b82Var, kqbVar, view, true);
                J.b0 = true;
                gv5 M = J.M();
                if (!ce7.s1(i7).D4() && !pdc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, sc6.M0(2131753741, null), new xn1(J, (byte) 1), false);
                M.k();
                b82Var.O(M, P2, new TL_iv.pageBlockHeading1(), 2131231565, sc6.M0(2131754015, null), kha.S0 + 2, J);
                b82Var.O(M, P2, new TL_iv.pageBlockHeading2(), 2131231566, sc6.M0(2131754014, null), kha.S0 + 1, J);
                b82Var.O(M, P2, new TL_iv.pageBlockHeading3(), 2131231567, sc6.M0(2131754013, null), kha.S0, J);
                b82Var.O(M, P2, new TL_iv.pageBlockHeading4(), 2131231568, sc6.M0(2131754012, null), kha.S0 - 1, J);
                b82Var.O(M, P2, new TL_iv.pageBlockHeading5(), 2131231569, sc6.M0(2131754011, null), kha.S0 - 2, J);
                b82Var.O(M, P2, new TL_iv.pageBlockHeading6(), 2131231570, sc6.M0(2131754010, null), kha.S0 - 3, J);
                if (P2 != null && xk9.B3(P2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ej9 ej9Var = new ej9(b82Var.getContext(), 2131231565);
                ej9Var.a(z);
                J.i(z2, 0, ej9Var, sc6.M0(2131754016, null), new b10(J, M, (byte) 5));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, sc6.M0(2131753973, null), new m72(b82Var, P2, (byte) 5));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, sc6.M0(2131753981, null), new m72(b82Var, P2, (byte) 6));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ej9 ej9Var2 = new ej9(b82Var.getContext(), 2131231586);
                ej9Var2.a(z);
                J.i(z5, 0, ej9Var2, sc6.M0(2131753982, null), new m72(b82Var, P2, (byte) 7));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, sc6.M0(2131754040, null), new m72(b82Var, P2, (byte) 8));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ej9 ej9Var3 = new ej9(b82Var.getContext(), 2131231561);
                ej9Var3.a(z);
                J.i(z7, 0, ej9Var3, sc6.M0(2131754017, null), new m72(b82Var, P2, (byte) 9));
                J.c0();
                b82Var.I = J;
                return;
            default:
                final sla slaVar = (sla) obj;
                oia oiaVar = slaVar.a0;
                dla dlaVar = slaVar.U;
                kqb kqbVar2 = slaVar.I1;
                long j = slaVar.m1;
                SparseArray[] sparseArrayArr = slaVar.c1;
                e eVar = slaVar.y1;
                if (b2 == 101) {
                    if (!sla.j0(slaVar.getSelectedTab()) && slaVar.getSelectedTab() != 13) {
                        if (slaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((vv9) arrayList6.get(i8)).a;
                                if (dlaVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat M03 = eVar.getMessagesController().M0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (M03 != null) {
                                        str = M03.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    TLRPC.User X1 = eVar.getMessagesController().X1(l);
                                    z14 = z15;
                                    if (X1 != null) {
                                        if (cec.u(X1)) {
                                            str = sc6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = cec.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752038;
                                } else {
                                    i4 = 2131752034;
                                }
                                G = sc6.a0(null, null, i4, str);
                            } else {
                                G = sc6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752039;
                                } else {
                                    i3 = 2131752040;
                                }
                                G2 = sc6.a0(null, null, i3, str);
                            } else {
                                G2 = sc6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            hdVar.U = G2;
                            alertDialog$Builder.j(sc6.M0(2131746040, null), new ed() {
                                @Override
                                public final void w(hd hdVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    sla slaVar2 = slaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = slaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, slaVar2.m1);
                                            e31.b0(eVar2).Q(2131624052, 36, sc6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            slaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                slaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            slaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            eVar.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (fg3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (fg3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        ij.y(eVar, user, M02, encryptedChat, null, slaVar.f1, null, slaVar.c1, null, 0, 0, null, new sha(slaVar, (byte) 13), null, slaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (slaVar.l0() && oiaVar != null && oiaVar.getCurrentList() != null) {
                            f8b currentList = oiaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((y57) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751517;
                                } else {
                                    i2 = 2131751521;
                                }
                                String M04 = sc6.M0(i2, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M04;
                                hdVar2.U = sc6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(sc6.M0(2131751555, null), new n68(slaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(sc6.M0(2131752562, null), new eu9((byte) 17));
                                hdVar2.show();
                                hdVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((y57) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, kqbVar2, slaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751446;
                            } else {
                                i = 2131751444;
                            }
                            String M05 = sc6.M0(i, null);
                            hd hdVar3 = alertDialog$Builder3.a;
                            hdVar3.S = M05;
                            hdVar3.U = sc6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(sc6.M0(2131751555, null), new ed() {
                                @Override
                                public final void w(hd hdVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    sla slaVar2 = slaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = slaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, slaVar2.m1);
                                            e31.b0(eVar2).Q(2131624052, 36, sc6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            slaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                slaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            slaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(sc6.M0(2131752562, null), new eu9((byte) 18));
                            hdVar3.show();
                            hdVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (slaVar.h1 != null) {
                        ce7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = slaVar.h1;
                        messagesController.getClass();
                        if (ce7.Q2(userFull)) {
                            jh5 jh5Var = slaVar.H1;
                            if (jh5Var != null) {
                                jh5Var.u(sc6.M0(2131750486, null));
                                slaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (slaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(slaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            jh5 jh5Var2 = slaVar.H1;
                            if (jh5Var2 != null) {
                                if (fd2.T(M06) && !M06.megagroup) {
                                    M0 = sc6.M0(2131750488, null);
                                } else {
                                    M0 = sc6.M0(2131750487, null);
                                }
                                jh5Var2.u(M0);
                                slaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (slaVar.e0()) {
                        jh5 jh5Var3 = slaVar.H1;
                        if (jh5Var3 != null) {
                            jh5Var3.u(sc6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            slaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    dk3 dk3Var = new dk3(bundle);
                    dk3Var.E2 = new tha(slaVar);
                    eVar.presentFragment(dk3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        y57 y57Var = (y57) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = y57.B0(y57Var.k);
                        if (fg3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fg3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", y57Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cv1 cv1Var = new cv1(bundle2);
                        cv1Var.d8 = y57Var.e1();
                        long j3 = slaVar.G;
                        if (j3 != 0) {
                            pp4.a(cv1Var, qg7.a(B0, j3));
                            bundle2.putInt("message_id", y57Var.e1());
                        }
                        eVar.presentFragment(cv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (slaVar.getClosestTab() == 8) {
                        cka ckaVar = slaVar.f0;
                        if (ckaVar != null && ckaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((y57) sparseArrayArr[0].valueAt(i12)).e1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            slaVar.a1(arrayList10, z16);
                            slaVar.E(false);
                            return;
                        }
                        return;
                    }
                    wv9 F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((vv9) arrayList11.get(i13)).a;
                        if (dlaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new o56(33, eVar.getCurrentAccount(), null, slaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            nka[] nkaVarArr = slaVar.n0;
                            if (i14 < nkaVarArr.length) {
                                nka nkaVar = nkaVarArr[i14];
                                if (nkaVar.F == 11) {
                                    nkaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    slaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
