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
public final class au0 extends e implements kp7 {
    public final gk1 E;
    public final gk1 F;
    public final gk1 G;
    public final gk1 H;
    public final gk1 I;
    public final gk1 J;
    public final SpannableStringBuilder K;
    public g2b L;
    public FrameLayout M;
    public FrameLayout N;
    public xlc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public jo U;
    public jo V;
    public xt0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public wc a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public c61 c0;
    public i92 d;
    public final do2[] d0;
    public scc e;
    public u1 e0;
    public rna f;
    public RelativeSizeSpan f0;
    public jo g0;
    public fi9 h;
    public jo h0;
    public c61 i0;
    public double j0;
    public v31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public c4b p0;
    public c4b q0;
    public View r;
    public DecimalFormat r0;
    public fn0 s;
    public SpannableStringBuilder s0;
    public final nt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public c4b y;

    public au0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = gk1.a("XTR", nd6.M0(2131752910, null));
        this.F = gk1.a("XTR", nd6.M0(2131752908, null));
        this.G = gk1.a("XTR", nd6.M0(2131752907, null));
        this.H = gk1.a("TON", nd6.M0(2131752985, null));
        this.I = gk1.a("TON", nd6.M0(2131752984, null));
        this.J = gk1.a("TON", nd6.M0(2131752983, null));
        this.X = false;
        this.Y = true;
        this.d0 = new do2[1];
        this.t0 = new nt0(this, (byte) 0);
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
            ku0.g(this.currentAccount).r(j);
            if (!z) {
                ku0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            ku0 g = ku0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = nd6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().m4.y2.f());
        } else {
            M0 = nd6.M0(2131752906, null);
        }
        this.K = hm.D2(hm.N2(M0, -1, 0, new nt0(this, (byte) 2), null), true);
    }

    public static int b0(au0 au0Var) {
        return au0Var.currentAccount;
    }

    public static int c0(au0 au0Var) {
        return au0Var.currentAccount;
    }

    public static wqb d0(au0 au0Var) {
        return au0Var.resourceProvider;
    }

    public static int e0(au0 au0Var) {
        return au0Var.currentAccount;
    }

    public static int l0(au0 au0Var) {
        return au0Var.currentAccount;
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
        return nd6.a0(null, null, 2131747017, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        g2b g2bVar;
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
            rna rnaVar = new rna(context);
            this.f = rnaVar;
            rnaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new p15(this));
            rna rnaVar2 = this.f;
            rnaVar2.getClass();
            this.h = new fi9((byte) 7, context, rnaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(brb.a7));
        this.d = new i92(context, null, false, getResourceProvider());
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.b));
        this.d.k(Y1, true);
        this.simpleActionBar.setTitle(nec.r(Y1));
        boolean z2 = this.a;
        eoa eoaVar = this.simpleActionBar;
        if (!z2) {
            eoaVar.setSubtitle(nd6.M0(2131752898, null));
        } else {
            eoaVar.setSubtitle(nd6.M0(2131752897, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            g2bVar = new g2b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            g2bVar = null;
        }
        this.L = g2bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            y99 y99Var = new y99(context, this.resourceProvider, this.f);
            this.O = y99Var;
            y99Var.setAdapter(new yt0(this, context, y99Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            this.N.addView(y99Var.l(-2, true), dve.e(-1, 48, 48));
            this.M.addView(y99Var, dve.c(-1.0f, -1));
        } else if (g2bVar != null) {
            this.O = g2bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = brb.d6;
        asb.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar = new jo(context, false, true, true);
        this.U = joVar;
        joVar.setTypeface(hm.o());
        jo joVar2 = this.U;
        int i4 = brb.G6;
        asb.U(joVar2, i4, getResourceProvider());
        this.U.setTextSize(hm.L(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar3 = new jo(context, true, true, true);
        this.V = joVar3;
        joVar3.setGravity(17);
        jo joVar4 = this.V;
        int i5 = brb.y6;
        asb.U(joVar4, i5, getResourceProvider());
        this.V.setTextSize(hm.L(14.0f));
        this.R.addView(this.V, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        xt0 xt0Var = new xt0((byte) 0, context, this);
        this.W = xt0Var;
        xt0Var.setText(nd6.M0(2131752902, null));
        this.W.setLeftPadding(hm.L(36.0f));
        wc wcVar = new wc(context, (byte) 1);
        this.a0 = wcVar;
        wcVar.setFocusable(false);
        asb.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(hm.L(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int L = hm.L(16.0f);
        this.a0.setPadding(hm.L(6.0f), L, L, L);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        asb.C(this.a0, brb.lg, getResourceProvider());
        asb.y(this.a0, brb.mg, getResourceProvider());
        wc wcVar2 = this.a0;
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        wcVar2.setGravity(i);
        this.a0.setOnFocusChangeListener(new ut0(this, (byte) 0));
        this.a0.addTextChangedListener(new b7(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232776);
        linearLayout.addView(imageView, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, dve.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, dve.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, (byte) 4));
        this.R.addView(this.W, dve.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        ub ubVar = new ub(context, true, getResourceProvider(), (byte) 3);
        ubVar.setRoundRadius(24);
        this.b0 = ubVar;
        ubVar.setEnabled(ye7.t1(this.currentAccount).m4.b3.f);
        this.b0.i(nd6.M0(2131752918, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final au0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                au0 au0Var = this.b;
                switch (b) {
                    case 0:
                        au0Var.z0();
                        return;
                    default:
                        au0Var.q0(view3);
                        return;
                }
            }
        });
        c61 c61Var = new c61(getResourceProvider(), context, true);
        c61Var.setRoundRadius(24);
        this.c0 = c61Var;
        c61Var.setEnabled(true);
        this.c0.i(nd6.M0(2131748096, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, dve.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), dve.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, dve.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        asb.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar5 = new jo(context, false, true, true);
        this.g0 = joVar5;
        joVar5.setTypeface(hm.o());
        asb.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(hm.L(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar6 = new jo(context, true, true, true);
        this.h0 = joVar6;
        joVar6.setGravity(17);
        asb.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(hm.L(14.0f));
        this.e0.addView(this.h0, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        c61 c61Var2 = new c61(this.resourceProvider, context, true);
        c61Var2.setRoundRadius(24);
        this.i0 = c61Var2;
        c61Var2.setEnabled(ye7.t1(this.currentAccount).m4.b3.f);
        c61 c61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748097;
        } else {
            i2 = 2131748073;
        }
        c61Var3.i(nd6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final au0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                au0 au0Var = this.b;
                switch (b) {
                    case 0:
                        au0Var.z0();
                        return;
                    default:
                        au0Var.q0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        scc sccVar = new scc(this, new rt0(this, (byte) 1), new ot0(this), new rn0(this, (byte) 5));
        this.e = sccVar;
        sccVar.t1();
        scc sccVar2 = this.e;
        sccVar2.g3.r = false;
        sccVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        rna rnaVar3 = this.f;
        scc sccVar3 = this.e;
        if (rnaVar3 != null) {
            getParentActivity();
            ug2 ug2Var = new ug2((Object) rnaVar3, (byte) 5);
            sccVar3.f3 = ug2Var;
            sccVar3.setLayoutManager(ug2Var);
            this.f.v(this.e, new ot0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new ot0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(sccVar3, dve.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().h(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.N;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), dve.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().a(this.r));
        fn0 fn0Var = new fn0(0, new ot0(this), r53.h, 380L, false);
        this.s = fn0Var;
        rna rnaVar4 = this.f;
        if (rnaVar4 != null && rnaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        fn0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            g2b g2bVar2 = this.L;
            o05 o05Var = this.glassEngine;
            if (g2bVar2 != null) {
                g2bVar2.setGlassEngine(o05Var);
            } else {
                o05Var.c(this.O);
            }
            getBaseSimpleGlass().o = new eh0(this, new ke(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            jm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(swd.l(this.resourceProvider));
            c.r(hm.L(9.66f));
            c.s(hm.L(18.0f));
            frameLayout6.setBackground(c);
        }
        hm.B2(this.d.e);
        frameLayout2.addView(this.d.e, dve.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hm.B(brb.w0(null, brb.d6, false)) <= 0.721f) {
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
        xlc xlcVar = this.O;
        if (xlcVar != null && xlcVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void m0() {
        if (this.e != null) {
            int i = 0;
            hm.v3(this.d.e, 0, ((a.getCurrentActionBarHeight() - hm.L(42.0f)) / 2) + this.mSystemInsets.b, hm.L(6.0f), 0);
            scc sccVar = this.e;
            gs5 gs5Var = this.mSystemInsets;
            fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                rna rnaVar = this.f;
                rnaVar.C();
                rnaVar.requestLayout();
                rnaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = hm.L(44.0f);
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
        ol1 ol1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(this.b, false);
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
            c4b g0 = q4b.g0(h.revenue_graph, nd6.M0(2131752912, null), 2, false);
            this.y = g0;
            if (g0 != null && (ol1Var = g0.d) != null && (arrayList = ol1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                c4b c4bVar = this.y;
                c4bVar.h = true;
                ((nl1) c4bVar.d.d.get(0)).g = brb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            w0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            scc sccVar = this.e;
            if (sccVar != null) {
                rna rnaVar = this.f;
                if (rnaVar != null && rnaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                ncc nccVar = sccVar.g3;
                if (rnaVar == null) {
                    z2 = true;
                }
                nccVar.O(z2);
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
        ku0 g = ku0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(ebc.h(2, this.u0, this.y));
            arrayList.add(ebc.B(-1, null));
            arrayList.add(ebc.b(nd6.M0(2131752911, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                gk1 gk1Var = this.E;
                gk1Var.a = false;
                gk1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                gk1Var.i = starsAmount3;
                gk1Var.h = "XTR";
                gk1Var.f = "USD";
                double d = this.j0;
                gk1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                gk1 gk1Var2 = this.F;
                gk1Var2.a = false;
                gk1Var2.g = true;
                gk1Var2.i = tL_starsRevenueStatus2.current_balance;
                gk1Var2.h = "XTR";
                gk1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                gk1Var2.f = "USD";
                gk1 gk1Var3 = this.G;
                gk1Var3.a = false;
                gk1Var3.g = true;
                gk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                gk1Var3.h = "XTR";
                gk1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                gk1Var3.f = "USD";
                w0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(ebc.v(this.E));
            arrayList.add(ebc.v(this.F));
            arrayList.add(ebc.v(this.G));
            if (this.c) {
                i5 = 2131745341;
            } else {
                i5 = 2131752909;
            }
            arrayList.add(ebc.B(-2, nd6.M0(i5, null)));
            arrayList.add(ebc.b(nd6.M0(2131752921, null)));
            arrayList.add(ebc.j(1, this.R));
            arrayList.add(ebc.B(-3, this.K));
            if (!this.c) {
                if (getMessagesController().m4.K2.f) {
                    arrayList.add(yb.i(2, brb.v0(brb.lk, this.resourceProvider), ja2.b0(nd6.M0(2131753106, null)), nd6.M0(2131753107, null)));
                    arrayList.add(ebc.B(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(ebc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = hm.D2(hm.N2(nd6.a0(null, null, 2131752997, 50), -1, 3, new nt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(ebc.g(spannableStringBuilder));
            }
            c4b c4bVar = this.p0;
            if (c4bVar == null && j2 != null) {
                c4bVar = q4b.g0(j2.top_hours_graph, nd6.M0(2131752999, null), 0, false);
                this.p0 = c4bVar;
                if (c4bVar != null) {
                    c4bVar.n = true;
                }
            }
            if (c4bVar != null && !c4bVar.l) {
                arrayList.add(ebc.h(5, this.u0, c4bVar));
                arrayList.add(ebc.B(-1, null));
            }
            c4b c4bVar2 = this.q0;
            if (c4bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                c4bVar2 = q4b.g0(statsGraph, nd6.M0(2131752998, null), 2, false);
                this.q0 = c4bVar2;
            } else {
                i = 2;
            }
            if (c4bVar2 != null && !c4bVar2.l) {
                arrayList.add(ebc.h(i, this.u0, c4bVar2));
                arrayList.add(ebc.B(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                gk1 gk1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                gk1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                gk1Var4.e = (long) (d3 * d2 * 100.0d);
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jk1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + dj0.h().e(j, "USD"));
                this.H.f = "USD";
                gk1 gk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                gk1Var5.d = j4;
                gk1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                gk1Var5.f = "USD";
                gk1 gk1Var6 = this.J;
                gk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                gk1Var6.d = j5;
                gk1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                gk1Var6.f = "USD";
                this.o0 = true;
                c61 c61Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                c61Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(ebc.b(nd6.M0(2131752986, null)));
                arrayList.add(ebc.v(this.H));
                arrayList.add(ebc.v(this.I));
                arrayList.add(ebc.v(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = hm.D2(hm.N2(nd6.M0(2131752982, null), -1, 3, new nt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(ebc.B(-4, spannableStringBuilder3));
            }
            arrayList.add(ebc.b(nd6.M0(2131753003, null)));
            arrayList.add(ebc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (ye7.t1(this.currentAccount).m4.b3.f) {
                    i2 = 2131753002;
                } else {
                    i2 = 2131753000;
                }
                spannableStringBuilder4 = hm.D2(hm.N2(nd6.M0(i2, null), -1, 3, new nt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(ebc.B(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(ebc.n(this.h, -2));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        op7.f(this.currentAccount).n(this, op7.D3);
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
            i92 i92Var = this.d;
            if (i92Var != null) {
                i92Var.i(brb.w0(null, brb.Fj, false), brb.w0(null, brb.Gj, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = aec.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(this.currentAccount).k1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(this.currentAccount).k1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new st0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void q0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && r35.c(this.currentAccount)) {
                r35.g(this, this.H.d, new rt0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.a0 = (byte) 1;
            twoStepVerificationActivity.c0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.x0(new pt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            c61 c61Var = this.c0;
            if (!c61Var.R) {
                c61Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = ye7.t1(this.currentAccount).k1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new qm(this, context, (byte) 5));
            }
        }
    }

    public final void s0() {
        showDialog(jk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        int i2;
        int L;
        int i3;
        int i4;
        int L2;
        int i5;
        int i6;
        int i7;
        if (tL_error != null) {
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ha7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                }
                d41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = nd6.M0(2131751230, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = brb.j5;
            asb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(hm.S2(nd6.M0(2131742463, null)));
            linearLayout.addView(textView, dve.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231628);
            if (nd6.a0) {
                i2 = hm.L(11.0f);
            } else {
                i2 = 0;
            }
            int L3 = hm.L(9.0f);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(11.0f);
            }
            imageView.setPadding(i2, L3, L, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            asb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(hm.S2(nd6.M0(2131751233, null)));
            if (nd6.a0) {
                linearLayout2.addView(textView2, dve.o(-1, -2));
                linearLayout2.addView(imageView, dve.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, dve.o(-2, -2));
                linearLayout2.addView(textView2, dve.o(-1, -2));
            }
            LinearLayout m = ht2.m(activity, 0);
            linearLayout.addView(m, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231628);
            if (nd6.a0) {
                i4 = hm.L(11.0f);
            } else {
                i4 = 0;
            }
            int L4 = hm.L(9.0f);
            if (nd6.a0) {
                L2 = 0;
            } else {
                L2 = hm.L(11.0f);
            }
            imageView2.setPadding(i4, L4, L2, 0);
            asb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            asb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (nd6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(hm.S2(nd6.M0(2131751232, null)));
            if (nd6.a0) {
                m.addView(textView3, dve.o(-1, -2));
                i6 = 5;
                m.addView(imageView2, dve.r(-2, -2, 5));
            } else {
                i6 = 5;
                m.addView(imageView2, dve.o(-2, -2));
                m.addView(textView3, dve.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(nd6.M0(2131751224, null), new ot0(this));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                asb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (nd6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                mk9.q(textView4, i7 | 48, null, 2131751231);
                linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(nd6.M0(2131747526, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(ieVar);
                return;
            } else {
                showDialog(ieVar);
                return;
            }
        }
        twoStepVerificationActivity.t0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            m11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            m11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void u0() {
        long j;
        v31.e();
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().m4.y2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().m4.y2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        wc wcVar = this.a0;
        wcVar.setSelection(wcVar.getText().length());
        this.X = false;
        nt0 nt0Var = this.t0;
        hm.r(nt0Var);
        nt0Var.run();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ebc ebcVar) {
        boolean H = ebcVar.H(b2b.class);
        Object obj = ebcVar.H;
        if (H) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            wqb resourceProvider = getResourceProvider();
            h2b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) ebcVar.H, this.b, this.resourceProvider);
        } else if (ebcVar.d == 2) {
            presentFragment(new nh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h2b.b1(false, TextUtils.concat("XTR ", h2b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + dj0.h().e(j, "USD"));
            xt0 xt0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xt0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                wc wcVar = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                wcVar.setText(Long.toString(j2));
                wc wcVar2 = this.a0;
                wcVar2.setSelection(wcVar2.getText().length());
                this.X = false;
                ub ubVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                ubVar.setEnabled(z);
            }
            this.Q = i;
            nt0 nt0Var = this.t0;
            hm.r(nt0Var);
            nt0Var.run();
        }
    }

    public final void y0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.s;
        float f2 = 0.0f;
        if (fn0Var == null) {
            f = 0.0f;
        } else {
            f = fn0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * hm.L(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (ubVar.e0 && !ubVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = d41.b0(this).Q(2131624287, 36, hm.S2(nd6.a0(null, null, 2131752901, x0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().m4.y2.f()) {
                d41.b0(this).M(getParentActivity().getResources().getDrawable(2131232776).mutate(), hm.N2(nd6.G((int) getMessagesController().m4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new nt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                qt0 qt0Var = new qt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = qt0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.x0(new pt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }
}
