package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ej4 extends e {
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
    public fs4 S;
    public ri4 T;
    public final wy3 U;
    public qje a;
    public dj4 b;
    public final ni7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public pta n;
    public int r;
    public long s;
    public long w;
    public d8f x;
    public d8f y;

    public ej4(ni7 ni7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new wy3(this, (byte) 28);
        this.c = ni7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej4.createView(android.content.Context):android.view.View");
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131743284, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131743283, null);
            alertDialog$Builder.j(ki6.M0(2131754169, null), new re(this) {
                public final ej4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    ej4 ej4Var = this.b;
                    switch (b) {
                        case 0:
                            ej4Var.p0();
                            return;
                        default:
                            ej4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ki6.M0(2131747145, null), new re(this) {
                public final ej4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    ej4 ej4Var = this.b;
                    switch (b) {
                        case 0:
                            ej4Var.p0();
                            return;
                        default:
                            ej4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(zeVar);
        }
        return false;
    }

    public final void i0() {
        boolean z;
        pta ptaVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ptaVar.a(z, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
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
                    if (!arrayList.contains(Long.valueOf(fj3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.J = false;
                i0();
            }
        }
    }

    public final void k0(fs4 fs4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(l0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(l0(), arrayList2.size())) {
            i = 2131751380;
        } else {
            i = 2131745226;
        }
        fs4Var.a(ki6.M0(i, null), new eg7(this, fs4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof qj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((qj5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        fu2 fu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = getMessagesController().r4;
        if (p) {
            fu2Var = ssVar.s1;
        } else {
            fu2Var = ssVar.r1;
        }
        return fu2Var.f();
    }

    public final String m0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void n0(int i, View view) {
        String M0;
        String str;
        ej4 ej4Var;
        if (getParentActivity() != null && (view instanceof qj5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                i0();
                ((qj5) view).c(false, true);
                ej4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > l0()) {
                    showDialog(new gb6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                ej4Var = this;
                arrayList.add(l);
                ej4Var.J = true;
                ej4Var.i0();
                ((qj5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                nm.F3(i2, view, null);
                oy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    qzc b2 = getMessagesController().b2(l);
                    if (b2 != null && b2.bot) {
                        str = ki6.M0(2131750693, null);
                    } else {
                        str = ki6.M0(2131750661, null);
                    }
                } else {
                    tub O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    if (pe2.V(O0)) {
                        if (pe2.t0(O0)) {
                            M0 = ki6.M0(2131750691, null);
                        } else {
                            M0 = ki6.M0(2131750664, null);
                        }
                    } else if (pe2.t0(O0)) {
                        M0 = ki6.M0(2131750680, null);
                    } else {
                        M0 = ki6.M0(2131750663, null);
                    }
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    u41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            ej4Var.j0();
            ej4Var.s0(true);
            ej4Var.t0();
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        ej4 ej4Var;
        r0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new gb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ej4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ej4Var.showDialog(new gb6(4, ej4Var.currentAccount, null, ej4Var.getParentActivity(), ej4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ej4Var.showDialog(new gb6(13, ej4Var.currentAccount, null, ej4Var.getParentActivity(), ej4Var));
                return;
            }
        } else {
            ej4Var = this;
        }
        ej4Var.finishFragment();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.H && this.J) {
            r0(true);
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
            hsd hsdVar = new hsd();
            ?? tLObject = new TLObject();
            hsdVar.chatlist = tLObject;
            tLObject.filter_id = this.c.a;
            hsdVar.slug = m0();
            hsdVar.revoked = tL_exportedChatlistInvite.revoked;
            hsdVar.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hsdVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(hsdVar, new oi4(this, (byte) 1));
            d8f d8fVar = this.y;
            if (d8fVar != null) {
                d8fVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    public final void q0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = ki6.M0(2131750627, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        mta mtaVar = this.simpleActionBar;
        if (z) {
            mtaVar.getClass();
            h63 h63Var = h63.h;
            if (!mtaVar.O()) {
                mtaVar.setTitle(str3);
                return;
            } else {
                mtaVar.c.f(str3, false, 220L, h63Var);
                return;
            }
        }
        mtaVar.setTitle(str3);
    }

    public final void r0(boolean z) {
        if (!z) {
            nm.r(this.U);
        }
        pta ptaVar = this.n;
        if (ptaVar != null) {
            ptaVar.b(z);
        }
    }

    public final void s0(boolean z) {
        String G;
        int i;
        fs4 fs4Var = this.S;
        if (fs4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = ki6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = ki6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            fs4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(l0(), arrayList2.size())) {
                    z2 = true;
                }
                fs4 fs4Var2 = this.S;
                if (!z2) {
                    i = 2131745226;
                } else {
                    i = 2131751380;
                }
                fs4Var2.a(ki6.M0(i, null), new a6f(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                nm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        ri4 ri4Var = this.T;
        if (ri4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = ki6.M0(2131750673, null);
            vxa vxaVar = ri4Var.a;
            vxaVar.setText(M0);
            vxaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ri4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ni7 ni7Var = this.c;
        Spannable P5 = xa7.P5(nz3.m(ni7Var.b, fontMetricsInt, false, null, 0), ni7Var.c, fontMetricsInt, false);
        ri4 ri4Var2 = this.T;
        SpannableStringBuilder W2 = nm.W2(ki6.F("FilterInviteHeader", this.e.size(), P5));
        boolean z = ni7Var.n;
        vxa vxaVar2 = ri4Var2.a;
        vxaVar2.setText(W2);
        if (z) {
            b = 26;
        }
        vxaVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
