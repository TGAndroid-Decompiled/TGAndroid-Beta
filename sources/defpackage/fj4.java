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
public final class fj4 extends e {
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
    public gs4 S;
    public si4 T;
    public final xy3 U;
    public ome a;
    public ej4 b;
    public final sj7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public jva n;
    public int r;
    public long s;
    public long w;
    public ubf x;
    public ubf y;

    public fj4(sj7 sj7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new xy3(this, (byte) 28);
        this.c = sj7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj4.createView(android.content.Context):android.view.View");
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131743250, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131743249, null);
            alertDialog$Builder.j(fj6.M0(2131754169, null), new re(this) {
                public final fj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    fj4 fj4Var = this.b;
                    switch (b) {
                        case 0:
                            fj4Var.p0();
                            return;
                        default:
                            fj4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(fj6.M0(2131747112, null), new re(this) {
                public final fj4 b;

                {
                    this.b = this;
                }

                @Override
                public final void u(ze zeVar2, int i) {
                    byte b = r2;
                    fj4 fj4Var = this.b;
                    switch (b) {
                        case 0:
                            fj4Var.p0();
                            return;
                        default:
                            fj4Var.finishFragment();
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
        jva jvaVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        jvaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(gj3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void k0(gs4 gs4Var, boolean z) {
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
            i = 2131745193;
        }
        gs4Var.a(fj6.M0(i, null), new lh7(this, gs4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof sj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((sj5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        gu2 gu2Var;
        boolean p = getUserConfig().p();
        ss ssVar = getMessagesController().r4;
        if (p) {
            gu2Var = ssVar.u1;
        } else {
            gu2Var = ssVar.t1;
        }
        return gu2Var.f();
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
        fj4 fj4Var;
        if (getParentActivity() != null && (view instanceof sj5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                i0();
                ((sj5) view).c(false, true);
                fj4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > l0()) {
                    showDialog(new kb6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                fj4Var = this;
                arrayList.add(l);
                fj4Var.J = true;
                fj4Var.i0();
                ((sj5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                nm.F3(i2, view, null);
                oy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    k2d b2 = getMessagesController().b2(l);
                    if (b2 != null && b2.bot) {
                        str = fj6.M0(2131750693, null);
                    } else {
                        str = fj6.M0(2131750661, null);
                    }
                } else {
                    bxb O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    if (qe2.V(O0)) {
                        if (qe2.t0(O0)) {
                            M0 = fj6.M0(2131750691, null);
                        } else {
                            M0 = fj6.M0(2131750664, null);
                        }
                    } else if (qe2.t0(O0)) {
                        M0 = fj6.M0(2131750680, null);
                    } else {
                        M0 = fj6.M0(2131750663, null);
                    }
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    v41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            fj4Var.j0();
            fj4Var.s0(true);
            fj4Var.t0();
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        fj4 fj4Var;
        r0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new kb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            fj4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                fj4Var.showDialog(new kb6(4, fj4Var.currentAccount, null, fj4Var.getParentActivity(), fj4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                fj4Var.showDialog(new kb6(13, fj4Var.currentAccount, null, fj4Var.getParentActivity(), fj4Var));
                return;
            }
        } else {
            fj4Var = this;
        }
        fj4Var.finishFragment();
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
            cvd cvdVar = new cvd();
            ?? tLObject = new TLObject();
            cvdVar.chatlist = tLObject;
            tLObject.filter_id = this.c.a;
            cvdVar.slug = m0();
            cvdVar.revoked = tL_exportedChatlistInvite.revoked;
            cvdVar.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                cvdVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(cvdVar, new pi4(this, (byte) 1));
            ubf ubfVar = this.y;
            if (ubfVar != null) {
                ubfVar.a(tL_exportedChatlistInvite);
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
            str2 = fj6.M0(2131750627, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        gva gvaVar = this.simpleActionBar;
        if (z) {
            gvaVar.getClass();
            i63 i63Var = i63.h;
            if (!gvaVar.O()) {
                gvaVar.setTitle(str3);
                return;
            } else {
                gvaVar.c.f(str3, false, 220L, i63Var);
                return;
            }
        }
        gvaVar.setTitle(str3);
    }

    public final void r0(boolean z) {
        if (!z) {
            nm.r(this.U);
        }
        jva jvaVar = this.n;
        if (jvaVar != null) {
            jvaVar.b(z);
        }
    }

    public final void s0(boolean z) {
        String G;
        int i;
        gs4 gs4Var = this.S;
        if (gs4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = fj6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = fj6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            gs4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(l0(), arrayList2.size())) {
                    z2 = true;
                }
                gs4 gs4Var2 = this.S;
                if (!z2) {
                    i = 2131745193;
                } else {
                    i = 2131751380;
                }
                gs4Var2.a(fj6.M0(i, null), new s9f(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                nm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        si4 si4Var = this.T;
        if (si4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = fj6.M0(2131750673, null);
            qza qzaVar = si4Var.a;
            qzaVar.setText(M0);
            qzaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = si4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        sj7 sj7Var = this.c;
        Spannable Q5 = dc7.Q5(oz3.m(sj7Var.b, fontMetricsInt, false, null, 0), sj7Var.c, fontMetricsInt, false);
        si4 si4Var2 = this.T;
        SpannableStringBuilder W2 = nm.W2(fj6.F("FilterInviteHeader", this.e.size(), Q5));
        boolean z = sj7Var.n;
        qza qzaVar2 = si4Var2.a;
        qzaVar2.setText(W2);
        if (z) {
            b = 26;
        }
        qzaVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
