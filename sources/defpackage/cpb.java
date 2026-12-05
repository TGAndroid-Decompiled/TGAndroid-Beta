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
public final class cpb extends f55 implements nt7 {
    public FrameLayout S;
    public vzc T;
    public s6b U;
    public tra V;
    public fx8 W;
    public View X;
    public dn0 Y;
    public dn0 Z;
    public dn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fx8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public vn l0;
    public vn m0;
    public LinearLayout n0;
    public b61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public wb s0;
    public int b0 = -1;
    public final icb g0 = new icb(this, (byte) 22);

    public cpb() {
        boolean z;
        a.t();
        if (!e21.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void C0() {
        G0();
        td9 td9Var = this.c;
        if (td9Var != null && this.V != null && td9Var.getLayoutParams() != null) {
            int y = a10.y(48.0f, this.c0, -pl.M(8.0f));
            int y2 = a10.y(48.0f, this.d0, -pl.M(8.0f));
            pl.x3(this.c, 0, y, 0, y2);
            td9 td9Var2 = this.c;
            int i = -y;
            td9Var2.setPadding(td9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void D0(ArrayList arrayList, ahc ahcVar) {
        boolean z;
        td9 td9Var;
        tra traVar = this.V;
        if (traVar != null && traVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            o4b v = o4b.v(this.currentAccount, true);
            rfc rfcVar = new rfc(-2);
            rfcVar.c = (tb) super.o0(getParentActivity());
            arrayList.add(rfcVar);
            arrayList.add(rfc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !s55.c(this.currentAccount)) {
                arrayList.add(rfc.D(ag6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || s55.c(this.currentAccount)) {
                    arrayList.add(rfc.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(rfc.n(this.W, -2));
                if (z && (td9Var = this.c) != null) {
                    icb icbVar = this.g0;
                    td9Var.removeCallbacks(icbVar);
                    this.c.post(icbVar);
                    return;
                }
                return;
            }
            arrayList.add(rfc.m(this.h0));
        }
    }

    public final void E0(int i) {
        rfc G;
        wb wbVar = this.s0;
        if (wbVar != null && (G = wbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                o4b.v(this.currentAccount, true).r();
                t05.a1(true, ok0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                o4b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (kh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new oh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        o4b v = o4b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) t6b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        vn vnVar = this.m0;
        if (i > 0) {
            vnVar.setText("≈" + bj0.h().e(i, "USD"));
        } else {
            vnVar.setText(ag6.M0(2131742288, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = ju0.g(this.currentAccount).j(getUserConfig().e(), false);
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

    public final void G0() {
        if (this.X == null) {
            return;
        }
        int M = pl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        H0();
    }

    public final void H0() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        dn0 dn0Var = this.Y;
        float f2 = 0.0f;
        if (dn0Var == null) {
            f = 0.0f;
        } else {
            f = dn0Var.e;
        }
        dn0 dn0Var2 = this.Z;
        if (dn0Var2 != null) {
            f2 = dn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * pl.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        this.H = false;
        this.F = pl.M(238.0f);
        tra traVar = new tra(context);
        this.V = traVar;
        traVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zo5 zo5Var = this.parentLayout;
            if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
                i2 = 0;
            } else {
                i2 = pl.m;
            }
            this.c0 = i2;
            this.d0 = pl.n;
        }
        this.V.setGeometry(new vp8(this, (byte) 23));
        this.V.A(-a10.y(48.0f, this.c0, -pl.M(8.0f)), -a10.y(48.0f, this.d0, -pl.M(8.0f)));
        tra traVar2 = this.V;
        traVar2.getClass();
        int i3 = 8;
        this.W = new fx8((byte) 8, context, traVar2);
        this.U = new s6b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new fx8((byte) 13, context, this);
        super.createView(context);
        e55 e55Var = this.s;
        getBaseSimpleGlass().j(e55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new ch0(this, new o5b(e55Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        tra traVar3 = this.V;
        traVar3.addView(this.X, traVar3.indexOfChild(tabsContainer), j0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        yob yobVar = new yob(this, (byte) 1);
        j63 j63Var = j63.h;
        dn0 dn0Var = new dn0(0, yobVar, j63Var, 380L, false);
        this.Y = dn0Var;
        this.Z = new dn0(1, new yob(this, (byte) 2), j63Var, 380L, false);
        this.a0 = new dn0(2, new yob(this, (byte) 3), j63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        dn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new p6b(this, (byte) 3));
        G0();
        hm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(x1e.l(this.resourceProvider));
        c.r(pl.M(9.66f));
        c.s(pl.M(18.0f));
        tabsContainer.setBackground(c);
        zo5 zo5Var2 = this.parentLayout;
        if (zo5Var2 != null && ((ActionBarLayout) zo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        vzc vzcVar = new vzc(170, context, false);
        this.T = vzcVar;
        vzcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, j0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = ag6.M0(2131749274, null);
        if (s55.c(this.currentAccount)) {
            i = 2131749275;
        } else {
            i = 2131749276;
        }
        j0(M0, pl.F2(pl.P2(ag6.M0(i, null), -1, 0, new yg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new la9(this, (byte) 19));
        this.s.addView(new vm4(getParentActivity()), j0f.c(-1.0f, -1));
        o4b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, pl.M(20.0f), 0, pl.M(10.0f));
        vn vnVar = new vn(getParentActivity(), false, true, false);
        this.l0 = vnVar;
        vnVar.setTypeface(pl.o());
        this.l0.setTextSize(pl.M(32.0f));
        this.l0.setGravity(17);
        jwb.U(this.l0, lvb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        no2 no2Var = new no2(2131231964, 0);
        no2Var.d = false;
        no2Var.I = 0.5f;
        no2Var.J = 0.5f;
        no2Var.r = -pl.M(3.0f);
        no2Var.s = 0.0f;
        this.k0.setSpan(no2Var, 0, 1, 33);
        this.j0.addView(this.l0, j0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        vn vnVar2 = new vn(getParentActivity(), false, false, false);
        this.m0 = vnVar2;
        vnVar2.setTextSize(pl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(ag6.M0(2131742288, null));
        jwb.U(this.m0, lvb.z6, this.resourceProvider);
        this.j0.addView(this.m0, j0f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = s55.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            b61 b61Var = new b61(this.resourceProvider, getParentActivity(), true);
            b61Var.setRoundRadius(24);
            this.o0 = b61Var;
            b61Var.i(ag6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final cpb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    cpb cpbVar = this.b;
                    switch (b) {
                        case 0:
                            b61 b61Var2 = cpbVar.o0;
                            if (b61Var2 != null && !b61Var2.R) {
                                b61Var2.setLoading(true);
                                int currentAccount = cpbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(b61Var2, cpbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new o8d(gg2Var, (byte) 1));
                                return;
                            }
                            return;
                        default:
                            cpbVar.presentFragment(new zt0(1, cpbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, j0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            b61 b61Var2 = new b61(this.resourceProvider, getParentActivity(), true);
            b61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new no2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ag6.M0(2131743638, null));
            b61Var2.i(spannableStringBuilder, false, true);
            b61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final cpb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    cpb cpbVar = this.b;
                    switch (b) {
                        case 0:
                            b61 b61Var22 = cpbVar.o0;
                            if (b61Var22 != null && !b61Var22.R) {
                                b61Var22.setLoading(true);
                                int currentAccount = cpbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(b61Var22, cpbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new o8d(gg2Var, (byte) 1));
                                return;
                            }
                            return;
                        default:
                            cpbVar.presentFragment(new zt0(1, cpbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(b61Var2, j0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, j0f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        LinearLayout linearLayout3 = this.n0;
        if (this.q0) {
            f = 1.0f;
        }
        linearLayout3.setAlpha(f);
        LinearLayout linearLayout4 = this.n0;
        if (this.q0) {
            i3 = 0;
        }
        linearLayout4.setVisibility(i3);
        F0();
        wb wbVar = this.s0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.y3) {
            u0();
            wb wbVar = this.s0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
        } else if (i == rt7.C3) {
            o4b v = o4b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                wb wbVar2 = this.s0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                h0();
            }
        } else if (i == rt7.D3) {
            wb wbVar3 = this.s0;
            if (wbVar3 != null) {
                wbVar3.O(true);
            }
        } else if (i == rt7.B3) {
            F0();
        } else if (i == rt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return lvb.w0(null, lvb.i5, false);
    }

    @Override
    public final void h0() {
        tra traVar;
        super.h0();
        if (this.f0 && (traVar = this.V) != null && this.b0 != -1) {
            traVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, j0f.c(-1.0f, -1));
        this.V.v(this.c, new yob(this, (byte) 0));
        tra traVar = this.V;
        s6b s6bVar = this.U;
        mqc viewPager = s6bVar.getViewPager();
        s6b s6bVar2 = this.U;
        Objects.requireNonNull(s6bVar2);
        traVar.y(s6bVar, viewPager, new eqa(s6bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        tra traVar = this.V;
        if (traVar == null || motionEvent == null || traVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final yd9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new o6b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final g96 l0(Context context) {
        tra traVar = this.V;
        traVar.getClass();
        return new eh2((Object) traVar, (byte) 5);
    }

    @Override
    public final k2b m0() {
        return new apb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final View o0(Context context) {
        throw null;
    }

    @Override
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.y3);
        rt7.f(this.currentAccount).b(this, rt7.B3);
        rt7.f(this.currentAccount).b(this, rt7.C3);
        rt7.f(this.currentAccount).b(this, rt7.D3);
        rt7.f(this.currentAccount).b(this, rt7.F3);
        o4b.v(this.currentAccount, true).Q(true);
        o4b.v(this.currentAccount, true).P();
        ju0.g(this.currentAccount).j(getUserConfig().e(), true);
        o4b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        td9 td9Var = this.c;
        if (td9Var != null) {
            td9Var.removeCallbacks(this.g0);
        }
        rt7.f(this.currentAccount).n(this, rt7.y3);
        rt7.f(this.currentAccount).n(this, rt7.B3);
        rt7.f(this.currentAccount).n(this, rt7.C3);
        rt7.f(this.currentAccount).n(this, rt7.D3);
        rt7.f(this.currentAccount).n(this, rt7.F3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        C0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        vzc vzcVar = this.T;
        if (vzcVar != null) {
            vzcVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vzc vzcVar = this.T;
        if (vzcVar != null) {
            vzcVar.setPaused(false);
        }
    }

    @Override
    public final float q0() {
        td9 td9Var = this.c;
        if (td9Var == null) {
            return 0.0f;
        }
        return td9Var.getY();
    }

    @Override
    public final View r0() {
        return this.V;
    }

    @Override
    public final void s0(boolean z) {
        dn0 dn0Var = this.a0;
        if (dn0Var != null && dn0Var.f != z) {
            dn0Var.a(z, true);
        }
    }

    @Override
    public final void t0(float f) {
        vzc vzcVar = this.T;
        if (vzcVar != null) {
            vzcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void u0() {
        boolean z;
        super.u0();
        tra traVar = this.V;
        if (traVar != null && traVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        td9 td9Var = this.c;
        if (td9Var != null && this.Q >= 0) {
            this.R -= td9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean z0() {
        return true;
    }
}
