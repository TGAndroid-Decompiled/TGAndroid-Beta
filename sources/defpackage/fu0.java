package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueWithdrawalUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fu0 extends e implements tw7 {
    public final pk1 E;
    public final pk1 F;
    public final pk1 G;
    public final pk1 H;
    public final pk1 I;
    public final pk1 J;
    public final SpannableStringBuilder K;
    public ebb L;
    public FrameLayout M;
    public FrameLayout N;
    public owc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public jo U;
    public jo V;
    public bu0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public cu0 a0;
    public final long b;
    public xb b0;
    public final boolean c;
    public l61 c0;
    public z92 d;
    public final gp2[] d0;
    public pmc e;
    public u1 e0;
    public bwa f;
    public RelativeSizeSpan f0;
    public jo g0;
    public g19 h;
    public jo h0;
    public l61 i0;
    public double j0;
    public b41 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public bdb p0;
    public bdb q0;
    public View r;
    public DecimalFormat r0;
    public mn0 s;
    public SpannableStringBuilder s0;
    public final rt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public bdb y;

    public fu0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = pk1.a("XTR", wi6.M0(2131752936, null));
        this.F = pk1.a("XTR", wi6.M0(2131752934, null));
        this.G = pk1.a("XTR", wi6.M0(2131752933, null));
        this.H = pk1.a("TON", wi6.M0(2131753011, null));
        this.I = pk1.a("TON", wi6.M0(2131753010, null));
        this.J = pk1.a("TON", wi6.M0(2131753009, null));
        this.X = false;
        this.Y = true;
        this.d0 = new gp2[1];
        this.t0 = new rt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        if (j == getUserConfig().e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (i == 0) {
            pu0.g(this.currentAccount).r(j);
            if (!z) {
                pu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            pu0 g = pu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = wi6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.F2.f());
        } else {
            M0 = wi6.M0(2131752932, null);
        }
        this.K = bm.H2(bm.R2(M0, -1, 0, new rt0(this, (byte) 2), null), true);
    }

    public static int b0(fu0 fu0Var) {
        return fu0Var.currentAccount;
    }

    public static int c0(fu0 fu0Var) {
        return fu0Var.currentAccount;
    }

    public static k0c d0(fu0 fu0Var) {
        return fu0Var.resourceProvider;
    }

    public static int e0(fu0 fu0Var) {
        return fu0Var.currentAccount;
    }

    public static int l0(fu0 fu0Var) {
        return fu0Var.currentAccount;
    }

    public static String y0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            if (i4 == 0) {
                return String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7));
            }
            return String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return wi6.a0(null, null, 2131746915, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        xb xbVar = this.b0;
        if (xbVar.e0 && !xbVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = j41.b0(this).Q(2131624291, 36, bm.W2(wi6.a0(null, null, 2131752927, y0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().n4.F2.f()) {
                j41.b0(this).M(getParentActivity().getResources().getDrawable(2131232790).mutate(), bm.R2(wi6.G((int) getMessagesController().n4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new rt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                ut0 ut0Var = new ut0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = ut0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.y0(new tt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        ebb ebbVar;
        int i;
        int i2;
        View view;
        boolean z;
        View view2;
        if (!this.a && this.c) {
            this.f = null;
            this.h = null;
            frameLayout = new FrameLayout(context);
        } else {
            bwa bwaVar = new bwa(context);
            this.f = bwaVar;
            bwaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new d65(this));
            bwa bwaVar2 = this.f;
            bwaVar2.getClass();
            this.h = new g19((byte) 9, context, bwaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(p0c.U6));
        this.d = new z92(context, null, false, getResourceProvider());
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.b));
        this.d.k(Z1, true);
        this.simpleActionBar.setTitle(moc.r(Z1));
        boolean z2 = this.a;
        dxa dxaVar = this.simpleActionBar;
        if (!z2) {
            dxaVar.setSubtitle(wi6.M0(2131752924, null));
        } else {
            dxaVar.setSubtitle(wi6.M0(2131752923, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            ebbVar = new ebb(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            ebbVar = null;
        }
        this.L = ebbVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            ei9 ei9Var = new ei9(context, this.resourceProvider, this.f);
            this.O = ei9Var;
            ei9Var.setAdapter(new du0(this, context, ei9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            this.N.addView(ei9Var.n(-2, true), o6f.e(-1, 48, 48));
            this.M.addView(ei9Var, o6f.c(-1.0f, -1));
        } else if (ebbVar != null) {
            this.O = ebbVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = p0c.X5;
        r1c.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar = new jo(context, false, true, true);
        this.U = joVar;
        joVar.setTypeface(bm.o());
        jo joVar2 = this.U;
        int i4 = p0c.A6;
        r1c.U(joVar2, i4, getResourceProvider());
        this.U.setTextSize(bm.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, o6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar3 = new jo(context, true, true, true);
        this.V = joVar3;
        joVar3.setGravity(17);
        jo joVar4 = this.V;
        int i5 = p0c.s6;
        r1c.U(joVar4, i5, getResourceProvider());
        this.V.setTextSize(bm.M(14.0f));
        this.R.addView(this.V, o6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        bu0 bu0Var = new bu0((byte) 0, context, this);
        this.W = bu0Var;
        bu0Var.setText(wi6.M0(2131752928, null));
        this.W.setLeftPadding(bm.M(36.0f));
        cu0 cu0Var = new cu0(context, (byte) 0);
        this.a0 = cu0Var;
        cu0Var.setFocusable(false);
        r1c.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(bm.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = bm.M(16.0f);
        this.a0.setPadding(bm.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        r1c.C(this.a0, p0c.fg, getResourceProvider());
        r1c.y(this.a0, p0c.gg, getResourceProvider());
        cu0 cu0Var2 = this.a0;
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        cu0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new yt0(this, (byte) 0));
        this.a0.addTextChangedListener(new d7(this, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232790);
        linearLayout.addView(imageView, o6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, o6f.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, o6f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new t6(this, (byte) 2));
        this.R.addView(this.W, o6f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.b0 = xbVar;
        xbVar.setEnabled(pk7.u1(this.currentAccount).n4.i3.f);
        this.b0.i(wi6.M0(2131752944, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final fu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                fu0 fu0Var = this.b;
                switch (b) {
                    case 0:
                        fu0Var.A0();
                        return;
                    default:
                        fu0Var.r0(view3);
                        return;
                }
            }
        });
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.c0 = l61Var;
        l61Var.setEnabled(true);
        this.c0.i(wi6.M0(2131748036, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, o6f.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), o6f.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, o6f.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, o6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        r1c.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar5 = new jo(context, false, true, true);
        this.g0 = joVar5;
        joVar5.setTypeface(bm.o());
        r1c.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(bm.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, o6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar6 = new jo(context, true, true, true);
        this.h0 = joVar6;
        joVar6.setGravity(17);
        r1c.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(bm.M(14.0f));
        this.e0.addView(this.h0, o6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.i0 = l61Var2;
        l61Var2.setEnabled(pk7.u1(this.currentAccount).n4.i3.f);
        l61 l61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748037;
        } else {
            i2 = 2131748013;
        }
        l61Var3.i(wi6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final fu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                fu0 fu0Var = this.b;
                switch (b) {
                    case 0:
                        fu0Var.A0();
                        return;
                    default:
                        fu0Var.r0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, o6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        pmc pmcVar = new pmc(this, new vt0(this, (byte) 1), new st0(this), new yn0(this, (byte) 5));
        this.e = pmcVar;
        pmcVar.z1();
        pmc pmcVar2 = this.e;
        pmcVar2.g3.r = false;
        pmcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        bwa bwaVar3 = this.f;
        pmc pmcVar3 = this.e;
        if (bwaVar3 != null) {
            getParentActivity();
            wh2 wh2Var = new wh2((Object) bwaVar3, (byte) 5);
            pmcVar3.f3 = wh2Var;
            pmcVar3.setLayoutManager(wh2Var);
            this.f.v(this.e, new st0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new st0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(o6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(pmcVar3, o6f.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().j(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.N;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), o6f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        mn0 mn0Var = new mn0(0, new st0(this), a73.h, 380L, false);
        this.s = mn0Var;
        bwa bwaVar4 = this.f;
        if (bwaVar4 != null && bwaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        mn0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            ebb ebbVar2 = this.L;
            x45 x45Var = this.glassEngine;
            if (ebbVar2 != null) {
                ebbVar2.setGlassEngine(x45Var);
            } else {
                x45Var.c(this.O);
            }
            getBaseSimpleGlass().p = new nh0(this, new fe(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            qm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(v7e.m(this.resourceProvider));
            c.r(bm.M(9.66f));
            c.s(bm.M(18.0f));
            frameLayout6.setBackground(c);
        }
        bm.F2(this.d.e);
        frameLayout2.addView(this.d.e, o6f.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (bm.B(p0c.v0(null, p0c.X5, false)) <= 0.721f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        owc owcVar = this.O;
        if (owcVar != null && owcVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void m0() {
        if (this.e != null) {
            int i = 0;
            bm.z3(this.d.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
            pmc pmcVar = this.e;
            hx5 hx5Var = this.mSystemInsets;
            oh0.i(pmcVar, hx5Var.b, hx5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                bwa bwaVar = this.f;
                bwaVar.C();
                bwaVar.requestLayout();
                bwaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = bm.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                z0();
            }
        }
    }

    public final void n0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        xl1 xl1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if (h == null) {
                tL_starsRevenueStatus2 = null;
            } else {
                tL_starsRevenueStatus2 = h.status;
            }
            if (tL_starsRevenueStatus2 == this.x) {
                return;
            }
        }
        this.w = h;
        if (h == null) {
            tL_starsRevenueStatus = null;
        } else {
            tL_starsRevenueStatus = h.status;
        }
        this.x = tL_starsRevenueStatus;
        if (h != null) {
            this.j0 = h.usd_rate;
            bdb g0 = pdb.g0(h.revenue_graph, wi6.M0(2131752938, null), 2, false);
            this.y = g0;
            if (g0 != null && (xl1Var = g0.d) != null && (arrayList = xl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                bdb bdbVar = this.y;
                bdbVar.h = true;
                ((wl1) bdbVar.d.d.get(0)).g = p0c.hk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            x0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            pmc pmcVar = this.e;
            if (pmcVar != null) {
                bwa bwaVar = this.f;
                if (bwaVar != null && bwaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                jmc jmcVar = pmcVar.g3;
                if (bwaVar == null) {
                    z2 = true;
                }
                jmcVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.I3);
        n0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        xw7.f(this.currentAccount).n(this, xw7.I3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        m0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z92 z92Var = this.d;
            if (z92Var != null) {
                z92Var.i(p0c.v0(null, p0c.xj, false), p0c.v0(null, p0c.yj, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        long j;
        int i3;
        int i4;
        int i5;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i6;
        this.n = -1;
        pu0 g = pu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(ykc.h(2, this.u0, this.y));
            arrayList.add(ykc.D(-1, null));
            arrayList.add(ykc.b(wi6.M0(2131752937, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                pk1 pk1Var = this.E;
                pk1Var.a = false;
                pk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                pk1Var.i = starsAmount3;
                pk1Var.h = "XTR";
                pk1Var.f = "USD";
                double d = this.j0;
                pk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                pk1 pk1Var2 = this.F;
                pk1Var2.a = false;
                pk1Var2.g = true;
                pk1Var2.i = tL_starsRevenueStatus2.current_balance;
                pk1Var2.h = "XTR";
                pk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                pk1Var2.f = "USD";
                pk1 pk1Var3 = this.G;
                pk1Var3.a = false;
                pk1Var3.g = true;
                pk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                pk1Var3.h = "XTR";
                pk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                pk1Var3.f = "USD";
                x0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(ykc.w(this.E));
            arrayList.add(ykc.w(this.F));
            arrayList.add(ykc.w(this.G));
            if (this.c) {
                i5 = 2131745229;
            } else {
                i5 = 2131752935;
            }
            arrayList.add(ykc.D(-2, wi6.M0(i5, null)));
            arrayList.add(ykc.b(wi6.M0(2131752947, null)));
            arrayList.add(ykc.j(1, this.R));
            arrayList.add(ykc.D(-3, this.K));
            if (!this.c) {
                if (getMessagesController().n4.R2.f) {
                    arrayList.add(bc.i(2, p0c.u0(p0c.dk, this.resourceProvider), eb2.b0(wi6.M0(2131753132, null)), wi6.M0(2131753133, null)));
                    arrayList.add(ykc.D(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(ykc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.H2(bm.R2(wi6.a0(null, null, 2131753023, 50), -1, 3, new rt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(ykc.g(spannableStringBuilder));
            }
            bdb bdbVar = this.p0;
            if (bdbVar == null && j2 != null) {
                bdbVar = pdb.g0(j2.top_hours_graph, wi6.M0(2131753025, null), 0, false);
                this.p0 = bdbVar;
                if (bdbVar != null) {
                    bdbVar.n = true;
                }
            }
            if (bdbVar != null && !bdbVar.l) {
                arrayList.add(ykc.h(5, this.u0, bdbVar));
                arrayList.add(ykc.D(-1, null));
            }
            bdb bdbVar2 = this.q0;
            if (bdbVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                bdbVar2 = pdb.g0(statsGraph, wi6.M0(2131753024, null), 2, false);
                this.q0 = bdbVar2;
            } else {
                i = 2;
            }
            if (bdbVar2 != null && !bdbVar2.l) {
                arrayList.add(ykc.h(i, this.u0, bdbVar2));
                arrayList.add(ykc.D(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                pk1 pk1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                pk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                pk1Var4.e = (long) (d3 * d2 * 100.0d);
                if (this.r0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.r0 = decimalFormat;
                    i3 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.r0.setMaximumFractionDigits(6);
                    this.r0.setGroupingUsed(false);
                } else {
                    i3 = 2;
                }
                DecimalFormat decimalFormat2 = this.r0;
                if (d3 <= 1.5d) {
                    i3 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i3);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sk1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + mj0.h().e(j, "USD"));
                this.H.f = "USD";
                pk1 pk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                pk1Var5.d = j4;
                pk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                pk1Var5.f = "USD";
                pk1 pk1Var6 = this.J;
                pk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                pk1Var6.d = j5;
                pk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                pk1Var6.f = "USD";
                this.o0 = true;
                l61 l61Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                l61Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(ykc.b(wi6.M0(2131753012, null)));
                arrayList.add(ykc.w(this.H));
                arrayList.add(ykc.w(this.I));
                arrayList.add(ykc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.H2(bm.R2(wi6.M0(2131753008, null), -1, 3, new rt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(ykc.D(-4, spannableStringBuilder3));
            }
            arrayList.add(ykc.b(wi6.M0(2131753029, null)));
            arrayList.add(ykc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (pk7.u1(this.currentAccount).n4.i3.f) {
                    i2 = 2131753028;
                } else {
                    i2 = 2131753026;
                }
                spannableStringBuilder4 = bm.H2(bm.R2(wi6.M0(i2, null), -1, 3, new rt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(ykc.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(ykc.n(this.h, -2));
        }
    }

    public final void q0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = znc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(this.currentAccount).l1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(this.currentAccount).l1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new wt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void r0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && f85.c(this.currentAccount)) {
                f85.g(this, this.H.d, new vt0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.Z = (byte) 1;
            twoStepVerificationActivity.b0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.y0(new tt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void s0(Context context, View view) {
        if (view.isEnabled()) {
            l61 l61Var = this.c0;
            if (!l61Var.R) {
                l61Var.setLoading(true);
                TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
                tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = pk7.u1(this.currentAccount).l1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new km(this, context, (byte) 5));
            }
        }
    }

    public final void t0() {
        showDialog(sk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void u0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (tL_error != null) {
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new wf7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                }
                j41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = wi6.M0(2131751253, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = p0c.d5;
            r1c.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(bm.W2(wi6.M0(2131742238, null)));
            linearLayout.addView(textView, o6f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231632);
            if (wi6.a0) {
                i2 = bm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = bm.M(9.0f);
            if (wi6.a0) {
                M = 0;
            } else {
                M = bm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            r1c.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(bm.W2(wi6.M0(2131751256, null)));
            if (wi6.a0) {
                linearLayout2.addView(textView2, o6f.o(-1, -2));
                linearLayout2.addView(imageView, o6f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, o6f.o(-2, -2));
                linearLayout2.addView(textView2, o6f.o(-1, -2));
            }
            LinearLayout k = xu2.k(activity, 0);
            linearLayout.addView(k, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231632);
            if (wi6.a0) {
                i4 = bm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = bm.M(9.0f);
            if (wi6.a0) {
                M2 = 0;
            } else {
                M2 = bm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            r1c.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            r1c.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (wi6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(bm.W2(wi6.M0(2131751255, null)));
            if (wi6.a0) {
                k.addView(textView3, o6f.o(-1, -2));
                i6 = 5;
                k.addView(imageView2, o6f.r(-2, -2, 5));
            } else {
                i6 = 5;
                k.addView(imageView2, o6f.o(-2, -2));
                k.addView(textView3, o6f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(wi6.M0(2131751247, null), new st0(this));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                r1c.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (wi6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                nu9.q(textView4, i7 | 48, null, 2131751254);
                linearLayout.addView(textView4, o6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(wi6.M0(2131747424, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(deVar);
                return;
            } else {
                showDialog(deVar);
                return;
            }
        }
        twoStepVerificationActivity.u0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            s11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            s11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        long j;
        b41.e();
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().n4.F2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.F2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        cu0 cu0Var = this.a0;
        cu0Var.setSelection(cu0Var.getText().length());
        this.X = false;
        rt0 rt0Var = this.t0;
        bm.r(rt0Var);
        rt0Var.run();
    }

    public final void w0(ykc ykcVar) {
        boolean J = ykcVar.J(yab.class);
        Object obj = ykcVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            k0c resourceProvider = getResourceProvider();
            fbb.m1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            sk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) ykcVar.H, this.b, this.resourceProvider);
        } else if (ykcVar.d == 2) {
            presentFragment(new wh1(this.b));
        }
    }

    public final void x0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fbb.c1(false, TextUtils.concat("XTR ", fbb.I0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + mj0.h().e(j, "USD"));
            bu0 bu0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bu0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                cu0 cu0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                cu0Var.setText(Long.toString(j2));
                cu0 cu0Var2 = this.a0;
                cu0Var2.setSelection(cu0Var2.getText().length());
                this.X = false;
                xb xbVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                xbVar.setEnabled(z);
            }
            this.Q = i;
            rt0 rt0Var = this.t0;
            bm.r(rt0Var);
            rt0Var.run();
        }
    }

    public final void z0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        mn0 mn0Var = this.s;
        float f2 = 0.0f;
        if (mn0Var == null) {
            f = 0.0f;
        } else {
            f = mn0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * bm.M(44.0f);
        }
        view.setTranslationY(f2);
    }
}
