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
public final class uub implements r28 {
    public static uub K2;
    public String A0;
    public fr9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public dtb B2;
    public wsb C0;
    public View C1;
    public l53 C2;
    public pp2 D0;
    public View D1;
    public final ptb D2;
    public final iub E0;
    public View E1;
    public boolean E2;
    public ztb F0;
    public xo8 F1;
    public boolean F2;
    public jf1 G0;
    public final vo8 G1;
    public boolean G2;
    public final gf6 H;
    public final hba H0;
    public TextureView H1;
    public eub H2;
    public ValueAnimator I;
    public final ddc I0;
    public mo8 I1;
    public float I2;
    public pub J;
    public final edc J0;
    public oo8 J1;
    public ValueAnimator J2;
    public float K;
    public final up2 K0;
    public File K1;
    public final RectF L;
    public final ddc L0;
    public ArrayList L1;
    public float M;
    public final tp2 M0;
    public ArrayList M1;
    public boolean N;
    public final l2d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public crb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public n35 Q0;
    public long Q1;
    public long R;
    public qx3 R0;
    public boolean R1;
    public boolean S;
    public final nm9 S0;
    public int S1;
    public final rp T;
    public final d81 T0;
    public boolean T1;
    public Runnable U;
    public final rtb U0;
    public boolean U1;
    public zwc V;
    public final jt4 V0;
    public boolean V1;
    public int W;
    public final jt4 W0;
    public boolean W1;
    public int X;
    public final os5 X0;
    public float X1;
    public int Y;
    public final os5 Y0;
    public int Y1;
    public boolean Z;
    public final lqd Z0;
    public boolean Z1;
    public final ab3 a;
    public boolean a0;
    public final ss5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final jub b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final acc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final c2d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final n29 f1;
    public boolean f2;
    public final RectF g0;
    public final kub g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final qtb h1;
    public boolean h2;
    private final Path i0;
    public final ax3 i1;
    public Runnable i2;
    public byte j0;
    public vi9 j1;
    public AnimatorSet j2;
    public int k0;
    public final yi9 k1;
    public epb k2;
    public final hub l0;
    public vi9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final tub n;
    public final LinearLayout n0;
    public final cb1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ss5 o1;
    public boolean o2;
    public final irb p0;
    public final ss5 p1;
    public ai6 p2;
    public final FrameLayout q0;
    public final ss5 q1;
    public b17 q2;
    public final mub r;
    public final jt4 r0;
    public final ss5 r1;
    public ValueAnimator r2;
    public final lt4 s;
    public final tja s0;
    public final o29 s1;
    public h8b s2;
    public final q4b t0;
    public final hpc t1;
    public Boolean t2;
    public ysb u0;
    public ze1 u1;
    public gtb u2;
    public final so0 v0;
    public fub v1;
    public AnimatorSet v2;
    public boolean w;
    public final g30 w0;
    public gub w1;
    public boolean w2;
    public long x;
    public final a79 x0;
    public final acc x1;
    public int x2;
    public lub y;
    public boolean y0;
    public final d81 y1;
    public ArrayList y2;
    public long z0;
    public ytb z1;
    public qub z2;

    public uub(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        ab3 ab3Var = new ab3();
        this.a = ab3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new rp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new wsb();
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
        utb utbVar = new utb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new u35() {
            @Override
            public final void a(r35 r35Var, int[] iArr) {
                nm9 nm9Var = uub.this.S0;
                if (nm9Var != null) {
                    nm9Var.h();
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
        cn.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        tub tubVar = new tub(this, activity);
        this.n = tubVar;
        ktb ktbVar = new ktb(this, (byte) 7);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(tubVar, ktbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        lt4 lt4Var = new lt4(activity, windowManager, this.n, layoutParams);
        this.s = lt4Var;
        lt4Var.a(new cub(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tub tubVar2 = this.n;
        mub mubVar = new mub(this, activity);
        this.r = mubVar;
        tubVar2.addView(mubVar);
        mub mubVar2 = this.r;
        hub hubVar = new hub(this, activity);
        this.l0 = hubVar;
        mubVar2.addView(hubVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new so0(this.l0);
        this.w0 = new Object();
        mub mubVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        mubVar3.addView(frameLayout);
        mub mubVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        mubVar4.addView(frameLayout2);
        mub mubVar5 = this.r;
        irb irbVar = new irb((byte) 1, activity, this);
        this.p0 = irbVar;
        mubVar5.addView(irbVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        mub mubVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        mubVar6.addView(frameLayout3);
        u51.a(this.n, new f10((byte) 15));
        iub iubVar = new iub(this, activity, this.v0, this.r, ab3Var);
        this.E0 = iubVar;
        tub tubVar3 = this.n;
        Objects.requireNonNull(tubVar3);
        iubVar.setCancelGestures(new tsb(tubVar3, (byte) 1));
        this.E0.setResetState(new dtb(this, (byte) 22));
        this.l0.addView(this.E0, eff.e(-1, -1, 119));
        this.E0.setOnClickListener(new etb(this, (byte) 14));
        hub hubVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        hubVar2.setBackgroundColor(i2);
        hub hubVar3 = this.l0;
        tk tkVar = s3d.a;
        hubVar3.setOutlineProvider(new q3d(0, cn.M(12.0f)));
        this.l0.setClipToOutline(true);
        dtb dtbVar = new dtb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        k93 k93Var = k93.h;
        view.s = new io((View) view, 0L, 350L, k93Var);
        view.M = new uo8(view, (byte) 0);
        view.y = dtbVar;
        this.G1 = view;
        jub jubVar = new jub(this, activity, this.v0, this.w0);
        this.b1 = jubVar;
        jubVar.setCollageView(this.E0);
        jub jubVar2 = this.b1;
        jubVar2.w = new dtb(this, (byte) 24);
        jubVar2.setOnTapListener(new dtb(this, (byte) 25));
        this.b1.setVisibility(8);
        jub jubVar3 = this.b1;
        jubVar3.R = new dtb(this, (byte) 26);
        this.l0.addView(jubVar3, eff.e(-1, -1, 119));
        this.l0.addView(this.G1, eff.e(-1, -1, 119));
        tub tubVar4 = this.n;
        kub kubVar = new kub(this, activity, tubVar4, tubVar4, this.r, ab3Var, this.v0);
        this.g1 = kubVar;
        kubVar.setAccount(i);
        this.g1.setUiBlurBitmap(new wfa((byte) 26));
        u51.a(this.p0, new k00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new ftb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new ftb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new ftb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new ftb(this, (byte) 7));
        a79 a79Var = new a79((byte) 13, activity, this);
        this.x0 = a79Var;
        this.r.addView(a79Var);
        acc accVar = new acc(activity, this.r, this.l0, ab3Var, this.v0);
        this.d1 = accVar;
        accVar.setOnTimelineClick(new dtb(this, (byte) 18));
        this.d1.setOnHeightChange(new dtb(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, eff.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        c2d c2dVar = new c2d(activity);
        this.e1 = c2dVar;
        c2dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, eff.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, eff.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, eff.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        acc accVar2 = new acc(activity, this.r, this.l0, ab3Var, this.v0);
        this.x1 = accVar2;
        accVar2.b1 = true;
        accVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, eff.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qtb qtbVar = new qtb(this, activity, ab3Var, this.v0);
        this.h1 = qtbVar;
        qtbVar.setVisibility(8);
        this.p0.addView(this.h1, eff.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(uo6.M0(2131754874, null));
        jt4 jt4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        jt4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        jt4 jt4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jt4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(d7c.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new etb(this, (byte) 3));
        this.m0.addView(this.r0, eff.e(56, 56, 51));
        this.s.a(this.r0);
        tja tjaVar = new tja(activity, i);
        this.s0 = tjaVar;
        tjaVar.a(false, false);
        this.s0.setOnClickListener(new t59(this, activity, (byte) 29));
        this.m0.addView(this.s0, eff.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        q4b q4bVar = new q4b(activity);
        this.t0 = q4bVar;
        q4bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cn.o());
        this.t0.l(uo6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(cn.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cn.M(144.0f));
        this.m0.addView(this.t0, eff.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, eff.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ftb ftbVar = new ftb(this, (byte) 8);
        tub tubVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = ftbVar;
        imageView2.a = i;
        imageView2.b = tubVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(d7c.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vk3(imageView2, (byte) 6));
        imageView2.f = new rm2(cn.M(18.0f), cn.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        ss5 ss5Var = new ss5(activity, 1);
        ss5Var.p(1.0f, -71.0f);
        ss5Var.d = 2000L;
        ss5Var.b0 = false;
        ss5Var.L.r(true, false);
        this.o1 = ss5Var;
        ss5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.o1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        yi9 yi9Var = this.k1;
        crb crbVar = this.O1;
        if (crbVar != null && crbVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        yi9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(d7c.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new etb(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        cb1 cb1Var = new cb1(activity);
        this.n1 = cb1Var;
        cb1Var.setBackground(d7c.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new etb(this, (byte) 5));
        this.n0.addView(this.n1, eff.r(46, 56, 53));
        this.n0.addView(this.k1, eff.r(46, 56, 53));
        this.n0.addView(this.i1, eff.e(46, 56, 53));
        ddc ddcVar = new ddc(activity);
        this.I0 = ddcVar;
        ddcVar.setBackground(d7c.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new etb(this, (byte) 6));
        this.I0.setOnLongClickListener(new av(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, eff.e(56, 56, 53));
        edc edcVar = new edc(activity);
        this.J0 = edcVar;
        edcVar.setContentDescription(uo6.M0(2131754882, null));
        this.J0.setOnClickListener(new etb(this, (byte) 7));
        boolean g0 = uy3.g0(activity);
        edc edcVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        edcVar2.setVisibility(i4);
        edc edcVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        edcVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, eff.e(56, 56, 53));
        ?? ddcVar2 = new ddc(activity);
        this.K0 = ddcVar2;
        ddcVar2.setContentDescription(uo6.M0(2131754891, null));
        this.K0.setBackground(d7c.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (pp2) pp2.a().get(6);
        }
        this.K0.setOnClickListener(new etb(this, (byte) 8));
        this.K0.a(new qp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, eff.e(56, 56, 53));
        ddc ddcVar3 = new ddc(activity);
        this.L0 = ddcVar3;
        ddcVar3.setContentDescription(uo6.M0(2131754890, null));
        this.L0.setBackground(d7c.d0(553648127, 1, -1));
        this.L0.a(new qp2(new pp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new etb(this, (byte) 9));
        this.s.a(this.L0);
        this.m0.addView(this.L0, eff.e(56, 56, 53));
        tp2 tp2Var = new tp2(activity, this.s);
        this.M0 = tp2Var;
        tp2Var.a.B0(6);
        this.M0.setSelected((pp2) null);
        this.M0.setOnLayoutClick(new ftb(this, (byte) 9));
        this.m0.addView(this.M0, eff.e(-1, 56, 53));
        ss5 ss5Var2 = new ss5(activity, 1);
        ss5Var2.p(1.0f, -20.0f);
        ss5Var2.d = 5000L;
        ss5Var2.j(true);
        ss5Var2.v(uo6.M0(2131744166, null));
        ss5Var2.u0 = new ebb((byte) 5);
        this.p1 = ss5Var2;
        ss5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.p1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ss5 ss5Var3 = new ss5(activity, 2);
        ss5Var3.p(0.0f, 28.0f);
        ss5Var3.d = 5000L;
        ss5Var3.r(true);
        this.q1 = ss5Var3;
        this.m0.addView(ss5Var3, eff.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ss5 ss5Var4 = new ss5(activity, 1);
        ss5Var4.p(1.0f, -20.0f);
        ss5Var4.d = 5000L;
        ss5Var4.v(uo6.M0(2131744154, null));
        this.r1 = ss5Var4;
        ss5Var4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.r1, eff.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new io((View) view2, 0L, 250L, k93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jp jpVar = new jp(false, true, true);
        view2.c = jpVar;
        jpVar.n(0.3f, 250L, k93Var);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(view2);
        jpVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, eff.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        nm9 nm9Var = new nm9(activity);
        this.S0 = nm9Var;
        nm9Var.setDelegate(utbVar);
        nm9 nm9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        nm9Var2.r0 = -1.0f;
        nm9Var2.s0 = z;
        nm9Var2.invalidate();
        this.o0.addView(this.S0, eff.e(-1, 100, 87));
        this.s.a(this.S0);
        nm9 nm9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        nm9Var3.e(true, f2);
        d81 d81Var = new d81(ab3Var, activity, true);
        this.T0 = d81Var;
        d81Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(uo6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, eff.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new etb(this, (byte) 10));
        ss5 ss5Var5 = new ss5(activity, 3);
        ss5Var5.r(true);
        ss5Var5.v(uo6.M0(2131744164, null));
        ss5Var5.h = cn.M(320.0f);
        ss5Var5.d = 5000L;
        ss5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ss5Var5;
        this.o0.addView(ss5Var5, eff.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        lqd lqdVar = new lqd(activity);
        this.Z0 = lqdVar;
        lqdVar.Q = false;
        lqdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, eff.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ktb(this, (byte) 8));
        lqd lqdVar2 = this.Z0;
        this.X1 = 0.0f;
        lqdVar2.b(false, 0.0f);
        hba hbaVar = new hba(activity, i, new dtb(this, (byte) 21));
        this.H0 = hbaVar;
        hbaVar.c = new ftb(this, (byte) 10);
        this.o0.addView(hbaVar, eff.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rtb rtbVar = new rtb(this, activity);
        this.U0 = rtbVar;
        rtbVar.setOnSwitchModeListener(new ftb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new ftb(this, (byte) 12));
        this.q0.addView(this.U0, eff.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(uo6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(d7c.d0(553648127, 1, -1));
        this.q0.addView(this.V0, eff.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new etb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(uo6.M0(2131748429, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(d7c.d0(553648127, 1, -1));
        this.q0.addView(this.W0, eff.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new etb(this, (byte) 12));
        os5 os5Var = new os5(activity);
        this.X0 = os5Var;
        this.q0.addView(os5Var, eff.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        os5 os5Var2 = new os5(activity);
        this.Y0 = os5Var2;
        os5Var2.a.t(uo6.M0(2131744153, null), false, true);
        os5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, eff.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        d81 d81Var2 = new d81(ab3Var, activity, true);
        d81Var2.setRoundRadius(24);
        this.y1 = d81Var2;
        d81Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(uo6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new etb(this, (byte) 13));
        this.q0.addView(this.y1, eff.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, eff.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, uo6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, uo6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, uo6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, uo6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, uo6.M0(2131754806, null));
        String M0 = uo6.M0(2131745196, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        m29 m29Var = new m29(frameLayout5, activity, M0, true);
        frameLayout5.c = m29Var;
        m29Var.setContentDescription(uo6.M0(2131745196, null));
        frameLayout5.addView(frameLayout5.c, eff.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new ftb(this, (byte) 13));
        this.q0.addView(this.f1, eff.e(-1, 52, 23));
        hpc hpcVar = new hpc(activity);
        this.t1 = hpcVar;
        hpcVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, eff.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o29 o29Var = new o29(activity, i, ab3Var);
        this.s1 = o29Var;
        this.l0.addView(o29Var, eff.e(-1, -1, 119));
        m0(false);
    }

    public static uub D(Activity activity, int i) {
        uub uubVar = K2;
        if (uubVar != null && (uubVar.b != activity || uubVar.c != i)) {
            uubVar.p(false);
            uubVar = null;
            K2 = null;
        }
        if (uubVar == null) {
            uub uubVar2 = new uub(activity, i);
            K2 = uubVar2;
            return uubVar2;
        }
        return uubVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y50.e(context, 2131232804);
        int M = cn.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dub(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        uub uubVar = K2;
        if (uubVar != null) {
            uubVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        crb crbVar = this.O1;
        if (crbVar != null) {
            return crbVar.r();
        }
        return 1;
    }

    public final String B() {
        ztb ztbVar = this.F0;
        if (ztbVar != null && ztbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final qx3 C() {
        if (this.R0 == null) {
            qx3 qx3Var = new qx3(this.b);
            this.R0 = qx3Var;
            this.o0.addView(qx3Var, eff.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        ztb ztbVar = this.F0;
        if (ztbVar != null && ztbVar.getCameraSession() != null) {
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
            vi9 vi9Var = new vi9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
            this.l1 = vi9Var;
            vi9Var.h = true;
            crb crbVar = this.O1;
            if (crbVar != null && crbVar.y0) {
                vi9Var.I(35);
                this.l1.L(36);
            } else {
                vi9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = d7c.u0(d7c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(d7c.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new etb(this, (byte) 0));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, eff.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        ytb ytbVar = this.z1;
        if (ytbVar == null) {
            return;
        }
        this.z2 = null;
        ytbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-cn.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(cn.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-cn.M(32.0f));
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
        n35 n35Var;
        if (!this.a0 && (n35Var = this.Q0) != null) {
            if (n35Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (cn.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            epb epbVar = this.k2;
            if (epbVar != null) {
                cn.r(epbVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new epb(this, runnable, (byte) 18);
            jub jubVar = this.b1;
            jubVar.setAlpha(0.0f);
            jubVar.setVisibility(0);
            jubVar.n(this.O1, this.k2, j);
            jubVar.q(this.O1, false);
            cn.h3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.L():boolean");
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
        nm9 nm9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            nm9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        kub kubVar = this.g1;
        irb irbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            irbVar.setVisibility(i8);
            kubVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        c2d c2dVar = this.e1;
        jub jubVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            irbVar.setVisibility(i5);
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
            jubVar.setVisibility(i6);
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
            hpc hpcVar = this.t1;
            hpcVar.setAlpha(0.0f);
            hpcVar.setVisibility(8);
            c2dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        vo8 vo8Var = this.G1;
        if (i2 == 1) {
            crb crbVar = this.O1;
            if (crbVar == null || !crbVar.n) {
                t();
                G();
            }
            if (vo8Var != null) {
                vo8Var.setAllowTouch(false);
            }
            jubVar.x(2, false);
            jubVar.x(3, false);
            jubVar.x(4, false);
            jubVar.x(5, false);
            jubVar.x(7, false);
            crb crbVar2 = this.O1;
            j = 0;
            if (crbVar2 != null && crbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            c2dVar.setVisibility(i4);
            irbVar.setAlpha(1.0f);
            irbVar.setTranslationY(0.0f);
            crb crbVar3 = this.O1;
            if (crbVar3 == null || crbVar3.J0 == 0) {
                i9 = 0;
            }
            kubVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            qx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            hg3 hg3Var = C.h;
            if (hg3Var != null) {
                cn.r(hg3Var);
            }
            hg3 hg3Var2 = new hg3(C, (byte) 22);
            C.h = hg3Var2;
            cn.h3(hg3Var2, 3500L);
            nm9Var.h();
        }
        this.Z1 = false;
        if (vo8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            vo8Var.setAllowTouch(z2);
        }
        if (kubVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            kubVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            i57.e0(i10).E(0);
            i57.e0(i10).Z0(false, true, false, 0);
            i57.e0(i10).Z0(false, true, false, 2);
            uob S1 = cq7.w1(i10).S1();
            if (S1.Q == j) {
                S1.R();
            }
            cq7.w1(i10).S1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            hub hubVar = this.l0;
            hubVar.setAlpha(1.0f);
            hubVar.setTranslationX(0.0f);
            hubVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        dtb dtbVar = this.B2;
        if (dtbVar != null) {
            dtbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        crb crbVar = this.O1;
        if (crbVar != null) {
            if (crbVar.n) {
                t();
                G();
                r();
            } else if (crbVar.u) {
                if (crbVar.K) {
                    this.b1.t(crbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        dr9 dr9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new dtb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        kub kubVar = this.g1;
        if (kubVar != null) {
            kubVar.f.v();
        }
        nm9 nm9Var = this.S0;
        if (nm9Var != null) {
            nm9Var.h();
        }
        o29 o29Var = this.s1;
        if (o29Var != null) {
            uob S1 = cq7.w1(o29Var.a).S1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) S1.i.f(yuc.h(S1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            o29Var.b = S1.b.m() + i + 1;
            o29Var.c.invalidate();
        }
        ytb ytbVar = this.z1;
        if (ytbVar != null && (dr9Var = ytbVar.s0.d) != null) {
            dr9Var.postRunnable(dr9Var.x);
        }
        jub jubVar = this.b1;
        if (jubVar != null) {
            jubVar.x(0, false);
        }
        vx3 vx3Var = cq7.w1(this.c).S1().w;
        if (!vx3Var.c && !vx3Var.d) {
            vx3Var.d = true;
            rx3 rx3Var = new rx3(vx3Var, (byte) 1);
            qs7 a0 = qs7.a0(vx3Var.a);
            a0.a.b(new jn7((Object) a0, false, (Object) rx3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        ytb ytbVar;
        fub fubVar;
        gub gubVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ytb ytbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (ytbVar2 = this.z1) != null) {
            ytbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ytbVar = this.z1) != null) {
            ytbVar.H0.setLayerType(0, null);
        }
        vo8 vo8Var = this.G1;
        if (vo8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            vo8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            fub fubVar2 = this.v1;
            if (fubVar2 != null) {
                fubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (fubVar = this.v1) != null) {
            fubVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            fub fubVar3 = this.v1;
            fubVar3.y = null;
            i83 i83Var = fubVar3.f;
            i83Var.P = null;
            i83Var.d = null;
            i83Var.N = false;
            fubVar3.d.setVisibility(8);
            fubVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            gub gubVar2 = this.w1;
            if (gubVar2 != null) {
                gubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (gubVar = this.w1) != null) {
            gubVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            gub gubVar3 = this.w1;
            gubVar3.b = null;
            i83 i83Var2 = gubVar3.h;
            i83Var2.P = null;
            i83Var2.d = null;
            i83Var2.N = false;
            gubVar3.e.setVisibility(8);
            gubVar3.setVisibility(8);
        }
    }

    public final void R(oub oubVar) {
        zz n;
        tub tubVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (cq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tubVar = this.n) != null && tubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, tubVar, layoutParams);
            windowManager.addView(tubVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = cq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (oubVar != null) {
            this.J = oubVar;
            this.N = oubVar.a;
            rectF.set(oubVar.c);
            this.K = oubVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        e(1.0f, true, new dtb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(nub nubVar, crb crbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (cq7.w1(i2).B2()) {
            i5.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = crbVar;
        this.S1 = crbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (nubVar != null) {
            this.J = nubVar;
            this.N = nubVar.a;
            rectF.set(nubVar.c);
            this.K = nubVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        crb crbVar2 = this.O1;
        if (crbVar2 != null) {
            this.g1.setText(crbVar2.C0);
        }
        K(new dtb(this, (byte) 2), j);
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
        d76 d76Var;
        jub jubVar = this.b1;
        if (jubVar != null) {
            jubVar.x(4, true);
        }
        kub kubVar = this.g1;
        if (kubVar != null && (d76Var = kubVar.Y0) != null) {
            d76Var.v();
            kubVar.Y0 = null;
        }
        a19 a19Var = new a19((e) new aub(this, (byte) 1), 14, false);
        a19Var.setOnDismissListener(new ntb(this, (byte) 1));
        a19Var.show();
    }

    public final void U(nub nubVar, crb crbVar) {
        int i;
        boolean z;
        int i2;
        zz n;
        tub tubVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (cq7.w1(i3).B2()) {
            i5.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tubVar = this.n) != null && tubVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, tubVar, layoutParams);
            windowManager.addView(tubVar, layoutParams);
            g0();
        }
        this.O1 = crbVar;
        atb.a(i3, crbVar);
        crb crbVar2 = this.O1;
        if (crbVar2 != null && crbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (crbVar2 != null && crbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = cq7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (nubVar != null) {
            this.J = nubVar;
            this.N = nubVar.a;
            rectF.set(nubVar.c);
            this.K = nubVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        mub mubVar = this.r;
        mubVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        mubVar.setTranslationX(0.0f);
        mubVar.setTranslationY(0.0f);
        mubVar.b(0.0f);
        mubVar.setScaleX(1.0f);
        mubVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        crb crbVar3 = this.O1;
        if (crbVar3 != null) {
            this.g1.setText(crbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dtb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        fr9 fr9Var = this.A1;
        if (fr9Var != null) {
            fr9Var.bringToFront();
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
        hpc hpcVar = this.t1;
        if (hpcVar != null) {
            hpcVar.bringToFront();
        }
        vo8 vo8Var = this.G1;
        if (vo8Var != null) {
            vo8Var.bringToFront();
        }
        mo8 mo8Var = this.I1;
        if (mo8Var != null) {
            mo8Var.bringToFront();
        }
        oo8 oo8Var = this.J1;
        if (oo8Var != null) {
            oo8Var.bringToFront();
        }
        o29 o29Var = this.s1;
        if (o29Var != null) {
            o29Var.bringToFront();
        }
        ze1 ze1Var = this.u1;
        if (ze1Var != null) {
            ze1Var.bringToFront();
        }
    }

    public final void W(crb crbVar, boolean z) {
        File file;
        View view;
        float f;
        crb crbVar2;
        boolean z2;
        int i;
        if (crbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = crbVar.O0;
            } else {
                file = crbVar.N0;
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
            cn.n0 = true;
            view.draw(canvas);
            cn.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            xyc textureView = this.b1.getTextureView();
            if (crbVar.K && !crbVar.u && textureView != null) {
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
            File file2 = crbVar.Q0;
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
                    rk4.g(e, true);
                }
            }
            File file3 = crbVar.P0;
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
                    rk4.g(e2, true);
                }
            }
            ytb ytbVar = this.z1;
            if (ytbVar != null && ytbVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                ytb ytbVar2 = this.z1;
                ytbVar2.m0 = true;
                tc8 tc8Var = ytbVar2.v0;
                tc8Var.a = true;
                tc8Var.draw(canvas);
                ytb ytbVar3 = this.z1;
                ytbVar3.v0.a = false;
                ytbVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = crb.w(this.c, "jpg");
            if (z) {
                crbVar2 = crbVar;
                z2 = z;
                Utilities.g.b(new bo7(this, createBitmap, z2, w, crbVar2, (byte) 23));
            } else {
                crbVar2 = crbVar;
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
                    rk4.g(e3, true);
                }
            }
            if (!z2) {
                crbVar2.N0 = w;
            }
            crbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        zz n;
        int size;
        char c;
        View[] viewPages;
        int i;
        fsc[] fscVarArr;
        ysb ysbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (ysbVar != null) {
            ysbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        sz0 sz0Var = sz0.APP_ERROR;
        if (z) {
            ax3 ax3Var = this.i1;
            ax3Var.getClass();
            ax3Var.c(uo6.N0("VideoConvertFail"));
            sz0Var.a();
            m29 m29Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cn.E3(i2, m29Var, null);
            return;
        }
        kub kubVar = this.g1;
        if (kubVar != null && kubVar.o()) {
            sz0Var.a();
            kp kpVar = kubVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            cn.E3(i3, kpVar, null);
            kubVar.e();
            return;
        }
        crb crbVar = this.O1;
        int i4 = this.c;
        if ((crbVar == null || (!crbVar.g && crbVar.J0 == 0)) && (n = cq7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = cq7.w1(i4).r5();
        ab3 ab3Var = this.a;
        char c2 = 1;
        if (kubVar != null && !this.O1.D0) {
            CharSequence text = kubVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((w5c[]) spannable.getSpans(0, text.length(), w5c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b61(this.n, ab3Var).Q(2131624361, 36, cn.R2(uo6.M0(2131744031, null), d7c.Rc, 0, new otb(this, (byte) 2), ab3Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    cn.E3(i5, kubVar, null);
                    return;
                }
            }
        }
        crb crbVar2 = this.O1;
        if (!crbVar2.g && crbVar2.J0 == 0) {
            if (this.R != 0) {
                crbVar2.v0 = cq7.w1(i4).n1(this.R);
            }
            jub jubVar = this.b1;
            jubVar.x(3, true);
            ysb ysbVar2 = new ysb(this.b, this.O1.I0, ab3Var);
            ysbVar2.N0(this.O1.E0);
            ysbVar2.M0(this.O1.v0);
            ysbVar2.y1 = this.Q;
            ysbVar2.N1 = new ftb(this, (byte) 15);
            ysbVar2.A0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            ysbVar2.J0(size);
            ysbVar2.H0(false);
            CharSequence text2 = kubVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (fsc fscVar : (fsc[]) ((Spanned) text2).getSpans(0, text2.length(), fsc.class)) {
                    if (fscVar != null) {
                        try {
                            TLRPC.User b2 = cq7.w1(i4).b2(Long.valueOf(Long.parseLong(fscVar.getURL())));
                            if (b2 != null && !lvc.D(b2) && lvc.p(b2) != null && !arrayList2.contains(b2)) {
                                arrayList2.add(lvc.p(b2));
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
                            TLObject g2 = cq7.w1(i4).g2(charSequence);
                            if (g2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) g2;
                                if (!user.bot && !lvc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !lvc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject g22 = cq7.w1(i8).g2(charSequence2);
                    if (g22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) g22;
                        if (!user2.bot && !lvc.D(user2) && user2.id != 777000 && !lvc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            ysbVar2.L1 = arrayList2;
            ysbVar2.P1 = new ftb(this, (byte) 16);
            ysbVar2.Q1 = new ftb(this, (byte) 17);
            ysbVar2.M1 = new ktb(this, (byte) 11);
            this.u0 = ysbVar2;
            crb crbVar3 = this.O1;
            if (crbVar3.K) {
                if (jubVar != null && !crbVar3.f0 && this.j0 != 2) {
                    crbVar3.e0 = jubVar.getCurrentPosition();
                    cxc ftbVar = new ftb(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = jubVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    jubVar.g(ftbVar, viewArr);
                }
                ysb ysbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                dtb dtbVar = new dtb(this, (byte) 28);
                if (bitmap != null) {
                    ysbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                ysbVar3.U1 = bitmapDrawable;
                ysbVar3.V1 = dtbVar;
                eu1 eu1Var = ysbVar3.k1;
                if (eu1Var != null) {
                    for (View view3 : eu1Var.getViewPages()) {
                        if (view3 instanceof ssb) {
                            ssb ssbVar = (ssb) view3;
                            ssbVar.h(false);
                            ssbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new ntb(this, (byte) 0));
            this.u0.show();
            return;
        }
        crbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(pub pubVar) {
        int i = 0;
        RectF rectF = this.L;
        if (pubVar != null) {
            this.J = pubVar;
            this.N = pubVar.a;
            rectF.set(pubVar.c);
            this.K = pubVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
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
                    qr2 qr2Var = new qr2(new ColorDrawable(-14540254), mutate);
                    int M = cn.M(64.0f);
                    int M2 = cn.M(64.0f);
                    qr2Var.e = M;
                    qr2Var.f = M2;
                    this.E0.setCameraThumb(qr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = d7c.F5;
                        alertDialog$Builder.l(2131624137, 72, d7c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = cn.W2(uo6.M0(2131746873, null));
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = W2;
                        alertDialog$Builder.j(uo6.M0(2131746865, null), new ktb(this, (byte) 5));
                        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
                        efVar.show();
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
                    CameraController.getInstance().initCamera(new dtb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = v35.a().c;
        ptb ptbVar = this.D2;
        if (!arrayList.contains(ptbVar)) {
            arrayList.add(ptbVar);
        }
        int i = this.c;
        v28.f(i).a(this, v28.H5);
        v28.f(i).a(this, v28.e3);
    }

    public final void b0(Runnable runnable) {
        ztb ztbVar = this.F0;
        if (ztbVar != null && ztbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new gob(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 6));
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
        mub mubVar = this.r;
        float f = mubVar.a;
        float f2 = mubVar.b;
        mubVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new i12(this, f, f2, (byte) 8));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(k93.h);
        this.n2.addListener(new wtb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new xtb(this, (byte) 1)).setListener(new qy(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(k93.h).start();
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
        qx3 qx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            n35 n35Var = this.Q0;
            if (n35Var == null) {
                if (z) {
                    s(false);
                }
                n35Var = this.Q0;
                if (n35Var == null) {
                    return;
                }
            }
            if (n35Var.b0) {
                this.u2 = new gtb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            h8b h8bVar = this.s2;
            if (h8bVar != null) {
                h8bVar.d();
                this.s2 = null;
            }
            n35 n35Var2 = this.Q0;
            if (n35Var2 == null) {
                if (z) {
                    s(false);
                }
                n35Var2 = this.Q0;
                if (n35Var2 == null) {
                    return;
                }
            }
            n35Var2.O = false;
            if (z && (qx3Var = this.R0) != null) {
                qx3Var.a(false);
            }
            int i2 = 4;
            mub mubVar = this.r;
            if (mubVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                mubVar.setImportantForAccessibility(i);
            }
            n35 n35Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            n35Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            tub tubVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (tubVar.getHeight() - this.Q0.h()) + (cn.n * 2.5f);
            }
            tubVar.getHeight();
            n35 n35Var4 = this.Q0;
            n35Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                h8b h8bVar2 = new h8b(n35Var4, h8b.p, height);
                this.s2 = h8bVar2;
                h8bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new o52(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new ltb(this, (byte) 0));
                this.r2.addListener(new wtb(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(k93.h);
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
            rk4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        mub mubVar = this.r;
        if (z) {
            this.T.d();
            v28.e().k(v28.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new ltb(this, (byte) 5));
            this.I.addListener(new it4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(k93.h);
            } else if (f <= 0.0f && mubVar.a >= cn.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(k93.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(k93.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new kg4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        mubVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        ddc ddcVar = this.I0;
        ddcVar.clearAnimation();
        ztb ztbVar = this.F0;
        if ((ztbVar != null && ztbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(ddcVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    ddcVar.setContentDescription(uo6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            ddcVar.setContentDescription(uo6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                ddcVar.setContentDescription(uo6.M0(2131754909, null));
                i = 2131231766;
            }
            ddcVar.setContentDescription(uo6.M0(2131754910, null));
            i = 2131231765;
        }
        if (ddcVar.n != i) {
            ddcVar.n = i;
            ValueAnimator valueAnimator = ddcVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ddcVar.r = null;
            }
            ddcVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(ddcVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        tp2 tp2Var;
        if (z) {
            ss5 ss5Var = this.p1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            ss5 ss5Var2 = this.q1;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
            }
            ss5 ss5Var3 = this.o1;
            if (ss5Var3 != null) {
                ss5Var3.f(true);
            }
            ss5 ss5Var4 = this.a1;
            if (ss5Var4 != null) {
                ss5Var4.f(true);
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
        if (z && (tp2Var = this.M0) != null && tp2Var.e) {
            tp2Var.a(false, z2);
        }
        m0(z2);
        rtb rtbVar = this.U0;
        os5 os5Var = this.Y0;
        os5 os5Var2 = this.X0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(os5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(os5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(os5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = cn.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(os5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rtbVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = cn.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(rtbVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(k93.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        os5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = cn.M(16.0f);
        }
        os5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        os5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(16.0f);
        }
        os5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        rtbVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = cn.M(16.0f);
        }
        rtbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        vi9 vi9Var = this.j1;
        if (vi9Var == null) {
            vi9 vi9Var2 = new vi9(2131624107, cn.M(28.0f), cn.M(28.0f), true, null);
            this.j1 = vi9Var2;
            vi9Var2.J *= 1.5f;
            vi9Var = vi9Var2;
        }
        this.k1.setAnimation(vi9Var);
        vi9 vi9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            vi9Var3.J(i, false, false);
        } else if (z) {
            if (vi9Var3.e0 > 20) {
                vi9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = vi9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                vi9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        crb crbVar;
        Runnable runnable2;
        jub jubVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        xo8 xo8Var = this.F1;
        if (xo8Var != null && (crbVar = this.O1) != null) {
            crbVar.j |= xo8Var.a();
            crb crbVar2 = this.O1;
            xo8 xo8Var2 = this.F1;
            File file = crbVar2.Z0;
            if (file != null) {
                file.delete();
                crbVar2.Z0 = null;
            }
            n17 savedFilterState = xo8Var2.getSavedFilterState();
            crbVar2.a1 = savedFilterState;
            if (!crbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = xo8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = crbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, crbVar2.k0 / 2.0f, crbVar2.l0 / 2.0f);
                        matrix.postRotate(-crbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        crbVar2.n0.preScale(crbVar2.k0 / createBitmap.getWidth(), crbVar2.l0 / createBitmap.getHeight());
                        crbVar2.k0 = createBitmap.getWidth();
                        crbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = crbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            crbVar2.Z0.delete();
                        }
                        String k = crb.k(crbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = crbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        crbVar2.Z0 = crb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(crbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new fp7(crbVar2, createBitmap, z, runnable2, (byte) 17));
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
                crb crbVar3 = this.O1;
                if (!crbVar3.K && (jubVar = this.b1) != null) {
                    jubVar.set(crbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            hub hubVar = this.l0;
            if (hubVar.getMeasuredWidth() > 0 && hubVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, hubVar.getMeasuredWidth() / 2.0f, hubVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(hubVar.getMeasuredWidth() / hubVar.getMeasuredHeight(), hubVar.getMeasuredHeight() / hubVar.getMeasuredWidth(), hubVar.getMeasuredWidth() / 2.0f, hubVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / hubVar.getMeasuredWidth()) * this.O1.k0, (1.0f / hubVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(hubVar.getMeasuredWidth() / this.O1.i0, hubVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(zz zzVar, boolean z) {
        if (this.E2) {
            return;
        }
        ph6 ph6Var = new ph6(zzVar.b(), this.c, null, this.b, new aub(this, (byte) 0));
        ph6Var.R1 = A();
        ph6Var.setOnDismissListener(new mz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        ph6Var.show();
    }

    public final void i() {
        ql8 ql8Var;
        if (this.N) {
            hub hubVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(hubVar.getLeft(), hubVar.getTop(), hubVar.getMeasuredWidth(), hubVar.getMeasuredHeight());
            mub mubVar = this.r;
            rectF.offset(mubVar.getX(), mubVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cn.Z1(f, rectF2, rectF, rectF3);
            hubVar.setAlpha(this.M);
            hubVar.setTranslationX((rectF3.left - hubVar.getLeft()) - mubVar.getX());
            hubVar.setTranslationY((rectF3.top - hubVar.getTop()) - mubVar.getY());
            pub pubVar = this.J;
            if (pubVar != null && (ql8Var = pubVar.f) != null) {
                ql8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            hubVar.setScaleX(rectF3.width() / hubVar.getMeasuredWidth());
            hubVar.setScaleY(rectF3.height() / hubVar.getMeasuredHeight());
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
            l2d l2dVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = l2dVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(k93.h).withEndAction(new gtb(this, z, (byte) 2)).start();
                return;
            }
            l2dVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        lqd lqdVar = this.Z0;
        if (lqdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cn.r(runnable);
            }
            otb otbVar = new otb(this, (byte) 0);
            this.i2 = otbVar;
            cn.h3(otbVar, 2000L);
        } else if (lqdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            lqdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                lqdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(lqdVar, property, f));
            this.j2.addListener(new kta((byte) 4, this, z));
            this.j2.start();
            if (z) {
                otb otbVar2 = new otb(this, (byte) 1);
                this.i2 = otbVar2;
                cn.h3(otbVar2, 2000L);
            }
        }
    }

    public final void k() {
        crb crbVar;
        boolean z;
        if (this.z1 != null && (crbVar = this.O1) != null && crbVar.u) {
            File file = crbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                crbVar = this.O1;
                crbVar.W0 = null;
            }
            crbVar.W0 = crb.w(this.c, "webp");
            ytb ytbVar = this.z1;
            crb crbVar2 = this.O1;
            ArrayList arrayList = crbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = ytbVar.k0(arrayList, false, false, true, z, crbVar2);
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
                rk4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    rk4.g(e3, true);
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
        ysb ysbVar = this.u0;
        if (ysbVar != null) {
            ysbVar.dismiss();
            this.u0 = null;
        }
        ysb ysbVar2 = new ysb(this.b, 86400, this.a);
        ysbVar2.L0();
        ysbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            if (this.R != 0) {
                inputPeer = cq7.w1(this.c).n1(this.R);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        ysbVar2.M0(inputPeer);
        ysbVar2.y1 = this.Q;
        ysbVar2.N1 = new ftb(this, (byte) 19);
        ysbVar2.A0(false);
        ysbVar2.J0(1);
        ysbVar2.H0(false);
        ysbVar2.P1 = new ftb(this, (byte) 20);
        ysbVar2.M1 = new ktb(this, (byte) 12);
        this.u0 = ysbVar2;
        ysbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.l0(int, boolean, boolean):void");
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
        gf6 gf6Var = this.H;
        if (gf6Var != null) {
            gf6Var.b(!z);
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
        ztb ztbVar;
        byte b = this.j0;
        tp2 tp2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !tp2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        iub iubVar = this.E0;
        boolean i = iubVar.i();
        up2 up2Var = this.K0;
        up2Var.setSelected(i);
        if (tp2Var != null && tp2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !tp2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (ztbVar = this.F0) != null && ztbVar.a && !tp2Var.e && !iubVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !tp2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(up2Var, z6, z);
        c0(this.L0, tp2Var.e, z);
        if (iubVar.i()) {
            f = iubVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = tp2Var.e;
        ss5 ss5Var = this.r1;
        if (z9) {
            ss5Var.y();
        } else {
            ss5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        cn.T3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        cn.T3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = cq7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = cq7.g1().getFloat("frontflash_warmth", 0.9f);
            lt4 lt4Var = this.s;
            lt4Var.o = f;
            lt4Var.n = lt4.f(f);
            lt4Var.g();
            lt4Var.p = cq7.g1().getFloat("frontflash_intensity", 1.0f);
            lt4Var.i();
        }
    }

    public final void n0() {
        ddc ddcVar = this.L0;
        ddcVar.setTranslationX(-0.0f);
        float alpha = (ddcVar.getAlpha() * cn.M(46.0f)) + 0.0f;
        edc edcVar = this.J0;
        edcVar.setTranslationX(-alpha);
        float alpha2 = (edcVar.getAlpha() * cn.M(46.0f)) + alpha;
        up2 up2Var = this.K0;
        up2Var.setTranslationX(-alpha2);
        float alpha3 = (up2Var.getAlpha() * cn.M(46.0f)) + alpha2;
        ddc ddcVar2 = this.I0;
        ddcVar2.setTranslationX(-alpha3);
        float alpha4 = ddcVar2.getAlpha();
        jt4 jt4Var = this.r0;
        jt4Var.setTranslationX(0.0f);
        float alpha5 = jt4Var.getAlpha();
        float M = (alpha4 * cn.M(46.0f)) + alpha3 + cn.M(8.0f);
        hy hyVar = this.M0.a;
        hyVar.setPadding((int) ((alpha5 * cn.M(46.0f)) + 0.0f + cn.M(8.0f)), 0, (int) M, 0);
        hyVar.invalidate();
    }

    public final void o() {
        ztb ztbVar = this.F0;
        boolean z = false;
        if (ztbVar != null && ztbVar.getTextureView() != null) {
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
                    f += cn.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        vi9 vi9Var = this.l1;
        if (vi9Var != null) {
            int[] iArr = vi9Var.e;
            crb crbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (crbVar != null && crbVar.y0) {
                    i2 = iArr[0];
                }
                vi9Var.L(i2);
                vi9 vi9Var2 = this.l1;
                if (vi9Var2 != null) {
                    vi9Var2.start();
                    return;
                }
                return;
            }
            if (crbVar != null && crbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            vi9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ysb ysbVar = this.u0;
            if (ysbVar != null) {
                ysbVar.dismiss();
                this.u0 = null;
            }
            crb crbVar = this.O1;
            long j = 0;
            if (crbVar != null && !crbVar.h) {
                if ((this.w && crbVar.g) || crbVar.b != 0) {
                    crbVar.j = false;
                }
                crbVar.i(false);
            }
            this.O1 = null;
            zwc zwcVar = this.V;
            jub jubVar = this.b1;
            if (zwcVar != null && jubVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                a1d a1dVar = jubVar.H;
                if (a1dVar != null) {
                    a1dVar.f0();
                    jubVar.H.l0();
                    jubVar.H = null;
                }
                a1d a1dVar2 = jubVar.y;
                if (a1dVar2 != null) {
                    j = a1dVar2.S();
                    jubVar.y.f0();
                    jubVar.y.l0();
                    jubVar.y = null;
                }
                a1d a1dVar3 = jubVar.e;
                if (a1dVar3 != null) {
                    j = a1dVar3.S();
                    jubVar.e.f0();
                    jubVar.e.l0();
                    jubVar.e = null;
                }
                zwcVar.a(Long.valueOf(j), new gtb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (jubVar != null && !z) {
                jubVar.set(null);
            }
            e(0.0f, z, new dtb(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            v35.a().c(this.D2);
            int i = this.c;
            v28.f(i).n(this, v28.H5);
            v28.f(i).n(this, v28.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        dtb dtbVar = new dtb(this, (byte) 3);
        ytb ytbVar = this.z1;
        crb crbVar = this.O1;
        if (ytbVar != null && crbVar != null) {
            crbVar.f();
            boolean l0 = ytbVar.l0();
            boolean z = ytbVar.s0.getPainting().E;
            Utilities.g.b(new ona(this, ytbVar, crbVar.i0, crbVar.j0, crbVar, z, l0, dtbVar, (byte) 1));
            return;
        }
        dtbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new ztb(this, activity, cq7.g1().getBoolean("stories_camera", false));
            nm9 nm9Var = this.S0;
            float f = 0.0f;
            if (nm9Var != null) {
                nm9Var.k0 = 0.0f;
                nm9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new ktb(this, (byte) 0));
            edc edcVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(edcVar, z, true);
            up2 up2Var = this.K0;
            if (!this.F0.a) {
                f = cn.M(46.0f);
            }
            up2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (cq7.g1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                cq7.g1().edit().putInt("storyhint2", cq7.g1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!uy3.g0(this.F0.getContext()) || !cq7.g1().getBoolean("dualcam", uy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && cq7.g1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            jf1 jf1Var = this.G0;
            if (jf1Var == null) {
                jf1Var = new jf1(activity, new ftb(this, (byte) 4));
                this.G0 = jf1Var;
            }
            jf1Var.a(this.F0);
            hba hbaVar = this.H0;
            if (hbaVar != null) {
                iub iubVar = this.E0;
                Object blurRenderNode = iubVar.getBlurRenderNode();
                hbaVar.J = iubVar;
                hbaVar.K = blurRenderNode;
                hbaVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        ztb ztbVar;
        if ((this.T1 || this.U1) && (ztbVar = this.F0) != null && ztbVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        crb crbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (crbVar = this.O1) != null) {
            boolean z = crbVar.K;
            jub jubVar = this.b1;
            n17 n17Var = null;
            if (!z) {
                if (crbVar.Z0 == null) {
                    q = jubVar.getPhotoBitmap();
                } else {
                    ktb ktbVar = new ktb(this, (byte) 4);
                    Point point = cn.q;
                    q = crb.q(ktbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                xyc textureView = jubVar.getTextureView();
                int orientation = jubVar.getOrientation();
                crb crbVar2 = this.O1;
                if (crbVar2 != null) {
                    n17Var = crbVar2.a1;
                }
                xo8 xo8Var = new xo8(this.b, textureView, bitmap, null, orientation, n17Var, null, 0, false, false, this.v0, this.a);
                this.F1 = xo8Var;
                this.r.addView(xo8Var);
                vo8 vo8Var = this.G1;
                if (vo8Var != null) {
                    vo8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                jubVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                mo8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                hub hubVar = this.l0;
                if (blurControl != null) {
                    hubVar.addView(blurControl);
                }
                oo8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    hubVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new etb(this, (byte) 1));
                this.F1.getCancelTextView().setOnClickListener(new etb(this, (byte) 2));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(cn.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        n35 n35Var = this.Q0;
        iub iubVar = this.E0;
        if (n35Var != null) {
            if (iubVar != null && iubVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            n35 n35Var2 = this.Q0;
            if (z3 != n35Var2.T) {
                n35Var = n35Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (n35Var != null) {
            v();
        }
        b17 b17Var = this.q2;
        boolean z4 = !z;
        if (iubVar != null && iubVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        n35 n35Var3 = new n35(this, this.c, this.b, this.a, b17Var, z, z4, z2);
        this.Q0 = n35Var3;
        n35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(iubVar.i());
        this.Q0.setMaxCount(Math.min(10, pp2.b() - iubVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new dtb(this, (byte) 17));
        this.Q0.setOnSelectListener(new gt2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new uu6(this, (byte) 2));
        ai6 ai6Var = this.p2;
        if (ai6Var != null) {
            u52 u52Var = this.Q0.e;
            u52Var.B = ai6Var;
            u52Var.k0();
        }
        this.n.addView(this.Q0, eff.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uub.t():void");
    }

    public final void u(boolean z) {
        jf1 jf1Var = this.G0;
        if (jf1Var != null) {
            jf1Var.f = null;
            Utilities.e.a((ff9) jf1Var.h);
            this.G0 = null;
            iub iubVar = this.E0;
            if (iubVar != null) {
                iubVar.c.b(null);
            }
        }
        hba hbaVar = this.H0;
        if (hbaVar != null) {
            hbaVar.J = null;
            hbaVar.K = null;
            hbaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new dtb(this, (byte) 9));
                return;
            }
            b0(new dtb(this, (byte) 10));
            this.F0.destroy(true, null);
            cn.F2(this.F0);
            iub iubVar2 = this.E0;
            if (iubVar2 != null) {
                iubVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        n35 n35Var = this.Q0;
        if (n35Var == null) {
            return;
        }
        this.n.removeView(n35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        h8b h8bVar = this.s2;
        if (h8bVar != null) {
            h8bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        xo8 xo8Var = this.F1;
        if (xo8Var == null) {
            return;
        }
        xo8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        hub hubVar = this.l0;
        if (textureView != null) {
            hubVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        mo8 mo8Var = this.I1;
        if (mo8Var != null) {
            hubVar.removeView(mo8Var);
            this.I1 = null;
        }
        oo8 oo8Var = this.J1;
        if (oo8Var != null) {
            hubVar.removeView(oo8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        ytb ytbVar = this.z1;
        if (ytbVar != null) {
            ytbVar.v0.removeAllViews();
            ytb ytbVar2 = this.z1;
            if1 if1Var = ytbVar2.Q1;
            if (if1Var != null) {
                if1Var.b.e();
                jf1 jf1Var = if1Var.c;
                if (jf1Var != null) {
                    jf1Var.e();
                    if1Var.c = null;
                }
            }
            ytbVar2.s0.h();
            ytbVar2.v0.setVisibility(8);
            ytbVar2.u0.setVisibility(8);
            ytbVar2.i0.postRunnable(new sy6((byte) 11));
            nc8 nc8Var = ytbVar2.U1;
            if (nc8Var != null) {
                nc8Var.dismiss();
            }
            kr2 kr2Var = ytbVar2.z1;
            if (kr2Var != null) {
                kr2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            fr9 fr9Var = this.A1;
            hub hubVar = this.l0;
            if (fr9Var != null) {
                hubVar.removeView(fr9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                hubVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                hubVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                hubVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                hubVar.removeView(view4);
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
