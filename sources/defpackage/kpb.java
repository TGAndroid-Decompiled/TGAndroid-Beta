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
public final class kpb extends l55 implements ut7 {
    public FrameLayout S;
    public c0d T;
    public b7b U;
    public gsa V;
    public ox8 W;
    public View X;
    public in0 Y;
    public in0 Z;
    public in0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ox8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public ao l0;
    public ao m0;
    public LinearLayout n0;
    public g61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public yb s0;
    public int b0 = -1;
    public final rcb g0 = new rcb(this, (byte) 22);

    public kpb() {
        boolean z;
        a.t();
        if (!j21.a()) {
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
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.V != null && ce9Var.getLayoutParams() != null) {
            int y = f10.y(48.0f, this.c0, -ul.M(8.0f));
            int y2 = f10.y(48.0f, this.d0, -ul.M(8.0f));
            ul.x3(this.c, 0, y, 0, y2);
            ce9 ce9Var2 = this.c;
            int i = -y;
            ce9Var2.setPadding(ce9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void D0(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        ce9 ce9Var;
        gsa gsaVar = this.V;
        if (gsaVar != null && gsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            x4b v = x4b.v(this.currentAccount, true);
            yfc yfcVar = new yfc(-2);
            yfcVar.c = (vb) super.o0(getParentActivity());
            arrayList.add(yfcVar);
            arrayList.add(yfc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !y55.c(this.currentAccount)) {
                arrayList.add(yfc.D(fg6.M0(2131749278, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || y55.c(this.currentAccount)) {
                    arrayList.add(yfc.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(yfc.n(this.W, -2));
                if (z && (ce9Var = this.c) != null) {
                    rcb rcbVar = this.g0;
                    ce9Var.removeCallbacks(rcbVar);
                    this.c.post(rcbVar);
                    return;
                }
                return;
            }
            arrayList.add(yfc.m(this.h0));
        }
    }

    public final void E0(int i) {
        yfc G;
        yb ybVar = this.s0;
        if (ybVar != null && (G = ybVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                x4b.v(this.currentAccount, true).r();
                z05.a1(true, tk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                x4b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (qh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new uh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        x4b v = x4b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) c7b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        ao aoVar = this.m0;
        if (i > 0) {
            aoVar.setText("≈" + gj0.h().e(i, "USD"));
        } else {
            aoVar.setText(fg6.M0(2131742289, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = ou0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        int M = ul.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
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
        in0 in0Var = this.Y;
        float f2 = 0.0f;
        if (in0Var == null) {
            f = 0.0f;
        } else {
            f = in0Var.e;
        }
        in0 in0Var2 = this.Z;
        if (in0Var2 != null) {
            f2 = in0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * ul.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.H = false;
        this.F = ul.M(238.0f);
        gsa gsaVar = new gsa(context);
        this.V = gsaVar;
        gsaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && ((ActionBarLayout) fp5Var).T0) {
                i3 = 0;
            } else {
                i3 = ul.m;
            }
            this.c0 = i3;
            this.d0 = ul.n;
        }
        this.V.setGeometry(new cp8(this, (byte) 22));
        this.V.A(-f10.y(48.0f, this.c0, -ul.M(8.0f)), -f10.y(48.0f, this.d0, -ul.M(8.0f)));
        gsa gsaVar2 = this.V;
        gsaVar2.getClass();
        this.W = new ox8((byte) 9, context, gsaVar2);
        this.U = new b7b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ox8((byte) 14, context, this);
        super.createView(context);
        k55 k55Var = this.s;
        getBaseSimpleGlass().j(k55Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new gh0(this, new x5b(k55Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        gsa gsaVar3 = this.V;
        gsaVar3.addView(this.X, gsaVar3.indexOfChild(tabsContainer), n0f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        gpb gpbVar = new gpb(this, (byte) 1);
        n63 n63Var = n63.h;
        in0 in0Var = new in0(0, gpbVar, n63Var, 380L, false);
        this.Y = in0Var;
        this.Z = new in0(1, new gpb(this, (byte) 2), n63Var, 380L, false);
        this.a0 = new in0(2, new gpb(this, (byte) 3), n63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        in0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new y6b(this, (byte) 3));
        G0();
        lm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(c2e.l(this.resourceProvider));
        c.r(ul.M(9.66f));
        c.s(ul.M(18.0f));
        tabsContainer.setBackground(c);
        fp5 fp5Var2 = this.parentLayout;
        if (fp5Var2 != null && ((ActionBarLayout) fp5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        c0d c0dVar = new c0d(170, context, false);
        this.T = c0dVar;
        c0dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, n0f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = fg6.M0(2131749275, null);
        if (y55.c(this.currentAccount)) {
            i = 2131749276;
        } else {
            i = 2131749277;
        }
        j0(M0, ul.F2(ul.P2(fg6.M0(i, null), -1, 0, new eh1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63Var);
        ee3Var.n(350L);
        this.c.setItemAnimator(ee3Var);
        this.c.setOnItemClickListener(new ua9(this, (byte) 19));
        this.s.addView(new xm4(getParentActivity()), n0f.c(-1.0f, -1));
        x4b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ul.M(20.0f), 0, ul.M(10.0f));
        ao aoVar = new ao(getParentActivity(), false, true, false);
        this.l0 = aoVar;
        aoVar.setTypeface(ul.o());
        this.l0.setTextSize(ul.M(32.0f));
        this.l0.setGravity(17);
        qwb.U(this.l0, svb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        ro2 ro2Var = new ro2(2131231964, 0);
        ro2Var.d = false;
        ro2Var.I = 0.5f;
        ro2Var.J = 0.5f;
        ro2Var.r = -ul.M(3.0f);
        ro2Var.s = 0.0f;
        this.k0.setSpan(ro2Var, 0, 1, 33);
        this.j0.addView(this.l0, n0f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        ao aoVar2 = new ao(getParentActivity(), false, false, false);
        this.m0 = aoVar2;
        aoVar2.setTextSize(ul.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(fg6.M0(2131742289, null));
        qwb.U(this.m0, svb.z6, this.resourceProvider);
        this.j0.addView(this.m0, n0f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = y55.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            g61 g61Var = new g61(this.resourceProvider, getParentActivity(), true);
            g61Var.setRoundRadius(24);
            this.o0 = g61Var;
            g61Var.i(fg6.M0(2131749269, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final kpb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    kpb kpbVar = this.b;
                    switch (b) {
                        case 0:
                            g61 g61Var2 = kpbVar.o0;
                            if (g61Var2 != null && !g61Var2.R) {
                                g61Var2.setLoading(true);
                                int currentAccount = kpbVar.getCurrentAccount();
                                lg2 lg2Var = new lg2(g61Var2, kpbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new nf(lg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            kpbVar.presentFragment(new eu0(1, kpbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, n0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            g61 g61Var2 = new g61(this.resourceProvider, getParentActivity(), true);
            g61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new ro2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) fg6.M0(2131743639, null));
            g61Var2.i(spannableStringBuilder, false, true);
            g61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final kpb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    kpb kpbVar = this.b;
                    switch (b) {
                        case 0:
                            g61 g61Var22 = kpbVar.o0;
                            if (g61Var22 != null && !g61Var22.R) {
                                g61Var22.setLoading(true);
                                int currentAccount = kpbVar.getCurrentAccount();
                                lg2 lg2Var = new lg2(g61Var22, kpbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new nf(lg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            kpbVar.presentFragment(new eu0(1, kpbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(g61Var2, n0f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, n0f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        F0();
        yb ybVar = this.s0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.y3) {
            u0();
            yb ybVar = this.s0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            h0();
        } else if (i == yt7.C3) {
            x4b v = x4b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                yb ybVar2 = this.s0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                h0();
            }
        } else if (i == yt7.D3) {
            yb ybVar3 = this.s0;
            if (ybVar3 != null) {
                ybVar3.O(true);
            }
        } else if (i == yt7.B3) {
            F0();
        } else if (i == yt7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return svb.x0(null, svb.i5, false);
    }

    @Override
    public final void h0() {
        gsa gsaVar;
        super.h0();
        if (this.f0 && (gsaVar = this.V) != null && this.b0 != -1) {
            gsaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, n0f.c(-1.0f, -1));
        this.V.v(this.c, new gpb(this, (byte) 0));
        gsa gsaVar = this.V;
        b7b b7bVar = this.U;
        tqc viewPager = b7bVar.getViewPager();
        b7b b7bVar2 = this.U;
        Objects.requireNonNull(b7bVar2);
        gsaVar.y(b7bVar, viewPager, new rqa(b7bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        gsa gsaVar = this.V;
        if (gsaVar == null || motionEvent == null || gsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final ie9 k0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new x6b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override
    public final l96 l0(Context context) {
        gsa gsaVar = this.V;
        gsaVar.getClass();
        return new jh2((Object) gsaVar, (byte) 5);
    }

    @Override
    public final t2b m0() {
        return new ipb(getParentActivity(), 75, 1);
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
        yt7.f(this.currentAccount).b(this, yt7.y3);
        yt7.f(this.currentAccount).b(this, yt7.B3);
        yt7.f(this.currentAccount).b(this, yt7.C3);
        yt7.f(this.currentAccount).b(this, yt7.D3);
        yt7.f(this.currentAccount).b(this, yt7.F3);
        x4b.v(this.currentAccount, true).Q(true);
        x4b.v(this.currentAccount, true).P();
        ou0.g(this.currentAccount).j(getUserConfig().e(), true);
        x4b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ce9 ce9Var = this.c;
        if (ce9Var != null) {
            ce9Var.removeCallbacks(this.g0);
        }
        yt7.f(this.currentAccount).n(this, yt7.y3);
        yt7.f(this.currentAccount).n(this, yt7.B3);
        yt7.f(this.currentAccount).n(this, yt7.C3);
        yt7.f(this.currentAccount).n(this, yt7.D3);
        yt7.f(this.currentAccount).n(this, yt7.F3);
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
        c0d c0dVar = this.T;
        if (c0dVar != null) {
            c0dVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        c0d c0dVar = this.T;
        if (c0dVar != null) {
            c0dVar.setPaused(false);
        }
    }

    @Override
    public final float q0() {
        ce9 ce9Var = this.c;
        if (ce9Var == null) {
            return 0.0f;
        }
        return ce9Var.getY();
    }

    @Override
    public final View r0() {
        return this.V;
    }

    @Override
    public final void s0(boolean z) {
        in0 in0Var = this.a0;
        if (in0Var != null && in0Var.f != z) {
            in0Var.a(z, true);
        }
    }

    @Override
    public final void t0(float f) {
        c0d c0dVar = this.T;
        if (c0dVar != null) {
            c0dVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void u0() {
        boolean z;
        super.u0();
        gsa gsaVar = this.V;
        if (gsaVar != null && gsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ce9 ce9Var = this.c;
        if (ce9Var != null && this.Q >= 0) {
            this.R -= ce9Var.getPaddingTop();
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
