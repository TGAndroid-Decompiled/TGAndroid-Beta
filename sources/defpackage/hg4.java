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
public final class hg4 extends e {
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
    public lp4 P;
    public vf4 Q;
    public final zw3 R;
    public utb a;
    public gg4 b;
    public final lf7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public oqa n;
    public int r;
    public long s;
    public long w;
    public vhc x;
    public vhc y;

    public hg4(lf7 lf7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new zw3(this, (byte) 23);
        this.c = lf7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ue6.M0(2131743477, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131743476, null);
            alertDialog$Builder.j(ue6.M0(2131754201, null), new ed(this) {
                public final hg4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    hg4 hg4Var = this.b;
                    switch (b) {
                        case 0:
                            hg4Var.h0();
                            return;
                        default:
                            hg4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ue6.M0(2131747294, null), new ed(this) {
                public final hg4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    hg4 hg4Var = this.b;
                    switch (b) {
                        case 0:
                            hg4Var.h0();
                            return;
                        default:
                            hg4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(hdVar);
        }
        return false;
    }

    public final void a0() {
        boolean z;
        oqa oqaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        oqaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(bh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(lp4 lp4Var, boolean z) {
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
            i = 2131745385;
        }
        lp4Var.a(ue6.M0(i, null), new kd7(this, lp4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof ag5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ag5) childAt).c(arrayList.contains((Long) tag), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        gt2 gt2Var;
        boolean p = getUserConfig().p();
        fr frVar = getMessagesController().l4;
        if (p) {
            gt2Var = frVar.l1;
        } else {
            gt2Var = frVar.k1;
        }
        return gt2Var.f();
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
        hg4 hg4Var;
        if (getParentActivity() != null && (view instanceof ag5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((ag5) view).c(false, true);
                hg4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new o76(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                hg4Var = this;
                arrayList.add(l);
                hg4Var.G = true;
                hg4Var.a0();
                ((ag5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                gl.B3(i2, view, null);
                jx0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = ue6.M0(2131750727, null);
                    } else {
                        str = ue6.M0(2131750695, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (ae2.V(M02)) {
                        if (ae2.t0(M02)) {
                            M0 = ue6.M0(2131750725, null);
                        } else {
                            M0 = ue6.M0(2131750698, null);
                        }
                    } else if (ae2.t0(M02)) {
                        M0 = ue6.M0(2131750714, null);
                    } else {
                        M0 = ue6.M0(2131750697, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    p31.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            hg4Var.b0();
            hg4Var.k0(true);
            hg4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        hg4 hg4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new o76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hg4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                hg4Var.showDialog(new o76(4, hg4Var.currentAccount, null, hg4Var.getParentActivity(), hg4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                hg4Var.showDialog(new o76(13, hg4Var.currentAccount, null, hg4Var.getParentActivity(), hg4Var));
                return;
            }
        } else {
            hg4Var = this;
        }
        hg4Var.finishFragment();
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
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
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new sf4(this, (byte) 1));
            vhc vhcVar = this.y;
            if (vhcVar != null) {
                vhcVar.a(tL_exportedChatlistInvite);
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
            str2 = ue6.M0(2131750661, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        lqa lqaVar = this.simpleActionBar;
        if (z) {
            lqaVar.getClass();
            q53 q53Var = q53.h;
            if (!lqaVar.O()) {
                lqaVar.setTitle(str3);
                return;
            } else {
                lqaVar.c.e(str3, false, 220L, q53Var);
                return;
            }
        }
        lqaVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            gl.r(this.R);
        }
        oqa oqaVar = this.n;
        if (oqaVar != null) {
            oqaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        lp4 lp4Var = this.P;
        if (lp4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = ue6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = ue6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            lp4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                lp4 lp4Var2 = this.P;
                if (!z2) {
                    i = 2131745385;
                } else {
                    i = 2131751414;
                }
                lp4Var2.a(ue6.M0(i, null), new cgc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                gl.h2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        vf4 vf4Var = this.Q;
        if (vf4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = ue6.M0(2131750707, null);
            sua suaVar = vf4Var.a;
            suaVar.setText(M0);
            suaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = vf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        lf7 lf7Var = this.c;
        Spannable A5 = z77.A5(yw3.m(lf7Var.b, fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        vf4 vf4Var2 = this.Q;
        SpannableStringBuilder S2 = gl.S2(ue6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = lf7Var.n;
        sua suaVar2 = vf4Var2.a;
        suaVar2.setText(S2);
        if (z) {
            b = 26;
        }
        suaVar2.s = b;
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
