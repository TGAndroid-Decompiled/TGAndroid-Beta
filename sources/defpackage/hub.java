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
public final class hub extends s75 implements tw7 {
    public FrameLayout S;
    public y5d T;
    public ebb U;
    public bwa V;
    public g19 W;
    public View X;
    public mn0 Y;
    public mn0 Z;
    public mn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public g19 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public jo m0;
    public LinearLayout n0;
    public l61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public zb s0;
    public int b0 = -1;
    public final mcb g0 = new mcb(this, (byte) 27);

    public hub() {
        boolean z;
        a.t();
        if (!l21.a()) {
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
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.V != null && bi9Var.getLayoutParams() != null) {
            int z = o40.z(48.0f, this.c0, -bm.M(8.0f));
            int z2 = o40.z(48.0f, this.d0, -bm.M(8.0f));
            bm.z3(this.c, 0, z, 0, z2);
            bi9 bi9Var2 = this.c;
            int i = -z;
            bi9Var2.setPadding(bi9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - z2);
            this.V.A(i, -z2);
        }
    }

    public final void E0(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        bi9 bi9Var;
        bwa bwaVar = this.V;
        if (bwaVar != null && bwaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.b0 = -1;
        if (getParentActivity() != null) {
            a9b v = a9b.v(this.currentAccount, true);
            ykc ykcVar = new ykc(-2);
            ykcVar.c = (wb) super.p0(getParentActivity());
            arrayList.add(ykcVar);
            arrayList.add(ykc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !f85.c(this.currentAccount)) {
                arrayList.add(ykc.E(wi6.M0(2131749203, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (K) {
                if (!z2 || f85.c(this.currentAccount)) {
                    arrayList.add(ykc.E(null));
                }
                this.b0 = arrayList.size();
                arrayList.add(ykc.n(this.W, -2));
                if (z && (bi9Var = this.c) != null) {
                    mcb mcbVar = this.g0;
                    bi9Var.removeCallbacks(mcbVar);
                    this.c.post(mcbVar);
                    return;
                }
                return;
            }
            arrayList.add(ykc.m(this.h0));
        }
    }

    public final void F0(int i) {
        ykc G;
        zb zbVar = this.s0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.s0.O(true);
            } else if (i2 == -2) {
                a9b.v(this.currentAccount, true).r();
                e35.c1(true, yk0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                a9b.v(this.currentAccount, true).V();
                this.s0.O(true);
            } else if (i2 == -4) {
                if (pk7.u1(this.currentAccount).y2()) {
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
        a9b v = a9b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) fbb.I0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        jo joVar = this.m0;
        if (i > 0) {
            joVar.setText("≈" + mj0.h().e(i, "USD"));
        } else {
            joVar.setText(wi6.M0(2131742163, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = pu0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        mn0 mn0Var = this.Y;
        float f2 = 0.0f;
        if (mn0Var == null) {
            f = 0.0f;
        } else {
            f = mn0Var.e;
        }
        mn0 mn0Var2 = this.Z;
        if (mn0Var2 != null) {
            f2 = mn0Var2.e;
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
        bwa bwaVar = new bwa(context);
        this.V = bwaVar;
        bwaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            tr5 tr5Var = this.parentLayout;
            if (tr5Var != null && ((ActionBarLayout) tr5Var).T0) {
                i3 = 0;
            } else {
                i3 = bm.m;
            }
            this.c0 = i3;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new wh8(this, (byte) 24));
        this.V.A(-o40.z(48.0f, this.c0, -bm.M(8.0f)), -o40.z(48.0f, this.d0, -bm.M(8.0f)));
        bwa bwaVar2 = this.V;
        bwaVar2.getClass();
        this.W = new g19((byte) 9, context, bwaVar2);
        this.U = new ebb(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new g19((byte) 14, context, this);
        super.createView(context);
        r75 r75Var = this.s;
        getBaseSimpleGlass().j(r75Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new nh0(this, new aab(r75Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        bwa bwaVar3 = this.V;
        bwaVar3.addView(this.X, bwaVar3.indexOfChild(tabsContainer), o6f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        dub dubVar = new dub(this, (byte) 1);
        a73 a73Var = a73.h;
        mn0 mn0Var = new mn0(0, dubVar, a73Var, 380L, false);
        this.Y = mn0Var;
        this.Z = new mn0(1, new dub(this, (byte) 2), a73Var, 380L, false);
        this.a0 = new mn0(2, new dub(this, (byte) 3), a73Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.L()) {
            z = false;
        } else {
            z = true;
        }
        mn0Var.a(z, false);
        this.Z.a(this.V.f0, false);
        this.c.l(new kab(this, (byte) 4));
        H0();
        qm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(v7e.m(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        tabsContainer.setBackground(c);
        tr5 tr5Var2 = this.parentLayout;
        if (tr5Var2 != null && ((ActionBarLayout) tr5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(2131231249);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        y5d y5dVar = new y5d(170, context, false);
        this.T = y5dVar;
        y5dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, o6f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = wi6.M0(2131749200, null);
        if (f85.c(this.currentAccount)) {
            i = 2131749201;
        } else {
            i = 2131749202;
        }
        j0(M0, bm.H2(bm.R2(wi6.M0(i, null), -1, 0, new gh1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new fe9(this, (byte) 20));
        this.s.addView(new on4(getParentActivity()), o6f.c(-1.0f, -1));
        a9b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(20.0f), 0, bm.M(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        r1c.U(this.l0, p0c.A6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        gp2 gp2Var = new gp2(2131231970, 0);
        gp2Var.d = false;
        gp2Var.I = 0.5f;
        gp2Var.J = 0.5f;
        gp2Var.r = -bm.M(3.0f);
        gp2Var.s = 0.0f;
        this.k0.setSpan(gp2Var, 0, 1, 33);
        this.j0.addView(this.l0, o6f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        jo joVar2 = new jo(getParentActivity(), false, false, false);
        this.m0 = joVar2;
        joVar2.setTextSize(bm.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(wi6.M0(2131742163, null));
        r1c.U(this.m0, p0c.t6, this.resourceProvider);
        this.j0.addView(this.m0, o6f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = f85.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var.setRoundRadius(24);
            this.o0 = l61Var;
            l61Var.i(wi6.M0(2131749194, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) {
                public final hub b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    hub hubVar = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var2 = hubVar.o0;
                            if (l61Var2 != null && !l61Var2.R) {
                                l61Var2.setLoading(true);
                                int currentAccount = hubVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(l61Var2, hubVar, (byte) 14);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new v75(xg2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            hubVar.presentFragment(new fu0(1, hubVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(this.o0, o6f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new gp2(2131231986, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) wi6.M0(2131743519, null));
            l61Var2.i(spannableStringBuilder, false, true);
            l61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final hub b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    hub hubVar = this.b;
                    switch (b) {
                        case 0:
                            l61 l61Var22 = hubVar.o0;
                            if (l61Var22 != null && !l61Var22.R) {
                                l61Var22.setLoading(true);
                                int currentAccount = hubVar.getCurrentAccount();
                                xg2 xg2Var = new xg2(l61Var22, hubVar, (byte) 14);
                                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                                tLMethod_payments_getStarsRevenueStats.ton = true;
                                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_payments_getStarsRevenueStats, new v75(xg2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            hubVar.presentFragment(new fu0(1, hubVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.n0.addView(l61Var2, o6f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, o6f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == xw7.B3) {
            v0();
            zb zbVar = this.s0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
        } else if (i == xw7.F3) {
            a9b v = a9b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                v0();
                zb zbVar2 = this.s0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
            }
        } else if (i == xw7.G3) {
            zb zbVar3 = this.s0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == xw7.E3) {
            G0();
        } else if (i == xw7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            G0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return p0c.v0(null, p0c.c5, false);
    }

    @Override
    public final void h0() {
        bwa bwaVar;
        super.h0();
        if (this.f0 && (bwaVar = this.V) != null && this.b0 != -1) {
            bwaVar.a();
        }
        this.f0 = false;
    }

    @Override
    public final void i0() {
        this.s.addView(this.V, o6f.c(-1.0f, -1));
        this.V.v(this.c, new dub(this, (byte) 0));
        bwa bwaVar = this.V;
        ebb ebbVar = this.U;
        owc viewPager = ebbVar.getViewPager();
        ebb ebbVar2 = this.U;
        Objects.requireNonNull(ebbVar2);
        bwaVar.y(ebbVar, viewPager, new ztb(ebbVar2, (byte) 1));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(o6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        D0();
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        bwa bwaVar = this.V;
        if (bwaVar == null || motionEvent == null || bwaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new bbb(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final cc6 l0(Context context) {
        bwa bwaVar = this.V;
        bwaVar.getClass();
        return new wh2((Object) bwaVar, (byte) 5);
    }

    @Override
    public final v6b m0() {
        return new fub(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.B3);
        xw7.f(this.currentAccount).b(this, xw7.E3);
        xw7.f(this.currentAccount).b(this, xw7.F3);
        xw7.f(this.currentAccount).b(this, xw7.G3);
        xw7.f(this.currentAccount).b(this, xw7.I3);
        a9b.v(this.currentAccount, true).Q(true);
        a9b.v(this.currentAccount, true).P();
        pu0.g(this.currentAccount).j(getUserConfig().e(), true);
        a9b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bi9 bi9Var = this.c;
        if (bi9Var != null) {
            bi9Var.removeCallbacks(this.g0);
        }
        xw7.f(this.currentAccount).n(this, xw7.B3);
        xw7.f(this.currentAccount).n(this, xw7.E3);
        xw7.f(this.currentAccount).n(this, xw7.F3);
        xw7.f(this.currentAccount).n(this, xw7.G3);
        xw7.f(this.currentAccount).n(this, xw7.I3);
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
        y5d y5dVar = this.T;
        if (y5dVar != null) {
            y5dVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        y5d y5dVar = this.T;
        if (y5dVar != null) {
            y5dVar.setPaused(false);
        }
    }

    @Override
    public final View p0(Context context) {
        throw null;
    }

    @Override
    public final float r0() {
        bi9 bi9Var = this.c;
        if (bi9Var == null) {
            return 0.0f;
        }
        return bi9Var.getY();
    }

    @Override
    public final View s0() {
        return this.V;
    }

    @Override
    public final void t0(boolean z) {
        mn0 mn0Var = this.a0;
        if (mn0Var != null && mn0Var.f != z) {
            mn0Var.a(z, true);
        }
    }

    @Override
    public final void u0(float f) {
        y5d y5dVar = this.T;
        if (y5dVar != null) {
            y5dVar.setHeaderTilt(f * 70.0f);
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
        bwa bwaVar = this.V;
        if (bwaVar != null && bwaVar.f0) {
            z = true;
        } else {
            z = false;
        }
        this.f0 = z;
        bi9 bi9Var = this.c;
        if (bi9Var != null && this.Q >= 0) {
            this.R -= bi9Var.getPaddingTop();
        }
    }
}
