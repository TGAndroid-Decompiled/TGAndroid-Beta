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
        ngc ngcVar;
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
        np9 Q2;
        qp9 q;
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
                            jbVar.a2 = !jbVar.a2;
                        }
                    } else {
                        jbVar.Z1 = !jbVar.Z1;
                    }
                } else {
                    jbVar.Y1 = !jbVar.Y1;
                }
                jbVar.S1.O(true);
                jbVar.E0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((iv1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                x41 x41Var = ((yz1) obj).h;
                if (x41Var != null) {
                    x41Var.h(b2);
                    return;
                }
                return;
            case 3:
                sz5 sz5Var = (sz5) obj;
                sz5Var.R.dismiss();
                int i5 = sz5Var.d0;
                if (i5 >= 0) {
                    x51 x51Var = sz5Var.e0;
                    int[] iArr = x51Var.c;
                    if (!x51Var.b) {
                        x51Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = qia.q().getInt(jl9.j(i6, "keep_media_type_"), x51.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    qia.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    pz5 pz5Var = sz5Var.f0;
                    if (pz5Var != null) {
                        pz5Var.a(b2);
                        return;
                    }
                    return;
                }
                pz5 pz5Var2 = sz5Var.f0;
                if (pz5Var2 != null) {
                    pz5Var2.a(b2);
                    return;
                }
                return;
            case 4:
                g48 g48Var = (g48) obj;
                k38 k38Var = g48Var.E1;
                g48Var.T0 = b2;
                if (b2 == 1) {
                    g48Var.j0 = g48Var.h0;
                } else if (b2 == 4) {
                    g48Var.j0 = g48Var.i0;
                } else if (b2 == 2) {
                    g48Var.j0 = g48Var.f0;
                } else if (b2 == 3) {
                    g48Var.j0 = g48Var.g0;
                } else {
                    g48Var.j0 = g48Var.e0;
                }
                g2a g2aVar = (g2a) view.getTag();
                PhotoViewer.r0().T1(null, g48Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(g48Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, k38Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(g48Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, k38Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(g48Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, k38Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = g48Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(g2aVar), k38Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = g48Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(g2aVar), k38Var);
                    return;
                }
            case 5:
                vp8 vp8Var = ((tp8) obj).b;
                if (vp8Var.r && (ngcVar = vp8Var.f) != null) {
                    ngcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final c82 c82Var = ((jm9) obj).a.a;
                trb trbVar = c82Var.a;
                em9 em9Var = c82Var.r;
                mk0 P2 = em9Var.P2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    em9Var.s3();
                                    return;
                                }
                                return;
                            }
                            if (P2 != null) {
                                TL_iv.PageBlock pageBlock = P2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = c82Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            c82.W(context, str, new ux1(c82Var, pageblockmath, (byte) 6), trbVar);
                            return;
                        }
                        np9 np9Var = em9Var.q4;
                        if (np9Var == null && (Q2 = em9Var.Q2()) != null && Q2.getModel() != null) {
                            View findFocus = em9Var.findFocus();
                            if ((findFocus instanceof tj9) && (q = Q2.q((tj9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                em9Var.e2(Q2);
                                if (Q2.I.add(pagetablecell)) {
                                    Q2.w.invalidate();
                                    Q2.v();
                                }
                                np9Var = Q2;
                            }
                        }
                        if (np9Var != null && np9Var.getModel() != null && !np9Var.I.isEmpty()) {
                            em9Var.K4(np9Var);
                            return;
                        } else {
                            em9Var.Q1(aq9.t(2, 2));
                            return;
                        }
                    }
                    jw5 jw5Var = c82Var.I;
                    if (jw5Var != null) {
                        jw5Var.v();
                    }
                    final jw5 I = jw5.I(c82Var, trbVar, view);
                    I.b0 = true;
                    if (P2 != null && P2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, xd6.M0(2131753984, null), new n72(c82Var, P2, (byte) 1));
                    if (P2 != null && P2.b() && !P2.a() && !P2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, xd6.M0(2131753991, null), new n72(c82Var, P2, (byte) 2));
                    if (P2 != null && P2.b() && !P2.a() && P2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, xd6.M0(2131753988, null), new n72(c82Var, P2, (byte) 3));
                    if (P2 != null && P2.b() && P2.a() && !P2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, xd6.M0(2131753986, null), new n72(c82Var, P2, (byte) 4));
                    if (P2 != null && (P2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, xd6.M0(2131753972, null), new t72(em9Var, (byte) 1));
                    boolean k2 = em9Var.k2();
                    boolean n2 = em9Var.n2();
                    if (k2 || n2) {
                        I.k();
                        if (k2) {
                            I.b(2131231572, xd6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    jw5 jw5Var2 = I;
                                    c82 c82Var2 = c82Var;
                                    switch (b3) {
                                        case 0:
                                            c82Var2.r.q3(false);
                                            jw5Var2.v();
                                            return;
                                        default:
                                            c82Var2.r.q3(true);
                                            jw5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (n2) {
                            I.b(2131231573, xd6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    jw5 jw5Var2 = I;
                                    c82 c82Var2 = c82Var;
                                    switch (b3) {
                                        case 0:
                                            c82Var2.r.q3(false);
                                            jw5Var2.v();
                                            return;
                                        default:
                                            c82Var2.r.q3(true);
                                            jw5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.f0 = true;
                    I.c0();
                    c82Var.I = I;
                    return;
                }
                int i7 = c82Var.n;
                jw5 jw5Var2 = c82Var.I;
                if (jw5Var2 != null) {
                    jw5Var2.v();
                }
                jw5 J = jw5.J(c82Var, trbVar, view, true);
                J.b0 = true;
                jw5 M = J.M();
                if (!ef7.s1(i7).D4() && !wec.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, xd6.M0(2131753741, null), new xn1(J, (byte) 1), false);
                M.k();
                c82Var.O(M, P2, new TL_iv.pageBlockHeading1(), 2131231565, xd6.M0(2131754015, null), qia.S0 + 2, J);
                c82Var.O(M, P2, new TL_iv.pageBlockHeading2(), 2131231566, xd6.M0(2131754014, null), qia.S0 + 1, J);
                c82Var.O(M, P2, new TL_iv.pageBlockHeading3(), 2131231567, xd6.M0(2131754013, null), qia.S0, J);
                c82Var.O(M, P2, new TL_iv.pageBlockHeading4(), 2131231568, xd6.M0(2131754012, null), qia.S0 - 1, J);
                c82Var.O(M, P2, new TL_iv.pageBlockHeading5(), 2131231569, xd6.M0(2131754011, null), qia.S0 - 2, J);
                c82Var.O(M, P2, new TL_iv.pageBlockHeading6(), 2131231570, xd6.M0(2131754010, null), qia.S0 - 3, J);
                if (P2 != null && em9.B3(P2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lk9 lk9Var = new lk9(c82Var.getContext(), 2131231565);
                lk9Var.a(z);
                J.i(z2, 0, lk9Var, xd6.M0(2131754016, null), new b10(J, M, (byte) 5));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, xd6.M0(2131753973, null), new n72(c82Var, P2, (byte) 5));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, xd6.M0(2131753981, null), new n72(c82Var, P2, (byte) 6));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                lk9 lk9Var2 = new lk9(c82Var.getContext(), 2131231586);
                lk9Var2.a(z);
                J.i(z5, 0, lk9Var2, xd6.M0(2131753982, null), new n72(c82Var, P2, (byte) 7));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, xd6.M0(2131754040, null), new n72(c82Var, P2, (byte) 8));
                if (P2 != null && (P2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                lk9 lk9Var3 = new lk9(c82Var.getContext(), 2131231561);
                lk9Var3.a(z);
                J.i(z7, 0, lk9Var3, xd6.M0(2131754017, null), new n72(c82Var, P2, (byte) 9));
                J.c0();
                c82Var.I = J;
                return;
            default:
                final yma ymaVar = (yma) obj;
                vja vjaVar = ymaVar.a0;
                jma jmaVar = ymaVar.U;
                trb trbVar2 = ymaVar.I1;
                long j = ymaVar.m1;
                SparseArray[] sparseArrayArr = ymaVar.c1;
                e eVar = ymaVar.y1;
                if (b2 == 101) {
                    if (!yma.j0(ymaVar.getSelectedTab()) && ymaVar.getSelectedTab() != 13) {
                        if (ymaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((dx9) arrayList6.get(i8)).a;
                                if (jmaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (jfc.u(X1)) {
                                            str = xd6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = jfc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752038;
                                } else {
                                    i4 = 2131752034;
                                }
                                G = xd6.a0(null, null, i4, str);
                            } else {
                                G = xd6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            id idVar = alertDialog$Builder.a;
                            idVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752039;
                                } else {
                                    i3 = 2131752040;
                                }
                                G2 = xd6.a0(null, null, i3, str);
                            } else {
                                G2 = xd6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            idVar.U = G2;
                            alertDialog$Builder.j(xd6.M0(2131746040, null), new fd() {
                                @Override
                                public final void u(id idVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    yma ymaVar2 = ymaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ymaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, ymaVar2.m1);
                                            e31.b0(eVar2).Q(2131624052, 36, xd6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            ymaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                ymaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            ymaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            eVar.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (ig3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (ig3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        jj.y(eVar, user, M02, encryptedChat, null, ymaVar.f1, null, ymaVar.c1, null, 0, 0, null, new yia(ymaVar, (byte) 13), null, ymaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (ymaVar.l0() && vjaVar != null && vjaVar.getCurrentList() != null) {
                            m9b currentList = vjaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((a77) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751517;
                                } else {
                                    i2 = 2131751521;
                                }
                                String M04 = xd6.M0(i2, null);
                                id idVar2 = alertDialog$Builder2.a;
                                idVar2.S = M04;
                                idVar2.U = xd6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(xd6.M0(2131751555, null), new u78(ymaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(xd6.M0(2131752562, null), new bv9((byte) 28));
                                idVar2.show();
                                idVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((a77) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, trbVar2, ymaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751446;
                            } else {
                                i = 2131751444;
                            }
                            String M05 = xd6.M0(i, null);
                            id idVar3 = alertDialog$Builder3.a;
                            idVar3.S = M05;
                            idVar3.U = xd6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(xd6.M0(2131751555, null), new fd() {
                                @Override
                                public final void u(id idVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    yma ymaVar2 = ymaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = ymaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, ymaVar2.m1);
                                            e31.b0(eVar2).Q(2131624052, 36, xd6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            ymaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                ymaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            ymaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(xd6.M0(2131752562, null), new bv9((byte) 29));
                            idVar3.show();
                            idVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (ymaVar.h1 != null) {
                        ef7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = ymaVar.h1;
                        messagesController.getClass();
                        if (ef7.Q2(userFull)) {
                            ni5 ni5Var = ymaVar.H1;
                            if (ni5Var != null) {
                                ni5Var.u(xd6.M0(2131750486, null));
                                ymaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (ymaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(ymaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            ni5 ni5Var2 = ymaVar.H1;
                            if (ni5Var2 != null) {
                                if (gd2.T(M06) && !M06.megagroup) {
                                    M0 = xd6.M0(2131750488, null);
                                } else {
                                    M0 = xd6.M0(2131750487, null);
                                }
                                ni5Var2.u(M0);
                                ymaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (ymaVar.e0()) {
                        ni5 ni5Var3 = ymaVar.H1;
                        if (ni5Var3 != null) {
                            ni5Var3.u(xd6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            ymaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    gk3 gk3Var = new gk3(bundle);
                    gk3Var.E2 = new zia(ymaVar);
                    eVar.presentFragment(gk3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        a77 a77Var = (a77) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = a77.B0(a77Var.k);
                        if (ig3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (ig3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", a77Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cv1 cv1Var = new cv1(bundle2);
                        cv1Var.e8 = a77Var.e1();
                        long j3 = ymaVar.G;
                        if (j3 != 0) {
                            up4.a(cv1Var, th7.a(B0, j3));
                            bundle2.putInt("message_id", a77Var.e1());
                        }
                        eVar.presentFragment(cv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (ymaVar.getClosestTab() == 8) {
                        ila ilaVar = ymaVar.f0;
                        if (ilaVar != null && ilaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((a77) sparseArrayArr[0].valueAt(i12)).e1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            ymaVar.a1(arrayList10, z16);
                            ymaVar.E(false);
                            return;
                        }
                        return;
                    }
                    ex9 F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((dx9) arrayList11.get(i13)).a;
                        if (jmaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new s66(33, eVar.getCurrentAccount(), null, ymaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            tla[] tlaVarArr = ymaVar.n0;
                            if (i14 < tlaVarArr.length) {
                                tla tlaVar = tlaVarArr[i14];
                                if (tlaVar.F == 11) {
                                    tlaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    ymaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
