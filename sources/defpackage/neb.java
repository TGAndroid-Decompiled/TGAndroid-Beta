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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class neb implements ss7 {
    public static neb K2;
    public String A0;
    public cf9 A1;
    public boolean A2;
    public h4c B0;
    public View B1;
    public xcb B2;
    public rcb C0;
    public View C1;
    public w03 C2;
    public il2 D0;
    public View D1;
    public final jdb D2;
    public final ceb E0;
    public View E1;
    public boolean E2;
    public tdb F0;
    public ge8 F1;
    public boolean F2;
    public n39 G0;
    public final ee8 G1;
    public boolean G2;
    public final s56 H;
    public final ey9 H0;
    public TextureView H1;
    public ydb H2;
    public ValueAnimator I;
    public final o0f I0;
    public wd8 I1;
    public float I2;
    public jeb J;
    public final p0f J0;
    public yd8 J1;
    public ValueAnimator J2;
    public float K;
    public final nl2 K0;
    public File K1;
    public final RectF L;
    public final o0f L0;
    public ArrayList L1;
    public float M;
    public final ml2 M0;
    public ArrayList M1;
    public boolean N;
    public final ppf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public bbb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public uw4 Q0;
    public long Q1;
    public long R;
    public vs3 R0;
    public boolean R1;
    public boolean S;
    public final ka9 S0;
    public int S1;
    public final ep T;
    public final k61 T0;
    public boolean T1;
    public Runnable U;
    public final ldb U0;
    public boolean U1;
    public vjf V;
    public final vm4 V0;
    public boolean V1;
    public int W;
    public final vm4 W0;
    public boolean W1;
    public int X;
    public final sj5 X0;
    public float X1;
    public int Y;
    public final sj5 Y0;
    public int Y1;
    public boolean Z;
    public final ucg Z0;
    public boolean Z1;
    public final j63 a;
    public boolean a0;
    public final wj5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final deb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final oze d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final fpf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final qr8 f1;
    public boolean f2;
    public final RectF g0;
    public final eeb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final kdb h1;
    public boolean h2;
    private final Path i0;
    public final fs3 i1;
    public Runnable i2;
    public byte j0;
    public a79 j1;
    public AnimatorSet j2;
    public int k0;
    public final d79 k1;
    public q8b k2;
    public final beb l0;
    public a79 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final meb n;
    public final LinearLayout n0;
    public final i91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final wj5 o1;
    public boolean o2;
    public final kna p0;
    public final wj5 p1;
    public k86 p2;
    public final FrameLayout q0;
    public final wj5 q1;
    public ur6 q2;
    public final geb r;
    public final vm4 r0;
    public final wj5 r1;
    public ValueAnimator r2;
    public final xm4 s;
    public final e6a s0;
    public final rr8 s1;
    public ata s2;
    public final kpa t0;
    public final qcf t1;
    public Boolean t2;
    public tcb u0;
    public yc1 u1;
    public zcb u2;
    public final nn0 v0;
    public zdb v1;
    public AnimatorSet v2;
    public boolean w;
    public final k20 w0;
    public aeb w1;
    public boolean w2;
    public long x;
    public final ti8 x0;
    public final oze x1;
    public int x2;
    public feb y;
    public boolean y0;
    public final k61 y1;
    public ArrayList y2;
    public long z0;
    public sdb z1;
    public keb z2;

    public neb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        j63 j63Var = new j63();
        this.a = j63Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new ep((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new rcb();
        this.L1 = null;
        this.M1 = null;
        this.N1 = null;
        this.S1 = 0;
        this.T1 = false;
        this.U1 = false;
        this.V1 = false;
        this.W1 = false;
        this.Y1 = -3;
        this.a2 = false;
        odb odbVar = new odb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new bx4() {
            @Override
            public final void a(yw4 yw4Var, int[] iArr) {
                ka9 ka9Var = neb.this.S0;
                if (ka9Var != null) {
                    ka9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.d0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        pm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        meb mebVar = new meb(this, activity);
        this.n = mebVar;
        ddb ddbVar = new ddb(this, (byte) 7);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(mebVar, ddbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        xm4 xm4Var = new xm4(activity, windowManager, this.n, layoutParams);
        this.s = xm4Var;
        xm4Var.a(new wdb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        meb mebVar2 = this.n;
        geb gebVar = new geb(this, activity);
        this.r = gebVar;
        mebVar2.addView(gebVar);
        geb gebVar2 = this.r;
        beb bebVar = new beb(this, activity);
        this.l0 = bebVar;
        gebVar2.addView(bebVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new nn0(this.l0);
        this.w0 = new Object();
        geb gebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        gebVar3.addView(frameLayout);
        geb gebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        gebVar4.addView(frameLayout2);
        geb gebVar5 = this.r;
        kna knaVar = new kna((byte) 7, activity, this);
        this.p0 = knaVar;
        gebVar5.addView(knaVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        geb gebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        gebVar6.addView(frameLayout3);
        c41.a(this.n, new k00((byte) 16));
        ceb cebVar = new ceb(this, activity, this.v0, this.r, j63Var);
        this.E0 = cebVar;
        meb mebVar3 = this.n;
        Objects.requireNonNull(mebVar3);
        cebVar.setCancelGestures(new ocb(mebVar3, (byte) 1));
        this.E0.setResetState(new xcb(this, (byte) 21));
        this.l0.addView(this.E0, g2i.e(-1, -1, 119));
        this.E0.setOnClickListener(new fdb(this, (byte) 13));
        beb bebVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        bebVar2.setBackgroundColor(i2);
        beb bebVar3 = this.l0;
        jk jkVar = yqf.a;
        bebVar3.setOutlineProvider(new wqf(0, pm.M(12.0f)));
        this.l0.setClipToOutline(true);
        xcb xcbVar = new xcb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        t43 t43Var = t43.h;
        view.s = new un((View) view, 0L, 350L, t43Var);
        view.M = new sr7(view, (byte) 29);
        view.y = xcbVar;
        this.G1 = view;
        deb debVar = new deb(this, activity, this.v0, this.w0);
        this.b1 = debVar;
        debVar.setCollageView(this.E0);
        deb debVar2 = this.b1;
        debVar2.w = new xcb(this, (byte) 23);
        debVar2.setOnTapListener(new xcb(this, (byte) 24));
        this.b1.setVisibility(8);
        deb debVar3 = this.b1;
        debVar3.R = new xcb(this, (byte) 25);
        this.l0.addView(debVar3, g2i.e(-1, -1, 119));
        this.l0.addView(this.G1, g2i.e(-1, -1, 119));
        meb mebVar4 = this.n;
        eeb eebVar = new eeb(this, activity, mebVar4, mebVar4, this.r, j63Var, this.v0);
        this.g1 = eebVar;
        eebVar.setAccount(i);
        this.g1.setUiBlurBitmap(new qba((byte) 25));
        c41.a(this.p0, new pz(this, (byte) 24));
        this.g1.setOnHeightUpdate(new ycb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new ycb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new ycb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new ycb(this, (byte) 7));
        ti8 ti8Var = new ti8((byte) 16, activity, this);
        this.x0 = ti8Var;
        this.r.addView(ti8Var);
        oze ozeVar = new oze(activity, this.r, this.l0, j63Var, this.v0);
        this.d1 = ozeVar;
        ozeVar.setOnTimelineClick(new xcb(this, (byte) 17));
        this.d1.setOnHeightChange(new xcb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, g2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        fpf fpfVar = new fpf(activity);
        this.e1 = fpfVar;
        fpfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, g2i.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, g2i.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, g2i.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        oze ozeVar2 = new oze(activity, this.r, this.l0, j63Var, this.v0);
        this.x1 = ozeVar2;
        ozeVar2.b1 = true;
        ozeVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, g2i.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        kdb kdbVar = new kdb(this, activity, j63Var, this.v0);
        this.h1 = kdbVar;
        kdbVar.setVisibility(8);
        this.p0.addView(this.h1, g2i.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(rf6.M0(2131754874, null));
        vm4 vm4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        vm4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        vm4 vm4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vm4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(ave.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new fdb(this, (byte) 2));
        this.m0.addView(this.r0, g2i.e(56, 56, 51));
        this.s.a(this.r0);
        e6a e6aVar = new e6a(activity, i);
        this.s0 = e6aVar;
        e6aVar.a(false, false);
        this.s0.setOnClickListener(new su8(this, activity, (byte) 28));
        this.m0.addView(this.s0, g2i.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        kpa kpaVar = new kpa(activity);
        this.t0 = kpaVar;
        kpaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(pm.o());
        this.t0.l(rf6.M0(2131745884, null), false);
        this.t0.getPaint().setShadowLayer(pm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(pm.M(144.0f));
        this.m0.addView(this.t0, g2i.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, g2i.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ycb ycbVar = new ycb(this, (byte) 8);
        meb mebVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = ycbVar;
        imageView2.a = i;
        imageView2.b = mebVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ave.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new dg3(imageView2, (byte) 6));
        imageView2.f = new mi2(pm.M(18.0f), pm.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        wj5 wj5Var = new wj5(activity, 1);
        wj5Var.p(1.0f, -71.0f);
        wj5Var.d = 2000L;
        wj5Var.b0 = false;
        wj5Var.L.r(true, false);
        this.o1 = wj5Var;
        wj5Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.o1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        d79 d79Var = this.k1;
        bbb bbbVar = this.O1;
        if (bbbVar != null && bbbVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        d79Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(ave.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new fdb(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        i91 i91Var = new i91(activity);
        this.n1 = i91Var;
        i91Var.setBackground(ave.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new fdb(this, (byte) 4));
        this.n0.addView(this.n1, g2i.r(46, 56, 53));
        this.n0.addView(this.k1, g2i.r(46, 56, 53));
        this.n0.addView(this.i1, g2i.e(46, 56, 53));
        o0f o0fVar = new o0f(activity);
        this.I0 = o0fVar;
        o0fVar.setBackground(ave.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new fdb(this, (byte) 5));
        this.I0.setOnLongClickListener(new lu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, g2i.e(56, 56, 53));
        p0f p0fVar = new p0f(activity);
        this.J0 = p0fVar;
        p0fVar.setContentDescription(rf6.M0(2131754882, null));
        this.J0.setOnClickListener(new fdb(this, (byte) 6));
        boolean g0 = au3.g0(activity);
        p0f p0fVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        p0fVar2.setVisibility(i4);
        p0f p0fVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        p0fVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, g2i.e(56, 56, 53));
        ?? o0fVar2 = new o0f(activity);
        this.K0 = o0fVar2;
        o0fVar2.setContentDescription(rf6.M0(2131754891, null));
        this.K0.setBackground(ave.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (il2) il2.a().get(6);
        }
        this.K0.setOnClickListener(new fdb(this, (byte) 7));
        this.K0.a(new jl2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, g2i.e(56, 56, 53));
        o0f o0fVar3 = new o0f(activity);
        this.L0 = o0fVar3;
        o0fVar3.setContentDescription(rf6.M0(2131754890, null));
        this.L0.setBackground(ave.d0(553648127, 1, -1));
        this.L0.a(new jl2(new il2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new fdb(this, (byte) 8));
        this.s.a(this.L0);
        this.m0.addView(this.L0, g2i.e(56, 56, 53));
        ml2 ml2Var = new ml2(activity, this.s);
        this.M0 = ml2Var;
        ml2Var.a.B0(6);
        this.M0.setSelected((il2) null);
        this.M0.setOnLayoutClick(new ycb(this, (byte) 9));
        this.m0.addView(this.M0, g2i.e(-1, 56, 53));
        wj5 wj5Var2 = new wj5(activity, 1);
        wj5Var2.p(1.0f, -20.0f);
        wj5Var2.d = 5000L;
        wj5Var2.j(true);
        wj5Var2.v(rf6.M0(2131744131, null));
        wj5Var2.u0 = new doa((byte) 8);
        this.p1 = wj5Var2;
        wj5Var2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.p1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        wj5 wj5Var3 = new wj5(activity, 2);
        wj5Var3.p(0.0f, 28.0f);
        wj5Var3.d = 5000L;
        wj5Var3.r(true);
        this.q1 = wj5Var3;
        this.m0.addView(wj5Var3, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        wj5 wj5Var4 = new wj5(activity, 1);
        wj5Var4.p(1.0f, -20.0f);
        wj5Var4.d = 5000L;
        wj5Var4.v(rf6.M0(2131744118, null));
        this.r1 = wj5Var4;
        wj5Var4.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        this.m0.addView(this.r1, g2i.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new un((View) view2, 0L, 250L, t43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        wo woVar = new wo(false, true, true);
        view2.c = woVar;
        woVar.n(0.3f, 250L, t43Var);
        woVar.w(pm.M(13.0f));
        woVar.u(-1);
        woVar.x(pm.o());
        woVar.setCallback(view2);
        woVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, g2i.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        ka9 ka9Var = new ka9(activity);
        this.S0 = ka9Var;
        ka9Var.setDelegate(odbVar);
        ka9 ka9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        ka9Var2.r0 = -1.0f;
        ka9Var2.s0 = z;
        ka9Var2.invalidate();
        this.o0.addView(this.S0, g2i.e(-1, 100, 87));
        this.s.a(this.S0);
        ka9 ka9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        ka9Var3.e(true, f2);
        k61 k61Var = new k61(j63Var, activity, true);
        this.T0 = k61Var;
        k61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(rf6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, g2i.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new fdb(this, (byte) 9));
        wj5 wj5Var5 = new wj5(activity, 3);
        wj5Var5.r(true);
        wj5Var5.v(rf6.M0(2131744129, null));
        wj5Var5.h = pm.M(320.0f);
        wj5Var5.d = 5000L;
        wj5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = wj5Var5;
        this.o0.addView(wj5Var5, g2i.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        ucg ucgVar = new ucg(activity);
        this.Z0 = ucgVar;
        ucgVar.Q = false;
        ucgVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, g2i.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ddb(this, (byte) 8));
        ucg ucgVar2 = this.Z0;
        this.X1 = 0.0f;
        ucgVar2.b(false, 0.0f);
        ey9 ey9Var = new ey9(activity, i, new xcb(this, (byte) 20));
        this.H0 = ey9Var;
        ey9Var.c = new ycb(this, (byte) 10);
        this.o0.addView(ey9Var, g2i.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        ldb ldbVar = new ldb(this, activity);
        this.U0 = ldbVar;
        ldbVar.setOnSwitchModeListener(new ycb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new ycb(this, (byte) 12));
        this.q0.addView(this.U0, g2i.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(rf6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(ave.d0(553648127, 1, -1));
        this.q0.addView(this.V0, g2i.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new fdb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(rf6.M0(2131748426, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(ave.d0(553648127, 1, -1));
        this.q0.addView(this.W0, g2i.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new fdb(this, (byte) 11));
        sj5 sj5Var = new sj5(activity);
        this.X0 = sj5Var;
        this.q0.addView(sj5Var, g2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        sj5 sj5Var2 = new sj5(activity);
        this.Y0 = sj5Var2;
        sj5Var2.a.t(rf6.M0(2131744117, null), false, true);
        sj5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, g2i.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        k61 k61Var2 = new k61(j63Var, activity, true);
        k61Var2.setRoundRadius(24);
        this.y1 = k61Var2;
        k61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(rf6.M0(2131744103, null), false, true);
        this.y1.setOnClickListener(new fdb(this, (byte) 12));
        this.q0.addView(this.y1, g2i.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, g2i.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, rf6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, rf6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, rf6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, rf6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, rf6.M0(2131754806, null));
        String M0 = rf6.M0(2131745163, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        pr8 pr8Var = new pr8(frameLayout5, activity, M0, true);
        frameLayout5.c = pr8Var;
        pr8Var.setContentDescription(rf6.M0(2131745163, null));
        frameLayout5.addView(frameLayout5.c, g2i.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new ycb(this, (byte) 13));
        this.q0.addView(this.f1, g2i.e(-1, 52, 23));
        qcf qcfVar = new qcf(activity);
        this.t1 = qcfVar;
        qcfVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, g2i.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        rr8 rr8Var = new rr8(activity, i, j63Var);
        this.s1 = rr8Var;
        this.l0.addView(rr8Var, g2i.e(-1, -1, 119));
        m0(false);
    }

    public static neb D(Activity activity, int i) {
        neb nebVar = K2;
        if (nebVar != null && (nebVar.b != activity || nebVar.c != i)) {
            nebVar.p(false);
            nebVar = null;
            K2 = null;
        }
        if (nebVar == null) {
            neb nebVar2 = new neb(activity, i);
            K2 = nebVar2;
            return nebVar2;
        }
        return nebVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = c50.e(context, 2131232804);
        int M = pm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new xdb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        neb nebVar = K2;
        if (nebVar != null) {
            nebVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        bbb bbbVar = this.O1;
        if (bbbVar != null) {
            return bbbVar.r();
        }
        return 1;
    }

    public final String B() {
        tdb tdbVar = this.F0;
        if (tdbVar != null && tdbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final vs3 C() {
        if (this.R0 == null) {
            vs3 vs3Var = new vs3(this.b);
            this.R0 = vs3Var;
            this.o0.addView(vs3Var, g2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        tdb tdbVar = this.F0;
        if (tdbVar != null && tdbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                ArrayList arrayList = this.y2;
                if (this.x2 + 1 >= arrayList.size()) {
                    i = 0;
                } else {
                    i = this.x2 + 1;
                }
                return (String) arrayList.get(i);
            }
            return this.F0.getCameraSession().getNextFlashMode();
        }
        return null;
    }

    public final ImageView F() {
        if (this.m1 == null) {
            a79 a79Var = new a79(2131624252, pm.M(28.0f), pm.M(28.0f), true, null);
            this.l1 = a79Var;
            a79Var.h = true;
            bbb bbbVar = this.O1;
            if (bbbVar != null && bbbVar.y0) {
                a79Var.I(35);
                this.l1.L(36);
            } else {
                a79Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = ave.u0(ave.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(ave.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new fdb(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, g2i.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        sdb sdbVar = this.z1;
        if (sdbVar == null) {
            return;
        }
        this.z2 = null;
        sdbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-pm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(pm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-pm.M(32.0f));
        this.z1.setVisibility(8);
    }

    public final boolean H() {
        float f;
        if (this.E0.i()) {
            f = this.E0.getFilledProgress();
        } else {
            f = 0.0f;
        }
        if (!this.e2 && f >= 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean I() {
        uw4 uw4Var;
        if (!this.a0 && (uw4Var = this.Q0) != null) {
            if (uw4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (pm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            q8b q8bVar = this.k2;
            if (q8bVar != null) {
                pm.r(q8bVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new q8b(this, runnable, (byte) 22);
            deb debVar = this.b1;
            debVar.setAlpha(0.0f);
            debVar.setVisibility(0);
            debVar.n(this.O1, this.k2, j);
            debVar.q(this.O1, false);
            pm.i3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.L():boolean");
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
        ka9 ka9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            ka9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        eeb eebVar = this.g1;
        kna knaVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            knaVar.setVisibility(i8);
            eebVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        fpf fpfVar = this.e1;
        deb debVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            knaVar.setVisibility(i5);
            this.k1.setVisibility(8);
            this.n1.setVisibility(8);
            this.i1.setVisibility(8);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (i2 == 2) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            debVar.setVisibility(i6);
            this.d1.setVisibility(8);
            if (i2 != 2) {
                y();
                x();
            }
            if (i2 == 2) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            this.t0.setVisibility(i7);
            v();
            qcf qcfVar = this.t1;
            qcfVar.setAlpha(0.0f);
            qcfVar.setVisibility(8);
            fpfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        ee8 ee8Var = this.G1;
        if (i2 == 1) {
            bbb bbbVar = this.O1;
            if (bbbVar == null || !bbbVar.n) {
                t();
                G();
            }
            if (ee8Var != null) {
                ee8Var.setAllowTouch(false);
            }
            debVar.x(2, false);
            debVar.x(3, false);
            debVar.x(4, false);
            debVar.x(5, false);
            debVar.x(7, false);
            bbb bbbVar2 = this.O1;
            j = 0;
            if (bbbVar2 != null && bbbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            fpfVar.setVisibility(i4);
            knaVar.setAlpha(1.0f);
            knaVar.setTranslationY(0.0f);
            bbb bbbVar3 = this.O1;
            if (bbbVar3 == null || bbbVar3.J0 == 0) {
                i9 = 0;
            }
            eebVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            vs3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            qb3 qb3Var = C.h;
            if (qb3Var != null) {
                pm.r(qb3Var);
            }
            qb3 qb3Var2 = new qb3(C, (byte) 19);
            C.h = qb3Var2;
            pm.i3(qb3Var2, 3500L);
            ka9Var.h();
        }
        this.Z1 = false;
        if (ee8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ee8Var.setAllowTouch(z2);
        }
        if (eebVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            eebVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            cw6.e0(i10).E(0);
            cw6.e0(i10).Z0(false, true, false, 0);
            cw6.e0(i10).Z0(false, true, false, 2);
            t8b S1 = gg7.w1(i10).S1();
            if (S1.Q == j) {
                S1.R();
            }
            gg7.w1(i10).S1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            beb bebVar = this.l0;
            bebVar.setAlpha(1.0f);
            bebVar.setTranslationX(0.0f);
            bebVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        xcb xcbVar = this.B2;
        if (xcbVar != null) {
            xcbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        bbb bbbVar = this.O1;
        if (bbbVar != null) {
            if (bbbVar.n) {
                t();
                G();
                r();
            } else if (bbbVar.u) {
                if (bbbVar.K) {
                    this.b1.t(bbbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        af9 af9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new xcb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        eeb eebVar = this.g1;
        if (eebVar != null) {
            eebVar.f.v();
        }
        ka9 ka9Var = this.S0;
        if (ka9Var != null) {
            ka9Var.h();
        }
        rr8 rr8Var = this.s1;
        if (rr8Var != null) {
            t8b S1 = gg7.w1(rr8Var.a).S1();
            qnc qncVar = (qnc) S1.i.f(zhf.h(S1.a).n);
            if (qncVar != null) {
                i = qncVar.stories.size();
            } else {
                i = 0;
            }
            rr8Var.b = S1.b.m() + i + 1;
            rr8Var.c.invalidate();
        }
        sdb sdbVar = this.z1;
        if (sdbVar != null && (af9Var = sdbVar.s0.d) != null) {
            af9Var.postRunnable(af9Var.x);
        }
        deb debVar = this.b1;
        if (debVar != null) {
            debVar.x(0, false);
        }
        at3 at3Var = gg7.w1(this.c).S1().w;
        if (!at3Var.c && !at3Var.d) {
            at3Var.d = true;
            ws3 ws3Var = new ws3(at3Var, (byte) 1);
            wi7 c0 = wi7.c0(at3Var.a);
            c0.a.b(new kd7((Object) c0, false, (Object) ws3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        sdb sdbVar;
        zdb zdbVar;
        aeb aebVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        sdb sdbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (sdbVar2 = this.z1) != null) {
            sdbVar2.setVisibility(8);
        }
        if (i == -1) {
            this.g1.setVisibility(8);
            if (i2 == 2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            this.k1.setVisibility(i3);
            if (i2 == 2) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            this.n1.setVisibility(i4);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            this.i1.setVisibility(i5);
            ImageView imageView = this.m1;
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
            this.d1.setVisibility(i6);
            this.t0.setVisibility(8);
        }
        boolean z2 = true;
        if (i2 == -1) {
            z = true;
        } else {
            z = false;
        }
        this.b1.setAllowCropping(z);
        if ((i2 == 0 || i == 0) && (sdbVar = this.z1) != null) {
            sdbVar.H0.setLayerType(0, null);
        }
        ee8 ee8Var = this.G1;
        if (ee8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            ee8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            zdb zdbVar2 = this.v1;
            if (zdbVar2 != null) {
                zdbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (zdbVar = this.v1) != null) {
            zdbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            zdb zdbVar3 = this.v1;
            zdbVar3.y = null;
            r33 r33Var = zdbVar3.f;
            r33Var.P = null;
            r33Var.d = null;
            r33Var.N = false;
            zdbVar3.d.setVisibility(8);
            zdbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            aeb aebVar2 = this.w1;
            if (aebVar2 != null) {
                aebVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (aebVar = this.w1) != null) {
            aebVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            aeb aebVar3 = this.w1;
            aebVar3.b = null;
            r33 r33Var2 = aebVar3.h;
            r33Var2.P = null;
            r33Var2.d = null;
            r33Var2.N = false;
            aebVar3.e.setVisibility(8);
            aebVar3.setVisibility(8);
        }
    }

    public final void R(ieb iebVar) {
        ez n;
        meb mebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mebVar = this.n) != null && mebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, mebVar, layoutParams);
            windowManager.addView(mebVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = gg7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (iebVar != null) {
            this.J = iebVar;
            this.N = iebVar.a;
            rectF.set(iebVar.c);
            this.K = iebVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = pm.q;
            rectF.set(0.0f, pm.M(100.0f), point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        e(1.0f, true, new xcb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(heb hebVar, bbb bbbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (gg7.w1(i2).B2()) {
            rzg.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = bbbVar;
        this.S1 = bbbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (hebVar != null) {
            this.J = hebVar;
            this.N = hebVar.a;
            rectF.set(hebVar.c);
            this.K = hebVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = pm.q;
            rectF.set(0.0f, pm.M(100.0f), point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        bbb bbbVar2 = this.O1;
        if (bbbVar2 != null) {
            this.g1.setText(bbbVar2.C0);
        }
        K(new xcb(this, (byte) 2), j);
        if (this.O1.b0) {
            i3 = 2;
        }
        J(i3, false);
        l0(-1, false, false);
        this.f1.b(false, false);
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void T() {
        wx5 wx5Var;
        deb debVar = this.b1;
        if (debVar != null) {
            debVar.x(4, true);
        }
        eeb eebVar = this.g1;
        if (eebVar != null && (wx5Var = eebVar.Y0) != null) {
            wx5Var.v();
            eebVar.Y0 = null;
        }
        gq8 gq8Var = new gq8((e) new udb(this, (byte) 1), 14, false);
        gq8Var.setOnDismissListener(new hdb(this, (byte) 1));
        gq8Var.show();
    }

    public final void U(heb hebVar, bbb bbbVar) {
        int i;
        boolean z;
        int i2;
        ez n;
        meb mebVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (gg7.w1(i3).B2()) {
            rzg.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mebVar = this.n) != null && mebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pm.x3(windowManager, mebVar, layoutParams);
            windowManager.addView(mebVar, layoutParams);
            g0();
        }
        this.O1 = bbbVar;
        ra1.a(i3, bbbVar);
        bbb bbbVar2 = this.O1;
        if (bbbVar2 != null && bbbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (bbbVar2 != null && bbbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = gg7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (hebVar != null) {
            this.J = hebVar;
            this.N = hebVar.a;
            rectF.set(hebVar.c);
            this.K = hebVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = pm.q;
            rectF.set(0.0f, pm.M(100.0f), point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        geb gebVar = this.r;
        gebVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        gebVar.setTranslationX(0.0f);
        gebVar.setTranslationY(0.0f);
        gebVar.b(0.0f);
        gebVar.setScaleX(1.0f);
        gebVar.setScaleY(1.0f);
        this.O = 0.0f;
        pm.i2(this.b);
        bbb bbbVar3 = this.O1;
        if (bbbVar3 != null) {
            this.g1.setText(bbbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new xcb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        cf9 cf9Var = this.A1;
        if (cf9Var != null) {
            cf9Var.bringToFront();
        }
        View view = this.B1;
        if (view != null) {
            view.bringToFront();
        }
        View view2 = this.C1;
        if (view2 != null) {
            view2.bringToFront();
        }
        View view3 = this.D1;
        if (view3 != null) {
            view3.bringToFront();
        }
        View view4 = this.E1;
        if (view4 != null) {
            view4.bringToFront();
        }
        qcf qcfVar = this.t1;
        if (qcfVar != null) {
            qcfVar.bringToFront();
        }
        ee8 ee8Var = this.G1;
        if (ee8Var != null) {
            ee8Var.bringToFront();
        }
        wd8 wd8Var = this.I1;
        if (wd8Var != null) {
            wd8Var.bringToFront();
        }
        yd8 yd8Var = this.J1;
        if (yd8Var != null) {
            yd8Var.bringToFront();
        }
        rr8 rr8Var = this.s1;
        if (rr8Var != null) {
            rr8Var.bringToFront();
        }
        yc1 yc1Var = this.u1;
        if (yc1Var != null) {
            yc1Var.bringToFront();
        }
    }

    public final void W(bbb bbbVar, boolean z) {
        File file;
        View view;
        float f;
        bbb bbbVar2;
        boolean z2;
        int i;
        if (bbbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = bbbVar.O0;
            } else {
                file = bbbVar.N0;
            }
            if (file != null) {
                file.delete();
            }
            if (this.E0.i()) {
                view = this.E0;
            } else {
                view = this.b1;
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
            pm.n0 = true;
            view.draw(canvas);
            pm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            xlf textureView = this.b1.getTextureView();
            if (bbbVar.K && !bbbVar.u && textureView != null) {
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
            File file2 = bbbVar.Q0;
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
                    qe4.g(e, true);
                }
            }
            File file3 = bbbVar.P0;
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
                    qe4.g(e2, true);
                }
            }
            sdb sdbVar = this.z1;
            if (sdbVar != null && sdbVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                sdb sdbVar2 = this.z1;
                sdbVar2.m0 = true;
                c38 c38Var = sdbVar2.v0;
                c38Var.a = true;
                c38Var.draw(canvas);
                sdb sdbVar3 = this.z1;
                sdbVar3.v0.a = false;
                sdbVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = bbb.w(this.c, "jpg");
            if (z) {
                bbbVar2 = bbbVar;
                z2 = z;
                Utilities.g.b(new sd7(this, createBitmap, z2, w, bbbVar2, (byte) 23));
            } else {
                bbbVar2 = bbbVar;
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
                    qe4.g(e3, true);
                }
            }
            if (!z2) {
                bbbVar2.N0 = w;
            }
            bbbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        ez n;
        int size;
        char c;
        View[] viewPages;
        hff[] hffVarArr;
        tcb tcbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (tcbVar != null) {
            tcbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        dy0 dy0Var = dy0.APP_ERROR;
        if (z) {
            fs3 fs3Var = this.i1;
            fs3Var.getClass();
            fs3Var.c(rf6.N0("VideoConvertFail"));
            dy0Var.a();
            pr8 pr8Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            pm.F3(i, pr8Var, null);
            return;
        }
        eeb eebVar = this.g1;
        if (eebVar != null && eebVar.o()) {
            dy0Var.a();
            xo xoVar = eebVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            pm.F3(i2, xoVar, null);
            eebVar.e();
            return;
        }
        bbb bbbVar = this.O1;
        int i3 = this.c;
        if ((bbbVar == null || (!bbbVar.g && bbbVar.J0 == 0)) && (n = gg7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = gg7.w1(i3).q5();
        j63 j63Var = this.a;
        char c2 = 1;
        if (eebVar != null && !this.O1.D0) {
            CharSequence text = eebVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((rte[]) spannable.getSpans(0, text.length(), rte.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new j41(this.n, j63Var).Q(2131624361, 36, pm.S2(rf6.M0(2131743995, null), ave.Rc, 0, new idb(this, (byte) 1), j63Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    pm.F3(i4, eebVar, null);
                    return;
                }
            }
        }
        bbb bbbVar2 = this.O1;
        if (!bbbVar2.g && bbbVar2.J0 == 0) {
            if (this.R != 0) {
                bbbVar2.v0 = gg7.w1(i3).n1(this.R);
            }
            deb debVar = this.b1;
            debVar.x(3, true);
            tcb tcbVar2 = new tcb(this.b, this.O1.I0, j63Var);
            tcbVar2.N0(this.O1.E0);
            tcbVar2.M0(this.O1.v0);
            tcbVar2.y1 = this.Q;
            tcbVar2.N1 = new ycb(this, (byte) 15);
            tcbVar2.z0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            tcbVar2.J0(size);
            tcbVar2.H0(false);
            CharSequence text2 = eebVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (hff hffVar : (hff[]) ((Spanned) text2).getSpans(0, text2.length(), hff.class)) {
                    if (hffVar != null) {
                        try {
                            s8d b2 = gg7.w1(i3).b2(Long.valueOf(Long.parseLong(hffVar.getURL())));
                            if (b2 != null && !iif.D(b2) && iif.p(b2) != null && !arrayList2.contains(b2)) {
                                arrayList2.add(iif.p(b2));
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
                            TLObject g2 = gg7.w1(i3).g2(charSequence);
                            if (g2 instanceof s8d) {
                                s8d s8dVar = (s8d) g2;
                                if (!s8dVar.bot && !iif.D(s8dVar) && s8dVar.id != 777000 && !iif.B(s8dVar) && !arrayList2.contains(charSequence)) {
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
                    TLObject g22 = gg7.w1(i3).g2(charSequence2);
                    if (g22 instanceof s8d) {
                        s8d s8dVar2 = (s8d) g22;
                        if (!s8dVar2.bot && !iif.D(s8dVar2) && s8dVar2.id != 777000 && !iif.B(s8dVar2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            tcbVar2.L1 = arrayList2;
            tcbVar2.P1 = new ycb(this, (byte) 16);
            tcbVar2.Q1 = new ycb(this, (byte) 17);
            tcbVar2.M1 = new ddb(this, (byte) 11);
            this.u0 = tcbVar2;
            bbb bbbVar3 = this.O1;
            if (bbbVar3.K) {
                if (debVar != null && !bbbVar3.f0 && this.j0 != 2) {
                    bbbVar3.e0 = debVar.getCurrentPosition();
                    yjf ycbVar = new ycb(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = debVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    debVar.g(ycbVar, viewArr);
                }
                tcb tcbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                xcb xcbVar = new xcb(this, (byte) 27);
                if (bitmap != null) {
                    tcbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                tcbVar3.U1 = bitmapDrawable;
                tcbVar3.V1 = xcbVar;
                tr1 tr1Var = tcbVar3.k1;
                if (tr1Var != null) {
                    for (View view3 : tr1Var.getViewPages()) {
                        if (view3 instanceof ncb) {
                            ncb ncbVar = (ncb) view3;
                            ncbVar.h(false);
                            ncbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new hdb(this, (byte) 0));
            this.u0.show();
            return;
        }
        bbbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(jeb jebVar) {
        int i = 0;
        RectF rectF = this.L;
        if (jebVar != null) {
            this.J = jebVar;
            this.N = jebVar.a;
            rectF.set(jebVar.c);
            this.K = jebVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = pm.q;
            rectF.set(0.0f, pm.M(100.0f), point.x, pm.M(100.0f) + point.y);
            this.K = pm.M(8.0f);
        }
        boolean z = this.N;
        if (!z && z) {
            i = -14737633;
        }
        this.l0.setBackgroundColor(i);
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
        if (!this.A2 || z) {
            this.w2 = false;
            Activity activity = this.b;
            if (activity != null) {
                if (activity.checkSelfPermission("android.permission.CAMERA") != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.w2 = z2;
                if (z2) {
                    Drawable mutate = activity.getResources().getDrawable(2131232804).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    in2 in2Var = new in2(new ColorDrawable(-14540254), mutate);
                    int M = pm.M(64.0f);
                    int M2 = pm.M(64.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.E0.setCameraThumb(in2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = ave.F5;
                        alertDialog$Builder.l(2131624137, 72, ave.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = pm.X2(rf6.M0(2131746840, null));
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = X2;
                        alertDialog$Builder.j(rf6.M0(2131746832, null), new ddb(this, (byte) 5));
                        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
                        bfVar.show();
                        return;
                    }
                    activity.requestPermissions(new String[]{"android.permission.CAMERA"}, 111);
                    this.A2 = true;
                }
            }
            if (!this.w2) {
                if (CameraController.getInstance().isCameraInitied()) {
                    q();
                } else {
                    CameraController.getInstance().initCamera(new xcb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = cx4.a().c;
        jdb jdbVar = this.D2;
        if (!arrayList.contains(jdbVar)) {
            arrayList.add(jdbVar);
        }
        int i = this.c;
        ws7.f(i).a(this, ws7.H5);
        ws7.f(i).a(this, ws7.e3);
    }

    public final void b0(Runnable runnable) {
        tdb tdbVar = this.F0;
        if (tdbVar != null && tdbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new w7b(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 8));
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.n2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n2 = null;
        }
        this.o2 = false;
        geb gebVar = this.r;
        float f = gebVar.a;
        float f2 = gebVar.b;
        gebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new hy1(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(t43.h);
        this.n2.addListener(new qdb(this, (byte) 0));
        this.n2.start();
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
            animate.alpha(f).setUpdateListener(new rdb(this, (byte) 1)).setListener(new ux(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(t43.h).start();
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
        vs3 vs3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            uw4 uw4Var = this.Q0;
            if (uw4Var == null) {
                if (z) {
                    s(false);
                }
                uw4Var = this.Q0;
                if (uw4Var == null) {
                    return;
                }
            }
            if (uw4Var.b0) {
                this.u2 = new zcb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            ata ataVar = this.s2;
            if (ataVar != null) {
                ataVar.d();
                this.s2 = null;
            }
            uw4 uw4Var2 = this.Q0;
            if (uw4Var2 == null) {
                if (z) {
                    s(false);
                }
                uw4Var2 = this.Q0;
                if (uw4Var2 == null) {
                    return;
                }
            }
            uw4Var2.O = false;
            if (z && (vs3Var = this.R0) != null) {
                vs3Var.a(false);
            }
            int i2 = 4;
            geb gebVar = this.r;
            if (gebVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                gebVar.setImportantForAccessibility(i);
            }
            uw4 uw4Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            uw4Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            meb mebVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (mebVar.getHeight() - this.Q0.h()) + (pm.n * 2.5f);
            }
            mebVar.getHeight();
            uw4 uw4Var4 = this.Q0;
            uw4Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                ata ataVar2 = new ata(uw4Var4, ata.p, height);
                this.s2 = ataVar2;
                ataVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new i22(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new edb(this, (byte) 0));
                this.r2.addListener(new qdb(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(t43.h);
                this.r2.start();
                if (!this.W1) {
                    this.p2 = null;
                }
            }
            if (!z && this.j0 == 0 && !this.w2) {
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
            qe4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        geb gebVar = this.r;
        if (z) {
            this.T.d();
            ws7.e().k(ws7.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new edb(this, (byte) 5));
            this.I.addListener(new um4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(t43.h);
            } else if (f <= 0.0f && gebVar.a >= pm.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(t43.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(t43.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new pa4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        gebVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        o0f o0fVar = this.I0;
        o0fVar.clearAnimation();
        tdb tdbVar = this.F0;
        if ((tdbVar != null && tdbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(o0fVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    o0fVar.setContentDescription(rf6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            o0fVar.setContentDescription(rf6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                o0fVar.setContentDescription(rf6.M0(2131754909, null));
                i = 2131231766;
            }
            o0fVar.setContentDescription(rf6.M0(2131754910, null));
            i = 2131231765;
        }
        if (o0fVar.n != i) {
            o0fVar.n = i;
            ValueAnimator valueAnimator = o0fVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o0fVar.r = null;
            }
            o0fVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(o0fVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        ml2 ml2Var;
        if (z) {
            wj5 wj5Var = this.p1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            wj5 wj5Var2 = this.q1;
            if (wj5Var2 != null) {
                wj5Var2.f(true);
            }
            wj5 wj5Var3 = this.o1;
            if (wj5Var3 != null) {
                wj5Var3.f(true);
            }
            wj5 wj5Var4 = this.a1;
            if (wj5Var4 != null) {
                wj5Var4.f(true);
            }
        }
        if (this.e2 == z && this.f2 == H()) {
            return;
        }
        AnimatorSet animatorSet = this.d2;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d2 = null;
        }
        this.e2 = z;
        this.f2 = H();
        if (z && (ml2Var = this.M0) != null && ml2Var.e) {
            ml2Var.a(false, z2);
        }
        m0(z2);
        ldb ldbVar = this.U0;
        sj5 sj5Var = this.Y0;
        sj5 sj5Var2 = this.X0;
        float f3 = 0.6f;
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.d2 = animatorSet2;
            Property property = View.ALPHA;
            if (z && this.j0 == 0 && !H()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sj5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = pm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sj5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(sj5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = pm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(sj5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ldbVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = pm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(ldbVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(t43.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        sj5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = pm.M(16.0f);
        }
        sj5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        sj5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = pm.M(16.0f);
        }
        sj5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        ldbVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = pm.M(16.0f);
        }
        ldbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        a79 a79Var = this.j1;
        if (a79Var == null) {
            a79 a79Var2 = new a79(2131624107, pm.M(28.0f), pm.M(28.0f), true, null);
            this.j1 = a79Var2;
            a79Var2.J *= 1.5f;
            a79Var = a79Var2;
        }
        this.k1.setAnimation(a79Var);
        a79 a79Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            a79Var3.J(i, false, false);
        } else if (z) {
            if (a79Var3.e0 > 20) {
                a79Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = a79Var3.e0;
            if (i2 != 0 && i2 < 43) {
                a79Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        bbb bbbVar;
        Runnable runnable2;
        deb debVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ge8 ge8Var = this.F1;
        if (ge8Var != null && (bbbVar = this.O1) != null) {
            bbbVar.j |= ge8Var.a();
            bbb bbbVar2 = this.O1;
            ge8 ge8Var2 = this.F1;
            File file = bbbVar2.Z0;
            if (file != null) {
                file.delete();
                bbbVar2.Z0 = null;
            }
            fs6 savedFilterState = ge8Var2.getSavedFilterState();
            bbbVar2.a1 = savedFilterState;
            if (!bbbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ge8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = bbbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, bbbVar2.k0 / 2.0f, bbbVar2.l0 / 2.0f);
                        matrix.postRotate(-bbbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        bbbVar2.n0.preScale(bbbVar2.k0 / createBitmap.getWidth(), bbbVar2.l0 / createBitmap.getHeight());
                        bbbVar2.k0 = createBitmap.getWidth();
                        bbbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = bbbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            bbbVar2.Z0.delete();
                        }
                        String k = bbb.k(bbbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = bbbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        bbbVar2.Z0 = bbb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(bbbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new jf7(bbbVar2, createBitmap, z, runnable2, (byte) 17));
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
                bbb bbbVar3 = this.O1;
                if (!bbbVar3.K && (debVar = this.b1) != null) {
                    debVar.set(bbbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new iq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            beb bebVar = this.l0;
            if (bebVar.getMeasuredWidth() > 0 && bebVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, bebVar.getMeasuredWidth() / 2.0f, bebVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(bebVar.getMeasuredWidth() / bebVar.getMeasuredHeight(), bebVar.getMeasuredHeight() / bebVar.getMeasuredWidth(), bebVar.getMeasuredWidth() / 2.0f, bebVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / bebVar.getMeasuredWidth()) * this.O1.k0, (1.0f / bebVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(bebVar.getMeasuredWidth() / this.O1.i0, bebVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(ez ezVar, boolean z) {
        if (this.E2) {
            return;
        }
        z76 z76Var = new z76(ezVar.b(), this.c, null, this.b, new udb(this, (byte) 0));
        z76Var.R1 = A();
        z76Var.setOnDismissListener(new lw1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        z76Var.show();
    }

    public final void i() {
        eb8 eb8Var;
        if (this.N) {
            beb bebVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(bebVar.getLeft(), bebVar.getTop(), bebVar.getMeasuredWidth(), bebVar.getMeasuredHeight());
            geb gebVar = this.r;
            rectF.offset(gebVar.getX(), gebVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            pm.Z1(f, rectF2, rectF, rectF3);
            bebVar.setAlpha(this.M);
            bebVar.setTranslationX((rectF3.left - bebVar.getLeft()) - gebVar.getX());
            bebVar.setTranslationY((rectF3.top - bebVar.getTop()) - gebVar.getY());
            jeb jebVar = this.J;
            if (jebVar != null && (eb8Var = jebVar.f) != null) {
                eb8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            bebVar.setScaleX(rectF3.width() / bebVar.getMeasuredWidth());
            bebVar.setScaleY(rectF3.height() / bebVar.getMeasuredHeight());
            this.m0.setAlpha(this.M);
            this.o0.setAlpha(this.M);
            this.p0.setAlpha(this.M);
            if (this.j0 == 2) {
                this.y1.setAlpha(this.M);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
        if (this.h2 != z) {
            this.h2 = z;
            float f = 0.0f;
            ppf ppfVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = ppfVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(t43.h).withEndAction(new zcb(this, z, (byte) 2)).start();
                return;
            }
            ppfVar.clearAnimation();
            if (z) {
                f = 1.0f;
            }
            this.N0.setAlpha(f);
            if (!z) {
                this.N0.b(false, false);
            }
        }
    }

    public final void j() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        ucg ucgVar = this.Z0;
        if (ucgVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                pm.r(runnable);
            }
            xcb xcbVar = new xcb(this, (byte) 29);
            this.i2 = xcbVar;
            pm.i3(xcbVar, 2000L);
        } else if (ucgVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            ucgVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                ucgVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ucgVar, property, f));
            this.j2.addListener(new gka(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                idb idbVar = new idb(this, (byte) 0);
                this.i2 = idbVar;
                pm.i3(idbVar, 2000L);
            }
        }
    }

    public final void k() {
        bbb bbbVar;
        boolean z;
        if (this.z1 != null && (bbbVar = this.O1) != null && bbbVar.u) {
            File file = bbbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                bbbVar = this.O1;
                bbbVar.W0 = null;
            }
            bbbVar.W0 = bbb.w(this.c, "webp");
            sdb sdbVar = this.z1;
            bbb bbbVar2 = this.O1;
            ArrayList arrayList = bbbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = sdbVar.k0(arrayList, false, false, true, z, bbbVar2);
            try {
                try {
                    k0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.O1.W0));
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
                qe4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                this.O1.W0 = null;
                if (k0 == null || k0.isRecycled()) {
                    return;
                }
            }
            k0.recycle();
        }
    }

    public final void k0() {
        tcb tcbVar = this.u0;
        if (tcbVar != null) {
            tcbVar.dismiss();
            this.u0 = null;
        }
        tcb tcbVar2 = new tcb(this.b, 86400, this.a);
        tcbVar2.L0();
        tcbVar2.N0(this.C0);
        h4c h4cVar = this.B0;
        h4c h4cVar2 = h4cVar;
        if (h4cVar == null) {
            if (this.R != 0) {
                h4cVar2 = gg7.w1(this.c).n1(this.R);
            } else {
                h4cVar2 = new TLObject();
            }
        }
        tcbVar2.M0(h4cVar2);
        tcbVar2.y1 = this.Q;
        tcbVar2.N1 = new ycb(this, (byte) 19);
        tcbVar2.z0(false);
        tcbVar2.J0(1);
        tcbVar2.H0(false);
        tcbVar2.P1 = new ycb(this, (byte) 20);
        tcbVar2.M1 = new ddb(this, (byte) 12);
        this.u0 = tcbVar2;
        tcbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.l0(int, boolean, boolean):void");
    }

    public final void m() {
        boolean z;
        if (this.O == 0.0f && this.M >= 1.0f && !this.G2) {
            z = false;
        } else {
            z = true;
        }
        if (z == this.F2) {
            return;
        }
        s56 s56Var = this.H;
        if (s56Var != null) {
            s56Var.b(!z);
        }
        this.F2 = z;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        boolean z7;
        tdb tdbVar;
        byte b = this.j0;
        ml2 ml2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !ml2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        ceb cebVar = this.E0;
        boolean i = cebVar.i();
        nl2 nl2Var = this.K0;
        nl2Var.setSelected(i);
        if (ml2Var != null && ml2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !ml2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (tdbVar = this.F0) != null && tdbVar.a && !ml2Var.e && !cebVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !ml2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(nl2Var, z6, z);
        c0(this.L0, ml2Var.e, z);
        if (cebVar.i()) {
            f = cebVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = ml2Var.e;
        wj5 wj5Var = this.r1;
        if (z9) {
            wj5Var.y();
        } else {
            wj5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        pm.U3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        pm.U3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = gg7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = gg7.g1().getFloat("frontflash_warmth", 0.9f);
            xm4 xm4Var = this.s;
            xm4Var.o = f;
            xm4Var.n = xm4.f(f);
            xm4Var.g();
            xm4Var.p = gg7.g1().getFloat("frontflash_intensity", 1.0f);
            xm4Var.i();
        }
    }

    public final void n0() {
        o0f o0fVar = this.L0;
        o0fVar.setTranslationX(-0.0f);
        float alpha = (o0fVar.getAlpha() * pm.M(46.0f)) + 0.0f;
        p0f p0fVar = this.J0;
        p0fVar.setTranslationX(-alpha);
        float alpha2 = (p0fVar.getAlpha() * pm.M(46.0f)) + alpha;
        nl2 nl2Var = this.K0;
        nl2Var.setTranslationX(-alpha2);
        float alpha3 = (nl2Var.getAlpha() * pm.M(46.0f)) + alpha2;
        o0f o0fVar2 = this.I0;
        o0fVar2.setTranslationX(-alpha3);
        float alpha4 = o0fVar2.getAlpha();
        vm4 vm4Var = this.r0;
        vm4Var.setTranslationX(0.0f);
        float alpha5 = vm4Var.getAlpha();
        float M = (alpha4 * pm.M(46.0f)) + alpha3 + pm.M(8.0f);
        mx mxVar = this.M0.a;
        mxVar.setPadding((int) ((alpha5 * pm.M(46.0f)) + 0.0f + pm.M(8.0f)), 0, (int) M, 0);
        mxVar.invalidate();
    }

    public final void o() {
        tdb tdbVar = this.F0;
        boolean z = false;
        if (tdbVar != null && tdbVar.getTextureView() != null) {
            Bitmap bitmap = this.F0.getTextureView().getBitmap();
            if (bitmap == null) {
                this.g2 = false;
                return;
            }
            int width = bitmap.getWidth() / 12;
            int height = bitmap.getHeight() / 12;
            float f = 0.0f;
            for (int i = 0; i < 10; i++) {
                int i2 = 0;
                while (i2 < 10) {
                    i2++;
                    f += pm.B(bitmap.getPixel((i + 1) * width, i2 * height));
                }
            }
            bitmap.recycle();
            if (f / 100.0f < 0.22f) {
                z = true;
            }
            this.g2 = z;
            return;
        }
        this.g2 = false;
    }

    public final void o0(boolean z) {
        int i;
        a79 a79Var = this.l1;
        if (a79Var != null) {
            int[] iArr = a79Var.e;
            bbb bbbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (bbbVar != null && bbbVar.y0) {
                    i2 = iArr[0];
                }
                a79Var.L(i2);
                a79 a79Var2 = this.l1;
                if (a79Var2 != null) {
                    a79Var2.start();
                    return;
                }
                return;
            }
            if (bbbVar != null && bbbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            a79Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            tcb tcbVar = this.u0;
            if (tcbVar != null) {
                tcbVar.dismiss();
                this.u0 = null;
            }
            bbb bbbVar = this.O1;
            long j = 0;
            if (bbbVar != null && !bbbVar.h) {
                if ((this.w && bbbVar.g) || bbbVar.b != 0) {
                    bbbVar.j = false;
                }
                bbbVar.i(false);
            }
            this.O1 = null;
            vjf vjfVar = this.V;
            deb debVar = this.b1;
            if (vjfVar != null && debVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                bof bofVar = debVar.H;
                if (bofVar != null) {
                    bofVar.f0();
                    debVar.H.l0();
                    debVar.H = null;
                }
                bof bofVar2 = debVar.y;
                if (bofVar2 != null) {
                    j = bofVar2.S();
                    debVar.y.f0();
                    debVar.y.l0();
                    debVar.y = null;
                }
                bof bofVar3 = debVar.e;
                if (bofVar3 != null) {
                    j = bofVar3.S();
                    debVar.e.f0();
                    debVar.e.l0();
                    debVar.e = null;
                }
                vjfVar.a(Long.valueOf(j), new zcb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (debVar != null && !z) {
                debVar.set(null);
            }
            e(0.0f, z, new xcb(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            cx4.a().c(this.D2);
            int i = this.c;
            ws7.f(i).n(this, ws7.H5);
            ws7.f(i).n(this, ws7.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        xcb xcbVar = new xcb(this, (byte) 3);
        sdb sdbVar = this.z1;
        bbb bbbVar = this.O1;
        if (sdbVar != null && bbbVar != null) {
            bbbVar.f();
            boolean l0 = sdbVar.l0();
            boolean z = sdbVar.s0.getPainting().E;
            Utilities.g.b(new t9a(this, sdbVar, bbbVar.i0, bbbVar.j0, bbbVar, z, l0, xcbVar, (byte) 1));
            return;
        }
        xcbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new tdb(this, activity, gg7.g1().getBoolean("stories_camera", false));
            ka9 ka9Var = this.S0;
            float f = 0.0f;
            if (ka9Var != null) {
                ka9Var.k0 = 0.0f;
                ka9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new ddb(this, (byte) 0));
            p0f p0fVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(p0fVar, z, true);
            nl2 nl2Var = this.K0;
            if (!this.F0.a) {
                f = pm.M(46.0f);
            }
            nl2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (gg7.g1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                gg7.g1().edit().putInt("storyhint2", gg7.g1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!au3.g0(this.F0.getContext()) || !gg7.g1().getBoolean("dualcam", au3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && gg7.g1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            n39 n39Var = this.G0;
            if (n39Var == null) {
                n39Var = new n39(activity, new ycb(this, (byte) 4));
                this.G0 = n39Var;
            }
            n39Var.a(this.F0);
            ey9 ey9Var = this.H0;
            if (ey9Var != null) {
                ceb cebVar = this.E0;
                Object blurRenderNode = cebVar.getBlurRenderNode();
                ey9Var.J = cebVar;
                ey9Var.K = blurRenderNode;
                ey9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        tdb tdbVar;
        if ((this.T1 || this.U1) && (tdbVar = this.F0) != null && tdbVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        bbb bbbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (bbbVar = this.O1) != null) {
            boolean z = bbbVar.K;
            deb debVar = this.b1;
            fs6 fs6Var = null;
            if (!z) {
                if (bbbVar.Z0 == null) {
                    q = debVar.getPhotoBitmap();
                } else {
                    ddb ddbVar = new ddb(this, (byte) 4);
                    Point point = pm.q;
                    q = bbb.q(ddbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                xlf textureView = debVar.getTextureView();
                int orientation = debVar.getOrientation();
                bbb bbbVar2 = this.O1;
                if (bbbVar2 != null) {
                    fs6Var = bbbVar2.a1;
                }
                ge8 ge8Var = new ge8(this.b, textureView, bitmap, null, orientation, fs6Var, null, 0, false, false, this.v0, this.a);
                this.F1 = ge8Var;
                this.r.addView(ge8Var);
                ee8 ee8Var = this.G1;
                if (ee8Var != null) {
                    ee8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                debVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                wd8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                beb bebVar = this.l0;
                if (blurControl != null) {
                    bebVar.addView(blurControl);
                }
                yd8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    bebVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new fdb(this, (byte) 0));
                this.F1.getCancelTextView().setOnClickListener(new fdb(this, (byte) 1));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(pm.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        uw4 uw4Var = this.Q0;
        ceb cebVar = this.E0;
        if (uw4Var != null) {
            if (cebVar != null && cebVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            uw4 uw4Var2 = this.Q0;
            if (z3 != uw4Var2.T) {
                uw4Var = uw4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (uw4Var != null) {
            v();
        }
        ur6 ur6Var = this.q2;
        boolean z4 = !z;
        if (cebVar != null && cebVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        uw4 uw4Var3 = new uw4(this, this.c, this.b, this.a, ur6Var, z, z4, z2);
        this.Q0 = uw4Var3;
        uw4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(cebVar.i());
        this.Q0.setMaxCount(Math.min(10, il2.b() - cebVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new xcb(this, (byte) 16));
        this.Q0.setOnSelectListener(new xo2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new ml6(this, (byte) 2));
        k86 k86Var = this.p2;
        if (k86Var != null) {
            o22 o22Var = this.Q0.e;
            o22Var.B = k86Var;
            o22Var.k0();
        }
        this.n.addView(this.Q0, g2i.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.neb.t():void");
    }

    public final void u(boolean z) {
        n39 n39Var = this.G0;
        if (n39Var != null) {
            n39Var.f = null;
            Utilities.e.a((k39) n39Var.h);
            this.G0 = null;
            ceb cebVar = this.E0;
            if (cebVar != null) {
                cebVar.c.b(null);
            }
        }
        ey9 ey9Var = this.H0;
        if (ey9Var != null) {
            ey9Var.J = null;
            ey9Var.K = null;
            ey9Var.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new xcb(this, (byte) 9));
                return;
            }
            b0(new xcb(this, (byte) 10));
            this.F0.destroy(true, null);
            pm.F2(this.F0);
            ceb cebVar2 = this.E0;
            if (cebVar2 != null) {
                cebVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        uw4 uw4Var = this.Q0;
        if (uw4Var == null) {
            return;
        }
        this.n.removeView(uw4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        ata ataVar = this.s2;
        if (ataVar != null) {
            ataVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        ge8 ge8Var = this.F1;
        if (ge8Var == null) {
            return;
        }
        ge8Var.d();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        beb bebVar = this.l0;
        if (textureView != null) {
            bebVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        wd8 wd8Var = this.I1;
        if (wd8Var != null) {
            bebVar.removeView(wd8Var);
            this.I1 = null;
        }
        yd8 yd8Var = this.J1;
        if (yd8Var != null) {
            bebVar.removeView(yd8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        sdb sdbVar = this.z1;
        if (sdbVar != null) {
            sdbVar.v0.removeAllViews();
            sdb sdbVar2 = this.z1;
            hd1 hd1Var = sdbVar2.Q1;
            if (hd1Var != null) {
                hd1Var.b.f();
                id1 id1Var = hd1Var.c;
                if (id1Var != null) {
                    id1Var.b();
                    hd1Var.c = null;
                }
            }
            sdbVar2.s0.h();
            sdbVar2.v0.setVisibility(8);
            sdbVar2.u0.setVisibility(8);
            sdbVar2.i0.postRunnable(new uj6((byte) 14));
            w28 w28Var = sdbVar2.U1;
            if (w28Var != null) {
                w28Var.dismiss();
            }
            cn2 cn2Var = sdbVar2.z1;
            if (cn2Var != null) {
                cn2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            cf9 cf9Var = this.A1;
            beb bebVar = this.l0;
            if (cf9Var != null) {
                bebVar.removeView(cf9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                bebVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                bebVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                bebVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                bebVar.removeView(view4);
                this.E1 = null;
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
        return this.b.getResources().getDrawable(2131231501);
    }
}
