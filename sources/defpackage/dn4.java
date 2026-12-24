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
public final class dn4 extends e {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public kw4 S;
    public rm4 T;
    public final j24 U;
    public b9c a;
    public cn4 b;
    public final vp7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public y4b n;
    public int r;
    public long s;
    public long w;
    public kyc x;
    public kyc y;

    public dn4(vp7 vp7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.H = false;
        this.K = 0;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new j24(this, (byte) 27);
        this.c = vp7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return g0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dn4.createView(android.content.Context):android.view.View");
    }

    public final boolean g0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(2131743281, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131743280, null);
            alertDialog$Builder.j(xo6.M0(2131754169, null), new we(this) {
                public final dn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    dn4 dn4Var = this.b;
                    switch (b) {
                        case 0:
                            dn4Var.o0();
                            return;
                        default:
                            dn4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(xo6.M0(2131747142, null), new we(this) {
                public final dn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    dn4 dn4Var = this.b;
                    switch (b) {
                        case 0:
                            dn4Var.o0();
                            return;
                        default:
                            dn4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(efVar);
        }
        return false;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        boolean z;
        y4b y4bVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        y4bVar.a(z, true);
    }

    public final void i0() {
        boolean z;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null && this.J) {
            ArrayList arrayList = this.e;
            boolean z2 = true;
            if (arrayList.size() != tL_exportedChatlistInvite.peers.size()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                    if (!arrayList.contains(Long.valueOf(km3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.J = false;
                h0();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(kw4 kw4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
            i = 2131751380;
        } else {
            i = 2131745223;
        }
        kw4Var.a(xo6.M0(i, null), new xn7(this, kw4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof mp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((mp5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        cx2 cx2Var;
        boolean p = getUserConfig().p();
        ht htVar = getMessagesController().r4;
        if (p) {
            cx2Var = htVar.r1;
        } else {
            cx2Var = htVar.q1;
        }
        return cx2Var.f();
    }

    public final String l0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void m0(int i, View view) {
        String M0;
        String str;
        dn4 dn4Var;
        if (getParentActivity() != null && (view instanceof mp5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                h0();
                ((mp5) view).c(false, true);
                dn4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > k0()) {
                    showDialog(new rh6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                dn4Var = this;
                arrayList.add(l);
                dn4Var.J = true;
                dn4Var.h0();
                ((mp5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                cn.E3(i2, view, null);
                tz0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().a2(l));
                    TLRPC.User a2 = getMessagesController().a2(l);
                    if (a2 != null && a2.bot) {
                        str = xo6.M0(2131750693, null);
                    } else {
                        str = xo6.M0(2131750661, null);
                    }
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-longValue));
                    if (hh2.V(N0)) {
                        if (hh2.t0(N0)) {
                            M0 = xo6.M0(2131750691, null);
                        } else {
                            M0 = xo6.M0(2131750664, null);
                        }
                    } else if (hh2.t0(N0)) {
                        M0 = xo6.M0(2131750680, null);
                    } else {
                        M0 = xo6.M0(2131750663, null);
                    }
                    arrayList2.add(N0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d61.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            dn4Var.i0();
            dn4Var.r0(true);
            dn4Var.s0();
        }
    }

    public final void n0(TLRPC.TL_error tL_error) {
        dn4 dn4Var;
        q0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new rh6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            dn4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                dn4Var.showDialog(new rh6(4, dn4Var.currentAccount, null, dn4Var.getParentActivity(), dn4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                dn4Var.showDialog(new rh6(13, dn4Var.currentAccount, null, dn4Var.getParentActivity(), dn4Var));
                return;
            }
        } else {
            dn4Var = this;
        }
        dn4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.H && this.J) {
            q0(true);
            this.H = true;
            tL_exportedChatlistInvite.peers.clear();
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                tL_exportedChatlistInvite.peers.add(getMessagesController().B1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            TLMethod_chatlists_editExportedInvite tLMethod_chatlists_editExportedInvite = new TLMethod_chatlists_editExportedInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = this.c.a;
            tLMethod_chatlists_editExportedInvite.slug = l0();
            tLMethod_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tLMethod_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().m1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new om4(this, (byte) 1));
            kyc kycVar = this.y;
            if (kycVar != null) {
                kycVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return g0(z);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = xo6.M0(2131750627, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        v4b v4bVar = this.simpleActionBar;
        if (z) {
            v4bVar.getClass();
            m93 m93Var = m93.h;
            if (!v4bVar.N()) {
                v4bVar.setTitle(str3);
                return;
            } else {
                v4bVar.c.f(str3, false, 220L, m93Var);
                return;
            }
        }
        v4bVar.setTitle(str3);
    }

    public final void q0(boolean z) {
        if (!z) {
            cn.r(this.U);
        }
        y4b y4bVar = this.n;
        if (y4bVar != null) {
            y4bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        String G;
        int i;
        kw4 kw4Var = this.S;
        if (kw4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = xo6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = xo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            kw4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
                    z2 = true;
                }
                kw4 kw4Var2 = this.S;
                if (!z2) {
                    i = 2131745223;
                } else {
                    i = 2131751380;
                }
                kw4Var2.a(xo6.M0(i, null), new gwc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cn.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        rm4 rm4Var = this.T;
        if (rm4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = xo6.M0(2131750673, null);
            e9b e9bVar = rm4Var.a;
            e9bVar.setText(M0);
            e9bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = rm4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        vp7 vp7Var = this.c;
        Spannable O5 = fi7.O5(u24.m(vp7Var.b, fontMetricsInt, false, null, 0), vp7Var.c, fontMetricsInt, false);
        rm4 rm4Var2 = this.T;
        SpannableStringBuilder V2 = cn.V2(xo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = vp7Var.n;
        e9b e9bVar2 = rm4Var2.a;
        e9bVar2.setText(V2);
        if (z) {
            b = 26;
        }
        e9bVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
