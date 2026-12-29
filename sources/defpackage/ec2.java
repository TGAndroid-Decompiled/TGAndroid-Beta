package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ec2 extends e implements ax7 {
    public lb2 H;
    public long I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public n82 a;
    public ch9 b;
    public nva c;
    public h64 d;
    public u42 e;
    public bxb f;
    public dxb h;
    public bxb n;
    public ze r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(fj6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 26));
        nva a = this.simpleActionBar.E().a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.e = new u42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        h64 h64Var = new h64(context, null);
        this.d = h64Var;
        h64Var.b();
        this.d.setText(fj6.M0(2131747703, null));
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new xb6(1, false));
        ch9 ch9Var2 = this.b;
        n82 n82Var = new n82(this, context, (byte) 1);
        this.a = n82Var;
        ch9Var2.setAdapter(n82Var);
        ch9 ch9Var3 = this.b;
        if (!fj6.a0) {
            i = 2;
        }
        ch9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lb2 lb2Var;
        bxb O0;
        bxb bxbVar = null;
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            long j = dxbVar.id;
            if (j == this.I) {
                this.h = dxbVar;
                m0();
                o0();
                return;
            }
            bxb bxbVar2 = this.n;
            if (bxbVar2 != null && bxbVar2.id == j) {
                try {
                    this.r.dismiss();
                } catch (Throwable unused) {
                }
                this.r = null;
                n0(this.n, false);
                this.n = null;
            }
        } else if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mk7.A5;
            if ((intValue & 8192) != 0 && this.f != null) {
                bxb O02 = getMessagesController().O0(Long.valueOf(this.f.id));
                if (O02 != null) {
                    this.f = O02;
                }
                if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((bxb) this.w.get(0)).id))) != null) {
                    this.w.set(0, O0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        bxbVar = (bxb) this.w.get(0);
                    }
                } else {
                    bxbVar = this.f;
                }
                if (bxbVar != null && (lb2Var = this.H) != null) {
                    if (!this.T) {
                        lb2Var.setJoinRequest(bxbVar.join_request);
                    }
                    if (!this.S) {
                        this.H.setJoinToSend(bxbVar.join_to_send);
                    }
                }
            }
        } else if (i == ex7.A1) {
            if ((-this.I) == ((Long) objArr[0]).longValue()) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var != null && lr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 0);
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, yle.s6));
        arrayList.add(new cne(this.b, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        return arrayList;
    }

    public final void h0(ze[] zeVarArr) {
        try {
            zeVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        zeVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        ex7 f = ex7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ex7.V, this.h, 0, bool, bool);
        nm.i3(new yb2(this, (byte) 1), 1000L);
        if (!this.s) {
            finishFragment();
        }
    }

    public final void i0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ze[] zeVarArr, bxb bxbVar, pj5 pj5Var) {
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Throwable unused) {
            }
            zeVarArr[0] = null;
        }
        this.h.linked_chat_id = bxbVar.id;
        ex7 f = ex7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(ex7.V, this.h, 0, bool, bool);
        nm.i3(new yb2(this, (byte) 0), 1000L);
        if (pj5Var != null) {
            removeSelfFromStack();
            pj5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    public final void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(bxb bxbVar, pj5 pj5Var) {
        if (bxbVar == null) {
            return;
        }
        if (!qe2.T(bxbVar)) {
            getMessagesController().R(getParentActivity(), bxbVar.id, this, new f92(this, pj5Var, (byte) 3), null);
            return;
        }
        ze zeVar = null;
        if (pj5Var == null) {
            zeVar = new ze(3, null, getParentActivity());
        }
        ze[] zeVarArr = {zeVar};
        ?? tLMethod = new TLMethod();
        tLMethod.broadcast = mk7.k1(this.f);
        tLMethod.group = mk7.k1(bxbVar);
        nm.i3(new wb2(this, zeVarArr, getConnectionsManager().sendRequest(tLMethod, new rv0(this, zeVarArr, bxbVar, pj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            bxb O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            nva nvaVar = this.c;
            if (nvaVar != null) {
                nvaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new cnd((byte) 18), new fg(this, (byte) 13));
        }
    }

    public final void n0(bxb bxbVar, boolean z) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        dxb P0 = getMessagesController().P0(bxbVar.id);
        int i6 = 3;
        if (P0 == null) {
            if (z) {
                getMessagesController().h3(0, bxbVar.id, true);
                this.n = bxbVar;
                this.r = new ze(3, null, getParentActivity());
                nm.i3(new yb2(this, (byte) 2), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        ane.X(textView, yle.d5, null);
        textView.setTextSize(1, 16.0f);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!qe2.t0(bxbVar)) {
            a0 = fj6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, bxbVar.title, this.f.title);
        } else {
            boolean t0 = qe2.t0(this.f);
            String str = bxbVar.title;
            bxb bxbVar2 = this.f;
            if (!t0) {
                a0 = fj6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, bxbVar2.title);
            } else {
                a0 = fj6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, bxbVar2.title);
            }
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = h50.l(a0, "\n\n");
            l.append(fj6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(nm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(getParentActivity());
        cg0Var.setRoundRadius(nm.M(20.0f));
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(cg0Var, euh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        sh4.w(textView2, yle.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(bxbVar.title);
        boolean z2 = fj6.a0;
        if (z2) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        int i7 = i4 | 48;
        int i8 = 76;
        if (z2) {
            i5 = 21;
        } else {
            i5 = 76;
        }
        float f = i5;
        if (!z2) {
            i8 = 21;
        }
        frameLayout.addView(textView2, euh.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (fj6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, euh.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        sd0Var.o(bxbVar);
        cg0Var.g(bxbVar, sd0Var);
        alertDialog$Builder.j(fj6.M0(2131751303, null), new ag(this, P0, bxbVar, (byte) 28));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec2.o0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ex7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.A1);
        m0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.a;
        if (n82Var != null) {
            n82Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void p0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.b != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
                if (!this.U || v0 != this.V || v02 != this.W) {
                    this.U = true;
                    this.V = v0;
                    this.W = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            ch9 ch9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = ch9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ch9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ch9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.b.getChildAt(i2);
                            } else {
                                ch9 ch9Var2 = this.b;
                                if (i == 1) {
                                    R = ch9Var2.Z(i2);
                                } else if (i == 2) {
                                    R = ch9Var2.S(i2);
                                } else {
                                    R = ch9Var2.R(i2);
                                }
                            }
                            if (R instanceof fr6) {
                                fr6 fr6Var = (fr6) R;
                                fr6Var.S = true;
                                fr6Var.L = v0;
                                fr6Var.M = v02;
                                if (i != 0) {
                                    ((fr6) R).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
