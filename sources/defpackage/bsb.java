package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class bsb extends k75 implements qv7 {
    public FrameLayout S;
    public t2d T;
    public l9b U;
    public kua V;
    public sz8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public sz8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public jo m0;
    public LinearLayout n0;
    public o61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public zb s0;
    public int b0 = -1;
    public final wrb g0 = new wrb(this, (byte) 0);

    public bsb() {
        boolean z;
        a.t();
        if (!o21.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.i0 = z;
        this.N = true;
    }

    @Override
    public final boolean A0() {
        return true;
    }

    public final void D0() {
        H0();
        gg9 gg9Var = this.c;
        if (gg9Var != null && this.V != null && gg9Var.getLayoutParams() != null) {
            int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
            int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
            bm.y3(this.c, 0, z, 0, z2);
            gg9 gg9Var2 = this.c;
            int i = -z;
            gg9Var2.setPadding(gg9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
            this.V.A(i, -z2);
        }
    }

    public final void E0(ArrayList arrayList, vjc vjcVar) {
        boolean z;
        gg9 gg9Var;
        kua kuaVar = this.V;
        if (kuaVar != null && kuaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            g7b v = g7b.v(this.currentAccount, true);
            kic kicVar = new kic(-2);
            kicVar.c = (wb) super.p0(getParentActivity());
            arrayList.add(kicVar);
            arrayList.add(kic.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !x75.c(this.currentAccount)) {
                arrayList.add(kic.E(ki6.M0(2131749252, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || x75.c(this.currentAccount)) {
                    arrayList.add(kic.E(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(kic.n(this.W, -2));
                if (z && (gg9Var = this.c) != null) {
                    wrb wrbVar = this.g0;
                    gg9Var.removeCallbacks(wrbVar);
                    this.c.post(wrbVar);
                    return;
                }
                return;
            }
            arrayList.add(kic.m(this.h0));
        }
    }

    public final void F0(int i) {
        kic G;
        zb zbVar = this.s0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                g7b.v(this.currentAccount, true).r();
                w25.a1(true, zk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                g7b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (oj7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new zh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void G0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        g7b v = g7b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) m9b.I0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        jo joVar = this.m0;
        if (i > 0) {
            joVar.setText("≈" + mj0.h().e(i, "USD"));
        } else {
            joVar.setText(ki6.M0(2131742246, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = tu0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.r0) {
            if (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
                z = false;
            }
            if (this.q0 == z) {
                return;
            }
            this.q0 = z;
            this.n0.animate().cancel();
            LinearLayout linearLayout = this.n0;
            if (!z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.n0;
            float f = 1.0f;
            if (z) {
                linearLayout2.setAlpha(0.0f);
                this.n0.animate().alpha(1.0f).start();
                return;
            }
            if (!z) {
                f = 0.0f;
            }
            linearLayout2.setAlpha(f);
        }
    }

    public final void H0() {
        if (this.X == null) {
            return;
        }
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        I0();
    }

    public final void I0() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        on0 on0Var = this.Y;
        float f2 = 0.0f;
        if (on0Var == null) {
            f = 0.0f;
        } else {
            f = on0Var.e;
        }
        on0 on0Var2 = this.Z;
        if (on0Var2 != null) {
            f2 = on0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * bm.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.H = false;
        this.F = bm.M(238.0f);
        kua kuaVar = new kua(context);
        this.V = kuaVar;
        kuaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            ir5 ir5Var = this.parentLayout;
            if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
                i3 = 0;
            } else {
                i3 = bm.m;
            }
            this.c0 = i3;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new nx8(this, (byte) 22));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        kua kuaVar2 = this.V;
        kuaVar2.getClass();
        this.W = new sz8((byte) 9, context, kuaVar2);
        this.U = new l9b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new sz8((byte) 14, context, this);
        super.createView(context);
        j75 j75Var = this.s;
        getBaseSimpleGlass().j(j75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new h8b(j75Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        kua kuaVar3 = this.V;
        kuaVar3.addView(this.X, kuaVar3.indexOfChild(tabsContainer), l3f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        xrb xrbVar = new xrb(this, (byte) 1);
        f73 f73Var = f73.h;
        on0 on0Var = new on0(0, xrbVar, f73Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new xrb(this, (byte) 2), f73Var, 380L, false);
        this.a0 = new on0(2, new xrb(this, (byte) 3), f73Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        on0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.k(new r8b(this, (byte) 4));
        H0();
        rm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(u4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        tabsContainer.setBackground(c);
        ir5 ir5Var2 = this.parentLayout;
        if (ir5Var2 != null && ((ActionBarLayout) ir5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        t2d t2dVar = new t2d(170, context, false);
        this.T = t2dVar;
        t2dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, l3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = ki6.M0(2131749249, null);
        if (x75.c(this.currentAccount)) {
            i = 2131749250;
        } else {
            i = 2131749251;
        }
        k0(M0, bm.G2(bm.Q2(ki6.M0(i, null), -1, 0, new jh1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnItemClickListener(new jc9(this, (byte) 20));
        this.s.addView(new rn4(getParentActivity()), l3f.c(-1.0f, -1));
        g7b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(20.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        izb.U(this.l0, gyb.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        ip2 ip2Var = new ip2(2131231966, 0);
        ip2Var.d = false;
        ip2Var.I = 0.5f;
        ip2Var.J = 0.5f;
        ip2Var.r = -bm.M(3.0f);
        ip2Var.s = 0.0f;
        this.k0.setSpan(ip2Var, 0, 1, 33);
        this.j0.addView(this.l0, l3f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        jo joVar2 = new jo(getParentActivity(), false, false, false);
        this.m0 = joVar2;
        joVar2.setTextSize(bm.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(ki6.M0(2131742246, null));
        izb.U(this.m0, gyb.t6, this.resourceProvider);
        this.j0.addView(this.m0, l3f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = x75.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            o61 o61Var = new o61(this.resourceProvider, getParentActivity(), true);
            o61Var.setRoundRadius(24);
            this.o0 = o61Var;
            o61Var.i(ki6.M0(2131749243, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final bsb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    bsb bsbVar = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var2 = bsbVar.o0;
                            if (o61Var2 != null && !o61Var2.R) {
                                o61Var2.setLoading(true);
                                int currentAccount = bsbVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(o61Var2, bsbVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(xg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            bsbVar.presentFragment(new ju0(1, bsbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, l3f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            o61 o61Var2 = new o61(this.resourceProvider, getParentActivity(), true);
            o61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new ip2(2131231982, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131743600, null));
            o61Var2.i(spannableStringBuilder, false, true);
            o61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final bsb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    bsb bsbVar = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var22 = bsbVar.o0;
                            if (o61Var22 != null && !o61Var22.R) {
                                o61Var22.setLoading(true);
                                int currentAccount = bsbVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(o61Var22, bsbVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(xg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            bsbVar.presentFragment(new ju0(1, bsbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(o61Var2, l3f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, l3f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        LinearLayout linearLayout3 = this.n0;
        if (this.q0) {
            f = 1.0f;
        }
        linearLayout3.setAlpha(f);
        LinearLayout linearLayout4 = this.n0;
        if (this.q0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout4.setVisibility(i2);
        G0();
        zb zbVar = this.s0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.y3) {
            v0();
            zb zbVar = this.s0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            i0();
        } else if (i == uv7.C3) {
            g7b v = g7b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                v0();
                zb zbVar2 = this.s0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                i0();
            }
        } else if (i == uv7.D3) {
            zb zbVar3 = this.s0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == uv7.B3) {
            G0();
        } else if (i == uv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            G0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return gyb.v0(null, gyb.c5, false);
    }

    @Override
    public final void i0() {
        kua kuaVar;
        super.i0();
        if (this.f0 && (kuaVar = this.V) != null && this.b0 != -1) {
            kuaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        kua kuaVar = this.V;
        if (kuaVar == null || motionEvent == null || kuaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void j0() {
        this.s.addView(this.V, l3f.c(-1.0f, -1));
        this.V.v(this.c, new xrb(this, (byte) 0));
        kua kuaVar = this.V;
        l9b l9bVar = this.U;
        htc viewPager = l9bVar.getViewPager();
        l9b l9bVar2 = this.U;
        Objects.requireNonNull(l9bVar2);
        kuaVar.y(l9bVar, viewPager, new ppa(l9bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(l3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final lg9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new i9b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final qb6 m0(Context context) {
        kua kuaVar = this.V;
        kuaVar.getClass();
        return new wh2((Object) kuaVar, (byte) 5);
    }

    @Override
    public final c5b n0() {
        return new zrb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.y3);
        uv7.f(this.currentAccount).b(this, uv7.B3);
        uv7.f(this.currentAccount).b(this, uv7.C3);
        uv7.f(this.currentAccount).b(this, uv7.D3);
        uv7.f(this.currentAccount).b(this, uv7.F3);
        g7b.v(this.currentAccount, true).Q(true);
        g7b.v(this.currentAccount, true).P();
        tu0.g(this.currentAccount).j(getUserConfig().e(), true);
        g7b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gg9 gg9Var = this.c;
        if (gg9Var != null) {
            gg9Var.removeCallbacks(this.g0);
        }
        uv7.f(this.currentAccount).n(this, uv7.y3);
        uv7.f(this.currentAccount).n(this, uv7.B3);
        uv7.f(this.currentAccount).n(this, uv7.C3);
        uv7.f(this.currentAccount).n(this, uv7.D3);
        uv7.f(this.currentAccount).n(this, uv7.F3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        D0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        t2d t2dVar = this.T;
        if (t2dVar != null) {
            t2dVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        t2d t2dVar = this.T;
        if (t2dVar != null) {
            t2dVar.setPaused(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    @Override
    public final float r0() {
        gg9 gg9Var = this.c;
        if (gg9Var == null) {
            return 0.0f;
        }
        return gg9Var.getY();
    }

    @Override
    public final View s0() {
        return this.V;
    }

    @Override
    public final void t0(boolean z) {
        on0 on0Var = this.a0;
        if (on0Var != null && on0Var.f != z) {
            on0Var.a(z, true);
        }
    }

    @Override
    public final void u0(float f) {
        t2d t2dVar = this.T;
        if (t2dVar != null) {
            t2dVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void v0() {
        boolean z;
        super.v0();
        kua kuaVar = this.V;
        if (kuaVar != null && kuaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        gg9 gg9Var = this.c;
        if (gg9Var != null && this.Q >= 0) {
            this.R -= gg9Var.getPaddingTop();
        }
    }
}
