package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class dh4 extends e {
    public boolean E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public gq4 P;
    public rg4 Q;
    public final yx3 R;
    public mub a;
    public ch4 b;
    public final gg7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public era n;
    public int r;
    public long s;
    public long w;
    public qic x;
    public qic y;

    public dh4(gg7 gg7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.E = false;
        this.H = 0;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.R = new yx3(this, (byte) 22);
        this.c = gg7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qf6.M0(2131743473, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131743472, null);
            alertDialog$Builder.j(qf6.M0(2131754201, null), new nd(this) {
                public final dh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    dh4 dh4Var = this.b;
                    switch (b) {
                        case 0:
                            dh4Var.h0();
                            return;
                        default:
                            dh4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qf6.M0(2131747294, null), new nd(this) {
                public final dh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void n(qd qdVar2, int i) {
                    byte b = r2;
                    dh4 dh4Var = this.b;
                    switch (b) {
                        case 0:
                            dh4Var.h0();
                            return;
                        default:
                            dh4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(qdVar);
        }
        return false;
    }

    public final void a0() {
        boolean z;
        era eraVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        eraVar.a(z, true);
    }

    public final void b0() {
        boolean z;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null && this.G) {
            ArrayList arrayList = this.e;
            boolean z2 = true;
            if (arrayList.size() != tL_exportedChatlistInvite.peers.size()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                    if (!arrayList.contains(Long.valueOf(vh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.G = false;
                a0();
            }
        }
    }

    public final void c0(gq4 gq4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
            i = 2131751414;
        } else {
            i = 2131745382;
        }
        gq4Var.a(qf6.M0(i, null), new ie7(this, gq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof wg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((wg5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        return Z(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        yt2 yt2Var;
        boolean p = getUserConfig().p();
        tr trVar = getMessagesController().n4;
        if (p) {
            yt2Var = trVar.m1;
        } else {
            yt2Var = trVar.l1;
        }
        return yt2Var.f();
    }

    public final String e0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void f0(int i, View view) {
        String M0;
        String str;
        dh4 dh4Var;
        if (getParentActivity() != null && (view instanceof wg5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((wg5) view).c(false, true);
                dh4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new k86(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                dh4Var = this;
                arrayList.add(l);
                dh4Var.G = true;
                dh4Var.a0();
                ((wg5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                pl.C3(i2, view, null);
                wx0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = qf6.M0(2131750727, null);
                    } else {
                        str = qf6.M0(2131750695, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (oe2.V(M02)) {
                        if (oe2.t0(M02)) {
                            M0 = qf6.M0(2131750725, null);
                        } else {
                            M0 = qf6.M0(2131750698, null);
                        }
                    } else if (oe2.t0(M02)) {
                        M0 = qf6.M0(2131750714, null);
                    } else {
                        M0 = qf6.M0(2131750697, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    c41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            dh4Var.b0();
            dh4Var.k0(true);
            dh4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        dh4 dh4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new k86(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            dh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                dh4Var.showDialog(new k86(4, dh4Var.currentAccount, null, dh4Var.getParentActivity(), dh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                dh4Var.showDialog(new k86(13, dh4Var.currentAccount, null, dh4Var.getParentActivity(), dh4Var));
                return;
            }
        } else {
            dh4Var = this;
        }
        dh4Var.finishFragment();
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.E && this.G) {
            j0(true);
            this.E = true;
            tL_exportedChatlistInvite.peers.clear();
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                tL_exportedChatlistInvite.peers.add(getMessagesController().y1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = this.c.a;
            tL_chatlists_editExportedInvite.slug = e0();
            tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tL_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new og4(this, (byte) 1));
            qic qicVar = this.y;
            if (qicVar != null) {
                qicVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    public final void i0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = qf6.M0(2131750661, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        bra braVar = this.simpleActionBar;
        if (z) {
            braVar.getClass();
            k63 k63Var = k63.h;
            if (!braVar.N()) {
                braVar.setTitle(str3);
                return;
            } else {
                braVar.c.e(str3, false, 220L, k63Var);
                return;
            }
        }
        braVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            pl.r(this.R);
        }
        era eraVar = this.n;
        if (eraVar != null) {
            eraVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        gq4 gq4Var = this.P;
        if (gq4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = qf6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = qf6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            gq4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                gq4 gq4Var2 = this.P;
                if (!z2) {
                    i = 2131745382;
                } else {
                    i = 2131751414;
                }
                gq4Var2.a(qf6.M0(i, null), new xgc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                pl.i2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        rg4 rg4Var = this.Q;
        if (rg4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = qf6.M0(2131750707, null);
            lva lvaVar = rg4Var.a;
            lvaVar.setText(M0);
            lvaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = rg4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        gg7 gg7Var = this.c;
        Spannable C5 = u87.C5(tx3.m(gg7Var.b, fontMetricsInt, false, null, 0), gg7Var.c, fontMetricsInt, false);
        rg4 rg4Var2 = this.Q;
        SpannableStringBuilder T2 = pl.T2(qf6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = gg7Var.n;
        lva lvaVar2 = rg4Var2.a;
        lvaVar2.setText(T2);
        if (z) {
            b = 26;
        }
        lvaVar2.s = b;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return Z(z);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
            this.F = 0;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
