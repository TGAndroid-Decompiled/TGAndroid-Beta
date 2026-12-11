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
public final class sk1 extends vsa implements bwb {
    public static sk1 t1;
    public static HashMap u1;
    public final l61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final io E0;
    public final io F0;
    public final hk1 G0;
    public final wo2[] H0;
    public final LinearLayout I0;
    public final l61 J0;
    public final fu0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final gu0 O0;
    public e41 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final ly8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final whc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final ok1 a1;
    public final boolean b1;
    public final boolean c1;
    public final y35 d1;
    public SpannableStringBuilder e1;
    public final xj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public o9b l1;
    public final cab m0;
    public o9b m1;
    public final ewb n0;
    public o9b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final pk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final pk1 q1;
    public int r0;
    public final pk1 r1;
    public final SpannableStringBuilder s0;
    public final wj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final io y0;
    public final io z0;

    public sk1(Activity activity, cab cabVar, int i, long j, ewb ewbVar, y35 y35Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new wo2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = jh6.M0(2131748111, null);
        pk1 pk1Var = new pk1();
        pk1Var.a = false;
        pk1Var.b = "TON";
        pk1Var.h = "XTR";
        pk1Var.c = M0;
        this.p1 = pk1Var;
        String M02 = jh6.M0(2131748110, null);
        pk1 pk1Var2 = new pk1();
        pk1Var2.a = false;
        pk1Var2.b = "TON";
        pk1Var2.h = "XTR";
        pk1Var2.c = M02;
        this.q1 = pk1Var2;
        String M03 = jh6.M0(2131748109, null);
        pk1 pk1Var3 = new pk1();
        pk1Var3.a = false;
        pk1Var3.b = "TON";
        pk1Var3.h = "XTR";
        pk1Var3.c = M03;
        this.r1 = pk1Var3;
        this.s1 = new wj1(this, (byte) 7);
        this.d1 = y35Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = cabVar;
        this.n0 = ewbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = li7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        li7.s1(i).G0().a(j, new rg2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = jwb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = li7.s1(i).j1(j);
            TLRPC.ChatFull N0 = li7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ak1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = li7.s1(i).M0(Long.valueOf(j2));
        this.s0 = am.G2(am.Q2(jh6.a0(null, null, 2131748126, 50), -1, 3, new xw0(cabVar, activity, ewbVar, (byte) 20), ewbVar), true);
        this.t0 = am.G2(am.Q2(jh6.M0(li7.s1(i).n4.d3.f ? 2131748132 : 2131748130, null), -1, 3, new wj1(this, (byte) 0), null), true);
        this.u0 = am.G2(am.Q2(jh6.M0(z2 ? z ? 2131748106 : 2131748108 : 2131748104, null), -1, 3, new xj1(this, z2 ? z ? 2131748105 : 2131748107 : 2131748103, (byte) 0), ewbVar), true);
        this.v0 = am.G2(am.Q2(jh6.M0(ve2.V(M05) ? 2131748099 : 2131748098, null), -1, 0, new wj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new no6(this));
        this.T0 = new ly8((byte) 9, activity, this);
        ok1 ok1Var = new ok1(this, activity, i, j, cabVar.getClassGuid(), new wj1(this, (byte) 2), ewbVar);
        this.a1 = ok1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = jwb.d6;
        hxb.h(i2, ewbVar, u1Var);
        u1Var.setPadding(0, 0, 0, am.M(17.0f));
        io ioVar = new io(activity, false, true, true);
        this.y0 = ioVar;
        ioVar.setTypeface(am.o());
        int i3 = jwb.G6;
        hxb.U(ioVar, i3, ewbVar);
        ioVar.setTextSize(am.M(32.0f));
        ioVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(ioVar, b1f.t(-1, 38, 49, 22, 15, 22, 0));
        io ioVar2 = new io(activity, true, true, true);
        this.z0 = ioVar2;
        ioVar2.setGravity(17);
        int i4 = jwb.y6;
        hxb.U(ioVar2, i4, ewbVar);
        ioVar2.setTextSize(am.M(14.0f));
        u1Var.addView(ioVar2, b1f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.setRoundRadius(24);
        this.A0 = l61Var;
        l61Var.setEnabled(li7.s1(i).n4.d3.f);
        l61Var.i(jh6.M0(2131748078, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new cd1(this, cabVar, (byte) 3));
        u1Var.addView(l61Var, b1f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        hxb.h(i2, ewbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, am.M(17.0f));
        io ioVar3 = new io(activity, false, true, true);
        this.E0 = ioVar3;
        ioVar3.setTypeface(am.o());
        hxb.U(ioVar3, i3, ewbVar);
        ioVar3.setTextSize(am.M(32.0f));
        ioVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(ioVar3, b1f.t(-1, 38, 49, 22, 15, 22, 0));
        io ioVar4 = new io(activity, true, true, true);
        this.F0 = ioVar4;
        ioVar4.setGravity(17);
        hxb.U(ioVar4, i4, ewbVar);
        ioVar4.setTextSize(am.M(14.0f));
        u1Var2.addView(ioVar4, b1f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        fu0 fu0Var = new fu0((byte) 1, activity, this);
        this.K0 = fu0Var;
        fu0Var.setVisibility(8);
        fu0Var.setText(jh6.M0(2131752928, null));
        fu0Var.setLeftPadding(am.M(36.0f));
        gu0 gu0Var = new gu0(activity, (byte) 1);
        this.O0 = gu0Var;
        gu0Var.setFocusable(false);
        hxb.X(gu0Var, i3, ewbVar);
        gu0Var.setCursorSize(am.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        gu0Var.setBackground(null);
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setMaxLines(1);
        int M = am.M(16.0f);
        gu0Var.setPadding(am.M(6.0f), M, M, M);
        gu0Var.setInputType(2);
        gu0Var.setTypeface(Typeface.DEFAULT);
        hxb.C(gu0Var, jwb.lg, ewbVar);
        hxb.l(gu0Var, 36, jwb.mg, ewbVar);
        gu0Var.setGravity(jh6.a0 ? 5 : 3);
        gu0Var.setOnFocusChangeListener(new cu0(this, (byte) 1));
        gu0Var.addTextChangedListener(new gk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232786);
        linearLayout.addView(imageView, b1f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(gu0Var, b1f.p(-1, -2, 1.0f, 119));
        fu0Var.e(gu0Var);
        fu0Var.addView(linearLayout, b1f.e(-1, -2, 48));
        u1Var2.addView(fu0Var, b1f.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? l61Var2 = new l61(ewbVar, activity, true);
        l61Var2.setRoundRadius(24);
        this.G0 = l61Var2;
        l61Var2.setEnabled(false);
        l61Var2.i(jh6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        l61Var2.setVisibility(0);
        l61Var2.setOnClickListener(new te(this, i, cabVar, (byte) 1));
        l61 l61Var3 = new l61(ewbVar, activity, true);
        l61Var3.setRoundRadius(24);
        this.J0 = l61Var3;
        l61Var3.setEnabled(false);
        l61Var3.i(jh6.M0(2131748101, null), false, true);
        l61Var3.setOnClickListener(new ci(this, i, j, activity));
        linearLayout2.addView((View) l61Var2, b1f.p(-1, 48, 1.0f, 119));
        if (ve2.V(M05)) {
            linearLayout2.addView(new Space(activity), b1f.p(8, 48, 0.0f, 119));
            linearLayout2.addView(l61Var3, b1f.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, b1f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        gu0Var.setOnEditorActionListener(new bg(this, cabVar, (byte) 1));
        this.f1 = new xj1(this, i, (byte) 2);
        whc whcVar = new whc(cabVar, new c(this, (byte) 24), new vj1(this), new ao0(this, (byte) 22));
        this.X0 = whcVar;
        mh2 mh2Var = new mh2((Object) this, (byte) 5);
        whcVar.g3 = mh2Var;
        whcVar.setLayoutManager(mh2Var);
        whcVar.setClipToPadding(false);
        whcVar.y1();
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        whcVar.h3.r = false;
        v(whcVar, new vj1(this));
        y(ok1Var, ok1Var.b, new ao0((byte) 21));
        z(ok1Var.d);
        ok1Var.d.setLayoutParams(b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (y35Var != null) {
            y35Var.b(whcVar);
        }
        LinearLayout l = ku2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        hxb.h(jwb.a7, ewbVar, frameLayout);
        frameLayout.addView(l, b1f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624226, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        int i5 = jwb.Dj;
        hxb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(jh6.M0(2131748504, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = jwb.Ej;
        hxb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(jh6.M0(2131748503, null));
        textView2.setGravity(1);
        l.addView((View) imageView2, b1f.t(120, 120, 1, 0, 0, 0, 20));
        l.addView(textView, b1f.t(-2, -2, 1, 0, 0, 0, 10));
        l.addView(textView2, b1f.r(-2, -2, 1));
        addView(frameLayout, b1f.e(-1, -1, 119));
    }

    public static vy0 J(ewb ewbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = am.M(80.0f);
        int i10 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i10, ewbVar));
        dxb M2 = hxb.M(i10);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, ewbVar);
        j.addView(imageView, b1f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ku2.s(textView, 1, 20.0f);
        int i11 = jwb.G6;
        hxb.X(textView, i11, ewbVar);
        if (z) {
            i = 2131753013;
        } else {
            i = 2131748116;
        }
        textView.setText(jh6.M0(i, null));
        j.addView(textView, b1f.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753022;
        } else {
            i2 = 2131748125;
        }
        String M0 = jh6.M0(i2, null);
        if (z) {
            i3 = 2131753021;
        } else {
            i3 = 2131748124;
        }
        j.addView(new b6(context, 2131232098, M0, jh6.M0(i3, null), ewbVar), b1f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753020;
        } else {
            i4 = 2131748123;
        }
        String M02 = jh6.M0(i4, null);
        if (z) {
            i5 = 2131753019;
        } else {
            i5 = 2131748122;
        }
        j.addView(new b6(context, 2131231822, M02, jh6.M0(i5, null), ewbVar), b1f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753018;
        } else {
            i6 = 2131748121;
        }
        String M03 = jh6.M0(i6, null);
        if (z) {
            i7 = 2131753017;
        } else {
            i7 = 2131748120;
        }
        j.addView(new b6(context, 2131231832, M03, jh6.M0(i7, null), ewbVar), b1f.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        hxb.h(jwb.d7, ewbVar, view);
        j.addView(view, b1f.n(1.0f / am.p, -1, 55, 12, 0, 12, 0));
        zm zmVar = new zm(context);
        zmVar.setGravity(17);
        zmVar.setTextSize(1, 20.0f);
        zmVar.setTypeface(am.o());
        hxb.X(zmVar, i11, ewbVar);
        SpannableString spannableString = new SpannableString("💎");
        wo2 wo2Var = new wo2(2131231966, 0);
        wo2Var.d = false;
        wo2Var.I = 0.9f;
        wo2Var.J = 0.9f;
        wo2Var.b(zmVar.getPaint().getFontMetricsInt());
        wo2Var.H = 0.9f;
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753014;
        } else {
            i8 = 2131748117;
        }
        zmVar.setText(am.J2(jh6.M0(i8, null), spannableString, "💎"));
        j.addView(zmVar, b1f.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        hc6 hc6Var = new hc6(context, ewbVar);
        hc6Var.setGravity(17);
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, i11, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        if (z) {
            i9 = 2131753015;
        } else {
            i9 = 2131748118;
        }
        hc6Var.setText(am.a4(am.V2(jh6.M0(i9, null)), new cjc((byte) 8, context, z)));
        j.addView(hc6Var, b1f.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        l61 i12 = gwb.i(24, ewbVar, context, true);
        i12.i(jh6.M0(2131749278, null), false, true);
        i12.setOnClickListener(new kh(h, (byte) 2));
        j.addView(i12, b1f.t(-1, 48, 55, 10, 25, 10, 14));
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
                wo2 wo2Var = new wo2(2131231966, 0);
                wo2Var.d = false;
                wo2Var.I = f;
                wo2Var.J = f;
                wo2Var.a(jwb.o6);
                wo2Var.b(textPaint.getFontMetricsInt());
                wo2Var.H = 0.9f;
                spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
            } else {
                wo2 wo2Var2 = new wo2(2131231964, 0);
                wo2Var2.d = false;
                wo2Var2.I = f;
                wo2Var2.J = f;
                wo2Var2.s = f2;
                wo2Var2.H = 0.95f;
                spannableString.setSpan(wo2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return am.L2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, ewb ewbVar) {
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
        vy0 h = gp9.h(1, ewbVar, context, false);
        LinearLayout j6 = gp9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = jh6.M0(2131748088, null);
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
                M0 = jh6.M0(2131748090, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = jh6.M0(2131748089, null);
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
        zr8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = jwb.q7;
        } else {
            i2 = jwb.l8;
        }
        hxb.X(textView, i2, null);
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
        j6.addView(textView, b1f.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        hxb.X(textView2, jwb.y6, ewbVar);
        if (z) {
            textView2.setText(jh6.M0(2131748085, null));
        } else if (j8 == j2) {
            textView2.setText(jh6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(jh6.Q(j8));
        } else {
            textView2.setText(jh6.Q(j8) + " - " + jh6.Q(j5));
        }
        if (z2) {
            hxb.X(textView2, jwb.q7, ewbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", jh6.M0(2131748086, null)));
        }
        j6.addView(textView2, b1f.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        zr8.v(textView3, 1, 14.0f);
        hxb.X(textView3, jwb.G6, ewbVar);
        textView3.setText(M0);
        j6.addView(textView3, b1f.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = am.M(28.0f);
            int M2 = am.M(28.0f);
            int i3 = jwb.Ri;
            ShapeDrawable c0 = jwb.c0(M, M2, jwb.w0(i3, ewbVar));
            dxb M3 = hxb.M(i3);
            frameLayout.setBackground(c0);
            hxb.j(frameLayout, c0, M3, null, ewbVar);
            if (j < j2) {
                TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                r = rjc.r(X1);
                chat = X1;
            }
            lf0 lf0Var = new lf0(context);
            lf0Var.setRoundRadius(am.M(28.0f));
            zc0 zc0Var = new zc0((ewb) null);
            zc0Var.k(chat);
            lf0Var.g(chat, zc0Var);
            frameLayout.addView(lf0Var, b1f.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            hxb.X(textView4, jwb.j5, ewbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, b1f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, b1f.t(-2, 28, 1, 42, 10, 42, 0));
        }
        l61 i4 = gwb.i(24, ewbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(jh6.M0(2131748087, null), false, true);
                i4.setOnClickListener(new cd1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i4, b1f.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = j6;
                h.show();
            }
        }
        i4.i(jh6.M0(2131747489, null), false, true);
        i4.setOnClickListener(new kh(h, (byte) 3));
        j6.addView(i4, b1f.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        xl1 xl1Var;
        ArrayList arrayList;
        if (this.n1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        o9b h0 = cab.h0(tL_payments_starsRevenueStats.revenue_graph, jh6.M0(2131748127, null), 2, false);
        this.n1 = h0;
        if (h0 != null && (xl1Var = h0.d) != null && (arrayList = xl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((wl1) this.n1.d.d.get(0)).g = jwb.Zj;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(r63.h).withEndAction(new wj1(this, (byte) 6)).start();
        }
        whc whcVar = this.X0;
        if (whcVar != null) {
            whcVar.h3.O(!z);
            if (z) {
                whcVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && li7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            li7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        cab cabVar = this.m0;
        if (cabVar != null) {
            Activity parentActivity = cabVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = djc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = li7.s1(i).j1(j);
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
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = li7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new bk1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        tu0 g = tu0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            am.f3(new ek1(this, h, (byte) 0));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = li7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = jwb.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ak1(this, (byte) 2));
    }

    public final void K() {
        ok1 ok1Var = this.a1;
        wj1 wj1Var = ok1Var.h;
        boolean[] zArr = ok1Var.x;
        boolean a = ok1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    ok1Var.r.clear();
                    ok1Var.n = "";
                } else {
                    ok1Var.s.clear();
                    ok1Var.w = "";
                }
                zArr[i] = false;
                ok1Var.c(i);
            }
        }
        if (ok1Var.a() != a && wj1Var != null) {
            ok1Var.e();
            wj1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        pk1 pk1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        rhc rhcVar;
        long j;
        pk1 pk1Var2;
        int i5;
        int i6;
        sk1 sk1Var = this;
        pk1 pk1Var3 = sk1Var.r1;
        pk1 pk1Var4 = sk1Var.q1;
        io ioVar = sk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = sk1Var.x0;
        io ioVar2 = sk1Var.y0;
        pk1 pk1Var5 = sk1Var.p1;
        if (z) {
            if (sk1Var.b1) {
                pk1Var5.a = true;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                pk1Var5.d = j2;
                double d = j2 / 1.0E9d;
                pk1Var5.e = (long) (sk1Var.g1 * d * 100.0d);
                if (sk1Var.Z0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    pk1Var2 = pk1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    sk1Var.Z0 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    sk1Var.Z0.setMaximumFractionDigits(6);
                    sk1Var.Z0.setGroupingUsed(false);
                } else {
                    pk1Var2 = pk1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = sk1Var.Z0;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + sk1Var.Z0.format(d), ioVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                ioVar2.setText(spannableStringBuilder);
                ioVar.setText("≈" + mj0.h().e(j, "USD"));
                pk1Var5.f = "USD";
                pk1Var4.a = true;
                long j3 = tL_starsRevenueStatus.current_balance.amount;
                pk1Var4.d = j3;
                sk1Var = this;
                double d2 = sk1Var.g1;
                pk1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                pk1Var4.f = "USD";
                pk1 pk1Var6 = pk1Var2;
                pk1Var6.a = true;
                long j4 = tL_starsRevenueStatus.overall_revenue.amount;
                pk1Var6.d = j4;
                pk1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                pk1Var6.f = "USD";
                sk1Var.o1 = true;
                if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                sk1Var.A0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = sk1Var.h1;
            if (d3 != 0.0d) {
                pk1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                pk1Var5.i = starsAmount3;
                pk1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                hk1 hk1Var = sk1Var.G0;
                if (ioVar2 != null && ioVar != null) {
                    pk1Var = pk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(t7b.c1(false, TextUtils.concat("XTR ", t7b.I0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    sk1Var.D0 = starsAmount3;
                    sk1Var.E0.setText(spannableStringBuilder2);
                    sk1Var.F0.setText("≈" + mj0.h().e((long) (sk1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    sk1Var.K0.setVisibility(i4);
                    if (sk1Var.M0) {
                        sk1Var.L0 = true;
                        long j5 = starsAmount3.amount;
                        sk1Var.N0 = j5;
                        String l = Long.toString(j5);
                        gu0 gu0Var = sk1Var.O0;
                        gu0Var.setText(l);
                        gu0Var.setSelection(gu0Var.getText().length());
                        i = 0;
                        sk1Var.L0 = false;
                        if (sk1Var.N0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hk1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    l61 l61Var = sk1Var.J0;
                    if (l61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        l61Var.setEnabled(z2);
                    }
                    sk1Var.B0 = i7;
                    xj1 xj1Var = sk1Var.f1;
                    am.r(xj1Var);
                    xj1Var.run();
                } else {
                    pk1Var = pk1Var3;
                    i = 0;
                }
                pk1Var5.f = "USD";
                pk1Var4.g = true;
                pk1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = sk1Var.h1;
                pk1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                pk1Var4.f = "USD";
                pk1 pk1Var7 = pk1Var;
                pk1Var7.g = true;
                pk1Var7.i = tL_starsRevenueStatus.overall_revenue;
                pk1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                pk1Var7.f = "USD";
                sk1Var.o1 = true;
                LinearLayout linearLayout = sk1Var.I0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (hk1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = o21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    hk1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        whc whcVar = sk1Var.X0;
        if (whcVar != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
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
            gu0 gu0Var = this.O0;
            if (gu0Var != null) {
                gu0Var.setHandlesColor(jwb.w0(jwb.mg, this.n0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
