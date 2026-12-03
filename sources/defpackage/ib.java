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
        qic qicVar;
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
        hr9 U2;
        kr9 q;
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
                View.OnClickListener onClickListener = ((iw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                v51 v51Var = ((x02) obj).h;
                if (v51Var != null) {
                    v51Var.h(b2);
                    return;
                }
                return;
            case 3:
                l16 l16Var = (l16) obj;
                l16Var.R.dismiss();
                int i5 = l16Var.d0;
                if (i5 >= 0) {
                    v61 v61Var = l16Var.e0;
                    int[] iArr = v61Var.c;
                    if (!v61Var.b) {
                        v61Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = mka.q().getInt(ep9.j(i6, "keep_media_type_"), v61.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    mka.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    i16 i16Var = l16Var.f0;
                    if (i16Var != null) {
                        i16Var.a(b2);
                        return;
                    }
                    return;
                }
                i16 i16Var2 = l16Var.f0;
                if (i16Var2 != null) {
                    i16Var2.a(b2);
                    return;
                }
                return;
            case 4:
                b68 b68Var = (b68) obj;
                e58 e58Var = b68Var.E1;
                b68Var.T0 = b2;
                if (b2 == 1) {
                    b68Var.j0 = b68Var.h0;
                } else if (b2 == 4) {
                    b68Var.j0 = b68Var.i0;
                } else if (b2 == 2) {
                    b68Var.j0 = b68Var.f0;
                } else if (b2 == 3) {
                    b68Var.j0 = b68Var.g0;
                } else {
                    b68Var.j0 = b68Var.e0;
                }
                z3a z3aVar = (z3a) view.getTag();
                PhotoViewer.r0().T1(null, b68Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b68Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, e58Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(b68Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, e58Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(b68Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, e58Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = b68Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(z3aVar), e58Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = b68Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(z3aVar), e58Var);
                    return;
                }
            case 5:
                pr8 pr8Var = ((nr8) obj).b;
                if (pr8Var.r && (qicVar = pr8Var.f) != null) {
                    qicVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final k92 k92Var = ((co9) obj).a.a;
                stb stbVar = k92Var.c;
                xn9 xn9Var = k92Var.K;
                kl0 T2 = xn9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    xn9Var.w3();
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
                            Context context = k92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            k92.o0(context, str, new uy1(k92Var, pageblockmath, (byte) 6), stbVar);
                            return;
                        }
                        hr9 hr9Var = xn9Var.q4;
                        if (hr9Var == null && (U2 = xn9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = xn9Var.findFocus();
                            if ((findFocus instanceof nl9) && (q = U2.q((nl9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                xn9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                hr9Var = U2;
                            }
                        }
                        if (hr9Var != null && hr9Var.getModel() != null && !hr9Var.I.isEmpty()) {
                            xn9Var.O4(hr9Var);
                            return;
                        } else {
                            xn9Var.U1(ur9.t(2, 2));
                            return;
                        }
                    }
                    dy5 dy5Var = k92Var.T;
                    if (dy5Var != null) {
                        dy5Var.v();
                    }
                    final dy5 I = dy5.I(k92Var, stbVar, view);
                    I.b0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, qf6.M0(2131753984, null), new v82(k92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, qf6.M0(2131753991, null), new v82(k92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, qf6.M0(2131753988, null), new v82(k92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, qf6.M0(2131753986, null), new v82(k92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, qf6.M0(2131753972, null), new c92(xn9Var, (byte) 1));
                    boolean o2 = xn9Var.o2();
                    boolean r2 = xn9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, qf6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    dy5 dy5Var2 = I;
                                    k92 k92Var2 = k92Var;
                                    switch (b3) {
                                        case 0:
                                            k92Var2.K.u3(false);
                                            dy5Var2.v();
                                            return;
                                        default:
                                            k92Var2.K.u3(true);
                                            dy5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, qf6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    dy5 dy5Var2 = I;
                                    k92 k92Var2 = k92Var;
                                    switch (b3) {
                                        case 0:
                                            k92Var2.K.u3(false);
                                            dy5Var2.v();
                                            return;
                                        default:
                                            k92Var2.K.u3(true);
                                            dy5Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.f0 = true;
                    I.c0();
                    k92Var.T = I;
                    return;
                }
                int i7 = k92Var.J;
                dy5 dy5Var2 = k92Var.T;
                if (dy5Var2 != null) {
                    dy5Var2.v();
                }
                dy5 J = dy5.J(k92Var, stbVar, view, true);
                J.b0 = true;
                dy5 M = J.M();
                if (!ah7.s1(i7).E4() && !ygc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, qf6.M0(2131753741, null), new jo1(J, (byte) 1), false);
                M.k();
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, qf6.M0(2131754015, null), mka.R0 + 2, J);
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, qf6.M0(2131754014, null), mka.R0 + 1, J);
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, qf6.M0(2131754013, null), mka.R0, J);
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, qf6.M0(2131754012, null), mka.R0 - 1, J);
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, qf6.M0(2131754011, null), mka.R0 - 2, J);
                k92Var.d0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, qf6.M0(2131754010, null), mka.R0 - 3, J);
                if (T2 != null && xn9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fm9 fm9Var = new fm9(k92Var.getContext(), 2131231565);
                fm9Var.a(z);
                J.i(z2, 0, fm9Var, qf6.M0(2131754016, null), new a20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, qf6.M0(2131753973, null), new v82(k92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, qf6.M0(2131753981, null), new v82(k92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                fm9 fm9Var2 = new fm9(k92Var.getContext(), 2131231586);
                fm9Var2.a(z);
                J.i(z5, 0, fm9Var2, qf6.M0(2131753982, null), new v82(k92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, qf6.M0(2131754040, null), new v82(k92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                fm9 fm9Var3 = new fm9(k92Var.getContext(), 2131231561);
                fm9Var3.a(z);
                J.i(z7, 0, fm9Var3, qf6.M0(2131754017, null), new v82(k92Var, T2, (byte) 9));
                J.c0();
                k92Var.T = J;
                return;
            default:
                final uoa uoaVar = (uoa) obj;
                rla rlaVar = uoaVar.a0;
                foa foaVar = uoaVar.U;
                stb stbVar2 = uoaVar.I1;
                long j = uoaVar.m1;
                SparseArray[] sparseArrayArr = uoaVar.c1;
                e eVar = uoaVar.y1;
                if (b2 == 101) {
                    if (!uoa.m0(uoaVar.getSelectedTab()) && uoaVar.getSelectedTab() != 13) {
                        if (uoaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((wy9) arrayList6.get(i8)).a;
                                if (foaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (mhc.u(X1)) {
                                            str = qf6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = mhc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752038;
                                } else {
                                    i4 = 2131752034;
                                }
                                G = qf6.a0(null, null, i4, str);
                            } else {
                                G = qf6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752039;
                                } else {
                                    i3 = 2131752040;
                                }
                                G2 = qf6.a0(null, null, i3, str);
                            } else {
                                G2 = qf6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            qdVar.U = G2;
                            alertDialog$Builder.j(qf6.M0(2131746035, null), new nd() {
                                @Override
                                public final void n(qd qdVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    uoa uoaVar2 = uoaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = uoaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, uoaVar2.m1);
                                            c41.b0(eVar2).Q(2131624052, 36, qf6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            uoaVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                uoaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            uoaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                            eVar.showDialog(qdVar);
                            TextView textView = (TextView) qdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (vh3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (vh3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        rj.y(eVar, user, M02, encryptedChat, null, uoaVar.f1, null, uoaVar.c1, null, 0, 0, null, new vka(uoaVar, (byte) 13), null, uoaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (uoaVar.o0() && rlaVar != null && rlaVar.getCurrentList() != null) {
                            kbb currentList = rlaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((u87) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751517;
                                } else {
                                    i2 = 2131751521;
                                }
                                String M04 = qf6.M0(i2, null);
                                qd qdVar2 = alertDialog$Builder2.a;
                                qdVar2.S = M04;
                                qdVar2.U = qf6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(qf6.M0(2131751555, null), new o98(uoaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(qf6.M0(2131752562, null), new dx9((byte) 27));
                                qdVar2.show();
                                qdVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((u87) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, stbVar2, uoaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751446;
                            } else {
                                i = 2131751444;
                            }
                            String M05 = qf6.M0(i, null);
                            qd qdVar3 = alertDialog$Builder3.a;
                            qdVar3.S = M05;
                            qdVar3.U = qf6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(qf6.M0(2131751555, null), new nd() {
                                @Override
                                public final void n(qd qdVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    uoa uoaVar2 = uoaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = uoaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, uoaVar2.m1);
                                            c41.b0(eVar2).Q(2131624052, 36, qf6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            uoaVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                uoaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            uoaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(qf6.M0(2131752562, null), new dx9((byte) 28));
                            qdVar3.show();
                            qdVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (uoaVar.h1 != null) {
                        ah7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = uoaVar.h1;
                        messagesController.getClass();
                        if (ah7.Q2(userFull)) {
                            gk5 gk5Var = uoaVar.H1;
                            if (gk5Var != null) {
                                gk5Var.u(qf6.M0(2131750486, null));
                                uoaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (uoaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(uoaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            gk5 gk5Var2 = uoaVar.H1;
                            if (gk5Var2 != null) {
                                if (oe2.T(M06) && !M06.megagroup) {
                                    M0 = qf6.M0(2131750488, null);
                                } else {
                                    M0 = qf6.M0(2131750487, null);
                                }
                                gk5Var2.u(M0);
                                uoaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (uoaVar.g0()) {
                        gk5 gk5Var3 = uoaVar.H1;
                        if (gk5Var3 != null) {
                            gk5Var3.u(qf6.M0(2131750489, "ForwardsRestrictedInfoBot"));
                            uoaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    sl3 sl3Var = new sl3(bundle);
                    sl3Var.E2 = new wka(uoaVar);
                    eVar.presentFragment(sl3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        u87 u87Var = (u87) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = u87.B0(u87Var.k);
                        if (vh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (vh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", u87Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        cw1 cw1Var = new cw1(bundle2);
                        cw1Var.e8 = u87Var.f1();
                        long j3 = uoaVar.G;
                        if (j3 != 0) {
                            lr4.a(cw1Var, oj7.a(B0, j3));
                            bundle2.putInt("message_id", u87Var.f1());
                        }
                        eVar.presentFragment(cw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (uoaVar.getClosestTab() == 8) {
                        ena enaVar = uoaVar.f0;
                        if (enaVar != null && enaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((u87) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            uoaVar.e1(arrayList10, z16);
                            uoaVar.F(false);
                            return;
                        }
                        return;
                    }
                    xy9 F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((wy9) arrayList11.get(i13)).a;
                        if (foaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new k86(33, eVar.getCurrentAccount(), null, uoaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            pna[] pnaVarArr = uoaVar.n0;
                            if (i14 < pnaVarArr.length) {
                                pna pnaVar = pnaVarArr[i14];
                                if (pnaVar.F == 11) {
                                    pnaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    uoaVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
