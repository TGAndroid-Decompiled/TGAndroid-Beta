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
public final class bn4 extends e {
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
    public iw4 S;
    public pm4 T;
    public final b24 U;
    public t7c a;
    public an4 b;
    public final ip7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public y3b n;
    public int r;
    public long s;
    public long w;
    public cxc x;
    public cxc y;

    public bn4(ip7 ip7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new b24(this, (byte) 28);
        this.c = ip7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return g0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn4.createView(android.content.Context):android.view.View");
    }

    public final boolean g0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = uo6.M0(2131743284, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131743283, null);
            alertDialog$Builder.j(uo6.M0(2131754169, null), new we(this) {
                public final bn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    bn4 bn4Var = this.b;
                    switch (b) {
                        case 0:
                            bn4Var.o0();
                            return;
                        default:
                            bn4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(uo6.M0(2131747145, null), new we(this) {
                public final bn4 b;

                {
                    this.b = this;
                }

                @Override
                public final void y(ef efVar2, int i) {
                    byte b = r2;
                    bn4 bn4Var = this.b;
                    switch (b) {
                        case 0:
                            bn4Var.o0();
                            return;
                        default:
                            bn4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(efVar);
        }
        return false;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        boolean z;
        y3b y3bVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        y3bVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(im3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void j0(iw4 iw4Var, boolean z) {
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
            i = 2131745226;
        }
        iw4Var.a(uo6.M0(i, null), new jn7(this, iw4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof ip5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ip5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        ax2 ax2Var;
        boolean p = getUserConfig().p();
        ht htVar = getMessagesController().r4;
        if (p) {
            ax2Var = htVar.r1;
        } else {
            ax2Var = htVar.q1;
        }
        return ax2Var.f();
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
        bn4 bn4Var;
        if (getParentActivity() != null && (view instanceof ip5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                h0();
                ((ip5) view).c(false, true);
                bn4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > k0()) {
                    showDialog(new ph6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                bn4Var = this;
                arrayList.add(l);
                bn4Var.J = true;
                bn4Var.h0();
                ((ip5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                cn.E3(i2, view, null);
                sz0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    TLRPC.User b2 = getMessagesController().b2(l);
                    if (b2 != null && b2.bot) {
                        str = uo6.M0(2131750693, null);
                    } else {
                        str = uo6.M0(2131750661, null);
                    }
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    if (fh2.V(O0)) {
                        if (fh2.t0(O0)) {
                            M0 = uo6.M0(2131750691, null);
                        } else {
                            M0 = uo6.M0(2131750664, null);
                        }
                    } else if (fh2.t0(O0)) {
                        M0 = uo6.M0(2131750680, null);
                    } else {
                        M0 = uo6.M0(2131750663, null);
                    }
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    b61.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            bn4Var.i0();
            bn4Var.r0(true);
            bn4Var.s0();
        }
    }

    public final void n0(TLRPC.TL_error tL_error) {
        bn4 bn4Var;
        q0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new ph6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            bn4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                bn4Var.showDialog(new ph6(4, bn4Var.currentAccount, null, bn4Var.getParentActivity(), bn4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                bn4Var.showDialog(new ph6(13, bn4Var.currentAccount, null, bn4Var.getParentActivity(), bn4Var));
                return;
            }
        } else {
            bn4Var = this;
        }
        bn4Var.finishFragment();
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
                tL_exportedChatlistInvite.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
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
                tLMethod_chatlists_editExportedInvite.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tLMethod_chatlists_editExportedInvite, new mm4(this, (byte) 1));
            cxc cxcVar = this.y;
            if (cxcVar != null) {
                cxcVar.a(tL_exportedChatlistInvite);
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
            str2 = uo6.M0(2131750627, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        v3b v3bVar = this.simpleActionBar;
        if (z) {
            v3bVar.getClass();
            k93 k93Var = k93.h;
            if (!v3bVar.O()) {
                v3bVar.setTitle(str3);
                return;
            } else {
                v3bVar.c.f(str3, false, 220L, k93Var);
                return;
            }
        }
        v3bVar.setTitle(str3);
    }

    public final void q0(boolean z) {
        if (!z) {
            cn.r(this.U);
        }
        y3b y3bVar = this.n;
        if (y3bVar != null) {
            y3bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        String G;
        int i;
        iw4 iw4Var = this.S;
        if (iw4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = uo6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = uo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            iw4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
                    z2 = true;
                }
                iw4 iw4Var2 = this.S;
                if (!z2) {
                    i = 2131745226;
                } else {
                    i = 2131751380;
                }
                iw4Var2.a(uo6.M0(i, null), new xuc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cn.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        pm4 pm4Var = this.T;
        if (pm4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = uo6.M0(2131750673, null);
            f8b f8bVar = pm4Var.a;
            f8bVar.setText(M0);
            f8bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = pm4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ip7 ip7Var = this.c;
        Spannable O5 = qh7.O5(s24.m(ip7Var.b, fontMetricsInt, false, null, 0), ip7Var.c, fontMetricsInt, false);
        pm4 pm4Var2 = this.T;
        SpannableStringBuilder V2 = cn.V2(uo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = ip7Var.n;
        f8b f8bVar2 = pm4Var2.a;
        f8bVar2.setText(V2);
        if (z) {
            b = 26;
        }
        f8bVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
