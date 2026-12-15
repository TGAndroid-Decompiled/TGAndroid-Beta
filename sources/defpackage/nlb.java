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
public final class nlb implements kv7 {
    public static nlb H2;
    public mn2 A0;
    public View A1;
    public final ikb A2;
    public final blb B0;
    public View B1;
    public boolean B2;
    public skb C0;
    public oh8 C1;
    public boolean C2;
    public ud1 D0;
    public final mh8 D1;
    public boolean D2;
    public final r86 E;
    public final x2a E0;
    public TextureView E1;
    public xkb E2;
    public ValueAnimator F;
    public final o3c F0;
    public eh8 F1;
    public float F2;
    public ilb G;
    public final p3c G0;
    public gh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final o3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final tqc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public whb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public fy4 N0;
    public long N1;
    public long O;
    public st3 O0;
    public boolean O1;
    public boolean P;
    public final se9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final kkb R0;
    public boolean R1;
    public nmc S;
    public final ko4 S0;
    public boolean S1;
    public int T;
    public final ko4 T0;
    public boolean T1;
    public int U;
    public final om5 U0;
    public float U1;
    public int V;
    public final om5 V0;
    public int V1;
    public boolean W;
    public final hed W0;
    public boolean W1;
    public boolean X;
    public final sm5 X0;
    public boolean X1;
    public boolean Y;
    public final clb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final k2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final bv8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final dlb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final jkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ct3 f1;
    public Runnable f2;
    public byte g0;
    public ab9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final db9 h1;
    public efb h2;
    public final alb i0;
    public ab9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final sm5 l1;
    public boolean l2;
    public final bib m0;
    public final sm5 m1;
    public kb6 m2;
    public final mlb n;
    public final FrameLayout n0;
    public final sm5 n1;
    public gu6 n2;
    public final ko4 o0;
    public final sm5 o1;
    public ValueAnimator o2;
    public final dba p0;
    public final cv8 p1;
    public jza p2;
    public final sva q0;
    public final kfc q1;
    public Boolean q2;
    public final flb r;
    public rjb r0;
    public kd1 r1;
    public yjb r2;
    public final mo4 s;
    public final cn0 s0;
    public ykb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public zkb t1;
    public boolean t2;
    public final lz8 u0;
    public final k2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public rkb w1;
    public jlb w2;
    public long x;
    public String x0;
    public lj9 x1;
    public boolean x2;
    public elb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public wjb y2;
    public pjb z0;
    public View z1;
    public f33 z2;

    public nlb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        s83 s83Var = new s83();
        this.a = s83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new pjb();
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
        nkb nkbVar = new nkb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new my4() {
            @Override
            public final void a(jy4 jy4Var, int[] iArr) {
                se9 se9Var = nlb.this.P0;
                if (se9Var != null) {
                    se9Var.h();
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
        mlb mlbVar = new mlb(this, activity);
        this.n = mlbVar;
        ckb ckbVar = new ckb(this, (byte) 7);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(mlbVar, ckbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        mo4 mo4Var = new mo4(activity, windowManager, this.n, layoutParams);
        this.s = mo4Var;
        mo4Var.a(new vkb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        mlb mlbVar2 = this.n;
        flb flbVar = new flb(this, activity);
        this.r = flbVar;
        mlbVar2.addView(flbVar);
        flb flbVar2 = this.r;
        alb albVar = new alb(this, activity);
        this.i0 = albVar;
        flbVar2.addView(albVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new Object();
        flb flbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        flbVar3.addView(frameLayout);
        flb flbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        flbVar4.addView(frameLayout2);
        flb flbVar5 = this.r;
        bib bibVar = new bib((byte) 1, activity, this);
        this.m0 = bibVar;
        flbVar5.addView(bibVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        flb flbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        flbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        blb blbVar = new blb(this, activity, this.s0, this.r, s83Var);
        this.B0 = blbVar;
        mlb mlbVar3 = this.n;
        Objects.requireNonNull(mlbVar3);
        blbVar.setCancelGestures(new u8b(mlbVar3, (byte) 20));
        this.B0.setResetState(new wjb(this, (byte) 21));
        this.i0.addView(this.B0, x2f.e(-1, -1, 119));
        this.B0.setOnClickListener(new ekb(this, (byte) 13));
        alb albVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        albVar2.setBackgroundColor(i2);
        alb albVar3 = this.i0;
        sj sjVar = zrc.a;
        albVar3.setOutlineProvider(new xrc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        wjb wjbVar = new wjb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        f73 f73Var = f73.h;
        view.s = new gn((View) view, 0L, 350L, f73Var);
        view.J = new e38(view, (byte) 20);
        view.y = wjbVar;
        this.D1 = view;
        clb clbVar = new clb(this, activity, this.s0, this.t0);
        this.Y0 = clbVar;
        clbVar.setCollageView(this.B0);
        clb clbVar2 = this.Y0;
        clbVar2.w = new wjb(this, (byte) 23);
        clbVar2.setOnTapListener(new wjb(this, (byte) 24));
        this.Y0.setVisibility(8);
        clb clbVar3 = this.Y0;
        clbVar3.O = new wjb(this, (byte) 25);
        this.i0.addView(clbVar3, x2f.e(-1, -1, 119));
        this.i0.addView(this.D1, x2f.e(-1, -1, 119));
        mlb mlbVar4 = this.n;
        dlb dlbVar = new dlb(this, activity, mlbVar4, mlbVar4, this.r, s83Var, this.s0);
        this.d1 = dlbVar;
        dlbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new gja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new xjb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new xjb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new xjb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new xjb(this, (byte) 7));
        lz8 lz8Var = new lz8((byte) 13, activity, this);
        this.u0 = lz8Var;
        this.r.addView(lz8Var);
        k2c k2cVar = new k2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = k2cVar;
        k2cVar.setOnTimelineClick(new wjb(this, (byte) 17));
        this.a1.setOnHeightChange(new wjb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, x2f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kqc kqcVar = new kqc(activity);
        this.b1 = kqcVar;
        kqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, x2f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, x2f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, x2f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        k2c k2cVar2 = new k2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = k2cVar2;
        k2cVar2.Y0 = true;
        k2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, x2f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        jkb jkbVar = new jkb(this, activity, s83Var, this.s0);
        this.e1 = jkbVar;
        jkbVar.setVisibility(8);
        this.m0.addView(this.e1, x2f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(fi6.M0(2131754874, null));
        ko4 ko4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ko4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        ko4 ko4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ko4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(vxb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new ekb(this, (byte) 2));
        this.j0.addView(this.o0, x2f.e(56, 56, 51));
        this.s.a(this.o0);
        dba dbaVar = new dba(activity, i);
        this.p0 = dbaVar;
        dbaVar.a(false, false);
        this.p0.setOnClickListener(new gy8(this, activity, (byte) 29));
        this.j0.addView(this.p0, x2f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        sva svaVar = new sva(activity);
        this.q0 = svaVar;
        svaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(fi6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, x2f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, x2f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        xjb xjbVar = new xjb(this, (byte) 8);
        mlb mlbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = xjbVar;
        imageView2.a = i;
        imageView2.b = mlbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(vxb.c0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vh3(imageView2, (byte) 5));
        imageView2.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        sm5 sm5Var = new sm5(activity, 1);
        sm5Var.o(1.0f, -71.0f);
        sm5Var.d = 2000L;
        sm5Var.V = false;
        sm5Var.I.r(true, false);
        this.l1 = sm5Var;
        sm5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        db9 db9Var = this.h1;
        whb whbVar = this.L1;
        if (whbVar != null && whbVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        db9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(vxb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new ekb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(vxb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new ekb(this, (byte) 4));
        this.k0.addView(this.k1, x2f.r(46, 56, 53));
        this.k0.addView(this.h1, x2f.r(46, 56, 53));
        this.k0.addView(this.f1, x2f.e(46, 56, 53));
        o3c o3cVar = new o3c(activity);
        this.F0 = o3cVar;
        o3cVar.setBackground(vxb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new ekb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, x2f.e(56, 56, 53));
        p3c p3cVar = new p3c(activity);
        this.G0 = p3cVar;
        p3cVar.setContentDescription(fi6.M0(2131754882, null));
        this.G0.setOnClickListener(new ekb(this, (byte) 6));
        boolean g0 = yu3.g0(activity);
        p3c p3cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        p3cVar2.setVisibility(i4);
        p3c p3cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        p3cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, x2f.e(56, 56, 53));
        ?? o3cVar2 = new o3c(activity);
        this.H0 = o3cVar2;
        o3cVar2.setContentDescription(fi6.M0(2131754891, null));
        this.H0.setBackground(vxb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new ekb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, x2f.e(56, 56, 53));
        o3c o3cVar3 = new o3c(activity);
        this.I0 = o3cVar3;
        o3cVar3.setContentDescription(fi6.M0(2131754890, null));
        this.I0.setBackground(vxb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new ekb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, x2f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new xjb(this, (byte) 9));
        this.j0.addView(this.J0, x2f.e(-1, 56, 53));
        sm5 sm5Var2 = new sm5(activity, 1);
        sm5Var2.o(1.0f, -20.0f);
        sm5Var2.d = 5000L;
        sm5Var2.j(true);
        sm5Var2.u(fi6.M0(2131744273, null));
        sm5Var2.r0 = new dxa((byte) 6);
        this.m1 = sm5Var2;
        sm5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        sm5 sm5Var3 = new sm5(activity, 2);
        sm5Var3.o(0.0f, 28.0f);
        sm5Var3.d = 5000L;
        sm5Var3.q(true);
        this.n1 = sm5Var3;
        this.j0.addView(sm5Var3, x2f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        sm5 sm5Var4 = new sm5(activity, 1);
        sm5Var4.o(1.0f, -20.0f);
        sm5Var4.d = 5000L;
        sm5Var4.u(fi6.M0(2131744261, null));
        this.o1 = sm5Var4;
        sm5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, x2f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new gn((View) view2, 0L, 250L, f73Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        view2.c = ioVar;
        ioVar.n(0.3f, 250L, f73Var);
        ioVar.w(bm.M(13.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.setCallback(view2);
        ioVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, x2f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        se9 se9Var = new se9(activity);
        this.P0 = se9Var;
        se9Var.setDelegate(nkbVar);
        se9 se9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        se9Var2.o0 = -1.0f;
        se9Var2.p0 = z;
        se9Var2.invalidate();
        this.l0.addView(this.P0, x2f.e(-1, 100, 87));
        this.s.a(this.P0);
        se9 se9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        se9Var3.e(true, f2);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(fi6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, x2f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new ekb(this, (byte) 9));
        sm5 sm5Var5 = new sm5(activity, 3);
        sm5Var5.q(true);
        sm5Var5.u(fi6.M0(2131744271, null));
        sm5Var5.h = bm.M(320.0f);
        sm5Var5.d = 5000L;
        sm5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = sm5Var5;
        this.l0.addView(sm5Var5, x2f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        hed hedVar = new hed(activity);
        this.W0 = hedVar;
        hedVar.N = false;
        hedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, x2f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new ckb(this, (byte) 8));
        hed hedVar2 = this.W0;
        this.U1 = 0.0f;
        hedVar2.b(false, 0.0f);
        x2a x2aVar = new x2a(activity, i, new wjb(this, (byte) 20));
        this.E0 = x2aVar;
        x2aVar.c = new xjb(this, (byte) 10);
        this.l0.addView(x2aVar, x2f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        kkb kkbVar = new kkb(this, activity);
        this.R0 = kkbVar;
        kkbVar.setOnSwitchModeListener(new xjb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new xjb(this, (byte) 12));
        this.n0.addView(this.R0, x2f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(fi6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(vxb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, x2f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new ekb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(fi6.M0(2131748508, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(vxb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, x2f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new ekb(this, (byte) 11));
        om5 om5Var = new om5(activity);
        this.U0 = om5Var;
        this.n0.addView(om5Var, x2f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        om5 om5Var2 = new om5(activity);
        this.V0 = om5Var2;
        om5Var2.a.t(fi6.M0(2131744260, null), false, true);
        om5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, x2f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(fi6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new ekb(this, (byte) 12));
        this.n0.addView(this.v1, x2f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, x2f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, fi6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, fi6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, fi6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, fi6.M0(2131751658, null));
        frameLayout5.a(4, 2131232293, fi6.M0(2131754806, null));
        String M0 = fi6.M0(2131745274, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        av8 av8Var = new av8(frameLayout5, activity, M0, true);
        frameLayout5.c = av8Var;
        av8Var.setContentDescription(fi6.M0(2131745274, null));
        frameLayout5.addView(frameLayout5.c, x2f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new xjb(this, (byte) 13));
        this.n0.addView(this.c1, x2f.e(-1, 52, 23));
        kfc kfcVar = new kfc(activity);
        this.q1 = kfcVar;
        kfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, x2f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        cv8 cv8Var = new cv8(activity, i, s83Var);
        this.p1 = cv8Var;
        this.i0.addView(cv8Var, x2f.e(-1, -1, 119));
        m0(false);
    }

    public static nlb D(Activity activity, int i) {
        nlb nlbVar = H2;
        if (nlbVar != null && (nlbVar.b != activity || nlbVar.c != i)) {
            nlbVar.p(false);
            nlbVar = null;
            H2 = null;
        }
        if (nlbVar == null) {
            nlb nlbVar2 = new nlb(activity, i);
            H2 = nlbVar2;
            return nlbVar2;
        }
        return nlbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, 2131232799);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new wkb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        nlb nlbVar = H2;
        if (nlbVar != null) {
            nlbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        whb whbVar = this.L1;
        if (whbVar != null) {
            return whbVar.r();
        }
        return 1;
    }

    public final String B() {
        skb skbVar = this.C0;
        if (skbVar != null && skbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final st3 C() {
        if (this.O0 == null) {
            st3 st3Var = new st3(this.b);
            this.O0 = st3Var;
            this.l0.addView(st3Var, x2f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        skb skbVar = this.C0;
        if (skbVar != null && skbVar.getCameraSession() != null) {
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
            ab9 ab9Var = new ab9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = ab9Var;
            ab9Var.h = true;
            whb whbVar = this.L1;
            if (whbVar != null && whbVar.y0) {
                ab9Var.I(35);
                this.i1.L(36);
            } else {
                ab9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int u0 = vxb.u0(vxb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(vxb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new ekb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, x2f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        rkb rkbVar = this.w1;
        if (rkbVar == null) {
            return;
        }
        this.w2 = null;
        rkbVar.getTopLayout().setAlpha(0.0f);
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
        fy4 fy4Var;
        if (!this.X && (fy4Var = this.N0) != null) {
            if (fy4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            efb efbVar = this.h2;
            if (efbVar != null) {
                bm.r(efbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new efb(this, runnable, (byte) 26);
            clb clbVar = this.Y0;
            clbVar.setAlpha(0.0f);
            clbVar.setVisibility(0);
            clbVar.n(this.L1, this.h2, j);
            clbVar.q(this.L1, false);
            bm.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.L():boolean");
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
        se9 se9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            se9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        dlb dlbVar = this.d1;
        bib bibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            bibVar.setVisibility(i8);
            dlbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kqc kqcVar = this.b1;
        clb clbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            bibVar.setVisibility(i5);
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
            clbVar.setVisibility(i6);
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
            kfc kfcVar = this.q1;
            kfcVar.setAlpha(0.0f);
            kfcVar.setVisibility(8);
            kqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        mh8 mh8Var = this.D1;
        if (i2 == 1) {
            whb whbVar = this.L1;
            if (whbVar == null || !whbVar.n) {
                t();
                G();
            }
            if (mh8Var != null) {
                mh8Var.setAllowTouch(false);
            }
            clbVar.x(2, false);
            clbVar.x(3, false);
            clbVar.x(4, false);
            clbVar.x(5, false);
            clbVar.x(7, false);
            whb whbVar2 = this.L1;
            j = 0;
            if (whbVar2 != null && whbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            kqcVar.setVisibility(i4);
            bibVar.setAlpha(1.0f);
            bibVar.setTranslationY(0.0f);
            whb whbVar3 = this.L1;
            if (whbVar3 == null || whbVar3.J0 == 0) {
                i9 = 0;
            }
            dlbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            st3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            se9Var.h();
        }
        this.W1 = false;
        if (mh8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            mh8Var.setAllowTouch(z2);
        }
        if (dlbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            dlbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            my6.d0(i10).D(0);
            my6.d0(i10).Y0(false, true, false, 0);
            my6.d0(i10).Y0(false, true, false, 2);
            yfb O1 = ij7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ij7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            alb albVar = this.i0;
            albVar.setAlpha(1.0f);
            albVar.setTranslationX(0.0f);
            albVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        wjb wjbVar = this.y2;
        if (wjbVar != null) {
            wjbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        whb whbVar = this.L1;
        if (whbVar != null) {
            if (whbVar.n) {
                t();
                G();
                r();
            } else if (whbVar.u) {
                if (whbVar.K) {
                    this.Y0.t(whbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        jj9 jj9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new wjb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null) {
            dlbVar.f.v();
        }
        se9 se9Var = this.P0;
        if (se9Var != null) {
            se9Var.h();
        }
        cv8 cv8Var = this.p1;
        if (cv8Var != null) {
            yfb O1 = ij7.s1(cv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(wkc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            cv8Var.b = O1.b.m() + i + 1;
            cv8Var.c.invalidate();
        }
        rkb rkbVar = this.w1;
        if (rkbVar != null && (jj9Var = rkbVar.p0.d) != null) {
            jj9Var.postRunnable(jj9Var.x);
        }
        clb clbVar = this.Y0;
        if (clbVar != null) {
            clbVar.x(0, false);
        }
        xt3 xt3Var = ij7.s1(this.c).O1().w;
        if (!xt3Var.c && !xt3Var.d) {
            xt3Var.d = true;
            tt3 tt3Var = new tt3(xt3Var, (byte) 1);
            wl7 a0 = wl7.a0(xt3Var.a);
            a0.a.b(new mg7((Object) a0, false, (Object) tt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        rkb rkbVar;
        ykb ykbVar;
        zkb zkbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        rkb rkbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (rkbVar2 = this.w1) != null) {
            rkbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (rkbVar = this.w1) != null) {
            rkbVar.E0.setLayerType(0, null);
        }
        mh8 mh8Var = this.D1;
        if (mh8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            mh8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            ykb ykbVar2 = this.s1;
            if (ykbVar2 != null) {
                ykbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ykbVar = this.s1) != null) {
            ykbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ykb ykbVar3 = this.s1;
            ykbVar3.y = null;
            d63 d63Var = ykbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            ykbVar3.d.setVisibility(8);
            ykbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            zkb zkbVar2 = this.t1;
            if (zkbVar2 != null) {
                zkbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (zkbVar = this.t1) != null) {
            zkbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            zkb zkbVar3 = this.t1;
            zkbVar3.b = null;
            d63 d63Var2 = zkbVar3.h;
            d63Var2.M = null;
            d63Var2.d = null;
            d63Var2.K = false;
            zkbVar3.e.setVisibility(8);
            zkbVar3.setVisibility(8);
        }
    }

    public final void R(hlb hlbVar) {
        uy n;
        mlb mlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ij7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mlbVar = this.n) != null && mlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, mlbVar, layoutParams);
            windowManager.addView(mlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ij7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (hlbVar != null) {
            this.G = hlbVar;
            this.K = hlbVar.a;
            rectF.set(hlbVar.c);
            this.H = hlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new wjb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(glb glbVar, whb whbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (ij7.s1(i2).x2()) {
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
        this.L1 = whbVar;
        this.P1 = whbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (glbVar != null) {
            this.G = glbVar;
            this.K = glbVar.a;
            rectF.set(glbVar.c);
            this.H = glbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        whb whbVar2 = this.L1;
        if (whbVar2 != null) {
            this.d1.setText(whbVar2.C0);
        }
        K(new wjb(this, (byte) 2), j);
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
        q06 q06Var;
        clb clbVar = this.Y0;
        if (clbVar != null) {
            clbVar.x(4, true);
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null && (q06Var = dlbVar.V0) != null) {
            q06Var.v();
            dlbVar.V0 = null;
        }
        ot8 ot8Var = new ot8((e) new tkb(this, (byte) 1), 14, false);
        ot8Var.setOnDismissListener(new gkb(this, (byte) 1));
        ot8Var.show();
    }

    public final void U(glb glbVar, whb whbVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        mlb mlbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (ij7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mlbVar = this.n) != null && mlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, mlbVar, layoutParams);
            windowManager.addView(mlbVar, layoutParams);
            g0();
        }
        this.L1 = whbVar;
        tjb.a(i3, whbVar);
        whb whbVar2 = this.L1;
        if (whbVar2 != null && whbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (whbVar2 != null && whbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = ij7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (glbVar != null) {
            this.G = glbVar;
            this.K = glbVar.a;
            rectF.set(glbVar.c);
            this.H = glbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        flb flbVar = this.r;
        flbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        flbVar.setTranslationX(0.0f);
        flbVar.setTranslationY(0.0f);
        flbVar.b(0.0f);
        flbVar.setScaleX(1.0f);
        flbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        whb whbVar3 = this.L1;
        if (whbVar3 != null) {
            this.d1.setText(whbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new wjb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        lj9 lj9Var = this.x1;
        if (lj9Var != null) {
            lj9Var.bringToFront();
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
        kfc kfcVar = this.q1;
        if (kfcVar != null) {
            kfcVar.bringToFront();
        }
        mh8 mh8Var = this.D1;
        if (mh8Var != null) {
            mh8Var.bringToFront();
        }
        eh8 eh8Var = this.F1;
        if (eh8Var != null) {
            eh8Var.bringToFront();
        }
        gh8 gh8Var = this.G1;
        if (gh8Var != null) {
            gh8Var.bringToFront();
        }
        cv8 cv8Var = this.p1;
        if (cv8Var != null) {
            cv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(whb whbVar, boolean z) {
        File file;
        View view;
        float f;
        whb whbVar2;
        boolean z2;
        int i;
        if (whbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = whbVar.O0;
            } else {
                file = whbVar.N0;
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
            moc textureView = this.Y0.getTextureView();
            if (whbVar.K && !whbVar.u && textureView != null) {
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
            File file2 = whbVar.Q0;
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
                    zf4.g(e, true);
                }
            }
            File file3 = whbVar.P0;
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
                    zf4.g(e2, true);
                }
            }
            rkb rkbVar = this.w1;
            if (rkbVar != null && rkbVar.s0 != null) {
                canvas.save();
                canvas.scale(f, f);
                rkb rkbVar2 = this.w1;
                rkbVar2.j0 = true;
                j58 j58Var = rkbVar2.s0;
                j58Var.a = true;
                j58Var.draw(canvas);
                rkb rkbVar3 = this.w1;
                rkbVar3.s0.a = false;
                rkbVar3.j0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = whb.w(this.c, "jpg");
            if (z) {
                whbVar2 = whbVar;
                z2 = z;
                Utilities.g.b(new fh7(this, createBitmap, z2, w, whbVar2, (byte) 22));
            } else {
                whbVar2 = whbVar;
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
                    zf4.g(e3, true);
                }
            }
            if (!z2) {
                whbVar2.N0 = w;
            }
            whbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        gic[] gicVarArr;
        rjb rjbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (rjbVar != null) {
            rjbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            ct3 ct3Var = this.f1;
            ct3Var.getClass();
            ct3Var.c(fi6.N0("VideoConvertFail"));
            gy0Var.a();
            av8 av8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, av8Var, null);
            return;
        }
        dlb dlbVar = this.d1;
        if (dlbVar != null && dlbVar.o()) {
            gy0Var.a();
            jo joVar = dlbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            dlbVar.e();
            return;
        }
        whb whbVar = this.L1;
        int i3 = this.c;
        if ((whbVar == null || (!whbVar.g && whbVar.J0 == 0)) && (n = ij7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ij7.s1(i3).m5();
        s83 s83Var = this.a;
        char c2 = 1;
        if (dlbVar != null && !this.L1.D0) {
            CharSequence text = dlbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((pwb[]) spannable.getSpans(0, text.length(), pwb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(2131624344, 36, bm.Q2(fi6.M0(2131744138, null), vxb.Rc, 0, new hkb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, dlbVar, null);
                    return;
                }
            }
        }
        whb whbVar2 = this.L1;
        if (!whbVar2.g && whbVar2.J0 == 0) {
            if (this.O != 0) {
                whbVar2.v0 = ij7.s1(i3).j1(this.O);
            }
            clb clbVar = this.Y0;
            clbVar.x(3, true);
            rjb rjbVar2 = new rjb(this.b, this.L1.I0, s83Var);
            rjbVar2.M0(this.L1.E0);
            rjbVar2.L0(this.L1.v0);
            rjbVar2.v1 = this.N;
            rjbVar2.K1 = new xjb(this, (byte) 15);
            rjbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            rjbVar2.I0(size);
            rjbVar2.G0(false);
            CharSequence text2 = dlbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (gic gicVar : (gic[]) ((Spanned) text2).getSpans(0, text2.length(), gic.class)) {
                    if (gicVar != null) {
                        try {
                            TLRPC.User X1 = ij7.s1(i3).X1(Long.valueOf(Long.parseLong(gicVar.getURL())));
                            if (X1 != null && !klc.D(X1) && klc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(klc.p(X1));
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
                            TLObject c22 = ij7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !klc.D(user) && user.id != 777000 && !klc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = ij7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !klc.D(user2) && user2.id != 777000 && !klc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            rjbVar2.I1 = arrayList2;
            rjbVar2.M1 = new xjb(this, (byte) 16);
            rjbVar2.N1 = new xjb(this, (byte) 17);
            rjbVar2.J1 = new ckb(this, (byte) 11);
            this.r0 = rjbVar2;
            whb whbVar3 = this.L1;
            if (whbVar3.K) {
                if (clbVar != null && !whbVar3.f0 && this.g0 != 2) {
                    whbVar3.e0 = clbVar.getCurrentPosition();
                    qmc xjbVar = new xjb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = clbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    clbVar.g(xjbVar, viewArr);
                }
                rjb rjbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                wjb wjbVar = new wjb(this, (byte) 27);
                if (bitmap != null) {
                    rjbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                rjbVar3.R1 = bitmapDrawable;
                rjbVar3.S1 = wjbVar;
                rs1 rs1Var = rjbVar3.h1;
                if (rs1Var != null) {
                    for (View view3 : rs1Var.getViewPages()) {
                        if (view3 instanceof ljb) {
                            ljb ljbVar = (ljb) view3;
                            ljbVar.h(false);
                            ljbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new gkb(this, (byte) 0));
            this.r0.show();
            return;
        }
        whbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(ilb ilbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ilbVar != null) {
            this.G = ilbVar;
            this.K = ilbVar.a;
            rectF.set(ilbVar.c);
            this.H = ilbVar.b;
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
                    lp2 lp2Var = new lp2(new ColorDrawable(-14540254), mutate);
                    int M = bm.M(64.0f);
                    int M2 = bm.M(64.0f);
                    lp2Var.e = M;
                    lp2Var.f = M2;
                    this.B0.setCameraThumb(lp2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = vxb.F5;
                        alertDialog$Builder.l(2131624120, 72, vxb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(fi6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(fi6.M0(2131746942, null), new ckb(this, (byte) 5));
                        alertDialog$Builder.g(fi6.M0(2131751731, null), null);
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
                    CameraController.getInstance().initCamera(new wjb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ny4.a().c;
        ikb ikbVar = this.A2;
        if (!arrayList.contains(ikbVar)) {
            arrayList.add(ikbVar);
        }
        int i = this.c;
        ov7.f(i).a(this, ov7.D5);
        ov7.f(i).a(this, ov7.e3);
    }

    public final void b0(Runnable runnable) {
        skb skbVar = this.C0;
        if (skbVar != null && skbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new gza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 27));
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
        flb flbVar = this.r;
        float f = flbVar.a;
        float f2 = flbVar.b;
        flbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new pkb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new qkb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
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
        st3 st3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            fy4 fy4Var = this.N0;
            if (fy4Var == null) {
                if (z) {
                    s(false);
                }
                fy4Var = this.N0;
                if (fy4Var == null) {
                    return;
                }
            }
            if (fy4Var.V) {
                this.r2 = new yjb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            jza jzaVar = this.p2;
            if (jzaVar != null) {
                jzaVar.d();
                this.p2 = null;
            }
            fy4 fy4Var2 = this.N0;
            if (fy4Var2 == null) {
                if (z) {
                    s(false);
                }
                fy4Var2 = this.N0;
                if (fy4Var2 == null) {
                    return;
                }
            }
            fy4Var2.L = false;
            if (z && (st3Var = this.O0) != null) {
                st3Var.a(false);
            }
            int i2 = 4;
            flb flbVar = this.r;
            if (flbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                flbVar.setImportantForAccessibility(i);
            }
            fy4 fy4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            fy4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            mlb mlbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (mlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            mlbVar.getHeight();
            fy4 fy4Var4 = this.N0;
            fy4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                jza jzaVar2 = new jza(fy4Var4, jza.p, height);
                this.p2 = jzaVar2;
                jzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new dkb(this, (byte) 0));
                this.o2.addListener(new pkb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(f73.h);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        flb flbVar = this.r;
        if (z) {
            this.Q.d();
            ov7.e().k(ov7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new dkb(this, (byte) 5));
            this.F.addListener(new jo4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(f73.h);
            } else if (f <= 0.0f && flbVar.a >= bm.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(f73.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(f73.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new sb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        flbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        o3c o3cVar = this.F0;
        o3cVar.clearAnimation();
        skb skbVar = this.C0;
        if ((skbVar != null && skbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(o3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    o3cVar.setContentDescription(fi6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            o3cVar.setContentDescription(fi6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                o3cVar.setContentDescription(fi6.M0(2131754909, null));
                i = 2131231761;
            }
            o3cVar.setContentDescription(fi6.M0(2131754910, null));
            i = 2131231760;
        }
        if (o3cVar.n != i) {
            o3cVar.n = i;
            ValueAnimator valueAnimator = o3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o3cVar.r = null;
            }
            o3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(o3cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        qn2 qn2Var;
        if (z) {
            sm5 sm5Var = this.m1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            sm5 sm5Var2 = this.n1;
            if (sm5Var2 != null) {
                sm5Var2.f(true);
            }
            sm5 sm5Var3 = this.l1;
            if (sm5Var3 != null) {
                sm5Var3.f(true);
            }
            sm5 sm5Var4 = this.X0;
            if (sm5Var4 != null) {
                sm5Var4.f(true);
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
        if (z && (qn2Var = this.J0) != null && qn2Var.e) {
            qn2Var.a(false, z2);
        }
        m0(z2);
        kkb kkbVar = this.R0;
        om5 om5Var = this.V0;
        om5 om5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(om5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(om5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(om5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(om5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(kkbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(kkbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(f73.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        om5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        om5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        om5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        om5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        kkbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        kkbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        ab9 ab9Var = this.g1;
        if (ab9Var == null) {
            ab9 ab9Var2 = new ab9(2131624090, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = ab9Var2;
            ab9Var2.G *= 1.5f;
            ab9Var = ab9Var2;
        }
        this.h1.setAnimation(ab9Var);
        ab9 ab9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            ab9Var3.J(i, false, false);
        } else if (z) {
            if (ab9Var3.b0 > 20) {
                ab9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = ab9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                ab9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        whb whbVar;
        Runnable runnable2;
        clb clbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        oh8 oh8Var = this.C1;
        if (oh8Var != null && (whbVar = this.L1) != null) {
            whbVar.j |= oh8Var.a();
            whb whbVar2 = this.L1;
            oh8 oh8Var2 = this.C1;
            File file = whbVar2.Z0;
            if (file != null) {
                file.delete();
                whbVar2.Z0 = null;
            }
            su6 savedFilterState = oh8Var2.getSavedFilterState();
            whbVar2.a1 = savedFilterState;
            if (!whbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = oh8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = whbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, whbVar2.k0 / 2.0f, whbVar2.l0 / 2.0f);
                        matrix.postRotate(-whbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        whbVar2.n0.preScale(whbVar2.k0 / createBitmap.getWidth(), whbVar2.l0 / createBitmap.getHeight());
                        whbVar2.k0 = createBitmap.getWidth();
                        whbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = whbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            whbVar2.Z0.delete();
                        }
                        String k = whb.k(whbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = whbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        whbVar2.Z0 = whb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(whbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new ki7(whbVar2, createBitmap, z, runnable2, (byte) 17));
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
                whb whbVar3 = this.L1;
                if (!whbVar3.K && (clbVar = this.Y0) != null) {
                    clbVar.set(whbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new up(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            alb albVar = this.i0;
            if (albVar.getMeasuredWidth() > 0 && albVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, albVar.getMeasuredWidth() / 2.0f, albVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(albVar.getMeasuredWidth() / albVar.getMeasuredHeight(), albVar.getMeasuredHeight() / albVar.getMeasuredWidth(), albVar.getMeasuredWidth() / 2.0f, albVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / albVar.getMeasuredWidth()) * this.L1.k0, (1.0f / albVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(albVar.getMeasuredWidth() / this.L1.i0, albVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        za6 za6Var = new za6(uyVar.b(), this.c, null, this.b, new tkb(this, (byte) 0));
        za6Var.O1 = A();
        za6Var.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        za6Var.show();
    }

    public final void i() {
        he8 he8Var;
        if (this.K) {
            alb albVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(albVar.getLeft(), albVar.getTop(), albVar.getMeasuredWidth(), albVar.getMeasuredHeight());
            flb flbVar = this.r;
            rectF.offset(flbVar.getX(), flbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            albVar.setAlpha(this.J);
            albVar.setTranslationX((rectF3.left - albVar.getLeft()) - flbVar.getX());
            albVar.setTranslationY((rectF3.top - albVar.getTop()) - flbVar.getY());
            ilb ilbVar = this.G;
            if (ilbVar != null && (he8Var = ilbVar.f) != null) {
                he8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            albVar.setScaleX(rectF3.width() / albVar.getMeasuredWidth());
            albVar.setScaleY(rectF3.height() / albVar.getMeasuredHeight());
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
            tqc tqcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = tqcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(f73.h).withEndAction(new yjb(this, z, (byte) 2)).start();
                return;
            }
            tqcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        hed hedVar = this.W0;
        if (hedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            wjb wjbVar = new wjb(this, (byte) 29);
            this.f2 = wjbVar;
            bm.g3(wjbVar, 2000L);
        } else if (hedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            hedVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                hedVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(hedVar, property, f));
            this.g2.addListener(new eaa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                hkb hkbVar = new hkb(this, (byte) 0);
                this.f2 = hkbVar;
                bm.g3(hkbVar, 2000L);
            }
        }
    }

    public final void k() {
        whb whbVar;
        boolean z;
        if (this.w1 != null && (whbVar = this.L1) != null && whbVar.u) {
            File file = whbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                whbVar = this.L1;
                whbVar.W0 = null;
            }
            whbVar.W0 = whb.w(this.c, "webp");
            rkb rkbVar = this.w1;
            whb whbVar2 = this.L1;
            ArrayList arrayList = whbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = rkbVar.k0(arrayList, false, false, true, z, whbVar2);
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
                zf4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    zf4.g(e3, true);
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
        rjb rjbVar = this.r0;
        if (rjbVar != null) {
            rjbVar.dismiss();
            this.r0 = null;
        }
        rjb rjbVar2 = new rjb(this.b, 86400, this.a);
        rjbVar2.K0();
        rjbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = ij7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        rjbVar2.L0(inputPeer);
        rjbVar2.v1 = this.N;
        rjbVar2.K1 = new xjb(this, (byte) 19);
        rjbVar2.z0(false);
        rjbVar2.I0(1);
        rjbVar2.G0(false);
        rjbVar2.M1 = new xjb(this, (byte) 20);
        rjbVar2.J1 = new ckb(this, (byte) 12);
        this.r0 = rjbVar2;
        rjbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.l0(int, boolean, boolean):void");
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
        r86 r86Var = this.E;
        if (r86Var != null) {
            r86Var.b(!z);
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
        skb skbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !qn2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        blb blbVar = this.B0;
        boolean i = blbVar.i();
        rn2 rn2Var = this.H0;
        rn2Var.setSelected(i);
        if (qn2Var != null && qn2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !qn2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (skbVar = this.C0) != null && skbVar.a && !qn2Var.e && !blbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !qn2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(rn2Var, z6, z);
        c0(this.I0, qn2Var.e, z);
        if (blbVar.i()) {
            f = blbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = qn2Var.e;
        sm5 sm5Var = this.o1;
        if (z9) {
            sm5Var.w();
        } else {
            sm5Var.f(true);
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
            this.u2 = ij7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = ij7.e1().getFloat("frontflash_warmth", 0.9f);
            mo4 mo4Var = this.s;
            mo4Var.o = f;
            mo4Var.n = mo4.f(f);
            mo4Var.g();
            mo4Var.p = ij7.e1().getFloat("frontflash_intensity", 1.0f);
            mo4Var.i();
        }
    }

    public final void n0() {
        o3c o3cVar = this.I0;
        o3cVar.setTranslationX(-0.0f);
        float alpha = (o3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        p3c p3cVar = this.G0;
        p3cVar.setTranslationX(-alpha);
        float alpha2 = (p3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        o3c o3cVar2 = this.F0;
        o3cVar2.setTranslationX(-alpha3);
        float alpha4 = o3cVar2.getAlpha();
        ko4 ko4Var = this.o0;
        ko4Var.setTranslationX(0.0f);
        float alpha5 = ko4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        skb skbVar = this.C0;
        boolean z = false;
        if (skbVar != null && skbVar.getTextureView() != null) {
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
        ab9 ab9Var = this.i1;
        if (ab9Var != null) {
            int[] iArr = ab9Var.e;
            whb whbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (whbVar != null && whbVar.y0) {
                    i2 = iArr[0];
                }
                ab9Var.L(i2);
                ab9 ab9Var2 = this.i1;
                if (ab9Var2 != null) {
                    ab9Var2.start();
                    return;
                }
                return;
            }
            if (whbVar != null && whbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            ab9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            rjb rjbVar = this.r0;
            if (rjbVar != null) {
                rjbVar.dismiss();
                this.r0 = null;
            }
            whb whbVar = this.L1;
            long j = 0;
            if (whbVar != null && !whbVar.h) {
                if ((this.w && whbVar.g) || whbVar.b != 0) {
                    whbVar.j = false;
                }
                whbVar.i(false);
            }
            this.L1 = null;
            nmc nmcVar = this.S;
            clb clbVar = this.Y0;
            if (nmcVar != null && clbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                mpc mpcVar = clbVar.E;
                if (mpcVar != null) {
                    mpcVar.f0();
                    clbVar.E.l0();
                    clbVar.E = null;
                }
                mpc mpcVar2 = clbVar.y;
                if (mpcVar2 != null) {
                    j = mpcVar2.S();
                    clbVar.y.f0();
                    clbVar.y.l0();
                    clbVar.y = null;
                }
                mpc mpcVar3 = clbVar.e;
                if (mpcVar3 != null) {
                    j = mpcVar3.S();
                    clbVar.e.f0();
                    clbVar.e.l0();
                    clbVar.e = null;
                }
                nmcVar.a(Long.valueOf(j), new yjb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (clbVar != null && !z) {
                clbVar.set(null);
            }
            e(0.0f, z, new wjb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            ny4.a().c(this.A2);
            int i = this.c;
            ov7.f(i).n(this, ov7.D5);
            ov7.f(i).n(this, ov7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        wjb wjbVar = new wjb(this, (byte) 3);
        rkb rkbVar = this.w1;
        whb whbVar = this.L1;
        if (rkbVar != null && whbVar != null) {
            whbVar.f();
            boolean l0 = rkbVar.l0();
            boolean z = rkbVar.p0.getPainting().E;
            Utilities.g.b(new xea(this, rkbVar, whbVar.i0, whbVar.j0, whbVar, z, l0, wjbVar, (byte) 1));
            return;
        }
        wjbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new skb(this, activity, ij7.e1().getBoolean("stories_camera", false));
            se9 se9Var = this.P0;
            float f = 0.0f;
            if (se9Var != null) {
                se9Var.h0 = 0.0f;
                se9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new ckb(this, (byte) 0));
            p3c p3cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(p3cVar, z, true);
            rn2 rn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            rn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (ij7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                ij7.e1().edit().putInt("storyhint2", ij7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!yu3.g0(this.C0.getContext()) || !ij7.e1().getBoolean("dualcam", yu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ij7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            ud1 ud1Var = this.D0;
            if (ud1Var == null) {
                ud1Var = new ud1(activity, new xjb(this, (byte) 4));
                this.D0 = ud1Var;
            }
            ud1Var.a(this.C0);
            x2a x2aVar = this.E0;
            if (x2aVar != null) {
                blb blbVar = this.B0;
                Object blurRenderNode = blbVar.getBlurRenderNode();
                x2aVar.G = blbVar;
                x2aVar.H = blurRenderNode;
                x2aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        skb skbVar;
        if ((this.Q1 || this.R1) && (skbVar = this.C0) != null && skbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        whb whbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (whbVar = this.L1) != null) {
            boolean z = whbVar.K;
            clb clbVar = this.Y0;
            su6 su6Var = null;
            if (!z) {
                if (whbVar.Z0 == null) {
                    q = clbVar.getPhotoBitmap();
                } else {
                    ckb ckbVar = new ckb(this, (byte) 4);
                    Point point = bm.q;
                    q = whb.q(ckbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                moc textureView = clbVar.getTextureView();
                int orientation = clbVar.getOrientation();
                whb whbVar2 = this.L1;
                if (whbVar2 != null) {
                    su6Var = whbVar2.a1;
                }
                oh8 oh8Var = new oh8(this.b, textureView, bitmap, null, orientation, su6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = oh8Var;
                this.r.addView(oh8Var);
                mh8 mh8Var = this.D1;
                if (mh8Var != null) {
                    mh8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                clbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                eh8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                alb albVar = this.i0;
                if (blurControl != null) {
                    albVar.addView(blurControl);
                }
                gh8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    albVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new ekb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new ekb(this, (byte) 1));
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
        fy4 fy4Var = this.N0;
        blb blbVar = this.B0;
        if (fy4Var != null) {
            if (blbVar != null && blbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            fy4 fy4Var2 = this.N0;
            if (z3 != fy4Var2.Q) {
                fy4Var = fy4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (fy4Var != null) {
            v();
        }
        gu6 gu6Var = this.n2;
        boolean z4 = !z;
        if (blbVar != null && blbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        fy4 fy4Var3 = new fy4(this, this.c, this.b, this.a, gu6Var, z, z4, z2);
        this.N0 = fy4Var3;
        fy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(blbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - blbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new wjb(this, (byte) 16));
        this.N0.setOnSelectListener(new zq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new bo6(this, (byte) 2));
        kb6 kb6Var = this.m2;
        if (kb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = kb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, x2f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nlb.t():void");
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((m79) ud1Var.h);
            this.D0 = null;
            blb blbVar = this.B0;
            if (blbVar != null) {
                blbVar.c.b(null);
            }
        }
        x2a x2aVar = this.E0;
        if (x2aVar != null) {
            x2aVar.G = null;
            x2aVar.H = null;
            x2aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new wjb(this, (byte) 9));
                return;
            }
            b0(new wjb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            blb blbVar2 = this.B0;
            if (blbVar2 != null) {
                blbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        fy4 fy4Var = this.N0;
        if (fy4Var == null) {
            return;
        }
        this.n.removeView(fy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        jza jzaVar = this.p2;
        if (jzaVar != null) {
            jzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        oh8 oh8Var = this.C1;
        if (oh8Var == null) {
            return;
        }
        oh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        alb albVar = this.i0;
        if (textureView != null) {
            albVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        eh8 eh8Var = this.F1;
        if (eh8Var != null) {
            albVar.removeView(eh8Var);
            this.F1 = null;
        }
        gh8 gh8Var = this.G1;
        if (gh8Var != null) {
            albVar.removeView(gh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        rkb rkbVar = this.w1;
        if (rkbVar != null) {
            rkbVar.s0.removeAllViews();
            rkb rkbVar2 = this.w1;
            td1 td1Var = rkbVar2.L1;
            if (td1Var != null) {
                td1Var.b.c();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            rkbVar2.p0.h();
            rkbVar2.s0.setVisibility(8);
            rkbVar2.r0.setVisibility(8);
            rkbVar2.f0.postRunnable(new in6((byte) 12));
            d58 d58Var = rkbVar2.P1;
            if (d58Var != null) {
                d58Var.dismiss();
            }
            fp2 fp2Var = rkbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            lj9 lj9Var = this.x1;
            alb albVar = this.i0;
            if (lj9Var != null) {
                albVar.removeView(lj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                albVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                albVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                albVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                albVar.removeView(view4);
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
