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
public final class cqb extends p65 implements nu7 {
    public FrameLayout S;
    public m0d T;
    public s7b U;
    public vsa V;
    public ly8 W;
    public View X;
    public on0 Y;
    public on0 Z;
    public on0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public ly8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public io m0;
    public LinearLayout n0;
    public l61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public yb s0;
    public int b0 = -1;
    public final lab g0 = new lab(this, (byte) 26);

    public cqb() {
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
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.V != null && ye9Var.getLayoutParams() != null) {
            int y = j10.y(48.0f, this.c0, -am.M(8.0f));
            int y2 = j10.y(48.0f, this.d0, -am.M(8.0f));
            am.y3(this.c, 0, y, 0, y2);
            ye9 ye9Var2 = this.c;
            int i = -y;
            ye9Var2.setPadding(ye9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void E0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        ye9 ye9Var;
        vsa vsaVar = this.V;
        if (vsaVar != null && vsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            o5b v = o5b.v(this.currentAccount, true);
            ggc ggcVar = new ggc(-2);
            ggcVar.c = (vb) super.p0(getParentActivity());
            arrayList.add(ggcVar);
            arrayList.add(ggc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !c75.c(this.currentAccount)) {
                arrayList.add(ggc.D(jh6.M0(2131749261, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || c75.c(this.currentAccount)) {
                    arrayList.add(ggc.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(ggc.n(this.W, -2));
                if (z && (ye9Var = this.c) != null) {
                    lab labVar = this.g0;
                    ye9Var.removeCallbacks(labVar);
                    this.c.post(labVar);
                    return;
                }
                return;
            }
            arrayList.add(ggc.m(this.h0));
        }
    }

    public final void F0(int i) {
        ggc G;
        yb ybVar = this.s0;
        if (ybVar != null && (G = ybVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                o5b.v(this.currentAccount, true).r();
                d25.a1(true, zk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                o5b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (li7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new wh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void G0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        o5b v = o5b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) t7b.I0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        io ioVar = this.m0;
        if (i > 0) {
            ioVar.setText("≈" + mj0.h().e(i, "USD"));
        } else {
            ioVar.setText(jh6.M0(2131742266, null));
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
        int M = am.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * am.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.H = false;
        this.F = am.M(238.0f);
        vsa vsaVar = new vsa(context);
        this.V = vsaVar;
        vsaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            iq5 iq5Var = this.parentLayout;
            if (iq5Var != null && ((ActionBarLayout) iq5Var).T0) {
                i3 = 0;
            } else {
                i3 = am.m;
            }
            this.c0 = i3;
            this.d0 = am.n;
        }
        this.V.setGeometry(new q79(this, (byte) 19));
        this.V.A(-j10.y(48.0f, this.c0, -am.M(8.0f)), -j10.y(48.0f, this.d0, -am.M(8.0f)));
        vsa vsaVar2 = this.V;
        vsaVar2.getClass();
        this.W = new ly8((byte) 9, context, vsaVar2);
        this.U = new s7b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new ly8((byte) 14, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new o6b(o65Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        vsa vsaVar3 = this.V;
        vsaVar3.addView(this.X, vsaVar3.indexOfChild(tabsContainer), b1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        ypb ypbVar = new ypb(this, (byte) 1);
        r63 r63Var = r63.h;
        on0 on0Var = new on0(0, ypbVar, r63Var, 380L, false);
        this.Y = on0Var;
        this.Z = new on0(1, new ypb(this, (byte) 2), r63Var, 380L, false);
        this.a0 = new on0(2, new ypb(this, (byte) 3), r63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        on0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new y6b(this, (byte) 4));
        H0();
        rm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(o2e.l(this.resourceProvider));
        c.r(am.M(9.66f));
        c.s(am.M(18.0f));
        tabsContainer.setBackground(c);
        iq5 iq5Var2 = this.parentLayout;
        if (iq5Var2 != null && ((ActionBarLayout) iq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        m0d m0dVar = new m0d(170, context, false);
        this.T = m0dVar;
        m0dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, b1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = jh6.M0(2131749258, null);
        if (c75.c(this.currentAccount)) {
            i = 2131749259;
        } else {
            i = 2131749260;
        }
        k0(M0, am.G2(am.Q2(jh6.M0(i, null), -1, 0, new gh1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63Var);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        this.c.setOnItemClickListener(new cb9(this, (byte) 20));
        this.s.addView(new an4(getParentActivity()), b1f.c(-1.0f, -1));
        o5b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, am.M(20.0f), 0, am.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(am.o());
        this.l0.setTextSize(am.M(32.0f));
        this.l0.setGravity(17);
        hxb.U(this.l0, jwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        wo2 wo2Var = new wo2(2131231966, 0);
        wo2Var.d = false;
        wo2Var.I = 0.5f;
        wo2Var.J = 0.5f;
        wo2Var.r = -am.M(3.0f);
        wo2Var.s = 0.0f;
        this.k0.setSpan(wo2Var, 0, 1, 33);
        this.j0.addView(this.l0, b1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        io ioVar2 = new io(getParentActivity(), false, false, false);
        this.m0 = ioVar2;
        ioVar2.setTextSize(am.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(jh6.M0(2131742266, null));
        hxb.U(this.m0, jwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, b1f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = c75.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var.setRoundRadius(24);
            this.o0 = l61Var;
            l61Var.i(jh6.M0(2131749252, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final cqb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    cqb cqbVar = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var2 = cqbVar.o0;
                            if (l61Var2 != null && !l61Var2.R) {
                                l61Var2.setLoading(true);
                                int currentAccount = cqbVar.getCurrentAccount();
                                og2 og2Var = new og2(l61Var2, cqbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new sf(og2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            cqbVar.presentFragment(new ju0(1, cqbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, b1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new wo2(2131231982, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) jh6.M0(2131743616, null));
            l61Var2.i(spannableStringBuilder, false, true);
            l61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final cqb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    cqb cqbVar = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var22 = cqbVar.o0;
                            if (l61Var22 != null && !l61Var22.R) {
                                l61Var22.setLoading(true);
                                int currentAccount = cqbVar.getCurrentAccount();
                                og2 og2Var = new og2(l61Var22, cqbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new sf(og2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            cqbVar.presentFragment(new ju0(1, cqbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(l61Var2, b1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, b1f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        yb ybVar = this.s0;
        if (ybVar != null) {
            ybVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.y3) {
            v0();
            yb ybVar = this.s0;
            if (ybVar != null) {
                ybVar.O(true);
            }
            i0();
        } else if (i == ru7.C3) {
            o5b v = o5b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                v0();
                yb ybVar2 = this.s0;
                if (ybVar2 != null) {
                    ybVar2.O(false);
                }
                i0();
            }
        } else if (i == ru7.D3) {
            yb ybVar3 = this.s0;
            if (ybVar3 != null) {
                ybVar3.O(true);
            }
        } else if (i == ru7.B3) {
            G0();
        } else if (i == ru7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            G0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return jwb.x0(null, jwb.i5, false);
    }

    @Override
    public final void i0() {
        vsa vsaVar;
        super.i0();
        if (this.f0 && (vsaVar = this.V) != null && this.b0 != -1) {
            vsaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        vsa vsaVar = this.V;
        if (vsaVar == null || motionEvent == null || vsaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void j0() {
        this.s.addView(this.V, b1f.c(-1.0f, -1));
        this.V.v(this.c, new ypb(this, (byte) 0));
        vsa vsaVar = this.V;
        s7b s7bVar = this.U;
        crc viewPager = s7bVar.getViewPager();
        s7b s7bVar2 = this.U;
        Objects.requireNonNull(s7bVar2);
        vsaVar.y(s7bVar, viewPager, new una(s7bVar2, (byte) 28));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new p7b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = ybVar;
        ybVar.r = false;
        return ybVar;
    }

    @Override
    public final pa6 m0(Context context) {
        vsa vsaVar = this.V;
        vsaVar.getClass();
        return new mh2((Object) vsaVar, (byte) 5);
    }

    @Override
    public final k3b n0() {
        return new aqb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean o0() {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.y3);
        ru7.f(this.currentAccount).b(this, ru7.B3);
        ru7.f(this.currentAccount).b(this, ru7.C3);
        ru7.f(this.currentAccount).b(this, ru7.D3);
        ru7.f(this.currentAccount).b(this, ru7.F3);
        o5b.v(this.currentAccount, true).Q(true);
        o5b.v(this.currentAccount, true).P();
        tu0.g(this.currentAccount).j(getUserConfig().e(), true);
        o5b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ye9 ye9Var = this.c;
        if (ye9Var != null) {
            ye9Var.removeCallbacks(this.g0);
        }
        ru7.f(this.currentAccount).n(this, ru7.y3);
        ru7.f(this.currentAccount).n(this, ru7.B3);
        ru7.f(this.currentAccount).n(this, ru7.C3);
        ru7.f(this.currentAccount).n(this, ru7.D3);
        ru7.f(this.currentAccount).n(this, ru7.F3);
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
        m0d m0dVar = this.T;
        if (m0dVar != null) {
            m0dVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m0d m0dVar = this.T;
        if (m0dVar != null) {
            m0dVar.setPaused(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    @Override
    public final float r0() {
        ye9 ye9Var = this.c;
        if (ye9Var == null) {
            return 0.0f;
        }
        return ye9Var.getY();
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
        m0d m0dVar = this.T;
        if (m0dVar != null) {
            m0dVar.setHeaderTilt(f * 70.0f);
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
        vsa vsaVar = this.V;
        if (vsaVar != null && vsaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        ye9 ye9Var = this.c;
        if (ye9Var != null && this.Q >= 0) {
            this.R -= ye9Var.getPaddingTop();
        }
    }
}
