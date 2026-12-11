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
public final class uh4 extends e {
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
    public uq4 P;
    public ih4 Q;
    public final fy3 R;
    public zwb a;
    public th4 b;
    public final qh7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public tta n;
    public int r;
    public long s;
    public long w;
    public xkc x;
    public xkc y;

    public uh4(qh7 qh7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new fy3(this, (byte) 23);
        this.c = qh7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean a0(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131743409, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131743408, null);
            alertDialog$Builder.j(jh6.M0(2131754201, null), new ud(this) {
                public final uh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    uh4 uh4Var = this.b;
                    switch (b) {
                        case 0:
                            uh4Var.i0();
                            return;
                        default:
                            uh4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(jh6.M0(2131747238, null), new ud(this) {
                public final uh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ce ceVar2, int i) {
                    byte b = r2;
                    uh4 uh4Var = this.b;
                    switch (b) {
                        case 0:
                            uh4Var.i0();
                            return;
                        default:
                            uh4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(ceVar);
        }
        return false;
    }

    public final void b0() {
        boolean z;
        tta ttaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ttaVar.a(z, true);
    }

    public final void c0() {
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
                    if (!arrayList.contains(Long.valueOf(fi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.G = false;
                b0();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        return a0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh4.createView(android.content.Context):android.view.View");
    }

    public final void d0(uq4 uq4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(e0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(e0(), arrayList2.size())) {
            i = 2131751416;
        } else {
            i = 2131745320;
        }
        uq4Var.a(jh6.M0(i, null), new pf7(this, uq4Var, z, (byte) 19));
        this.G = true;
        c0();
        b0();
        l0(true);
        m0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof mi5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((mi5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int e0() {
        gu2 gu2Var;
        boolean p = getUserConfig().p();
        fs fsVar = getMessagesController().n4;
        if (p) {
            gu2Var = fsVar.m1;
        } else {
            gu2Var = fsVar.l1;
        }
        return gu2Var.f();
    }

    public final String f0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void g0(int i, View view) {
        String M0;
        String str;
        uh4 uh4Var;
        if (getParentActivity() != null && (view instanceof mi5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                b0();
                ((mi5) view).c(false, true);
                uh4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > e0()) {
                    showDialog(new da6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                uh4Var = this;
                arrayList.add(l);
                uh4Var.G = true;
                uh4Var.b0();
                ((mi5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                am.D3(i2, view, null);
                gy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = jh6.M0(2131750729, null);
                    } else {
                        str = jh6.M0(2131750697, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (ve2.V(M02)) {
                        if (ve2.t0(M02)) {
                            M0 = jh6.M0(2131750727, null);
                        } else {
                            M0 = jh6.M0(2131750700, null);
                        }
                    } else if (ve2.t0(M02)) {
                        M0 = jh6.M0(2131750716, null);
                    } else {
                        M0 = jh6.M0(2131750699, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    m41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            uh4Var.c0();
            uh4Var.l0(true);
            uh4Var.m0();
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLRPC.TL_error tL_error) {
        uh4 uh4Var;
        k0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new da6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            uh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                uh4Var.showDialog(new da6(4, uh4Var.currentAccount, null, uh4Var.getParentActivity(), uh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                uh4Var.showDialog(new da6(13, uh4Var.currentAccount, null, uh4Var.getParentActivity(), uh4Var));
                return;
            }
        } else {
            uh4Var = this;
        }
        uh4Var.finishFragment();
    }

    public final void i0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.E && this.G) {
            k0(true);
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
            tL_chatlists_editExportedInvite.slug = f0();
            tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tL_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new fh4(this, (byte) 1));
            xkc xkcVar = this.y;
            if (xkcVar != null) {
                xkcVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = jh6.M0(2131750663, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        qta qtaVar = this.simpleActionBar;
        if (z) {
            qtaVar.getClass();
            r63 r63Var = r63.h;
            if (!qtaVar.N()) {
                qtaVar.setTitle(str3);
                return;
            } else {
                qtaVar.c.e(str3, false, 220L, r63Var);
                return;
            }
        }
        qtaVar.setTitle(str3);
    }

    public final void k0(boolean z) {
        if (!z) {
            am.r(this.R);
        }
        tta ttaVar = this.n;
        if (ttaVar != null) {
            ttaVar.b(z);
        }
    }

    public final void l0(boolean z) {
        String G;
        int i;
        uq4 uq4Var = this.P;
        if (uq4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = jh6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = jh6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            uq4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(e0(), arrayList2.size())) {
                    z2 = true;
                }
                uq4 uq4Var2 = this.P;
                if (!z2) {
                    i = 2131745320;
                } else {
                    i = 2131751416;
                }
                uq4Var2.a(jh6.M0(i, null), new cjc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                am.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void m0() {
        ih4 ih4Var = this.Q;
        if (ih4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = jh6.M0(2131750709, null);
            xxa xxaVar = ih4Var.a;
            xxaVar.setText(M0);
            xxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ih4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        qh7 qh7Var = this.c;
        Spannable D5 = ca7.D5(ay3.m(qh7Var.b, fontMetricsInt, false, null, 0), qh7Var.c, fontMetricsInt, false);
        ih4 ih4Var2 = this.Q;
        SpannableStringBuilder U2 = am.U2(jh6.F("FilterInviteHeader", this.e.size(), D5));
        boolean z = qh7Var.n;
        xxa xxaVar2 = ih4Var2.a;
        xxaVar2.setText(U2);
        if (z) {
            b = 26;
        }
        xxaVar2.s = b;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return a0(z);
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
