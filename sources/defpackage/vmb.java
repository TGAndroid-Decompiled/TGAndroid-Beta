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
public final class vmb extends c45 implements jr7 {
    public FrameLayout S;
    public ixc T;
    public k4b U;
    public wpa V;
    public hv8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public hv8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public hn m0;
    public LinearLayout n0;
    public o51 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public vb s0;
    public int b0 = -1;
    public final ubb g0 = new ubb(this, (byte) 16);

    public vmb() {
        boolean z;
        a.t();
        if (!r11.a()) {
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
        tb9 tb9Var = this.c;
        if (tb9Var != null && this.V != null && tb9Var.getLayoutParams() != null) {
            int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
            int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
            gl.w3(this.c, 0, y, 0, y2);
            tb9 tb9Var2 = this.c;
            int i = -y;
            tb9Var2.setPadding(tb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void C0(ArrayList arrayList, oec oecVar) {
        boolean z;
        tb9 tb9Var;
        wpa wpaVar = this.V;
        if (wpaVar != null && wpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            i2b v = i2b.v(this.currentAccount, true);
            fdc fdcVar = new fdc(-2);
            fdcVar.c = (sb) super.n0(getParentActivity());
            arrayList.add(fdcVar);
            arrayList.add(fdc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !p45.c(this.currentAccount)) {
                arrayList.add(fdc.D(ve6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || p45.c(this.currentAccount)) {
                    arrayList.add(fdc.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(fdc.n(this.W, -2));
                if (z && (tb9Var = this.c) != null) {
                    ubb ubbVar = this.g0;
                    tb9Var.removeCallbacks(ubbVar);
                    this.c.post(ubbVar);
                    return;
                }
                return;
            }
            arrayList.add(fdc.m(this.h0));
        }
    }

    public final void D0(int i) {
        fdc G;
        vb vbVar = this.s0;
        if (vbVar != null && (G = vbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                i2b.v(this.currentAccount, true).r();
                qz4.a1(true, ak0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                i2b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (fg7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new bh1(getUserConfig().e()));
                }
            }
        }
    }

    public final void E0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        i2b v = i2b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) l4b.G0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        hn hnVar = this.m0;
        if (i > 0) {
            hnVar.setText("≈" + ni0.h().e(i, "USD"));
        } else {
            hnVar.setText(ve6.M0(2131742339, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = wt0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        qm0 qm0Var = this.Y;
        float f2 = 0.0f;
        if (qm0Var == null) {
            f = 0.0f;
        } else {
            f = qm0Var.e;
        }
        qm0 qm0Var2 = this.Z;
        if (qm0Var2 != null) {
            f2 = qm0Var2.e;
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
        wpa wpaVar = new wpa(context);
        this.V = wpaVar;
        wpaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null && ((ActionBarLayout) xn5Var).T0) {
                i2 = 0;
            } else {
                i2 = gl.m;
            }
            this.c0 = i2;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new ic9(this, (byte) 17));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        wpa wpaVar2 = this.V;
        wpaVar2.getClass();
        int i3 = 8;
        this.W = new hv8((byte) 8, context, wpaVar2);
        this.U = new k4b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new hv8((byte) 14, context, this);
        super.createView(context);
        b45 b45Var = this.s;
        getBaseSimpleGlass().j(b45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new i3b(b45Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        wpa wpaVar3 = this.V;
        wpaVar3.addView(this.X, wpaVar3.indexOfChild(tabsContainer), uxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        rmb rmbVar = new rmb(this, (byte) 1);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, rmbVar, q53Var, 380L, false);
        this.Y = qm0Var;
        this.Z = new qm0(1, new rmb(this, (byte) 2), q53Var, 380L, false);
        this.a0 = new qm0(2, new rmb(this, (byte) 3), q53Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        qm0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new w5b(this, (byte) 2));
        F0();
        ul0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        tabsContainer.setBackground(c);
        xn5 xn5Var2 = this.parentLayout;
        if (xn5Var2 != null && ((ActionBarLayout) xn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ixc ixcVar = new ixc(170, context, false);
        this.T = ixcVar;
        ixcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, uxe.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = ve6.M0(2131749274, null);
        if (p45.c(this.currentAccount)) {
            i = 2131749275;
        } else {
            i = 2131749276;
        }
        i0(M0, gl.E2(gl.O2(ve6.M0(i, null), -1, 0, new lg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new k89(this, (byte) 19));
        this.s.addView(new sl4(getParentActivity()), uxe.c(-1.0f, -1));
        i2b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(20.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        aub.U(this.l0, ctb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        zn2 zn2Var = new zn2(2131231964, 0);
        zn2Var.d = false;
        zn2Var.I = 0.5f;
        zn2Var.J = 0.5f;
        zn2Var.r = -gl.M(3.0f);
        zn2Var.s = 0.0f;
        this.k0.setSpan(zn2Var, 0, 1, 33);
        this.j0.addView(this.l0, uxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        hn hnVar2 = new hn(getParentActivity(), false, false, false);
        this.m0 = hnVar2;
        hnVar2.setTextSize(gl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(ve6.M0(2131742339, null));
        aub.U(this.m0, ctb.z6, this.resourceProvider);
        this.j0.addView(this.m0, uxe.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = p45.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var.setRoundRadius(24);
            this.o0 = o51Var;
            o51Var.i(ve6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final vmb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    vmb vmbVar = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var2 = vmbVar.o0;
                            if (o51Var2 != null && !o51Var2.R) {
                                o51Var2.setLoading(true);
                                int currentAccount = vmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var2, vmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            vmbVar.presentFragment(new mt0(1, vmbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, uxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new zn2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131743689, null));
            o51Var2.i(spannableStringBuilder, false, true);
            o51Var2.setOnClickListener(new View.OnClickListener(this) {
                public final vmb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    vmb vmbVar = this.b;
                    switch (b) {
                        case 0:
                            o51 o51Var22 = vmbVar.o0;
                            if (o51Var22 != null && !o51Var22.R) {
                                o51Var22.setLoading(true);
                                int currentAccount = vmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var22, vmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            vmbVar.presentFragment(new mt0(1, vmbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(o51Var2, uxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, uxe.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == nr7.w3) {
            t0();
            vb vbVar = this.s0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            g0();
        } else if (i == nr7.A3) {
            i2b v = i2b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                t0();
                vb vbVar2 = this.s0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                g0();
            }
        } else if (i == nr7.B3) {
            vb vbVar3 = this.s0;
            if (vbVar3 != null) {
                vbVar3.O(true);
            }
        } else if (i == nr7.z3) {
            E0();
        } else if (i == nr7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            E0();
        }
    }

    @Override
    public final void g0() {
        wpa wpaVar;
        super.g0();
        if (this.f0 && (wpaVar = this.V) != null && this.b0 != -1) {
            wpaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final int getNavigationBarColor() {
        return ctb.w0(null, ctb.i5, false);
    }

    @Override
    public final void h0() {
        this.s.addView(this.V, uxe.c(-1.0f, -1));
        this.V.v(this.c, new rmb(this, (byte) 0));
        wpa wpaVar = this.V;
        k4b k4bVar = this.U;
        xnc viewPager = k4bVar.getViewPager();
        k4b k4bVar2 = this.U;
        Objects.requireNonNull(k4bVar2);
        wpaVar.y(k4bVar, viewPager, new cla(k4bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        B0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        wpa wpaVar = this.V;
        if (wpaVar == null || motionEvent == null || wpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final bc9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new g9b(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override
    public final b86 k0(Context context) {
        wpa wpaVar = this.V;
        wpaVar.getClass();
        return new rg2((Object) wpaVar, (byte) 5);
    }

    @Override
    public final d0b l0() {
        return new tmb(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean m0() {
        return false;
    }

    @Override
    public final View n0(Context context) {
        throw null;
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.w3);
        nr7.f(this.currentAccount).b(this, nr7.z3);
        nr7.f(this.currentAccount).b(this, nr7.A3);
        nr7.f(this.currentAccount).b(this, nr7.B3);
        nr7.f(this.currentAccount).b(this, nr7.D3);
        i2b.v(this.currentAccount, true).Q(true);
        i2b.v(this.currentAccount, true).P();
        wt0.g(this.currentAccount).j(getUserConfig().e(), true);
        i2b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tb9 tb9Var = this.c;
        if (tb9Var != null) {
            tb9Var.removeCallbacks(this.g0);
        }
        nr7.f(this.currentAccount).n(this, nr7.w3);
        nr7.f(this.currentAccount).n(this, nr7.z3);
        nr7.f(this.currentAccount).n(this, nr7.A3);
        nr7.f(this.currentAccount).n(this, nr7.B3);
        nr7.f(this.currentAccount).n(this, nr7.D3);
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
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setPaused(false);
        }
    }

    @Override
    public final float p0() {
        tb9 tb9Var = this.c;
        if (tb9Var == null) {
            return 0.0f;
        }
        return tb9Var.getY();
    }

    @Override
    public final View q0() {
        return this.V;
    }

    @Override
    public final void r0(boolean z) {
        qm0 qm0Var = this.a0;
        if (qm0Var != null && qm0Var.f != z) {
            qm0Var.a(z, true);
        }
    }

    @Override
    public final void s0(float f) {
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void t0() {
        boolean z;
        super.t0();
        wpa wpaVar = this.V;
        if (wpaVar != null && wpaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        tb9 tb9Var = this.c;
        if (tb9Var != null && this.Q >= 0) {
            this.R -= tb9Var.getPaddingTop();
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
