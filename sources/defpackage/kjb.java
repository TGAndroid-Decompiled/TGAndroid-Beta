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
public final class kjb implements ut7 {
    public static kjb H2;
    public vm2 A0;
    public View A1;
    public final fib A2;
    public final yib B0;
    public View B1;
    public boolean B2;
    public pib C0;
    public rf8 C1;
    public boolean C2;
    public md1 D0;
    public final pf8 D1;
    public boolean D2;
    public final q66 E;
    public final f1a E0;
    public TextureView E1;
    public uib E2;
    public ValueAnimator F;
    public final i1c F0;
    public hf8 F1;
    public float F2;
    public fjb G;
    public final j1c G0;
    public jf8 G1;
    public ValueAnimator G2;
    public float H;
    public final an2 H0;
    public File H1;
    public final RectF I;
    public final i1c I0;
    public ArrayList I1;
    public float J;
    public final zm2 J0;
    public ArrayList J1;
    public boolean K;
    public final qoc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public ufb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public px4 N0;
    public long N1;
    public long O;
    public ct3 O0;
    public boolean O1;
    public boolean P;
    public final uc9 P0;
    public int P1;
    public final io Q;
    public final g61 Q0;
    public boolean Q1;
    public Runnable R;
    public final hib R0;
    public boolean R1;
    public jkc S;
    public final sn4 S0;
    public boolean S1;
    public int T;
    public final sn4 T0;
    public boolean T1;
    public int U;
    public final qk5 U0;
    public float U1;
    public int V;
    public final qk5 V0;
    public int V1;
    public boolean W;
    public final dcd W0;
    public boolean W1;
    public boolean X;
    public final uk5 X0;
    public boolean X1;
    public boolean Y;
    public final zib Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final b83 a;
    public int a0;
    public final e0c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final hoc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ft8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ajb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final gib e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final ms3 f1;
    public Runnable f2;
    public byte g0;
    public d99 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final g99 h1;
    public geb h2;
    public final xib i0;
    public d99 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final e91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final uk5 l1;
    public boolean l2;
    public final zfb m0;
    public final uk5 m1;
    public k96 m2;
    public final jjb n;
    public final FrameLayout n0;
    public final uk5 n1;
    public ss6 n2;
    public final sn4 o0;
    public final uk5 o1;
    public ValueAnimator o2;
    public final l9a p0;
    public final gt8 p1;
    public jxa p2;
    public final tta q0;
    public final cdc q1;
    public Boolean q2;
    public final cjb r;
    public ohb r0;
    public cd1 r1;
    public whb r2;
    public final un4 s;
    public final wm0 s0;
    public vib s1;
    public AnimatorSet s2;
    public final r10 t0;
    public wib t1;
    public boolean t2;
    public final ox8 u0;
    public final e0c u1;
    public int u2;
    public boolean v0;
    public final g61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public oib w1;
    public gjb w2;
    public long x;
    public String x0;
    public ph9 x1;
    public boolean x2;
    public bjb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public thb y2;
    public mhb z0;
    public View z1;
    public kn3 z2;

    public kjb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        b83 b83Var = new b83();
        this.a = b83Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new io((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new mhb();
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
        kib kibVar = new kib(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new wx4() {
            @Override
            public final void a(tx4 tx4Var, int[] iArr) {
                uc9 uc9Var = kjb.this.P0;
                if (uc9Var != null) {
                    uc9Var.h();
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
        ul.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        jjb jjbVar = new jjb(this, activity);
        this.n = jjbVar;
        aib aibVar = new aib(this, (byte) 7);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(jjbVar, aibVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        un4 un4Var = new un4(activity, windowManager, this.n, layoutParams);
        this.s = un4Var;
        un4Var.a(new sib(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        jjb jjbVar2 = this.n;
        cjb cjbVar = new cjb(this, activity);
        this.r = cjbVar;
        jjbVar2.addView(cjbVar);
        cjb cjbVar2 = this.r;
        xib xibVar = new xib(this, activity);
        this.i0 = xibVar;
        cjbVar2.addView(xibVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new wm0(this.i0);
        this.t0 = new Object();
        cjb cjbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        cjbVar3.addView(frameLayout);
        cjb cjbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        cjbVar4.addView(frameLayout2);
        cjb cjbVar5 = this.r;
        zfb zfbVar = new zfb((byte) 1, activity, this);
        this.m0 = zfbVar;
        cjbVar5.addView(zfbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        cjb cjbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        cjbVar6.addView(frameLayout3);
        z31.a(this.n, new tz((byte) 16));
        yib yibVar = new yib(this, activity, this.s0, this.r, b83Var);
        this.B0 = yibVar;
        jjb jjbVar3 = this.n;
        Objects.requireNonNull(jjbVar3);
        yibVar.setCancelGestures(new rcb(jjbVar3, (byte) 13));
        this.B0.setResetState(new thb(this, (byte) 22));
        this.i0.addView(this.B0, n0f.e(-1, -1, 119));
        this.B0.setOnClickListener(new uhb(this, (byte) 14));
        xib xibVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        xibVar2.setBackgroundColor(i2);
        xib xibVar3 = this.i0;
        mj mjVar = wpc.a;
        xibVar3.setOutlineProvider(new upc(0, ul.M(12.0f)));
        this.i0.setClipToOutline(true);
        thb thbVar = new thb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        n63 n63Var = n63.h;
        view.s = new zm((View) view, 0L, 350L, n63Var);
        view.J = new k58(view, (byte) 16);
        view.y = thbVar;
        this.D1 = view;
        zib zibVar = new zib(this, activity, this.s0, this.t0);
        this.Y0 = zibVar;
        zibVar.setCollageView(this.B0);
        zib zibVar2 = this.Y0;
        zibVar2.w = new thb(this, (byte) 24);
        zibVar2.setOnTapListener(new thb(this, (byte) 25));
        this.Y0.setVisibility(8);
        zib zibVar3 = this.Y0;
        zibVar3.O = new thb(this, (byte) 26);
        this.i0.addView(zibVar3, n0f.e(-1, -1, 119));
        this.i0.addView(this.D1, n0f.e(-1, -1, 119));
        jjb jjbVar4 = this.n;
        ajb ajbVar = new ajb(this, activity, jjbVar4, jjbVar4, this.r, b83Var, this.s0);
        this.d1 = ajbVar;
        ajbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new dma((byte) 18));
        z31.a(this.m0, new yy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new vhb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new vhb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new vhb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new vhb(this, (byte) 7));
        ox8 ox8Var = new ox8((byte) 13, activity, this);
        this.u0 = ox8Var;
        this.r.addView(ox8Var);
        e0c e0cVar = new e0c(activity, this.r, this.i0, b83Var, this.s0);
        this.a1 = e0cVar;
        e0cVar.setOnTimelineClick(new thb(this, (byte) 18));
        this.a1.setOnHeightChange(new thb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, n0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        hoc hocVar = new hoc(activity);
        this.b1 = hocVar;
        hocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, n0f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, n0f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, n0f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        e0c e0cVar2 = new e0c(activity, this.r, this.i0, b83Var, this.s0);
        this.u1 = e0cVar2;
        e0cVar2.Y0 = true;
        e0cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, n0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        gib gibVar = new gib(this, activity, b83Var, this.s0);
        this.e1 = gibVar;
        gibVar.setVisibility(8);
        this.m0.addView(this.e1, n0f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(fg6.M0(2131754874, null));
        sn4 sn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        sn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        sn4 sn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        sn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(svb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new uhb(this, (byte) 3));
        this.j0.addView(this.o0, n0f.e(56, 56, 51));
        this.s.a(this.o0);
        l9a l9aVar = new l9a(activity, i);
        this.p0 = l9aVar;
        l9aVar.a(false, false);
        this.p0.setOnClickListener(new x39(this, activity, (byte) 29));
        this.j0.addView(this.p0, n0f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        tta ttaVar = new tta(activity);
        this.q0 = ttaVar;
        ttaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ul.o());
        this.q0.l(fg6.M0(2131746028, null), false);
        this.q0.getPaint().setShadowLayer(ul.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ul.M(144.0f));
        this.j0.addView(this.q0, n0f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, n0f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vhb vhbVar = new vhb(this, (byte) 8);
        jjb jjbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = vhbVar;
        imageView2.a = i;
        imageView2.b = jjbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(svb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new qj3(imageView2, (byte) 4));
        imageView2.f = new xj2(ul.M(18.0f), ul.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        uk5 uk5Var = new uk5(activity, 1);
        uk5Var.o(1.0f, -71.0f);
        uk5Var.d = 2000L;
        uk5Var.V = false;
        uk5Var.I.r(true, false);
        this.l1 = uk5Var;
        uk5Var.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.l1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        g99 g99Var = this.h1;
        ufb ufbVar = this.L1;
        if (ufbVar != null && ufbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        g99Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(svb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new uhb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        e91 e91Var = new e91(activity);
        this.k1 = e91Var;
        e91Var.setBackground(svb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new uhb(this, (byte) 5));
        this.k0.addView(this.k1, n0f.r(46, 56, 53));
        this.k0.addView(this.h1, n0f.r(46, 56, 53));
        this.k0.addView(this.f1, n0f.e(46, 56, 53));
        i1c i1cVar = new i1c(activity);
        this.F0 = i1cVar;
        i1cVar.setBackground(svb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new uhb(this, (byte) 6));
        this.F0.setOnLongClickListener(new rt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, n0f.e(56, 56, 53));
        j1c j1cVar = new j1c(activity);
        this.G0 = j1cVar;
        j1cVar.setContentDescription(fg6.M0(2131754882, null));
        this.G0.setOnClickListener(new uhb(this, (byte) 7));
        boolean g0 = iu3.g0(activity);
        j1c j1cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        j1cVar2.setVisibility(i4);
        j1c j1cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        j1cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, n0f.e(56, 56, 53));
        ?? i1cVar2 = new i1c(activity);
        this.H0 = i1cVar2;
        i1cVar2.setContentDescription(fg6.M0(2131754891, null));
        this.H0.setBackground(svb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (vm2) vm2.a().get(6);
        }
        this.H0.setOnClickListener(new uhb(this, (byte) 8));
        this.H0.a(new wm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, n0f.e(56, 56, 53));
        i1c i1cVar3 = new i1c(activity);
        this.I0 = i1cVar3;
        i1cVar3.setContentDescription(fg6.M0(2131754890, null));
        this.I0.setBackground(svb.f0(553648127, 1, -1));
        this.I0.a(new wm2(new vm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new uhb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, n0f.e(56, 56, 53));
        zm2 zm2Var = new zm2(activity, this.s);
        this.J0 = zm2Var;
        zm2Var.a.z0(6);
        this.J0.setSelected((vm2) null);
        this.J0.setOnLayoutClick(new vhb(this, (byte) 9));
        this.j0.addView(this.J0, n0f.e(-1, 56, 53));
        uk5 uk5Var2 = new uk5(activity, 1);
        uk5Var2.o(1.0f, -20.0f);
        uk5Var2.d = 5000L;
        uk5Var2.j(true);
        uk5Var2.u(fg6.M0(2131744312, null));
        uk5Var2.r0 = new eva((byte) 6);
        this.m1 = uk5Var2;
        uk5Var2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.m1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        uk5 uk5Var3 = new uk5(activity, 2);
        uk5Var3.o(0.0f, 28.0f);
        uk5Var3.d = 5000L;
        uk5Var3.q(true);
        this.n1 = uk5Var3;
        this.j0.addView(uk5Var3, n0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        uk5 uk5Var4 = new uk5(activity, 1);
        uk5Var4.o(1.0f, -20.0f);
        uk5Var4.d = 5000L;
        uk5Var4.u(fg6.M0(2131744300, null));
        this.o1 = uk5Var4;
        uk5Var4.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        this.j0.addView(this.o1, n0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new zm((View) view2, 0L, 250L, n63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        zn znVar = new zn(false, true, true);
        view2.c = znVar;
        znVar.n(0.3f, 250L, n63Var);
        znVar.w(ul.M(13.0f));
        znVar.u(-1);
        znVar.x(ul.o());
        znVar.setCallback(view2);
        znVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, n0f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        uc9 uc9Var = new uc9(activity);
        this.P0 = uc9Var;
        uc9Var.setDelegate(kibVar);
        uc9 uc9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        uc9Var2.o0 = -1.0f;
        uc9Var2.p0 = z;
        uc9Var2.invalidate();
        this.l0.addView(this.P0, n0f.e(-1, 100, 87));
        this.s.a(this.P0);
        uc9 uc9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        uc9Var3.e(true, f2);
        g61 g61Var = new g61(b83Var, activity, true);
        this.Q0 = g61Var;
        g61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(fg6.M0(2131748532, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, n0f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new uhb(this, (byte) 10));
        uk5 uk5Var5 = new uk5(activity, 3);
        uk5Var5.q(true);
        uk5Var5.u(fg6.M0(2131744310, null));
        uk5Var5.h = ul.M(320.0f);
        uk5Var5.d = 5000L;
        uk5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = uk5Var5;
        this.l0.addView(uk5Var5, n0f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        dcd dcdVar = new dcd(activity);
        this.W0 = dcdVar;
        dcdVar.N = false;
        dcdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, n0f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new aib(this, (byte) 8));
        dcd dcdVar2 = this.W0;
        this.U1 = 0.0f;
        dcdVar2.b(false, 0.0f);
        f1a f1aVar = new f1a(activity, i, new thb(this, (byte) 21));
        this.E0 = f1aVar;
        f1aVar.c = new vhb(this, (byte) 10);
        this.l0.addView(f1aVar, n0f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        hib hibVar = new hib(this, activity);
        this.R0 = hibVar;
        hibVar.setOnSwitchModeListener(new vhb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new vhb(this, (byte) 12));
        this.n0.addView(this.R0, n0f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(fg6.M0(2131754747, null));
        this.S0.setImageResource(2131232798);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(svb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, n0f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new uhb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(fg6.M0(2131748534, null));
        this.T0.setImageResource(2131232799);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(svb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, n0f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new uhb(this, (byte) 12));
        qk5 qk5Var = new qk5(activity);
        this.U0 = qk5Var;
        this.n0.addView(qk5Var, n0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        qk5 qk5Var2 = new qk5(activity);
        this.V0 = qk5Var2;
        qk5Var2.a.t(fg6.M0(2131744299, null), false, true);
        qk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, n0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        g61 g61Var2 = new g61(b83Var, activity, true);
        g61Var2.setRoundRadius(24);
        this.v1 = g61Var2;
        g61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(fg6.M0(2131744285, null), false, true);
        this.v1.setOnClickListener(new uhb(this, (byte) 13));
        this.n0.addView(this.v1, n0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, n0f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, fg6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, fg6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, fg6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, fg6.M0(2131751657, null));
        frameLayout5.a(4, 2131232291, fg6.M0(2131754806, null));
        String M0 = fg6.M0(2131745313, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        et8 et8Var = new et8(frameLayout5, activity, M0, true);
        frameLayout5.c = et8Var;
        et8Var.setContentDescription(fg6.M0(2131745313, null));
        frameLayout5.addView(frameLayout5.c, n0f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new vhb(this, (byte) 13));
        this.n0.addView(this.c1, n0f.e(-1, 52, 23));
        cdc cdcVar = new cdc(activity);
        this.q1 = cdcVar;
        cdcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, n0f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        gt8 gt8Var = new gt8(activity, i, b83Var);
        this.p1 = gt8Var;
        this.i0.addView(gt8Var, n0f.e(-1, -1, 119));
        m0(false);
    }

    public static kjb D(Activity activity, int i) {
        kjb kjbVar = H2;
        if (kjbVar != null && (kjbVar.b != activity || kjbVar.c != i)) {
            kjbVar.p(false);
            kjbVar = null;
            H2 = null;
        }
        if (kjbVar == null) {
            kjb kjbVar2 = new kjb(activity, i);
            H2 = kjbVar2;
            return kjbVar2;
        }
        return kjbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = f10.e(context, 2131232796);
        int M = ul.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new tib(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        kjb kjbVar = H2;
        if (kjbVar != null) {
            kjbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        ufb ufbVar = this.L1;
        if (ufbVar != null) {
            return ufbVar.r();
        }
        return 1;
    }

    public final String B() {
        pib pibVar = this.C0;
        if (pibVar != null && pibVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ct3 C() {
        if (this.O0 == null) {
            ct3 ct3Var = new ct3(this.b);
            this.O0 = ct3Var;
            this.l0.addView(ct3Var, n0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        pib pibVar = this.C0;
        if (pibVar != null && pibVar.getCameraSession() != null) {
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
            d99 d99Var = new d99(2131624238, ul.M(28.0f), ul.M(28.0f), true, null);
            this.i1 = d99Var;
            d99Var.h = true;
            ufb ufbVar = this.L1;
            if (ufbVar != null && ufbVar.y0) {
                d99Var.I(35);
                this.i1.L(36);
            } else {
                d99Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int w0 = svb.w0(svb.J9, this.a);
            this.i1.M(w0, "Sunny");
            this.i1.M(w0, "Path 6");
            this.i1.M(w0, "Path");
            this.i1.M(w0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(svb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new uhb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, n0f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        oib oibVar = this.w1;
        if (oibVar == null) {
            return;
        }
        this.w2 = null;
        oibVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-ul.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(ul.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-ul.M(32.0f));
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
        px4 px4Var;
        if (!this.X && (px4Var = this.N0) != null) {
            if (px4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (ul.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + ul.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            geb gebVar = this.h2;
            if (gebVar != null) {
                ul.r(gebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new geb(this, runnable, (byte) 16);
            zib zibVar = this.Y0;
            zibVar.setAlpha(0.0f);
            zibVar.setVisibility(0);
            zibVar.n(this.L1, this.h2, j);
            zibVar.q(this.L1, false);
            ul.f3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.L():boolean");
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
        uc9 uc9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            uc9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ajb ajbVar = this.d1;
        zfb zfbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            zfbVar.setVisibility(i8);
            ajbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        hoc hocVar = this.b1;
        zib zibVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            zfbVar.setVisibility(i5);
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
            zibVar.setVisibility(i6);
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
            cdc cdcVar = this.q1;
            cdcVar.setAlpha(0.0f);
            cdcVar.setVisibility(8);
            hocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        pf8 pf8Var = this.D1;
        if (i2 == 1) {
            ufb ufbVar = this.L1;
            if (ufbVar == null || !ufbVar.n) {
                t();
                G();
            }
            if (pf8Var != null) {
                pf8Var.setAllowTouch(false);
            }
            zibVar.x(2, false);
            zibVar.x(3, false);
            zibVar.x(4, false);
            zibVar.x(5, false);
            zibVar.x(7, false);
            ufb ufbVar2 = this.L1;
            j = 0;
            if (ufbVar2 != null && ufbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            hocVar.setVisibility(i4);
            zfbVar.setAlpha(1.0f);
            zfbVar.setTranslationY(0.0f);
            ufb ufbVar3 = this.L1;
            if (ufbVar3 == null || ufbVar3.J0 == 0) {
                i9 = 0;
            }
            ajbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ct3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            hf3 hf3Var = C.h;
            if (hf3Var != null) {
                ul.r(hf3Var);
            }
            hf3 hf3Var2 = new hf3(C, (byte) 18);
            C.h = hf3Var2;
            ul.f3(hf3Var2, 3500L);
            uc9Var.h();
        }
        this.W1 = false;
        if (pf8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            pf8Var.setAllowTouch(z2);
        }
        if (ajbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            ajbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            yw6.d0(i10).D(0);
            yw6.d0(i10).Y0(false, true, false, 0);
            yw6.d0(i10).Y0(false, true, false, 2);
            vdb O1 = qh7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            qh7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            xib xibVar = this.i0;
            xibVar.setAlpha(1.0f);
            xibVar.setTranslationX(0.0f);
            xibVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        thb thbVar = this.y2;
        if (thbVar != null) {
            thbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        ufb ufbVar = this.L1;
        if (ufbVar != null) {
            if (ufbVar.n) {
                t();
                G();
                r();
            } else if (ufbVar.u) {
                if (ufbVar.K) {
                    this.Y0.t(ufbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        nh9 nh9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new thb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null) {
            ajbVar.f.v();
        }
        uc9 uc9Var = this.P0;
        if (uc9Var != null) {
            uc9Var.h();
        }
        gt8 gt8Var = this.p1;
        if (gt8Var != null) {
            vdb O1 = qh7.s1(gt8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(uic.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            gt8Var.b = O1.b.m() + i + 1;
            gt8Var.c.invalidate();
        }
        oib oibVar = this.w1;
        if (oibVar != null && (nh9Var = oibVar.o0.d) != null) {
            nh9Var.postRunnable(nh9Var.x);
        }
        zib zibVar = this.Y0;
        if (zibVar != null) {
            zibVar.x(0, false);
        }
        ht3 ht3Var = qh7.s1(this.c).O1().w;
        if (!ht3Var.c && !ht3Var.d) {
            ht3Var.d = true;
            dt3 dt3Var = new dt3(ht3Var, (byte) 1);
            gk7 a0 = gk7.a0(ht3Var.a);
            a0.a.b(new we7((Object) a0, false, (Object) dt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        oib oibVar;
        vib vibVar;
        wib wibVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        oib oibVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (oibVar2 = this.w1) != null) {
            oibVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (oibVar = this.w1) != null) {
            oibVar.D0.setLayerType(0, null);
        }
        pf8 pf8Var = this.D1;
        if (pf8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            pf8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            vib vibVar2 = this.s1;
            if (vibVar2 != null) {
                vibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (vibVar = this.s1) != null) {
            vibVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            vib vibVar3 = this.s1;
            vibVar3.y = null;
            l53 l53Var = vibVar3.f;
            l53Var.M = null;
            l53Var.d = null;
            l53Var.K = false;
            vibVar3.d.setVisibility(8);
            vibVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            wib wibVar2 = this.t1;
            if (wibVar2 != null) {
                wibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (wibVar = this.t1) != null) {
            wibVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            wib wibVar3 = this.t1;
            wibVar3.b = null;
            l53 l53Var2 = wibVar3.h;
            l53Var2.M = null;
            l53Var2.d = null;
            l53Var2.K = false;
            wibVar3.e.setVisibility(8);
            wibVar3.setVisibility(8);
        }
    }

    public final void R(ejb ejbVar) {
        py n;
        jjb jjbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (qh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (jjbVar = this.n) != null && jjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, jjbVar, layoutParams);
            windowManager.addView(jjbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = qh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ejbVar != null) {
            this.G = ejbVar;
            this.K = ejbVar.a;
            rectF.set(ejbVar.c);
            this.H = ejbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ul.q;
            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        e(1.0f, true, new thb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(djb djbVar, ufb ufbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (qh7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = ufbVar;
        this.P1 = ufbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (djbVar != null) {
            this.G = djbVar;
            this.K = djbVar.a;
            rectF.set(djbVar.c);
            this.H = djbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ul.q;
            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        ufb ufbVar2 = this.L1;
        if (ufbVar2 != null) {
            this.d1.setText(ufbVar2.C0);
        }
        K(new thb(this, (byte) 2), j);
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
        sy5 sy5Var;
        zib zibVar = this.Y0;
        if (zibVar != null) {
            zibVar.x(4, true);
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null && (sy5Var = ajbVar.V0) != null) {
            sy5Var.v();
            ajbVar.V0 = null;
        }
        tr8 tr8Var = new tr8((e) new qib(this, (byte) 1), 14, false);
        tr8Var.setOnDismissListener(new dib(this, (byte) 1));
        tr8Var.show();
    }

    public final void U(djb djbVar, ufb ufbVar) {
        int i;
        boolean z;
        int i2;
        py n;
        jjb jjbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (qh7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (jjbVar = this.n) != null && jjbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ul.u3(windowManager, jjbVar, layoutParams);
            windowManager.addView(jjbVar, layoutParams);
            g0();
        }
        this.L1 = ufbVar;
        qhb.a(i3, ufbVar);
        ufb ufbVar2 = this.L1;
        if (ufbVar2 != null && ufbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (ufbVar2 != null && ufbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = qh7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (djbVar != null) {
            this.G = djbVar;
            this.K = djbVar.a;
            rectF.set(djbVar.c);
            this.H = djbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ul.q;
            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
        }
        cjb cjbVar = this.r;
        cjbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        cjbVar.setTranslationX(0.0f);
        cjbVar.setTranslationY(0.0f);
        cjbVar.b(0.0f);
        cjbVar.setScaleX(1.0f);
        cjbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ul.g2(this.b);
        ufb ufbVar3 = this.L1;
        if (ufbVar3 != null) {
            this.d1.setText(ufbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new thb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ph9 ph9Var = this.x1;
        if (ph9Var != null) {
            ph9Var.bringToFront();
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
        cdc cdcVar = this.q1;
        if (cdcVar != null) {
            cdcVar.bringToFront();
        }
        pf8 pf8Var = this.D1;
        if (pf8Var != null) {
            pf8Var.bringToFront();
        }
        hf8 hf8Var = this.F1;
        if (hf8Var != null) {
            hf8Var.bringToFront();
        }
        jf8 jf8Var = this.G1;
        if (jf8Var != null) {
            jf8Var.bringToFront();
        }
        gt8 gt8Var = this.p1;
        if (gt8Var != null) {
            gt8Var.bringToFront();
        }
        cd1 cd1Var = this.r1;
        if (cd1Var != null) {
            cd1Var.bringToFront();
        }
    }

    public final void W(ufb ufbVar, boolean z) {
        File file;
        View view;
        float f;
        ufb ufbVar2;
        boolean z2;
        int i;
        if (ufbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = ufbVar.O0;
            } else {
                file = ufbVar.N0;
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
            ul.n0 = true;
            view.draw(canvas);
            ul.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            hmc textureView = this.Y0.getTextureView();
            if (ufbVar.K && !ufbVar.u && textureView != null) {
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
            File file2 = ufbVar.Q0;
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
                    if4.g(e, true);
                }
            }
            File file3 = ufbVar.P0;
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
                    if4.g(e2, true);
                }
            }
            oib oibVar = this.w1;
            if (oibVar != null && oibVar.r0 != null) {
                canvas.save();
                canvas.scale(f, f);
                oib oibVar2 = this.w1;
                oibVar2.i0 = true;
                l38 l38Var = oibVar2.r0;
                l38Var.a = true;
                l38Var.draw(canvas);
                oib oibVar3 = this.w1;
                oibVar3.r0.a = false;
                oibVar3.i0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = ufb.w(this.c, "jpg");
            if (z) {
                ufbVar2 = ufbVar;
                z2 = z;
                Utilities.g.b(new pf7(this, createBitmap, z2, w, ufbVar2, (byte) 22));
            } else {
                ufbVar2 = ufbVar;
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
                    if4.g(e3, true);
                }
            }
            if (!z2) {
                ufbVar2.N0 = w;
            }
            ufbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        py n;
        int size;
        char c;
        View[] viewPages;
        int i;
        fgc[] fgcVarArr;
        ohb ohbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (ohbVar != null) {
            ohbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        by0 by0Var = by0.APP_ERROR;
        if (z) {
            ms3 ms3Var = this.f1;
            ms3Var.getClass();
            ms3Var.c(fg6.N0("VideoConvertFail"));
            by0Var.a();
            et8 et8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ul.C3(i2, et8Var, null);
            return;
        }
        ajb ajbVar = this.d1;
        if (ajbVar != null && ajbVar.o()) {
            by0Var.a();
            ao aoVar = ajbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ul.C3(i3, aoVar, null);
            ajbVar.e();
            return;
        }
        ufb ufbVar = this.L1;
        int i4 = this.c;
        if ((ufbVar == null || (!ufbVar.g && ufbVar.J0 == 0)) && (n = qh7.s1(i4).g0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = qh7.s1(i4).m5();
        b83 b83Var = this.a;
        char c2 = 1;
        if (ajbVar != null && !this.L1.D0) {
            CharSequence text = ajbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((kub[]) spannable.getSpans(0, text.length(), kub.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new h41(this.n, b83Var).Q(2131624344, 36, ul.P2(fg6.M0(2131744177, null), svb.Xc, 0, new eib(this, (byte) 2), b83Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ul.C3(i5, ajbVar, null);
                    return;
                }
            }
        }
        ufb ufbVar2 = this.L1;
        if (!ufbVar2.g && ufbVar2.J0 == 0) {
            if (this.O != 0) {
                ufbVar2.v0 = qh7.s1(i4).j1(this.O);
            }
            zib zibVar = this.Y0;
            zibVar.x(3, true);
            ohb ohbVar2 = new ohb(this.b, this.L1.I0, b83Var);
            ohbVar2.M0(this.L1.E0);
            ohbVar2.L0(this.L1.v0);
            ohbVar2.v1 = this.N;
            ohbVar2.K1 = new vhb(this, (byte) 15);
            ohbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            ohbVar2.I0(size);
            ohbVar2.G0(false);
            CharSequence text2 = ajbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (fgc fgcVar : (fgc[]) ((Spanned) text2).getSpans(0, text2.length(), fgc.class)) {
                    if (fgcVar != null) {
                        try {
                            TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(Long.parseLong(fgcVar.getURL())));
                            if (X1 != null && !ijc.D(X1) && ijc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(ijc.p(X1));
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
                            TLObject c22 = qh7.s1(i4).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !ijc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !ijc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = qh7.s1(i8).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !ijc.D(user2) && user2.id != 777000 && !ijc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            ohbVar2.I1 = arrayList2;
            ohbVar2.M1 = new vhb(this, (byte) 16);
            ohbVar2.N1 = new vhb(this, (byte) 17);
            ohbVar2.J1 = new aib(this, (byte) 11);
            this.r0 = ohbVar2;
            ufb ufbVar3 = this.L1;
            if (ufbVar3.K) {
                if (zibVar != null && !ufbVar3.f0 && this.g0 != 2) {
                    ufbVar3.e0 = zibVar.getCurrentPosition();
                    mkc vhbVar = new vhb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = zibVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    zibVar.g(vhbVar, viewArr);
                }
                ohb ohbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                thb thbVar = new thb(this, (byte) 28);
                if (bitmap != null) {
                    ohbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                ohbVar3.R1 = bitmapDrawable;
                ohbVar3.S1 = thbVar;
                os1 os1Var = ohbVar3.h1;
                if (os1Var != null) {
                    for (View view3 : os1Var.getViewPages()) {
                        if (view3 instanceof jhb) {
                            jhb jhbVar = (jhb) view3;
                            jhbVar.h(false);
                            jhbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new dib(this, (byte) 0));
            this.r0.show();
            return;
        }
        ufbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(fjb fjbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (fjbVar != null) {
            this.G = fjbVar;
            this.K = fjbVar.a;
            rectF.set(fjbVar.c);
            this.H = fjbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = ul.q;
            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
            this.H = ul.M(8.0f);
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
                    Drawable mutate = activity.getResources().getDrawable(2131232796).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    uo2 uo2Var = new uo2(new ColorDrawable(-14540254), mutate);
                    int M = ul.M(64.0f);
                    int M2 = ul.M(64.0f);
                    uo2Var.e = M;
                    uo2Var.f = M2;
                    this.B0.setCameraThumb(uo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = svb.L5;
                        alertDialog$Builder.l(2131624120, 72, svb.x0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder U2 = ul.U2(fg6.M0(2131746983, null));
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.U = U2;
                        alertDialog$Builder.j(fg6.M0(2131746975, null), new aib(this, (byte) 5));
                        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
                        wdVar.show();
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
                    CameraController.getInstance().initCamera(new thb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = xx4.a().c;
        fib fibVar = this.A2;
        if (!arrayList.contains(fibVar)) {
            arrayList.add(fibVar);
        }
        int i = this.c;
        yt7.f(i).a(this, yt7.D5);
        yt7.f(i).a(this, yt7.e3);
    }

    public final void b0(Runnable runnable) {
        pib pibVar = this.C0;
        if (pibVar != null && pibVar.getTextureView() != null) {
            try {
                Utilities.i.b(new vza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 24));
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
        cjb cjbVar = this.r;
        float f = cjbVar.a;
        float f2 = cjbVar.b;
        cjbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(n63.h);
        this.k2.addListener(new mib(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new nib(this, (byte) 1)).setListener(new ix(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(n63.h).start();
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
        ct3 ct3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            px4 px4Var = this.N0;
            if (px4Var == null) {
                if (z) {
                    s(false);
                }
                px4Var = this.N0;
                if (px4Var == null) {
                    return;
                }
            }
            if (px4Var.V) {
                this.r2 = new whb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            jxa jxaVar = this.p2;
            if (jxaVar != null) {
                jxaVar.d();
                this.p2 = null;
            }
            px4 px4Var2 = this.N0;
            if (px4Var2 == null) {
                if (z) {
                    s(false);
                }
                px4Var2 = this.N0;
                if (px4Var2 == null) {
                    return;
                }
            }
            px4Var2.L = false;
            if (z && (ct3Var = this.O0) != null) {
                ct3Var.a(false);
            }
            int i2 = 4;
            cjb cjbVar = this.r;
            if (cjbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                cjbVar.setImportantForAccessibility(i);
            }
            px4 px4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            px4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            jjb jjbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (jjbVar.getHeight() - this.N0.h()) + (ul.n * 2.5f);
            }
            jjbVar.getHeight();
            px4 px4Var4 = this.N0;
            px4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                jxa jxaVar2 = new jxa(px4Var4, jxa.p, height);
                this.p2 = jxaVar2;
                jxaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new bib(this, (byte) 0));
                this.o2.addListener(new mib(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(n63.h);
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
            if4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        cjb cjbVar = this.r;
        if (z) {
            this.Q.d();
            yt7.e().k(yt7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new bib(this, (byte) 5));
            this.F.addListener(new rn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(n63.h);
            } else if (f <= 0.0f && cjbVar.a >= ul.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(n63.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(n63.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new bb4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        cjbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        i1c i1cVar = this.F0;
        i1cVar.clearAnimation();
        pib pibVar = this.C0;
        if ((pibVar != null && pibVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(i1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    i1cVar.setContentDescription(fg6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            i1cVar.setContentDescription(fg6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                i1cVar.setContentDescription(fg6.M0(2131754909, null));
                i = 2131231760;
            }
            i1cVar.setContentDescription(fg6.M0(2131754910, null));
            i = 2131231759;
        }
        if (i1cVar.n != i) {
            i1cVar.n = i;
            ValueAnimator valueAnimator = i1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                i1cVar.r = null;
            }
            i1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(i1cVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        zm2 zm2Var;
        if (z) {
            uk5 uk5Var = this.m1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            uk5 uk5Var2 = this.n1;
            if (uk5Var2 != null) {
                uk5Var2.f(true);
            }
            uk5 uk5Var3 = this.l1;
            if (uk5Var3 != null) {
                uk5Var3.f(true);
            }
            uk5 uk5Var4 = this.X0;
            if (uk5Var4 != null) {
                uk5Var4.f(true);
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
        if (z && (zm2Var = this.J0) != null && zm2Var.e) {
            zm2Var.a(false, z2);
        }
        m0(z2);
        hib hibVar = this.R0;
        qk5 qk5Var = this.V0;
        qk5 qk5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qk5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = ul.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qk5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qk5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = ul.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qk5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(hibVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = ul.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(hibVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(n63.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        qk5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = ul.M(16.0f);
        }
        qk5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        qk5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = ul.M(16.0f);
        }
        qk5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        hibVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = ul.M(16.0f);
        }
        hibVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        d99 d99Var = this.g1;
        if (d99Var == null) {
            d99 d99Var2 = new d99(2131624090, ul.M(28.0f), ul.M(28.0f), true, null);
            this.g1 = d99Var2;
            d99Var2.G *= 1.5f;
            d99Var = d99Var2;
        }
        this.h1.setAnimation(d99Var);
        d99 d99Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            d99Var3.J(i, false, false);
        } else if (z) {
            if (d99Var3.b0 > 20) {
                d99Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = d99Var3.b0;
            if (i2 != 0 && i2 < 43) {
                d99Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        ufb ufbVar;
        Runnable runnable2;
        zib zibVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        rf8 rf8Var = this.C1;
        if (rf8Var != null && (ufbVar = this.L1) != null) {
            ufbVar.j |= rf8Var.a();
            ufb ufbVar2 = this.L1;
            rf8 rf8Var2 = this.C1;
            File file = ufbVar2.Z0;
            if (file != null) {
                file.delete();
                ufbVar2.Z0 = null;
            }
            et6 savedFilterState = rf8Var2.getSavedFilterState();
            ufbVar2.a1 = savedFilterState;
            if (!ufbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = rf8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = ufbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, ufbVar2.k0 / 2.0f, ufbVar2.l0 / 2.0f);
                        matrix.postRotate(-ufbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        ufbVar2.n0.preScale(ufbVar2.k0 / createBitmap.getWidth(), ufbVar2.l0 / createBitmap.getHeight());
                        ufbVar2.k0 = createBitmap.getWidth();
                        ufbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = ufbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            ufbVar2.Z0.delete();
                        }
                        String k = ufb.k(ufbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = ufbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        ufbVar2.Z0 = ufb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(ufbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new hg7(ufbVar2, createBitmap, z, runnable2, (byte) 18));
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
                ufb ufbVar3 = this.L1;
                if (!ufbVar3.K && (zibVar = this.Y0) != null) {
                    zibVar.set(ufbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new mp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            xib xibVar = this.i0;
            if (xibVar.getMeasuredWidth() > 0 && xibVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, xibVar.getMeasuredWidth() / 2.0f, xibVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(xibVar.getMeasuredWidth() / xibVar.getMeasuredHeight(), xibVar.getMeasuredHeight() / xibVar.getMeasuredWidth(), xibVar.getMeasuredWidth() / 2.0f, xibVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / xibVar.getMeasuredWidth()) * this.L1.k0, (1.0f / xibVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(xibVar.getMeasuredWidth() / this.L1.i0, xibVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(py pyVar, boolean z) {
        if (this.B2) {
            return;
        }
        z86 z86Var = new z86(pyVar.b(), this.c, null, this.b, new qib(this, (byte) 0));
        z86Var.O1 = A();
        z86Var.setOnDismissListener(new sx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        z86Var.show();
    }

    public final void i() {
        kc8 kc8Var;
        if (this.K) {
            xib xibVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(xibVar.getLeft(), xibVar.getTop(), xibVar.getMeasuredWidth(), xibVar.getMeasuredHeight());
            cjb cjbVar = this.r;
            rectF.offset(cjbVar.getX(), cjbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ul.X1(f, rectF2, rectF, rectF3);
            xibVar.setAlpha(this.J);
            xibVar.setTranslationX((rectF3.left - xibVar.getLeft()) - cjbVar.getX());
            xibVar.setTranslationY((rectF3.top - xibVar.getTop()) - cjbVar.getY());
            fjb fjbVar = this.G;
            if (fjbVar != null && (kc8Var = fjbVar.f) != null) {
                kc8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            xibVar.setScaleX(rectF3.width() / xibVar.getMeasuredWidth());
            xibVar.setScaleY(rectF3.height() / xibVar.getMeasuredHeight());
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
            qoc qocVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = qocVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(n63.h).withEndAction(new whb(this, z, (byte) 2)).start();
                return;
            }
            qocVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        dcd dcdVar = this.W0;
        if (dcdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ul.r(runnable);
            }
            eib eibVar = new eib(this, (byte) 0);
            this.f2 = eibVar;
            ul.f3(eibVar, 2000L);
        } else if (dcdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            dcdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                dcdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(dcdVar, property, f));
            this.g2.addListener(new m8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                eib eibVar2 = new eib(this, (byte) 1);
                this.f2 = eibVar2;
                ul.f3(eibVar2, 2000L);
            }
        }
    }

    public final void k() {
        ufb ufbVar;
        boolean z;
        if (this.w1 != null && (ufbVar = this.L1) != null && ufbVar.u) {
            File file = ufbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                ufbVar = this.L1;
                ufbVar.W0 = null;
            }
            ufbVar.W0 = ufb.w(this.c, "webp");
            oib oibVar = this.w1;
            ufb ufbVar2 = this.L1;
            ArrayList arrayList = ufbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = oibVar.k0(arrayList, false, false, true, z, ufbVar2);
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
                if4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    if4.g(e3, true);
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
        ohb ohbVar = this.r0;
        if (ohbVar != null) {
            ohbVar.dismiss();
            this.r0 = null;
        }
        ohb ohbVar2 = new ohb(this.b, 86400, this.a);
        ohbVar2.K0();
        ohbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = qh7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        ohbVar2.L0(inputPeer);
        ohbVar2.v1 = this.N;
        ohbVar2.K1 = new vhb(this, (byte) 19);
        ohbVar2.z0(false);
        ohbVar2.I0(1);
        ohbVar2.G0(false);
        ohbVar2.M1 = new vhb(this, (byte) 20);
        ohbVar2.J1 = new aib(this, (byte) 12);
        this.r0 = ohbVar2;
        ohbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.l0(int, boolean, boolean):void");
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
        q66 q66Var = this.E;
        if (q66Var != null) {
            q66Var.b(!z);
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
        pib pibVar;
        byte b = this.g0;
        zm2 zm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !zm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        yib yibVar = this.B0;
        boolean i = yibVar.i();
        an2 an2Var = this.H0;
        an2Var.setSelected(i);
        if (zm2Var != null && zm2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !zm2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (pibVar = this.C0) != null && pibVar.a && !zm2Var.e && !yibVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !zm2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(an2Var, z6, z);
        c0(this.I0, zm2Var.e, z);
        if (yibVar.i()) {
            f = yibVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = zm2Var.e;
        uk5 uk5Var = this.o1;
        if (z9) {
            uk5Var.w();
        } else {
            uk5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        ul.R3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        ul.R3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = qh7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = qh7.e1().getFloat("frontflash_warmth", 0.9f);
            un4 un4Var = this.s;
            un4Var.o = f;
            un4Var.n = un4.f(f);
            un4Var.g();
            un4Var.p = qh7.e1().getFloat("frontflash_intensity", 1.0f);
            un4Var.i();
        }
    }

    public final void n0() {
        i1c i1cVar = this.I0;
        i1cVar.setTranslationX(-0.0f);
        float alpha = (i1cVar.getAlpha() * ul.M(46.0f)) + 0.0f;
        j1c j1cVar = this.G0;
        j1cVar.setTranslationX(-alpha);
        float alpha2 = (j1cVar.getAlpha() * ul.M(46.0f)) + alpha;
        an2 an2Var = this.H0;
        an2Var.setTranslationX(-alpha2);
        float alpha3 = (an2Var.getAlpha() * ul.M(46.0f)) + alpha2;
        i1c i1cVar2 = this.F0;
        i1cVar2.setTranslationX(-alpha3);
        float alpha4 = i1cVar2.getAlpha();
        sn4 sn4Var = this.o0;
        sn4Var.setTranslationX(0.0f);
        float alpha5 = sn4Var.getAlpha();
        float M = (alpha4 * ul.M(46.0f)) + alpha3 + ul.M(8.0f);
        zw zwVar = this.J0.a;
        zwVar.setPadding((int) ((alpha5 * ul.M(46.0f)) + 0.0f + ul.M(8.0f)), 0, (int) M, 0);
        zwVar.invalidate();
    }

    public final void o() {
        pib pibVar = this.C0;
        boolean z = false;
        if (pibVar != null && pibVar.getTextureView() != null) {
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
                    f += ul.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        d99 d99Var = this.i1;
        if (d99Var != null) {
            int[] iArr = d99Var.e;
            ufb ufbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (ufbVar != null && ufbVar.y0) {
                    i2 = iArr[0];
                }
                d99Var.L(i2);
                d99 d99Var2 = this.i1;
                if (d99Var2 != null) {
                    d99Var2.start();
                    return;
                }
                return;
            }
            if (ufbVar != null && ufbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            d99Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ohb ohbVar = this.r0;
            if (ohbVar != null) {
                ohbVar.dismiss();
                this.r0 = null;
            }
            ufb ufbVar = this.L1;
            long j = 0;
            if (ufbVar != null && !ufbVar.h) {
                if ((this.w && ufbVar.g) || ufbVar.b != 0) {
                    ufbVar.j = false;
                }
                ufbVar.i(false);
            }
            this.L1 = null;
            jkc jkcVar = this.S;
            zib zibVar = this.Y0;
            if (jkcVar != null && zibVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                inc incVar = zibVar.E;
                if (incVar != null) {
                    incVar.f0();
                    zibVar.E.l0();
                    zibVar.E = null;
                }
                inc incVar2 = zibVar.y;
                if (incVar2 != null) {
                    j = incVar2.S();
                    zibVar.y.f0();
                    zibVar.y.l0();
                    zibVar.y = null;
                }
                inc incVar3 = zibVar.e;
                if (incVar3 != null) {
                    j = incVar3.S();
                    zibVar.e.f0();
                    zibVar.e.l0();
                    zibVar.e = null;
                }
                jkcVar.a(Long.valueOf(j), new whb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (zibVar != null && !z) {
                zibVar.set(null);
            }
            e(0.0f, z, new thb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            xx4.a().c(this.A2);
            int i = this.c;
            yt7.f(i).n(this, yt7.D5);
            yt7.f(i).n(this, yt7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        thb thbVar = new thb(this, (byte) 3);
        oib oibVar = this.w1;
        ufb ufbVar = this.L1;
        if (oibVar != null && ufbVar != null) {
            ufbVar.f();
            boolean l0 = oibVar.l0();
            boolean z = oibVar.o0.getPainting().E;
            Utilities.g.b(new fda(this, oibVar, ufbVar.i0, ufbVar.j0, ufbVar, z, l0, thbVar, (byte) 1));
            return;
        }
        thbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new pib(this, activity, qh7.e1().getBoolean("stories_camera", false));
            uc9 uc9Var = this.P0;
            float f = 0.0f;
            if (uc9Var != null) {
                uc9Var.h0 = 0.0f;
                uc9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new aib(this, (byte) 0));
            j1c j1cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(j1cVar, z, true);
            an2 an2Var = this.H0;
            if (!this.C0.a) {
                f = ul.M(46.0f);
            }
            an2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (qh7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                qh7.e1().edit().putInt("storyhint2", qh7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!iu3.g0(this.C0.getContext()) || !qh7.e1().getBoolean("dualcam", iu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && qh7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            md1 md1Var = this.D0;
            if (md1Var == null) {
                md1Var = new md1(activity, new vhb(this, (byte) 4));
                this.D0 = md1Var;
            }
            md1Var.a(this.C0);
            f1a f1aVar = this.E0;
            if (f1aVar != null) {
                yib yibVar = this.B0;
                Object blurRenderNode = yibVar.getBlurRenderNode();
                f1aVar.G = yibVar;
                f1aVar.H = blurRenderNode;
                f1aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        pib pibVar;
        if ((this.Q1 || this.R1) && (pibVar = this.C0) != null && pibVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        ufb ufbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (ufbVar = this.L1) != null) {
            boolean z = ufbVar.K;
            zib zibVar = this.Y0;
            et6 et6Var = null;
            if (!z) {
                if (ufbVar.Z0 == null) {
                    q = zibVar.getPhotoBitmap();
                } else {
                    aib aibVar = new aib(this, (byte) 4);
                    Point point = ul.q;
                    q = ufb.q(aibVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                hmc textureView = zibVar.getTextureView();
                int orientation = zibVar.getOrientation();
                ufb ufbVar2 = this.L1;
                if (ufbVar2 != null) {
                    et6Var = ufbVar2.a1;
                }
                rf8 rf8Var = new rf8(this.b, textureView, bitmap, null, orientation, et6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = rf8Var;
                this.r.addView(rf8Var);
                pf8 pf8Var = this.D1;
                if (pf8Var != null) {
                    pf8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                zibVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                hf8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                xib xibVar = this.i0;
                if (blurControl != null) {
                    xibVar.addView(blurControl);
                }
                jf8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    xibVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new uhb(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new uhb(this, (byte) 2));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(ul.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        px4 px4Var = this.N0;
        yib yibVar = this.B0;
        if (px4Var != null) {
            if (yibVar != null && yibVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            px4 px4Var2 = this.N0;
            if (z3 != px4Var2.Q) {
                px4Var = px4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (px4Var != null) {
            v();
        }
        ss6 ss6Var = this.n2;
        boolean z4 = !z;
        if (yibVar != null && yibVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        px4 px4Var3 = new px4(this, this.c, this.b, this.a, ss6Var, z, z4, z2);
        this.N0 = px4Var3;
        px4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(yibVar.i());
        this.N0.setMaxCount(Math.min(10, vm2.b() - yibVar.getFilledCount()));
        this.N0.setOnBackClickListener(new thb(this, (byte) 17));
        this.N0.setOnSelectListener(new jq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new am6(this, (byte) 2));
        k96 k96Var = this.m2;
        if (k96Var != null) {
            ds0 ds0Var = this.N0.e;
            ds0Var.B = k96Var;
            ds0Var.k0();
        }
        this.n.addView(this.N0, n0f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kjb.t():void");
    }

    public final void u(boolean z) {
        md1 md1Var = this.D0;
        if (md1Var != null) {
            md1Var.f = null;
            Utilities.e.a((o59) md1Var.h);
            this.D0 = null;
            yib yibVar = this.B0;
            if (yibVar != null) {
                yibVar.c.b(null);
            }
        }
        f1a f1aVar = this.E0;
        if (f1aVar != null) {
            f1aVar.G = null;
            f1aVar.H = null;
            f1aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new thb(this, (byte) 9));
                return;
            }
            b0(new thb(this, (byte) 10));
            this.C0.destroy(true, null);
            ul.D2(this.C0);
            yib yibVar2 = this.B0;
            if (yibVar2 != null) {
                yibVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        px4 px4Var = this.N0;
        if (px4Var == null) {
            return;
        }
        this.n.removeView(px4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        jxa jxaVar = this.p2;
        if (jxaVar != null) {
            jxaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        rf8 rf8Var = this.C1;
        if (rf8Var == null) {
            return;
        }
        rf8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        xib xibVar = this.i0;
        if (textureView != null) {
            xibVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        hf8 hf8Var = this.F1;
        if (hf8Var != null) {
            xibVar.removeView(hf8Var);
            this.F1 = null;
        }
        jf8 jf8Var = this.G1;
        if (jf8Var != null) {
            xibVar.removeView(jf8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        oib oibVar = this.w1;
        if (oibVar != null) {
            oibVar.r0.removeAllViews();
            oib oibVar2 = this.w1;
            ld1 ld1Var = oibVar2.K1;
            if (ld1Var != null) {
                ld1Var.b.c();
                md1 md1Var = ld1Var.c;
                if (md1Var != null) {
                    md1Var.e();
                    ld1Var.c = null;
                }
            }
            oibVar2.o0.h();
            oibVar2.r0.setVisibility(8);
            oibVar2.q0.setVisibility(8);
            oibVar2.e0.postRunnable(new hl6((byte) 12));
            f38 f38Var = oibVar2.O1;
            if (f38Var != null) {
                f38Var.dismiss();
            }
            oo2 oo2Var = oibVar2.t1;
            if (oo2Var != null) {
                oo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ph9 ph9Var = this.x1;
            xib xibVar = this.i0;
            if (ph9Var != null) {
                xibVar.removeView(ph9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                xibVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                xibVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                xibVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                xibVar.removeView(view4);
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
