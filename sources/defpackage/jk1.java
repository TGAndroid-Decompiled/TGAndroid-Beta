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
public final class jk1 extends mqa implements otb {
    public static jk1 t1;
    public static HashMap u1;
    public final a61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final un E0;
    public final un F0;
    public final yj1 G0;
    public final mo2[] H0;
    public final LinearLayout I0;
    public final a61 J0;
    public final ut0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final vt0 O0;
    public t31 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final xv8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final pfc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final fk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final d25 d1;
    public SpannableStringBuilder e1;
    public final pj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public a7b l1;
    public final o7b m0;
    public a7b m1;
    public final rtb n0;
    public a7b n1;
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
    public final un y0;
    public final un z0;

    public jk1(Activity activity, o7b o7bVar, int i, long j, rtb rtbVar, d25 d25Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new mo2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = of6.M0(2131748127, null);
        gk1 gk1Var = new gk1();
        gk1Var.a = false;
        gk1Var.b = "TON";
        gk1Var.h = "XTR";
        gk1Var.c = M0;
        this.p1 = gk1Var;
        String M02 = of6.M0(2131748126, null);
        gk1 gk1Var2 = new gk1();
        gk1Var2.a = false;
        gk1Var2.b = "TON";
        gk1Var2.h = "XTR";
        gk1Var2.c = M02;
        this.q1 = gk1Var2;
        String M03 = of6.M0(2131748125, null);
        gk1 gk1Var3 = new gk1();
        gk1Var3.a = false;
        gk1Var3.b = "TON";
        gk1Var3.h = "XTR";
        gk1Var3.c = M03;
        this.r1 = gk1Var3;
        this.s1 = new oj1(this, (byte) 7);
        this.d1 = d25Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = o7bVar;
        this.n0 = rtbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = yg7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        yg7.s1(i).G0().a(j, new jg2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = wtb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = yg7.s1(i).j1(j);
            TLRPC.ChatFull N0 = yg7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new sj1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = yg7.s1(i).M0(Long.valueOf(j2));
        this.s0 = ol.E2(ol.O2(of6.a0(null, null, 2131748142, 50), -1, 3, new rv0(o7bVar, activity, rtbVar, (byte) 21), rtbVar), true);
        this.t0 = ol.E2(ol.O2(of6.M0(yg7.s1(i).l4.d3.f ? 2131748148 : 2131748146, null), -1, 3, new oj1(this, (byte) 0), null), true);
        this.u0 = ol.E2(ol.O2(of6.M0(z2 ? z ? 2131748122 : 2131748124 : 2131748120, null), -1, 3, new pj1(this, z2 ? z ? 2131748121 : 2131748123 : 2131748119, (byte) 0), rtbVar), true);
        this.v0 = ol.E2(ol.O2(of6.M0(ne2.V(M05) ? 2131748115 : 2131748114, null), -1, 0, new oj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new hf9(this, (byte) 16));
        this.T0 = new xv8((byte) 8, activity, this);
        fk1 fk1Var = new fk1(this, activity, i, j, o7bVar.getClassGuid(), new oj1(this, (byte) 2), rtbVar);
        this.a1 = fk1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = wtb.d6;
        uub.h(i2, rtbVar, u1Var);
        u1Var.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar = new un(activity, false, true, true);
        this.y0 = unVar;
        unVar.setTypeface(ol.o());
        int i3 = wtb.G6;
        uub.U(unVar, i3, rtbVar);
        unVar.setTextSize(ol.M(32.0f));
        unVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(unVar, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar2 = new un(activity, true, true, true);
        this.z0 = unVar2;
        unVar2.setGravity(17);
        int i4 = wtb.y6;
        uub.U(unVar2, i4, rtbVar);
        unVar2.setTextSize(ol.M(14.0f));
        u1Var.addView(unVar2, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        this.A0 = a61Var;
        a61Var.setEnabled(yg7.s1(i).l4.d3.f);
        a61Var.i(of6.M0(2131748094, null), false, true);
        a61Var.setVisibility(8);
        a61Var.setOnClickListener(new rc1(this, o7bVar, (byte) 3));
        u1Var.addView(a61Var, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        uub.h(i2, rtbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar3 = new un(activity, false, true, true);
        this.E0 = unVar3;
        unVar3.setTypeface(ol.o());
        uub.U(unVar3, i3, rtbVar);
        unVar3.setTextSize(ol.M(32.0f));
        unVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(unVar3, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar4 = new un(activity, true, true, true);
        this.F0 = unVar4;
        unVar4.setGravity(17);
        uub.U(unVar4, i4, rtbVar);
        unVar4.setTextSize(ol.M(14.0f));
        u1Var2.addView(unVar4, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ut0 ut0Var = new ut0((byte) 1, activity, this);
        this.K0 = ut0Var;
        ut0Var.setVisibility(8);
        ut0Var.setText(of6.M0(2131752926, null));
        ut0Var.setLeftPadding(ol.M(36.0f));
        vt0 vt0Var = new vt0(activity, (byte) 1);
        this.O0 = vt0Var;
        vt0Var.setFocusable(false);
        uub.X(vt0Var, i3, rtbVar);
        vt0Var.setCursorSize(ol.M(20.0f));
        vt0Var.setCursorWidth(1.5f);
        vt0Var.setBackground(null);
        vt0Var.setTextSize(1, 18.0f);
        vt0Var.setMaxLines(1);
        int M = ol.M(16.0f);
        vt0Var.setPadding(ol.M(6.0f), M, M, M);
        vt0Var.setInputType(2);
        vt0Var.setTypeface(Typeface.DEFAULT);
        uub.C(vt0Var, wtb.lg, rtbVar);
        uub.l(vt0Var, 36, wtb.mg, rtbVar);
        vt0Var.setGravity(of6.a0 ? 5 : 3);
        vt0Var.setOnFocusChangeListener(new rt0(this, (byte) 1));
        vt0Var.addTextChangedListener(new xj1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232779);
        linearLayout.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(vt0Var, sye.p(-1, -2, 1.0f, 119));
        ut0Var.e(vt0Var);
        ut0Var.addView(linearLayout, sye.e(-1, -2, 48));
        u1Var2.addView(ut0Var, sye.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? a61Var2 = new a61(rtbVar, activity, true);
        a61Var2.setRoundRadius(24);
        this.G0 = a61Var2;
        a61Var2.setEnabled(false);
        a61Var2.i(of6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        a61Var2.setVisibility(0);
        a61Var2.setOnClickListener(new he(this, i, o7bVar, (byte) 1));
        a61 a61Var3 = new a61(rtbVar, activity, true);
        a61Var3.setRoundRadius(24);
        this.J0 = a61Var3;
        a61Var3.setEnabled(false);
        a61Var3.i(of6.M0(2131748117, null), false, true);
        a61Var3.setOnClickListener(new qh(this, i, j, activity));
        linearLayout2.addView((View) a61Var2, sye.p(-1, 48, 1.0f, 119));
        if (ne2.V(M05)) {
            linearLayout2.addView(new Space(activity), sye.p(8, 48, 0.0f, 119));
            linearLayout2.addView(a61Var3, sye.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        vt0Var.setOnEditorActionListener(new pf(this, o7bVar, (byte) 1));
        this.f1 = new pj1(this, i, (byte) 2);
        pfc pfcVar = new pfc(o7bVar, new c(this, (byte) 24), new nj1(this), new on0(this, (byte) 22));
        this.X0 = pfcVar;
        eh2 eh2Var = new eh2((Object) this, (byte) 5);
        pfcVar.f3 = eh2Var;
        pfcVar.setLayoutManager(eh2Var);
        pfcVar.setClipToPadding(false);
        pfcVar.y1();
        pfcVar.setCaptureSectionsDecoratorAllowed(true);
        pfcVar.g3.r = false;
        v(pfcVar, new nj1(this));
        y(fk1Var, fk1Var.b, new on0((byte) 21));
        z(fk1Var.d);
        fk1Var.d.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (d25Var != null) {
            d25Var.b(pfcVar);
        }
        LinearLayout m = wt2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        uub.h(wtb.a7, rtbVar, frameLayout);
        frameLayout.addView(m, sye.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624225, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        int i5 = wtb.Fj;
        uub.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(of6.M0(2131748520, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = wtb.Gj;
        uub.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(of6.M0(2131748519, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, sye.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, sye.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, sye.r(-2, -2, 1));
        addView(frameLayout, sye.e(-1, -1, 119));
    }

    public static ky0 J(rtb rtbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ol.M(80.0f);
        int i10 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i10, rtbVar));
        qub M2 = uub.M(i10);
        imageView.setBackground(K);
        uub.j(imageView, K, M2, null, rtbVar);
        j.addView(imageView, sye.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        wt2.t(textView, 1, 20.0f);
        int i11 = wtb.G6;
        uub.X(textView, i11, rtbVar);
        if (z) {
            i = 2131753011;
        } else {
            i = 2131748132;
        }
        textView.setText(of6.M0(i, null));
        j.addView(textView, sye.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753020;
        } else {
            i2 = 2131748141;
        }
        String M0 = of6.M0(i2, null);
        if (z) {
            i3 = 2131753019;
        } else {
            i3 = 2131748140;
        }
        j.addView(new b6(context, 2131232096, M0, of6.M0(i3, null), rtbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753018;
        } else {
            i4 = 2131748139;
        }
        String M02 = of6.M0(i4, null);
        if (z) {
            i5 = 2131753017;
        } else {
            i5 = 2131748138;
        }
        j.addView(new b6(context, 2131231821, M02, of6.M0(i5, null), rtbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753016;
        } else {
            i6 = 2131748137;
        }
        String M03 = of6.M0(i6, null);
        if (z) {
            i7 = 2131753015;
        } else {
            i7 = 2131748136;
        }
        j.addView(new b6(context, 2131231831, M03, of6.M0(i7, null), rtbVar), sye.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        uub.h(wtb.d7, rtbVar, view);
        j.addView(view, sye.n(1.0f / ol.p, -1, 55, 12, 0, 12, 0));
        nm nmVar = new nm(context);
        nmVar.setGravity(17);
        nmVar.setTextSize(1, 20.0f);
        nmVar.setTypeface(ol.o());
        uub.X(nmVar, i11, rtbVar);
        SpannableString spannableString = new SpannableString("💎");
        mo2 mo2Var = new mo2(2131231964, 0);
        mo2Var.d = false;
        mo2Var.I = 0.9f;
        mo2Var.J = 0.9f;
        mo2Var.b(nmVar.getPaint().getFontMetricsInt());
        mo2Var.H = 0.9f;
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753012;
        } else {
            i8 = 2131748133;
        }
        nmVar.setText(ol.H2(of6.M0(i8, null), spannableString, "💎"));
        j.addView(nmVar, sye.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        ma6 ma6Var = new ma6(context, rtbVar);
        ma6Var.setGravity(17);
        ma6Var.setTextSize(1, 14.0f);
        uub.X(ma6Var, i11, rtbVar);
        uub.G(ma6Var, wtb.Xc, rtbVar);
        if (z) {
            i9 = 2131753013;
        } else {
            i9 = 2131748134;
        }
        ma6Var.setText(ol.Y3(ol.T2(of6.M0(i9, null)), new wgc((byte) 8, context, z)));
        j.addView(ma6Var, sye.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        a61 i12 = ttb.i(24, rtbVar, context, true);
        i12.i(of6.M0(2131749294, null), false, true);
        i12.setOnClickListener(new yg(h, (byte) 2));
        j.addView(i12, sye.t(-1, 48, 55, 10, 25, 10, 14));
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
                mo2 mo2Var = new mo2(2131231964, 0);
                mo2Var.d = false;
                mo2Var.I = f;
                mo2Var.J = f;
                mo2Var.a(wtb.o6);
                mo2Var.b(textPaint.getFontMetricsInt());
                mo2Var.H = 0.9f;
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
            } else {
                mo2 mo2Var2 = new mo2(2131231962, 0);
                mo2Var2.d = false;
                mo2Var2.I = f;
                mo2Var2.J = f;
                mo2Var2.s = f2;
                mo2Var2.H = 0.95f;
                spannableString.setSpan(mo2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return ol.J2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, rtb rtbVar) {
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
        ky0 h = cn9.h(1, rtbVar, context, false);
        LinearLayout j6 = cn9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = of6.M0(2131748104, null);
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
                M0 = of6.M0(2131748106, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = of6.M0(2131748105, null);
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
        np8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = wtb.q7;
        } else {
            i2 = wtb.l8;
        }
        uub.X(textView, i2, null);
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
        j6.addView(textView, sye.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        uub.X(textView2, wtb.y6, rtbVar);
        if (z) {
            textView2.setText(of6.M0(2131748101, null));
        } else if (j8 == j2) {
            textView2.setText(of6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(of6.Q(j8));
        } else {
            textView2.setText(of6.Q(j8) + " - " + of6.Q(j5));
        }
        if (z2) {
            uub.X(textView2, wtb.q7, rtbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", of6.M0(2131748102, null)));
        }
        j6.addView(textView2, sye.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        np8.v(textView3, 1, 14.0f);
        uub.X(textView3, wtb.G6, rtbVar);
        textView3.setText(M0);
        j6.addView(textView3, sye.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ol.M(28.0f);
            int M2 = ol.M(28.0f);
            int i3 = wtb.Ti;
            ShapeDrawable c0 = wtb.c0(M, M2, wtb.v0(i3, rtbVar));
            qub M3 = uub.M(i3);
            frameLayout.setBackground(c0);
            uub.j(frameLayout, c0, M3, null, rtbVar);
            if (j < j2) {
                TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
                r = lhc.r(X1);
                chat = X1;
            }
            af0 af0Var = new af0(context);
            af0Var.setRoundRadius(ol.M(28.0f));
            oc0 oc0Var = new oc0((rtb) null);
            oc0Var.k(chat);
            af0Var.g(chat, oc0Var);
            frameLayout.addView(af0Var, sye.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            uub.X(textView4, wtb.j5, rtbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, sye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, sye.t(-2, 28, 1, 42, 10, 42, 0));
        }
        a61 i4 = ttb.i(24, rtbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(of6.M0(2131748103, null), false, true);
                i4.setOnClickListener(new rc1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i4, sye.t(-1, 48, 55, 18, 30, 18, 14));
                h.N = j6;
                h.show();
            }
        }
        i4.i(of6.M0(2131747545, null), false, true);
        i4.setOnClickListener(new yg(h, (byte) 3));
        j6.addView(i4, sye.t(-1, 48, 55, 18, 30, 18, 14));
        h.N = j6;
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
        a7b g0 = o7b.g0(tL_payments_starsRevenueStats.revenue_graph, of6.M0(2131748143, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((ol1) this.n1.d.d.get(0)).g = wtb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(j63.h).withEndAction(new oj1(this, (byte) 6)).start();
        }
        pfc pfcVar = this.X0;
        if (pfcVar != null) {
            pfcVar.g3.O(!z);
            if (z) {
                pfcVar.z0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && yg7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            yg7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        o7b o7bVar = this.m0;
        if (o7bVar != null) {
            Activity parentActivity = o7bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = xgc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(i).j1(j);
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
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(i).j1(j);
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
        iu0 g = iu0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            ol.d3(new x31(this, h, (byte) 29));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = yg7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = wtb.I.o();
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
        kfc kfcVar;
        long j;
        gk1 gk1Var2;
        int i5;
        int i6;
        jk1 jk1Var = this;
        gk1 gk1Var3 = jk1Var.r1;
        gk1 gk1Var4 = jk1Var.q1;
        un unVar = jk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = jk1Var.x0;
        un unVar2 = jk1Var.y0;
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
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + jk1Var.Z0.format(d), unVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            unVar2.setText(spannableStringBuilder);
            unVar.setText("≈" + aj0.h().e(j, "USD"));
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
                if (unVar2 != null && unVar != null) {
                    gk1Var = gk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(e5b.b1(false, TextUtils.concat("XTR ", e5b.H0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    jk1Var.D0 = starsAmount3;
                    jk1Var.E0.setText(spannableStringBuilder2);
                    jk1Var.F0.setText("≈" + aj0.h().e((long) (jk1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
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
                        vt0 vt0Var = jk1Var.O0;
                        vt0Var.setText(l);
                        vt0Var.setSelection(vt0Var.getText().length());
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
                    a61 a61Var = jk1Var.J0;
                    if (a61Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        a61Var.setEnabled(z2);
                    }
                    jk1Var.B0 = i7;
                    pj1 pj1Var = jk1Var.f1;
                    ol.r(pj1Var);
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
                        boolean z4 = d21.a;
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
        pfc pfcVar = jk1Var.X0;
        if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
            kfcVar.O(true);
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
            vt0 vt0Var = this.O0;
            if (vt0Var != null) {
                vt0Var.setHandlesColor(wtb.v0(wtb.mg, this.n0));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
