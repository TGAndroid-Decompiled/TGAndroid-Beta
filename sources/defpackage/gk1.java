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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gk1 extends ona implements tue {
    public static gk1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final xo B0;
    public final xo C0;
    public final k61 D0;
    public int E0;
    public final t1 F0;
    public xxc G0;
    public final xo H0;
    public final xo I0;
    public final wj1 J0;
    public final fn2[] K0;
    public final LinearLayout L0;
    public final k61 M0;
    public final du0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final yc R0;
    public c41 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final ti8 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final pgf a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final dk1 d1;
    public final boolean e1;
    public final boolean f1;
    public final j35 g1;
    public SpannableStringBuilder h1;
    public final nj1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public g4b o1;
    public final t4b p0;
    public g4b p1;
    public final wue q0;
    public g4b q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final ek1 s1;
    public osd t0;
    public final ek1 t1;
    public int u0;
    public final ek1 u1;
    public final SpannableStringBuilder v0;
    public final mj1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public gk1(Activity activity, t4b t4bVar, int i, long j, wue wueVar, j35 j35Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = zbi.b(0L);
        this.K0 = new fn2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = rf6.M0(2131747985, null);
        ek1 ek1Var = new ek1();
        ek1Var.a = false;
        ek1Var.b = "TON";
        ek1Var.h = "XTR";
        ek1Var.c = M0;
        this.s1 = ek1Var;
        String M02 = rf6.M0(2131747984, null);
        ek1 ek1Var2 = new ek1();
        ek1Var2.a = false;
        ek1Var2.b = "TON";
        ek1Var2.h = "XTR";
        ek1Var2.c = M02;
        this.t1 = ek1Var2;
        String M03 = rf6.M0(2131747983, null);
        ek1 ek1Var3 = new ek1();
        ek1Var3.a = false;
        ek1Var3.b = "TON";
        ek1Var3.h = "XTR";
        ek1Var3.c = M03;
        this.u1 = ek1Var3;
        this.v1 = new mj1(this, (byte) 3);
        this.g1 = j35Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = t4bVar;
        this.q0 = wueVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        gg7.w1(i).I0().j(j, new af2(this, (byte) 14));
        I(false);
        if (z) {
            ?? tLMethod = new TLMethod();
            tLMethod.dark = ave.I.o();
            tLMethod.ton = true;
            tLMethod.peer = gg7.w1(i).n1(j);
            lqb P0 = gg7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qj1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        iqb O02 = gg7.w1(i).O0(Long.valueOf(j2));
        this.v0 = pm.I2(pm.S2(rf6.a0(null, null, 2131748000, 50), -1, 3, new zv0(t4bVar, activity, wueVar, (byte) 21), wueVar), true);
        this.w0 = pm.I2(pm.S2(rf6.M0(gg7.w1(i).r4.l3.f ? 2131748006 : 2131748004, null), -1, 3, new mj1(this, (byte) 0), null), true);
        this.x0 = pm.I2(pm.S2(rf6.M0(z2 ? z ? 2131747980 : 2131747982 : 2131747978, null), -1, 3, new nj1(this, z2 ? z ? 2131747979 : 2131747981 : 2131747977, (byte) 0), wueVar), true);
        this.y0 = pm.I2(pm.S2(rf6.M0(gd2.V(O02) ? 2131747973 : 2131747972, null), -1, 0, new mj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new tm6(this, (byte) 15));
        this.W0 = new ti8((byte) 12, activity, this);
        dk1 dk1Var = new dk1(this, activity, i, j, t4bVar.getClassGuid(), new mj1(this, (byte) 2), wueVar);
        this.d1 = dk1Var;
        t1 t1Var = new t1((byte) 4, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = ave.X5;
        bwe.h(i2, wueVar, t1Var);
        t1Var.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar = new xo(activity, false, true, true);
        this.B0 = xoVar;
        xoVar.setTypeface(pm.o());
        int i3 = ave.A6;
        bwe.U(xoVar, i3, wueVar);
        xoVar.setTextSize(pm.M(32.0f));
        xoVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(xoVar, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar2 = new xo(activity, true, true, true);
        this.C0 = xoVar2;
        xoVar2.setGravity(17);
        int i4 = ave.s6;
        bwe.U(xoVar2, i4, wueVar);
        xoVar2.setTextSize(pm.M(14.0f));
        t1Var.addView(xoVar2, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        k61 k61Var = new k61(wueVar, activity, true);
        k61Var.setRoundRadius(24);
        this.D0 = k61Var;
        k61Var.setEnabled(gg7.w1(i).r4.l3.f);
        k61Var.i(rf6.M0(2131747952, null), false, true);
        k61Var.setVisibility(8);
        k61Var.setOnClickListener(new sc1(this, t4bVar, (byte) 3));
        t1Var.addView(k61Var, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 5, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        bwe.h(i2, wueVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar3 = new xo(activity, false, true, true);
        this.H0 = xoVar3;
        xoVar3.setTypeface(pm.o());
        bwe.U(xoVar3, i3, wueVar);
        xoVar3.setTextSize(pm.M(32.0f));
        xoVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(xoVar3, g2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar4 = new xo(activity, true, true, true);
        this.I0 = xoVar4;
        xoVar4.setGravity(17);
        bwe.U(xoVar4, i4, wueVar);
        xoVar4.setTextSize(pm.M(14.0f));
        t1Var2.addView(xoVar4, g2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        du0 du0Var = new du0((byte) 1, activity, this);
        this.N0 = du0Var;
        du0Var.setVisibility(8);
        du0Var.setText(rf6.M0(2131752896, null));
        du0Var.setLeftPadding(pm.M(36.0f));
        yc ycVar = new yc(activity, (byte) 2);
        this.R0 = ycVar;
        ycVar.setFocusable(false);
        bwe.X(ycVar, i3, wueVar);
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setBackground(null);
        ycVar.setTextSize(1, 18.0f);
        ycVar.setMaxLines(1);
        int M = pm.M(16.0f);
        ycVar.setPadding(pm.M(6.0f), M, M, M);
        ycVar.setInputType(2);
        ycVar.setTypeface(Typeface.DEFAULT);
        bwe.C(ycVar, ave.fg, wueVar);
        bwe.l(ycVar, 36, ave.gg, wueVar);
        ycVar.setGravity(rf6.a0 ? 5 : 3);
        ycVar.setOnFocusChangeListener(new au0(this, (byte) 1));
        ycVar.addTextChangedListener(new u(this, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232791);
        linearLayout.addView(imageView, g2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(ycVar, g2i.p(-1, -2, 1.0f, 119));
        du0Var.e(ycVar);
        du0Var.addView(linearLayout, g2i.e(-1, -2, 48));
        t1Var2.addView(du0Var, g2i.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? k61Var2 = new k61(wueVar, activity, true);
        k61Var2.setRoundRadius(24);
        this.J0 = k61Var2;
        k61Var2.setEnabled(false);
        k61Var2.i(rf6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        k61Var2.setVisibility(0);
        k61Var2.setOnClickListener(new ag(this, i, t4bVar, (byte) 1));
        k61 k61Var3 = new k61(wueVar, activity, true);
        k61Var3.setRoundRadius(24);
        this.M0 = k61Var3;
        k61Var3.setEnabled(false);
        k61Var3.i(rf6.M0(2131747975, null), false, true);
        k61Var3.setOnClickListener(new zi(this, i, j, activity));
        linearLayout2.addView((View) k61Var2, g2i.p(-1, 48, 1.0f, 119));
        if (gd2.V(O02)) {
            linearLayout2.addView(new Space(activity), g2i.p(8, 48, 0.0f, 119));
            linearLayout2.addView(k61Var3, g2i.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, g2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        ycVar.setOnEditorActionListener(new bh(this, t4bVar, (byte) 1));
        this.i1 = new nj1(this, i, (byte) 2);
        pgf pgfVar = new pgf(t4bVar, new d(this, (byte) 24), new uj1(this), new jn0(this, (byte) 23));
        this.a1 = pgfVar;
        wf2 wf2Var = new wf2((Object) this, (byte) 5);
        pgfVar.i3 = wf2Var;
        pgfVar.setLayoutManager(wf2Var);
        pgfVar.setClipToPadding(false);
        pgfVar.z1();
        pgfVar.setCaptureSectionsDecoratorAllowed(true);
        pgfVar.j3.r = false;
        v(pgfVar, new uj1(this));
        y(dk1Var, dk1Var.b, new jn0((byte) 24));
        z(dk1Var.d);
        dk1Var.d.setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (j35Var != null) {
            j35Var.b(pgfVar);
        }
        LinearLayout n = of4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        bwe.h(ave.U6, wueVar, frameLayout);
        frameLayout.addView(n, g2i.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624240, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i5 = ave.xj;
        bwe.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(rf6.M0(2131748413, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = ave.yj;
        bwe.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(rf6.M0(2131748412, null));
        textView2.setGravity(1);
        n.addView((View) imageView2, g2i.t(120, 120, 1, 0, 0, 0, 20));
        n.addView(textView, g2i.t(-2, -2, 1, 0, 0, 0, 10));
        n.addView(textView2, g2i.r(-2, -2, 1));
        addView(frameLayout, g2i.e(-1, -1, 119));
    }

    public static sy0 J(wue wueVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        sy0 g = dd8.g(1, wueVar, context, false);
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231622);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i10 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i10, wueVar));
        xve M2 = bwe.M(i10);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, wueVar);
        j.addView(imageView, g2i.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        os2.t(textView, 1, 20.0f);
        int i11 = ave.A6;
        bwe.X(textView, i11, wueVar);
        if (z) {
            i = 2131752981;
        } else {
            i = 2131747990;
        }
        textView.setText(rf6.M0(i, null));
        j.addView(textView, g2i.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131752990;
        } else {
            i2 = 2131747999;
        }
        String M0 = rf6.M0(i2, null);
        if (z) {
            i3 = 2131752989;
        } else {
            i3 = 2131747998;
        }
        j.addView(new c6(context, 2131232103, M0, rf6.M0(i3, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131752988;
        } else {
            i4 = 2131747997;
        }
        String M02 = rf6.M0(i4, null);
        if (z) {
            i5 = 2131752987;
        } else {
            i5 = 2131747996;
        }
        j.addView(new c6(context, 2131231827, M02, rf6.M0(i5, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131752986;
        } else {
            i6 = 2131747995;
        }
        String M03 = rf6.M0(i6, null);
        if (z) {
            i7 = 2131752985;
        } else {
            i7 = 2131747994;
        }
        j.addView(new c6(context, 2131231837, M03, rf6.M0(i7, null), wueVar), g2i.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        bwe.h(ave.X6, wueVar, view);
        j.addView(view, g2i.n(1.0f / pm.p, -1, 55, 12, 0, 12, 0));
        on onVar = new on(context);
        onVar.setGravity(17);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        bwe.X(onVar, i11, wueVar);
        SpannableString spannableString = new SpannableString("💎");
        fn2 fn2Var = new fn2(2131231971, 0);
        fn2Var.d = false;
        fn2Var.L = 0.9f;
        fn2Var.M = 0.9f;
        fn2Var.b(onVar.getPaint().getFontMetricsInt());
        fn2Var.K = 0.9f;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131752982;
        } else {
            i8 = 2131747991;
        }
        onVar.setText(pm.L2(rf6.M0(i8, null), spannableString, "💎"));
        j.addView(onVar, g2i.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        aa6 aa6Var = new aa6(context, wueVar);
        aa6Var.setGravity(17);
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, i11, wueVar);
        bwe.G(aa6Var, ave.Rc, wueVar);
        if (z) {
            i9 = 2131752983;
        } else {
            i9 = 2131747992;
        }
        aa6Var.setText(pm.d4(pm.X2(rf6.M0(i9, null)), new yhf(context, z, (byte) 8)));
        j.addView(aa6Var, g2i.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        k61 i12 = loa.i(24, wueVar, context, true);
        i12.i(rf6.M0(2131749190, null), false, true);
        i12.setOnClickListener(new mi(g, (byte) 2));
        j.addView(i12, g2i.t(-1, 48, 55, 10, 25, 10, 14));
        g.Q = j;
        return g;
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
                fn2 fn2Var = new fn2(2131231971, 0);
                fn2Var.d = false;
                fn2Var.L = f;
                fn2Var.M = f;
                fn2Var.a(ave.i6);
                fn2Var.b(textPaint.getFontMetricsInt());
                fn2Var.K = 0.9f;
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
            } else {
                fn2 fn2Var2 = new fn2(2131231969, 0);
                fn2Var2.d = false;
                fn2Var2.L = f;
                fn2Var2.M = f;
                fn2Var2.s = f2;
                fn2Var2.K = 0.95f;
                spannableString.setSpan(fn2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return pm.N2(charSequence, spannableString, "TON");
    }

    public final void E(rrd rrdVar) {
        boolean z;
        FrameLayout frameLayout;
        ll1 ll1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = rrdVar.usd_rate;
        g4b n0 = t4b.n0(rrdVar.revenue_graph, rf6.M0(2131748001, null), 2, false);
        this.q1 = n0;
        if (n0 != null && (ll1Var = n0.d) != null && (arrayList = ll1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((kl1) this.q1.d.d.get(0)).g = ave.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, rrdVar.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(t43.h).withEndAction(new mj1(this, (byte) 5)).start();
        }
        pgf pgfVar = this.a1;
        if (pgfVar != null) {
            pgfVar.j3.O(!z);
            if (z) {
                pgfVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && gg7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            gg7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod<?> tLMethod;
        t4b t4bVar = this.p0;
        if (t4bVar != null) {
            Activity parentActivity = t4bVar.getParentActivity();
            int i = this.r0;
            s8d f = zhf.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.ton = false;
                    tLMethod2.peer = gg7.w1(i).n1(j);
                    t0c t0cVar2 = t0cVar;
                    if (t0cVar == null) {
                        t0cVar2 = new TLObject();
                    }
                    tLMethod2.password = t0cVar2;
                    tLMethod2.flags |= 2;
                    tLMethod2.amount = this.Q0;
                    tLMethod = tLMethod2;
                } else {
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.ton = true;
                    tLMethod3.peer = gg7.w1(i).n1(j);
                    t0c t0cVar3 = t0cVar;
                    if (t0cVar == null) {
                        t0cVar3 = new TLObject();
                    }
                    tLMethod3.password = t0cVar3;
                    tLMethod = tLMethod3;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new tj1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        qu0 g = qu0.g(i);
        long j = this.s0;
        rrd h = g.h(j, z);
        if (h != null) {
            pm.h3(new xi1(this, h, (byte) 2));
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(i).n1(j);
        tLMethod.dark = ave.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qj1(this, (byte) 2));
    }

    public final void K() {
        dk1 dk1Var = this.d1;
        mj1 mj1Var = dk1Var.h;
        boolean[] zArr = dk1Var.x;
        boolean a = dk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    dk1Var.r.clear();
                    dk1Var.n = "";
                } else {
                    dk1Var.s.clear();
                    dk1Var.w = "";
                }
                zArr[i] = false;
                dk1Var.c(i);
            }
        }
        if (dk1Var.a() != a && mj1Var != null) {
            dk1Var.e();
            mj1Var.run();
        }
    }

    public final void M(boolean z, eyc eycVar) {
        ek1 ek1Var;
        int i;
        xxc xxcVar;
        xxc xxcVar2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        kgf kgfVar;
        long j;
        ek1 ek1Var2;
        int i5;
        int i6;
        gk1 gk1Var = this;
        ek1 ek1Var3 = gk1Var.u1;
        ek1 ek1Var4 = gk1Var.t1;
        xo xoVar = gk1Var.C0;
        RelativeSizeSpan relativeSizeSpan = gk1Var.A0;
        xo xoVar2 = gk1Var.B0;
        ek1 ek1Var5 = gk1Var.s1;
        if (z) {
            if (gk1Var.e1) {
                ek1Var5.a = true;
                long j2 = eycVar.available_balance.amount;
                ek1Var5.d = j2;
                double d = j2 / 1.0E9d;
                ek1Var5.e = (long) (gk1Var.j1 * d * 100.0d);
                if (gk1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    ek1Var2 = ek1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    gk1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    gk1Var.c1.setMaximumFractionDigits(6);
                    gk1Var.c1.setGroupingUsed(false);
                } else {
                    ek1Var2 = ek1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = gk1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + gk1Var.c1.format(d), xoVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                xoVar2.setText(spannableStringBuilder);
                xoVar.setText("≈" + wj0.h().e(j, "USD"));
                ek1Var5.f = "USD";
                ek1Var4.a = true;
                long j3 = eycVar.current_balance.amount;
                ek1Var4.d = j3;
                gk1Var = this;
                double d2 = gk1Var.j1;
                ek1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                ek1Var4.f = "USD";
                ek1 ek1Var6 = ek1Var2;
                ek1Var6.a = true;
                long j4 = eycVar.overall_revenue.amount;
                ek1Var6.d = j4;
                ek1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                ek1Var6.f = "USD";
                gk1Var.r1 = true;
                if (eycVar.available_balance.amount > 0 && eycVar.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                gk1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = gk1Var.k1;
            if (d3 != 0.0d) {
                ek1Var5.g = true;
                xxc xxcVar3 = eycVar.available_balance;
                ek1Var5.i = xxcVar3;
                ek1Var5.j = (long) (xxcVar3.amount * d3 * 100.0d);
                int i7 = eycVar.next_withdrawal_at;
                wj1 wj1Var = gk1Var.J0;
                if (xoVar2 != null && xoVar != null) {
                    ek1Var = ek1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n2b.j1(false, TextUtils.concat("XTR ", n2b.P0(xxcVar3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    gk1Var.G0 = xxcVar3;
                    gk1Var.H0.setText(spannableStringBuilder2);
                    gk1Var.I0.setText("≈" + wj0.h().e((long) (gk1Var.k1 * xxcVar3.amount * 100.0d), "USD"));
                    if (xxcVar3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    gk1Var.N0.setVisibility(i4);
                    if (gk1Var.P0) {
                        gk1Var.O0 = true;
                        long j5 = xxcVar3.amount;
                        gk1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        yc ycVar = gk1Var.R0;
                        ycVar.setText(l);
                        ycVar.setSelection(ycVar.getText().length());
                        i = 0;
                        gk1Var.O0 = false;
                        if (gk1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wj1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    k61 k61Var = gk1Var.M0;
                    if (k61Var != null) {
                        if (xxcVar3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        k61Var.setEnabled(z2);
                    }
                    gk1Var.E0 = i7;
                    nj1 nj1Var = gk1Var.i1;
                    pm.r(nj1Var);
                    nj1Var.run();
                } else {
                    ek1Var = ek1Var3;
                    i = 0;
                }
                ek1Var5.f = "USD";
                ek1Var4.g = true;
                ek1Var4.i = eycVar.current_balance;
                double d4 = gk1Var.k1;
                ek1Var4.j = (long) (xxcVar.amount * d4 * 100.0d);
                ek1Var4.f = "USD";
                ek1 ek1Var7 = ek1Var;
                ek1Var7.g = true;
                ek1Var7.i = eycVar.overall_revenue;
                ek1Var7.j = (long) (xxcVar2.amount * d4 * 100.0d);
                ek1Var7.f = "USD";
                gk1Var.r1 = true;
                LinearLayout linearLayout = gk1Var.L0;
                if (linearLayout != null) {
                    if (eycVar.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (wj1Var != null) {
                    if (eycVar.available_balance.amount <= 0) {
                        boolean z4 = n21.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    wj1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        pgf pgfVar = gk1Var.a1;
        if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
            kgfVar.O(true);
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
            yc ycVar = this.R0;
            if (ycVar != null) {
                ycVar.setHandlesColor(ave.u0(ave.gg, this.q0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
