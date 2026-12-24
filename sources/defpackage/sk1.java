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
public final class sk1 extends bwa implements h0c {
    public static sk1 t1;
    public static HashMap u1;
    public final l61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final jo E0;
    public final jo F0;
    public final hk1 G0;
    public final gp2[] H0;
    public final LinearLayout I0;
    public final l61 J0;
    public final bu0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final cu0 O0;
    public b41 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final g19 T0;
    public int U0;
    public int V0;
    public int W0;
    public final pmc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final ok1 a1;
    public final boolean b1;
    public final boolean c1;
    public final x45 d1;
    public SpannableStringBuilder e1;
    public final xj1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public bdb l1;
    public final pdb m0;
    public bdb m1;
    public final k0c n0;
    public bdb n1;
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
    public final jo y0;
    public final jo z0;

    public sk1(Activity activity, pdb pdbVar, int i, long j, k0c k0cVar, x45 x45Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new gp2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = wi6.M0(2131748046, null);
        pk1 pk1Var = new pk1();
        pk1Var.a = false;
        pk1Var.b = "TON";
        pk1Var.h = "XTR";
        pk1Var.c = M0;
        this.p1 = pk1Var;
        String M02 = wi6.M0(2131748045, null);
        pk1 pk1Var2 = new pk1();
        pk1Var2.a = false;
        pk1Var2.b = "TON";
        pk1Var2.h = "XTR";
        pk1Var2.c = M02;
        this.q1 = pk1Var2;
        String M03 = wi6.M0(2131748044, null);
        pk1 pk1Var3 = new pk1();
        pk1Var3.a = false;
        pk1Var3.b = "TON";
        pk1Var3.h = "XTR";
        pk1Var3.c = M03;
        this.r1 = pk1Var3;
        this.s1 = new wj1(this, (byte) 7);
        this.d1 = x45Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = pdbVar;
        this.n0 = k0cVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = pk7.u1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        pk7.u1(i).G0().a(j, new ah2(this, (byte) 15));
        I(false);
        if (z) {
            TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
            tLMethod_payments_getStarsRevenueStats.dark = p0c.I.o();
            tLMethod_payments_getStarsRevenueStats.ton = true;
            tLMethod_payments_getStarsRevenueStats.peer = pk7.u1(i).l1(j);
            TLRPC.ChatFull N0 = pk7.u1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new ak1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = pk7.u1(i).M0(Long.valueOf(j2));
        this.s0 = bm.H2(bm.R2(wi6.a0(null, null, 2131748061, 50), -1, 3, new tw0(pdbVar, activity, k0cVar, (byte) 20), k0cVar), true);
        this.t0 = bm.H2(bm.R2(wi6.M0(pk7.u1(i).n4.i3.f ? 2131748067 : 2131748065, null), -1, 3, new wj1(this, (byte) 0), null), true);
        this.u0 = bm.H2(bm.R2(wi6.M0(z2 ? z ? 2131748041 : 2131748043 : 2131748039, null), -1, 3, new xj1(this, z2 ? z ? 2131748040 : 2131748042 : 2131748038, (byte) 0), k0cVar), true);
        this.v0 = bm.H2(bm.R2(wi6.M0(bf2.V(M05) ? 2131748034 : 2131748033, null), -1, 0, new wj1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new cq6(this, (byte) 13));
        this.T0 = new g19((byte) 9, activity, this);
        ok1 ok1Var = new ok1(this, activity, i, j, pdbVar.getClassGuid(), new wj1(this, (byte) 2), k0cVar);
        this.a1 = ok1Var;
        u1 u1Var = new u1((byte) 3, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = p0c.X5;
        r1c.h(i2, k0cVar, u1Var);
        u1Var.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar = new jo(activity, false, true, true);
        this.y0 = joVar;
        joVar.setTypeface(bm.o());
        int i3 = p0c.A6;
        r1c.U(joVar, i3, k0cVar);
        joVar.setTextSize(bm.M(32.0f));
        joVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(joVar, o6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar2 = new jo(activity, true, true, true);
        this.z0 = joVar2;
        joVar2.setGravity(17);
        int i4 = p0c.s6;
        r1c.U(joVar2, i4, k0cVar);
        joVar2.setTextSize(bm.M(14.0f));
        u1Var.addView(joVar2, o6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        l61 l61Var = new l61(k0cVar, activity, true);
        l61Var.setRoundRadius(24);
        this.A0 = l61Var;
        l61Var.setEnabled(pk7.u1(i).n4.i3.f);
        l61Var.i(wi6.M0(2131748013, null), false, true);
        l61Var.setVisibility(8);
        l61Var.setOnClickListener(new cd1(this, pdbVar, (byte) 3));
        u1Var.addView(l61Var, o6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        r1c.h(i2, k0cVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar3 = new jo(activity, false, true, true);
        this.E0 = joVar3;
        joVar3.setTypeface(bm.o());
        r1c.U(joVar3, i3, k0cVar);
        joVar3.setTextSize(bm.M(32.0f));
        joVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(joVar3, o6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar4 = new jo(activity, true, true, true);
        this.F0 = joVar4;
        joVar4.setGravity(17);
        r1c.U(joVar4, i4, k0cVar);
        joVar4.setTextSize(bm.M(14.0f));
        u1Var2.addView(joVar4, o6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        bu0 bu0Var = new bu0((byte) 1, activity, this);
        this.K0 = bu0Var;
        bu0Var.setVisibility(8);
        bu0Var.setText(wi6.M0(2131752928, null));
        bu0Var.setLeftPadding(bm.M(36.0f));
        cu0 cu0Var = new cu0(activity, (byte) 1);
        this.O0 = cu0Var;
        cu0Var.setFocusable(false);
        r1c.X(cu0Var, i3, k0cVar);
        cu0Var.setCursorSize(bm.M(20.0f));
        cu0Var.setCursorWidth(1.5f);
        cu0Var.setBackground(null);
        cu0Var.setTextSize(1, 18.0f);
        cu0Var.setMaxLines(1);
        int M = bm.M(16.0f);
        cu0Var.setPadding(bm.M(6.0f), M, M, M);
        cu0Var.setInputType(2);
        cu0Var.setTypeface(Typeface.DEFAULT);
        r1c.C(cu0Var, p0c.fg, k0cVar);
        r1c.l(cu0Var, 36, p0c.gg, k0cVar);
        cu0Var.setGravity(wi6.a0 ? 5 : 3);
        cu0Var.setOnFocusChangeListener(new yt0(this, (byte) 1));
        cu0Var.addTextChangedListener(new gk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232790);
        linearLayout.addView(imageView, o6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(cu0Var, o6f.p(-1, -2, 1.0f, 119));
        bu0Var.e(cu0Var);
        bu0Var.addView(linearLayout, o6f.e(-1, -2, 48));
        u1Var2.addView(bu0Var, o6f.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? l61Var2 = new l61(k0cVar, activity, true);
        l61Var2.setRoundRadius(24);
        this.G0 = l61Var2;
        l61Var2.setEnabled(false);
        l61Var2.i(wi6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        l61Var2.setVisibility(0);
        l61Var2.setOnClickListener(new ue(this, i, pdbVar, (byte) 1));
        l61 l61Var3 = new l61(k0cVar, activity, true);
        l61Var3.setRoundRadius(24);
        this.J0 = l61Var3;
        l61Var3.setEnabled(false);
        l61Var3.i(wi6.M0(2131748036, null), false, true);
        l61Var3.setOnClickListener(new di(this, i, j, activity));
        linearLayout2.addView((View) l61Var2, o6f.p(-1, 48, 1.0f, 119));
        if (bf2.V(M05)) {
            linearLayout2.addView(new Space(activity), o6f.p(8, 48, 0.0f, 119));
            linearLayout2.addView(l61Var3, o6f.p(-1, 48, 1.0f, 119));
        }
        u1Var2.addView(linearLayout2, o6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        cu0Var.setOnEditorActionListener(new cg(this, pdbVar, (byte) 1));
        this.f1 = new xj1(this, i, (byte) 2);
        pmc pmcVar = new pmc(pdbVar, new c(this, (byte) 24), new vj1(this), new yn0(this, (byte) 22));
        this.X0 = pmcVar;
        wh2 wh2Var = new wh2((Object) this, (byte) 5);
        pmcVar.f3 = wh2Var;
        pmcVar.setLayoutManager(wh2Var);
        pmcVar.setClipToPadding(false);
        pmcVar.z1();
        pmcVar.setCaptureSectionsDecoratorAllowed(true);
        pmcVar.g3.r = false;
        v(pmcVar, new vj1(this));
        y(ok1Var, ok1Var.b, new yn0((byte) 21));
        z(ok1Var.d);
        ok1Var.d.setLayoutParams(o6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (x45Var != null) {
            x45Var.b(pmcVar);
        }
        LinearLayout k = xu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        r1c.h(p0c.U6, k0cVar, frameLayout);
        frameLayout.addView(k, o6f.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624227, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = p0c.xj;
        r1c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(wi6.M0(2131748446, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = p0c.yj;
        r1c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(wi6.M0(2131748445, null));
        textView2.setGravity(1);
        k.addView((View) imageView2, o6f.t(120, 120, 1, 0, 0, 0, 20));
        k.addView(textView, o6f.t(-2, -2, 1, 0, 0, 0, 10));
        k.addView(textView2, o6f.r(-2, -2, 1));
        addView(frameLayout, o6f.e(-1, -1, 119));
    }

    public static ry0 J(k0c k0cVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i10 = nu9.i(context, 1);
        i10.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231621);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i11 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i11, k0cVar));
        n1c M2 = r1c.M(i11);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, k0cVar);
        i10.addView(imageView, o6f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        xu2.r(textView, 1, 20.0f);
        int i12 = p0c.A6;
        r1c.X(textView, i12, k0cVar);
        if (z) {
            i = 2131753013;
        } else {
            i = 2131748051;
        }
        textView.setText(wi6.M0(i, null));
        i10.addView(textView, o6f.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753022;
        } else {
            i2 = 2131748060;
        }
        String M0 = wi6.M0(i2, null);
        if (z) {
            i3 = 2131753021;
        } else {
            i3 = 2131748059;
        }
        i10.addView(new b6(context, 2131232102, M0, wi6.M0(i3, null), k0cVar), o6f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753020;
        } else {
            i4 = 2131748058;
        }
        String M02 = wi6.M0(i4, null);
        if (z) {
            i5 = 2131753019;
        } else {
            i5 = 2131748057;
        }
        i10.addView(new b6(context, 2131231826, M02, wi6.M0(i5, null), k0cVar), o6f.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753018;
        } else {
            i6 = 2131748056;
        }
        String M03 = wi6.M0(i6, null);
        if (z) {
            i7 = 2131753017;
        } else {
            i7 = 2131748055;
        }
        i10.addView(new b6(context, 2131231836, M03, wi6.M0(i7, null), k0cVar), o6f.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        r1c.h(p0c.X6, k0cVar, view);
        i10.addView(view, o6f.n(1.0f / bm.p, -1, 55, 12, 0, 12, 0));
        an anVar = new an(context);
        anVar.setGravity(17);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        r1c.X(anVar, i12, k0cVar);
        SpannableString spannableString = new SpannableString("💎");
        gp2 gp2Var = new gp2(2131231970, 0);
        gp2Var.d = false;
        gp2Var.I = 0.9f;
        gp2Var.J = 0.9f;
        gp2Var.b(anVar.getPaint().getFontMetricsInt());
        gp2Var.H = 0.9f;
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753014;
        } else {
            i8 = 2131748052;
        }
        anVar.setText(bm.K2(wi6.M0(i8, null), spannableString, "💎"));
        i10.addView(anVar, o6f.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        ud6 ud6Var = new ud6(context, k0cVar);
        ud6Var.setGravity(17);
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, i12, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        if (z) {
            i9 = 2131753015;
        } else {
            i9 = 2131748053;
        }
        ud6Var.setText(bm.c4(bm.W2(wi6.M0(i9, null)), new ync((byte) 8, context, z)));
        i10.addView(ud6Var, o6f.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        l61 i13 = m0c.i(24, k0cVar, context, true);
        i13.i(wi6.M0(2131749220, null), false, true);
        i13.setOnClickListener(new lh(g, (byte) 2));
        i10.addView(i13, o6f.t(-1, 48, 55, 10, 25, 10, 14));
        g.N = i10;
        return g;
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
                gp2 gp2Var = new gp2(2131231970, 0);
                gp2Var.d = false;
                gp2Var.I = f;
                gp2Var.J = f;
                gp2Var.a(p0c.i6);
                gp2Var.b(textPaint.getFontMetricsInt());
                gp2Var.H = 0.9f;
                spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
            } else {
                gp2 gp2Var2 = new gp2(2131231968, 0);
                gp2Var2.d = false;
                gp2Var2.I = f;
                gp2Var2.J = f;
                gp2Var2.s = f2;
                gp2Var2.H = 0.95f;
                spannableString.setSpan(gp2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i3), spannableString);
        }
        return bm.M2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, k0c k0cVar) {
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
        ry0 g = nu9.g(1, k0cVar, context, false);
        LinearLayout i3 = nu9.i(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = wi6.M0(2131748023, null);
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
                M0 = wi6.M0(2131748025, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = wi6.M0(2131748024, null);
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
        vu8.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = p0c.k7;
        } else {
            i2 = p0c.f8;
        }
        r1c.X(textView, i2, null);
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
        i3.addView(textView, o6f.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        r1c.X(textView2, p0c.s6, k0cVar);
        if (z) {
            textView2.setText(wi6.M0(2131748020, null));
        } else if (j7 == j2) {
            textView2.setText(wi6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(wi6.Q(j7));
        } else {
            textView2.setText(wi6.Q(j7) + " - " + wi6.Q(j5));
        }
        if (z2) {
            r1c.X(textView2, p0c.k7, k0cVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", wi6.M0(2131748021, null)));
        }
        i3.addView(textView2, o6f.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        vu8.w(textView3, 1, 14.0f);
        r1c.X(textView3, p0c.A6, k0cVar);
        textView3.setText(M0);
        i3.addView(textView3, o6f.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            int i4 = p0c.Li;
            ShapeDrawable a0 = p0c.a0(M, M2, p0c.u0(i4, k0cVar));
            n1c M3 = r1c.M(i4);
            frameLayout.setBackground(a0);
            r1c.j(frameLayout, a0, M3, null, k0cVar);
            if (j < j2) {
                TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
                r = moc.r(Z1);
                chat = Z1;
            }
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(28.0f));
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.k(chat);
            mf0Var.g(chat, ad0Var);
            frameLayout.addView(mf0Var, o6f.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            r1c.X(textView4, p0c.d5, k0cVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, o6f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            i3.addView(frameLayout, o6f.t(-2, 28, 1, 42, 10, 42, 0));
        }
        l61 i5 = m0c.i(24, k0cVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i5.i(wi6.M0(2131748022, null), false, true);
                i5.setOnClickListener(new cd1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                i3.addView(i5, o6f.t(-1, 48, 55, 18, 30, 18, 14));
                g.N = i3;
                g.show();
            }
        }
        i5.i(wi6.M0(2131747424, null), false, true);
        i5.setOnClickListener(new lh(g, (byte) 3));
        i3.addView(i5, o6f.t(-1, 48, 55, 18, 30, 18, 14));
        g.N = i3;
        g.show();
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
        bdb g0 = pdb.g0(tL_payments_starsRevenueStats.revenue_graph, wi6.M0(2131748062, null), 2, false);
        this.n1 = g0;
        if (g0 != null && (xl1Var = g0.d) != null && (arrayList = xl1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((wl1) this.n1.d.d.get(0)).g = p0c.Tj;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(a73.h).withEndAction(new wj1(this, (byte) 6)).start();
        }
        pmc pmcVar = this.X0;
        if (pmcVar != null) {
            pmcVar.g3.O(!z);
            if (z) {
                pmcVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && pk7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            pk7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        pdb pdbVar = this.m0;
        if (pdbVar != null) {
            Activity parentActivity = pdbVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = znc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.p0;
                if (z) {
                    tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(i).l1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = this.N0;
                } else {
                    tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(i).l1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new bk1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        pu0 g = pu0.g(i);
        long j = this.p0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            bm.g3(new ek1(this, h, (byte) 0));
            return;
        }
        TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
        tLMethod_payments_getStarsRevenueStats.peer = pk7.u1(i).l1(j);
        tLMethod_payments_getStarsRevenueStats.dark = p0c.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new ak1(this, (byte) 2));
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
        jmc jmcVar;
        long j;
        pk1 pk1Var2;
        int i5;
        int i6;
        sk1 sk1Var = this;
        pk1 pk1Var3 = sk1Var.r1;
        pk1 pk1Var4 = sk1Var.q1;
        jo joVar = sk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = sk1Var.x0;
        jo joVar2 = sk1Var.y0;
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
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + sk1Var.Z0.format(d), joVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                joVar2.setText(spannableStringBuilder);
                joVar.setText("≈" + mj0.h().e(j, "USD"));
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
                if (joVar2 != null && joVar != null) {
                    pk1Var = pk1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fbb.c1(false, TextUtils.concat("XTR ", fbb.I0(starsAmount3, 0.8f, ' ')), 1.0f, null));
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
                        cu0 cu0Var = sk1Var.O0;
                        cu0Var.setText(l);
                        cu0Var.setSelection(cu0Var.getText().length());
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
                    bm.r(xj1Var);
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
                        boolean z4 = l21.a;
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
        pmc pmcVar = sk1Var.X0;
        if (pmcVar != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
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
            cu0 cu0Var = this.O0;
            if (cu0Var != null) {
                cu0Var.setHandlesColor(p0c.u0(p0c.gg, this.n0));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
