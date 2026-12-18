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
public final class rl1 extends e2b implements c6c {
    public static rl1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final ko B0;
    public final ko C0;
    public final f71 D0;
    public int E0;
    public final t1 F0;
    public TL_stars.StarsAmount G0;
    public final ko H0;
    public final ko I0;
    public final gl1 J0;
    public final mq2[] K0;
    public final LinearLayout L0;
    public final f71 M0;
    public final tu0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final uu0 R0;
    public w41 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final l69 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final qsc a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final nl1 d1;
    public final boolean e1;
    public final boolean f1;
    public final b95 g1;
    public SpannableStringBuilder h1;
    public final wk1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public ajb o1;
    public final njb p0;
    public ajb p1;
    public final f6c q0;
    public ajb q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final ol1 s1;
    public TL_stories.TL_premium_boostsStatus t0;
    public final ol1 t1;
    public int u0;
    public final ol1 u1;
    public final SpannableStringBuilder v0;
    public final vk1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public rl1(Activity activity, njb njbVar, int i, long j, f6c f6cVar, b95 b95Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = TL_stars.StarsAmount.ofStars(0L);
        this.K0 = new mq2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = on6.M0(2131748059, null);
        ol1 ol1Var = new ol1();
        ol1Var.a = false;
        ol1Var.b = "TON";
        ol1Var.h = "XTR";
        ol1Var.c = M0;
        this.s1 = ol1Var;
        String M02 = on6.M0(2131748058, null);
        ol1 ol1Var2 = new ol1();
        ol1Var2.a = false;
        ol1Var2.b = "TON";
        ol1Var2.h = "XTR";
        ol1Var2.c = M02;
        this.t1 = ol1Var2;
        String M03 = on6.M0(2131748057, null);
        ol1 ol1Var3 = new ol1();
        ol1Var3.a = false;
        ol1Var3.b = "TON";
        ol1Var3.h = "XTR";
        ol1Var3.c = M03;
        this.u1 = ol1Var3;
        this.v1 = new vk1(this, (byte) 7);
        this.g1 = b95Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = njbVar;
        this.q0 = f6cVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = ep7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.u0 = M04.level;
        }
        ep7.s1(i).G0().a(j, new di2(this, (byte) 14));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = j6c.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = ep7.s1(i).j1(j);
            TLRPC.ChatFull N0 = ep7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new zk1(this, (byte) 1), null, null, 0, Integer.MAX_VALUE, 1, true);
        }
        TLRPC.Chat M05 = ep7.s1(i).M0(Long.valueOf(j2));
        this.v0 = cm.G2(cm.Q2(on6.a0(null, null, 2131748074, 50), -1, 3, new lx0(njbVar, activity, f6cVar, (byte) 20), f6cVar), true);
        this.w0 = cm.G2(cm.Q2(on6.M0(ep7.s1(i).q4.d3.f ? 2131748080 : 2131748078, null), -1, 3, new vk1(this, (byte) 0), null), true);
        this.x0 = cm.G2(cm.Q2(on6.M0(z2 ? z ? 2131748054 : 2131748056 : 2131748052, null), -1, 3, new wk1(this, z2 ? z ? 2131748053 : 2131748055 : 2131748051, (byte) 0), f6cVar), true);
        this.y0 = cm.G2(cm.Q2(on6.M0(dg2.V(M05) ? 2131748047 : 2131748046, null), -1, 0, new vk1(this, (byte) 1), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new uu6(this));
        this.W0 = new l69((byte) 9, activity, this);
        nl1 nl1Var = new nl1(this, activity, i, j, njbVar.getClassGuid(), new vk1(this, (byte) 2), f6cVar);
        this.d1 = nl1Var;
        t1 t1Var = new t1((byte) 3, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = j6c.X5;
        m7c.h(i2, f6cVar, t1Var);
        t1Var.setPadding(0, 0, 0, cm.M(17.0f));
        ko koVar = new ko(activity, false, true, true);
        this.B0 = koVar;
        koVar.setTypeface(cm.o());
        int i3 = j6c.A6;
        m7c.U(koVar, i3, f6cVar);
        koVar.setTextSize(cm.M(32.0f));
        koVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(koVar, zdf.t(-1, 38, 49, 22, 15, 22, 0));
        ko koVar2 = new ko(activity, true, true, true);
        this.C0 = koVar2;
        koVar2.setGravity(17);
        int i4 = j6c.s6;
        m7c.U(koVar2, i4, f6cVar);
        koVar2.setTextSize(cm.M(14.0f));
        t1Var.addView(koVar2, zdf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.setRoundRadius(24);
        this.D0 = f71Var;
        f71Var.setEnabled(ep7.s1(i).q4.d3.f);
        f71Var.i(on6.M0(2131748026, null), false, true);
        f71Var.setVisibility(8);
        f71Var.setOnClickListener(new wd1(this, njbVar, (byte) 3));
        t1Var.addView(f71Var, zdf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 4, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        m7c.h(i2, f6cVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, cm.M(17.0f));
        ko koVar3 = new ko(activity, false, true, true);
        this.H0 = koVar3;
        koVar3.setTypeface(cm.o());
        m7c.U(koVar3, i3, f6cVar);
        koVar3.setTextSize(cm.M(32.0f));
        koVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(koVar3, zdf.t(-1, 38, 49, 22, 15, 22, 0));
        ko koVar4 = new ko(activity, true, true, true);
        this.I0 = koVar4;
        koVar4.setGravity(17);
        m7c.U(koVar4, i4, f6cVar);
        koVar4.setTextSize(cm.M(14.0f));
        t1Var2.addView(koVar4, zdf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        tu0 tu0Var = new tu0((byte) 1, activity, this);
        this.N0 = tu0Var;
        tu0Var.setVisibility(8);
        tu0Var.setText(on6.M0(2131752928, null));
        tu0Var.setLeftPadding(cm.M(36.0f));
        uu0 uu0Var = new uu0(activity, (byte) 1);
        this.R0 = uu0Var;
        uu0Var.setFocusable(false);
        m7c.X(uu0Var, i3, f6cVar);
        uu0Var.setCursorSize(cm.M(20.0f));
        uu0Var.setCursorWidth(1.5f);
        uu0Var.setBackground(null);
        uu0Var.setTextSize(1, 18.0f);
        uu0Var.setMaxLines(1);
        int M = cm.M(16.0f);
        uu0Var.setPadding(cm.M(6.0f), M, M, M);
        uu0Var.setInputType(2);
        uu0Var.setTypeface(Typeface.DEFAULT);
        m7c.C(uu0Var, j6c.fg, f6cVar);
        m7c.l(uu0Var, 36, j6c.gg, f6cVar);
        uu0Var.setGravity(on6.a0 ? 5 : 3);
        uu0Var.setOnFocusChangeListener(new qu0(this, (byte) 1));
        uu0Var.addTextChangedListener(new fl1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232790);
        linearLayout.addView(imageView, zdf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(uu0Var, zdf.p(-1, -2, 1.0f, 119));
        tu0Var.e(uu0Var);
        tu0Var.addView(linearLayout, zdf.e(-1, -2, 48));
        t1Var2.addView(tu0Var, zdf.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        ?? f71Var2 = new f71(f6cVar, activity, true);
        f71Var2.setRoundRadius(24);
        this.J0 = f71Var2;
        f71Var2.setEnabled(false);
        f71Var2.i(on6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        f71Var2.setVisibility(0);
        f71Var2.setOnClickListener(new ve(this, i, njbVar, (byte) 1));
        f71 f71Var3 = new f71(f6cVar, activity, true);
        f71Var3.setRoundRadius(24);
        this.M0 = f71Var3;
        f71Var3.setEnabled(false);
        f71Var3.i(on6.M0(2131748049, null), false, true);
        f71Var3.setOnClickListener(new ei(this, i, j, activity));
        linearLayout2.addView((View) f71Var2, zdf.p(-1, 48, 1.0f, 119));
        if (dg2.V(M05)) {
            linearLayout2.addView(new Space(activity), zdf.p(8, 48, 0.0f, 119));
            linearLayout2.addView(f71Var3, zdf.p(-1, 48, 1.0f, 119));
        }
        t1Var2.addView(linearLayout2, zdf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        uu0Var.setOnEditorActionListener(new dg(this, njbVar, (byte) 1));
        this.i1 = new wk1(this, i, (byte) 2);
        qsc qscVar = new qsc(njbVar, new c(this, (byte) 24), new uk1(this), new pn0(this, (byte) 24));
        this.a1 = qscVar;
        zi2 zi2Var = new zi2((Object) this, (byte) 5);
        qscVar.j3 = zi2Var;
        qscVar.setLayoutManager(zi2Var);
        qscVar.setClipToPadding(false);
        qscVar.y1();
        qscVar.setCaptureSectionsDecoratorAllowed(true);
        qscVar.k3.r = false;
        v(qscVar, new uk1(this));
        y(nl1Var, nl1Var.b, new pn0((byte) 23));
        z(nl1Var.d);
        nl1Var.d.setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (b95Var != null) {
            b95Var.b(qscVar);
        }
        LinearLayout m = nk4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        m7c.h(j6c.U6, f6cVar, frameLayout);
        frameLayout.addView(m, zdf.e(-2, -2, 17));
        ?? imageView2 = new ImageView(activity);
        imageView2.setAutoRepeat(true);
        imageView2.f(2131624239, 120, 120, null);
        imageView2.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cm.o());
        int i5 = j6c.xj;
        m7c.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(on6.M0(2131748459, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = j6c.yj;
        m7c.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(on6.M0(2131748458, null));
        textView2.setGravity(1);
        m.addView((View) imageView2, zdf.t(120, 120, 1, 0, 0, 0, 20));
        m.addView(textView, zdf.t(-2, -2, 1, 0, 0, 0, 10));
        m.addView(textView2, zdf.r(-2, -2, 1));
        addView(frameLayout, zdf.e(-1, -1, 119));
    }

    public static jz0 J(f6c f6cVar, Context context, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        jz0 i10 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        k.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231621);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cm.M(80.0f);
        int i11 = j6c.xi;
        ShapeDrawable H = j6c.H(M, j6c.u0(i11, f6cVar));
        i7c M2 = m7c.M(i11);
        imageView.setBackground(H);
        m7c.j(imageView, H, M2, null, f6cVar);
        k.addView(imageView, zdf.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        xv2.t(textView, 1, 20.0f);
        int i12 = j6c.A6;
        m7c.X(textView, i12, f6cVar);
        if (z) {
            i = 2131753013;
        } else {
            i = 2131748064;
        }
        textView.setText(on6.M0(i, null));
        k.addView(textView, zdf.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        if (z) {
            i2 = 2131753022;
        } else {
            i2 = 2131748073;
        }
        String M0 = on6.M0(i2, null);
        if (z) {
            i3 = 2131753021;
        } else {
            i3 = 2131748072;
        }
        k.addView(new b6(context, 2131232102, M0, on6.M0(i3, null), f6cVar), zdf.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i4 = 2131753020;
        } else {
            i4 = 2131748071;
        }
        String M02 = on6.M0(i4, null);
        if (z) {
            i5 = 2131753019;
        } else {
            i5 = 2131748070;
        }
        k.addView(new b6(context, 2131231826, M02, on6.M0(i5, null), f6cVar), zdf.t(-1, -2, 49, 8, 0, 8, 16));
        if (z) {
            i6 = 2131753018;
        } else {
            i6 = 2131748069;
        }
        String M03 = on6.M0(i6, null);
        if (z) {
            i7 = 2131753017;
        } else {
            i7 = 2131748068;
        }
        k.addView(new b6(context, 2131231836, M03, on6.M0(i7, null), f6cVar), zdf.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        m7c.h(j6c.X6, f6cVar, view);
        k.addView(view, zdf.n(1.0f / cm.p, -1, 55, 12, 0, 12, 0));
        bn bnVar = new bn(context);
        bnVar.setGravity(17);
        bnVar.setTextSize(1, 20.0f);
        bnVar.setTypeface(cm.o());
        m7c.X(bnVar, i12, f6cVar);
        SpannableString spannableString = new SpannableString("💎");
        mq2 mq2Var = new mq2(2131231970, 0);
        mq2Var.d = false;
        mq2Var.L = 0.9f;
        mq2Var.M = 0.9f;
        mq2Var.b(bnVar.getPaint().getFontMetricsInt());
        mq2Var.K = 0.9f;
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        if (z) {
            i8 = 2131753014;
        } else {
            i8 = 2131748065;
        }
        bnVar.setText(cm.J2(on6.M0(i8, null), spannableString, "💎"));
        k.addView(bnVar, zdf.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        mi6 mi6Var = new mi6(context, f6cVar);
        mi6Var.setGravity(17);
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, i12, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        if (z) {
            i9 = 2131753015;
        } else {
            i9 = 2131748066;
        }
        mi6Var.setText(cm.a4(cm.V2(on6.M0(i9, null)), new ytc((byte) 8, context, z)));
        k.addView(mi6Var, zdf.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        f71 f = cyb.f(24, f6cVar, context, true);
        f.i(on6.M0(2131749233, null), false, true);
        f.setOnClickListener(new mh(i10, (byte) 2));
        k.addView(f, zdf.t(-1, 48, 55, 10, 25, 10, 14));
        i10.Q = k;
        return i10;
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
                mq2 mq2Var = new mq2(2131231970, 0);
                mq2Var.d = false;
                mq2Var.L = f;
                mq2Var.M = f;
                mq2Var.a(j6c.i6);
                mq2Var.b(textPaint.getFontMetricsInt());
                mq2Var.K = 0.9f;
                spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
            } else {
                mq2 mq2Var2 = new mq2(2131231968, 0);
                mq2Var2.d = false;
                mq2Var2.L = f;
                mq2Var2.M = f;
                mq2Var2.s = f2;
                mq2Var2.K = 0.95f;
                spannableString.setSpan(mq2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i3), spannableString);
        }
        return cm.L2(charSequence, spannableString, "TON");
    }

    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, f6c f6cVar) {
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
        jz0 i3 = le9.i(1, f6cVar, context, false);
        LinearLayout k = le9.k(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = on6.M0(2131748036, null);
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
                M0 = on6.M0(2131748038, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = on6.M0(2131748037, null);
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
        wz8.w(textView, 1, 18.0f);
        if (c < 0) {
            i2 = j6c.k7;
        } else {
            i2 = j6c.f8;
        }
        m7c.X(textView, i2, null);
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
        k.addView(textView, zdf.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        m7c.X(textView2, j6c.s6, f6cVar);
        if (z) {
            textView2.setText(on6.M0(2131748033, null));
        } else if (j7 == j2) {
            textView2.setText(on6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(on6.Q(j7));
        } else {
            textView2.setText(on6.Q(j7) + " - " + on6.Q(j5));
        }
        if (z2) {
            m7c.X(textView2, j6c.k7, f6cVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", on6.M0(2131748034, null)));
        }
        k.addView(textView2, zdf.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        wz8.w(textView3, 1, 14.0f);
        m7c.X(textView3, j6c.A6, f6cVar);
        textView3.setText(M0);
        k.addView(textView3, zdf.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cm.M(28.0f);
            int M2 = cm.M(28.0f);
            int i4 = j6c.Li;
            ShapeDrawable Z = j6c.Z(M, M2, j6c.u0(i4, f6cVar));
            i7c M3 = m7c.M(i4);
            frameLayout.setBackground(Z);
            m7c.j(frameLayout, Z, M3, null, f6cVar);
            if (j < j2) {
                TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(-j));
                if (M02 == null) {
                    r = "";
                    chat = M02;
                } else {
                    r = M02.title;
                    chat = M02;
                }
            } else {
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
                r = muc.r(X1);
                chat = X1;
            }
            xf0 xf0Var = new xf0(context);
            xf0Var.setRoundRadius(cm.M(28.0f));
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.k(chat);
            xf0Var.g(chat, ld0Var);
            frameLayout.addView(xf0Var, zdf.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            m7c.X(textView4, j6c.d5, f6cVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, zdf.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            k.addView(frameLayout, zdf.t(-2, 28, 1, 42, 10, 42, 0));
        }
        f71 f = cyb.f(24, f6cVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                f.i(on6.M0(2131748035, null), false, true);
                f.setOnClickListener(new wd1(context, tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                k.addView(f, zdf.t(-1, 48, 55, 18, 30, 18, 14));
                i3.Q = k;
                i3.show();
            }
        }
        f.i(on6.M0(2131747437, null), false, true);
        f.setOnClickListener(new mh(i3, (byte) 3));
        k.addView(f, zdf.t(-1, 48, 55, 18, 30, 18, 14));
        i3.Q = k;
        i3.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        boolean z;
        FrameLayout frameLayout;
        wm1 wm1Var;
        ArrayList arrayList;
        if (this.q1 == null) {
            z = true;
        } else {
            z = false;
        }
        this.k1 = tL_payments_starsRevenueStats.usd_rate;
        ajb n0 = njb.n0(tL_payments_starsRevenueStats.revenue_graph, on6.M0(2131748075, null), 2, false);
        this.q1 = n0;
        if (n0 != null && (wm1Var = n0.d) != null && (arrayList = wm1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((vm1) this.q1.d.d.get(0)).g = j6c.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(i83.h).withEndAction(new vk1(this, (byte) 6)).start();
        }
        qsc qscVar = this.a1;
        if (qscVar != null) {
            qscVar.k3.O(!z);
            if (z) {
                qscVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && ep7.e1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            ep7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        njb njbVar = this.p0;
        if (njbVar != null) {
            Activity parentActivity = njbVar.getParentActivity();
            int i = this.r0;
            TLRPC.User f = ztc.h(i).f();
            if (parentActivity != null && f != null) {
                long j = this.s0;
                if (z) {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = ep7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                    tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                    tL_payments_getStarsRevenueWithdrawalUrl.amount = this.Q0;
                } else {
                    tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                    tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                    tL_payments_getStarsRevenueWithdrawalUrl.peer = ep7.s1(i).j1(j);
                    TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                    if (tL_inputCheckPasswordSRP == null) {
                        inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                    }
                    tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
                }
                ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new al1(this, twoStepVerificationActivity, parentActivity, z, (byte) 0));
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
        hv0 g = hv0.g(i);
        long j = this.s0;
        TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
        if (h != null) {
            cm.f3(new bl1(this, h, (byte) 1));
            return;
        }
        TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
        tL_payments_getStarsRevenueStats.peer = ep7.s1(i).j1(j);
        tL_payments_getStarsRevenueStats.dark = j6c.I.o();
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new zk1(this, (byte) 2));
    }

    public final void K() {
        nl1 nl1Var = this.d1;
        vk1 vk1Var = nl1Var.h;
        boolean[] zArr = nl1Var.x;
        boolean a = nl1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    nl1Var.r.clear();
                    nl1Var.n = "";
                } else {
                    nl1Var.s.clear();
                    nl1Var.w = "";
                }
                zArr[i] = false;
                nl1Var.c(i);
            }
        }
        if (nl1Var.a() != a && vk1Var != null) {
            nl1Var.e();
            vk1Var.run();
        }
    }

    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        ol1 ol1Var;
        int i;
        TL_stars.StarsAmount starsAmount;
        TL_stars.StarsAmount starsAmount2;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean z3;
        ksc kscVar;
        long j;
        ol1 ol1Var2;
        int i5;
        int i6;
        rl1 rl1Var = this;
        ol1 ol1Var3 = rl1Var.u1;
        ol1 ol1Var4 = rl1Var.t1;
        ko koVar = rl1Var.C0;
        RelativeSizeSpan relativeSizeSpan = rl1Var.A0;
        ko koVar2 = rl1Var.B0;
        ol1 ol1Var5 = rl1Var.s1;
        if (z) {
            if (rl1Var.e1) {
                ol1Var5.a = true;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                ol1Var5.d = j2;
                double d = j2 / 1.0E9d;
                ol1Var5.e = (long) (rl1Var.j1 * d * 100.0d);
                if (rl1Var.c1 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    ol1Var2 = ol1Var3;
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    rl1Var.c1 = decimalFormat;
                    decimalFormat.setMinimumFractionDigits(2);
                    i5 = 6;
                    rl1Var.c1.setMaximumFractionDigits(6);
                    rl1Var.c1.setGroupingUsed(false);
                } else {
                    ol1Var2 = ol1Var3;
                    i5 = 6;
                }
                DecimalFormat decimalFormat2 = rl1Var.c1;
                if (d > 1.5d) {
                    i5 = 2;
                }
                decimalFormat2.setMaximumFractionDigits(i5);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(L("TON " + rl1Var.c1.format(d), koVar2.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                koVar2.setText(spannableStringBuilder);
                koVar.setText("≈" + yj0.h().e(j, "USD"));
                ol1Var5.f = "USD";
                ol1Var4.a = true;
                long j3 = tL_starsRevenueStatus.current_balance.amount;
                ol1Var4.d = j3;
                rl1Var = this;
                double d2 = rl1Var.j1;
                ol1Var4.e = (long) ((j3 / 1.0E9d) * d2 * 100.0d);
                ol1Var4.f = "USD";
                ol1 ol1Var6 = ol1Var2;
                ol1Var6.a = true;
                long j4 = tL_starsRevenueStatus.overall_revenue.amount;
                ol1Var6.d = j4;
                ol1Var6.e = (long) ((j4 / 1.0E9d) * d2 * 100.0d);
                ol1Var6.f = "USD";
                rl1Var.r1 = true;
                if (tL_starsRevenueStatus.available_balance.amount > 0 && tL_starsRevenueStatus.withdrawal_enabled) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                rl1Var.D0.setVisibility(i6);
            } else {
                return;
            }
        } else {
            double d3 = rl1Var.k1;
            if (d3 != 0.0d) {
                ol1Var5.g = true;
                TL_stars.StarsAmount starsAmount3 = tL_starsRevenueStatus.available_balance;
                ol1Var5.i = starsAmount3;
                ol1Var5.j = (long) (starsAmount3.amount * d3 * 100.0d);
                int i7 = tL_starsRevenueStatus.next_withdrawal_at;
                gl1 gl1Var = rl1Var.J0;
                if (koVar2 != null && koVar != null) {
                    ol1Var = ol1Var3;
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fhb.j1(false, TextUtils.concat("XTR ", fhb.P0(starsAmount3, 0.8f, ' ')), 1.0f, null));
                    int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
                    }
                    rl1Var.G0 = starsAmount3;
                    rl1Var.H0.setText(spannableStringBuilder2);
                    rl1Var.I0.setText("≈" + yj0.h().e((long) (rl1Var.k1 * starsAmount3.amount * 100.0d), "USD"));
                    if (starsAmount3.amount > 0) {
                        i4 = 0;
                    } else {
                        i4 = 8;
                    }
                    rl1Var.N0.setVisibility(i4);
                    if (rl1Var.P0) {
                        rl1Var.O0 = true;
                        long j5 = starsAmount3.amount;
                        rl1Var.Q0 = j5;
                        String l = Long.toString(j5);
                        uu0 uu0Var = rl1Var.R0;
                        uu0Var.setText(l);
                        uu0Var.setSelection(uu0Var.getText().length());
                        i = 0;
                        rl1Var.O0 = false;
                        if (rl1Var.Q0 > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        gl1Var.setEnabled(z3);
                    } else {
                        i = 0;
                    }
                    f71 f71Var = rl1Var.M0;
                    if (f71Var != null) {
                        if (starsAmount3.amount > 0) {
                            z2 = 1;
                        } else {
                            z2 = i;
                        }
                        f71Var.setEnabled(z2);
                    }
                    rl1Var.E0 = i7;
                    wk1 wk1Var = rl1Var.i1;
                    cm.r(wk1Var);
                    wk1Var.run();
                } else {
                    ol1Var = ol1Var3;
                    i = 0;
                }
                ol1Var5.f = "USD";
                ol1Var4.g = true;
                ol1Var4.i = tL_starsRevenueStatus.current_balance;
                double d4 = rl1Var.k1;
                ol1Var4.j = (long) (starsAmount.amount * d4 * 100.0d);
                ol1Var4.f = "USD";
                ol1 ol1Var7 = ol1Var;
                ol1Var7.g = true;
                ol1Var7.i = tL_starsRevenueStatus.overall_revenue;
                ol1Var7.j = (long) (starsAmount2.amount * d4 * 100.0d);
                ol1Var7.f = "USD";
                rl1Var.r1 = true;
                LinearLayout linearLayout = rl1Var.L0;
                if (linearLayout != null) {
                    if (tL_starsRevenueStatus.withdrawal_enabled) {
                        i3 = i;
                    } else {
                        i3 = 8;
                    }
                    linearLayout.setVisibility(i3);
                }
                if (gl1Var != null) {
                    if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                        boolean z4 = g31.a;
                        i2 = 8;
                    } else {
                        i2 = i;
                    }
                    gl1Var.setVisibility(i2);
                }
            } else {
                return;
            }
        }
        qsc qscVar = rl1Var.a1;
        if (qscVar != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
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
            uu0 uu0Var = this.R0;
            if (uu0Var != null) {
                uu0Var.setHandlesColor(j6c.u0(j6c.gg, this.q0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
