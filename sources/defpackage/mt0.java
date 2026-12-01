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
public final class mt0 extends e implements jr7 {
    public final tj1 E;
    public final tj1 F;
    public final tj1 G;
    public final tj1 H;
    public final tj1 I;
    public final tj1 J;
    public final SpannableStringBuilder K;
    public k4b L;
    public FrameLayout M;
    public FrameLayout N;
    public xnc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public hn U;
    public hn V;
    public it0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public jt0 a0;
    public final long b;
    public tb b0;
    public final boolean c;
    public o51 c0;
    public g92 d;
    public final zn2[] d0;
    public tec e;
    public u1 e0;
    public wpa f;
    public RelativeSizeSpan f0;
    public hn g0;
    public hv8 h;
    public hn h0;
    public o51 i0;
    public double j0;
    public h31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public h6b p0;
    public h6b q0;
    public View r;
    public DecimalFormat r0;
    public qm0 s;
    public SpannableStringBuilder s0;
    public final ys0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public h6b y;

    public mt0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = tj1.a("XTR", ve6.M0(2131752934, null));
        this.F = tj1.a("XTR", ve6.M0(2131752932, null));
        this.G = tj1.a("XTR", ve6.M0(2131752931, null));
        this.H = tj1.a("TON", ve6.M0(2131753009, null));
        this.I = tj1.a("TON", ve6.M0(2131753008, null));
        this.J = tj1.a("TON", ve6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new zn2[1];
        this.t0 = new ys0(this, (byte) 0);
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
            wt0.g(this.currentAccount).r(j);
            if (!z) {
                wt0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            wt0 g = wt0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = ve6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().l4.z2.f());
        } else {
            M0 = ve6.M0(2131752930, null);
        }
        this.K = gl.E2(gl.O2(M0, -1, 0, new ys0(this, (byte) 2), null), true);
    }

    public static int a0(mt0 mt0Var) {
        return mt0Var.currentAccount;
    }

    public static int b0(mt0 mt0Var) {
        return mt0Var.currentAccount;
    }

    public static ysb c0(mt0 mt0Var) {
        return mt0Var.resourceProvider;
    }

    public static int d0(mt0 mt0Var) {
        return mt0Var.currentAccount;
    }

    public static int k0(mt0 mt0Var) {
        return mt0Var.currentAccount;
    }

    public static String w0(int i) {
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
        return ve6.a0(null, null, 2131747041, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        k4b k4bVar;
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
            wpa wpaVar = new wpa(context);
            this.f = wpaVar;
            wpaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new m25(this));
            wpa wpaVar2 = this.f;
            wpaVar2.getClass();
            this.h = new hv8((byte) 8, context, wpaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(ctb.a7));
        this.d = new g92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(ogc.r(X1));
        boolean z2 = this.a;
        kqa kqaVar = this.simpleActionBar;
        if (!z2) {
            kqaVar.setSubtitle(ve6.M0(2131752922, null));
        } else {
            kqaVar.setSubtitle(ve6.M0(2131752921, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            k4bVar = new k4b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            k4bVar = null;
        }
        this.L = k4bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            yb9 yb9Var = new yb9(context, this.resourceProvider, this.f);
            this.O = yb9Var;
            yb9Var.setAdapter(new kt0(this, context, yb9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            this.N.addView(yb9Var.k(-2, true), uxe.e(-1, 48, 48));
            this.M.addView(yb9Var, uxe.c(-1.0f, -1));
        } else if (k4bVar != null) {
            this.O = k4bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = ctb.d6;
        aub.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar = new hn(context, false, true, true);
        this.U = hnVar;
        hnVar.setTypeface(gl.o());
        hn hnVar2 = this.U;
        int i4 = ctb.G6;
        aub.U(hnVar2, i4, getResourceProvider());
        this.U.setTextSize(gl.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, uxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar3 = new hn(context, true, true, true);
        this.V = hnVar3;
        hnVar3.setGravity(17);
        hn hnVar4 = this.V;
        int i5 = ctb.y6;
        aub.U(hnVar4, i5, getResourceProvider());
        this.V.setTextSize(gl.M(14.0f));
        this.R.addView(this.V, uxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        it0 it0Var = new it0((byte) 0, context, this);
        this.W = it0Var;
        it0Var.setText(ve6.M0(2131752926, null));
        this.W.setLeftPadding(gl.M(36.0f));
        jt0 jt0Var = new jt0(context, (byte) 0);
        this.a0 = jt0Var;
        jt0Var.setFocusable(false);
        aub.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(gl.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = gl.M(16.0f);
        this.a0.setPadding(gl.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        aub.C(this.a0, ctb.lg, getResourceProvider());
        aub.y(this.a0, ctb.mg, getResourceProvider());
        jt0 jt0Var2 = this.a0;
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        jt0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new ft0(this, (byte) 0));
        this.a0.addTextChangedListener(new b7(this, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout.addView(imageView, uxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, uxe.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, uxe.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, (byte) 3));
        this.R.addView(this.W, uxe.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        tb tbVar = new tb(context, true, getResourceProvider(), (byte) 3);
        tbVar.setRoundRadius(24);
        this.b0 = tbVar;
        tbVar.setEnabled(fg7.s1(this.currentAccount).l4.c3.f);
        this.b0.i(ve6.M0(2131752942, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final mt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mt0 mt0Var = this.b;
                switch (b) {
                    case 0:
                        mt0Var.y0();
                        return;
                    default:
                        mt0Var.p0(view3);
                        return;
                }
            }
        });
        o51 o51Var = new o51(getResourceProvider(), context, true);
        o51Var.setRoundRadius(24);
        this.c0 = o51Var;
        o51Var.setEnabled(true);
        this.c0.i(ve6.M0(2131748120, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, uxe.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), uxe.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, uxe.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, uxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        aub.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar5 = new hn(context, false, true, true);
        this.g0 = hnVar5;
        hnVar5.setTypeface(gl.o());
        aub.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(gl.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, uxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar6 = new hn(context, true, true, true);
        this.h0 = hnVar6;
        hnVar6.setGravity(17);
        aub.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(gl.M(14.0f));
        this.e0.addView(this.h0, uxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        o51 o51Var2 = new o51(this.resourceProvider, context, true);
        o51Var2.setRoundRadius(24);
        this.i0 = o51Var2;
        o51Var2.setEnabled(fg7.s1(this.currentAccount).l4.c3.f);
        o51 o51Var3 = this.i0;
        if (this.c) {
            i2 = 2131748121;
        } else {
            i2 = 2131748097;
        }
        o51Var3.i(ve6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final mt0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mt0 mt0Var = this.b;
                switch (b) {
                    case 0:
                        mt0Var.y0();
                        return;
                    default:
                        mt0Var.p0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, uxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        tec tecVar = new tec(this, new ct0(this, (byte) 1), new zs0(this), new cn0(this, (byte) 5));
        this.e = tecVar;
        tecVar.x1();
        tec tecVar2 = this.e;
        tecVar2.g3.r = false;
        tecVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        wpa wpaVar3 = this.f;
        tec tecVar3 = this.e;
        if (wpaVar3 != null) {
            getParentActivity();
            rg2 rg2Var = new rg2((Object) wpaVar3, (byte) 5);
            tecVar3.f3 = rg2Var;
            tecVar3.setLayoutManager(rg2Var);
            this.f.v(this.e, new zs0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new zs0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(tecVar3, uxe.c(-1.0f, -1));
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
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), uxe.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        qm0 qm0Var = new qm0(0, new zs0(this), q53.h, 380L, false);
        this.s = qm0Var;
        wpa wpaVar4 = this.f;
        if (wpaVar4 != null && wpaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        qm0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            k4b k4bVar2 = this.L;
            k15 k15Var = this.glassEngine;
            if (k4bVar2 != null) {
                k4bVar2.setGlassEngine(k15Var);
            } else {
                k15Var.c(this.O);
            }
            getBaseSimpleGlass().o = new og0(this, new jd(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            ul0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(hzd.l(this.resourceProvider));
            c.r(gl.M(9.66f));
            c.s(gl.M(18.0f));
            frameLayout6.setBackground(c);
        }
        gl.C2(this.d.e);
        frameLayout2.addView(this.d.e, uxe.e(42, 42, 53));
        l0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            m0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(ctb.w0(null, ctb.d6, false)) <= 0.721f) {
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
        xnc xncVar = this.O;
        if (xncVar != null && xncVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void l0() {
        if (this.e != null) {
            int i = 0;
            gl.w3(this.d.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
            tec tecVar = this.e;
            lt5 lt5Var = this.mSystemInsets;
            pg0.i(tecVar, lt5Var.b, lt5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                wpa wpaVar = this.f;
                wpaVar.C();
                wpaVar.requestLayout();
                wpaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = gl.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                x0();
            }
        }
    }

    public final void m0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        cl1 cl1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(this.b, false);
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
            h6b f0 = v6b.f0(h.revenue_graph, ve6.M0(2131752936, null), 2, false);
            this.y = f0;
            if (f0 != null && (cl1Var = f0.d) != null && (arrayList = cl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                h6b h6bVar = this.y;
                h6bVar.h = true;
                ((bl1) h6bVar.d.d.get(0)).g = ctb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            v0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            tec tecVar = this.e;
            if (tecVar != null) {
                wpa wpaVar = this.f;
                if (wpaVar != null && wpaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                oec oecVar = tecVar.g3;
                if (wpaVar == null) {
                    z2 = true;
                }
                oecVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void n0(ArrayList arrayList) {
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
        wt0 g = wt0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(fdc.h(2, this.u0, this.y));
            arrayList.add(fdc.C(-1, null));
            arrayList.add(fdc.b(ve6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                tj1 tj1Var = this.E;
                tj1Var.a = false;
                tj1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                tj1Var.i = starsAmount3;
                tj1Var.h = "XTR";
                tj1Var.f = "USD";
                double d = this.j0;
                tj1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                tj1 tj1Var2 = this.F;
                tj1Var2.a = false;
                tj1Var2.g = true;
                tj1Var2.i = tL_starsRevenueStatus2.current_balance;
                tj1Var2.h = "XTR";
                tj1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                tj1Var2.f = "USD";
                tj1 tj1Var3 = this.G;
                tj1Var3.a = false;
                tj1Var3.g = true;
                tj1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                tj1Var3.h = "XTR";
                tj1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                tj1Var3.f = "USD";
                v0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.S;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(fdc.w(this.E));
            arrayList.add(fdc.w(this.F));
            arrayList.add(fdc.w(this.G));
            if (this.c) {
                i5 = 2131745365;
            } else {
                i5 = 2131752933;
            }
            arrayList.add(fdc.C(-2, ve6.M0(i5, null)));
            arrayList.add(fdc.b(ve6.M0(2131752945, null)));
            arrayList.add(fdc.j(1, this.R));
            arrayList.add(fdc.C(-3, this.K));
            if (!this.c) {
                if (getMessagesController().l4.L2.f) {
                    arrayList.add(xb.i(2, ctb.v0(ctb.lk, this.resourceProvider), ha2.a0(ve6.M0(2131753130, null)), ve6.M0(2131753131, null)));
                    arrayList.add(fdc.C(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(fdc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = gl.E2(gl.O2(ve6.a0(null, null, 2131753021, 50), -1, 3, new ys0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(fdc.g(spannableStringBuilder));
            }
            h6b h6bVar = this.p0;
            if (h6bVar == null && j2 != null) {
                h6bVar = v6b.f0(j2.top_hours_graph, ve6.M0(2131753023, null), 0, false);
                this.p0 = h6bVar;
                if (h6bVar != null) {
                    h6bVar.n = true;
                }
            }
            if (h6bVar != null && !h6bVar.l) {
                arrayList.add(fdc.h(5, this.u0, h6bVar));
                arrayList.add(fdc.C(-1, null));
            }
            h6b h6bVar2 = this.q0;
            if (h6bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                h6bVar2 = v6b.f0(statsGraph, ve6.M0(2131753022, null), 2, false);
                this.q0 = h6bVar2;
            } else {
                i = 2;
            }
            if (h6bVar2 != null && !h6bVar2.l) {
                arrayList.add(fdc.h(i, this.u0, h6bVar2));
                arrayList.add(fdc.C(-2, null));
            }
            if (!this.o0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                tj1 tj1Var4 = this.H;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                tj1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                tj1Var4.e = (long) (d3 * d2 * 100.0d);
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wj1.L("TON " + this.r0.format(d3), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + ni0.h().e(j, "USD"));
                this.H.f = "USD";
                tj1 tj1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                tj1Var5.d = j4;
                tj1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                tj1Var5.f = "USD";
                tj1 tj1Var6 = this.J;
                tj1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                tj1Var6.d = j5;
                tj1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                tj1Var6.f = "USD";
                this.o0 = true;
                o51 o51Var = this.i0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                o51Var.setVisibility(i4);
            }
            if (this.o0) {
                arrayList.add(fdc.b(ve6.M0(2131753010, null)));
                arrayList.add(fdc.w(this.H));
                arrayList.add(fdc.w(this.I));
                arrayList.add(fdc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.E2(gl.O2(ve6.M0(2131753006, null), -1, 3, new ys0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(fdc.C(-4, spannableStringBuilder3));
            }
            arrayList.add(fdc.b(ve6.M0(2131753027, null)));
            arrayList.add(fdc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (fg7.s1(this.currentAccount).l4.c3.f) {
                    i2 = 2131753026;
                } else {
                    i2 = 2131753024;
                }
                spannableStringBuilder4 = gl.E2(gl.O2(ve6.M0(i2, null), -1, 3, new ys0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(fdc.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(fdc.n(this.h, -2));
        }
    }

    public final void o0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = bgc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new dt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.D3);
        m0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        nr7.f(this.currentAccount).n(this, nr7.D3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g92 g92Var = this.d;
            if (g92Var != null) {
                g92Var.i(ctb.w0(null, ctb.Fj, false), ctb.w0(null, ctb.Gj, false));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void p0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && p45.c(this.currentAccount)) {
                p45.g(this, this.H.d, new ct0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.a0 = (byte) 1;
            twoStepVerificationActivity.c0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.w0(new at0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void q0(Context context, View view) {
        if (view.isEnabled()) {
            o51 o51Var = this.c0;
            if (!o51Var.R) {
                o51Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = fg7.s1(this.currentAccount).j1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new pl(this, context, (byte) 5));
            }
        }
    }

    public final void r0() {
        showDialog(wj1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void s0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ob7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.s0();
                    twoStepVerificationActivity.finishFragment();
                }
                p31.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.s0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = ve6.M0(2131751254, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = ctb.j5;
            aub.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(gl.T2(ve6.M0(2131742414, null)));
            linearLayout.addView(textView, uxe.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231630);
            if (ve6.a0) {
                i2 = gl.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = gl.M(9.0f);
            if (ve6.a0) {
                M = 0;
            } else {
                M = gl.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            aub.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            aub.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(gl.T2(ve6.M0(2131751257, null)));
            if (ve6.a0) {
                linearLayout2.addView(textView2, uxe.o(-1, -2));
                linearLayout2.addView(imageView, uxe.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, uxe.o(-2, -2));
                linearLayout2.addView(textView2, uxe.o(-1, -2));
            }
            LinearLayout l = of4.l(activity, 0);
            linearLayout.addView(l, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231630);
            if (ve6.a0) {
                i4 = gl.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = gl.M(9.0f);
            if (ve6.a0) {
                M2 = 0;
            } else {
                M2 = gl.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            aub.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            aub.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (ve6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(gl.T2(ve6.M0(2131751256, null)));
            if (ve6.a0) {
                l.addView(textView3, uxe.o(-1, -2));
                i6 = 5;
                l.addView(imageView2, uxe.r(-2, -2, 5));
            } else {
                i6 = 5;
                l.addView(imageView2, uxe.o(-2, -2));
                l.addView(textView3, uxe.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(ve6.M0(2131751248, null), new zs0(this));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                aub.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (ve6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                mm9.p(textView4, i7 | 48, null, 2131751255);
                linearLayout.addView(textView4, uxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(ve6.M0(2131747550, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(hdVar);
                return;
            } else {
                showDialog(hdVar);
                return;
            }
        }
        twoStepVerificationActivity.s0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            y01.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            y01.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    public final void t0() {
        long j;
        h31.e();
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().l4.z2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().l4.z2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        jt0 jt0Var = this.a0;
        jt0Var.setSelection(jt0Var.getText().length());
        this.X = false;
        ys0 ys0Var = this.t0;
        gl.r(ys0Var);
        ys0Var.run();
    }

    public final void u0(fdc fdcVar) {
        boolean I = fdcVar.I(f4b.class);
        Object obj = fdcVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            ysb resourceProvider = getResourceProvider();
            l4b.k1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            wj1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) fdcVar.H, this.b, this.resourceProvider);
        } else if (fdcVar.d == 2) {
            presentFragment(new bh1(this.b));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l4b.a1(false, TextUtils.concat("XTR ", l4b.G0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + ni0.h().e(j, "USD"));
            it0 it0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            it0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                jt0 jt0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                jt0Var.setText(Long.toString(j2));
                jt0 jt0Var2 = this.a0;
                jt0Var2.setSelection(jt0Var2.getText().length());
                this.X = false;
                tb tbVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                tbVar.setEnabled(z);
            }
            this.Q = i;
            ys0 ys0Var = this.t0;
            gl.r(ys0Var);
            ys0Var.run();
        }
    }

    public final void x0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.s;
        float f2 = 0.0f;
        if (qm0Var == null) {
            f = 0.0f;
        } else {
            f = qm0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * gl.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void y0() {
        tb tbVar = this.b0;
        if (tbVar.e0 && !tbVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = p31.b0(this).Q(2131624289, 36, gl.T2(ve6.a0(null, null, 2131752925, w0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().l4.z2.f()) {
                p31.b0(this).M(getParentActivity().getResources().getDrawable(2131232778).mutate(), gl.O2(ve6.G((int) getMessagesController().l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ys0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                bt0 bt0Var = new bt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.a0 = (byte) 1;
                twoStepVerificationActivity.c0 = bt0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.w0(new at0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }
}
