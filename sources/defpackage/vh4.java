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
public final class vh4 extends e {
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
    public wq4 P;
    public jh4 Q;
    public final ux3 R;
    public dxb a;
    public uh4 b;
    public final di7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public aua n;
    public int r;
    public long s;
    public long w;
    public glc x;
    public glc y;

    public vh4(di7 di7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new ux3(this, (byte) 25);
        this.c = di7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Z(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131743423, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131743422, null);
            alertDialog$Builder.j(kh6.M0(2131754201, null), new vd(this) {
                public final vh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i) {
                    byte b = r2;
                    vh4 vh4Var = this.b;
                    switch (b) {
                        case 0:
                            vh4Var.h0();
                            return;
                        default:
                            vh4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131747246, null), new vd(this) {
                public final vh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i) {
                    byte b = r2;
                    vh4 vh4Var = this.b;
                    switch (b) {
                        case 0:
                            vh4Var.h0();
                            return;
                        default:
                            vh4Var.finishFragment();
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
        aua auaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        auaVar.a(z, true);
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
                    if (!arrayList.contains(Long.valueOf(gi3.n(tL_exportedChatlistInvite.peers.get(i))))) {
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

    public final void c0(wq4 wq4Var, boolean z) {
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
            i = 2131745334;
        }
        wq4Var.a(kh6.M0(i, null), new bg7(this, wq4Var, z, (byte) 19));
        this.G = true;
        b0();
        a0();
        k0(true);
        l0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof ni5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((ni5) childAt).c(arrayList.contains((Long) tag), true);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vh4.createView(android.content.Context):android.view.View");
    }

    public final int d0() {
        hu2 hu2Var;
        boolean p = getUserConfig().p();
        fs fsVar = getMessagesController().n4;
        if (p) {
            hu2Var = fsVar.n1;
        } else {
            hu2Var = fsVar.m1;
        }
        return hu2Var.f();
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
        vh4 vh4Var;
        if (getParentActivity() != null && (view instanceof ni5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                a0();
                ((ni5) view).c(false, true);
                vh4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > d0()) {
                    showDialog(new fa6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                vh4Var = this;
                arrayList.add(l);
                vh4Var.G = true;
                vh4Var.a0();
                ((ni5) view).c(true, true);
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
                        str = kh6.M0(2131750728, null);
                    } else {
                        str = kh6.M0(2131750696, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (we2.V(M02)) {
                        if (we2.t0(M02)) {
                            M0 = kh6.M0(2131750726, null);
                        } else {
                            M0 = kh6.M0(2131750699, null);
                        }
                    } else if (we2.t0(M02)) {
                        M0 = kh6.M0(2131750715, null);
                    } else {
                        M0 = kh6.M0(2131750698, null);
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
            vh4Var.b0();
            vh4Var.k0(true);
            vh4Var.l0();
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        vh4 vh4Var;
        j0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new fa6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            vh4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                vh4Var.showDialog(new fa6(4, vh4Var.currentAccount, null, vh4Var.getParentActivity(), vh4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                vh4Var.showDialog(new fa6(13, vh4Var.currentAccount, null, vh4Var.getParentActivity(), vh4Var));
                return;
            }
        } else {
            vh4Var = this;
        }
        vh4Var.finishFragment();
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new gh4(this, (byte) 1));
            glc glcVar = this.y;
            if (glcVar != null) {
                glcVar.a(tL_exportedChatlistInvite);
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
            str2 = kh6.M0(2131750662, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        xta xtaVar = this.simpleActionBar;
        if (z) {
            xtaVar.getClass();
            t63 t63Var = t63.h;
            if (!xtaVar.N()) {
                xtaVar.setTitle(str3);
                return;
            } else {
                xtaVar.c.e(str3, false, 220L, t63Var);
                return;
            }
        }
        xtaVar.setTitle(str3);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        if (!z) {
            bm.r(this.R);
        }
        aua auaVar = this.n;
        if (auaVar != null) {
            auaVar.b(z);
        }
    }

    public final void k0(boolean z) {
        String G;
        int i;
        wq4 wq4Var = this.P;
        if (wq4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = kh6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = kh6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            wq4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(d0(), arrayList2.size())) {
                    z2 = true;
                }
                wq4 wq4Var2 = this.P;
                if (!z2) {
                    i = 2131745334;
                } else {
                    i = 2131751415;
                }
                wq4Var2.a(kh6.M0(i, null), new mjc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                bm.j2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void l0() {
        jh4 jh4Var = this.Q;
        if (jh4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = kh6.M0(2131750708, null);
            dya dyaVar = jh4Var.a;
            dyaVar.setText(M0);
            dyaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = jh4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        di7 di7Var = this.c;
        Spannable C5 = pa7.C5(dy3.m(di7Var.b, fontMetricsInt, false, null, 0), di7Var.c, fontMetricsInt, false);
        jh4 jh4Var2 = this.Q;
        SpannableStringBuilder U2 = bm.U2(kh6.F("FilterInviteHeader", this.e.size(), C5));
        boolean z = di7Var.n;
        dya dyaVar2 = jh4Var2.a;
        dyaVar2.setText(U2);
        if (z) {
            b = 26;
        }
        dyaVar2.s = b;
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
