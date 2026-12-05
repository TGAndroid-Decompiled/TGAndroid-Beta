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
public final class ib implements View.OnClickListener {
    public final byte a;
    public final byte b;
    public final Object c;

    public ib(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override
    public final void onClick(View view) {
        fkc fkcVar;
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
        ls9 T2;
        os9 q;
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
                jb jbVar = (jb) obj;
                if (b2 != 0) {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            jbVar.W1 = !jbVar.W1;
                        }
                    } else {
                        jbVar.V1 = !jbVar.V1;
                    }
                } else {
                    jbVar.U1 = !jbVar.U1;
                }
                jbVar.O1.O(true);
                jbVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((hw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                v51 v51Var = ((w02) obj).h;
                if (v51Var != null) {
                    v51Var.h(b2);
                    return;
                }
                return;
            case 3:
                u16 u16Var = (u16) obj;
                u16Var.R.dismiss();
                int i5 = u16Var.d0;
                if (i5 >= 0) {
                    v61 v61Var = u16Var.e0;
                    int[] iArr = v61Var.c;
                    if (!v61Var.b) {
                        v61Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = tla.q().getInt(io9.j(i6, "keep_media_type_"), v61.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    tla.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    r16 r16Var = u16Var.f0;
                    if (r16Var != null) {
                        r16Var.a(b2);
                        return;
                    }
                    return;
                }
                r16 r16Var2 = u16Var.f0;
                if (r16Var2 != null) {
                    r16Var2.a(b2);
                    return;
                }
                return;
            case 4:
                k78 k78Var = (k78) obj;
                o68 o68Var = k78Var.E1;
                k78Var.T0 = b2;
                if (b2 == 1) {
                    k78Var.j0 = k78Var.h0;
                } else if (b2 == 4) {
                    k78Var.j0 = k78Var.i0;
                } else if (b2 == 2) {
                    k78Var.j0 = k78Var.f0;
                } else if (b2 == 3) {
                    k78Var.j0 = k78Var.g0;
                } else {
                    k78Var.j0 = k78Var.e0;
                }
                h5a h5aVar = (h5a) view.getTag();
                PhotoViewer.r0().T1(null, k78Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(k78Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, o68Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(k78Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, o68Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(k78Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, o68Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = k78Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(h5aVar), o68Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = k78Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(h5aVar), o68Var);
                    return;
                }
            case 5:
                ys8 ys8Var = ((ws8) obj).b;
                if (ys8Var.r && (fkcVar = ys8Var.f) != null) {
                    fkcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final j92 j92Var = ((ip9) obj).a.a;
                hvb hvbVar = j92Var.c;
                dp9 dp9Var = j92Var.K;
                kl0 S2 = dp9Var.S2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    dp9Var.v3();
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
                            Context context = j92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            j92.o0(context, str, new ty1(j92Var, pageblockmath, (byte) 6), hvbVar);
                            return;
                        }
                        ls9 ls9Var = dp9Var.q4;
                        if (ls9Var == null && (T2 = dp9Var.T2()) != null && T2.getModel() != null) {
                            View findFocus = dp9Var.findFocus();
                            if ((findFocus instanceof tm9) && (q = T2.q((tm9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                dp9Var.h2(T2);
                                if (T2.I.add(pagetablecell)) {
                                    T2.w.invalidate();
                                    T2.v();
                                }
                                ls9Var = T2;
                            }
                        }
                        if (ls9Var != null && ls9Var.getModel() != null && !ls9Var.I.isEmpty()) {
                            dp9Var.N4(ls9Var);
                            return;
                        } else {
                            dp9Var.T1(zs9.t(2, 2));
                            return;
                        }
                    }
                    ny5 ny5Var = j92Var.T;
                    if (ny5Var != null) {
                        ny5Var.v();
                    }
                    final ny5 I = ny5.I(j92Var, hvbVar, view);
                    I.g0 = true;
                    if (S2 != null && S2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, ag6.M0(2131753984, null), new u82(j92Var, S2, (byte) 1));
                    if (S2 != null && S2.b() && !S2.a() && !S2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, ag6.M0(2131753991, null), new u82(j92Var, S2, (byte) 2));
                    if (S2 != null && S2.b() && !S2.a() && S2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, ag6.M0(2131753988, null), new u82(j92Var, S2, (byte) 3));
                    if (S2 != null && S2.b() && S2.a() && !S2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, ag6.M0(2131753986, null), new u82(j92Var, S2, (byte) 4));
                    if (S2 != null && (S2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, ag6.M0(2131753972, null), new b92(dp9Var, (byte) 1));
                    boolean n2 = dp9Var.n2();
                    boolean q2 = dp9Var.q2();
                    if (n2 || q2) {
                        I.k();
                        if (n2) {
                            I.b(2131231572, ag6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    ny5 ny5Var2 = I;
                                    j92 j92Var2 = j92Var;
                                    switch (b3) {
                                        case 0:
                                            j92Var2.K.t3(false);
                                            ny5Var2.v();
                                            return;
                                        default:
                                            j92Var2.K.t3(true);
                                            ny5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (q2) {
                            I.b(2131231573, ag6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    ny5 ny5Var2 = I;
                                    j92 j92Var2 = j92Var;
                                    switch (b3) {
                                        case 0:
                                            j92Var2.K.t3(false);
                                            ny5Var2.v();
                                            return;
                                        default:
                                            j92Var2.K.t3(true);
                                            ny5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.k0 = true;
                    I.c0();
                    j92Var.T = I;
                    return;
                }
                int i7 = j92Var.J;
                ny5 ny5Var2 = j92Var.T;
                if (ny5Var2 != null) {
                    ny5Var2.v();
                }
                ny5 J = ny5.J(j92Var, hvbVar, view, true);
                J.g0 = true;
                ny5 M = J.M();
                if (!kh7.s1(i7).E4() && !nic.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, ag6.M0(2131753741, null), new oo1(J, (byte) 1), false);
                M.k();
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading1(), 2131231565, ag6.M0(2131754015, null), tla.R0 + 2, J);
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading2(), 2131231566, ag6.M0(2131754014, null), tla.R0 + 1, J);
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading3(), 2131231567, ag6.M0(2131754013, null), tla.R0, J);
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading4(), 2131231568, ag6.M0(2131754012, null), tla.R0 - 1, J);
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading5(), 2131231569, ag6.M0(2131754011, null), tla.R0 - 2, J);
                j92Var.d0(M, S2, new TL_iv.pageBlockHeading6(), 2131231570, ag6.M0(2131754010, null), tla.R0 - 3, J);
                if (S2 != null && dp9.E3(S2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ln9 ln9Var = new ln9(j92Var.getContext(), 2131231565);
                ln9Var.a(z);
                J.i(z2, 0, ln9Var, ag6.M0(2131754016, null), new a20(J, M, (byte) 5));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, ag6.M0(2131753973, null), new u82(j92Var, S2, (byte) 5));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, ag6.M0(2131753981, null), new u82(j92Var, S2, (byte) 6));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ln9 ln9Var2 = new ln9(j92Var.getContext(), 2131231586);
                ln9Var2.a(z);
                J.i(z5, 0, ln9Var2, ag6.M0(2131753982, null), new u82(j92Var, S2, (byte) 7));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, ag6.M0(2131754040, null), new u82(j92Var, S2, (byte) 8));
                if (S2 != null && (S2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                ln9 ln9Var3 = new ln9(j92Var.getContext(), 2131231561);
                ln9Var3.a(z);
                J.i(z7, 0, ln9Var3, ag6.M0(2131754017, null), new u82(j92Var, S2, (byte) 9));
                J.c0();
                j92Var.T = J;
                return;
            default:
                final bqa bqaVar = (bqa) obj;
                zma zmaVar = bqaVar.a0;
                mpa mpaVar = bqaVar.U;
                hvb hvbVar2 = bqaVar.I1;
                long j = bqaVar.m1;
                SparseArray[] sparseArrayArr = bqaVar.c1;
                e eVar = bqaVar.y1;
                if (b2 == 101) {
                    if (!bqa.m0(bqaVar.getSelectedTab()) && bqaVar.getSelectedTab() != 13) {
                        if (bqaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((d0a) arrayList6.get(i8)).a;
                                if (mpaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (bjc.u(X1)) {
                                            str = ag6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = bjc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752038;
                                } else {
                                    i4 = 2131752034;
                                }
                                G = ag6.a0(null, null, i4, str);
                            } else {
                                G = ag6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752039;
                                } else {
                                    i3 = 2131752040;
                                }
                                G2 = ag6.a0(null, null, i3, str);
                            } else {
                                G2 = ag6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            qdVar.U = G2;
                            alertDialog$Builder.j(ag6.M0(2131745995, null), new nd() {
                                @Override
                                public final void n(qd qdVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    bqa bqaVar2 = bqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = bqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, bqaVar2.m1);
                                            c41.b0(eVar2).Q(2131624052, 36, ag6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            bqaVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                bqaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            bqaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                            eVar.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                jwb.X(textView, lvb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (uh3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (uh3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        rj.y(eVar, user, M02, encryptedChat, null, bqaVar.f1, null, bqaVar.c1, null, 0, 0, null, new cma(bqaVar, (byte) 13), null, bqaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (bqaVar.o0() && zmaVar != null && zmaVar.getCurrentList() != null) {
                            zcb currentList = zmaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((e97) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751517;
                                } else {
                                    i2 = 2131751521;
                                }
                                String M04 = ag6.M0(i2, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M04;
                                qdVar2.U = ag6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ag6.M0(2131751555, null), new wa8(bqaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(ag6.M0(2131752562, null), new rla((byte) 2));
                                qdVar2.show();
                                qdVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((e97) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, hvbVar2, bqaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751446;
                            } else {
                                i = 2131751444;
                            }
                            String M05 = ag6.M0(i, null);
                            qd qdVar3 = alertDialog$Builder3.a;
                            qdVar3.S = M05;
                            qdVar3.U = ag6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(ag6.M0(2131751555, null), new nd() {
                                @Override
                                public final void n(qd qdVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    bqa bqaVar2 = bqaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = bqaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, bqaVar2.m1);
                                            c41.b0(eVar2).Q(2131624052, 36, ag6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            bqaVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                bqaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            bqaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(ag6.M0(2131752562, null), new rla((byte) 3));
                            qdVar3.show();
                            qdVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (bqaVar.h1 != null) {
                        kh7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = bqaVar.h1;
                        messagesController.getClass();
                        if (kh7.Q2(userFull)) {
                            ok5 ok5Var = bqaVar.H1;
                            if (ok5Var != null) {
                                ok5Var.u(ag6.M0(2131750486, null));
                                bqaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (bqaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(bqaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            ok5 ok5Var2 = bqaVar.H1;
                            if (ok5Var2 != null) {
                                if (ne2.T(M06) && !M06.megagroup) {
                                    M0 = ag6.M0(2131750488, null);
                                } else {
                                    M0 = ag6.M0(2131750487, null);
                                }
                                ok5Var2.u(M0);
                                bqaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (bqaVar.g0()) {
                        ok5 ok5Var3 = bqaVar.H1;
                        if (ok5Var3 != null) {
                            ok5Var3.u(ag6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            bqaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new dma(bqaVar);
                    eVar.presentFragment(rl3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        e97 e97Var = (e97) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = e97.B0(e97Var.k);
                        if (uh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (uh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", e97Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        bw1 bw1Var = new bw1(bundle2);
                        bw1Var.e8 = e97Var.f1();
                        long j3 = bqaVar.G;
                        if (j3 != 0) {
                            tr4.a(bw1Var, zj7.a(B0, j3));
                            bundle2.putInt("message_id", e97Var.f1());
                        }
                        eVar.presentFragment(bw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (bqaVar.getClosestTab() == 8) {
                        moa moaVar = bqaVar.f0;
                        if (moaVar != null && moaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((e97) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            bqaVar.e1(arrayList10, z16);
                            bqaVar.F(false);
                            return;
                        }
                        return;
                    }
                    e0a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((d0a) arrayList11.get(i13)).a;
                        if (mpaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new u86(33, eVar.getCurrentAccount(), null, bqaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            xoa[] xoaVarArr = bqaVar.n0;
                            if (i14 < xoaVarArr.length) {
                                xoa xoaVar = xoaVarArr[i14];
                                if (xoaVar.F == 11) {
                                    xoaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    bqaVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
