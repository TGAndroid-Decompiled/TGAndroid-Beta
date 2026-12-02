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
public final class ohb implements as7 {
    public static ohb H2;
    public rm2 A0;
    public View A1;
    public final jgb A2;
    public final chb B0;
    public View B1;
    public boolean B2;
    public tgb C0;
    public ce8 C1;
    public boolean C2;
    public gd1 D0;
    public final ae8 D1;
    public boolean D2;
    public final b66 E;
    public final nz9 E0;
    public TextureView E1;
    public ygb E2;
    public ValueAnimator F;
    public final mzb F0;
    public sd8 F1;
    public float F2;
    public jhb G;
    public final nzb G0;
    public ud8 G1;
    public ValueAnimator G2;
    public float H;
    public final wm2 H0;
    public File H1;
    public final RectF I;
    public final mzb I0;
    public ArrayList I1;
    public float J;
    public final vm2 J0;
    public ArrayList J1;
    public boolean K;
    public final umc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public wdb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public ax4 N0;
    public long N1;
    public long O;
    public ws3 O0;
    public boolean O1;
    public boolean P;
    public final eb9 P0;
    public int P1;
    public final bo Q;
    public final a61 Q0;
    public boolean Q1;
    public Runnable R;
    public final lgb R0;
    public boolean R1;
    public nic S;
    public final hn4 S0;
    public boolean S1;
    public int T;
    public final hn4 T0;
    public boolean T1;
    public int U;
    public final bk5 U0;
    public float U1;
    public int V;
    public final bk5 V0;
    public int V1;
    public boolean W;
    public final jad W0;
    public boolean W1;
    public boolean X;
    public final fk5 X0;
    public boolean X1;
    public boolean Y;
    public final dhb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final w73 a;
    public int a0;
    public final iyb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final lmc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final pr8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ehb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final kgb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final gs3 f1;
    public Runnable f2;
    public byte g0;
    public l79 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final o79 h1;
    public ieb h2;
    public final bhb i0;
    public l79 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final y81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final fk5 l1;
    public boolean l2;
    public final beb m0;
    public final fk5 m1;
    public u86 m2;
    public final nhb n;
    public final FrameLayout n0;
    public final fk5 n1;
    public bs6 n2;
    public final hn4 o0;
    public final fk5 o1;
    public ValueAnimator o2;
    public final t7a p0;
    public final qr8 p1;
    public nva p2;
    public final ura q0;
    public final ibc q1;
    public Boolean q2;
    public final ghb r;
    public sfb r0;
    public wc1 r1;
    public agb r2;
    public final jn4 s;
    public final qm0 s0;
    public zgb s1;
    public AnimatorSet s2;
    public final l10 t0;
    public ahb t1;
    public boolean t2;
    public final yv8 u0;
    public final iyb u1;
    public int u2;
    public boolean v0;
    public final a61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public sgb w1;
    public khb w2;
    public long x;
    public String x0;
    public zf9 x1;
    public boolean x2;
    public fhb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public xfb y2;
    public qfb z0;
    public View z1;
    public en3 z2;

    public ohb(Activity activity, int i) {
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
        this.z0 = new qfb();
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
        ogb ogbVar = new ogb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new hx4() {
            @Override
            public final void a(ex4 ex4Var, int[] iArr) {
                eb9 eb9Var = ohb.this.P0;
                if (eb9Var != null) {
                    eb9Var.h();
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
        nhb nhbVar = new nhb(this, activity);
        this.n = nhbVar;
        egb egbVar = new egb(this, (byte) 7);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(nhbVar, egbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        jn4 jn4Var = new jn4(activity, windowManager, this.n, layoutParams);
        this.s = jn4Var;
        jn4Var.a(new wgb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        nhb nhbVar2 = this.n;
        ghb ghbVar = new ghb(this, activity);
        this.r = ghbVar;
        nhbVar2.addView(ghbVar);
        ghb ghbVar2 = this.r;
        bhb bhbVar = new bhb(this, activity);
        this.i0 = bhbVar;
        ghbVar2.addView(bhbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new qm0(this.i0);
        this.t0 = new Object();
        ghb ghbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        ghbVar3.addView(frameLayout);
        ghb ghbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        ghbVar4.addView(frameLayout2);
        ghb ghbVar5 = this.r;
        beb bebVar = new beb((byte) 1, activity, this);
        this.m0 = bebVar;
        ghbVar5.addView(bebVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        ghb ghbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        ghbVar6.addView(frameLayout3);
        t31.a(this.n, new nz((byte) 16));
        chb chbVar = new chb(this, activity, this.s0, this.r, w73Var);
        this.B0 = chbVar;
        nhb nhbVar3 = this.n;
        Objects.requireNonNull(nhbVar3);
        chbVar.setCancelGestures(new ocb(nhbVar3, (byte) 7));
        this.B0.setResetState(new xfb(this, (byte) 22));
        this.i0.addView(this.B0, tye.e(-1, -1, 119));
        this.B0.setOnClickListener(new yfb(this, (byte) 14));
        bhb bhbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        bhbVar2.setBackgroundColor(i2);
        bhb bhbVar3 = this.i0;
        fj fjVar = aoc.a;
        bhbVar3.setOutlineProvider(new ync(0, ol.M(12.0f)));
        this.i0.setClipToOutline(true);
        xfb xfbVar = new xfb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        j63 j63Var = j63.h;
        view.s = new tm((View) view, 0L, 350L, j63Var);
        view.J = new v58(view, (byte) 11);
        view.y = xfbVar;
        this.D1 = view;
        dhb dhbVar = new dhb(this, activity, this.s0, this.t0);
        this.Y0 = dhbVar;
        dhbVar.setCollageView(this.B0);
        dhb dhbVar2 = this.Y0;
        dhbVar2.w = new xfb(this, (byte) 24);
        dhbVar2.setOnTapListener(new xfb(this, (byte) 25));
        this.Y0.setVisibility(8);
        dhb dhbVar3 = this.Y0;
        dhbVar3.O = new xfb(this, (byte) 26);
        this.i0.addView(dhbVar3, tye.e(-1, -1, 119));
        this.i0.addView(this.D1, tye.e(-1, -1, 119));
        nhb nhbVar4 = this.n;
        ehb ehbVar = new ehb(this, activity, nhbVar4, nhbVar4, this.r, w73Var, this.s0);
        this.d1 = ehbVar;
        ehbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new cqa((byte) 14));
        t31.a(this.m0, new sy(this, (byte) 21));
        this.d1.setOnHeightUpdate(new zfb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new zfb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new zfb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new zfb(this, (byte) 7));
        yv8 yv8Var = new yv8((byte) 12, activity, this);
        this.u0 = yv8Var;
        this.r.addView(yv8Var);
        iyb iybVar = new iyb(activity, this.r, this.i0, w73Var, this.s0);
        this.a1 = iybVar;
        iybVar.setOnTimelineClick(new xfb(this, (byte) 18));
        this.a1.setOnHeightChange(new xfb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, tye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        lmc lmcVar = new lmc(activity);
        this.b1 = lmcVar;
        lmcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, tye.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, tye.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, tye.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        iyb iybVar2 = new iyb(activity, this.r, this.i0, w73Var, this.s0);
        this.u1 = iybVar2;
        iybVar2.Y0 = true;
        iybVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, tye.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        kgb kgbVar = new kgb(this, activity, w73Var, this.s0);
        this.e1 = kgbVar;
        kgbVar.setVisibility(8);
        this.m0.addView(this.e1, tye.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(pf6.M0(2131754874, null));
        hn4 hn4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hn4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        hn4 hn4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hn4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(xtb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new yfb(this, (byte) 3));
        this.j0.addView(this.o0, tye.e(56, 56, 51));
        this.s.a(this.o0);
        t7a t7aVar = new t7a(activity, i);
        this.p0 = t7aVar;
        t7aVar.a(false, false);
        this.p0.setOnClickListener(new w29(this, activity, (byte) 28));
        this.j0.addView(this.p0, tye.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        ura uraVar = new ura(activity);
        this.q0 = uraVar;
        uraVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(ol.o());
        this.q0.l(pf6.M0(2131746067, null), false);
        this.q0.getPaint().setShadowLayer(ol.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(ol.M(144.0f));
        this.j0.addView(this.q0, tye.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, tye.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        zfb zfbVar = new zfb(this, (byte) 8);
        nhb nhbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = zfbVar;
        imageView2.a = i;
        imageView2.b = nhbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(xtb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new kj3(imageView2, (byte) 4));
        imageView2.f = new sj2(ol.M(18.0f), ol.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        fk5 fk5Var = new fk5(activity, 1);
        fk5Var.o(1.0f, -71.0f);
        fk5Var.d = 2000L;
        fk5Var.V = false;
        fk5Var.I.r(true, false);
        this.l1 = fk5Var;
        fk5Var.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.l1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        o79 o79Var = this.h1;
        wdb wdbVar = this.L1;
        if (wdbVar != null && wdbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        o79Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(xtb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new yfb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        y81 y81Var = new y81(activity);
        this.k1 = y81Var;
        y81Var.setBackground(xtb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new yfb(this, (byte) 5));
        this.k0.addView(this.k1, tye.r(46, 56, 53));
        this.k0.addView(this.h1, tye.r(46, 56, 53));
        this.k0.addView(this.f1, tye.e(46, 56, 53));
        mzb mzbVar = new mzb(activity);
        this.F0 = mzbVar;
        mzbVar.setBackground(xtb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new yfb(this, (byte) 6));
        this.F0.setOnLongClickListener(new lt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, tye.e(56, 56, 53));
        nzb nzbVar = new nzb(activity);
        this.G0 = nzbVar;
        nzbVar.setContentDescription(pf6.M0(2131754882, null));
        this.G0.setOnClickListener(new yfb(this, (byte) 7));
        boolean g0 = cu3.g0(activity);
        nzb nzbVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        nzbVar2.setVisibility(i4);
        nzb nzbVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        nzbVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, tye.e(56, 56, 53));
        ?? mzbVar2 = new mzb(activity);
        this.H0 = mzbVar2;
        mzbVar2.setContentDescription(pf6.M0(2131754891, null));
        this.H0.setBackground(xtb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (rm2) rm2.a().get(6);
        }
        this.H0.setOnClickListener(new yfb(this, (byte) 8));
        this.H0.a(new sm2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, tye.e(56, 56, 53));
        mzb mzbVar3 = new mzb(activity);
        this.I0 = mzbVar3;
        mzbVar3.setContentDescription(pf6.M0(2131754890, null));
        this.I0.setBackground(xtb.f0(553648127, 1, -1));
        this.I0.a(new sm2(new rm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new yfb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, tye.e(56, 56, 53));
        vm2 vm2Var = new vm2(activity, this.s);
        this.J0 = vm2Var;
        vm2Var.a.z0(6);
        this.J0.setSelected((rm2) null);
        this.J0.setOnLayoutClick(new zfb(this, (byte) 9));
        this.j0.addView(this.J0, tye.e(-1, 56, 53));
        fk5 fk5Var2 = new fk5(activity, 1);
        fk5Var2.o(1.0f, -20.0f);
        fk5Var2.d = 5000L;
        fk5Var2.j(true);
        fk5Var2.u(pf6.M0(2131744356, null));
        fk5Var2.r0 = new hya((byte) 4);
        this.m1 = fk5Var2;
        fk5Var2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.m1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        fk5 fk5Var3 = new fk5(activity, 2);
        fk5Var3.o(0.0f, 28.0f);
        fk5Var3.d = 5000L;
        fk5Var3.q(true);
        this.n1 = fk5Var3;
        this.j0.addView(fk5Var3, tye.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        fk5 fk5Var4 = new fk5(activity, 1);
        fk5Var4.o(1.0f, -20.0f);
        fk5Var4.d = 5000L;
        fk5Var4.u(pf6.M0(2131744344, null));
        this.o1 = fk5Var4;
        fk5Var4.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        this.j0.addView(this.o1, tye.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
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
        this.j0.addView(this.K0, tye.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.Q();
        eb9 eb9Var = new eb9(activity);
        this.P0 = eb9Var;
        eb9Var.setDelegate(ogbVar);
        eb9 eb9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        eb9Var2.o0 = -1.0f;
        eb9Var2.p0 = z;
        eb9Var2.invalidate();
        this.l0.addView(this.P0, tye.e(-1, 100, 87));
        this.s.a(this.P0);
        eb9 eb9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        eb9Var3.e(true, f2);
        a61 a61Var = new a61(w73Var, activity, true);
        this.Q0 = a61Var;
        a61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(pf6.M0(2131748531, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, tye.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new yfb(this, (byte) 10));
        fk5 fk5Var5 = new fk5(activity, 3);
        fk5Var5.q(true);
        fk5Var5.u(pf6.M0(2131744354, null));
        fk5Var5.h = ol.M(320.0f);
        fk5Var5.d = 5000L;
        fk5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = fk5Var5;
        this.l0.addView(fk5Var5, tye.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        jad jadVar = new jad(activity);
        this.W0 = jadVar;
        jadVar.N = false;
        jadVar.setAlpha(0.0f);
        this.l0.addView(this.W0, tye.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new egb(this, (byte) 8));
        jad jadVar2 = this.W0;
        this.U1 = 0.0f;
        jadVar2.b(false, 0.0f);
        nz9 nz9Var = new nz9(activity, i, new xfb(this, (byte) 21));
        this.E0 = nz9Var;
        nz9Var.c = new zfb(this, (byte) 10);
        this.l0.addView(nz9Var, tye.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        lgb lgbVar = new lgb(this, activity);
        this.R0 = lgbVar;
        lgbVar.setOnSwitchModeListener(new zfb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new zfb(this, (byte) 12));
        this.n0.addView(this.R0, tye.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(pf6.M0(2131754747, null));
        this.S0.setImageResource(2131232794);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(xtb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, tye.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new yfb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(pf6.M0(2131748533, null));
        this.T0.setImageResource(2131232795);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(xtb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, tye.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new yfb(this, (byte) 12));
        bk5 bk5Var = new bk5(activity);
        this.U0 = bk5Var;
        this.n0.addView(bk5Var, tye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        bk5 bk5Var2 = new bk5(activity);
        this.V0 = bk5Var2;
        bk5Var2.a.t(pf6.M0(2131744343, null), false, true);
        bk5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, tye.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        a61 a61Var2 = new a61(w73Var, activity, true);
        a61Var2.setRoundRadius(24);
        this.v1 = a61Var2;
        a61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(pf6.M0(2131744329, null), false, true);
        this.v1.setOnClickListener(new yfb(this, (byte) 13));
        this.n0.addView(this.v1, tye.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, tye.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, pf6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, pf6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, pf6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, pf6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, pf6.M0(2131754806, null));
        String M0 = pf6.M0(2131745355, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        or8 or8Var = new or8(frameLayout5, activity, M0, true);
        frameLayout5.c = or8Var;
        or8Var.setContentDescription(pf6.M0(2131745355, null));
        frameLayout5.addView(frameLayout5.c, tye.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new zfb(this, (byte) 13));
        this.n0.addView(this.c1, tye.e(-1, 52, 23));
        ibc ibcVar = new ibc(activity);
        this.q1 = ibcVar;
        ibcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, tye.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        qr8 qr8Var = new qr8(activity, i, w73Var);
        this.p1 = qr8Var;
        this.i0.addView(qr8Var, tye.e(-1, -1, 119));
        m0(false);
    }

    public static ohb D(Activity activity, int i) {
        ohb ohbVar = H2;
        if (ohbVar != null && (ohbVar.b != activity || ohbVar.c != i)) {
            ohbVar.p(false);
            ohbVar = null;
            H2 = null;
        }
        if (ohbVar == null) {
            ohb ohbVar2 = new ohb(activity, i);
            H2 = ohbVar2;
            return ohbVar2;
        }
        return ohbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = z00.e(context, 2131232792);
        int M = ol.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new xgb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ohb ohbVar = H2;
        if (ohbVar != null) {
            ohbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        wdb wdbVar = this.L1;
        if (wdbVar != null) {
            return wdbVar.r();
        }
        return 1;
    }

    public final String B() {
        tgb tgbVar = this.C0;
        if (tgbVar != null && tgbVar.getCameraSession() != null) {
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
            this.l0.addView(ws3Var, tye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        tgb tgbVar = this.C0;
        if (tgbVar != null && tgbVar.getCameraSession() != null) {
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
            l79 l79Var = new l79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
            this.i1 = l79Var;
            l79Var.h = true;
            wdb wdbVar = this.L1;
            if (wdbVar != null && wdbVar.y0) {
                l79Var.H(35);
                this.i1.K(36);
            } else {
                l79Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = xtb.v0(xtb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(xtb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new yfb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, tye.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        sgb sgbVar = this.w1;
        if (sgbVar == null) {
            return;
        }
        this.w2 = null;
        sgbVar.getTopLayout().setAlpha(0.0f);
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
        ax4 ax4Var;
        if (!this.X && (ax4Var = this.N0) != null) {
            if (ax4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (ol.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + ol.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            ieb iebVar = this.h2;
            if (iebVar != null) {
                ol.r(iebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new ieb(this, runnable, (byte) 5);
            dhb dhbVar = this.Y0;
            dhbVar.setAlpha(0.0f);
            dhbVar.setVisibility(0);
            dhbVar.n(this.L1, this.h2, j);
            dhbVar.q(this.L1, false);
            ol.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.L():boolean");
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
        eb9 eb9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            eb9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ehb ehbVar = this.d1;
        beb bebVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            bebVar.setVisibility(i8);
            ehbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        lmc lmcVar = this.b1;
        dhb dhbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            bebVar.setVisibility(i5);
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
            dhbVar.setVisibility(i6);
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
            ibc ibcVar = this.q1;
            ibcVar.setAlpha(0.0f);
            ibcVar.setVisibility(8);
            lmcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ae8 ae8Var = this.D1;
        if (i2 == 1) {
            wdb wdbVar = this.L1;
            if (wdbVar == null || !wdbVar.n) {
                t();
                G();
            }
            if (ae8Var != null) {
                ae8Var.setAllowTouch(false);
            }
            dhbVar.x(2, false);
            dhbVar.x(3, false);
            dhbVar.x(4, false);
            dhbVar.x(5, false);
            dhbVar.x(7, false);
            wdb wdbVar2 = this.L1;
            j = 0;
            if (wdbVar2 != null && wdbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            lmcVar.setVisibility(i4);
            bebVar.setAlpha(1.0f);
            bebVar.setTranslationY(0.0f);
            wdb wdbVar3 = this.L1;
            if (wdbVar3 == null || wdbVar3.J0 == 0) {
                i9 = 0;
            }
            ehbVar.setVisibility(i9);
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
            eb9Var.h();
        }
        this.W1 = false;
        if (ae8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ae8Var.setAllowTouch(z2);
        }
        if (ehbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            ehbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            hw6.d0(i10).D(0);
            hw6.d0(i10).Y0(false, true, false, 0);
            hw6.d0(i10).Y0(false, true, false, 2);
            xbb O1 = zg7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            zg7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            bhb bhbVar = this.i0;
            bhbVar.setAlpha(1.0f);
            bhbVar.setTranslationX(0.0f);
            bhbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        xfb xfbVar = this.y2;
        if (xfbVar != null) {
            xfbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        wdb wdbVar = this.L1;
        if (wdbVar != null) {
            if (wdbVar.n) {
                t();
                G();
                r();
            } else if (wdbVar.u) {
                if (wdbVar.K) {
                    this.Y0.t(wdbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        xf9 xf9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new xfb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null) {
            ehbVar.f.v();
        }
        eb9 eb9Var = this.P0;
        if (eb9Var != null) {
            eb9Var.h();
        }
        qr8 qr8Var = this.p1;
        if (qr8Var != null) {
            xbb O1 = zg7.s1(qr8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ygc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            qr8Var.b = O1.b.m() + i + 1;
            qr8Var.c.invalidate();
        }
        sgb sgbVar = this.w1;
        if (sgbVar != null && (xf9Var = sgbVar.I0.d) != null) {
            xf9Var.postRunnable(xf9Var.x);
        }
        dhb dhbVar = this.Y0;
        if (dhbVar != null) {
            dhbVar.x(0, false);
        }
        bt3 bt3Var = zg7.s1(this.c).O1().w;
        if (!bt3Var.c && !bt3Var.d) {
            bt3Var.d = true;
            xs3 xs3Var = new xs3(bt3Var, (byte) 1);
            pj7 a0 = pj7.a0(bt3Var.a);
            a0.a.c(new de7((Object) a0, false, (Object) xs3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        sgb sgbVar;
        zgb zgbVar;
        ahb ahbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        sgb sgbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (sgbVar2 = this.w1) != null) {
            sgbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (sgbVar = this.w1) != null) {
            sgbVar.X0.setLayerType(0, null);
        }
        ae8 ae8Var = this.D1;
        if (ae8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            ae8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            zgb zgbVar2 = this.s1;
            if (zgbVar2 != null) {
                zgbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (zgbVar = this.s1) != null) {
            zgbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            zgb zgbVar3 = this.s1;
            zgbVar3.y = null;
            h53 h53Var = zgbVar3.f;
            h53Var.M = null;
            h53Var.d = null;
            h53Var.K = false;
            zgbVar3.d.setVisibility(8);
            zgbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            ahb ahbVar2 = this.t1;
            if (ahbVar2 != null) {
                ahbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (ahbVar = this.t1) != null) {
            ahbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            ahb ahbVar3 = this.t1;
            ahbVar3.b = null;
            h53 h53Var2 = ahbVar3.h;
            h53Var2.M = null;
            h53Var2.d = null;
            h53Var2.K = false;
            ahbVar3.e.setVisibility(8);
            ahbVar3.setVisibility(8);
        }
    }

    public final void R(ihb ihbVar) {
        jy n;
        nhb nhbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (zg7.s1(i).w2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (nhbVar = this.n) != null && nhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, nhbVar, layoutParams);
            windowManager.addView(nhbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = zg7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (ihbVar != null) {
            this.G = ihbVar;
            this.K = ihbVar.a;
            rectF.set(ihbVar.c);
            this.H = ihbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = ol.q;
            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
            this.H = ol.M(8.0f);
        }
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        e(1.0f, true, new xfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(hhb hhbVar, wdb wdbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (zg7.s1(i2).w2()) {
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
        this.L1 = wdbVar;
        this.P1 = wdbVar.K ? 1 : 0;
        this.t0.g = false;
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
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        wdb wdbVar2 = this.L1;
        if (wdbVar2 != null) {
            this.d1.setText(wdbVar2.C0);
        }
        K(new xfb(this, (byte) 2), j);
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
        cy5 cy5Var;
        dhb dhbVar = this.Y0;
        if (dhbVar != null) {
            dhbVar.x(4, true);
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null && (cy5Var = ehbVar.V0) != null) {
            cy5Var.v();
            ehbVar.V0 = null;
        }
        dq8 dq8Var = new dq8((e) new ugb(this, (byte) 1), 14, false);
        dq8Var.setOnDismissListener(new hgb(this, (byte) 1));
        dq8Var.show();
    }

    public final void U(hhb hhbVar, wdb wdbVar) {
        int i;
        boolean z;
        int i2;
        jy n;
        nhb nhbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (zg7.s1(i3).w2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (nhbVar = this.n) != null && nhbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            ol.t3(windowManager, nhbVar, layoutParams);
            windowManager.addView(nhbVar, layoutParams);
            g0();
        }
        this.L1 = wdbVar;
        ufb.a(i3, wdbVar);
        wdb wdbVar2 = this.L1;
        if (wdbVar2 != null && wdbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (wdbVar2 != null && wdbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = zg7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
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
        ghb ghbVar = this.r;
        ghbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        ghbVar.setTranslationX(0.0f);
        ghbVar.setTranslationY(0.0f);
        ghbVar.b(0.0f);
        ghbVar.setScaleX(1.0f);
        ghbVar.setScaleY(1.0f);
        this.L = 0.0f;
        ol.f2(this.b);
        wdb wdbVar3 = this.L1;
        if (wdbVar3 != null) {
            this.d1.setText(wdbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new xfb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        zf9 zf9Var = this.x1;
        if (zf9Var != null) {
            zf9Var.bringToFront();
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
        ibc ibcVar = this.q1;
        if (ibcVar != null) {
            ibcVar.bringToFront();
        }
        ae8 ae8Var = this.D1;
        if (ae8Var != null) {
            ae8Var.bringToFront();
        }
        sd8 sd8Var = this.F1;
        if (sd8Var != null) {
            sd8Var.bringToFront();
        }
        ud8 ud8Var = this.G1;
        if (ud8Var != null) {
            ud8Var.bringToFront();
        }
        qr8 qr8Var = this.p1;
        if (qr8Var != null) {
            qr8Var.bringToFront();
        }
        wc1 wc1Var = this.r1;
        if (wc1Var != null) {
            wc1Var.bringToFront();
        }
    }

    public final void W(wdb wdbVar, boolean z) {
        File file;
        View view;
        float f;
        wdb wdbVar2;
        boolean z2;
        int i;
        if (wdbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = wdbVar.O0;
            } else {
                file = wdbVar.N0;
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
            lkc textureView = this.Y0.getTextureView();
            if (wdbVar.K && !wdbVar.u && textureView != null) {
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
            File file2 = wdbVar.Q0;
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
                    ve4.g(e, true);
                }
            }
            File file3 = wdbVar.P0;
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
                    ve4.g(e2, true);
                }
            }
            sgb sgbVar = this.w1;
            if (sgbVar != null && sgbVar.L0 != null) {
                canvas.save();
                canvas.scale(f, f);
                sgb sgbVar2 = this.w1;
                sgbVar2.C0 = true;
                x18 x18Var = sgbVar2.L0;
                x18Var.a = true;
                x18Var.draw(canvas);
                sgb sgbVar3 = this.w1;
                sgbVar3.L0.a = false;
                sgbVar3.C0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = wdb.w(this.c, "jpg");
            if (z) {
                wdbVar2 = wdbVar;
                z2 = z;
                Utilities.g.c(new ze7(this, createBitmap, z2, w, wdbVar2, (byte) 22));
            } else {
                wdbVar2 = wdbVar;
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
                    ve4.g(e3, true);
                }
            }
            if (!z2) {
                wdbVar2.N0 = w;
            }
            wdbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        jy n;
        int size;
        char c;
        View[] viewPages;
        int i;
        jec[] jecVarArr;
        sfb sfbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (sfbVar != null) {
            sfbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        vx0 vx0Var = vx0.APP_ERROR;
        if (z) {
            gs3 gs3Var = this.f1;
            gs3Var.getClass();
            gs3Var.c(pf6.N0("VideoConvertFail"));
            vx0Var.a();
            or8 or8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            ol.B3(i2, or8Var, null);
            return;
        }
        ehb ehbVar = this.d1;
        if (ehbVar != null && ehbVar.o()) {
            vx0Var.a();
            un unVar = ehbVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            ol.B3(i3, unVar, null);
            ehbVar.e();
            return;
        }
        wdb wdbVar = this.L1;
        int i4 = this.c;
        if ((wdbVar == null || (!wdbVar.g && wdbVar.J0 == 0)) && (n = zg7.s1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = zg7.s1(i4).k5();
        w73 w73Var = this.a;
        char c2 = 1;
        if (ehbVar != null && !this.L1.D0) {
            CharSequence text = ehbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((qsb[]) spannable.getSpans(0, text.length(), qsb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new b41(this.n, w73Var).Q(2131624343, 36, ol.O2(pf6.M0(2131744221, null), xtb.Xc, 0, new igb(this, (byte) 2), w73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    ol.B3(i5, ehbVar, null);
                    return;
                }
            }
        }
        wdb wdbVar2 = this.L1;
        if (!wdbVar2.g && wdbVar2.J0 == 0) {
            if (this.O != 0) {
                wdbVar2.v0 = zg7.s1(i4).j1(this.O);
            }
            dhb dhbVar = this.Y0;
            dhbVar.x(3, true);
            sfb sfbVar2 = new sfb(this.b, this.L1.I0, w73Var);
            sfbVar2.M0(this.L1.E0);
            sfbVar2.L0(this.L1.v0);
            sfbVar2.v1 = this.N;
            sfbVar2.K1 = new zfb(this, (byte) 15);
            sfbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            sfbVar2.I0(size);
            sfbVar2.G0(false);
            CharSequence text2 = ehbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (jec jecVar : (jec[]) ((Spanned) text2).getSpans(0, text2.length(), jec.class)) {
                    if (jecVar != null) {
                        try {
                            TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(Long.parseLong(jecVar.getURL())));
                            if (X1 != null && !mhc.D(X1) && mhc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(mhc.p(X1));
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
                            TLObject c22 = zg7.s1(i4).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !mhc.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !mhc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = zg7.s1(i8).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !mhc.D(user2) && user2.id != 777000 && !mhc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            sfbVar2.I1 = arrayList2;
            sfbVar2.M1 = new zfb(this, (byte) 16);
            sfbVar2.N1 = new zfb(this, (byte) 17);
            sfbVar2.J1 = new egb(this, (byte) 11);
            this.r0 = sfbVar2;
            wdb wdbVar3 = this.L1;
            if (wdbVar3.K) {
                if (dhbVar != null && !wdbVar3.f0 && this.g0 != 2) {
                    wdbVar3.e0 = dhbVar.getCurrentPosition();
                    qic zfbVar = new zfb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = dhbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    dhbVar.g(zfbVar, viewArr);
                }
                sfb sfbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                xfb xfbVar = new xfb(this, (byte) 28);
                if (bitmap != null) {
                    sfbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                sfbVar3.R1 = bitmapDrawable;
                sfbVar3.S1 = xfbVar;
                is1 is1Var = sfbVar3.h1;
                if (is1Var != null) {
                    for (View view3 : is1Var.getViewPages()) {
                        if (view3 instanceof nfb) {
                            nfb nfbVar = (nfb) view3;
                            nfbVar.h(false);
                            nfbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new hgb(this, (byte) 0));
            this.r0.show();
            return;
        }
        wdbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(jhb jhbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (jhbVar != null) {
            this.G = jhbVar;
            this.K = jhbVar.a;
            rectF.set(jhbVar.c);
            this.H = jhbVar.b;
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
                        int i = xtb.L5;
                        alertDialog$Builder.l(2131624119, 72, xtb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = ol.T2(pf6.M0(2131747022, null));
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.U = T2;
                        alertDialog$Builder.j(pf6.M0(2131747014, null), new egb(this, (byte) 5));
                        alertDialog$Builder.g(pf6.M0(2131751729, null), null);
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
                    CameraController.getInstance().initCamera(new xfb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = ix4.a().c;
        jgb jgbVar = this.A2;
        if (!arrayList.contains(jgbVar)) {
            arrayList.add(jgbVar);
        }
        int i = this.c;
        es7.f(i).a(this, es7.B5);
        es7.f(i).a(this, es7.c3);
    }

    public final void b0(Runnable runnable) {
        tgb tgbVar = this.C0;
        if (tgbVar != null && tgbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new jya((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        ghb ghbVar = this.r;
        float f = ghbVar.a;
        float f2 = ghbVar.b;
        ghbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new iz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(j63.h);
        this.k2.addListener(new qgb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new rgb(this, (byte) 1)).setListener(new cx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(j63.h).start();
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
            ax4 ax4Var = this.N0;
            if (ax4Var == null) {
                if (z) {
                    s(false);
                }
                ax4Var = this.N0;
                if (ax4Var == null) {
                    return;
                }
            }
            if (ax4Var.V) {
                this.r2 = new agb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            nva nvaVar = this.p2;
            if (nvaVar != null) {
                nvaVar.d();
                this.p2 = null;
            }
            ax4 ax4Var2 = this.N0;
            if (ax4Var2 == null) {
                if (z) {
                    s(false);
                }
                ax4Var2 = this.N0;
                if (ax4Var2 == null) {
                    return;
                }
            }
            ax4Var2.L = false;
            if (z && (ws3Var = this.O0) != null) {
                ws3Var.a(false);
            }
            int i2 = 4;
            ghb ghbVar = this.r;
            if (ghbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                ghbVar.setImportantForAccessibility(i);
            }
            ax4 ax4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            ax4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            nhb nhbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (nhbVar.getHeight() - this.N0.h()) + (ol.n * 2.5f);
            }
            nhbVar.getHeight();
            ax4 ax4Var4 = this.N0;
            ax4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                nva nvaVar2 = new nva(ax4Var4, nva.p, height);
                this.p2 = nvaVar2;
                nvaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new n32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new fgb(this, (byte) 0));
                this.o2.addListener(new qgb(this, (byte) 1));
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
            ve4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        ghb ghbVar = this.r;
        if (z) {
            this.Q.d();
            es7.e().k(es7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new fgb(this, (byte) 5));
            this.F.addListener(new gn4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(j63.h);
            } else if (f <= 0.0f && ghbVar.a >= ol.M(20.0f)) {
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
                this.F.setInterpolator(new ya4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        ghbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        mzb mzbVar = this.F0;
        mzbVar.clearAnimation();
        tgb tgbVar = this.C0;
        if ((tgbVar != null && tgbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(mzbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    mzbVar.setContentDescription(pf6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            mzbVar.setContentDescription(pf6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                mzbVar.setContentDescription(pf6.M0(2131754909, null));
                i = 2131231760;
            }
            mzbVar.setContentDescription(pf6.M0(2131754910, null));
            i = 2131231759;
        }
        if (mzbVar.n != i) {
            mzbVar.n = i;
            ValueAnimator valueAnimator = mzbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                mzbVar.r = null;
            }
            mzbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(mzbVar, z, true);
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
            fk5 fk5Var = this.m1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
            fk5 fk5Var2 = this.n1;
            if (fk5Var2 != null) {
                fk5Var2.f(true);
            }
            fk5 fk5Var3 = this.l1;
            if (fk5Var3 != null) {
                fk5Var3.f(true);
            }
            fk5 fk5Var4 = this.X0;
            if (fk5Var4 != null) {
                fk5Var4.f(true);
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
        lgb lgbVar = this.R0;
        bk5 bk5Var = this.V0;
        bk5 bk5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(bk5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = ol.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(bk5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(bk5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = ol.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(bk5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(lgbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = ol.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(lgbVar, property2, f5));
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
        bk5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = ol.M(16.0f);
        }
        bk5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        bk5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = ol.M(16.0f);
        }
        bk5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        lgbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = ol.M(16.0f);
        }
        lgbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        l79 l79Var = this.g1;
        if (l79Var == null) {
            l79 l79Var2 = new l79(2131624089, ol.M(28.0f), ol.M(28.0f), true, null);
            this.g1 = l79Var2;
            l79Var2.G *= 1.5f;
            l79Var = l79Var2;
        }
        this.h1.setAnimation(l79Var);
        l79 l79Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            l79Var3.I(i, false, false);
        } else if (z) {
            if (l79Var3.b0 > 20) {
                l79Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = l79Var3.b0;
            if (i2 != 0 && i2 < 43) {
                l79Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        wdb wdbVar;
        Runnable runnable2;
        dhb dhbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ce8 ce8Var = this.C1;
        if (ce8Var != null && (wdbVar = this.L1) != null) {
            wdbVar.j |= ce8Var.a();
            wdb wdbVar2 = this.L1;
            ce8 ce8Var2 = this.C1;
            File file = wdbVar2.Z0;
            if (file != null) {
                file.delete();
                wdbVar2.Z0 = null;
            }
            ns6 savedFilterState = ce8Var2.getSavedFilterState();
            wdbVar2.a1 = savedFilterState;
            if (!wdbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ce8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = wdbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, wdbVar2.k0 / 2.0f, wdbVar2.l0 / 2.0f);
                        matrix.postRotate(-wdbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        wdbVar2.n0.preScale(wdbVar2.k0 / createBitmap.getWidth(), wdbVar2.l0 / createBitmap.getHeight());
                        wdbVar2.k0 = createBitmap.getWidth();
                        wdbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = wdbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            wdbVar2.Z0.delete();
                        }
                        String k = wdb.k(wdbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = wdbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        wdbVar2.Z0 = wdb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(wdbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new qf7(wdbVar2, createBitmap, z, runnable2, (byte) 17));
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
                wdb wdbVar3 = this.L1;
                if (!wdbVar3.K && (dhbVar = this.Y0) != null) {
                    dhbVar.set(wdbVar3);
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
            bhb bhbVar = this.i0;
            if (bhbVar.getMeasuredWidth() > 0 && bhbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, bhbVar.getMeasuredWidth() / 2.0f, bhbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(bhbVar.getMeasuredWidth() / bhbVar.getMeasuredHeight(), bhbVar.getMeasuredHeight() / bhbVar.getMeasuredWidth(), bhbVar.getMeasuredWidth() / 2.0f, bhbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / bhbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / bhbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(bhbVar.getMeasuredWidth() / this.L1.i0, bhbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(jy jyVar, boolean z) {
        if (this.B2) {
            return;
        }
        j86 j86Var = new j86(jyVar.b(), this.c, null, this.b, new ugb(this, (byte) 0));
        j86Var.O1 = A();
        j86Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        j86Var.show();
    }

    public final void i() {
        ta8 ta8Var;
        if (this.K) {
            bhb bhbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(bhbVar.getLeft(), bhbVar.getTop(), bhbVar.getMeasuredWidth(), bhbVar.getMeasuredHeight());
            ghb ghbVar = this.r;
            rectF.offset(ghbVar.getX(), ghbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            ol.W1(f, rectF2, rectF, rectF3);
            bhbVar.setAlpha(this.J);
            bhbVar.setTranslationX((rectF3.left - bhbVar.getLeft()) - ghbVar.getX());
            bhbVar.setTranslationY((rectF3.top - bhbVar.getTop()) - ghbVar.getY());
            jhb jhbVar = this.G;
            if (jhbVar != null && (ta8Var = jhbVar.f) != null) {
                ta8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            bhbVar.setScaleX(rectF3.width() / bhbVar.getMeasuredWidth());
            bhbVar.setScaleY(rectF3.height() / bhbVar.getMeasuredHeight());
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
            umc umcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = umcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(j63.h).withEndAction(new agb(this, z, (byte) 2)).start();
                return;
            }
            umcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        jad jadVar = this.W0;
        if (jadVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                ol.r(runnable);
            }
            igb igbVar = new igb(this, (byte) 0);
            this.f2 = igbVar;
            ol.e3(igbVar, 2000L);
        } else if (jadVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            jadVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                jadVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(jadVar, property, f));
            this.g2.addListener(new t6a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                igb igbVar2 = new igb(this, (byte) 1);
                this.f2 = igbVar2;
                ol.e3(igbVar2, 2000L);
            }
        }
    }

    public final void k() {
        wdb wdbVar;
        boolean z;
        if (this.w1 != null && (wdbVar = this.L1) != null && wdbVar.u) {
            File file = wdbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                wdbVar = this.L1;
                wdbVar.W0 = null;
            }
            wdbVar.W0 = wdb.w(this.c, "webp");
            sgb sgbVar = this.w1;
            wdb wdbVar2 = this.L1;
            ArrayList arrayList = wdbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap s0 = sgbVar.s0(arrayList, false, false, true, z, wdbVar2);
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
                ve4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    ve4.g(e3, true);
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
        sfb sfbVar = this.r0;
        if (sfbVar != null) {
            sfbVar.dismiss();
            this.r0 = null;
        }
        sfb sfbVar2 = new sfb(this.b, 86400, this.a);
        sfbVar2.K0();
        sfbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = zg7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        sfbVar2.L0(inputPeer);
        sfbVar2.v1 = this.N;
        sfbVar2.K1 = new zfb(this, (byte) 19);
        sfbVar2.z0(false);
        sfbVar2.I0(1);
        sfbVar2.G0(false);
        sfbVar2.M1 = new zfb(this, (byte) 20);
        sfbVar2.J1 = new egb(this, (byte) 12);
        this.r0 = sfbVar2;
        sfbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.l0(int, boolean, boolean):void");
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
        b66 b66Var = this.E;
        if (b66Var != null) {
            b66Var.b(!z);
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
        tgb tgbVar;
        byte b = this.g0;
        vm2 vm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !vm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        chb chbVar = this.B0;
        boolean i = chbVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (tgbVar = this.C0) != null && tgbVar.a && !vm2Var.e && !chbVar.i()) {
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
        if (chbVar.i()) {
            f = chbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = vm2Var.e;
        fk5 fk5Var = this.o1;
        if (z9) {
            fk5Var.w();
        } else {
            fk5Var.f(true);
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
            this.u2 = zg7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = zg7.e1().getFloat("frontflash_warmth", 0.9f);
            jn4 jn4Var = this.s;
            jn4Var.o = f;
            jn4Var.n = jn4.f(f);
            jn4Var.g();
            jn4Var.p = zg7.e1().getFloat("frontflash_intensity", 1.0f);
            jn4Var.i();
        }
    }

    public final void n0() {
        mzb mzbVar = this.I0;
        mzbVar.setTranslationX(-0.0f);
        float alpha = (mzbVar.getAlpha() * ol.M(46.0f)) + 0.0f;
        nzb nzbVar = this.G0;
        nzbVar.setTranslationX(-alpha);
        float alpha2 = (nzbVar.getAlpha() * ol.M(46.0f)) + alpha;
        wm2 wm2Var = this.H0;
        wm2Var.setTranslationX(-alpha2);
        float alpha3 = (wm2Var.getAlpha() * ol.M(46.0f)) + alpha2;
        mzb mzbVar2 = this.F0;
        mzbVar2.setTranslationX(-alpha3);
        float alpha4 = mzbVar2.getAlpha();
        hn4 hn4Var = this.o0;
        hn4Var.setTranslationX(0.0f);
        float alpha5 = hn4Var.getAlpha();
        float M = (alpha4 * ol.M(46.0f)) + alpha3 + ol.M(8.0f);
        tw twVar = this.J0.a;
        twVar.setPadding((int) ((alpha5 * ol.M(46.0f)) + 0.0f + ol.M(8.0f)), 0, (int) M, 0);
        twVar.invalidate();
    }

    public final void o() {
        tgb tgbVar = this.C0;
        boolean z = false;
        if (tgbVar != null && tgbVar.getTextureView() != null) {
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
        l79 l79Var = this.i1;
        if (l79Var != null) {
            int[] iArr = l79Var.e;
            wdb wdbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (wdbVar != null && wdbVar.y0) {
                    i2 = iArr[0];
                }
                l79Var.K(i2);
                l79 l79Var2 = this.i1;
                if (l79Var2 != null) {
                    l79Var2.start();
                    return;
                }
                return;
            }
            if (wdbVar != null && wdbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            l79Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            sfb sfbVar = this.r0;
            if (sfbVar != null) {
                sfbVar.dismiss();
                this.r0 = null;
            }
            wdb wdbVar = this.L1;
            long j = 0;
            if (wdbVar != null && !wdbVar.h) {
                if ((this.w && wdbVar.g) || wdbVar.b != 0) {
                    wdbVar.j = false;
                }
                wdbVar.i(false);
            }
            this.L1 = null;
            nic nicVar = this.S;
            dhb dhbVar = this.Y0;
            if (nicVar != null && dhbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                mlc mlcVar = dhbVar.E;
                if (mlcVar != null) {
                    mlcVar.f0();
                    dhbVar.E.l0();
                    dhbVar.E = null;
                }
                mlc mlcVar2 = dhbVar.y;
                if (mlcVar2 != null) {
                    j = mlcVar2.S();
                    dhbVar.y.f0();
                    dhbVar.y.l0();
                    dhbVar.y = null;
                }
                mlc mlcVar3 = dhbVar.e;
                if (mlcVar3 != null) {
                    j = mlcVar3.S();
                    dhbVar.e.f0();
                    dhbVar.e.l0();
                    dhbVar.e = null;
                }
                nicVar.a(Long.valueOf(j), new agb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (dhbVar != null && !z) {
                dhbVar.set(null);
            }
            e(0.0f, z, new xfb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            ix4.a().c(this.A2);
            int i = this.c;
            es7.f(i).n(this, es7.B5);
            es7.f(i).n(this, es7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        xfb xfbVar = new xfb(this, (byte) 3);
        sgb sgbVar = this.w1;
        wdb wdbVar = this.L1;
        if (sgbVar != null && wdbVar != null) {
            wdbVar.f();
            boolean t0 = sgbVar.t0();
            boolean z = sgbVar.I0.getPainting().E;
            Utilities.g.c(new mba(this, sgbVar, wdbVar.i0, wdbVar.j0, wdbVar, z, t0, xfbVar, (byte) 1));
            return;
        }
        xfbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new tgb(this, activity, zg7.e1().getBoolean("stories_camera", false));
            eb9 eb9Var = this.P0;
            float f = 0.0f;
            if (eb9Var != null) {
                eb9Var.h0 = 0.0f;
                eb9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new egb(this, (byte) 0));
            nzb nzbVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(nzbVar, z, true);
            wm2 wm2Var = this.H0;
            if (!this.C0.a) {
                f = ol.M(46.0f);
            }
            wm2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (zg7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                zg7.e1().edit().putInt("storyhint2", zg7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!cu3.g0(this.C0.getContext()) || !zg7.e1().getBoolean("dualcam", cu3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && zg7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            gd1 gd1Var = this.D0;
            if (gd1Var == null) {
                gd1Var = new gd1(activity, new zfb(this, (byte) 4));
                this.D0 = gd1Var;
            }
            gd1Var.a(this.C0);
            nz9 nz9Var = this.E0;
            if (nz9Var != null) {
                chb chbVar = this.B0;
                Object blurRenderNode = chbVar.getBlurRenderNode();
                nz9Var.G = chbVar;
                nz9Var.H = blurRenderNode;
                nz9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        tgb tgbVar;
        if ((this.Q1 || this.R1) && (tgbVar = this.C0) != null && tgbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        wdb wdbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (wdbVar = this.L1) != null) {
            boolean z = wdbVar.K;
            dhb dhbVar = this.Y0;
            ns6 ns6Var = null;
            if (!z) {
                if (wdbVar.Z0 == null) {
                    q = dhbVar.getPhotoBitmap();
                } else {
                    egb egbVar = new egb(this, (byte) 4);
                    Point point = ol.q;
                    q = wdb.q(egbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                lkc textureView = dhbVar.getTextureView();
                int orientation = dhbVar.getOrientation();
                wdb wdbVar2 = this.L1;
                if (wdbVar2 != null) {
                    ns6Var = wdbVar2.a1;
                }
                ce8 ce8Var = new ce8(this.b, textureView, bitmap, null, orientation, ns6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = ce8Var;
                this.r.addView(ce8Var);
                ae8 ae8Var = this.D1;
                if (ae8Var != null) {
                    ae8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                dhbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                sd8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                bhb bhbVar = this.i0;
                if (blurControl != null) {
                    bhbVar.addView(blurControl);
                }
                ud8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    bhbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new yfb(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new yfb(this, (byte) 2));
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
        ax4 ax4Var = this.N0;
        chb chbVar = this.B0;
        if (ax4Var != null) {
            if (chbVar != null && chbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            ax4 ax4Var2 = this.N0;
            if (z3 != ax4Var2.Q) {
                ax4Var = ax4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (ax4Var != null) {
            v();
        }
        bs6 bs6Var = this.n2;
        boolean z4 = !z;
        if (chbVar != null && chbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ax4 ax4Var3 = new ax4(this, this.c, this.b, this.a, bs6Var, z, z4, z2);
        this.N0 = ax4Var3;
        ax4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(chbVar.i());
        this.N0.setMaxCount(Math.min(10, rm2.b() - chbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new xfb(this, (byte) 17));
        this.N0.setOnSelectListener(new eq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new kl6(this, (byte) 2));
        u86 u86Var = this.m2;
        if (u86Var != null) {
            xr0 xr0Var = this.N0.e;
            xr0Var.B = u86Var;
            xr0Var.k0();
        }
        this.n.addView(this.N0, tye.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ohb.t():void");
    }

    public final void u(boolean z) {
        gd1 gd1Var = this.D0;
        if (gd1Var != null) {
            gd1Var.f = null;
            Utilities.e.a((v39) gd1Var.h);
            this.D0 = null;
            chb chbVar = this.B0;
            if (chbVar != null) {
                chbVar.c.b(null);
            }
        }
        nz9 nz9Var = this.E0;
        if (nz9Var != null) {
            nz9Var.G = null;
            nz9Var.H = null;
            nz9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new xfb(this, (byte) 9));
                return;
            }
            b0(new xfb(this, (byte) 10));
            this.C0.destroy(true, null);
            ol.C2(this.C0);
            chb chbVar2 = this.B0;
            if (chbVar2 != null) {
                chbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        ax4 ax4Var = this.N0;
        if (ax4Var == null) {
            return;
        }
        this.n.removeView(ax4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        nva nvaVar = this.p2;
        if (nvaVar != null) {
            nvaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ce8 ce8Var = this.C1;
        if (ce8Var == null) {
            return;
        }
        ce8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        bhb bhbVar = this.i0;
        if (textureView != null) {
            bhbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        sd8 sd8Var = this.F1;
        if (sd8Var != null) {
            bhbVar.removeView(sd8Var);
            this.F1 = null;
        }
        ud8 ud8Var = this.G1;
        if (ud8Var != null) {
            bhbVar.removeView(ud8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        sgb sgbVar = this.w1;
        if (sgbVar != null) {
            sgbVar.L0.removeAllViews();
            sgb sgbVar2 = this.w1;
            fd1 fd1Var = sgbVar2.e2;
            if (fd1Var != null) {
                fd1Var.b.c();
                gd1 gd1Var = fd1Var.c;
                if (gd1Var != null) {
                    gd1Var.e();
                    fd1Var.c = null;
                }
            }
            sgbVar2.I0.h();
            sgbVar2.L0.setVisibility(8);
            sgbVar2.K0.setVisibility(8);
            sgbVar2.y0.postRunnable(new rk6((byte) 12));
            r18 r18Var = sgbVar2.i2;
            if (r18Var != null) {
                r18Var.dismiss();
            }
            jo2 jo2Var = sgbVar2.N1;
            if (jo2Var != null) {
                jo2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            zf9 zf9Var = this.x1;
            bhb bhbVar = this.i0;
            if (zf9Var != null) {
                bhbVar.removeView(zf9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                bhbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                bhbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                bhbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                bhbVar.removeView(view4);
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
