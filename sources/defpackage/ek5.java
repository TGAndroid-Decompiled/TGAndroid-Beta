package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ek5 extends e implements ax7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public nva P;
    public boolean Q;
    public final boolean R;
    public bk5 S;
    public FrameLayout a;
    public scb b;
    public lp4 c;
    public ch9 d;
    public ck5 e;
    public dk5 f;
    public xb6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public dxb w;
    public final long x;
    public int y;

    public ek5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    public static int i0(ek5 ek5Var) {
        return ek5Var.currentAccount;
    }

    public static int j0(ek5 ek5Var) {
        return ek5Var.currentAccount;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.Di));
        hashSet.add(Integer.valueOf(yle.Ei));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        gva gvaVar = this.simpleActionBar;
        if (this.R) {
            i = 2131749085;
        } else {
            i = 2131749039;
        }
        gvaVar.setTitle(fj6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 27));
        nva a = this.simpleActionBar.E().a(0, 2131232517);
        this.P = a;
        a.O();
        a.H0 = new s30(this, (byte) 12);
        this.P.setSearchFieldHint(fj6.M0(2131745365, null));
        this.e = new ck5(this, context);
        this.f = new dk5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.d = ch9Var;
        ch9Var.z1();
        this.d.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.n(200L);
        re3Var.m = true;
        this.d.setItemAnimator(re3Var);
        xb6 xb6Var = new xb6();
        this.h = xb6Var;
        xb6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        ane.h(yle.X5, null, frameLayout2);
        lp4 lp4Var = new lp4(context, getResourceProvider());
        this.c = lp4Var;
        lp4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(nm.q.y / nm.O(58.0f)));
        this.a.addView(this.c, euh.c(-1.0f, -1));
        scb scbVar = new scb(context, this.c, 1, null);
        this.b = scbVar;
        cc7.b(scbVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, euh.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new el4(this, (byte) 6));
        this.d.setOnScrollListener(new fq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.z0) {
            if (((Integer) objArr[0]).intValue() == m0()) {
                t0(true);
            }
        } else if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.x) {
                if (this.w == null && l0(dxbVar) != null) {
                    this.r = zz6.e0(this.currentAccount).b0(l0(dxbVar));
                }
                this.w = dxbVar;
                t0(true);
            }
        } else if (i == ex7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (l0(this.w) != null && l0(this.w).id == longValue) {
                t0(true);
            }
        }
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final TLRPC.StickerSet l0(dxb dxbVar) {
        if (dxbVar == null) {
            return null;
        }
        if (this.R) {
            return dxbVar.emojiset;
        }
        return dxbVar.stickerset;
    }

    public final int m0() {
        if (this.R) {
            return 5;
        }
        return 0;
    }

    public final void n0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.Q) {
                if (i > this.f.d.size()) {
                    boolean a = ((kdb) view).a();
                    dk5 dk5Var = this.f;
                    p0((TLRPC.TL_messages_stickerSet) dk5Var.e.get((i - dk5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    p0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((kdb) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.I && i < this.J) {
                p0((TLRPC.TL_messages_stickerSet) zz6.e0(this.currentAccount).u0(m0()).get(i - this.I), ((kdb) view).a(), false);
            }
            if (i == this.N) {
                p0(this.r, true, false);
            }
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            boolean z = this.R;
            if (tL_messages_stickerSet == null) {
                dxb dxbVar = this.w;
                if (z) {
                    dxbVar.emojiset = null;
                } else {
                    dxbVar.stickerset = null;
                }
            } else {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                dxb dxbVar2 = this.w;
                if (z) {
                    dxbVar2.emojiset = stickerSet;
                } else {
                    dxbVar2.stickerset = stickerSet;
                }
                zz6 e0 = zz6.e0(this.currentAccount);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
                e0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
            }
            u0();
            dxb dxbVar3 = this.w;
            if (z) {
                TLRPC.StickerSet stickerSet2 = dxbVar3.emojiset;
                int i = dxbVar3.flags2;
                if (stickerSet2 != null) {
                    dxbVar3.flags2 = i | 1024;
                } else {
                    dxbVar3.flags2 = i & (-1025);
                }
            } else {
                TLRPC.StickerSet stickerSet3 = dxbVar3.stickerset;
                int i2 = dxbVar3.flags;
                if (stickerSet3 == null) {
                    dxbVar3.flags = i2 | 256;
                } else {
                    dxbVar3.flags = i2 & (-257);
                }
            }
            cn7.c0(this.currentAccount).U1(this.w, false);
            ex7.f(this.currentAccount).k(ex7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            ex7.f(this.currentAccount).k(ex7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, fj6.M0(2131751028, null) + "\n" + tL_error.text, 0).show();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        zz6.e0(this.currentAccount).E(m0());
        ex7.f(this.currentAccount).b(this, ex7.z0);
        ex7.f(this.currentAccount).b(this, ex7.V);
        ex7.f(this.currentAccount).b(this, ex7.D0);
        t0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        dxb dxbVar;
        TLMethod<?> tLMethod;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.z0);
        ex7.f(this.currentAccount).n(this, ex7.V);
        ex7.f(this.currentAccount).n(this, ex7.D0);
        if ((this.r != null || this.s) && (dxbVar = this.w) != null) {
            if (l0(dxbVar) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != l0(this.w).id) {
                if (l0(this.w) != null || this.r != null) {
                    boolean z = this.R;
                    long j = this.x;
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = mk7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod2.stickerset = new TLObject();
                            tLMethod = tLMethod2;
                        } else {
                            ?? tLObject = new TLObject();
                            tLMethod2.stickerset = tLObject;
                            TLRPC.StickerSet stickerSet = this.r.set;
                            tLObject.id = stickerSet.id;
                            tLObject.access_hash = stickerSet.access_hash;
                            tLMethod = tLMethod2;
                        }
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = mk7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod3.stickerset = new TLObject();
                            tLMethod = tLMethod3;
                        } else {
                            SharedPreferences.Editor edit = mk7.w1(this.currentAccount).e4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            ?? tLObject2 = new TLObject();
                            tLMethod3.stickerset = tLObject2;
                            TLRPC.StickerSet stickerSet2 = this.r.set;
                            tLObject2.id = stickerSet2.id;
                            tLObject2.access_hash = stickerSet2.access_hash;
                            tLMethod = tLMethod3;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new yj5(this, (byte) 0));
                }
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        oac oacVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
        if (z2) {
            ?? tLObject = new TLObject();
            tLObject.short_name = tL_messages_stickerSet.set.short_name;
            oacVar = tLObject;
        } else {
            oacVar = null;
        }
        Activity parentActivity = getParentActivity();
        if (!z2) {
            tL_messages_stickerSet2 = tL_messages_stickerSet;
        } else {
            tL_messages_stickerSet2 = null;
        }
        meb mebVar = new meb(parentActivity, this, oacVar, tL_messages_stickerSet2, null, null);
        mebVar.W1 = new zj5(this, z, tL_messages_stickerSet);
        mebVar.P0();
        nm.x1(getParentActivity().getCurrentFocus());
        mebVar.show();
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                eu2.v(null, 2131749020, v41.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            eu2.v(null, 2131749020, v41.b0(this), 2131624000, 36);
        }
        u0();
        s0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((kdb) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.I + i);
        }
        if (this.n != -1) {
            if (!this.Q) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.W(childAt2).b() == this.I + this.n) {
                        ((kdb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void r0(dxb dxbVar) {
        this.w = dxbVar;
        if (l0(dxbVar) != null) {
            this.r = zz6.e0(this.currentAccount).b0(l0(this.w));
        }
    }

    public final void s0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        boolean z2;
        if (!this.R) {
            return;
        }
        int i = this.N;
        boolean z3 = true;
        if (tL_messages_stickerSet != null) {
            if (i == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r = tL_messages_stickerSet;
            t0(false);
            ck5 ck5Var = this.e;
            int i2 = this.N;
            if (z2) {
                ck5Var.i(i2);
            } else {
                ck5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            bk5 bk5Var = this.S;
            bk5Var.b = true;
            bk5Var.invalidate();
            return;
        }
        if (i <= 0) {
            z3 = false;
        }
        this.r = null;
        if (z3) {
            this.e.s(i);
            if (z) {
                this.e.g(this.M);
            }
        }
        t0(false);
        bk5 bk5Var2 = this.S;
        bk5Var2.b = false;
        bk5Var2.invalidate();
    }

    public final void t0(boolean z) {
        ck5 ck5Var;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.K = 0;
        if (this.R) {
            this.L = 0;
            int i = 2;
            this.K = 2;
            this.M = 1;
            if (this.r != null) {
                this.K = 3;
                this.N = 2;
                i = 3;
            }
            this.K = i + 1;
            this.O = i;
        }
        ArrayList u0 = zz6.e0(this.currentAccount).u0(m0());
        if (!u0.isEmpty()) {
            int i2 = this.K;
            int i3 = i2 + 1;
            this.K = i3;
            this.H = i2;
            this.I = i3;
            this.J = u0.size() + i3;
            this.K = u0.size() + this.K;
        } else {
            this.H = -1;
            this.I = -1;
            this.J = -1;
        }
        int i4 = this.K;
        this.K = i4 + 1;
        this.y = i4;
        u0();
        if (z && (ck5Var = this.e) != null) {
            ck5Var.f();
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek5.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ek5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
