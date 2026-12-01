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
public final class ig4 extends e {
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
    public mp4 P;
    public wf4 Q;
    public final px3 R;
    public stb a;
    public hg4 b;
    public final lf7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public nqa n;
    public int r;
    public long s;
    public long w;
    public shc x;
    public shc y;

    public ig4(lf7 lf7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.R = new px3(this, (byte) 21);
        this.c = lf7Var;
        this.d = tL_exportedChatlistInvite;
    }

    public final boolean Y(boolean z) {
        if (this.e.isEmpty() || !this.G) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(2131743482, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131743481, null);
            alertDialog$Builder.j(ve6.M0(2131754201, null), new ed(this) {
                public final ig4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    ig4 ig4Var = this.b;
                    switch (b) {
                        case 0:
                            ig4Var.g0();
                            return;
                        default:
                            ig4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(ve6.M0(2131747299, null), new ed(this) {
                public final ig4 b;

                {
                    this.b = this;
                }

                @Override
                public final void r(hd hdVar2, int i) {
                    byte b = r2;
                    ig4 ig4Var = this.b;
                    switch (b) {
                        case 0:
                            ig4Var.g0();
                            return;
                        default:
                            ig4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(hdVar);
        }
        return false;
    }

    public final void Z() {
        boolean z;
        nqa nqaVar = this.n;
        if (this.G && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        nqaVar.a(z, true);
    }

    public final void a0() {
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
                    if (!arrayList.contains(Long.valueOf(bh3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.G = false;
                Z();
            }
        }
    }

    public final void b0(mp4 mp4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(c0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(c0(), arrayList2.size())) {
            i = 2131751414;
        } else {
            i = 2131745390;
        }
        mp4Var.a(ve6.M0(i, null), new kd7(this, mp4Var, z, (byte) 19));
        this.G = true;
        a0();
        Z();
        j0(true);
        k0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof bg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((bg5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int c0() {
        gt2 gt2Var;
        boolean p = getUserConfig().p();
        fr frVar = getMessagesController().l4;
        if (p) {
            gt2Var = frVar.l1;
        } else {
            gt2Var = frVar.k1;
        }
        return gt2Var.f();
    }

    @Override
    public final boolean canBeginSlide() {
        return Y(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig4.createView(android.content.Context):android.view.View");
    }

    public final String d0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void e0(int i, View view) {
        String M0;
        String str;
        ig4 ig4Var;
        if (getParentActivity() != null && (view instanceof bg5)) {
            Long l = (Long) this.h.get(i - this.M);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.G = true;
                Z();
                ((bg5) view).c(false, true);
                ig4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > c0()) {
                    showDialog(new p76(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                ig4Var = this;
                arrayList.add(l);
                ig4Var.G = true;
                ig4Var.Z();
                ((bg5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                gl.B3(i2, view, null);
                jx0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = ve6.M0(2131750727, null);
                    } else {
                        str = ve6.M0(2131750695, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (ae2.V(M02)) {
                        if (ae2.t0(M02)) {
                            M0 = ve6.M0(2131750725, null);
                        } else {
                            M0 = ve6.M0(2131750698, null);
                        }
                    } else if (ae2.t0(M02)) {
                        M0 = ve6.M0(2131750714, null);
                    } else {
                        M0 = ve6.M0(2131750697, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    p31.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            ig4Var.a0();
            ig4Var.j0(true);
            ig4Var.k0();
        }
    }

    public final void f0(TLRPC.TL_error tL_error) {
        ig4 ig4Var;
        i0(false);
        this.E = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new p76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            ig4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                ig4Var.showDialog(new p76(4, ig4Var.currentAccount, null, ig4Var.getParentActivity(), ig4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                ig4Var.showDialog(new p76(13, ig4Var.currentAccount, null, ig4Var.getParentActivity(), ig4Var));
                return;
            }
        } else {
            ig4Var = this;
        }
        ig4Var.finishFragment();
    }

    public final void g0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.E && this.G) {
            i0(true);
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
            tL_chatlists_editExportedInvite.slug = d0();
            tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tL_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new tf4(this, (byte) 1));
            shc shcVar = this.y;
            if (shcVar != null) {
                shcVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = ve6.M0(2131750661, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        kqa kqaVar = this.simpleActionBar;
        if (z) {
            kqaVar.getClass();
            q53 q53Var = q53.h;
            if (!kqaVar.O()) {
                kqaVar.setTitle(str3);
                return;
            } else {
                kqaVar.c.e(str3, false, 220L, q53Var);
                return;
            }
        }
        kqaVar.setTitle(str3);
    }

    public final void i0(boolean z) {
        if (!z) {
            gl.r(this.R);
        }
        nqa nqaVar = this.n;
        if (nqaVar != null) {
            nqaVar.b(z);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        String G;
        int i;
        mp4 mp4Var = this.P;
        if (mp4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = ve6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = ve6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            mp4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(c0(), arrayList2.size())) {
                    z2 = true;
                }
                mp4 mp4Var2 = this.P;
                if (!z2) {
                    i = 2131745390;
                } else {
                    i = 2131751414;
                }
                mp4Var2.a(ve6.M0(i, null), new agc((byte) 19, this, z2));
            } else {
                this.P.a("", null);
            }
            if (z) {
                gl.h2(((Object) this.P.a.getText()) + ", " + ((Object) this.P.b.getText()));
            }
        }
    }

    public final void k0() {
        wf4 wf4Var = this.Q;
        if (wf4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = ve6.M0(2131750707, null);
            rua ruaVar = wf4Var.a;
            ruaVar.setText(M0);
            ruaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = wf4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        lf7 lf7Var = this.c;
        Spannable A5 = a87.A5(zw3.m(lf7Var.b, fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        wf4 wf4Var2 = this.Q;
        SpannableStringBuilder S2 = gl.S2(ve6.F("FilterInviteHeader", this.e.size(), A5));
        boolean z = lf7Var.n;
        rua ruaVar2 = wf4Var2.a;
        ruaVar2.setText(S2);
        if (z) {
            b = 26;
        }
        ruaVar2.s = b;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return Y(z);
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
