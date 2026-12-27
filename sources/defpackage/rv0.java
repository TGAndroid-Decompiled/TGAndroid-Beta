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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rv0 extends e implements a38 {
    public final gm1 H;
    public final gm1 I;
    public final gm1 J;
    public final gm1 K;
    public final gm1 L;
    public final gm1 M;
    public final SpannableStringBuilder N;
    public vib O;
    public FrameLayout P;
    public FrameLayout Q;
    public fpe R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public ip X;
    public ip Y;
    public ov0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public wb2 d;
    public ad d0;
    public cee e;
    public xb e0;
    public k3b f;
    public z71 f0;
    public final hr2[] g0;
    public u79 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public ip j0;
    public ip k0;
    public z71 l0;
    public double m0;
    public int n;
    public q51 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public bp0 s;
    public rkb s0;
    public rkb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public final ev0 w0;
    public TLRPC.TL_starsRevenueStatus x;
    public final int x0;
    public rkb y;

    public rv0(int i, long j) {
        super(null);
        boolean z;
        boolean z2;
        String M0;
        this.n = -1;
        this.H = gm1.a("XTR", qo6.M0(2131752904, null));
        this.I = gm1.a("XTR", qo6.M0(2131752902, null));
        this.J = gm1.a("XTR", qo6.M0(2131752901, null));
        this.K = gm1.a("TON", qo6.M0(2131752979, null));
        this.L = gm1.a("TON", qo6.M0(2131752978, null));
        this.M = gm1.a("TON", qo6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new hr2[1];
        this.w0 = new ev0(this, (byte) 0);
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
            bw0.g(this.currentAccount).r(j);
            if (!z) {
                bw0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            bw0 g = bw0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            if (l != null && System.currentTimeMillis() - l.longValue() <= 30000) {
                z2 = false;
            } else {
                z2 = true;
            }
            g.j(j, z2);
        }
        if (z) {
            M0 = qo6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.H2.f());
        } else {
            M0 = qo6.M0(2131752900, null);
        }
        this.N = an.I2(an.S2(M0, -1, 0, new ev0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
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
        return qo6.a0(null, null, 2131746887, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public static int j0(rv0 rv0Var) {
        return rv0Var.currentAccount;
    }

    public static int k0(rv0 rv0Var) {
        return rv0Var.currentAccount;
    }

    public static krd l0(rv0 rv0Var) {
        return rv0Var.resourceProvider;
    }

    public static int m0(rv0 rv0Var) {
        return rv0Var.currentAccount;
    }

    public static int t0(rv0 rv0Var) {
        return rv0Var.currentAccount;
    }

    public final void A0() {
        showDialog(jm1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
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
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new ml7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                    return;
                }
                if (twoStepVerificationActivity != null) {
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                }
                x51.e0(tL_error);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
            String M0 = qo6.M0(2131751220, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder.n(linearLayout);
            TextView textView = new TextView(activity);
            int i8 = ord.d5;
            qsd.X(textView, i8, null);
            textView.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i | 48);
            textView.setText(an.X2(qo6.M0(2131742210, null)));
            linearLayout.addView(textView, tzg.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(activity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231633);
            if (qo6.a0) {
                i2 = an.M(11.0f);
            } else {
                i2 = 0;
            }
            int M3 = an.M(9.0f);
            if (qo6.a0) {
                M = 0;
            } else {
                M = an.M(11.0f);
            }
            imageView.setPadding(i2, M3, M, 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.s(imageView, i8, null, mode);
            TextView textView2 = new TextView(activity);
            qsd.X(textView2, i8, null);
            textView2.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            textView2.setGravity(i3 | 48);
            textView2.setText(an.X2(qo6.M0(2131751223, null)));
            if (qo6.a0) {
                linearLayout2.addView(textView2, tzg.o(-1, -2));
                linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, tzg.o(-2, -2));
                linearLayout2.addView(textView2, tzg.o(-1, -2));
            }
            LinearLayout m = kl4.m(activity, 0);
            linearLayout.addView(m, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(activity);
            imageView2.setImageResource(2131231633);
            if (qo6.a0) {
                i4 = an.M(11.0f);
            } else {
                i4 = 0;
            }
            int M4 = an.M(9.0f);
            if (qo6.a0) {
                M2 = 0;
            } else {
                M2 = an.M(11.0f);
            }
            imageView2.setPadding(i4, M4, M2, 0);
            qsd.s(imageView2, i8, null, mode);
            TextView textView3 = new TextView(activity);
            qsd.X(textView3, i8, null);
            textView3.setTextSize(1, 16.0f);
            if (qo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            textView3.setGravity(i5 | 48);
            textView3.setText(an.X2(qo6.M0(2131751222, null)));
            if (qo6.a0) {
                m.addView(textView3, tzg.o(-1, -2));
                i6 = 5;
                m.addView(imageView2, tzg.r(-2, -2, 5));
            } else {
                i6 = 5;
                m.addView(imageView2, tzg.o(-2, -2));
                m.addView(textView3, tzg.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                alertDialog$Builder.j(qo6.M0(2131751214, null), new fv0(this));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            } else {
                TextView textView4 = new TextView(activity);
                qsd.X(textView4, i8, null);
                textView4.setTextSize(1, 16.0f);
                if (qo6.a0) {
                    i7 = i6;
                } else {
                    i7 = 3;
                }
                de9.p(textView4, i7 | 48, null, 2131751221);
                linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                alertDialog$Builder.g(qo6.M0(2131747396, null), null);
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.showDialog(dfVar);
                return;
            } else {
                showDialog(dfVar);
                return;
            }
        }
        twoStepVerificationActivity.B0();
        twoStepVerificationActivity.finishFragment();
        if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
            g31.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
        } else if (tLObject instanceof cpc) {
            this.b0 = true;
            g31.w(getParentActivity(), ((cpc) tLObject).url, false);
        }
    }

    public final void C0() {
        long j;
        q51.e();
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(this.b, false);
        if (h == null) {
            j = 0;
        } else {
            j = h.status.available_balance.amount;
        }
        if (j < getMessagesController().r4.H2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.H2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        ad adVar = this.d0;
        adVar.setSelection(adVar.getText().length());
        this.a0 = false;
        ev0 ev0Var = this.w0;
        an.r(ev0Var);
        ev0Var.run();
    }

    public final void D0(lce lceVar) {
        boolean J = lceVar.J(pib.class);
        Object obj = lceVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            krd resourceProvider = getResourceProvider();
            wib.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
        } else if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jm1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) lceVar.H, this.b, this.resourceProvider);
        } else if (lceVar.d == 2) {
            presentFragment(new lj1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        int i2;
        if (this.X != null && this.Y != null) {
            long j = (long) (this.m0 * starsAmount.amount * 100.0d);
            boolean z = false;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wib.j1(false, TextUtils.concat("XTR ", wib.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
            }
            this.X.setText(spannableStringBuilder);
            this.Y.setText("≈" + vk0.h().e(j, "USD"));
            ov0 ov0Var = this.Z;
            if (j > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            ov0Var.setVisibility(i2);
            if (this.b0) {
                this.a0 = true;
                ad adVar = this.d0;
                long j2 = starsAmount.amount;
                this.c0 = j2;
                adVar.setText(Long.toString(j2));
                ad adVar2 = this.d0;
                adVar2.setSelection(adVar2.getText().length());
                this.a0 = false;
                xb xbVar = this.e0;
                if (this.c0 > 0) {
                    z = true;
                }
                xbVar.setEnabled(z);
            }
            this.T = i;
            ev0 ev0Var = this.w0;
            an.r(ev0Var);
            ev0Var.run();
        }
    }

    public final void G0() {
        float f;
        View view = this.r;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.s;
        float f2 = 0.0f;
        if (bp0Var == null) {
            f = 0.0f;
        } else {
            f = bp0Var.e;
        }
        if (this.f != null) {
            f2 = (-(1.0f - f)) * an.M(44.0f);
        }
        view.setTranslationY(f2);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (xbVar.h0 && !xbVar.U) {
            int currentTime = getConnectionsManager().getCurrentTime();
            if (this.T > currentTime) {
                this.n0 = x51.b0(this).Q(2131624304, 36, an.X2(qo6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            } else if (this.c0 < getMessagesController().r4.H2.f()) {
                x51.b0(this).M(getParentActivity().getResources().getDrawable(2131232791).mutate(), an.S2(qo6.G((int) getMessagesController().r4.H2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ev0(this, (byte) 1), null)).j();
            } else {
                long j = this.c0;
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                hv0 hv0Var = new hv0(this, j, twoStepVerificationActivity, (byte) 0);
                twoStepVerificationActivity.c0 = (byte) 1;
                twoStepVerificationActivity.e0 = hv0Var;
                this.e0.setLoading(true);
                twoStepVerificationActivity.F0(new gv0(this, twoStepVerificationActivity, (byte) 1));
            }
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout;
        vib vibVar;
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
            k3b k3bVar = new k3b(context);
            this.f = k3bVar;
            k3bVar.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new kb5(this));
            k3b k3bVar2 = this.f;
            k3bVar2.getClass();
            this.h = new u79((byte) 9, context, k3bVar2);
            frameLayout = this.f;
        }
        FrameLayout frameLayout2 = frameLayout;
        frameLayout2.setBackgroundColor(getThemedColor(ord.U6));
        this.d = new wb2(context, null, false, getResourceProvider());
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(zfe.r(b2));
        boolean z2 = this.a;
        n4b n4bVar = this.simpleActionBar;
        if (!z2) {
            n4bVar.setSubtitle(qo6.M0(2131752892, null));
        } else {
            n4bVar.setSubtitle(qo6.M0(2131752891, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        if (!this.a && this.f != null) {
            vibVar = new vib(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        } else {
            vibVar = null;
        }
        this.O = vibVar;
        if (this.a) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.P = frameLayout3;
            frameLayout3.setClipChildren(false);
            this.P.setClipToPadding(false);
            ro9 ro9Var = new ro9(context, this.resourceProvider, this.f);
            this.R = ro9Var;
            ro9Var.setAdapter(new pv0(this, context, ro9Var));
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.Q = frameLayout4;
            frameLayout4.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            this.Q.addView(ro9Var.k(-2, true), tzg.e(-1, 48, 48));
            this.P.addView(ro9Var, tzg.c(-1.0f, -1));
        } else if (vibVar != null) {
            this.R = vibVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1((byte) 1, context, false);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i3 = ord.X5;
        qsd.h(i3, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar = new ip(context, false, true, true);
        this.X = ipVar;
        ipVar.setTypeface(an.o());
        ip ipVar2 = this.X;
        int i4 = ord.A6;
        qsd.U(ipVar2, i4, getResourceProvider());
        this.X.setTextSize(an.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, tzg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar3 = new ip(context, true, true, true);
        this.Y = ipVar3;
        ipVar3.setGravity(17);
        ip ipVar4 = this.Y;
        int i5 = ord.s6;
        qsd.U(ipVar4, i5, getResourceProvider());
        this.Y.setTextSize(an.M(14.0f));
        this.U.addView(this.Y, tzg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ov0 ov0Var = new ov0((byte) 0, context, this);
        this.Z = ov0Var;
        ov0Var.setText(qo6.M0(2131752896, null));
        this.Z.setLeftPadding(an.M(36.0f));
        ad adVar = new ad(context, (byte) 1);
        this.d0 = adVar;
        adVar.setFocusable(false);
        qsd.X(this.d0, i4, getResourceProvider());
        this.d0.setCursorSize(an.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = an.M(16.0f);
        this.d0.setPadding(an.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        qsd.C(this.d0, ord.fg, getResourceProvider());
        qsd.y(this.d0, ord.gg, getResourceProvider());
        ad adVar2 = this.d0;
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        adVar2.setGravity(i);
        this.d0.setOnFocusChangeListener(new lv0(this, (byte) 0));
        this.d0.addTextChangedListener(new d7(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, tzg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, tzg.p(-1, -2, 1.0f, 119));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, tzg.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new t6(this, (byte) 3));
        this.U.addView(this.Z, tzg.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(kq7.w1(this.currentAccount).r4.k3.f);
        this.e0.i(qo6.M0(2131752912, null), false, true);
        this.e0.setOnClickListener(new View.OnClickListener(this) {
            public final rv0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                rv0 rv0Var = this.b;
                switch (b) {
                    case 0:
                        rv0Var.H0();
                        return;
                    default:
                        rv0Var.y0(view3);
                        return;
                }
            }
        });
        z71 z71Var = new z71(getResourceProvider(), context, true);
        z71Var.setRoundRadius(24);
        this.f0 = z71Var;
        z71Var.setEnabled(true);
        this.f0.i(qo6.M0(2131748008, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, tzg.p(-1, 48, 1.0f, 119));
        if (!this.c) {
            this.V.addView(new Space(context), tzg.p(8, 48, 0.0f, 119));
            this.V.addView(this.f0, tzg.p(-1, 48, 1.0f, 119));
        }
        this.U.addView(this.V, tzg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, false);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        qsd.h(i3, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar5 = new ip(context, false, true, true);
        this.j0 = ipVar5;
        ipVar5.setTypeface(an.o());
        qsd.U(this.j0, i4, this.resourceProvider);
        this.j0.setTextSize(an.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, tzg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar6 = new ip(context, true, true, true);
        this.k0 = ipVar6;
        ipVar6.setGravity(17);
        qsd.U(this.k0, i5, this.resourceProvider);
        this.k0.setTextSize(an.M(14.0f));
        this.h0.addView(this.k0, tzg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        z71 z71Var2 = new z71(this.resourceProvider, context, true);
        z71Var2.setRoundRadius(24);
        this.l0 = z71Var2;
        z71Var2.setEnabled(kq7.w1(this.currentAccount).r4.k3.f);
        z71 z71Var3 = this.l0;
        if (this.c) {
            i2 = 2131748009;
        } else {
            i2 = 2131747985;
        }
        z71Var3.i(qo6.M0(i2, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) {
            public final rv0 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                rv0 rv0Var = this.b;
                switch (b) {
                    case 0:
                        rv0Var.H0();
                        return;
                    default:
                        rv0Var.y0(view3);
                        return;
                }
            }
        });
        this.h0.addView(this.l0, tzg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        cee ceeVar = new cee(this, new iv0(this, (byte) 1), new fv0(this), new lo0(this, (byte) 7));
        this.e = ceeVar;
        ceeVar.z1();
        cee ceeVar2 = this.e;
        ceeVar2.j3.r = false;
        ceeVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        k3b k3bVar3 = this.f;
        cee ceeVar3 = this.e;
        if (k3bVar3 != null) {
            getParentActivity();
            uj2 uj2Var = new uj2((Object) k3bVar3, (byte) 5);
            ceeVar3.i3 = uj2Var;
            ceeVar3.setLayoutManager(uj2Var);
            this.f.v(this.e, new fv0(this));
            if (this.a) {
                view2 = this.P;
            } else {
                view2 = this.O;
            }
            this.f.y(view2, this.R, new fv0(this));
            FrameLayout frameLayout5 = this.Q;
            this.f.z(frameLayout5);
            frameLayout5.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout2.addView(ceeVar3, tzg.c(-1.0f, -1));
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
        frameLayout2.addView(this.r, frameLayout2.indexOfChild(view), tzg.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        bp0 bp0Var = new bp0(0, new fv0(this), d93.h, 380L, false);
        this.s = bp0Var;
        k3b k3bVar4 = this.f;
        if (k3bVar4 != null && k3bVar4.i0) {
            z = true;
        } else {
            z = false;
        }
        bp0Var.a(z, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            vib vibVar2 = this.O;
            ea5 ea5Var = this.glassEngine;
            if (vibVar2 != null) {
                vibVar2.setGlassEngine(ea5Var);
            } else {
                ea5Var.c(this.R);
            }
            getBaseSimpleGlass().p = new vi0(this, new ff(frameLayout2, (byte) 1), (byte) 2);
            FrameLayout frameLayout6 = this.Q;
            eo0 c = getBaseSimpleGlass().c.c(frameLayout6, null, false);
            c.q(r1g.m(this.resourceProvider));
            c.r(an.M(9.66f));
            c.s(an.M(18.0f));
            frameLayout6.setBackground(c);
        }
        an.F2(this.d.e);
        frameLayout2.addView(this.d.e, tzg.e(42, 42, 53));
        u0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if (an.B(ord.v0(null, ord.X5, false)) <= 0.721f) {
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
        fpe fpeVar = this.R;
        if (fpeVar != null && fpeVar.canScrollHorizontally(-1)) {
            return false;
        }
        return super.isSwipeBackEnabled(motionEvent);
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.S = true;
        e38.f(this.currentAccount).n(this, e38.I3);
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            wb2 wb2Var = this.d;
            if (wb2Var != null) {
                wb2Var.i(ord.v0(null, ord.xj, false), ord.v0(null, ord.yj, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void u0() {
        if (this.e != null) {
            int i = 0;
            an.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
            cee ceeVar = this.e;
            t26 t26Var = this.mSystemInsets;
            wi0.i(ceeVar, t26Var.b, t26Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                k3b k3bVar = this.f;
                k3bVar.C();
                k3bVar.requestLayout();
                k3bVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
                if (this.f != null) {
                    i = an.M(44.0f);
                }
                int i2 = currentActionBarHeight + i;
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != i2) {
                    layoutParams.height = i2;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        boolean z;
        on1 on1Var;
        ArrayList arrayList;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        boolean z2 = false;
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(this.b, false);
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
            this.m0 = h.usd_rate;
            rkb o0 = elb.o0(h.revenue_graph, qo6.M0(2131752906, null), 2, false);
            this.y = o0;
            if (o0 != null && (on1Var = o0.d) != null && (arrayList = on1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                rkb rkbVar = this.y;
                rkbVar.h = true;
                ((nn1) rkbVar.d.d.get(0)).g = ord.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = h.status;
            E0(tL_starsRevenueStatus3.available_balance, tL_starsRevenueStatus3.next_withdrawal_at);
            cee ceeVar = this.e;
            if (ceeVar != null) {
                k3b k3bVar = this.f;
                if (k3bVar != null && k3bVar.i0) {
                    z = true;
                } else {
                    z = false;
                }
                wde wdeVar = ceeVar.j3;
                if (k3bVar == null) {
                    z2 = true;
                }
                wdeVar.O(z2);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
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
        bw0 g = bw0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(lce.h(2, this.x0, this.y));
            arrayList.add(lce.D(-1, null));
            arrayList.add(lce.b(qo6.M0(2131752905, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                gm1 gm1Var = this.H;
                gm1Var.a = false;
                gm1Var.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus2.available_balance;
                gm1Var.i = starsAmount3;
                gm1Var.h = "XTR";
                gm1Var.f = "USD";
                double d = this.m0;
                gm1Var.j = (long) (starsAmount3.amount * d * 100.0d);
                gm1 gm1Var2 = this.I;
                gm1Var2.a = false;
                gm1Var2.g = true;
                gm1Var2.i = tL_starsRevenueStatus2.current_balance;
                gm1Var2.h = "XTR";
                gm1Var2.j = (long) (starsAmount.amount * d * 100.0d);
                gm1Var2.f = "USD";
                gm1 gm1Var3 = this.J;
                gm1Var3.a = false;
                gm1Var3.g = true;
                gm1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                gm1Var3.h = "XTR";
                gm1Var3.j = (long) (starsAmount2.amount * d * 100.0d);
                gm1Var3.f = "USD";
                E0(starsAmount3, tL_starsRevenueStatus2.next_withdrawal_at);
                LinearLayout linearLayout = this.V;
                if (h.status.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                linearLayout.setVisibility(i6);
            }
            arrayList.add(lce.w(this.H));
            arrayList.add(lce.w(this.I));
            arrayList.add(lce.w(this.J));
            if (this.c) {
                i5 = 2131745201;
            } else {
                i5 = 2131752903;
            }
            arrayList.add(lce.D(-2, qo6.M0(i5, null)));
            arrayList.add(lce.b(qo6.M0(2131752915, null)));
            arrayList.add(lce.j(1, this.U));
            arrayList.add(lce.D(-3, this.N));
            if (!this.c) {
                if (getMessagesController().r4.T2.f) {
                    arrayList.add(bc.i(2, ord.u0(ord.dk, this.resourceProvider), cd2.j0(qo6.M0(2131753100, null)), qo6.M0(2131753101, null)));
                    arrayList.add(lce.D(-4, null));
                }
                this.n = arrayList.size();
                arrayList.add(lce.n(this.h, -2));
            }
        } else if (z) {
            TLRPC.TL_payments_starsRevenueStats j2 = g.j(this.b, true);
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = an.I2(an.S2(qo6.a0(null, null, 2131752991, 50), -1, 3, new ev0(this, (byte) 3), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(lce.g(spannableStringBuilder));
            }
            rkb rkbVar = this.s0;
            if (rkbVar == null && j2 != null) {
                rkbVar = elb.o0(j2.top_hours_graph, qo6.M0(2131752993, null), 0, false);
                this.s0 = rkbVar;
                if (rkbVar != null) {
                    rkbVar.n = true;
                }
            }
            if (rkbVar != null && !rkbVar.l) {
                arrayList.add(lce.h(5, this.x0, rkbVar));
                arrayList.add(lce.D(-1, null));
            }
            rkb rkbVar2 = this.t0;
            if (rkbVar2 == null && j2 != null) {
                TL_stats.StatsGraph statsGraph = j2.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j2.usd_rate);
                }
                i = 2;
                rkbVar2 = elb.o0(statsGraph, qo6.M0(2131752992, null), 2, false);
                this.t0 = rkbVar2;
            } else {
                i = 2;
            }
            if (rkbVar2 != null && !rkbVar2.l) {
                arrayList.add(lce.h(i, this.x0, rkbVar2));
                arrayList.add(lce.D(-2, null));
            }
            if (!this.r0 && j2 != null && (tL_starsRevenueStatus = j2.status) != null) {
                double d2 = j2.usd_rate;
                gm1 gm1Var4 = this.K;
                long j3 = tL_starsRevenueStatus.available_balance.amount;
                gm1Var4.d = j3;
                double d3 = j3 / 1.0E9d;
                gm1Var4.e = (long) (d3 * d2 * 100.0d);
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jm1.L("TON " + this.u0.format(d3), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + vk0.h().e(j, "USD"));
                this.K.f = "USD";
                gm1 gm1Var5 = this.L;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j2.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                gm1Var5.d = j4;
                gm1Var5.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                gm1Var5.f = "USD";
                gm1 gm1Var6 = this.M;
                gm1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                gm1Var6.d = j5;
                gm1Var6.e = (long) ((j5 / 1.0E9d) * d2 * 100.0d);
                gm1Var6.f = "USD";
                this.r0 = true;
                z71 z71Var = this.l0;
                if (tL_starsRevenueStatus3.available_balance.amount > 0 && tL_starsRevenueStatus3.withdrawal_enabled) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                z71Var.setVisibility(i4);
            }
            if (this.r0) {
                arrayList.add(lce.b(qo6.M0(2131752980, null)));
                arrayList.add(lce.w(this.K));
                arrayList.add(lce.w(this.L));
                arrayList.add(lce.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = an.I2(an.S2(qo6.M0(2131752976, null), -1, 3, new ev0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(lce.D(-4, spannableStringBuilder3));
            }
            arrayList.add(lce.b(qo6.M0(2131752997, null)));
            arrayList.add(lce.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                if (kq7.w1(this.currentAccount).r4.k3.f) {
                    i2 = 2131752996;
                } else {
                    i2 = 2131752994;
                }
                spannableStringBuilder4 = an.I2(an.S2(qo6.M0(i2, null), -1, 3, new ev0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(lce.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(lce.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, b4c b4cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = mfe.h(this.currentAccount).f();
        if (parentActivity != null && f != null) {
            long j2 = this.b;
            if (z) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.ton = false;
                tLMethod2.peer = kq7.w1(this.currentAccount).n1(j2);
                b4c b4cVar2 = b4cVar;
                if (b4cVar == null) {
                    b4cVar2 = new TLObject();
                }
                tLMethod2.password = b4cVar2;
                tLMethod2.flags |= 2;
                tLMethod2.amount = j;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.ton = true;
                tLMethod3.peer = kq7.w1(this.currentAccount).n1(j2);
                b4c b4cVar3 = b4cVar;
                if (b4cVar == null) {
                    b4cVar3 = new TLObject();
                }
                tLMethod3.password = b4cVar3;
                tLMethod = tLMethod3;
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jv0(this, twoStepVerificationActivity, parentActivity, z, j));
        }
    }

    public final void y0(View view) {
        if (view.isEnabled() && !this.l0.U) {
            if (this.c && nd5.c(this.currentAccount)) {
                nd5.g(this, this.K.d, new iv0(this, (byte) 0));
                return;
            }
            TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
            n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
            twoStepVerificationActivity.c0 = (byte) 1;
            twoStepVerificationActivity.e0 = nVar;
            this.l0.setLoading(true);
            twoStepVerificationActivity.F0(new gv0(this, twoStepVerificationActivity, (byte) 0));
        }
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            z71 z71Var = this.f0;
            if (!z71Var.U) {
                z71Var.setLoading(true);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.w1(this.currentAccount).n1(this.b);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new jn(this, context, (byte) 5));
            }
        }
    }
}
