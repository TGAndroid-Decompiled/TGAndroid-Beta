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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gu0 extends e implements ss7 {
    public final ek1 H;
    public final ek1 I;
    public final ek1 J;
    public final ek1 K;
    public final ek1 L;
    public final ek1 M;
    public final SpannableStringBuilder N;
    public m2b O;
    public FrameLayout P;
    public FrameLayout Q;
    public urf R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public xo X;
    public xo Y;
    public du0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public o82 d;
    public yc d0;
    public pgf e;
    public xb e0;
    public ona f;
    public k61 f0;
    public final fn2[] g0;
    public ti8 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public xo j0;
    public xo k0;
    public k61 l0;
    public double m0;
    public int n;
    public c41 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public zn0 s;
    public g4b s0;
    public g4b t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public rrd w;
    public final tt0 w0;
    public eyc x;
    public final int x0;
    public g4b y;

    public gu0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.H = ek1.a("XTR", rf6.M0(2131752904, null));
        this.I = ek1.a("XTR", rf6.M0(2131752902, null));
        this.J = ek1.a("XTR", rf6.M0(2131752901, null));
        this.K = ek1.a("TON", rf6.M0(2131752979, null));
        this.L = ek1.a("TON", rf6.M0(2131752978, null));
        this.M = ek1.a("TON", rf6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new fn2[1];
        this.w0 = new tt0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        if (j == getUserConfig().e()) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (i == 0) {
            qu0.g(this.currentAccount).r(j);
            if (!z) {
                qu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            qu0 g = qu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = rf6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.I2.f());
        } else {
            M0 = rf6.M0(2131752900, null);
        }
        this.N = pm.I2(pm.S2(M0, -1, 0, new tt0(this, (byte) 2), null), true);
    }

    public static String E0(int i) {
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
        return rf6.a0(null, null, 2131746854, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public static int i0(gu0 gu0Var) {
        return gu0Var.currentAccount;
    }

    public static int j0(gu0 gu0Var) {
        return gu0Var.currentAccount;
    }

    public static wue k0(gu0 gu0Var) {
        return gu0Var.resourceProvider;
    }

    public static int l0(gu0 gu0Var) {
        return gu0Var.currentAccount;
    }

    public static int s0(gu0 gu0Var) {
        return gu0Var.currentAccount;
    }

    public final void A0(jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        int i2;
        int M;
        int i3;
        int i4;
        int M2;
        int i5;
        int i6;
        int i7;
        if (jxbVar != null) {
            if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new lb7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.A0();
                    twoStepVerificationActivity.finishFragment();
                }
                j41.c0(jxbVar);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = rf6.M0(2131751220, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = ave.d5;
            bwe.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(pm.X2(rf6.M0(2131742173, null)));
            linearLayout.addView(textView, g2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231633);
            if (rf6.a0) {
                i2 = pm.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = pm.M(9.0f);
            if (rf6.a0) {
                M = 0;
            } else {
                M = pm.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            bwe.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(pm.X2(rf6.M0(2131751223, null)));
            if (rf6.a0) {
                linearLayout2.addView(textView2, g2i.o(-1, -2));
                linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, g2i.o(-2, -2));
                linearLayout2.addView(textView2, g2i.o(-1, -2));
            }
            LinearLayout n = of4.n(activity, 0);
            linearLayout.addView(n, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231633);
            if (rf6.a0) {
                i4 = pm.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = pm.M(9.0f);
            if (rf6.a0) {
                M2 = 0;
            } else {
                M2 = pm.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            bwe.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            bwe.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(pm.X2(rf6.M0(2131751222, null)));
            if (rf6.a0) {
                n.addView(textView3, g2i.o(-1, -2));
                i6 = 5;
                n.addView(imageView2, g2i.r(-2, -2, 5));
            } else {
                i6 = 5;
                n.addView(imageView2, g2i.o(-2, -2));
                n.addView(textView3, g2i.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(jxbVar.text)) {
                alertDialog$Builder.j(rf6.M0(2131751214, null), new ut0(this));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                bwe.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (rf6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                dd8.o(textView4, i7 | 48, null, 2131751221);
                linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(rf6.M0(2131747363, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(bfVar);
                return;
            } else {
                showDialog(bfVar);
                return;
            }
        }
        twoStepVerificationActivity.A0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof srd) {
            this.b0 = true;
            j4h.w(getParentActivity(), ((srd) tLObject).url, false);
        }
    }

    public final void B0() {
        long j;
        c41.e();
        rrd h = qu0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().r4.I2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.I2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        yc ycVar = this.d0;
        ycVar.setSelection(ycVar.getText().length());
        this.a0 = false;
        tt0 tt0Var = this.w0;
        pm.r(tt0Var);
        tt0Var.run();
    }

    public final void C0(aff affVar) {
        if (affVar.J(g2b.class)) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            wue resourceProvider = getResourceProvider();
            n2b.t1(parentActivity, true, this.b, i, (kyc) affVar.H, resourceProvider);
        } else if (affVar.d == 2) {
            presentFragment(new mh1(this.b));
        }
    }

    public final void D0(xxc xxcVar, int i) {
        int i2;
        if (this.X != null && this.Y != null) {
            long j = (long) (this.m0 * xxcVar.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(n2b.j1(false, TextUtils.concat("XTR ", n2b.P0(xxcVar, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
            }
            this.X.setText(spannableStringBuilder);
            this.Y.setText("≈" + wj0.h().e(j, "USD"));
            du0 du0Var = this.Z;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            du0Var.setVisibility(i2);
            if (this.b0) {
                this.a0 = true;
                yc ycVar = this.d0;
                long j2 = xxcVar.amount;
                this.c0 = j2;
                ycVar.setText(Long.toString(j2));
                yc ycVar2 = this.d0;
                ycVar2.setSelection(ycVar2.getText().length());
                this.a0 = false;
                xb xbVar = this.e0;
                if (this.c0 > 0) {
                    z = true;
                }
                xbVar.setEnabled(z);
            }
            this.T = i;
            tt0 tt0Var = this.w0;
            pm.r(tt0Var);
            tt0Var.run();
        }
    }

    public final void F0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.s;
        float f2 = 0.0f;
        if (zn0Var == null) {
            f = 0.0f;
        } else {
            f = zn0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * pm.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (xbVar.h0 && !xbVar.U) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.T > currentTime) {
                this.n0 = j41.b0(this).Q(2131624304, 36, pm.X2(rf6.a0(null, null, 2131752895, E0(this.T - currentTime)))).j();
            } else if (this.c0 < getMessagesController().r4.I2.f()) {
                j41.b0(this).M(getParentActivity().getResources().getDrawable(2131232791).mutate(), pm.S2(rf6.G((int) getMessagesController().r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new tt0(this, (byte) 1), null)).j();
            } else {
                long j = this.c0;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                wt0 wt0Var = new wt0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = wt0Var;
                this.e0.setLoading(true);
                twoStepVerificationActivity.E0(new vt0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        m2b m2bVar;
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
            ona onaVar = new ona(context);
            this.f = onaVar;
            onaVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new dig(this));
            ona onaVar2 = this.f;
            onaVar2.getClass();
            this.h = new ti8((byte) 12, context, onaVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(ave.U6));
        this.d = new o82(context, null, false, getResourceProvider());
        s8d b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(iif.r(b2));
        boolean z2 = this.a;
        poa poaVar = this.simpleActionBar;
        if (!z2) {
            poaVar.setSubtitle(rf6.M0(2131752892, null));
        } else {
            poaVar.setSubtitle(rf6.M0(2131752891, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            m2bVar = new m2b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            m2bVar = null;
        }
        this.O = m2bVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.P = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.P.setClipToPadding(false);
            tb9 tb9Var = new tb9(context, this.resourceProvider, this.f);
            this.R = tb9Var;
            tb9Var.setAdapter(new eu0(this, context, tb9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.Q = frameLayout4;
            frameLayout4.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            this.Q.addView(tb9Var.k(-2, true), g2i.e(-1, 48, 48));
            this.P.addView(tb9Var, g2i.c(-1.0f, -1));
        } else if (m2bVar != null) {
            this.R = m2bVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1((byte) 1, context, false);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i3 = ave.X5;
        bwe.h(i3, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar = new xo(context, false, true, true);
        this.X = xoVar;
        xoVar.setTypeface(pm.o());
        xo xoVar2 = this.X;
        int i4 = ave.A6;
        bwe.U(xoVar2, i4, getResourceProvider());
        this.X.setTextSize(pm.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar3 = new xo(context, true, true, true);
        this.Y = xoVar3;
        xoVar3.setGravity(17);
        xo xoVar4 = this.Y;
        int i5 = ave.s6;
        bwe.U(xoVar4, i5, getResourceProvider());
        this.Y.setTextSize(pm.M(14.0f));
        this.U.addView(this.Y, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        du0 du0Var = new du0((byte) 0, context, this);
        this.Z = du0Var;
        du0Var.setText(rf6.M0(2131752896, null));
        this.Z.setLeftPadding(pm.M(36.0f));
        yc ycVar = new yc(context, (byte) 1);
        this.d0 = ycVar;
        ycVar.setFocusable(false);
        bwe.X(this.d0, i4, getResourceProvider());
        this.d0.setCursorSize(pm.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = pm.M(16.0f);
        this.d0.setPadding(pm.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        bwe.C(this.d0, ave.fg, getResourceProvider());
        bwe.y(this.d0, ave.gg, getResourceProvider());
        yc ycVar2 = this.d0;
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ycVar2.setGravity(i);
        this.d0.setOnFocusChangeListener(new au0(this, (byte) 0));
        this.d0.addTextChangedListener(new u(this, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, g2i.p(-1, -2, 1.0f, 119));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, g2i.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new u6(this, (byte) 3));
        this.U.addView(this.Z, g2i.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(gg7.w1(this.currentAccount).r4.l3.f);
        this.e0.i(rf6.M0(2131752912, null), false, true);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final gu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                gu0 gu0Var = this.b;
                switch (b) {
                    case 0:
                        gu0Var.H0();
                        return;
                    default:
                        gu0Var.x0(view3);
                        return;
                }
            }
        });
        k61 k61Var = new k61(getResourceProvider(), context, true);
        k61Var.setRoundRadius(24);
        this.f0 = k61Var;
        k61Var.setEnabled(true);
        this.f0.i(rf6.M0(2131747975, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, g2i.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.V.addView(new Space(context), g2i.p(8, 48, 0.0f, 119));
            this.V.addView(this.f0, g2i.p(-1, 48, 1.0f, 119));
        }
        this.U.addView(this.V, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, false);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        bwe.h(i3, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar5 = new xo(context, false, true, true);
        this.j0 = xoVar5;
        xoVar5.setTypeface(pm.o());
        bwe.U(this.j0, i4, this.resourceProvider);
        this.j0.setTextSize(pm.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar6 = new xo(context, true, true, true);
        this.k0 = xoVar6;
        xoVar6.setGravity(17);
        bwe.U(this.k0, i5, this.resourceProvider);
        this.k0.setTextSize(pm.M(14.0f));
        this.h0.addView(this.k0, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        k61 k61Var2 = new k61(this.resourceProvider, context, true);
        k61Var2.setRoundRadius(24);
        this.l0 = k61Var2;
        k61Var2.setEnabled(gg7.w1(this.currentAccount).r4.l3.f);
        k61 k61Var3 = this.l0;
        if (this.c) {
            i2 = 2131747976;
        } else {
            i2 = 2131747952;
        }
        k61Var3.i(rf6.M0(i2, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) {
            public final gu0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                gu0 gu0Var = this.b;
                switch (b) {
                    case 0:
                        gu0Var.H0();
                        return;
                    default:
                        gu0Var.x0(view3);
                        return;
                }
            }
        });
        this.h0.addView(this.l0, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        pgf pgfVar = new pgf(this, new xt0(this, (byte) 1), new ut0(this), new jn0(this, (byte) 7));
        this.e = pgfVar;
        pgfVar.z1();
        pgf pgfVar2 = this.e;
        pgfVar2.j3.r = false;
        pgfVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        ona onaVar3 = this.f;
        pgf pgfVar3 = this.e;
        if (onaVar3 != null) {
            getParentActivity();
            wf2 wf2Var = new wf2((Object) onaVar3, (byte) 5);
            pgfVar3.i3 = wf2Var;
            pgfVar3.setLayoutManager(wf2Var);
            this.f.v(this.e, new ut0(this));
            if (this.a) {
                view2 = this.P;
            } else {
                view2 = this.O;
            }
            this.f.y(view2, this.R, new ut0(this));
            FrameLayout frameLayout5 = this.Q;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(pgfVar3, g2i.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout2;
        getBaseSimpleGlass().j(frameLayout2, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        if (this.f != null) {
            view = this.Q;
        } else {
            view = this.simpleActionBar;
        }
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), g2i.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        zn0 zn0Var = new zn0(0, new ut0(this), t43.h, 380L, false);
        this.s = zn0Var;
        ona onaVar4 = this.f;
        if (onaVar4 != null && onaVar4.i0) {
            z = true;
        } else {
            z = false;
        }
        zn0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            m2b m2bVar2 = this.O;
            j35 j35Var = this.glassEngine;
            if (m2bVar2 != null) {
                m2bVar2.setGlassEngine(j35Var);
            } else {
                j35Var.c(this.R);
            }
            getBaseSimpleGlass().p = new wh0(this, new df(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.Q;
            cn0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(u3h.m(this.resourceProvider));
            c.r(pm.M(9.66f));
            c.s(pm.M(18.0f));
            frameLayout6.setBackground(c);
        }
        pm.F2(this.d.e);
        frameLayout2.addView(this.d.e, g2i.e(42, 42, 53));
        t0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            u0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (pm.B(ave.v0(null, ave.X5, false)) <= 0.721f) {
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
        urf urfVar = this.R;
        if (urfVar != null && urfVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.I3);
        u0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.S = true;
        ws7.f(this.currentAccount).n(this, ws7.I3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        t0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            o82 o82Var = this.d;
            if (o82Var != null) {
                o82Var.i(ave.v0(null, ave.xj, false), ave.v0(null, ave.yj, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void t0() {
        if (this.e != null) {
            int i = 0;
            pm.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
            pgf pgfVar = this.e;
            ut5 ut5Var = this.mSystemInsets;
            xh0.i(pgfVar, ut5Var.b, ut5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ona onaVar = this.f;
                onaVar.C();
                onaVar.requestLayout();
                onaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = pm.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                F0();
            }
        }
    }

    public final void u0() {
        eyc eycVar;
        boolean z;
        ll1 ll1Var;
        ArrayList arrayList;
        eyc eycVar2;
        boolean z2 = false;
        rrd h = qu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if (h == null) {
                eycVar2 = null;
            } else {
                eycVar2 = h.status;
            }
            if (eycVar2 == this.x) {
                return;
            }
        }
        this.w = h;
        if (h == null) {
            eycVar = null;
        } else {
            eycVar = h.status;
        }
        this.x = eycVar;
        if (h != null) {
            this.m0 = h.usd_rate;
            g4b n0 = t4b.n0(h.revenue_graph, rf6.M0(2131752906, null), 2, false);
            this.y = n0;
            if (n0 != null && (ll1Var = n0.d) != null && (arrayList = ll1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                g4b g4bVar = this.y;
                g4bVar.h = true;
                ((kl1) g4bVar.d.d.get(0)).g = ave.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            eyc eycVar3 = h.status;
            D0(eycVar3.available_balance, eycVar3.next_withdrawal_at);
            pgf pgfVar = this.e;
            if (pgfVar != null) {
                ona onaVar = this.f;
                if (onaVar != null && onaVar.i0) {
                    z = true;
                } else {
                    z = false;
                }
                kgf kgfVar = pgfVar.j3;
                if (onaVar == null) {
                    z2 = true;
                }
                kgfVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ArrayList arrayList) {
        int i;
        int i2;
        eyc eycVar;
        long j;
        int i3;
        int i4;
        int i5;
        eyc eycVar2;
        xxc xxcVar;
        xxc xxcVar2;
        int i6;
        this.n = -1;
        qu0 g = qu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(aff.h(2, this.x0, this.y));
            arrayList.add(aff.D(-1, null));
            arrayList.add(aff.b(rf6.M0(2131752905, null)));
            rrd h = g.h(this.b, false);
            if (h != null && (eycVar2 = h.status) != null) {
                ek1 ek1Var = this.H;
                ek1Var.a = false;
                ek1Var.g = true;
                xxc xxcVar3 = eycVar2.available_balance;
                ek1Var.i = xxcVar3;
                ek1Var.h = "XTR";
                ek1Var.f = "USD";
                double d = this.m0;
                ek1Var.j = (long) (xxcVar3.amount * d * 100.0d);
                ek1 ek1Var2 = this.I;
                ek1Var2.a = false;
                ek1Var2.g = true;
                ek1Var2.i = eycVar2.current_balance;
                ek1Var2.h = "XTR";
                ek1Var2.j = (long) (xxcVar.amount * d * 100.0d);
                ek1Var2.f = "USD";
                ek1 ek1Var3 = this.J;
                ek1Var3.a = false;
                ek1Var3.g = true;
                ek1Var3.i = eycVar2.overall_revenue;
                ek1Var3.h = "XTR";
                ek1Var3.j = (long) (xxcVar2.amount * d * 100.0d);
                ek1Var3.f = "USD";
                D0(xxcVar3, eycVar2.next_withdrawal_at);
                LinearLayout linearLayout = this.V;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(aff.w(this.H));
            arrayList.add(aff.w(this.I));
            arrayList.add(aff.w(this.J));
            if (this.c) {
                i5 = 2131745168;
            } else {
                i5 = 2131752903;
            }
            arrayList.add(aff.D(-2, rf6.M0(i5, null)));
            arrayList.add(aff.b(rf6.M0(2131752915, null)));
            arrayList.add(aff.j(1, this.U));
            arrayList.add(aff.D(-3, this.N));
            if (!this.c) {
                if (getMessagesController().r4.U2.f) {
                    arrayList.add(bc.i(2, ave.u0(ave.dk, this.resourceProvider), u92.i0(rf6.M0(2131753100, null)), rf6.M0(2131753101, null)));
                    arrayList.add(aff.D(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(aff.n(this.h, -2));
            }
        } else if (z) {
            rrd j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pm.I2(pm.S2(rf6.a0(null, null, 2131752991, 50), -1, 3, new tt0(this, (byte) 3), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(aff.g(spannableStringBuilder));
            }
            g4b g4bVar = this.s0;
            if (g4bVar == null && j2 != null) {
                g4bVar = t4b.n0(j2.top_hours_graph, rf6.M0(2131752993, null), 0, false);
                this.s0 = g4bVar;
                if (g4bVar != null) {
                    g4bVar.n = true;
                }
            }
            if (g4bVar != null && !g4bVar.l) {
                arrayList.add(aff.h(5, this.x0, g4bVar));
                arrayList.add(aff.D(-1, null));
            }
            g4b g4bVar2 = this.t0;
            if (g4bVar2 == null && j2 != null) {
                gzc gzcVar = j2.revenue_graph;
                if (gzcVar != null) {
                    gzcVar.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                g4bVar2 = t4b.n0(gzcVar, rf6.M0(2131752992, null), 2, false);
                this.t0 = g4bVar2;
            } else {
                i = 2;
            }
            if (g4bVar2 != null && !g4bVar2.l) {
                arrayList.add(aff.h(i, this.x0, g4bVar2));
                arrayList.add(aff.D(-2, null));
            }
            if (!this.r0 && j2 != null && (eycVar = j2.status) != null) {
                double d2 = j2.usd_rate;
                ek1 ek1Var4 = this.K;
                long j3 = eycVar.available_balance.amount;
                ek1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                ek1Var4.e = (long) (d3 * d2 * 100.0d);
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i3 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i3 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d3 <= 1.5d) {
                    i3 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i3);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(gk1.L("TON " + this.u0.format(d3), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + wj0.h().e(j, "USD"));
                this.K.f = "USD";
                ek1 ek1Var5 = this.L;
                eyc eycVar3 = j2.status;
                long j4 = eycVar3.current_balance.amount;
                ek1Var5.d = j4;
                ek1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                ek1Var5.f = "USD";
                ek1 ek1Var6 = this.M;
                ek1Var6.a = true;
                long j5 = eycVar3.overall_revenue.amount;
                ek1Var6.d = j5;
                ek1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                ek1Var6.f = "USD";
                this.r0 = true;
                k61 k61Var = this.l0;
                if (eycVar3.available_balance.amount > 0 && eycVar3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                k61Var.setVisibility(i4);
            }
            if (this.r0) {
                arrayList.add(aff.b(rf6.M0(2131752980, null)));
                arrayList.add(aff.w(this.K));
                arrayList.add(aff.w(this.L));
                arrayList.add(aff.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pm.I2(pm.S2(rf6.M0(2131752976, null), -1, 3, new tt0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(aff.D(-4, spannableStringBuilder3));
            }
            arrayList.add(aff.b(rf6.M0(2131752997, null)));
            arrayList.add(aff.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                if (gg7.w1(this.currentAccount).r4.l3.f) {
                    i2 = 2131752996;
                } else {
                    i2 = 2131752994;
                }
                spannableStringBuilder4 = pm.I2(pm.S2(rf6.M0(i2, null), -1, 3, new tt0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(aff.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(aff.n(this.h, -2));
        }
    }

    public final void w0(boolean z, long j, r0c r0cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        Activity parentActivity = getParentActivity();
        s8d f = zhf.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.ton = false;
                tLMethod2.peer = gg7.w1(this.currentAccount).n1(j2);
                r0c r0cVar2 = r0cVar;
                if (r0cVar == null) {
                    r0cVar2 = new TLObject();
                }
                tLMethod2.password = r0cVar2;
                tLMethod2.flags |= 2;
                tLMethod2.amount = j;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.ton = true;
                tLMethod3.peer = gg7.w1(this.currentAccount).n1(j2);
                r0c r0cVar3 = r0cVar;
                if (r0cVar == null) {
                    r0cVar3 = new TLObject();
                }
                tLMethod3.password = r0cVar3;
                tLMethod = tLMethod3;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new yt0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void x0(View view) {
        if (view.isEnabled() && !this.l0.U) {
            if (this.c && q65.c(this.currentAccount)) {
                q65.g(this, this.K.d, new xt0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.c0 = (byte) 1;
            twoStepVerificationActivity.e0 = nVar;
            this.l0.setLoading(true);
            twoStepVerificationActivity.E0(new vt0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void y0(Context context, View view) {
        if (view.isEnabled()) {
            k61 k61Var = this.f0;
            if (!k61Var.U) {
                k61Var.setLoading(true);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(this.currentAccount).n1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ym(this, context, (byte) 5));
            }
        }
    }

    public final void z0() {
        showDialog(gk1.J(this.resourceProvider, getParentActivity(), true));
    }
}
