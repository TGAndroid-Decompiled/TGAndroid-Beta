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
public final class svb implements f38 {
    public static svb K2;
    public String A0;
    public fs9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public bub B2;
    public utb C0;
    public View C1;
    public n53 C2;
    public rp2 D0;
    public View D1;
    public final nub D2;
    public final hvb E0;
    public View E1;
    public boolean E2;
    public yub F0;
    public wp8 F1;
    public boolean F2;
    public lf1 G0;
    public final up8 G1;
    public boolean G2;
    public final jf6 H;
    public final hca H0;
    public TextureView H1;
    public dvb H2;
    public ValueAnimator I;
    public final nec I0;
    public mp8 I1;
    public float I2;
    public ovb J;
    public final oec J0;
    public op8 J1;
    public ValueAnimator J2;
    public float K;
    public final wp2 K0;
    public File K1;
    public final RectF L;
    public final nec L0;
    public ArrayList L1;
    public float M;
    public final vp2 M0;
    public ArrayList M1;
    public boolean N;
    public final w3d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public bsb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public p35 Q0;
    public long Q1;
    public long R;
    public sx3 R0;
    public boolean R1;
    public boolean S;
    public final nn9 S0;
    public int S1;
    public final rp T;
    public final f81 T0;
    public boolean T1;
    public Runnable U;
    public final pub U0;
    public boolean U1;
    public hyc V;
    public final lt4 V0;
    public boolean V1;
    public int W;
    public final lt4 W0;
    public boolean W1;
    public int X;
    public final ss5 X0;
    public float X1;
    public int Y;
    public final ss5 Y0;
    public int Y1;
    public boolean Z;
    public final urd Z0;
    public boolean Z1;
    public final cb3 a;
    public boolean a0;
    public final ws5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final ivb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final kdc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final n3d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final n39 f1;
    public boolean f2;
    public final RectF g0;
    public final jvb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final oub h1;
    public boolean h2;
    private final Path i0;
    public final cx3 i1;
    public Runnable i2;
    public byte j0;
    public vj9 j1;
    public AnimatorSet j2;
    public int k0;
    public final yj9 k1;
    public rpb k2;
    public final gvb l0;
    public vj9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final rvb n;
    public final LinearLayout n0;
    public final eb1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ws5 o1;
    public boolean o2;
    public final gsb p0;
    public final ws5 p1;
    public ci6 p2;
    public final FrameLayout q0;
    public final ws5 q1;
    public q17 q2;
    public final lvb r;
    public final lt4 r0;
    public final ws5 r1;
    public ValueAnimator r2;
    public final nt4 s;
    public final uka s0;
    public final o39 s1;
    public g9b s2;
    public final p5b t0;
    public final qqc t1;
    public Boolean t2;
    public wtb u0;
    public bf1 u1;
    public eub u2;
    public final to0 v0;
    public evb v1;
    public AnimatorSet v2;
    public boolean w;
    public final g30 w0;
    public fvb w1;
    public boolean w2;
    public long x;
    public final x79 x0;
    public final kdc x1;
    public int x2;
    public kvb y;
    public boolean y0;
    public final f81 y1;
    public ArrayList y2;
    public long z0;
    public xub z1;
    public pvb z2;

    public svb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        cb3 cb3Var = new cb3();
        this.a = cb3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new rp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new utb();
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
        sub subVar = new sub(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new w35() {
            @Override
            public final void a(t35 t35Var, int[] iArr) {
                nn9 nn9Var = svb.this.S0;
                if (nn9Var != null) {
                    nn9Var.h();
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
        rvb rvbVar = new rvb(this, activity);
        this.n = rvbVar;
        iub iubVar = new iub(this, (byte) 7);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(rvbVar, iubVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        nt4 nt4Var = new nt4(activity, windowManager, this.n, layoutParams);
        this.s = nt4Var;
        nt4Var.a(new bvb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        rvb rvbVar2 = this.n;
        lvb lvbVar = new lvb(this, activity);
        this.r = lvbVar;
        rvbVar2.addView(lvbVar);
        lvb lvbVar2 = this.r;
        gvb gvbVar = new gvb(this, activity);
        this.l0 = gvbVar;
        lvbVar2.addView(gvbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new to0(this.l0);
        this.w0 = new Object();
        lvb lvbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        lvbVar3.addView(frameLayout);
        lvb lvbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        lvbVar4.addView(frameLayout2);
        lvb lvbVar5 = this.r;
        gsb gsbVar = new gsb((byte) 1, activity, this);
        this.p0 = gsbVar;
        lvbVar5.addView(gsbVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        lvb lvbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        lvbVar6.addView(frameLayout3);
        w51.a(this.n, new f10((byte) 15));
        hvb hvbVar = new hvb(this, activity, this.v0, this.r, cb3Var);
        this.E0 = hvbVar;
        rvb rvbVar3 = this.n;
        Objects.requireNonNull(rvbVar3);
        hvbVar.setCancelGestures(new adb(rvbVar3, (byte) 29));
        this.E0.setResetState(new bub(this, (byte) 22));
        this.l0.addView(this.E0, mgf.e(-1, -1, 119));
        this.E0.setOnClickListener(new cub(this, (byte) 14));
        gvb gvbVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        gvbVar2.setBackgroundColor(i2);
        gvb gvbVar3 = this.l0;
        tk tkVar = d5d.a;
        gvbVar3.setOutlineProvider(new b5d(0, cn.M(12.0f)));
        this.l0.setClipToOutline(true);
        bub bubVar = new bub(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        m93 m93Var = m93.h;
        view.s = new io((View) view, 0L, 350L, m93Var);
        view.M = new x28(view, (byte) 28);
        view.y = bubVar;
        this.G1 = view;
        ivb ivbVar = new ivb(this, activity, this.v0, this.w0);
        this.b1 = ivbVar;
        ivbVar.setCollageView(this.E0);
        ivb ivbVar2 = this.b1;
        ivbVar2.w = new bub(this, (byte) 24);
        ivbVar2.setOnTapListener(new bub(this, (byte) 25));
        this.b1.setVisibility(8);
        ivb ivbVar3 = this.b1;
        ivbVar3.R = new bub(this, (byte) 26);
        this.l0.addView(ivbVar3, mgf.e(-1, -1, 119));
        this.l0.addView(this.G1, mgf.e(-1, -1, 119));
        rvb rvbVar4 = this.n;
        jvb jvbVar = new jvb(this, activity, rvbVar4, rvbVar4, this.r, cb3Var, this.v0);
        this.g1 = jvbVar;
        jvbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new vga((byte) 26));
        w51.a(this.p0, new k00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new dub(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new dub(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new dub(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new dub(this, (byte) 7));
        x79 x79Var = new x79((byte) 13, activity, this);
        this.x0 = x79Var;
        this.r.addView(x79Var);
        kdc kdcVar = new kdc(activity, this.r, this.l0, cb3Var, this.v0);
        this.d1 = kdcVar;
        kdcVar.setOnTimelineClick(new bub(this, (byte) 18));
        this.d1.setOnHeightChange(new bub(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, mgf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        n3d n3dVar = new n3d(activity);
        this.e1 = n3dVar;
        n3dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, mgf.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, mgf.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, mgf.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        kdc kdcVar2 = new kdc(activity, this.r, this.l0, cb3Var, this.v0);
        this.x1 = kdcVar2;
        kdcVar2.b1 = true;
        kdcVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, mgf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        oub oubVar = new oub(this, activity, cb3Var, this.v0);
        this.h1 = oubVar;
        oubVar.setVisibility(8);
        this.p0.addView(this.h1, mgf.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(xo6.M0(2131754874, null));
        lt4 lt4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        lt4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        lt4 lt4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        lt4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(l8c.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new cub(this, (byte) 3));
        this.m0.addView(this.r0, mgf.e(56, 56, 51));
        this.s.a(this.r0);
        uka ukaVar = new uka(activity, i);
        this.s0 = ukaVar;
        ukaVar.a(false, false);
        this.s0.setOnClickListener(new s69(this, activity, (byte) 29));
        this.m0.addView(this.s0, mgf.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        this.t0 = p5bVar;
        p5bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cn.o());
        this.t0.l(xo6.M0(2131745914, null), false);
        this.t0.getPaint().setShadowLayer(cn.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cn.M(144.0f));
        this.m0.addView(this.t0, mgf.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, mgf.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        dub dubVar = new dub(this, (byte) 8);
        rvb rvbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = dubVar;
        imageView2.a = i;
        imageView2.b = rvbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(l8c.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new xk3(imageView2, (byte) 6));
        imageView2.f = new tm2(cn.M(18.0f), cn.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        ws5 ws5Var = new ws5(activity, 1);
        ws5Var.p(1.0f, -71.0f);
        ws5Var.d = 2000L;
        ws5Var.b0 = false;
        ws5Var.L.r(true, false);
        this.o1 = ws5Var;
        ws5Var.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.o1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        yj9 yj9Var = this.k1;
        bsb bsbVar = this.O1;
        if (bsbVar != null && bsbVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        yj9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(l8c.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new cub(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        eb1 eb1Var = new eb1(activity);
        this.n1 = eb1Var;
        eb1Var.setBackground(l8c.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new cub(this, (byte) 5));
        this.n0.addView(this.n1, mgf.r(46, 56, 53));
        this.n0.addView(this.k1, mgf.r(46, 56, 53));
        this.n0.addView(this.i1, mgf.e(46, 56, 53));
        nec necVar = new nec(activity);
        this.I0 = necVar;
        necVar.setBackground(l8c.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new cub(this, (byte) 6));
        this.I0.setOnLongClickListener(new av(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, mgf.e(56, 56, 53));
        oec oecVar = new oec(activity);
        this.J0 = oecVar;
        oecVar.setContentDescription(xo6.M0(2131754882, null));
        this.J0.setOnClickListener(new cub(this, (byte) 7));
        boolean g0 = wy3.g0(activity);
        oec oecVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        oecVar2.setVisibility(i4);
        oec oecVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        oecVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, mgf.e(56, 56, 53));
        ?? necVar2 = new nec(activity);
        this.K0 = necVar2;
        necVar2.setContentDescription(xo6.M0(2131754891, null));
        this.K0.setBackground(l8c.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (rp2) rp2.a().get(6);
        }
        this.K0.setOnClickListener(new cub(this, (byte) 8));
        this.K0.a(new sp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, mgf.e(56, 56, 53));
        nec necVar3 = new nec(activity);
        this.L0 = necVar3;
        necVar3.setContentDescription(xo6.M0(2131754890, null));
        this.L0.setBackground(l8c.d0(553648127, 1, -1));
        this.L0.a(new sp2(new rp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new cub(this, (byte) 9));
        this.s.a(this.L0);
        this.m0.addView(this.L0, mgf.e(56, 56, 53));
        vp2 vp2Var = new vp2(activity, this.s);
        this.M0 = vp2Var;
        vp2Var.a.B0(6);
        this.M0.setSelected((rp2) null);
        this.M0.setOnLayoutClick(new dub(this, (byte) 9));
        this.m0.addView(this.M0, mgf.e(-1, 56, 53));
        ws5 ws5Var2 = new ws5(activity, 1);
        ws5Var2.p(1.0f, -20.0f);
        ws5Var2.d = 5000L;
        ws5Var2.j(true);
        ws5Var2.v(xo6.M0(2131744163, null));
        ws5Var2.u0 = new ccb((byte) 5);
        this.p1 = ws5Var2;
        ws5Var2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.p1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ws5 ws5Var3 = new ws5(activity, 2);
        ws5Var3.p(0.0f, 28.0f);
        ws5Var3.d = 5000L;
        ws5Var3.r(true);
        this.q1 = ws5Var3;
        this.m0.addView(ws5Var3, mgf.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ws5 ws5Var4 = new ws5(activity, 1);
        ws5Var4.p(1.0f, -20.0f);
        ws5Var4.d = 5000L;
        ws5Var4.v(xo6.M0(2131744151, null));
        this.r1 = ws5Var4;
        ws5Var4.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        this.m0.addView(this.r1, mgf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new io((View) view2, 0L, 250L, m93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jp jpVar = new jp(false, true, true);
        view2.c = jpVar;
        jpVar.n(0.3f, 250L, m93Var);
        jpVar.w(cn.M(13.0f));
        jpVar.u(-1);
        jpVar.x(cn.o());
        jpVar.setCallback(view2);
        jpVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, mgf.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        nn9 nn9Var = new nn9(activity);
        this.S0 = nn9Var;
        nn9Var.setDelegate(subVar);
        nn9 nn9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        nn9Var2.r0 = -1.0f;
        nn9Var2.s0 = z;
        nn9Var2.invalidate();
        this.o0.addView(this.S0, mgf.e(-1, 100, 87));
        this.s.a(this.S0);
        nn9 nn9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        nn9Var3.e(true, f2);
        f81 f81Var = new f81(cb3Var, activity, true);
        this.T0 = f81Var;
        f81Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(xo6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, mgf.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new cub(this, (byte) 10));
        ws5 ws5Var5 = new ws5(activity, 3);
        ws5Var5.r(true);
        ws5Var5.v(xo6.M0(2131744161, null));
        ws5Var5.h = cn.M(320.0f);
        ws5Var5.d = 5000L;
        ws5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ws5Var5;
        this.o0.addView(ws5Var5, mgf.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        urd urdVar = new urd(activity);
        this.Z0 = urdVar;
        urdVar.Q = false;
        urdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, mgf.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new iub(this, (byte) 8));
        urd urdVar2 = this.Z0;
        this.X1 = 0.0f;
        urdVar2.b(false, 0.0f);
        hca hcaVar = new hca(activity, i, new bub(this, (byte) 21));
        this.H0 = hcaVar;
        hcaVar.c = new dub(this, (byte) 10);
        this.o0.addView(hcaVar, mgf.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pub pubVar = new pub(this, activity);
        this.U0 = pubVar;
        pubVar.setOnSwitchModeListener(new dub(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new dub(this, (byte) 12));
        this.q0.addView(this.U0, mgf.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(xo6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(l8c.d0(553648127, 1, -1));
        this.q0.addView(this.V0, mgf.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new cub(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(xo6.M0(2131748426, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(l8c.d0(553648127, 1, -1));
        this.q0.addView(this.W0, mgf.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new cub(this, (byte) 12));
        ss5 ss5Var = new ss5(activity);
        this.X0 = ss5Var;
        this.q0.addView(ss5Var, mgf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        ss5 ss5Var2 = new ss5(activity);
        this.Y0 = ss5Var2;
        ss5Var2.a.t(xo6.M0(2131744150, null), false, true);
        ss5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, mgf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        f81 f81Var2 = new f81(cb3Var, activity, true);
        f81Var2.setRoundRadius(24);
        this.y1 = f81Var2;
        f81Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(xo6.M0(2131744136, null), false, true);
        this.y1.setOnClickListener(new cub(this, (byte) 13));
        this.q0.addView(this.y1, mgf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, mgf.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, xo6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, xo6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, xo6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, xo6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, xo6.M0(2131754806, null));
        String M0 = xo6.M0(2131745193, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        m39 m39Var = new m39(frameLayout5, activity, M0, true);
        frameLayout5.c = m39Var;
        m39Var.setContentDescription(xo6.M0(2131745193, null));
        frameLayout5.addView(frameLayout5.c, mgf.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new dub(this, (byte) 13));
        this.q0.addView(this.f1, mgf.e(-1, 52, 23));
        qqc qqcVar = new qqc(activity);
        this.t1 = qqcVar;
        qqcVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, mgf.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        o39 o39Var = new o39(activity, i, cb3Var);
        this.s1 = o39Var;
        this.l0.addView(o39Var, mgf.e(-1, -1, 119));
        m0(false);
    }

    public static svb D(Activity activity, int i) {
        svb svbVar = K2;
        if (svbVar != null && (svbVar.b != activity || svbVar.c != i)) {
            svbVar.p(false);
            svbVar = null;
            K2 = null;
        }
        if (svbVar == null) {
            svb svbVar2 = new svb(activity, i);
            K2 = svbVar2;
            return svbVar2;
        }
        return svbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y50.e(context, 2131232804);
        int M = cn.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new cvb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        svb svbVar = K2;
        if (svbVar != null) {
            svbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        bsb bsbVar = this.O1;
        if (bsbVar != null) {
            return bsbVar.r();
        }
        return 1;
    }

    public final String B() {
        yub yubVar = this.F0;
        if (yubVar != null && yubVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final sx3 C() {
        if (this.R0 == null) {
            sx3 sx3Var = new sx3(this.b);
            this.R0 = sx3Var;
            this.o0.addView(sx3Var, mgf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        yub yubVar = this.F0;
        if (yubVar != null && yubVar.getCameraSession() != null) {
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
            vj9 vj9Var = new vj9(2131624252, cn.M(28.0f), cn.M(28.0f), true, null);
            this.l1 = vj9Var;
            vj9Var.h = true;
            bsb bsbVar = this.O1;
            if (bsbVar != null && bsbVar.y0) {
                vj9Var.I(35);
                this.l1.L(36);
            } else {
                vj9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = l8c.u0(l8c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(l8c.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new cub(this, (byte) 0));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, mgf.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        xub xubVar = this.z1;
        if (xubVar == null) {
            return;
        }
        this.z2 = null;
        xubVar.getTopLayout().setAlpha(0.0f);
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
        p35 p35Var;
        if (!this.a0 && (p35Var = this.Q0) != null) {
            if (p35Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (cn.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            rpb rpbVar = this.k2;
            if (rpbVar != null) {
                cn.r(rpbVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new rpb(this, runnable, (byte) 22);
            ivb ivbVar = this.b1;
            ivbVar.setAlpha(0.0f);
            ivbVar.setVisibility(0);
            ivbVar.n(this.O1, this.k2, j);
            ivbVar.q(this.O1, false);
            cn.h3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.L():boolean");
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
        nn9 nn9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            nn9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        jvb jvbVar = this.g1;
        gsb gsbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            gsbVar.setVisibility(i8);
            jvbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        n3d n3dVar = this.e1;
        ivb ivbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            gsbVar.setVisibility(i5);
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
            ivbVar.setVisibility(i6);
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
            qqc qqcVar = this.t1;
            qqcVar.setAlpha(0.0f);
            qqcVar.setVisibility(8);
            n3dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        up8 up8Var = this.G1;
        if (i2 == 1) {
            bsb bsbVar = this.O1;
            if (bsbVar == null || !bsbVar.n) {
                t();
                G();
            }
            if (up8Var != null) {
                up8Var.setAllowTouch(false);
            }
            ivbVar.x(2, false);
            ivbVar.x(3, false);
            ivbVar.x(4, false);
            ivbVar.x(5, false);
            ivbVar.x(7, false);
            bsb bsbVar2 = this.O1;
            j = 0;
            if (bsbVar2 != null && bsbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            n3dVar.setVisibility(i4);
            gsbVar.setAlpha(1.0f);
            gsbVar.setTranslationY(0.0f);
            bsb bsbVar3 = this.O1;
            if (bsbVar3 == null || bsbVar3.J0 == 0) {
                i9 = 0;
            }
            jvbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            sx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            kg3 kg3Var = C.h;
            if (kg3Var != null) {
                cn.r(kg3Var);
            }
            kg3 kg3Var2 = new kg3(C, (byte) 21);
            C.h = kg3Var2;
            cn.h3(kg3Var2, 3500L);
            nn9Var.h();
        }
        this.Z1 = false;
        if (up8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            up8Var.setAllowTouch(z2);
        }
        if (jvbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            jvbVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            x57.e0(i10).E(0);
            x57.e0(i10).Z0(false, true, false, 0);
            x57.e0(i10).Z0(false, true, false, 2);
            upb R1 = pq7.v1(i10).R1();
            if (R1.Q == j) {
                R1.R();
            }
            pq7.v1(i10).R1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            gvb gvbVar = this.l0;
            gvbVar.setAlpha(1.0f);
            gvbVar.setTranslationX(0.0f);
            gvbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        bub bubVar = this.B2;
        if (bubVar != null) {
            bubVar.run();
            this.B2 = null;
        } else {
            P();
        }
        bsb bsbVar = this.O1;
        if (bsbVar != null) {
            if (bsbVar.n) {
                t();
                G();
                r();
            } else if (bsbVar.u) {
                if (bsbVar.K) {
                    this.b1.t(bsbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ds9 ds9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new bub(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null) {
            jvbVar.f.v();
        }
        nn9 nn9Var = this.S0;
        if (nn9Var != null) {
            nn9Var.h();
        }
        o39 o39Var = this.s1;
        if (o39Var != null) {
            upb R1 = pq7.v1(o39Var.a).R1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) R1.i.f(hwc.h(R1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            o39Var.b = R1.b.m() + i + 1;
            o39Var.c.invalidate();
        }
        xub xubVar = this.z1;
        if (xubVar != null && (ds9Var = xubVar.s0.d) != null) {
            ds9Var.postRunnable(ds9Var.x);
        }
        ivb ivbVar = this.b1;
        if (ivbVar != null) {
            ivbVar.x(0, false);
        }
        xx3 xx3Var = pq7.v1(this.c).R1().w;
        if (!xx3Var.c && !xx3Var.d) {
            xx3Var.d = true;
            tx3 tx3Var = new tx3(xx3Var, (byte) 1);
            et7 a0 = et7.a0(xx3Var.a);
            a0.a.b(new xn7((Object) a0, false, (Object) tx3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        xub xubVar;
        evb evbVar;
        fvb fvbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        xub xubVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (xubVar2 = this.z1) != null) {
            xubVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (xubVar = this.z1) != null) {
            xubVar.H0.setLayerType(0, null);
        }
        up8 up8Var = this.G1;
        if (up8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            up8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            evb evbVar2 = this.v1;
            if (evbVar2 != null) {
                evbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (evbVar = this.v1) != null) {
            evbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            evb evbVar3 = this.v1;
            evbVar3.y = null;
            k83 k83Var = evbVar3.f;
            k83Var.P = null;
            k83Var.d = null;
            k83Var.N = false;
            evbVar3.d.setVisibility(8);
            evbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            fvb fvbVar2 = this.w1;
            if (fvbVar2 != null) {
                fvbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (fvbVar = this.w1) != null) {
            fvbVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            fvb fvbVar3 = this.w1;
            fvbVar3.b = null;
            k83 k83Var2 = fvbVar3.h;
            k83Var2.P = null;
            k83Var2.d = null;
            k83Var2.N = false;
            fvbVar3.e.setVisibility(8);
            fvbVar3.setVisibility(8);
        }
    }

    public final void R(nvb nvbVar) {
        zz n;
        rvb rvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (pq7.v1(i).A2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rvbVar = this.n) != null && rvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, rvbVar, layoutParams);
            windowManager.addView(rvbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = pq7.v1(i).R1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (nvbVar != null) {
            this.J = nvbVar;
            this.N = nvbVar.a;
            rectF.set(nvbVar.c);
            this.K = nvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        e(1.0f, true, new bub(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(mvb mvbVar, bsb bsbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (pq7.v1(i2).A2()) {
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
        this.O1 = bsbVar;
        this.S1 = bsbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (mvbVar != null) {
            this.J = mvbVar;
            this.N = mvbVar.a;
            rectF.set(mvbVar.c);
            this.K = mvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        bsb bsbVar2 = this.O1;
        if (bsbVar2 != null) {
            this.g1.setText(bsbVar2.C0);
        }
        K(new bub(this, (byte) 2), j);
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
        g76 g76Var;
        ivb ivbVar = this.b1;
        if (ivbVar != null) {
            ivbVar.x(4, true);
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null && (g76Var = jvbVar.Y0) != null) {
            g76Var.v();
            jvbVar.Y0 = null;
        }
        z19 z19Var = new z19((e) new zub(this, (byte) 1), 14, false);
        z19Var.setOnDismissListener(new lub(this, (byte) 1));
        z19Var.show();
    }

    public final void U(mvb mvbVar, bsb bsbVar) {
        int i;
        boolean z;
        int i2;
        zz n;
        rvb rvbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (pq7.v1(i3).A2()) {
            i5.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rvbVar = this.n) != null && rvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cn.w3(windowManager, rvbVar, layoutParams);
            windowManager.addView(rvbVar, layoutParams);
            g0();
        }
        this.O1 = bsbVar;
        ytb.a(i3, bsbVar);
        bsb bsbVar2 = this.O1;
        if (bsbVar2 != null && bsbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (bsbVar2 != null && bsbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = pq7.v1(i3).R1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (mvbVar != null) {
            this.J = mvbVar;
            this.N = mvbVar.a;
            rectF.set(mvbVar.c);
            this.K = mvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cn.q;
            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
            this.K = cn.M(8.0f);
        }
        lvb lvbVar = this.r;
        lvbVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        lvbVar.setTranslationX(0.0f);
        lvbVar.setTranslationY(0.0f);
        lvbVar.b(0.0f);
        lvbVar.setScaleX(1.0f);
        lvbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cn.i2(this.b);
        bsb bsbVar3 = this.O1;
        if (bsbVar3 != null) {
            this.g1.setText(bsbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bub(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        fs9 fs9Var = this.A1;
        if (fs9Var != null) {
            fs9Var.bringToFront();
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
        qqc qqcVar = this.t1;
        if (qqcVar != null) {
            qqcVar.bringToFront();
        }
        up8 up8Var = this.G1;
        if (up8Var != null) {
            up8Var.bringToFront();
        }
        mp8 mp8Var = this.I1;
        if (mp8Var != null) {
            mp8Var.bringToFront();
        }
        op8 op8Var = this.J1;
        if (op8Var != null) {
            op8Var.bringToFront();
        }
        o39 o39Var = this.s1;
        if (o39Var != null) {
            o39Var.bringToFront();
        }
        bf1 bf1Var = this.u1;
        if (bf1Var != null) {
            bf1Var.bringToFront();
        }
    }

    public final void W(bsb bsbVar, boolean z) {
        File file;
        View view;
        float f;
        bsb bsbVar2;
        boolean z2;
        int i;
        if (bsbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = bsbVar.O0;
            } else {
                file = bsbVar.N0;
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
            j0d textureView = this.b1.getTextureView();
            if (bsbVar.K && !bsbVar.u && textureView != null) {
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
            File file2 = bsbVar.Q0;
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
                    tk4.g(e, true);
                }
            }
            File file3 = bsbVar.P0;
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
                    tk4.g(e2, true);
                }
            }
            xub xubVar = this.z1;
            if (xubVar != null && xubVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                xub xubVar2 = this.z1;
                xubVar2.m0 = true;
                td8 td8Var = xubVar2.v0;
                td8Var.a = true;
                td8Var.draw(canvas);
                xub xubVar3 = this.z1;
                xubVar3.v0.a = false;
                xubVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = bsb.w(this.c, "jpg");
            if (z) {
                bsbVar2 = bsbVar;
                z2 = z;
                Utilities.g.b(new oo7(this, createBitmap, z2, w, bsbVar2, (byte) 23));
            } else {
                bsbVar2 = bsbVar;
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
                    tk4.g(e3, true);
                }
            }
            if (!z2) {
                bsbVar2.N0 = w;
            }
            bsbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        zz n;
        int size;
        char c;
        View[] viewPages;
        int i;
        otc[] otcVarArr;
        wtb wtbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (wtbVar != null) {
            wtbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        tz0 tz0Var = tz0.APP_ERROR;
        if (z) {
            cx3 cx3Var = this.i1;
            cx3Var.getClass();
            cx3Var.c(xo6.N0("VideoConvertFail"));
            tz0Var.a();
            m39 m39Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cn.E3(i2, m39Var, null);
            return;
        }
        jvb jvbVar = this.g1;
        if (jvbVar != null && jvbVar.o()) {
            tz0Var.a();
            kp kpVar = jvbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            cn.E3(i3, kpVar, null);
            jvbVar.e();
            return;
        }
        bsb bsbVar = this.O1;
        int i4 = this.c;
        if ((bsbVar == null || (!bsbVar.g && bsbVar.J0 == 0)) && (n = pq7.v1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = pq7.v1(i4).q5();
        cb3 cb3Var = this.a;
        char c2 = 1;
        if (jvbVar != null && !this.O1.D0) {
            CharSequence text = jvbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((d7c[]) spannable.getSpans(0, text.length(), d7c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d61(this.n, cb3Var).Q(2131624361, 36, cn.R2(xo6.M0(2131744028, null), l8c.Rc, 0, new mub(this, (byte) 2), cb3Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    cn.E3(i5, jvbVar, null);
                    return;
                }
            }
        }
        bsb bsbVar2 = this.O1;
        if (!bsbVar2.g && bsbVar2.J0 == 0) {
            if (this.R != 0) {
                bsbVar2.v0 = pq7.v1(i4).m1(this.R);
            }
            ivb ivbVar = this.b1;
            ivbVar.x(3, true);
            wtb wtbVar2 = new wtb(this.b, this.O1.I0, cb3Var);
            wtbVar2.N0(this.O1.E0);
            wtbVar2.M0(this.O1.v0);
            wtbVar2.y1 = this.Q;
            wtbVar2.N1 = new dub(this, (byte) 15);
            wtbVar2.A0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            wtbVar2.J0(size);
            wtbVar2.H0(false);
            CharSequence text2 = jvbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (otc otcVar : (otc[]) ((Spanned) text2).getSpans(0, text2.length(), otc.class)) {
                    if (otcVar != null) {
                        try {
                            TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(Long.parseLong(otcVar.getURL())));
                            if (a2 != null && !uwc.D(a2) && uwc.p(a2) != null && !arrayList2.contains(a2)) {
                                arrayList2.add(uwc.p(a2));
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
                            TLObject f2 = pq7.v1(i4).f2(charSequence);
                            if (f2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) f2;
                                if (!user.bot && !uwc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !uwc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject f22 = pq7.v1(i8).f2(charSequence2);
                    if (f22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) f22;
                        if (!user2.bot && !uwc.D(user2) && user2.id != 777000 && !uwc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            wtbVar2.L1 = arrayList2;
            wtbVar2.P1 = new dub(this, (byte) 16);
            wtbVar2.Q1 = new dub(this, (byte) 17);
            wtbVar2.M1 = new iub(this, (byte) 11);
            this.u0 = wtbVar2;
            bsb bsbVar3 = this.O1;
            if (bsbVar3.K) {
                if (ivbVar != null && !bsbVar3.f0 && this.j0 != 2) {
                    bsbVar3.e0 = ivbVar.getCurrentPosition();
                    kyc dubVar = new dub(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = ivbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    ivbVar.g(dubVar, viewArr);
                }
                wtb wtbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                bub bubVar = new bub(this, (byte) 28);
                if (bitmap != null) {
                    wtbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                wtbVar3.U1 = bitmapDrawable;
                wtbVar3.V1 = bubVar;
                gu1 gu1Var = wtbVar3.k1;
                if (gu1Var != null) {
                    for (View view3 : gu1Var.getViewPages()) {
                        if (view3 instanceof rtb) {
                            rtb rtbVar = (rtb) view3;
                            rtbVar.h(false);
                            rtbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new lub(this, (byte) 0));
            this.u0.show();
            return;
        }
        bsbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(ovb ovbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (ovbVar != null) {
            this.J = ovbVar;
            this.N = ovbVar.a;
            rectF.set(ovbVar.c);
            this.K = ovbVar.b;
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
                    sr2 sr2Var = new sr2(new ColorDrawable(-14540254), mutate);
                    int M = cn.M(64.0f);
                    int M2 = cn.M(64.0f);
                    sr2Var.e = M;
                    sr2Var.f = M2;
                    this.E0.setCameraThumb(sr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = l8c.F5;
                        alertDialog$Builder.l(2131624137, 72, l8c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder W2 = cn.W2(xo6.M0(2131746870, null));
                        ef efVar = alertDialog$Builder.a;
                        efVar.X = W2;
                        alertDialog$Builder.j(xo6.M0(2131746862, null), new iub(this, (byte) 5));
                        alertDialog$Builder.g(xo6.M0(2131751695, null), null);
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
                    CameraController.getInstance().initCamera(new bub(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = x35.a().c;
        nub nubVar = this.D2;
        if (!arrayList.contains(nubVar)) {
            arrayList.add(nubVar);
        }
        int i = this.c;
        j38.f(i).a(this, j38.H5);
        j38.f(i).a(this, j38.e3);
    }

    public final void b0(Runnable runnable) {
        yub yubVar = this.F0;
        if (yubVar != null && yubVar.getTextureView() != null) {
            try {
                Utilities.i.b(new fpb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 7));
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
        lvb lvbVar = this.r;
        float f = lvbVar.a;
        float f2 = lvbVar.b;
        lvbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new k12(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(m93.h);
        this.n2.addListener(new uub(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new wub(this, (byte) 1)).setListener(new qy(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(m93.h).start();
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
        sx3 sx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            p35 p35Var = this.Q0;
            if (p35Var == null) {
                if (z) {
                    s(false);
                }
                p35Var = this.Q0;
                if (p35Var == null) {
                    return;
                }
            }
            if (p35Var.b0) {
                this.u2 = new eub(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            g9b g9bVar = this.s2;
            if (g9bVar != null) {
                g9bVar.d();
                this.s2 = null;
            }
            p35 p35Var2 = this.Q0;
            if (p35Var2 == null) {
                if (z) {
                    s(false);
                }
                p35Var2 = this.Q0;
                if (p35Var2 == null) {
                    return;
                }
            }
            p35Var2.O = false;
            if (z && (sx3Var = this.R0) != null) {
                sx3Var.a(false);
            }
            int i2 = 4;
            lvb lvbVar = this.r;
            if (lvbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                lvbVar.setImportantForAccessibility(i);
            }
            p35 p35Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            p35Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            rvb rvbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (rvbVar.getHeight() - this.Q0.h()) + (cn.n * 2.5f);
            }
            rvbVar.getHeight();
            p35 p35Var4 = this.Q0;
            p35Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                g9b g9bVar2 = new g9b(p35Var4, g9b.p, height);
                this.s2 = g9bVar2;
                g9bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new q52(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new jub(this, (byte) 0));
                this.r2.addListener(new uub(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(m93.h);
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
            tk4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        lvb lvbVar = this.r;
        if (z) {
            this.T.d();
            j38.e().k(j38.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new jub(this, (byte) 5));
            this.I.addListener(new kt4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(m93.h);
            } else if (f <= 0.0f && lvbVar.a >= cn.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(m93.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(m93.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new mg4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        lvbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        nec necVar = this.I0;
        necVar.clearAnimation();
        yub yubVar = this.F0;
        if ((yubVar != null && yubVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(necVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    necVar.setContentDescription(xo6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            necVar.setContentDescription(xo6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                necVar.setContentDescription(xo6.M0(2131754909, null));
                i = 2131231766;
            }
            necVar.setContentDescription(xo6.M0(2131754910, null));
            i = 2131231765;
        }
        if (necVar.n != i) {
            necVar.n = i;
            ValueAnimator valueAnimator = necVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                necVar.r = null;
            }
            necVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(necVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        vp2 vp2Var;
        if (z) {
            ws5 ws5Var = this.p1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            ws5 ws5Var2 = this.q1;
            if (ws5Var2 != null) {
                ws5Var2.f(true);
            }
            ws5 ws5Var3 = this.o1;
            if (ws5Var3 != null) {
                ws5Var3.f(true);
            }
            ws5 ws5Var4 = this.a1;
            if (ws5Var4 != null) {
                ws5Var4.f(true);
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
        if (z && (vp2Var = this.M0) != null && vp2Var.e) {
            vp2Var.a(false, z2);
        }
        m0(z2);
        pub pubVar = this.U0;
        ss5 ss5Var = this.Y0;
        ss5 ss5Var2 = this.X0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ss5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ss5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ss5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = cn.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ss5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(pubVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = cn.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(pubVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(m93.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ss5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = cn.M(16.0f);
        }
        ss5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        ss5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(16.0f);
        }
        ss5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        pubVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = cn.M(16.0f);
        }
        pubVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        vj9 vj9Var = this.j1;
        if (vj9Var == null) {
            vj9 vj9Var2 = new vj9(2131624107, cn.M(28.0f), cn.M(28.0f), true, null);
            this.j1 = vj9Var2;
            vj9Var2.J *= 1.5f;
            vj9Var = vj9Var2;
        }
        this.k1.setAnimation(vj9Var);
        vj9 vj9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            vj9Var3.J(i, false, false);
        } else if (z) {
            if (vj9Var3.e0 > 20) {
                vj9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = vj9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                vj9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        bsb bsbVar;
        Runnable runnable2;
        ivb ivbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        wp8 wp8Var = this.F1;
        if (wp8Var != null && (bsbVar = this.O1) != null) {
            bsbVar.j |= wp8Var.a();
            bsb bsbVar2 = this.O1;
            wp8 wp8Var2 = this.F1;
            File file = bsbVar2.Z0;
            if (file != null) {
                file.delete();
                bsbVar2.Z0 = null;
            }
            c27 savedFilterState = wp8Var2.getSavedFilterState();
            bsbVar2.a1 = savedFilterState;
            if (!bsbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = wp8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = bsbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, bsbVar2.k0 / 2.0f, bsbVar2.l0 / 2.0f);
                        matrix.postRotate(-bsbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        bsbVar2.n0.preScale(bsbVar2.k0 / createBitmap.getWidth(), bsbVar2.l0 / createBitmap.getHeight());
                        bsbVar2.k0 = createBitmap.getWidth();
                        bsbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = bsbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            bsbVar2.Z0.delete();
                        }
                        String k = bsb.k(bsbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = bsbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        bsbVar2.Z0 = bsb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(bsbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new sp7(bsbVar2, createBitmap, z, runnable2, (byte) 17));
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
                bsb bsbVar3 = this.O1;
                if (!bsbVar3.K && (ivbVar = this.b1) != null) {
                    ivbVar.set(bsbVar3);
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
            gvb gvbVar = this.l0;
            if (gvbVar.getMeasuredWidth() > 0 && gvbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, gvbVar.getMeasuredWidth() / 2.0f, gvbVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(gvbVar.getMeasuredWidth() / gvbVar.getMeasuredHeight(), gvbVar.getMeasuredHeight() / gvbVar.getMeasuredWidth(), gvbVar.getMeasuredWidth() / 2.0f, gvbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / gvbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / gvbVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(gvbVar.getMeasuredWidth() / this.O1.i0, gvbVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(zz zzVar, boolean z) {
        if (this.E2) {
            return;
        }
        rh6 rh6Var = new rh6(zzVar.b(), this.c, null, this.b, new zub(this, (byte) 0));
        rh6Var.R1 = A();
        rh6Var.setOnDismissListener(new oz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        rh6Var.show();
    }

    public final void i() {
        qm8 qm8Var;
        if (this.N) {
            gvb gvbVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(gvbVar.getLeft(), gvbVar.getTop(), gvbVar.getMeasuredWidth(), gvbVar.getMeasuredHeight());
            lvb lvbVar = this.r;
            rectF.offset(lvbVar.getX(), lvbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cn.Z1(f, rectF2, rectF, rectF3);
            gvbVar.setAlpha(this.M);
            gvbVar.setTranslationX((rectF3.left - gvbVar.getLeft()) - lvbVar.getX());
            gvbVar.setTranslationY((rectF3.top - gvbVar.getTop()) - lvbVar.getY());
            ovb ovbVar = this.J;
            if (ovbVar != null && (qm8Var = ovbVar.f) != null) {
                qm8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            gvbVar.setScaleX(rectF3.width() / gvbVar.getMeasuredWidth());
            gvbVar.setScaleY(rectF3.height() / gvbVar.getMeasuredHeight());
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
            w3d w3dVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = w3dVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(m93.h).withEndAction(new eub(this, z, (byte) 2)).start();
                return;
            }
            w3dVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        urd urdVar = this.Z0;
        if (urdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cn.r(runnable);
            }
            mub mubVar = new mub(this, (byte) 0);
            this.i2 = mubVar;
            cn.h3(mubVar, 2000L);
        } else if (urdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            urdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                urdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(urdVar, property, f));
            this.j2.addListener(new kua((byte) 4, this, z));
            this.j2.start();
            if (z) {
                mub mubVar2 = new mub(this, (byte) 1);
                this.i2 = mubVar2;
                cn.h3(mubVar2, 2000L);
            }
        }
    }

    public final void k() {
        bsb bsbVar;
        boolean z;
        if (this.z1 != null && (bsbVar = this.O1) != null && bsbVar.u) {
            File file = bsbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                bsbVar = this.O1;
                bsbVar.W0 = null;
            }
            bsbVar.W0 = bsb.w(this.c, "webp");
            xub xubVar = this.z1;
            bsb bsbVar2 = this.O1;
            ArrayList arrayList = bsbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = xubVar.k0(arrayList, false, false, true, z, bsbVar2);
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
                tk4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    tk4.g(e3, true);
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
        wtb wtbVar = this.u0;
        if (wtbVar != null) {
            wtbVar.dismiss();
            this.u0 = null;
        }
        wtb wtbVar2 = new wtb(this.b, 86400, this.a);
        wtbVar2.L0();
        wtbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            if (this.R != 0) {
                inputPeer = pq7.v1(this.c).m1(this.R);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        wtbVar2.M0(inputPeer);
        wtbVar2.y1 = this.Q;
        wtbVar2.N1 = new dub(this, (byte) 19);
        wtbVar2.A0(false);
        wtbVar2.J0(1);
        wtbVar2.H0(false);
        wtbVar2.P1 = new dub(this, (byte) 20);
        wtbVar2.M1 = new iub(this, (byte) 12);
        this.u0 = wtbVar2;
        wtbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.l0(int, boolean, boolean):void");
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
        jf6 jf6Var = this.H;
        if (jf6Var != null) {
            jf6Var.b(!z);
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
        yub yubVar;
        byte b = this.j0;
        vp2 vp2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !vp2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        hvb hvbVar = this.E0;
        boolean i = hvbVar.i();
        wp2 wp2Var = this.K0;
        wp2Var.setSelected(i);
        if (vp2Var != null && vp2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !vp2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (yubVar = this.F0) != null && yubVar.a && !vp2Var.e && !hvbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !vp2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(wp2Var, z6, z);
        c0(this.L0, vp2Var.e, z);
        if (hvbVar.i()) {
            f = hvbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = vp2Var.e;
        ws5 ws5Var = this.r1;
        if (z9) {
            ws5Var.y();
        } else {
            ws5Var.f(true);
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
            this.x2 = pq7.f1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = pq7.f1().getFloat("frontflash_warmth", 0.9f);
            nt4 nt4Var = this.s;
            nt4Var.o = f;
            nt4Var.n = nt4.f(f);
            nt4Var.g();
            nt4Var.p = pq7.f1().getFloat("frontflash_intensity", 1.0f);
            nt4Var.i();
        }
    }

    public final void n0() {
        nec necVar = this.L0;
        necVar.setTranslationX(-0.0f);
        float alpha = (necVar.getAlpha() * cn.M(46.0f)) + 0.0f;
        oec oecVar = this.J0;
        oecVar.setTranslationX(-alpha);
        float alpha2 = (oecVar.getAlpha() * cn.M(46.0f)) + alpha;
        wp2 wp2Var = this.K0;
        wp2Var.setTranslationX(-alpha2);
        float alpha3 = (wp2Var.getAlpha() * cn.M(46.0f)) + alpha2;
        nec necVar2 = this.I0;
        necVar2.setTranslationX(-alpha3);
        float alpha4 = necVar2.getAlpha();
        lt4 lt4Var = this.r0;
        lt4Var.setTranslationX(0.0f);
        float alpha5 = lt4Var.getAlpha();
        float M = (alpha4 * cn.M(46.0f)) + alpha3 + cn.M(8.0f);
        hy hyVar = this.M0.a;
        hyVar.setPadding((int) ((alpha5 * cn.M(46.0f)) + 0.0f + cn.M(8.0f)), 0, (int) M, 0);
        hyVar.invalidate();
    }

    public final void o() {
        yub yubVar = this.F0;
        boolean z = false;
        if (yubVar != null && yubVar.getTextureView() != null) {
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
        vj9 vj9Var = this.l1;
        if (vj9Var != null) {
            int[] iArr = vj9Var.e;
            bsb bsbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (bsbVar != null && bsbVar.y0) {
                    i2 = iArr[0];
                }
                vj9Var.L(i2);
                vj9 vj9Var2 = this.l1;
                if (vj9Var2 != null) {
                    vj9Var2.start();
                    return;
                }
                return;
            }
            if (bsbVar != null && bsbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            vj9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            wtb wtbVar = this.u0;
            if (wtbVar != null) {
                wtbVar.dismiss();
                this.u0 = null;
            }
            bsb bsbVar = this.O1;
            long j = 0;
            if (bsbVar != null && !bsbVar.h) {
                if ((this.w && bsbVar.g) || bsbVar.b != 0) {
                    bsbVar.j = false;
                }
                bsbVar.i(false);
            }
            this.O1 = null;
            hyc hycVar = this.V;
            ivb ivbVar = this.b1;
            if (hycVar != null && ivbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                m2d m2dVar = ivbVar.H;
                if (m2dVar != null) {
                    m2dVar.f0();
                    ivbVar.H.l0();
                    ivbVar.H = null;
                }
                m2d m2dVar2 = ivbVar.y;
                if (m2dVar2 != null) {
                    j = m2dVar2.S();
                    ivbVar.y.f0();
                    ivbVar.y.l0();
                    ivbVar.y = null;
                }
                m2d m2dVar3 = ivbVar.e;
                if (m2dVar3 != null) {
                    j = m2dVar3.S();
                    ivbVar.e.f0();
                    ivbVar.e.l0();
                    ivbVar.e = null;
                }
                hycVar.a(Long.valueOf(j), new eub(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (ivbVar != null && !z) {
                ivbVar.set(null);
            }
            e(0.0f, z, new bub(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            x35.a().c(this.D2);
            int i = this.c;
            j38.f(i).n(this, j38.H5);
            j38.f(i).n(this, j38.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        bub bubVar = new bub(this, (byte) 3);
        xub xubVar = this.z1;
        bsb bsbVar = this.O1;
        if (xubVar != null && bsbVar != null) {
            bsbVar.f();
            boolean l0 = xubVar.l0();
            boolean z = xubVar.s0.getPainting().E;
            Utilities.g.b(new ooa(this, xubVar, bsbVar.i0, bsbVar.j0, bsbVar, z, l0, bubVar, (byte) 1));
            return;
        }
        bubVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new yub(this, activity, pq7.f1().getBoolean("stories_camera", false));
            nn9 nn9Var = this.S0;
            float f = 0.0f;
            if (nn9Var != null) {
                nn9Var.k0 = 0.0f;
                nn9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new iub(this, (byte) 0));
            oec oecVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(oecVar, z, true);
            wp2 wp2Var = this.K0;
            if (!this.F0.a) {
                f = cn.M(46.0f);
            }
            wp2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (pq7.f1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                pq7.f1().edit().putInt("storyhint2", pq7.f1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!wy3.g0(this.F0.getContext()) || !pq7.f1().getBoolean("dualcam", wy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && pq7.f1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            lf1 lf1Var = this.G0;
            if (lf1Var == null) {
                lf1Var = new lf1(activity, new dub(this, (byte) 4));
                this.G0 = lf1Var;
            }
            lf1Var.a(this.F0);
            hca hcaVar = this.H0;
            if (hcaVar != null) {
                hvb hvbVar = this.E0;
                Object blurRenderNode = hvbVar.getBlurRenderNode();
                hcaVar.J = hvbVar;
                hcaVar.K = blurRenderNode;
                hcaVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        yub yubVar;
        if ((this.T1 || this.U1) && (yubVar = this.F0) != null && yubVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        bsb bsbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (bsbVar = this.O1) != null) {
            boolean z = bsbVar.K;
            ivb ivbVar = this.b1;
            c27 c27Var = null;
            if (!z) {
                if (bsbVar.Z0 == null) {
                    q = ivbVar.getPhotoBitmap();
                } else {
                    iub iubVar = new iub(this, (byte) 4);
                    Point point = cn.q;
                    q = bsb.q(iubVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                j0d textureView = ivbVar.getTextureView();
                int orientation = ivbVar.getOrientation();
                bsb bsbVar2 = this.O1;
                if (bsbVar2 != null) {
                    c27Var = bsbVar2.a1;
                }
                wp8 wp8Var = new wp8(this.b, textureView, bitmap, null, orientation, c27Var, null, 0, false, false, this.v0, this.a);
                this.F1 = wp8Var;
                this.r.addView(wp8Var);
                up8 up8Var = this.G1;
                if (up8Var != null) {
                    up8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                ivbVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                mp8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                gvb gvbVar = this.l0;
                if (blurControl != null) {
                    gvbVar.addView(blurControl);
                }
                op8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    gvbVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new cub(this, (byte) 1));
                this.F1.getCancelTextView().setOnClickListener(new cub(this, (byte) 2));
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
        p35 p35Var = this.Q0;
        hvb hvbVar = this.E0;
        if (p35Var != null) {
            if (hvbVar != null && hvbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            p35 p35Var2 = this.Q0;
            if (z3 != p35Var2.T) {
                p35Var = p35Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (p35Var != null) {
            v();
        }
        q17 q17Var = this.q2;
        boolean z4 = !z;
        if (hvbVar != null && hvbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        p35 p35Var3 = new p35(this, this.c, this.b, this.a, q17Var, z, z4, z2);
        this.Q0 = p35Var3;
        p35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(hvbVar.i());
        this.Q0.setMaxCount(Math.min(10, rp2.b() - hvbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new bub(this, (byte) 17));
        this.Q0.setOnSelectListener(new it2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new xu6(this, (byte) 2));
        ci6 ci6Var = this.p2;
        if (ci6Var != null) {
            w52 w52Var = this.Q0.e;
            w52Var.B = ci6Var;
            w52Var.k0();
        }
        this.n.addView(this.Q0, mgf.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svb.t():void");
    }

    public final void u(boolean z) {
        lf1 lf1Var = this.G0;
        if (lf1Var != null) {
            lf1Var.f = null;
            Utilities.e.a((fg9) lf1Var.h);
            this.G0 = null;
            hvb hvbVar = this.E0;
            if (hvbVar != null) {
                hvbVar.c.b(null);
            }
        }
        hca hcaVar = this.H0;
        if (hcaVar != null) {
            hcaVar.J = null;
            hcaVar.K = null;
            hcaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new bub(this, (byte) 9));
                return;
            }
            b0(new bub(this, (byte) 10));
            this.F0.destroy(true, null);
            cn.F2(this.F0);
            hvb hvbVar2 = this.E0;
            if (hvbVar2 != null) {
                hvbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        p35 p35Var = this.Q0;
        if (p35Var == null) {
            return;
        }
        this.n.removeView(p35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        g9b g9bVar = this.s2;
        if (g9bVar != null) {
            g9bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        wp8 wp8Var = this.F1;
        if (wp8Var == null) {
            return;
        }
        wp8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        gvb gvbVar = this.l0;
        if (textureView != null) {
            gvbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        mp8 mp8Var = this.I1;
        if (mp8Var != null) {
            gvbVar.removeView(mp8Var);
            this.I1 = null;
        }
        op8 op8Var = this.J1;
        if (op8Var != null) {
            gvbVar.removeView(op8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        xub xubVar = this.z1;
        if (xubVar != null) {
            xubVar.v0.removeAllViews();
            xub xubVar2 = this.z1;
            kf1 kf1Var = xubVar2.Q1;
            if (kf1Var != null) {
                kf1Var.b.e();
                lf1 lf1Var = kf1Var.c;
                if (lf1Var != null) {
                    lf1Var.e();
                    kf1Var.c = null;
                }
            }
            xubVar2.s0.h();
            xubVar2.v0.setVisibility(8);
            xubVar2.u0.setVisibility(8);
            xubVar2.i0.postRunnable(new hz6((byte) 11));
            nd8 nd8Var = xubVar2.U1;
            if (nd8Var != null) {
                nd8Var.dismiss();
            }
            mr2 mr2Var = xubVar2.z1;
            if (mr2Var != null) {
                mr2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            fs9 fs9Var = this.A1;
            gvb gvbVar = this.l0;
            if (fs9Var != null) {
                gvbVar.removeView(fs9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                gvbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                gvbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                gvbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                gvbVar.removeView(view4);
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
