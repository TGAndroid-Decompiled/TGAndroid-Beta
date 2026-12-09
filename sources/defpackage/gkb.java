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
public final class gkb implements zu7 {
    public static gkb H2;
    public an2 A0;
    public View A1;
    public final bjb A2;
    public final ujb B0;
    public View B1;
    public boolean B2;
    public ljb C0;
    public wg8 C1;
    public boolean C2;
    public rd1 D0;
    public final ug8 D1;
    public boolean D2;
    public final x76 E;
    public final a2a E0;
    public TextureView E1;
    public qjb E2;
    public ValueAnimator F;
    public final c2c F0;
    public mg8 F1;
    public float F2;
    public bkb G;
    public final d2c G0;
    public og8 G1;
    public ValueAnimator G2;
    public float H;
    public final fn2 H0;
    public File H1;
    public final RectF I;
    public final c2c I0;
    public ArrayList I1;
    public float J;
    public final en2 J0;
    public ArrayList J1;
    public boolean K;
    public final kpc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public pgb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public tx4 N0;
    public long N1;
    public long O;
    public gt3 O0;
    public boolean O1;
    public boolean P;
    public final zd9 P0;
    public int P1;
    public final po Q;
    public final l61 Q0;
    public boolean Q1;
    public Runnable R;
    public final djb R0;
    public boolean R1;
    public dlc S;
    public final xn4 S0;
    public boolean S1;
    public int T;
    public final xn4 T0;
    public boolean T1;
    public int U;
    public final ul5 U0;
    public float U1;
    public int V;
    public final ul5 V0;
    public int V1;
    public boolean W;
    public final wcd W0;
    public boolean W1;
    public boolean X;
    public final yl5 X0;
    public boolean X1;
    public boolean Y;
    public final vjb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final g83 a;
    public int a0;
    public final y0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final bpc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final lu8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final wjb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final cjb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final qs3 f1;
    public Runnable f2;
    public byte g0;
    public ia9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final la9 h1;
    public xdb h2;
    public final tjb i0;
    public ia9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final k91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final yl5 l1;
    public boolean l2;
    public final rcb m0;
    public final yl5 m1;
    public qa6 m2;
    public final fkb n;
    public final FrameLayout n0;
    public final yl5 n1;
    public xt6 n2;
    public final xn4 o0;
    public final yl5 o1;
    public ValueAnimator o2;
    public final gaa p0;
    public final mu8 p1;
    public fya p2;
    public final qua q0;
    public final wdc q1;
    public Boolean q2;
    public final yjb r;
    public kib r0;
    public hd1 r1;
    public sib r2;
    public final zn4 s;
    public final bn0 s0;
    public rjb s1;
    public AnimatorSet s2;
    public final w10 t0;
    public sjb t1;
    public boolean t2;
    public final uy8 u0;
    public final y0c u1;
    public int u2;
    public boolean v0;
    public final l61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public kjb w1;
    public ckb w2;
    public long x;
    public String x0;
    public si9 x1;
    public boolean x2;
    public xjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public pib y2;
    public iib z0;
    public View z1;
    public v23 z2;

    public gkb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        g83 g83Var = new g83();
        this.a = g83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new po((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new iib();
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
        gjb gjbVar = new gjb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new ay4() {
            @Override
            public final void a(xx4 xx4Var, int[] iArr) {
                zd9 zd9Var = gkb.this.P0;
                if (zd9Var != null) {
                    zd9Var.h();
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
        bm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        fkb fkbVar = new fkb(this, activity);
        this.n = fkbVar;
        wib wibVar = new wib(this, (byte) 7);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(fkbVar, wibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        zn4 zn4Var = new zn4(activity, windowManager, this.n, layoutParams);
        this.s = zn4Var;
        zn4Var.a(new ojb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        fkb fkbVar2 = this.n;
        yjb yjbVar = new yjb(this, activity);
        this.r = yjbVar;
        fkbVar2.addView(yjbVar);
        yjb yjbVar2 = this.r;
        tjb tjbVar = new tjb(this, activity);
        this.i0 = tjbVar;
        yjbVar2.addView(tjbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new bn0(this.i0);
        this.t0 = new Object();
        yjb yjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        yjbVar3.addView(frameLayout);
        yjb yjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        yjbVar4.addView(frameLayout2);
        yjb yjbVar5 = this.r;
        rcb rcbVar = new rcb((byte) 2, activity, this);
        this.m0 = rcbVar;
        yjbVar5.addView(rcbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        yjb yjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        yjbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        ujb ujbVar = new ujb(this, activity, this.s0, this.r, g83Var);
        this.B0 = ujbVar;
        fkb fkbVar3 = this.n;
        Objects.requireNonNull(fkbVar3);
        ujbVar.setCancelGestures(new n7b(fkbVar3, (byte) 19));
        this.B0.setResetState(new pib(this, (byte) 22));
        this.i0.addView(this.B0, k1f.e(-1, -1, 119));
        this.B0.setOnClickListener(new qib(this, (byte) 14));
        tjb tjbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        tjbVar2.setBackgroundColor(i2);
        tjb tjbVar3 = this.i0;
        sj sjVar = qqc.a;
        tjbVar3.setOutlineProvider(new oqc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        pib pibVar = new pib(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        t63 t63Var = t63.h;
        view.s = new gn((View) view, 0L, 350L, t63Var);
        view.J = new o28(view, (byte) 20);
        view.y = pibVar;
        this.D1 = view;
        vjb vjbVar = new vjb(this, activity, this.s0, this.t0);
        this.Y0 = vjbVar;
        vjbVar.setCollageView(this.B0);
        vjb vjbVar2 = this.Y0;
        vjbVar2.w = new pib(this, (byte) 24);
        vjbVar2.setOnTapListener(new pib(this, (byte) 25));
        this.Y0.setVisibility(8);
        vjb vjbVar3 = this.Y0;
        vjbVar3.O = new pib(this, (byte) 26);
        this.i0.addView(vjbVar3, k1f.e(-1, -1, 119));
        this.i0.addView(this.D1, k1f.e(-1, -1, 119));
        fkb fkbVar4 = this.n;
        wjb wjbVar = new wjb(this, activity, fkbVar4, fkbVar4, this.r, g83Var, this.s0);
        this.d1 = wjbVar;
        wjbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new zma((byte) 18));
        e41.a(this.m0, new ez(this, (byte) 21));
        this.d1.setOnHeightUpdate(new rib(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new rib(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new rib(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new rib(this, (byte) 7));
        uy8 uy8Var = new uy8((byte) 13, activity, this);
        this.u0 = uy8Var;
        this.r.addView(uy8Var);
        y0c y0cVar = new y0c(activity, this.r, this.i0, g83Var, this.s0);
        this.a1 = y0cVar;
        y0cVar.setOnTimelineClick(new pib(this, (byte) 18));
        this.a1.setOnHeightChange(new pib(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, k1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        bpc bpcVar = new bpc(activity);
        this.b1 = bpcVar;
        bpcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, k1f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, k1f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, k1f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        y0c y0cVar2 = new y0c(activity, this.r, this.i0, g83Var, this.s0);
        this.u1 = y0cVar2;
        y0cVar2.Y0 = true;
        y0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, k1f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        cjb cjbVar = new cjb(this, activity, g83Var, this.s0);
        this.e1 = cjbVar;
        cjbVar.setVisibility(8);
        this.m0.addView(this.e1, k1f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(kh6.M0(2131754874, null));
        xn4 xn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        xn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        xn4 xn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(nwb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new qib(this, (byte) 3));
        this.j0.addView(this.o0, k1f.e(56, 56, 51));
        this.s.a(this.o0);
        gaa gaaVar = new gaa(activity, i);
        this.p0 = gaaVar;
        gaaVar.a(false, false);
        this.p0.setOnClickListener(new ahb(this, activity, (byte) 1));
        this.j0.addView(this.p0, k1f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        qua quaVar = new qua(activity);
        this.q0 = quaVar;
        quaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(kh6.M0(2131746019, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, k1f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, k1f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        rib ribVar = new rib(this, (byte) 8);
        fkb fkbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = ribVar;
        imageView2.a = i;
        imageView2.b = fkbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(nwb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new kh3(imageView2, (byte) 5));
        imageView2.f = new bk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        yl5 yl5Var = new yl5(activity, 1);
        yl5Var.o(1.0f, -71.0f);
        yl5Var.d = 2000L;
        yl5Var.V = false;
        yl5Var.I.r(true, false);
        this.l1 = yl5Var;
        yl5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        la9 la9Var = this.h1;
        pgb pgbVar = this.L1;
        if (pgbVar != null && pgbVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        la9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(nwb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new qib(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        k91 k91Var = new k91(activity);
        this.k1 = k91Var;
        k91Var.setBackground(nwb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new qib(this, (byte) 5));
        this.k0.addView(this.k1, k1f.r(46, 56, 53));
        this.k0.addView(this.h1, k1f.r(46, 56, 53));
        this.k0.addView(this.f1, k1f.e(46, 56, 53));
        c2c c2cVar = new c2c(activity);
        this.F0 = c2cVar;
        c2cVar.setBackground(nwb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new qib(this, (byte) 6));
        this.F0.setOnLongClickListener(new xt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, k1f.e(56, 56, 53));
        d2c d2cVar = new d2c(activity);
        this.G0 = d2cVar;
        d2cVar.setContentDescription(kh6.M0(2131754882, null));
        this.G0.setOnClickListener(new qib(this, (byte) 7));
        boolean g0 = mu3.g0(activity);
        d2c d2cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        d2cVar2.setVisibility(i4);
        d2c d2cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        d2cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, k1f.e(56, 56, 53));
        ?? c2cVar2 = new c2c(activity);
        this.H0 = c2cVar2;
        c2cVar2.setContentDescription(kh6.M0(2131754891, null));
        this.H0.setBackground(nwb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (an2) an2.a().get(6);
        }
        this.H0.setOnClickListener(new qib(this, (byte) 8));
        this.H0.a(new bn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, k1f.e(56, 56, 53));
        c2c c2cVar3 = new c2c(activity);
        this.I0 = c2cVar3;
        c2cVar3.setContentDescription(kh6.M0(2131754890, null));
        this.I0.setBackground(nwb.f0(553648127, 1, -1));
        this.I0.a(new bn2(new an2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new qib(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, k1f.e(56, 56, 53));
        en2 en2Var = new en2(activity, this.s);
        this.J0 = en2Var;
        en2Var.a.z0(6);
        this.J0.setSelected((an2) null);
        this.J0.setOnLayoutClick(new rib(this, (byte) 9));
        this.j0.addView(this.J0, k1f.e(-1, 56, 53));
        yl5 yl5Var2 = new yl5(activity, 1);
        yl5Var2.o(1.0f, -20.0f);
        yl5Var2.d = 5000L;
        yl5Var2.j(true);
        yl5Var2.u(kh6.M0(2131744303, null));
        yl5Var2.r0 = new mta((byte) 7);
        this.m1 = yl5Var2;
        yl5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        yl5 yl5Var3 = new yl5(activity, 2);
        yl5Var3.o(0.0f, 28.0f);
        yl5Var3.d = 5000L;
        yl5Var3.q(true);
        this.n1 = yl5Var3;
        this.j0.addView(yl5Var3, k1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        yl5 yl5Var4 = new yl5(activity, 1);
        yl5Var4.o(1.0f, -20.0f);
        yl5Var4.d = 5000L;
        yl5Var4.u(kh6.M0(2131744291, null));
        this.o1 = yl5Var4;
        yl5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, k1f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new gn((View) view2, 0L, 250L, t63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        ho hoVar = new ho(false, true, true);
        view2.c = hoVar;
        hoVar.n(0.3f, 250L, t63Var);
        hoVar.w(bm.M(13.0f));
        hoVar.u(-1);
        hoVar.x(bm.o());
        hoVar.setCallback(view2);
        hoVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, k1f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        zd9 zd9Var = new zd9(activity);
        this.P0 = zd9Var;
        zd9Var.setDelegate(gjbVar);
        zd9 zd9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        zd9Var2.o0 = -1.0f;
        zd9Var2.p0 = z;
        zd9Var2.invalidate();
        this.l0.addView(this.P0, k1f.e(-1, 100, 87));
        this.s.a(this.P0);
        zd9 zd9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        zd9Var3.e(true, f2);
        l61 l61Var = new l61(g83Var, activity, true);
        this.Q0 = l61Var;
        l61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(kh6.M0(2131748523, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, k1f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new qib(this, (byte) 10));
        yl5 yl5Var5 = new yl5(activity, 3);
        yl5Var5.q(true);
        yl5Var5.u(kh6.M0(2131744301, null));
        yl5Var5.h = bm.M(320.0f);
        yl5Var5.d = 5000L;
        yl5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = yl5Var5;
        this.l0.addView(yl5Var5, k1f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        wcd wcdVar = new wcd(activity);
        this.W0 = wcdVar;
        wcdVar.N = false;
        wcdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, k1f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new wib(this, (byte) 8));
        wcd wcdVar2 = this.W0;
        this.U1 = 0.0f;
        wcdVar2.b(false, 0.0f);
        a2a a2aVar = new a2a(activity, i, new pib(this, (byte) 21));
        this.E0 = a2aVar;
        a2aVar.c = new rib(this, (byte) 10);
        this.l0.addView(a2aVar, k1f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        djb djbVar = new djb(this, activity);
        this.R0 = djbVar;
        djbVar.setOnSwitchModeListener(new rib(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new rib(this, (byte) 12));
        this.n0.addView(this.R0, k1f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(kh6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(nwb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, k1f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new qib(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(kh6.M0(2131748525, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(nwb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, k1f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new qib(this, (byte) 12));
        ul5 ul5Var = new ul5(activity);
        this.U0 = ul5Var;
        this.n0.addView(ul5Var, k1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ul5 ul5Var2 = new ul5(activity);
        this.V0 = ul5Var2;
        ul5Var2.a.t(kh6.M0(2131744290, null), false, true);
        ul5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, k1f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        l61 l61Var2 = new l61(g83Var, activity, true);
        l61Var2.setRoundRadius(24);
        this.v1 = l61Var2;
        l61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(kh6.M0(2131744276, null), false, true);
        this.v1.setOnClickListener(new qib(this, (byte) 13));
        this.n0.addView(this.v1, k1f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, k1f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, kh6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, kh6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, kh6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, kh6.M0(2131751657, null));
        frameLayout5.a(4, 2131232293, kh6.M0(2131754806, null));
        String M0 = kh6.M0(2131745304, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        ku8 ku8Var = new ku8(frameLayout5, activity, M0, true);
        frameLayout5.c = ku8Var;
        ku8Var.setContentDescription(kh6.M0(2131745304, null));
        frameLayout5.addView(frameLayout5.c, k1f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new rib(this, (byte) 13));
        this.n0.addView(this.c1, k1f.e(-1, 52, 23));
        wdc wdcVar = new wdc(activity);
        this.q1 = wdcVar;
        wdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, k1f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        mu8 mu8Var = new mu8(activity, i, g83Var);
        this.p1 = mu8Var;
        this.i0.addView(mu8Var, k1f.e(-1, -1, 119));
        m0(false);
    }

    public static gkb D(Activity activity, int i) {
        gkb gkbVar = H2;
        if (gkbVar != null && (gkbVar.b != activity || gkbVar.c != i)) {
            gkbVar.p(false);
            gkbVar = null;
            H2 = null;
        }
        if (gkbVar == null) {
            gkb gkbVar2 = new gkb(activity, i);
            H2 = gkbVar2;
            return gkbVar2;
        }
        return gkbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = k10.e(context, 2131232799);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new pjb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        gkb gkbVar = H2;
        if (gkbVar != null) {
            gkbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        pgb pgbVar = this.L1;
        if (pgbVar != null) {
            return pgbVar.r();
        }
        return 1;
    }

    public final String B() {
        ljb ljbVar = this.C0;
        if (ljbVar != null && ljbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final gt3 C() {
        if (this.O0 == null) {
            gt3 gt3Var = new gt3(this.b);
            this.O0 = gt3Var;
            this.l0.addView(gt3Var, k1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        ljb ljbVar = this.C0;
        if (ljbVar != null && ljbVar.getCameraSession() != null) {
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
            ia9 ia9Var = new ia9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = ia9Var;
            ia9Var.h = true;
            pgb pgbVar = this.L1;
            if (pgbVar != null && pgbVar.y0) {
                ia9Var.I(35);
                this.i1.L(36);
            } else {
                ia9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int w0 = nwb.w0(nwb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(nwb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new qib(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, k1f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        kjb kjbVar = this.w1;
        if (kjbVar == null) {
            return;
        }
        this.w2 = null;
        kjbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-bm.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(bm.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-bm.M(32.0f));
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
        tx4 tx4Var;
        if (!this.X && (tx4Var = this.N0) != null) {
            if (tx4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            xdb xdbVar = this.h2;
            if (xdbVar != null) {
                bm.r(xdbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new xdb(this, runnable, (byte) 26);
            vjb vjbVar = this.Y0;
            vjbVar.setAlpha(0.0f);
            vjbVar.setVisibility(0);
            vjbVar.n(this.L1, this.h2, j);
            vjbVar.q(this.L1, false);
            bm.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.L():boolean");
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
        zd9 zd9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            zd9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        wjb wjbVar = this.d1;
        rcb rcbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            rcbVar.setVisibility(i8);
            wjbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        bpc bpcVar = this.b1;
        vjb vjbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            rcbVar.setVisibility(i5);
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
            vjbVar.setVisibility(i6);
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
            wdc wdcVar = this.q1;
            wdcVar.setAlpha(0.0f);
            wdcVar.setVisibility(8);
            bpcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ug8 ug8Var = this.D1;
        if (i2 == 1) {
            pgb pgbVar = this.L1;
            if (pgbVar == null || !pgbVar.n) {
                t();
                G();
            }
            if (ug8Var != null) {
                ug8Var.setAllowTouch(false);
            }
            vjbVar.x(2, false);
            vjbVar.x(3, false);
            vjbVar.x(4, false);
            vjbVar.x(5, false);
            vjbVar.x(7, false);
            pgb pgbVar2 = this.L1;
            j = 0;
            if (pgbVar2 != null && pgbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            bpcVar.setVisibility(i4);
            rcbVar.setAlpha(1.0f);
            rcbVar.setTranslationY(0.0f);
            pgb pgbVar3 = this.L1;
            if (pgbVar3 == null || pgbVar3.J0 == 0) {
                i9 = 0;
            }
            wjbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            gt3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ed3 ed3Var = C.h;
            if (ed3Var != null) {
                bm.r(ed3Var);
            }
            ed3 ed3Var2 = new ed3(C, (byte) 20);
            C.h = ed3Var2;
            bm.g3(ed3Var2, 3500L);
            zd9Var.h();
        }
        this.W1 = false;
        if (ug8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ug8Var.setAllowTouch(z2);
        }
        if (wjbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            wjbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            dy6.d0(i10).D(0);
            dy6.d0(i10).Y0(false, true, false, 0);
            dy6.d0(i10).Y0(false, true, false, 2);
            reb O1 = xi7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            xi7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            tjb tjbVar = this.i0;
            tjbVar.setAlpha(1.0f);
            tjbVar.setTranslationX(0.0f);
            tjbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        pib pibVar = this.y2;
        if (pibVar != null) {
            pibVar.run();
            this.y2 = null;
        } else {
            P();
        }
        pgb pgbVar = this.L1;
        if (pgbVar != null) {
            if (pgbVar.n) {
                t();
                G();
                r();
            } else if (pgbVar.u) {
                if (pgbVar.K) {
                    this.Y0.t(pgbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        qi9 qi9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new pib(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null) {
            wjbVar.f.v();
        }
        zd9 zd9Var = this.P0;
        if (zd9Var != null) {
            zd9Var.h();
        }
        mu8 mu8Var = this.p1;
        if (mu8Var != null) {
            reb O1 = xi7.s1(mu8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(njc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            mu8Var.b = O1.b.m() + i + 1;
            mu8Var.c.invalidate();
        }
        kjb kjbVar = this.w1;
        if (kjbVar != null && (qi9Var = kjbVar.o0.d) != null) {
            qi9Var.postRunnable(qi9Var.x);
        }
        vjb vjbVar = this.Y0;
        if (vjbVar != null) {
            vjbVar.x(0, false);
        }
        lt3 lt3Var = xi7.s1(this.c).O1().w;
        if (!lt3Var.c && !lt3Var.d) {
            lt3Var.d = true;
            ht3 ht3Var = new ht3(lt3Var, (byte) 1);
            ml7 a0 = ml7.a0(lt3Var.a);
            a0.a.b(new bg7((Object) a0, false, (Object) ht3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        kjb kjbVar;
        rjb rjbVar;
        sjb sjbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        kjb kjbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (kjbVar2 = this.w1) != null) {
            kjbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (kjbVar = this.w1) != null) {
            kjbVar.D0.setLayerType(0, null);
        }
        ug8 ug8Var = this.D1;
        if (ug8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            ug8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            rjb rjbVar2 = this.s1;
            if (rjbVar2 != null) {
                rjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (rjbVar = this.s1) != null) {
            rjbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            rjb rjbVar3 = this.s1;
            rjbVar3.y = null;
            r53 r53Var = rjbVar3.f;
            r53Var.M = null;
            r53Var.d = null;
            r53Var.K = false;
            rjbVar3.d.setVisibility(8);
            rjbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            sjb sjbVar2 = this.t1;
            if (sjbVar2 != null) {
                sjbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (sjbVar = this.t1) != null) {
            sjbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            sjb sjbVar3 = this.t1;
            sjbVar3.b = null;
            r53 r53Var2 = sjbVar3.h;
            r53Var2.M = null;
            r53Var2.d = null;
            r53Var2.K = false;
            sjbVar3.e.setVisibility(8);
            sjbVar3.setVisibility(8);
        }
    }

    public final void R(akb akbVar) {
        uy n;
        fkb fkbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (xi7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (fkbVar = this.n) != null && fkbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, fkbVar, layoutParams);
            windowManager.addView(fkbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = xi7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (akbVar != null) {
            this.G = akbVar;
            this.K = akbVar.a;
            rectF.set(akbVar.c);
            this.H = akbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new pib(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(zjb zjbVar, pgb pgbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (xi7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = pgbVar;
        this.P1 = pgbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (zjbVar != null) {
            this.G = zjbVar;
            this.K = zjbVar.a;
            rectF.set(zjbVar.c);
            this.H = zjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        pgb pgbVar2 = this.L1;
        if (pgbVar2 != null) {
            this.d1.setText(pgbVar2.C0);
        }
        K(new pib(this, (byte) 2), j);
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
        wz5 wz5Var;
        vjb vjbVar = this.Y0;
        if (vjbVar != null) {
            vjbVar.x(4, true);
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null && (wz5Var = wjbVar.V0) != null) {
            wz5Var.v();
            wjbVar.V0 = null;
        }
        ys8 ys8Var = new ys8((e) new mjb(this, (byte) 1), 14, false);
        ys8Var.setOnDismissListener(new zib(this, (byte) 1));
        ys8Var.show();
    }

    public final void U(zjb zjbVar, pgb pgbVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        fkb fkbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (xi7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (fkbVar = this.n) != null && fkbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, fkbVar, layoutParams);
            windowManager.addView(fkbVar, layoutParams);
            g0();
        }
        this.L1 = pgbVar;
        mib.a(i3, pgbVar);
        pgb pgbVar2 = this.L1;
        if (pgbVar2 != null && pgbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (pgbVar2 != null && pgbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = xi7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (zjbVar != null) {
            this.G = zjbVar;
            this.K = zjbVar.a;
            rectF.set(zjbVar.c);
            this.H = zjbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        yjb yjbVar = this.r;
        yjbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        yjbVar.setTranslationX(0.0f);
        yjbVar.setTranslationY(0.0f);
        yjbVar.b(0.0f);
        yjbVar.setScaleX(1.0f);
        yjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        pgb pgbVar3 = this.L1;
        if (pgbVar3 != null) {
            this.d1.setText(pgbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new pib(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        si9 si9Var = this.x1;
        if (si9Var != null) {
            si9Var.bringToFront();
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
        wdc wdcVar = this.q1;
        if (wdcVar != null) {
            wdcVar.bringToFront();
        }
        ug8 ug8Var = this.D1;
        if (ug8Var != null) {
            ug8Var.bringToFront();
        }
        mg8 mg8Var = this.F1;
        if (mg8Var != null) {
            mg8Var.bringToFront();
        }
        og8 og8Var = this.G1;
        if (og8Var != null) {
            og8Var.bringToFront();
        }
        mu8 mu8Var = this.p1;
        if (mu8Var != null) {
            mu8Var.bringToFront();
        }
        hd1 hd1Var = this.r1;
        if (hd1Var != null) {
            hd1Var.bringToFront();
        }
    }

    public final void W(pgb pgbVar, boolean z) {
        File file;
        View view;
        float f;
        pgb pgbVar2;
        boolean z2;
        int i;
        if (pgbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = pgbVar.O0;
            } else {
                file = pgbVar.N0;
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
            bm.n0 = true;
            view.draw(canvas);
            bm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            cnc textureView = this.Y0.getTextureView();
            if (pgbVar.K && !pgbVar.u && textureView != null) {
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
            File file2 = pgbVar.Q0;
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
                    mf4.g(e, true);
                }
            }
            File file3 = pgbVar.P0;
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
                    mf4.g(e2, true);
                }
            }
            kjb kjbVar = this.w1;
            if (kjbVar != null && kjbVar.r0 != null) {
                canvas.save();
                canvas.scale(f, f);
                kjb kjbVar2 = this.w1;
                kjbVar2.i0 = true;
                s48 s48Var = kjbVar2.r0;
                s48Var.a = true;
                s48Var.draw(canvas);
                kjb kjbVar3 = this.w1;
                kjbVar3.r0.a = false;
                kjbVar3.i0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = pgb.w(this.c, "jpg");
            if (z) {
                pgbVar2 = pgbVar;
                z2 = z;
                Utilities.g.b(new vg7(this, createBitmap, z2, w, pgbVar2, (byte) 22));
            } else {
                pgbVar2 = pgbVar;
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
                    mf4.g(e3, true);
                }
            }
            if (!z2) {
                pgbVar2.N0 = w;
            }
            pgbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        int i;
        zgc[] zgcVarArr;
        kib kibVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (kibVar != null) {
            kibVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            qs3 qs3Var = this.f1;
            qs3Var.getClass();
            qs3Var.c(kh6.N0("VideoConvertFail"));
            gy0Var.a();
            ku8 ku8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, ku8Var, null);
            return;
        }
        wjb wjbVar = this.d1;
        if (wjbVar != null && wjbVar.o()) {
            gy0Var.a();
            io ioVar = wjbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            bm.D3(i3, ioVar, null);
            wjbVar.e();
            return;
        }
        pgb pgbVar = this.L1;
        int i4 = this.c;
        if ((pgbVar == null || (!pgbVar.g && pgbVar.J0 == 0)) && (n = xi7.s1(i4).g0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = xi7.s1(i4).m5();
        g83 g83Var = this.a;
        char c2 = 1;
        if (wjbVar != null && !this.L1.D0) {
            CharSequence text = wjbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((gvb[]) spannable.getSpans(0, text.length(), gvb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, g83Var).Q(2131624344, 36, bm.Q2(kh6.M0(2131744168, null), nwb.Xc, 0, new ajb(this, (byte) 2), g83Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    bm.D3(i5, wjbVar, null);
                    return;
                }
            }
        }
        pgb pgbVar2 = this.L1;
        if (!pgbVar2.g && pgbVar2.J0 == 0) {
            if (this.O != 0) {
                pgbVar2.v0 = xi7.s1(i4).j1(this.O);
            }
            vjb vjbVar = this.Y0;
            vjbVar.x(3, true);
            kib kibVar2 = new kib(this.b, this.L1.I0, g83Var);
            kibVar2.M0(this.L1.E0);
            kibVar2.L0(this.L1.v0);
            kibVar2.v1 = this.N;
            kibVar2.K1 = new rib(this, (byte) 15);
            kibVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            kibVar2.I0(size);
            kibVar2.G0(false);
            CharSequence text2 = wjbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (zgc zgcVar : (zgc[]) ((Spanned) text2).getSpans(0, text2.length(), zgc.class)) {
                    if (zgcVar != null) {
                        try {
                            TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(Long.parseLong(zgcVar.getURL())));
                            if (X1 != null && !bkc.D(X1) && bkc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(bkc.p(X1));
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
                            TLObject c22 = xi7.s1(i4).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !bkc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !bkc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = xi7.s1(i8).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !bkc.D(user2) && user2.id != 777000 && !bkc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            kibVar2.I1 = arrayList2;
            kibVar2.M1 = new rib(this, (byte) 16);
            kibVar2.N1 = new rib(this, (byte) 17);
            kibVar2.J1 = new wib(this, (byte) 11);
            this.r0 = kibVar2;
            pgb pgbVar3 = this.L1;
            if (pgbVar3.K) {
                if (vjbVar != null && !pgbVar3.f0 && this.g0 != 2) {
                    pgbVar3.e0 = vjbVar.getCurrentPosition();
                    glc ribVar = new rib(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = vjbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    vjbVar.g(ribVar, viewArr);
                }
                kib kibVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                pib pibVar = new pib(this, (byte) 28);
                if (bitmap != null) {
                    kibVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                kibVar3.R1 = bitmapDrawable;
                kibVar3.S1 = pibVar;
                ts1 ts1Var = kibVar3.h1;
                if (ts1Var != null) {
                    for (View view3 : ts1Var.getViewPages()) {
                        if (view3 instanceof fib) {
                            fib fibVar = (fib) view3;
                            fibVar.h(false);
                            fibVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new zib(this, (byte) 0));
            this.r0.show();
            return;
        }
        pgbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(bkb bkbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (bkbVar != null) {
            this.G = bkbVar;
            this.K = bkbVar.a;
            rectF.set(bkbVar.c);
            this.H = bkbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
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
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    zo2Var.e = M;
                    zo2Var.f = M2;
                    this.B0.setCameraThumb(zo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = nwb.L5;
                        alertDialog$Builder.l(2131624120, 72, nwb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(kh6.M0(2131746974, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(kh6.M0(2131746966, null), new wib(this, (byte) 5));
                        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
                        deVar.show();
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
                    CameraController.getInstance().initCamera(new pib(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = by4.a().c;
        bjb bjbVar = this.A2;
        if (!arrayList.contains(bjbVar)) {
            arrayList.add(bjbVar);
        }
        int i = this.c;
        dv7.f(i).a(this, dv7.D5);
        dv7.f(i).a(this, dv7.e3);
    }

    public final void b0(Runnable runnable) {
        ljb ljbVar = this.C0;
        if (ljbVar != null && ljbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new n0b(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 24));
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
        yjb yjbVar = this.r;
        float f = yjbVar.a;
        float f2 = yjbVar.b;
        yjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new rz1(this, f, f2, (byte) 7));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(t63.h);
        this.k2.addListener(new ijb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new jjb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(t63.h).start();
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
        gt3 gt3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            tx4 tx4Var = this.N0;
            if (tx4Var == null) {
                if (z) {
                    s(false);
                }
                tx4Var = this.N0;
                if (tx4Var == null) {
                    return;
                }
            }
            if (tx4Var.V) {
                this.r2 = new sib(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            fya fyaVar = this.p2;
            if (fyaVar != null) {
                fyaVar.d();
                this.p2 = null;
            }
            tx4 tx4Var2 = this.N0;
            if (tx4Var2 == null) {
                if (z) {
                    s(false);
                }
                tx4Var2 = this.N0;
                if (tx4Var2 == null) {
                    return;
                }
            }
            tx4Var2.L = false;
            if (z && (gt3Var = this.O0) != null) {
                gt3Var.a(false);
            }
            int i2 = 4;
            yjb yjbVar = this.r;
            if (yjbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                yjbVar.setImportantForAccessibility(i);
            }
            tx4 tx4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            tx4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            fkb fkbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (fkbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            fkbVar.getHeight();
            tx4 tx4Var4 = this.N0;
            tx4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                fya fyaVar2 = new fya(tx4Var4, fya.p, height);
                this.p2 = fyaVar2;
                fyaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new w32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new xib(this, (byte) 0));
                this.o2.addListener(new ijb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(t63.h);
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
            mf4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        yjb yjbVar = this.r;
        if (z) {
            this.Q.d();
            dv7.e().k(dv7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new xib(this, (byte) 5));
            this.F.addListener(new wn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(t63.h);
            } else if (f <= 0.0f && yjbVar.a >= bm.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(t63.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(t63.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new fb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        yjbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        c2c c2cVar = this.F0;
        c2cVar.clearAnimation();
        ljb ljbVar = this.C0;
        if ((ljbVar != null && ljbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(c2cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    c2cVar.setContentDescription(kh6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            c2cVar.setContentDescription(kh6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                c2cVar.setContentDescription(kh6.M0(2131754909, null));
                i = 2131231761;
            }
            c2cVar.setContentDescription(kh6.M0(2131754910, null));
            i = 2131231760;
        }
        if (c2cVar.n != i) {
            c2cVar.n = i;
            ValueAnimator valueAnimator = c2cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                c2cVar.r = null;
            }
            c2cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(c2cVar, z, true);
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
            yl5 yl5Var = this.m1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            yl5 yl5Var2 = this.n1;
            if (yl5Var2 != null) {
                yl5Var2.f(true);
            }
            yl5 yl5Var3 = this.l1;
            if (yl5Var3 != null) {
                yl5Var3.f(true);
            }
            yl5 yl5Var4 = this.X0;
            if (yl5Var4 != null) {
                yl5Var4.f(true);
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
        djb djbVar = this.R0;
        ul5 ul5Var = this.V0;
        ul5 ul5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ul5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ul5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ul5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ul5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(djbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(djbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(t63.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ul5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        ul5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        ul5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        ul5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        djbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        djbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        ia9 ia9Var = this.g1;
        if (ia9Var == null) {
            ia9 ia9Var2 = new ia9(2131624090, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = ia9Var2;
            ia9Var2.G *= 1.5f;
            ia9Var = ia9Var2;
        }
        this.h1.setAnimation(ia9Var);
        ia9 ia9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            ia9Var3.J(i, false, false);
        } else if (z) {
            if (ia9Var3.b0 > 20) {
                ia9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = ia9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                ia9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        pgb pgbVar;
        Runnable runnable2;
        vjb vjbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        wg8 wg8Var = this.C1;
        if (wg8Var != null && (pgbVar = this.L1) != null) {
            pgbVar.j |= wg8Var.a();
            pgb pgbVar2 = this.L1;
            wg8 wg8Var2 = this.C1;
            File file = pgbVar2.Z0;
            if (file != null) {
                file.delete();
                pgbVar2.Z0 = null;
            }
            ju6 savedFilterState = wg8Var2.getSavedFilterState();
            pgbVar2.a1 = savedFilterState;
            if (!pgbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = wg8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = pgbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, pgbVar2.k0 / 2.0f, pgbVar2.l0 / 2.0f);
                        matrix.postRotate(-pgbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        pgbVar2.n0.preScale(pgbVar2.k0 / createBitmap.getWidth(), pgbVar2.l0 / createBitmap.getHeight());
                        pgbVar2.k0 = createBitmap.getWidth();
                        pgbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = pgbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            pgbVar2.Z0.delete();
                        }
                        String k = pgb.k(pgbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = pgbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        pgbVar2.Z0 = pgb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(pgbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new nh7(pgbVar2, createBitmap, z, runnable2, (byte) 18));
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
                pgb pgbVar3 = this.L1;
                if (!pgbVar3.K && (vjbVar = this.Y0) != null) {
                    vjbVar.set(pgbVar3);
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
            tjb tjbVar = this.i0;
            if (tjbVar.getMeasuredWidth() > 0 && tjbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, tjbVar.getMeasuredWidth() / 2.0f, tjbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(tjbVar.getMeasuredWidth() / tjbVar.getMeasuredHeight(), tjbVar.getMeasuredHeight() / tjbVar.getMeasuredWidth(), tjbVar.getMeasuredWidth() / 2.0f, tjbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / tjbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / tjbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(tjbVar.getMeasuredWidth() / this.L1.i0, tjbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        fa6 fa6Var = new fa6(uyVar.b(), this.c, null, this.b, new mjb(this, (byte) 0));
        fa6Var.O1 = A();
        fa6Var.setOnDismissListener(new wx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        fa6Var.show();
    }

    public final void i() {
        od8 od8Var;
        if (this.K) {
            tjb tjbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(tjbVar.getLeft(), tjbVar.getTop(), tjbVar.getMeasuredWidth(), tjbVar.getMeasuredHeight());
            yjb yjbVar = this.r;
            rectF.offset(yjbVar.getX(), yjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            tjbVar.setAlpha(this.J);
            tjbVar.setTranslationX((rectF3.left - tjbVar.getLeft()) - yjbVar.getX());
            tjbVar.setTranslationY((rectF3.top - tjbVar.getTop()) - yjbVar.getY());
            bkb bkbVar = this.G;
            if (bkbVar != null && (od8Var = bkbVar.f) != null) {
                od8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            tjbVar.setScaleX(rectF3.width() / tjbVar.getMeasuredWidth());
            tjbVar.setScaleY(rectF3.height() / tjbVar.getMeasuredHeight());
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
            kpc kpcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = kpcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(t63.h).withEndAction(new sib(this, z, (byte) 2)).start();
                return;
            }
            kpcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        wcd wcdVar = this.W0;
        if (wcdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            ajb ajbVar = new ajb(this, (byte) 0);
            this.f2 = ajbVar;
            bm.g3(ajbVar, 2000L);
        } else if (wcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            wcdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                wcdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(wcdVar, property, f));
            this.g2.addListener(new h9a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                ajb ajbVar2 = new ajb(this, (byte) 1);
                this.f2 = ajbVar2;
                bm.g3(ajbVar2, 2000L);
            }
        }
    }

    public final void k() {
        pgb pgbVar;
        boolean z;
        if (this.w1 != null && (pgbVar = this.L1) != null && pgbVar.u) {
            File file = pgbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                pgbVar = this.L1;
                pgbVar.W0 = null;
            }
            pgbVar.W0 = pgb.w(this.c, "webp");
            kjb kjbVar = this.w1;
            pgb pgbVar2 = this.L1;
            ArrayList arrayList = pgbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = kjbVar.k0(arrayList, false, false, true, z, pgbVar2);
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
                mf4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    mf4.g(e3, true);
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
        kib kibVar = this.r0;
        if (kibVar != null) {
            kibVar.dismiss();
            this.r0 = null;
        }
        kib kibVar2 = new kib(this.b, 86400, this.a);
        kibVar2.K0();
        kibVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = xi7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        kibVar2.L0(inputPeer);
        kibVar2.v1 = this.N;
        kibVar2.K1 = new rib(this, (byte) 19);
        kibVar2.z0(false);
        kibVar2.I0(1);
        kibVar2.G0(false);
        kibVar2.M1 = new rib(this, (byte) 20);
        kibVar2.J1 = new wib(this, (byte) 12);
        this.r0 = kibVar2;
        kibVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.l0(int, boolean, boolean):void");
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
        x76 x76Var = this.E;
        if (x76Var != null) {
            x76Var.b(!z);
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
        ljb ljbVar;
        byte b = this.g0;
        en2 en2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !en2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        ujb ujbVar = this.B0;
        boolean i = ujbVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (ljbVar = this.C0) != null && ljbVar.a && !en2Var.e && !ujbVar.i()) {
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
        if (ujbVar.i()) {
            f = ujbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = en2Var.e;
        yl5 yl5Var = this.o1;
        if (z9) {
            yl5Var.w();
        } else {
            yl5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        bm.S3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        bm.S3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = xi7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = xi7.e1().getFloat("frontflash_warmth", 0.9f);
            zn4 zn4Var = this.s;
            zn4Var.o = f;
            zn4Var.n = zn4.f(f);
            zn4Var.g();
            zn4Var.p = xi7.e1().getFloat("frontflash_intensity", 1.0f);
            zn4Var.i();
        }
    }

    public final void n0() {
        c2c c2cVar = this.I0;
        c2cVar.setTranslationX(-0.0f);
        float alpha = (c2cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        d2c d2cVar = this.G0;
        d2cVar.setTranslationX(-alpha);
        float alpha2 = (d2cVar.getAlpha() * bm.M(46.0f)) + alpha;
        fn2 fn2Var = this.H0;
        fn2Var.setTranslationX(-alpha2);
        float alpha3 = (fn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        c2c c2cVar2 = this.F0;
        c2cVar2.setTranslationX(-alpha3);
        float alpha4 = c2cVar2.getAlpha();
        xn4 xn4Var = this.o0;
        xn4Var.setTranslationX(0.0f);
        float alpha5 = xn4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        ljb ljbVar = this.C0;
        boolean z = false;
        if (ljbVar != null && ljbVar.getTextureView() != null) {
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
                    f += bm.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        ia9 ia9Var = this.i1;
        if (ia9Var != null) {
            int[] iArr = ia9Var.e;
            pgb pgbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (pgbVar != null && pgbVar.y0) {
                    i2 = iArr[0];
                }
                ia9Var.L(i2);
                ia9 ia9Var2 = this.i1;
                if (ia9Var2 != null) {
                    ia9Var2.start();
                    return;
                }
                return;
            }
            if (pgbVar != null && pgbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            ia9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            kib kibVar = this.r0;
            if (kibVar != null) {
                kibVar.dismiss();
                this.r0 = null;
            }
            pgb pgbVar = this.L1;
            long j = 0;
            if (pgbVar != null && !pgbVar.h) {
                if ((this.w && pgbVar.g) || pgbVar.b != 0) {
                    pgbVar.j = false;
                }
                pgbVar.i(false);
            }
            this.L1 = null;
            dlc dlcVar = this.S;
            vjb vjbVar = this.Y0;
            if (dlcVar != null && vjbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                doc docVar = vjbVar.E;
                if (docVar != null) {
                    docVar.f0();
                    vjbVar.E.l0();
                    vjbVar.E = null;
                }
                doc docVar2 = vjbVar.y;
                if (docVar2 != null) {
                    j = docVar2.S();
                    vjbVar.y.f0();
                    vjbVar.y.l0();
                    vjbVar.y = null;
                }
                doc docVar3 = vjbVar.e;
                if (docVar3 != null) {
                    j = docVar3.S();
                    vjbVar.e.f0();
                    vjbVar.e.l0();
                    vjbVar.e = null;
                }
                dlcVar.a(Long.valueOf(j), new sib(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (vjbVar != null && !z) {
                vjbVar.set(null);
            }
            e(0.0f, z, new pib(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            by4.a().c(this.A2);
            int i = this.c;
            dv7.f(i).n(this, dv7.D5);
            dv7.f(i).n(this, dv7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        pib pibVar = new pib(this, (byte) 3);
        kjb kjbVar = this.w1;
        pgb pgbVar = this.L1;
        if (kjbVar != null && pgbVar != null) {
            pgbVar.f();
            boolean l0 = kjbVar.l0();
            boolean z = kjbVar.o0.getPainting().E;
            Utilities.g.b(new zda(this, kjbVar, pgbVar.i0, pgbVar.j0, pgbVar, z, l0, pibVar, (byte) 1));
            return;
        }
        pibVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new ljb(this, activity, xi7.e1().getBoolean("stories_camera", false));
            zd9 zd9Var = this.P0;
            float f = 0.0f;
            if (zd9Var != null) {
                zd9Var.h0 = 0.0f;
                zd9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new wib(this, (byte) 0));
            d2c d2cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(d2cVar, z, true);
            fn2 fn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            fn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (xi7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                xi7.e1().edit().putInt("storyhint2", xi7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!mu3.g0(this.C0.getContext()) || !xi7.e1().getBoolean("dualcam", mu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && xi7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            rd1 rd1Var = this.D0;
            if (rd1Var == null) {
                rd1Var = new rd1(activity, new rib(this, (byte) 4));
                this.D0 = rd1Var;
            }
            rd1Var.a(this.C0);
            a2a a2aVar = this.E0;
            if (a2aVar != null) {
                ujb ujbVar = this.B0;
                Object blurRenderNode = ujbVar.getBlurRenderNode();
                a2aVar.G = ujbVar;
                a2aVar.H = blurRenderNode;
                a2aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        ljb ljbVar;
        if ((this.Q1 || this.R1) && (ljbVar = this.C0) != null && ljbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        pgb pgbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (pgbVar = this.L1) != null) {
            boolean z = pgbVar.K;
            vjb vjbVar = this.Y0;
            ju6 ju6Var = null;
            if (!z) {
                if (pgbVar.Z0 == null) {
                    q = vjbVar.getPhotoBitmap();
                } else {
                    wib wibVar = new wib(this, (byte) 4);
                    Point point = bm.q;
                    q = pgb.q(wibVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                cnc textureView = vjbVar.getTextureView();
                int orientation = vjbVar.getOrientation();
                pgb pgbVar2 = this.L1;
                if (pgbVar2 != null) {
                    ju6Var = pgbVar2.a1;
                }
                wg8 wg8Var = new wg8(this.b, textureView, bitmap, null, orientation, ju6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = wg8Var;
                this.r.addView(wg8Var);
                ug8 ug8Var = this.D1;
                if (ug8Var != null) {
                    ug8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                vjbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                mg8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                tjb tjbVar = this.i0;
                if (blurControl != null) {
                    tjbVar.addView(blurControl);
                }
                og8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    tjbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new qib(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new qib(this, (byte) 2));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(bm.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        tx4 tx4Var = this.N0;
        ujb ujbVar = this.B0;
        if (tx4Var != null) {
            if (ujbVar != null && ujbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            tx4 tx4Var2 = this.N0;
            if (z3 != tx4Var2.Q) {
                tx4Var = tx4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (tx4Var != null) {
            v();
        }
        xt6 xt6Var = this.n2;
        boolean z4 = !z;
        if (ujbVar != null && ujbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        tx4 tx4Var3 = new tx4(this, this.c, this.b, this.a, xt6Var, z, z4, z2);
        this.N0 = tx4Var3;
        tx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(ujbVar.i());
        this.N0.setMaxCount(Math.min(10, an2.b() - ujbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new pib(this, (byte) 17));
        this.N0.setOnSelectListener(new oq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new gn6(this, (byte) 2));
        qa6 qa6Var = this.m2;
        if (qa6Var != null) {
            is0 is0Var = this.N0.e;
            is0Var.B = qa6Var;
            is0Var.k0();
        }
        this.n.addView(this.N0, k1f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gkb.t():void");
    }

    public final void u(boolean z) {
        rd1 rd1Var = this.D0;
        if (rd1Var != null) {
            rd1Var.f = null;
            Utilities.e.a((v69) rd1Var.h);
            this.D0 = null;
            ujb ujbVar = this.B0;
            if (ujbVar != null) {
                ujbVar.c.b(null);
            }
        }
        a2a a2aVar = this.E0;
        if (a2aVar != null) {
            a2aVar.G = null;
            a2aVar.H = null;
            a2aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new pib(this, (byte) 9));
                return;
            }
            b0(new pib(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            ujb ujbVar2 = this.B0;
            if (ujbVar2 != null) {
                ujbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        tx4 tx4Var = this.N0;
        if (tx4Var == null) {
            return;
        }
        this.n.removeView(tx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        fya fyaVar = this.p2;
        if (fyaVar != null) {
            fyaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        wg8 wg8Var = this.C1;
        if (wg8Var == null) {
            return;
        }
        wg8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        tjb tjbVar = this.i0;
        if (textureView != null) {
            tjbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        mg8 mg8Var = this.F1;
        if (mg8Var != null) {
            tjbVar.removeView(mg8Var);
            this.F1 = null;
        }
        og8 og8Var = this.G1;
        if (og8Var != null) {
            tjbVar.removeView(og8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        kjb kjbVar = this.w1;
        if (kjbVar != null) {
            kjbVar.r0.removeAllViews();
            kjb kjbVar2 = this.w1;
            qd1 qd1Var = kjbVar2.K1;
            if (qd1Var != null) {
                qd1Var.b.c();
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
            }
            kjbVar2.o0.h();
            kjbVar2.r0.setVisibility(8);
            kjbVar2.q0.setVisibility(8);
            kjbVar2.e0.postRunnable(new lm6((byte) 13));
            m48 m48Var = kjbVar2.O1;
            if (m48Var != null) {
                m48Var.dismiss();
            }
            to2 to2Var = kjbVar2.t1;
            if (to2Var != null) {
                to2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            si9 si9Var = this.x1;
            tjb tjbVar = this.i0;
            if (si9Var != null) {
                tjbVar.removeView(si9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                tjbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                tjbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                tjbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                tjbVar.removeView(view4);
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
