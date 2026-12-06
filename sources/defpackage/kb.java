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
        mkc mkcVar;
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
        ws9 U2;
        zs9 q;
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
                View.OnClickListener onClickListener = ((mw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                a61 a61Var = ((b12) obj).h;
                if (a61Var != null) {
                    a61Var.c(b2);
                    return;
                }
                return;
            case 3:
                z16 z16Var = (z16) obj;
                z16Var.R.dismiss();
                int i5 = z16Var.d0;
                if (i5 >= 0) {
                    a71 a71Var = z16Var.e0;
                    int[] iArr = a71Var.c;
                    if (!a71Var.b) {
                        a71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = fma.q().getInt(to9.k(i6, "keep_media_type_"), a71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    fma.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    w16 w16Var = z16Var.f0;
                    if (w16Var != null) {
                        w16Var.a(b2);
                        return;
                    }
                    return;
                }
                w16 w16Var2 = z16Var.f0;
                if (w16Var2 != null) {
                    w16Var2.a(b2);
                    return;
                }
                return;
            case 4:
                r78 r78Var = (r78) obj;
                v68 v68Var = r78Var.E1;
                r78Var.T0 = b2;
                if (b2 == 1) {
                    r78Var.j0 = r78Var.h0;
                } else if (b2 == 4) {
                    r78Var.j0 = r78Var.i0;
                } else if (b2 == 2) {
                    r78Var.j0 = r78Var.f0;
                } else if (b2 == 3) {
                    r78Var.j0 = r78Var.g0;
                } else {
                    r78Var.j0 = r78Var.e0;
                }
                r5a r5aVar = (r5a) view.getTag();
                PhotoViewer.r0().T1(null, r78Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(r78Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, v68Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(r78Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, v68Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(r78Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, v68Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = r78Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(r5aVar), v68Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = r78Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(r5aVar), v68Var);
                    return;
                }
            case 5:
                ft8 ft8Var = ((dt8) obj).b;
                if (ft8Var.r && (mkcVar = ft8Var.f) != null) {
                    mkcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final o92 o92Var = ((tp9) obj).a.a;
                nvb nvbVar = o92Var.c;
                op9 op9Var = o92Var.K;
                ql0 T2 = op9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    op9Var.w3();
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
                            Context context = o92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            o92.o0(context, str, new yy1(o92Var, pageblockmath, (byte) 6), nvbVar);
                            return;
                        }
                        ws9 ws9Var = op9Var.r4;
                        if (ws9Var == null && (U2 = op9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = op9Var.findFocus();
                            if ((findFocus instanceof en9) && (q = U2.q((en9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                op9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                ws9Var = U2;
                            }
                        }
                        if (ws9Var != null && ws9Var.getModel() != null && !ws9Var.I.isEmpty()) {
                            op9Var.O4(ws9Var);
                            return;
                        } else {
                            op9Var.U1(kt9.t(2, 2));
                            return;
                        }
                    }
                    sy5 sy5Var = o92Var.T;
                    if (sy5Var != null) {
                        sy5Var.v();
                    }
                    final sy5 I = sy5.I(o92Var, nvbVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, fg6.M0(2131753984, null), new z82(o92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, fg6.M0(2131753991, null), new z82(o92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, fg6.M0(2131753988, null), new z82(o92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, fg6.M0(2131753986, null), new z82(o92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, fg6.M0(2131753972, null), new g92(op9Var, (byte) 1));
                    boolean o2 = op9Var.o2();
                    boolean r2 = op9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, fg6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    sy5 sy5Var2 = I;
                                    o92 o92Var2 = o92Var;
                                    switch (b3) {
                                        case 0:
                                            o92Var2.K.u3(false);
                                            sy5Var2.v();
                                            return;
                                        default:
                                            o92Var2.K.u3(true);
                                            sy5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, fg6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    sy5 sy5Var2 = I;
                                    o92 o92Var2 = o92Var;
                                    switch (b3) {
                                        case 0:
                                            o92Var2.K.u3(false);
                                            sy5Var2.v();
                                            return;
                                        default:
                                            o92Var2.K.u3(true);
                                            sy5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    o92Var.T = I;
                    return;
                }
                int i7 = o92Var.J;
                sy5 sy5Var2 = o92Var.T;
                if (sy5Var2 != null) {
                    sy5Var2.v();
                }
                sy5 J = sy5.J(o92Var, nvbVar, view, true);
                J.h0 = true;
                sy5 M = J.M();
                if (!qh7.s1(i7).E4() && !uic.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, fg6.M0(2131753741, null), new uo1(J, (byte) 1), false);
                M.k();
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, fg6.M0(2131754015, null), fma.R0 + 2, J);
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, fg6.M0(2131754014, null), fma.R0 + 1, J);
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, fg6.M0(2131754013, null), fma.R0, J);
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, fg6.M0(2131754012, null), fma.R0 - 1, J);
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, fg6.M0(2131754011, null), fma.R0 - 2, J);
                o92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, fg6.M0(2131754010, null), fma.R0 - 3, J);
                if (T2 != null && op9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wn9 wn9Var = new wn9(o92Var.getContext(), 2131231565);
                wn9Var.a(z);
                J.i(z2, 0, wn9Var, fg6.M0(2131754016, null), new f20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, fg6.M0(2131753973, null), new z82(o92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, fg6.M0(2131753981, null), new z82(o92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                wn9 wn9Var2 = new wn9(o92Var.getContext(), 2131231586);
                wn9Var2.a(z);
                J.i(z5, 0, wn9Var2, fg6.M0(2131753982, null), new z82(o92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, fg6.M0(2131754040, null), new z82(o92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                wn9 wn9Var3 = new wn9(o92Var.getContext(), 2131231561);
                wn9Var3.a(z);
                J.i(z7, 0, wn9Var3, fg6.M0(2131754017, null), new z82(o92Var, T2, (byte) 9));
                J.c0();
                o92Var.T = J;
                return;
            default:
                final oqa oqaVar = (oqa) obj;
                lna lnaVar = oqaVar.a0;
                zpa zpaVar = oqaVar.U;
                nvb nvbVar2 = oqaVar.I1;
                long j = oqaVar.m1;
                SparseArray[] sparseArrayArr = oqaVar.c1;
                e eVar = oqaVar.y1;
                if (b2 == 101) {
                    if (!oqa.m0(oqaVar.getSelectedTab()) && oqaVar.getSelectedTab() != 13) {
                        if (oqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((o0a) arrayList6.get(i8)).a;
                                if (zpaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (ijc.u(X1)) {
                                            str = fg6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = ijc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752039;
                                } else {
                                    i4 = 2131752035;
                                }
                                G = fg6.a0(null, null, i4, str);
                            } else {
                                G = fg6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752040;
                                } else {
                                    i3 = 2131752041;
                                }
                                G2 = fg6.a0(null, null, i3, str);
                            } else {
                                G2 = fg6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            wdVar.U = G2;
                            alertDialog$Builder.j(fg6.M0(2131745996, null), new td() {
                                @Override
                                public final void r(wd wdVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    oqa oqaVar2 = oqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = oqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, oqaVar2.m1);
                                            h41.b0(eVar2).Q(2131624053, 36, fg6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            oqaVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                oqaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            oqaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            eVar.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (ai3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (ai3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        xj.y(eVar, user, M02, encryptedChat, null, oqaVar.f1, null, oqaVar.c1, null, 0, 0, null, new nma(oqaVar, (byte) 15), null, oqaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (oqaVar.o0() && lnaVar != null && lnaVar.getCurrentList() != null) {
                            idb currentList = lnaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((k97) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751518;
                                } else {
                                    i2 = 2131751522;
                                }
                                String M04 = fg6.M0(i2, null);
                                wd wdVar2 = alertDialog$Builder2.a;
                                wdVar2.S = M04;
                                wdVar2.U = fg6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(fg6.M0(2131751556, null), new db8(oqaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(fg6.M0(2131752563, null), new dma((byte) 1));
                                wdVar2.show();
                                wdVar2.k();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((k97) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, nvbVar2, oqaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751447;
                            } else {
                                i = 2131751445;
                            }
                            String M05 = fg6.M0(i, null);
                            wd wdVar3 = alertDialog$Builder3.a;
                            wdVar3.S = M05;
                            wdVar3.U = fg6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(fg6.M0(2131751556, null), new td() {
                                @Override
                                public final void r(wd wdVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    oqa oqaVar2 = oqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = oqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, oqaVar2.m1);
                                            h41.b0(eVar2).Q(2131624053, 36, fg6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            oqaVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                oqaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            oqaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(fg6.M0(2131752563, null), new dma((byte) 2));
                            wdVar3.show();
                            wdVar3.k();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (oqaVar.h1 != null) {
                        qh7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = oqaVar.h1;
                        messagesController.getClass();
                        if (qh7.Q2(userFull)) {
                            uk5 uk5Var = oqaVar.H1;
                            if (uk5Var != null) {
                                uk5Var.u(fg6.M0(2131750487, null));
                                oqaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (oqaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(oqaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            uk5 uk5Var2 = oqaVar.H1;
                            if (uk5Var2 != null) {
                                if (se2.T(M06) && !M06.megagroup) {
                                    M0 = fg6.M0(2131750489, null);
                                } else {
                                    M0 = fg6.M0(2131750488, null);
                                }
                                uk5Var2.u(M0);
                                oqaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (oqaVar.g0()) {
                        uk5 uk5Var3 = oqaVar.H1;
                        if (uk5Var3 != null) {
                            uk5Var3.u(fg6.M0(2131750490, "ForwardsRestrictedInfoBot"));
                            oqaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    xl3 xl3Var = new xl3(bundle);
                    xl3Var.E2 = new pma(oqaVar);
                    eVar.presentFragment(xl3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        k97 k97Var = (k97) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = k97.B0(k97Var.k);
                        if (ai3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (ai3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", k97Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = k97Var.f1();
                        long j3 = oqaVar.G;
                        if (j3 != 0) {
                            vr4.a(gw1Var, fk7.a(B0, j3));
                            bundle2.putInt("message_id", k97Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (oqaVar.getClosestTab() == 8) {
                        yoa yoaVar = oqaVar.f0;
                        if (yoaVar != null && yoaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((k97) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            oqaVar.e1(arrayList10, z16);
                            oqaVar.F(false);
                            return;
                        }
                        return;
                    }
                    p0a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((o0a) arrayList11.get(i13)).a;
                        if (zpaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new z86(33, eVar.getCurrentAccount(), null, oqaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            jpa[] jpaVarArr = oqaVar.n0;
                            if (i14 < jpaVarArr.length) {
                                jpa jpaVar = jpaVarArr[i14];
                                if (jpaVar.F == 11) {
                                    jpaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    oqaVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
