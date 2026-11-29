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
public final class nf4 extends e {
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
    public po4 P;
    public bf4 Q;
    public final zw3 R;
    public srb a;
    public mf4 b;
    public final ee7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public hoa n;
    public int r;
    public long s;
    public long w;
    public rfc x;
    public rfc y;

    public nf4(ee7 ee7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.c = ee7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(2131743458, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131743457, null);
            alertDialog$Builder.j(nd6.M0(2131754177, null), new fe(this) {
                public final nf4 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    nf4 nf4Var = this.b;
                    switch (b) {
                        case 0:
                            nf4Var.h0();
                            return;
                        default:
                            nf4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131747275, null), new fe(this) {
                public final nf4 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    nf4 nf4Var = this.b;
                    switch (b) {
                        case 0:
                            nf4Var.h0();
                            return;
                        default:
                            nf4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(ieVar);
        }
        return false;
    }

    public final void a0() {
        boolean z;
        hoa hoaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        hoaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(fh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(po4 po4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(d0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
            i = 2131751390;
        } else {
            i = 2131745366;
        }
        po4Var.a(nd6.M0(i, null), new ec7(this, po4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof ue5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ue5) childAt).c(arrayList.contains((Long) tag), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        jt2 jt2Var;
        boolean p = getUserConfig().p();
        gs gsVar = getMessagesController().m4;
        if (p) {
            jt2Var = gsVar.k1;
        } else {
            jt2Var = gsVar.j1;
        }
        return jt2Var.f();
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
        nf4 nf4Var;
        if (getParentActivity() != null && (view instanceof ue5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((ue5) view).c(false, true);
                nf4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new j66(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                nf4Var = this;
                arrayList.add(l);
                nf4Var.G = true;
                nf4Var.a0();
                ((ue5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                hm.A3(i2, view, null);
                xx0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().Y1(l));
                    TLRPC.User Y1 = getMessagesController().Y1(l);
                    if (Y1 != null && Y1.bot) {
                        str = nd6.M0(2131750703, null);
                    } else {
                        str = nd6.M0(2131750671, null);
                    }
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
                    if (de2.V(N0)) {
                        if (de2.t0(N0)) {
                            M0 = nd6.M0(2131750701, null);
                        } else {
                            M0 = nd6.M0(2131750674, null);
                        }
                    } else if (de2.t0(N0)) {
                        M0 = nd6.M0(2131750690, null);
                    } else {
                        M0 = nd6.M0(2131750673, null);
                    }
                    arrayList2.add(N0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            nf4Var.b0();
            nf4Var.k0(true);
            nf4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        nf4 nf4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new j66(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            nf4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                nf4Var.showDialog(new j66(4, nf4Var.currentAccount, null, nf4Var.getParentActivity(), nf4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                nf4Var.showDialog(new j66(13, nf4Var.currentAccount, null, nf4Var.getParentActivity(), nf4Var));
                return;
            }
        } else {
            nf4Var = this;
        }
        nf4Var.finishFragment();
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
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
                tL_exportedChatlistInvite.peers.add(getMessagesController().z1(((Long) arrayList.get(i)).longValue()));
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
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().k1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new ye4(this, (byte) 1));
            rfc rfcVar = this.y;
            if (rfcVar != null) {
                rfcVar.a(tL_exportedChatlistInvite);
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
            str2 = nd6.M0(2131750637, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        eoa eoaVar = this.simpleActionBar;
        if (z) {
            eoaVar.getClass();
            eoaVar.L(str3, false, 220L, r53.h);
            return;
        }
        eoaVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            hm.r(this.R);
        }
        hoa hoaVar = this.n;
        if (hoaVar != null) {
            hoaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        po4 po4Var = this.P;
        if (po4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = nd6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = nd6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            po4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                po4 po4Var2 = this.P;
                if (!z2) {
                    i = 2131745366;
                } else {
                    i = 2131751390;
                }
                po4Var2.a(nd6.M0(i, null), new zdc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                hm.g2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        bf4 bf4Var = this.Q;
        if (bf4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = nd6.M0(2131750683, null);
            osa osaVar = bf4Var.a;
            osaVar.setText(M0);
            osaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = bf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ee7 ee7Var = this.c;
        Spannable A5 = s67.A5(uw3.m(ee7Var.b, fontMetricsInt, false, null, 0), ee7Var.c, fontMetricsInt, false);
        bf4 bf4Var2 = this.Q;
        SpannableStringBuilder R2 = hm.R2(nd6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = ee7Var.n;
        osa osaVar2 = bf4Var2.a;
        osaVar2.setText(R2);
        if (z) {
            b = 26;
        }
        osaVar2.s = b;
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
