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
public final class ikb extends j25 implements ap7 {
    public FrameLayout S;
    public uuc T;
    public a2b U;
    public ina V;
    public vs8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public vs8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public hn m0;
    public LinearLayout n0;
    public d51 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public vb s0;
    public int b0 = -1;
    public final ibb g0 = new ibb(this, (byte) 13);

    public ikb() {
        boolean z;
        a.t();
        if (!g11.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void B0() {
        F0();
        l99 l99Var = this.c;
        if (l99Var != null && this.V != null && l99Var.getLayoutParams() != null) {
            int y = b00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = b00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            l99 l99Var2 = this.c;
            int i = -y;
            l99Var2.setPadding(l99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void C0(ArrayList arrayList, ccc cccVar) {
        boolean z;
        l99 l99Var;
        ina inaVar = this.V;
        if (inaVar != null && inaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            wza v = wza.v(this.currentAccount, true);
            tac tacVar = new tac(-2);
            tacVar.c = (sb) super.m0(getParentActivity());
            arrayList.add(tacVar);
            arrayList.add(tac.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !w25.c(this.currentAccount)) {
                arrayList.add(tac.C(sc6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || w25.c(this.currentAccount)) {
                    arrayList.add(tac.C(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(tac.n(this.W, -2));
                if (z && (l99Var = this.c) != null) {
                    ibb ibbVar = this.g0;
                    l99Var.removeCallbacks(ibbVar);
                    this.c.post(ibbVar);
                    return;
                }
                return;
            }
            arrayList.add(tac.m(this.h0));
        }
    }

    public final void D0(int i) {
        tac G;
        vb vbVar = this.s0;
        if (vbVar != null && (G = vbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                wza.v(this.currentAccount, true).r();
                yx4.g1(true, pj0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                wza.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (ce7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new pg1(getUserConfig().e()));
                }
            }
        }
    }

    public final void E0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        wza v = wza.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) b2b.G0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        hn hnVar = this.m0;
        if (i > 0) {
            hnVar.setText("≈" + di0.h().e(i, "USD"));
        } else {
            hnVar.setText(sc6.M0(2131742412, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = kt0.g(this.currentAccount).j(getUserConfig().e(), false);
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

    public final void F0() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        G0();
    }

    public final void G0() {
        float f;
        View view = this.X;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.Y;
        float f2 = 0.0f;
        if (fm0Var == null) {
            f = 0.0f;
        } else {
            f = fm0Var.e;
        }
        fm0 fm0Var2 = this.Z;
        if (fm0Var2 != null) {
            f2 = fm0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * gl.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        this.H = false;
        this.F = gl.M(238.0f);
        ina inaVar = new ina(context);
        this.V = inaVar;
        inaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
                i2 = 0;
            } else {
                i2 = gl.m;
            }
            this.c0 = i2;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new gh9(this, (byte) 15));
        this.V.A(-b00.y(48.0f, this.c0, -gl.M(8.0f)), -b00.y(48.0f, this.d0, -gl.M(8.0f)));
        ina inaVar2 = this.V;
        inaVar2.getClass();
        int i3 = 8;
        this.W = new vs8((byte) 8, context, inaVar2);
        this.U = new a2b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new vs8((byte) 14, context, this);
        super.createView(context);
        i25 i25Var = this.s;
        getBaseSimpleGlass().h(i25Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new y0b(i25Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        ina inaVar3 = this.V;
        inaVar3.addView(this.X, inaVar3.indexOfChild(tabsContainer), que.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        ekb ekbVar = new ekb(this, (byte) 1);
        t43 t43Var = t43.h;
        fm0 fm0Var = new fm0(0, ekbVar, t43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new ekb(this, (byte) 2), t43Var, 380L, false);
        this.a0 = new fm0(2, new ekb(this, (byte) 3), t43Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.z()) {
            z = false;
        } else {
            z = true;
        }
        fm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new v6b(this, (byte) 1));
        F0();
        jl0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(awd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        tabsContainer.setBackground(c);
        vl5 vl5Var2 = this.parentLayout;
        if (vl5Var2 != null && ((ActionBarLayout) vl5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        uuc uucVar = new uuc(170, context, false);
        this.T = uucVar;
        uucVar.setStarParticlesView(this.e);
        this.S.addView(this.T, que.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = sc6.M0(2131749274, null);
        if (w25.c(this.currentAccount)) {
            i = 2131749275;
        } else {
            i = 2131749276;
        }
        h0(M0, gl.E2(gl.O2(sc6.M0(i, null), -1, 0, new zf1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43Var);
        ic3Var.n(350L);
        this.c.setItemAnimator(ic3Var);
        this.c.setOnItemClickListener(new b69(this, (byte) 19));
        this.s.addView(new pk4(getParentActivity()), que.c(-1.0f, -1));
        wza.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(20.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        nrb.U(this.l0, pqb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        fn2 fn2Var = new fn2(2131231964, 0);
        fn2Var.d = false;
        fn2Var.I = 0.5f;
        fn2Var.J = 0.5f;
        fn2Var.r = -gl.M(3.0f);
        fn2Var.s = 0.0f;
        this.k0.setSpan(fn2Var, 0, 1, 33);
        this.j0.addView(this.l0, que.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        hn hnVar2 = new hn(getParentActivity(), false, false, false);
        this.m0 = hnVar2;
        hnVar2.setTextSize(gl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(sc6.M0(2131742412, null));
        nrb.U(this.m0, pqb.z6, this.resourceProvider);
        this.j0.addView(this.m0, que.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = w25.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
            d51Var.setRoundRadius(24);
            this.o0 = d51Var;
            d51Var.i(sc6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final ikb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ikb ikbVar = this.b;
                    switch (b) {
                        case 0:
                            d51 d51Var2 = ikbVar.o0;
                            if (d51Var2 != null && !d51Var2.R) {
                                d51Var2.setLoading(true);
                                int currentAccount = ikbVar.getCurrentAccount();
                                ze2 ze2Var = new ze2(d51Var2, ikbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(ze2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            ikbVar.presentFragment(new at0(1, ikbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, que.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
            d51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new fn2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) sc6.M0(2131743689, null));
            d51Var2.i(spannableStringBuilder, false, true);
            d51Var2.setOnClickListener(new View.OnClickListener(this) {
                public final ikb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ikb ikbVar = this.b;
                    switch (b) {
                        case 0:
                            d51 d51Var22 = ikbVar.o0;
                            if (d51Var22 != null && !d51Var22.R) {
                                d51Var22.setLoading(true);
                                int currentAccount = ikbVar.getCurrentAccount();
                                ze2 ze2Var = new ze2(d51Var22, ikbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(ze2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            ikbVar.presentFragment(new at0(1, ikbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(d51Var2, que.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, que.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        E0();
        vb vbVar = this.s0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.x3) {
            s0();
            vb vbVar = this.s0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            f0();
        } else if (i == ep7.B3) {
            wza v = wza.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                s0();
                vb vbVar2 = this.s0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                f0();
            }
        } else if (i == ep7.C3) {
            vb vbVar3 = this.s0;
            if (vbVar3 != null) {
                vbVar3.O(true);
            }
        } else if (i == ep7.A3) {
            E0();
        } else if (i == ep7.E3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            E0();
        }
    }

    @Override
    public final void f0() {
        ina inaVar;
        super.f0();
        if (this.f0 && (inaVar = this.V) != null && this.b0 != -1) {
            inaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void g0() {
        this.s.addView(this.V, que.c(-1.0f, -1));
        this.V.v(this.c, new ekb(this, (byte) 0));
        ina inaVar = this.V;
        a2b a2bVar = this.U;
        mlc viewPager = a2bVar.getViewPager();
        a2b a2bVar2 = this.U;
        Objects.requireNonNull(a2bVar2);
        inaVar.y(a2bVar, viewPager, new qia(a2bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        B0();
    }

    @Override
    public final int getNavigationBarColor() {
        return pqb.w0(null, pqb.i5, false);
    }

    @Override
    public final r99 i0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new bbb(this, (byte) 3), getResourceProvider(), (byte) 5);
        this.s0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ina inaVar = this.V;
        if (inaVar == null || motionEvent == null || inaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final a66 j0(Context context) {
        ina inaVar = this.V;
        inaVar.getClass();
        return new xf2((Object) inaVar, (byte) 5);
    }

    @Override
    public final sxa k0() {
        return new gkb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean l0() {
        return false;
    }

    @Override
    public final View m0(Context context) {
        throw null;
    }

    @Override
    public final float o0() {
        l99 l99Var = this.c;
        if (l99Var == null) {
            return 0.0f;
        }
        return l99Var.getY();
    }

    @Override
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.x3);
        ep7.f(this.currentAccount).b(this, ep7.A3);
        ep7.f(this.currentAccount).b(this, ep7.B3);
        ep7.f(this.currentAccount).b(this, ep7.C3);
        ep7.f(this.currentAccount).b(this, ep7.E3);
        wza.v(this.currentAccount, true).Q(true);
        wza.v(this.currentAccount, true).P();
        kt0.g(this.currentAccount).j(getUserConfig().e(), true);
        wza.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        l99 l99Var = this.c;
        if (l99Var != null) {
            l99Var.removeCallbacks(this.g0);
        }
        ep7.f(this.currentAccount).n(this, ep7.x3);
        ep7.f(this.currentAccount).n(this, ep7.A3);
        ep7.f(this.currentAccount).n(this, ep7.B3);
        ep7.f(this.currentAccount).n(this, ep7.C3);
        ep7.f(this.currentAccount).n(this, ep7.E3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        B0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        uuc uucVar = this.T;
        if (uucVar != null) {
            uucVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        uuc uucVar = this.T;
        if (uucVar != null) {
            uucVar.setPaused(false);
        }
    }

    @Override
    public final View p0() {
        return this.V;
    }

    @Override
    public final void q0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var != null && fm0Var.f != z) {
            fm0Var.a(z, true);
        }
    }

    @Override
    public final void r0(float f) {
        uuc uucVar = this.T;
        if (uucVar != null) {
            uucVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void s0() {
        boolean z;
        super.s0();
        ina inaVar = this.V;
        if (inaVar != null && inaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        l99 l99Var = this.c;
        if (l99Var != null && this.Q >= 0) {
            this.R -= l99Var.getPaddingTop();
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean y0() {
        return true;
    }
}
