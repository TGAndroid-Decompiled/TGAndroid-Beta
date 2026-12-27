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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
public final class ild extends bd5 implements a38 {
    public FrameLayout V;
    public vye W;
    public vib X;
    public k3b Y;
    public u79 Z;
    public View a0;
    public bp0 b0;
    public bp0 c0;
    public bp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public u79 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ip o0;
    public ip p0;
    public LinearLayout q0;
    public z71 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final oub j0 = new oub(this, (byte) 8);

    public ild() {
        boolean z;
        a.t();
        if (!a41.a()) {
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
        bp0 bp0Var = this.d0;
        if (bp0Var != null && bp0Var.f != z) {
            bp0Var.a(z, true);
        }
    }

    @Override
    public final void B0(float f) {
        vye vyeVar = this.W;
        if (vyeVar != null) {
            vyeVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override
    public final void C0() {
        boolean z;
        super.C0();
        k3b k3bVar = this.Y;
        if (k3bVar != null && k3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.i0 = z;
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.T >= 0) {
            this.U -= oo9Var.getPaddingTop();
        }
    }

    @Override
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        oo9 oo9Var = this.c;
        if (oo9Var != null && this.Y != null && oo9Var.getLayoutParams() != null) {
            int z = w50.z(48.0f, this.f0, -an.M(8.0f));
            int z2 = w50.z(48.0f, this.g0, -an.M(8.0f));
            an.A3(this.c, 0, z, 0, z2);
            oo9 oo9Var2 = this.c;
            int i = -z;
            oo9Var2.setPadding(oo9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
            this.Y.A(i, -z2);
        }
    }

    public final void L0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        oo9 oo9Var;
        k3b k3bVar = this.Y;
        if (k3bVar != null && k3bVar.i0) {
            z = true;
        } else {
            z = false;
        }
        this.e0 = -1;
        if (getParentActivity() != null) {
            sgb v = sgb.v(this.currentAccount, true);
            lce lceVar = new lce(-2);
            lceVar.c = (wb) super.w0(getParentActivity());
            arrayList.add(lceVar);
            arrayList.add(lce.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !nd5.c(this.currentAccount)) {
                arrayList.add(lce.E(qo6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (K) {
                if (!z2 || nd5.c(this.currentAccount)) {
                    arrayList.add(lce.E(null));
                }
                this.e0 = arrayList.size();
                arrayList.add(lce.n(this.Z, -2));
                if (z && (oo9Var = this.c) != null) {
                    oub oubVar = this.j0;
                    oo9Var.removeCallbacks(oubVar);
                    this.c.post(oubVar);
                    return;
                }
                return;
            }
            arrayList.add(lce.m(this.k0));
        }
    }

    public final void M0(int i) {
        lce G;
        zb zbVar = this.v0;
        if (zbVar != null && (G = zbVar.G(i)) != null) {
            int i2 = G.d;
            if (i2 == -1) {
                this.v0.O(true);
            } else if (i2 == -2) {
                sgb.v(this.currentAccount, true).r();
                b85.c1(true, hm0.a(this.currentAccount).b());
            } else if (i2 == -3) {
                sgb.v(this.currentAccount, true).V();
                this.v0.O(true);
            } else if (i2 == -4) {
                if (kq7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                } else {
                    presentFragment(new lj1(getUserConfig().e()));
                }
            }
        }
    }

    public final void N0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z = true;
        sgb v = sgb.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) wib.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        ip ipVar = this.p0;
        if (i > 0) {
            ipVar.setText("≈" + vk0.h().e(i, "USD"));
        } else {
            ipVar.setText(qo6.M0(2131742135, null));
        }
        int i2 = 0;
        TLRPC.TL_payments_starsRevenueStats j = bw0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        int M = an.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        bp0 bp0Var = this.b0;
        float f2 = 0.0f;
        if (bp0Var == null) {
            f = 0.0f;
        } else {
            f = bp0Var.e;
        }
        bp0 bp0Var2 = this.c0;
        if (bp0Var2 != null) {
            f2 = bp0Var2.e;
        }
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - f2) * an.M(44.0f)));
    }

    @Override
    public final View createView(Context context) {
        boolean z;
        int i;
        int i2;
        int i3;
        this.K = false;
        this.I = an.M(238.0f);
        k3b k3bVar = new k3b(context);
        this.Y = k3bVar;
        k3bVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && ((ActionBarLayout) yw5Var).W0) {
                i3 = 0;
            } else {
                i3 = an.m;
            }
            this.f0 = i3;
            this.g0 = an.n;
        }
        this.Y.setGeometry(new g9a(this, (byte) 11));
        this.Y.A(-w50.z(48.0f, this.f0, -an.M(8.0f)), -w50.z(48.0f, this.g0, -an.M(8.0f)));
        k3b k3bVar2 = this.Y;
        k3bVar2.getClass();
        this.Z = new u79((byte) 9, context, k3bVar2);
        this.X = new vib(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new u79((byte) 14, context, this);
        super.createView(context);
        ad5 ad5Var = this.s;
        getBaseSimpleGlass().j(ad5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new vi0(this, new shb(ad5Var, (byte) 1), (byte) 10);
        FrameLayout tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        float f = 0.0f;
        view.setAlpha(0.0f);
        k3b k3bVar3 = this.Y;
        k3bVar3.addView(this.a0, k3bVar3.indexOfChild(tabsContainer), tzg.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        eld eldVar = new eld(this, (byte) 1);
        d93 d93Var = d93.h;
        bp0 bp0Var = new bp0(0, eldVar, d93Var, 380L, false);
        this.b0 = bp0Var;
        this.c0 = new bp0(1, new eld(this, (byte) 2), d93Var, 380L, false);
        this.d0 = new bp0(2, new eld(this, (byte) 3), d93Var, 380L, false);
        if (!this.c.canScrollVertically(-1) && !this.simpleActionBar.M()) {
            z = false;
        } else {
            z = true;
        }
        bp0Var.a(z, false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new ncb(this, (byte) 5));
        O0();
        eo0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        tabsContainer.setBackground(c);
        yw5 yw5Var2 = this.parentLayout;
        if (yw5Var2 != null && ((ActionBarLayout) yw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(2131231250);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        vye vyeVar = new vye(170, context, false);
        this.W = vyeVar;
        vyeVar.setStarParticlesView(this.e);
        this.V.addView(this.W, tzg.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        String M0 = qo6.M0(2131749170, null);
        if (nd5.c(this.currentAccount)) {
            i = 2131749171;
        } else {
            i = 2131749172;
        }
        r0(M0, an.I2(an.S2(qo6.M0(i, null), -1, 0, new cj1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93Var);
        lh3Var.n(350L);
        this.c.setItemAnimator(lh3Var);
        this.c.setOnItemClickListener(new ig9(this, (byte) 21));
        this.s.addView(new hs4(getParentActivity()), tzg.c(-1.0f, -1));
        sgb.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, an.M(20.0f), 0, an.M(10.0f));
        ip ipVar = new ip(getParentActivity(), false, true, false);
        this.o0 = ipVar;
        ipVar.setTypeface(an.o());
        this.o0.setTextSize(an.M(32.0f));
        this.o0.setGravity(17);
        qsd.U(this.o0, ord.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        hr2 hr2Var = new hr2(2131231971, 0);
        hr2Var.d = false;
        hr2Var.L = 0.5f;
        hr2Var.M = 0.5f;
        hr2Var.r = -an.M(3.0f);
        hr2Var.s = 0.0f;
        this.n0.setSpan(hr2Var, 0, 1, 33);
        this.m0.addView(this.o0, tzg.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        ip ipVar2 = new ip(getParentActivity(), false, false, false);
        this.p0 = ipVar2;
        ipVar2.setTextSize(an.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(qo6.M0(2131742135, null));
        qsd.U(this.p0, ord.t6, this.resourceProvider);
        this.m0.addView(this.p0, tzg.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = nd5.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            z71 z71Var = new z71(this.resourceProvider, getParentActivity(), true);
            z71Var.setRoundRadius(24);
            this.r0 = z71Var;
            z71Var.i(qo6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) {
                public final ild b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ild ildVar = this.b;
                    switch (b) {
                        case 0:
                            z71 z71Var2 = ildVar.r0;
                            if (z71Var2 != null && !z71Var2.U) {
                                z71Var2.setLoading(true);
                                int currentAccount = ildVar.getCurrentAccount();
                                vi2 vi2Var = new vi2(z71Var2, ildVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new ed5(vi2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            ildVar.presentFragment(new rv0(1, ildVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(this.r0, tzg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            z71 z71Var2 = new z71(this.resourceProvider, getParentActivity(), true);
            z71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new hr2(2131231987, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) qo6.M0(2131743491, null));
            z71Var2.i(spannableStringBuilder, false, true);
            z71Var2.setOnClickListener(new View.OnClickListener(this) {
                public final ild b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view2) {
                    byte b = r2;
                    ild ildVar = this.b;
                    switch (b) {
                        case 0:
                            z71 z71Var22 = ildVar.r0;
                            if (z71Var22 != null && !z71Var22.U) {
                                z71Var22.setLoading(true);
                                int currentAccount = ildVar.getCurrentAccount();
                                vi2 vi2Var = new vi2(z71Var22, ildVar, (byte) 16);
                                ?? tLMethod = new TLMethod();
                                tLMethod.ton = true;
                                tLMethod.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod, new ed5(vi2Var, (byte) 0));
                                return;
                            }
                            return;
                        default:
                            ildVar.presentFragment(new rv0(1, ildVar.getUserConfig().e()));
                            return;
                    }
                }
            });
            this.q0.addView(z71Var2, tzg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, tzg.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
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
        if (i == e38.B3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            p0();
        } else if (i == e38.F3) {
            sgb v = sgb.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                p0();
            }
        } else if (i == e38.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
            }
        } else if (i == e38.E3) {
            N0();
        } else if (i == e38.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override
    public final int getNavigationBarColor() {
        return ord.v0(null, ord.c5, false);
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        k3b k3bVar = this.Y;
        if (k3bVar == null || motionEvent == null || k3bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.B3);
        e38.f(this.currentAccount).b(this, e38.E3);
        e38.f(this.currentAccount).b(this, e38.F3);
        e38.f(this.currentAccount).b(this, e38.G3);
        e38.f(this.currentAccount).b(this, e38.I3);
        sgb.v(this.currentAccount, true).Q(true);
        sgb.v(this.currentAccount, true).P();
        bw0.g(this.currentAccount).j(getUserConfig().e(), true);
        sgb.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        oo9 oo9Var = this.c;
        if (oo9Var != null) {
            oo9Var.removeCallbacks(this.j0);
        }
        e38.f(this.currentAccount).n(this, e38.B3);
        e38.f(this.currentAccount).n(this, e38.E3);
        e38.f(this.currentAccount).n(this, e38.F3);
        e38.f(this.currentAccount).n(this, e38.G3);
        e38.f(this.currentAccount).n(this, e38.I3);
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
        vye vyeVar = this.W;
        if (vyeVar != null) {
            vyeVar.setPaused(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        vye vyeVar = this.W;
        if (vyeVar != null) {
            vyeVar.setPaused(false);
        }
    }

    @Override
    public final void p0() {
        k3b k3bVar;
        super.p0();
        if (this.i0 && (k3bVar = this.Y) != null && this.e0 != -1) {
            k3bVar.a();
        }
        this.i0 = false;
    }

    @Override
    public final void q0() {
        this.s.addView(this.Y, tzg.c(-1.0f, -1));
        this.Y.v(this.c, new eld(this, (byte) 0));
        k3b k3bVar = this.Y;
        vib vibVar = this.X;
        fpe viewPager = vibVar.getViewPager();
        vib vibVar2 = this.X;
        Objects.requireNonNull(vibVar2);
        k3bVar.y(vibVar, viewPager, new ryb(vibVar2, (byte) 4));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override
    public final to9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new sib(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override
    public final xh6 t0(Context context) {
        k3b k3bVar = this.Y;
        k3bVar.getClass();
        return new uj2((Object) k3bVar, (byte) 5);
    }

    @Override
    public final neb u0() {
        return new gld(getParentActivity(), 75, 1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean v0() {
        return false;
    }

    @Override
    public final View w0(Context context) {
        throw null;
    }

    @Override
    public final float y0() {
        oo9 oo9Var = this.c;
        if (oo9Var == null) {
            return 0.0f;
        }
        return oo9Var.getY();
    }

    @Override
    public final View z0() {
        return this.Y;
    }
}
