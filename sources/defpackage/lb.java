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
        zmc zmcVar;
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
        tu9 U2;
        wu9 q;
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
                mbVar.y0();
                return;
            case 1:
                View.OnClickListener onClickListener = ((nw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                i61 i61Var = ((c12) obj).h;
                if (i61Var != null) {
                    i61Var.g(b2);
                    return;
                }
                return;
            case 3:
                b46 b46Var = (b46) obj;
                b46Var.R.dismiss();
                int i5 = b46Var.d0;
                if (i5 >= 0) {
                    i71 i71Var = b46Var.e0;
                    int[] iArr = i71Var.c;
                    if (!i71Var.b) {
                        i71Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = hoa.q().getInt(qs9.j(i6, "keep_media_type_"), i71.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    hoa.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    y36 y36Var = b46Var.f0;
                    if (y36Var != null) {
                        y36Var.a(b2);
                        return;
                    }
                    return;
                }
                y36 y36Var2 = b46Var.f0;
                if (y36Var2 != null) {
                    y36Var2.a(b2);
                    return;
                }
                return;
            case 4:
                s98 s98Var = (s98) obj;
                u88 u88Var = s98Var.E1;
                s98Var.T0 = b2;
                if (b2 == 1) {
                    s98Var.j0 = s98Var.h0;
                } else if (b2 == 4) {
                    s98Var.j0 = s98Var.i0;
                } else if (b2 == 2) {
                    s98Var.j0 = s98Var.f0;
                } else if (b2 == 3) {
                    s98Var.j0 = s98Var.g0;
                } else {
                    s98Var.j0 = s98Var.e0;
                }
                l7a l7aVar = (l7a) view.getTag();
                PhotoViewer.r0().T1(null, s98Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(s98Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, u88Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s98Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, u88Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(s98Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, u88Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = s98Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(l7aVar), u88Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = s98Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(l7aVar), u88Var);
                    return;
                }
            case 5:
                fv8 fv8Var = ((dv8) obj).b;
                if (fv8Var.r && (zmcVar = fv8Var.f) != null) {
                    zmcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final q92 q92Var = ((pr9) obj).a.a;
                ayb aybVar = q92Var.c;
                kr9 kr9Var = q92Var.K;
                wl0 T2 = kr9Var.T2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    kr9Var.w3();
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
                            Context context = q92Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            q92.p0(context, str, new ux1(q92Var, pageblockmath, (byte) 7), aybVar);
                            return;
                        }
                        tu9 tu9Var = kr9Var.r4;
                        if (tu9Var == null && (U2 = kr9Var.U2()) != null && U2.getModel() != null) {
                            View findFocus = kr9Var.findFocus();
                            if ((findFocus instanceof zo9) && (q = U2.q((zo9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                kr9Var.i2(U2);
                                if (U2.I.add(pagetablecell)) {
                                    U2.w.invalidate();
                                    U2.v();
                                }
                                tu9Var = U2;
                            }
                        }
                        if (tu9Var != null && tu9Var.getModel() != null && !tu9Var.I.isEmpty()) {
                            kr9Var.O4(tu9Var);
                            return;
                        } else {
                            kr9Var.U1(gv9.t(2, 2));
                            return;
                        }
                    }
                    t06 t06Var = q92Var.T;
                    if (t06Var != null) {
                        t06Var.v();
                    }
                    final t06 I = t06.I(q92Var, aybVar, view);
                    I.h0 = true;
                    if (T2 != null && T2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    I.i(z8, 2131231074, null, ii6.M0(2131753984, null), new b92(q92Var, T2, (byte) 1));
                    if (T2 != null && T2.b() && !T2.a() && !T2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    I.i(z9, 2131231571, null, ii6.M0(2131753991, null), new b92(q92Var, T2, (byte) 2));
                    if (T2 != null && T2.b() && !T2.a() && T2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    I.i(z10, 2131231583, null, ii6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                    if (T2 != null && T2.b() && T2.a() && !T2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    I.i(z11, 2131231604, null, ii6.M0(2131753986, null), new b92(q92Var, T2, (byte) 4));
                    if (T2 != null && (T2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    I.i(z12, 2131231559, null, ii6.M0(2131753972, null), new i92(kr9Var, (byte) 1));
                    boolean o2 = kr9Var.o2();
                    boolean r2 = kr9Var.r2();
                    if (o2 || r2) {
                        I.k();
                        if (o2) {
                            I.b(2131231572, ii6.M0(2131753998, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    t06 t06Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            t06Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            t06Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (r2) {
                            I.b(2131231573, ii6.M0(2131753983, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    t06 t06Var2 = I;
                                    q92 q92Var2 = q92Var;
                                    switch (b3) {
                                        case 0:
                                            q92Var2.K.u3(false);
                                            t06Var2.v();
                                            return;
                                        default:
                                            q92Var2.K.u3(true);
                                            t06Var2.v();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    I.l0 = true;
                    I.c0();
                    q92Var.T = I;
                    return;
                }
                int i7 = q92Var.J;
                t06 t06Var2 = q92Var.T;
                if (t06Var2 != null) {
                    t06Var2.v();
                }
                t06 J = t06.J(q92Var, aybVar, view, true);
                J.h0 = true;
                t06 M = J.M();
                if (!mj7.s1(i7).E4() && !glc.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                M.b(2131231246, ii6.M0(2131753742, null), new uo1(J, (byte) 1), false);
                M.k();
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading1(), 2131231565, ii6.M0(2131754015, null), hoa.S0 + 2, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading2(), 2131231566, ii6.M0(2131754014, null), hoa.S0 + 1, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading3(), 2131231567, ii6.M0(2131754013, null), hoa.S0, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading4(), 2131231568, ii6.M0(2131754012, null), hoa.S0 - 1, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading5(), 2131231569, ii6.M0(2131754011, null), hoa.S0 - 2, J);
                q92Var.e0(M, T2, new TL_iv.pageBlockHeading6(), 2131231570, ii6.M0(2131754010, null), hoa.S0 - 3, J);
                if (T2 != null && kr9.F3(T2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sp9 sp9Var = new sp9(q92Var.getContext(), 2131231565);
                sp9Var.a(z);
                J.i(z2, 0, sp9Var, ii6.M0(2131754016, null), new j20(J, M, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                J.i(z3, 2131231602, null, ii6.M0(2131753973, null), new b92(q92Var, T2, (byte) 5));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                J.i(z4, 2131231587, null, ii6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                sp9 sp9Var2 = new sp9(q92Var.getContext(), 2131231586);
                sp9Var2.a(z);
                J.i(z5, 0, sp9Var2, ii6.M0(2131753982, null), new b92(q92Var, T2, (byte) 7));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                J.i(z6, 2131231558, null, ii6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                if (T2 != null && (T2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                sp9 sp9Var3 = new sp9(q92Var.getContext(), 2131231561);
                sp9Var3.a(z);
                J.i(z7, 0, sp9Var3, ii6.M0(2131754017, null), new b92(q92Var, T2, (byte) 9));
                J.c0();
                q92Var.T = J;
                return;
            default:
                final rsa rsaVar = (rsa) obj;
                lpa lpaVar = rsaVar.a0;
                csa csaVar = rsaVar.U;
                ayb aybVar2 = rsaVar.I1;
                long j = rsaVar.m1;
                SparseArray[] sparseArrayArr = rsaVar.c1;
                e eVar = rsaVar.y1;
                if (b2 == 101) {
                    if (!rsa.m0(rsaVar.getSelectedTab()) && rsaVar.getSelectedTab() != 13) {
                        if (rsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j2 = ((k2a) arrayList6.get(i8)).a;
                                if (csaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (tlc.u(X1)) {
                                            str = ii6.M0(2131754237, null);
                                            z14 = z15;
                                        } else {
                                            str = tlc.r(X1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752040;
                                } else {
                                    i4 = 2131752036;
                                }
                                G = ii6.a0(null, null, i4, str);
                            } else {
                                G = ii6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            de deVar = alertDialog$Builder.a;
                            deVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752041;
                                } else {
                                    i3 = 2131752042;
                                }
                                G2 = ii6.a0(null, null, i3, str);
                            } else {
                                G2 = ii6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            deVar.U = G2;
                            alertDialog$Builder.j(ii6.M0(2131745963, null), new vd() {
                                @Override
                                public final void o(de deVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    rsa rsaVar2 = rsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = rsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, rsaVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, ii6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            rsaVar2.F(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                rsaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            rsaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                return;
                            }
                            return;
                        }
                        if (si3.B(j)) {
                            encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            M02 = null;
                        } else if (si3.D(j)) {
                            user = eVar.getMessagesController().X1(Long.valueOf(j));
                            M02 = null;
                            encryptedChat = null;
                        } else {
                            M02 = eVar.getMessagesController().M0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        dk.y(eVar, user, M02, encryptedChat, null, rsaVar.f1, null, rsaVar.c1, null, 0, 0, null, new poa(rsaVar, (byte) 15), null, rsaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (rsaVar.o0() && lpaVar != null && lpaVar.getCurrentList() != null) {
                            pfb currentList = lpaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((bb7) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751519;
                                } else {
                                    i2 = 2131751523;
                                }
                                String M04 = ii6.M0(i2, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M04;
                                deVar2.U = ii6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ii6.M0(2131751557, null), new fd8(rsaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), new kja((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((bb7) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751448;
                            } else {
                                i = 2131751446;
                            }
                            String M05 = ii6.M0(i, null);
                            de deVar3 = alertDialog$Builder3.a;
                            deVar3.S = M05;
                            deVar3.U = ii6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(ii6.M0(2131751557, null), new vd() {
                                @Override
                                public final void o(de deVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    rsa rsaVar2 = rsaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = rsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList82, rsaVar2.m1);
                                            m41.b0(eVar2).Q(2131624053, 36, ii6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            rsaVar2.F(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                rsaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            rsaVar2.F(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(ii6.M0(2131752564, null), new kja((byte) 5));
                            deVar3.show();
                            deVar3.i();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (rsaVar.h1 != null) {
                        mj7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = rsaVar.h1;
                        messagesController.getClass();
                        if (mj7.Q2(userFull)) {
                            vm5 vm5Var = rsaVar.H1;
                            if (vm5Var != null) {
                                vm5Var.u(ii6.M0(2131750488, null));
                                rsaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (rsaVar.g1 != null) {
                        TLRPC.Chat M06 = eVar.getMessagesController().M0(Long.valueOf(rsaVar.g1.id));
                        if (eVar.getMessagesController().m2(M06)) {
                            vm5 vm5Var2 = rsaVar.H1;
                            if (vm5Var2 != null) {
                                if (bf2.T(M06) && !M06.megagroup) {
                                    M0 = ii6.M0(2131750490, null);
                                } else {
                                    M0 = ii6.M0(2131750489, null);
                                }
                                vm5Var2.u(M0);
                                rsaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (rsaVar.g0()) {
                        vm5 vm5Var3 = rsaVar.H1;
                        if (vm5Var3 != null) {
                            vm5Var3.u(ii6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            rsaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new roa(rsaVar);
                    eVar.presentFragment(om3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        bb7 bb7Var = (bb7) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = bb7.B0(bb7Var.k);
                        if (si3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (si3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M07 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M07 != null && M07.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M07.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", bb7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = bb7Var.f1();
                        long j3 = rsaVar.G;
                        if (j3 != 0) {
                            ps4.a(gw1Var, zl7.a(B0, j3));
                            bundle2.putInt("message_id", bb7Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (rsaVar.getClosestTab() == 8) {
                        zqa zqaVar = rsaVar.f0;
                        if (zqaVar != null && zqaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((bb7) sparseArrayArr[0].valueAt(i12)).f1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            rsaVar.e1(arrayList10, z16);
                            rsaVar.F(false);
                            return;
                        }
                        return;
                    }
                    l2a F1 = eVar.getMessagesController().F1();
                    ArrayList arrayList11 = F1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j4 = ((k2a) arrayList11.get(i13)).a;
                        if (csaVar.x.contains(Long.valueOf(j4))) {
                            arrayList12.add(Long.valueOf(j4));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!F1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new cb6(33, eVar.getCurrentAccount(), null, rsaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            lra[] lraVarArr = rsaVar.n0;
                            if (i14 < lraVarArr.length) {
                                lra lraVar = lraVarArr[i14];
                                if (lraVar.F == 11) {
                                    lraVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    rsaVar.F(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
