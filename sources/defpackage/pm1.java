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
public final class pm1 extends s3b implements e8c {
    public static pm1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final kp B0;
    public final kp C0;
    public final f81 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final kp H0;
    public final kp I0;
    public final em1 J0;
    public final pr2[] K0;
    public final LinearLayout L0;
    public final f81 M0;
    public final tv0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final ad R0;
    public w51 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final x79 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final yuc a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final lm1 d1;
    public final boolean e1;
    public final boolean f1;
    public final ka5 g1;
    public SpannableStringBuilder h1;
    public final vl1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public ykb o1;
    public final llb p0;
    public ykb p1;
    public final h8c q0;
    public ykb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final mm1 s1;
    public TL_stories.TL_premium_boostsStatus t0;
    public final mm1 t1;
    public int u0;
    public final mm1 u1;
    public final SpannableStringBuilder v0;
    public final ul1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public pm1(Activity activity, llb llbVar, int i, long j, h8c h8cVar, ka5 ka5Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new pr2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = xo6.M0(2131748015, null);
        mm1 mm1Var = new mm1();
        mm1Var.a = false;
        mm1Var.b = "TON";
        mm1Var.h = "XTR";
        mm1Var.c = M0;
        this.s1 = mm1Var;
        String M02 = xo6.M0(2131748014, null);
        mm1 mm1Var2 = new mm1();
        mm1Var2.a = false;
        mm1Var2.b = "TON";
        mm1Var2.h = "XTR";
        mm1Var2.c = M02;
        this.t1 = mm1Var2;
        String M03 = xo6.M0(2131748013, null);
        mm1 mm1Var3 = new mm1();
        mm1Var3.a = false;
        mm1Var3.b = "TON";
        mm1Var3.h = "XTR";
        mm1Var3.c = M03;
        this.u1 = mm1Var3;
        this.v1 = new ul1(this, (byte) 7);
        this.g1 = ka5Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = llbVar;
        this.q0 = h8cVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(j2));
        if (N0 != null) {
            this.u0 = N0.level;
        }
        pq7.v1(i).H0().a(j, new hj2(this, (byte) 14));
        I(false);
        if (z) {
            TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
            tLMethod_payments_getStarsRevenueStats.dark = l8c.I.o();
            tLMethod_payments_getStarsRevenueStats.ton = true;
            tLMethod_payments_getStarsRevenueStats.peer = pq7.v1(i).m1(j);
            TLRPC.ChatFull O0 = pq7.v1(i).O0(j2);
            if (O0 != null) {
                boolean z3 = O0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new yl1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat N02 = pq7.v1(i).N0(Long.valueOf(j2));
        this.v0 = cn.H2(cn.R2(xo6.a0(null, null, 2131748030, 50), -1, 3, new ky0(llbVar, activity, h8cVar, (byte) 20), h8cVar), true);
        this.w0 = cn.H2(cn.R2(xo6.M0(pq7.v1(i).r4.i3.f ? 2131748036 : 2131748034, null), -1, 3, new ul1(this, (byte) 0), null), true);
        this.x0 = cn.H2(cn.R2(xo6.M0(z2 ? z ? 2131748010 : 2131748012 : 2131748008, null), -1, 3, new vl1(this, z2 ? z ? 2131748009 : 2131748011 : 2131748007, (byte) 0), h8cVar), true);
        this.y0 = cn.H2(cn.R2(xo6.M0(hh2.V(N02) ? 2131748003 : 2131748002, null), -1, 0, new ul1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new ew6(this));
        this.W0 = new x79((byte) 9, activity, this);
        lm1 lm1Var = new lm1(this, activity, i, j, llbVar.getClassGuid(), new ul1(this, (byte) 2), h8cVar);
        this.d1 = lm1Var;
        t1 t1Var = new t1((byte) 3, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = l8c.X5;
        n9c.h(i2, h8cVar, t1Var);
        t1Var.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar = new kp(activity, false, true, true);
        this.B0 = kpVar;
        kpVar.setTypeface(cn.o());
        int i3 = l8c.A6;
        n9c.U(kpVar, i3, h8cVar);
        kpVar.setTextSize(cn.M(32.0f));
        kpVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(kpVar, mgf.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar2 = new kp(activity, true, true, true);
        this.C0 = kpVar2;
        kpVar2.setGravity(17);
        int i4 = l8c.s6;
        n9c.U(kpVar2, i4, h8cVar);
        kpVar2.setTextSize(cn.M(14.0f));
        t1Var.addView(kpVar2, mgf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.setRoundRadius(24);
        this.D0 = f81Var;
        f81Var.setEnabled(pq7.v1(i).r4.i3.f);
        f81Var.i(xo6.M0(2131747982, null), false, true);
        f81Var.setVisibility(8);
        f81Var.setOnClickListener(new ve1(this, llbVar, (byte) 3));
        t1Var.addView(f81Var, mgf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 4, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        n9c.h(i2, h8cVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar3 = new kp(activity, false, true, true);
        this.H0 = kpVar3;
        kpVar3.setTypeface(cn.o());
        n9c.U(kpVar3, i3, h8cVar);
        kpVar3.setTextSize(cn.M(32.0f));
        kpVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(kpVar3, mgf.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar4 = new kp(activity, true, true, true);
        this.I0 = kpVar4;
        kpVar4.setGravity(17);
        n9c.U(kpVar4, i4, h8cVar);
        kpVar4.setTextSize(cn.M(14.0f));
        t1Var2.addView(kpVar4, mgf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        tv0 tv0Var = new tv0((byte) 1, activity, this);
        this.N0 = tv0Var;
        tv0Var.setVisibility(8);
        tv0Var.setText(xo6.M0(2131752896, null));
        tv0Var.setLeftPadding(cn.M(36.0f));
        ad adVar = new ad(activity, (byte) 2);
        this.R0 = adVar;
        adVar.setFocusable(false);
        n9c.X(adVar, i3, h8cVar);
        adVar.setCursorSize(cn.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setTextSize(1, 18.0f);
        adVar.setMaxLines(1);
        int M = cn.M(16.0f);
        adVar.setPadding(cn.M(6.0f), M, M, M);
        adVar.setInputType(2);
        adVar.setTypeface(Typeface.DEFAULT);
        n9c.C(adVar, l8c.fg, h8cVar);
        n9c.l(adVar, 36, l8c.gg, h8cVar);
        adVar.setGravity(xo6.a0 ? 5 : 3);
        adVar.setOnFocusChangeListener(new qv0(this, (byte) 1));
        adVar.addTextChangedListener(new dm1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, mgf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(adVar, mgf.p(-1, -2, 1.0f, 119));
        tv0Var.e(adVar);
        tv0Var.addView(linearLayout, mgf.e(-1, -2, 48));
        t1Var2.addView(tv0Var, mgf.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? f81Var2 = new f81(h8cVar, activity, true);
        f81Var2.setRoundRadius(24);
        this.J0 = f81Var2;
        f81Var2.setEnabled(false);
        f81Var2.i(xo6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        f81Var2.setVisibility(0);
        f81Var2.setOnClickListener(new wf(this, i, llbVar, (byte) 1));
        f81 f81Var3 = new f81(h8cVar, activity, true);
        f81Var3.setRoundRadius(24);
        this.M0 = f81Var3;
        f81Var3.setEnabled(false);
        f81Var3.i(xo6.M0(2131748005, null), false, true);
        f81Var3.setOnClickListener(new ej(this, i, j, activity));
        linearLayout2.addView((View) f81Var2, mgf.p(-1, 48, 1.0f, 119));
        if (hh2.V(N02)) {
            linearLayout2.addView(new Space(activity), mgf.p(8, 48, 0.0f, 119));
            linearLayout2.addView(f81Var3, mgf.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, mgf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        adVar.setOnEditorActionListener(new dh(this, llbVar, (byte) 1));
        this.i1 = new vl1(this, i, (byte) 2);
        yuc yucVar = new yuc(llbVar, new c(this, (byte) 24), new tl1(this), new po0(this, (byte) 24));
        this.a1 = yucVar;
        dk2 dk2Var = new dk2((Object) this, (byte) 5);
        yucVar.i3 = dk2Var;
        yucVar.setLayoutManager(dk2Var);
        yucVar.setClipToPadding(false);
        yucVar.z1();
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        yucVar.j3.r = false;
        v(yucVar, new tl1(this));
        y(lm1Var, lm1Var.b, new po0((byte) 23));
        z(lm1Var.d);
        lm1Var.d.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (ka5Var != null) {
            ka5Var.b(yucVar);
        }
        LinearLayout m = rl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        n9c.h(l8c.U6, h8cVar, frameLayout);
        frameLayout.addView(m, mgf.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        int i5 = l8c.xj;
        n9c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(xo6.M0(2131748413, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = l8c.yj;
        n9c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(xo6.M0(2131748412, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, mgf.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, mgf.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, mgf.r(-2, -2, 1));
        addView(frameLayout, mgf.e(-1, -1, 119));
    }

    public static i01 J(h8c h8cVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(80.0f);
        int i10 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i10, h8cVar));
        j9c M2 = n9c.M(i10);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, h8cVar);
        j.addView(imageView, mgf.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ax2.t(textView, 1, 20.0f);
        int i11 = l8c.A6;
        n9c.X(textView, i11, h8cVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131748020;
        }
        textView.setText(xo6.M0(i, null));
        j.addView(textView, mgf.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131748029;
        }
        String M0 = xo6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131748028;
        }
        j.addView(new b6(context, 2131232103, M0, xo6.M0(i3, null), h8cVar), mgf.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131748027;
        }
        String M02 = xo6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131748026;
        }
        j.addView(new b6(context, 2131231827, M02, xo6.M0(i5, null), h8cVar), mgf.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131748025;
        }
        String M03 = xo6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131748024;
        }
        j.addView(new b6(context, 2131231837, M03, xo6.M0(i7, null), h8cVar), mgf.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        n9c.h(l8c.X6, h8cVar, view);
        j.addView(view, mgf.n(1.0f / cn.p, -1, 55, 12, 0, 12, 0));
        bo boVar = new bo(context);
        boVar.setGravity(17);
        boVar.setTextSize(1, 20.0f);
        boVar.setTypeface(cn.o());
        n9c.X(boVar, i11, h8cVar);
        SpannableString spannableString = new SpannableString("💎");
        pr2 pr2Var = new pr2(2131231971, 0);
        pr2Var.d = false;
        pr2Var.L = 0.9f;
        pr2Var.M = 0.9f;
        pr2Var.b(boVar.getPaint().getFontMetricsInt());
        pr2Var.K = 0.9f;
        spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131748021;
        }
        boVar.setText(cn.K2(xo6.M0(i8, null), spannableString, "💎"));
        j.addView(boVar, mgf.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        vj6 vj6Var = new vj6(context, h8cVar);
        vj6Var.setGravity(17);
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, i11, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131748022;
        }
        vj6Var.setText(cn.c4(cn.W2(xo6.M0(i9, null)), new gwc((byte) 8, context, z)));
        j.addView(vj6Var, mgf.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        f81 g = xyb.g(24, h8cVar, context, true);
        g.i(xo6.M0(2131749187, null), false, true);
        g.setOnClickListener(new mi(h, (byte) 2));
        j.addView(g, mgf.t(-1, 48, 55, 10, 25, 10, 14));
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
                pr2 pr2Var = new pr2(2131231971, 0);
                pr2Var.d = false;
                pr2Var.L = f;
                pr2Var.M = f;
                pr2Var.a(l8c.i6);
                pr2Var.b(textPaint.getFontMetricsInt());
                pr2Var.K = 0.9f;
                spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
            } else {
                pr2 pr2Var2 = new pr2(2131231969, 0);
                pr2Var2.d = false;
                pr2Var2.L = f;
                pr2Var2.M = f;
                pr2Var2.s = f2;
                pr2Var2.K = 0.95f;
                spannableString.setSpan(pr2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return cn.M2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, h8c h8cVar) {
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
        i01 h = dg9.h(1, h8cVar, context, false);
        LinearLayout j6 = dg9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = xo6.M0(2131747992, null);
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
                M0 = xo6.M0(2131747994, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = xo6.M0(2131747993, null);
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
        j19.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = l8c.k7;
        } else {
            i2 = l8c.f8;
        }
        n9c.X(textView, i2, null);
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
        j6.addView(textView, mgf.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        n9c.X(textView2, l8c.s6, h8cVar);
        if (z) {
            textView2.setText(xo6.M0(2131747989, null));
        } else if (j8 == j2) {
            textView2.setText(xo6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(xo6.Q(j8));
        } else {
            textView2.setText(xo6.Q(j8) + " - " + xo6.Q(j5));
        }
        if (z2) {
            n9c.X(textView2, l8c.k7, h8cVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", xo6.M0(2131747990, null)));
        }
        j6.addView(textView2, mgf.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        j19.w(textView3, 1, 14.0f);
        n9c.X(textView3, l8c.A6, h8cVar);
        textView3.setText(M0);
        j6.addView(textView3, mgf.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cn.M(28.0f);
            int M2 = cn.M(28.0f);
            int i3 = l8c.Li;
            ShapeDrawable a0 = l8c.a0(M, M2, l8c.u0(i3, h8cVar));
            j9c M3 = n9c.M(i3);
            frameLayout.setBackground(a0);
            n9c.j(frameLayout, a0, M3, null, h8cVar);
            if (j < j2) {
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-j));
                if (N0 == null) {
                    r = "";
                    chat = N0;
                } else {
                    r = N0.title;
                    chat = N0;
                }
            } else {
                TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(j));
                r = uwc.r(a2);
                chat = a2;
            }
            yg0 yg0Var = new yg0(context);
            yg0Var.setRoundRadius(cn.M(28.0f));
            le0 le0Var = new le0((h8c) null);
            le0Var.k(chat);
            yg0Var.g(chat, le0Var);
            frameLayout.addView(yg0Var, mgf.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            n9c.X(textView4, l8c.d5, h8cVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, mgf.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, mgf.t(-2, 28, 1, 42, 10, 42, 0));
        }
        f81 g = xyb.g(24, h8cVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                g.i(xo6.M0(2131747991, null), false, true);
                g.setOnClickListener(new ve1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(g, mgf.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        g.i(xo6.M0(2131747393, null), false, true);
        g.setOnClickListener(new mi(h, (byte) 3));
        j6.addView(g, mgf.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        un1 un1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = tL_payments_starsRevenueStats.usd_rate;
        ykb n0 = llb.n0(tL_payments_starsRevenueStats.revenue_graph, xo6.M0(2131748031, null), 2, false);
        this.q1 = n0;
        if (n0 != null && (un1Var = n0.d) != null && (arrayList = un1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((tn1) this.q1.d.d.get(0)).g = l8c.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(m93.h).withEndAction(new ul1(this, (byte) 6)).start();
        }
        yuc yucVar = this.a1;
        if (yucVar != null) {
            yucVar.j3.O(!z);
            if (z) {
                yucVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && pq7.f1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            pq7.f1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        llb llbVar = this.p0;
        if (llbVar != null) {
            Activity parentActivity = llbVar.getParentActivity();
            int i = this.r0;
            TLRPC.User f = hwc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pq7.v1(i).m1(j);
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
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pq7.v1(i).m1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new zl1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        gw0 g = gw0.g(i);
        long j = this.s0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            cn.g3(new dl1(this, h, (byte) 2));
            return;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.peer = pq7.v1(i).m1(j);
        tLMethod_payments_getStarsRevenueStats.dark = l8c.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new yl1(this, (byte) 2));
    }

    public final void K() {
        lm1 lm1Var = this.d1;
        ul1 ul1Var = lm1Var.h;
        boolean[] zArr = lm1Var.x;
        boolean a = lm1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    lm1Var.r.clear();
                    lm1Var.n = "";
                } else {
                    lm1Var.s.clear();
                    lm1Var.w = "";
                }
                zArr[i] = false;
                lm1Var.c(i);
            }
        }
        if (lm1Var.a() != a && ul1Var != null) {
            lm1Var.e();
            ul1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        mm1 mm1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        suc sucVar;
        long j;
        mm1 mm1Var2;
        int i5;
        int i6;
        pm1 pm1Var = this;
        mm1 mm1Var3 = pm1Var.u1;
        mm1 mm1Var4 = pm1Var.t1;
        kp kpVar = pm1Var.C0;
        RelativeSizeSpan relativeSizeSpan = pm1Var.A0;
        kp kpVar2 = pm1Var.B0;
        mm1 mm1Var5 = pm1Var.s1;
        if (z) {
            if (pm1Var.e1) {
                mm1Var5.a = true;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                mm1Var5.d = j2;
                double d = j2 / 1.0E9d;
                mm1Var5.e = (long) (pm1Var.j1 * d * 100.0d);
                if (pm1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    mm1Var2 = mm1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    pm1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    pm1Var.c1.setMaximumFractionDigits(6);
                    pm1Var.c1.setGroupingUsed(false);
                } else {
                    mm1Var2 = mm1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = pm1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + pm1Var.c1.format(d), kpVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                kpVar2.setText(spannableStringBuilder);
                kpVar.setText("≈" + yk0.h().e(j, "USD"));
                mm1Var5.f = "USD";
                mm1Var4.a = true;
                long j3 = tL_starsRevenueStatus.current_balance.amount;
                mm1Var4.d = j3;
                pm1Var = this;
                double d2 = pm1Var.j1;
                mm1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                mm1Var4.f = "USD";
                mm1 mm1Var6 = mm1Var2;
                mm1Var6.a = true;
                long j4 = tL_starsRevenueStatus.overall_revenue.amount;
                mm1Var6.d = j4;
                mm1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                mm1Var6.f = "USD";
                pm1Var.r1 = true;
                if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                pm1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = pm1Var.k1;
            if (d3 != 0.0d) {
                mm1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                mm1Var5.i = starsAmount3;
                mm1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                em1 em1Var = pm1Var.J0;
                if (kpVar2 != null && kpVar != null) {
                    mm1Var = mm1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(djb.j1(false, TextUtils.concat("XTR ", djb.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    pm1Var.G0 = starsAmount3;
                    pm1Var.H0.setText(spannableStringBuilder2);
                    pm1Var.I0.setText("≈" + yk0.h().e((long) (pm1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    pm1Var.N0.setVisibility(i4);
                    if (pm1Var.P0) {
                        pm1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        pm1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        ad adVar = pm1Var.R0;
                        adVar.setText(l);
                        adVar.setSelection(adVar.getText().length());
                        i = 0;
                        pm1Var.O0 = false;
                        if (pm1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        em1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    f81 f81Var = pm1Var.M0;
                    if (f81Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        f81Var.setEnabled(z2);
                    }
                    pm1Var.E0 = i7;
                    vl1 vl1Var = pm1Var.i1;
                    cn.r(vl1Var);
                    vl1Var.run();
                } else {
                    mm1Var = mm1Var3;
                    i = 0;
                }
                mm1Var5.f = "USD";
                mm1Var4.g = true;
                mm1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = pm1Var.k1;
                mm1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                mm1Var4.f = "USD";
                mm1 mm1Var7 = mm1Var;
                mm1Var7.g = true;
                mm1Var7.i = tL_starsRevenueStatus.overall_revenue;
                mm1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                mm1Var7.f = "USD";
                pm1Var.r1 = true;
                LinearLayout linearLayout = pm1Var.L0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (em1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = g41.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    em1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        yuc yucVar = pm1Var.a1;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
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
                adVar.setHandlesColor(l8c.u0(l8c.gg, this.q0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
