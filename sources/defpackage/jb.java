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
        d8f d8fVar;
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
        ut9 W2;
        xt9 q;
        boolean z13;
        String M0;
        int i;
        int i2;
        tub O0;
        qzc qzcVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z14;
        String G;
        String G2;
        int i3;
        int i4;
        boolean z15;
        byte b = this.a;
        String str = "";
        qhc qhcVar = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        qhcVar = null;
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
                p61 p61Var = ((z02) obj).h;
                if (p61Var != null) {
                    p61Var.h(b2);
                    return;
                }
                return;
            case 3:
                k46 k46Var = (k46) obj;
                k46Var.U.dismiss();
                int i5 = k46Var.g0;
                if (i5 >= 0) {
                    p71 p71Var = k46Var.h0;
                    int[] iArr = p71Var.c;
                    if (!p71Var.b) {
                        p71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = fna.q().getInt(emb.j(i6, "keep_media_type_"), p71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    fna.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    h46 h46Var = k46Var.i0;
                    if (h46Var != null) {
                        h46Var.a(b2);
                        return;
                    }
                    return;
                }
                h46 h46Var2 = k46Var.i0;
                if (h46Var2 != null) {
                    h46Var2.a(b2);
                    return;
                }
                return;
            case 4:
                u98 u98Var = (u98) obj;
                z88 z88Var = u98Var.H1;
                u98Var.W0 = b2;
                if (b2 == 1) {
                    u98Var.m0 = u98Var.k0;
                } else if (b2 == 4) {
                    u98Var.m0 = u98Var.l0;
                } else if (b2 == 2) {
                    u98Var.m0 = u98Var.i0;
                } else if (b2 == 3) {
                    u98Var.m0 = u98Var.j0;
                } else {
                    u98Var.m0 = u98Var.h0;
                }
                r6a r6aVar = (r6a) view.getTag();
                PhotoViewer.s0().U1(null, u98Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(u98Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, z88Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(u98Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, z88Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(u98Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, z88Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = u98Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(r6aVar), z88Var);
                    return;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = u98Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(r6aVar), z88Var);
                    return;
                }
            case 5:
                wu8 wu8Var = ((uu8) obj).b;
                if (wu8Var.r && (d8fVar = wu8Var.f) != null) {
                    d8fVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final h92 h92Var = (h92) ((rq9) obj).a.b;
                wie wieVar = h92Var.c;
                mq9 mq9Var = h92Var.N;
                nm0 V2 = mq9Var.V2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    mq9Var.y3();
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
                            Context context = h92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            h92.p0(context, str, new av1(h92Var, pageblockmath, (byte) 8), wieVar);
                            return;
                        }
                        ut9 ut9Var = mq9Var.t4;
                        if (ut9Var == null && (W2 = mq9Var.W2()) != null && W2.getModel() != null) {
                            View findFocus = mq9Var.findFocus();
                            if ((findFocus instanceof do9) && (q = W2.q((do9) findFocus)) != null) {
                                qhcVar = q.b;
                            }
                            if (qhcVar != null) {
                                mq9Var.k2(W2);
                                if (W2.L.add(qhcVar)) {
                                    W2.w.invalidate();
                                    W2.v();
                                }
                                ut9Var = W2;
                            }
                        }
                        if (ut9Var != null && ut9Var.getModel() != null && !ut9Var.L.isEmpty()) {
                            mq9Var.Q4(ut9Var);
                            return;
                        } else {
                            mq9Var.W1(hu9.t(2, 2));
                            return;
                        }
                    }
                    g16 g16Var = h92Var.W;
                    if (g16Var != null) {
                        g16Var.v();
                    }
                    final g16 I = g16.I(h92Var, wieVar, view);
                    I.h0 = true;
                    if (V2 != null && V2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231075, null, ki6.M0(2131753952, null), new u82(h92Var, V2, (byte) 1));
                    if (V2 != null && V2.b() && !V2.a() && !V2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231574, null, ki6.M0(2131753959, null), new u82(h92Var, V2, (byte) 2));
                    if (V2 != null && V2.b() && !V2.a() && V2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231586, null, ki6.M0(2131753956, null), new u82(h92Var, V2, (byte) 3));
                    if (V2 != null && V2.b() && V2.a() && !V2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231607, null, ki6.M0(2131753954, null), new u82(h92Var, V2, (byte) 4));
                    if (V2 != null && (V2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231562, null, ki6.M0(2131753940, null), new b92(mq9Var, (byte) 1));
                    boolean q2 = mq9Var.q2();
                    boolean t2 = mq9Var.t2();
                    if (q2 || t2) {
                        I.k();
                        if (q2) {
                            I.b(2131231575, ki6.M0(2131753966, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g16 g16Var2 = I;
                                    h92 h92Var2 = h92Var;
                                    switch (b3) {
                                        case 0:
                                            h92Var2.N.w3(false);
                                            g16Var2.v();
                                            return;
                                        default:
                                            h92Var2.N.w3(true);
                                            g16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (t2) {
                            I.b(2131231576, ki6.M0(2131753951, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g16 g16Var2 = I;
                                    h92 h92Var2 = h92Var;
                                    switch (b3) {
                                        case 0:
                                            h92Var2.N.w3(false);
                                            g16Var2.v();
                                            return;
                                        default:
                                            h92Var2.N.w3(true);
                                            g16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    h92Var.W = I;
                    return;
                }
                int i7 = h92Var.M;
                g16 g16Var2 = h92Var.W;
                if (g16Var2 != null) {
                    g16Var2.v();
                }
                g16 J = g16.J(h92Var, wieVar, view, true);
                J.h0 = true;
                g16 M = J.M();
                if (!gj7.w1(i7).K4() && !b6f.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231249, ki6.M0(2131753710, null), new dp1(J, (byte) 1), false);
                M.k();
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading1(), 2131231568, ki6.M0(2131753983, null), fna.S0 + 2, J);
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading2(), 2131231569, ki6.M0(2131753982, null), fna.S0 + 1, J);
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading3(), 2131231570, ki6.M0(2131753981, null), fna.S0, J);
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading4(), 2131231571, ki6.M0(2131753980, null), fna.S0 - 1, J);
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading5(), 2131231572, ki6.M0(2131753979, null), fna.S0 - 2, J);
                h92Var.e0(M, V2, new TL_iv.pageBlockHeading6(), 2131231573, ki6.M0(2131753978, null), fna.S0 - 3, J);
                if (V2 != null && mq9.H3(V2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                vo9 vo9Var = new vo9(h92Var.getContext(), 2131231568);
                vo9Var.a(z);
                J.i(z2, 0, vo9Var, ki6.M0(2131753984, null), new d30(J, M, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231605, null, ki6.M0(2131753941, null), new u82(h92Var, V2, (byte) 5));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231590, null, ki6.M0(2131753949, null), new u82(h92Var, V2, (byte) 6));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                vo9 vo9Var2 = new vo9(h92Var.getContext(), 2131231589);
                vo9Var2.a(z);
                J.i(z5, 0, vo9Var2, ki6.M0(2131753950, null), new u82(h92Var, V2, (byte) 7));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231561, null, ki6.M0(2131754008, null), new u82(h92Var, V2, (byte) 8));
                if (V2 != null && (V2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                vo9 vo9Var3 = new vo9(h92Var.getContext(), 2131231564);
                vo9Var3.a(z);
                J.i(z7, 0, vo9Var3, ki6.M0(2131753985, null), new u82(h92Var, V2, (byte) 9));
                J.c0();
                h92Var.W = J;
                return;
            default:
                final uqa uqaVar = (uqa) obj;
                koa koaVar = uqaVar.N;
                gqa gqaVar = uqaVar.K;
                wie wieVar2 = uqaVar.u1;
                long j = uqaVar.c1;
                SparseArray[] sparseArrayArr = uqaVar.S0;
                e eVar = uqaVar.k1;
                if (b2 == 101) {
                    if (!uqa.n0(uqaVar.getSelectedTab()) && uqaVar.getSelectedTab() != 13) {
                        if (uqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((r1a) arrayList6.get(i8)).a;
                                if (gqaVar.x.contains(Long.valueOf(j2))) {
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
                                    tub O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    qzc b22 = eVar.getMessagesController().b2(l);
                                    z14 = z15;
                                    if (b22 != null) {
                                        if (n6f.u(b22)) {
                                            str = ki6.M0(2131754205, null);
                                            z14 = z15;
                                        } else {
                                            str = n6f.r(b22);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752004;
                                } else {
                                    i4 = 2131752000;
                                }
                                G = ki6.a0(null, null, i4, str);
                            } else {
                                G = ki6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752005;
                                } else {
                                    i3 = 2131752006;
                                }
                                G2 = ki6.a0(null, null, i3, str);
                            } else {
                                G2 = ki6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            zeVar.X = G2;
                            alertDialog$Builder.j(ki6.M0(2131745885, null), new re() {
                                @Override
                                public final void u(ze zeVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    uqa uqaVar2 = uqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = uqaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, uqaVar2.c1);
                                            u41.b0(eVar2).Q(2131624068, 36, ki6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            uqaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                uqaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            uqaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            eVar.showDialog(zeVar);
                            TextView textView = (TextView) zeVar.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                return;
                            }
                            return;
                        }
                        if (fj3.B(j)) {
                            encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                            qzcVar = null;
                            O0 = null;
                        } else if (fj3.D(j)) {
                            qzcVar = eVar.getMessagesController().b2(Long.valueOf(j));
                            O0 = null;
                            encryptedChat = null;
                        } else {
                            O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                            qzcVar = null;
                            encryptedChat = null;
                        }
                        qk.y(eVar, qzcVar, O0, encryptedChat, null, uqaVar.V0, null, uqaVar.S0, null, 0, 0, null, new ona(uqaVar, (byte) 14), null, uqaVar.u1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (uqaVar.p0() && koaVar != null && koaVar.getCurrentList() != null) {
                            qdb currentList = koaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((xa7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751483;
                                } else {
                                    i2 = 2131751487;
                                }
                                String M02 = ki6.M0(i2, null);
                                ze zeVar2 = alertDialog$Builder2.a;
                                zeVar2.V = M02;
                                zeVar2.X = ki6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ki6.M0(2131751521, null), new bd8(uqaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), new t6a((byte) 9));
                                zeVar2.show();
                                zeVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((xa7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wieVar2, uqaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751412;
                            } else {
                                i = 2131751410;
                            }
                            String M03 = ki6.M0(i, null);
                            ze zeVar3 = alertDialog$Builder3.a;
                            zeVar3.V = M03;
                            zeVar3.X = ki6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(ki6.M0(2131751521, null), new re() {
                                @Override
                                public final void u(ze zeVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    uqa uqaVar2 = uqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = uqaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList82, uqaVar2.c1);
                                            u41.b0(eVar2).Q(2131624068, 36, ki6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            uqaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                uqaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            uqaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(ki6.M0(2131752532, null), new t6a((byte) 10));
                            zeVar3.show();
                            zeVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (uqaVar.X0 != null) {
                        gj7 messagesController = eVar.getMessagesController();
                        rzc rzcVar = uqaVar.X0;
                        messagesController.getClass();
                        if (gj7.U2(rzcVar)) {
                            ym5 ym5Var = uqaVar.t1;
                            if (ym5Var != null) {
                                ym5Var.v(ki6.M0(2131750452, null));
                                uqaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (uqaVar.W0 != null) {
                        tub O03 = eVar.getMessagesController().O0(Long.valueOf(uqaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ym5 ym5Var2 = uqaVar.t1;
                            if (ym5Var2 != null) {
                                if (pe2.T(O03) && !O03.megagroup) {
                                    M0 = ki6.M0(2131750454, null);
                                } else {
                                    M0 = ki6.M0(2131750453, null);
                                }
                                ym5Var2.v(M0);
                                uqaVar.t1.A(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (uqaVar.h0()) {
                        ym5 ym5Var3 = uqaVar.t1;
                        if (ym5Var3 != null) {
                            ym5Var3.v(ki6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            uqaVar.t1.A(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    zm3 zm3Var = new zm3(bundle);
                    zm3Var.H2 = new pna(uqaVar);
                    eVar.presentFragment(zm3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        xa7 xa7Var = (xa7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = xa7.E0(xa7Var.k);
                        if (fj3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (fj3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            tub O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", xa7Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yv1 yv1Var = new yv1(bundle2);
                        yv1Var.k8 = xa7Var.j1();
                        long j3 = uqaVar.d;
                        if (j3 != 0) {
                            kt4.a(yv1Var, wl7.a(E0, j3));
                            bundle2.putInt("message_id", xa7Var.j1());
                        }
                        eVar.presentFragment(yv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (uqaVar.getClosestTab() == 8) {
                        hpa hpaVar = uqaVar.S;
                        if (hpaVar != null && hpaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((xa7) sparseArrayArr[0].valueAt(i12)).j1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            uqaVar.h1(arrayList10, z16);
                            uqaVar.E(false);
                            return;
                        }
                        return;
                    }
                    s1a J1 = eVar.getMessagesController().J1();
                    ArrayList arrayList11 = J1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((r1a) arrayList11.get(i13)).a;
                        if (gqaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!J1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new gb6(33, eVar.getCurrentAccount(), null, uqaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            spa[] spaVarArr = uqaVar.b0;
                            if (i14 < spaVarArr.length) {
                                spa spaVar = spaVarArr[i14];
                                if (spaVar.y == 11) {
                                    spaVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    uqaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
