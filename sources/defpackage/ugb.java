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
public final class ugb implements jr7 {
    public static ugb H2;
    public dm2 A0;
    public View A1;
    public final pfb A2;
    public final igb B0;
    public View B1;
    public boolean B2;
    public zfb C0;
    public ld8 C1;
    public boolean C2;
    public uc1 D0;
    public final jd8 D1;
    public boolean D2;
    public final h56 E;
    public final wy9 E0;
    public TextureView E1;
    public egb E2;
    public ValueAnimator F;
    public final ryb F0;
    public bd8 F1;
    public float F2;
    public pgb G;
    public final syb G0;
    public dd8 G1;
    public ValueAnimator G2;
    public float H;
    public final im2 H0;
    public File H1;
    public final RectF I;
    public final ryb I0;
    public ArrayList I1;
    public float J;
    public final hm2 J0;
    public ArrayList J1;
    public boolean K;
    public final vlc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public cdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public gw4 N0;
    public long N1;
    public long O;
    public ds3 O0;
    public boolean O1;
    public boolean P;
    public final la9 P0;
    public int P1;
    public final on Q;
    public final o51 Q0;
    public boolean Q1;
    public Runnable R;
    public final rfb R0;
    public boolean R1;
    public phc S;
    public final om4 S0;
    public boolean S1;
    public int T;
    public final om4 T0;
    public boolean T1;
    public int U;
    public final hj5 U0;
    public float U1;
    public int V;
    public final hj5 V0;
    public int V1;
    public boolean W;
    public final j9d W0;
    public boolean W1;
    public boolean X;
    public final lj5 X0;
    public boolean X1;
    public boolean Y;
    public final jgb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final d73 a;
    public int a0;
    public final nxb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final mlc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final zq8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final kgb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final qfb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final nr3 f1;
    public Runnable f2;
    public byte g0;
    public r69 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final u69 h1;
    public sdb h2;
    public final hgb i0;
    public r69 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final m81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final lj5 l1;
    public boolean l2;
    public final hdb m0;
    public final lj5 m1;
    public a86 m2;
    public final tgb n;
    public final FrameLayout n0;
    public final lj5 n1;
    public ir6 n2;
    public final om4 o0;
    public final lj5 o1;
    public ValueAnimator o2;
    public final d7a p0;
    public final ar8 p1;
    public tua p2;
    public final dra q0;
    public final mac q1;
    public Boolean q2;
    public final mgb r;
    public yeb r0;
    public kc1 r1;
    public ffb r2;
    public final qm4 s;
    public final em0 s0;
    public fgb s1;
    public AnimatorSet s2;
    public final y00 t0;
    public ggb t1;
    public boolean t2;
    public final hv8 u0;
    public final nxb u1;
    public int u2;
    public boolean v0;
    public final o51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public yfb w1;
    public qgb w2;
    public long x;
    public String x0;
    public if9 x1;
    public boolean x2;
    public lgb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public dfb y2;
    public web z0;
    public View z1;
    public lm3 z2;

    public ugb(Activity activity, int i) {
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
        this.z0 = new web();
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
        ufb ufbVar = new ufb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new nw4() {
            @Override
            public final void a(kw4 kw4Var, int[] iArr) {
                la9 la9Var = ugb.this.P0;
                if (la9Var != null) {
                    la9Var.h();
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
        tgb tgbVar = new tgb(this, activity);
        this.n = tgbVar;
        jfb jfbVar = new jfb(this, (byte) 7);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(tgbVar, jfbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        qm4 qm4Var = new qm4(activity, windowManager, this.n, layoutParams);
        this.s = qm4Var;
        qm4Var.a(new cgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tgb tgbVar2 = this.n;
        mgb mgbVar = new mgb(this, activity);
        this.r = mgbVar;
        tgbVar2.addView(mgbVar);
        mgb mgbVar2 = this.r;
        hgb hgbVar = new hgb(this, activity);
        this.i0 = hgbVar;
        mgbVar2.addView(hgbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new em0(this.i0);
        this.t0 = new Object();
        mgb mgbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        mgbVar3.addView(frameLayout);
        mgb mgbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mgbVar4.addView(frameLayout2);
        mgb mgbVar5 = this.r;
        hdb hdbVar = new hdb((byte) 1, activity, this);
        this.m0 = hdbVar;
        mgbVar5.addView(hdbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        mgb mgbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        mgbVar6.addView(frameLayout3);
        h31.a(this.n, new az((byte) 16));
        igb igbVar = new igb(this, activity, this.s0, this.r, d73Var);
        this.B0 = igbVar;
        tgb tgbVar3 = this.n;
        Objects.requireNonNull(tgbVar3);
        igbVar.setCancelGestures(new ubb(tgbVar3, (byte) 7));
        this.B0.setResetState(new dfb(this, (byte) 21));
        this.i0.addView(this.B0, uxe.e(-1, -1, 119));
        this.B0.setOnClickListener(new lfb(this, (byte) 13));
        hgb hgbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        hgbVar2.setBackgroundColor(i2);
        hgb hgbVar3 = this.i0;
        xi xiVar = bnc.a;
        hgbVar3.setOutlineProvider(new zmc(0, gl.M(12.0f)));
        this.i0.setClipToOutline(true);
        dfb dfbVar = new dfb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        q53 q53Var = q53.h;
        view.s = new lm((View) view, 0L, 350L, q53Var);
        view.J = new a78(view, (byte) 9);
        view.y = dfbVar;
        this.D1 = view;
        jgb jgbVar = new jgb(this, activity, this.s0, this.t0);
        this.Y0 = jgbVar;
        jgbVar.setCollageView(this.B0);
        jgb jgbVar2 = this.Y0;
        jgbVar2.w = new dfb(this, (byte) 23);
        jgbVar2.setOnTapListener(new dfb(this, (byte) 24));
        this.Y0.setVisibility(8);
        jgb jgbVar3 = this.Y0;
        jgbVar3.O = new dfb(this, (byte) 25);
        this.i0.addView(jgbVar3, uxe.e(-1, -1, 119));
        this.i0.addView(this.D1, uxe.e(-1, -1, 119));
        tgb tgbVar4 = this.n;
        kgb kgbVar = new kgb(this, activity, tgbVar4, tgbVar4, this.r, d73Var, this.s0);
        this.d1 = kgbVar;
        kgbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new vka((byte) 15));
        h31.a(this.m0, new fy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new efb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new efb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new efb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new efb(this, (byte) 7));
        hv8 hv8Var = new hv8((byte) 13, activity, this);
        this.u0 = hv8Var;
        this.r.addView(hv8Var);
        nxb nxbVar = new nxb(activity, this.r, this.i0, d73Var, this.s0);
        this.a1 = nxbVar;
        nxbVar.setOnTimelineClick(new dfb(this, (byte) 17));
        this.a1.setOnHeightChange(new dfb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, uxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        mlc mlcVar = new mlc(activity);
        this.b1 = mlcVar;
        mlcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, uxe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, uxe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, uxe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        nxb nxbVar2 = new nxb(activity, this.r, this.i0, d73Var, this.s0);
        this.u1 = nxbVar2;
        nxbVar2.Y0 = true;
        nxbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, uxe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qfb qfbVar = new qfb(this, activity, d73Var, this.s0);
        this.e1 = qfbVar;
        qfbVar.setVisibility(8);
        this.m0.addView(this.e1, uxe.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(ve6.M0(2131754874, null));
        om4 om4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        om4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        om4 om4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        om4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(ctb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new lfb(this, (byte) 2));
        this.j0.addView(this.o0, uxe.e(56, 56, 51));
        this.s.a(this.o0);
        d7a d7aVar = new d7a(activity, i);
        this.p0 = d7aVar;
        d7aVar.a(false, false);
        this.p0.setOnClickListener(new e29(this, activity, (byte) 28));
        this.j0.addView(this.p0, uxe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        dra draVar = new dra(activity);
        this.q0 = draVar;
        draVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(ve6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, uxe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, uxe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        efb efbVar = new efb(this, (byte) 8);
        tgb tgbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = efbVar;
        imageView2.a = i;
        imageView2.b = tgbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ctb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new ri3(imageView2, (byte) 4));
        imageView2.f = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        lj5 lj5Var = new lj5(activity, 1);
        lj5Var.o(1.0f, -71.0f);
        lj5Var.d = 2000L;
        lj5Var.V = false;
        lj5Var.I.r(true, false);
        this.l1 = lj5Var;
        lj5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        u69 u69Var = this.h1;
        cdb cdbVar = this.L1;
        if (cdbVar != null && cdbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        u69Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(ctb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new lfb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        m81 m81Var = new m81(activity);
        this.k1 = m81Var;
        m81Var.setBackground(ctb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new lfb(this, (byte) 4));
        this.k0.addView(this.k1, uxe.r(46, 56, 53));
        this.k0.addView(this.h1, uxe.r(46, 56, 53));
        this.k0.addView(this.f1, uxe.e(46, 56, 53));
        ryb rybVar = new ryb(activity);
        this.F0 = rybVar;
        rybVar.setBackground(ctb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new lfb(this, (byte) 5));
        this.F0.setOnLongClickListener(new xs(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, uxe.e(56, 56, 53));
        syb sybVar = new syb(activity);
        this.G0 = sybVar;
        sybVar.setContentDescription(ve6.M0(2131754882, null));
        this.G0.setOnClickListener(new lfb(this, (byte) 6));
        boolean g0 = jt3.g0(activity);
        syb sybVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        sybVar2.setVisibility(i4);
        syb sybVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sybVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, uxe.e(56, 56, 53));
        ?? rybVar2 = new ryb(activity);
        this.H0 = rybVar2;
        rybVar2.setContentDescription(ve6.M0(2131754891, null));
        this.H0.setBackground(ctb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (dm2) dm2.a().get(6);
        }
        this.H0.setOnClickListener(new lfb(this, (byte) 7));
        this.H0.a(new em2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, uxe.e(56, 56, 53));
        ryb rybVar3 = new ryb(activity);
        this.I0 = rybVar3;
        rybVar3.setContentDescription(ve6.M0(2131754890, null));
        this.I0.setBackground(ctb.f0(553648127, 1, -1));
        this.I0.a(new em2(new dm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new lfb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, uxe.e(56, 56, 53));
        hm2 hm2Var = new hm2(activity, this.s);
        this.J0 = hm2Var;
        hm2Var.a.z0(6);
        this.J0.setSelected((dm2) null);
        this.J0.setOnLayoutClick(new efb(this, (byte) 9));
        this.j0.addView(this.J0, uxe.e(-1, 56, 53));
        lj5 lj5Var2 = new lj5(activity, 1);
        lj5Var2.o(1.0f, -20.0f);
        lj5Var2.d = 5000L;
        lj5Var2.j(true);
        lj5Var2.u(ve6.M0(2131744362, null));
        lj5Var2.r0 = new nxa((byte) 4);
        this.m1 = lj5Var2;
        lj5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        lj5 lj5Var3 = new lj5(activity, 2);
        lj5Var3.o(0.0f, 28.0f);
        lj5Var3.d = 5000L;
        lj5Var3.q(true);
        this.n1 = lj5Var3;
        this.j0.addView(lj5Var3, uxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        lj5 lj5Var4 = new lj5(activity, 1);
        lj5Var4.o(1.0f, -20.0f);
        lj5Var4.d = 5000L;
        lj5Var4.u(ve6.M0(2131744350, null));
        this.o1 = lj5Var4;
        lj5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, uxe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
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
        this.j0.addView(this.K0, uxe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        la9 la9Var = new la9(activity);
        this.P0 = la9Var;
        la9Var.setDelegate(ufbVar);
        la9 la9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        la9Var2.o0 = -1.0f;
        la9Var2.p0 = z;
        la9Var2.invalidate();
        this.l0.addView(this.P0, uxe.e(-1, 100, 87));
        this.s.a(this.P0);
        la9 la9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        la9Var3.e(true, f2);
        o51 o51Var = new o51(d73Var, activity, true);
        this.Q0 = o51Var;
        o51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ve6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, uxe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new lfb(this, (byte) 9));
        lj5 lj5Var5 = new lj5(activity, 3);
        lj5Var5.q(true);
        lj5Var5.u(ve6.M0(2131744360, null));
        lj5Var5.h = gl.M(320.0f);
        lj5Var5.d = 5000L;
        lj5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = lj5Var5;
        this.l0.addView(lj5Var5, uxe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        j9d j9dVar = new j9d(activity);
        this.W0 = j9dVar;
        j9dVar.N = false;
        j9dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, uxe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new jfb(this, (byte) 8));
        j9d j9dVar2 = this.W0;
        this.U1 = 0.0f;
        j9dVar2.b(false, 0.0f);
        wy9 wy9Var = new wy9(activity, i, new dfb(this, (byte) 20));
        this.E0 = wy9Var;
        wy9Var.c = new efb(this, (byte) 10);
        this.l0.addView(wy9Var, uxe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rfb rfbVar = new rfb(this, activity);
        this.R0 = rfbVar;
        rfbVar.setOnSwitchModeListener(new efb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new efb(this, (byte) 12));
        this.n0.addView(this.R0, uxe.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(ve6.M0(2131754747, null));
        this.S0.setImageResource(2131232793);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(ctb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, uxe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new lfb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(ve6.M0(2131748536, null));
        this.T0.setImageResource(2131232794);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(ctb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, uxe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new lfb(this, (byte) 11));
        hj5 hj5Var = new hj5(activity);
        this.U0 = hj5Var;
        this.n0.addView(hj5Var, uxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        hj5 hj5Var2 = new hj5(activity);
        this.V0 = hj5Var2;
        hj5Var2.a.t(ve6.M0(2131744349, null), false, true);
        hj5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, uxe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o51 o51Var2 = new o51(d73Var, activity, true);
        o51Var2.setRoundRadius(24);
        this.v1 = o51Var2;
        o51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ve6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new lfb(this, (byte) 12));
        this.n0.addView(this.v1, uxe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, uxe.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, ve6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, ve6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, ve6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, ve6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, ve6.M0(2131754806, null));
        String M0 = ve6.M0(2131745360, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        yq8 yq8Var = new yq8(frameLayout5, activity, M0, true);
        frameLayout5.c = yq8Var;
        yq8Var.setContentDescription(ve6.M0(2131745360, null));
        frameLayout5.addView(frameLayout5.c, uxe.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new efb(this, (byte) 13));
        this.n0.addView(this.c1, uxe.e(-1, 52, 23));
        mac macVar = new mac(activity);
        this.q1 = macVar;
        macVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, uxe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        ar8 ar8Var = new ar8(activity, i, d73Var);
        this.p1 = ar8Var;
        this.i0.addView(ar8Var, uxe.e(-1, -1, 119));
        m0(false);
    }

    public static ugb D(Activity activity, int i) {
        ugb ugbVar = H2;
        if (ugbVar != null && (ugbVar.b != activity || ugbVar.c != i)) {
            ugbVar.p(false);
            ugbVar = null;
            H2 = null;
        }
        if (ugbVar == null) {
            ugb ugbVar2 = new ugb(activity, i);
            H2 = ugbVar2;
            return ugbVar2;
        }
        return ugbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = m00.e(context, 2131232791);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ugb ugbVar = H2;
        if (ugbVar != null) {
            ugbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        cdb cdbVar = this.L1;
        if (cdbVar != null) {
            return cdbVar.r();
        }
        return 1;
    }

    public final String B() {
        zfb zfbVar = this.C0;
        if (zfbVar != null && zfbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ds3 C() {
        if (this.O0 == null) {
            ds3 ds3Var = new ds3(this.b);
            this.O0 = ds3Var;
            this.l0.addView(ds3Var, uxe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        zfb zfbVar = this.C0;
        if (zfbVar != null && zfbVar.getCameraSession() != null) {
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
            r69 r69Var = new r69(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = r69Var;
            r69Var.h = true;
            cdb cdbVar = this.L1;
            if (cdbVar != null && cdbVar.y0) {
                r69Var.H(35);
                this.i1.K(36);
            } else {
                r69Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = ctb.v0(ctb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(ctb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new lfb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, uxe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        yfb yfbVar = this.w1;
        if (yfbVar == null) {
            return;
        }
        this.w2 = null;
        yfbVar.getTopLayout().setAlpha(0.0f);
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
        gw4 gw4Var;
        if (!this.X && (gw4Var = this.N0) != null) {
            if (gw4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            sdb sdbVar = this.h2;
            if (sdbVar != null) {
                gl.r(sdbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new sdb(this, runnable, (byte) 4);
            jgb jgbVar = this.Y0;
            jgbVar.setAlpha(0.0f);
            jgbVar.setVisibility(0);
            jgbVar.n(this.L1, this.h2, j);
            jgbVar.q(this.L1, false);
            gl.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.L():boolean");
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
        la9 la9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            la9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        kgb kgbVar = this.d1;
        hdb hdbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            hdbVar.setVisibility(i8);
            kgbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        mlc mlcVar = this.b1;
        jgb jgbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            hdbVar.setVisibility(i5);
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
            jgbVar.setVisibility(i6);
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
            mac macVar = this.q1;
            macVar.setAlpha(0.0f);
            macVar.setVisibility(8);
            mlcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        jd8 jd8Var = this.D1;
        if (i2 == 1) {
            cdb cdbVar = this.L1;
            if (cdbVar == null || !cdbVar.n) {
                t();
                G();
            }
            if (jd8Var != null) {
                jd8Var.setAllowTouch(false);
            }
            jgbVar.x(2, false);
            jgbVar.x(3, false);
            jgbVar.x(4, false);
            jgbVar.x(5, false);
            jgbVar.x(7, false);
            cdb cdbVar2 = this.L1;
            j = 0;
            if (cdbVar2 != null && cdbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            mlcVar.setVisibility(i4);
            hdbVar.setAlpha(1.0f);
            hdbVar.setTranslationY(0.0f);
            cdb cdbVar3 = this.L1;
            if (cdbVar3 == null || cdbVar3.J0 == 0) {
                i9 = 0;
            }
            kgbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ds3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ie3 ie3Var = C.h;
            if (ie3Var != null) {
                gl.r(ie3Var);
            }
            ie3 ie3Var2 = new ie3(C, (byte) 17);
            C.h = ie3Var2;
            gl.e3(ie3Var2, 3500L);
            la9Var.h();
        }
        this.W1 = false;
        if (jd8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            jd8Var.setAllowTouch(z2);
        }
        if (kgbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            kgbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            ov6.d0(i10).D(0);
            ov6.d0(i10).Y0(false, true, false, 0);
            ov6.d0(i10).Y0(false, true, false, 2);
            dbb O1 = fg7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            fg7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            hgb hgbVar = this.i0;
            hgbVar.setAlpha(1.0f);
            hgbVar.setTranslationX(0.0f);
            hgbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        dfb dfbVar = this.y2;
        if (dfbVar != null) {
            dfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        cdb cdbVar = this.L1;
        if (cdbVar != null) {
            if (cdbVar.n) {
                t();
                G();
                r();
            } else if (cdbVar.u) {
                if (cdbVar.K) {
                    this.Y0.t(cdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        gf9 gf9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new dfb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null) {
            kgbVar.f.v();
        }
        la9 la9Var = this.P0;
        if (la9Var != null) {
            la9Var.h();
        }
        ar8 ar8Var = this.p1;
        if (ar8Var != null) {
            dbb O1 = fg7.s1(ar8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(bgc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            ar8Var.b = O1.b.m() + i + 1;
            ar8Var.c.invalidate();
        }
        yfb yfbVar = this.w1;
        if (yfbVar != null && (gf9Var = yfbVar.E0.d) != null) {
            gf9Var.postRunnable(gf9Var.x);
        }
        jgb jgbVar = this.Y0;
        if (jgbVar != null) {
            jgbVar.x(0, false);
        }
        is3 is3Var = fg7.s1(this.c).O1().w;
        if (!is3Var.c && !is3Var.d) {
            is3Var.d = true;
            es3 es3Var = new es3(is3Var, (byte) 1);
            vi7 a0 = vi7.a0(is3Var.a);
            a0.a.c(new kd7((Object) a0, false, (Object) es3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        yfb yfbVar;
        fgb fgbVar;
        ggb ggbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        yfb yfbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (yfbVar2 = this.w1) != null) {
            yfbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (yfbVar = this.w1) != null) {
            yfbVar.T0.setLayerType(0, null);
        }
        jd8 jd8Var = this.D1;
        if (jd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            jd8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            fgb fgbVar2 = this.s1;
            if (fgbVar2 != null) {
                fgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (fgbVar = this.s1) != null) {
            fgbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            fgb fgbVar3 = this.s1;
            fgbVar3.y = null;
            o43 o43Var = fgbVar3.f;
            o43Var.M = null;
            o43Var.d = null;
            o43Var.K = false;
            fgbVar3.d.setVisibility(8);
            fgbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            ggb ggbVar2 = this.t1;
            if (ggbVar2 != null) {
                ggbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (ggbVar = this.t1) != null) {
            ggbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            ggb ggbVar3 = this.t1;
            ggbVar3.b = null;
            o43 o43Var2 = ggbVar3.h;
            o43Var2.M = null;
            o43Var2.d = null;
            o43Var2.K = false;
            ggbVar3.e.setVisibility(8);
            ggbVar3.setVisibility(8);
        }
    }

    public final void R(ogb ogbVar) {
        vx n;
        tgb tgbVar;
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
        if (windowManager != null && (tgbVar = this.n) != null && tgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, tgbVar, layoutParams);
            windowManager.addView(tgbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = fg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ogbVar != null) {
            this.G = ogbVar;
            this.K = ogbVar.a;
            rectF.set(ogbVar.c);
            this.H = ogbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new dfb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ngb ngbVar, cdb cdbVar, long j) {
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
        this.L1 = cdbVar;
        this.P1 = cdbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ngbVar != null) {
            this.G = ngbVar;
            this.K = ngbVar.a;
            rectF.set(ngbVar.c);
            this.H = ngbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        cdb cdbVar2 = this.L1;
        if (cdbVar2 != null) {
            this.d1.setText(cdbVar2.C0);
        }
        K(new dfb(this, (byte) 2), j);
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
        ix5 ix5Var;
        jgb jgbVar = this.Y0;
        if (jgbVar != null) {
            jgbVar.x(4, true);
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null && (ix5Var = kgbVar.V0) != null) {
            ix5Var.v();
            kgbVar.V0 = null;
        }
        np8 np8Var = new np8((e) new agb(this, (byte) 1), 14, false);
        np8Var.setOnDismissListener(new nfb(this, (byte) 1));
        np8Var.show();
    }

    public final void U(ngb ngbVar, cdb cdbVar) {
        int i;
        boolean z;
        int i2;
        vx n;
        tgb tgbVar;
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
        if (windowManager != null && (tgbVar = this.n) != null && tgbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, tgbVar, layoutParams);
            windowManager.addView(tgbVar, layoutParams);
            g0();
        }
        this.L1 = cdbVar;
        afb.a(i3, cdbVar);
        cdb cdbVar2 = this.L1;
        if (cdbVar2 != null && cdbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (cdbVar2 != null && cdbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = fg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ngbVar != null) {
            this.G = ngbVar;
            this.K = ngbVar.a;
            rectF.set(ngbVar.c);
            this.H = ngbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        mgb mgbVar = this.r;
        mgbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        mgbVar.setTranslationX(0.0f);
        mgbVar.setTranslationY(0.0f);
        mgbVar.b(0.0f);
        mgbVar.setScaleX(1.0f);
        mgbVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        cdb cdbVar3 = this.L1;
        if (cdbVar3 != null) {
            this.d1.setText(cdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dfb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        if9 if9Var = this.x1;
        if (if9Var != null) {
            if9Var.bringToFront();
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
        mac macVar = this.q1;
        if (macVar != null) {
            macVar.bringToFront();
        }
        jd8 jd8Var = this.D1;
        if (jd8Var != null) {
            jd8Var.bringToFront();
        }
        bd8 bd8Var = this.F1;
        if (bd8Var != null) {
            bd8Var.bringToFront();
        }
        dd8 dd8Var = this.G1;
        if (dd8Var != null) {
            dd8Var.bringToFront();
        }
        ar8 ar8Var = this.p1;
        if (ar8Var != null) {
            ar8Var.bringToFront();
        }
        kc1 kc1Var = this.r1;
        if (kc1Var != null) {
            kc1Var.bringToFront();
        }
    }

    public final void W(cdb cdbVar, boolean z) {
        File file;
        View view;
        float f;
        cdb cdbVar2;
        boolean z2;
        int i;
        if (cdbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = cdbVar.O0;
            } else {
                file = cdbVar.N0;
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
            ojc textureView = this.Y0.getTextureView();
            if (cdbVar.K && !cdbVar.u && textureView != null) {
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
            File file2 = cdbVar.Q0;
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
                    ae4.g(e, true);
                }
            }
            File file3 = cdbVar.P0;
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
                    ae4.g(e2, true);
                }
            }
            yfb yfbVar = this.w1;
            if (yfbVar != null && yfbVar.H0 != null) {
                canvas.save();
                canvas.scale(f, f);
                yfb yfbVar2 = this.w1;
                yfbVar2.y0 = true;
                g18 g18Var = yfbVar2.H0;
                g18Var.a = true;
                g18Var.draw(canvas);
                yfb yfbVar3 = this.w1;
                yfbVar3.H0.a = false;
                yfbVar3.y0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = cdb.w(this.c, "jpg");
            if (z) {
                cdbVar2 = cdbVar;
                z2 = z;
                Utilities.g.c(new ge7(this, createBitmap, z2, w, cdbVar2, (byte) 22));
            } else {
                cdbVar2 = cdbVar;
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
                    ae4.g(e3, true);
                }
            }
            if (!z2) {
                cdbVar2.N0 = w;
            }
            cdbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        vx n;
        int size;
        char c;
        View[] viewPages;
        mdc[] mdcVarArr;
        yeb yebVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (yebVar != null) {
            yebVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        jx0 jx0Var = jx0.APP_ERROR;
        if (z) {
            nr3 nr3Var = this.f1;
            nr3Var.getClass();
            nr3Var.c(ve6.N0("VideoConvertFail"));
            jx0Var.a();
            yq8 yq8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            gl.B3(i, yq8Var, null);
            return;
        }
        kgb kgbVar = this.d1;
        if (kgbVar != null && kgbVar.o()) {
            jx0Var.a();
            hn hnVar = kgbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, hnVar, null);
            kgbVar.e();
            return;
        }
        cdb cdbVar = this.L1;
        int i3 = this.c;
        if ((cdbVar == null || (!cdbVar.g && cdbVar.J0 == 0)) && (n = fg7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = fg7.s1(i3).l5();
        d73 d73Var = this.a;
        char c2 = 1;
        if (kgbVar != null && !this.L1.D0) {
            CharSequence text = kgbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((vrb[]) spannable.getSpans(0, text.length(), vrb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new p31(this.n, d73Var).Q(2131624343, 36, gl.O2(ve6.M0(2131744227, null), ctb.Xc, 0, new ofb(this, (byte) 1), d73Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    gl.B3(i4, kgbVar, null);
                    return;
                }
            }
        }
        cdb cdbVar2 = this.L1;
        if (!cdbVar2.g && cdbVar2.J0 == 0) {
            if (this.O != 0) {
                cdbVar2.v0 = fg7.s1(i3).j1(this.O);
            }
            jgb jgbVar = this.Y0;
            jgbVar.x(3, true);
            yeb yebVar2 = new yeb(this.b, this.L1.I0, d73Var);
            yebVar2.M0(this.L1.E0);
            yebVar2.L0(this.L1.v0);
            yebVar2.v1 = this.N;
            yebVar2.K1 = new efb(this, (byte) 15);
            yebVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            yebVar2.I0(size);
            yebVar2.G0(false);
            CharSequence text2 = kgbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (mdc mdcVar : (mdc[]) ((Spanned) text2).getSpans(0, text2.length(), mdc.class)) {
                    if (mdcVar != null) {
                        try {
                            TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(Long.parseLong(mdcVar.getURL())));
                            if (X1 != null && !ogc.D(X1) && ogc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(ogc.p(X1));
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
                            TLObject c22 = fg7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !ogc.D(user) && user.id != 777000 && !ogc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = fg7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !ogc.D(user2) && user2.id != 777000 && !ogc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            yebVar2.I1 = arrayList2;
            yebVar2.M1 = new efb(this, (byte) 16);
            yebVar2.N1 = new efb(this, (byte) 17);
            yebVar2.J1 = new jfb(this, (byte) 11);
            this.r0 = yebVar2;
            cdb cdbVar3 = this.L1;
            if (cdbVar3.K) {
                if (jgbVar != null && !cdbVar3.f0 && this.g0 != 2) {
                    cdbVar3.e0 = jgbVar.getCurrentPosition();
                    shc efbVar = new efb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = jgbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    jgbVar.g(efbVar, viewArr);
                }
                yeb yebVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                dfb dfbVar = new dfb(this, (byte) 27);
                if (bitmap != null) {
                    yebVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                yebVar3.R1 = bitmapDrawable;
                yebVar3.S1 = dfbVar;
                vr1 vr1Var = yebVar3.h1;
                if (vr1Var != null) {
                    for (View view3 : vr1Var.getViewPages()) {
                        if (view3 instanceof teb) {
                            teb tebVar = (teb) view3;
                            tebVar.h(false);
                            tebVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new nfb(this, (byte) 0));
            this.r0.show();
            return;
        }
        cdbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(pgb pgbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (pgbVar != null) {
            this.G = pgbVar;
            this.K = pgbVar.a;
            rectF.set(pgbVar.c);
            this.H = pgbVar.b;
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
                        int i = ctb.L5;
                        alertDialog$Builder.l(2131624119, 72, ctb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(ve6.M0(2131747027, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(ve6.M0(2131747019, null), new jfb(this, (byte) 5));
                        alertDialog$Builder.g(ve6.M0(2131751729, null), null);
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
                    CameraController.getInstance().initCamera(new dfb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ow4.a().c;
        pfb pfbVar = this.A2;
        if (!arrayList.contains(pfbVar)) {
            arrayList.add(pfbVar);
        }
        int i = this.c;
        nr7.f(i).a(this, nr7.B5);
        nr7.f(i).a(this, nr7.c3);
    }

    public final void b0(Runnable runnable) {
        zfb zfbVar = this.C0;
        if (zfbVar != null && zfbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new pxa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 21));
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
        mgb mgbVar = this.r;
        float f = mgbVar.a;
        float f2 = mgbVar.b;
        mgbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new vy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(q53.h);
        this.k2.addListener(new wfb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new xfb(this, (byte) 1)).setListener(new pw(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(q53.h).start();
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
        ds3 ds3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            gw4 gw4Var = this.N0;
            if (gw4Var == null) {
                if (z) {
                    s(false);
                }
                gw4Var = this.N0;
                if (gw4Var == null) {
                    return;
                }
            }
            if (gw4Var.V) {
                this.r2 = new ffb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            tua tuaVar = this.p2;
            if (tuaVar != null) {
                tuaVar.d();
                this.p2 = null;
            }
            gw4 gw4Var2 = this.N0;
            if (gw4Var2 == null) {
                if (z) {
                    s(false);
                }
                gw4Var2 = this.N0;
                if (gw4Var2 == null) {
                    return;
                }
            }
            gw4Var2.L = false;
            if (z && (ds3Var = this.O0) != null) {
                ds3Var.a(false);
            }
            int i2 = 4;
            mgb mgbVar = this.r;
            if (mgbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                mgbVar.setImportantForAccessibility(i);
            }
            gw4 gw4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            gw4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            tgb tgbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (tgbVar.getHeight() - this.N0.h()) + (gl.n * 2.5f);
            }
            tgbVar.getHeight();
            gw4 gw4Var4 = this.N0;
            gw4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                tua tuaVar2 = new tua(gw4Var4, tua.p, height);
                this.p2 = tuaVar2;
                tuaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new a32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new kfb(this, (byte) 0));
                this.o2.addListener(new wfb(this, (byte) 1));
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
            ae4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        mgb mgbVar = this.r;
        if (z) {
            this.Q.d();
            nr7.e().k(nr7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new kfb(this, (byte) 5));
            this.F.addListener(new nm4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(q53.h);
            } else if (f <= 0.0f && mgbVar.a >= gl.M(20.0f)) {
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
                this.F.setInterpolator(new ea4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        mgbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        ryb rybVar = this.F0;
        rybVar.clearAnimation();
        zfb zfbVar = this.C0;
        if ((zfbVar != null && zfbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(rybVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    rybVar.setContentDescription(ve6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            rybVar.setContentDescription(ve6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                rybVar.setContentDescription(ve6.M0(2131754909, null));
                i = 2131231760;
            }
            rybVar.setContentDescription(ve6.M0(2131754910, null));
            i = 2131231759;
        }
        if (rybVar.n != i) {
            rybVar.n = i;
            ValueAnimator valueAnimator = rybVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                rybVar.r = null;
            }
            rybVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(rybVar, z, true);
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
            lj5 lj5Var = this.m1;
            if (lj5Var != null) {
                lj5Var.f(true);
            }
            lj5 lj5Var2 = this.n1;
            if (lj5Var2 != null) {
                lj5Var2.f(true);
            }
            lj5 lj5Var3 = this.l1;
            if (lj5Var3 != null) {
                lj5Var3.f(true);
            }
            lj5 lj5Var4 = this.X0;
            if (lj5Var4 != null) {
                lj5Var4.f(true);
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
        rfb rfbVar = this.R0;
        hj5 hj5Var = this.V0;
        hj5 hj5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(hj5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(hj5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(hj5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(hj5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rfbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = gl.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(rfbVar, property2, f5));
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
        hj5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = gl.M(16.0f);
        }
        hj5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        hj5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(16.0f);
        }
        hj5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        rfbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = gl.M(16.0f);
        }
        rfbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        r69 r69Var = this.g1;
        if (r69Var == null) {
            r69 r69Var2 = new r69(2131624089, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = r69Var2;
            r69Var2.G *= 1.5f;
            r69Var = r69Var2;
        }
        this.h1.setAnimation(r69Var);
        r69 r69Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            r69Var3.I(i, false, false);
        } else if (z) {
            if (r69Var3.b0 > 20) {
                r69Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = r69Var3.b0;
            if (i2 != 0 && i2 < 43) {
                r69Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        cdb cdbVar;
        Runnable runnable2;
        jgb jgbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ld8 ld8Var = this.C1;
        if (ld8Var != null && (cdbVar = this.L1) != null) {
            cdbVar.j |= ld8Var.a();
            cdb cdbVar2 = this.L1;
            ld8 ld8Var2 = this.C1;
            File file = cdbVar2.Z0;
            if (file != null) {
                file.delete();
                cdbVar2.Z0 = null;
            }
            ur6 savedFilterState = ld8Var2.getSavedFilterState();
            cdbVar2.a1 = savedFilterState;
            if (!cdbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ld8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = cdbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, cdbVar2.k0 / 2.0f, cdbVar2.l0 / 2.0f);
                        matrix.postRotate(-cdbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        cdbVar2.n0.preScale(cdbVar2.k0 / createBitmap.getWidth(), cdbVar2.l0 / createBitmap.getHeight());
                        cdbVar2.k0 = createBitmap.getWidth();
                        cdbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = cdbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            cdbVar2.Z0.delete();
                        }
                        String k = cdb.k(cdbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = cdbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        cdbVar2.Z0 = cdb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(cdbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new we7(cdbVar2, createBitmap, z, runnable2, (byte) 17));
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
                cdb cdbVar3 = this.L1;
                if (!cdbVar3.K && (jgbVar = this.Y0) != null) {
                    jgbVar.set(cdbVar3);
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
            hgb hgbVar = this.i0;
            if (hgbVar.getMeasuredWidth() > 0 && hgbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, hgbVar.getMeasuredWidth() / 2.0f, hgbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(hgbVar.getMeasuredWidth() / hgbVar.getMeasuredHeight(), hgbVar.getMeasuredHeight() / hgbVar.getMeasuredWidth(), hgbVar.getMeasuredWidth() / 2.0f, hgbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / hgbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / hgbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(hgbVar.getMeasuredWidth() / this.L1.i0, hgbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(vx vxVar, boolean z) {
        if (this.B2) {
            return;
        }
        p76 p76Var = new p76(vxVar.b(), this.c, null, this.b, new agb(this, (byte) 0));
        p76Var.O1 = A();
        p76Var.setOnDismissListener(new ax1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        p76Var.show();
    }

    public final void i() {
        ca8 ca8Var;
        if (this.K) {
            hgb hgbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(hgbVar.getLeft(), hgbVar.getTop(), hgbVar.getMeasuredWidth(), hgbVar.getMeasuredHeight());
            mgb mgbVar = this.r;
            rectF.offset(mgbVar.getX(), mgbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            hgbVar.setAlpha(this.J);
            hgbVar.setTranslationX((rectF3.left - hgbVar.getLeft()) - mgbVar.getX());
            hgbVar.setTranslationY((rectF3.top - hgbVar.getTop()) - mgbVar.getY());
            pgb pgbVar = this.G;
            if (pgbVar != null && (ca8Var = pgbVar.f) != null) {
                ca8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            hgbVar.setScaleX(rectF3.width() / hgbVar.getMeasuredWidth());
            hgbVar.setScaleY(rectF3.height() / hgbVar.getMeasuredHeight());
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
            vlc vlcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = vlcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(q53.h).withEndAction(new ffb(this, z, (byte) 2)).start();
                return;
            }
            vlcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        j9d j9dVar = this.W0;
        if (j9dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            dfb dfbVar = new dfb(this, (byte) 29);
            this.f2 = dfbVar;
            gl.e3(dfbVar, 2000L);
        } else if (j9dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            j9dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                j9dVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(j9dVar, property, f));
            this.g2.addListener(new c6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                ofb ofbVar = new ofb(this, (byte) 0);
                this.f2 = ofbVar;
                gl.e3(ofbVar, 2000L);
            }
        }
    }

    public final void k() {
        cdb cdbVar;
        boolean z;
        if (this.w1 != null && (cdbVar = this.L1) != null && cdbVar.u) {
            File file = cdbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                cdbVar = this.L1;
                cdbVar.W0 = null;
            }
            cdbVar.W0 = cdb.w(this.c, "webp");
            yfb yfbVar = this.w1;
            cdb cdbVar2 = this.L1;
            ArrayList arrayList = cdbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap q0 = yfbVar.q0(arrayList, false, false, true, z, cdbVar2);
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
                ae4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    ae4.g(e3, true);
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
        yeb yebVar = this.r0;
        if (yebVar != null) {
            yebVar.dismiss();
            this.r0 = null;
        }
        yeb yebVar2 = new yeb(this.b, 86400, this.a);
        yebVar2.K0();
        yebVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = fg7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        yebVar2.L0(inputPeer);
        yebVar2.v1 = this.N;
        yebVar2.K1 = new efb(this, (byte) 19);
        yebVar2.z0(false);
        yebVar2.I0(1);
        yebVar2.G0(false);
        yebVar2.M1 = new efb(this, (byte) 20);
        yebVar2.J1 = new jfb(this, (byte) 12);
        this.r0 = yebVar2;
        yebVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.l0(int, boolean, boolean):void");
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
        h56 h56Var = this.E;
        if (h56Var != null) {
            h56Var.b(!z);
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
        zfb zfbVar;
        byte b = this.g0;
        hm2 hm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !hm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        igb igbVar = this.B0;
        boolean i = igbVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (zfbVar = this.C0) != null && zfbVar.a && !hm2Var.e && !igbVar.i()) {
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
        if (igbVar.i()) {
            f = igbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = hm2Var.e;
        lj5 lj5Var = this.o1;
        if (z9) {
            lj5Var.w();
        } else {
            lj5Var.f(true);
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
            qm4 qm4Var = this.s;
            qm4Var.o = f;
            qm4Var.n = qm4.f(f);
            qm4Var.g();
            qm4Var.p = fg7.e1().getFloat("frontflash_intensity", 1.0f);
            qm4Var.i();
        }
    }

    public final void n0() {
        ryb rybVar = this.I0;
        rybVar.setTranslationX(-0.0f);
        float alpha = (rybVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        syb sybVar = this.G0;
        sybVar.setTranslationX(-alpha);
        float alpha2 = (sybVar.getAlpha() * gl.M(46.0f)) + alpha;
        im2 im2Var = this.H0;
        im2Var.setTranslationX(-alpha2);
        float alpha3 = (im2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        ryb rybVar2 = this.F0;
        rybVar2.setTranslationX(-alpha3);
        float alpha4 = rybVar2.getAlpha();
        om4 om4Var = this.o0;
        om4Var.setTranslationX(0.0f);
        float alpha5 = om4Var.getAlpha();
        float M = (alpha4 * gl.M(46.0f)) + alpha3 + gl.M(8.0f);
        gw gwVar = this.J0.a;
        gwVar.setPadding((int) ((alpha5 * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) M, 0);
        gwVar.invalidate();
    }

    public final void o() {
        zfb zfbVar = this.C0;
        boolean z = false;
        if (zfbVar != null && zfbVar.getTextureView() != null) {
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
        r69 r69Var = this.i1;
        if (r69Var != null) {
            int[] iArr = r69Var.e;
            cdb cdbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (cdbVar != null && cdbVar.y0) {
                    i2 = iArr[0];
                }
                r69Var.K(i2);
                r69 r69Var2 = this.i1;
                if (r69Var2 != null) {
                    r69Var2.start();
                    return;
                }
                return;
            }
            if (cdbVar != null && cdbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            r69Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            yeb yebVar = this.r0;
            if (yebVar != null) {
                yebVar.dismiss();
                this.r0 = null;
            }
            cdb cdbVar = this.L1;
            long j = 0;
            if (cdbVar != null && !cdbVar.h) {
                if ((this.w && cdbVar.g) || cdbVar.b != 0) {
                    cdbVar.j = false;
                }
                cdbVar.i(false);
            }
            this.L1 = null;
            phc phcVar = this.S;
            jgb jgbVar = this.Y0;
            if (phcVar != null && jgbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                okc okcVar = jgbVar.E;
                if (okcVar != null) {
                    okcVar.f0();
                    jgbVar.E.l0();
                    jgbVar.E = null;
                }
                okc okcVar2 = jgbVar.y;
                if (okcVar2 != null) {
                    j = okcVar2.S();
                    jgbVar.y.f0();
                    jgbVar.y.l0();
                    jgbVar.y = null;
                }
                okc okcVar3 = jgbVar.e;
                if (okcVar3 != null) {
                    j = okcVar3.S();
                    jgbVar.e.f0();
                    jgbVar.e.l0();
                    jgbVar.e = null;
                }
                phcVar.a(Long.valueOf(j), new ffb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (jgbVar != null && !z) {
                jgbVar.set(null);
            }
            e(0.0f, z, new dfb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            ow4.a().c(this.A2);
            int i = this.c;
            nr7.f(i).n(this, nr7.B5);
            nr7.f(i).n(this, nr7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        dfb dfbVar = new dfb(this, (byte) 3);
        yfb yfbVar = this.w1;
        cdb cdbVar = this.L1;
        if (yfbVar != null && cdbVar != null) {
            cdbVar.f();
            boolean r0 = yfbVar.r0();
            boolean z = yfbVar.E0.getPainting().E;
            Utilities.g.c(new waa(this, yfbVar, cdbVar.i0, cdbVar.j0, cdbVar, z, r0, dfbVar, (byte) 1));
            return;
        }
        dfbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new zfb(this, activity, fg7.e1().getBoolean("stories_camera", false));
            la9 la9Var = this.P0;
            float f = 0.0f;
            if (la9Var != null) {
                la9Var.h0 = 0.0f;
                la9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new jfb(this, (byte) 0));
            syb sybVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(sybVar, z, true);
            im2 im2Var = this.H0;
            if (!this.C0.a) {
                f = gl.M(46.0f);
            }
            im2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (fg7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                fg7.e1().edit().putInt("storyhint2", fg7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!jt3.g0(this.C0.getContext()) || !fg7.e1().getBoolean("dualcam", jt3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && fg7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            uc1 uc1Var = this.D0;
            if (uc1Var == null) {
                uc1Var = new uc1(activity, new efb(this, (byte) 4));
                this.D0 = uc1Var;
            }
            uc1Var.a(this.C0);
            wy9 wy9Var = this.E0;
            if (wy9Var != null) {
                igb igbVar = this.B0;
                Object blurRenderNode = igbVar.getBlurRenderNode();
                wy9Var.G = igbVar;
                wy9Var.H = blurRenderNode;
                wy9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        zfb zfbVar;
        if ((this.Q1 || this.R1) && (zfbVar = this.C0) != null && zfbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        cdb cdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (cdbVar = this.L1) != null) {
            boolean z = cdbVar.K;
            jgb jgbVar = this.Y0;
            ur6 ur6Var = null;
            if (!z) {
                if (cdbVar.Z0 == null) {
                    q = jgbVar.getPhotoBitmap();
                } else {
                    jfb jfbVar = new jfb(this, (byte) 4);
                    Point point = gl.q;
                    q = cdb.q(jfbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                ojc textureView = jgbVar.getTextureView();
                int orientation = jgbVar.getOrientation();
                cdb cdbVar2 = this.L1;
                if (cdbVar2 != null) {
                    ur6Var = cdbVar2.a1;
                }
                ld8 ld8Var = new ld8(this.b, textureView, bitmap, null, orientation, ur6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = ld8Var;
                this.r.addView(ld8Var);
                jd8 jd8Var = this.D1;
                if (jd8Var != null) {
                    jd8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                jgbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                bd8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                hgb hgbVar = this.i0;
                if (blurControl != null) {
                    hgbVar.addView(blurControl);
                }
                dd8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    hgbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new lfb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new lfb(this, (byte) 1));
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
        gw4 gw4Var = this.N0;
        igb igbVar = this.B0;
        if (gw4Var != null) {
            if (igbVar != null && igbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            gw4 gw4Var2 = this.N0;
            if (z3 != gw4Var2.Q) {
                gw4Var = gw4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (gw4Var != null) {
            v();
        }
        ir6 ir6Var = this.n2;
        boolean z4 = !z;
        if (igbVar != null && igbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        gw4 gw4Var3 = new gw4(this, this.c, this.b, this.a, ir6Var, z, z4, z2);
        this.N0 = gw4Var3;
        gw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(igbVar.i());
        this.N0.setMaxCount(Math.min(10, dm2.b() - igbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new dfb(this, (byte) 16));
        this.N0.setOnSelectListener(new rp2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new qk6(this, (byte) 2));
        a86 a86Var = this.m2;
        if (a86Var != null) {
            lr0 lr0Var = this.N0.e;
            lr0Var.B = a86Var;
            lr0Var.k0();
        }
        this.n.addView(this.N0, uxe.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugb.t():void");
    }

    public final void u(boolean z) {
        uc1 uc1Var = this.D0;
        if (uc1Var != null) {
            uc1Var.f = null;
            Utilities.e.a((d39) uc1Var.h);
            this.D0 = null;
            igb igbVar = this.B0;
            if (igbVar != null) {
                igbVar.c.b(null);
            }
        }
        wy9 wy9Var = this.E0;
        if (wy9Var != null) {
            wy9Var.G = null;
            wy9Var.H = null;
            wy9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new dfb(this, (byte) 9));
                return;
            }
            b0(new dfb(this, (byte) 10));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            igb igbVar2 = this.B0;
            if (igbVar2 != null) {
                igbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        gw4 gw4Var = this.N0;
        if (gw4Var == null) {
            return;
        }
        this.n.removeView(gw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        tua tuaVar = this.p2;
        if (tuaVar != null) {
            tuaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ld8 ld8Var = this.C1;
        if (ld8Var == null) {
            return;
        }
        ld8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        hgb hgbVar = this.i0;
        if (textureView != null) {
            hgbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        bd8 bd8Var = this.F1;
        if (bd8Var != null) {
            hgbVar.removeView(bd8Var);
            this.F1 = null;
        }
        dd8 dd8Var = this.G1;
        if (dd8Var != null) {
            hgbVar.removeView(dd8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        yfb yfbVar = this.w1;
        if (yfbVar != null) {
            yfbVar.H0.removeAllViews();
            yfb yfbVar2 = this.w1;
            tc1 tc1Var = yfbVar2.a2;
            if (tc1Var != null) {
                tc1Var.b.c();
                uc1 uc1Var = tc1Var.c;
                if (uc1Var != null) {
                    uc1Var.e();
                    tc1Var.c = null;
                }
            }
            yfbVar2.E0.h();
            yfbVar2.H0.setVisibility(8);
            yfbVar2.G0.setVisibility(8);
            yfbVar2.u0.postRunnable(new xj6((byte) 12));
            a18 a18Var = yfbVar2.e2;
            if (a18Var != null) {
                a18Var.dismiss();
            }
            vn2 vn2Var = yfbVar2.J1;
            if (vn2Var != null) {
                vn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            if9 if9Var = this.x1;
            hgb hgbVar = this.i0;
            if (if9Var != null) {
                hgbVar.removeView(if9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                hgbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                hgbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                hgbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                hgbVar.removeView(view4);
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
