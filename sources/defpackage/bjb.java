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
public final class bjb implements nt7 {
    public static bjb H2;
    public rm2 A0;
    public View A1;
    public final whb A2;
    public final pib B0;
    public View B1;
    public boolean B2;
    public gib C0;
    public kf8 C1;
    public boolean C2;
    public hd1 D0;
    public final if8 D1;
    public boolean D2;
    public final l66 E;
    public final u0a E0;
    public TextureView E1;
    public lib E2;
    public ValueAnimator F;
    public final b1c F0;
    public af8 F1;
    public float F2;
    public wib G;
    public final c1c G0;
    public cf8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final b1c I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final joc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public lfb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jx4 N0;
    public long N1;
    public long O;
    public ys3 O0;
    public boolean O1;
    public boolean P;
    public final lc9 P0;
    public int P1;
    public final co Q;
    public final b61 Q0;
    public boolean Q1;
    public Runnable R;
    public final yhb R0;
    public boolean R1;
    public ckc S;
    public final rn4 S0;
    public boolean S1;
    public int T;
    public final rn4 T0;
    public boolean T1;
    public int U;
    public final kk5 U0;
    public float U1;
    public int V;
    public final kk5 V0;
    public int V1;
    public boolean W;
    public final xbd W0;
    public boolean W1;
    public boolean X;
    public final ok5 X0;
    public boolean X1;
    public boolean Y;
    public final qib Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final xzb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final aoc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ys8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final rib d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final xhb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final is3 f1;
    public Runnable f2;
    public byte g0;
    public u89 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final x89 h1;
    public xdb h2;
    public final oib i0;
    public u89 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final z81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ok5 l1;
    public boolean l2;
    public final qfb m0;
    public final ok5 m1;
    public f96 m2;
    public final ajb n;
    public final FrameLayout n0;
    public final ok5 n1;
    public ms6 n2;
    public final rn4 o0;
    public final ok5 o1;
    public ValueAnimator o2;
    public final a9a p0;
    public final zs8 p1;
    public axa p2;
    public final gta q0;
    public final xcc q1;
    public Boolean q2;
    public final tib r;
    public fhb r0;
    public xc1 r1;
    public mhb r2;
    public final tn4 s;
    public final rm0 s0;
    public mib s1;
    public AnimatorSet s2;
    public final m10 t0;
    public nib t1;
    public boolean t2;
    public final fx8 u0;
    public final xzb u1;
    public int u2;
    public boolean v0;
    public final b61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public fib w1;
    public xib w2;
    public long x;
    public String x0;
    public eh9 x1;
    public boolean x2;
    public sib y;
    public TLRPC.InputPeer y0;
    public View y1;
    public khb y2;
    public dhb z0;
    public View z1;
    public en3 z2;

    public bjb(Activity activity, int i) {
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
        this.Q = new co((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new dhb();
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
        bib bibVar = new bib(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qx4() {
            @Override
            public final void a(nx4 nx4Var, int[] iArr) {
                lc9 lc9Var = bjb.this.P0;
                if (lc9Var != null) {
                    lc9Var.h();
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
        pl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ajb ajbVar = new ajb(this, activity);
        this.n = ajbVar;
        qhb qhbVar = new qhb(this, (byte) 7);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(ajbVar, qhbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        tn4 tn4Var = new tn4(activity, windowManager, this.n, layoutParams);
        this.s = tn4Var;
        tn4Var.a(new jib(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ajb ajbVar2 = this.n;
        tib tibVar = new tib(this, activity);
        this.r = tibVar;
        ajbVar2.addView(tibVar);
        tib tibVar2 = this.r;
        oib oibVar = new oib(this, activity);
        this.i0 = oibVar;
        tibVar2.addView(oibVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new rm0(this.i0);
        this.t0 = new Object();
        tib tibVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        tibVar3.addView(frameLayout);
        tib tibVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        tibVar4.addView(frameLayout2);
        tib tibVar5 = this.r;
        qfb qfbVar = new qfb((byte) 1, activity, this);
        this.m0 = qfbVar;
        tibVar5.addView(qfbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        tib tibVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        tibVar6.addView(frameLayout3);
        u31.a(this.n, new oz((byte) 16));
        pib pibVar = new pib(this, activity, this.s0, this.r, w73Var);
        this.B0 = pibVar;
        ajb ajbVar3 = this.n;
        Objects.requireNonNull(ajbVar3);
        pibVar.setCancelGestures(new icb(ajbVar3, (byte) 13));
        this.B0.setResetState(new khb(this, (byte) 21));
        this.i0.addView(this.B0, j0f.e(-1, -1, 119));
        this.B0.setOnClickListener(new shb(this, (byte) 13));
        oib oibVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        oibVar2.setBackgroundColor(i2);
        oib oibVar3 = this.i0;
        gj gjVar = ppc.a;
        oibVar3.setOutlineProvider(new npc(0, pl.M(12.0f)));
        this.i0.setClipToOutline(true);
        khb khbVar = new khb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        j63 j63Var = j63.h;
        view.s = new um((View) view, 0L, 350L, j63Var);
        view.J = new s58(view, (byte) 15);
        view.y = khbVar;
        this.D1 = view;
        qib qibVar = new qib(this, activity, this.s0, this.t0);
        this.Y0 = qibVar;
        qibVar.setCollageView(this.B0);
        qib qibVar2 = this.Y0;
        qibVar2.w = new khb(this, (byte) 23);
        qibVar2.setOnTapListener(new khb(this, (byte) 24));
        this.Y0.setVisibility(8);
        qib qibVar3 = this.Y0;
        qibVar3.O = new khb(this, (byte) 25);
        this.i0.addView(qibVar3, j0f.e(-1, -1, 119));
        this.i0.addView(this.D1, j0f.e(-1, -1, 119));
        ajb ajbVar4 = this.n;
        rib ribVar = new rib(this, activity, ajbVar4, ajbVar4, this.r, w73Var, this.s0);
        this.d1 = ribVar;
        ribVar.setAccount(i);
        this.d1.setUiBlurBitmap(new rla((byte) 19));
        u31.a(this.m0, new ty(this, (byte) 21));
        this.d1.setOnHeightUpdate(new lhb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new lhb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new lhb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new lhb(this, (byte) 7));
        fx8 fx8Var = new fx8((byte) 12, activity, this);
        this.u0 = fx8Var;
        this.r.addView(fx8Var);
        xzb xzbVar = new xzb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = xzbVar;
        xzbVar.setOnTimelineClick(new khb(this, (byte) 17));
        this.a1.setOnHeightChange(new khb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, j0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        aoc aocVar = new aoc(activity);
        this.b1 = aocVar;
        aocVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, j0f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, j0f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, j0f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        xzb xzbVar2 = new xzb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = xzbVar2;
        xzbVar2.Y0 = true;
        xzbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, j0f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        xhb xhbVar = new xhb(this, activity, w73Var, this.s0);
        this.e1 = xhbVar;
        xhbVar.setVisibility(8);
        this.m0.addView(this.e1, j0f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(ag6.M0(2131754874, null));
        rn4 rn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        rn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        rn4 rn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        rn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(lvb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new shb(this, (byte) 2));
        this.j0.addView(this.o0, j0f.e(56, 56, 51));
        this.s.a(this.o0);
        a9a a9aVar = new a9a(activity, i);
        this.p0 = a9aVar;
        a9aVar.a(false, false);
        this.p0.setOnClickListener(new o39(this, activity, (byte) 29));
        this.j0.addView(this.p0, j0f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        gta gtaVar = new gta(activity);
        this.q0 = gtaVar;
        gtaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(pl.o());
        this.q0.l(ag6.M0(2131746027, null), false);
        this.q0.getPaint().setShadowLayer(pl.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(pl.M(144.0f));
        this.j0.addView(this.q0, j0f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, j0f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        lhb lhbVar = new lhb(this, (byte) 8);
        ajb ajbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = lhbVar;
        imageView2.a = i;
        imageView2.b = ajbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(lvb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new kj3(imageView2, (byte) 4));
        imageView2.f = new sj2(pl.M(18.0f), pl.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        ok5 ok5Var = new ok5(activity, 1);
        ok5Var.o(1.0f, -71.0f);
        ok5Var.d = 2000L;
        ok5Var.V = false;
        ok5Var.I.r(true, false);
        this.l1 = ok5Var;
        ok5Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.l1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        x89 x89Var = this.h1;
        lfb lfbVar = this.L1;
        if (lfbVar != null && lfbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        x89Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(lvb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new shb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        z81 z81Var = new z81(activity);
        this.k1 = z81Var;
        z81Var.setBackground(lvb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new shb(this, (byte) 4));
        this.k0.addView(this.k1, j0f.r(46, 56, 53));
        this.k0.addView(this.h1, j0f.r(46, 56, 53));
        this.k0.addView(this.f1, j0f.e(46, 56, 53));
        b1c b1cVar = new b1c(activity);
        this.F0 = b1cVar;
        b1cVar.setBackground(lvb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new shb(this, (byte) 5));
        this.F0.setOnLongClickListener(new mt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, j0f.e(56, 56, 53));
        c1c c1cVar = new c1c(activity);
        this.G0 = c1cVar;
        c1cVar.setContentDescription(ag6.M0(2131754882, null));
        this.G0.setOnClickListener(new shb(this, (byte) 6));
        boolean g0 = eu3.g0(activity);
        c1c c1cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        c1cVar2.setVisibility(i4);
        c1c c1cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        c1cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, j0f.e(56, 56, 53));
        ?? b1cVar2 = new b1c(activity);
        this.H0 = b1cVar2;
        b1cVar2.setContentDescription(ag6.M0(2131754891, null));
        this.H0.setBackground(lvb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new shb(this, (byte) 7));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, j0f.e(56, 56, 53));
        b1c b1cVar3 = new b1c(activity);
        this.I0 = b1cVar3;
        b1cVar3.setContentDescription(ag6.M0(2131754890, null));
        this.I0.setBackground(lvb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new shb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, j0f.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new lhb(this, (byte) 9));
        this.j0.addView(this.J0, j0f.e(-1, 56, 53));
        ok5 ok5Var2 = new ok5(activity, 1);
        ok5Var2.o(1.0f, -20.0f);
        ok5Var2.d = 5000L;
        ok5Var2.j(true);
        ok5Var2.u(ag6.M0(2131744311, null));
        ok5Var2.r0 = new wua((byte) 6);
        this.m1 = ok5Var2;
        ok5Var2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.m1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ok5 ok5Var3 = new ok5(activity, 2);
        ok5Var3.o(0.0f, 28.0f);
        ok5Var3.d = 5000L;
        ok5Var3.q(true);
        this.n1 = ok5Var3;
        this.j0.addView(ok5Var3, j0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ok5 ok5Var4 = new ok5(activity, 1);
        ok5Var4.o(1.0f, -20.0f);
        ok5Var4.d = 5000L;
        ok5Var4.u(ag6.M0(2131744299, null));
        this.o1 = ok5Var4;
        ok5Var4.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        this.j0.addView(this.o1, j0f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new um((View) view2, 0L, 250L, j63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        un unVar = new un(false, true, true);
        view2.c = unVar;
        unVar.n(0.3f, 250L, j63Var);
        unVar.w(pl.M(13.0f));
        unVar.u(-1);
        unVar.x(pl.o());
        unVar.setCallback(view2);
        unVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, j0f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        lc9 lc9Var = new lc9(activity);
        this.P0 = lc9Var;
        lc9Var.setDelegate(bibVar);
        lc9 lc9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        lc9Var2.o0 = -1.0f;
        lc9Var2.p0 = z;
        lc9Var2.invalidate();
        this.l0.addView(this.P0, j0f.e(-1, 100, 87));
        this.s.a(this.P0);
        lc9 lc9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        lc9Var3.e(true, f2);
        b61 b61Var = new b61(w73Var, activity, true);
        this.Q0 = b61Var;
        b61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(ag6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, j0f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new shb(this, (byte) 9));
        ok5 ok5Var5 = new ok5(activity, 3);
        ok5Var5.q(true);
        ok5Var5.u(ag6.M0(2131744309, null));
        ok5Var5.h = pl.M(320.0f);
        ok5Var5.d = 5000L;
        ok5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ok5Var5;
        this.l0.addView(ok5Var5, j0f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        xbd xbdVar = new xbd(activity);
        this.W0 = xbdVar;
        xbdVar.N = false;
        xbdVar.setAlpha(0.0f);
        this.l0.addView(this.W0, j0f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new qhb(this, (byte) 8));
        xbd xbdVar2 = this.W0;
        this.U1 = 0.0f;
        xbdVar2.b(false, 0.0f);
        u0a u0aVar = new u0a(activity, i, new khb(this, (byte) 20));
        this.E0 = u0aVar;
        u0aVar.c = new lhb(this, (byte) 10);
        this.l0.addView(u0aVar, j0f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        yhb yhbVar = new yhb(this, activity);
        this.R0 = yhbVar;
        yhbVar.setOnSwitchModeListener(new lhb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new lhb(this, (byte) 12));
        this.n0.addView(this.R0, j0f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(ag6.M0(2131754747, null));
        this.S0.setImageResource(2131232798);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(lvb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, j0f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new shb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(ag6.M0(2131748533, null));
        this.T0.setImageResource(2131232799);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(lvb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, j0f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new shb(this, (byte) 11));
        kk5 kk5Var = new kk5(activity);
        this.U0 = kk5Var;
        this.n0.addView(kk5Var, j0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        kk5 kk5Var2 = new kk5(activity);
        this.V0 = kk5Var2;
        kk5Var2.a.t(ag6.M0(2131744298, null), false, true);
        kk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, j0f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        b61 b61Var2 = new b61(w73Var, activity, true);
        b61Var2.setRoundRadius(24);
        this.v1 = b61Var2;
        b61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(ag6.M0(2131744284, null), false, true);
        this.v1.setOnClickListener(new shb(this, (byte) 12));
        this.n0.addView(this.v1, j0f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, j0f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, ag6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, ag6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, ag6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, ag6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, ag6.M0(2131754806, null));
        String M0 = ag6.M0(2131745312, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        xs8 xs8Var = new xs8(frameLayout5, activity, M0, true);
        frameLayout5.c = xs8Var;
        xs8Var.setContentDescription(ag6.M0(2131745312, null));
        frameLayout5.addView(frameLayout5.c, j0f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new lhb(this, (byte) 13));
        this.n0.addView(this.c1, j0f.e(-1, 52, 23));
        xcc xccVar = new xcc(activity);
        this.q1 = xccVar;
        xccVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, j0f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        zs8 zs8Var = new zs8(activity, i, w73Var);
        this.p1 = zs8Var;
        this.i0.addView(zs8Var, j0f.e(-1, -1, 119));
        m0(false);
    }

    public static bjb D(Activity activity, int i) {
        bjb bjbVar = H2;
        if (bjbVar != null && (bjbVar.b != activity || bjbVar.c != i)) {
            bjbVar.p(false);
            bjbVar = null;
            H2 = null;
        }
        if (bjbVar == null) {
            bjb bjbVar2 = new bjb(activity, i);
            H2 = bjbVar2;
            return bjbVar2;
        }
        return bjbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = a10.e(context, 2131232796);
        int M = pl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new kib(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        bjb bjbVar = H2;
        if (bjbVar != null) {
            bjbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        lfb lfbVar = this.L1;
        if (lfbVar != null) {
            return lfbVar.r();
        }
        return 1;
    }

    public final String B() {
        gib gibVar = this.C0;
        if (gibVar != null && gibVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ys3 C() {
        if (this.O0 == null) {
            ys3 ys3Var = new ys3(this.b);
            this.O0 = ys3Var;
            this.l0.addView(ys3Var, j0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        gib gibVar = this.C0;
        if (gibVar != null && gibVar.getCameraSession() != null) {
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
            u89 u89Var = new u89(2131624237, pl.M(28.0f), pl.M(28.0f), true, null);
            this.i1 = u89Var;
            u89Var.h = true;
            lfb lfbVar = this.L1;
            if (lfbVar != null && lfbVar.y0) {
                u89Var.I(35);
                this.i1.L(36);
            } else {
                u89Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int v0 = lvb.v0(lvb.J9, this.a);
            this.i1.M(v0, "Sunny");
            this.i1.M(v0, "Path 6");
            this.i1.M(v0, "Path");
            this.i1.M(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(lvb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new shb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, j0f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        fib fibVar = this.w1;
        if (fibVar == null) {
            return;
        }
        this.w2 = null;
        fibVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-pl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(pl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-pl.M(32.0f));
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
        jx4 jx4Var;
        if (!this.X && (jx4Var = this.N0) != null) {
            if (jx4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (pl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pl.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            xdb xdbVar = this.h2;
            if (xdbVar != null) {
                pl.r(xdbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new xdb(this, runnable, (byte) 16);
            qib qibVar = this.Y0;
            qibVar.setAlpha(0.0f);
            qibVar.setVisibility(0);
            qibVar.n(this.L1, this.h2, j);
            qibVar.q(this.L1, false);
            pl.f3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.L():boolean");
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
        lc9 lc9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            lc9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        rib ribVar = this.d1;
        qfb qfbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            qfbVar.setVisibility(i8);
            ribVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        aoc aocVar = this.b1;
        qib qibVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            qfbVar.setVisibility(i5);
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
            qibVar.setVisibility(i6);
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
            xcc xccVar = this.q1;
            xccVar.setAlpha(0.0f);
            xccVar.setVisibility(8);
            aocVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        if8 if8Var = this.D1;
        if (i2 == 1) {
            lfb lfbVar = this.L1;
            if (lfbVar == null || !lfbVar.n) {
                t();
                G();
            }
            if (if8Var != null) {
                if8Var.setAllowTouch(false);
            }
            qibVar.x(2, false);
            qibVar.x(3, false);
            qibVar.x(4, false);
            qibVar.x(5, false);
            qibVar.x(7, false);
            lfb lfbVar2 = this.L1;
            j = 0;
            if (lfbVar2 != null && lfbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            aocVar.setVisibility(i4);
            qfbVar.setAlpha(1.0f);
            qfbVar.setTranslationY(0.0f);
            lfb lfbVar3 = this.L1;
            if (lfbVar3 == null || lfbVar3.J0 == 0) {
                i9 = 0;
            }
            ribVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ys3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            bf3 bf3Var = C.h;
            if (bf3Var != null) {
                pl.r(bf3Var);
            }
            bf3 bf3Var2 = new bf3(C, (byte) 18);
            C.h = bf3Var2;
            pl.f3(bf3Var2, 3500L);
            lc9Var.h();
        }
        this.W1 = false;
        if (if8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if8Var.setAllowTouch(z2);
        }
        if (ribVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            ribVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            sw6.d0(i10).D(0);
            sw6.d0(i10).Y0(false, true, false, 0);
            sw6.d0(i10).Y0(false, true, false, 2);
            mdb O1 = kh7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            kh7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            oib oibVar = this.i0;
            oibVar.setAlpha(1.0f);
            oibVar.setTranslationX(0.0f);
            oibVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        khb khbVar = this.y2;
        if (khbVar != null) {
            khbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        lfb lfbVar = this.L1;
        if (lfbVar != null) {
            if (lfbVar.n) {
                t();
                G();
                r();
            } else if (lfbVar.u) {
                if (lfbVar.K) {
                    this.Y0.t(lfbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ch9 ch9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new khb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        rib ribVar = this.d1;
        if (ribVar != null) {
            ribVar.f.v();
        }
        lc9 lc9Var = this.P0;
        if (lc9Var != null) {
            lc9Var.h();
        }
        zs8 zs8Var = this.p1;
        if (zs8Var != null) {
            mdb O1 = kh7.s1(zs8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(nic.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            zs8Var.b = O1.b.m() + i + 1;
            zs8Var.c.invalidate();
        }
        fib fibVar = this.w1;
        if (fibVar != null && (ch9Var = fibVar.I0.d) != null) {
            ch9Var.postRunnable(ch9Var.x);
        }
        qib qibVar = this.Y0;
        if (qibVar != null) {
            qibVar.x(0, false);
        }
        dt3 dt3Var = kh7.s1(this.c).O1().w;
        if (!dt3Var.c && !dt3Var.d) {
            dt3Var.d = true;
            zs3 zs3Var = new zs3(dt3Var, (byte) 1);
            ak7 a0 = ak7.a0(dt3Var.a);
            a0.a.b(new re7((Object) a0, false, (Object) zs3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        fib fibVar;
        mib mibVar;
        nib nibVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        fib fibVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (fibVar2 = this.w1) != null) {
            fibVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (fibVar = this.w1) != null) {
            fibVar.X0.setLayerType(0, null);
        }
        if8 if8Var = this.D1;
        if (if8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            if8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            mib mibVar2 = this.s1;
            if (mibVar2 != null) {
                mibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (mibVar = this.s1) != null) {
            mibVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            mib mibVar3 = this.s1;
            mibVar3.y = null;
            h53 h53Var = mibVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            mibVar3.d.setVisibility(8);
            mibVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            nib nibVar2 = this.t1;
            if (nibVar2 != null) {
                nibVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (nibVar = this.t1) != null) {
            nibVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            nib nibVar3 = this.t1;
            nibVar3.b = null;
            h53 h53Var2 = nibVar3.h;
            h53Var2.M = null;
            h53Var2.d = null;
            h53Var2.K = false;
            nibVar3.e.setVisibility(8);
            nibVar3.setVisibility(8);
        }
    }

    public final void R(vib vibVar) {
        ky n;
        ajb ajbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kh7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ajbVar = this.n) != null && ajbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, ajbVar, layoutParams);
            windowManager.addView(ajbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = kh7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (vibVar != null) {
            this.G = vibVar;
            this.K = vibVar.a;
            rectF.set(vibVar.c);
            this.H = vibVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = pl.q;
            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        e(1.0f, true, new khb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(uib uibVar, lfb lfbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (kh7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = lfbVar;
        this.P1 = lfbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (uibVar != null) {
            this.G = uibVar;
            this.K = uibVar.a;
            rectF.set(uibVar.c);
            this.H = uibVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = pl.q;
            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        lfb lfbVar2 = this.L1;
        if (lfbVar2 != null) {
            this.d1.setText(lfbVar2.C0);
        }
        K(new khb(this, (byte) 2), j);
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
        ny5 ny5Var;
        qib qibVar = this.Y0;
        if (qibVar != null) {
            qibVar.x(4, true);
        }
        rib ribVar = this.d1;
        if (ribVar != null && (ny5Var = ribVar.V0) != null) {
            ny5Var.v();
            ribVar.V0 = null;
        }
        mr8 mr8Var = new mr8((e) new hib(this, (byte) 1), 14, false);
        mr8Var.setOnDismissListener(new uhb(this, (byte) 1));
        mr8Var.show();
    }

    public final void U(uib uibVar, lfb lfbVar) {
        int i;
        boolean z;
        int i2;
        ky n;
        ajb ajbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (kh7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ajbVar = this.n) != null && ajbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            pl.u3(windowManager, ajbVar, layoutParams);
            windowManager.addView(ajbVar, layoutParams);
            g0();
        }
        this.L1 = lfbVar;
        hhb.a(i3, lfbVar);
        lfb lfbVar2 = this.L1;
        if (lfbVar2 != null && lfbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (lfbVar2 != null && lfbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = kh7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (uibVar != null) {
            this.G = uibVar;
            this.K = uibVar.a;
            rectF.set(uibVar.c);
            this.H = uibVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = pl.q;
            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
        }
        tib tibVar = this.r;
        tibVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        tibVar.setTranslationX(0.0f);
        tibVar.setTranslationY(0.0f);
        tibVar.b(0.0f);
        tibVar.setScaleX(1.0f);
        tibVar.setScaleY(1.0f);
        this.L = 0.0f;
        pl.g2(this.b);
        lfb lfbVar3 = this.L1;
        if (lfbVar3 != null) {
            this.d1.setText(lfbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new khb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        eh9 eh9Var = this.x1;
        if (eh9Var != null) {
            eh9Var.bringToFront();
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
        xcc xccVar = this.q1;
        if (xccVar != null) {
            xccVar.bringToFront();
        }
        if8 if8Var = this.D1;
        if (if8Var != null) {
            if8Var.bringToFront();
        }
        af8 af8Var = this.F1;
        if (af8Var != null) {
            af8Var.bringToFront();
        }
        cf8 cf8Var = this.G1;
        if (cf8Var != null) {
            cf8Var.bringToFront();
        }
        zs8 zs8Var = this.p1;
        if (zs8Var != null) {
            zs8Var.bringToFront();
        }
        xc1 xc1Var = this.r1;
        if (xc1Var != null) {
            xc1Var.bringToFront();
        }
    }

    public final void W(lfb lfbVar, boolean z) {
        File file;
        View view;
        float f;
        lfb lfbVar2;
        boolean z2;
        int i;
        if (lfbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = lfbVar.O0;
            } else {
                file = lfbVar.N0;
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
            pl.n0 = true;
            view.draw(canvas);
            pl.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            amc textureView = this.Y0.getTextureView();
            if (lfbVar.K && !lfbVar.u && textureView != null) {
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
            File file2 = lfbVar.Q0;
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
                    ef4.g(e, true);
                }
            }
            File file3 = lfbVar.P0;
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
                    ef4.g(e2, true);
                }
            }
            fib fibVar = this.w1;
            if (fibVar != null && fibVar.L0 != null) {
                canvas.save();
                canvas.scale(f, f);
                fib fibVar2 = this.w1;
                fibVar2.C0 = true;
                e38 e38Var = fibVar2.L0;
                e38Var.a = true;
                e38Var.draw(canvas);
                fib fibVar3 = this.w1;
                fibVar3.L0.a = false;
                fibVar3.C0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = lfb.w(this.c, "jpg");
            if (z) {
                lfbVar2 = lfbVar;
                z2 = z;
                Utilities.g.b(new kf7(this, createBitmap, z2, w, lfbVar2, (byte) 22));
            } else {
                lfbVar2 = lfbVar;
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
                    ef4.g(e3, true);
                }
            }
            if (!z2) {
                lfbVar2.N0 = w;
            }
            lfbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        ky n;
        int size;
        char c;
        View[] viewPages;
        yfc[] yfcVarArr;
        fhb fhbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (fhbVar != null) {
            fhbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        wx0 wx0Var = wx0.APP_ERROR;
        if (z) {
            is3 is3Var = this.f1;
            is3Var.getClass();
            is3Var.c(ag6.N0("VideoConvertFail"));
            wx0Var.a();
            xs8 xs8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            pl.C3(i, xs8Var, null);
            return;
        }
        rib ribVar = this.d1;
        if (ribVar != null && ribVar.o()) {
            wx0Var.a();
            vn vnVar = ribVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            pl.C3(i2, vnVar, null);
            ribVar.e();
            return;
        }
        lfb lfbVar = this.L1;
        int i3 = this.c;
        if ((lfbVar == null || (!lfbVar.g && lfbVar.J0 == 0)) && (n = kh7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = kh7.s1(i3).m5();
        w73 w73Var = this.a;
        char c2 = 1;
        if (ribVar != null && !this.L1.D0) {
            CharSequence text = ribVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((dub[]) spannable.getSpans(0, text.length(), dub.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new c41(this.n, w73Var).Q(2131624343, 36, pl.P2(ag6.M0(2131744176, null), lvb.Xc, 0, new vhb(this, (byte) 1), w73Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    pl.C3(i4, ribVar, null);
                    return;
                }
            }
        }
        lfb lfbVar2 = this.L1;
        if (!lfbVar2.g && lfbVar2.J0 == 0) {
            if (this.O != 0) {
                lfbVar2.v0 = kh7.s1(i3).j1(this.O);
            }
            qib qibVar = this.Y0;
            qibVar.x(3, true);
            fhb fhbVar2 = new fhb(this.b, this.L1.I0, w73Var);
            fhbVar2.M0(this.L1.E0);
            fhbVar2.L0(this.L1.v0);
            fhbVar2.v1 = this.N;
            fhbVar2.K1 = new lhb(this, (byte) 15);
            fhbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            fhbVar2.I0(size);
            fhbVar2.G0(false);
            CharSequence text2 = ribVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (yfc yfcVar : (yfc[]) ((Spanned) text2).getSpans(0, text2.length(), yfc.class)) {
                    if (yfcVar != null) {
                        try {
                            TLRPC.User X1 = kh7.s1(i3).X1(Long.valueOf(Long.parseLong(yfcVar.getURL())));
                            if (X1 != null && !bjc.D(X1) && bjc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(bjc.p(X1));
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
                            TLObject c22 = kh7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !bjc.D(user) && user.id != 777000 && !bjc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = kh7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !bjc.D(user2) && user2.id != 777000 && !bjc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            fhbVar2.I1 = arrayList2;
            fhbVar2.M1 = new lhb(this, (byte) 16);
            fhbVar2.N1 = new lhb(this, (byte) 17);
            fhbVar2.J1 = new qhb(this, (byte) 11);
            this.r0 = fhbVar2;
            lfb lfbVar3 = this.L1;
            if (lfbVar3.K) {
                if (qibVar != null && !lfbVar3.f0 && this.g0 != 2) {
                    lfbVar3.e0 = qibVar.getCurrentPosition();
                    fkc lhbVar = new lhb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = qibVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    qibVar.g(lhbVar, viewArr);
                }
                fhb fhbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                khb khbVar = new khb(this, (byte) 27);
                if (bitmap != null) {
                    fhbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                fhbVar3.R1 = bitmapDrawable;
                fhbVar3.S1 = khbVar;
                is1 is1Var = fhbVar3.h1;
                if (is1Var != null) {
                    for (View view3 : is1Var.getViewPages()) {
                        if (view3 instanceof ahb) {
                            ahb ahbVar = (ahb) view3;
                            ahbVar.h(false);
                            ahbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new uhb(this, (byte) 0));
            this.r0.show();
            return;
        }
        lfbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(wib wibVar) {
        int i = 0;
        RectF rectF = this.I;
        if (wibVar != null) {
            this.G = wibVar;
            this.K = wibVar.a;
            rectF.set(wibVar.c);
            this.H = wibVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = pl.q;
            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
            this.H = pl.M(8.0f);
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
                    qo2 qo2Var = new qo2(new ColorDrawable(-14540254), mutate);
                    int M = pl.M(64.0f);
                    int M2 = pl.M(64.0f);
                    qo2Var.e = M;
                    qo2Var.f = M2;
                    this.B0.setCameraThumb(qo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = lvb.L5;
                        alertDialog$Builder.l(2131624119, 72, lvb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder U2 = pl.U2(ag6.M0(2131746982, null));
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.U = U2;
                        alertDialog$Builder.j(ag6.M0(2131746974, null), new qhb(this, (byte) 5));
                        alertDialog$Builder.g(ag6.M0(2131751729, null), null);
                        qdVar.show();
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
                    CameraController.getInstance().initCamera(new khb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rx4.a().c;
        whb whbVar = this.A2;
        if (!arrayList.contains(whbVar)) {
            arrayList.add(whbVar);
        }
        int i = this.c;
        rt7.f(i).a(this, rt7.D5);
        rt7.f(i).a(this, rt7.e3);
    }

    public final void b0(Runnable runnable) {
        gib gibVar = this.C0;
        if (gibVar != null && gibVar.getTextureView() != null) {
            try {
                Utilities.i.b(new mza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 24));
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
        tib tibVar = this.r;
        float f = tibVar.a;
        float f2 = tibVar.b;
        tibVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new dib(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new eib(this, (byte) 1)).setListener(new dx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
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
        ys3 ys3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            jx4 jx4Var = this.N0;
            if (jx4Var == null) {
                if (z) {
                    s(false);
                }
                jx4Var = this.N0;
                if (jx4Var == null) {
                    return;
                }
            }
            if (jx4Var.V) {
                this.r2 = new mhb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            axa axaVar = this.p2;
            if (axaVar != null) {
                axaVar.d();
                this.p2 = null;
            }
            jx4 jx4Var2 = this.N0;
            if (jx4Var2 == null) {
                if (z) {
                    s(false);
                }
                jx4Var2 = this.N0;
                if (jx4Var2 == null) {
                    return;
                }
            }
            jx4Var2.L = false;
            if (z && (ys3Var = this.O0) != null) {
                ys3Var.a(false);
            }
            int i2 = 4;
            tib tibVar = this.r;
            if (tibVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                tibVar.setImportantForAccessibility(i);
            }
            jx4 jx4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            jx4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ajb ajbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (ajbVar.getHeight() - this.N0.h()) + (pl.n * 2.5f);
            }
            ajbVar.getHeight();
            jx4 jx4Var4 = this.N0;
            jx4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                axa axaVar2 = new axa(jx4Var4, axa.p, height);
                this.p2 = axaVar2;
                axaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new rhb(this, (byte) 0));
                this.o2.addListener(new dib(this, (byte) 1));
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
            ef4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        tib tibVar = this.r;
        if (z) {
            this.Q.d();
            rt7.e().k(rt7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new rhb(this, (byte) 5));
            this.F.addListener(new qn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(j63.h);
            } else if (f <= 0.0f && tibVar.a >= pl.M(20.0f)) {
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
        tibVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        b1c b1cVar = this.F0;
        b1cVar.clearAnimation();
        gib gibVar = this.C0;
        if ((gibVar != null && gibVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(b1cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    b1cVar.setContentDescription(ag6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            b1cVar.setContentDescription(ag6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                b1cVar.setContentDescription(ag6.M0(2131754909, null));
                i = 2131231760;
            }
            b1cVar.setContentDescription(ag6.M0(2131754910, null));
            i = 2131231759;
        }
        if (b1cVar.n != i) {
            b1cVar.n = i;
            ValueAnimator valueAnimator = b1cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                b1cVar.r = null;
            }
            b1cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(b1cVar, z, true);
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
            ok5 ok5Var = this.m1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = this.n1;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
            }
            ok5 ok5Var3 = this.l1;
            if (ok5Var3 != null) {
                ok5Var3.f(true);
            }
            ok5 ok5Var4 = this.X0;
            if (ok5Var4 != null) {
                ok5Var4.f(true);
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
        yhb yhbVar = this.R0;
        kk5 kk5Var = this.V0;
        kk5 kk5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(kk5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = pl.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kk5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(kk5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = pl.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(kk5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(yhbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = pl.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(yhbVar, property2, f5));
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
        kk5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = pl.M(16.0f);
        }
        kk5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        kk5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = pl.M(16.0f);
        }
        kk5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        yhbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = pl.M(16.0f);
        }
        yhbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        u89 u89Var = this.g1;
        if (u89Var == null) {
            u89 u89Var2 = new u89(2131624089, pl.M(28.0f), pl.M(28.0f), true, null);
            this.g1 = u89Var2;
            u89Var2.G *= 1.5f;
            u89Var = u89Var2;
        }
        this.h1.setAnimation(u89Var);
        u89 u89Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            u89Var3.J(i, false, false);
        } else if (z) {
            if (u89Var3.b0 > 20) {
                u89Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = u89Var3.b0;
            if (i2 != 0 && i2 < 43) {
                u89Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        lfb lfbVar;
        Runnable runnable2;
        qib qibVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        kf8 kf8Var = this.C1;
        if (kf8Var != null && (lfbVar = this.L1) != null) {
            lfbVar.j |= kf8Var.a();
            lfb lfbVar2 = this.L1;
            kf8 kf8Var2 = this.C1;
            File file = lfbVar2.Z0;
            if (file != null) {
                file.delete();
                lfbVar2.Z0 = null;
            }
            ys6 savedFilterState = kf8Var2.getSavedFilterState();
            lfbVar2.a1 = savedFilterState;
            if (!lfbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = kf8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = lfbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, lfbVar2.k0 / 2.0f, lfbVar2.l0 / 2.0f);
                        matrix.postRotate(-lfbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        lfbVar2.n0.preScale(lfbVar2.k0 / createBitmap.getWidth(), lfbVar2.l0 / createBitmap.getHeight());
                        lfbVar2.k0 = createBitmap.getWidth();
                        lfbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = lfbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            lfbVar2.Z0.delete();
                        }
                        String k = lfb.k(lfbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = lfbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        lfbVar2.Z0 = lfb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(lfbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new ag7(lfbVar2, createBitmap, z, runnable2, (byte) 19));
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
                lfb lfbVar3 = this.L1;
                if (!lfbVar3.K && (qibVar = this.Y0) != null) {
                    qibVar.set(lfbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new hp(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            oib oibVar = this.i0;
            if (oibVar.getMeasuredWidth() > 0 && oibVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, oibVar.getMeasuredWidth() / 2.0f, oibVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(oibVar.getMeasuredWidth() / oibVar.getMeasuredHeight(), oibVar.getMeasuredHeight() / oibVar.getMeasuredWidth(), oibVar.getMeasuredWidth() / 2.0f, oibVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / oibVar.getMeasuredWidth()) * this.L1.k0, (1.0f / oibVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(oibVar.getMeasuredWidth() / this.L1.i0, oibVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(ky kyVar, boolean z) {
        if (this.B2) {
            return;
        }
        u86 u86Var = new u86(kyVar.b(), this.c, null, this.b, new hib(this, (byte) 0));
        u86Var.O1 = A();
        u86Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        u86Var.show();
    }

    public final void i() {
        dc8 dc8Var;
        if (this.K) {
            oib oibVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(oibVar.getLeft(), oibVar.getTop(), oibVar.getMeasuredWidth(), oibVar.getMeasuredHeight());
            tib tibVar = this.r;
            rectF.offset(tibVar.getX(), tibVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            pl.X1(f, rectF2, rectF, rectF3);
            oibVar.setAlpha(this.J);
            oibVar.setTranslationX((rectF3.left - oibVar.getLeft()) - tibVar.getX());
            oibVar.setTranslationY((rectF3.top - oibVar.getTop()) - tibVar.getY());
            wib wibVar = this.G;
            if (wibVar != null && (dc8Var = wibVar.f) != null) {
                dc8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            oibVar.setScaleX(rectF3.width() / oibVar.getMeasuredWidth());
            oibVar.setScaleY(rectF3.height() / oibVar.getMeasuredHeight());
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
            joc jocVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = jocVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(j63.h).withEndAction(new mhb(this, z, (byte) 2)).start();
                return;
            }
            jocVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        xbd xbdVar = this.W0;
        if (xbdVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                pl.r(runnable);
            }
            khb khbVar = new khb(this, (byte) 29);
            this.f2 = khbVar;
            pl.f3(khbVar, 2000L);
        } else if (xbdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            xbdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                xbdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(xbdVar, property, f));
            this.g2.addListener(new b8a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                vhb vhbVar = new vhb(this, (byte) 0);
                this.f2 = vhbVar;
                pl.f3(vhbVar, 2000L);
            }
        }
    }

    public final void k() {
        lfb lfbVar;
        boolean z;
        if (this.w1 != null && (lfbVar = this.L1) != null && lfbVar.u) {
            File file = lfbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                lfbVar = this.L1;
                lfbVar.W0 = null;
            }
            lfbVar.W0 = lfb.w(this.c, "webp");
            fib fibVar = this.w1;
            lfb lfbVar2 = this.L1;
            ArrayList arrayList = lfbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap s0 = fibVar.s0(arrayList, false, false, true, z, lfbVar2);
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
                ef4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    ef4.g(e3, true);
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
        fhb fhbVar = this.r0;
        if (fhbVar != null) {
            fhbVar.dismiss();
            this.r0 = null;
        }
        fhb fhbVar2 = new fhb(this.b, 86400, this.a);
        fhbVar2.K0();
        fhbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = kh7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        fhbVar2.L0(inputPeer);
        fhbVar2.v1 = this.N;
        fhbVar2.K1 = new lhb(this, (byte) 19);
        fhbVar2.z0(false);
        fhbVar2.I0(1);
        fhbVar2.G0(false);
        fhbVar2.M1 = new lhb(this, (byte) 20);
        fhbVar2.J1 = new qhb(this, (byte) 12);
        this.r0 = fhbVar2;
        fhbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.l0(int, boolean, boolean):void");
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
        l66 l66Var = this.E;
        if (l66Var != null) {
            l66Var.b(!z);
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
        gib gibVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !vm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        pib pibVar = this.B0;
        boolean i = pibVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (gibVar = this.C0) != null && gibVar.a && !vm2Var.e && !pibVar.i()) {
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
        if (pibVar.i()) {
            f = pibVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = vm2Var.e;
        ok5 ok5Var = this.o1;
        if (z9) {
            ok5Var.w();
        } else {
            ok5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        pl.R3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        pl.R3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = kh7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = kh7.e1().getFloat("frontflash_warmth", 0.9f);
            tn4 tn4Var = this.s;
            tn4Var.o = f;
            tn4Var.n = tn4.f(f);
            tn4Var.g();
            tn4Var.p = kh7.e1().getFloat("frontflash_intensity", 1.0f);
            tn4Var.i();
        }
    }

    public final void n0() {
        b1c b1cVar = this.I0;
        b1cVar.setTranslationX(-0.0f);
        float alpha = (b1cVar.getAlpha() * pl.M(46.0f)) + 0.0f;
        c1c c1cVar = this.G0;
        c1cVar.setTranslationX(-alpha);
        float alpha2 = (c1cVar.getAlpha() * pl.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * pl.M(46.0f)) + alpha2;
        b1c b1cVar2 = this.F0;
        b1cVar2.setTranslationX(-alpha3);
        float alpha4 = b1cVar2.getAlpha();
        rn4 rn4Var = this.o0;
        rn4Var.setTranslationX(0.0f);
        float alpha5 = rn4Var.getAlpha();
        float M = (alpha4 * pl.M(46.0f)) + alpha3 + pl.M(8.0f);
        uw uwVar = this.J0.a;
        uwVar.setPadding((int) ((alpha5 * pl.M(46.0f)) + 0.0f + pl.M(8.0f)), 0, (int) M, 0);
        uwVar.invalidate();
    }

    public final void o() {
        gib gibVar = this.C0;
        boolean z = false;
        if (gibVar != null && gibVar.getTextureView() != null) {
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
                    f += pl.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        u89 u89Var = this.i1;
        if (u89Var != null) {
            int[] iArr = u89Var.e;
            lfb lfbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (lfbVar != null && lfbVar.y0) {
                    i2 = iArr[0];
                }
                u89Var.L(i2);
                u89 u89Var2 = this.i1;
                if (u89Var2 != null) {
                    u89Var2.start();
                    return;
                }
                return;
            }
            if (lfbVar != null && lfbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            u89Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            fhb fhbVar = this.r0;
            if (fhbVar != null) {
                fhbVar.dismiss();
                this.r0 = null;
            }
            lfb lfbVar = this.L1;
            long j = 0;
            if (lfbVar != null && !lfbVar.h) {
                if ((this.w && lfbVar.g) || lfbVar.b != 0) {
                    lfbVar.j = false;
                }
                lfbVar.i(false);
            }
            this.L1 = null;
            ckc ckcVar = this.S;
            qib qibVar = this.Y0;
            if (ckcVar != null && qibVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                bnc bncVar = qibVar.E;
                if (bncVar != null) {
                    bncVar.f0();
                    qibVar.E.l0();
                    qibVar.E = null;
                }
                bnc bncVar2 = qibVar.y;
                if (bncVar2 != null) {
                    j = bncVar2.S();
                    qibVar.y.f0();
                    qibVar.y.l0();
                    qibVar.y = null;
                }
                bnc bncVar3 = qibVar.e;
                if (bncVar3 != null) {
                    j = bncVar3.S();
                    qibVar.e.f0();
                    qibVar.e.l0();
                    qibVar.e = null;
                }
                ckcVar.a(Long.valueOf(j), new mhb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (qibVar != null && !z) {
                qibVar.set(null);
            }
            e(0.0f, z, new khb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            rx4.a().c(this.A2);
            int i = this.c;
            rt7.f(i).n(this, rt7.D5);
            rt7.f(i).n(this, rt7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        khb khbVar = new khb(this, (byte) 3);
        fib fibVar = this.w1;
        lfb lfbVar = this.L1;
        if (fibVar != null && lfbVar != null) {
            lfbVar.f();
            boolean t0 = fibVar.t0();
            boolean z = fibVar.I0.getPainting().E;
            Utilities.g.b(new uca(this, fibVar, lfbVar.i0, lfbVar.j0, lfbVar, z, t0, khbVar, (byte) 1));
            return;
        }
        khbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new gib(this, activity, kh7.e1().getBoolean("stories_camera", false));
            lc9 lc9Var = this.P0;
            float f = 0.0f;
            if (lc9Var != null) {
                lc9Var.h0 = 0.0f;
                lc9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new qhb(this, (byte) 0));
            c1c c1cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(c1cVar, z, true);
            wm2 wm2Var = this.H0;
            if (!this.C0.a) {
                f = pl.M(46.0f);
            }
            wm2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (kh7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                kh7.e1().edit().putInt("storyhint2", kh7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!eu3.g0(this.C0.getContext()) || !kh7.e1().getBoolean("dualcam", eu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && kh7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            hd1 hd1Var = this.D0;
            if (hd1Var == null) {
                hd1Var = new hd1(activity, new lhb(this, (byte) 4));
                this.D0 = hd1Var;
            }
            hd1Var.a(this.C0);
            u0a u0aVar = this.E0;
            if (u0aVar != null) {
                pib pibVar = this.B0;
                Object blurRenderNode = pibVar.getBlurRenderNode();
                u0aVar.G = pibVar;
                u0aVar.H = blurRenderNode;
                u0aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        gib gibVar;
        if ((this.Q1 || this.R1) && (gibVar = this.C0) != null && gibVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        lfb lfbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (lfbVar = this.L1) != null) {
            boolean z = lfbVar.K;
            qib qibVar = this.Y0;
            ys6 ys6Var = null;
            if (!z) {
                if (lfbVar.Z0 == null) {
                    q = qibVar.getPhotoBitmap();
                } else {
                    qhb qhbVar = new qhb(this, (byte) 4);
                    Point point = pl.q;
                    q = lfb.q(qhbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                amc textureView = qibVar.getTextureView();
                int orientation = qibVar.getOrientation();
                lfb lfbVar2 = this.L1;
                if (lfbVar2 != null) {
                    ys6Var = lfbVar2.a1;
                }
                kf8 kf8Var = new kf8(this.b, textureView, bitmap, null, orientation, ys6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = kf8Var;
                this.r.addView(kf8Var);
                if8 if8Var = this.D1;
                if (if8Var != null) {
                    if8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                qibVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                af8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                oib oibVar = this.i0;
                if (blurControl != null) {
                    oibVar.addView(blurControl);
                }
                cf8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    oibVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new shb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new shb(this, (byte) 1));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(pl.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        jx4 jx4Var = this.N0;
        pib pibVar = this.B0;
        if (jx4Var != null) {
            if (pibVar != null && pibVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            jx4 jx4Var2 = this.N0;
            if (z3 != jx4Var2.Q) {
                jx4Var = jx4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jx4Var != null) {
            v();
        }
        ms6 ms6Var = this.n2;
        boolean z4 = !z;
        if (pibVar != null && pibVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jx4 jx4Var3 = new jx4(this, this.c, this.b, this.a, ms6Var, z, z4, z2);
        this.N0 = jx4Var3;
        jx4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(pibVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - pibVar.getFilledCount()));
        this.N0.setOnBackClickListener(new khb(this, (byte) 16));
        this.N0.setOnSelectListener(new fq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new vl6(this, (byte) 2));
        f96 f96Var = this.m2;
        if (f96Var != null) {
            yr0 yr0Var = this.N0.e;
            yr0Var.B = f96Var;
            yr0Var.k0();
        }
        this.n.addView(this.N0, j0f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjb.t():void");
    }

    public final void u(boolean z) {
        hd1 hd1Var = this.D0;
        if (hd1Var != null) {
            hd1Var.f = null;
            Utilities.e.a((f59) hd1Var.h);
            this.D0 = null;
            pib pibVar = this.B0;
            if (pibVar != null) {
                pibVar.c.b(null);
            }
        }
        u0a u0aVar = this.E0;
        if (u0aVar != null) {
            u0aVar.G = null;
            u0aVar.H = null;
            u0aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new khb(this, (byte) 9));
                return;
            }
            b0(new khb(this, (byte) 10));
            this.C0.destroy(true, null);
            pl.D2(this.C0);
            pib pibVar2 = this.B0;
            if (pibVar2 != null) {
                pibVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        jx4 jx4Var = this.N0;
        if (jx4Var == null) {
            return;
        }
        this.n.removeView(jx4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        axa axaVar = this.p2;
        if (axaVar != null) {
            axaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        kf8 kf8Var = this.C1;
        if (kf8Var == null) {
            return;
        }
        kf8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        oib oibVar = this.i0;
        if (textureView != null) {
            oibVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        af8 af8Var = this.F1;
        if (af8Var != null) {
            oibVar.removeView(af8Var);
            this.F1 = null;
        }
        cf8 cf8Var = this.G1;
        if (cf8Var != null) {
            oibVar.removeView(cf8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        fib fibVar = this.w1;
        if (fibVar != null) {
            fibVar.L0.removeAllViews();
            fib fibVar2 = this.w1;
            gd1 gd1Var = fibVar2.e2;
            if (gd1Var != null) {
                gd1Var.b.c();
                hd1 hd1Var = gd1Var.c;
                if (hd1Var != null) {
                    hd1Var.e();
                    gd1Var.c = null;
                }
            }
            fibVar2.I0.h();
            fibVar2.L0.setVisibility(8);
            fibVar2.K0.setVisibility(8);
            fibVar2.y0.postRunnable(new cl6((byte) 12));
            y28 y28Var = fibVar2.i2;
            if (y28Var != null) {
                y28Var.dismiss();
            }
            ko2 ko2Var = fibVar2.N1;
            if (ko2Var != null) {
                ko2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            eh9 eh9Var = this.x1;
            oib oibVar = this.i0;
            if (eh9Var != null) {
                oibVar.removeView(eh9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                oibVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                oibVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                oibVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                oibVar.removeView(view4);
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
