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
public final class gf4 extends e {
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
    public ko4 P;
    public ue4 Q;
    public final uw3 R;
    public frb a;
    public ff4 b;
    public final id7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public yna n;
    public int r;
    public long s;
    public long w;
    public gfc x;
    public gfc y;

    public gf4(id7 id7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new uw3(this, (byte) 20);
        this.c = id7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean X(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131743482, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131743481, null);
            alertDialog$Builder.j(sc6.M0(2131754201, null), new ed(this) {
                public final gf4 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    gf4 gf4Var = this.b;
                    switch (b) {
                        case 0:
                            gf4Var.f0();
                            return;
                        default:
                            gf4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131747299, null), new ed(this) {
                public final gf4 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    gf4 gf4Var = this.b;
                    switch (b) {
                        case 0:
                            gf4Var.f0();
                            return;
                        default:
                            gf4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(hdVar);
        }
        return false;
    }

    public final void Y() {
        boolean z;
        yna ynaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        ynaVar.a(z, true);
    }

    public final void Z() {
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
                    if (!arrayList.contains(Long.valueOf(fg3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.G = false;
                Y();
            }
        }
    }

    public final void a0(ko4 ko4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(b0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(b0(), arrayList2.size())) {
            i = 2131751414;
        } else {
            i = 2131745390;
        }
        ko4Var.a(sc6.M0(i, null), new hb7(this, ko4Var, z, (byte) 19));
        this.G = true;
        Z();
        Y();
        i0(true);
        j0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof zd5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((zd5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int b0() {
        ms2 ms2Var;
        boolean p = getUserConfig().p();
        gr grVar = getMessagesController().l4;
        if (p) {
            ms2Var = grVar.k1;
        } else {
            ms2Var = grVar.j1;
        }
        return ms2Var.f();
    }

    public final String c0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    @Override
    public final boolean canBeginSlide() {
        return X(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf4.createView(android.content.Context):android.view.View");
    }

    public final void d0(int i, View view) {
        String M0;
        String str;
        gf4 gf4Var;
        if (getParentActivity() != null && (view instanceof zd5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                Y();
                ((zd5) view).c(false, true);
                gf4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > b0()) {
                    showDialog(new o56(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                gf4Var = this;
                arrayList.add(l);
                gf4Var.G = true;
                gf4Var.Y();
                ((zd5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                gl.B3(i2, view, null);
                yw0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = sc6.M0(2131750727, null);
                    } else {
                        str = sc6.M0(2131750695, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (fd2.V(M02)) {
                        if (fd2.t0(M02)) {
                            M0 = sc6.M0(2131750725, null);
                        } else {
                            M0 = sc6.M0(2131750698, null);
                        }
                    } else if (fd2.t0(M02)) {
                        M0 = sc6.M0(2131750714, null);
                    } else {
                        M0 = sc6.M0(2131750697, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    e31.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            gf4Var.Z();
            gf4Var.i0(true);
            gf4Var.j0();
        }
    }

    public final void e0(TLRPC.TL_error tL_error) {
        gf4 gf4Var;
        h0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new o56(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            gf4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                gf4Var.showDialog(new o56(4, gf4Var.currentAccount, null, gf4Var.getParentActivity(), gf4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                gf4Var.showDialog(new o56(13, gf4Var.currentAccount, null, gf4Var.getParentActivity(), gf4Var));
                return;
            }
        } else {
            gf4Var = this;
        }
        gf4Var.finishFragment();
    }

    public final void f0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.E && this.G) {
            h0(true);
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
            tL_chatlists_editExportedInvite.slug = c0();
            tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tL_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new re4(this, (byte) 1));
            gfc gfcVar = this.y;
            if (gfcVar != null) {
                gfcVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    public final void g0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = sc6.M0(2131750661, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        vna vnaVar = this.simpleActionBar;
        if (z) {
            vnaVar.getClass();
            vnaVar.K(str3, false, 220L, t43.h);
            return;
        }
        vnaVar.setTitle(str3);
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (!z) {
            gl.r(this.R);
        }
        yna ynaVar = this.n;
        if (ynaVar != null) {
            ynaVar.b(z);
        }
    }

    public final void i0(boolean z) {
        String G;
        int i;
        ko4 ko4Var = this.P;
        if (ko4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = sc6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = sc6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            ko4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(b0(), arrayList2.size())) {
                    z2 = true;
                }
                ko4 ko4Var2 = this.P;
                if (!z2) {
                    i = 2131745390;
                } else {
                    i = 2131751414;
                }
                ko4Var2.a(sc6.M0(i, null), new odc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                gl.h2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ue4 ue4Var = this.Q;
        if (ue4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = sc6.M0(2131750707, null);
            fsa fsaVar = ue4Var.a;
            fsaVar.setText(M0);
            fsaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = ue4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        id7 id7Var = this.c;
        Spannable A5 = y57.A5(yv3.m(id7Var.b, fontMetricsInt, false, null, 0), id7Var.c, fontMetricsInt, false);
        ue4 ue4Var2 = this.Q;
        SpannableStringBuilder S2 = gl.S2(sc6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = id7Var.n;
        fsa fsaVar2 = ue4Var2.a;
        fsaVar2.setText(S2);
        if (z) {
            b = 26;
        }
        fsaVar2.s = b;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return X(z);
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
