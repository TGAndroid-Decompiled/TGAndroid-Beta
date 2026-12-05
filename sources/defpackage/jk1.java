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
public final class jk1 extends tra implements evb {
    public static jk1 t1;
    public static HashMap u1;
    public final b61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final vn E0;
    public final vn F0;
    public final yj1 G0;
    public final no2[] H0;
    public final LinearLayout I0;
    public final b61 J0;
    public final vt0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final wt0 O0;
    public u31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final fx8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final fhc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final fk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final n25 d1;
    public SpannableStringBuilder e1;
    public final pj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public o8b l1;
    public final c9b m0;
    public o8b m1;
    public final hvb n0;
    public o8b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final gk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final gk1 q1;
    public int r0;
    public final gk1 r1;
    public final SpannableStringBuilder s0;
    public final oj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final vn y0;
    public final vn z0;

    public jk1(Activity activity, c9b c9bVar, int i, long j, hvb hvbVar, n25 n25Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new no2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = ag6.M0(2131748127, null);
        gk1 gk1Var = new gk1();
        gk1Var.a = false;
        gk1Var.b = "TON";
        gk1Var.h = "XTR";
        gk1Var.c = M0;
        this.p1 = gk1Var;
        String M02 = ag6.M0(2131748126, null);
        gk1 gk1Var2 = new gk1();
        gk1Var2.a = false;
        gk1Var2.b = "TON";
        gk1Var2.h = "XTR";
        gk1Var2.c = M02;
        this.q1 = gk1Var2;
        String M03 = ag6.M0(2131748125, null);
        gk1 gk1Var3 = new gk1();
        gk1Var3.a = false;
        gk1Var3.b = "TON";
        gk1Var3.h = "XTR";
        gk1Var3.c = M03;
        this.r1 = gk1Var3;
        this.s1 = new oj1(this, (byte) 7);
        this.d1 = n25Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = c9bVar;
        this.n0 = hvbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = kh7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        kh7.s1(i).G0().a(j, new jg2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = lvb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = kh7.s1(i).j1(j);
            TLRPC.ChatFull N0 = kh7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sj1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = kh7.s1(i).M0(Long.valueOf(j2));
        this.s0 = pl.F2(pl.P2(ag6.a0(null, null, 2131748142, 50), -1, 3, new sv0(c9bVar, activity, hvbVar, (byte) 21), hvbVar), true);
        this.t0 = pl.F2(pl.P2(ag6.M0(kh7.s1(i).n4.e3.f ? 2131748148 : 2131748146, null), -1, 3, new oj1(this, (byte) 0), null), true);
        this.u0 = pl.F2(pl.P2(ag6.M0(z2 ? z ? 2131748122 : 2131748124 : 2131748120, null), -1, 3, new pj1(this, z2 ? z ? 2131748121 : 2131748123 : 2131748119, (byte) 0), hvbVar), true);
        this.v0 = pl.F2(pl.P2(ag6.M0(ne2.V(M05) ? 2131748115 : 2131748114, null), -1, 0, new oj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new ng9(this, (byte) 17));
        this.T0 = new fx8((byte) 8, activity, this);
        fk1 fk1Var = new fk1(this, activity, i, j, c9bVar.getClassGuid(), new oj1(this, (byte) 2), hvbVar);
        this.a1 = fk1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = lvb.d6;
        jwb.h(i2, hvbVar, u1Var);
        u1Var.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar = new vn(activity, false, true, true);
        this.y0 = vnVar;
        vnVar.setTypeface(pl.o());
        int i3 = lvb.G6;
        jwb.U(vnVar, i3, hvbVar);
        vnVar.setTextSize(pl.M(32.0f));
        vnVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(vnVar, j0f.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar2 = new vn(activity, true, true, true);
        this.z0 = vnVar2;
        vnVar2.setGravity(17);
        int i4 = lvb.y6;
        jwb.U(vnVar2, i4, hvbVar);
        vnVar2.setTextSize(pl.M(14.0f));
        u1Var.addView(vnVar2, j0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        this.A0 = b61Var;
        b61Var.setEnabled(kh7.s1(i).n4.e3.f);
        b61Var.i(ag6.M0(2131748094, null), false, true);
        b61Var.setVisibility(8);
        b61Var.setOnClickListener(new sc1(this, c9bVar, (byte) 3));
        u1Var.addView(b61Var, j0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        jwb.h(i2, hvbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar3 = new vn(activity, false, true, true);
        this.E0 = vnVar3;
        vnVar3.setTypeface(pl.o());
        jwb.U(vnVar3, i3, hvbVar);
        vnVar3.setTextSize(pl.M(32.0f));
        vnVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(vnVar3, j0f.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar4 = new vn(activity, true, true, true);
        this.F0 = vnVar4;
        vnVar4.setGravity(17);
        jwb.U(vnVar4, i4, hvbVar);
        vnVar4.setTextSize(pl.M(14.0f));
        u1Var2.addView(vnVar4, j0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        vt0 vt0Var = new vt0((byte) 1, activity, this);
        this.K0 = vt0Var;
        vt0Var.setVisibility(8);
        vt0Var.setText(ag6.M0(2131752926, null));
        vt0Var.setLeftPadding(pl.M(36.0f));
        wt0 wt0Var = new wt0(activity, (byte) 1);
        this.O0 = wt0Var;
        wt0Var.setFocusable(false);
        jwb.X(wt0Var, i3, hvbVar);
        wt0Var.setCursorSize(pl.M(20.0f));
        wt0Var.setCursorWidth(1.5f);
        wt0Var.setBackground(null);
        wt0Var.setTextSize(1, 18.0f);
        wt0Var.setMaxLines(1);
        int M = pl.M(16.0f);
        wt0Var.setPadding(pl.M(6.0f), M, M, M);
        wt0Var.setInputType(2);
        wt0Var.setTypeface(Typeface.DEFAULT);
        jwb.C(wt0Var, lvb.lg, hvbVar);
        jwb.l(wt0Var, 36, lvb.mg, hvbVar);
        wt0Var.setGravity(ag6.a0 ? 5 : 3);
        wt0Var.setOnFocusChangeListener(new st0(this, (byte) 1));
        wt0Var.addTextChangedListener(new xj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232783);
        linearLayout.addView(imageView, j0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(wt0Var, j0f.p(-1, -2, 1.0f, 119));
        vt0Var.e(wt0Var);
        vt0Var.addView(linearLayout, j0f.e(-1, -2, 48));
        u1Var2.addView(vt0Var, j0f.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? b61Var2 = new b61(hvbVar, activity, true);
        b61Var2.setRoundRadius(24);
        this.G0 = b61Var2;
        b61Var2.setEnabled(false);
        b61Var2.i(ag6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        b61Var2.setVisibility(0);
        b61Var2.setOnClickListener(new ie(this, i, c9bVar, (byte) 1));
        b61 b61Var3 = new b61(hvbVar, activity, true);
        b61Var3.setRoundRadius(24);
        this.J0 = b61Var3;
        b61Var3.setEnabled(false);
        b61Var3.i(ag6.M0(2131748117, null), false, true);
        b61Var3.setOnClickListener(new rh(this, i, j, activity));
        linearLayout2.addView((View) b61Var2, j0f.p(-1, 48, 1.0f, 119));
        if (ne2.V(M05)) {
            linearLayout2.addView(new Space(activity), j0f.p(8, 48, 0.0f, 119));
            linearLayout2.addView(b61Var3, j0f.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, j0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wt0Var.setOnEditorActionListener(new qf(this, c9bVar, (byte) 1));
        this.f1 = new pj1(this, i, (byte) 2);
        fhc fhcVar = new fhc(c9bVar, new c(this, (byte) 24), new nj1(this), new pn0(this, (byte) 22));
        this.X0 = fhcVar;
        eh2 eh2Var = new eh2((Object) this, (byte) 5);
        fhcVar.f3 = eh2Var;
        fhcVar.setLayoutManager(eh2Var);
        fhcVar.setClipToPadding(false);
        fhcVar.x1();
        fhcVar.setCaptureSectionsDecoratorAllowed(true);
        fhcVar.g3.r = false;
        v(fhcVar, new nj1(this));
        y(fk1Var, fk1Var.b, new pn0((byte) 21));
        z(fk1Var.d);
        fk1Var.d.setLayoutParams(j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (n25Var != null) {
            n25Var.b(fhcVar);
        }
        LinearLayout l = tg4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        jwb.h(lvb.a7, hvbVar, frameLayout);
        frameLayout.addView(l, j0f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624225, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        int i5 = lvb.Fj;
        jwb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(ag6.M0(2131748520, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = lvb.Gj;
        jwb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(ag6.M0(2131748519, null));
        textView2.setGravity(1);
        l.addView((View) imageView2, j0f.t(120, 120, 1, 0, 0, 0, 20));
        l.addView(textView, j0f.t(-2, -2, 1, 0, 0, 0, 10));
        l.addView(textView2, j0f.r(-2, -2, 1));
        addView(frameLayout, j0f.e(-1, -1, 119));
    }

    public static ly0 J(hvb hvbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i10 = io9.i(context, 1);
        i10.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(80.0f);
        int i11 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.v0(i11, hvbVar));
        fwb M2 = jwb.M(i11);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, hvbVar);
        i10.addView(imageView, j0f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        zt2.s(textView, 1, 20.0f);
        int i12 = lvb.G6;
        jwb.X(textView, i12, hvbVar);
        if (z) {
            i = 2131753011;
        } else {
            i = 2131748132;
        }
        textView.setText(ag6.M0(i, null));
        i10.addView(textView, j0f.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753020;
        } else {
            i2 = 2131748141;
        }
        String M0 = ag6.M0(i2, null);
        if (z) {
            i3 = 2131753019;
        } else {
            i3 = 2131748140;
        }
        i10.addView(new b6(context, 2131232096, M0, ag6.M0(i3, null), hvbVar), j0f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753018;
        } else {
            i4 = 2131748139;
        }
        String M02 = ag6.M0(i4, null);
        if (z) {
            i5 = 2131753017;
        } else {
            i5 = 2131748138;
        }
        i10.addView(new b6(context, 2131231821, M02, ag6.M0(i5, null), hvbVar), j0f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753016;
        } else {
            i6 = 2131748137;
        }
        String M03 = ag6.M0(i6, null);
        if (z) {
            i7 = 2131753015;
        } else {
            i7 = 2131748136;
        }
        i10.addView(new b6(context, 2131231831, M03, ag6.M0(i7, null), hvbVar), j0f.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        jwb.h(lvb.d7, hvbVar, view);
        i10.addView(view, j0f.n(1.0f / pl.p, -1, 55, 12, 0, 12, 0));
        om omVar = new om(context);
        omVar.setGravity(17);
        omVar.setTextSize(1, 20.0f);
        omVar.setTypeface(pl.o());
        jwb.X(omVar, i12, hvbVar);
        SpannableString spannableString = new SpannableString("💎");
        no2 no2Var = new no2(2131231964, 0);
        no2Var.d = false;
        no2Var.I = 0.9f;
        no2Var.J = 0.9f;
        no2Var.b(omVar.getPaint().getFontMetricsInt());
        no2Var.H = 0.9f;
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753012;
        } else {
            i8 = 2131748133;
        }
        omVar.setText(pl.I2(ag6.M0(i8, null), spannableString, "💎"));
        i10.addView(omVar, j0f.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        ya6 ya6Var = new ya6(context, hvbVar);
        ya6Var.setGravity(17);
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, i12, hvbVar);
        jwb.G(ya6Var, lvb.Xc, hvbVar);
        if (z) {
            i9 = 2131753013;
        } else {
            i9 = 2131748134;
        }
        ya6Var.setText(pl.Z3(pl.U2(ag6.M0(i9, null)), new mic((byte) 8, context, z)));
        i10.addView(ya6Var, j0f.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        b61 i13 = wub.i(24, hvbVar, context, true);
        i13.i(ag6.M0(2131749294, null), false, true);
        i13.setOnClickListener(new zg(h, (byte) 2));
        i10.addView(i13, j0f.t(-1, 48, 55, 10, 25, 10, 14));
        h.N = i10;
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
                no2 no2Var = new no2(2131231964, 0);
                no2Var.d = false;
                no2Var.I = f;
                no2Var.J = f;
                no2Var.a(lvb.o6);
                no2Var.b(textPaint.getFontMetricsInt());
                no2Var.H = 0.9f;
                spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
            } else {
                no2 no2Var2 = new no2(2131231962, 0);
                no2Var2.d = false;
                no2Var2.I = f;
                no2Var2.J = f;
                no2Var2.s = f2;
                no2Var2.H = 0.95f;
                spannableString.setSpan(no2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return pl.K2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, hvb hvbVar) {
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
        ly0 h = io9.h(1, hvbVar, context, false);
        LinearLayout i3 = io9.i(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = ag6.M0(2131748104, null);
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
                M0 = ag6.M0(2131748106, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = ag6.M0(2131748105, null);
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
        long j6 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        xq8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = lvb.q7;
        } else {
            i2 = lvb.l8;
        }
        jwb.X(textView, i2, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (c < 0) {
            str = "-";
        } else {
            str = "+";
        }
        spannableStringBuilder.append((CharSequence) str);
        long j7 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j6) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        i3.addView(textView, j0f.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        jwb.X(textView2, lvb.y6, hvbVar);
        if (z) {
            textView2.setText(ag6.M0(2131748101, null));
        } else if (j7 == j2) {
            textView2.setText(ag6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(ag6.Q(j7));
        } else {
            textView2.setText(ag6.Q(j7) + " - " + ag6.Q(j5));
        }
        if (z2) {
            jwb.X(textView2, lvb.q7, hvbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", ag6.M0(2131748102, null)));
        }
        i3.addView(textView2, j0f.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        xq8.v(textView3, 1, 14.0f);
        jwb.X(textView3, lvb.G6, hvbVar);
        textView3.setText(M0);
        i3.addView(textView3, j0f.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pl.M(28.0f);
            int M2 = pl.M(28.0f);
            int i4 = lvb.Ti;
            ShapeDrawable c0 = lvb.c0(M, M2, lvb.v0(i4, hvbVar));
            fwb M3 = jwb.M(i4);
            frameLayout.setBackground(c0);
            jwb.j(frameLayout, c0, M3, null, hvbVar);
            if (j < j2) {
                TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                r = bjc.r(X1);
                chat = X1;
            }
            bf0 bf0Var = new bf0(context);
            bf0Var.setRoundRadius(pl.M(28.0f));
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.k(chat);
            bf0Var.g(chat, pc0Var);
            frameLayout.addView(bf0Var, j0f.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            jwb.X(textView4, lvb.j5, hvbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, j0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            i3.addView(frameLayout, j0f.t(-2, 28, 1, 42, 10, 42, 0));
        }
        b61 i5 = wub.i(24, hvbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i5.i(ag6.M0(2131748103, null), false, true);
                i5.setOnClickListener(new sc1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                i3.addView(i5, j0f.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = i3;
                h.show();
            }
        }
        i5.i(ag6.M0(2131747505, null), false, true);
        i5.setOnClickListener(new zg(h, (byte) 3));
        i3.addView(i5, j0f.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = i3;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        pl1 pl1Var;
        ArrayList arrayList;
        if (this.n1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        o8b g0 = c9b.g0(tL_payments_starsRevenueStats.revenue_graph, ag6.M0(2131748143, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((ol1) this.n1.d.d.get(0)).g = lvb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(j63.h).withEndAction(new oj1(this, (byte) 6)).start();
        }
        fhc fhcVar = this.X0;
        if (fhcVar != null) {
            fhcVar.g3.O(!z);
            if (z) {
                fhcVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && kh7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            kh7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        c9b c9bVar = this.m0;
        if (c9bVar != null) {
            Activity parentActivity = c9bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = nic.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = kh7.s1(i).j1(j);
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
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = kh7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new tj1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        ju0 g = ju0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            pl.e3(new y31(this, h, (byte) 29));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = kh7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = lvb.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sj1(this, (byte) 2));
    }

    public final void K() {
        fk1 fk1Var = this.a1;
        oj1 oj1Var = fk1Var.f;
        boolean[] zArr = fk1Var.w;
        boolean a = fk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    fk1Var.n.clear();
                    fk1Var.h = "";
                } else {
                    fk1Var.r.clear();
                    fk1Var.s = "";
                }
                zArr[i] = false;
                fk1Var.c(i);
            } else {
                return;
            }
        }
        if (fk1Var.a() != a && oj1Var != null) {
            fk1Var.e();
            oj1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        gk1 gk1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        ahc ahcVar;
        long j;
        gk1 gk1Var2;
        int i5;
        int i6;
        jk1 jk1Var = this;
        gk1 gk1Var3 = jk1Var.r1;
        gk1 gk1Var4 = jk1Var.q1;
        vn vnVar = jk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = jk1Var.x0;
        vn vnVar2 = jk1Var.y0;
        gk1 gk1Var5 = jk1Var.p1;
        if (z) {
            gk1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            gk1Var5.d = j2;
            double d = j2 / 1.0E9d;
            gk1Var5.e = (long) (jk1Var.g1 * d * 100.0d);
            if (jk1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                gk1Var2 = gk1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                jk1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i5 = 6;
                jk1Var.Z0.setMaximumFractionDigits(6);
                jk1Var.Z0.setGroupingUsed(false);
            } else {
                gk1Var2 = gk1Var3;
                i5 = 6;
            }
            DecimalFormat decimalFormat2 = jk1Var.Z0;
            if (d > 1.5d) {
                i5 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i5);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + jk1Var.Z0.format(d), vnVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            vnVar2.setText(spannableStringBuilder);
            vnVar.setText("≈" + bj0.h().e(j, "USD"));
            gk1Var5.f = "USD";
            gk1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            gk1Var4.d = j3;
            jk1Var = this;
            double d2 = jk1Var.g1;
            gk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            gk1Var4.f = "USD";
            gk1 gk1Var6 = gk1Var2;
            gk1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            gk1Var6.d = j4;
            gk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            gk1Var6.f = "USD";
            jk1Var.o1 = true;
            if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            jk1Var.A0.setVisibility(i6);
        } else {
            double d3 = jk1Var.h1;
            if (d3 != 0.0d) {
                gk1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                gk1Var5.i = starsAmount3;
                gk1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                yj1 yj1Var = jk1Var.G0;
                if (vnVar2 != null && vnVar != null) {
                    gk1Var = gk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(t6b.b1(false, TextUtils.concat("XTR ", t6b.H0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    jk1Var.D0 = starsAmount3;
                    jk1Var.E0.setText(spannableStringBuilder2);
                    jk1Var.F0.setText("≈" + bj0.h().e((long) (jk1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    jk1Var.K0.setVisibility(i4);
                    if (jk1Var.M0) {
                        jk1Var.L0 = true;
                        long j5 = starsAmount3.amount;
                        jk1Var.N0 = j5;
                        String l = Long.toString(j5);
                        wt0 wt0Var = jk1Var.O0;
                        wt0Var.setText(l);
                        wt0Var.setSelection(wt0Var.getText().length());
                        i = 0;
                        jk1Var.L0 = false;
                        if (jk1Var.N0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        yj1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    b61 b61Var = jk1Var.J0;
                    if (b61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        b61Var.setEnabled(z2);
                    }
                    jk1Var.B0 = i7;
                    pj1 pj1Var = jk1Var.f1;
                    pl.r(pj1Var);
                    pj1Var.run();
                } else {
                    gk1Var = gk1Var3;
                    i = 0;
                }
                gk1Var5.f = "USD";
                gk1Var4.g = true;
                gk1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = jk1Var.h1;
                gk1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                gk1Var4.f = "USD";
                gk1 gk1Var7 = gk1Var;
                gk1Var7.g = true;
                gk1Var7.i = tL_starsRevenueStatus.overall_revenue;
                gk1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                gk1Var7.f = "USD";
                jk1Var.o1 = true;
                LinearLayout linearLayout = jk1Var.I0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (yj1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = e21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    yj1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        fhc fhcVar = jk1Var.X0;
        if (fhcVar != null && (ahcVar = fhcVar.g3) != null) {
            ahcVar.O(true);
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
            wt0 wt0Var = this.O0;
            if (wt0Var != null) {
                wt0Var.setHandlesColor(lvb.v0(lvb.mg, this.n0));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
