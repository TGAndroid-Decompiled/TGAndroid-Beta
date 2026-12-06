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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pk1 extends gsa implements kvb {
    public static pk1 t1;
    public static HashMap u1;
    public final g61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final ao E0;
    public final ao F0;
    public final ek1 G0;
    public final ro2[] H0;
    public final LinearLayout I0;
    public final g61 J0;
    public final au0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final bu0 O0;
    public z31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final ox8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final mhc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final lk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final t25 d1;
    public SpannableStringBuilder e1;
    public final vj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public x8b l1;
    public final l9b m0;
    public x8b m1;
    public final nvb n0;
    public x8b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final mk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final mk1 q1;
    public int r0;
    public final mk1 r1;
    public final SpannableStringBuilder s0;
    public final uj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final ao y0;
    public final ao z0;

    public pk1(Activity activity, l9b l9bVar, int i, long j, nvb nvbVar, t25 t25Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new ro2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = fg6.M0(2131748128, null);
        mk1 mk1Var = new mk1();
        mk1Var.a = false;
        mk1Var.b = "TON";
        mk1Var.h = "XTR";
        mk1Var.c = M0;
        this.p1 = mk1Var;
        String M02 = fg6.M0(2131748127, null);
        mk1 mk1Var2 = new mk1();
        mk1Var2.a = false;
        mk1Var2.b = "TON";
        mk1Var2.h = "XTR";
        mk1Var2.c = M02;
        this.q1 = mk1Var2;
        String M03 = fg6.M0(2131748126, null);
        mk1 mk1Var3 = new mk1();
        mk1Var3.a = false;
        mk1Var3.b = "TON";
        mk1Var3.h = "XTR";
        mk1Var3.c = M03;
        this.r1 = mk1Var3;
        this.s1 = new uj1(this, (byte) 7);
        this.d1 = t25Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = l9bVar;
        this.n0 = nvbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = qh7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        qh7.s1(i).G0().a(j, new og2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = svb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = qh7.s1(i).j1(j);
            TLRPC.ChatFull N0 = qh7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new yj1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = qh7.s1(i).M0(Long.valueOf(j2));
        this.s0 = ul.F2(ul.P2(fg6.a0(null, null, 2131748143, 50), -1, 3, new xv0(l9bVar, activity, nvbVar, (byte) 21), nvbVar), true);
        this.t0 = ul.F2(ul.P2(fg6.M0(qh7.s1(i).n4.e3.f ? 2131748149 : 2131748147, null), -1, 3, new uj1(this, (byte) 0), null), true);
        this.u0 = ul.F2(ul.P2(fg6.M0(z2 ? z ? 2131748123 : 2131748125 : 2131748121, null), -1, 3, new vj1(this, z2 ? z ? 2131748122 : 2131748124 : 2131748120, (byte) 0), nvbVar), true);
        this.v0 = ul.F2(ul.P2(fg6.M0(se2.V(M05) ? 2131748116 : 2131748115, null), -1, 0, new uj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new v35(this, (byte) 14));
        this.T0 = new ox8((byte) 9, activity, this);
        lk1 lk1Var = new lk1(this, activity, i, j, l9bVar.getClassGuid(), new uj1(this, (byte) 2), nvbVar);
        this.a1 = lk1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = svb.d6;
        qwb.h(i2, nvbVar, u1Var);
        u1Var.setPadding(0, 0, 0, ul.M(17.0f));
        ao aoVar = new ao(activity, false, true, true);
        this.y0 = aoVar;
        aoVar.setTypeface(ul.o());
        int i3 = svb.G6;
        qwb.U(aoVar, i3, nvbVar);
        aoVar.setTextSize(ul.M(32.0f));
        aoVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(aoVar, n0f.t(-1, 38, 49, 22, 15, 22, 0));
        ao aoVar2 = new ao(activity, true, true, true);
        this.z0 = aoVar2;
        aoVar2.setGravity(17);
        int i4 = svb.y6;
        qwb.U(aoVar2, i4, nvbVar);
        aoVar2.setTextSize(ul.M(14.0f));
        u1Var.addView(aoVar2, n0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        this.A0 = g61Var;
        g61Var.setEnabled(qh7.s1(i).n4.e3.f);
        g61Var.i(fg6.M0(2131748095, null), false, true);
        g61Var.setVisibility(8);
        g61Var.setOnClickListener(new xc1(this, l9bVar, (byte) 3));
        u1Var.addView(g61Var, n0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        qwb.h(i2, nvbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, ul.M(17.0f));
        ao aoVar3 = new ao(activity, false, true, true);
        this.E0 = aoVar3;
        aoVar3.setTypeface(ul.o());
        qwb.U(aoVar3, i3, nvbVar);
        aoVar3.setTextSize(ul.M(32.0f));
        aoVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(aoVar3, n0f.t(-1, 38, 49, 22, 15, 22, 0));
        ao aoVar4 = new ao(activity, true, true, true);
        this.F0 = aoVar4;
        aoVar4.setGravity(17);
        qwb.U(aoVar4, i4, nvbVar);
        aoVar4.setTextSize(ul.M(14.0f));
        u1Var2.addView(aoVar4, n0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        au0 au0Var = new au0((byte) 1, activity, this);
        this.K0 = au0Var;
        au0Var.setVisibility(8);
        au0Var.setText(fg6.M0(2131752927, null));
        au0Var.setLeftPadding(ul.M(36.0f));
        bu0 bu0Var = new bu0(activity, (byte) 1);
        this.O0 = bu0Var;
        bu0Var.setFocusable(false);
        qwb.X(bu0Var, i3, nvbVar);
        bu0Var.setCursorSize(ul.M(20.0f));
        bu0Var.setCursorWidth(1.5f);
        bu0Var.setBackground(null);
        bu0Var.setTextSize(1, 18.0f);
        bu0Var.setMaxLines(1);
        int M = ul.M(16.0f);
        bu0Var.setPadding(ul.M(6.0f), M, M, M);
        bu0Var.setInputType(2);
        bu0Var.setTypeface(Typeface.DEFAULT);
        qwb.C(bu0Var, svb.lg, nvbVar);
        qwb.l(bu0Var, 36, svb.mg, nvbVar);
        bu0Var.setGravity(fg6.a0 ? 5 : 3);
        bu0Var.setOnFocusChangeListener(new xt0(this, (byte) 1));
        bu0Var.addTextChangedListener(new dk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232783);
        linearLayout.addView(imageView, n0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(bu0Var, n0f.p(-1, -2, 1.0f, 119));
        au0Var.e(bu0Var);
        au0Var.addView(linearLayout, n0f.e(-1, -2, 48));
        u1Var2.addView(au0Var, n0f.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? g61Var2 = new g61(nvbVar, activity, true);
        g61Var2.setRoundRadius(24);
        this.G0 = g61Var2;
        g61Var2.setEnabled(false);
        g61Var2.i(fg6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        g61Var2.setVisibility(0);
        g61Var2.setOnClickListener(new oe(this, i, l9bVar, (byte) 1));
        g61 g61Var3 = new g61(nvbVar, activity, true);
        g61Var3.setRoundRadius(24);
        this.J0 = g61Var3;
        g61Var3.setEnabled(false);
        g61Var3.i(fg6.M0(2131748118, null), false, true);
        g61Var3.setOnClickListener(new xh(this, i, j, activity));
        linearLayout2.addView((View) g61Var2, n0f.p(-1, 48, 1.0f, 119));
        if (se2.V(M05)) {
            linearLayout2.addView(new Space(activity), n0f.p(8, 48, 0.0f, 119));
            linearLayout2.addView(g61Var3, n0f.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, n0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        bu0Var.setOnEditorActionListener(new wf(this, l9bVar, (byte) 1));
        this.f1 = new vj1(this, i, (byte) 2);
        mhc mhcVar = new mhc(l9bVar, new c(this, (byte) 24), new tj1(this), new un0(this, (byte) 22));
        this.X0 = mhcVar;
        jh2 jh2Var = new jh2((Object) this, (byte) 5);
        mhcVar.g3 = jh2Var;
        mhcVar.setLayoutManager(jh2Var);
        mhcVar.setClipToPadding(false);
        mhcVar.y1();
        mhcVar.setCaptureSectionsDecoratorAllowed(true);
        mhcVar.h3.r = false;
        v(mhcVar, new tj1(this));
        y(lk1Var, lk1Var.b, new un0((byte) 21));
        z(lk1Var.d);
        lk1Var.d.setLayoutParams(n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (t25Var != null) {
            t25Var.b(mhcVar);
        }
        LinearLayout l = gu2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        qwb.h(svb.a7, nvbVar, frameLayout);
        frameLayout.addView(l, n0f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624226, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ul.o());
        int i5 = svb.Dj;
        qwb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(fg6.M0(2131748521, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = svb.Ej;
        qwb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(fg6.M0(2131748520, null));
        textView2.setGravity(1);
        l.addView((View) imageView2, n0f.t(120, 120, 1, 0, 0, 0, 20));
        l.addView(textView, n0f.t(-2, -2, 1, 0, 0, 0, 10));
        l.addView(textView2, n0f.r(-2, -2, 1));
        addView(frameLayout, n0f.e(-1, -1, 119));
    }

    public static qy0 J(nvb nvbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j = to9.j(context, 1);
        j.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(80.0f);
        int i10 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i10, nvbVar));
        mwb M2 = qwb.M(i10);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, nvbVar);
        j.addView(imageView, n0f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        gu2.s(textView, 1, 20.0f);
        int i11 = svb.G6;
        qwb.X(textView, i11, nvbVar);
        if (z) {
            i = 2131753012;
        } else {
            i = 2131748133;
        }
        textView.setText(fg6.M0(i, null));
        j.addView(textView, n0f.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753021;
        } else {
            i2 = 2131748142;
        }
        String M0 = fg6.M0(i2, null);
        if (z) {
            i3 = 2131753020;
        } else {
            i3 = 2131748141;
        }
        j.addView(new b6(context, 2131232096, M0, fg6.M0(i3, null), nvbVar), n0f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753019;
        } else {
            i4 = 2131748140;
        }
        String M02 = fg6.M0(i4, null);
        if (z) {
            i5 = 2131753018;
        } else {
            i5 = 2131748139;
        }
        j.addView(new b6(context, 2131231821, M02, fg6.M0(i5, null), nvbVar), n0f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753017;
        } else {
            i6 = 2131748138;
        }
        String M03 = fg6.M0(i6, null);
        if (z) {
            i7 = 2131753016;
        } else {
            i7 = 2131748137;
        }
        j.addView(new b6(context, 2131231831, M03, fg6.M0(i7, null), nvbVar), n0f.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        qwb.h(svb.d7, nvbVar, view);
        j.addView(view, n0f.n(1.0f / ul.p, -1, 55, 12, 0, 12, 0));
        tm tmVar = new tm(context);
        tmVar.setGravity(17);
        tmVar.setTextSize(1, 20.0f);
        tmVar.setTypeface(ul.o());
        qwb.X(tmVar, i11, nvbVar);
        SpannableString spannableString = new SpannableString("💎");
        ro2 ro2Var = new ro2(2131231964, 0);
        ro2Var.d = false;
        ro2Var.I = 0.9f;
        ro2Var.J = 0.9f;
        ro2Var.b(tmVar.getPaint().getFontMetricsInt());
        ro2Var.H = 0.9f;
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753013;
        } else {
            i8 = 2131748134;
        }
        tmVar.setText(ul.I2(fg6.M0(i8, null), spannableString, "💎"));
        j.addView(tmVar, n0f.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        db6 db6Var = new db6(context, nvbVar);
        db6Var.setGravity(17);
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, i11, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        if (z) {
            i9 = 2131753014;
        } else {
            i9 = 2131748135;
        }
        db6Var.setText(ul.Z3(ul.U2(fg6.M0(i9, null)), new tic((byte) 8, context, z)));
        j.addView(db6Var, n0f.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        g61 i12 = pvb.i(24, nvbVar, context, true);
        i12.i(fg6.M0(2131749295, null), false, true);
        i12.setOnClickListener(new fh(h, (byte) 2));
        j.addView(i12, n0f.t(-1, 48, 55, 10, 25, 10, 14));
        h.N = j;
        return h;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        int i;
        if (u1 == null) {
            u1 = new HashMap();
        }
        int i2 = textPaint.getFontMetricsInt().bottom;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = ((i2 * i) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) u1.get(Integer.valueOf(i3));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                ro2 ro2Var = new ro2(2131231964, 0);
                ro2Var.d = false;
                ro2Var.I = f;
                ro2Var.J = f;
                ro2Var.a(svb.o6);
                ro2Var.b(textPaint.getFontMetricsInt());
                ro2Var.H = 0.9f;
                spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
            } else {
                ro2 ro2Var2 = new ro2(2131231962, 0);
                ro2Var2.d = false;
                ro2Var2.I = f;
                ro2Var2.J = f;
                ro2Var2.s = f2;
                ro2Var2.H = 0.95f;
                spannableString.setSpan(ro2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return ul.K2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, nvb nvbVar) {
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
        qy0 h = to9.h(1, nvbVar, context, false);
        LinearLayout j6 = to9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = fg6.M0(2131748105, null);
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
                M0 = fg6.M0(2131748107, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = fg6.M0(2131748106, null);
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
        er8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = svb.q7;
        } else {
            i2 = svb.l8;
        }
        qwb.X(textView, i2, null);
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
        j6.addView(textView, n0f.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        qwb.X(textView2, svb.y6, nvbVar);
        if (z) {
            textView2.setText(fg6.M0(2131748102, null));
        } else if (j8 == j2) {
            textView2.setText(fg6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(fg6.Q(j8));
        } else {
            textView2.setText(fg6.Q(j8) + " - " + fg6.Q(j5));
        }
        if (z2) {
            qwb.X(textView2, svb.q7, nvbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", fg6.M0(2131748103, null)));
        }
        j6.addView(textView2, n0f.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        er8.v(textView3, 1, 14.0f);
        qwb.X(textView3, svb.G6, nvbVar);
        textView3.setText(M0);
        j6.addView(textView3, n0f.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ul.M(28.0f);
            int M2 = ul.M(28.0f);
            int i3 = svb.Ri;
            ShapeDrawable c0 = svb.c0(M, M2, svb.w0(i3, nvbVar));
            mwb M3 = qwb.M(i3);
            frameLayout.setBackground(c0);
            qwb.j(frameLayout, c0, M3, null, nvbVar);
            if (j < j2) {
                TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                r = ijc.r(X1);
                chat = X1;
            }
            gf0 gf0Var = new gf0(context);
            gf0Var.setRoundRadius(ul.M(28.0f));
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.k(chat);
            gf0Var.g(chat, uc0Var);
            frameLayout.addView(gf0Var, n0f.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            qwb.X(textView4, svb.j5, nvbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, n0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, n0f.t(-2, 28, 1, 42, 10, 42, 0));
        }
        g61 i4 = pvb.i(24, nvbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(fg6.M0(2131748104, null), false, true);
                i4.setOnClickListener(new xc1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i4, n0f.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = j6;
                h.show();
            }
        }
        i4.i(fg6.M0(2131747506, null), false, true);
        i4.setOnClickListener(new fh(h, (byte) 3));
        j6.addView(i4, n0f.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        vl1 vl1Var;
        ArrayList arrayList;
        if (this.n1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        x8b g0 = l9b.g0(tL_payments_starsRevenueStats.revenue_graph, fg6.M0(2131748144, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (vl1Var = g0.d) != null && (arrayList = vl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((ul1) this.n1.d.d.get(0)).g = svb.Zj;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(n63.h).withEndAction(new uj1(this, (byte) 6)).start();
        }
        mhc mhcVar = this.X0;
        if (mhcVar != null) {
            mhcVar.h3.O(!z);
            if (z) {
                mhcVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && qh7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            qh7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        l9b l9bVar = this.m0;
        if (l9bVar != null) {
            Activity parentActivity = l9bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = uic.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = qh7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                    tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                    tL_payments_getStarsRevenueWithdrawalUrl.amount = this.N0;
                } else {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = qh7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new zj1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
            }
        }
    }

    public final boolean H(float f, float f2) {
        if (this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < getWidth() && f2 >= getTabsTop() && f2 < getHeight()) {
            return true;
        }
        return false;
    }

    public final void I(boolean z) {
        if (!this.c1) {
            return;
        }
        int i = this.o0;
        ou0 g = ou0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            ul.e3(new d41(this, h, (byte) 29));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = qh7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = svb.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new yj1(this, (byte) 2));
    }

    public final void K() {
        lk1 lk1Var = this.a1;
        uj1 uj1Var = lk1Var.f;
        boolean[] zArr = lk1Var.w;
        boolean a = lk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    lk1Var.n.clear();
                    lk1Var.h = "";
                } else {
                    lk1Var.r.clear();
                    lk1Var.s = "";
                }
                zArr[i] = false;
                lk1Var.c(i);
            } else {
                return;
            }
        }
        if (lk1Var.a() != a && uj1Var != null) {
            lk1Var.e();
            uj1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        mk1 mk1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        hhc hhcVar;
        long j;
        mk1 mk1Var2;
        int i5;
        int i6;
        pk1 pk1Var = this;
        mk1 mk1Var3 = pk1Var.r1;
        mk1 mk1Var4 = pk1Var.q1;
        ao aoVar = pk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = pk1Var.x0;
        ao aoVar2 = pk1Var.y0;
        mk1 mk1Var5 = pk1Var.p1;
        if (z) {
            mk1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            mk1Var5.d = j2;
            double d = j2 / 1.0E9d;
            mk1Var5.e = (long) (pk1Var.g1 * d * 100.0d);
            if (pk1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                mk1Var2 = mk1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                pk1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i5 = 6;
                pk1Var.Z0.setMaximumFractionDigits(6);
                pk1Var.Z0.setGroupingUsed(false);
            } else {
                mk1Var2 = mk1Var3;
                i5 = 6;
            }
            DecimalFormat decimalFormat2 = pk1Var.Z0;
            if (d > 1.5d) {
                i5 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i5);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + pk1Var.Z0.format(d), aoVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            aoVar2.setText(spannableStringBuilder);
            aoVar.setText("≈" + gj0.h().e(j, "USD"));
            mk1Var5.f = "USD";
            mk1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            mk1Var4.d = j3;
            pk1Var = this;
            double d2 = pk1Var.g1;
            mk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            mk1Var4.f = "USD";
            mk1 mk1Var6 = mk1Var2;
            mk1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            mk1Var6.d = j4;
            mk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            mk1Var6.f = "USD";
            pk1Var.o1 = true;
            if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            pk1Var.A0.setVisibility(i6);
        } else {
            double d3 = pk1Var.h1;
            if (d3 != 0.0d) {
                mk1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                mk1Var5.i = starsAmount3;
                mk1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                ek1 ek1Var = pk1Var.G0;
                if (aoVar2 != null && aoVar != null) {
                    mk1Var = mk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(c7b.b1(false, TextUtils.concat("XTR ", c7b.H0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    pk1Var.D0 = starsAmount3;
                    pk1Var.E0.setText(spannableStringBuilder2);
                    pk1Var.F0.setText("≈" + gj0.h().e((long) (pk1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    pk1Var.K0.setVisibility(i4);
                    if (pk1Var.M0) {
                        pk1Var.L0 = true;
                        long j5 = starsAmount3.amount;
                        pk1Var.N0 = j5;
                        String l = Long.toString(j5);
                        bu0 bu0Var = pk1Var.O0;
                        bu0Var.setText(l);
                        bu0Var.setSelection(bu0Var.getText().length());
                        i = 0;
                        pk1Var.L0 = false;
                        if (pk1Var.N0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ek1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    g61 g61Var = pk1Var.J0;
                    if (g61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        g61Var.setEnabled(z2);
                    }
                    pk1Var.B0 = i7;
                    vj1 vj1Var = pk1Var.f1;
                    ul.r(vj1Var);
                    vj1Var.run();
                } else {
                    mk1Var = mk1Var3;
                    i = 0;
                }
                mk1Var5.f = "USD";
                mk1Var4.g = true;
                mk1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = pk1Var.h1;
                mk1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                mk1Var4.f = "USD";
                mk1 mk1Var7 = mk1Var;
                mk1Var7.g = true;
                mk1Var7.i = tL_starsRevenueStatus.overall_revenue;
                mk1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                mk1Var7.f = "USD";
                pk1Var.o1 = true;
                LinearLayout linearLayout = pk1Var.I0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (ek1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = j21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    ek1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        mhc mhcVar = pk1Var.X0;
        if (mhcVar != null && (hhcVar = mhcVar.h3) != null) {
            hhcVar.O(true);
        }
    }

    public View getTransactionTabs() {
        return this.a1.d;
    }

    @Override
    public final void onAttachedToWindow() {
        t1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override
    public final void onDetachedFromWindow() {
        t1 = null;
        super.onDetachedFromWindow();
        a aVar = this.i1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.i1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.S0 = runnable;
    }

    @Override
    public final void updateColors() {
        try {
            bu0 bu0Var = this.O0;
            if (bu0Var != null) {
                bu0Var.setHandlesColor(svb.w0(svb.mg, this.n0));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
