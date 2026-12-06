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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class eu0 extends e implements ut7 {
    public final mk1 E;
    public final mk1 F;
    public final mk1 G;
    public final mk1 H;
    public final mk1 I;
    public final mk1 J;
    public final SpannableStringBuilder K;
    public b7b L;
    public FrameLayout M;
    public FrameLayout N;
    public tqc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public ao U;
    public ao V;
    public au0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public bu0 a0;
    public final long b;
    public wb b0;
    public final boolean c;
    public g61 c0;
    public y92 d;
    public final ro2[] d0;
    public mhc e;
    public u1 e0;
    public gsa f;
    public RelativeSizeSpan f0;
    public ao g0;
    public ox8 h;
    public ao h0;
    public g61 i0;
    public double j0;
    public z31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public x8b p0;
    public x8b q0;
    public View r;
    public DecimalFormat r0;
    public in0 s;
    public SpannableStringBuilder s0;
    public final qt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public x8b y;

    public eu0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = mk1.a("XTR", fg6.M0(2131752935, null));
        this.F = mk1.a("XTR", fg6.M0(2131752933, null));
        this.G = mk1.a("XTR", fg6.M0(2131752932, null));
        this.H = mk1.a("TON", fg6.M0(2131753010, null));
        this.I = mk1.a("TON", fg6.M0(2131753009, null));
        this.J = mk1.a("TON", fg6.M0(2131753008, null));
        this.X = false;
        this.Y = true;
        this.d0 = new ro2[1];
        this.t0 = new qt0(this, (byte) 0);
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
            ou0.g(this.currentAccount).r(j);
            if (!z) {
                ou0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            ou0 g = ou0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = fg6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.B2.f());
        } else {
            M0 = fg6.M0(2131752931, null);
        }
        this.K = ul.F2(ul.P2(M0, -1, 0, new qt0(this, (byte) 2), null), true);
    }

    public static int b0(eu0 eu0Var) {
        return eu0Var.currentAccount;
    }

    public static int c0(eu0 eu0Var) {
        return eu0Var.currentAccount;
    }

    public static nvb d0(eu0 eu0Var) {
        return eu0Var.resourceProvider;
    }

    public static int e0(eu0 eu0Var) {
        return eu0Var.currentAccount;
    }

    public static int l0(eu0 eu0Var) {
        return eu0Var.currentAccount;
    }

    public static String x0(int i) {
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
        return fg6.a0(null, null, 2131746997, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        b7b b7bVar;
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
            gsa gsaVar = new gsa(context);
            this.f = gsaVar;
            gsaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new bu9(this, (byte) 9));
            gsa gsaVar2 = this.f;
            gsaVar2.getClass();
            this.h = new ox8((byte) 9, context, gsaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(svb.a7));
        this.d = new y92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(ijc.r(X1));
        boolean z2 = this.a;
        ata ataVar = this.simpleActionBar;
        if (!z2) {
            ataVar.setSubtitle(fg6.M0(2131752923, null));
        } else {
            ataVar.setSubtitle(fg6.M0(2131752922, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new je0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            b7bVar = new b7b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            b7bVar = null;
        }
        this.L = b7bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            fe9 fe9Var = new fe9(context, this.resourceProvider, this.f);
            this.O = fe9Var;
            fe9Var.setAdapter(new cu0(this, context, fe9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            this.N.addView(fe9Var.k(-2, true), n0f.e(-1, 48, 48));
            this.M.addView(fe9Var, n0f.c(-1.0f, -1));
        } else if (b7bVar != null) {
            this.O = b7bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = svb.d6;
        qwb.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, ul.M(17.0f));
        ao aoVar = new ao(context, false, true, true);
        this.U = aoVar;
        aoVar.setTypeface(ul.o());
        ao aoVar2 = this.U;
        int i4 = svb.G6;
        qwb.U(aoVar2, i4, getResourceProvider());
        this.U.setTextSize(ul.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, n0f.t(-1, 38, 49, 22, 15, 22, 0));
        ao aoVar3 = new ao(context, true, true, true);
        this.V = aoVar3;
        aoVar3.setGravity(17);
        ao aoVar4 = this.V;
        int i5 = svb.y6;
        qwb.U(aoVar4, i5, getResourceProvider());
        this.V.setTextSize(ul.M(14.0f));
        this.R.addView(this.V, n0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        au0 au0Var = new au0((byte) 0, context, this);
        this.W = au0Var;
        au0Var.setText(fg6.M0(2131752927, null));
        this.W.setLeftPadding(ul.M(36.0f));
        bu0 bu0Var = new bu0(context, (byte) 0);
        this.a0 = bu0Var;
        bu0Var.setFocusable(false);
        qwb.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(ul.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = ul.M(16.0f);
        this.a0.setPadding(ul.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        qwb.C(this.a0, svb.lg, getResourceProvider());
        qwb.y(this.a0, svb.mg, getResourceProvider());
        bu0 bu0Var2 = this.a0;
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        bu0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new xt0(this, (byte) 0));
        this.a0.addTextChangedListener(new d7(this, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232783);
        linearLayout.addView(imageView, n0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, n0f.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, n0f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new t6(this, (byte) 2));
        this.R.addView(this.W, n0f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        wb wbVar = new wb(context, true, getResourceProvider(), (byte) 3);
        wbVar.setRoundRadius(24);
        this.b0 = wbVar;
        wbVar.setEnabled(qh7.s1(this.currentAccount).n4.e3.f);
        this.b0.i(fg6.M0(2131752943, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final eu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                eu0 eu0Var = this.b;
                switch (b) {
                    case 0:
                        eu0Var.z0();
                        return;
                    default:
                        eu0Var.q0(view3);
                        return;
                }
            }
        });
        g61 g61Var = new g61(getResourceProvider(), context, true);
        g61Var.setRoundRadius(24);
        this.c0 = g61Var;
        g61Var.setEnabled(true);
        this.c0.i(fg6.M0(2131748118, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, n0f.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), n0f.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, n0f.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, n0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        qwb.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, ul.M(17.0f));
        ao aoVar5 = new ao(context, false, true, true);
        this.g0 = aoVar5;
        aoVar5.setTypeface(ul.o());
        qwb.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(ul.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, n0f.t(-1, 38, 49, 22, 15, 22, 0));
        ao aoVar6 = new ao(context, true, true, true);
        this.h0 = aoVar6;
        aoVar6.setGravity(17);
        qwb.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(ul.M(14.0f));
        this.e0.addView(this.h0, n0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        g61 g61Var2 = new g61(this.resourceProvider, context, true);
        g61Var2.setRoundRadius(24);
        this.i0 = g61Var2;
        g61Var2.setEnabled(qh7.s1(this.currentAccount).n4.e3.f);
        g61 g61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748119;
        } else {
            i2 = 2131748095;
        }
        g61Var3.i(fg6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final eu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                eu0 eu0Var = this.b;
                switch (b) {
                    case 0:
                        eu0Var.z0();
                        return;
                    default:
                        eu0Var.q0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, n0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        mhc mhcVar = new mhc(this, new ut0(this, (byte) 1), new rt0(this), new un0(this, (byte) 5));
        this.e = mhcVar;
        mhcVar.y1();
        mhc mhcVar2 = this.e;
        mhcVar2.h3.r = false;
        mhcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        gsa gsaVar3 = this.f;
        mhc mhcVar3 = this.e;
        if (gsaVar3 != null) {
            getParentActivity();
            jh2 jh2Var = new jh2((Object) gsaVar3, (byte) 5);
            mhcVar3.g3 = jh2Var;
            mhcVar3.setLayoutManager(jh2Var);
            this.f.v(this.e, new rt0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new rt0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(mhcVar3, n0f.c(-1.0f, -1));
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
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), n0f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        in0 in0Var = new in0(0, new rt0(this), n63.h, 380L, false);
        this.s = in0Var;
        gsa gsaVar4 = this.f;
        if (gsaVar4 != null && gsaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        in0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            b7b b7bVar2 = this.L;
            t25 t25Var = this.glassEngine;
            if (b7bVar2 != null) {
                b7bVar2.setGlassEngine(t25Var);
            } else {
                t25Var.c(this.O);
            }
            getBaseSimpleGlass().o = new gh0(this, new yd(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            lm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(c2e.l(this.resourceProvider));
            c.r(ul.M(9.66f));
            c.s(ul.M(18.0f));
            frameLayout6.setBackground(c);
        }
        ul.D2(this.d.e);
        frameLayout2.addView(this.d.e, n0f.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.F3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ul.B(svb.x0(null, svb.d6, false)) <= 0.721f) {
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
        tqc tqcVar = this.O;
        if (tqcVar != null && tqcVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void m0() {
        if (this.e != null) {
            int i = 0;
            ul.x3(this.d.e, 0, ((a.getCurrentActionBarHeight() - ul.M(42.0f)) / 2) + this.mSystemInsets.b, ul.M(6.0f), 0);
            mhc mhcVar = this.e;
            uu5 uu5Var = this.mSystemInsets;
            hh0.i(mhcVar, uu5Var.b, uu5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                gsa gsaVar = this.f;
                gsaVar.C();
                gsaVar.requestLayout();
                gsaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = ul.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                y0();
            }
        }
    }

    public final void n0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        vl1 vl1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(this.b, false);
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
            x8b g0 = l9b.g0(h.revenue_graph, fg6.M0(2131752937, null), 2, false);
            this.y = g0;
            if (g0 != null && (vl1Var = g0.d) != null && (arrayList = vl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                x8b x8bVar = this.y;
                x8bVar.h = true;
                ((ul1) x8bVar.d.d.get(0)).g = svb.nk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            w0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            mhc mhcVar = this.e;
            if (mhcVar != null) {
                gsa gsaVar = this.f;
                if (gsaVar != null && gsaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                hhc hhcVar = mhcVar.h3;
                if (gsaVar == null) {
                    z2 = true;
                }
                hhcVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void o0(ArrayList arrayList) {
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
        ou0 g = ou0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(yfc.h(2, this.u0, this.y));
            arrayList.add(yfc.C(-1, null));
            arrayList.add(yfc.b(fg6.M0(2131752936, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                mk1 mk1Var = this.E;
                mk1Var.a = false;
                mk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                mk1Var.i = starsAmount3;
                mk1Var.h = "XTR";
                mk1Var.f = "USD";
                double d = this.j0;
                mk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                mk1 mk1Var2 = this.F;
                mk1Var2.a = false;
                mk1Var2.g = true;
                mk1Var2.i = tL_starsRevenueStatus2.current_balance;
                mk1Var2.h = "XTR";
                mk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                mk1Var2.f = "USD";
                mk1 mk1Var3 = this.G;
                mk1Var3.a = false;
                mk1Var3.g = true;
                mk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                mk1Var3.h = "XTR";
                mk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                mk1Var3.f = "USD";
                w0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(yfc.w(this.E));
            arrayList.add(yfc.w(this.F));
            arrayList.add(yfc.w(this.G));
            if (this.c) {
                i5 = 2131745318;
            } else {
                i5 = 2131752934;
            }
            arrayList.add(yfc.C(-2, fg6.M0(i5, null)));
            arrayList.add(yfc.b(fg6.M0(2131752946, null)));
            arrayList.add(yfc.j(1, this.R));
            arrayList.add(yfc.C(-3, this.K));
            if (!this.c) {
                if (getMessagesController().n4.N2.f) {
                    arrayList.add(ac.i(2, svb.w0(svb.jk, this.resourceProvider), za2.b0(fg6.M0(2131753131, null)), fg6.M0(2131753132, null)));
                    arrayList.add(yfc.C(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(yfc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = ul.F2(ul.P2(fg6.a0(null, null, 2131753022, 50), -1, 3, new qt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(yfc.g(spannableStringBuilder));
            }
            x8b x8bVar = this.p0;
            if (x8bVar == null && j2 != null) {
                x8bVar = l9b.g0(j2.top_hours_graph, fg6.M0(2131753024, null), 0, false);
                this.p0 = x8bVar;
                if (x8bVar != null) {
                    x8bVar.n = true;
                }
            }
            if (x8bVar != null && !x8bVar.l) {
                arrayList.add(yfc.h(5, this.u0, x8bVar));
                arrayList.add(yfc.C(-1, null));
            }
            x8b x8bVar2 = this.q0;
            if (x8bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                x8bVar2 = l9b.g0(statsGraph, fg6.M0(2131753023, null), 2, false);
                this.q0 = x8bVar2;
            } else {
                i = 2;
            }
            if (x8bVar2 != null && !x8bVar2.l) {
                arrayList.add(yfc.h(i, this.u0, x8bVar2));
                arrayList.add(yfc.C(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                mk1 mk1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                mk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                mk1Var4.e = (long) (d3 * d2 * 100.0d);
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pk1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + gj0.h().e(j, "USD"));
                this.H.f = "USD";
                mk1 mk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                mk1Var5.d = j4;
                mk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                mk1Var5.f = "USD";
                mk1 mk1Var6 = this.J;
                mk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                mk1Var6.d = j5;
                mk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                mk1Var6.f = "USD";
                this.o0 = true;
                g61 g61Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                g61Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(yfc.b(fg6.M0(2131753011, null)));
                arrayList.add(yfc.w(this.H));
                arrayList.add(yfc.w(this.I));
                arrayList.add(yfc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = ul.F2(ul.P2(fg6.M0(2131753007, null), -1, 3, new qt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(yfc.C(-4, spannableStringBuilder3));
            }
            arrayList.add(yfc.b(fg6.M0(2131753028, null)));
            arrayList.add(yfc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (qh7.s1(this.currentAccount).n4.e3.f) {
                    i2 = 2131753027;
                } else {
                    i2 = 2131753025;
                }
                spannableStringBuilder4 = ul.F2(ul.P2(fg6.M0(i2, null), -1, 3, new qt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(yfc.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(yfc.n(this.h, -2));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yt7.f(this.currentAccount).b(this, yt7.F3);
        n0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        yt7.f(this.currentAccount).n(this, yt7.F3);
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
            y92 y92Var = this.d;
            if (y92Var != null) {
                y92Var.i(svb.x0(null, svb.Dj, false), svb.x0(null, svb.Ej, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = uic.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = qh7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = qh7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new vt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void q0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && y55.c(this.currentAccount)) {
                y55.g(this, this.H.d, new ut0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.a0 = (byte) 1;
            twoStepVerificationActivity.c0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.x0(new st0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            g61 g61Var = this.c0;
            if (!g61Var.R) {
                g61Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = qh7.s1(this.currentAccount).j1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new dm(this, context, (byte) 5));
            }
        }
    }

    public final void s0() {
        showDialog(pk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new xc7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                }
                h41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = fg6.M0(2131751255, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(ul.M(24.0f), ul.M(2.0f), ul.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = svb.j5;
            qwb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(ul.U2(fg6.M0(2131742364, null)));
            linearLayout.addView(textView, n0f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231630);
            if (fg6.a0) {
                i2 = ul.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = ul.M(9.0f);
            if (fg6.a0) {
                M = 0;
            } else {
                M = ul.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qwb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            qwb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(ul.U2(fg6.M0(2131751258, null)));
            if (fg6.a0) {
                linearLayout2.addView(textView2, n0f.o(-1, -2));
                linearLayout2.addView(imageView, n0f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, n0f.o(-2, -2));
                linearLayout2.addView(textView2, n0f.o(-1, -2));
            }
            LinearLayout l = gu2.l(activity, 0);
            linearLayout.addView(l, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231630);
            if (fg6.a0) {
                i4 = ul.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = ul.M(9.0f);
            if (fg6.a0) {
                M2 = 0;
            } else {
                M2 = ul.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            qwb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            qwb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (fg6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(ul.U2(fg6.M0(2131751257, null)));
            if (fg6.a0) {
                l.addView(textView3, n0f.o(-1, -2));
                i6 = 5;
                l.addView(imageView2, n0f.r(-2, -2, 5));
            } else {
                i6 = 5;
                l.addView(imageView2, n0f.o(-2, -2));
                l.addView(textView3, n0f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(fg6.M0(2131751249, null), new rt0(this));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                qwb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (fg6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                to9.q(textView4, i7 | 48, null, 2131751256);
                linearLayout.addView(textView4, n0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(fg6.M0(2131747506, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(wdVar);
                return;
            } else {
                showDialog(wdVar);
                return;
            }
        }
        twoStepVerificationActivity.t0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            q11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            q11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void u0() {
        long j;
        z31.e();
        TLRPC.TL_payments_starsRevenueStats h = ou0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().n4.B2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.B2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        bu0 bu0Var = this.a0;
        bu0Var.setSelection(bu0Var.getText().length());
        this.X = false;
        qt0 qt0Var = this.t0;
        ul.r(qt0Var);
        qt0Var.run();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(yfc yfcVar) {
        boolean I = yfcVar.I(u6b.class);
        Object obj = yfcVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            nvb resourceProvider = getResourceProvider();
            c7b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            pk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) yfcVar.H, this.b, this.resourceProvider);
        } else if (yfcVar.d == 2) {
            presentFragment(new uh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c7b.b1(false, TextUtils.concat("XTR ", c7b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + gj0.h().e(j, "USD"));
            au0 au0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            au0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                bu0 bu0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                bu0Var.setText(Long.toString(j2));
                bu0 bu0Var2 = this.a0;
                bu0Var2.setSelection(bu0Var2.getText().length());
                this.X = false;
                wb wbVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                wbVar.setEnabled(z);
            }
            this.Q = i;
            qt0 qt0Var = this.t0;
            ul.r(qt0Var);
            qt0Var.run();
        }
    }

    public final void y0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        in0 in0Var = this.s;
        float f2 = 0.0f;
        if (in0Var == null) {
            f = 0.0f;
        } else {
            f = in0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * ul.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void z0() {
        wb wbVar = this.b0;
        if (wbVar.e0 && !wbVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = h41.b0(this).Q(2131624290, 36, ul.U2(fg6.a0(null, null, 2131752926, x0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().n4.B2.f()) {
                h41.b0(this).M(getParentActivity().getResources().getDrawable(2131232783).mutate(), ul.P2(fg6.G((int) getMessagesController().n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                tt0 tt0Var = new tt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = tt0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.x0(new st0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }
}
