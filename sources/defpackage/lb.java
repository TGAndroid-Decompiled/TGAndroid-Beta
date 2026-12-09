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
        glc glcVar;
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
        rt9 U2;
        ut9 q;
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
                View.OnClickListener onClickListener = ((qw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                f61 f61Var = ((f12) obj).h;
                if (f61Var != null) {
                    f61Var.c(b2);
                    return;
                }
                return;
            case 3:
                e36 e36Var = (e36) obj;
                e36Var.R.dismiss();
                int i5 = e36Var.d0;
                if (i5 >= 0) {
                    f71 f71Var = e36Var.e0;
                    int[] iArr = f71Var.c;
                    if (!f71Var.b) {
                        f71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = bna.q().getInt(op9.k(i6, "keep_media_type_"), f71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    bna.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    b36 b36Var = e36Var.f0;
                    if (b36Var != null) {
                        b36Var.a(b2);
                        return;
                    }
                    return;
                }
                b36 b36Var2 = e36Var.f0;
                if (b36Var2 != null) {
                    b36Var2.a(b2);
                    return;
                }
                return;
            case 4:
                w88 w88Var = (w88) obj;
                a88 a88Var = w88Var.E1;
                w88Var.T0 = b2;
                if (b2 == 1) {
                    w88Var.j0 = w88Var.h0;
                } else if (b2 == 4) {
                    w88Var.j0 = w88Var.i0;
                } else if (b2 == 2) {
                    w88Var.j0 = w88Var.f0;
                } else if (b2 == 3) {
                    w88Var.j0 = w88Var.g0;
                } else {
                    w88Var.j0 = w88Var.e0;
                }
                l6a l6aVar = (l6a) view.getTag();
                PhotoViewer.r0().T1(null, w88Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(w88Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, a88Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(w88Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, a88Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(w88Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, a88Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = w88Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(l6aVar), a88Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = w88Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(l6aVar), a88Var);
                    return;
                }
            case 5:
                lu8 lu8Var = ((ju8) obj).b;
                if (lu8Var.r && (glcVar = lu8Var.f) != null) {
                    glcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final s92 s92Var = ((oq9) obj).a.a;
                iwb iwbVar = s92Var.c;
                jq9 jq9Var = s92Var.K;
                vl0 T2 = jq9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    jq9Var.w3();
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
                            Context context = s92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            s92.o0(context, str, new xx1(s92Var, pageblockmath, (byte) 7), iwbVar);
                            return;
                        }
                        rt9 rt9Var = jq9Var.r4;
                        if (rt9Var == null && (U2 = jq9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = jq9Var.findFocus();
                            if ((findFocus instanceof yn9) && (q = U2.q((yn9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                jq9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                rt9Var = U2;
                            }
                        }
                        if (rt9Var != null && rt9Var.getModel() != null && !rt9Var.I.isEmpty()) {
                            jq9Var.O4(rt9Var);
                            return;
                        } else {
                            jq9Var.U1(fu9.t(2, 2));
                            return;
                        }
                    }
                    wz5 wz5Var = s92Var.T;
                    if (wz5Var != null) {
                        wz5Var.v();
                    }
                    final wz5 I = wz5.I(s92Var, iwbVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, kh6.M0(2131753984, null), new d92(s92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, kh6.M0(2131753991, null), new d92(s92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, kh6.M0(2131753988, null), new d92(s92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, kh6.M0(2131753986, null), new d92(s92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, kh6.M0(2131753972, null), new k92(jq9Var, (byte) 1));
                    boolean o2 = jq9Var.o2();
                    boolean r2 = jq9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, kh6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    wz5 wz5Var2 = I;
                                    s92 s92Var2 = s92Var;
                                    switch (b3) {
                                        case 0:
                                            s92Var2.K.u3(false);
                                            wz5Var2.v();
                                            return;
                                        default:
                                            s92Var2.K.u3(true);
                                            wz5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, kh6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    wz5 wz5Var2 = I;
                                    s92 s92Var2 = s92Var;
                                    switch (b3) {
                                        case 0:
                                            s92Var2.K.u3(false);
                                            wz5Var2.v();
                                            return;
                                        default:
                                            s92Var2.K.u3(true);
                                            wz5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    s92Var.T = I;
                    return;
                }
                int i7 = s92Var.J;
                wz5 wz5Var2 = s92Var.T;
                if (wz5Var2 != null) {
                    wz5Var2.v();
                }
                wz5 J = wz5.J(s92Var, iwbVar, view, true);
                J.h0 = true;
                wz5 M = J.M();
                if (!xi7.s1(i7).E4() && !njc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, kh6.M0(2131753741, null), new zo1(J, (byte) 1), false);
                M.k();
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, kh6.M0(2131754015, null), bna.R0 + 2, J);
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, kh6.M0(2131754014, null), bna.R0 + 1, J);
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, kh6.M0(2131754013, null), bna.R0, J);
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, kh6.M0(2131754012, null), bna.R0 - 1, J);
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, kh6.M0(2131754011, null), bna.R0 - 2, J);
                s92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, kh6.M0(2131754010, null), bna.R0 - 3, J);
                if (T2 != null && jq9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                qo9 qo9Var = new qo9(s92Var.getContext(), 2131231565);
                qo9Var.a(z);
                J.i(z2, 0, qo9Var, kh6.M0(2131754016, null), new k20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, kh6.M0(2131753973, null), new d92(s92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, kh6.M0(2131753981, null), new d92(s92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                qo9 qo9Var2 = new qo9(s92Var.getContext(), 2131231586);
                qo9Var2.a(z);
                J.i(z5, 0, qo9Var2, kh6.M0(2131753982, null), new d92(s92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, kh6.M0(2131754040, null), new d92(s92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                qo9 qo9Var3 = new qo9(s92Var.getContext(), 2131231561);
                qo9Var3.a(z);
                J.i(z7, 0, qo9Var3, kh6.M0(2131754017, null), new d92(s92Var, T2, (byte) 9));
                J.c0();
                s92Var.T = J;
                return;
            default:
                final kra kraVar = (kra) obj;
                foa foaVar = kraVar.a0;
                vqa vqaVar = kraVar.U;
                iwb iwbVar2 = kraVar.I1;
                long j = kraVar.m1;
                SparseArray[] sparseArrayArr = kraVar.c1;
                e eVar = kraVar.y1;
                if (b2 == 101) {
                    if (!kra.m0(kraVar.getSelectedTab()) && kraVar.getSelectedTab() != 13) {
                        if (kraVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((j1a) arrayList6.get(i8)).a;
                                if (vqaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (bkc.u(X1)) {
                                            str = kh6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = bkc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752039;
                                } else {
                                    i4 = 2131752035;
                                }
                                G = kh6.a0(null, null, i4, str);
                            } else {
                                G = kh6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752040;
                                } else {
                                    i3 = 2131752041;
                                }
                                G2 = kh6.a0(null, null, i3, str);
                            } else {
                                G2 = kh6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            deVar.U = G2;
                            alertDialog$Builder.j(kh6.M0(2131745987, null), new vd() {
                                @Override
                                public final void m(de deVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    kra kraVar2 = kraVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = kraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, kraVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, kh6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            kraVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                kraVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            kraVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (gi3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (gi3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        dk.y(eVar, user, M02, encryptedChat, null, kraVar.f1, null, kraVar.c1, null, 0, 0, null, new jna(kraVar, (byte) 15), null, kraVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (kraVar.o0() && foaVar != null && foaVar.getCurrentList() != null) {
                            eeb currentList = foaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((pa7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751518;
                                } else {
                                    i2 = 2131751522;
                                }
                                String M04 = kh6.M0(i2, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M04;
                                deVar2.U = kh6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(kh6.M0(2131751556, null), new ic8(kraVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), new zma((byte) 1));
                                deVar2.show();
                                deVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((pa7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, iwbVar2, kraVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751447;
                            } else {
                                i = 2131751445;
                            }
                            String M05 = kh6.M0(i, null);
                            de deVar3 = alertDialog$Builder3.a;
                            deVar3.S = M05;
                            deVar3.U = kh6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(kh6.M0(2131751556, null), new vd() {
                                @Override
                                public final void m(de deVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    kra kraVar2 = kraVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = kraVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, kraVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, kh6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            kraVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                kraVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            kraVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(kh6.M0(2131752563, null), new zma((byte) 2));
                            deVar3.show();
                            deVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (kraVar.h1 != null) {
                        xi7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = kraVar.h1;
                        messagesController.getClass();
                        if (xi7.Q2(userFull)) {
                            yl5 yl5Var = kraVar.H1;
                            if (yl5Var != null) {
                                yl5Var.u(kh6.M0(2131750487, null));
                                kraVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (kraVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(kraVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            yl5 yl5Var2 = kraVar.H1;
                            if (yl5Var2 != null) {
                                if (we2.T(M06) && !M06.megagroup) {
                                    M0 = kh6.M0(2131750489, null);
                                } else {
                                    M0 = kh6.M0(2131750488, null);
                                }
                                yl5Var2.u(M0);
                                kraVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (kraVar.g0()) {
                        yl5 yl5Var3 = kraVar.H1;
                        if (yl5Var3 != null) {
                            yl5Var3.u(kh6.M0(2131750490, "ForwardsRestrictedInfoBot"));
                            kraVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    bm3 bm3Var = new bm3(bundle);
                    bm3Var.E2 = new lna(kraVar);
                    eVar.presentFragment(bm3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        pa7 pa7Var = (pa7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = pa7.B0(pa7Var.k);
                        if (gi3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (gi3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", pa7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        kw1 kw1Var = new kw1(bundle2);
                        kw1Var.e8 = pa7Var.f1();
                        long j3 = kraVar.G;
                        if (j3 != 0) {
                            bs4.a(kw1Var, ll7.a(B0, j3));
                            bundle2.putInt("message_id", pa7Var.f1());
                        }
                        eVar.presentFragment(kw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (kraVar.getClosestTab() == 8) {
                        tpa tpaVar = kraVar.f0;
                        if (tpaVar != null && tpaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((pa7) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            kraVar.e1(arrayList10, z16);
                            kraVar.F(false);
                            return;
                        }
                        return;
                    }
                    k1a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((j1a) arrayList11.get(i13)).a;
                        if (vqaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new fa6(33, eVar.getCurrentAccount(), null, kraVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            eqa[] eqaVarArr = kraVar.n0;
                            if (i14 < eqaVarArr.length) {
                                eqa eqaVar = eqaVarArr[i14];
                                if (eqaVar.F == 11) {
                                    eqaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    kraVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
