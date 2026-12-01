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
public final class rgb implements gr7 {
    public static rgb H2;
    public dm2 A0;
    public View A1;
    public final mfb A2;
    public final fgb B0;
    public View B1;
    public boolean B2;
    public wfb C0;
    public id8 C1;
    public boolean C2;
    public uc1 D0;
    public final gd8 D1;
    public boolean D2;
    public final g56 E;
    public final ty9 E0;
    public TextureView E1;
    public bgb E2;
    public ValueAnimator F;
    public final oyb F0;
    public yc8 F1;
    public float F2;
    public mgb G;
    public final pyb G0;
    public ad8 G1;
    public ValueAnimator G2;
    public float H;
    public final im2 H0;
    public File H1;
    public final RectF I;
    public final oyb I0;
    public ArrayList I1;
    public float J;
    public final hm2 J0;
    public ArrayList J1;
    public boolean K;
    public final slc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public zcb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public fw4 N0;
    public long N1;
    public long O;
    public cs3 O0;
    public boolean O1;
    public boolean P;
    public final ia9 P0;
    public int P1;
    public final on Q;
    public final o51 Q0;
    public boolean Q1;
    public Runnable R;
    public final ofb R0;
    public boolean R1;
    public mhc S;
    public final nm4 S0;
    public boolean S1;
    public int T;
    public final nm4 T0;
    public boolean T1;
    public int U;
    public final gj5 U0;
    public float U1;
    public int V;
    public final gj5 V0;
    public int V1;
    public boolean W;
    public final g9d W0;
    public boolean W1;
    public boolean X;
    public final kj5 X0;
    public boolean X1;
    public boolean Y;
    public final ggb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final d73 a;
    public int a0;
    public final kxb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final jlc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final wq8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final hgb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final nfb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final mr3 f1;
    public Runnable f2;
    public byte g0;
    public o69 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final r69 h1;
    public pdb h2;
    public final egb i0;
    public o69 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final m81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final kj5 l1;
    public boolean l2;
    public final edb m0;
    public final kj5 m1;
    public z76 m2;
    public final qgb n;
    public final FrameLayout n0;
    public final kj5 n1;
    public hr6 n2;
    public final nm4 o0;
    public final kj5 o1;
    public ValueAnimator o2;
    public final a7a p0;
    public final xq8 p1;
    public qua p2;
    public final ara q0;
    public final jac q1;
    public Boolean q2;
    public final jgb r;
    public veb r0;
    public kc1 r1;
    public dfb r2;
    public final pm4 s;
    public final em0 s0;
    public cgb s1;
    public AnimatorSet s2;
    public final y00 t0;
    public dgb t1;
    public boolean t2;
    public final ev8 u0;
    public final kxb u1;
    public int u2;
    public boolean v0;
    public final o51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public vfb w1;
    public ngb w2;
    public long x;
    public String x0;
    public ff9 x1;
    public boolean x2;
    public igb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public afb y2;
    public teb z0;
    public View z1;
    public lm3 z2;

    public rgb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        d73 d73Var = new d73();
        this.a = d73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new on((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new teb();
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
        rfb rfbVar = new rfb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new mw4() {
            @Override
            public final void a(jw4 jw4Var, int[] iArr) {
                ia9 ia9Var = rgb.this.P0;
                if (ia9Var != null) {
                    ia9Var.h();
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
        gl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        qgb qgbVar = new qgb(this, activity);
        this.n = qgbVar;
        hfb hfbVar = new hfb(this, (byte) 7);
        WeakHashMap weakHashMap = imc.a;
        amc.i(qgbVar, hfbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        pm4 pm4Var = new pm4(activity, windowManager, this.n, layoutParams);
        this.s = pm4Var;
        pm4Var.a(new zfb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        qgb qgbVar2 = this.n;
        jgb jgbVar = new jgb(this, activity);
        this.r = jgbVar;
        qgbVar2.addView(jgbVar);
        jgb jgbVar2 = this.r;
        egb egbVar = new egb(this, activity);
        this.i0 = egbVar;
        jgbVar2.addView(egbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new em0(this.i0);
        this.t0 = new Object();
        jgb jgbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        jgbVar3.addView(frameLayout);
        jgb jgbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        jgbVar4.addView(frameLayout2);
        jgb jgbVar5 = this.r;
        edb edbVar = new edb((byte) 1, activity, this);
        this.m0 = edbVar;
        jgbVar5.addView(edbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        jgb jgbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        jgbVar6.addView(frameLayout3);
        h31.a(this.n, new az((byte) 16));
        fgb fgbVar = new fgb(this, activity, this.s0, this.r, d73Var);
        this.B0 = fgbVar;
        qgb qgbVar3 = this.n;
        Objects.requireNonNull(qgbVar3);
        fgbVar.setCancelGestures(new lbb(qgbVar3, (byte) 9));
        this.B0.setResetState(new afb(this, (byte) 22));
        this.i0.addView(this.B0, rxe.e(-1, -1, 119));
        this.B0.setOnClickListener(new bfb(this, (byte) 14));
        egb egbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        egbVar2.setBackgroundColor(i2);
        egb egbVar3 = this.i0;
        xi xiVar = ymc.a;
        egbVar3.setOutlineProvider(new wmc(0, gl.M(12.0f)));
        this.i0.setClipToOutline(true);
        afb afbVar = new afb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        q53 q53Var = q53.h;
        view.s = new lm((View) view, 0L, 350L, q53Var);
        view.J = new b58(view, (byte) 11);
        view.y = afbVar;
        this.D1 = view;
        ggb ggbVar = new ggb(this, activity, this.s0, this.t0);
        this.Y0 = ggbVar;
        ggbVar.setCollageView(this.B0);
        ggb ggbVar2 = this.Y0;
        ggbVar2.w = new afb(this, (byte) 24);
        ggbVar2.setOnTapListener(new afb(this, (byte) 25));
        this.Y0.setVisibility(8);
        ggb ggbVar3 = this.Y0;
        ggbVar3.O = new afb(this, (byte) 26);
        this.i0.addView(ggbVar3, rxe.e(-1, -1, 119));
        this.i0.addView(this.D1, rxe.e(-1, -1, 119));
        qgb qgbVar4 = this.n;
        hgb hgbVar = new hgb(this, activity, qgbVar4, qgbVar4, this.r, d73Var, this.s0);
        this.d1 = hgbVar;
        hgbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new ska((byte) 15));
        h31.a(this.m0, new fy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new cfb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new cfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new cfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new cfb(this, (byte) 7));
        ev8 ev8Var = new ev8((byte) 13, activity, this);
        this.u0 = ev8Var;
        this.r.addView(ev8Var);
        kxb kxbVar = new kxb(activity, this.r, this.i0, d73Var, this.s0);
        this.a1 = kxbVar;
        kxbVar.setOnTimelineClick(new afb(this, (byte) 18));
        this.a1.setOnHeightChange(new afb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, rxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        jlc jlcVar = new jlc(activity);
        this.b1 = jlcVar;
        jlcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, rxe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, rxe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, rxe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        kxb kxbVar2 = new kxb(activity, this.r, this.i0, d73Var, this.s0);
        this.u1 = kxbVar2;
        kxbVar2.Y0 = true;
        kxbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, rxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        nfb nfbVar = new nfb(this, activity, d73Var, this.s0);
        this.e1 = nfbVar;
        nfbVar.setVisibility(8);
        this.m0.addView(this.e1, rxe.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(ue6.M0(2131754874, null));
        nm4 nm4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        nm4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        nm4 nm4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nm4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(zsb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new bfb(this, (byte) 3));
        this.j0.addView(this.o0, rxe.e(56, 56, 51));
        this.s.a(this.o0);
        a7a a7aVar = new a7a(activity, i);
        this.p0 = a7aVar;
        a7aVar.a(false, false);
        this.p0.setOnClickListener(new b29(this, activity, (byte) 28));
        this.j0.addView(this.p0, rxe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        ara araVar = new ara(activity);
        this.q0 = araVar;
        araVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(ue6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, rxe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, rxe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        cfb cfbVar = new cfb(this, (byte) 8);
        qgb qgbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = cfbVar;
        imageView2.a = i;
        imageView2.b = qgbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(zsb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new ri3(imageView2, (byte) 4));
        imageView2.f = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        kj5 kj5Var = new kj5(activity, 1);
        kj5Var.o(1.0f, -71.0f);
        kj5Var.d = 2000L;
        kj5Var.V = false;
        kj5Var.I.r(true, false);
        this.l1 = kj5Var;
        kj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, rxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        r69 r69Var = this.h1;
        zcb zcbVar = this.L1;
        if (zcbVar != null && zcbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        r69Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(zsb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new bfb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        m81 m81Var = new m81(activity);
        this.k1 = m81Var;
        m81Var.setBackground(zsb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new bfb(this, (byte) 5));
        this.k0.addView(this.k1, rxe.r(46, 56, 53));
        this.k0.addView(this.h1, rxe.r(46, 56, 53));
        this.k0.addView(this.f1, rxe.e(46, 56, 53));
        oyb oybVar = new oyb(activity);
        this.F0 = oybVar;
        oybVar.setBackground(zsb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new bfb(this, (byte) 6));
        this.F0.setOnLongClickListener(new xs(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, rxe.e(56, 56, 53));
        pyb pybVar = new pyb(activity);
        this.G0 = pybVar;
        pybVar.setContentDescription(ue6.M0(2131754882, null));
        this.G0.setOnClickListener(new bfb(this, (byte) 7));
        boolean g0 = it3.g0(activity);
        pyb pybVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        pybVar2.setVisibility(i4);
        pyb pybVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        pybVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, rxe.e(56, 56, 53));
        ?? oybVar2 = new oyb(activity);
        this.H0 = oybVar2;
        oybVar2.setContentDescription(ue6.M0(2131754891, null));
        this.H0.setBackground(zsb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (dm2) dm2.a().get(6);
        }
        this.H0.setOnClickListener(new bfb(this, (byte) 8));
        this.H0.a(new em2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, rxe.e(56, 56, 53));
        oyb oybVar3 = new oyb(activity);
        this.I0 = oybVar3;
        oybVar3.setContentDescription(ue6.M0(2131754890, null));
        this.I0.setBackground(zsb.f0(553648127, 1, -1));
        this.I0.a(new em2(new dm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new bfb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, rxe.e(56, 56, 53));
        hm2 hm2Var = new hm2(activity, this.s);
        this.J0 = hm2Var;
        hm2Var.a.z0(6);
        this.J0.setSelected((dm2) null);
        this.J0.setOnLayoutClick(new cfb(this, (byte) 9));
        this.j0.addView(this.J0, rxe.e(-1, 56, 53));
        kj5 kj5Var2 = new kj5(activity, 1);
        kj5Var2.o(1.0f, -20.0f);
        kj5Var2.d = 5000L;
        kj5Var2.j(true);
        kj5Var2.u(ue6.M0(2131744362, null));
        kj5Var2.r0 = new kxa((byte) 4);
        this.m1 = kj5Var2;
        kj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, rxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        kj5 kj5Var3 = new kj5(activity, 2);
        kj5Var3.o(0.0f, 28.0f);
        kj5Var3.d = 5000L;
        kj5Var3.q(true);
        this.n1 = kj5Var3;
        this.j0.addView(kj5Var3, rxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        kj5 kj5Var4 = new kj5(activity, 1);
        kj5Var4.o(1.0f, -20.0f);
        kj5Var4.d = 5000L;
        kj5Var4.u(ue6.M0(2131744350, null));
        this.o1 = kj5Var4;
        kj5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, rxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new lm((View) view2, 0L, 250L, q53Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        gn gnVar = new gn(false, true, true);
        view2.c = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(view2);
        gnVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, rxe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        ia9 ia9Var = new ia9(activity);
        this.P0 = ia9Var;
        ia9Var.setDelegate(rfbVar);
        ia9 ia9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        ia9Var2.o0 = -1.0f;
        ia9Var2.p0 = z;
        ia9Var2.invalidate();
        this.l0.addView(this.P0, rxe.e(-1, 100, 87));
        this.s.a(this.P0);
        ia9 ia9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        ia9Var3.e(true, f2);
        o51 o51Var = new o51(d73Var, activity, true);
        this.Q0 = o51Var;
        o51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ue6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, rxe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new bfb(this, (byte) 10));
        kj5 kj5Var5 = new kj5(activity, 3);
        kj5Var5.q(true);
        kj5Var5.u(ue6.M0(2131744360, null));
        kj5Var5.h = gl.M(320.0f);
        kj5Var5.d = 5000L;
        kj5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = kj5Var5;
        this.l0.addView(kj5Var5, rxe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        g9d g9dVar = new g9d(activity);
        this.W0 = g9dVar;
        g9dVar.N = false;
        g9dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, rxe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new hfb(this, (byte) 8));
        g9d g9dVar2 = this.W0;
        this.U1 = 0.0f;
        g9dVar2.b(false, 0.0f);
        ty9 ty9Var = new ty9(activity, i, new afb(this, (byte) 21));
        this.E0 = ty9Var;
        ty9Var.c = new cfb(this, (byte) 10);
        this.l0.addView(ty9Var, rxe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        ofb ofbVar = new ofb(this, activity);
        this.R0 = ofbVar;
        ofbVar.setOnSwitchModeListener(new cfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new cfb(this, (byte) 12));
        this.n0.addView(this.R0, rxe.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(ue6.M0(2131754747, null));
        this.S0.setImageResource(2131232793);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(zsb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, rxe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new bfb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(ue6.M0(2131748536, null));
        this.T0.setImageResource(2131232794);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(zsb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, rxe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new bfb(this, (byte) 12));
        gj5 gj5Var = new gj5(activity);
        this.U0 = gj5Var;
        this.n0.addView(gj5Var, rxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        gj5 gj5Var2 = new gj5(activity);
        this.V0 = gj5Var2;
        gj5Var2.a.t(ue6.M0(2131744349, null), false, true);
        gj5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, rxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o51 o51Var2 = new o51(d73Var, activity, true);
        o51Var2.setRoundRadius(24);
        this.v1 = o51Var2;
        o51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ue6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new bfb(this, (byte) 13));
        this.n0.addView(this.v1, rxe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, rxe.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, ue6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, ue6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, ue6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, ue6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, ue6.M0(2131754806, null));
        String M0 = ue6.M0(2131745360, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        vq8 vq8Var = new vq8(frameLayout5, activity, M0, true);
        frameLayout5.c = vq8Var;
        vq8Var.setContentDescription(ue6.M0(2131745360, null));
        frameLayout5.addView(frameLayout5.c, rxe.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new cfb(this, (byte) 13));
        this.n0.addView(this.c1, rxe.e(-1, 52, 23));
        jac jacVar = new jac(activity);
        this.q1 = jacVar;
        jacVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, rxe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        xq8 xq8Var = new xq8(activity, i, d73Var);
        this.p1 = xq8Var;
        this.i0.addView(xq8Var, rxe.e(-1, -1, 119));
        m0(false);
    }

    public static rgb D(Activity activity, int i) {
        rgb rgbVar = H2;
        if (rgbVar != null && (rgbVar.b != activity || rgbVar.c != i)) {
            rgbVar.p(false);
            rgbVar = null;
            H2 = null;
        }
        if (rgbVar == null) {
            rgb rgbVar2 = new rgb(activity, i);
            H2 = rgbVar2;
            return rgbVar2;
        }
        return rgbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = m00.e(context, 2131232791);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new agb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        rgb rgbVar = H2;
        if (rgbVar != null) {
            rgbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        zcb zcbVar = this.L1;
        if (zcbVar != null) {
            return zcbVar.r();
        }
        return 1;
    }

    public final String B() {
        wfb wfbVar = this.C0;
        if (wfbVar != null && wfbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final cs3 C() {
        if (this.O0 == null) {
            cs3 cs3Var = new cs3(this.b);
            this.O0 = cs3Var;
            this.l0.addView(cs3Var, rxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        wfb wfbVar = this.C0;
        if (wfbVar != null && wfbVar.getCameraSession() != null) {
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
            o69 o69Var = new o69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = o69Var;
            o69Var.h = true;
            zcb zcbVar = this.L1;
            if (zcbVar != null && zcbVar.y0) {
                o69Var.H(35);
                this.i1.K(36);
            } else {
                o69Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = zsb.v0(zsb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(zsb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new bfb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, rxe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        vfb vfbVar = this.w1;
        if (vfbVar == null) {
            return;
        }
        this.w2 = null;
        vfbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-gl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(gl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-gl.M(32.0f));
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
        fw4 fw4Var;
        if (!this.X && (fw4Var = this.N0) != null) {
            if (fw4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            pdb pdbVar = this.h2;
            if (pdbVar != null) {
                gl.r(pdbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new pdb(this, runnable, (byte) 4);
            ggb ggbVar = this.Y0;
            ggbVar.setAlpha(0.0f);
            ggbVar.setVisibility(0);
            ggbVar.n(this.L1, this.h2, j);
            ggbVar.q(this.L1, false);
            gl.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.L():boolean");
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
        ia9 ia9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            ia9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        hgb hgbVar = this.d1;
        edb edbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            edbVar.setVisibility(i8);
            hgbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        jlc jlcVar = this.b1;
        ggb ggbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            edbVar.setVisibility(i5);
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
            ggbVar.setVisibility(i6);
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
            jac jacVar = this.q1;
            jacVar.setAlpha(0.0f);
            jacVar.setVisibility(8);
            jlcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        gd8 gd8Var = this.D1;
        if (i2 == 1) {
            zcb zcbVar = this.L1;
            if (zcbVar == null || !zcbVar.n) {
                t();
                G();
            }
            if (gd8Var != null) {
                gd8Var.setAllowTouch(false);
            }
            ggbVar.x(2, false);
            ggbVar.x(3, false);
            ggbVar.x(4, false);
            ggbVar.x(5, false);
            ggbVar.x(7, false);
            zcb zcbVar2 = this.L1;
            j = 0;
            if (zcbVar2 != null && zcbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            jlcVar.setVisibility(i4);
            edbVar.setAlpha(1.0f);
            edbVar.setTranslationY(0.0f);
            zcb zcbVar3 = this.L1;
            if (zcbVar3 == null || zcbVar3.J0 == 0) {
                i9 = 0;
            }
            hgbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            cs3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ie3 ie3Var = C.h;
            if (ie3Var != null) {
                gl.r(ie3Var);
            }
            ie3 ie3Var2 = new ie3(C, (byte) 19);
            C.h = ie3Var2;
            gl.e3(ie3Var2, 3500L);
            ia9Var.h();
        }
        this.W1 = false;
        if (gd8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            gd8Var.setAllowTouch(z2);
        }
        if (hgbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            hgbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            nv6.d0(i10).D(0);
            nv6.d0(i10).Y0(false, true, false, 0);
            nv6.d0(i10).Y0(false, true, false, 2);
            abb O1 = fg7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            fg7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            egb egbVar = this.i0;
            egbVar.setAlpha(1.0f);
            egbVar.setTranslationX(0.0f);
            egbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        afb afbVar = this.y2;
        if (afbVar != null) {
            afbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        zcb zcbVar = this.L1;
        if (zcbVar != null) {
            if (zcbVar.n) {
                t();
                G();
                r();
            } else if (zcbVar.u) {
                if (zcbVar.K) {
                    this.Y0.t(zcbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        df9 df9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new afb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        hgb hgbVar = this.d1;
        if (hgbVar != null) {
            hgbVar.f.v();
        }
        ia9 ia9Var = this.P0;
        if (ia9Var != null) {
            ia9Var.h();
        }
        xq8 xq8Var = this.p1;
        if (xq8Var != null) {
            abb O1 = fg7.s1(xq8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(yfc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            xq8Var.b = O1.b.m() + i + 1;
            xq8Var.c.invalidate();
        }
        vfb vfbVar = this.w1;
        if (vfbVar != null && (df9Var = vfbVar.E0.d) != null) {
            df9Var.postRunnable(df9Var.x);
        }
        ggb ggbVar = this.Y0;
        if (ggbVar != null) {
            ggbVar.x(0, false);
        }
        hs3 hs3Var = fg7.s1(this.c).O1().w;
        if (!hs3Var.c && !hs3Var.d) {
            hs3Var.d = true;
            ds3 ds3Var = new ds3(hs3Var, (byte) 1);
            ui7 a0 = ui7.a0(hs3Var.a);
            a0.a.c(new kd7((Object) a0, false, (Object) ds3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        vfb vfbVar;
        cgb cgbVar;
        dgb dgbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vfb vfbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (vfbVar2 = this.w1) != null) {
            vfbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (vfbVar = this.w1) != null) {
            vfbVar.T0.setLayerType(0, null);
        }
        gd8 gd8Var = this.D1;
        if (gd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            gd8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            cgb cgbVar2 = this.s1;
            if (cgbVar2 != null) {
                cgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (cgbVar = this.s1) != null) {
            cgbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            cgb cgbVar3 = this.s1;
            cgbVar3.y = null;
            o43 o43Var = cgbVar3.f;
            o43Var.M = null;
            o43Var.d = null;
            o43Var.K = false;
            cgbVar3.d.setVisibility(8);
            cgbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            dgb dgbVar2 = this.t1;
            if (dgbVar2 != null) {
                dgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (dgbVar = this.t1) != null) {
            dgbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            dgb dgbVar3 = this.t1;
            dgbVar3.b = null;
            o43 o43Var2 = dgbVar3.h;
            o43Var2.M = null;
            o43Var2.d = null;
            o43Var2.K = false;
            dgbVar3.e.setVisibility(8);
            dgbVar3.setVisibility(8);
        }
    }

    public final void R(lgb lgbVar) {
        vx n;
        qgb qgbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (fg7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qgbVar = this.n) != null && qgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, qgbVar, layoutParams);
            windowManager.addView(qgbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (lgbVar != null) {
            this.G = lgbVar;
            this.K = lgbVar.a;
            rectF.set(lgbVar.c);
            this.H = lgbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        jgb jgbVar = this.r;
        jgbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        jgbVar.setTranslationX(0.0f);
        jgbVar.setTranslationY(0.0f);
        jgbVar.b(0.0f);
        jgbVar.setScaleX(1.0f);
        jgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new afb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(kgb kgbVar, zcb zcbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (fg7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = zcbVar;
        this.P1 = zcbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (kgbVar != null) {
            this.G = kgbVar;
            this.K = kgbVar.a;
            rectF.set(kgbVar.c);
            this.H = kgbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        jgb jgbVar = this.r;
        jgbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        jgbVar.setTranslationX(0.0f);
        jgbVar.setTranslationY(0.0f);
        jgbVar.b(0.0f);
        jgbVar.setScaleX(1.0f);
        jgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        zcb zcbVar2 = this.L1;
        if (zcbVar2 != null) {
            this.d1.setText(zcbVar2.C0);
        }
        K(new afb(this, (byte) 2), j);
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
        hx5 hx5Var;
        ggb ggbVar = this.Y0;
        if (ggbVar != null) {
            ggbVar.x(4, true);
        }
        hgb hgbVar = this.d1;
        if (hgbVar != null && (hx5Var = hgbVar.V0) != null) {
            hx5Var.v();
            hgbVar.V0 = null;
        }
        kp8 kp8Var = new kp8((e) new xfb(this, (byte) 1), 14, false);
        kp8Var.setOnDismissListener(new kfb(this, (byte) 1));
        kp8Var.show();
    }

    public final void U(kgb kgbVar, zcb zcbVar) {
        int i;
        boolean z;
        int i2;
        vx n;
        qgb qgbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (fg7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qgbVar = this.n) != null && qgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, qgbVar, layoutParams);
            windowManager.addView(qgbVar, layoutParams);
            g0();
        }
        this.L1 = zcbVar;
        xeb.a(i3, zcbVar);
        zcb zcbVar2 = this.L1;
        if (zcbVar2 != null && zcbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (zcbVar2 != null && zcbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = fg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (kgbVar != null) {
            this.G = kgbVar;
            this.K = kgbVar.a;
            rectF.set(kgbVar.c);
            this.H = kgbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        jgb jgbVar = this.r;
        jgbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        jgbVar.setTranslationX(0.0f);
        jgbVar.setTranslationY(0.0f);
        jgbVar.b(0.0f);
        jgbVar.setScaleX(1.0f);
        jgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        zcb zcbVar3 = this.L1;
        if (zcbVar3 != null) {
            this.d1.setText(zcbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new afb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ff9 ff9Var = this.x1;
        if (ff9Var != null) {
            ff9Var.bringToFront();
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
        jac jacVar = this.q1;
        if (jacVar != null) {
            jacVar.bringToFront();
        }
        gd8 gd8Var = this.D1;
        if (gd8Var != null) {
            gd8Var.bringToFront();
        }
        yc8 yc8Var = this.F1;
        if (yc8Var != null) {
            yc8Var.bringToFront();
        }
        ad8 ad8Var = this.G1;
        if (ad8Var != null) {
            ad8Var.bringToFront();
        }
        xq8 xq8Var = this.p1;
        if (xq8Var != null) {
            xq8Var.bringToFront();
        }
        kc1 kc1Var = this.r1;
        if (kc1Var != null) {
            kc1Var.bringToFront();
        }
    }

    public final void W(zcb zcbVar, boolean z) {
        File file;
        View view;
        float f;
        zcb zcbVar2;
        boolean z2;
        int i;
        if (zcbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = zcbVar.O0;
            } else {
                file = zcbVar.N0;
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
            gl.m0 = true;
            view.draw(canvas);
            gl.m0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            ljc textureView = this.Y0.getTextureView();
            if (zcbVar.K && !zcbVar.u && textureView != null) {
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
            File file2 = zcbVar.Q0;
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
                    zd4.g(e, true);
                }
            }
            File file3 = zcbVar.P0;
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
                    zd4.g(e2, true);
                }
            }
            vfb vfbVar = this.w1;
            if (vfbVar != null && vfbVar.H0 != null) {
                canvas.save();
                canvas.scale(f, f);
                vfb vfbVar2 = this.w1;
                vfbVar2.y0 = true;
                d18 d18Var = vfbVar2.H0;
                d18Var.a = true;
                d18Var.draw(canvas);
                vfb vfbVar3 = this.w1;
                vfbVar3.H0.a = false;
                vfbVar3.y0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = zcb.w(this.c, "jpg");
            if (z) {
                zcbVar2 = zcbVar;
                z2 = z;
                Utilities.g.c(new ge7(this, createBitmap, z2, w, zcbVar2, (byte) 22));
            } else {
                zcbVar2 = zcbVar;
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
                    zd4.g(e3, true);
                }
            }
            if (!z2) {
                zcbVar2.N0 = w;
            }
            zcbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        vx n;
        int size;
        char c;
        View[] viewPages;
        int i;
        jdc[] jdcVarArr;
        veb vebVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (vebVar != null) {
            vebVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        jx0 jx0Var = jx0.APP_ERROR;
        if (z) {
            mr3 mr3Var = this.f1;
            mr3Var.getClass();
            mr3Var.c(ue6.N0("VideoConvertFail"));
            jx0Var.a();
            vq8 vq8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, vq8Var, null);
            return;
        }
        hgb hgbVar = this.d1;
        if (hgbVar != null && hgbVar.o()) {
            jx0Var.a();
            hn hnVar = hgbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            gl.B3(i3, hnVar, null);
            hgbVar.e();
            return;
        }
        zcb zcbVar = this.L1;
        int i4 = this.c;
        if ((zcbVar == null || (!zcbVar.g && zcbVar.J0 == 0)) && (n = fg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = fg7.s1(i4).l5();
        d73 d73Var = this.a;
        char c2 = 1;
        if (hgbVar != null && !this.L1.D0) {
            CharSequence text = hgbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((srb[]) spannable.getSpans(0, text.length(), srb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new p31(this.n, d73Var).Q(2131624343, 36, gl.O2(ue6.M0(2131744227, null), zsb.Xc, 0, new lfb(this, (byte) 2), d73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    gl.B3(i5, hgbVar, null);
                    return;
                }
            }
        }
        zcb zcbVar2 = this.L1;
        if (!zcbVar2.g && zcbVar2.J0 == 0) {
            if (this.O != 0) {
                zcbVar2.v0 = fg7.s1(i4).j1(this.O);
            }
            ggb ggbVar = this.Y0;
            ggbVar.x(3, true);
            veb vebVar2 = new veb(this.b, this.L1.I0, d73Var);
            vebVar2.M0(this.L1.E0);
            vebVar2.L0(this.L1.v0);
            vebVar2.v1 = this.N;
            vebVar2.K1 = new cfb(this, (byte) 15);
            vebVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            vebVar2.I0(size);
            vebVar2.G0(false);
            CharSequence text2 = hgbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (jdc jdcVar : (jdc[]) ((Spanned) text2).getSpans(0, text2.length(), jdc.class)) {
                    if (jdcVar != null) {
                        try {
                            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(Long.parseLong(jdcVar.getURL())));
                            if (X1 != null && !lgc.D(X1) && lgc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(lgc.p(X1));
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (text2 != null) {
                int i6 = 0;
                int i7 = -1;
                while (i6 < text2.length()) {
                    char charAt = text2.charAt(i6);
                    char c3 = c2;
                    if (charAt == '@') {
                        i7 = i6 + 1;
                    } else if (charAt == ' ') {
                        if (i7 != -1) {
                            String charSequence = text2.subSequence(i7, i6).toString();
                            TLObject c22 = fg7.s1(i4).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !lgc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !lgc.B(user) && !arrayList2.contains(charSequence)) {
                                        arrayList2.add(charSequence);
                                    }
                                    i7 = -1;
                                    i6++;
                                    i4 = i;
                                    c2 = c3;
                                }
                            }
                        }
                        i = i4;
                        i7 = -1;
                        i6++;
                        i4 = i;
                        c2 = c3;
                    }
                    i = i4;
                    i6++;
                    i4 = i;
                    c2 = c3;
                }
                int i8 = i4;
                c = c2;
                if (i7 != -1) {
                    String charSequence2 = text2.subSequence(i7, text2.length()).toString();
                    TLObject c23 = fg7.s1(i8).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !lgc.D(user2) && user2.id != 777000 && !lgc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            vebVar2.I1 = arrayList2;
            vebVar2.M1 = new cfb(this, (byte) 16);
            vebVar2.N1 = new cfb(this, (byte) 17);
            vebVar2.J1 = new hfb(this, (byte) 11);
            this.r0 = vebVar2;
            zcb zcbVar3 = this.L1;
            if (zcbVar3.K) {
                if (ggbVar != null && !zcbVar3.f0 && this.g0 != 2) {
                    zcbVar3.e0 = ggbVar.getCurrentPosition();
                    phc cfbVar = new cfb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = ggbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    ggbVar.g(cfbVar, viewArr);
                }
                veb vebVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                afb afbVar = new afb(this, (byte) 28);
                if (bitmap != null) {
                    vebVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                vebVar3.R1 = bitmapDrawable;
                vebVar3.S1 = afbVar;
                vr1 vr1Var = vebVar3.h1;
                if (vr1Var != null) {
                    for (View view3 : vr1Var.getViewPages()) {
                        if (view3 instanceof qeb) {
                            qeb qebVar = (qeb) view3;
                            qebVar.h(false);
                            qebVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new kfb(this, (byte) 0));
            this.r0.show();
            return;
        }
        zcbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(mgb mgbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (mgbVar != null) {
            this.G = mgbVar;
            this.K = mgbVar.a;
            rectF.set(mgbVar.c);
            this.H = mgbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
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
                    Drawable mutate = activity.getResources().getDrawable(2131232791).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    co2 co2Var = new co2(new ColorDrawable(-14540254), mutate);
                    int M = gl.M(64.0f);
                    int M2 = gl.M(64.0f);
                    co2Var.e = M;
                    co2Var.f = M2;
                    this.B0.setCameraThumb(co2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = zsb.L5;
                        alertDialog$Builder.l(2131624119, 72, zsb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(ue6.M0(2131747027, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(ue6.M0(2131747019, null), new hfb(this, (byte) 5));
                        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
                        hdVar.show();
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
                    CameraController.getInstance().initCamera(new afb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = nw4.a().c;
        mfb mfbVar = this.A2;
        if (!arrayList.contains(mfbVar)) {
            arrayList.add(mfbVar);
        }
        int i = this.c;
        kr7.f(i).a(this, kr7.B5);
        kr7.f(i).a(this, kr7.c3);
    }

    public final void b0(Runnable runnable) {
        wfb wfbVar = this.C0;
        if (wfbVar != null && wfbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new mxa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 21));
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
        jgb jgbVar = this.r;
        float f = jgbVar.a;
        float f2 = jgbVar.b;
        jgbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new vy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(q53.h);
        this.k2.addListener(new tfb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new ufb(this, (byte) 1)).setListener(new pw(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(q53.h).start();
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
        cs3 cs3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            fw4 fw4Var = this.N0;
            if (fw4Var == null) {
                if (z) {
                    s(false);
                }
                fw4Var = this.N0;
                if (fw4Var == null) {
                    return;
                }
            }
            if (fw4Var.V) {
                this.r2 = new dfb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            qua quaVar = this.p2;
            if (quaVar != null) {
                quaVar.d();
                this.p2 = null;
            }
            fw4 fw4Var2 = this.N0;
            if (fw4Var2 == null) {
                if (z) {
                    s(false);
                }
                fw4Var2 = this.N0;
                if (fw4Var2 == null) {
                    return;
                }
            }
            fw4Var2.L = false;
            if (z && (cs3Var = this.O0) != null) {
                cs3Var.a(false);
            }
            int i2 = 4;
            jgb jgbVar = this.r;
            if (jgbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                jgbVar.setImportantForAccessibility(i);
            }
            fw4 fw4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            fw4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            qgb qgbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (qgbVar.getHeight() - this.N0.h()) + (gl.n * 2.5f);
            }
            qgbVar.getHeight();
            fw4 fw4Var4 = this.N0;
            fw4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                qua quaVar2 = new qua(fw4Var4, qua.p, height);
                this.p2 = quaVar2;
                quaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new a32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new ifb(this, (byte) 0));
                this.o2.addListener(new tfb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(q53.h);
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
            zd4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        jgb jgbVar = this.r;
        if (z) {
            this.Q.d();
            kr7.e().k(kr7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new ifb(this, (byte) 5));
            this.F.addListener(new mm4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(q53.h);
            } else if (f <= 0.0f && jgbVar.a >= gl.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(q53.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(q53.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new da4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        jgbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        oyb oybVar = this.F0;
        oybVar.clearAnimation();
        wfb wfbVar = this.C0;
        if ((wfbVar != null && wfbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(oybVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    oybVar.setContentDescription(ue6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            oybVar.setContentDescription(ue6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                oybVar.setContentDescription(ue6.M0(2131754909, null));
                i = 2131231760;
            }
            oybVar.setContentDescription(ue6.M0(2131754910, null));
            i = 2131231759;
        }
        if (oybVar.n != i) {
            oybVar.n = i;
            ValueAnimator valueAnimator = oybVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                oybVar.r = null;
            }
            oybVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(oybVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        hm2 hm2Var;
        if (z) {
            kj5 kj5Var = this.m1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            kj5 kj5Var2 = this.n1;
            if (kj5Var2 != null) {
                kj5Var2.f(true);
            }
            kj5 kj5Var3 = this.l1;
            if (kj5Var3 != null) {
                kj5Var3.f(true);
            }
            kj5 kj5Var4 = this.X0;
            if (kj5Var4 != null) {
                kj5Var4.f(true);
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
        if (z && (hm2Var = this.J0) != null && hm2Var.e) {
            hm2Var.a(false, z2);
        }
        m0(z2);
        ofb ofbVar = this.R0;
        gj5 gj5Var = this.V0;
        gj5 gj5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(gj5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(gj5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(gj5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(gj5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ofbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = gl.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(ofbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(q53.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        gj5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = gl.M(16.0f);
        }
        gj5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        gj5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(16.0f);
        }
        gj5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        ofbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = gl.M(16.0f);
        }
        ofbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        o69 o69Var = this.g1;
        if (o69Var == null) {
            o69 o69Var2 = new o69(2131624089, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = o69Var2;
            o69Var2.G *= 1.5f;
            o69Var = o69Var2;
        }
        this.h1.setAnimation(o69Var);
        o69 o69Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            o69Var3.I(i, false, false);
        } else if (z) {
            if (o69Var3.b0 > 20) {
                o69Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = o69Var3.b0;
            if (i2 != 0 && i2 < 43) {
                o69Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        zcb zcbVar;
        Runnable runnable2;
        ggb ggbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        id8 id8Var = this.C1;
        if (id8Var != null && (zcbVar = this.L1) != null) {
            zcbVar.j |= id8Var.a();
            zcb zcbVar2 = this.L1;
            id8 id8Var2 = this.C1;
            File file = zcbVar2.Z0;
            if (file != null) {
                file.delete();
                zcbVar2.Z0 = null;
            }
            tr6 savedFilterState = id8Var2.getSavedFilterState();
            zcbVar2.a1 = savedFilterState;
            if (!zcbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = id8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = zcbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, zcbVar2.k0 / 2.0f, zcbVar2.l0 / 2.0f);
                        matrix.postRotate(-zcbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        zcbVar2.n0.preScale(zcbVar2.k0 / createBitmap.getWidth(), zcbVar2.l0 / createBitmap.getHeight());
                        zcbVar2.k0 = createBitmap.getWidth();
                        zcbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = zcbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            zcbVar2.Z0.delete();
                        }
                        String k = zcb.k(zcbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = zcbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        zcbVar2.Z0 = zcb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(zcbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                zd4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new we7(zcbVar2, createBitmap, z, runnable2, (byte) 17));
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
                zcb zcbVar3 = this.L1;
                if (!zcbVar3.K && (ggbVar = this.Y0) != null) {
                    ggbVar.set(zcbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new to(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            egb egbVar = this.i0;
            if (egbVar.getMeasuredWidth() > 0 && egbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, egbVar.getMeasuredWidth() / 2.0f, egbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(egbVar.getMeasuredWidth() / egbVar.getMeasuredHeight(), egbVar.getMeasuredHeight() / egbVar.getMeasuredWidth(), egbVar.getMeasuredWidth() / 2.0f, egbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / egbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / egbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(egbVar.getMeasuredWidth() / this.L1.i0, egbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(vx vxVar, boolean z) {
        if (this.B2) {
            return;
        }
        o76 o76Var = new o76(vxVar.b(), this.c, null, this.b, new xfb(this, (byte) 0));
        o76Var.O1 = A();
        o76Var.setOnDismissListener(new ax1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        o76Var.show();
    }

    public final void i() {
        z98 z98Var;
        if (this.K) {
            egb egbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(egbVar.getLeft(), egbVar.getTop(), egbVar.getMeasuredWidth(), egbVar.getMeasuredHeight());
            jgb jgbVar = this.r;
            rectF.offset(jgbVar.getX(), jgbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            egbVar.setAlpha(this.J);
            egbVar.setTranslationX((rectF3.left - egbVar.getLeft()) - jgbVar.getX());
            egbVar.setTranslationY((rectF3.top - egbVar.getTop()) - jgbVar.getY());
            mgb mgbVar = this.G;
            if (mgbVar != null && (z98Var = mgbVar.f) != null) {
                z98Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            egbVar.setScaleX(rectF3.width() / egbVar.getMeasuredWidth());
            egbVar.setScaleY(rectF3.height() / egbVar.getMeasuredHeight());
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
            slc slcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = slcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(q53.h).withEndAction(new dfb(this, z, (byte) 2)).start();
                return;
            }
            slcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        g9d g9dVar = this.W0;
        if (g9dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            lfb lfbVar = new lfb(this, (byte) 0);
            this.f2 = lfbVar;
            gl.e3(lfbVar, 2000L);
        } else if (g9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            g9dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                g9dVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(g9dVar, property, f));
            this.g2.addListener(new z5a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                lfb lfbVar2 = new lfb(this, (byte) 1);
                this.f2 = lfbVar2;
                gl.e3(lfbVar2, 2000L);
            }
        }
    }

    public final void k() {
        zcb zcbVar;
        boolean z;
        if (this.w1 != null && (zcbVar = this.L1) != null && zcbVar.u) {
            File file = zcbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                zcbVar = this.L1;
                zcbVar.W0 = null;
            }
            zcbVar.W0 = zcb.w(this.c, "webp");
            vfb vfbVar = this.w1;
            zcb zcbVar2 = this.L1;
            ArrayList arrayList = zcbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap q0 = vfbVar.q0(arrayList, false, false, true, z, zcbVar2);
            try {
                try {
                    q0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                    if (q0.isRecycled()) {
                        return;
                    }
                } catch (Throwable th) {
                    if (q0 != null && !q0.isRecycled()) {
                        q0.recycle();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                zd4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                this.L1.W0 = null;
                if (q0 == null || q0.isRecycled()) {
                    return;
                }
            }
            q0.recycle();
        }
    }

    public final void k0() {
        veb vebVar = this.r0;
        if (vebVar != null) {
            vebVar.dismiss();
            this.r0 = null;
        }
        veb vebVar2 = new veb(this.b, 86400, this.a);
        vebVar2.K0();
        vebVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = fg7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        vebVar2.L0(inputPeer);
        vebVar2.v1 = this.N;
        vebVar2.K1 = new cfb(this, (byte) 19);
        vebVar2.z0(false);
        vebVar2.I0(1);
        vebVar2.G0(false);
        vebVar2.M1 = new cfb(this, (byte) 20);
        vebVar2.J1 = new hfb(this, (byte) 12);
        this.r0 = vebVar2;
        vebVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.l0(int, boolean, boolean):void");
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
        g56 g56Var = this.E;
        if (g56Var != null) {
            g56Var.b(!z);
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
        wfb wfbVar;
        byte b = this.g0;
        hm2 hm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !hm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        fgb fgbVar = this.B0;
        boolean i = fgbVar.i();
        im2 im2Var = this.H0;
        im2Var.setSelected(i);
        if (hm2Var != null && hm2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !hm2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (wfbVar = this.C0) != null && wfbVar.a && !hm2Var.e && !fgbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !hm2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(im2Var, z6, z);
        c0(this.I0, hm2Var.e, z);
        if (fgbVar.i()) {
            f = fgbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = hm2Var.e;
        kj5 kj5Var = this.o1;
        if (z9) {
            kj5Var.w();
        } else {
            kj5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        gl.Q3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        gl.Q3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = fg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = fg7.e1().getFloat("frontflash_warmth", 0.9f);
            pm4 pm4Var = this.s;
            pm4Var.o = f;
            pm4Var.n = pm4.f(f);
            pm4Var.g();
            pm4Var.p = fg7.e1().getFloat("frontflash_intensity", 1.0f);
            pm4Var.i();
        }
    }

    public final void n0() {
        oyb oybVar = this.I0;
        oybVar.setTranslationX(-0.0f);
        float alpha = (oybVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        pyb pybVar = this.G0;
        pybVar.setTranslationX(-alpha);
        float alpha2 = (pybVar.getAlpha() * gl.M(46.0f)) + alpha;
        im2 im2Var = this.H0;
        im2Var.setTranslationX(-alpha2);
        float alpha3 = (im2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        oyb oybVar2 = this.F0;
        oybVar2.setTranslationX(-alpha3);
        float alpha4 = oybVar2.getAlpha();
        nm4 nm4Var = this.o0;
        nm4Var.setTranslationX(0.0f);
        float alpha5 = nm4Var.getAlpha();
        float M = (alpha4 * gl.M(46.0f)) + alpha3 + gl.M(8.0f);
        gw gwVar = this.J0.a;
        gwVar.setPadding((int) ((alpha5 * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) M, 0);
        gwVar.invalidate();
    }

    public final void o() {
        wfb wfbVar = this.C0;
        boolean z = false;
        if (wfbVar != null && wfbVar.getTextureView() != null) {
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
                    f += gl.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        o69 o69Var = this.i1;
        if (o69Var != null) {
            int[] iArr = o69Var.e;
            zcb zcbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (zcbVar != null && zcbVar.y0) {
                    i2 = iArr[0];
                }
                o69Var.K(i2);
                o69 o69Var2 = this.i1;
                if (o69Var2 != null) {
                    o69Var2.start();
                    return;
                }
                return;
            }
            if (zcbVar != null && zcbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            o69Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            veb vebVar = this.r0;
            if (vebVar != null) {
                vebVar.dismiss();
                this.r0 = null;
            }
            zcb zcbVar = this.L1;
            long j = 0;
            if (zcbVar != null && !zcbVar.h) {
                if ((this.w && zcbVar.g) || zcbVar.b != 0) {
                    zcbVar.j = false;
                }
                zcbVar.i(false);
            }
            this.L1 = null;
            mhc mhcVar = this.S;
            ggb ggbVar = this.Y0;
            if (mhcVar != null && ggbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                lkc lkcVar = ggbVar.E;
                if (lkcVar != null) {
                    lkcVar.f0();
                    ggbVar.E.l0();
                    ggbVar.E = null;
                }
                lkc lkcVar2 = ggbVar.y;
                if (lkcVar2 != null) {
                    j = lkcVar2.S();
                    ggbVar.y.f0();
                    ggbVar.y.l0();
                    ggbVar.y = null;
                }
                lkc lkcVar3 = ggbVar.e;
                if (lkcVar3 != null) {
                    j = lkcVar3.S();
                    ggbVar.e.f0();
                    ggbVar.e.l0();
                    ggbVar.e = null;
                }
                mhcVar.a(Long.valueOf(j), new dfb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (ggbVar != null && !z) {
                ggbVar.set(null);
            }
            e(0.0f, z, new afb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            nw4.a().c(this.A2);
            int i = this.c;
            kr7.f(i).n(this, kr7.B5);
            kr7.f(i).n(this, kr7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        afb afbVar = new afb(this, (byte) 3);
        vfb vfbVar = this.w1;
        zcb zcbVar = this.L1;
        if (vfbVar != null && zcbVar != null) {
            zcbVar.f();
            boolean r0 = vfbVar.r0();
            boolean z = vfbVar.E0.getPainting().E;
            Utilities.g.c(new taa(this, vfbVar, zcbVar.i0, zcbVar.j0, zcbVar, z, r0, afbVar, (byte) 1));
            return;
        }
        afbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new wfb(this, activity, fg7.e1().getBoolean("stories_camera", false));
            ia9 ia9Var = this.P0;
            float f = 0.0f;
            if (ia9Var != null) {
                ia9Var.h0 = 0.0f;
                ia9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new hfb(this, (byte) 0));
            pyb pybVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(pybVar, z, true);
            im2 im2Var = this.H0;
            if (!this.C0.a) {
                f = gl.M(46.0f);
            }
            im2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (fg7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                fg7.e1().edit().putInt("storyhint2", fg7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!it3.g0(this.C0.getContext()) || !fg7.e1().getBoolean("dualcam", it3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && fg7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            uc1 uc1Var = this.D0;
            if (uc1Var == null) {
                uc1Var = new uc1(activity, new cfb(this, (byte) 4));
                this.D0 = uc1Var;
            }
            uc1Var.a(this.C0);
            ty9 ty9Var = this.E0;
            if (ty9Var != null) {
                fgb fgbVar = this.B0;
                Object blurRenderNode = fgbVar.getBlurRenderNode();
                ty9Var.G = fgbVar;
                ty9Var.H = blurRenderNode;
                ty9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        wfb wfbVar;
        if ((this.Q1 || this.R1) && (wfbVar = this.C0) != null && wfbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        zcb zcbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (zcbVar = this.L1) != null) {
            boolean z = zcbVar.K;
            ggb ggbVar = this.Y0;
            tr6 tr6Var = null;
            if (!z) {
                if (zcbVar.Z0 == null) {
                    q = ggbVar.getPhotoBitmap();
                } else {
                    hfb hfbVar = new hfb(this, (byte) 4);
                    Point point = gl.q;
                    q = zcb.q(hfbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                ljc textureView = ggbVar.getTextureView();
                int orientation = ggbVar.getOrientation();
                zcb zcbVar2 = this.L1;
                if (zcbVar2 != null) {
                    tr6Var = zcbVar2.a1;
                }
                id8 id8Var = new id8(this.b, textureView, bitmap, null, orientation, tr6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = id8Var;
                this.r.addView(id8Var);
                gd8 gd8Var = this.D1;
                if (gd8Var != null) {
                    gd8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                ggbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                yc8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                egb egbVar = this.i0;
                if (blurControl != null) {
                    egbVar.addView(blurControl);
                }
                ad8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    egbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new bfb(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new bfb(this, (byte) 2));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(gl.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        fw4 fw4Var = this.N0;
        fgb fgbVar = this.B0;
        if (fw4Var != null) {
            if (fgbVar != null && fgbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            fw4 fw4Var2 = this.N0;
            if (z3 != fw4Var2.Q) {
                fw4Var = fw4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (fw4Var != null) {
            v();
        }
        hr6 hr6Var = this.n2;
        boolean z4 = !z;
        if (fgbVar != null && fgbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        fw4 fw4Var3 = new fw4(this, this.c, this.b, this.a, hr6Var, z, z4, z2);
        this.N0 = fw4Var3;
        fw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(fgbVar.i());
        this.N0.setMaxCount(Math.min(10, dm2.b() - fgbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new afb(this, (byte) 17));
        this.N0.setOnSelectListener(new rp2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new pk6(this, (byte) 2));
        z76 z76Var = this.m2;
        if (z76Var != null) {
            lr0 lr0Var = this.N0.e;
            lr0Var.B = z76Var;
            lr0Var.k0();
        }
        this.n.addView(this.N0, rxe.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rgb.t():void");
    }

    public final void u(boolean z) {
        uc1 uc1Var = this.D0;
        if (uc1Var != null) {
            uc1Var.f = null;
            Utilities.e.a((a39) uc1Var.h);
            this.D0 = null;
            fgb fgbVar = this.B0;
            if (fgbVar != null) {
                fgbVar.c.b(null);
            }
        }
        ty9 ty9Var = this.E0;
        if (ty9Var != null) {
            ty9Var.G = null;
            ty9Var.H = null;
            ty9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new afb(this, (byte) 9));
                return;
            }
            b0(new afb(this, (byte) 10));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            fgb fgbVar2 = this.B0;
            if (fgbVar2 != null) {
                fgbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        fw4 fw4Var = this.N0;
        if (fw4Var == null) {
            return;
        }
        this.n.removeView(fw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        qua quaVar = this.p2;
        if (quaVar != null) {
            quaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        id8 id8Var = this.C1;
        if (id8Var == null) {
            return;
        }
        id8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        egb egbVar = this.i0;
        if (textureView != null) {
            egbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        yc8 yc8Var = this.F1;
        if (yc8Var != null) {
            egbVar.removeView(yc8Var);
            this.F1 = null;
        }
        ad8 ad8Var = this.G1;
        if (ad8Var != null) {
            egbVar.removeView(ad8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        vfb vfbVar = this.w1;
        if (vfbVar != null) {
            vfbVar.H0.removeAllViews();
            vfb vfbVar2 = this.w1;
            tc1 tc1Var = vfbVar2.a2;
            if (tc1Var != null) {
                tc1Var.b.c();
                uc1 uc1Var = tc1Var.c;
                if (uc1Var != null) {
                    uc1Var.e();
                    tc1Var.c = null;
                }
            }
            vfbVar2.E0.h();
            vfbVar2.H0.setVisibility(8);
            vfbVar2.G0.setVisibility(8);
            vfbVar2.u0.postRunnable(new wj6((byte) 12));
            x08 x08Var = vfbVar2.e2;
            if (x08Var != null) {
                x08Var.dismiss();
            }
            vn2 vn2Var = vfbVar2.J1;
            if (vn2Var != null) {
                vn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ff9 ff9Var = this.x1;
            egb egbVar = this.i0;
            if (ff9Var != null) {
                egbVar.removeView(ff9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                egbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                egbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                egbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                egbVar.removeView(view4);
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
