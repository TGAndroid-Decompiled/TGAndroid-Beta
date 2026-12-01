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
        vhc vhcVar;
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
        rq9 T2;
        uq9 q;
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
                            ibVar.W1 = !ibVar.W1;
                        }
                    } else {
                        ibVar.V1 = !ibVar.V1;
                    }
                } else {
                    ibVar.U1 = !ibVar.U1;
                }
                ibVar.O1.O(true);
                ibVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((uv1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                i51 i51Var = ((j02) obj).h;
                if (i51Var != null) {
                    i51Var.h(b2);
                    return;
                }
                return;
            case 3:
                p06 p06Var = (p06) obj;
                p06Var.R.dismiss();
                int i5 = p06Var.d0;
                if (i5 >= 0) {
                    i61 i61Var = p06Var.e0;
                    int[] iArr = i61Var.c;
                    if (!i61Var.b) {
                        i61Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = wja.q().getInt(nm9.j(i6, "keep_media_type_"), i61.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    wja.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    m06 m06Var = p06Var.f0;
                    if (m06Var != null) {
                        m06Var.a(b2);
                        return;
                    }
                    return;
                }
                m06 m06Var2 = p06Var.f0;
                if (m06Var2 != null) {
                    m06Var2.a(b2);
                    return;
                }
                return;
            case 4:
                l58 l58Var = (l58) obj;
                o48 o48Var = l58Var.E1;
                l58Var.T0 = b2;
                if (b2 == 1) {
                    l58Var.j0 = l58Var.h0;
                } else if (b2 == 4) {
                    l58Var.j0 = l58Var.i0;
                } else if (b2 == 2) {
                    l58Var.j0 = l58Var.f0;
                } else if (b2 == 3) {
                    l58Var.j0 = l58Var.g0;
                } else {
                    l58Var.j0 = l58Var.e0;
                }
                j3a j3aVar = (j3a) view.getTag();
                PhotoViewer.r0().T1(null, l58Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(l58Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, o48Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(l58Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, o48Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(l58Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, o48Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = l58Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(j3aVar), o48Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = l58Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(j3aVar), o48Var);
                    return;
                }
            case 5:
                ar8 ar8Var = ((yq8) obj).b;
                if (ar8Var.r && (vhcVar = ar8Var.f) != null) {
                    vhcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final w82 w82Var = ((nn9) obj).a.a;
                atb atbVar = w82Var.c;
                in9 in9Var = w82Var.K;
                xk0 S2 = in9Var.S2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    in9Var.v3();
                                    return;
                                }
                                return;
                            }
                            if (S2 != null) {
                                TL_iv.PageBlock pageBlock = S2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = w82Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            w82.o0(context, str, new gy1(w82Var, pageblockmath, (byte) 6), atbVar);
                            return;
                        }
                        rq9 rq9Var = in9Var.q4;
                        if (rq9Var == null && (T2 = in9Var.T2()) != null && T2.getModel() != null) {
                            View findFocus = in9Var.findFocus();
                            if ((findFocus instanceof xk9) && (q = T2.q((xk9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                in9Var.h2(T2);
                                if (T2.I.add(pagetablecell)) {
                                    T2.w.invalidate();
                                    T2.v();
                                }
                                rq9Var = T2;
                            }
                        }
                        if (rq9Var != null && rq9Var.getModel() != null && !rq9Var.I.isEmpty()) {
                            in9Var.N4(rq9Var);
                            return;
                        } else {
                            in9Var.T1(er9.t(2, 2));
                            return;
                        }
                    }
                    hx5 hx5Var = w82Var.T;
                    if (hx5Var != null) {
                        hx5Var.v();
                    }
                    final hx5 I = hx5.I(w82Var, atbVar, view);
                    I.b0 = true;
                    if (S2 != null && S2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, ue6.M0(2131753984, null), new h82(w82Var, S2, (byte) 1));
                    if (S2 != null && S2.b() && !S2.a() && !S2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, ue6.M0(2131753991, null), new h82(w82Var, S2, (byte) 2));
                    if (S2 != null && S2.b() && !S2.a() && S2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, ue6.M0(2131753988, null), new h82(w82Var, S2, (byte) 3));
                    if (S2 != null && S2.b() && S2.a() && !S2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, ue6.M0(2131753986, null), new h82(w82Var, S2, (byte) 4));
                    if (S2 != null && (S2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, ue6.M0(2131753972, null), new o82(in9Var, (byte) 1));
                    boolean n2 = in9Var.n2();
                    boolean q2 = in9Var.q2();
                    if (n2 || q2) {
                        I.k();
                        if (n2) {
                            I.b(2131231572, ue6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    hx5 hx5Var2 = I;
                                    w82 w82Var2 = w82Var;
                                    switch (b3) {
                                        case 0:
                                            w82Var2.K.t3(false);
                                            hx5Var2.v();
                                            return;
                                        default:
                                            w82Var2.K.t3(true);
                                            hx5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (q2) {
                            I.b(2131231573, ue6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    hx5 hx5Var2 = I;
                                    w82 w82Var2 = w82Var;
                                    switch (b3) {
                                        case 0:
                                            w82Var2.K.t3(false);
                                            hx5Var2.v();
                                            return;
                                        default:
                                            w82Var2.K.t3(true);
                                            hx5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.f0 = true;
                    I.c0();
                    w82Var.T = I;
                    return;
                }
                int i7 = w82Var.J;
                hx5 hx5Var2 = w82Var.T;
                if (hx5Var2 != null) {
                    hx5Var2.v();
                }
                hx5 J = hx5.J(w82Var, atbVar, view, true);
                J.b0 = true;
                hx5 M = J.M();
                if (!fg7.s1(i7).D4() && !dgc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, ue6.M0(2131753741, null), new jo1(J, (byte) 1), false);
                M.k();
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading1(), 2131231565, ue6.M0(2131754015, null), wja.S0 + 2, J);
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading2(), 2131231566, ue6.M0(2131754014, null), wja.S0 + 1, J);
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading3(), 2131231567, ue6.M0(2131754013, null), wja.S0, J);
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading4(), 2131231568, ue6.M0(2131754012, null), wja.S0 - 1, J);
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading5(), 2131231569, ue6.M0(2131754011, null), wja.S0 - 2, J);
                w82Var.d0(M, S2, new TL_iv.pageBlockHeading6(), 2131231570, ue6.M0(2131754010, null), wja.S0 - 3, J);
                if (S2 != null && in9.E3(S2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                pl9 pl9Var = new pl9(w82Var.getContext(), 2131231565);
                pl9Var.a(z);
                J.i(z2, 0, pl9Var, ue6.M0(2131754016, null), new m10(J, M, (byte) 5));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, ue6.M0(2131753973, null), new h82(w82Var, S2, (byte) 5));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, ue6.M0(2131753981, null), new h82(w82Var, S2, (byte) 6));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                pl9 pl9Var2 = new pl9(w82Var.getContext(), 2131231586);
                pl9Var2.a(z);
                J.i(z5, 0, pl9Var2, ue6.M0(2131753982, null), new h82(w82Var, S2, (byte) 7));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, ue6.M0(2131754040, null), new h82(w82Var, S2, (byte) 8));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                pl9 pl9Var3 = new pl9(w82Var.getContext(), 2131231561);
                pl9Var3.a(z);
                J.i(z7, 0, pl9Var3, ue6.M0(2131754017, null), new h82(w82Var, S2, (byte) 9));
                J.c0();
                w82Var.T = J;
                return;
            default:
                final foa foaVar = (foa) obj;
                bla blaVar = foaVar.a0;
                qna qnaVar = foaVar.U;
                atb atbVar2 = foaVar.I1;
                long j = foaVar.m1;
                SparseArray[] sparseArrayArr = foaVar.c1;
                e eVar = foaVar.y1;
                if (b2 == 101) {
                    if (!foa.j0(foaVar.getSelectedTab()) && foaVar.getSelectedTab() != 13) {
                        if (foaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((gy9) arrayList6.get(i8)).a;
                                if (qnaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (rgc.u(X1)) {
                                            str = ue6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = rgc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752038;
                                } else {
                                    i4 = 2131752034;
                                }
                                G = ue6.a0(null, null, i4, str);
                            } else {
                                G = ue6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752039;
                                } else {
                                    i3 = 2131752040;
                                }
                                G2 = ue6.a0(null, null, i3, str);
                            } else {
                                G2 = ue6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            hdVar.U = G2;
                            alertDialog$Builder.j(ue6.M0(2131746038, null), new ed() {
                                @Override
                                public final void r(hd hdVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    foa foaVar2 = foaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = foaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, foaVar2.m1);
                                            p31.b0(eVar2).Q(2131624052, 36, ue6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            foaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                foaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            foaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                            eVar.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (bh3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (bh3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        ij.y(eVar, user, M02, encryptedChat, null, foaVar.f1, null, foaVar.c1, null, 0, 0, null, new fka(foaVar, (byte) 13), null, foaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (foaVar.l0() && blaVar != null && blaVar.getCurrentList() != null) {
                            rab currentList = blaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((z77) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751517;
                                } else {
                                    i2 = 2131751521;
                                }
                                String M04 = ue6.M0(i2, null);
                                hd hdVar2 = alertDialog$Builder2.a;
                                hdVar2.S = M04;
                                hdVar2.U = ue6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ue6.M0(2131751555, null), new y88(foaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), new ew9((byte) 28));
                                hdVar2.show();
                                hdVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((z77) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, atbVar2, foaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751446;
                            } else {
                                i = 2131751444;
                            }
                            String M05 = ue6.M0(i, null);
                            hd hdVar3 = alertDialog$Builder3.a;
                            hdVar3.S = M05;
                            hdVar3.U = ue6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(ue6.M0(2131751555, null), new ed() {
                                @Override
                                public final void r(hd hdVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    foa foaVar2 = foaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = foaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, foaVar2.m1);
                                            p31.b0(eVar2).Q(2131624052, 36, ue6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            foaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                foaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            foaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(ue6.M0(2131752562, null), new ew9((byte) 29));
                            hdVar3.show();
                            hdVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (foaVar.h1 != null) {
                        fg7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = foaVar.h1;
                        messagesController.getClass();
                        if (fg7.Q2(userFull)) {
                            kj5 kj5Var = foaVar.H1;
                            if (kj5Var != null) {
                                kj5Var.u(ue6.M0(2131750486, null));
                                foaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (foaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(foaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            kj5 kj5Var2 = foaVar.H1;
                            if (kj5Var2 != null) {
                                if (ae2.T(M06) && !M06.megagroup) {
                                    M0 = ue6.M0(2131750488, null);
                                } else {
                                    M0 = ue6.M0(2131750487, null);
                                }
                                kj5Var2.u(M0);
                                foaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (foaVar.e0()) {
                        kj5 kj5Var3 = foaVar.H1;
                        if (kj5Var3 != null) {
                            kj5Var3.u(ue6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            foaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    yk3 yk3Var = new yk3(bundle);
                    yk3Var.E2 = new gka(foaVar);
                    eVar.presentFragment(yk3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        z77 z77Var = (z77) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = z77.B0(z77Var.k);
                        if (bh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (bh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", z77Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        ov1 ov1Var = new ov1(bundle2);
                        ov1Var.e8 = z77Var.e1();
                        long j3 = foaVar.G;
                        if (j3 != 0) {
                            qq4.a(ov1Var, ui7.a(B0, j3));
                            bundle2.putInt("message_id", z77Var.e1());
                        }
                        eVar.presentFragment(ov1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (foaVar.getClosestTab() == 8) {
                        oma omaVar = foaVar.f0;
                        if (omaVar != null && omaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((z77) sparseArrayArr[0].valueAt(i12)).e1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            foaVar.a1(arrayList10, z16);
                            foaVar.E(false);
                            return;
                        }
                        return;
                    }
                    hy9 F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((gy9) arrayList11.get(i13)).a;
                        if (qnaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new o76(33, eVar.getCurrentAccount(), null, foaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            zma[] zmaVarArr = foaVar.n0;
                            if (i14 < zmaVarArr.length) {
                                zma zmaVar = zmaVarArr[i14];
                                if (zmaVar.F == 11) {
                                    zmaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    foaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
