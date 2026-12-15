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
public final class urb extends h75 implements nv7 {
    public FrameLayout S;
    public o2d T;
    public i9b U;
    public hua V;
    public pz8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public pz8 h0;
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
    public final x8b g0 = new x8b(this, (byte) 29);

    public urb() {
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
        dg9 dg9Var = this.c;
        if (dg9Var != null && this.V != null && dg9Var.getLayoutParams() != null) {
            int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
            int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
            bm.y3(this.c, 0, z, 0, z2);
            dg9 dg9Var2 = this.c;
            int i = -z;
            dg9Var2.setPadding(dg9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
            this.V.A(i, -z2);
        }
    }

    public final void E0(ArrayList arrayList, rjc rjcVar) {
        boolean z;
        dg9 dg9Var;
        hua huaVar = this.V;
        if (huaVar != null && huaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            d7b v = d7b.v(this.currentAccount, true);
            gic gicVar = new gic(-2);
            gicVar.c = (wb) super.p0(getParentActivity());
            arrayList.add(gicVar);
            arrayList.add(gic.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !u75.c(this.currentAccount)) {
                arrayList.add(gic.E(hi6.M0(2131749252, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || u75.c(this.currentAccount)) {
                    arrayList.add(gic.E(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(gic.n(this.W, -2));
                if (z && (dg9Var = this.c) != null) {
                    x8b x8bVar = this.g0;
                    dg9Var.removeCallbacks(x8bVar);
                    this.c.post(x8bVar);
                    return;
                }
                return;
            }
            arrayList.add(gic.m(this.h0));
        }
    }

    public final void F0(int i) {
        gic G;
        zb zbVar = this.s0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                d7b.v(this.currentAccount, true).r();
                t25.a1(true, zk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                d7b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (lj7.s1(this.currentAccount).x2()) {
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
        d7b v = d7b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) j9b.I0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        jo joVar = this.m0;
        if (i > 0) {
            joVar.setText("≈" + mj0.h().e(i, "USD"));
        } else {
            joVar.setText(hi6.M0(2131742246, null));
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
        hua huaVar = new hua(context);
        this.V = huaVar;
        huaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            fr5 fr5Var = this.parentLayout;
            if (fr5Var != null && ((ActionBarLayout) fr5Var).T0) {
                i3 = 0;
            } else {
                i3 = bm.m;
            }
            this.c0 = i3;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new kx8(this, (byte) 22));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        hua huaVar2 = this.V;
        huaVar2.getClass();
        this.W = new pz8((byte) 9, context, huaVar2);
        this.U = new i9b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new pz8((byte) 14, context, this);
        super.createView(context);
        g75 g75Var = this.s;
        getBaseSimpleGlass().j(g75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new d8b(g75Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        hua huaVar3 = this.V;
        huaVar3.addView(this.X, huaVar3.indexOfChild(tabsContainer), h3f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        qrb qrbVar = new qrb(this, (byte) 1);
        f73 f73Var = f73.h;
        on0 on0Var = new on0(0, qrbVar, f73Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new qrb(this, (byte) 2), f73Var, 380L, false);
        this.a0 = new on0(2, new qrb(this, (byte) 3), f73Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        on0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.k(new n8b(this, (byte) 4));
        H0();
        rm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(q4e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        tabsContainer.setBackground(c);
        fr5 fr5Var2 = this.parentLayout;
        if (fr5Var2 != null && ((ActionBarLayout) fr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        o2d o2dVar = new o2d(170, context, false);
        this.T = o2dVar;
        o2dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, h3f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = hi6.M0(2131749249, null);
        if (u75.c(this.currentAccount)) {
            i = 2131749250;
        } else {
            i = 2131749251;
        }
        k0(M0, bm.G2(bm.Q2(hi6.M0(i, null), -1, 0, new jh1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        this.c.setItemAnimator(ve3Var);
        this.c.setOnItemClickListener(new gc9(this, (byte) 20));
        this.s.addView(new qn4(getParentActivity()), h3f.c(-1.0f, -1));
        d7b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(20.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        ezb.U(this.l0, cyb.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        ip2 ip2Var = new ip2(2131231966, 0);
        ip2Var.d = false;
        ip2Var.I = 0.5f;
        ip2Var.J = 0.5f;
        ip2Var.r = -bm.M(3.0f);
        ip2Var.s = 0.0f;
        this.k0.setSpan(ip2Var, 0, 1, 33);
        this.j0.addView(this.l0, h3f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        jo joVar2 = new jo(getParentActivity(), false, false, false);
        this.m0 = joVar2;
        joVar2.setTextSize(bm.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(hi6.M0(2131742246, null));
        ezb.U(this.m0, cyb.t6, this.resourceProvider);
        this.j0.addView(this.m0, h3f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = u75.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            o61 o61Var = new o61(this.resourceProvider, getParentActivity(), true);
            o61Var.setRoundRadius(24);
            this.o0 = o61Var;
            o61Var.i(hi6.M0(2131749243, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final urb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    urb urbVar = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var2 = urbVar.o0;
                            if (o61Var2 != null && !o61Var2.R) {
                                o61Var2.setLoading(true);
                                int currentAccount = urbVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(o61Var2, urbVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(xg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            urbVar.presentFragment(new ju0(1, urbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, h3f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            o61 o61Var2 = new o61(this.resourceProvider, getParentActivity(), true);
            o61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new ip2(2131231982, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) hi6.M0(2131743600, null));
            o61Var2.i(spannableStringBuilder, false, true);
            o61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final urb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    urb urbVar = this.b;
                    switch (b) {
                        case 0:
                            o61 o61Var22 = urbVar.o0;
                            if (o61Var22 != null && !o61Var22.R) {
                                o61Var22.setLoading(true);
                                int currentAccount = urbVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(o61Var22, urbVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(xg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            urbVar.presentFragment(new ju0(1, urbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(o61Var2, h3f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, h3f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == rv7.y3) {
            v0();
            zb zbVar = this.s0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            i0();
        } else if (i == rv7.C3) {
            d7b v = d7b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                v0();
                zb zbVar2 = this.s0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                i0();
            }
        } else if (i == rv7.D3) {
            zb zbVar3 = this.s0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == rv7.B3) {
            G0();
        } else if (i == rv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            G0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return cyb.v0(null, cyb.c5, false);
    }

    @Override
    public final void i0() {
        hua huaVar;
        super.i0();
        if (this.f0 && (huaVar = this.V) != null && this.b0 != -1) {
            huaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        hua huaVar = this.V;
        if (huaVar == null || motionEvent == null || huaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void j0() {
        this.s.addView(this.V, h3f.c(-1.0f, -1));
        this.V.v(this.c, new qrb(this, (byte) 0));
        hua huaVar = this.V;
        i9b i9bVar = this.U;
        dtc viewPager = i9bVar.getViewPager();
        i9b i9bVar2 = this.U;
        Objects.requireNonNull(i9bVar2);
        huaVar.y(i9bVar, viewPager, new mpa(i9bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(h3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final ig9 l0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new f9b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final nb6 m0(Context context) {
        hua huaVar = this.V;
        huaVar.getClass();
        return new wh2((Object) huaVar, (byte) 5);
    }

    @Override
    public final z4b n0() {
        return new srb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.y3);
        rv7.f(this.currentAccount).b(this, rv7.B3);
        rv7.f(this.currentAccount).b(this, rv7.C3);
        rv7.f(this.currentAccount).b(this, rv7.D3);
        rv7.f(this.currentAccount).b(this, rv7.F3);
        d7b.v(this.currentAccount, true).Q(true);
        d7b.v(this.currentAccount, true).P();
        tu0.g(this.currentAccount).j(getUserConfig().e(), true);
        d7b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dg9 dg9Var = this.c;
        if (dg9Var != null) {
            dg9Var.removeCallbacks(this.g0);
        }
        rv7.f(this.currentAccount).n(this, rv7.y3);
        rv7.f(this.currentAccount).n(this, rv7.B3);
        rv7.f(this.currentAccount).n(this, rv7.C3);
        rv7.f(this.currentAccount).n(this, rv7.D3);
        rv7.f(this.currentAccount).n(this, rv7.F3);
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
        o2d o2dVar = this.T;
        if (o2dVar != null) {
            o2dVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        o2d o2dVar = this.T;
        if (o2dVar != null) {
            o2dVar.setPaused(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    @Override
    public final float r0() {
        dg9 dg9Var = this.c;
        if (dg9Var == null) {
            return 0.0f;
        }
        return dg9Var.getY();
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
        o2d o2dVar = this.T;
        if (o2dVar != null) {
            o2dVar.setHeaderTilt(f * 70.0f);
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
        hua huaVar = this.V;
        if (huaVar != null && huaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        dg9 dg9Var = this.c;
        if (dg9Var != null && this.Q >= 0) {
            this.R -= dg9Var.getPaddingTop();
        }
    }
}
