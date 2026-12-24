package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_editExportedInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class hi4 extends e {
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
    public jr4 P;
    public vh4 Q;
    public final nz3 R;
    public f1c a;
    public gi4 b;
    public final vj7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public gxa n;
    public int r;
    public long s;
    public long w;
    public cqc x;
    public cqc y;

    public hi4(vj7 vj7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new nz3(this, (byte) 21);
        this.c = vj7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131743312, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131743311, null);
            alertDialog$Builder.j(wi6.M0(2131754201, null), new vd(this) {
                public final hi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i) {
                    byte b = r2;
                    hi4 hi4Var = this.b;
                    switch (b) {
                        case 0:
                            hi4Var.h0();
                            return;
                        default:
                            hi4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(wi6.M0(2131747173, null), new vd(this) {
                public final hi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(de deVar2, int i) {
                    byte b = r2;
                    hi4 hi4Var = this.b;
                    switch (b) {
                        case 0:
                            hi4Var.h0();
                            return;
                        default:
                            hi4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(deVar);
        }
        return false;
    }

    public final void a0() {
        boolean z;
        gxa gxaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        gxaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(qi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(jr4 jr4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
            i = 2131751413;
        } else {
            i = 2131745254;
        }
        jr4Var.a(wi6.M0(i, null), new vh7(this, jr4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof xj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((xj5) childAt).c(arrayList.contains((Long) tag), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        qu2 qu2Var;
        boolean p = getUserConfig().p();
        gs gsVar = getMessagesController().n4;
        if (p) {
            qu2Var = gsVar.r1;
        } else {
            qu2Var = gsVar.q1;
        }
        return qu2Var.f();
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
        hi4 hi4Var;
        if (getParentActivity() != null && (view instanceof xj5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((xj5) view).c(false, true);
                hi4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new qb6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                hi4Var = this;
                arrayList.add(l);
                hi4Var.G = true;
                hi4Var.a0();
                ((xj5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                bm.E3(i2, view, null);
                cy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().Z1(l));
                    TLRPC.User Z1 = getMessagesController().Z1(l);
                    if (Z1 != null && Z1.bot) {
                        str = wi6.M0(2131750726, null);
                    } else {
                        str = wi6.M0(2131750694, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (bf2.V(M02)) {
                        if (bf2.t0(M02)) {
                            M0 = wi6.M0(2131750724, null);
                        } else {
                            M0 = wi6.M0(2131750697, null);
                        }
                    } else if (bf2.t0(M02)) {
                        M0 = wi6.M0(2131750713, null);
                    } else {
                        M0 = wi6.M0(2131750696, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    j41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            hi4Var.b0();
            hi4Var.k0(true);
            hi4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        hi4 hi4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new qb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            hi4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                hi4Var.showDialog(new qb6(4, hi4Var.currentAccount, null, hi4Var.getParentActivity(), hi4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                hi4Var.showDialog(new qb6(13, hi4Var.currentAccount, null, hi4Var.getParentActivity(), hi4Var));
                return;
            }
        } else {
            hi4Var = this;
        }
        hi4Var.finishFragment();
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
                tL_exportedChatlistInvite.peers.add(getMessagesController().A1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = this.c.a;
            tLMethod_chatlists_editExportedInvite.slug = e0();
            tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tLMethod_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().l1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new sh4(this, (byte) 1));
            cqc cqcVar = this.y;
            if (cqcVar != null) {
                cqcVar.a(tL_exportedChatlistInvite);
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
            str2 = wi6.M0(2131750660, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        dxa dxaVar = this.simpleActionBar;
        if (z) {
            dxaVar.getClass();
            a73 a73Var = a73.h;
            if (!dxaVar.M()) {
                dxaVar.setTitle(str3);
                return;
            } else {
                dxaVar.c.f(str3, false, 220L, a73Var);
                return;
            }
        }
        dxaVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        gxa gxaVar = this.n;
        if (gxaVar != null) {
            gxaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        jr4 jr4Var = this.P;
        if (jr4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = wi6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = wi6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            jr4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                jr4 jr4Var2 = this.P;
                if (!z2) {
                    i = 2131745254;
                } else {
                    i = 2131751413;
                }
                jr4Var2.a(wi6.M0(i, null), new ync((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.k2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        vh4 vh4Var = this.Q;
        if (vh4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = wi6.M0(2131750706, null);
            j1b j1bVar = vh4Var.a;
            j1bVar.setText(M0);
            j1bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = vh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        vj7 vj7Var = this.c;
        Spannable M5 = fc7.M5(sy3.m(vj7Var.b, fontMetricsInt, false, null, 0), vj7Var.c, fontMetricsInt, false);
        vh4 vh4Var2 = this.Q;
        SpannableStringBuilder V2 = bm.V2(wi6.F("FilterInviteHeader", this.e.size(), M5));
        boolean z = vj7Var.n;
        j1b j1bVar2 = vh4Var2.a;
        j1bVar2.setText(V2);
        if (z) {
            b = 26;
        }
        j1bVar2.s = b;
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
