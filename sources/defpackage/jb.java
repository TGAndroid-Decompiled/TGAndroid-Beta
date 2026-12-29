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
public final class jb implements View.OnClickListener {
    public final byte a;
    public final byte b;
    public final Object c;

    public jb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        ubf ubfVar;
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
        ov9 W2;
        rv9 q;
        boolean z13;
        String M0;
        int i;
        int i2;
        bxb O0;
        k2d k2dVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z14;
        String G;
        String G2;
        int i3;
        int i4;
        boolean z15;
        byte b = this.a;
        String str = "";
        ikc ikcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        ikcVar = null;
        byte b2 = this.b;
        Object obj = this.c;
        boolean z16 = true;
        char c = 1;
        switch (b) {
            case 0:
                kb kbVar = (kb) obj;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            kbVar.Z1 = !kbVar.Z1;
                        }
                    } else {
                        kbVar.Y1 = !kbVar.Y1;
                    }
                } else {
                    kbVar.X1 = !kbVar.X1;
                }
                kbVar.R1.O(true);
                kbVar.z0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((fw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                q61 q61Var = ((a12) obj).h;
                if (q61Var != null) {
                    q61Var.g(b2);
                    return;
                }
                return;
            case 3:
                l46 l46Var = (l46) obj;
                l46Var.U.dismiss();
                int i5 = l46Var.g0;
                if (i5 >= 0) {
                    q71 q71Var = l46Var.h0;
                    int[] iArr = q71Var.c;
                    if (!q71Var.b) {
                        q71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = apa.q().getInt(mob.j(i6, "keep_media_type_"), q71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    apa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    i46 i46Var = l46Var.i0;
                    if (i46Var != null) {
                        i46Var.a(b2);
                        return;
                    }
                    return;
                }
                i46 i46Var2 = l46Var.i0;
                if (i46Var2 != null) {
                    i46Var2.a(b2);
                    return;
                }
                return;
            case 4:
                mb8 mb8Var = (mb8) obj;
                ra8 ra8Var = mb8Var.H1;
                mb8Var.W0 = b2;
                if (b2 == 1) {
                    mb8Var.m0 = mb8Var.k0;
                } else if (b2 == 4) {
                    mb8Var.m0 = mb8Var.l0;
                } else if (b2 == 2) {
                    mb8Var.m0 = mb8Var.i0;
                } else if (b2 == 3) {
                    mb8Var.m0 = mb8Var.j0;
                } else {
                    mb8Var.m0 = mb8Var.h0;
                }
                n8a n8aVar = (n8a) view.getTag();
                PhotoViewer.s0().U1(null, mb8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mb8Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, ra8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(mb8Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, ra8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(mb8Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, ra8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = mb8Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(n8aVar), ra8Var);
                    return;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = mb8Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(n8aVar), ra8Var);
                    return;
                }
            case 5:
                pw8 pw8Var = ((nw8) obj).b;
                if (pw8Var.r && (ubfVar = pw8Var.f) != null) {
                    ubfVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final i92 i92Var = (i92) ((ks9) obj).a.b;
                ule uleVar = i92Var.c;
                fs9 fs9Var = i92Var.N;
                nm0 V2 = fs9Var.V2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    fs9Var.y3();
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
                            Context context = i92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            i92.p0(context, str, new ox1(i92Var, pageblockmath, (byte) 7), uleVar);
                            return;
                        }
                        ov9 ov9Var = fs9Var.t4;
                        if (ov9Var == null && (W2 = fs9Var.W2()) != null && W2.getModel() != null) {
                            View findFocus = fs9Var.findFocus();
                            if ((findFocus instanceof wp9) && (q = W2.q((wp9) findFocus)) != null) {
                                ikcVar = q.b;
                            }
                            if (ikcVar != null) {
                                fs9Var.k2(W2);
                                if (W2.L.add(ikcVar)) {
                                    W2.w.invalidate();
                                    W2.v();
                                }
                                ov9Var = W2;
                            }
                        }
                        if (ov9Var != null && ov9Var.getModel() != null && !ov9Var.L.isEmpty()) {
                            fs9Var.Q4(ov9Var);
                            return;
                        } else {
                            fs9Var.W1(bw9.t(2, 2));
                            return;
                        }
                    }
                    h16 h16Var = i92Var.W;
                    if (h16Var != null) {
                        h16Var.v();
                    }
                    final h16 I = h16.I(i92Var, uleVar, view);
                    I.h0 = true;
                    if (V2 != null && V2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, fj6.M0(2131753952, null), new v82(i92Var, V2, (byte) 1));
                    if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, fj6.M0(2131753959, null), new v82(i92Var, V2, (byte) 2));
                    if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, fj6.M0(2131753956, null), new v82(i92Var, V2, (byte) 3));
                    if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, fj6.M0(2131753954, null), new v82(i92Var, V2, (byte) 4));
                    if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, fj6.M0(2131753940, null), new c92(fs9Var, (byte) 1));
                    boolean q2 = fs9Var.q2();
                    boolean t2 = fs9Var.t2();
                    if (q2 || t2) {
                        I.k();
                        if (q2) {
                            I.b(2131231575, fj6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    h16 h16Var2 = I;
                                    i92 i92Var2 = i92Var;
                                    switch (b3) {
                                        case 0:
                                            i92Var2.N.w3(false);
                                            h16Var2.v();
                                            return;
                                        default:
                                            i92Var2.N.w3(true);
                                            h16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (t2) {
                            I.b(2131231576, fj6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    h16 h16Var2 = I;
                                    i92 i92Var2 = i92Var;
                                    switch (b3) {
                                        case 0:
                                            i92Var2.N.w3(false);
                                            h16Var2.v();
                                            return;
                                        default:
                                            i92Var2.N.w3(true);
                                            h16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    i92Var.W = I;
                    return;
                }
                int i7 = i92Var.M;
                h16 h16Var2 = i92Var.W;
                if (h16Var2 != null) {
                    h16Var2.v();
                }
                h16 J = h16.J(i92Var, uleVar, view, true);
                J.h0 = true;
                h16 M = J.M();
                if (!mk7.w1(i7).I4() && !t9f.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, fj6.M0(2131753710, null), new hp1(J, (byte) 1), false);
                M.k();
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading1(), 2131231568, fj6.M0(2131753983, null), apa.S0 + 2, J);
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading2(), 2131231569, fj6.M0(2131753982, null), apa.S0 + 1, J);
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading3(), 2131231570, fj6.M0(2131753981, null), apa.S0, J);
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading4(), 2131231571, fj6.M0(2131753980, null), apa.S0 - 1, J);
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading5(), 2131231572, fj6.M0(2131753979, null), apa.S0 - 2, J);
                i92Var.e0(M, V2, new TL_iv.pageBlockHeading6(), 2131231573, fj6.M0(2131753978, null), apa.S0 - 3, J);
                if (V2 != null && fs9.H3(V2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oq9 oq9Var = new oq9(i92Var.getContext(), 2131231568);
                oq9Var.a(z);
                J.i(z2, 0, oq9Var, fj6.M0(2131753984, null), new d30(J, M, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, fj6.M0(2131753941, null), new v82(i92Var, V2, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, fj6.M0(2131753949, null), new v82(i92Var, V2, (byte) 6));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                oq9 oq9Var2 = new oq9(i92Var.getContext(), 2131231589);
                oq9Var2.a(z);
                J.i(z5, 0, oq9Var2, fj6.M0(2131753950, null), new v82(i92Var, V2, (byte) 7));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, fj6.M0(2131754008, null), new v82(i92Var, V2, (byte) 8));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                oq9 oq9Var3 = new oq9(i92Var.getContext(), 2131231564);
                oq9Var3.a(z);
                J.i(z7, 0, oq9Var3, fj6.M0(2131753985, null), new v82(i92Var, V2, (byte) 9));
                J.c0();
                i92Var.W = J;
                return;
            default:
                final nsa nsaVar = (nsa) obj;
                dqa dqaVar = nsaVar.N;
                zra zraVar = nsaVar.K;
                ule uleVar2 = nsaVar.u1;
                long j = nsaVar.c1;
                SparseArray[] sparseArrayArr = nsaVar.S0;
                e eVar = nsaVar.k1;
                if (b2 == 101) {
                    if (!nsa.n0(nsaVar.getSelectedTab()) && nsaVar.getSelectedTab() != 13) {
                        if (nsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((m3a) arrayList6.get(i8)).a;
                                if (zraVar.x.contains(Long.valueOf(j2))) {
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
                                    bxb O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    k2d b22 = eVar.getMessagesController().b2(l);
                                    z14 = z15;
                                    if (b22 != null) {
                                        if (faf.u(b22)) {
                                            str = fj6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = faf.r(b22);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = fj6.a0(null, null, i4, str);
                            } else {
                                G = fj6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = fj6.a0(null, null, i3, str);
                            } else {
                                G2 = fj6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            zeVar.X = G2;
                            alertDialog$Builder.j(fj6.M0(2131745852, null), new re() {
                                @Override
                                public final void u(ze zeVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = nsaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, nsaVar2.c1);
                                            v41.b0(eVar2).Q(2131624068, 36, fj6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            nsaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                nsaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            nsaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            eVar.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                return;
                            }
                            return;
                        }
                        if (gj3.B(j)) {
                            encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                            k2dVar = null;
                            O0 = null;
                        } else if (gj3.D(j)) {
                            k2dVar = eVar.getMessagesController().b2(Long.valueOf(j));
                            O0 = null;
                            encryptedChat = null;
                        } else {
                            O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                            k2dVar = null;
                            encryptedChat = null;
                        }
                        qk.y(eVar, k2dVar, O0, encryptedChat, null, nsaVar.V0, null, nsaVar.S0, null, 0, 0, null, new jpa(nsaVar, (byte) 14), null, nsaVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (nsaVar.p0() && dqaVar != null && dqaVar.getCurrentList() != null) {
                            jfb currentList = dqaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((dc7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = fj6.M0(i2, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = fj6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(fj6.M0(2131751521, null), new ue8(nsaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), new xha((byte) 8));
                                zeVar2.show();
                                zeVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((dc7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, uleVar2, nsaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = fj6.M0(i, null);
                            ze zeVar3 = alertDialog$Builder3.a;
                            zeVar3.V = M03;
                            zeVar3.X = fj6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(fj6.M0(2131751521, null), new re() {
                                @Override
                                public final void u(ze zeVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = nsaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList82, nsaVar2.c1);
                                            v41.b0(eVar2).Q(2131624068, 36, fj6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            nsaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                nsaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            nsaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(fj6.M0(2131752532, null), new xha((byte) 9));
                            zeVar3.show();
                            zeVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (nsaVar.X0 != null) {
                        mk7 messagesController = eVar.getMessagesController();
                        l2d l2dVar = nsaVar.X0;
                        messagesController.getClass();
                        if (mk7.S2(l2dVar)) {
                            an5 an5Var = nsaVar.t1;
                            if (an5Var != null) {
                                an5Var.v(fj6.M0(2131750452, null));
                                nsaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (nsaVar.W0 != null) {
                        bxb O03 = eVar.getMessagesController().O0(Long.valueOf(nsaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            an5 an5Var2 = nsaVar.t1;
                            if (an5Var2 != null) {
                                if (qe2.T(O03) && !O03.megagroup) {
                                    M0 = fj6.M0(2131750454, null);
                                } else {
                                    M0 = fj6.M0(2131750453, null);
                                }
                                an5Var2.v(M0);
                                nsaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (nsaVar.h0()) {
                        an5 an5Var3 = nsaVar.t1;
                        if (an5Var3 != null) {
                            an5Var3.v(fj6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            nsaVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    an3 an3Var = new an3(bundle);
                    an3Var.H2 = new kpa(nsaVar);
                    eVar.presentFragment(an3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        dc7 dc7Var = (dc7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = dc7.E0(dc7Var.k);
                        if (gj3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (gj3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            bxb O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", dc7Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yv1 yv1Var = new yv1(bundle2);
                        yv1Var.k8 = dc7Var.j1();
                        long j3 = nsaVar.d;
                        if (j3 != 0) {
                            lt4.a(yv1Var, bn7.a(E0, j3));
                            bundle2.putInt("message_id", dc7Var.j1());
                        }
                        eVar.presentFragment(yv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (nsaVar.getClosestTab() == 8) {
                        ara araVar = nsaVar.S;
                        if (araVar != null && araVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((dc7) sparseArrayArr[0].valueAt(i12)).j1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            nsaVar.h1(arrayList10, z16);
                            nsaVar.E(false);
                            return;
                        }
                        return;
                    }
                    n3a J1 = eVar.getMessagesController().J1();
                    ArrayList arrayList11 = J1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((m3a) arrayList11.get(i13)).a;
                        if (zraVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!J1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new kb6(33, eVar.getCurrentAccount(), null, nsaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            lra[] lraVarArr = nsaVar.b0;
                            if (i14 < lraVarArr.length) {
                                lra lraVar = lraVarArr[i14];
                                if (lraVar.y == 11) {
                                    lraVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    nsaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
