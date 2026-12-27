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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jm1 extends k3b implements hrd {
    public static jm1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final ip B0;
    public final ip C0;
    public final z71 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final ip H0;
    public final ip I0;
    public final yl1 J0;
    public final hr2[] K0;
    public final LinearLayout L0;
    public final z71 M0;
    public final ov0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final ad R0;
    public q51 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final u79 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final cee a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final fm1 d1;
    public final boolean e1;
    public final boolean f1;
    public final ea5 g1;
    public SpannableStringBuilder h1;
    public final pl1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public rkb o1;
    public final elb p0;
    public rkb p1;
    public final krd q0;
    public rkb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final gm1 s1;
    public opc t0;
    public final gm1 t1;
    public int u0;
    public final gm1 u1;
    public final SpannableStringBuilder v0;
    public final ol1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public jm1(Activity activity, elb elbVar, int i, long j, krd krdVar, ea5 ea5Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new hr2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = qo6.M0(2131748018, null);
        gm1 gm1Var = new gm1();
        gm1Var.a = false;
        gm1Var.b = "TON";
        gm1Var.h = "XTR";
        gm1Var.c = M0;
        this.s1 = gm1Var;
        String M02 = qo6.M0(2131748017, null);
        gm1 gm1Var2 = new gm1();
        gm1Var2.a = false;
        gm1Var2.b = "TON";
        gm1Var2.h = "XTR";
        gm1Var2.c = M02;
        this.t1 = gm1Var2;
        String M03 = qo6.M0(2131748016, null);
        gm1 gm1Var3 = new gm1();
        gm1Var3.a = false;
        gm1Var3.b = "TON";
        gm1Var3.h = "XTR";
        gm1Var3.c = M03;
        this.u1 = gm1Var3;
        this.v1 = new ol1(this, (byte) 7);
        this.g1 = ea5Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = elbVar;
        this.q0 = krdVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        kq7.w1(i).I0().a(j, new yi2(this, (byte) 14));
        I(false);
        if (z) {
            ?? tLMethod = new TLMethod();
            tLMethod.dark = ord.I.o();
            tLMethod.ton = true;
            tLMethod.peer = kq7.w1(i).n1(j);
            TLRPC.ChatFull P0 = kq7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sl1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat O02 = kq7.w1(i).O0(Long.valueOf(j2));
        this.v0 = an.I2(an.S2(qo6.a0(null, null, 2131748033, 50), -1, 3, new fy0(elbVar, activity, krdVar, (byte) 20), krdVar), true);
        this.w0 = an.I2(an.S2(qo6.M0(kq7.w1(i).r4.k3.f ? 2131748039 : 2131748037, null), -1, 3, new ol1(this, (byte) 0), null), true);
        this.x0 = an.I2(an.S2(qo6.M0(z2 ? z ? 2131748013 : 2131748015 : 2131748011, null), -1, 3, new pl1(this, z2 ? z ? 2131748012 : 2131748014 : 2131748010, (byte) 0), krdVar), true);
        this.y0 = an.I2(an.S2(qo6.M0(yg2.V(O02) ? 2131748006 : 2131748005, null), -1, 0, new ol1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new xv6(this));
        this.W0 = new u79((byte) 9, activity, this);
        fm1 fm1Var = new fm1(this, activity, i, j, elbVar.getClassGuid(), new ol1(this, (byte) 2), krdVar);
        this.d1 = fm1Var;
        t1 t1Var = new t1((byte) 3, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = ord.X5;
        qsd.h(i2, krdVar, t1Var);
        t1Var.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar = new ip(activity, false, true, true);
        this.B0 = ipVar;
        ipVar.setTypeface(an.o());
        int i3 = ord.A6;
        qsd.U(ipVar, i3, krdVar);
        ipVar.setTextSize(an.M(32.0f));
        ipVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(ipVar, tzg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar2 = new ip(activity, true, true, true);
        this.C0 = ipVar2;
        ipVar2.setGravity(17);
        int i4 = ord.s6;
        qsd.U(ipVar2, i4, krdVar);
        ipVar2.setTextSize(an.M(14.0f));
        t1Var.addView(ipVar2, tzg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        z71 z71Var = new z71(krdVar, activity, true);
        z71Var.setRoundRadius(24);
        this.D0 = z71Var;
        z71Var.setEnabled(kq7.w1(i).r4.k3.f);
        z71Var.i(qo6.M0(2131747985, null), false, true);
        z71Var.setVisibility(8);
        z71Var.setOnClickListener(new pe1(this, elbVar, (byte) 3));
        t1Var.addView(z71Var, tzg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 4, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        qsd.h(i2, krdVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar3 = new ip(activity, false, true, true);
        this.H0 = ipVar3;
        ipVar3.setTypeface(an.o());
        qsd.U(ipVar3, i3, krdVar);
        ipVar3.setTextSize(an.M(32.0f));
        ipVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(ipVar3, tzg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar4 = new ip(activity, true, true, true);
        this.I0 = ipVar4;
        ipVar4.setGravity(17);
        qsd.U(ipVar4, i4, krdVar);
        ipVar4.setTextSize(an.M(14.0f));
        t1Var2.addView(ipVar4, tzg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ov0 ov0Var = new ov0((byte) 1, activity, this);
        this.N0 = ov0Var;
        ov0Var.setVisibility(8);
        ov0Var.setText(qo6.M0(2131752896, null));
        ov0Var.setLeftPadding(an.M(36.0f));
        ad adVar = new ad(activity, (byte) 2);
        this.R0 = adVar;
        adVar.setFocusable(false);
        qsd.X(adVar, i3, krdVar);
        adVar.setCursorSize(an.M(20.0f));
        adVar.setCursorWidth(1.5f);
        adVar.setBackground(null);
        adVar.setTextSize(1, 18.0f);
        adVar.setMaxLines(1);
        int M = an.M(16.0f);
        adVar.setPadding(an.M(6.0f), M, M, M);
        adVar.setInputType(2);
        adVar.setTypeface(Typeface.DEFAULT);
        qsd.C(adVar, ord.fg, krdVar);
        qsd.l(adVar, 36, ord.gg, krdVar);
        adVar.setGravity(qo6.a0 ? 5 : 3);
        adVar.setOnFocusChangeListener(new lv0(this, (byte) 1));
        adVar.addTextChangedListener(new xl1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, tzg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(adVar, tzg.p(-1, -2, 1.0f, 119));
        ov0Var.e(adVar);
        ov0Var.addView(linearLayout, tzg.e(-1, -2, 48));
        t1Var2.addView(ov0Var, tzg.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? z71Var2 = new z71(krdVar, activity, true);
        z71Var2.setRoundRadius(24);
        this.J0 = z71Var2;
        z71Var2.setEnabled(false);
        z71Var2.i(qo6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        z71Var2.setVisibility(0);
        z71Var2.setOnClickListener(new vf(this, i, elbVar, (byte) 1));
        z71 z71Var3 = new z71(krdVar, activity, true);
        z71Var3.setRoundRadius(24);
        this.M0 = z71Var3;
        z71Var3.setEnabled(false);
        z71Var3.i(qo6.M0(2131748008, null), false, true);
        z71Var3.setOnClickListener(new dj(this, i, j, activity));
        linearLayout2.addView((View) z71Var2, tzg.p(-1, 48, 1.0f, 119));
        if (yg2.V(O02)) {
            linearLayout2.addView(new Space(activity), tzg.p(8, 48, 0.0f, 119));
            linearLayout2.addView(z71Var3, tzg.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, tzg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        adVar.setOnEditorActionListener(new ch(this, elbVar, (byte) 1));
        this.i1 = new pl1(this, i, (byte) 2);
        cee ceeVar = new cee(elbVar, new d(this, (byte) 24), new nl1(this), new lo0(this, (byte) 24));
        this.a1 = ceeVar;
        uj2 uj2Var = new uj2((Object) this, (byte) 5);
        ceeVar.i3 = uj2Var;
        ceeVar.setLayoutManager(uj2Var);
        ceeVar.setClipToPadding(false);
        ceeVar.z1();
        ceeVar.setCaptureSectionsDecoratorAllowed(true);
        ceeVar.j3.r = false;
        v(ceeVar, new nl1(this));
        y(fm1Var, fm1Var.b, new lo0((byte) 23));
        z(fm1Var.d);
        fm1Var.d.setLayoutParams(tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (ea5Var != null) {
            ea5Var.b(ceeVar);
        }
        LinearLayout m = kl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        qsd.h(ord.U6, krdVar, frameLayout);
        frameLayout.addView(m, tzg.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i5 = ord.xj;
        qsd.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(qo6.M0(2131748416, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = ord.yj;
        qsd.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(qo6.M0(2131748415, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, tzg.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, tzg.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, tzg.r(-2, -2, 1));
        addView(frameLayout, tzg.e(-1, -1, 119));
    }

    public static d01 J(krd krdVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = an.M(80.0f);
        int i10 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.u0(i10, krdVar));
        msd M2 = qsd.M(i10);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, krdVar);
        j.addView(imageView, tzg.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        sw2.t(textView, 1, 20.0f);
        int i11 = ord.A6;
        qsd.X(textView, i11, krdVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131748023;
        }
        textView.setText(qo6.M0(i, null));
        j.addView(textView, tzg.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131748032;
        }
        String M0 = qo6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131748031;
        }
        j.addView(new b6(context, 2131232103, M0, qo6.M0(i3, null), krdVar), tzg.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131748030;
        }
        String M02 = qo6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131748029;
        }
        j.addView(new b6(context, 2131231827, M02, qo6.M0(i5, null), krdVar), tzg.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131748028;
        }
        String M03 = qo6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131748027;
        }
        j.addView(new b6(context, 2131231837, M03, qo6.M0(i7, null), krdVar), tzg.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        qsd.h(ord.X6, krdVar, view);
        j.addView(view, tzg.n(1.0f / an.p, -1, 55, 12, 0, 12, 0));
        zn znVar = new zn(context);
        znVar.setGravity(17);
        znVar.setTextSize(1, 20.0f);
        znVar.setTypeface(an.o());
        qsd.X(znVar, i11, krdVar);
        SpannableString spannableString = new SpannableString("💎");
        hr2 hr2Var = new hr2(2131231971, 0);
        hr2Var.d = false;
        hr2Var.L = 0.9f;
        hr2Var.M = 0.9f;
        hr2Var.b(znVar.getPaint().getFontMetricsInt());
        hr2Var.K = 0.9f;
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131748024;
        }
        znVar.setText(an.L2(qo6.M0(i8, null), spannableString, "💎"));
        j.addView(znVar, tzg.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        pj6 pj6Var = new pj6(context, krdVar);
        pj6Var.setGravity(17);
        pj6Var.setTextSize(1, 14.0f);
        qsd.X(pj6Var, i11, krdVar);
        qsd.G(pj6Var, ord.Rc, krdVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131748025;
        }
        pj6Var.setText(an.d4(an.X2(qo6.M0(i9, null)), new lfe((byte) 8, context, z)));
        j.addView(pj6Var, tzg.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        g.i(qo6.M0(2131749190, null), false, true);
        g.setOnClickListener(new li(h, (byte) 2));
        j.addView(g, tzg.t(-1, 48, 55, 10, 25, 10, 14));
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
                hr2 hr2Var = new hr2(2131231971, 0);
                hr2Var.d = false;
                hr2Var.L = f;
                hr2Var.M = f;
                hr2Var.a(ord.i6);
                hr2Var.b(textPaint.getFontMetricsInt());
                hr2Var.K = 0.9f;
                spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
            } else {
                hr2 hr2Var2 = new hr2(2131231969, 0);
                hr2Var2.d = false;
                hr2Var2.L = f;
                hr2Var2.M = f;
                hr2Var2.s = f2;
                hr2Var2.K = 0.95f;
                spannableString.setSpan(hr2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return an.N2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, krd krdVar) {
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
        d01 h = de9.h(1, krdVar, context, false);
        LinearLayout j6 = de9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = qo6.M0(2131747995, null);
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
                M0 = qo6.M0(2131747997, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = qo6.M0(2131747996, null);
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
        g19.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = ord.k7;
        } else {
            i2 = ord.f8;
        }
        qsd.X(textView, i2, null);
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
        j6.addView(textView, tzg.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        qsd.X(textView2, ord.s6, krdVar);
        if (z) {
            textView2.setText(qo6.M0(2131747992, null));
        } else if (j8 == j2) {
            textView2.setText(qo6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(qo6.Q(j8));
        } else {
            textView2.setText(qo6.Q(j8) + " - " + qo6.Q(j5));
        }
        if (z2) {
            qsd.X(textView2, ord.k7, krdVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", qo6.M0(2131747993, null)));
        }
        j6.addView(textView2, tzg.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        g19.w(textView3, 1, 14.0f);
        qsd.X(textView3, ord.A6, krdVar);
        textView3.setText(M0);
        j6.addView(textView3, tzg.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = an.M(28.0f);
            int M2 = an.M(28.0f);
            int i3 = ord.Li;
            ShapeDrawable a0 = ord.a0(M, M2, ord.u0(i3, krdVar));
            msd M3 = qsd.M(i3);
            frameLayout.setBackground(a0);
            qsd.j(frameLayout, a0, M3, null, krdVar);
            if (j < j2) {
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    r = "";
                    chat = O0;
                } else {
                    r = O0.title;
                    chat = O0;
                }
            } else {
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
                r = zfe.r(b2);
                chat = b2;
            }
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(28.0f));
            je0 je0Var = new je0((krd) null);
            je0Var.k(chat);
            vg0Var.g(chat, je0Var);
            frameLayout.addView(vg0Var, tzg.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            qsd.X(textView4, ord.d5, krdVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, tzg.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, tzg.t(-2, 28, 1, 42, 10, 42, 0));
        }
        z71 g = ayb.g(24, krdVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                g.i(qo6.M0(2131747994, null), false, true);
                g.setOnClickListener(new pe1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(g, tzg.t(-1, 48, 55, 18, 30, 18, 14));
                h.Q = j6;
                h.show();
            }
        }
        g.i(qo6.M0(2131747396, null), false, true);
        g.setOnClickListener(new li(h, (byte) 3));
        j6.addView(g, tzg.t(-1, 48, 55, 18, 30, 18, 14));
        h.Q = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        on1 on1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = tL_payments_starsRevenueStats.usd_rate;
        rkb o0 = elb.o0(tL_payments_starsRevenueStats.revenue_graph, qo6.M0(2131748034, null), 2, false);
        this.q1 = o0;
        if (o0 != null && (on1Var = o0.d) != null && (arrayList = on1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((nn1) this.q1.d.d.get(0)).g = ord.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(d93.h).withEndAction(new ol1(this, (byte) 6)).start();
        }
        cee ceeVar = this.a1;
        if (ceeVar != null) {
            ceeVar.j3.O(!z);
            if (z) {
                ceeVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && kq7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            kq7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        elb elbVar = this.p0;
        if (elbVar != null) {
            Activity parentActivity = elbVar.getParentActivity();
            int i = this.r0;
            TLRPC.User f = mfe.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.ton = false;
                    tLMethod2.peer = kq7.w1(i).n1(j);
                    d4c d4cVar2 = d4cVar;
                    if (d4cVar == null) {
                        d4cVar2 = new TLObject();
                    }
                    tLMethod2.password = d4cVar2;
                    tLMethod2.flags |= 2;
                    tLMethod2.amount = this.Q0;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.ton = true;
                    tLMethod3.peer = kq7.w1(i).n1(j);
                    d4c d4cVar3 = d4cVar;
                    if (d4cVar == null) {
                        d4cVar3 = new TLObject();
                    }
                    tLMethod3.password = d4cVar3;
                    tLMethod = tLMethod3;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new tl1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        bw0 g = bw0.g(i);
        long j = this.s0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            an.h3(new xk1(this, h, (byte) 2));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(i).n1(j);
        tLMethod.dark = ord.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sl1(this, (byte) 2));
    }

    public final void K() {
        fm1 fm1Var = this.d1;
        ol1 ol1Var = fm1Var.h;
        boolean[] zArr = fm1Var.x;
        boolean a = fm1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    fm1Var.r.clear();
                    fm1Var.n = "";
                } else {
                    fm1Var.s.clear();
                    fm1Var.w = "";
                }
                zArr[i] = false;
                fm1Var.c(i);
            }
        }
        if (fm1Var.a() != a && ol1Var != null) {
            fm1Var.e();
            ol1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        gm1 gm1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        wde wdeVar;
        long j;
        gm1 gm1Var2;
        int i5;
        int i6;
        jm1 jm1Var = this;
        gm1 gm1Var3 = jm1Var.u1;
        gm1 gm1Var4 = jm1Var.t1;
        ip ipVar = jm1Var.C0;
        RelativeSizeSpan relativeSizeSpan = jm1Var.A0;
        ip ipVar2 = jm1Var.B0;
        gm1 gm1Var5 = jm1Var.s1;
        if (z) {
            if (jm1Var.e1) {
                gm1Var5.a = true;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                gm1Var5.d = j2;
                double d = j2 / 1.0E9d;
                gm1Var5.e = (long) (jm1Var.j1 * d * 100.0d);
                if (jm1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    gm1Var2 = gm1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    jm1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    jm1Var.c1.setMaximumFractionDigits(6);
                    jm1Var.c1.setGroupingUsed(false);
                } else {
                    gm1Var2 = gm1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = jm1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + jm1Var.c1.format(d), ipVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                ipVar2.setText(spannableStringBuilder);
                ipVar.setText("≈" + vk0.h().e(j, "USD"));
                gm1Var5.f = "USD";
                gm1Var4.a = true;
                long j3 = tL_starsRevenueStatus.current_balance.amount;
                gm1Var4.d = j3;
                jm1Var = this;
                double d2 = jm1Var.j1;
                gm1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                gm1Var4.f = "USD";
                gm1 gm1Var6 = gm1Var2;
                gm1Var6.a = true;
                long j4 = tL_starsRevenueStatus.overall_revenue.amount;
                gm1Var6.d = j4;
                gm1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                gm1Var6.f = "USD";
                jm1Var.r1 = true;
                if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                jm1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = jm1Var.k1;
            if (d3 != 0.0d) {
                gm1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                gm1Var5.i = starsAmount3;
                gm1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                yl1 yl1Var = jm1Var.J0;
                if (ipVar2 != null && ipVar != null) {
                    gm1Var = gm1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wib.j1(false, TextUtils.concat("XTR ", wib.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    jm1Var.G0 = starsAmount3;
                    jm1Var.H0.setText(spannableStringBuilder2);
                    jm1Var.I0.setText("≈" + vk0.h().e((long) (jm1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    jm1Var.N0.setVisibility(i4);
                    if (jm1Var.P0) {
                        jm1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        jm1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        ad adVar = jm1Var.R0;
                        adVar.setText(l);
                        adVar.setSelection(adVar.getText().length());
                        i = 0;
                        jm1Var.O0 = false;
                        if (jm1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yl1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    z71 z71Var = jm1Var.M0;
                    if (z71Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        z71Var.setEnabled(z2);
                    }
                    jm1Var.E0 = i7;
                    pl1 pl1Var = jm1Var.i1;
                    an.r(pl1Var);
                    pl1Var.run();
                } else {
                    gm1Var = gm1Var3;
                    i = 0;
                }
                gm1Var5.f = "USD";
                gm1Var4.g = true;
                gm1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = jm1Var.k1;
                gm1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                gm1Var4.f = "USD";
                gm1 gm1Var7 = gm1Var;
                gm1Var7.g = true;
                gm1Var7.i = tL_starsRevenueStatus.overall_revenue;
                gm1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                gm1Var7.f = "USD";
                jm1Var.r1 = true;
                LinearLayout linearLayout = jm1Var.L0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (yl1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = a41.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    yl1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        cee ceeVar = jm1Var.a1;
        if (ceeVar != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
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
                adVar.setHandlesColor(ord.u0(ord.gg, this.q0));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
