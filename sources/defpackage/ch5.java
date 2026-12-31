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
import org.telegram.ui.ActionBar.e;
public final class ch5 extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public woa P;
    public boolean Q;
    public final boolean R;
    public ah5 S;
    public FrameLayout a;
    public r5b b;
    public zm4 c;
    public rb9 d;
    public st e;
    public bh5 f;
    public l86 h;
    public int n;
    public dpd r;
    public boolean s;
    public lqb w;
    public final long x;
    public int y;

    public ch5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        if (this.R) {
            i = 2131749085;
        } else {
            i = 2131749039;
        }
        poaVar.setTitle(rf6.M0(i, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 27));
        woa a = this.simpleActionBar.E().a(0, 2131232517);
        this.P = a;
        a.O();
        a.H0 = new n30(this, (byte) 12);
        this.P.setSearchFieldHint(rf6.M0(2131745365, null));
        this.e = new st((byte) 11, context, this);
        this.f = new bh5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.d = rb9Var;
        rb9Var.z1();
        this.d.setSectionsDrawBackground(true);
        ad3 ad3Var = new ad3();
        ad3Var.n(200L);
        ad3Var.m = true;
        this.d.setItemAnimator(ad3Var);
        l86 l86Var = new l86();
        this.h = l86Var;
        l86Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        bwe.h(ave.X5, null, frameLayout2);
        zm4 zm4Var = new zm4(context, getResourceProvider());
        this.c = zm4Var;
        zm4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(pm.q.y / pm.O(58.0f)));
        this.a.addView(this.c, g2i.c(-1.0f, -1));
        r5b r5bVar = new r5b(context, this.c, 1, null);
        this.b = r5bVar;
        c27.r(r5bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new si4(this, (byte) 6));
        this.d.setOnScrollListener(new qo2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.z0) {
            if (((Integer) objArr[0]).intValue() == l0()) {
                s0(true);
            }
        } else if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.x) {
                if (this.w == null && k0(lqbVar) != null) {
                    this.r = cw6.e0(this.currentAccount).b0(k0(lqbVar));
                }
                this.w = lqbVar;
                s0(true);
            }
        } else if (i == ws7.D0) {
            long longValue = ((Long) objArr[0]).longValue();
            if (k0(this.w) != null && k0(this.w).id == longValue) {
                s0(true);
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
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

    public final rzc k0(lqb lqbVar) {
        if (lqbVar == null) {
            return null;
        }
        if (this.R) {
            return lqbVar.emojiset;
        }
        return lqbVar.stickerset;
    }

    public final int l0() {
        if (this.R) {
            return 5;
        }
        return 0;
    }

    public final void m0(int i, View view) {
        if (getParentActivity() != null) {
            if (this.Q) {
                if (i > this.f.d.size()) {
                    boolean a = ((j6b) view).a();
                    bh5 bh5Var = this.f;
                    o0((dpd) bh5Var.e.get((i - bh5Var.d.size()) - 1), a, false);
                    return;
                } else if (i != this.f.d.size()) {
                    o0((dpd) this.f.d.get(i), ((j6b) view).a(), true);
                    return;
                } else {
                    return;
                }
            }
            if (i >= this.I && i < this.J) {
                o0((dpd) cw6.e0(this.currentAccount).u0(l0()).get(i - this.I), ((j6b) view).a(), false);
            }
            if (i == this.N) {
                o0(this.r, true, false);
            }
        }
    }

    public final void n0(jxb jxbVar) {
        if (jxbVar == null) {
            dpd dpdVar = this.r;
            boolean z = this.R;
            if (dpdVar == null) {
                lqb lqbVar = this.w;
                if (z) {
                    lqbVar.emojiset = null;
                } else {
                    lqbVar.stickerset = null;
                }
            } else {
                rzc rzcVar = dpdVar.set;
                lqb lqbVar2 = this.w;
                if (z) {
                    lqbVar2.emojiset = rzcVar;
                } else {
                    lqbVar2.stickerset = rzcVar;
                }
                cw6 e0 = cw6.e0(this.currentAccount);
                dpd dpdVar2 = this.r;
                e0.Q.k(dpdVar2.set.id, dpdVar2);
            }
            t0();
            lqb lqbVar3 = this.w;
            if (z) {
                rzc rzcVar2 = lqbVar3.emojiset;
                int i = lqbVar3.flags2;
                if (rzcVar2 != null) {
                    lqbVar3.flags2 = i | 1024;
                } else {
                    lqbVar3.flags2 = i & (-1025);
                }
            } else {
                rzc rzcVar3 = lqbVar3.stickerset;
                int i2 = lqbVar3.flags;
                if (rzcVar3 == null) {
                    lqbVar3.flags = i2 | 256;
                } else {
                    lqbVar3.flags = i2 & (-257);
                }
            }
            wi7.c0(this.currentAccount).U1(this.w, false);
            ws7.f(this.currentAccount).k(ws7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
            ws7.f(this.currentAccount).k(ws7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
            finishFragment();
        } else if (getParentActivity() != null) {
            Activity parentActivity = getParentActivity();
            Toast.makeText(parentActivity, rf6.M0(2131751028, null) + "\n" + jxbVar.text, 0).show();
        }
    }

    public final void o0(dpd dpdVar, boolean z, boolean z2) {
        q6c q6cVar;
        dpd dpdVar2;
        if (z2) {
            ?? tLObject = new TLObject();
            tLObject.short_name = dpdVar.set.short_name;
            q6cVar = tLObject;
        } else {
            q6cVar = null;
        }
        Activity parentActivity = getParentActivity();
        if (!z2) {
            dpdVar2 = dpdVar;
        } else {
            dpdVar2 = null;
        }
        l7b l7bVar = new l7b(parentActivity, this, q6cVar, dpdVar2, null, null);
        l7bVar.W1 = new yy(this, z, dpdVar);
        l7bVar.P0();
        pm.x1(getParentActivity().getCurrentFocus());
        l7bVar.show();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        cw6.e0(this.currentAccount).E(l0());
        ws7.f(this.currentAccount).b(this, ws7.z0);
        ws7.f(this.currentAccount).b(this, ws7.V);
        ws7.f(this.currentAccount).b(this, ws7.D0);
        s0(true);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        lqb lqbVar;
        TLMethod<?> tLMethod;
        dpd dpdVar;
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.z0);
        ws7.f(this.currentAccount).n(this, ws7.V);
        ws7.f(this.currentAccount).n(this, ws7.D0);
        if ((this.r != null || this.s) && (lqbVar = this.w) != null) {
            if (k0(lqbVar) == null || (dpdVar = this.r) == null || dpdVar.set.id != k0(this.w).id) {
                if (k0(this.w) != null || this.r != null) {
                    boolean z = this.R;
                    long j = this.x;
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = gg7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod2.stickerset = new TLObject();
                            tLMethod = tLMethod2;
                        } else {
                            ?? tLObject = new TLObject();
                            tLMethod2.stickerset = tLObject;
                            rzc rzcVar = this.r.set;
                            tLObject.id = rzcVar.id;
                            tLObject.access_hash = rzcVar.access_hash;
                            tLMethod = tLMethod2;
                        }
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        tLMethod3.channel = gg7.w1(this.currentAccount).j1(j);
                        if (this.s) {
                            tLMethod3.stickerset = new TLObject();
                            tLMethod = tLMethod3;
                        } else {
                            SharedPreferences.Editor edit = gg7.w1(this.currentAccount).e4.edit();
                            edit.remove("group_hide_stickers_" + this.w.id).apply();
                            ?? tLObject2 = new TLObject();
                            tLMethod3.stickerset = tLObject2;
                            rzc rzcVar2 = this.r.set;
                            tLObject2.id = rzcVar2.id;
                            tLObject2.access_hash = rzcVar2.access_hash;
                            tLMethod = tLMethod3;
                        }
                    }
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new zg5(this, (byte) 0));
                }
            }
        }
    }

    public final void p0(dpd dpdVar) {
        int i = this.n;
        if (dpdVar == null) {
            if (this.r != null) {
                os2.v(null, 2131749020, j41.b0(this), 2131624000, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = dpdVar;
            this.s = false;
            os2.v(null, 2131749020, j41.b0(this), 2131624000, 36);
        }
        t0();
        r0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((j6b) childAt).b(false, true);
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
                        ((j6b) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void q0(lqb lqbVar) {
        this.w = lqbVar;
        if (k0(lqbVar) != null) {
            this.r = cw6.e0(this.currentAccount).b0(k0(this.w));
        }
    }

    public final void r0(dpd dpdVar, boolean z) {
        boolean z2;
        if (!this.R) {
            return;
        }
        int i = this.N;
        boolean z3 = true;
        if (dpdVar != null) {
            if (i == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.r = dpdVar;
            s0(false);
            st stVar = this.e;
            int i2 = this.N;
            if (z2) {
                stVar.i(i2);
            } else {
                stVar.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            ah5 ah5Var = this.S;
            ah5Var.b = true;
            ah5Var.invalidate();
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
        s0(false);
        ah5 ah5Var2 = this.S;
        ah5Var2.b = false;
        ah5Var2.invalidate();
    }

    public final void s0(boolean z) {
        st stVar;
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
        ArrayList u0 = cw6.e0(this.currentAccount).u0(l0());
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
        t0();
        if (z && (stVar = this.e) != null) {
            stVar.f();
        }
    }

    public final void t0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch5.t0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ch5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
