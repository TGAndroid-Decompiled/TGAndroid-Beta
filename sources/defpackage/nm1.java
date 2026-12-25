package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueWithdrawalUrl;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nm1 extends s2b implements w6c {
    public static nm1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final kp B0;
    public final kp C0;
    public final d81 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final kp H0;
    public final kp I0;
    public final cm1 J0;
    public final nr2[] K0;
    public final LinearLayout L0;
    public final d81 M0;
    public final sv0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final ad R0;
    public u51 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final a79 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final ptc a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final jm1 d1;
    public final boolean e1;
    public final boolean f1;
    public final ia5 g1;
    public SpannableStringBuilder h1;
    public final tl1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public zjb o1;
    public final mkb p0;
    public zjb p1;
    public final z6c q0;
    public zjb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final km1 s1;
    public TL_stories.TL_premium_boostsStatus t0;
    public final km1 t1;
    public int u0;
    public final km1 u1;
    public final SpannableStringBuilder v0;
    public final sl1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public nm1(Activity activity, mkb mkbVar, int i, long j, z6c z6cVar, ia5 ia5Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new nr2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = uo6.M0(2131748018, null);
        km1 km1Var = new km1();
        km1Var.a = false;
        km1Var.b = "TON";
        km1Var.h = "XTR";
        km1Var.c = M0;
        this.s1 = km1Var;
        String M02 = uo6.M0(2131748017, null);
        km1 km1Var2 = new km1();
        km1Var2.a = false;
        km1Var2.b = "TON";
        km1Var2.h = "XTR";
        km1Var2.c = M02;
        this.t1 = km1Var2;
        String M03 = uo6.M0(2131748016, null);
        km1 km1Var3 = new km1();
        km1Var3.a = false;
        km1Var3.b = "TON";
        km1Var3.h = "XTR";
        km1Var3.c = M03;
        this.u1 = km1Var3;
        this.v1 = new sl1(this, (byte) 7);
        this.g1 = ia5Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = mkbVar;
        this.q0 = z6cVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        cq7.w1(i).I0().a(j, new fj2(this, (byte) 14));
        I(false);
        if (z) {
            TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
            tLMethod_payments_getStarsRevenueStats.dark = d7c.I.o();
            tLMethod_payments_getStarsRevenueStats.ton = true;
            tLMethod_payments_getStarsRevenueStats.peer = cq7.w1(i).n1(j);
            TLRPC.ChatFull P0 = cq7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new wl1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(j2));
        this.v0 = cn.H2(cn.R2(uo6.a0(null, null, 2131748033, 50), -1, 3, new jy0(mkbVar, activity, z6cVar, (byte) 20), z6cVar), true);
        this.w0 = cn.H2(cn.R2(uo6.M0(cq7.w1(i).r4.i3.f ? 2131748039 : 2131748037, null), -1, 3, new sl1(this, (byte) 0), null), true);
        this.x0 = cn.H2(cn.R2(uo6.M0(z2 ? z ? 2131748013 : 2131748015 : 2131748011, null), -1, 3, new tl1(this, z2 ? z ? 2131748012 : 2131748014 : 2131748010, (byte) 0), z6cVar), true);
        this.y0 = cn.H2(cn.R2(uo6.M0(fh2.V(O02) ? 2131748006 : 2131748005, null), -1, 0, new sl1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new bw6(this));
        this.W0 = new a79((byte) 9, activity, this);
        jm1 jm1Var = new jm1(this, activity, i, j, mkbVar.getClassGuid(), new sl1(this, (byte) 2), z6cVar);
        this.d1 = jm1Var;
        t1 t1Var = new t1((byte) 3, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = d7c.X5;
        f8c.h(i2, z6cVar, t1Var);
        t1Var.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar = new kp(activity, false, true, true);
        this.B0 = kpVar;
        kpVar.setTypeface(cn.o());
        int i3 = d7c.A6;
        f8c.U(kpVar, i3, z6cVar);
        kpVar.setTextSize(cn.M(32.0f));
        kpVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(kpVar, eff.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar2 = new kp(activity, true, true, true);
        this.C0 = kpVar2;
        kpVar2.setGravity(17);
        int i4 = d7c.s6;
        f8c.U(kpVar2, i4, z6cVar);
        kpVar2.setTextSize(cn.M(14.0f));
        t1Var.addView(kpVar2, eff.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.setRoundRadius(24);
        this.D0 = d81Var;
        d81Var.setEnabled(cq7.w1(i).r4.i3.f);
        d81Var.i(uo6.M0(2131747985, null), false, true);
        d81Var.setVisibility(8);
        d81Var.setOnClickListener(new te1(this, mkbVar, (byte) 3));
        t1Var.addView(d81Var, eff.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 4, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        f8c.h(i2, z6cVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar3 = new kp(activity, false, true, true);
        this.H0 = kpVar3;
        kpVar3.setTypeface(cn.o());
        f8c.U(kpVar3, i3, z6cVar);
        kpVar3.setTextSize(cn.M(32.0f));
        kpVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(kpVar3, eff.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar4 = new kp(activity, true, true, true);
        this.I0 = kpVar4;
        kpVar4.setGravity(17);
        f8c.U(kpVar4, i4, z6cVar);
        kpVar4.setTextSize(cn.M(14.0f));
        t1Var2.addView(kpVar4, eff.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        sv0 sv0Var = new sv0((byte) 1, activity, this);
        this.N0 = sv0Var;
        sv0Var.setVisibility(8);
        sv0Var.setText(uo6.M0(2131752896, null));
        sv0Var.setLeftPadding(cn.M(36.0f));
        ad adVar = new ad(activity, (byte) 2);
        this.R0 = adVar;
        adVar.setFocusable(false);
        f8c.X(adVar, i3, z6cVar);
        adVar.setCursorSize(cn.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setTextSize(1, 18.0f);
        adVar.setMaxLines(1);
        int M = cn.M(16.0f);
        adVar.setPadding(cn.M(6.0f), M, M, M);
        adVar.setInputType(2);
        adVar.setTypeface(Typeface.DEFAULT);
        f8c.C(adVar, d7c.fg, z6cVar);
        f8c.l(adVar, 36, d7c.gg, z6cVar);
        adVar.setGravity(uo6.a0 ? 5 : 3);
        adVar.setOnFocusChangeListener(new pv0(this, (byte) 1));
        adVar.addTextChangedListener(new bm1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, eff.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(adVar, eff.p(-1, -2, 1.0f, 119));
        sv0Var.e(adVar);
        sv0Var.addView(linearLayout, eff.e(-1, -2, 48));
        t1Var2.addView(sv0Var, eff.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? d81Var2 = new d81(z6cVar, activity, true);
        d81Var2.setRoundRadius(24);
        this.J0 = d81Var2;
        d81Var2.setEnabled(false);
        d81Var2.i(uo6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        d81Var2.setVisibility(0);
        d81Var2.setOnClickListener(new wf(this, i, mkbVar, (byte) 1));
        d81 d81Var3 = new d81(z6cVar, activity, true);
        d81Var3.setRoundRadius(24);
        this.M0 = d81Var3;
        d81Var3.setEnabled(false);
        d81Var3.i(uo6.M0(2131748008, null), false, true);
        d81Var3.setOnClickListener(new ej(this, i, j, activity));
        linearLayout2.addView((View) d81Var2, eff.p(-1, 48, 1.0f, 119));
        if (fh2.V(O02)) {
            linearLayout2.addView(new Space(activity), eff.p(8, 48, 0.0f, 119));
            linearLayout2.addView(d81Var3, eff.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, eff.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        adVar.setOnEditorActionListener(new dh(this, mkbVar, (byte) 1));
        this.i1 = new tl1(this, i, (byte) 2);
        ptc ptcVar = new ptc(mkbVar, new c(this, (byte) 24), new rl1(this), new oo0(this, (byte) 24));
        this.a1 = ptcVar;
        bk2 bk2Var = new bk2((Object) this, (byte) 5);
        ptcVar.i3 = bk2Var;
        ptcVar.setLayoutManager(bk2Var);
        ptcVar.setClipToPadding(false);
        ptcVar.z1();
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        ptcVar.j3.r = false;
        v(ptcVar, new rl1(this));
        y(jm1Var, jm1Var.b, new oo0((byte) 23));
        z(jm1Var.d);
        jm1Var.d.setLayoutParams(eff.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (ia5Var != null) {
            ia5Var.b(ptcVar);
        }
        LinearLayout m = pl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        f8c.h(d7c.U6, z6cVar, frameLayout);
        frameLayout.addView(m, eff.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i5 = d7c.xj;
        f8c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(uo6.M0(2131748416, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = d7c.yj;
        f8c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(uo6.M0(2131748415, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, eff.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, eff.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, eff.r(-2, -2, 1));
        addView(frameLayout, eff.e(-1, -1, 119));
    }

    public static h01 J(z6c z6cVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(80.0f);
        int i10 = d7c.xi;
        ShapeDrawable I = d7c.I(M, d7c.u0(i10, z6cVar));
        b8c M2 = f8c.M(i10);
        imageView.setBackground(I);
        f8c.j(imageView, I, M2, null, z6cVar);
        j.addView(imageView, eff.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        yw2.t(textView, 1, 20.0f);
        int i11 = d7c.A6;
        f8c.X(textView, i11, z6cVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131748023;
        }
        textView.setText(uo6.M0(i, null));
        j.addView(textView, eff.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131748032;
        }
        String M0 = uo6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131748031;
        }
        j.addView(new b6(context, 2131232103, M0, uo6.M0(i3, null), z6cVar), eff.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131748030;
        }
        String M02 = uo6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131748029;
        }
        j.addView(new b6(context, 2131231827, M02, uo6.M0(i5, null), z6cVar), eff.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131748028;
        }
        String M03 = uo6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131748027;
        }
        j.addView(new b6(context, 2131231837, M03, uo6.M0(i7, null), z6cVar), eff.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        f8c.h(d7c.X6, z6cVar, view);
        j.addView(view, eff.n(1.0f / cn.p, -1, 55, 12, 0, 12, 0));
        bo boVar = new bo(context);
        boVar.setGravity(17);
        boVar.setTextSize(1, 20.0f);
        boVar.setTypeface(cn.o());
        f8c.X(boVar, i11, z6cVar);
        SpannableString spannableString = new SpannableString("💎");
        nr2 nr2Var = new nr2(2131231971, 0);
        nr2Var.d = false;
        nr2Var.L = 0.9f;
        nr2Var.M = 0.9f;
        nr2Var.b(boVar.getPaint().getFontMetricsInt());
        nr2Var.K = 0.9f;
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131748024;
        }
        boVar.setText(cn.K2(uo6.M0(i8, null), spannableString, "💎"));
        j.addView(boVar, eff.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        tj6 tj6Var = new tj6(context, z6cVar);
        tj6Var.setGravity(17);
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, i11, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131748025;
        }
        tj6Var.setText(cn.c4(cn.W2(uo6.M0(i9, null)), new xuc((byte) 8, context, z)));
        j.addView(tj6Var, eff.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.i(uo6.M0(2131749190, null), false, true);
        g.setOnClickListener(new mi(h, (byte) 2));
        j.addView(g, eff.t(-1, 48, 55, 10, 25, 10, 14));
        h.Q = j;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        int i;
        if (x1 == null) {
            x1 = new HashMap();
        }
        int i2 = textPaint.getFontMetricsInt().bottom;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = ((i2 * i) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) x1.get(Integer.valueOf(i3));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                nr2 nr2Var = new nr2(2131231971, 0);
                nr2Var.d = false;
                nr2Var.L = f;
                nr2Var.M = f;
                nr2Var.a(d7c.i6);
                nr2Var.b(textPaint.getFontMetricsInt());
                nr2Var.K = 0.9f;
                spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
            } else {
                nr2 nr2Var2 = new nr2(2131231969, 0);
                nr2Var2.d = false;
                nr2Var2.L = f;
                nr2Var2.M = f;
                nr2Var2.s = f2;
                nr2Var2.K = 0.95f;
                spannableString.setSpan(nr2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return cn.M2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, z6c z6cVar) {
        long j2;
        String M0;
        long j3;
        long j4;
        long j5;
        char c;
        boolean z;
        boolean z2;
        int i2;
        String str;
        String r;
        TLRPC.Chat chat;
        h01 h = hd9.h(1, z6cVar, context, false);
        LinearLayout j6 = hd9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = uo6.M0(2131747995, null);
            j2 = 0;
            j3 = tL_broadcastRevenueTransactionWithdrawal.date;
            j4 = tL_broadcastRevenueTransactionWithdrawal.amount;
            boolean z4 = tL_broadcastRevenueTransactionWithdrawal.pending;
            z2 = tL_broadcastRevenueTransactionWithdrawal.failed;
            z = z4;
            j5 = 0;
            c = 65535;
        } else {
            j2 = 0;
            if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
                TL_stats.TL_broadcastRevenueTransactionProceeds tL_broadcastRevenueTransactionProceeds = (TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction;
                M0 = uo6.M0(2131747997, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = uo6.M0(2131747996, null);
                j3 = tL_broadcastRevenueTransactionRefund.from_date;
                j4 = tL_broadcastRevenueTransactionRefund.amount;
                j5 = 0;
            } else {
                return;
            }
            c = 1;
            z = false;
            z2 = false;
        }
        long j7 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        k09.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = d7c.k7;
        } else {
            i2 = d7c.f8;
        }
        f8c.X(textView, i2, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (c < 0) {
            str = "-";
        } else {
            str = "+";
        }
        spannableStringBuilder.append((CharSequence) str);
        long j8 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j7) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        j6.addView(textView, eff.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        f8c.X(textView2, d7c.s6, z6cVar);
        if (z) {
            textView2.setText(uo6.M0(2131747992, null));
        } else if (j8 == j2) {
            textView2.setText(uo6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(uo6.Q(j8));
        } else {
            textView2.setText(uo6.Q(j8) + " - " + uo6.Q(j5));
        }
        if (z2) {
            f8c.X(textView2, d7c.k7, z6cVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", uo6.M0(2131747993, null)));
        }
        j6.addView(textView2, eff.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        k09.w(textView3, 1, 14.0f);
        f8c.X(textView3, d7c.A6, z6cVar);
        textView3.setText(M0);
        j6.addView(textView3, eff.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cn.M(28.0f);
            int M2 = cn.M(28.0f);
            int i3 = d7c.Li;
            ShapeDrawable a0 = d7c.a0(M, M2, d7c.u0(i3, z6cVar));
            b8c M3 = f8c.M(i3);
            frameLayout.setBackground(a0);
            f8c.j(frameLayout, a0, M3, null, z6cVar);
            if (j < j2) {
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    r = "";
                    chat = O0;
                } else {
                    r = O0.title;
                    chat = O0;
                }
            } else {
                TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
                r = lvc.r(b2);
                chat = b2;
            }
            yg0 yg0Var = new yg0(context);
            yg0Var.setRoundRadius(cn.M(28.0f));
            le0 le0Var = new le0((z6c) null);
            le0Var.k(chat);
            yg0Var.g(chat, le0Var);
            frameLayout.addView(yg0Var, eff.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            f8c.X(textView4, d7c.d5, z6cVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, eff.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, eff.t(-2, 28, 1, 42, 10, 42, 0));
        }
        d81 g = bxb.g(24, z6cVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                g.i(uo6.M0(2131747994, null), false, true);
                g.setOnClickListener(new te1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(g, eff.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        g.i(uo6.M0(2131747396, null), false, true);
        g.setOnClickListener(new mi(h, (byte) 3));
        j6.addView(g, eff.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        sn1 sn1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = tL_payments_starsRevenueStats.usd_rate;
        zjb n0 = mkb.n0(tL_payments_starsRevenueStats.revenue_graph, uo6.M0(2131748034, null), 2, false);
        this.q1 = n0;
        if (n0 != null && (sn1Var = n0.d) != null && (arrayList = sn1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((rn1) this.q1.d.d.get(0)).g = d7c.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(k93.h).withEndAction(new sl1(this, (byte) 6)).start();
        }
        ptc ptcVar = this.a1;
        if (ptcVar != null) {
            ptcVar.j3.O(!z);
            if (z) {
                ptcVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && cq7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            cq7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        mkb mkbVar = this.p0;
        if (mkbVar != null) {
            Activity parentActivity = mkbVar.getParentActivity();
            int i = this.r0;
            TLRPC.User f = yuc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = cq7.w1(i).n1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = this.Q0;
                } else {
                    tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = cq7.w1(i).n1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new xl1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
            }
        }
    }

    public final boolean H(float f, float f2) {
        if (this.b1.getVisibility() != 0 && c() && f >= 0.0f && f < getWidth() && f2 >= getTabsTop() && f2 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void I(boolean z) {
        if (!this.f1) {
            return;
        }
        int i = this.r0;
        fw0 g = fw0.g(i);
        long j = this.s0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            cn.g3(new bl1(this, h, (byte) 2));
            return;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.peer = cq7.w1(i).n1(j);
        tLMethod_payments_getStarsRevenueStats.dark = d7c.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new wl1(this, (byte) 2));
    }

    public final void K() {
        jm1 jm1Var = this.d1;
        sl1 sl1Var = jm1Var.h;
        boolean[] zArr = jm1Var.x;
        boolean a = jm1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    jm1Var.r.clear();
                    jm1Var.n = "";
                } else {
                    jm1Var.s.clear();
                    jm1Var.w = "";
                }
                zArr[i] = false;
                jm1Var.c(i);
            }
        }
        if (jm1Var.a() != a && sl1Var != null) {
            jm1Var.e();
            sl1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        km1 km1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        jtc jtcVar;
        long j;
        km1 km1Var2;
        int i5;
        int i6;
        nm1 nm1Var = this;
        km1 km1Var3 = nm1Var.u1;
        km1 km1Var4 = nm1Var.t1;
        kp kpVar = nm1Var.C0;
        RelativeSizeSpan relativeSizeSpan = nm1Var.A0;
        kp kpVar2 = nm1Var.B0;
        km1 km1Var5 = nm1Var.s1;
        if (z) {
            if (nm1Var.e1) {
                km1Var5.a = true;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                km1Var5.d = j2;
                double d = j2 / 1.0E9d;
                km1Var5.e = (long) (nm1Var.j1 * d * 100.0d);
                if (nm1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    km1Var2 = km1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    nm1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    nm1Var.c1.setMaximumFractionDigits(6);
                    nm1Var.c1.setGroupingUsed(false);
                } else {
                    km1Var2 = km1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = nm1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + nm1Var.c1.format(d), kpVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                kpVar2.setText(spannableStringBuilder);
                kpVar.setText("≈" + yk0.h().e(j, "USD"));
                km1Var5.f = "USD";
                km1Var4.a = true;
                long j3 = tL_starsRevenueStatus.current_balance.amount;
                km1Var4.d = j3;
                nm1Var = this;
                double d2 = nm1Var.j1;
                km1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                km1Var4.f = "USD";
                km1 km1Var6 = km1Var2;
                km1Var6.a = true;
                long j4 = tL_starsRevenueStatus.overall_revenue.amount;
                km1Var6.d = j4;
                km1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                km1Var6.f = "USD";
                nm1Var.r1 = true;
                if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                nm1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = nm1Var.k1;
            if (d3 != 0.0d) {
                km1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                km1Var5.i = starsAmount3;
                km1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                cm1 cm1Var = nm1Var.J0;
                if (kpVar2 != null && kpVar != null) {
                    km1Var = km1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(eib.j1(false, TextUtils.concat("XTR ", eib.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    nm1Var.G0 = starsAmount3;
                    nm1Var.H0.setText(spannableStringBuilder2);
                    nm1Var.I0.setText("≈" + yk0.h().e((long) (nm1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    nm1Var.N0.setVisibility(i4);
                    if (nm1Var.P0) {
                        nm1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        nm1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        ad adVar = nm1Var.R0;
                        adVar.setText(l);
                        adVar.setSelection(adVar.getText().length());
                        i = 0;
                        nm1Var.O0 = false;
                        if (nm1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        cm1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    d81 d81Var = nm1Var.M0;
                    if (d81Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        d81Var.setEnabled(z2);
                    }
                    nm1Var.E0 = i7;
                    tl1 tl1Var = nm1Var.i1;
                    cn.r(tl1Var);
                    tl1Var.run();
                } else {
                    km1Var = km1Var3;
                    i = 0;
                }
                km1Var5.f = "USD";
                km1Var4.g = true;
                km1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = nm1Var.k1;
                km1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                km1Var4.f = "USD";
                km1 km1Var7 = km1Var;
                km1Var7.g = true;
                km1Var7.i = tL_starsRevenueStatus.overall_revenue;
                km1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                km1Var7.f = "USD";
                nm1Var.r1 = true;
                LinearLayout linearLayout = nm1Var.L0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (cm1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = e41.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    cm1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        ptc ptcVar = nm1Var.a1;
        if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
    }

    public View getTransactionTabs() {
        return this.d1.d;
    }

    @Override
    public final void onAttachedToWindow() {
        w1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override
    public final void onDetachedFromWindow() {
        w1 = null;
        super.onDetachedFromWindow();
        a aVar = this.l1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.l1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.V0 = runnable;
    }

    @Override
    public final void updateColors() {
        try {
            ad adVar = this.R0;
            if (adVar != null) {
                adVar.setHandlesColor(d7c.u0(d7c.gg, this.q0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
