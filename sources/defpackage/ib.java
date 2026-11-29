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
        rfc rfcVar;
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
        po9 P2;
        so9 q;
        boolean z13;
        String M0;
        int i;
        int i2;
        TLRPC.Chat N0;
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
                View.OnClickListener onClickListener = ((fw1) obj).b[b2];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 2:
                w51 w51Var = ((u02) obj).h;
                if (w51Var != null) {
                    w51Var.h(b2);
                    return;
                }
                return;
            case 3:
                kz5 kz5Var = (kz5) obj;
                kz5Var.R.dismiss();
                int i5 = kz5Var.d0;
                if (i5 >= 0) {
                    w61 w61Var = kz5Var.e0;
                    int[] iArr = w61Var.c;
                    if (!w61Var.b) {
                        w61Var.b = true;
                        for (int i6 = 0; i6 < 4; i6++) {
                            iArr[i6] = rha.q().getInt(mk9.k(i6, "keep_media_type_"), w61.b(i6));
                        }
                    }
                    iArr[i5] = b2;
                    rha.q().edit().putInt("keep_media_type_" + i5, b2).apply();
                    hz5 hz5Var = kz5Var.f0;
                    if (hz5Var != null) {
                        hz5Var.a(b2);
                        return;
                    }
                    return;
                }
                hz5 hz5Var2 = kz5Var.f0;
                if (hz5Var2 != null) {
                    hz5Var2.a(b2);
                    return;
                }
                return;
            case 4:
                j38 j38Var = (j38) obj;
                n28 n28Var = j38Var.E1;
                j38Var.T0 = b2;
                if (b2 == 1) {
                    j38Var.j0 = j38Var.h0;
                } else if (b2 == 4) {
                    j38Var.j0 = j38Var.i0;
                } else if (b2 == 2) {
                    j38Var.j0 = j38Var.f0;
                } else if (b2 == 3) {
                    j38Var.j0 = j38Var.g0;
                } else {
                    j38Var.j0 = j38Var.e0;
                }
                h1a h1aVar = (h1a) view.getTag();
                PhotoViewer.r0().T1(null, j38Var, null);
                if (b2 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(j38Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, n28Var);
                    return;
                } else if (b2 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(j38Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, n28Var);
                    return;
                } else if (b2 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(j38Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, n28Var);
                    return;
                } else if (b2 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = j38Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(h1aVar), n28Var);
                    return;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = j38Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(h1aVar), n28Var);
                    return;
                }
            case 5:
                wo8 wo8Var = ((to8) obj).b;
                if (wo8Var.r && (rfcVar = wo8Var.f) != null) {
                    rfcVar.a(Integer.valueOf(b2));
                    return;
                }
                return;
            case 6:
                final y82 y82Var = ((ml9) obj).a.a;
                wqb wqbVar = y82Var.a;
                hl9 hl9Var = y82Var.r;
                ml0 O2 = hl9Var.O2();
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            if (b2 != 7) {
                                if (b2 == 9) {
                                    hl9Var.r3();
                                    return;
                                }
                                return;
                            }
                            if (O2 != null) {
                                TL_iv.PageBlock pageBlock = O2.b;
                                if (pageBlock instanceof TL_iv.pageBlockMath) {
                                    pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                }
                            }
                            Context context = y82Var.getContext();
                            if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                str = pageblockmath.source;
                            }
                            y82.W(context, str, new ox1(y82Var, pageblockmath, (byte) 7), wqbVar);
                            return;
                        }
                        po9 po9Var = hl9Var.q4;
                        if (po9Var == null && (P2 = hl9Var.P2()) != null && P2.getModel() != null) {
                            View findFocus = hl9Var.findFocus();
                            if ((findFocus instanceof vi9) && (q = P2.q((vi9) findFocus)) != null) {
                                pagetablecell = q.b;
                            }
                            if (pagetablecell != null) {
                                hl9Var.d2(P2);
                                if (P2.I.add(pagetablecell)) {
                                    P2.w.invalidate();
                                    P2.v();
                                }
                                po9Var = P2;
                            }
                        }
                        if (po9Var != null && po9Var.getModel() != null && !po9Var.I.isEmpty()) {
                            hl9Var.J4(po9Var);
                            return;
                        } else {
                            hl9Var.P1(cp9.t(2, 2));
                            return;
                        }
                    }
                    bw5 bw5Var = y82Var.I;
                    if (bw5Var != null) {
                        bw5Var.u();
                    }
                    final bw5 G3 = bw5.G(y82Var, wqbVar, view);
                    G3.W = true;
                    if (O2 != null && O2.b()) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    G3.i(z8, 2131231072, null, nd6.M0(2131753960, null), new j82(y82Var, O2, (byte) 1));
                    if (O2 != null && O2.b() && !O2.a() && !O2.c()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    G3.i(z9, 2131231569, null, nd6.M0(2131753967, null), new j82(y82Var, O2, (byte) 2));
                    if (O2 != null && O2.b() && !O2.a() && O2.c()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    G3.i(z10, 2131231581, null, nd6.M0(2131753964, null), new j82(y82Var, O2, (byte) 3));
                    if (O2 != null && O2.b() && O2.a() && !O2.c()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    G3.i(z11, 2131231602, null, nd6.M0(2131753962, null), new j82(y82Var, O2, (byte) 4));
                    if (O2 != null && (O2.b instanceof TL_iv.pageBlockDetails)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    G3.i(z12, 2131231557, null, nd6.M0(2131753948, null), new p82(hl9Var, (byte) 1));
                    boolean j2 = hl9Var.j2();
                    boolean m2 = hl9Var.m2();
                    if (j2 || m2) {
                        G3.j();
                        if (j2) {
                            G3.b(2131231570, nd6.M0(2131753974, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    bw5 bw5Var2 = G3;
                                    y82 y82Var2 = y82Var;
                                    switch (b3) {
                                        case 0:
                                            y82Var2.r.p3(false);
                                            bw5Var2.u();
                                            return;
                                        default:
                                            y82Var2.r.p3(true);
                                            bw5Var2.u();
                                            return;
                                    }
                                }
                            }, false);
                        }
                        if (m2) {
                            G3.b(2131231571, nd6.M0(2131753959, null), new Runnable() {
                                @Override
                                public final void run() {
                                    byte b3 = r3;
                                    bw5 bw5Var2 = G3;
                                    y82 y82Var2 = y82Var;
                                    switch (b3) {
                                        case 0:
                                            y82Var2.r.p3(false);
                                            bw5Var2.u();
                                            return;
                                        default:
                                            y82Var2.r.p3(true);
                                            bw5Var2.u();
                                            return;
                                    }
                                }
                            }, false);
                        }
                    }
                    G3.a0 = true;
                    G3.a0();
                    y82Var.I = G3;
                    return;
                }
                int i7 = y82Var.n;
                bw5 bw5Var2 = y82Var.I;
                if (bw5Var2 != null) {
                    bw5Var2.u();
                }
                bw5 H = bw5.H(y82Var, wqbVar, view, true);
                H.W = true;
                bw5 K = H.K();
                if (!ye7.t1(i7).E4() && !aec.h(i7).p()) {
                    z = true;
                } else {
                    z = false;
                }
                K.b(2131231244, nd6.M0(2131753717, null), new vo1(H, (byte) 1), false);
                K.j();
                y82Var.O(K, O2, new TL_iv.pageBlockHeading1(), 2131231563, nd6.M0(2131753991, null), rha.S0 + 2, H);
                y82Var.O(K, O2, new TL_iv.pageBlockHeading2(), 2131231564, nd6.M0(2131753990, null), rha.S0 + 1, H);
                y82Var.O(K, O2, new TL_iv.pageBlockHeading3(), 2131231565, nd6.M0(2131753989, null), rha.S0, H);
                y82Var.O(K, O2, new TL_iv.pageBlockHeading4(), 2131231566, nd6.M0(2131753988, null), rha.S0 - 1, H);
                y82Var.O(K, O2, new TL_iv.pageBlockHeading5(), 2131231567, nd6.M0(2131753987, null), rha.S0 - 2, H);
                y82Var.O(K, O2, new TL_iv.pageBlockHeading6(), 2131231568, nd6.M0(2131753986, null), rha.S0 - 3, H);
                if (O2 != null && hl9.A3(O2.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                oj9 oj9Var = new oj9(y82Var.getContext(), 2131231563);
                oj9Var.a(z);
                H.i(z2, 0, oj9Var, nd6.M0(2131753992, null), new b20(H, K, (byte) 5));
                if (O2 != null && (O2.b instanceof TL_iv.pageBlockParagraph)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                H.i(z3, 2131231600, null, nd6.M0(2131753949, null), new j82(y82Var, O2, (byte) 5));
                if (O2 != null && (O2.b instanceof TL_iv.pageBlockBlockquote)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                H.i(z4, 2131231585, null, nd6.M0(2131753957, null), new j82(y82Var, O2, (byte) 6));
                if (O2 != null && (O2.b instanceof TL_iv.pageBlockPullquote)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                oj9 oj9Var2 = new oj9(y82Var.getContext(), 2131231584);
                oj9Var2.a(z);
                H.i(z5, 0, oj9Var2, nd6.M0(2131753958, null), new j82(y82Var, O2, (byte) 7));
                if (O2 != null && (O2.b instanceof TL_iv.pageBlockPreformatted)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                H.i(z6, 2131231556, null, nd6.M0(2131754016, null), new j82(y82Var, O2, (byte) 8));
                if (O2 != null && (O2.b instanceof TL_iv.pageBlockFooter)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                oj9 oj9Var3 = new oj9(y82Var.getContext(), 2131231559);
                oj9Var3.a(z);
                H.i(z7, 0, oj9Var3, nd6.M0(2131753993, null), new j82(y82Var, O2, (byte) 9));
                H.a0();
                y82Var.I = H;
                return;
            default:
                final zla zlaVar = (zla) obj;
                wia wiaVar = zlaVar.a0;
                kla klaVar = zlaVar.U;
                wqb wqbVar2 = zlaVar.I1;
                long j = zlaVar.m1;
                SparseArray[] sparseArrayArr = zlaVar.c1;
                e eVar = zlaVar.y1;
                if (b2 == 101) {
                    if (!zla.j0(zlaVar.getSelectedTab()) && zlaVar.getSelectedTab() != 13) {
                        if (zlaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().G1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                                long j3 = ((fw9) arrayList6.get(i8)).a;
                                if (klaVar.x.contains(Long.valueOf(j3))) {
                                    arrayList7.add(Long.valueOf(j3));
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
                                    TLRPC.Chat N02 = eVar.getMessagesController().N0(Long.valueOf(-longValue));
                                    z14 = z15;
                                    if (N02 != null) {
                                        str = N02.title;
                                        z14 = z15;
                                    }
                                } else if (i9 >= 0) {
                                    TLRPC.User Y1 = eVar.getMessagesController().Y1(l);
                                    z14 = z15;
                                    if (Y1 != null) {
                                        if (nec.u(Y1)) {
                                            str = nd6.M0(2131754213, null);
                                            z14 = z15;
                                        } else {
                                            str = nec.r(Y1);
                                            z14 = z15;
                                        }
                                    }
                                }
                            } else {
                                z14 = false;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i4 = 2131752014;
                                } else {
                                    i4 = 2131752010;
                                }
                                G = nd6.a0(null, null, i4, str);
                            } else {
                                G = nd6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            }
                            ie ieVar = alertDialog$Builder.a;
                            ieVar.S = G;
                            if (arrayList7.size() == 1) {
                                if (z14) {
                                    i3 = 2131752015;
                                } else {
                                    i3 = 2131752016;
                                }
                                G2 = nd6.a0(null, null, i3, str);
                            } else {
                                G2 = nd6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            }
                            ieVar.U = G2;
                            alertDialog$Builder.j(nd6.M0(2131746016, null), new fe() {
                                @Override
                                public final void v(ie ieVar2, int i10) {
                                    byte b3 = r3;
                                    ArrayList arrayList8 = arrayList7;
                                    zla zlaVar2 = zlaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = zlaVar2.y1;
                                            eVar2.getMessagesController().P1().r(arrayList8, zlaVar2.m1);
                                            d41.b0(eVar2).Q(2131624052, 36, nd6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            zlaVar2.E(false);
                                            return;
                                        default:
                                            for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                                                zlaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i11)).longValue(), 0, null);
                                            }
                                            zlaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                            eVar.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                return;
                            }
                            return;
                        }
                        if (fh3.B(j)) {
                            encryptedChat = eVar.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                            user = null;
                            N0 = null;
                        } else if (fh3.D(j)) {
                            user = eVar.getMessagesController().Y1(Long.valueOf(j));
                            N0 = null;
                            encryptedChat = null;
                        } else {
                            N0 = eVar.getMessagesController().N0(Long.valueOf(-j));
                            user = null;
                            encryptedChat = null;
                        }
                        jk.y(eVar, user, N0, encryptedChat, null, zlaVar.f1, null, zlaVar.c1, null, 0, 0, null, new aia(zlaVar, (byte) 13), null, zlaVar.I1);
                        return;
                    } else if (sparseArrayArr[0] != null) {
                        if (zlaVar.l0() && wiaVar != null && wiaVar.getCurrentList() != null) {
                            m8b currentList = wiaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i10 = 0; i10 < sparseArrayArr[0].size(); i10++) {
                                TL_stories.StoryItem storyItem = ((s67) sparseArrayArr[0].valueAt(i10)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                                if (arrayList8.size() > 1) {
                                    i2 = 2131751493;
                                } else {
                                    i2 = 2131751497;
                                }
                                String M02 = nd6.M0(i2, null);
                                ie ieVar2 = alertDialog$Builder2.a;
                                ieVar2.S = M02;
                                ieVar2.U = nd6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(nd6.M0(2131751531, null), new w68(zlaVar, currentList, arrayList8, (byte) 13));
                                alertDialog$Builder2.g(nd6.M0(2131752538, null), new ou9((byte) 23));
                                ieVar2.show();
                                ieVar2.h();
                                return;
                            }
                            return;
                        }
                        final ArrayList arrayList9 = new ArrayList();
                        for (int i11 = 0; i11 < sparseArrayArr[0].size(); i11++) {
                            TL_stories.StoryItem storyItem2 = ((s67) sparseArrayArr[0].valueAt(i11)).l;
                            if (storyItem2 != null) {
                                arrayList9.add(storyItem2);
                            }
                        }
                        if (!arrayList9.isEmpty()) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wqbVar2, zlaVar.getContext());
                            if (arrayList9.size() > 1) {
                                i = 2131751422;
                            } else {
                                i = 2131751420;
                            }
                            String M03 = nd6.M0(i, null);
                            ie ieVar3 = alertDialog$Builder3.a;
                            ieVar3.S = M03;
                            ieVar3.U = nd6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                            alertDialog$Builder3.j(nd6.M0(2131751531, null), new fe() {
                                @Override
                                public final void v(ie ieVar22, int i102) {
                                    byte b3 = r3;
                                    ArrayList arrayList82 = arrayList9;
                                    zla zlaVar2 = zlaVar;
                                    switch (b3) {
                                        case 0:
                                            e eVar2 = zlaVar2.y1;
                                            eVar2.getMessagesController().P1().r(arrayList82, zlaVar2.m1);
                                            d41.b0(eVar2).Q(2131624052, 36, nd6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                            zlaVar2.E(false);
                                            return;
                                        default:
                                            for (int i112 = 0; i112 < arrayList82.size(); i112++) {
                                                zlaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i112)).longValue(), 0, null);
                                            }
                                            zlaVar2.E(true);
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder3.g(nd6.M0(2131752538, null), new ou9((byte) 24));
                            ieVar3.show();
                            ieVar3.h();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else if (b2 == 100) {
                    if (zlaVar.h1 != null) {
                        ye7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = zlaVar.h1;
                        messagesController.getClass();
                        if (ye7.R2(userFull)) {
                            ei5 ei5Var = zlaVar.H1;
                            if (ei5Var != null) {
                                ei5Var.u(nd6.M0(2131750462, null));
                                zlaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (zlaVar.g1 != null) {
                        TLRPC.Chat N03 = eVar.getMessagesController().N0(Long.valueOf(zlaVar.g1.id));
                        if (eVar.getMessagesController().n2(N03)) {
                            ei5 ei5Var2 = zlaVar.H1;
                            if (ei5Var2 != null) {
                                if (de2.T(N03) && !N03.megagroup) {
                                    M0 = nd6.M0(2131750464, null);
                                } else {
                                    M0 = nd6.M0(2131750463, null);
                                }
                                ei5Var2.u(M0);
                                zlaVar.H1.y(view, true);
                                return;
                            }
                            return;
                        }
                    }
                    if (zlaVar.e0()) {
                        ei5 ei5Var3 = zlaVar.H1;
                        if (ei5Var3 != null) {
                            ei5Var3.u(nd6.M0(2131750465, "ForwardsRestrictedInfoBot"));
                            zlaVar.H1.y(view, true);
                            return;
                        }
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("canSelectTopics", true);
                    bundle.putInt("dialogsType", 3);
                    bl3 bl3Var = new bl3(bundle);
                    bl3Var.E2 = new bia(zlaVar);
                    eVar.presentFragment(bl3Var);
                    return;
                } else if (b2 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        if (sparseArrayArr[0].size() == 1) {
                            c = 0;
                        }
                        s67 s67Var = (s67) sparseArrayArr[c].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = s67.B0(s67Var.k);
                        if (fh3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (fh3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat N04 = eVar.getMessagesController().N0(Long.valueOf(-B0));
                            if (N04 != null && N04.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -N04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", s67Var.e1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        zv1 zv1Var = new zv1(bundle2);
                        zv1Var.d8 = s67Var.e1();
                        long j4 = zlaVar.G;
                        if (j4 != 0) {
                            up4.a(zv1Var, mh7.a(B0, j4));
                            bundle2.putInt("message_id", s67Var.e1());
                        }
                        eVar.presentFragment(zv1Var, false);
                        return;
                    }
                    return;
                } else if (b2 == 103 || b2 == 104) {
                    if (zlaVar.getClosestTab() == 8) {
                        jka jkaVar = zlaVar.f0;
                        if (jkaVar != null && jkaVar.s != null) {
                            ArrayList arrayList10 = new ArrayList();
                            for (int i12 = 0; i12 < sparseArrayArr[0].size(); i12++) {
                                arrayList10.add(Integer.valueOf(((s67) sparseArrayArr[0].valueAt(i12)).e1()));
                            }
                            if (b2 != 103) {
                                z16 = false;
                            }
                            zlaVar.a1(arrayList10, z16);
                            zlaVar.E(false);
                            return;
                        }
                        return;
                    }
                    gw9 G1 = eVar.getMessagesController().G1();
                    ArrayList arrayList11 = G1.j;
                    ArrayList arrayList12 = new ArrayList();
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        long j5 = ((fw9) arrayList11.get(i13)).a;
                        if (klaVar.x.contains(Long.valueOf(j5))) {
                            arrayList12.add(Long.valueOf(j5));
                        }
                    }
                    if (b2 == 103) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!G1.m(arrayList12, z13, true)) {
                        eVar.showDialog(new j66(33, eVar.getCurrentAccount(), null, zlaVar.getContext(), eVar));
                    } else {
                        int i14 = 0;
                        while (true) {
                            uka[] ukaVarArr = zlaVar.n0;
                            if (i14 < ukaVarArr.length) {
                                uka ukaVar = ukaVarArr[i14];
                                if (ukaVar.F == 11) {
                                    ukaVar.x.g1(0, 0);
                                } else {
                                    i14++;
                                }
                            }
                        }
                    }
                    zlaVar.E(true);
                    return;
                } else {
                    return;
                }
        }
    }
}
