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
        yvc yvcVar;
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
        t1a U2;
        w1a q;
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
                            mbVar.Z1 = !mbVar.Z1;
                        }
                    } else {
                        mbVar.Y1 = !mbVar.Y1;
                    }
                } else {
                    mbVar.X1 = !mbVar.X1;
                }
                mbVar.R1.O(true);
                mbVar.x0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((gx1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                z61 z61Var = ((e22) obj).h;
                if (z61Var != null) {
                    z61Var.e(b2);
                    return;
                }
                return;
            case 3:
                h96 h96Var = (h96) obj;
                h96Var.U.dismiss();
                int i5 = h96Var.g0;
                if (i5 >= 0) {
                    z71 z71Var = h96Var.h0;
                    int[] iArr = z71Var.c;
                    if (!z71Var.b) {
                        z71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = hwa.q().getInt(le9.l(i6, "keep_media_type_"), z71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    hwa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    e96 e96Var = h96Var.i0;
                    if (e96Var != null) {
                        e96Var.a(b2);
                        return;
                    }
                    return;
                }
                e96 e96Var2 = h96Var.i0;
                if (e96Var2 != null) {
                    e96Var2.a(b2);
                    return;
                }
                return;
            case 4:
                lg8 lg8Var = (lg8) obj;
                mf8 mf8Var = lg8Var.H1;
                lg8Var.W0 = b2;
                if (b2 == 1) {
                    lg8Var.m0 = lg8Var.k0;
                } else if (b2 == 4) {
                    lg8Var.m0 = lg8Var.l0;
                } else if (b2 == 2) {
                    lg8Var.m0 = lg8Var.i0;
                } else if (b2 == 3) {
                    lg8Var.m0 = lg8Var.j0;
                } else {
                    lg8Var.m0 = lg8Var.h0;
                }
                dfa dfaVar = (dfa) view.getTag();
                PhotoViewer.q0().T1(null, lg8Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(lg8Var.n1);
                    PhotoViewer.q0().j1(arrayList, 0, mf8Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(lg8Var.p1);
                    PhotoViewer.q0().j1(arrayList2, 0, mf8Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(lg8Var.q1);
                    PhotoViewer.q0().j1(arrayList3, 0, mf8Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = lg8Var.m1;
                    q0.j1(arrayList4, arrayList4.indexOf(dfaVar), mf8Var);
                    return;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = lg8Var.o1;
                    q02.j1(arrayList5, arrayList5.indexOf(dfaVar), mf8Var);
                    return;
                }
            case 5:
                a29 a29Var = ((y19) obj).b;
                if (a29Var.r && (yvcVar = a29Var.f) != null) {
                    yvcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final ta2 ta2Var = ((py9) obj).a.a;
                f6c f6cVar = ta2Var.c;
                ky9 ky9Var = ta2Var.N;
                mm0 T2 = ky9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    ky9Var.w3();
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
                            Context context = ta2Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            ta2.o0(context, str, new py1(ta2Var, pageblockmath, (byte) 7), f6cVar);
                            return;
                        }
                        t1a t1aVar = ky9Var.u4;
                        if (t1aVar == null && (U2 = ky9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = ky9Var.findFocus();
                            if ((findFocus instanceof yv9) && (q = U2.q((yv9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                ky9Var.i2(U2);
                                if (U2.L.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                t1aVar = U2;
                            }
                        }
                        if (t1aVar != null && t1aVar.getModel() != null && !t1aVar.L.isEmpty()) {
                            ky9Var.O4(t1aVar);
                            return;
                        } else {
                            ky9Var.U1(g2a.t(2, 2));
                            return;
                        }
                    }
                    y56 y56Var = ta2Var.W;
                    if (y56Var != null) {
                        y56Var.v();
                    }
                    final y56 I = y56.I(ta2Var, f6cVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, on6.M0(2131753984, null), new ea2(ta2Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231573, null, on6.M0(2131753991, null), new ea2(ta2Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231585, null, on6.M0(2131753988, null), new ea2(ta2Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231606, null, on6.M0(2131753986, null), new ea2(ta2Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231561, null, on6.M0(2131753972, null), new la2(ky9Var, (byte) 1));
                    boolean o2 = ky9Var.o2();
                    boolean r2 = ky9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231574, on6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    y56 y56Var2 = I;
                                    ta2 ta2Var2 = ta2Var;
                                    switch (b3) {
                                        case 0:
                                            ta2Var2.N.u3(false);
                                            y56Var2.v();
                                            return;
                                        default:
                                            ta2Var2.N.u3(true);
                                            y56Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231575, on6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    y56 y56Var2 = I;
                                    ta2 ta2Var2 = ta2Var;
                                    switch (b3) {
                                        case 0:
                                            ta2Var2.N.u3(false);
                                            y56Var2.v();
                                            return;
                                        default:
                                            ta2Var2.N.u3(true);
                                            y56Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    ta2Var.W = I;
                    return;
                }
                int i7 = ta2Var.M;
                y56 y56Var2 = ta2Var.W;
                if (y56Var2 != null) {
                    y56Var2.v();
                }
                y56 J = y56.J(ta2Var, f6cVar, view, true);
                J.h0 = true;
                y56 M = J.M();
                if (!ep7.s1(i7).E4() && !ztc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231248, on6.M0(2131753742, null), new aq1(J, (byte) 1), false);
                M.k();
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading1(), 2131231567, on6.M0(2131754015, null), hwa.S0 + 2, J);
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading2(), 2131231568, on6.M0(2131754014, null), hwa.S0 + 1, J);
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading3(), 2131231569, on6.M0(2131754013, null), hwa.S0, J);
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading4(), 2131231570, on6.M0(2131754012, null), hwa.S0 - 1, J);
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading5(), 2131231571, on6.M0(2131754011, null), hwa.S0 - 2, J);
                ta2Var.d0(M, T2, new TL_iv.pageBlockHeading6(), 2131231572, on6.M0(2131754010, null), hwa.S0 - 3, J);
                if (T2 != null && ky9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rw9 rw9Var = new rw9(ta2Var.getContext(), 2131231567);
                rw9Var.a(z);
                J.i(z2, 0, rw9Var, on6.M0(2131754016, null), new t20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231604, null, on6.M0(2131753973, null), new ea2(ta2Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231589, null, on6.M0(2131753981, null), new ea2(ta2Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                rw9 rw9Var2 = new rw9(ta2Var.getContext(), 2131231588);
                rw9Var2.a(z);
                J.i(z5, 0, rw9Var2, on6.M0(2131753982, null), new ea2(ta2Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231560, null, on6.M0(2131754040, null), new ea2(ta2Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                rw9 rw9Var3 = new rw9(ta2Var.getContext(), 2131231563);
                rw9Var3.a(z);
                J.i(z7, 0, rw9Var3, on6.M0(2131754017, null), new ea2(ta2Var, T2, (byte) 9));
                J.c0();
                ta2Var.W = J;
                return;
            default:
                final m0b m0bVar = (m0b) obj;
                lxa lxaVar = m0bVar.N;
                xza xzaVar = m0bVar.K;
                f6c f6cVar2 = m0bVar.s1;
                long j = m0bVar.a1;
                SparseArray[] sparseArrayArr = m0bVar.Q0;
                e eVar = m0bVar.i1;
                if (b2 == 101) {
                    if (!m0b.l0(m0bVar.getSelectedTab()) && m0bVar.getSelectedTab() != 13) {
                        if (m0bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((baa) arrayList6.get(i8)).a;
                                if (xzaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (muc.u(X1)) {
                                            str = on6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = muc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752040;
                                } else {
                                    i4 = 2131752036;
                                }
                                G = on6.a0(null, null, i4, str);
                            } else {
                                G = on6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752041;
                                } else {
                                    i3 = 2131752042;
                                }
                                G2 = on6.a0(null, null, i3, str);
                            } else {
                                G2 = on6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            eeVar.X = G2;
                            alertDialog$Builder.j(on6.M0(2131745927, null), new wd() {
                                @Override
                                public final void p(ee eeVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    m0b m0bVar2 = m0bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = m0bVar2.i1;
                                            eVar2.getMessagesController().O1().r(arrayList8, m0bVar2.a1);
                                            d51.b0(eVar2).Q(2131624067, 36, on6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            m0bVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                m0bVar2.i1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            m0bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(on6.M0(2131752564, null), null);
                            eVar.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                return;
                            }
                            return;
                        }
                        if (gl3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (gl3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        ek.y(eVar, user, M02, encryptedChat, null, m0bVar.T0, null, m0bVar.Q0, null, 0, 0, null, new pwa(m0bVar, (byte) 15), null, m0bVar.s1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (m0bVar.n0() && lxaVar != null && lxaVar.getCurrentList() != null) {
                            inb currentList = lxaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((ug7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751519;
                                } else {
                                    i2 = 2131751523;
                                }
                                String M04 = on6.M0(i2, null);
                                ee eeVar2 = alertDialog$Builder2.a;
                                eeVar2.V = M04;
                                eeVar2.X = on6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(on6.M0(2131751557, null), new xj8(m0bVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(on6.M0(2131752564, null), new ffa((byte) 9));
                                eeVar2.show();
                                eeVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((ug7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, f6cVar2, m0bVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751448;
                            } else {
                                i = 2131751446;
                            }
                            String M05 = on6.M0(i, null);
                            ee eeVar3 = alertDialog$Builder3.a;
                            eeVar3.V = M05;
                            eeVar3.X = on6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(on6.M0(2131751557, null), new wd() {
                                @Override
                                public final void p(ee eeVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    m0b m0bVar2 = m0bVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = m0bVar2.i1;
                                            eVar2.getMessagesController().O1().r(arrayList82, m0bVar2.a1);
                                            d51.b0(eVar2).Q(2131624067, 36, on6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            m0bVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                m0bVar2.i1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            m0bVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(on6.M0(2131752564, null), new ffa((byte) 10));
                            eeVar3.show();
                            eeVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (m0bVar.V0 != null) {
                        ep7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = m0bVar.V0;
                        messagesController.getClass();
                        if (ep7.Q2(userFull)) {
                            pr5 pr5Var = m0bVar.r1;
                            if (pr5Var != null) {
                                pr5Var.v(on6.M0(2131750488, null));
                                m0bVar.r1.z(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (m0bVar.U0 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(m0bVar.U0.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            pr5 pr5Var2 = m0bVar.r1;
                            if (pr5Var2 != null) {
                                if (dg2.T(M06) && !M06.megagroup) {
                                    M0 = on6.M0(2131750490, null);
                                } else {
                                    M0 = on6.M0(2131750489, null);
                                }
                                pr5Var2.v(M0);
                                m0bVar.r1.z(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (m0bVar.f0()) {
                        pr5 pr5Var3 = m0bVar.r1;
                        if (pr5Var3 != null) {
                            pr5Var3.v(on6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            m0bVar.r1.z(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    bp3 bp3Var = new bp3(bundle);
                    bp3Var.H2 = new rwa(m0bVar);
                    eVar.presentFragment(bp3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        ug7 ug7Var = (ug7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = ug7.B0(ug7Var.k);
                        if (gl3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (gl3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", ug7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zw1 zw1Var = new zw1(bundle2);
                        zw1Var.h8 = ug7Var.f1();
                        long j3 = m0bVar.d;
                        if (j3 != 0) {
                            lw4.a(zw1Var, rr7.a(B0, j3));
                            bundle2.putInt("message_id", ug7Var.f1());
                        }
                        eVar.presentFragment(zw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (m0bVar.getClosestTab() == 8) {
                        tya tyaVar = m0bVar.S;
                        if (tyaVar != null && tyaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((ug7) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            m0bVar.f1(arrayList10, z16);
                            m0bVar.E(false);
                            return;
                        }
                        return;
                    }
                    caa F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((baa) arrayList11.get(i13)).a;
                        if (xzaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new ig6(33, eVar.getCurrentAccount(), null, m0bVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            hza[] hzaVarArr = m0bVar.b0;
                            if (i14 < hzaVarArr.length) {
                                hza hzaVar = hzaVarArr[i14];
                                if (hzaVar.y == 11) {
                                    hzaVar.s.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    m0bVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
