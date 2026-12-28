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
public final class dc2 extends e implements uv7 {
    public kb2 H;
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
    public m82 a;
    public kf9 b;
    public tta c;
    public g64 d;
    public t42 e;
    public tub f;
    public vub h;
    public tub n;
    public ze r;
    public boolean s;
    public ArrayList w;
    public boolean x;
    public boolean y;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.p6));
        hashSet.add(Integer.valueOf(aje.o6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.R = false;
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131751312, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 26));
        tta a = this.simpleActionBar.E().a(0, 2131232517);
        a.N();
        a.H0 = new s30(this, (byte) 4);
        this.c = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.e = new t42(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.d = g64Var;
        g64Var.b();
        this.d.setText(ki6.M0(2131747736, null));
        kf9 kf9Var = new kf9(context, null);
        this.b = kf9Var;
        kf9Var.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setEmptyView(this.d);
        this.b.setLayoutManager(new tb6(1, false));
        kf9 kf9Var2 = this.b;
        m82 m82Var = new m82(this, context, (byte) 1);
        this.a = m82Var;
        kf9Var2.setAdapter(m82Var);
        kf9 kf9Var3 = this.b;
        if (!ki6.a0) {
            i = 2;
        }
        kf9Var3.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        this.b.setOnItemClickListener(new t(this, (byte) 11));
        o0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kb2 kb2Var;
        tub O0;
        tub tubVar = null;
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            long j = vubVar.id;
            if (j == this.I) {
                this.h = vubVar;
                m0();
                o0();
                return;
            }
            tub tubVar2 = this.n;
            if (tubVar2 != null && tubVar2.id == j) {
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
            int i3 = gj7.A5;
            if ((intValue & 8192) != 0 && this.f != null) {
                tub O02 = getMessagesController().O0(Long.valueOf(this.f.id));
                if (O02 != null) {
                    this.f = O02;
                }
                if (this.w.size() > 0 && (O0 = getMessagesController().O0(Long.valueOf(((tub) this.w.get(0)).id))) != null) {
                    this.w.set(0, O0);
                }
                if (this.s) {
                    if (this.w.size() > 0) {
                        tubVar = (tub) this.w.get(0);
                    }
                } else {
                    tubVar = this.f;
                }
                if (tubVar != null && (kb2Var = this.H) != null) {
                    if (!this.T) {
                        kb2Var.setJoinRequest(tubVar.join_request);
                    }
                    if (!this.S) {
                        this.H.setJoinToSend(tubVar.join_to_send);
                    }
                }
            }
        } else if (i == yv7.A1) {
            if ((-this.I) == ((Long) objArr[0]).longValue()) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 0);
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, yb2Var, aje.s6));
        arrayList.add(new eke(this.b, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        return arrayList;
    }

    public final void h0(ze[] zeVarArr) {
        try {
            zeVarArr[0].dismiss();
        } catch (Throwable unused) {
        }
        zeVarArr[0] = null;
        this.h.linked_chat_id = 0L;
        yv7 f = yv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yv7.V, this.h, 0, bool, bool);
        nm.i3(new xb2(this, (byte) 1), 1000L);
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

    public final void j0(ze[] zeVarArr, tub tubVar, nj5 nj5Var) {
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Throwable unused) {
            }
            zeVarArr[0] = null;
        }
        this.h.linked_chat_id = tubVar.id;
        yv7 f = yv7.f(this.currentAccount);
        Boolean bool = Boolean.FALSE;
        f.k(yv7.V, this.h, 0, bool, bool);
        nm.i3(new xb2(this, (byte) 0), 1000L);
        if (nj5Var != null) {
            removeSelfFromStack();
            nj5Var.finishFragment();
            return;
        }
        finishFragment();
    }

    public final void k0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void l0(tub tubVar, nj5 nj5Var) {
        if (tubVar == null) {
            return;
        }
        if (!pe2.T(tubVar)) {
            getMessagesController().R(getParentActivity(), tubVar.id, this, new e92(this, nj5Var, (byte) 3), null);
            return;
        }
        ze zeVar = null;
        if (nj5Var == null) {
            zeVar = new ze(3, null, getParentActivity());
        }
        ze[] zeVarArr = {zeVar};
        ?? tLMethod = new TLMethod();
        tLMethod.broadcast = gj7.k1(this.f);
        tLMethod.group = gj7.k1(tubVar);
        nm.i3(new vb2(this, zeVarArr, getConnectionsManager().sendRequest(tLMethod, new rv0(this, zeVarArr, tubVar, nj5Var, (byte) 3), 64), (byte) 1), 500L);
    }

    public final void m0() {
        if (this.h.linked_chat_id != 0) {
            this.w.clear();
            tub O0 = getMessagesController().O0(Long.valueOf(this.h.linked_chat_id));
            if (O0 != null) {
                this.w.add(O0);
            }
            tta ttaVar = this.c;
            if (ttaVar != null) {
                ttaVar.setVisibility(8);
            }
        }
        if (!this.x && this.s && this.h.linked_chat_id == 0) {
            this.x = true;
            getConnectionsManager().sendRequest(new hkd((byte) 18), new fg(this, (byte) 13));
        }
    }

    public final void n0(tub tubVar, boolean z) {
        int i;
        String a0;
        int i2;
        int i3;
        int i4;
        int i5;
        vub P0 = getMessagesController().P0(tubVar.id);
        int i6 = 3;
        if (P0 == null) {
            if (z) {
                getMessagesController().j3(0, tubVar.id, true);
                this.n = tubVar;
                this.r = new ze(3, null, getParentActivity());
                nm.i3(new xb2(this, (byte) 2), 500L);
                return;
            }
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        TextView textView = new TextView(getParentActivity());
        cke.X(textView, aje.d5, null);
        textView.setTextSize(1, 16.0f);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        if (!pe2.t0(tubVar)) {
            a0 = ki6.a0("DiscussionLinkGroupPublicPrivateAlert", null, 2131751299, tubVar.title, this.f.title);
        } else {
            boolean t0 = pe2.t0(this.f);
            String str = tubVar.title;
            tub tubVar2 = this.f;
            if (!t0) {
                a0 = ki6.a0("DiscussionLinkGroupPrivateAlert", null, 2131751301, str, tubVar2.title);
            } else {
                a0 = ki6.a0("DiscussionLinkGroupPublicAlert", null, 2131751300, str, tubVar2.title);
            }
        }
        if (P0.hidden_prehistory) {
            StringBuilder l = h50.l(a0, "\n\n");
            l.append(ki6.M0(2131751302, null));
            a0 = l.toString();
        }
        textView.setText(nm.X2(a0));
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        alertDialog$Builder.n(frameLayout);
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.s(nm.M(12.0f));
        cg0 cg0Var = new cg0(getParentActivity());
        cg0Var.setRoundRadius(nm.M(20.0f));
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout.addView(cg0Var, nqh.d(40, 40.0f, i2 | 48, 22.0f, 5.0f, 22.0f, 0.0f));
        TextView textView2 = new TextView(getParentActivity());
        rh4.w(textView2, aje.y8, null, 1, 20.0f);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 16);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setText(tubVar.title);
        boolean z2 = ki6.a0;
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
        frameLayout.addView(textView2, nqh.d(-1, -2.0f, i7, f, 11.0f, i8, 0.0f));
        if (ki6.a0) {
            i6 = 5;
        }
        frameLayout.addView(textView, nqh.d(-2, -2.0f, i6 | 48, 24.0f, 57.0f, 24.0f, 9.0f));
        sd0Var.o(tubVar);
        cg0Var.g(tubVar, sd0Var);
        alertDialog$Builder.j(ki6.M0(2131751303, null), new ag(this, P0, tubVar, (byte) 28));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(alertDialog$Builder.a);
    }

    public final void o0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dc2.o0():void");
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, yv7.V);
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.A1);
        m0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.V);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.A1);
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.a;
        if (m82Var != null) {
            m82Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            p0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.b != null) {
                int v0 = aje.v0(null, aje.s6, false);
                int v02 = aje.v0(null, aje.h6, false);
                if (!this.U || v0 != this.V || v02 != this.W) {
                    this.U = true;
                    this.V = v0;
                    this.W = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.b.getChildCount();
                        } else {
                            kf9 kf9Var = this.b;
                            if (i == 1) {
                                attachedScrapChildCount = kf9Var.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = kf9Var.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = kf9Var.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.b.getChildAt(i2);
                            } else {
                                kf9 kf9Var2 = this.b;
                                if (i == 1) {
                                    R = kf9Var2.Z(i2);
                                } else if (i == 2) {
                                    R = kf9Var2.S(i2);
                                } else {
                                    R = kf9Var2.R(i2);
                                }
                            }
                            if (R instanceof kq6) {
                                kq6 kq6Var = (kq6) R;
                                kq6Var.S = true;
                                kq6Var.L = v0;
                                kq6Var.M = v02;
                                if (i != 0) {
                                    ((kq6) R).d(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
