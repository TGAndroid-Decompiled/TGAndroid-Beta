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
        cxc cxcVar;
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
        i2a W2;
        l2a q;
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
                View.OnClickListener onClickListener = ((dy1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                x71 x71Var = ((z22) obj).h;
                if (x71Var != null) {
                    x71Var.h(b2);
                    return;
                }
                return;
            case 3:
                ma6 ma6Var = (ma6) obj;
                ma6Var.U.dismiss();
                int i5 = ma6Var.g0;
                if (i5 >= 0) {
                    x81 x81Var = ma6Var.h0;
                    int[] iArr = x81Var.c;
                    if (!x81Var.b) {
                        x81Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = xwa.q().getInt(bxb.i(i6, "keep_media_type_"), x81.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    xwa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    ja6 ja6Var = ma6Var.i0;
                    if (ja6Var != null) {
                        ja6Var.a(b2);
                        return;
                    }
                    return;
                }
                ja6 ja6Var2 = ma6Var.i0;
                if (ja6Var2 != null) {
                    ja6Var2.a(b2);
                    return;
                }
                return;
            case 4:
                wg8 wg8Var = (wg8) obj;
                zf8 zf8Var = wg8Var.H1;
                wg8Var.W0 = b2;
                if (b2 == 1) {
                    wg8Var.m0 = wg8Var.k0;
                } else if (b2 == 4) {
                    wg8Var.m0 = wg8Var.l0;
                } else if (b2 == 2) {
                    wg8Var.m0 = wg8Var.i0;
                } else if (b2 == 3) {
                    wg8Var.m0 = wg8Var.j0;
                } else {
                    wg8Var.m0 = wg8Var.h0;
                }
                ufa ufaVar = (ufa) view.getTag();
                PhotoViewer.r0().U1(null, wg8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wg8Var.n1);
                    PhotoViewer.r0().k1(arrayList, 0, zf8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(wg8Var.p1);
                    PhotoViewer.r0().k1(arrayList2, 0, zf8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wg8Var.q1);
                    PhotoViewer.r0().k1(arrayList3, 0, zf8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = wg8Var.m1;
                    r0.k1(arrayList4, arrayList4.indexOf(ufaVar), zf8Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = wg8Var.o1;
                    r02.k1(arrayList5, arrayList5.indexOf(ufaVar), zf8Var);
                    return;
                }
            case 5:
                n29 n29Var = ((l29) obj).b;
                if (n29Var.r && (cxcVar = n29Var.f) != null) {
                    cxcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final ob2 ob2Var = ((fz9) obj).a.a;
                z6c z6cVar = ob2Var.c;
                az9 az9Var = ob2Var.N;
                mn0 V2 = az9Var.V2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    az9Var.y3();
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
                            Context context = ob2Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            ob2.o0(context, str, new uw1(ob2Var, pageblockmath, (byte) 8), z6cVar);
                            return;
                        }
                        i2a i2aVar = az9Var.t4;
                        if (i2aVar == null && (W2 = az9Var.W2()) != null && W2.getModel() != null) {
                            View findFocus = az9Var.findFocus();
                            if ((findFocus instanceof pw9) && (q = W2.q((pw9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                az9Var.k2(W2);
                                if (W2.L.add(pagetablecell)) {
                                    W2.w.invalidate();
                                    W2.v();
                                }
                                i2aVar = W2;
                            }
                        }
                        if (i2aVar != null && i2aVar.getModel() != null && !i2aVar.L.isEmpty()) {
                            az9Var.Q4(i2aVar);
                            return;
                        } else {
                            az9Var.W1(v2a.t(2, 2));
                            return;
                        }
                    }
                    d76 d76Var = ob2Var.W;
                    if (d76Var != null) {
                        d76Var.v();
                    }
                    final d76 I = d76.I(ob2Var, z6cVar, view);
                    I.h0 = true;
                    if (V2 != null && V2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, uo6.M0(2131753952, null), new za2(ob2Var, V2, (byte) 1));
                    if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, uo6.M0(2131753959, null), new za2(ob2Var, V2, (byte) 2));
                    if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, uo6.M0(2131753956, null), new za2(ob2Var, V2, (byte) 3));
                    if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, uo6.M0(2131753954, null), new za2(ob2Var, V2, (byte) 4));
                    if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, uo6.M0(2131753940, null), new gb2(az9Var, (byte) 1));
                    boolean q2 = az9Var.q2();
                    boolean t2 = az9Var.t2();
                    if (q2 || t2) {
                        I.k();
                        if (q2) {
                            I.b(2131231575, uo6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    d76 d76Var2 = I;
                                    ob2 ob2Var2 = ob2Var;
                                    switch (b3) {
                                        case 0:
                                            ob2Var2.N.w3(false);
                                            d76Var2.v();
                                            return;
                                        default:
                                            ob2Var2.N.w3(true);
                                            d76Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (t2) {
                            I.b(2131231576, uo6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    d76 d76Var2 = I;
                                    ob2 ob2Var2 = ob2Var;
                                    switch (b3) {
                                        case 0:
                                            ob2Var2.N.w3(false);
                                            d76Var2.v();
                                            return;
                                        default:
                                            ob2Var2.N.w3(true);
                                            d76Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    ob2Var.W = I;
                    return;
                }
                int i7 = ob2Var.M;
                d76 d76Var2 = ob2Var.W;
                if (d76Var2 != null) {
                    d76Var2.v();
                }
                d76 J = d76.J(ob2Var, z6cVar, view, true);
                J.h0 = true;
                d76 M = J.M();
                if (!cq7.w1(i7).J4() && !yuc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, uo6.M0(2131753710, null), new wq1(J, (byte) 1), false);
                M.k();
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading1(), 2131231568, uo6.M0(2131753983, null), xwa.S0 + 2, J);
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading2(), 2131231569, uo6.M0(2131753982, null), xwa.S0 + 1, J);
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading3(), 2131231570, uo6.M0(2131753981, null), xwa.S0, J);
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading4(), 2131231571, uo6.M0(2131753980, null), xwa.S0 - 1, J);
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading5(), 2131231572, uo6.M0(2131753979, null), xwa.S0 - 2, J);
                ob2Var.d0(M, V2, new TL_iv.pageBlockHeading6(), 2131231573, uo6.M0(2131753978, null), xwa.S0 - 3, J);
                if (V2 != null && az9.H3(V2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ix9 ix9Var = new ix9(ob2Var.getContext(), 2131231568);
                ix9Var.a(z);
                J.i(z2, 0, ix9Var, uo6.M0(2131753984, null), new u30(J, M, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, uo6.M0(2131753941, null), new za2(ob2Var, V2, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, uo6.M0(2131753949, null), new za2(ob2Var, V2, (byte) 6));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ix9 ix9Var2 = new ix9(ob2Var.getContext(), 2131231589);
                ix9Var2.a(z);
                J.i(z5, 0, ix9Var2, uo6.M0(2131753950, null), new za2(ob2Var, V2, (byte) 7));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, uo6.M0(2131754008, null), new za2(ob2Var, V2, (byte) 8));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ix9 ix9Var3 = new ix9(ob2Var.getContext(), 2131231564);
                ix9Var3.a(z);
                J.i(z7, 0, ix9Var3, uo6.M0(2131753985, null), new za2(ob2Var, V2, (byte) 9));
                J.c0();
                ob2Var.W = J;
                return;
            default:
                final a1b a1bVar = (a1b) obj;
                cya cyaVar = a1bVar.N;
                l0b l0bVar = a1bVar.K;
                z6c z6cVar2 = a1bVar.u1;
                long j = a1bVar.c1;
                SparseArray[] sparseArrayArr = a1bVar.S0;
                e eVar = a1bVar.k1;
                if (b2 == 101) {
                    if (!a1b.m0(a1bVar.getSelectedTab()) && a1bVar.getSelectedTab() != 13) {
                        if (a1bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((paa) arrayList6.get(i8)).a;
                                if (l0bVar.x.contains(Long.valueOf(j2))) {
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
                                        if (lvc.u(b22)) {
                                            str = uo6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = lvc.r(b22);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = uo6.a0(null, null, i4, str);
                            } else {
                                G = uo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = uo6.a0(null, null, i3, str);
                            } else {
                                G2 = uo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            efVar.X = G2;
                            alertDialog$Builder.j(uo6.M0(2131745885, null), new we() {
                                @Override
                                public final void y(ef efVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    a1b a1bVar2 = a1bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = a1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, a1bVar2.c1);
                                            b61.b0(eVar2).Q(2131624068, 36, uo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            a1bVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                a1bVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            a1bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            eVar.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
                                return;
                            }
                            return;
                        }
                        if (im3.B(j)) {
                            encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            O0 = null;
                        } else if (im3.D(j)) {
                            user = eVar.getMessagesController().b2(Long.valueOf(j));
                            O0 = null;
                            encryptedChat = null;
                        } else {
                            O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        el.y(eVar, user, O0, encryptedChat, null, a1bVar.V0, null, a1bVar.S0, null, 0, 0, null, new gxa(a1bVar, (byte) 14), null, a1bVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (a1bVar.o0() && cyaVar != null && cyaVar.getCurrentList() != null) {
                            hob currentList = cyaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((qh7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = uo6.M0(i2, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M02;
                                efVar2.X = uo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(uo6.M0(2131751521, null), new jk8(a1bVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), new wfa((byte) 9));
                                efVar2.show();
                                efVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((qh7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = uo6.M0(i, null);
                            ef efVar3 = alertDialog$Builder3.a;
                            efVar3.V = M03;
                            efVar3.X = uo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(uo6.M0(2131751521, null), new we() {
                                @Override
                                public final void y(ef efVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    a1b a1bVar2 = a1bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = a1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList82, a1bVar2.c1);
                                            b61.b0(eVar2).Q(2131624068, 36, uo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            a1bVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                a1bVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            a1bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(uo6.M0(2131752532, null), new wfa((byte) 10));
                            efVar3.show();
                            efVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (a1bVar.X0 != null) {
                        cq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = a1bVar.X0;
                        messagesController.getClass();
                        if (cq7.U2(userFull)) {
                            ss5 ss5Var = a1bVar.t1;
                            if (ss5Var != null) {
                                ss5Var.v(uo6.M0(2131750452, null));
                                a1bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (a1bVar.W0 != null) {
                        TLRPC.Chat O03 = eVar.getMessagesController().O0(Long.valueOf(a1bVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ss5 ss5Var2 = a1bVar.t1;
                            if (ss5Var2 != null) {
                                if (fh2.T(O03) && !O03.megagroup) {
                                    M0 = uo6.M0(2131750454, null);
                                } else {
                                    M0 = uo6.M0(2131750453, null);
                                }
                                ss5Var2.v(M0);
                                a1bVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (a1bVar.g0()) {
                        ss5 ss5Var3 = a1bVar.t1;
                        if (ss5Var3 != null) {
                            ss5Var3.v(uo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            a1bVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    eq3 eq3Var = new eq3(bundle);
                    eq3Var.H2 = new hxa(a1bVar);
                    eVar.presentFragment(eq3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        qh7 qh7Var = (qh7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = qh7.E0(qh7Var.k);
                        if (im3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (im3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", qh7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        wx1 wx1Var = new wx1(bundle2);
                        wx1Var.j8 = qh7Var.i1();
                        long j3 = a1bVar.d;
                        if (j3 != 0) {
                            nx4.a(wx1Var, ps7.a(E0, j3));
                            bundle2.putInt("message_id", qh7Var.i1());
                        }
                        eVar.presentFragment(wx1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (a1bVar.getClosestTab() == 8) {
                        kza kzaVar = a1bVar.S;
                        if (kzaVar != null && kzaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((qh7) sparseArrayArr[0].valueAt(i12)).i1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            a1bVar.g1(arrayList10, z16);
                            a1bVar.E(false);
                            return;
                        }
                        return;
                    }
                    qaa J1 = eVar.getMessagesController().J1();
                    ArrayList arrayList11 = J1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((paa) arrayList11.get(i13)).a;
                        if (l0bVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!J1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new ph6(33, eVar.getCurrentAccount(), null, a1bVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            wza[] wzaVarArr = a1bVar.b0;
                            if (i14 < wzaVarArr.length) {
                                wza wzaVar = wzaVarArr[i14];
                                if (wzaVar.y == 11) {
                                    wzaVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    a1bVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
