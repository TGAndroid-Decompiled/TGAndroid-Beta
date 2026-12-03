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
public final class nhb implements zr7 {
    public static nhb H2;
    public rm2 A0;
    public View A1;
    public final igb A2;
    public final bhb B0;
    public View B1;
    public boolean B2;
    public sgb C0;
    public be8 C1;
    public boolean C2;
    public gd1 D0;
    public final zd8 D1;
    public boolean D2;
    public final a66 E;
    public final mz9 E0;
    public TextureView E1;
    public xgb E2;
    public ValueAnimator F;
    public final lzb F0;
    public rd8 F1;
    public float F2;
    public ihb G;
    public final mzb G0;
    public td8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final lzb I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final tmc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public vdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public zw4 N0;
    public long N1;
    public long O;
    public ws3 O0;
    public boolean O1;
    public boolean P;
    public final db9 P0;
    public int P1;
    public final bo Q;
    public final a61 Q0;
    public boolean Q1;
    public Runnable R;
    public final kgb R0;
    public boolean R1;
    public mic S;
    public final gn4 S0;
    public boolean S1;
    public int T;
    public final gn4 T0;
    public boolean T1;
    public int U;
    public final ak5 U0;
    public float U1;
    public int V;
    public final ak5 V0;
    public int V1;
    public boolean W;
    public final iad W0;
    public boolean W1;
    public boolean X;
    public final ek5 X0;
    public boolean X1;
    public boolean Y;
    public final chb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final hyb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kmc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final or8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final dhb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final jgb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final gs3 f1;
    public Runnable f2;
    public byte g0;
    public k79 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final n79 h1;
    public heb h2;
    public final ahb i0;
    public k79 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final y81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ek5 l1;
    public boolean l2;
    public final aeb m0;
    public final ek5 m1;
    public t86 m2;
    public final mhb n;
    public final FrameLayout n0;
    public final ek5 n1;
    public as6 n2;
    public final gn4 o0;
    public final ek5 o1;
    public ValueAnimator o2;
    public final s7a p0;
    public final pr8 p1;
    public mva p2;
    public final tra q0;
    public final hbc q1;
    public Boolean q2;
    public final fhb r;
    public rfb r0;
    public wc1 r1;
    public zfb r2;
    public final in4 s;
    public final qm0 s0;
    public ygb s1;
    public AnimatorSet s2;
    public final l10 t0;
    public zgb t1;
    public boolean t2;
    public final xv8 u0;
    public final hyb u1;
    public int u2;
    public boolean v0;
    public final a61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public rgb w1;
    public jhb w2;
    public long x;
    public String x0;
    public yf9 x1;
    public boolean x2;
    public ehb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public wfb y2;
    public pfb z0;
    public View z1;
    public en3 z2;

    public nhb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        w73 w73Var = new w73();
        this.a = w73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new bo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new pfb();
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
        ngb ngbVar = new ngb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new gx4() {
            @Override
            public final void a(dx4 dx4Var, int[] iArr) {
                db9 db9Var = nhb.this.P0;
                if (db9Var != null) {
                    db9Var.h();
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
        ol.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        mhb mhbVar = new mhb(this, activity);
        this.n = mhbVar;
        dgb dgbVar = new dgb(this, (byte) 7);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(mhbVar, dgbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        in4 in4Var = new in4(activity, windowManager, this.n, layoutParams);
        this.s = in4Var;
        in4Var.a(new vgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        mhb mhbVar2 = this.n;
        fhb fhbVar = new fhb(this, activity);
        this.r = fhbVar;
        mhbVar2.addView(fhbVar);
        fhb fhbVar2 = this.r;
        ahb ahbVar = new ahb(this, activity);
        this.i0 = ahbVar;
        fhbVar2.addView(ahbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new qm0(this.i0);
        this.t0 = new Object();
        fhb fhbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        fhbVar3.addView(frameLayout);
        fhb fhbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        fhbVar4.addView(frameLayout2);
        fhb fhbVar5 = this.r;
        aeb aebVar = new aeb((byte) 1, activity, this);
        this.m0 = aebVar;
        fhbVar5.addView(aebVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        fhb fhbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        fhbVar6.addView(frameLayout3);
        t31.a(this.n, new nz((byte) 16));
        bhb bhbVar = new bhb(this, activity, this.s0, this.r, w73Var);
        this.B0 = bhbVar;
        mhb mhbVar3 = this.n;
        Objects.requireNonNull(mhbVar3);
        bhbVar.setCancelGestures(new ncb(mhbVar3, (byte) 7));
        this.B0.setResetState(new wfb(this, (byte) 22));
        this.i0.addView(this.B0, sye.e(-1, -1, 119));
        this.B0.setOnClickListener(new xfb(this, (byte) 14));
        ahb ahbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        ahbVar2.setBackgroundColor(i2);
        ahb ahbVar3 = this.i0;
        fj fjVar = znc.a;
        ahbVar3.setOutlineProvider(new xnc(0, ol.M(12.0f)));
        this.i0.setClipToOutline(true);
        wfb wfbVar = new wfb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        j63 j63Var = j63.h;
        view.s = new tm((View) view, 0L, 350L, j63Var);
        view.J = new u58(view, (byte) 11);
        view.y = wfbVar;
        this.D1 = view;
        chb chbVar = new chb(this, activity, this.s0, this.t0);
        this.Y0 = chbVar;
        chbVar.setCollageView(this.B0);
        chb chbVar2 = this.Y0;
        chbVar2.w = new wfb(this, (byte) 24);
        chbVar2.setOnTapListener(new wfb(this, (byte) 25));
        this.Y0.setVisibility(8);
        chb chbVar3 = this.Y0;
        chbVar3.O = new wfb(this, (byte) 26);
        this.i0.addView(chbVar3, sye.e(-1, -1, 119));
        this.i0.addView(this.D1, sye.e(-1, -1, 119));
        mhb mhbVar4 = this.n;
        dhb dhbVar = new dhb(this, activity, mhbVar4, mhbVar4, this.r, w73Var, this.s0);
        this.d1 = dhbVar;
        dhbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new bqa((byte) 14));
        t31.a(this.m0, new sy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new yfb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new yfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new yfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new yfb(this, (byte) 7));
        xv8 xv8Var = new xv8((byte) 12, activity, this);
        this.u0 = xv8Var;
        this.r.addView(xv8Var);
        hyb hybVar = new hyb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = hybVar;
        hybVar.setOnTimelineClick(new wfb(this, (byte) 18));
        this.a1.setOnHeightChange(new wfb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kmc kmcVar = new kmc(activity);
        this.b1 = kmcVar;
        kmcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, sye.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, sye.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, sye.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        hyb hybVar2 = new hyb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = hybVar2;
        hybVar2.Y0 = true;
        hybVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, sye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        jgb jgbVar = new jgb(this, activity, w73Var, this.s0);
        this.e1 = jgbVar;
        jgbVar.setVisibility(8);
        this.m0.addView(this.e1, sye.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(of6.M0(2131754874, null));
        gn4 gn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        gn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        gn4 gn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        gn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(wtb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new xfb(this, (byte) 3));
        this.j0.addView(this.o0, sye.e(56, 56, 51));
        this.s.a(this.o0);
        s7a s7aVar = new s7a(activity, i);
        this.p0 = s7aVar;
        s7aVar.a(false, false);
        this.p0.setOnClickListener(new v29(this, activity, (byte) 28));
        this.j0.addView(this.p0, sye.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        tra traVar = new tra(activity);
        this.q0 = traVar;
        traVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ol.o());
        this.q0.l(of6.M0(2131746067, null), false);
        this.q0.getPaint().setShadowLayer(ol.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ol.M(144.0f));
        this.j0.addView(this.q0, sye.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, sye.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        yfb yfbVar = new yfb(this, (byte) 8);
        mhb mhbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = yfbVar;
        imageView2.a = i;
        imageView2.b = mhbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(wtb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new kj3(imageView2, (byte) 4));
        imageView2.f = new sj2(ol.M(18.0f), ol.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        ek5 ek5Var = new ek5(activity, 1);
        ek5Var.o(1.0f, -71.0f);
        ek5Var.d = 2000L;
        ek5Var.V = false;
        ek5Var.I.r(true, false);
        this.l1 = ek5Var;
        ek5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.l1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        n79 n79Var = this.h1;
        vdb vdbVar = this.L1;
        if (vdbVar != null && vdbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        n79Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(wtb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new xfb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        y81 y81Var = new y81(activity);
        this.k1 = y81Var;
        y81Var.setBackground(wtb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new xfb(this, (byte) 5));
        this.k0.addView(this.k1, sye.r(46, 56, 53));
        this.k0.addView(this.h1, sye.r(46, 56, 53));
        this.k0.addView(this.f1, sye.e(46, 56, 53));
        lzb lzbVar = new lzb(activity);
        this.F0 = lzbVar;
        lzbVar.setBackground(wtb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new xfb(this, (byte) 6));
        this.F0.setOnLongClickListener(new lt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, sye.e(56, 56, 53));
        mzb mzbVar = new mzb(activity);
        this.G0 = mzbVar;
        mzbVar.setContentDescription(of6.M0(2131754882, null));
        this.G0.setOnClickListener(new xfb(this, (byte) 7));
        boolean g0 = cu3.g0(activity);
        mzb mzbVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        mzbVar2.setVisibility(i4);
        mzb mzbVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mzbVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, sye.e(56, 56, 53));
        ?? lzbVar2 = new lzb(activity);
        this.H0 = lzbVar2;
        lzbVar2.setContentDescription(of6.M0(2131754891, null));
        this.H0.setBackground(wtb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new xfb(this, (byte) 8));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, sye.e(56, 56, 53));
        lzb lzbVar3 = new lzb(activity);
        this.I0 = lzbVar3;
        lzbVar3.setContentDescription(of6.M0(2131754890, null));
        this.I0.setBackground(wtb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new xfb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, sye.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new yfb(this, (byte) 9));
        this.j0.addView(this.J0, sye.e(-1, 56, 53));
        ek5 ek5Var2 = new ek5(activity, 1);
        ek5Var2.o(1.0f, -20.0f);
        ek5Var2.d = 5000L;
        ek5Var2.j(true);
        ek5Var2.u(of6.M0(2131744356, null));
        ek5Var2.r0 = new gya((byte) 4);
        this.m1 = ek5Var2;
        ek5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.m1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ek5 ek5Var3 = new ek5(activity, 2);
        ek5Var3.o(0.0f, 28.0f);
        ek5Var3.d = 5000L;
        ek5Var3.q(true);
        this.n1 = ek5Var3;
        this.j0.addView(ek5Var3, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ek5 ek5Var4 = new ek5(activity, 1);
        ek5Var4.o(1.0f, -20.0f);
        ek5Var4.d = 5000L;
        ek5Var4.u(of6.M0(2131744344, null));
        this.o1 = ek5Var4;
        ek5Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.o1, sye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new tm((View) view2, 0L, 250L, j63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        tn tnVar = new tn(false, true, true);
        view2.c = tnVar;
        tnVar.n(0.3f, 250L, j63Var);
        tnVar.w(ol.M(13.0f));
        tnVar.u(-1);
        tnVar.x(ol.o());
        tnVar.setCallback(view2);
        tnVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, sye.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.Q();
        db9 db9Var = new db9(activity);
        this.P0 = db9Var;
        db9Var.setDelegate(ngbVar);
        db9 db9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        db9Var2.o0 = -1.0f;
        db9Var2.p0 = z;
        db9Var2.invalidate();
        this.l0.addView(this.P0, sye.e(-1, 100, 87));
        this.s.a(this.P0);
        db9 db9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        db9Var3.e(true, f2);
        a61 a61Var = new a61(w73Var, activity, true);
        this.Q0 = a61Var;
        a61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(of6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, sye.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new xfb(this, (byte) 10));
        ek5 ek5Var5 = new ek5(activity, 3);
        ek5Var5.q(true);
        ek5Var5.u(of6.M0(2131744354, null));
        ek5Var5.h = ol.M(320.0f);
        ek5Var5.d = 5000L;
        ek5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ek5Var5;
        this.l0.addView(ek5Var5, sye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        iad iadVar = new iad(activity);
        this.W0 = iadVar;
        iadVar.N = false;
        iadVar.setAlpha(0.0f);
        this.l0.addView(this.W0, sye.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new dgb(this, (byte) 8));
        iad iadVar2 = this.W0;
        this.U1 = 0.0f;
        iadVar2.b(false, 0.0f);
        mz9 mz9Var = new mz9(activity, i, new wfb(this, (byte) 21));
        this.E0 = mz9Var;
        mz9Var.c = new yfb(this, (byte) 10);
        this.l0.addView(mz9Var, sye.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        kgb kgbVar = new kgb(this, activity);
        this.R0 = kgbVar;
        kgbVar.setOnSwitchModeListener(new yfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new yfb(this, (byte) 12));
        this.n0.addView(this.R0, sye.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(of6.M0(2131754747, null));
        this.S0.setImageResource(2131232794);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(wtb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, sye.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new xfb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(of6.M0(2131748533, null));
        this.T0.setImageResource(2131232795);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(wtb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, sye.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new xfb(this, (byte) 12));
        ak5 ak5Var = new ak5(activity);
        this.U0 = ak5Var;
        this.n0.addView(ak5Var, sye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ak5 ak5Var2 = new ak5(activity);
        this.V0 = ak5Var2;
        ak5Var2.a.t(of6.M0(2131744343, null), false, true);
        ak5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, sye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        a61 a61Var2 = new a61(w73Var, activity, true);
        a61Var2.setRoundRadius(24);
        this.v1 = a61Var2;
        a61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(of6.M0(2131744329, null), false, true);
        this.v1.setOnClickListener(new xfb(this, (byte) 13));
        this.n0.addView(this.v1, sye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, sye.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, of6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, of6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, of6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, of6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, of6.M0(2131754806, null));
        String M0 = of6.M0(2131745355, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        nr8 nr8Var = new nr8(frameLayout5, activity, M0, true);
        frameLayout5.c = nr8Var;
        nr8Var.setContentDescription(of6.M0(2131745355, null));
        frameLayout5.addView(frameLayout5.c, sye.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new yfb(this, (byte) 13));
        this.n0.addView(this.c1, sye.e(-1, 52, 23));
        hbc hbcVar = new hbc(activity);
        this.q1 = hbcVar;
        hbcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, sye.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        pr8 pr8Var = new pr8(activity, i, w73Var);
        this.p1 = pr8Var;
        this.i0.addView(pr8Var, sye.e(-1, -1, 119));
        m0(false);
    }

    public static nhb D(Activity activity, int i) {
        nhb nhbVar = H2;
        if (nhbVar != null && (nhbVar.b != activity || nhbVar.c != i)) {
            nhbVar.p(false);
            nhbVar = null;
            H2 = null;
        }
        if (nhbVar == null) {
            nhb nhbVar2 = new nhb(activity, i);
            H2 = nhbVar2;
            return nhbVar2;
        }
        return nhbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = z00.e(context, 2131232792);
        int M = ol.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new wgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        nhb nhbVar = H2;
        if (nhbVar != null) {
            nhbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        vdb vdbVar = this.L1;
        if (vdbVar != null) {
            return vdbVar.r();
        }
        return 1;
    }

    public final String B() {
        sgb sgbVar = this.C0;
        if (sgbVar != null && sgbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ws3 C() {
        if (this.O0 == null) {
            ws3 ws3Var = new ws3(this.b);
            this.O0 = ws3Var;
            this.l0.addView(ws3Var, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        sgb sgbVar = this.C0;
        if (sgbVar != null && sgbVar.getCameraSession() != null) {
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
            k79 k79Var = new k79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
            this.i1 = k79Var;
            k79Var.h = true;
            vdb vdbVar = this.L1;
            if (vdbVar != null && vdbVar.y0) {
                k79Var.I(35);
                this.i1.L(36);
            } else {
                k79Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int v0 = wtb.v0(wtb.J9, this.a);
            this.i1.M(v0, "Sunny");
            this.i1.M(v0, "Path 6");
            this.i1.M(v0, "Path");
            this.i1.M(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(wtb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new xfb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, sye.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        rgb rgbVar = this.w1;
        if (rgbVar == null) {
            return;
        }
        this.w2 = null;
        rgbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-ol.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(ol.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-ol.M(32.0f));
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
        zw4 zw4Var;
        if (!this.X && (zw4Var = this.N0) != null) {
            if (zw4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (ol.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + ol.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            heb hebVar = this.h2;
            if (hebVar != null) {
                ol.r(hebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new heb(this, runnable, (byte) 5);
            chb chbVar = this.Y0;
            chbVar.setAlpha(0.0f);
            chbVar.setVisibility(0);
            chbVar.n(this.L1, this.h2, j);
            chbVar.q(this.L1, false);
            ol.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.L():boolean");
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
        db9 db9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            db9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        dhb dhbVar = this.d1;
        aeb aebVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            aebVar.setVisibility(i8);
            dhbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kmc kmcVar = this.b1;
        chb chbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            aebVar.setVisibility(i5);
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
            chbVar.setVisibility(i6);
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
            hbc hbcVar = this.q1;
            hbcVar.setAlpha(0.0f);
            hbcVar.setVisibility(8);
            kmcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        zd8 zd8Var = this.D1;
        if (i2 == 1) {
            vdb vdbVar = this.L1;
            if (vdbVar == null || !vdbVar.n) {
                t();
                G();
            }
            if (zd8Var != null) {
                zd8Var.setAllowTouch(false);
            }
            chbVar.x(2, false);
            chbVar.x(3, false);
            chbVar.x(4, false);
            chbVar.x(5, false);
            chbVar.x(7, false);
            vdb vdbVar2 = this.L1;
            j = 0;
            if (vdbVar2 != null && vdbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            kmcVar.setVisibility(i4);
            aebVar.setAlpha(1.0f);
            aebVar.setTranslationY(0.0f);
            vdb vdbVar3 = this.L1;
            if (vdbVar3 == null || vdbVar3.J0 == 0) {
                i9 = 0;
            }
            dhbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ws3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            bf3 bf3Var = C.h;
            if (bf3Var != null) {
                ol.r(bf3Var);
            }
            bf3 bf3Var2 = new bf3(C, (byte) 18);
            C.h = bf3Var2;
            ol.e3(bf3Var2, 3500L);
            db9Var.h();
        }
        this.W1 = false;
        if (zd8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            zd8Var.setAllowTouch(z2);
        }
        if (dhbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            dhbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            gw6.d0(i10).D(0);
            gw6.d0(i10).Y0(false, true, false, 0);
            gw6.d0(i10).Y0(false, true, false, 2);
            wbb O1 = yg7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            yg7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            ahb ahbVar = this.i0;
            ahbVar.setAlpha(1.0f);
            ahbVar.setTranslationX(0.0f);
            ahbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        wfb wfbVar = this.y2;
        if (wfbVar != null) {
            wfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        vdb vdbVar = this.L1;
        if (vdbVar != null) {
            if (vdbVar.n) {
                t();
                G();
                r();
            } else if (vdbVar.u) {
                if (vdbVar.K) {
                    this.Y0.t(vdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        wf9 wf9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new wfb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null) {
            dhbVar.f.v();
        }
        db9 db9Var = this.P0;
        if (db9Var != null) {
            db9Var.h();
        }
        pr8 pr8Var = this.p1;
        if (pr8Var != null) {
            wbb O1 = yg7.s1(pr8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(xgc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            pr8Var.b = O1.b.m() + i + 1;
            pr8Var.c.invalidate();
        }
        rgb rgbVar = this.w1;
        if (rgbVar != null && (wf9Var = rgbVar.I0.d) != null) {
            wf9Var.postRunnable(wf9Var.x);
        }
        chb chbVar = this.Y0;
        if (chbVar != null) {
            chbVar.x(0, false);
        }
        bt3 bt3Var = yg7.s1(this.c).O1().w;
        if (!bt3Var.c && !bt3Var.d) {
            bt3Var.d = true;
            xs3 xs3Var = new xs3(bt3Var, (byte) 1);
            oj7 a0 = oj7.a0(bt3Var.a);
            a0.a.c(new ce7((Object) a0, false, (Object) xs3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        rgb rgbVar;
        ygb ygbVar;
        zgb zgbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        rgb rgbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (rgbVar2 = this.w1) != null) {
            rgbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (rgbVar = this.w1) != null) {
            rgbVar.X0.setLayerType(0, null);
        }
        zd8 zd8Var = this.D1;
        if (zd8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            zd8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            ygb ygbVar2 = this.s1;
            if (ygbVar2 != null) {
                ygbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ygbVar = this.s1) != null) {
            ygbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            ygb ygbVar3 = this.s1;
            ygbVar3.y = null;
            h53 h53Var = ygbVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            ygbVar3.d.setVisibility(8);
            ygbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            zgb zgbVar2 = this.t1;
            if (zgbVar2 != null) {
                zgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (zgbVar = this.t1) != null) {
            zgbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            zgb zgbVar3 = this.t1;
            zgbVar3.b = null;
            h53 h53Var2 = zgbVar3.h;
            h53Var2.M = null;
            h53Var2.d = null;
            h53Var2.K = false;
            zgbVar3.e.setVisibility(8);
            zgbVar3.setVisibility(8);
        }
    }

    public final void R(hhb hhbVar) {
        jy n;
        mhb mhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (yg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mhbVar = this.n) != null && mhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, mhbVar, layoutParams);
            windowManager.addView(mhbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = yg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (hhbVar != null) {
            this.G = hhbVar;
            this.K = hhbVar.a;
            rectF.set(hhbVar.c);
            this.H = hhbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ol.q;
            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        e(1.0f, true, new wfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ghb ghbVar, vdb vdbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (yg7.s1(i2).w2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = vdbVar;
        this.P1 = vdbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (ghbVar != null) {
            this.G = ghbVar;
            this.K = ghbVar.a;
            rectF.set(ghbVar.c);
            this.H = ghbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ol.q;
            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        vdb vdbVar2 = this.L1;
        if (vdbVar2 != null) {
            this.d1.setText(vdbVar2.C0);
        }
        K(new wfb(this, (byte) 2), j);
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
        by5 by5Var;
        chb chbVar = this.Y0;
        if (chbVar != null) {
            chbVar.x(4, true);
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null && (by5Var = dhbVar.V0) != null) {
            by5Var.v();
            dhbVar.V0 = null;
        }
        cq8 cq8Var = new cq8((e) new tgb(this, (byte) 1), 14, false);
        cq8Var.setOnDismissListener(new ggb(this, (byte) 1));
        cq8Var.show();
    }

    public final void U(ghb ghbVar, vdb vdbVar) {
        int i;
        boolean z;
        int i2;
        jy n;
        mhb mhbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (yg7.s1(i3).w2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (mhbVar = this.n) != null && mhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, mhbVar, layoutParams);
            windowManager.addView(mhbVar, layoutParams);
            g0();
        }
        this.L1 = vdbVar;
        tfb.a(i3, vdbVar);
        vdb vdbVar2 = this.L1;
        if (vdbVar2 != null && vdbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (vdbVar2 != null && vdbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = yg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (ghbVar != null) {
            this.G = ghbVar;
            this.K = ghbVar.a;
            rectF.set(ghbVar.c);
            this.H = ghbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ol.q;
            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        fhb fhbVar = this.r;
        fhbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        fhbVar.setTranslationX(0.0f);
        fhbVar.setTranslationY(0.0f);
        fhbVar.b(0.0f);
        fhbVar.setScaleX(1.0f);
        fhbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        vdb vdbVar3 = this.L1;
        if (vdbVar3 != null) {
            this.d1.setText(vdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new wfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        yf9 yf9Var = this.x1;
        if (yf9Var != null) {
            yf9Var.bringToFront();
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
        hbc hbcVar = this.q1;
        if (hbcVar != null) {
            hbcVar.bringToFront();
        }
        zd8 zd8Var = this.D1;
        if (zd8Var != null) {
            zd8Var.bringToFront();
        }
        rd8 rd8Var = this.F1;
        if (rd8Var != null) {
            rd8Var.bringToFront();
        }
        td8 td8Var = this.G1;
        if (td8Var != null) {
            td8Var.bringToFront();
        }
        pr8 pr8Var = this.p1;
        if (pr8Var != null) {
            pr8Var.bringToFront();
        }
        wc1 wc1Var = this.r1;
        if (wc1Var != null) {
            wc1Var.bringToFront();
        }
    }

    public final void W(vdb vdbVar, boolean z) {
        File file;
        View view;
        float f;
        vdb vdbVar2;
        boolean z2;
        int i;
        if (vdbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = vdbVar.O0;
            } else {
                file = vdbVar.N0;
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
            ol.m0 = true;
            view.draw(canvas);
            ol.m0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            kkc textureView = this.Y0.getTextureView();
            if (vdbVar.K && !vdbVar.u && textureView != null) {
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
            File file2 = vdbVar.Q0;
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
                    ue4.g(e, true);
                }
            }
            File file3 = vdbVar.P0;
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
                    ue4.g(e2, true);
                }
            }
            rgb rgbVar = this.w1;
            if (rgbVar != null && rgbVar.L0 != null) {
                canvas.save();
                canvas.scale(f, f);
                rgb rgbVar2 = this.w1;
                rgbVar2.C0 = true;
                w18 w18Var = rgbVar2.L0;
                w18Var.a = true;
                w18Var.draw(canvas);
                rgb rgbVar3 = this.w1;
                rgbVar3.L0.a = false;
                rgbVar3.C0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = vdb.w(this.c, "jpg");
            if (z) {
                vdbVar2 = vdbVar;
                z2 = z;
                Utilities.g.c(new ye7(this, createBitmap, z2, w, vdbVar2, (byte) 22));
            } else {
                vdbVar2 = vdbVar;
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
                    ue4.g(e3, true);
                }
            }
            if (!z2) {
                vdbVar2.N0 = w;
            }
            vdbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        jy n;
        int size;
        char c;
        View[] viewPages;
        int i;
        iec[] iecVarArr;
        rfb rfbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (rfbVar != null) {
            rfbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        vx0 vx0Var = vx0.APP_ERROR;
        if (z) {
            gs3 gs3Var = this.f1;
            gs3Var.getClass();
            gs3Var.c(of6.N0("VideoConvertFail"));
            vx0Var.a();
            nr8 nr8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ol.B3(i2, nr8Var, null);
            return;
        }
        dhb dhbVar = this.d1;
        if (dhbVar != null && dhbVar.o()) {
            vx0Var.a();
            un unVar = dhbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ol.B3(i3, unVar, null);
            dhbVar.e();
            return;
        }
        vdb vdbVar = this.L1;
        int i4 = this.c;
        if ((vdbVar == null || (!vdbVar.g && vdbVar.J0 == 0)) && (n = yg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = yg7.s1(i4).k5();
        w73 w73Var = this.a;
        char c2 = 1;
        if (dhbVar != null && !this.L1.D0) {
            CharSequence text = dhbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((psb[]) spannable.getSpans(0, text.length(), psb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b41(this.n, w73Var).Q(2131624343, 36, ol.O2(of6.M0(2131744221, null), wtb.Xc, 0, new hgb(this, (byte) 2), w73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ol.B3(i5, dhbVar, null);
                    return;
                }
            }
        }
        vdb vdbVar2 = this.L1;
        if (!vdbVar2.g && vdbVar2.J0 == 0) {
            if (this.O != 0) {
                vdbVar2.v0 = yg7.s1(i4).j1(this.O);
            }
            chb chbVar = this.Y0;
            chbVar.x(3, true);
            rfb rfbVar2 = new rfb(this.b, this.L1.I0, w73Var);
            rfbVar2.M0(this.L1.E0);
            rfbVar2.L0(this.L1.v0);
            rfbVar2.v1 = this.N;
            rfbVar2.K1 = new yfb(this, (byte) 15);
            rfbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            rfbVar2.I0(size);
            rfbVar2.G0(false);
            CharSequence text2 = dhbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (iec iecVar : (iec[]) ((Spanned) text2).getSpans(0, text2.length(), iec.class)) {
                    if (iecVar != null) {
                        try {
                            TLRPC.User X1 = yg7.s1(i4).X1(Long.valueOf(Long.parseLong(iecVar.getURL())));
                            if (X1 != null && !lhc.D(X1) && lhc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(lhc.p(X1));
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
                            TLObject c22 = yg7.s1(i4).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !lhc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !lhc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = yg7.s1(i8).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !lhc.D(user2) && user2.id != 777000 && !lhc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            rfbVar2.I1 = arrayList2;
            rfbVar2.M1 = new yfb(this, (byte) 16);
            rfbVar2.N1 = new yfb(this, (byte) 17);
            rfbVar2.J1 = new dgb(this, (byte) 11);
            this.r0 = rfbVar2;
            vdb vdbVar3 = this.L1;
            if (vdbVar3.K) {
                if (chbVar != null && !vdbVar3.f0 && this.g0 != 2) {
                    vdbVar3.e0 = chbVar.getCurrentPosition();
                    pic yfbVar = new yfb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = chbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    chbVar.g(yfbVar, viewArr);
                }
                rfb rfbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                wfb wfbVar = new wfb(this, (byte) 28);
                if (bitmap != null) {
                    rfbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                rfbVar3.R1 = bitmapDrawable;
                rfbVar3.S1 = wfbVar;
                is1 is1Var = rfbVar3.h1;
                if (is1Var != null) {
                    for (View view3 : is1Var.getViewPages()) {
                        if (view3 instanceof mfb) {
                            mfb mfbVar = (mfb) view3;
                            mfbVar.h(false);
                            mfbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new ggb(this, (byte) 0));
            this.r0.show();
            return;
        }
        vdbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(ihb ihbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (ihbVar != null) {
            this.G = ihbVar;
            this.K = ihbVar.a;
            rectF.set(ihbVar.c);
            this.H = ihbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = ol.q;
            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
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
                    Drawable mutate = activity.getResources().getDrawable(2131232792).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    po2 po2Var = new po2(new ColorDrawable(-14540254), mutate);
                    int M = ol.M(64.0f);
                    int M2 = ol.M(64.0f);
                    po2Var.e = M;
                    po2Var.f = M2;
                    this.B0.setCameraThumb(po2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = wtb.L5;
                        alertDialog$Builder.l(2131624119, 72, wtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = ol.T2(of6.M0(2131747022, null));
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = T2;
                        alertDialog$Builder.j(of6.M0(2131747014, null), new dgb(this, (byte) 5));
                        alertDialog$Builder.g(of6.M0(2131751729, null), null);
                        pdVar.show();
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
                    CameraController.getInstance().initCamera(new wfb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = hx4.a().c;
        igb igbVar = this.A2;
        if (!arrayList.contains(igbVar)) {
            arrayList.add(igbVar);
        }
        int i = this.c;
        ds7.f(i).a(this, ds7.B5);
        ds7.f(i).a(this, ds7.c3);
    }

    public final void b0(Runnable runnable) {
        sgb sgbVar = this.C0;
        if (sgbVar != null && sgbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new iya((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        fhb fhbVar = this.r;
        float f = fhbVar.a;
        float f2 = fhbVar.b;
        fhbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new pgb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new qgb(this, (byte) 1)).setListener(new cx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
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
        ws3 ws3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            zw4 zw4Var = this.N0;
            if (zw4Var == null) {
                if (z) {
                    s(false);
                }
                zw4Var = this.N0;
                if (zw4Var == null) {
                    return;
                }
            }
            if (zw4Var.V) {
                this.r2 = new zfb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            mva mvaVar = this.p2;
            if (mvaVar != null) {
                mvaVar.d();
                this.p2 = null;
            }
            zw4 zw4Var2 = this.N0;
            if (zw4Var2 == null) {
                if (z) {
                    s(false);
                }
                zw4Var2 = this.N0;
                if (zw4Var2 == null) {
                    return;
                }
            }
            zw4Var2.L = false;
            if (z && (ws3Var = this.O0) != null) {
                ws3Var.a(false);
            }
            int i2 = 4;
            fhb fhbVar = this.r;
            if (fhbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                fhbVar.setImportantForAccessibility(i);
            }
            zw4 zw4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            zw4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            mhb mhbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (mhbVar.getHeight() - this.N0.h()) + (ol.n * 2.5f);
            }
            mhbVar.getHeight();
            zw4 zw4Var4 = this.N0;
            zw4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                mva mvaVar2 = new mva(zw4Var4, mva.p, height);
                this.p2 = mvaVar2;
                mvaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new egb(this, (byte) 0));
                this.o2.addListener(new pgb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(j63.h);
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
            ue4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        fhb fhbVar = this.r;
        if (z) {
            this.Q.d();
            ds7.e().k(ds7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new egb(this, (byte) 5));
            this.F.addListener(new fn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(j63.h);
            } else if (f <= 0.0f && fhbVar.a >= ol.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(j63.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(j63.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new xa4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        fhbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        lzb lzbVar = this.F0;
        lzbVar.clearAnimation();
        sgb sgbVar = this.C0;
        if ((sgbVar != null && sgbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(lzbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    lzbVar.setContentDescription(of6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            lzbVar.setContentDescription(of6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                lzbVar.setContentDescription(of6.M0(2131754909, null));
                i = 2131231760;
            }
            lzbVar.setContentDescription(of6.M0(2131754910, null));
            i = 2131231759;
        }
        if (lzbVar.n != i) {
            lzbVar.n = i;
            ValueAnimator valueAnimator = lzbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                lzbVar.r = null;
            }
            lzbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(lzbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        vm2 vm2Var;
        if (z) {
            ek5 ek5Var = this.m1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            ek5 ek5Var2 = this.n1;
            if (ek5Var2 != null) {
                ek5Var2.f(true);
            }
            ek5 ek5Var3 = this.l1;
            if (ek5Var3 != null) {
                ek5Var3.f(true);
            }
            ek5 ek5Var4 = this.X0;
            if (ek5Var4 != null) {
                ek5Var4.f(true);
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
        if (z && (vm2Var = this.J0) != null && vm2Var.e) {
            vm2Var.a(false, z2);
        }
        m0(z2);
        kgb kgbVar = this.R0;
        ak5 ak5Var = this.V0;
        ak5 ak5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ak5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = ol.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ak5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ak5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = ol.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ak5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(kgbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = ol.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(kgbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(j63.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ak5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = ol.M(16.0f);
        }
        ak5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        ak5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = ol.M(16.0f);
        }
        ak5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        kgbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = ol.M(16.0f);
        }
        kgbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        k79 k79Var = this.g1;
        if (k79Var == null) {
            k79 k79Var2 = new k79(2131624089, ol.M(28.0f), ol.M(28.0f), true, null);
            this.g1 = k79Var2;
            k79Var2.G *= 1.5f;
            k79Var = k79Var2;
        }
        this.h1.setAnimation(k79Var);
        k79 k79Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            k79Var3.J(i, false, false);
        } else if (z) {
            if (k79Var3.b0 > 20) {
                k79Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = k79Var3.b0;
            if (i2 != 0 && i2 < 43) {
                k79Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        vdb vdbVar;
        Runnable runnable2;
        chb chbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        be8 be8Var = this.C1;
        if (be8Var != null && (vdbVar = this.L1) != null) {
            vdbVar.j |= be8Var.a();
            vdb vdbVar2 = this.L1;
            be8 be8Var2 = this.C1;
            File file = vdbVar2.Z0;
            if (file != null) {
                file.delete();
                vdbVar2.Z0 = null;
            }
            ms6 savedFilterState = be8Var2.getSavedFilterState();
            vdbVar2.a1 = savedFilterState;
            if (!vdbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = be8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = vdbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, vdbVar2.k0 / 2.0f, vdbVar2.l0 / 2.0f);
                        matrix.postRotate(-vdbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        vdbVar2.n0.preScale(vdbVar2.k0 / createBitmap.getWidth(), vdbVar2.l0 / createBitmap.getHeight());
                        vdbVar2.k0 = createBitmap.getWidth();
                        vdbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = vdbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            vdbVar2.Z0.delete();
                        }
                        String k = vdb.k(vdbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = vdbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        vdbVar2.Z0 = vdb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(vdbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ue4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new pf7(vdbVar2, createBitmap, z, runnable2, (byte) 17));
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
                vdb vdbVar3 = this.L1;
                if (!vdbVar3.K && (chbVar = this.Y0) != null) {
                    chbVar.set(vdbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            ahb ahbVar = this.i0;
            if (ahbVar.getMeasuredWidth() > 0 && ahbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, ahbVar.getMeasuredWidth() / 2.0f, ahbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(ahbVar.getMeasuredWidth() / ahbVar.getMeasuredHeight(), ahbVar.getMeasuredHeight() / ahbVar.getMeasuredWidth(), ahbVar.getMeasuredWidth() / 2.0f, ahbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / ahbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / ahbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(ahbVar.getMeasuredWidth() / this.L1.i0, ahbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(jy jyVar, boolean z) {
        if (this.B2) {
            return;
        }
        i86 i86Var = new i86(jyVar.b(), this.c, null, this.b, new tgb(this, (byte) 0));
        i86Var.O1 = A();
        i86Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        i86Var.show();
    }

    public final void i() {
        sa8 sa8Var;
        if (this.K) {
            ahb ahbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(ahbVar.getLeft(), ahbVar.getTop(), ahbVar.getMeasuredWidth(), ahbVar.getMeasuredHeight());
            fhb fhbVar = this.r;
            rectF.offset(fhbVar.getX(), fhbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ol.W1(f, rectF2, rectF, rectF3);
            ahbVar.setAlpha(this.J);
            ahbVar.setTranslationX((rectF3.left - ahbVar.getLeft()) - fhbVar.getX());
            ahbVar.setTranslationY((rectF3.top - ahbVar.getTop()) - fhbVar.getY());
            ihb ihbVar = this.G;
            if (ihbVar != null && (sa8Var = ihbVar.f) != null) {
                sa8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            ahbVar.setScaleX(rectF3.width() / ahbVar.getMeasuredWidth());
            ahbVar.setScaleY(rectF3.height() / ahbVar.getMeasuredHeight());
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
            tmc tmcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = tmcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(j63.h).withEndAction(new zfb(this, z, (byte) 2)).start();
                return;
            }
            tmcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        iad iadVar = this.W0;
        if (iadVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ol.r(runnable);
            }
            hgb hgbVar = new hgb(this, (byte) 0);
            this.f2 = hgbVar;
            ol.e3(hgbVar, 2000L);
        } else if (iadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            iadVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                iadVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(iadVar, property, f));
            this.g2.addListener(new s6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                hgb hgbVar2 = new hgb(this, (byte) 1);
                this.f2 = hgbVar2;
                ol.e3(hgbVar2, 2000L);
            }
        }
    }

    public final void k() {
        vdb vdbVar;
        boolean z;
        if (this.w1 != null && (vdbVar = this.L1) != null && vdbVar.u) {
            File file = vdbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                vdbVar = this.L1;
                vdbVar.W0 = null;
            }
            vdbVar.W0 = vdb.w(this.c, "webp");
            rgb rgbVar = this.w1;
            vdb vdbVar2 = this.L1;
            ArrayList arrayList = vdbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap s0 = rgbVar.s0(arrayList, false, false, true, z, vdbVar2);
            try {
                try {
                    s0.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(this.L1.W0));
                    if (s0.isRecycled()) {
                        return;
                    }
                } catch (Throwable th) {
                    if (s0 != null && !s0.isRecycled()) {
                        s0.recycle();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                ue4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                this.L1.W0 = null;
                if (s0 == null || s0.isRecycled()) {
                    return;
                }
            }
            s0.recycle();
        }
    }

    public final void k0() {
        rfb rfbVar = this.r0;
        if (rfbVar != null) {
            rfbVar.dismiss();
            this.r0 = null;
        }
        rfb rfbVar2 = new rfb(this.b, 86400, this.a);
        rfbVar2.K0();
        rfbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = yg7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        rfbVar2.L0(inputPeer);
        rfbVar2.v1 = this.N;
        rfbVar2.K1 = new yfb(this, (byte) 19);
        rfbVar2.z0(false);
        rfbVar2.I0(1);
        rfbVar2.G0(false);
        rfbVar2.M1 = new yfb(this, (byte) 20);
        rfbVar2.J1 = new dgb(this, (byte) 12);
        this.r0 = rfbVar2;
        rfbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.l0(int, boolean, boolean):void");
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
        a66 a66Var = this.E;
        if (a66Var != null) {
            a66Var.b(!z);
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
        sgb sgbVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !vm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        bhb bhbVar = this.B0;
        boolean i = bhbVar.i();
        wm2 wm2Var = this.H0;
        wm2Var.setSelected(i);
        if (vm2Var != null && vm2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !vm2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (sgbVar = this.C0) != null && sgbVar.a && !vm2Var.e && !bhbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !vm2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(wm2Var, z6, z);
        c0(this.I0, vm2Var.e, z);
        if (bhbVar.i()) {
            f = bhbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = vm2Var.e;
        ek5 ek5Var = this.o1;
        if (z9) {
            ek5Var.w();
        } else {
            ek5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        ol.Q3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        ol.Q3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = yg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = yg7.e1().getFloat("frontflash_warmth", 0.9f);
            in4 in4Var = this.s;
            in4Var.o = f;
            in4Var.n = in4.f(f);
            in4Var.g();
            in4Var.p = yg7.e1().getFloat("frontflash_intensity", 1.0f);
            in4Var.i();
        }
    }

    public final void n0() {
        lzb lzbVar = this.I0;
        lzbVar.setTranslationX(-0.0f);
        float alpha = (lzbVar.getAlpha() * ol.M(46.0f)) + 0.0f;
        mzb mzbVar = this.G0;
        mzbVar.setTranslationX(-alpha);
        float alpha2 = (mzbVar.getAlpha() * ol.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * ol.M(46.0f)) + alpha2;
        lzb lzbVar2 = this.F0;
        lzbVar2.setTranslationX(-alpha3);
        float alpha4 = lzbVar2.getAlpha();
        gn4 gn4Var = this.o0;
        gn4Var.setTranslationX(0.0f);
        float alpha5 = gn4Var.getAlpha();
        float M = (alpha4 * ol.M(46.0f)) + alpha3 + ol.M(8.0f);
        tw twVar = this.J0.a;
        twVar.setPadding((int) ((alpha5 * ol.M(46.0f)) + 0.0f + ol.M(8.0f)), 0, (int) M, 0);
        twVar.invalidate();
    }

    public final void o() {
        sgb sgbVar = this.C0;
        boolean z = false;
        if (sgbVar != null && sgbVar.getTextureView() != null) {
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
                    f += ol.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        k79 k79Var = this.i1;
        if (k79Var != null) {
            int[] iArr = k79Var.e;
            vdb vdbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (vdbVar != null && vdbVar.y0) {
                    i2 = iArr[0];
                }
                k79Var.L(i2);
                k79 k79Var2 = this.i1;
                if (k79Var2 != null) {
                    k79Var2.start();
                    return;
                }
                return;
            }
            if (vdbVar != null && vdbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            k79Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            rfb rfbVar = this.r0;
            if (rfbVar != null) {
                rfbVar.dismiss();
                this.r0 = null;
            }
            vdb vdbVar = this.L1;
            long j = 0;
            if (vdbVar != null && !vdbVar.h) {
                if ((this.w && vdbVar.g) || vdbVar.b != 0) {
                    vdbVar.j = false;
                }
                vdbVar.i(false);
            }
            this.L1 = null;
            mic micVar = this.S;
            chb chbVar = this.Y0;
            if (micVar != null && chbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                llc llcVar = chbVar.E;
                if (llcVar != null) {
                    llcVar.f0();
                    chbVar.E.l0();
                    chbVar.E = null;
                }
                llc llcVar2 = chbVar.y;
                if (llcVar2 != null) {
                    j = llcVar2.S();
                    chbVar.y.f0();
                    chbVar.y.l0();
                    chbVar.y = null;
                }
                llc llcVar3 = chbVar.e;
                if (llcVar3 != null) {
                    j = llcVar3.S();
                    chbVar.e.f0();
                    chbVar.e.l0();
                    chbVar.e = null;
                }
                micVar.a(Long.valueOf(j), new zfb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (chbVar != null && !z) {
                chbVar.set(null);
            }
            e(0.0f, z, new wfb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            hx4.a().c(this.A2);
            int i = this.c;
            ds7.f(i).n(this, ds7.B5);
            ds7.f(i).n(this, ds7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        wfb wfbVar = new wfb(this, (byte) 3);
        rgb rgbVar = this.w1;
        vdb vdbVar = this.L1;
        if (rgbVar != null && vdbVar != null) {
            vdbVar.f();
            boolean t0 = rgbVar.t0();
            boolean z = rgbVar.I0.getPainting().E;
            Utilities.g.c(new lba(this, rgbVar, vdbVar.i0, vdbVar.j0, vdbVar, z, t0, wfbVar, (byte) 1));
            return;
        }
        wfbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new sgb(this, activity, yg7.e1().getBoolean("stories_camera", false));
            db9 db9Var = this.P0;
            float f = 0.0f;
            if (db9Var != null) {
                db9Var.h0 = 0.0f;
                db9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new dgb(this, (byte) 0));
            mzb mzbVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(mzbVar, z, true);
            wm2 wm2Var = this.H0;
            if (!this.C0.a) {
                f = ol.M(46.0f);
            }
            wm2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (yg7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                yg7.e1().edit().putInt("storyhint2", yg7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!cu3.g0(this.C0.getContext()) || !yg7.e1().getBoolean("dualcam", cu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && yg7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            gd1 gd1Var = this.D0;
            if (gd1Var == null) {
                gd1Var = new gd1(activity, new yfb(this, (byte) 4));
                this.D0 = gd1Var;
            }
            gd1Var.a(this.C0);
            mz9 mz9Var = this.E0;
            if (mz9Var != null) {
                bhb bhbVar = this.B0;
                Object blurRenderNode = bhbVar.getBlurRenderNode();
                mz9Var.G = bhbVar;
                mz9Var.H = blurRenderNode;
                mz9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        sgb sgbVar;
        if ((this.Q1 || this.R1) && (sgbVar = this.C0) != null && sgbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        vdb vdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (vdbVar = this.L1) != null) {
            boolean z = vdbVar.K;
            chb chbVar = this.Y0;
            ms6 ms6Var = null;
            if (!z) {
                if (vdbVar.Z0 == null) {
                    q = chbVar.getPhotoBitmap();
                } else {
                    dgb dgbVar = new dgb(this, (byte) 4);
                    Point point = ol.q;
                    q = vdb.q(dgbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                kkc textureView = chbVar.getTextureView();
                int orientation = chbVar.getOrientation();
                vdb vdbVar2 = this.L1;
                if (vdbVar2 != null) {
                    ms6Var = vdbVar2.a1;
                }
                be8 be8Var = new be8(this.b, textureView, bitmap, null, orientation, ms6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = be8Var;
                this.r.addView(be8Var);
                zd8 zd8Var = this.D1;
                if (zd8Var != null) {
                    zd8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                chbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                rd8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                ahb ahbVar = this.i0;
                if (blurControl != null) {
                    ahbVar.addView(blurControl);
                }
                td8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    ahbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new xfb(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new xfb(this, (byte) 2));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(ol.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        zw4 zw4Var = this.N0;
        bhb bhbVar = this.B0;
        if (zw4Var != null) {
            if (bhbVar != null && bhbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            zw4 zw4Var2 = this.N0;
            if (z3 != zw4Var2.Q) {
                zw4Var = zw4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (zw4Var != null) {
            v();
        }
        as6 as6Var = this.n2;
        boolean z4 = !z;
        if (bhbVar != null && bhbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        zw4 zw4Var3 = new zw4(this, this.c, this.b, this.a, as6Var, z, z4, z2);
        this.N0 = zw4Var3;
        zw4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(bhbVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - bhbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new wfb(this, (byte) 17));
        this.N0.setOnSelectListener(new eq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new jl6(this, (byte) 2));
        t86 t86Var = this.m2;
        if (t86Var != null) {
            xr0 xr0Var = this.N0.e;
            xr0Var.B = t86Var;
            xr0Var.k0();
        }
        this.n.addView(this.N0, sye.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nhb.t():void");
    }

    public final void u(boolean z) {
        gd1 gd1Var = this.D0;
        if (gd1Var != null) {
            gd1Var.f = null;
            Utilities.e.a((u39) gd1Var.h);
            this.D0 = null;
            bhb bhbVar = this.B0;
            if (bhbVar != null) {
                bhbVar.c.b(null);
            }
        }
        mz9 mz9Var = this.E0;
        if (mz9Var != null) {
            mz9Var.G = null;
            mz9Var.H = null;
            mz9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new wfb(this, (byte) 9));
                return;
            }
            b0(new wfb(this, (byte) 10));
            this.C0.destroy(true, null);
            ol.C2(this.C0);
            bhb bhbVar2 = this.B0;
            if (bhbVar2 != null) {
                bhbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        zw4 zw4Var = this.N0;
        if (zw4Var == null) {
            return;
        }
        this.n.removeView(zw4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        mva mvaVar = this.p2;
        if (mvaVar != null) {
            mvaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        be8 be8Var = this.C1;
        if (be8Var == null) {
            return;
        }
        be8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        ahb ahbVar = this.i0;
        if (textureView != null) {
            ahbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        rd8 rd8Var = this.F1;
        if (rd8Var != null) {
            ahbVar.removeView(rd8Var);
            this.F1 = null;
        }
        td8 td8Var = this.G1;
        if (td8Var != null) {
            ahbVar.removeView(td8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        rgb rgbVar = this.w1;
        if (rgbVar != null) {
            rgbVar.L0.removeAllViews();
            rgb rgbVar2 = this.w1;
            fd1 fd1Var = rgbVar2.e2;
            if (fd1Var != null) {
                fd1Var.b.c();
                gd1 gd1Var = fd1Var.c;
                if (gd1Var != null) {
                    gd1Var.e();
                    fd1Var.c = null;
                }
            }
            rgbVar2.I0.h();
            rgbVar2.L0.setVisibility(8);
            rgbVar2.K0.setVisibility(8);
            rgbVar2.y0.postRunnable(new qk6((byte) 12));
            q18 q18Var = rgbVar2.i2;
            if (q18Var != null) {
                q18Var.dismiss();
            }
            jo2 jo2Var = rgbVar2.N1;
            if (jo2Var != null) {
                jo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            yf9 yf9Var = this.x1;
            ahb ahbVar = this.i0;
            if (yf9Var != null) {
                ahbVar.removeView(yf9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                ahbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                ahbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                ahbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                ahbVar.removeView(view4);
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
