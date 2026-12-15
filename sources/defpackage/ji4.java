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
public final class ji4 extends e {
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
    public xh4 Q;
    public final vy3 R;
    public syb a;
    public ii4 b;
    public final qi7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public eva n;
    public int r;
    public long s;
    public long w;
    public xmc x;
    public xmc y;

    public ji4(qi7 qi7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new vy3(this, (byte) 23);
        this.c = qi7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean a0(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = hi6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131743392, null);
            alertDialog$Builder.j(hi6.M0(2131754201, null), new vd(this) {
                public final ji4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ji4 ji4Var = this.b;
                    switch (b) {
                        case 0:
                            ji4Var.i0();
                            return;
                        default:
                            ji4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(hi6.M0(2131747222, null), new vd(this) {
                public final ji4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ji4 ji4Var = this.b;
                    switch (b) {
                        case 0:
                            ji4Var.i0();
                            return;
                        default:
                            ji4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(deVar);
        }
        return false;
    }

    public final void b0() {
        boolean z;
        eva evaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        evaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(si3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji4.createView(android.content.Context):android.view.View");
    }

    public final void d0(jr4 jr4Var, boolean z) {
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
            i = 2131745304;
        }
        jr4Var.a(hi6.M0(i, null), new pg7(this, jr4Var, z, (byte) 19));
        this.G = true;
        c0();
        b0();
        l0(true);
        m0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof jj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((jj5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int e0() {
        su2 su2Var;
        boolean p = getUserConfig().p();
        gs gsVar = getMessagesController().n4;
        if (p) {
            su2Var = gsVar.l1;
        } else {
            su2Var = gsVar.k1;
        }
        return su2Var.f();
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
        ji4 ji4Var;
        if (getParentActivity() != null && (view instanceof jj5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                b0();
                ((jj5) view).c(false, true);
                ji4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > e0()) {
                    showDialog(new bb6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                ji4Var = this;
                arrayList.add(l);
                ji4Var.G = true;
                ji4Var.b0();
                ((jj5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                bm.D3(i2, view, null);
                gy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = hi6.M0(2131750729, null);
                    } else {
                        str = hi6.M0(2131750697, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (bf2.V(M02)) {
                        if (bf2.t0(M02)) {
                            M0 = hi6.M0(2131750727, null);
                        } else {
                            M0 = hi6.M0(2131750700, null);
                        }
                    } else if (bf2.t0(M02)) {
                        M0 = hi6.M0(2131750716, null);
                    } else {
                        M0 = hi6.M0(2131750699, null);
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
            ji4Var.c0();
            ji4Var.l0(true);
            ji4Var.m0();
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLRPC.TL_error tL_error) {
        ji4 ji4Var;
        k0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new bb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ji4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ji4Var.showDialog(new bb6(4, ji4Var.currentAccount, null, ji4Var.getParentActivity(), ji4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ji4Var.showDialog(new bb6(13, ji4Var.currentAccount, null, ji4Var.getParentActivity(), ji4Var));
                return;
            }
        } else {
            ji4Var = this;
        }
        ji4Var.finishFragment();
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
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new uh4(this, (byte) 1));
            xmc xmcVar = this.y;
            if (xmcVar != null) {
                xmcVar.a(tL_exportedChatlistInvite);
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
            str2 = hi6.M0(2131750663, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        bva bvaVar = this.simpleActionBar;
        if (z) {
            bvaVar.getClass();
            f73 f73Var = f73.h;
            if (!bvaVar.N()) {
                bvaVar.setTitle(str3);
                return;
            } else {
                bvaVar.c.f(str3, false, 220L, f73Var);
                return;
            }
        }
        bvaVar.setTitle(str3);
    }

    public final void k0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        eva evaVar = this.n;
        if (evaVar != null) {
            evaVar.b(z);
        }
    }

    public final void l0(boolean z) {
        String G;
        int i;
        jr4 jr4Var = this.P;
        if (jr4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = hi6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = hi6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            jr4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(e0(), arrayList2.size())) {
                    z2 = true;
                }
                jr4 jr4Var2 = this.P;
                if (!z2) {
                    i = 2131745304;
                } else {
                    i = 2131751416;
                }
                jr4Var2.a(hi6.M0(i, null), new clc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void m0() {
        xh4 xh4Var = this.Q;
        if (xh4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = hi6.M0(2131750709, null);
            kza kzaVar = xh4Var.a;
            kzaVar.setText(M0);
            kzaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = xh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        qi7 qi7Var = this.c;
        Spannable E5 = ab7.E5(qy3.m(qi7Var.b, fontMetricsInt, false, null, 0), qi7Var.c, fontMetricsInt, false);
        xh4 xh4Var2 = this.Q;
        SpannableStringBuilder U2 = bm.U2(hi6.F("FilterInviteHeader", this.e.size(), E5));
        boolean z = qi7Var.n;
        kza kzaVar2 = xh4Var2.a;
        kzaVar2.setText(U2);
        if (z) {
            b = 26;
        }
        kzaVar2.s = b;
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
