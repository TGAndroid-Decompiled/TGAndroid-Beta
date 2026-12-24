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
        cqc cqcVar;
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
        qw9 V2;
        tw9 q;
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
                mbVar.z0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((gw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                f61 f61Var = ((v02) obj).h;
                if (f61Var != null) {
                    f61Var.f(b2);
                    return;
                }
                return;
            case 3:
                o46 o46Var = (o46) obj;
                o46Var.R.dismiss();
                int i5 = o46Var.d0;
                if (i5 >= 0) {
                    f71 f71Var = o46Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = hqa.q().getInt(nu9.k(i6, "keep_media_type_"), f71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    hqa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    l46 l46Var = o46Var.f0;
                    if (l46Var != null) {
                        l46Var.a(b2);
                        return;
                    }
                    return;
                }
                l46 l46Var2 = o46Var.f0;
                if (l46Var2 != null) {
                    l46Var2.a(b2);
                    return;
                }
                return;
            case 4:
                jb8 jb8Var = (jb8) obj;
                ma8 ma8Var = jb8Var.E1;
                jb8Var.T0 = b2;
                if (b2 == 1) {
                    jb8Var.j0 = jb8Var.h0;
                } else if (b2 == 4) {
                    jb8Var.j0 = jb8Var.i0;
                } else if (b2 == 2) {
                    jb8Var.j0 = jb8Var.f0;
                } else if (b2 == 3) {
                    jb8Var.j0 = jb8Var.g0;
                } else {
                    jb8Var.j0 = jb8Var.e0;
                }
                i9a i9aVar = (i9a) view.getTag();
                PhotoViewer.s0().U1(null, jb8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(jb8Var.k1);
                    PhotoViewer.s0().k1(arrayList, 0, ma8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(jb8Var.m1);
                    PhotoViewer.s0().k1(arrayList2, 0, ma8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(jb8Var.n1);
                    PhotoViewer.s0().k1(arrayList3, 0, ma8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = jb8Var.j1;
                    s0.k1(arrayList4, arrayList4.indexOf(i9aVar), ma8Var);
                    return;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = jb8Var.l1;
                    s02.k1(arrayList5, arrayList5.indexOf(i9aVar), ma8Var);
                    return;
                }
            case 5:
                yw8 yw8Var = ((ww8) obj).b;
                if (yw8Var.r && (cqcVar = yw8Var.f) != null) {
                    cqcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final l92 l92Var = ((mt9) obj).a.a;
                k0c k0cVar = l92Var.c;
                ht9 ht9Var = l92Var.K;
                vl0 U2 = ht9Var.U2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    ht9Var.x3();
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
                            Context context = l92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            l92.p0(context, str, new nx1(l92Var, pageblockmath, (byte) 7), k0cVar);
                            return;
                        }
                        qw9 qw9Var = ht9Var.q4;
                        if (qw9Var == null && (V2 = ht9Var.V2()) != null && V2.getModel() != null) {
                            View findFocus = ht9Var.findFocus();
                            if ((findFocus instanceof wq9) && (q = V2.q((wq9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                ht9Var.j2(V2);
                                if (V2.I.add(pagetablecell)) {
                                    V2.w.invalidate();
                                    V2.v();
                                }
                                qw9Var = V2;
                            }
                        }
                        if (qw9Var != null && qw9Var.getModel() != null && !qw9Var.I.isEmpty()) {
                            ht9Var.P4(qw9Var);
                            return;
                        } else {
                            ht9Var.V1(dx9.t(2, 2));
                            return;
                        }
                    }
                    g16 g16Var = l92Var.T;
                    if (g16Var != null) {
                        g16Var.v();
                    }
                    final g16 I = g16.I(l92Var, k0cVar, view);
                    I.h0 = true;
                    if (U2 != null && U2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, wi6.M0(2131753984, null), new w82(l92Var, U2, (byte) 1));
                    if (U2 != null && U2.b() && !U2.a() && !U2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231573, null, wi6.M0(2131753991, null), new w82(l92Var, U2, (byte) 2));
                    if (U2 != null && U2.b() && !U2.a() && U2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231585, null, wi6.M0(2131753988, null), new w82(l92Var, U2, (byte) 3));
                    if (U2 != null && U2.b() && U2.a() && !U2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231606, null, wi6.M0(2131753986, null), new w82(l92Var, U2, (byte) 4));
                    if (U2 != null && (U2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231561, null, wi6.M0(2131753972, null), new d92(ht9Var, (byte) 1));
                    boolean p2 = ht9Var.p2();
                    boolean s2 = ht9Var.s2();
                    if (p2 || s2) {
                        I.k();
                        if (p2) {
                            I.b(2131231574, wi6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g16 g16Var2 = I;
                                    l92 l92Var2 = l92Var;
                                    switch (b3) {
                                        case 0:
                                            l92Var2.K.v3(false);
                                            g16Var2.v();
                                            return;
                                        default:
                                            l92Var2.K.v3(true);
                                            g16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (s2) {
                            I.b(2131231575, wi6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    g16 g16Var2 = I;
                                    l92 l92Var2 = l92Var;
                                    switch (b3) {
                                        case 0:
                                            l92Var2.K.v3(false);
                                            g16Var2.v();
                                            return;
                                        default:
                                            l92Var2.K.v3(true);
                                            g16Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    l92Var.T = I;
                    return;
                }
                int i7 = l92Var.J;
                g16 g16Var2 = l92Var.T;
                if (g16Var2 != null) {
                    g16Var2.v();
                }
                g16 J = g16.J(l92Var, k0cVar, view, true);
                J.h0 = true;
                g16 M = J.M();
                if (!pk7.u1(i7).G4() && !znc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231248, wi6.M0(2131753742, null), new mo1(J, (byte) 1), false);
                M.k();
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading1(), 2131231567, wi6.M0(2131754015, null), hqa.T0 + 2, J);
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading2(), 2131231568, wi6.M0(2131754014, null), hqa.T0 + 1, J);
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading3(), 2131231569, wi6.M0(2131754013, null), hqa.T0, J);
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading4(), 2131231570, wi6.M0(2131754012, null), hqa.T0 - 1, J);
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading5(), 2131231571, wi6.M0(2131754011, null), hqa.T0 - 2, J);
                l92Var.d0(M, U2, new TL_iv.pageBlockHeading6(), 2131231572, wi6.M0(2131754010, null), hqa.T0 - 3, J);
                if (U2 != null && ht9.G3(U2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qr9 qr9Var = new qr9(l92Var.getContext(), 2131231567);
                qr9Var.a(z);
                J.i(z2, 0, qr9Var, wi6.M0(2131754016, null), new j20(J, M, (byte) 5));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231604, null, wi6.M0(2131753973, null), new w82(l92Var, U2, (byte) 5));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231589, null, wi6.M0(2131753981, null), new w82(l92Var, U2, (byte) 6));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                qr9 qr9Var2 = new qr9(l92Var.getContext(), 2131231588);
                qr9Var2.a(z);
                J.i(z5, 0, qr9Var2, wi6.M0(2131753982, null), new w82(l92Var, U2, (byte) 7));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231560, null, wi6.M0(2131754040, null), new w82(l92Var, U2, (byte) 8));
                if (U2 != null && (U2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                qr9 qr9Var3 = new qr9(l92Var.getContext(), 2131231563);
                qr9Var3.a(z);
                J.i(z7, 0, qr9Var3, wi6.M0(2131754017, null), new w82(l92Var, U2, (byte) 9));
                J.c0();
                l92Var.T = J;
                return;
            default:
                final kua kuaVar = (kua) obj;
                lra lraVar = kuaVar.K;
                vta vtaVar = kuaVar.H;
                k0c k0cVar2 = kuaVar.r1;
                long j = kuaVar.Z0;
                SparseArray[] sparseArrayArr = kuaVar.P0;
                e eVar = kuaVar.h1;
                if (b2 == 101) {
                    if (!kua.m0(kuaVar.getSelectedTab()) && kuaVar.getSelectedTab() != 13) {
                        if (kuaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().H1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((g4a) arrayList6.get(i8)).a;
                                if (vtaVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.User Z1 = eVar.getMessagesController().Z1(l);
                                    z14 = z15;
                                    if (Z1 != null) {
                                        if (moc.u(Z1)) {
                                            str = wi6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = moc.r(Z1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752037;
                                } else {
                                    i4 = 2131752033;
                                }
                                G = wi6.a0(null, null, i4, str);
                            } else {
                                G = wi6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752038;
                                } else {
                                    i3 = 2131752039;
                                }
                                G2 = wi6.a0(null, null, i3, str);
                            } else {
                                G2 = wi6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            deVar.U = G2;
                            alertDialog$Builder.j(wi6.M0(2131745913, null), new vd() {
                                @Override
                                public final void u(de deVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    kua kuaVar2 = kuaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = kuaVar2.h1;
                                            eVar2.getMessagesController().Q1().r(arrayList8, kuaVar2.Z0);
                                            j41.b0(eVar2).Q(2131624054, 36, wi6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            kuaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                kuaVar2.h1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            kuaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                        }
                        if (qi3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (qi3.D(j)) {
                            user = eVar.getMessagesController().Z1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        dk.y(eVar, user, M02, encryptedChat, null, kuaVar.S0, null, kuaVar.P0, null, 0, 0, null, new qqa(kuaVar, (byte) 14), null, kuaVar.r1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (kuaVar.o0() && lraVar != null && lraVar.getCurrentList() != null) {
                            lhb currentList = lraVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((fc7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751516;
                                } else {
                                    i2 = 2131751520;
                                }
                                String M04 = wi6.M0(i2, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M04;
                                deVar2.U = wi6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(wi6.M0(2131751554, null), new ve8(kuaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), new ila((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((fc7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, k0cVar2, kuaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751445;
                            } else {
                                i = 2131751443;
                            }
                            String M05 = wi6.M0(i, null);
                            de deVar3 = alertDialog$Builder3.a;
                            deVar3.S = M05;
                            deVar3.U = wi6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(wi6.M0(2131751554, null), new vd() {
                                @Override
                                public final void u(de deVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    kua kuaVar2 = kuaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = kuaVar2.h1;
                                            eVar2.getMessagesController().Q1().r(arrayList82, kuaVar2.Z0);
                                            j41.b0(eVar2).Q(2131624054, 36, wi6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            kuaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                kuaVar2.h1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            kuaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(wi6.M0(2131752564, null), new ila((byte) 5));
                            deVar3.show();
                            deVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (kuaVar.U0 != null) {
                        pk7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = kuaVar.U0;
                        messagesController.getClass();
                        if (pk7.R2(userFull)) {
                            in5 in5Var = kuaVar.q1;
                            if (in5Var != null) {
                                in5Var.u(wi6.M0(2131750485, null));
                                kuaVar.q1.z(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (kuaVar.T0 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(kuaVar.T0.id));
                        if (eVar.getMessagesController().o2(M06)) {
                            in5 in5Var2 = kuaVar.q1;
                            if (in5Var2 != null) {
                                if (bf2.T(M06) && !M06.megagroup) {
                                    M0 = wi6.M0(2131750487, null);
                                } else {
                                    M0 = wi6.M0(2131750486, null);
                                }
                                in5Var2.u(M0);
                                kuaVar.q1.z(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (kuaVar.g0()) {
                        in5 in5Var3 = kuaVar.q1;
                        if (in5Var3 != null) {
                            in5Var3.u(wi6.M0(2131750488, "ForwardsRestrictedInfoBot"));
                            kuaVar.q1.z(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new rqa(kuaVar);
                    eVar.presentFragment(om3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        fc7 fc7Var = (fc7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = fc7.E0(fc7Var.k);
                        if (qi3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (qi3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-E0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", fc7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zv1 zv1Var = new zv1(bundle2);
                        zv1Var.g8 = fc7Var.i1();
                        long j3 = kuaVar.d;
                        if (j3 != 0) {
                            ps4.a(zv1Var, dn7.a(E0, j3));
                            bundle2.putInt("message_id", fc7Var.i1());
                        }
                        eVar.presentFragment(zv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (kuaVar.getClosestTab() == 8) {
                        tsa tsaVar = kuaVar.P;
                        if (tsaVar != null && tsaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((fc7) sparseArrayArr[0].valueAt(i12)).i1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            kuaVar.g1(arrayList10, z16);
                            kuaVar.E(false);
                            return;
                        }
                        return;
                    }
                    h4a H1 = eVar.getMessagesController().H1();
                    ArrayList arrayList11 = H1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((g4a) arrayList11.get(i13)).a;
                        if (vtaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!H1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new qb6(33, eVar.getCurrentAccount(), null, kuaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            gta[] gtaVarArr = kuaVar.V;
                            if (i14 < gtaVarArr.length) {
                                gta gtaVar = gtaVarArr[i14];
                                if (gtaVar.y == 11) {
                                    gtaVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    kuaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
