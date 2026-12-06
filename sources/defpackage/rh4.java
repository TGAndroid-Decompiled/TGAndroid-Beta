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
public final class rh4 extends e {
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
    public qq4 P;
    public fh4 Q;
    public final dy3 R;
    public iwb a;
    public qh4 b;
    public final wg7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public dta n;
    public int r;
    public long s;
    public long w;
    public mkc x;
    public mkc y;

    public rh4(wg7 wg7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new dy3(this, (byte) 23);
        this.c = wg7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131743432, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131743431, null);
            alertDialog$Builder.j(fg6.M0(2131754201, null), new td(this) {
                public final rh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i) {
                    byte b = r2;
                    rh4 rh4Var = this.b;
                    switch (b) {
                        case 0:
                            rh4Var.h0();
                            return;
                        default:
                            rh4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(fg6.M0(2131747255, null), new td(this) {
                public final rh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(wd wdVar2, int i) {
                    byte b = r2;
                    rh4 rh4Var = this.b;
                    switch (b) {
                        case 0:
                            rh4Var.h0();
                            return;
                        default:
                            rh4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(wdVar);
        }
        return false;
    }

    public final void a0() {
        boolean z;
        dta dtaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        dtaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(ai3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(qq4 qq4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
            i = 2131751415;
        } else {
            i = 2131745343;
        }
        qq4Var.a(fg6.M0(i, null), new we7(this, qq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof jh5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((jh5) childAt).c(arrayList.contains((Long) tag), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rh4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        cu2 cu2Var;
        boolean p = getUserConfig().p();
        yr yrVar = getMessagesController().n4;
        if (p) {
            cu2Var = yrVar.n1;
        } else {
            cu2Var = yrVar.m1;
        }
        return cu2Var.f();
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
        rh4 rh4Var;
        if (getParentActivity() != null && (view instanceof jh5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((jh5) view).c(false, true);
                rh4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new z86(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                rh4Var = this;
                arrayList.add(l);
                rh4Var.G = true;
                rh4Var.a0();
                ((jh5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                ul.C3(i2, view, null);
                by0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = fg6.M0(2131750728, null);
                    } else {
                        str = fg6.M0(2131750696, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (se2.V(M02)) {
                        if (se2.t0(M02)) {
                            M0 = fg6.M0(2131750726, null);
                        } else {
                            M0 = fg6.M0(2131750699, null);
                        }
                    } else if (se2.t0(M02)) {
                        M0 = fg6.M0(2131750715, null);
                    } else {
                        M0 = fg6.M0(2131750698, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    h41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            rh4Var.b0();
            rh4Var.k0(true);
            rh4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        rh4 rh4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new z86(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            rh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                rh4Var.showDialog(new z86(4, rh4Var.currentAccount, null, rh4Var.getParentActivity(), rh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                rh4Var.showDialog(new z86(13, rh4Var.currentAccount, null, rh4Var.getParentActivity(), rh4Var));
                return;
            }
        } else {
            rh4Var = this;
        }
        rh4Var.finishFragment();
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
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
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ch4(this, (byte) 1));
            mkc mkcVar = this.y;
            if (mkcVar != null) {
                mkcVar.a(tL_exportedChatlistInvite);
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
            str2 = fg6.M0(2131750662, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        ata ataVar = this.simpleActionBar;
        if (z) {
            ataVar.getClass();
            n63 n63Var = n63.h;
            if (!ataVar.N()) {
                ataVar.setTitle(str3);
                return;
            } else {
                ataVar.c.e(str3, false, 220L, n63Var);
                return;
            }
        }
        ataVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            ul.r(this.R);
        }
        dta dtaVar = this.n;
        if (dtaVar != null) {
            dtaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        qq4 qq4Var = this.P;
        if (qq4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = fg6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = fg6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            qq4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                qq4 qq4Var2 = this.P;
                if (!z2) {
                    i = 2131745343;
                } else {
                    i = 2131751415;
                }
                qq4Var2.a(fg6.M0(i, null), new tic((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                ul.i2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        fh4 fh4Var = this.Q;
        if (fh4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = fg6.M0(2131750708, null);
            hxa hxaVar = fh4Var.a;
            hxaVar.setText(M0);
            hxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = fh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        wg7 wg7Var = this.c;
        Spannable C5 = k97.C5(yx3.m(wg7Var.b, fontMetricsInt, false, null, 0), wg7Var.c, fontMetricsInt, false);
        fh4 fh4Var2 = this.Q;
        SpannableStringBuilder T2 = ul.T2(fg6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = wg7Var.n;
        hxa hxaVar2 = fh4Var2.a;
        hxaVar2.setText(T2);
        if (z) {
            b = 26;
        }
        hxaVar2.s = b;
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
