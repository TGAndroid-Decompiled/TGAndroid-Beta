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
public final class ki4 extends e {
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
    public kr4 P;
    public yh4 Q;
    public final wy3 R;
    public uyb a;
    public ji4 b;
    public final ri7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public fva n;
    public int r;
    public long s;
    public long w;
    public zmc x;
    public zmc y;

    public ki4(ri7 ri7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new wy3(this, (byte) 23);
        this.c = ri7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean a0(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ii6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131743392, null);
            alertDialog$Builder.j(ii6.M0(2131754201, null), new vd(this) {
                public final ki4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ki4 ki4Var = this.b;
                    switch (b) {
                        case 0:
                            ki4Var.i0();
                            return;
                        default:
                            ki4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ii6.M0(2131747222, null), new vd(this) {
                public final ki4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(de deVar2, int i) {
                    byte b = r2;
                    ki4 ki4Var = this.b;
                    switch (b) {
                        case 0:
                            ki4Var.i0();
                            return;
                        default:
                            ki4Var.finishFragment();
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
        fva fvaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        fvaVar.a(z, true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki4.createView(android.content.Context):android.view.View");
    }

    public final void d0(kr4 kr4Var, boolean z) {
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
        kr4Var.a(ii6.M0(i, null), new qg7(this, kr4Var, z, (byte) 19));
        this.G = true;
        c0();
        b0();
        l0(true);
        m0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof kj5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((kj5) childAt).c(arrayList.contains((Long) tag), true);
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
        ki4 ki4Var;
        if (getParentActivity() != null && (view instanceof kj5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                b0();
                ((kj5) view).c(false, true);
                ki4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > e0()) {
                    showDialog(new cb6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                ki4Var = this;
                arrayList.add(l);
                ki4Var.G = true;
                ki4Var.b0();
                ((kj5) view).c(true, true);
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
                        str = ii6.M0(2131750729, null);
                    } else {
                        str = ii6.M0(2131750697, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (bf2.V(M02)) {
                        if (bf2.t0(M02)) {
                            M0 = ii6.M0(2131750727, null);
                        } else {
                            M0 = ii6.M0(2131750700, null);
                        }
                    } else if (bf2.t0(M02)) {
                        M0 = ii6.M0(2131750716, null);
                    } else {
                        M0 = ii6.M0(2131750699, null);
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
            ki4Var.c0();
            ki4Var.l0(true);
            ki4Var.m0();
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(TLRPC.TL_error tL_error) {
        ki4 ki4Var;
        k0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new cb6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ki4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ki4Var.showDialog(new cb6(4, ki4Var.currentAccount, null, ki4Var.getParentActivity(), ki4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ki4Var.showDialog(new cb6(13, ki4Var.currentAccount, null, ki4Var.getParentActivity(), ki4Var));
                return;
            }
        } else {
            ki4Var = this;
        }
        ki4Var.finishFragment();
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
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new vh4(this, (byte) 1));
            zmc zmcVar = this.y;
            if (zmcVar != null) {
                zmcVar.a(tL_exportedChatlistInvite);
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
            str2 = ii6.M0(2131750663, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        cva cvaVar = this.simpleActionBar;
        if (z) {
            cvaVar.getClass();
            f73 f73Var = f73.h;
            if (!cvaVar.N()) {
                cvaVar.setTitle(str3);
                return;
            } else {
                cvaVar.c.f(str3, false, 220L, f73Var);
                return;
            }
        }
        cvaVar.setTitle(str3);
    }

    public final void k0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        fva fvaVar = this.n;
        if (fvaVar != null) {
            fvaVar.b(z);
        }
    }

    public final void l0(boolean z) {
        String G;
        int i;
        kr4 kr4Var = this.P;
        if (kr4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = ii6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = ii6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            kr4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(e0(), arrayList2.size())) {
                    z2 = true;
                }
                kr4 kr4Var2 = this.P;
                if (!z2) {
                    i = 2131745304;
                } else {
                    i = 2131751416;
                }
                kr4Var2.a(ii6.M0(i, null), new elc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void m0() {
        yh4 yh4Var = this.Q;
        if (yh4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = ii6.M0(2131750709, null);
            lza lzaVar = yh4Var.a;
            lzaVar.setText(M0);
            lzaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = yh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ri7 ri7Var = this.c;
        Spannable E5 = bb7.E5(ry3.m(ri7Var.b, fontMetricsInt, false, null, 0), ri7Var.c, fontMetricsInt, false);
        yh4 yh4Var2 = this.Q;
        SpannableStringBuilder U2 = bm.U2(ii6.F("FilterInviteHeader", this.e.size(), E5));
        boolean z = ri7Var.n;
        lza lzaVar2 = yh4Var2.a;
        lzaVar2.setText(U2);
        if (z) {
            b = 26;
        }
        lzaVar2.s = b;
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
