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
public final class kb implements View.OnClickListener {
    public final byte a;
    public final byte b;
    public final Object c;

    public kb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        xkc xkcVar;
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
        kt9 U2;
        nt9 q;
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
                lb lbVar = (lb) obj;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            lbVar.W1 = !lbVar.W1;
                        }
                    } else {
                        lbVar.V1 = !lbVar.V1;
                    }
                } else {
                    lbVar.U1 = !lbVar.U1;
                }
                lbVar.O1.O(true);
                lbVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((nw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                f61 f61Var = ((c12) obj).h;
                if (f61Var != null) {
                    f61Var.c(b2);
                    return;
                }
                return;
            case 3:
                c36 c36Var = (c36) obj;
                c36Var.R.dismiss();
                int i5 = c36Var.d0;
                if (i5 >= 0) {
                    f71 f71Var = c36Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = uma.q().getInt(gp9.k(i6, "keep_media_type_"), f71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    uma.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    z26 z26Var = c36Var.f0;
                    if (z26Var != null) {
                        z26Var.a(b2);
                        return;
                    }
                    return;
                }
                z26 z26Var2 = c36Var.f0;
                if (z26Var2 != null) {
                    z26Var2.a(b2);
                    return;
                }
                return;
            case 4:
                m88 m88Var = (m88) obj;
                p78 p78Var = m88Var.E1;
                m88Var.T0 = b2;
                if (b2 == 1) {
                    m88Var.j0 = m88Var.h0;
                } else if (b2 == 4) {
                    m88Var.j0 = m88Var.i0;
                } else if (b2 == 2) {
                    m88Var.j0 = m88Var.f0;
                } else if (b2 == 3) {
                    m88Var.j0 = m88Var.g0;
                } else {
                    m88Var.j0 = m88Var.e0;
                }
                d6a d6aVar = (d6a) view.getTag();
                PhotoViewer.r0().T1(null, m88Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(m88Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, p78Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(m88Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, p78Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(m88Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, p78Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = m88Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(d6aVar), p78Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = m88Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(d6aVar), p78Var);
                    return;
                }
            case 5:
                bu8 bu8Var = ((zt8) obj).b;
                if (bu8Var.r && (xkcVar = bu8Var.f) != null) {
                    xkcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final q92 q92Var = ((hq9) obj).a.a;
                ewb ewbVar = q92Var.c;
                cq9 cq9Var = q92Var.K;
                wl0 T2 = cq9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    cq9Var.w3();
                                    return;
                                }
                                return;
                            }
                            if (T2 != null) {
                                TL_iv.PageBlock pageBlock = T2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = q92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            q92.o0(context, str, new tx1(q92Var, pageblockmath, (byte) 7), ewbVar);
                            return;
                        }
                        kt9 kt9Var = cq9Var.r4;
                        if (kt9Var == null && (U2 = cq9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = cq9Var.findFocus();
                            if ((findFocus instanceof pn9) && (q = U2.q((pn9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                cq9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                kt9Var = U2;
                            }
                        }
                        if (kt9Var != null && kt9Var.getModel() != null && !kt9Var.I.isEmpty()) {
                            cq9Var.O4(kt9Var);
                            return;
                        } else {
                            cq9Var.U1(xt9.t(2, 2));
                            return;
                        }
                    }
                    uz5 uz5Var = q92Var.T;
                    if (uz5Var != null) {
                        uz5Var.v();
                    }
                    final uz5 I = uz5.I(q92Var, ewbVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, jh6.M0(2131753984, null), new b92(q92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, jh6.M0(2131753991, null), new b92(q92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, jh6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, jh6.M0(2131753986, null), new b92(q92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, jh6.M0(2131753972, null), new i92(cq9Var, (byte) 1));
                    boolean o2 = cq9Var.o2();
                    boolean r2 = cq9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, jh6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    uz5 uz5Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            uz5Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            uz5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, jh6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    uz5 uz5Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            uz5Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            uz5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    q92Var.T = I;
                    return;
                }
                int i7 = q92Var.J;
                uz5 uz5Var2 = q92Var.T;
                if (uz5Var2 != null) {
                    uz5Var2.v();
                }
                uz5 J = uz5.J(q92Var, ewbVar, view, true);
                J.h0 = true;
                uz5 M = J.M();
                if (!li7.s1(i7).E4() && !djc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, jh6.M0(2131753742, null), new vo1(J, (byte) 1), false);
                M.k();
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, jh6.M0(2131754015, null), uma.R0 + 2, J);
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, jh6.M0(2131754014, null), uma.R0 + 1, J);
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, jh6.M0(2131754013, null), uma.R0, J);
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, jh6.M0(2131754012, null), uma.R0 - 1, J);
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, jh6.M0(2131754011, null), uma.R0 - 2, J);
                q92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, jh6.M0(2131754010, null), uma.R0 - 3, J);
                if (T2 != null && cq9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                io9 io9Var = new io9(q92Var.getContext(), 2131231565);
                io9Var.a(z);
                J.i(z2, 0, io9Var, jh6.M0(2131754016, null), new j20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, jh6.M0(2131753973, null), new b92(q92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, jh6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                io9 io9Var2 = new io9(q92Var.getContext(), 2131231586);
                io9Var2.a(z);
                J.i(z5, 0, io9Var2, jh6.M0(2131753982, null), new b92(q92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, jh6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                io9 io9Var3 = new io9(q92Var.getContext(), 2131231561);
                io9Var3.a(z);
                J.i(z7, 0, io9Var3, jh6.M0(2131754017, null), new b92(q92Var, T2, (byte) 9));
                J.c0();
                q92Var.T = J;
                return;
            default:
                final era eraVar = (era) obj;
                zna znaVar = eraVar.a0;
                pqa pqaVar = eraVar.U;
                ewb ewbVar2 = eraVar.I1;
                long j = eraVar.m1;
                SparseArray[] sparseArrayArr = eraVar.c1;
                e eVar = eraVar.y1;
                if (b2 == 101) {
                    if (!era.m0(eraVar.getSelectedTab()) && eraVar.getSelectedTab() != 13) {
                        if (eraVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((a1a) arrayList6.get(i8)).a;
                                if (pqaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (rjc.u(X1)) {
                                            str = jh6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = rjc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752040;
                                } else {
                                    i4 = 2131752036;
                                }
                                G = jh6.a0(null, null, i4, str);
                            } else {
                                G = jh6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ce ceVar = alertDialog$Builder.a;
                            ceVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752041;
                                } else {
                                    i3 = 2131752042;
                                }
                                G2 = jh6.a0(null, null, i3, str);
                            } else {
                                G2 = jh6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            ceVar.U = G2;
                            alertDialog$Builder.j(jh6.M0(2131745979, null), new ud() {
                                @Override
                                public final void p(ce ceVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    era eraVar2 = eraVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = eraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, eraVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, jh6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            eraVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                eraVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            eraVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                            eVar.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (fi3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (fi3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        ck.y(eVar, user, M02, encryptedChat, null, eraVar.f1, null, eraVar.c1, null, 0, 0, null, new cna(eraVar, (byte) 15), null, eraVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (eraVar.o0() && znaVar != null && znaVar.getCurrentList() != null) {
                            zdb currentList = znaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((ca7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751519;
                                } else {
                                    i2 = 2131751523;
                                }
                                String M04 = jh6.M0(i2, null);
                                ce ceVar2 = alertDialog$Builder2.a;
                                ceVar2.S = M04;
                                ceVar2.U = jh6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(jh6.M0(2131751557, null), new zb8(eraVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), new sma((byte) 2));
                                ceVar2.show();
                                ceVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((ca7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ewbVar2, eraVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751448;
                            } else {
                                i = 2131751446;
                            }
                            String M05 = jh6.M0(i, null);
                            ce ceVar3 = alertDialog$Builder3.a;
                            ceVar3.S = M05;
                            ceVar3.U = jh6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(jh6.M0(2131751557, null), new ud() {
                                @Override
                                public final void p(ce ceVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    era eraVar2 = eraVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = eraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, eraVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, jh6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            eraVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                eraVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            eraVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(jh6.M0(2131752564, null), new sma((byte) 3));
                            ceVar3.show();
                            ceVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (eraVar.h1 != null) {
                        li7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = eraVar.h1;
                        messagesController.getClass();
                        if (li7.Q2(userFull)) {
                            xl5 xl5Var = eraVar.H1;
                            if (xl5Var != null) {
                                xl5Var.u(jh6.M0(2131750488, null));
                                eraVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (eraVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(eraVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            xl5 xl5Var2 = eraVar.H1;
                            if (xl5Var2 != null) {
                                if (ve2.T(M06) && !M06.megagroup) {
                                    M0 = jh6.M0(2131750490, null);
                                } else {
                                    M0 = jh6.M0(2131750489, null);
                                }
                                xl5Var2.u(M0);
                                eraVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (eraVar.g0()) {
                        xl5 xl5Var3 = eraVar.H1;
                        if (xl5Var3 != null) {
                            xl5Var3.u(jh6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            eraVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    am3 am3Var = new am3(bundle);
                    am3Var.E2 = new ena(eraVar);
                    eVar.presentFragment(am3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        ca7 ca7Var = (ca7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = ca7.B0(ca7Var.k);
                        if (fi3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fi3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", ca7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        hw1 hw1Var = new hw1(bundle2);
                        hw1Var.e8 = ca7Var.f1();
                        long j3 = eraVar.G;
                        if (j3 != 0) {
                            zr4.a(hw1Var, yk7.a(B0, j3));
                            bundle2.putInt("message_id", ca7Var.f1());
                        }
                        eVar.presentFragment(hw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (eraVar.getClosestTab() == 8) {
                        mpa mpaVar = eraVar.f0;
                        if (mpaVar != null && mpaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((ca7) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            eraVar.e1(arrayList10, z16);
                            eraVar.F(false);
                            return;
                        }
                        return;
                    }
                    b1a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((a1a) arrayList11.get(i13)).a;
                        if (pqaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new da6(33, eVar.getCurrentAccount(), null, eraVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            ypa[] ypaVarArr = eraVar.n0;
                            if (i14 < ypaVarArr.length) {
                                ypa ypaVar = ypaVarArr[i14];
                                if (ypaVar.F == 11) {
                                    ypaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    eraVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
