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
public final class onb extends v45 implements zr7 {
    public FrameLayout S;
    public eyc T;
    public d5b U;
    public mqa V;
    public xv8 W;
    public View X;
    public cn0 Y;
    public cn0 Z;
    public cn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public xv8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public un l0;
    public un m0;
    public LinearLayout n0;
    public a61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public wb s0;
    public int b0 = -1;
    public final ncb g0 = new ncb(this, (byte) 16);

    public onb() {
        boolean z;
        a.t();
        if (!d21.a()) {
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
        lc9 lc9Var = this.c;
        if (lc9Var != null && this.V != null && lc9Var.getLayoutParams() != null) {
            int y = z00.y(48.0f, this.c0, -ol.M(8.0f));
            int y2 = z00.y(48.0f, this.d0, -ol.M(8.0f));
            ol.w3(this.c, 0, y, 0, y2);
            lc9 lc9Var2 = this.c;
            int i = -y;
            lc9Var2.setPadding(lc9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
            this.V.A(i, -y2);
        }
    }

    public final void D0(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        lc9 lc9Var;
        mqa mqaVar = this.V;
        if (mqaVar != null && mqaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            b3b v = b3b.v(this.currentAccount, true);
            bec becVar = new bec(-2);
            becVar.c = (tb) super.o0(getParentActivity());
            arrayList.add(becVar);
            arrayList.add(bec.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !i55.c(this.currentAccount)) {
                arrayList.add(bec.D(of6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || i55.c(this.currentAccount)) {
                    arrayList.add(bec.D(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(bec.n(this.W, -2));
                if (z && (lc9Var = this.c) != null) {
                    ncb ncbVar = this.g0;
                    lc9Var.removeCallbacks(ncbVar);
                    this.c.post(ncbVar);
                    return;
                }
                return;
            }
            arrayList.add(bec.m(this.h0));
        }
    }

    public final void E0(int i) {
        bec G;
        wb wbVar = this.s0;
        if (wbVar != null && (G = wbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                b3b.v(this.currentAccount, true).r();
                j05.a1(true, nk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                b3b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (yg7.s1(this.currentAccount).w2()) {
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
        b3b v = b3b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) e5b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        un unVar = this.m0;
        if (i > 0) {
            unVar.setText("≈" + aj0.h().e(i, "USD"));
        } else {
            unVar.setText(of6.M0(2131742333, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = iu0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        int M = ol.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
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
        cn0 cn0Var = this.Y;
        float f2 = 0.0f;
        if (cn0Var == null) {
            f = 0.0f;
        } else {
            f = cn0Var.e;
        }
        cn0 cn0Var2 = this.Z;
        if (cn0Var2 != null) {
            f2 = cn0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * ol.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        this.H = false;
        this.F = ol.M(238.0f);
        mqa mqaVar = new mqa(context);
        this.V = mqaVar;
        mqaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qo5 qo5Var = this.parentLayout;
            if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
                i2 = 0;
            } else {
                i2 = ol.m;
            }
            this.c0 = i2;
            this.d0 = ol.n;
        }
        this.V.setGeometry(new xt8(this, (byte) 22));
        this.V.A(-z00.y(48.0f, this.c0, -ol.M(8.0f)), -z00.y(48.0f, this.d0, -ol.M(8.0f)));
        mqa mqaVar2 = this.V;
        mqaVar2.getClass();
        int i3 = 8;
        this.W = new xv8((byte) 8, context, mqaVar2);
        this.U = new d5b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new xv8((byte) 13, context, this);
        super.createView(context);
        u45 u45Var = this.s;
        getBaseSimpleGlass().j(u45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new bh0(this, new b4b(u45Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        mqa mqaVar3 = this.V;
        mqaVar3.addView(this.X, mqaVar3.indexOfChild(tabsContainer), sye.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        knb knbVar = new knb(this, (byte) 1);
        j63 j63Var = j63.h;
        cn0 cn0Var = new cn0(0, knbVar, j63Var, 380L, false);
        this.Y = cn0Var;
        this.Z = new cn0(1, new knb(this, (byte) 2), j63Var, 380L, false);
        this.a0 = new cn0(2, new knb(this, (byte) 3), j63Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.N()) {
            z = false;
        } else {
            z = true;
        }
        cn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.j(new p6b(this, (byte) 2));
        G0();
        gm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(h0e.l(this.resourceProvider));
        c.r(ol.M(9.66f));
        c.s(ol.M(18.0f));
        tabsContainer.setBackground(c);
        qo5 qo5Var2 = this.parentLayout;
        if (qo5Var2 != null && ((ActionBarLayout) qo5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231247);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        eyc eycVar = new eyc(170, context, false);
        this.T = eycVar;
        eycVar.setStarParticlesView(this.e);
        this.S.addView(this.T, sye.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = of6.M0(2131749274, null);
        if (i55.c(this.currentAccount)) {
            i = 2131749275;
        } else {
            i = 2131749276;
        }
        j0(M0, ol.E2(ol.O2(of6.M0(i, null), -1, 0, new yg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new c99(this, (byte) 19));
        this.s.addView(new lm4(getParentActivity()), sye.c(-1.0f, -1));
        b3b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ol.M(20.0f), 0, ol.M(10.0f));
        un unVar = new un(getParentActivity(), false, true, false);
        this.l0 = unVar;
        unVar.setTypeface(ol.o());
        this.l0.setTextSize(ol.M(32.0f));
        this.l0.setGravity(17);
        uub.U(this.l0, wtb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        mo2 mo2Var = new mo2(2131231964, 0);
        mo2Var.d = false;
        mo2Var.I = 0.5f;
        mo2Var.J = 0.5f;
        mo2Var.r = -ol.M(3.0f);
        mo2Var.s = 0.0f;
        this.k0.setSpan(mo2Var, 0, 1, 33);
        this.j0.addView(this.l0, sye.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        un unVar2 = new un(getParentActivity(), false, false, false);
        this.m0 = unVar2;
        unVar2.setTextSize(ol.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(of6.M0(2131742333, null));
        uub.U(this.m0, wtb.z6, this.resourceProvider);
        this.j0.addView(this.m0, sye.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = i55.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            a61 a61Var = new a61(this.resourceProvider, getParentActivity(), true);
            a61Var.setRoundRadius(24);
            this.o0 = a61Var;
            a61Var.i(of6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final onb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    onb onbVar = this.b;
                    switch (b) {
                        case 0:
                            a61 a61Var2 = onbVar.o0;
                            if (a61Var2 != null && !a61Var2.R) {
                                a61Var2.setLoading(true);
                                int currentAccount = onbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(a61Var2, onbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ff(gg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            onbVar.presentFragment(new yt0(1, onbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, sye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            a61 a61Var2 = new a61(this.resourceProvider, getParentActivity(), true);
            a61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new mo2(2131231980, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) of6.M0(2131743683, null));
            a61Var2.i(spannableStringBuilder, false, true);
            a61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final onb b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    onb onbVar = this.b;
                    switch (b) {
                        case 0:
                            a61 a61Var22 = onbVar.o0;
                            if (a61Var22 != null && !a61Var22.R) {
                                a61Var22.setLoading(true);
                                int currentAccount = onbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(a61Var22, onbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ff(gg2Var, (byte) 29));
                                return;
                            }
                            return;
                        default:
                            onbVar.presentFragment(new yt0(1, onbVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(a61Var2, sye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, sye.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == ds7.w3) {
            u0();
            wb wbVar = this.s0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
        } else if (i == ds7.A3) {
            b3b v = b3b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                wb wbVar2 = this.s0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                h0();
            }
        } else if (i == ds7.B3) {
            wb wbVar3 = this.s0;
            if (wbVar3 != null) {
                wbVar3.O(true);
            }
        } else if (i == ds7.z3) {
            F0();
        } else if (i == ds7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return wtb.w0(null, wtb.i5, false);
    }

    @Override
    public final void h0() {
        mqa mqaVar;
        super.h0();
        if (this.f0 && (mqaVar = this.V) != null && this.b0 != -1) {
            mqaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, sye.c(-1.0f, -1));
        this.V.v(this.c, new knb(this, (byte) 0));
        mqa mqaVar = this.V;
        d5b d5bVar = this.U;
        voc viewPager = d5bVar.getViewPager();
        d5b d5bVar2 = this.U;
        Objects.requireNonNull(d5bVar2);
        mqaVar.y(d5bVar, viewPager, new woa(d5bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mqa mqaVar = this.V;
        if (mqaVar == null || motionEvent == null || mqaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final rc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new z9b(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override
    public final u86 l0(Context context) {
        mqa mqaVar = this.V;
        mqaVar.getClass();
        return new eh2((Object) mqaVar, (byte) 5);
    }

    @Override
    public final w0b m0() {
        return new mnb(getParentActivity(), 75, 1);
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
        ds7.f(this.currentAccount).b(this, ds7.w3);
        ds7.f(this.currentAccount).b(this, ds7.z3);
        ds7.f(this.currentAccount).b(this, ds7.A3);
        ds7.f(this.currentAccount).b(this, ds7.B3);
        ds7.f(this.currentAccount).b(this, ds7.D3);
        b3b.v(this.currentAccount, true).Q(true);
        b3b.v(this.currentAccount, true).P();
        iu0.g(this.currentAccount).j(getUserConfig().e(), true);
        b3b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lc9 lc9Var = this.c;
        if (lc9Var != null) {
            lc9Var.removeCallbacks(this.g0);
        }
        ds7.f(this.currentAccount).n(this, ds7.w3);
        ds7.f(this.currentAccount).n(this, ds7.z3);
        ds7.f(this.currentAccount).n(this, ds7.A3);
        ds7.f(this.currentAccount).n(this, ds7.B3);
        ds7.f(this.currentAccount).n(this, ds7.D3);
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
        eyc eycVar = this.T;
        if (eycVar != null) {
            eycVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        eyc eycVar = this.T;
        if (eycVar != null) {
            eycVar.setPaused(false);
        }
    }

    @Override
    public final float q0() {
        lc9 lc9Var = this.c;
        if (lc9Var == null) {
            return 0.0f;
        }
        return lc9Var.getY();
    }

    @Override
    public final View r0() {
        return this.V;
    }

    @Override
    public final void s0(boolean z) {
        cn0 cn0Var = this.a0;
        if (cn0Var != null && cn0Var.f != z) {
            cn0Var.a(z, true);
        }
    }

    @Override
    public final void t0(float f) {
        eyc eycVar = this.T;
        if (eycVar != null) {
            eycVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void u0() {
        boolean z;
        super.u0();
        mqa mqaVar = this.V;
        if (mqaVar != null && mqaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        lc9 lc9Var = this.c;
        if (lc9Var != null && this.Q >= 0) {
            this.R -= lc9Var.getPaddingTop();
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
