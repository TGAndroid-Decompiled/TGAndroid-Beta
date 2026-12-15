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
        cnc cncVar;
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
        wu9 U2;
        zu9 q;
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
                            mbVar.W1 = !mbVar.W1;
                        }
                    } else {
                        mbVar.V1 = !mbVar.V1;
                    }
                } else {
                    mbVar.U1 = !mbVar.U1;
                }
                mbVar.O1.O(true);
                mbVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((nw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                i61 i61Var = ((c12) obj).h;
                if (i61Var != null) {
                    i61Var.g(b2);
                    return;
                }
                return;
            case 3:
                d46 d46Var = (d46) obj;
                d46Var.R.dismiss();
                int i5 = d46Var.d0;
                if (i5 >= 0) {
                    i71 i71Var = d46Var.e0;
                    int[] iArr = i71Var.c;
                    if (!i71Var.b) {
                        i71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = joa.q().getInt(ss9.j(i6, "keep_media_type_"), i71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    joa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    a46 a46Var = d46Var.f0;
                    if (a46Var != null) {
                        a46Var.a(b2);
                        return;
                    }
                    return;
                }
                a46 a46Var2 = d46Var.f0;
                if (a46Var2 != null) {
                    a46Var2.a(b2);
                    return;
                }
                return;
            case 4:
                u98 u98Var = (u98) obj;
                w88 w88Var = u98Var.E1;
                u98Var.T0 = b2;
                if (b2 == 1) {
                    u98Var.j0 = u98Var.h0;
                } else if (b2 == 4) {
                    u98Var.j0 = u98Var.i0;
                } else if (b2 == 2) {
                    u98Var.j0 = u98Var.f0;
                } else if (b2 == 3) {
                    u98Var.j0 = u98Var.g0;
                } else {
                    u98Var.j0 = u98Var.e0;
                }
                n7a n7aVar = (n7a) view.getTag();
                PhotoViewer.r0().T1(null, u98Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(u98Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, w88Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(u98Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, w88Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(u98Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, w88Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = u98Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(n7aVar), w88Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = u98Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(n7aVar), w88Var);
                    return;
                }
            case 5:
                hv8 hv8Var = ((fv8) obj).b;
                if (hv8Var.r && (cncVar = hv8Var.f) != null) {
                    cncVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final q92 q92Var = ((rr9) obj).a.a;
                cyb cybVar = q92Var.c;
                mr9 mr9Var = q92Var.K;
                wl0 T2 = mr9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    mr9Var.w3();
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
                            q92.p0(context, str, new ux1(q92Var, pageblockmath, (byte) 7), cybVar);
                            return;
                        }
                        wu9 wu9Var = mr9Var.r4;
                        if (wu9Var == null && (U2 = mr9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = mr9Var.findFocus();
                            if ((findFocus instanceof bp9) && (q = U2.q((bp9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                mr9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                wu9Var = U2;
                            }
                        }
                        if (wu9Var != null && wu9Var.getModel() != null && !wu9Var.I.isEmpty()) {
                            mr9Var.O4(wu9Var);
                            return;
                        } else {
                            mr9Var.U1(jv9.t(2, 2));
                            return;
                        }
                    }
                    v06 v06Var = q92Var.T;
                    if (v06Var != null) {
                        v06Var.v();
                    }
                    final v06 I = v06.I(q92Var, cybVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, ki6.M0(2131753984, null), new b92(q92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, ki6.M0(2131753991, null), new b92(q92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, ki6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, ki6.M0(2131753986, null), new b92(q92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, ki6.M0(2131753972, null), new i92(mr9Var, (byte) 1));
                    boolean o2 = mr9Var.o2();
                    boolean r2 = mr9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, ki6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    v06 v06Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            v06Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            v06Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, ki6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    v06 v06Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            v06Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            v06Var2.v();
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
                v06 v06Var2 = q92Var.T;
                if (v06Var2 != null) {
                    v06Var2.v();
                }
                v06 J = v06.J(q92Var, cybVar, view, true);
                J.h0 = true;
                v06 M = J.M();
                if (!oj7.s1(i7).E4() && !ilc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, ki6.M0(2131753742, null), new uo1(J, (byte) 1), false);
                M.k();
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, ki6.M0(2131754015, null), joa.S0 + 2, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, ki6.M0(2131754014, null), joa.S0 + 1, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, ki6.M0(2131754013, null), joa.S0, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, ki6.M0(2131754012, null), joa.S0 - 1, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, ki6.M0(2131754011, null), joa.S0 - 2, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, ki6.M0(2131754010, null), joa.S0 - 3, J);
                if (T2 != null && mr9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                up9 up9Var = new up9(q92Var.getContext(), 2131231565);
                up9Var.a(z);
                J.i(z2, 0, up9Var, ki6.M0(2131754016, null), new j20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, ki6.M0(2131753973, null), new b92(q92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, ki6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                up9 up9Var2 = new up9(q92Var.getContext(), 2131231586);
                up9Var2.a(z);
                J.i(z5, 0, up9Var2, ki6.M0(2131753982, null), new b92(q92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, ki6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                up9 up9Var3 = new up9(q92Var.getContext(), 2131231561);
                up9Var3.a(z);
                J.i(z7, 0, up9Var3, ki6.M0(2131754017, null), new b92(q92Var, T2, (byte) 9));
                J.c0();
                q92Var.T = J;
                return;
            default:
                final tsa tsaVar = (tsa) obj;
                npa npaVar = tsaVar.a0;
                esa esaVar = tsaVar.U;
                cyb cybVar2 = tsaVar.I1;
                long j = tsaVar.m1;
                SparseArray[] sparseArrayArr = tsaVar.c1;
                e eVar = tsaVar.y1;
                if (b2 == 101) {
                    if (!tsa.m0(tsaVar.getSelectedTab()) && tsaVar.getSelectedTab() != 13) {
                        if (tsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((m2a) arrayList6.get(i8)).a;
                                if (esaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (wlc.u(X1)) {
                                            str = ki6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = wlc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar2, tsaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752040;
                                } else {
                                    i4 = 2131752036;
                                }
                                G = ki6.a0(null, null, i4, str);
                            } else {
                                G = ki6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752041;
                                } else {
                                    i3 = 2131752042;
                                }
                                G2 = ki6.a0(null, null, i3, str);
                            } else {
                                G2 = ki6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            deVar.U = G2;
                            alertDialog$Builder.j(ki6.M0(2131745963, null), new vd() {
                                @Override
                                public final void o(de deVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    tsa tsaVar2 = tsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = tsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, tsaVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, ki6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            tsaVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                tsaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            tsaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                izb.X(textView, gyb.k7, null);
                                return;
                            }
                            return;
                        }
                        if (si3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (si3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        dk.y(eVar, user, M02, encryptedChat, null, tsaVar.f1, null, tsaVar.c1, null, 0, 0, null, new roa(tsaVar, (byte) 15), null, tsaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (tsaVar.o0() && npaVar != null && npaVar.getCurrentList() != null) {
                            rfb currentList = npaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((db7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, cybVar2, tsaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751519;
                                } else {
                                    i2 = 2131751523;
                                }
                                String M04 = ki6.M0(i2, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M04;
                                deVar2.U = ki6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ki6.M0(2131751557, null), new hd8(tsaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(ki6.M0(2131752564, null), new mja((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((db7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, cybVar2, tsaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751448;
                            } else {
                                i = 2131751446;
                            }
                            String M05 = ki6.M0(i, null);
                            de deVar3 = alertDialog$Builder3.a;
                            deVar3.S = M05;
                            deVar3.U = ki6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(ki6.M0(2131751557, null), new vd() {
                                @Override
                                public final void o(de deVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    tsa tsaVar2 = tsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = tsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, tsaVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, ki6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            tsaVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                tsaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            tsaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(ki6.M0(2131752564, null), new mja((byte) 5));
                            deVar3.show();
                            deVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (tsaVar.h1 != null) {
                        oj7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = tsaVar.h1;
                        messagesController.getClass();
                        if (oj7.Q2(userFull)) {
                            xm5 xm5Var = tsaVar.H1;
                            if (xm5Var != null) {
                                xm5Var.u(ki6.M0(2131750488, null));
                                tsaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (tsaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(tsaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            xm5 xm5Var2 = tsaVar.H1;
                            if (xm5Var2 != null) {
                                if (bf2.T(M06) && !M06.megagroup) {
                                    M0 = ki6.M0(2131750490, null);
                                } else {
                                    M0 = ki6.M0(2131750489, null);
                                }
                                xm5Var2.u(M0);
                                tsaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (tsaVar.g0()) {
                        xm5 xm5Var3 = tsaVar.H1;
                        if (xm5Var3 != null) {
                            xm5Var3.u(ki6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            tsaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new toa(tsaVar);
                    eVar.presentFragment(om3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        db7 db7Var = (db7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = db7.B0(db7Var.k);
                        if (si3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (si3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", db7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = db7Var.f1();
                        long j3 = tsaVar.G;
                        if (j3 != 0) {
                            ps4.a(gw1Var, bm7.a(B0, j3));
                            bundle2.putInt("message_id", db7Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (tsaVar.getClosestTab() == 8) {
                        bra braVar = tsaVar.f0;
                        if (braVar != null && braVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((db7) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            tsaVar.e1(arrayList10, z16);
                            tsaVar.F(false);
                            return;
                        }
                        return;
                    }
                    n2a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((m2a) arrayList11.get(i13)).a;
                        if (esaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new eb6(33, eVar.getCurrentAccount(), null, tsaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            nra[] nraVarArr = tsaVar.n0;
                            if (i14 < nraVarArr.length) {
                                nra nraVar = nraVarArr[i14];
                                if (nraVar.F == 11) {
                                    nraVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    tsaVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
