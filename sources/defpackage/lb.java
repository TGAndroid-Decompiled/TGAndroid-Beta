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
        kyc kycVar;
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
        j3a V2;
        m3a q;
        boolean z13;
        String M0;
        int i;
        int i2;
        TLRPC.Chat N0;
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
                View.OnClickListener onClickListener = ((fy1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                z71 z71Var = ((b32) obj).h;
                if (z71Var != null) {
                    z71Var.e(b2);
                    return;
                }
                return;
            case 3:
                pa6 pa6Var = (pa6) obj;
                pa6Var.U.dismiss();
                int i5 = pa6Var.g0;
                if (i5 >= 0) {
                    z81 z81Var = pa6Var.h0;
                    int[] iArr = z81Var.c;
                    if (!z81Var.b) {
                        z81Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = yxa.q().getInt(dg9.m(i6, "keep_media_type_"), z81.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    yxa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    ma6 ma6Var = pa6Var.i0;
                    if (ma6Var != null) {
                        ma6Var.a(b2);
                        return;
                    }
                    return;
                }
                ma6 ma6Var2 = pa6Var.i0;
                if (ma6Var2 != null) {
                    ma6Var2.a(b2);
                    return;
                }
                return;
            case 4:
                wh8 wh8Var = (wh8) obj;
                zg8 zg8Var = wh8Var.H1;
                wh8Var.W0 = b2;
                if (b2 == 1) {
                    wh8Var.m0 = wh8Var.k0;
                } else if (b2 == 4) {
                    wh8Var.m0 = wh8Var.l0;
                } else if (b2 == 2) {
                    wh8Var.m0 = wh8Var.i0;
                } else if (b2 == 3) {
                    wh8Var.m0 = wh8Var.j0;
                } else {
                    wh8Var.m0 = wh8Var.h0;
                }
                tga tgaVar = (tga) view.getTag();
                PhotoViewer.r0().U1(null, wh8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wh8Var.n1);
                    PhotoViewer.r0().k1(arrayList, 0, zg8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(wh8Var.p1);
                    PhotoViewer.r0().k1(arrayList2, 0, zg8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wh8Var.q1);
                    PhotoViewer.r0().k1(arrayList3, 0, zg8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = wh8Var.m1;
                    r0.k1(arrayList4, arrayList4.indexOf(tgaVar), zg8Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = wh8Var.o1;
                    r02.k1(arrayList5, arrayList5.indexOf(tgaVar), zg8Var);
                    return;
                }
            case 5:
                n39 n39Var = ((l39) obj).b;
                if (n39Var.r && (kycVar = n39Var.f) != null) {
                    kycVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final qb2 qb2Var = ((g0a) obj).a.a;
                h8c h8cVar = qb2Var.c;
                b0a b0aVar = qb2Var.N;
                nn0 U2 = b0aVar.U2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    b0aVar.x3();
                                    return;
                                }
                                return;
                            }
                            if (U2 != null) {
                                TL_iv.PageBlock pageBlock = U2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = qb2Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            qb2.o0(context, str, new ww1(qb2Var, pageblockmath, (byte) 8), h8cVar);
                            return;
                        }
                        j3a j3aVar = b0aVar.t4;
                        if (j3aVar == null && (V2 = b0aVar.V2()) != null && V2.getModel() != null) {
                            View findFocus = b0aVar.findFocus();
                            if ((findFocus instanceof px9) && (q = V2.q((px9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                b0aVar.j2(V2);
                                if (V2.L.add(pagetablecell)) {
                                    V2.w.invalidate();
                                    V2.v();
                                }
                                j3aVar = V2;
                            }
                        }
                        if (j3aVar != null && j3aVar.getModel() != null && !j3aVar.L.isEmpty()) {
                            b0aVar.P4(j3aVar);
                            return;
                        } else {
                            b0aVar.V1(w3a.t(2, 2));
                            return;
                        }
                    }
                    g76 g76Var = qb2Var.W;
                    if (g76Var != null) {
                        g76Var.v();
                    }
                    final g76 I = g76.I(qb2Var, h8cVar, view);
                    I.h0 = true;
                    if (U2 != null && U2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, xo6.M0(2131753952, null), new bb2(qb2Var, U2, (byte) 1));
                    if (U2 != null && U2.b() && !U2.a() && !U2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, xo6.M0(2131753959, null), new bb2(qb2Var, U2, (byte) 2));
                    if (U2 != null && U2.b() && !U2.a() && U2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, xo6.M0(2131753956, null), new bb2(qb2Var, U2, (byte) 3));
                    if (U2 != null && U2.b() && U2.a() && !U2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, xo6.M0(2131753954, null), new bb2(qb2Var, U2, (byte) 4));
                    if (U2 != null && (U2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, xo6.M0(2131753940, null), new ib2(b0aVar, (byte) 1));
                    boolean p2 = b0aVar.p2();
                    boolean s2 = b0aVar.s2();
                    if (p2 || s2) {
                        I.k();
                        if (p2) {
                            I.b(2131231575, xo6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g76 g76Var2 = I;
                                    qb2 qb2Var2 = qb2Var;
                                    switch (b3) {
                                        case 0:
                                            qb2Var2.N.v3(false);
                                            g76Var2.v();
                                            return;
                                        default:
                                            qb2Var2.N.v3(true);
                                            g76Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (s2) {
                            I.b(2131231576, xo6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g76 g76Var2 = I;
                                    qb2 qb2Var2 = qb2Var;
                                    switch (b3) {
                                        case 0:
                                            qb2Var2.N.v3(false);
                                            g76Var2.v();
                                            return;
                                        default:
                                            qb2Var2.N.v3(true);
                                            g76Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    qb2Var.W = I;
                    return;
                }
                int i7 = qb2Var.M;
                g76 g76Var2 = qb2Var.W;
                if (g76Var2 != null) {
                    g76Var2.v();
                }
                g76 J = g76.J(qb2Var, h8cVar, view, true);
                J.h0 = true;
                g76 M = J.M();
                if (!pq7.v1(i7).I4() && !hwc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, xo6.M0(2131753710, null), new yq1(J, (byte) 1), false);
                M.k();
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading1(), 2131231568, xo6.M0(2131753983, null), yxa.S0 + 2, J);
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading2(), 2131231569, xo6.M0(2131753982, null), yxa.S0 + 1, J);
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading3(), 2131231570, xo6.M0(2131753981, null), yxa.S0, J);
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading4(), 2131231571, xo6.M0(2131753980, null), yxa.S0 - 1, J);
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading5(), 2131231572, xo6.M0(2131753979, null), yxa.S0 - 2, J);
                qb2Var.d0(M, U2, new TL_iv.pageBlockHeading6(), 2131231573, xo6.M0(2131753978, null), yxa.S0 - 3, J);
                if (U2 != null && b0a.G3(U2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jy9 jy9Var = new jy9(qb2Var.getContext(), 2131231568);
                jy9Var.a(z);
                J.i(z2, 0, jy9Var, xo6.M0(2131753984, null), new u30(J, M, (byte) 5));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, xo6.M0(2131753941, null), new bb2(qb2Var, U2, (byte) 5));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, xo6.M0(2131753949, null), new bb2(qb2Var, U2, (byte) 6));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jy9 jy9Var2 = new jy9(qb2Var.getContext(), 2131231589);
                jy9Var2.a(z);
                J.i(z5, 0, jy9Var2, xo6.M0(2131753950, null), new bb2(qb2Var, U2, (byte) 7));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, xo6.M0(2131754008, null), new bb2(qb2Var, U2, (byte) 8));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                jy9 jy9Var3 = new jy9(qb2Var.getContext(), 2131231564);
                jy9Var3.a(z);
                J.i(z7, 0, jy9Var3, xo6.M0(2131753985, null), new bb2(qb2Var, U2, (byte) 9));
                J.c0();
                qb2Var.W = J;
                return;
            default:
                final a2b a2bVar = (a2b) obj;
                cza czaVar = a2bVar.N;
                l1b l1bVar = a2bVar.K;
                h8c h8cVar2 = a2bVar.u1;
                long j = a2bVar.c1;
                SparseArray[] sparseArrayArr = a2bVar.S0;
                e eVar = a2bVar.k1;
                if (b2 == 101) {
                    if (!a2b.m0(a2bVar.getSelectedTab()) && a2bVar.getSelectedTab() != 13) {
                        if (a2bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().I1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((pba) arrayList6.get(i8)).a;
                                if (l1bVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat N02 = eVar.getMessagesController().N0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (N02 != null) {
                                        str = N02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    TLRPC.User a2 = eVar.getMessagesController().a2(l);
                                    z14 = z15;
                                    if (a2 != null) {
                                        if (uwc.u(a2)) {
                                            str = xo6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = uwc.r(a2);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = xo6.a0(null, null, i4, str);
                            } else {
                                G = xo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = xo6.a0(null, null, i3, str);
                            } else {
                                G2 = xo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            efVar.X = G2;
                            alertDialog$Builder.j(xo6.M0(2131745882, null), new we() {
                                @Override
                                public final void y(ef efVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    a2b a2bVar2 = a2bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = a2bVar2.k1;
                                            eVar2.getMessagesController().R1().r(arrayList8, a2bVar2.c1);
                                            d61.b0(eVar2).Q(2131624068, 36, xo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            a2bVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                a2bVar2.k1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            a2bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            eVar.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                        }
                        if (km3.B(j)) {
                            encryptedChat = eVar.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            N0 = null;
                        } else if (km3.D(j)) {
                            user = eVar.getMessagesController().a2(Long.valueOf(j));
                            N0 = null;
                            encryptedChat = null;
                        } else {
                            N0 = eVar.getMessagesController().N0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        el.y(eVar, user, N0, encryptedChat, null, a2bVar.V0, null, a2bVar.S0, null, 0, 0, null, new hya(a2bVar, (byte) 14), null, a2bVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (a2bVar.o0() && czaVar != null && czaVar.getCurrentList() != null) {
                            gpb currentList = czaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((fi7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = xo6.M0(i2, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = xo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(xo6.M0(2131751521, null), new kl8(a2bVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), new vga((byte) 9));
                                efVar2.show();
                                efVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((fi7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = xo6.M0(i, null);
                            ef efVar3 = alertDialog$Builder3.a;
                            efVar3.V = M03;
                            efVar3.X = xo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(xo6.M0(2131751521, null), new we() {
                                @Override
                                public final void y(ef efVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    a2b a2bVar2 = a2bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = a2bVar2.k1;
                                            eVar2.getMessagesController().R1().r(arrayList82, a2bVar2.c1);
                                            d61.b0(eVar2).Q(2131624068, 36, xo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            a2bVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                a2bVar2.k1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            a2bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(xo6.M0(2131752532, null), new vga((byte) 10));
                            efVar3.show();
                            efVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (a2bVar.X0 != null) {
                        pq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = a2bVar.X0;
                        messagesController.getClass();
                        if (pq7.T2(userFull)) {
                            ws5 ws5Var = a2bVar.t1;
                            if (ws5Var != null) {
                                ws5Var.v(xo6.M0(2131750452, null));
                                a2bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (a2bVar.W0 != null) {
                        TLRPC.Chat N03 = eVar.getMessagesController().N0(Long.valueOf(a2bVar.W0.id));
                        if (eVar.getMessagesController().p2(N03)) {
                            ws5 ws5Var2 = a2bVar.t1;
                            if (ws5Var2 != null) {
                                if (hh2.T(N03) && !N03.megagroup) {
                                    M0 = xo6.M0(2131750454, null);
                                } else {
                                    M0 = xo6.M0(2131750453, null);
                                }
                                ws5Var2.v(M0);
                                a2bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (a2bVar.g0()) {
                        ws5 ws5Var3 = a2bVar.t1;
                        if (ws5Var3 != null) {
                            ws5Var3.v(xo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            a2bVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    gq3 gq3Var = new gq3(bundle);
                    gq3Var.H2 = new iya(a2bVar);
                    eVar.presentFragment(gq3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        fi7 fi7Var = (fi7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = fi7.E0(fi7Var.k);
                        if (km3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (km3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat N04 = eVar.getMessagesController().N0(Long.valueOf(-E0));
                            if (N04 != null && N04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -N04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", fi7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yx1 yx1Var = new yx1(bundle2);
                        yx1Var.j8 = fi7Var.i1();
                        long j3 = a2bVar.d;
                        if (j3 != 0) {
                            px4.a(yx1Var, dt7.a(E0, j3));
                            bundle2.putInt("message_id", fi7Var.i1());
                        }
                        eVar.presentFragment(yx1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (a2bVar.getClosestTab() == 8) {
                        k0b k0bVar = a2bVar.S;
                        if (k0bVar != null && k0bVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((fi7) sparseArrayArr[0].valueAt(i12)).i1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            a2bVar.g1(arrayList10, z16);
                            a2bVar.E(false);
                            return;
                        }
                        return;
                    }
                    qba I1 = eVar.getMessagesController().I1();
                    ArrayList arrayList11 = I1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((pba) arrayList11.get(i13)).a;
                        if (l1bVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!I1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new rh6(33, eVar.getCurrentAccount(), null, a2bVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            w0b[] w0bVarArr = a2bVar.b0;
                            if (i14 < w0bVarArr.length) {
                                w0b w0bVar = w0bVarArr[i14];
                                if (w0bVar.y == 11) {
                                    w0bVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    a2bVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
