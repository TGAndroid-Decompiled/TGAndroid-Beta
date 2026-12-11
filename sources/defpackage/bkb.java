package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.URLSpan;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.window.OnBackInvokedDispatcher;
import j$.util.Objects;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bkb implements nu7 {
    public static bkb H2;
    public an2 A0;
    public View A1;
    public final wib A2;
    public final pjb B0;
    public View B1;
    public boolean B2;
    public gjb C0;
    public ng8 C1;
    public boolean C2;
    public rd1 D0;
    public final lg8 D1;
    public boolean D2;
    public final v76 E;
    public final r1a E0;
    public TextureView E1;
    public ljb E2;
    public ValueAnimator F;
    public final w1c F0;
    public dg8 F1;
    public float F2;
    public wjb G;
    public final x1c G0;
    public fg8 G1;
    public ValueAnimator G2;
    public float H;
    public final fn2 H0;
    public File H1;
    public final RectF I;
    public final w1c I0;
    public ArrayList I1;
    public float J;
    public final en2 J0;
    public ArrayList J1;
    public boolean K;
    public final apc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public kgb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public rx4 N0;
    public long N1;
    public long O;
    public et3 O0;
    public boolean O1;
    public boolean P;
    public final qd9 P0;
    public int P1;
    public final po Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final yib R0;
    public boolean R1;
    public ukc S;
    public final wn4 S0;
    public boolean S1;
    public int T;
    public final wn4 T0;
    public boolean T1;
    public int U;
    public final tl5 U0;
    public float U1;
    public int V;
    public final tl5 V0;
    public int V1;
    public boolean W;
    public final ocd W0;
    public boolean W1;
    public boolean X;
    public final xl5 X0;
    public boolean X1;
    public boolean Y;
    public final qjb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final e83 a;
    public int a0;
    public final t0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final roc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final bu8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final rjb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final xib e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final os3 f1;
    public Runnable f2;
    public byte g0;
    public z99 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final ca9 h1;
    public sdb h2;
    public final ojb i0;
    public z99 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final xl5 l1;
    public boolean l2;
    public final pgb m0;
    public final xl5 m1;
    public oa6 m2;
    public final akb n;
    public final FrameLayout n0;
    public final xl5 n1;
    public lt6 n2;
    public final wn4 o0;
    public final xl5 o1;
    public ValueAnimator o2;
    public final y9a p0;
    public final cu8 p1;
    public zxa p2;
    public final kua q0;
    public final rdc q1;
    public Boolean q2;
    public final tjb r;
    public eib r0;
    public hd1 r1;
    public lib r2;
    public final yn4 s;
    public final cn0 s0;
    public mjb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public njb t1;
    public boolean t2;
    public final ly8 u0;
    public final t0c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public fjb w1;
    public xjb w2;
    public long x;
    public String x0;
    public ji9 x1;
    public boolean x2;
    public sjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public jib y2;
    public cib z0;
    public View z1;
    public t23 z2;

    public bkb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        e83 e83Var = new e83();
        this.a = e83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new po((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new cib();
        this.I1 = null;
        this.J1 = null;
        this.K1 = null;
        this.P1 = 0;
        this.Q1 = false;
        this.R1 = false;
        this.S1 = false;
        this.T1 = false;
        this.V1 = -3;
        this.X1 = false;
        bjb bjbVar = new bjb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new yx4() {
            @Override
            public final void a(vx4 vx4Var, int[] iArr) {
                qd9 qd9Var = bkb.this.P0;
                if (qd9Var != null) {
                    qd9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.E = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        am.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        akb akbVar = new akb(this, activity);
        this.n = akbVar;
        pib pibVar = new pib(this, (byte) 7);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(akbVar, pibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        yn4 yn4Var = new yn4(activity, windowManager, this.n, layoutParams);
        this.s = yn4Var;
        yn4Var.a(new jjb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        akb akbVar2 = this.n;
        tjb tjbVar = new tjb(this, activity);
        this.r = tjbVar;
        akbVar2.addView(tjbVar);
        tjb tjbVar2 = this.r;
        ojb ojbVar = new ojb(this, activity);
        this.i0 = ojbVar;
        tjbVar2.addView(ojbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new Object();
        tjb tjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        tjbVar3.addView(frameLayout);
        tjb tjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        tjbVar4.addView(frameLayout2);
        tjb tjbVar5 = this.r;
        pgb pgbVar = new pgb((byte) 1, activity, this);
        this.m0 = pgbVar;
        tjbVar5.addView(pgbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        tjb tjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        tjbVar6.addView(frameLayout3);
        e41.a(this.n, new yz((byte) 16));
        pjb pjbVar = new pjb(this, activity, this.s0, this.r, e83Var);
        this.B0 = pjbVar;
        akb akbVar3 = this.n;
        Objects.requireNonNull(akbVar3);
        pjbVar.setCancelGestures(new lab(akbVar3, (byte) 17));
        this.B0.setResetState(new jib(this, (byte) 21));
        this.i0.addView(this.B0, b1f.e(-1, -1, 119));
        this.B0.setOnClickListener(new rib(this, (byte) 13));
        ojb ojbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        ojbVar2.setBackgroundColor(i2);
        ojb ojbVar3 = this.i0;
        rj rjVar = gqc.a;
        ojbVar3.setOutlineProvider(new eqc(0, am.M(12.0f)));
        this.i0.setClipToOutline(true);
        jib jibVar = new jib(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        r63 r63Var = r63.h;
        view.s = new fn((View) view, 0L, 350L, r63Var);
        view.J = new w48(view, (byte) 18);
        view.y = jibVar;
        this.D1 = view;
        qjb qjbVar = new qjb(this, activity, this.s0, this.t0);
        this.Y0 = qjbVar;
        qjbVar.setCollageView(this.B0);
        qjb qjbVar2 = this.Y0;
        qjbVar2.w = new jib(this, (byte) 23);
        qjbVar2.setOnTapListener(new jib(this, (byte) 24));
        this.Y0.setVisibility(8);
        qjb qjbVar3 = this.Y0;
        qjbVar3.O = new jib(this, (byte) 25);
        this.i0.addView(qjbVar3, b1f.e(-1, -1, 119));
        this.i0.addView(this.D1, b1f.e(-1, -1, 119));
        akb akbVar4 = this.n;
        rjb rjbVar = new rjb(this, activity, akbVar4, akbVar4, this.r, e83Var, this.s0);
        this.d1 = rjbVar;
        rjbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new sma((byte) 19));
        e41.a(this.m0, new cz(this, (byte) 22));
        this.d1.setOnHeightUpdate(new kib(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new kib(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new kib(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new kib(this, (byte) 7));
        ly8 ly8Var = new ly8((byte) 13, activity, this);
        this.u0 = ly8Var;
        this.r.addView(ly8Var);
        t0c t0cVar = new t0c(activity, this.r, this.i0, e83Var, this.s0);
        this.a1 = t0cVar;
        t0cVar.setOnTimelineClick(new jib(this, (byte) 17));
        this.a1.setOnHeightChange(new jib(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, b1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        roc rocVar = new roc(activity);
        this.b1 = rocVar;
        rocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, b1f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, b1f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, b1f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        t0c t0cVar2 = new t0c(activity, this.r, this.i0, e83Var, this.s0);
        this.u1 = t0cVar2;
        t0cVar2.Y0 = true;
        t0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, b1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        xib xibVar = new xib(this, activity, e83Var, this.s0);
        this.e1 = xibVar;
        xibVar.setVisibility(8);
        this.m0.addView(this.e1, b1f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(jh6.M0(2131754874, null));
        wn4 wn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        wn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        wn4 wn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        wn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(jwb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new rib(this, (byte) 2));
        this.j0.addView(this.o0, b1f.e(56, 56, 51));
        this.s.a(this.o0);
        y9a y9aVar = new y9a(activity, i);
        this.p0 = y9aVar;
        y9aVar.a(false, false);
        this.p0.setOnClickListener(new tib(this, activity, (byte) 0));
        this.j0.addView(this.p0, b1f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        kua kuaVar = new kua(activity);
        this.q0 = kuaVar;
        kuaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(am.o());
        this.q0.l(jh6.M0(2131746011, null), false);
        this.q0.getPaint().setShadowLayer(am.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(am.M(144.0f));
        this.j0.addView(this.q0, b1f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, b1f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        kib kibVar = new kib(this, (byte) 8);
        akb akbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = kibVar;
        imageView2.a = i;
        imageView2.b = akbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(jwb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new jh3(imageView2, (byte) 5));
        imageView2.f = new bk2(am.M(18.0f), am.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        xl5 xl5Var = new xl5(activity, 1);
        xl5Var.o(1.0f, -71.0f);
        xl5Var.d = 2000L;
        xl5Var.V = false;
        xl5Var.I.r(true, false);
        this.l1 = xl5Var;
        xl5Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.l1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        ca9 ca9Var = this.h1;
        kgb kgbVar = this.L1;
        if (kgbVar != null && kgbVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        ca9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(jwb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new rib(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(jwb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new rib(this, (byte) 4));
        this.k0.addView(this.k1, b1f.r(46, 56, 53));
        this.k0.addView(this.h1, b1f.r(46, 56, 53));
        this.k0.addView(this.f1, b1f.e(46, 56, 53));
        w1c w1cVar = new w1c(activity);
        this.F0 = w1cVar;
        w1cVar.setBackground(jwb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new rib(this, (byte) 5));
        this.F0.setOnLongClickListener(new xt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, b1f.e(56, 56, 53));
        x1c x1cVar = new x1c(activity);
        this.G0 = x1cVar;
        x1cVar.setContentDescription(jh6.M0(2131754882, null));
        this.G0.setOnClickListener(new rib(this, (byte) 6));
        boolean g0 = ku3.g0(activity);
        x1c x1cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        x1cVar2.setVisibility(i4);
        x1c x1cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        x1cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, b1f.e(56, 56, 53));
        ?? w1cVar2 = new w1c(activity);
        this.H0 = w1cVar2;
        w1cVar2.setContentDescription(jh6.M0(2131754891, null));
        this.H0.setBackground(jwb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (an2) an2.a().get(6);
        }
        this.H0.setOnClickListener(new rib(this, (byte) 7));
        this.H0.a(new bn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, b1f.e(56, 56, 53));
        w1c w1cVar3 = new w1c(activity);
        this.I0 = w1cVar3;
        w1cVar3.setContentDescription(jh6.M0(2131754890, null));
        this.I0.setBackground(jwb.f0(553648127, 1, -1));
        this.I0.a(new bn2(new an2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new rib(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, b1f.e(56, 56, 53));
        en2 en2Var = new en2(activity, this.s);
        this.J0 = en2Var;
        en2Var.a.z0(6);
        this.J0.setSelected((an2) null);
        this.J0.setOnLayoutClick(new kib(this, (byte) 9));
        this.j0.addView(this.J0, b1f.e(-1, 56, 53));
        xl5 xl5Var2 = new xl5(activity, 1);
        xl5Var2.o(1.0f, -20.0f);
        xl5Var2.d = 5000L;
        xl5Var2.j(true);
        xl5Var2.u(jh6.M0(2131744289, null));
        xl5Var2.r0 = new fta((byte) 7);
        this.m1 = xl5Var2;
        xl5Var2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.m1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        xl5 xl5Var3 = new xl5(activity, 2);
        xl5Var3.o(0.0f, 28.0f);
        xl5Var3.d = 5000L;
        xl5Var3.q(true);
        this.n1 = xl5Var3;
        this.j0.addView(xl5Var3, b1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        xl5 xl5Var4 = new xl5(activity, 1);
        xl5Var4.o(1.0f, -20.0f);
        xl5Var4.d = 5000L;
        xl5Var4.u(jh6.M0(2131744277, null));
        this.o1 = xl5Var4;
        xl5Var4.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        this.j0.addView(this.o1, b1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new fn((View) view2, 0L, 250L, r63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        ho hoVar = new ho(false, true, true);
        view2.c = hoVar;
        hoVar.n(0.3f, 250L, r63Var);
        hoVar.w(am.M(13.0f));
        hoVar.u(-1);
        hoVar.x(am.o());
        hoVar.setCallback(view2);
        hoVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, b1f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.N();
        qd9 qd9Var = new qd9(activity);
        this.P0 = qd9Var;
        qd9Var.setDelegate(bjbVar);
        qd9 qd9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        qd9Var2.o0 = -1.0f;
        qd9Var2.p0 = z;
        qd9Var2.invalidate();
        this.l0.addView(this.P0, b1f.e(-1, 100, 87));
        this.s.a(this.P0);
        qd9 qd9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        qd9Var3.e(true, f2);
        l61 l61Var = new l61(e83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(jh6.M0(2131748515, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, b1f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new rib(this, (byte) 9));
        xl5 xl5Var5 = new xl5(activity, 3);
        xl5Var5.q(true);
        xl5Var5.u(jh6.M0(2131744287, null));
        xl5Var5.h = am.M(320.0f);
        xl5Var5.d = 5000L;
        xl5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = xl5Var5;
        this.l0.addView(xl5Var5, b1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ocd ocdVar = new ocd(activity);
        this.W0 = ocdVar;
        ocdVar.N = false;
        ocdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, b1f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new pib(this, (byte) 8));
        ocd ocdVar2 = this.W0;
        this.U1 = 0.0f;
        ocdVar2.b(false, 0.0f);
        r1a r1aVar = new r1a(activity, i, new jib(this, (byte) 20));
        this.E0 = r1aVar;
        r1aVar.c = new kib(this, (byte) 10);
        this.l0.addView(r1aVar, b1f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        yib yibVar = new yib(this, activity);
        this.R0 = yibVar;
        yibVar.setOnSwitchModeListener(new kib(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new kib(this, (byte) 12));
        this.n0.addView(this.R0, b1f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(jh6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(jwb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, b1f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new rib(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(jh6.M0(2131748517, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(jwb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, b1f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new rib(this, (byte) 11));
        tl5 tl5Var = new tl5(activity);
        this.U0 = tl5Var;
        this.n0.addView(tl5Var, b1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        tl5 tl5Var2 = new tl5(activity);
        this.V0 = tl5Var2;
        tl5Var2.a.t(jh6.M0(2131744276, null), false, true);
        tl5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, b1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(e83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(jh6.M0(2131744262, null), false, true);
        this.v1.setOnClickListener(new rib(this, (byte) 12));
        this.n0.addView(this.v1, b1f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, b1f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, jh6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, jh6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, jh6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, jh6.M0(2131751658, null));
        frameLayout5.a(4, 2131232293, jh6.M0(2131754806, null));
        String M0 = jh6.M0(2131745290, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        au8 au8Var = new au8(frameLayout5, activity, M0, true);
        frameLayout5.c = au8Var;
        au8Var.setContentDescription(jh6.M0(2131745290, null));
        frameLayout5.addView(frameLayout5.c, b1f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new kib(this, (byte) 13));
        this.n0.addView(this.c1, b1f.e(-1, 52, 23));
        rdc rdcVar = new rdc(activity);
        this.q1 = rdcVar;
        rdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, b1f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cu8 cu8Var = new cu8(activity, i, e83Var);
        this.p1 = cu8Var;
        this.i0.addView(cu8Var, b1f.e(-1, -1, 119));
        m0(false);
    }

    public static bkb D(Activity activity, int i) {
        bkb bkbVar = H2;
        if (bkbVar != null && (bkbVar.b != activity || bkbVar.c != i)) {
            bkbVar.p(false);
            bkbVar = null;
            H2 = null;
        }
        if (bkbVar == null) {
            bkb bkbVar2 = new bkb(activity, i);
            H2 = bkbVar2;
            return bkbVar2;
        }
        return bkbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = j10.e(context, 2131232799);
        int M = am.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new kjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        bkb bkbVar = H2;
        if (bkbVar != null) {
            bkbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        kgb kgbVar = this.L1;
        if (kgbVar != null) {
            return kgbVar.r();
        }
        return 1;
    }

    public final String B() {
        gjb gjbVar = this.C0;
        if (gjbVar != null && gjbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final et3 C() {
        if (this.O0 == null) {
            et3 et3Var = new et3(this.b);
            this.O0 = et3Var;
            this.l0.addView(et3Var, b1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        gjb gjbVar = this.C0;
        if (gjbVar != null && gjbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                ArrayList arrayList = this.v2;
                if (this.u2 + 1 >= arrayList.size()) {
                    i = 0;
                } else {
                    i = this.u2 + 1;
                }
                return (String) arrayList.get(i);
            }
            return this.C0.getCameraSession().getNextFlashMode();
        }
        return null;
    }

    public final ImageView F() {
        if (this.j1 == null) {
            z99 z99Var = new z99(2131624238, am.M(28.0f), am.M(28.0f), true, null);
            this.i1 = z99Var;
            z99Var.h = true;
            kgb kgbVar = this.L1;
            if (kgbVar != null && kgbVar.y0) {
                z99Var.I(35);
                this.i1.L(36);
            } else {
                z99Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int w0 = jwb.w0(jwb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(jwb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new rib(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, b1f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        fjb fjbVar = this.w1;
        if (fjbVar == null) {
            return;
        }
        this.w2 = null;
        fjbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-am.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(am.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-am.M(32.0f));
        this.w1.setVisibility(8);
    }

    public final boolean H() {
        float f;
        if (this.B0.i()) {
            f = this.B0.getFilledProgress();
        } else {
            f = 0.0f;
        }
        if (!this.b2 && f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        rx4 rx4Var;
        if (!this.X && (rx4Var = this.N0) != null) {
            if (rx4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (am.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + am.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            sdb sdbVar = this.h2;
            if (sdbVar != null) {
                am.r(sdbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new sdb(this, runnable, (byte) 26);
            qjb qjbVar = this.Y0;
            qjbVar.setAlpha(0.0f);
            qjbVar.setVisibility(0);
            qjbVar.n(this.L1, this.h2, j);
            qjbVar.q(this.L1, false);
            am.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.L():boolean");
    }

    public final void M(int i, int i2) {
        long j;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        qd9 qd9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            qd9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        rjb rjbVar = this.d1;
        pgb pgbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pgbVar.setVisibility(i8);
            rjbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        roc rocVar = this.b1;
        qjb qjbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            pgbVar.setVisibility(i5);
            this.h1.setVisibility(8);
            this.k1.setVisibility(8);
            this.f1.setVisibility(8);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            qjbVar.setVisibility(i6);
            this.a1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            if (i2 == 2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            this.q0.setVisibility(i7);
            v();
            rdc rdcVar = this.q1;
            rdcVar.setAlpha(0.0f);
            rdcVar.setVisibility(8);
            rocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        lg8 lg8Var = this.D1;
        if (i2 == 1) {
            kgb kgbVar = this.L1;
            if (kgbVar == null || !kgbVar.n) {
                t();
                G();
            }
            if (lg8Var != null) {
                lg8Var.setAllowTouch(false);
            }
            qjbVar.x(2, false);
            qjbVar.x(3, false);
            qjbVar.x(4, false);
            qjbVar.x(5, false);
            qjbVar.x(7, false);
            kgb kgbVar2 = this.L1;
            j = 0;
            if (kgbVar2 != null && kgbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            rocVar.setVisibility(i4);
            pgbVar.setAlpha(1.0f);
            pgbVar.setTranslationY(0.0f);
            kgb kgbVar3 = this.L1;
            if (kgbVar3 == null || kgbVar3.J0 == 0) {
                i9 = 0;
            }
            rjbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            et3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            kf3 kf3Var = C.h;
            if (kf3Var != null) {
                am.r(kf3Var);
            }
            kf3 kf3Var2 = new kf3(C, (byte) 18);
            C.h = kf3Var2;
            am.g3(kf3Var2, 3500L);
            qd9Var.h();
        }
        this.W1 = false;
        if (lg8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            lg8Var.setAllowTouch(z2);
        }
        if (rjbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            rjbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            rx6.d0(i10).D(0);
            rx6.d0(i10).Y0(false, true, false, 0);
            rx6.d0(i10).Y0(false, true, false, 2);
            meb O1 = li7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            li7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            ojb ojbVar = this.i0;
            ojbVar.setAlpha(1.0f);
            ojbVar.setTranslationX(0.0f);
            ojbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        jib jibVar = this.y2;
        if (jibVar != null) {
            jibVar.run();
            this.y2 = null;
        } else {
            P();
        }
        kgb kgbVar = this.L1;
        if (kgbVar != null) {
            if (kgbVar.n) {
                t();
                G();
                r();
            } else if (kgbVar.u) {
                if (kgbVar.K) {
                    this.Y0.t(kgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        hi9 hi9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new jib(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null) {
            rjbVar.f.v();
        }
        qd9 qd9Var = this.P0;
        if (qd9Var != null) {
            qd9Var.h();
        }
        cu8 cu8Var = this.p1;
        if (cu8Var != null) {
            meb O1 = li7.s1(cu8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(djc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            cu8Var.b = O1.b.m() + i + 1;
            cu8Var.c.invalidate();
        }
        fjb fjbVar = this.w1;
        if (fjbVar != null && (hi9Var = fjbVar.o0.d) != null) {
            hi9Var.postRunnable(hi9Var.x);
        }
        qjb qjbVar = this.Y0;
        if (qjbVar != null) {
            qjbVar.x(0, false);
        }
        jt3 jt3Var = li7.s1(this.c).O1().w;
        if (!jt3Var.c && !jt3Var.d) {
            jt3Var.d = true;
            ft3 ft3Var = new ft3(jt3Var, (byte) 1);
            zk7 a0 = zk7.a0(jt3Var.a);
            a0.a.b(new pf7((Object) a0, false, (Object) ft3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        fjb fjbVar;
        mjb mjbVar;
        njb njbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        fjb fjbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (fjbVar2 = this.w1) != null) {
            fjbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.d1.setVisibility(8);
            if (i2 == 2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            this.h1.setVisibility(i3);
            if (i2 == 2) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            this.k1.setVisibility(i4);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            this.f1.setVisibility(i5);
            ImageView imageView = this.j1;
            if (imageView != null) {
                if (i2 == 2) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                imageView.setVisibility(i7);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            this.a1.setVisibility(i6);
            this.q0.setVisibility(8);
        }
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        this.Y0.setAllowCropping(z);
        if ((i2 == 0 || i == 0) && (fjbVar = this.w1) != null) {
            fjbVar.D0.setLayerType(0, null);
        }
        lg8 lg8Var = this.D1;
        if (lg8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            lg8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            mjb mjbVar2 = this.s1;
            if (mjbVar2 != null) {
                mjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (mjbVar = this.s1) != null) {
            mjbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            mjb mjbVar3 = this.s1;
            mjbVar3.y = null;
            p53 p53Var = mjbVar3.f;
            p53Var.M = null;
            p53Var.d = null;
            p53Var.K = false;
            mjbVar3.d.setVisibility(8);
            mjbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            njb njbVar2 = this.t1;
            if (njbVar2 != null) {
                njbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (njbVar = this.t1) != null) {
            njbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            njb njbVar3 = this.t1;
            njbVar3.b = null;
            p53 p53Var2 = njbVar3.h;
            p53Var2.M = null;
            p53Var2.d = null;
            p53Var2.K = false;
            njbVar3.e.setVisibility(8);
            njbVar3.setVisibility(8);
        }
    }

    public final void R(vjb vjbVar) {
        ty n;
        akb akbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (li7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (akbVar = this.n) != null && akbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, akbVar, layoutParams);
            windowManager.addView(akbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = li7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (vjbVar != null) {
            this.G = vjbVar;
            this.K = vjbVar.a;
            rectF.set(vjbVar.c);
            this.H = vjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = am.q;
            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        e(1.0f, true, new jib(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ujb ujbVar, kgb kgbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (li7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = kgbVar;
        this.P1 = kgbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ujbVar != null) {
            this.G = ujbVar;
            this.K = ujbVar.a;
            rectF.set(ujbVar.c);
            this.H = ujbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = am.q;
            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        kgb kgbVar2 = this.L1;
        if (kgbVar2 != null) {
            this.d1.setText(kgbVar2.C0);
        }
        K(new jib(this, (byte) 2), j);
        if (this.L1.b0) {
            i3 = 2;
        }
        J(i3, false);
        l0(-1, false, false);
        this.c1.b(false, false);
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void T() {
        qjb qjbVar = this.Y0;
        if (qjbVar != null) {
            qjbVar.x(4, true);
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null) {
            rjbVar.z();
        }
        os8 os8Var = new os8((e) new hjb(this, (byte) 1), 14, false);
        os8Var.setOnDismissListener(new uib(this, (byte) 1));
        os8Var.show();
    }

    public final void U(ujb ujbVar, kgb kgbVar) {
        int i;
        boolean z;
        int i2;
        ty n;
        akb akbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (li7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (akbVar = this.n) != null && akbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            am.v3(windowManager, akbVar, layoutParams);
            windowManager.addView(akbVar, layoutParams);
            g0();
        }
        this.L1 = kgbVar;
        gib.a(i3, kgbVar);
        kgb kgbVar2 = this.L1;
        if (kgbVar2 != null && kgbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (kgbVar2 != null && kgbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = li7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ujbVar != null) {
            this.G = ujbVar;
            this.K = ujbVar.a;
            rectF.set(ujbVar.c);
            this.H = ujbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = am.q;
            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        tjb tjbVar = this.r;
        tjbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        tjbVar.setTranslationX(0.0f);
        tjbVar.setTranslationY(0.0f);
        tjbVar.b(0.0f);
        tjbVar.setScaleX(1.0f);
        tjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        am.h2(this.b);
        kgb kgbVar3 = this.L1;
        if (kgbVar3 != null) {
            this.d1.setText(kgbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new jib(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ji9 ji9Var = this.x1;
        if (ji9Var != null) {
            ji9Var.bringToFront();
        }
        View view = this.y1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.z1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.A1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.B1;
        if (view4 != null) {
            view4.bringToFront();
        }
        rdc rdcVar = this.q1;
        if (rdcVar != null) {
            rdcVar.bringToFront();
        }
        lg8 lg8Var = this.D1;
        if (lg8Var != null) {
            lg8Var.bringToFront();
        }
        dg8 dg8Var = this.F1;
        if (dg8Var != null) {
            dg8Var.bringToFront();
        }
        fg8 fg8Var = this.G1;
        if (fg8Var != null) {
            fg8Var.bringToFront();
        }
        cu8 cu8Var = this.p1;
        if (cu8Var != null) {
            cu8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(kgb kgbVar, boolean z) {
        File file;
        View view;
        float f;
        kgb kgbVar2;
        boolean z2;
        int i;
        if (kgbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = kgbVar.O0;
            } else {
                file = kgbVar.N0;
            }
            if (file != null) {
                file.delete();
            }
            if (this.B0.i()) {
                view = this.B0;
            } else {
                view = this.Y0;
            }
            if (z) {
                f = 0.33333334f;
            } else {
                f = 1.0f;
            }
            int width = (int) (view.getWidth() * f);
            Bitmap createBitmap = Bitmap.createBitmap(width, (int) (view.getHeight() * f), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(createBitmap);
            canvas.save();
            canvas.scale(f, f);
            am.n0 = true;
            view.draw(canvas);
            am.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            smc textureView = this.Y0.getTextureView();
            if (kgbVar.K && !kgbVar.u && textureView != null) {
                Bitmap bitmap = textureView.getBitmap();
                Matrix transform = textureView.getTransform(null);
                if (transform != null) {
                    Matrix matrix = new Matrix(transform);
                    matrix.postScale(f, f);
                    transform = matrix;
                }
                canvas.drawBitmap(bitmap, transform, paint);
                bitmap.recycle();
            }
            File file2 = kgbVar.Q0;
            if (file2 != null) {
                try {
                    Bitmap decodeFile = BitmapFactory.decodeFile(file2.getPath());
                    canvas.save();
                    float width2 = width / decodeFile.getWidth();
                    canvas.scale(width2, width2);
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint);
                    canvas.restore();
                    decodeFile.recycle();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
            File file3 = kgbVar.P0;
            if (file3 != null) {
                try {
                    Bitmap decodeFile2 = BitmapFactory.decodeFile(file3.getPath());
                    canvas.save();
                    float width3 = width / decodeFile2.getWidth();
                    canvas.scale(width3, width3);
                    canvas.drawBitmap(decodeFile2, 0.0f, 0.0f, paint);
                    canvas.restore();
                    decodeFile2.recycle();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
            }
            fjb fjbVar = this.w1;
            if (fjbVar != null && fjbVar.r0 != null) {
                canvas.save();
                canvas.scale(f, f);
                fjb fjbVar2 = this.w1;
                fjbVar2.i0 = true;
                g48 g48Var = fjbVar2.r0;
                g48Var.a = true;
                g48Var.draw(canvas);
                fjb fjbVar3 = this.w1;
                fjbVar3.r0.a = false;
                fjbVar3.i0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = kgb.w(this.c, "jpg");
            if (z) {
                kgbVar2 = kgbVar;
                z2 = z;
                Utilities.g.b(new ig7(this, createBitmap, z2, w, kgbVar2, (byte) 22));
            } else {
                kgbVar2 = kgbVar;
                z2 = z;
                try {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    if (z2) {
                        i = 95;
                    } else {
                        i = 99;
                    }
                    createBitmap.compress(compressFormat, i, new FileOutputStream(w));
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
            }
            if (!z2) {
                kgbVar2.N0 = w;
            }
            kgbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        ty n;
        int size;
        char c;
        View[] viewPages;
        ngc[] ngcVarArr;
        eib eibVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (eibVar != null) {
            eibVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            os3 os3Var = this.f1;
            os3Var.getClass();
            os3Var.c(jh6.N0("VideoConvertFail"));
            gy0Var.a();
            au8 au8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            am.D3(i, au8Var, null);
            return;
        }
        rjb rjbVar = this.d1;
        if (rjbVar != null && rjbVar.o()) {
            gy0Var.a();
            io ioVar = rjbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            am.D3(i2, ioVar, null);
            rjbVar.e();
            return;
        }
        kgb kgbVar = this.L1;
        int i3 = this.c;
        if ((kgbVar == null || (!kgbVar.g && kgbVar.J0 == 0)) && (n = li7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = li7.s1(i3).m5();
        e83 e83Var = this.a;
        char c2 = 1;
        if (rjbVar != null && !this.L1.D0) {
            CharSequence text = rjbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((cvb[]) spannable.getSpans(0, text.length(), cvb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, e83Var).Q(2131624344, 36, am.Q2(jh6.M0(2131744154, null), jwb.Xc, 0, new vib(this, (byte) 1), e83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    am.D3(i4, rjbVar, null);
                    return;
                }
            }
        }
        kgb kgbVar2 = this.L1;
        if (!kgbVar2.g && kgbVar2.J0 == 0) {
            if (this.O != 0) {
                kgbVar2.v0 = li7.s1(i3).j1(this.O);
            }
            qjb qjbVar = this.Y0;
            qjbVar.x(3, true);
            eib eibVar2 = new eib(this.b, this.L1.I0, e83Var);
            eibVar2.M0(this.L1.E0);
            eibVar2.L0(this.L1.v0);
            eibVar2.v1 = this.N;
            eibVar2.K1 = new kib(this, (byte) 15);
            eibVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            eibVar2.I0(size);
            eibVar2.G0(false);
            CharSequence text2 = rjbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (ngc ngcVar : (ngc[]) ((Spanned) text2).getSpans(0, text2.length(), ngc.class)) {
                    if (ngcVar != null) {
                        try {
                            TLRPC.User X1 = li7.s1(i3).X1(Long.valueOf(Long.parseLong(ngcVar.getURL())));
                            if (X1 != null && !rjc.D(X1) && rjc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(rjc.p(X1));
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (text2 != null) {
                int i5 = 0;
                int i6 = -1;
                while (i5 < text2.length()) {
                    char charAt = text2.charAt(i5);
                    char c3 = c2;
                    if (charAt == '@') {
                        i6 = i5 + 1;
                    } else if (charAt == ' ') {
                        if (i6 != -1) {
                            String charSequence = text2.subSequence(i6, i5).toString();
                            TLObject c22 = li7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !rjc.D(user) && user.id != 777000 && !rjc.B(user) && !arrayList2.contains(charSequence)) {
                                    arrayList2.add(charSequence);
                                }
                            }
                        }
                        i6 = -1;
                    }
                    i5++;
                    c2 = c3;
                }
                c = c2;
                if (i6 != -1) {
                    String charSequence2 = text2.subSequence(i6, text2.length()).toString();
                    TLObject c23 = li7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !rjc.D(user2) && user2.id != 777000 && !rjc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            eibVar2.I1 = arrayList2;
            eibVar2.M1 = new kib(this, (byte) 16);
            eibVar2.N1 = new kib(this, (byte) 17);
            eibVar2.J1 = new pib(this, (byte) 11);
            this.r0 = eibVar2;
            kgb kgbVar3 = this.L1;
            if (kgbVar3.K) {
                if (qjbVar != null && !kgbVar3.f0 && this.g0 != 2) {
                    kgbVar3.e0 = qjbVar.getCurrentPosition();
                    xkc kibVar = new kib(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = qjbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    qjbVar.g(kibVar, viewArr);
                }
                eib eibVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                jib jibVar = new jib(this, (byte) 27);
                if (bitmap != null) {
                    eibVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                eibVar3.R1 = bitmapDrawable;
                eibVar3.S1 = jibVar;
                rs1 rs1Var = eibVar3.h1;
                if (rs1Var != null) {
                    for (View view3 : rs1Var.getViewPages()) {
                        if (view3 instanceof zhb) {
                            zhb zhbVar = (zhb) view3;
                            zhbVar.h(false);
                            zhbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new uib(this, (byte) 0));
            this.r0.show();
            return;
        }
        kgbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(wjb wjbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (wjbVar != null) {
            this.G = wjbVar;
            this.K = wjbVar.a;
            rectF.set(wjbVar.c);
            this.H = wjbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = am.q;
            rectF.set(0.0f, am.M(100.0f), point.x, am.M(100.0f) + point.y);
            this.H = am.M(8.0f);
        }
        boolean z = this.K;
        if (!z && z) {
            i = -14737633;
        }
        this.i0.setBackgroundColor(i);
    }

    public final boolean Z() {
        Activity activity = this.b;
        if (activity != null && activity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            activity.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 112);
            return false;
        }
        return true;
    }

    public final void a0(boolean z) {
        boolean z2;
        if (!this.x2 || z) {
            this.t2 = false;
            Activity activity = this.b;
            if (activity != null) {
                if (activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.t2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(2131232799).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    zo2 zo2Var = new zo2(new ColorDrawable(-14540254), mutate);
                    int M = am.M(64.0f);
                    int M2 = am.M(64.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.B0.setCameraThumb(zo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = jwb.L5;
                        alertDialog$Builder.l(2131624120, 72, jwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = am.V2(jh6.M0(2131746966, null));
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.U = V2;
                        alertDialog$Builder.j(jh6.M0(2131746958, null), new pib(this, (byte) 5));
                        alertDialog$Builder.g(jh6.M0(2131751731, null), null);
                        ceVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, 111);
                    this.x2 = true;
                }
            }
            if (!this.t2) {
                if (CameraController.getInstance().isCameraInitied()) {
                    q();
                } else {
                    CameraController.getInstance().initCamera(new jib(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = zx4.a().c;
        wib wibVar = this.A2;
        if (!arrayList.contains(wibVar)) {
            arrayList.add(wibVar);
        }
        int i = this.c;
        ru7.f(i).a(this, ru7.D5);
        ru7.f(i).a(this, ru7.e3);
    }

    public final void b0(Runnable runnable) {
        gjb gjbVar = this.C0;
        if (gjbVar != null && gjbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new j0b(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 25));
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.k2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k2 = null;
        }
        this.l2 = false;
        tjb tjbVar = this.r;
        float f = tjbVar.a;
        float f2 = tjbVar.b;
        tjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 7));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(r63.h);
        this.k2.addListener(new djb(this, (byte) 0));
        this.k2.start();
    }

    public final void c0(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        float f = 0.0f;
        int i = 0;
        if (z2) {
            view.setVisibility(0);
            ViewPropertyAnimator animate = view.animate();
            if (z) {
                f = 1.0f;
            }
            animate.alpha(f).setUpdateListener(new ejb(this, (byte) 1)).setListener(new mx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(r63.h).start();
            return;
        }
        view.animate().cancel();
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        if (z) {
            f = 1.0f;
        }
        view.setAlpha(f);
        n0();
    }

    public final void d(boolean z) {
        float height;
        boolean z2;
        int i;
        et3 et3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            rx4 rx4Var = this.N0;
            if (rx4Var == null) {
                if (z) {
                    s(false);
                }
                rx4Var = this.N0;
                if (rx4Var == null) {
                    return;
                }
            }
            if (rx4Var.V) {
                this.r2 = new lib(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            zxa zxaVar = this.p2;
            if (zxaVar != null) {
                zxaVar.d();
                this.p2 = null;
            }
            rx4 rx4Var2 = this.N0;
            if (rx4Var2 == null) {
                if (z) {
                    s(false);
                }
                rx4Var2 = this.N0;
                if (rx4Var2 == null) {
                    return;
                }
            }
            rx4Var2.L = false;
            if (z && (et3Var = this.O0) != null) {
                et3Var.a(false);
            }
            int i2 = 4;
            tjb tjbVar = this.r;
            if (tjbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                tjbVar.setImportantForAccessibility(i);
            }
            rx4 rx4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            rx4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            akb akbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (akbVar.getHeight() - this.N0.h()) + (am.n * 2.5f);
            }
            akbVar.getHeight();
            rx4 rx4Var4 = this.N0;
            rx4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                zxa zxaVar2 = new zxa(rx4Var4, zxa.p, height);
                this.p2 = zxaVar2;
                zxaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new qib(this, (byte) 0));
                this.o2.addListener(new djb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(r63.h);
                this.o2.start();
                if (!this.T1) {
                    this.m2 = null;
                }
            }
            if (!z && this.g0 == 0 && !this.t2) {
                q();
            }
        }
    }

    public final void d0(boolean z) {
        WindowManager.LayoutParams layoutParams = this.h;
        if (z) {
            layoutParams.flags |= 128;
        } else {
            layoutParams.flags &= -129;
        }
        try {
            this.f.updateViewLayout(this.n, layoutParams);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        tjb tjbVar = this.r;
        if (z) {
            this.Q.d();
            ru7.e().k(ru7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new qib(this, (byte) 5));
            this.F.addListener(new vn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(r63.h);
            } else if (f <= 0.0f && tjbVar.a >= am.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(r63.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(r63.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new eb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        tjbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        w1c w1cVar = this.F0;
        w1cVar.clearAnimation();
        gjb gjbVar = this.C0;
        if ((gjbVar != null && gjbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(w1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    w1cVar.setContentDescription(jh6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            w1cVar.setContentDescription(jh6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                w1cVar.setContentDescription(jh6.M0(2131754909, null));
                i = 2131231761;
            }
            w1cVar.setContentDescription(jh6.M0(2131754910, null));
            i = 2131231760;
        }
        if (w1cVar.n != i) {
            w1cVar.n = i;
            ValueAnimator valueAnimator = w1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                w1cVar.r = null;
            }
            w1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(w1cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        en2 en2Var;
        if (z) {
            xl5 xl5Var = this.m1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            xl5 xl5Var2 = this.n1;
            if (xl5Var2 != null) {
                xl5Var2.f(true);
            }
            xl5 xl5Var3 = this.l1;
            if (xl5Var3 != null) {
                xl5Var3.f(true);
            }
            xl5 xl5Var4 = this.X0;
            if (xl5Var4 != null) {
                xl5Var4.f(true);
            }
        }
        if (this.b2 == z && this.c2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.a2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.a2 = null;
        }
        this.b2 = z;
        this.c2 = H();
        if (z && (en2Var = this.J0) != null && en2Var.e) {
            en2Var.a(false, z2);
        }
        m0(z2);
        yib yibVar = this.R0;
        tl5 tl5Var = this.V0;
        tl5 tl5Var2 = this.U0;
        float f3 = 0.6f;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.a2 = animatorSet2;
            Property property = View.ALPHA;
            if (z && this.g0 == 0 && !H()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(tl5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = am.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(tl5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(tl5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = am.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(tl5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yibVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = am.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(yibVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(r63.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tl5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = am.M(16.0f);
        }
        tl5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        tl5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = am.M(16.0f);
        }
        tl5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        yibVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = am.M(16.0f);
        }
        yibVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        z99 z99Var = this.g1;
        if (z99Var == null) {
            z99 z99Var2 = new z99(2131624090, am.M(28.0f), am.M(28.0f), true, null);
            this.g1 = z99Var2;
            z99Var2.G *= 1.5f;
            z99Var = z99Var2;
        }
        this.h1.setAnimation(z99Var);
        z99 z99Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            z99Var3.J(i, false, false);
        } else if (z) {
            if (z99Var3.b0 > 20) {
                z99Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = z99Var3.b0;
            if (i2 != 0 && i2 < 43) {
                z99Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        kgb kgbVar;
        Runnable runnable2;
        qjb qjbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ng8 ng8Var = this.C1;
        if (ng8Var != null && (kgbVar = this.L1) != null) {
            kgbVar.j |= ng8Var.a();
            kgb kgbVar2 = this.L1;
            ng8 ng8Var2 = this.C1;
            File file = kgbVar2.Z0;
            if (file != null) {
                file.delete();
                kgbVar2.Z0 = null;
            }
            xt6 savedFilterState = ng8Var2.getSavedFilterState();
            kgbVar2.a1 = savedFilterState;
            if (!kgbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ng8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = kgbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, kgbVar2.k0 / 2.0f, kgbVar2.l0 / 2.0f);
                        matrix.postRotate(-kgbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        kgbVar2.n0.preScale(kgbVar2.k0 / createBitmap.getWidth(), kgbVar2.l0 / createBitmap.getHeight());
                        kgbVar2.k0 = createBitmap.getWidth();
                        kgbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = kgbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            kgbVar2.Z0.delete();
                        }
                        String k = kgb.k(kgbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = kgbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        kgbVar2.Z0 = kgb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(kgbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new nh7(kgbVar2, createBitmap, z, runnable2, (byte) 17));
                        }
                    }
                }
                runnable2 = runnable;
            } else {
                runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
            if (runnable2 == null) {
                kgb kgbVar3 = this.L1;
                if (!kgbVar3.K && (qjbVar = this.Y0) != null) {
                    qjbVar.set(kgbVar3);
                }
            }
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void g0() {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT < 33 || (findOnBackInvokedDispatcher = this.n.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            ojb ojbVar = this.i0;
            if (ojbVar.getMeasuredWidth() > 0 && ojbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, ojbVar.getMeasuredWidth() / 2.0f, ojbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(ojbVar.getMeasuredWidth() / ojbVar.getMeasuredHeight(), ojbVar.getMeasuredHeight() / ojbVar.getMeasuredWidth(), ojbVar.getMeasuredWidth() / 2.0f, ojbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / ojbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / ojbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(ojbVar.getMeasuredWidth() / this.L1.i0, ojbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(ty tyVar, boolean z) {
        if (this.B2) {
            return;
        }
        da6 da6Var = new da6(tyVar.b(), this.c, null, this.b, new hjb(this, (byte) 0));
        da6Var.O1 = A();
        da6Var.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        da6Var.show();
    }

    public final void i() {
        fd8 fd8Var;
        if (this.K) {
            ojb ojbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(ojbVar.getLeft(), ojbVar.getTop(), ojbVar.getMeasuredWidth(), ojbVar.getMeasuredHeight());
            tjb tjbVar = this.r;
            rectF.offset(tjbVar.getX(), tjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            am.Y1(f, rectF2, rectF, rectF3);
            ojbVar.setAlpha(this.J);
            ojbVar.setTranslationX((rectF3.left - ojbVar.getLeft()) - tjbVar.getX());
            ojbVar.setTranslationY((rectF3.top - ojbVar.getTop()) - tjbVar.getY());
            wjb wjbVar = this.G;
            if (wjbVar != null && (fd8Var = wjbVar.f) != null) {
                fd8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            ojbVar.setScaleX(rectF3.width() / ojbVar.getMeasuredWidth());
            ojbVar.setScaleY(rectF3.height() / ojbVar.getMeasuredHeight());
            this.j0.setAlpha(this.J);
            this.l0.setAlpha(this.J);
            this.m0.setAlpha(this.J);
            if (this.g0 == 2) {
                this.v1.setAlpha(this.J);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.e2 != z) {
            this.e2 = z;
            float f = 0.0f;
            apc apcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = apcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(r63.h).withEndAction(new lib(this, z, (byte) 2)).start();
                return;
            }
            apcVar.clearAnimation();
            if (z) {
                f = 1.0f;
            }
            this.K0.setAlpha(f);
            if (!z) {
                this.K0.b(false, false);
            }
        }
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        ocd ocdVar = this.W0;
        if (ocdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                am.r(runnable);
            }
            jib jibVar = new jib(this, (byte) 29);
            this.f2 = jibVar;
            am.g3(jibVar, 2000L);
        } else if (ocdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            ocdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                ocdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ocdVar, property, f));
            this.g2.addListener(new z8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                vib vibVar = new vib(this, (byte) 0);
                this.f2 = vibVar;
                am.g3(vibVar, 2000L);
            }
        }
    }

    public final void k() {
        kgb kgbVar;
        boolean z;
        if (this.w1 != null && (kgbVar = this.L1) != null && kgbVar.u) {
            File file = kgbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                kgbVar = this.L1;
                kgbVar.W0 = null;
            }
            kgbVar.W0 = kgb.w(this.c, "webp");
            fjb fjbVar = this.w1;
            kgb kgbVar2 = this.L1;
            ArrayList arrayList = kgbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = fjbVar.k0(arrayList, false, false, true, z, kgbVar2);
            try {
                try {
                    k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                    if (k0.isRecycled()) {
                        return;
                    }
                } catch (Throwable th) {
                    if (k0 != null && !k0.isRecycled()) {
                        k0.recycle();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                this.L1.W0 = null;
                if (k0 == null || k0.isRecycled()) {
                    return;
                }
            }
            k0.recycle();
        }
    }

    public final void k0() {
        eib eibVar = this.r0;
        if (eibVar != null) {
            eibVar.dismiss();
            this.r0 = null;
        }
        eib eibVar2 = new eib(this.b, 86400, this.a);
        eibVar2.K0();
        eibVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = li7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        eibVar2.L0(inputPeer);
        eibVar2.v1 = this.N;
        eibVar2.K1 = new kib(this, (byte) 19);
        eibVar2.z0(false);
        eibVar2.I0(1);
        eibVar2.G0(false);
        eibVar2.M1 = new kib(this, (byte) 20);
        eibVar2.J1 = new pib(this, (byte) 12);
        this.r0 = eibVar2;
        eibVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.l0(int, boolean, boolean):void");
    }

    public final void m() {
        boolean z;
        if (this.L == 0.0f && this.J >= 1.0f && !this.D2) {
            z = false;
        } else {
            z = true;
        }
        if (z == this.C2) {
            return;
        }
        v76 v76Var = this.E;
        if (v76Var != null) {
            v76Var.b(!z);
        }
        this.C2 = z;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        boolean z7;
        gjb gjbVar;
        byte b = this.g0;
        en2 en2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !en2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        pjb pjbVar = this.B0;
        boolean i = pjbVar.i();
        fn2 fn2Var = this.H0;
        fn2Var.setSelected(i);
        if (en2Var != null && en2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !en2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (gjbVar = this.C0) != null && gjbVar.a && !en2Var.e && !pjbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !en2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(fn2Var, z6, z);
        c0(this.I0, en2Var.e, z);
        if (pjbVar.i()) {
            f = pjbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = en2Var.e;
        xl5 xl5Var = this.o1;
        if (z9) {
            xl5Var.w();
        } else {
            xl5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        am.S3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        am.S3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = li7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = li7.e1().getFloat("frontflash_warmth", 0.9f);
            yn4 yn4Var = this.s;
            yn4Var.o = f;
            yn4Var.n = yn4.f(f);
            yn4Var.g();
            yn4Var.p = li7.e1().getFloat("frontflash_intensity", 1.0f);
            yn4Var.i();
        }
    }

    public final void n0() {
        w1c w1cVar = this.I0;
        w1cVar.setTranslationX(-0.0f);
        float alpha = (w1cVar.getAlpha() * am.M(46.0f)) + 0.0f;
        x1c x1cVar = this.G0;
        x1cVar.setTranslationX(-alpha);
        float alpha2 = (x1cVar.getAlpha() * am.M(46.0f)) + alpha;
        fn2 fn2Var = this.H0;
        fn2Var.setTranslationX(-alpha2);
        float alpha3 = (fn2Var.getAlpha() * am.M(46.0f)) + alpha2;
        w1c w1cVar2 = this.F0;
        w1cVar2.setTranslationX(-alpha3);
        float alpha4 = w1cVar2.getAlpha();
        wn4 wn4Var = this.o0;
        wn4Var.setTranslationX(0.0f);
        float alpha5 = wn4Var.getAlpha();
        float M = (alpha4 * am.M(46.0f)) + alpha3 + am.M(8.0f);
        dx dxVar = this.J0.a;
        dxVar.setPadding((int) ((alpha5 * am.M(46.0f)) + 0.0f + am.M(8.0f)), 0, (int) M, 0);
        dxVar.invalidate();
    }

    public final void o() {
        gjb gjbVar = this.C0;
        boolean z = false;
        if (gjbVar != null && gjbVar.getTextureView() != null) {
            Bitmap bitmap = this.C0.getTextureView().getBitmap();
            if (bitmap == null) {
                this.d2 = false;
                return;
            }
            int width = bitmap.getWidth() / 12;
            int height = bitmap.getHeight() / 12;
            float f = 0.0f;
            for (int i = 0; i < 10; i++) {
                int i2 = 0;
                while (i2 < 10) {
                    i2++;
                    f += am.B(bitmap.getPixel((i + 1) * width, i2 * height));
                }
            }
            bitmap.recycle();
            if (f / 100.0f < 0.22f) {
                z = true;
            }
            this.d2 = z;
            return;
        }
        this.d2 = false;
    }

    public final void o0(boolean z) {
        int i;
        z99 z99Var = this.i1;
        if (z99Var != null) {
            int[] iArr = z99Var.e;
            kgb kgbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (kgbVar != null && kgbVar.y0) {
                    i2 = iArr[0];
                }
                z99Var.L(i2);
                z99 z99Var2 = this.i1;
                if (z99Var2 != null) {
                    z99Var2.start();
                    return;
                }
                return;
            }
            if (kgbVar != null && kgbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            z99Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            eib eibVar = this.r0;
            if (eibVar != null) {
                eibVar.dismiss();
                this.r0 = null;
            }
            kgb kgbVar = this.L1;
            long j = 0;
            if (kgbVar != null && !kgbVar.h) {
                if ((this.w && kgbVar.g) || kgbVar.b != 0) {
                    kgbVar.j = false;
                }
                kgbVar.i(false);
            }
            this.L1 = null;
            ukc ukcVar = this.S;
            qjb qjbVar = this.Y0;
            if (ukcVar != null && qjbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                tnc tncVar = qjbVar.E;
                if (tncVar != null) {
                    tncVar.f0();
                    qjbVar.E.l0();
                    qjbVar.E = null;
                }
                tnc tncVar2 = qjbVar.y;
                if (tncVar2 != null) {
                    j = tncVar2.S();
                    qjbVar.y.f0();
                    qjbVar.y.l0();
                    qjbVar.y = null;
                }
                tnc tncVar3 = qjbVar.e;
                if (tncVar3 != null) {
                    j = tncVar3.S();
                    qjbVar.e.f0();
                    qjbVar.e.l0();
                    qjbVar.e = null;
                }
                ukcVar.a(Long.valueOf(j), new lib(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (qjbVar != null && !z) {
                qjbVar.set(null);
            }
            e(0.0f, z, new jib(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            zx4.a().c(this.A2);
            int i = this.c;
            ru7.f(i).n(this, ru7.D5);
            ru7.f(i).n(this, ru7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        jib jibVar = new jib(this, (byte) 3);
        fjb fjbVar = this.w1;
        kgb kgbVar = this.L1;
        if (fjbVar != null && kgbVar != null) {
            kgbVar.f();
            boolean l0 = fjbVar.l0();
            boolean z = fjbVar.o0.getPainting().E;
            Utilities.g.b(new sda(this, fjbVar, kgbVar.i0, kgbVar.j0, kgbVar, z, l0, jibVar, (byte) 1));
            return;
        }
        jibVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new gjb(this, activity, li7.e1().getBoolean("stories_camera", false));
            qd9 qd9Var = this.P0;
            float f = 0.0f;
            if (qd9Var != null) {
                qd9Var.h0 = 0.0f;
                qd9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new pib(this, (byte) 0));
            x1c x1cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(x1cVar, z, true);
            fn2 fn2Var = this.H0;
            if (!this.C0.a) {
                f = am.M(46.0f);
            }
            fn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (li7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                li7.e1().edit().putInt("storyhint2", li7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!ku3.g0(this.C0.getContext()) || !li7.e1().getBoolean("dualcam", ku3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && li7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            rd1 rd1Var = this.D0;
            if (rd1Var == null) {
                rd1Var = new rd1(activity, new kib(this, (byte) 4));
                this.D0 = rd1Var;
            }
            rd1Var.a(this.C0);
            r1a r1aVar = this.E0;
            if (r1aVar != null) {
                pjb pjbVar = this.B0;
                Object blurRenderNode = pjbVar.getBlurRenderNode();
                r1aVar.G = pjbVar;
                r1aVar.H = blurRenderNode;
                r1aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        gjb gjbVar;
        if ((this.Q1 || this.R1) && (gjbVar = this.C0) != null && gjbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        kgb kgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (kgbVar = this.L1) != null) {
            boolean z = kgbVar.K;
            qjb qjbVar = this.Y0;
            xt6 xt6Var = null;
            if (!z) {
                if (kgbVar.Z0 == null) {
                    q = qjbVar.getPhotoBitmap();
                } else {
                    pib pibVar = new pib(this, (byte) 4);
                    Point point = am.q;
                    q = kgb.q(pibVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                smc textureView = qjbVar.getTextureView();
                int orientation = qjbVar.getOrientation();
                kgb kgbVar2 = this.L1;
                if (kgbVar2 != null) {
                    xt6Var = kgbVar2.a1;
                }
                ng8 ng8Var = new ng8(this.b, textureView, bitmap, null, orientation, xt6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = ng8Var;
                this.r.addView(ng8Var);
                lg8 lg8Var = this.D1;
                if (lg8Var != null) {
                    lg8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                qjbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                dg8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                ojb ojbVar = this.i0;
                if (blurControl != null) {
                    ojbVar.addView(blurControl);
                }
                fg8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    ojbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new rib(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new rib(this, (byte) 1));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(am.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        rx4 rx4Var = this.N0;
        pjb pjbVar = this.B0;
        if (rx4Var != null) {
            if (pjbVar != null && pjbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            rx4 rx4Var2 = this.N0;
            if (z3 != rx4Var2.Q) {
                rx4Var = rx4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (rx4Var != null) {
            v();
        }
        lt6 lt6Var = this.n2;
        boolean z4 = !z;
        if (pjbVar != null && pjbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        rx4 rx4Var3 = new rx4(this, this.c, this.b, this.a, lt6Var, z, z4, z2);
        this.N0 = rx4Var3;
        rx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(pjbVar.i());
        this.N0.setMaxCount(Math.min(10, an2.b() - pjbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new jib(this, (byte) 16));
        this.N0.setOnSelectListener(new nq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new fn6(this, (byte) 2));
        oa6 oa6Var = this.m2;
        if (oa6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = oa6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, b1f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bkb.t():void");
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((l69) rd1Var.h);
            this.D0 = null;
            pjb pjbVar = this.B0;
            if (pjbVar != null) {
                pjbVar.c.b(null);
            }
        }
        r1a r1aVar = this.E0;
        if (r1aVar != null) {
            r1aVar.G = null;
            r1aVar.H = null;
            r1aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new jib(this, (byte) 9));
                return;
            }
            b0(new jib(this, (byte) 10));
            this.C0.destroy(true, null);
            am.E2(this.C0);
            pjb pjbVar2 = this.B0;
            if (pjbVar2 != null) {
                pjbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        rx4 rx4Var = this.N0;
        if (rx4Var == null) {
            return;
        }
        this.n.removeView(rx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        zxa zxaVar = this.p2;
        if (zxaVar != null) {
            zxaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ng8 ng8Var = this.C1;
        if (ng8Var == null) {
            return;
        }
        ng8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        ojb ojbVar = this.i0;
        if (textureView != null) {
            ojbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        dg8 dg8Var = this.F1;
        if (dg8Var != null) {
            ojbVar.removeView(dg8Var);
            this.F1 = null;
        }
        fg8 fg8Var = this.G1;
        if (fg8Var != null) {
            ojbVar.removeView(fg8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        fjb fjbVar = this.w1;
        if (fjbVar != null) {
            fjbVar.r0.removeAllViews();
            fjb fjbVar2 = this.w1;
            qd1 qd1Var = fjbVar2.K1;
            if (qd1Var != null) {
                qd1Var.b.c();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            fjbVar2.o0.h();
            fjbVar2.r0.setVisibility(8);
            fjbVar2.q0.setVisibility(8);
            fjbVar2.e0.postRunnable(new km6((byte) 13));
            a48 a48Var = fjbVar2.O1;
            if (a48Var != null) {
                a48Var.dismiss();
            }
            to2 to2Var = fjbVar2.t1;
            if (to2Var != null) {
                to2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ji9 ji9Var = this.x1;
            ojb ojbVar = this.i0;
            if (ji9Var != null) {
                ojbVar.removeView(ji9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                ojbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                ojbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                ojbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                ojbVar.removeView(view4);
                this.B1 = null;
            }
        }
    }

    public final Drawable z() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(org.telegram.messenger.a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null) {
            return new BitmapDrawable(bitmap);
        }
        return this.b.getResources().getDrawable(2131231498);
    }
}
