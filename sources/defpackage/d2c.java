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
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class d2c extends hd5 implements f38 {
    public FrameLayout V;
    public ofd W;
    public cjb X;
    public s3b Y;
    public x79 Z;
    public View a0;
    public fp0 b0;
    public fp0 c0;
    public fp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public x79 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public kp o0;
    public kp p0;
    public LinearLayout q0;
    public f81 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final vub j0 = new vub(this, (byte) 8);

    public d2c() {
        boolean z;
        a.t();
        if (!g41.a()) {
            a.q();
            z = false;
        } else {
            z = true;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override
    public final void A0(boolean z) {
        fp0 fp0Var = this.d0;
        if (fp0Var != null && fp0Var.f != z) {
            fp0Var.a(z, true);
        }
    }

    @Override
    public final void B0(float f) {
        ofd ofdVar = this.W;
        if (ofdVar != null) {
            ofdVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void C0() {
        boolean z;
        super.C0();
        s3b s3bVar = this.Y;
        if (s3bVar != null && s3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.T >= 0) {
            this.U -= uo9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        uo9 uo9Var = this.c;
        if (uo9Var != null && this.Y != null && uo9Var.getLayoutParams() != null) {
            int z = y50.z(48.0f, this.f0, -cn.M(8.0f));
            int z2 = y50.z(48.0f, this.g0, -cn.M(8.0f));
            cn.z3(this.c, 0, z, 0, z2);
            uo9 uo9Var2 = this.c;
            int i = -z;
            uo9Var2.setPadding(uo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void L0(ArrayList arrayList, suc sucVar) {
        boolean z;
        uo9 uo9Var;
        s3b s3bVar = this.Y;
        if (s3bVar != null && s3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() != null) {
            ygb v = ygb.v(this.currentAccount, true);
            htc htcVar = new htc(-2);
            htcVar.c = (wb) super.w0(getParentActivity());
            arrayList.add(htcVar);
            arrayList.add(htc.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !ud5.c(this.currentAccount)) {
                arrayList.add(htc.E(xo6.M0(2131749170, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (K) {
                if (!z2 || ud5.c(this.currentAccount)) {
                    arrayList.add(htc.E(null));
                }
                this.e0 = arrayList.size();
                arrayList.add(htc.n(this.Z, -2));
                if (z && (uo9Var = this.c) != null) {
                    vub vubVar = this.j0;
                    uo9Var.removeCallbacks(vubVar);
                    this.c.post(vubVar);
                    return;
                }
                return;
            }
            arrayList.add(htc.m(this.k0));
        }
    }

    public final void M0(int i) {
        htc G;
        zb zbVar = this.v0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.v0.O(true);
            } else if (i2 == -2) {
                ygb.v(this.currentAccount, true).r();
                g85.c1(true, km0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                ygb.v(this.currentAccount, true).V();
                this.v0.O(true);
            } else if (i2 == -4) {
                if (pq7.v1(this.currentAccount).A2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new rj1(getUserConfig().e()));
                }
            }
        }
    }

    public final void N0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        ygb v = ygb.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) djb.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        kp kpVar = this.p0;
        if (i > 0) {
            kpVar.setText("≈" + yk0.h().e(i, "USD"));
        } else {
            kpVar.setText(xo6.M0(2131742132, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = gw0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (!this.u0) {
            if (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) {
                z = false;
            }
            if (this.t0 == z) {
                return;
            }
            this.t0 = z;
            this.q0.animate().cancel();
            LinearLayout linearLayout = this.q0;
            if (!z) {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.q0;
            float f = 1.0f;
            if (z) {
                linearLayout2.setAlpha(0.0f);
                this.q0.animate().alpha(1.0f).start();
                return;
            }
            if (!z) {
                f = 0.0f;
            }
            linearLayout2.setAlpha(f);
        }
    }

    public final void O0() {
        if (this.a0 == null) {
            return;
        }
        int M = cn.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        P0();
    }

    public final void P0() {
        float f;
        View view = this.a0;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.b0;
        float f2 = 0.0f;
        if (fp0Var == null) {
            f = 0.0f;
        } else {
            f = fp0Var.e;
        }
        fp0 fp0Var2 = this.c0;
        if (fp0Var2 != null) {
            f2 = fp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * cn.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.K = false;
        this.I = cn.M(238.0f);
        s3b s3bVar = new s3b(context);
        this.Y = s3bVar;
        s3bVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            hx5 hx5Var = this.parentLayout;
            if (hx5Var != null && ((ActionBarLayout) hx5Var).W0) {
                i3 = 0;
            } else {
                i3 = cn.m;
            }
            this.f0 = i3;
            this.g0 = cn.n;
        }
        this.Y.setGeometry(new eg9(this, (byte) 20));
        this.Y.A(-y50.z(48.0f, this.f0, -cn.M(8.0f)), -y50.z(48.0f, this.g0, -cn.M(8.0f)));
        s3b s3bVar2 = this.Y;
        s3bVar2.getClass();
        this.Z = new x79((byte) 9, context, s3bVar2);
        this.X = new cjb(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new x79((byte) 14, context, this);
        super.createView(context);
        gd5 gd5Var = this.s;
        getBaseSimpleGlass().j(gd5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yi0(this, new yhb(gd5Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        s3b s3bVar3 = this.Y;
        s3bVar3.addView(this.a0, s3bVar3.indexOfChild(tabsContainer), mgf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        z1c z1cVar = new z1c(this, (byte) 1);
        m93 m93Var = m93.h;
        fp0 fp0Var = new fp0(0, z1cVar, m93Var, 380L, false);
        this.b0 = fp0Var;
        this.c0 = new fp0(1, new z1c(this, (byte) 2), m93Var, 380L, false);
        this.d0 = new fp0(2, new z1c(this, (byte) 3), m93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        fp0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ucb(this, (byte) 5));
        O0();
        io0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(fie.m(this.resourceProvider));
        c.r(cn.M(9.66f));
        c.s(cn.M(18.0f));
        tabsContainer.setBackground(c);
        hx5 hx5Var2 = this.parentLayout;
        if (hx5Var2 != null && ((ActionBarLayout) hx5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        ofd ofdVar = new ofd(170, context, false);
        this.W = ofdVar;
        ofdVar.setStarParticlesView(this.e);
        this.V.addView(this.W, mgf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = xo6.M0(2131749167, null);
        if (ud5.c(this.currentAccount)) {
            i = 2131749168;
        } else {
            i = 2131749169;
        }
        q0(M0, cn.H2(cn.R2(xo6.M0(i, null), -1, 0, new bj1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93Var);
        th3Var.n(350L);
        this.c.setItemAnimator(th3Var);
        this.c.setOnItemClickListener(new ng9(this, (byte) 21));
        this.s.addView(new ps4(getParentActivity()), mgf.c(-1.0f, -1));
        ygb.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cn.M(20.0f), 0, cn.M(10.0f));
        kp kpVar = new kp(getParentActivity(), false, true, false);
        this.o0 = kpVar;
        kpVar.setTypeface(cn.o());
        this.o0.setTextSize(cn.M(32.0f));
        this.o0.setGravity(17);
        n9c.U(this.o0, l8c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        pr2 pr2Var = new pr2(2131231971, 0);
        pr2Var.d = false;
        pr2Var.L = 0.5f;
        pr2Var.M = 0.5f;
        pr2Var.r = -cn.M(3.0f);
        pr2Var.s = 0.0f;
        this.n0.setSpan(pr2Var, 0, 1, 33);
        this.m0.addView(this.o0, mgf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        kp kpVar2 = new kp(getParentActivity(), false, false, false);
        this.p0 = kpVar2;
        kpVar2.setTextSize(cn.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(xo6.M0(2131742132, null));
        n9c.U(this.p0, l8c.t6, this.resourceProvider);
        this.m0.addView(this.p0, mgf.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = ud5.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            f81 f81Var = new f81(this.resourceProvider, getParentActivity(), true);
            f81Var.setRoundRadius(24);
            this.r0 = f81Var;
            f81Var.i(xo6.M0(2131749161, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) {
                public final d2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    d2c d2cVar = this.b;
                    switch (b) {
                        case 0:
                            f81 f81Var2 = d2cVar.r0;
                            if (f81Var2 != null && !f81Var2.U) {
                                f81Var2.setLoading(true);
                                int currentAccount = d2cVar.getCurrentAccount();
                                ej2 ej2Var = new ej2(f81Var2, d2cVar, (byte) 16);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new kd5(ej2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            d2cVar.presentFragment(new wv0(1, d2cVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(this.r0, mgf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            f81 f81Var2 = new f81(this.resourceProvider, getParentActivity(), true);
            f81Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new pr2(2131231987, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xo6.M0(2131743488, null));
            f81Var2.i(spannableStringBuilder, false, true);
            f81Var2.setOnClickListener(new View.OnClickListener(this) {
                public final d2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    d2c d2cVar = this.b;
                    switch (b) {
                        case 0:
                            f81 f81Var22 = d2cVar.r0;
                            if (f81Var22 != null && !f81Var22.U) {
                                f81Var22.setLoading(true);
                                int currentAccount = d2cVar.getCurrentAccount();
                                ej2 ej2Var = new ej2(f81Var22, d2cVar, (byte) 16);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new kd5(ej2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            d2cVar.presentFragment(new wv0(1, d2cVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(f81Var2, mgf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, mgf.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        LinearLayout linearLayout3 = this.q0;
        if (this.t0) {
            f = 1.0f;
        }
        linearLayout3.setAlpha(f);
        LinearLayout linearLayout4 = this.q0;
        if (this.t0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout4.setVisibility(i2);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.B3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
        } else if (i == j38.F3) {
            ygb v = ygb.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
            }
        } else if (i == j38.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == j38.E3) {
            N0();
        } else if (i == j38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return l8c.v0(null, l8c.c5, false);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        s3b s3bVar = this.Y;
        if (s3bVar == null || motionEvent == null || s3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void o0() {
        s3b s3bVar;
        super.o0();
        if (this.i0 && (s3bVar = this.Y) != null && this.e0 != -1) {
            s3bVar.a();
        }
        this.i0 = false;
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.B3);
        j38.f(this.currentAccount).b(this, j38.E3);
        j38.f(this.currentAccount).b(this, j38.F3);
        j38.f(this.currentAccount).b(this, j38.G3);
        j38.f(this.currentAccount).b(this, j38.I3);
        ygb.v(this.currentAccount, true).Q(true);
        ygb.v(this.currentAccount, true).P();
        gw0.g(this.currentAccount).j(getUserConfig().e(), true);
        ygb.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uo9 uo9Var = this.c;
        if (uo9Var != null) {
            uo9Var.removeCallbacks(this.j0);
        }
        j38.f(this.currentAccount).n(this, j38.B3);
        j38.f(this.currentAccount).n(this, j38.E3);
        j38.f(this.currentAccount).n(this, j38.F3);
        j38.f(this.currentAccount).n(this, j38.G3);
        j38.f(this.currentAccount).n(this, j38.I3);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ofd ofdVar = this.W;
        if (ofdVar != null) {
            ofdVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ofd ofdVar = this.W;
        if (ofdVar != null) {
            ofdVar.setPaused(false);
        }
    }

    @Override
    public final void p0() {
        this.s.addView(this.Y, mgf.c(-1.0f, -1));
        this.Y.v(this.c, new z1c(this, (byte) 0));
        s3b s3bVar = this.Y;
        cjb cjbVar = this.X;
        z5d viewPager = cjbVar.getViewPager();
        cjb cjbVar2 = this.X;
        Objects.requireNonNull(cjbVar2);
        s3bVar.y(cjbVar, viewPager, new jzb(cjbVar2, (byte) 3));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override
    public final zo9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new zib(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final di6 s0(Context context) {
        s3b s3bVar = this.Y;
        s3bVar.getClass();
        return new dk2((Object) s3bVar, (byte) 5);
    }

    @Override
    public final teb t0() {
        return new b2c(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean u0() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    @Override
    public final float y0() {
        uo9 uo9Var = this.c;
        if (uo9Var == null) {
            return 0.0f;
        }
        return uo9Var.getY();
    }

    @Override
    public final View z0() {
        return this.Y;
    }
}
