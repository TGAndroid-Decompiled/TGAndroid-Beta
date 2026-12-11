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
public final class ju0 extends e implements nu7 {
    public final pk1 E;
    public final pk1 F;
    public final pk1 G;
    public final pk1 H;
    public final pk1 I;
    public final pk1 J;
    public final SpannableStringBuilder K;
    public s7b L;
    public FrameLayout M;
    public FrameLayout N;
    public crc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public io U;
    public io V;
    public fu0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public gu0 a0;
    public final long b;
    public wb b0;
    public final boolean c;
    public l61 c0;
    public aa2 d;
    public final wo2[] d0;
    public whc e;
    public u1 e0;
    public vsa f;
    public RelativeSizeSpan f0;
    public io g0;
    public ly8 h;
    public io h0;
    public l61 i0;
    public double j0;
    public e41 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public o9b p0;
    public o9b q0;
    public View r;
    public DecimalFormat r0;
    public on0 s;
    public SpannableStringBuilder s0;
    public final vt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public o9b y;

    public ju0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.E = pk1.a("XTR", jh6.M0(2131752936, null));
        this.F = pk1.a("XTR", jh6.M0(2131752934, null));
        this.G = pk1.a("XTR", jh6.M0(2131752933, null));
        this.H = pk1.a("TON", jh6.M0(2131753011, null));
        this.I = pk1.a("TON", jh6.M0(2131753010, null));
        this.J = pk1.a("TON", jh6.M0(2131753009, null));
        this.X = false;
        this.Y = true;
        this.d0 = new wo2[1];
        this.t0 = new vt0(this, (byte) 0);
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
            tu0.g(this.currentAccount).r(j);
            if (!z) {
                tu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            tu0 g = tu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = jh6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.A2.f());
        } else {
            M0 = jh6.M0(2131752932, null);
        }
        this.K = am.G2(am.Q2(M0, -1, 0, new vt0(this, (byte) 2), null), true);
    }

    public static int c0(ju0 ju0Var) {
        return ju0Var.currentAccount;
    }

    public static int d0(ju0 ju0Var) {
        return ju0Var.currentAccount;
    }

    public static ewb e0(ju0 ju0Var) {
        return ju0Var.resourceProvider;
    }

    public static int f0(ju0 ju0Var) {
        return ju0Var.currentAccount;
    }

    public static int m0(ju0 ju0Var) {
        return ju0Var.currentAccount;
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
        return jh6.a0(null, null, 2131746980, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        wb wbVar = this.b0;
        if (wbVar.e0 && !wbVar.R) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.Q > currentTime) {
                this.k0 = m41.b0(this).Q(2131624290, 36, am.V2(jh6.a0(null, null, 2131752927, y0(this.Q - currentTime)))).j();
            } else if (this.Z < getMessagesController().n4.A2.f()) {
                m41.b0(this).M(getParentActivity().getResources().getDrawable(2131232786).mutate(), am.Q2(jh6.G((int) getMessagesController().n4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vt0(this, (byte) 1), null)).j();
            } else {
                long j = this.Z;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                yt0 yt0Var = new yt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.Z = (byte) 1;
                twoStepVerificationActivity.b0 = yt0Var;
                this.b0.setLoading(true);
                twoStepVerificationActivity.y0(new xt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        s7b s7bVar;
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
            vsa vsaVar = new vsa(context);
            this.f = vsaVar;
            vsaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new a55(this));
            vsa vsaVar2 = this.f;
            vsaVar2.getClass();
            this.h = new ly8((byte) 9, context, vsaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(jwb.a7));
        this.d = new aa2(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(rjc.r(X1));
        boolean z2 = this.a;
        qta qtaVar = this.simpleActionBar;
        if (!z2) {
            qtaVar.setSubtitle(jh6.M0(2131752924, null));
        } else {
            qtaVar.setSubtitle(jh6.M0(2131752923, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            s7bVar = new s7b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            s7bVar = null;
        }
        this.L = s7bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.M = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.M.setClipToPadding(false);
            bf9 bf9Var = new bf9(context, this.resourceProvider, this.f);
            this.O = bf9Var;
            bf9Var.setAdapter(new hu0(this, context, bf9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.N = frameLayout4;
            frameLayout4.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
            this.N.addView(bf9Var.k(-2, true), b1f.e(-1, 48, 48));
            this.M.addView(bf9Var, b1f.c(-1.0f, -1));
        } else if (s7bVar != null) {
            this.O = s7bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1((byte) 1, context, false);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i3 = jwb.d6;
        hxb.h(i3, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, am.M(17.0f));
        io ioVar = new io(context, false, true, true);
        this.U = ioVar;
        ioVar.setTypeface(am.o());
        io ioVar2 = this.U;
        int i4 = jwb.G6;
        hxb.U(ioVar2, i4, getResourceProvider());
        this.U.setTextSize(am.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, b1f.t(-1, 38, 49, 22, 15, 22, 0));
        io ioVar3 = new io(context, true, true, true);
        this.V = ioVar3;
        ioVar3.setGravity(17);
        io ioVar4 = this.V;
        int i5 = jwb.y6;
        hxb.U(ioVar4, i5, getResourceProvider());
        this.V.setTextSize(am.M(14.0f));
        this.R.addView(this.V, b1f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        fu0 fu0Var = new fu0((byte) 0, context, this);
        this.W = fu0Var;
        fu0Var.setText(jh6.M0(2131752928, null));
        this.W.setLeftPadding(am.M(36.0f));
        gu0 gu0Var = new gu0(context, (byte) 0);
        this.a0 = gu0Var;
        gu0Var.setFocusable(false);
        hxb.X(this.a0, i4, getResourceProvider());
        this.a0.setCursorSize(am.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = am.M(16.0f);
        this.a0.setPadding(am.M(6.0f), M, M, M);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        hxb.C(this.a0, jwb.lg, getResourceProvider());
        hxb.y(this.a0, jwb.mg, getResourceProvider());
        gu0 gu0Var2 = this.a0;
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        gu0Var2.setGravity(i);
        this.a0.setOnFocusChangeListener(new cu0(this, (byte) 0));
        this.a0.addTextChangedListener(new d7(this, (byte) 2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232786);
        linearLayout.addView(imageView, b1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, b1f.p(-1, -2, 1.0f, 119));
        this.W.e(this.a0);
        this.W.addView(linearLayout, b1f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new t6(this, (byte) 2));
        this.R.addView(this.W, b1f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        wb wbVar = new wb(context, true, getResourceProvider(), (byte) 3);
        wbVar.setRoundRadius(24);
        this.b0 = wbVar;
        wbVar.setEnabled(li7.s1(this.currentAccount).n4.d3.f);
        this.b0.i(jh6.M0(2131752944, null), false, true);
        this.b0.setOnClickListener(new View.OnClickListener(this) {
            public final ju0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ju0 ju0Var = this.b;
                switch (b) {
                    case 0:
                        ju0Var.A0();
                        return;
                    default:
                        ju0Var.r0(view3);
                        return;
                }
            }
        });
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.c0 = l61Var;
        l61Var.setEnabled(true);
        this.c0.i(jh6.M0(2131748101, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, b1f.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.S.addView(new Space(context), b1f.p(8, 48, 0.0f, 119));
            this.S.addView(this.c0, b1f.p(-1, 48, 1.0f, 119));
        }
        this.R.addView(this.S, b1f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, false);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        hxb.h(i3, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, am.M(17.0f));
        io ioVar5 = new io(context, false, true, true);
        this.g0 = ioVar5;
        ioVar5.setTypeface(am.o());
        hxb.U(this.g0, i4, this.resourceProvider);
        this.g0.setTextSize(am.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, b1f.t(-1, 38, 49, 22, 15, 22, 0));
        io ioVar6 = new io(context, true, true, true);
        this.h0 = ioVar6;
        ioVar6.setGravity(17);
        hxb.U(this.h0, i5, this.resourceProvider);
        this.h0.setTextSize(am.M(14.0f));
        this.e0.addView(this.h0, b1f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.i0 = l61Var2;
        l61Var2.setEnabled(li7.s1(this.currentAccount).n4.d3.f);
        l61 l61Var3 = this.i0;
        if (this.c) {
            i2 = 2131748102;
        } else {
            i2 = 2131748078;
        }
        l61Var3.i(jh6.M0(i2, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) {
            public final ju0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ju0 ju0Var = this.b;
                switch (b) {
                    case 0:
                        ju0Var.A0();
                        return;
                    default:
                        ju0Var.r0(view3);
                        return;
                }
            }
        });
        this.e0.addView(this.i0, b1f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        whc whcVar = new whc(this, new zt0(this, (byte) 1), new wt0(this), new ao0(this, (byte) 5));
        this.e = whcVar;
        whcVar.y1();
        whc whcVar2 = this.e;
        whcVar2.h3.r = false;
        whcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        vsa vsaVar3 = this.f;
        whc whcVar3 = this.e;
        if (vsaVar3 != null) {
            getParentActivity();
            mh2 mh2Var = new mh2((Object) vsaVar3, (byte) 5);
            whcVar3.g3 = mh2Var;
            whcVar3.setLayoutManager(mh2Var);
            this.f.v(this.e, new wt0(this));
            if (this.a) {
                view2 = this.M;
            } else {
                view2 = this.L;
            }
            this.f.y(view2, this.O, new wt0(this));
            FrameLayout frameLayout5 = this.N;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(whcVar3, b1f.c(-1.0f, -1));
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
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), b1f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        on0 on0Var = new on0(0, new wt0(this), r63.h, 380L, false);
        this.s = on0Var;
        vsa vsaVar4 = this.f;
        if (vsaVar4 != null && vsaVar4.f0) {
            z = true;
        } else {
            z = false;
        }
        on0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            s7b s7bVar2 = this.L;
            y35 y35Var = this.glassEngine;
            if (s7bVar2 != null) {
                s7bVar2.setGlassEngine(y35Var);
            } else {
                y35Var.c(this.O);
            }
            getBaseSimpleGlass().p = new nh0(this, new ee(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.N;
            rm0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(o2e.l(this.resourceProvider));
            c.r(am.M(9.66f));
            c.s(am.M(18.0f));
            frameLayout6.setBackground(c);
        }
        am.E2(this.d.e);
        frameLayout2.addView(this.d.e, b1f.e(42, 42, 53));
        n0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.F3 && ((Long) objArr[0]).longValue() == this.b) {
            o0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (am.B(jwb.x0(null, jwb.d6, false)) <= 0.721f) {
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
        crc crcVar = this.O;
        if (crcVar != null && crcVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    public final void n0() {
        if (this.e != null) {
            int i = 0;
            am.y3(this.d.e, 0, ((a.getCurrentActionBarHeight() - am.M(42.0f)) / 2) + this.mSystemInsets.b, am.M(6.0f), 0);
            whc whcVar = this.e;
            xv5 xv5Var = this.mSystemInsets;
            oh0.i(whcVar, xv5Var.b, xv5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                vsa vsaVar = this.f;
                vsaVar.C();
                vsaVar.requestLayout();
                vsaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = am.M(44.0f);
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

    public final void o0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        xl1 xl1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(this.b, false);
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
            o9b h0 = cab.h0(h.revenue_graph, jh6.M0(2131752938, null), 2, false);
            this.y = h0;
            if (h0 != null && (xl1Var = h0.d) != null && (arrayList = xl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                o9b o9bVar = this.y;
                o9bVar.h = true;
                ((wl1) o9bVar.d.d.get(0)).g = jwb.nk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            x0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            whc whcVar = this.e;
            if (whcVar != null) {
                vsa vsaVar = this.f;
                if (vsaVar != null && vsaVar.f0) {
                    z = true;
                } else {
                    z = false;
                }
                rhc rhcVar = whcVar.h3;
                if (vsaVar == null) {
                    z2 = true;
                }
                rhcVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.F3);
        o0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.P = true;
        ru7.f(this.currentAccount).n(this, ru7.F3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        n0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa2 aa2Var = this.d;
            if (aa2Var != null) {
                aa2Var.i(jwb.x0(null, jwb.Dj, false), jwb.x0(null, jwb.Ej, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        tu0 g = tu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(ggc.h(2, this.u0, this.y));
            arrayList.add(ggc.C(-1, null));
            arrayList.add(ggc.b(jh6.M0(2131752937, null)));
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
            arrayList.add(ggc.w(this.E));
            arrayList.add(ggc.w(this.F));
            arrayList.add(ggc.w(this.G));
            if (this.c) {
                i5 = 2131745295;
            } else {
                i5 = 2131752935;
            }
            arrayList.add(ggc.C(-2, jh6.M0(i5, null)));
            arrayList.add(ggc.b(jh6.M0(2131752947, null)));
            arrayList.add(ggc.j(1, this.R));
            arrayList.add(ggc.C(-3, this.K));
            if (!this.c) {
                if (getMessagesController().n4.M2.f) {
                    arrayList.add(ac.i(2, jwb.w0(jwb.jk, this.resourceProvider), cb2.c0(jh6.M0(2131753132, null)), jh6.M0(2131753133, null)));
                    arrayList.add(ggc.C(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(ggc.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = am.G2(am.Q2(jh6.a0(null, null, 2131753023, 50), -1, 3, new vt0(this, (byte) 3), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(ggc.g(spannableStringBuilder));
            }
            o9b o9bVar = this.p0;
            if (o9bVar == null && j2 != null) {
                o9bVar = cab.h0(j2.top_hours_graph, jh6.M0(2131753025, null), 0, false);
                this.p0 = o9bVar;
                if (o9bVar != null) {
                    o9bVar.n = true;
                }
            }
            if (o9bVar != null && !o9bVar.l) {
                arrayList.add(ggc.h(5, this.u0, o9bVar));
                arrayList.add(ggc.C(-1, null));
            }
            o9b o9bVar2 = this.q0;
            if (o9bVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                o9bVar2 = cab.h0(statsGraph, jh6.M0(2131753024, null), 2, false);
                this.q0 = o9bVar2;
            } else {
                i = 2;
            }
            if (o9bVar2 != null && !o9bVar2.l) {
                arrayList.add(ggc.h(i, this.u0, o9bVar2));
                arrayList.add(ggc.C(-2, null));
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
                arrayList.add(ggc.b(jh6.M0(2131753012, null)));
                arrayList.add(ggc.w(this.H));
                arrayList.add(ggc.w(this.I));
                arrayList.add(ggc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = am.G2(am.Q2(jh6.M0(2131753008, null), -1, 3, new vt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(ggc.C(-4, spannableStringBuilder3));
            }
            arrayList.add(ggc.b(jh6.M0(2131753029, null)));
            arrayList.add(ggc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                if (li7.s1(this.currentAccount).n4.d3.f) {
                    i2 = 2131753028;
                } else {
                    i2 = 2131753026;
                }
                spannableStringBuilder4 = am.G2(am.Q2(jh6.M0(i2, null), -1, 3, new vt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(ggc.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(ggc.n(this.h, -2));
        }
    }

    public final void q0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = djc.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = li7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = li7.s1(this.currentAccount).j1(j2);
                if (inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new au0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void r0(View view) {
        if (view.isEnabled() && !this.i0.R) {
            if (this.c && c75.c(this.currentAccount)) {
                c75.g(this, this.H.d, new zt0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.Z = (byte) 1;
            twoStepVerificationActivity.b0 = oVar;
            this.i0.setLoading(true);
            twoStepVerificationActivity.y0(new xt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void s0(Context context, View view) {
        if (view.isEnabled()) {
            l61 l61Var = this.c0;
            if (!l61Var.R) {
                l61Var.setLoading(true);
                TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
                tL_payments_getStarsRevenueAdsAccountUrl.peer = li7.s1(this.currentAccount).j1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new jm(this, context, (byte) 5));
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qd7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                }
                m41.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = jh6.M0(2131751256, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = jwb.j5;
            hxb.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(am.V2(jh6.M0(2131742341, null)));
            linearLayout.addView(textView, b1f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231630);
            if (jh6.a0) {
                i2 = am.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = am.M(9.0f);
            if (jh6.a0) {
                M = 0;
            } else {
                M = am.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            hxb.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(am.V2(jh6.M0(2131751259, null)));
            if (jh6.a0) {
                linearLayout2.addView(textView2, b1f.o(-1, -2));
                linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, b1f.o(-2, -2));
                linearLayout2.addView(textView2, b1f.o(-1, -2));
            }
            LinearLayout l = ku2.l(activity, 0);
            linearLayout.addView(l, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231630);
            if (jh6.a0) {
                i4 = am.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = am.M(9.0f);
            if (jh6.a0) {
                M2 = 0;
            } else {
                M2 = am.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            hxb.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            hxb.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (jh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(am.V2(jh6.M0(2131751258, null)));
            if (jh6.a0) {
                l.addView(textView3, b1f.o(-1, -2));
                i6 = 5;
                l.addView(imageView2, b1f.r(-2, -2, 5));
            } else {
                i6 = 5;
                l.addView(imageView2, b1f.o(-2, -2));
                l.addView(textView3, b1f.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(jh6.M0(2131751250, null), new wt0(this));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                hxb.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (jh6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                gp9.q(textView4, i7 | 48, null, 2131751257);
                linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(jh6.M0(2131747489, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(ceVar);
                return;
            } else {
                showDialog(ceVar);
                return;
            }
        }
        twoStepVerificationActivity.u0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            v11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
            this.Y = true;
            v11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        long j;
        e41.e();
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().n4.A2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.A2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        gu0 gu0Var = this.a0;
        gu0Var.setSelection(gu0Var.getText().length());
        this.X = false;
        vt0 vt0Var = this.t0;
        am.r(vt0Var);
        vt0Var.run();
    }

    public final void w0(ggc ggcVar) {
        boolean I = ggcVar.I(m7b.class);
        Object obj = ggcVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            ewb resourceProvider = getResourceProvider();
            t7b.m1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            sk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) ggcVar.H, this.b, this.resourceProvider);
        } else if (ggcVar.d == 2) {
            presentFragment(new wh1(this.b));
        }
    }

    public final void x0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.U != null && this.V != null) {
            long j = (long) (this.j0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t7b.c1(false, TextUtils.concat("XTR ", t7b.I0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
            }
            this.U.setText(spannableStringBuilder);
            this.V.setText("≈" + mj0.h().e(j, "USD"));
            fu0 fu0Var = this.W;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fu0Var.setVisibility(i2);
            if (this.Y) {
                this.X = true;
                gu0 gu0Var = this.a0;
                long j2 = starsAmount.amount;
                this.Z = j2;
                gu0Var.setText(Long.toString(j2));
                gu0 gu0Var2 = this.a0;
                gu0Var2.setSelection(gu0Var2.getText().length());
                this.X = false;
                wb wbVar = this.b0;
                if (this.Z > 0) {
                    z = true;
                }
                wbVar.setEnabled(z);
            }
            this.Q = i;
            vt0 vt0Var = this.t0;
            am.r(vt0Var);
            vt0Var.run();
        }
    }

    public final void z0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        on0 on0Var = this.s;
        float f2 = 0.0f;
        if (on0Var == null) {
            f = 0.0f;
        } else {
            f = on0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * am.M(44.0f);
        }
        view.setTranslationY(f2);
    }
}
