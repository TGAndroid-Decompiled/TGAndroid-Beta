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
public final class kj1 extends ina implements hqb {
    public static kj1 t1;
    public static HashMap u1;
    public final d51 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final hn E0;
    public final hn F0;
    public final zi1 G0;
    public final fn2[] H0;
    public final LinearLayout I0;
    public final d51 J0;
    public final ws0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final xs0 O0;
    public w21 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final vs8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final hcc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final gj1 a1;
    public final boolean b1;
    public final boolean c1;
    public final sz4 d1;
    public SpannableStringBuilder e1;
    public final qi1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public w3b l1;
    public final k4b m0;
    public w3b m1;
    public final kqb n0;
    public w3b n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final hj1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final hj1 q1;
    public int r0;
    public final hj1 r1;
    public final SpannableStringBuilder s0;
    public final pi1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final hn y0;
    public final hn z0;

    public kj1(Activity activity, k4b k4bVar, int i, long j, kqb kqbVar, sz4 sz4Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new fn2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = sc6.M0(2131748130, null);
        hj1 hj1Var = new hj1();
        hj1Var.a = false;
        hj1Var.b = "TON";
        hj1Var.h = "XTR";
        hj1Var.c = M0;
        this.p1 = hj1Var;
        String M02 = sc6.M0(2131748129, null);
        hj1 hj1Var2 = new hj1();
        hj1Var2.a = false;
        hj1Var2.b = "TON";
        hj1Var2.h = "XTR";
        hj1Var2.c = M02;
        this.q1 = hj1Var2;
        String M03 = sc6.M0(2131748128, null);
        hj1 hj1Var3 = new hj1();
        hj1Var3.a = false;
        hj1Var3.b = "TON";
        hj1Var3.h = "XTR";
        hj1Var3.c = M03;
        this.r1 = hj1Var3;
        this.s1 = new pi1(this, (byte) 7);
        this.d1 = sz4Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = k4bVar;
        this.n0 = kqbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = ce7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        ce7.s1(i).G0().a(j, new cf2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = pqb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = ce7.s1(i).j1(j);
            TLRPC.ChatFull N0 = ce7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ti1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = ce7.s1(i).M0(Long.valueOf(j2));
        this.s0 = gl.E2(gl.O2(sc6.a0(null, null, 2131748145, 50), -1, 3, new tu0(k4bVar, activity, kqbVar, (byte) 21), kqbVar), true);
        this.t0 = gl.E2(gl.O2(sc6.M0(ce7.s1(i).l4.b3.f ? 2131748151 : 2131748149, null), -1, 3, new pi1(this, (byte) 0), null), true);
        this.u0 = gl.E2(gl.O2(sc6.M0(z2 ? z ? 2131748125 : 2131748127 : 2131748123, null), -1, 3, new qi1(this, z2 ? z ? 2131748124 : 2131748126 : 2131748122, (byte) 0), kqbVar), true);
        this.v0 = gl.E2(gl.O2(sc6.M0(fd2.V(M05) ? 2131748118 : 2131748117, null), -1, 0, new pi1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new wj6(this, (byte) 16));
        this.T0 = new vs8((byte) 8, activity, this);
        gj1 gj1Var = new gj1(this, activity, i, j, k4bVar.getClassGuid(), new pi1(this, (byte) 2), kqbVar);
        this.a1 = gj1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = pqb.d6;
        nrb.h(i2, kqbVar, u1Var);
        u1Var.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar = new hn(activity, false, true, true);
        this.y0 = hnVar;
        hnVar.setTypeface(gl.o());
        int i3 = pqb.G6;
        nrb.U(hnVar, i3, kqbVar);
        hnVar.setTextSize(gl.M(32.0f));
        hnVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(hnVar, que.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar2 = new hn(activity, true, true, true);
        this.z0 = hnVar2;
        hnVar2.setGravity(17);
        int i4 = pqb.y6;
        nrb.U(hnVar2, i4, kqbVar);
        hnVar2.setTextSize(gl.M(14.0f));
        u1Var.addView(hnVar2, que.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        this.A0 = d51Var;
        d51Var.setEnabled(ce7.s1(i).l4.b3.f);
        d51Var.i(sc6.M0(2131748097, null), false, true);
        d51Var.setVisibility(8);
        d51Var.setOnClickListener(new ub1(this, k4bVar, (byte) 3));
        u1Var.addView(d51Var, que.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        nrb.h(i2, kqbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar3 = new hn(activity, false, true, true);
        this.E0 = hnVar3;
        hnVar3.setTypeface(gl.o());
        nrb.U(hnVar3, i3, kqbVar);
        hnVar3.setTextSize(gl.M(32.0f));
        hnVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(hnVar3, que.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar4 = new hn(activity, true, true, true);
        this.F0 = hnVar4;
        hnVar4.setGravity(17);
        nrb.U(hnVar4, i4, kqbVar);
        hnVar4.setTextSize(gl.M(14.0f));
        u1Var2.addView(hnVar4, que.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ws0 ws0Var = new ws0((byte) 1, activity, this);
        this.K0 = ws0Var;
        ws0Var.setVisibility(8);
        ws0Var.setText(sc6.M0(2131752926, null));
        ws0Var.setLeftPadding(gl.M(36.0f));
        xs0 xs0Var = new xs0(activity, (byte) 1);
        this.O0 = xs0Var;
        xs0Var.setFocusable(false);
        nrb.X(xs0Var, i3, kqbVar);
        xs0Var.setCursorSize(gl.M(20.0f));
        xs0Var.setCursorWidth(1.5f);
        xs0Var.setBackground(null);
        xs0Var.setTextSize(1, 18.0f);
        xs0Var.setMaxLines(1);
        int M = gl.M(16.0f);
        xs0Var.setPadding(gl.M(6.0f), M, M, M);
        xs0Var.setInputType(2);
        xs0Var.setTypeface(Typeface.DEFAULT);
        nrb.C(xs0Var, pqb.lg, kqbVar);
        nrb.l(xs0Var, 36, pqb.mg, kqbVar);
        xs0Var.setGravity(sc6.a0 ? 5 : 3);
        xs0Var.setOnFocusChangeListener(new ts0(this, (byte) 1));
        xs0Var.addTextChangedListener(new yi1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232778);
        linearLayout.addView(imageView, que.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(xs0Var, que.p(-1, -2, 1.0f, 119));
        ws0Var.e(xs0Var);
        ws0Var.addView(linearLayout, que.e(-1, -2, 48));
        u1Var2.addView(ws0Var, que.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? d51Var2 = new d51(kqbVar, activity, true);
        d51Var2.setRoundRadius(24);
        this.G0 = d51Var2;
        d51Var2.setEnabled(false);
        d51Var2.i(sc6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        d51Var2.setVisibility(0);
        d51Var2.setOnClickListener(new zd(this, i, k4bVar, (byte) 1));
        d51 d51Var3 = new d51(kqbVar, activity, true);
        d51Var3.setRoundRadius(24);
        this.J0 = d51Var3;
        d51Var3.setEnabled(false);
        d51Var3.i(sc6.M0(2131748120, null), false, true);
        d51Var3.setOnClickListener(new ih(this, i, j, activity));
        linearLayout2.addView((View) d51Var2, que.p(-1, 48, 1.0f, 119));
        if (fd2.V(M05)) {
            linearLayout2.addView(new Space(activity), que.p(8, 48, 0.0f, 119));
            linearLayout2.addView(d51Var3, que.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, que.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        xs0Var.setOnEditorActionListener(new gf(this, k4bVar, (byte) 1));
        this.f1 = new qi1(this, i, (byte) 2);
        hcc hccVar = new hcc(k4bVar, new c(this, (byte) 24), new oi1(this), new rm0(this, (byte) 22));
        this.X0 = hccVar;
        xf2 xf2Var = new xf2((Object) this, (byte) 5);
        hccVar.f3 = xf2Var;
        hccVar.setLayoutManager(xf2Var);
        hccVar.setClipToPadding(false);
        hccVar.u1();
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        hccVar.g3.r = false;
        v(hccVar, new oi1(this));
        y(gj1Var, gj1Var.b, new rm0((byte) 21));
        z(gj1Var.d);
        gj1Var.d.setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (sz4Var != null) {
            sz4Var.b(hccVar);
        }
        LinearLayout m = ks2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        nrb.h(pqb.a7, kqbVar, frameLayout);
        frameLayout.addView(m, que.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624225, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        int i5 = pqb.Fj;
        nrb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(sc6.M0(2131748523, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = pqb.Gj;
        nrb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(sc6.M0(2131748522, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, que.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, que.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, que.r(-2, -2, 1));
        addView(frameLayout, que.e(-1, -1, 119));
    }

    public static nx0 J(kqb kqbVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231619);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(80.0f);
        int i10 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i10, kqbVar));
        jrb M2 = nrb.M(i10);
        imageView.setBackground(K);
        nrb.j(imageView, K, M2, null, kqbVar);
        j.addView(imageView, que.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ks2.t(textView, 1, 20.0f);
        int i11 = pqb.G6;
        nrb.X(textView, i11, kqbVar);
        if (z) {
            i = 2131753011;
        } else {
            i = 2131748135;
        }
        textView.setText(sc6.M0(i, null));
        j.addView(textView, que.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753020;
        } else {
            i2 = 2131748144;
        }
        String M0 = sc6.M0(i2, null);
        if (z) {
            i3 = 2131753019;
        } else {
            i3 = 2131748143;
        }
        j.addView(new b6(context, 2131232096, M0, sc6.M0(i3, null), kqbVar), que.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753018;
        } else {
            i4 = 2131748142;
        }
        String M02 = sc6.M0(i4, null);
        if (z) {
            i5 = 2131753017;
        } else {
            i5 = 2131748141;
        }
        j.addView(new b6(context, 2131231821, M02, sc6.M0(i5, null), kqbVar), que.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753016;
        } else {
            i6 = 2131748140;
        }
        String M03 = sc6.M0(i6, null);
        if (z) {
            i7 = 2131753015;
        } else {
            i7 = 2131748139;
        }
        j.addView(new b6(context, 2131231831, M03, sc6.M0(i7, null), kqbVar), que.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        nrb.h(pqb.d7, kqbVar, view);
        j.addView(view, que.n(1.0f / gl.p, -1, 55, 12, 0, 12, 0));
        fm fmVar = new fm(context);
        fmVar.setGravity(17);
        fmVar.setTextSize(1, 20.0f);
        fmVar.setTypeface(gl.o());
        nrb.X(fmVar, i11, kqbVar);
        SpannableString spannableString = new SpannableString("💎");
        fn2 fn2Var = new fn2(2131231964, 0);
        fn2Var.d = false;
        fn2Var.I = 0.9f;
        fn2Var.J = 0.9f;
        fn2Var.b(fmVar.getPaint().getFontMetricsInt());
        fn2Var.H = 0.9f;
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753012;
        } else {
            i8 = 2131748136;
        }
        fmVar.setText(gl.H2(sc6.M0(i8, null), spannableString, "💎"));
        j.addView(fmVar, que.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        s76 s76Var = new s76(context, kqbVar);
        s76Var.setGravity(17);
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, i11, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        if (z) {
            i9 = 2131753013;
        } else {
            i9 = 2131748137;
        }
        s76Var.setText(gl.Y3(gl.T2(sc6.M0(i9, null)), new odc((byte) 8, context, z)));
        j.addView(s76Var, que.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        d51 i12 = mqb.i(24, kqbVar, context, true);
        i12.i(sc6.M0(2131749294, null), false, true);
        i12.setOnClickListener(new qg(h, (byte) 2));
        j.addView(i12, que.t(-1, 48, 55, 10, 25, 10, 14));
        h.O = j;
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
                fn2 fn2Var = new fn2(2131231964, 0);
                fn2Var.d = false;
                fn2Var.I = f;
                fn2Var.J = f;
                fn2Var.a(pqb.o6);
                fn2Var.b(textPaint.getFontMetricsInt());
                fn2Var.H = 0.9f;
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
            } else {
                fn2 fn2Var2 = new fn2(2131231962, 0);
                fn2Var2.d = false;
                fn2Var2.I = f;
                fn2Var2.J = f;
                fn2Var2.s = f2;
                fn2Var2.H = 0.95f;
                spannableString.setSpan(fn2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return gl.J2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, kqb kqbVar) {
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
        nx0 h = ck9.h(1, kqbVar, context, false);
        LinearLayout j6 = ck9.j(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = sc6.M0(2131748107, null);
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
                M0 = sc6.M0(2131748109, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = sc6.M0(2131748108, null);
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
        km8.v(textView, 1, 18.0f);
        if (c < 0) {
            i2 = pqb.q7;
        } else {
            i2 = pqb.l8;
        }
        nrb.X(textView, i2, null);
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
        j6.addView(textView, que.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        nrb.X(textView2, pqb.y6, kqbVar);
        if (z) {
            textView2.setText(sc6.M0(2131748104, null));
        } else if (j8 == j2) {
            textView2.setText(sc6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(sc6.Q(j8));
        } else {
            textView2.setText(sc6.Q(j8) + " - " + sc6.Q(j5));
        }
        if (z2) {
            nrb.X(textView2, pqb.q7, kqbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", sc6.M0(2131748105, null)));
        }
        j6.addView(textView2, que.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        km8.v(textView3, 1, 14.0f);
        nrb.X(textView3, pqb.G6, kqbVar);
        textView3.setText(M0);
        j6.addView(textView3, que.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(28.0f);
            int M2 = gl.M(28.0f);
            int i3 = pqb.Ti;
            ShapeDrawable c0 = pqb.c0(M, M2, pqb.v0(i3, kqbVar));
            jrb M3 = nrb.M(i3);
            frameLayout.setBackground(c0);
            nrb.j(frameLayout, c0, M3, null, kqbVar);
            if (j < j2) {
                TLRPC.Chat M02 = ce7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
                r = cec.r(X1);
                chat = X1;
            }
            de0 de0Var = new de0(context);
            de0Var.setRoundRadius(gl.M(28.0f));
            rb0 rb0Var = new rb0((kqb) null);
            rb0Var.k(chat);
            de0Var.g(chat, rb0Var);
            frameLayout.addView(de0Var, que.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            nrb.X(textView4, pqb.j5, kqbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, que.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            j6.addView(frameLayout, que.t(-2, 28, 1, 42, 10, 42, 0));
        }
        d51 i4 = mqb.i(24, kqbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(sc6.M0(2131748106, null), false, true);
                i4.setOnClickListener(new ub1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                j6.addView(i4, que.t(-1, 48, 55, 18, 30, 18, 14));
                h.O = j6;
                h.show();
            }
        }
        i4.i(sc6.M0(2131747550, null), false, true);
        i4.setOnClickListener(new qg(h, (byte) 3));
        j6.addView(i4, que.t(-1, 48, 55, 18, 30, 18, 14));
        h.O = j6;
        h.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        qk1 qk1Var;
        ArrayList arrayList;
        if (this.n1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        w3b e0 = k4b.e0(tL_payments_starsRevenueStats.revenue_graph, sc6.M0(2131748146, null), 2, false);
        this.n1 = e0;
        if (e0 != null && (qk1Var = e0.d) != null && (arrayList = qk1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((pk1) this.n1.d.d.get(0)).g = pqb.bk;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(t43.h).withEndAction(new pi1(this, (byte) 6)).start();
        }
        hcc hccVar = this.X0;
        if (hccVar != null) {
            hccVar.g3.O(!z);
            if (z) {
                hccVar.y0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && ce7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            ce7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        k4b k4bVar = this.m0;
        if (k4bVar != null) {
            Activity parentActivity = k4bVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = pdc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = ce7.s1(i).j1(j);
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
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = ce7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new ui1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        kt0 g = kt0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            gl.d3(new a31(this, h, (byte) 29));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = ce7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = pqb.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new ti1(this, (byte) 2));
    }

    public final void K() {
        gj1 gj1Var = this.a1;
        pi1 pi1Var = gj1Var.f;
        boolean[] zArr = gj1Var.w;
        boolean a = gj1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    gj1Var.n.clear();
                    gj1Var.h = "";
                } else {
                    gj1Var.r.clear();
                    gj1Var.s = "";
                }
                zArr[i] = false;
                gj1Var.c(i);
            } else {
                return;
            }
        }
        if (gj1Var.a() != a && pi1Var != null) {
            gj1Var.e();
            pi1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        hj1 hj1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        ccc cccVar;
        long j;
        hj1 hj1Var2;
        int i5;
        int i6;
        kj1 kj1Var = this;
        hj1 hj1Var3 = kj1Var.r1;
        hj1 hj1Var4 = kj1Var.q1;
        hn hnVar = kj1Var.z0;
        RelativeSizeSpan relativeSizeSpan = kj1Var.x0;
        hn hnVar2 = kj1Var.y0;
        hj1 hj1Var5 = kj1Var.p1;
        if (z) {
            hj1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            hj1Var5.d = j2;
            double d = j2 / 1.0E9d;
            hj1Var5.e = (long) (kj1Var.g1 * d * 100.0d);
            if (kj1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                hj1Var2 = hj1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                kj1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i5 = 6;
                kj1Var.Z0.setMaximumFractionDigits(6);
                kj1Var.Z0.setGroupingUsed(false);
            } else {
                hj1Var2 = hj1Var3;
                i5 = 6;
            }
            DecimalFormat decimalFormat2 = kj1Var.Z0;
            if (d > 1.5d) {
                i5 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i5);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + kj1Var.Z0.format(d), hnVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
            if (indexOf >= 0) {
                spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
            }
            hnVar2.setText(spannableStringBuilder);
            hnVar.setText("≈" + di0.h().e(j, "USD"));
            hj1Var5.f = "USD";
            hj1Var4.a = true;
            long j3 = tL_starsRevenueStatus.current_balance.amount;
            hj1Var4.d = j3;
            kj1Var = this;
            double d2 = kj1Var.g1;
            hj1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
            hj1Var4.f = "USD";
            hj1 hj1Var6 = hj1Var2;
            hj1Var6.a = true;
            long j4 = tL_starsRevenueStatus.overall_revenue.amount;
            hj1Var6.d = j4;
            hj1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
            hj1Var6.f = "USD";
            kj1Var.o1 = true;
            if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            kj1Var.A0.setVisibility(i6);
        } else {
            double d3 = kj1Var.h1;
            if (d3 != 0.0d) {
                hj1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                hj1Var5.i = starsAmount3;
                hj1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                zi1 zi1Var = kj1Var.G0;
                if (hnVar2 != null && hnVar != null) {
                    hj1Var = hj1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(b2b.a1(false, TextUtils.concat("XTR ", b2b.G0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    kj1Var.D0 = starsAmount3;
                    kj1Var.E0.setText(spannableStringBuilder2);
                    kj1Var.F0.setText("≈" + di0.h().e((long) (kj1Var.h1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    kj1Var.K0.setVisibility(i4);
                    if (kj1Var.M0) {
                        kj1Var.L0 = true;
                        long j5 = starsAmount3.amount;
                        kj1Var.N0 = j5;
                        String l = Long.toString(j5);
                        xs0 xs0Var = kj1Var.O0;
                        xs0Var.setText(l);
                        xs0Var.setSelection(xs0Var.getText().length());
                        i = 0;
                        kj1Var.L0 = false;
                        if (kj1Var.N0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        zi1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    d51 d51Var = kj1Var.J0;
                    if (d51Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        d51Var.setEnabled(z2);
                    }
                    kj1Var.B0 = i7;
                    qi1 qi1Var = kj1Var.f1;
                    gl.r(qi1Var);
                    qi1Var.run();
                } else {
                    hj1Var = hj1Var3;
                    i = 0;
                }
                hj1Var5.f = "USD";
                hj1Var4.g = true;
                hj1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = kj1Var.h1;
                hj1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                hj1Var4.f = "USD";
                hj1 hj1Var7 = hj1Var;
                hj1Var7.g = true;
                hj1Var7.i = tL_starsRevenueStatus.overall_revenue;
                hj1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                hj1Var7.f = "USD";
                kj1Var.o1 = true;
                LinearLayout linearLayout = kj1Var.I0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (zi1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = g11.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    zi1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        hcc hccVar = kj1Var.X0;
        if (hccVar != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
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
            xs0 xs0Var = this.O0;
            if (xs0Var != null) {
                xs0Var.setHandlesColor(pqb.v0(pqb.mg, this.n0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
