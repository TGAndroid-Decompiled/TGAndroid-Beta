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
public final class qfb implements hq7 {
    public static qfb H2;
    public kl2 A0;
    public View A1;
    public final leb A2;
    public final efb B0;
    public View B1;
    public boolean B2;
    public veb C0;
    public hc8 C1;
    public boolean C2;
    public jc1 D0;
    public final gc8 D1;
    public boolean D2;
    public final j46 E;
    public final ux9 E0;
    public TextureView E1;
    public afb E2;
    public ValueAnimator F;
    public final lxb F0;
    public yb8 F1;
    public float F2;
    public lfb G;
    public final mxb G0;
    public ac8 G1;
    public ValueAnimator G2;
    public float H;
    public final pl2 H0;
    public File H1;
    public final RectF I;
    public final lxb I0;
    public ArrayList I1;
    public float J;
    public final ol2 J0;
    public ArrayList J1;
    public boolean K;
    public final qkc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public zbb L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jv4 N0;
    public long N1;
    public long O;
    public ir3 O0;
    public boolean O1;
    public boolean P;
    public final i99 P0;
    public int P1;
    public final pn Q;
    public final d51 Q0;
    public boolean Q1;
    public Runnable R;
    public final neb R0;
    public boolean R1;
    public kgc S;
    public final ql4 S0;
    public boolean S1;
    public int T;
    public final ql4 T0;
    public boolean T1;
    public int U;
    public final ji5 U0;
    public float U1;
    public int V;
    public final ji5 V0;
    public int V1;
    public boolean W;
    public final g8d W0;
    public boolean W1;
    public boolean X;
    public final ni5 X0;
    public boolean X1;
    public boolean Y;
    public final ffb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final j63 a;
    public int a0;
    public final hwb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final hkc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final vp8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final gfb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final meb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final sq3 f1;
    public Runnable f2;
    public byte g0;
    public p59 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final s59 h1;
    public pcb h2;
    public final dfb i0;
    public p59 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ni5 l1;
    public boolean l2;
    public final ecb m0;
    public final ni5 m1;
    public d76 m2;
    public final pfb n;
    public final FrameLayout n0;
    public final ni5 n1;
    public kq6 n2;
    public final ql4 o0;
    public final ni5 o1;
    public ValueAnimator o2;
    public final a6a p0;
    public final wp8 p1;
    public pta p2;
    public final xpa q0;
    public final h9c q1;
    public Boolean q2;
    public final ifb r;
    public udb r0;
    public zb1 r1;
    public beb r2;
    public final sl4 s;
    public final tl0 s0;
    public bfb s1;
    public AnimatorSet s2;
    public final n00 t0;
    public cfb t1;
    public boolean t2;
    public final eu8 u0;
    public final hwb u1;
    public int u2;
    public boolean v0;
    public final d51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ueb w1;
    public mfb w2;
    public long x;
    public String x0;
    public ee9 x1;
    public boolean x2;
    public hfb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public zdb y2;
    public sdb z0;
    public View z1;
    public tl3 z2;

    public qfb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        j63 j63Var = new j63();
        this.a = j63Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new pn((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new sdb();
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
        qeb qebVar = new qeb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qv4() {
            @Override
            public final void a(nv4 nv4Var, int[] iArr) {
                i99 i99Var = qfb.this.P0;
                if (i99Var != null) {
                    i99Var.h();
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
        hl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        pfb pfbVar = new pfb(this, activity);
        this.n = pfbVar;
        feb febVar = new feb(this, (byte) 7);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(pfbVar, febVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        sl4 sl4Var = new sl4(activity, windowManager, this.n, layoutParams);
        this.s = sl4Var;
        sl4Var.a(new yeb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        pfb pfbVar2 = this.n;
        ifb ifbVar = new ifb(this, activity);
        this.r = ifbVar;
        pfbVar2.addView(ifbVar);
        ifb ifbVar2 = this.r;
        dfb dfbVar = new dfb(this, activity);
        this.i0 = dfbVar;
        ifbVar2.addView(dfbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tl0(this.i0);
        this.t0 = new Object();
        ifb ifbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        ifbVar3.addView(frameLayout);
        ifb ifbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        ifbVar4.addView(frameLayout2);
        ifb ifbVar5 = this.r;
        ecb ecbVar = new ecb((byte) 1, activity, this);
        this.m0 = ecbVar;
        ifbVar5.addView(ecbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        ifb ifbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        ifbVar6.addView(frameLayout3);
        w21.a(this.n, new oy((byte) 15));
        efb efbVar = new efb(this, activity, this.s0, this.r, j63Var);
        this.B0 = efbVar;
        pfb pfbVar3 = this.n;
        Objects.requireNonNull(pfbVar3);
        efbVar.setCancelGestures(new qbb(pfbVar3, (byte) 5));
        this.B0.setResetState(new zdb(this, (byte) 21));
        this.i0.addView(this.B0, rwe.e(-1, -1, 119));
        this.B0.setOnClickListener(new heb(this, (byte) 13));
        dfb dfbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        dfbVar2.setBackgroundColor(i2);
        dfb dfbVar3 = this.i0;
        yi yiVar = xlc.a;
        dfbVar3.setOutlineProvider(new vlc(0, hl.M(12.0f)));
        this.i0.setClipToOutline(true);
        zdb zdbVar = new zdb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        v43 v43Var = v43.h;
        view.s = new mm((View) view, 0L, 350L, v43Var);
        view.J = new a68(view, (byte) 8);
        view.y = zdbVar;
        this.D1 = view;
        ffb ffbVar = new ffb(this, activity, this.s0, this.t0);
        this.Y0 = ffbVar;
        ffbVar.setCollageView(this.B0);
        ffb ffbVar2 = this.Y0;
        ffbVar2.w = new zdb(this, (byte) 23);
        ffbVar2.setOnTapListener(new zdb(this, (byte) 24));
        this.Y0.setVisibility(8);
        ffb ffbVar3 = this.Y0;
        ffbVar3.O = new zdb(this, (byte) 25);
        this.i0.addView(ffbVar3, rwe.e(-1, -1, 119));
        this.i0.addView(this.D1, rwe.e(-1, -1, 119));
        pfb pfbVar4 = this.n;
        gfb gfbVar = new gfb(this, activity, pfbVar4, pfbVar4, this.r, j63Var, this.s0);
        this.d1 = gfbVar;
        gfbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new qja((byte) 15));
        w21.a(this.m0, new s10(this, (byte) 21));
        this.d1.setOnHeightUpdate(new aeb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new aeb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new aeb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new aeb(this, (byte) 7));
        eu8 eu8Var = new eu8((byte) 13, activity, this);
        this.u0 = eu8Var;
        this.r.addView(eu8Var);
        hwb hwbVar = new hwb(activity, this.r, this.i0, j63Var, this.s0);
        this.a1 = hwbVar;
        hwbVar.setOnTimelineClick(new zdb(this, (byte) 17));
        this.a1.setOnHeightChange(new zdb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, rwe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        hkc hkcVar = new hkc(activity);
        this.b1 = hkcVar;
        hkcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, rwe.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, rwe.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, rwe.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        hwb hwbVar2 = new hwb(activity, this.r, this.i0, j63Var, this.s0);
        this.u1 = hwbVar2;
        hwbVar2.Y0 = true;
        hwbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, rwe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        meb mebVar = new meb(this, activity, j63Var, this.s0);
        this.e1 = mebVar;
        mebVar.setVisibility(8);
        this.m0.addView(this.e1, rwe.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(xd6.M0(2131754874, null));
        ql4 ql4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ql4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        ql4 ql4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ql4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(xrb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new heb(this, (byte) 2));
        this.j0.addView(this.o0, rwe.e(56, 56, 51));
        this.s.a(this.o0);
        a6a a6aVar = new a6a(activity, i);
        this.p0 = a6aVar;
        a6aVar.a(false, false);
        this.p0.setOnClickListener(new b19(this, activity, (byte) 27));
        this.j0.addView(this.p0, rwe.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        this.q0 = xpaVar;
        xpaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(hl.o());
        this.q0.l(xd6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(hl.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(hl.M(144.0f));
        this.j0.addView(this.q0, rwe.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, rwe.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        aeb aebVar = new aeb(this, (byte) 8);
        pfb pfbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = aebVar;
        imageView2.a = i;
        imageView2.b = pfbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(xrb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new yh3(imageView2, (byte) 4));
        imageView2.f = new mi2(hl.M(18.0f), hl.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        ni5 ni5Var = new ni5(activity, 1);
        ni5Var.o(1.0f, -71.0f);
        ni5Var.d = 2000L;
        ni5Var.V = false;
        ni5Var.I.r(true, false);
        this.l1 = ni5Var;
        ni5Var.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.l1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        s59 s59Var = this.h1;
        zbb zbbVar = this.L1;
        if (zbbVar != null && zbbVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        s59Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(xrb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new heb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b81 b81Var = new b81(activity);
        this.k1 = b81Var;
        b81Var.setBackground(xrb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new heb(this, (byte) 4));
        this.k0.addView(this.k1, rwe.r(46, 56, 53));
        this.k0.addView(this.h1, rwe.r(46, 56, 53));
        this.k0.addView(this.f1, rwe.e(46, 56, 53));
        lxb lxbVar = new lxb(activity);
        this.F0 = lxbVar;
        lxbVar.setBackground(xrb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new heb(this, (byte) 5));
        this.F0.setOnLongClickListener(new ys(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, rwe.e(56, 56, 53));
        mxb mxbVar = new mxb(activity);
        this.G0 = mxbVar;
        mxbVar.setContentDescription(xd6.M0(2131754882, null));
        this.G0.setOnClickListener(new heb(this, (byte) 6));
        boolean g0 = os3.g0(activity);
        mxb mxbVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        mxbVar2.setVisibility(i4);
        mxb mxbVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mxbVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, rwe.e(56, 56, 53));
        ?? lxbVar2 = new lxb(activity);
        this.H0 = lxbVar2;
        lxbVar2.setContentDescription(xd6.M0(2131754891, null));
        this.H0.setBackground(xrb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (kl2) kl2.a().get(6);
        }
        this.H0.setOnClickListener(new heb(this, (byte) 7));
        this.H0.a(new ll2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, rwe.e(56, 56, 53));
        lxb lxbVar3 = new lxb(activity);
        this.I0 = lxbVar3;
        lxbVar3.setContentDescription(xd6.M0(2131754890, null));
        this.I0.setBackground(xrb.f0(553648127, 1, -1));
        this.I0.a(new ll2(new kl2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new heb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, rwe.e(56, 56, 53));
        ol2 ol2Var = new ol2(activity, this.s);
        this.J0 = ol2Var;
        ol2Var.a.y0(6);
        this.J0.setSelected((kl2) null);
        this.J0.setOnLayoutClick(new aeb(this, (byte) 9));
        this.j0.addView(this.J0, rwe.e(-1, 56, 53));
        ni5 ni5Var2 = new ni5(activity, 1);
        ni5Var2.o(1.0f, -20.0f);
        ni5Var2.d = 5000L;
        ni5Var2.j(true);
        ni5Var2.u(xd6.M0(2131744362, null));
        ni5Var2.r0 = new jwa((byte) 4);
        this.m1 = ni5Var2;
        ni5Var2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.m1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ni5 ni5Var3 = new ni5(activity, 2);
        ni5Var3.o(0.0f, 28.0f);
        ni5Var3.d = 5000L;
        ni5Var3.q(true);
        this.n1 = ni5Var3;
        this.j0.addView(ni5Var3, rwe.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ni5 ni5Var4 = new ni5(activity, 1);
        ni5Var4.o(1.0f, -20.0f);
        ni5Var4.d = 5000L;
        ni5Var4.u(xd6.M0(2131744350, null));
        this.o1 = ni5Var4;
        ni5Var4.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        this.j0.addView(this.o1, rwe.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new mm((View) view2, 0L, 250L, v43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        hn hnVar = new hn(false, true, true);
        view2.c = hnVar;
        hnVar.n(0.3f, 250L, v43Var);
        hnVar.w(hl.M(13.0f));
        hnVar.u(-1);
        hnVar.x(hl.o());
        hnVar.setCallback(view2);
        hnVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, rwe.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        i99 i99Var = new i99(activity);
        this.P0 = i99Var;
        i99Var.setDelegate(qebVar);
        i99 i99Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        i99Var2.o0 = -1.0f;
        i99Var2.p0 = z;
        i99Var2.invalidate();
        this.l0.addView(this.P0, rwe.e(-1, 100, 87));
        this.s.a(this.P0);
        i99 i99Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        i99Var3.e(true, f2);
        d51 d51Var = new d51(j63Var, activity, true);
        this.Q0 = d51Var;
        d51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(xd6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, rwe.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new heb(this, (byte) 9));
        ni5 ni5Var5 = new ni5(activity, 3);
        ni5Var5.q(true);
        ni5Var5.u(xd6.M0(2131744360, null));
        ni5Var5.h = hl.M(320.0f);
        ni5Var5.d = 5000L;
        ni5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ni5Var5;
        this.l0.addView(ni5Var5, rwe.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        g8d g8dVar = new g8d(activity);
        this.W0 = g8dVar;
        g8dVar.N = false;
        g8dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, rwe.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new feb(this, (byte) 8));
        g8d g8dVar2 = this.W0;
        this.U1 = 0.0f;
        g8dVar2.b(false, 0.0f);
        ux9 ux9Var = new ux9(activity, i, new zdb(this, (byte) 20));
        this.E0 = ux9Var;
        ux9Var.c = new aeb(this, (byte) 10);
        this.l0.addView(ux9Var, rwe.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        neb nebVar = new neb(this, activity);
        this.R0 = nebVar;
        nebVar.setOnSwitchModeListener(new aeb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new aeb(this, (byte) 12));
        this.n0.addView(this.R0, rwe.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(xd6.M0(2131754747, null));
        this.S0.setImageResource(2131232793);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(xrb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, rwe.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new heb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(xd6.M0(2131748536, null));
        this.T0.setImageResource(2131232794);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(xrb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, rwe.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new heb(this, (byte) 11));
        ji5 ji5Var = new ji5(activity);
        this.U0 = ji5Var;
        this.n0.addView(ji5Var, rwe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ji5 ji5Var2 = new ji5(activity);
        this.V0 = ji5Var2;
        ji5Var2.a.t(xd6.M0(2131744349, null), false, true);
        ji5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, rwe.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        d51 d51Var2 = new d51(j63Var, activity, true);
        d51Var2.setRoundRadius(24);
        this.v1 = d51Var2;
        d51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(xd6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new heb(this, (byte) 12));
        this.n0.addView(this.v1, rwe.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, rwe.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, xd6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, xd6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, xd6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, xd6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, xd6.M0(2131754806, null));
        String M0 = xd6.M0(2131745360, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        up8 up8Var = new up8(frameLayout5, activity, M0, true);
        frameLayout5.c = up8Var;
        up8Var.setContentDescription(xd6.M0(2131745360, null));
        frameLayout5.addView(frameLayout5.c, rwe.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new aeb(this, (byte) 13));
        this.n0.addView(this.c1, rwe.e(-1, 52, 23));
        h9c h9cVar = new h9c(activity);
        this.q1 = h9cVar;
        h9cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, rwe.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        wp8 wp8Var = new wp8(activity, i, j63Var);
        this.p1 = wp8Var;
        this.i0.addView(wp8Var, rwe.e(-1, -1, 119));
        m0(false);
    }

    public static qfb D(Activity activity, int i) {
        qfb qfbVar = H2;
        if (qfbVar != null && (qfbVar.b != activity || qfbVar.c != i)) {
            qfbVar.p(false);
            qfbVar = null;
            H2 = null;
        }
        if (qfbVar == null) {
            qfb qfbVar2 = new qfb(activity, i);
            H2 = qfbVar2;
            return qfbVar2;
        }
        return qfbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b00.e(context, 2131232791);
        int M = hl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new zeb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        qfb qfbVar = H2;
        if (qfbVar != null) {
            qfbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        zbb zbbVar = this.L1;
        if (zbbVar != null) {
            return zbbVar.r();
        }
        return 1;
    }

    public final String B() {
        veb vebVar = this.C0;
        if (vebVar != null && vebVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ir3 C() {
        if (this.O0 == null) {
            ir3 ir3Var = new ir3(this.b);
            this.O0 = ir3Var;
            this.l0.addView(ir3Var, rwe.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        veb vebVar = this.C0;
        if (vebVar != null && vebVar.getCameraSession() != null) {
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
            p59 p59Var = new p59(2131624237, hl.M(28.0f), hl.M(28.0f), true, null);
            this.i1 = p59Var;
            p59Var.h = true;
            zbb zbbVar = this.L1;
            if (zbbVar != null && zbbVar.y0) {
                p59Var.H(35);
                this.i1.K(36);
            } else {
                p59Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = xrb.v0(xrb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(xrb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new heb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, rwe.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ueb uebVar = this.w1;
        if (uebVar == null) {
            return;
        }
        this.w2 = null;
        uebVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-hl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(hl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-hl.M(32.0f));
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
        jv4 jv4Var;
        if (!this.X && (jv4Var = this.N0) != null) {
            if (jv4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (hl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + hl.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            pcb pcbVar = this.h2;
            if (pcbVar != null) {
                hl.r(pcbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new pcb(this, runnable, (byte) 4);
            ffb ffbVar = this.Y0;
            ffbVar.setAlpha(0.0f);
            ffbVar.setVisibility(0);
            ffbVar.n(this.L1, this.h2, j);
            ffbVar.q(this.L1, false);
            hl.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.L():boolean");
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
        i99 i99Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            i99Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        gfb gfbVar = this.d1;
        ecb ecbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ecbVar.setVisibility(i8);
            gfbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        hkc hkcVar = this.b1;
        ffb ffbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            ecbVar.setVisibility(i5);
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
            ffbVar.setVisibility(i6);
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
            h9c h9cVar = this.q1;
            h9cVar.setAlpha(0.0f);
            h9cVar.setVisibility(8);
            hkcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        gc8 gc8Var = this.D1;
        if (i2 == 1) {
            zbb zbbVar = this.L1;
            if (zbbVar == null || !zbbVar.n) {
                t();
                G();
            }
            if (gc8Var != null) {
                gc8Var.setAllowTouch(false);
            }
            ffbVar.x(2, false);
            ffbVar.x(3, false);
            ffbVar.x(4, false);
            ffbVar.x(5, false);
            ffbVar.x(7, false);
            zbb zbbVar2 = this.L1;
            j = 0;
            if (zbbVar2 != null && zbbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            hkcVar.setVisibility(i4);
            ecbVar.setAlpha(1.0f);
            ecbVar.setTranslationY(0.0f);
            zbb zbbVar3 = this.L1;
            if (zbbVar3 == null || zbbVar3.J0 == 0) {
                i9 = 0;
            }
            gfbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ir3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            lh3 lh3Var = C.h;
            if (lh3Var != null) {
                hl.r(lh3Var);
            }
            lh3 lh3Var2 = new lh3(C, (byte) 17);
            C.h = lh3Var2;
            hl.e3(lh3Var2, 3500L);
            i99Var.h();
        }
        this.W1 = false;
        if (gc8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            gc8Var.setAllowTouch(z2);
        }
        if (gfbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            gfbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            qu6.d0(i10).D(0);
            qu6.d0(i10).Y0(false, true, false, 0);
            qu6.d0(i10).Y0(false, true, false, 2);
            z9b O1 = ef7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ef7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            dfb dfbVar = this.i0;
            dfbVar.setAlpha(1.0f);
            dfbVar.setTranslationX(0.0f);
            dfbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        zdb zdbVar = this.y2;
        if (zdbVar != null) {
            zdbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        zbb zbbVar = this.L1;
        if (zbbVar != null) {
            if (zbbVar.n) {
                t();
                G();
                r();
            } else if (zbbVar.u) {
                if (zbbVar.K) {
                    this.Y0.t(zbbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        ce9 ce9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new zdb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null) {
            gfbVar.f.s();
        }
        i99 i99Var = this.P0;
        if (i99Var != null) {
            i99Var.h();
        }
        wp8 wp8Var = this.p1;
        if (wp8Var != null) {
            z9b O1 = ef7.s1(wp8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(wec.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            wp8Var.b = O1.b.m() + i + 1;
            wp8Var.c.invalidate();
        }
        ueb uebVar = this.w1;
        if (uebVar != null && (ce9Var = uebVar.E0.d) != null) {
            ce9Var.postRunnable(ce9Var.x);
        }
        ffb ffbVar = this.Y0;
        if (ffbVar != null) {
            ffbVar.x(0, false);
        }
        nr3 nr3Var = ef7.s1(this.c).O1().w;
        if (!nr3Var.c && !nr3Var.d) {
            nr3Var.d = true;
            jr3 jr3Var = new jr3(nr3Var, (byte) 1);
            uh7 a0 = uh7.a0(nr3Var.a);
            a0.a.c(new jc7((Object) a0, false, (Object) jr3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        ueb uebVar;
        bfb bfbVar;
        cfb cfbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ueb uebVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (uebVar2 = this.w1) != null) {
            uebVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (uebVar = this.w1) != null) {
            uebVar.T0.setLayerType(0, null);
        }
        gc8 gc8Var = this.D1;
        if (gc8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            gc8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            bfb bfbVar2 = this.s1;
            if (bfbVar2 != null) {
                bfbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (bfbVar = this.s1) != null) {
            bfbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            bfb bfbVar3 = this.s1;
            bfbVar3.y = null;
            t33 t33Var = bfbVar3.f;
            t33Var.M = null;
            t33Var.d = null;
            t33Var.K = false;
            bfbVar3.d.setVisibility(8);
            bfbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            cfb cfbVar2 = this.t1;
            if (cfbVar2 != null) {
                cfbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (cfbVar = this.t1) != null) {
            cfbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            cfb cfbVar3 = this.t1;
            cfbVar3.b = null;
            t33 t33Var2 = cfbVar3.h;
            t33Var2.M = null;
            t33Var2.d = null;
            t33Var2.K = false;
            cfbVar3.e.setVisibility(8);
            cfbVar3.setVisibility(8);
        }
    }

    public final void R(kfb kfbVar) {
        wx n;
        pfb pfbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ef7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (pfbVar = this.n) != null && pfbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, pfbVar, layoutParams);
            windowManager.addView(pfbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ef7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (kfbVar != null) {
            this.G = kfbVar;
            this.K = kfbVar.a;
            rectF.set(kfbVar.c);
            this.H = kfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hl.q;
            rectF.set(0.0f, hl.M(100.0f), point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        e(1.0f, true, new zdb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(jfb jfbVar, zbb zbbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (ef7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = zbbVar;
        this.P1 = zbbVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (jfbVar != null) {
            this.G = jfbVar;
            this.K = jfbVar.a;
            rectF.set(jfbVar.c);
            this.H = jfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hl.q;
            rectF.set(0.0f, hl.M(100.0f), point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        zbb zbbVar2 = this.L1;
        if (zbbVar2 != null) {
            this.d1.setText(zbbVar2.C0);
        }
        K(new zdb(this, (byte) 2), j);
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
        jw5 jw5Var;
        ffb ffbVar = this.Y0;
        if (ffbVar != null) {
            ffbVar.x(4, true);
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null && (jw5Var = gfbVar.V0) != null) {
            jw5Var.v();
            gfbVar.V0 = null;
        }
        io8 io8Var = new io8((e) new web(this, (byte) 1), 14, false);
        io8Var.setOnDismissListener(new jeb(this, (byte) 1));
        io8Var.show();
    }

    public final void U(jfb jfbVar, zbb zbbVar) {
        int i;
        boolean z;
        int i2;
        wx n;
        pfb pfbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (ef7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (pfbVar = this.n) != null && pfbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hl.t3(windowManager, pfbVar, layoutParams);
            windowManager.addView(pfbVar, layoutParams);
            g0();
        }
        this.L1 = zbbVar;
        wdb.a(i3, zbbVar);
        zbb zbbVar2 = this.L1;
        if (zbbVar2 != null && zbbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (zbbVar2 != null && zbbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = ef7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (jfbVar != null) {
            this.G = jfbVar;
            this.K = jfbVar.a;
            rectF.set(jfbVar.c);
            this.H = jfbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hl.q;
            rectF.set(0.0f, hl.M(100.0f), point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
        }
        ifb ifbVar = this.r;
        ifbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        ifbVar.setTranslationX(0.0f);
        ifbVar.setTranslationY(0.0f);
        ifbVar.b(0.0f);
        ifbVar.setScaleX(1.0f);
        ifbVar.setScaleY(1.0f);
        this.L = 0.0f;
        hl.f2(this.b);
        zbb zbbVar3 = this.L1;
        if (zbbVar3 != null) {
            this.d1.setText(zbbVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new zdb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        ee9 ee9Var = this.x1;
        if (ee9Var != null) {
            ee9Var.bringToFront();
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
        h9c h9cVar = this.q1;
        if (h9cVar != null) {
            h9cVar.bringToFront();
        }
        gc8 gc8Var = this.D1;
        if (gc8Var != null) {
            gc8Var.bringToFront();
        }
        yb8 yb8Var = this.F1;
        if (yb8Var != null) {
            yb8Var.bringToFront();
        }
        ac8 ac8Var = this.G1;
        if (ac8Var != null) {
            ac8Var.bringToFront();
        }
        wp8 wp8Var = this.p1;
        if (wp8Var != null) {
            wp8Var.bringToFront();
        }
        zb1 zb1Var = this.r1;
        if (zb1Var != null) {
            zb1Var.bringToFront();
        }
    }

    public final void W(zbb zbbVar, boolean z) {
        File file;
        View view;
        float f;
        zbb zbbVar2;
        boolean z2;
        int i;
        if (zbbVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = zbbVar.O0;
            } else {
                file = zbbVar.N0;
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
            hl.m0 = true;
            view.draw(canvas);
            hl.m0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            jic textureView = this.Y0.getTextureView();
            if (zbbVar.K && !zbbVar.u && textureView != null) {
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
            File file2 = zbbVar.Q0;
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
                    ed4.g(e, true);
                }
            }
            File file3 = zbbVar.P0;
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
                    ed4.g(e2, true);
                }
            }
            ueb uebVar = this.w1;
            if (uebVar != null && uebVar.H0 != null) {
                canvas.save();
                canvas.scale(f, f);
                ueb uebVar2 = this.w1;
                uebVar2.y0 = true;
                c08 c08Var = uebVar2.H0;
                c08Var.a = true;
                c08Var.draw(canvas);
                ueb uebVar3 = this.w1;
                uebVar3.H0.a = false;
                uebVar3.y0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = zbb.w(this.c, "jpg");
            if (z) {
                zbbVar2 = zbbVar;
                z2 = z;
                Utilities.g.c(new fd7(this, createBitmap, z2, w, zbbVar2, (byte) 22));
            } else {
                zbbVar2 = zbbVar;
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
                    ed4.g(e3, true);
                }
            }
            if (!z2) {
                zbbVar2.N0 = w;
            }
            zbbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        wx n;
        int size;
        char c;
        View[] viewPages;
        hcc[] hccVarArr;
        udb udbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (udbVar != null) {
            udbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        yw0 yw0Var = yw0.APP_ERROR;
        if (z) {
            sq3 sq3Var = this.f1;
            sq3Var.getClass();
            sq3Var.c(xd6.N0("VideoConvertFail"));
            yw0Var.a();
            up8 up8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            hl.B3(i, up8Var, null);
            return;
        }
        gfb gfbVar = this.d1;
        if (gfbVar != null && gfbVar.o()) {
            yw0Var.a();
            in inVar = gfbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            hl.B3(i2, inVar, null);
            gfbVar.e();
            return;
        }
        zbb zbbVar = this.L1;
        int i3 = this.c;
        if ((zbbVar == null || (!zbbVar.g && zbbVar.J0 == 0)) && (n = ef7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ef7.s1(i3).l5();
        j63 j63Var = this.a;
        char c2 = 1;
        if (gfbVar != null && !this.L1.D0) {
            CharSequence text = gfbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((qqb[]) spannable.getSpans(0, text.length(), qqb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new e31(this.n, j63Var).Q(2131624343, 36, hl.O2(xd6.M0(2131744227, null), xrb.Xc, 0, new keb(this, (byte) 1), j63Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    hl.B3(i4, gfbVar, null);
                    return;
                }
            }
        }
        zbb zbbVar2 = this.L1;
        if (!zbbVar2.g && zbbVar2.J0 == 0) {
            if (this.O != 0) {
                zbbVar2.v0 = ef7.s1(i3).j1(this.O);
            }
            ffb ffbVar = this.Y0;
            ffbVar.x(3, true);
            udb udbVar2 = new udb(this.b, this.L1.I0, j63Var);
            udbVar2.S0(this.L1.E0);
            udbVar2.R0(this.L1.v0);
            udbVar2.z1 = this.N;
            udbVar2.O1 = new aeb(this, (byte) 15);
            udbVar2.F0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            udbVar2.O0(size);
            udbVar2.M0(false);
            CharSequence text2 = gfbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (hcc hccVar : (hcc[]) ((Spanned) text2).getSpans(0, text2.length(), hcc.class)) {
                    if (hccVar != null) {
                        try {
                            TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(Long.parseLong(hccVar.getURL())));
                            if (X1 != null && !jfc.D(X1) && jfc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(jfc.p(X1));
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
                            TLObject c22 = ef7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !jfc.D(user) && user.id != 777000 && !jfc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = ef7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !jfc.D(user2) && user2.id != 777000 && !jfc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            udbVar2.M1 = arrayList2;
            udbVar2.Q1 = new aeb(this, (byte) 16);
            udbVar2.R1 = new aeb(this, (byte) 17);
            udbVar2.N1 = new feb(this, (byte) 11);
            this.r0 = udbVar2;
            zbb zbbVar3 = this.L1;
            if (zbbVar3.K) {
                if (ffbVar != null && !zbbVar3.f0 && this.g0 != 2) {
                    zbbVar3.e0 = ffbVar.getCurrentPosition();
                    ngc aebVar = new aeb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = ffbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    ffbVar.g(aebVar, viewArr);
                }
                udb udbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                zdb zdbVar = new zdb(this, (byte) 27);
                if (bitmap != null) {
                    udbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                udbVar3.V1 = bitmapDrawable;
                udbVar3.W1 = zdbVar;
                kr1 kr1Var = udbVar3.l1;
                if (kr1Var != null) {
                    for (View view3 : kr1Var.getViewPages()) {
                        if (view3 instanceof pdb) {
                            pdb pdbVar = (pdb) view3;
                            pdbVar.h(false);
                            pdbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new jeb(this, (byte) 0));
            this.r0.show();
            return;
        }
        zbbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(lfb lfbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (lfbVar != null) {
            this.G = lfbVar;
            this.K = lfbVar.a;
            rectF.set(lfbVar.c);
            this.H = lfbVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = hl.q;
            rectF.set(0.0f, hl.M(100.0f), point.x, hl.M(100.0f) + point.y);
            this.H = hl.M(8.0f);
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
                    jn2 jn2Var = new jn2(new ColorDrawable(-14540254), mutate);
                    int M = hl.M(64.0f);
                    int M2 = hl.M(64.0f);
                    jn2Var.e = M;
                    jn2Var.f = M2;
                    this.B0.setCameraThumb(jn2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = xrb.L5;
                        alertDialog$Builder.l(2131624119, 72, xrb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = hl.T2(xd6.M0(2131747027, null));
                        id idVar = alertDialog$Builder.a;
                        idVar.U = T2;
                        alertDialog$Builder.j(xd6.M0(2131747019, null), new feb(this, (byte) 5));
                        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
                        idVar.show();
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
                    CameraController.getInstance().initCamera(new zdb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rv4.a().c;
        leb lebVar = this.A2;
        if (!arrayList.contains(lebVar)) {
            arrayList.add(lebVar);
        }
        int i = this.c;
        lq7.f(i).a(this, lq7.B5);
        lq7.f(i).a(this, lq7.c3);
    }

    public final void b0(Runnable runnable) {
        veb vebVar = this.C0;
        if (vebVar != null && vebVar.getTextureView() != null) {
            try {
                Utilities.i.c(new lwa((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        ifb ifbVar = this.r;
        float f = ifbVar.a;
        float f2 = ifbVar.b;
        ifbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new jy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(v43.h);
        this.k2.addListener(new seb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new teb(this, (byte) 1)).setListener(new qw(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(v43.h).start();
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
        ir3 ir3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            jv4 jv4Var = this.N0;
            if (jv4Var == null) {
                if (z) {
                    s(false);
                }
                jv4Var = this.N0;
                if (jv4Var == null) {
                    return;
                }
            }
            if (jv4Var.V) {
                this.r2 = new beb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            pta ptaVar = this.p2;
            if (ptaVar != null) {
                ptaVar.d();
                this.p2 = null;
            }
            jv4 jv4Var2 = this.N0;
            if (jv4Var2 == null) {
                if (z) {
                    s(false);
                }
                jv4Var2 = this.N0;
                if (jv4Var2 == null) {
                    return;
                }
            }
            jv4Var2.L = false;
            if (z && (ir3Var = this.O0) != null) {
                ir3Var.a(false);
            }
            int i2 = 4;
            ifb ifbVar = this.r;
            if (ifbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                ifbVar.setImportantForAccessibility(i);
            }
            jv4 jv4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            jv4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            pfb pfbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (pfbVar.getHeight() - this.N0.h()) + (hl.n * 2.5f);
            }
            pfbVar.getHeight();
            jv4 jv4Var4 = this.N0;
            jv4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                pta ptaVar2 = new pta(jv4Var4, pta.p, height);
                this.p2 = ptaVar2;
                ptaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new k22(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new geb(this, (byte) 0));
                this.o2.addListener(new seb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(v43.h);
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
            ed4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        ifb ifbVar = this.r;
        if (z) {
            this.Q.d();
            lq7.e().k(lq7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new geb(this, (byte) 5));
            this.F.addListener(new pl4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(v43.h);
            } else if (f <= 0.0f && ifbVar.a >= hl.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(v43.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(v43.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new i94());
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        ifbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        lxb lxbVar = this.F0;
        lxbVar.clearAnimation();
        veb vebVar = this.C0;
        if ((vebVar != null && vebVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(lxbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    lxbVar.setContentDescription(xd6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            lxbVar.setContentDescription(xd6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                lxbVar.setContentDescription(xd6.M0(2131754909, null));
                i = 2131231760;
            }
            lxbVar.setContentDescription(xd6.M0(2131754910, null));
            i = 2131231759;
        }
        if (lxbVar.n != i) {
            lxbVar.n = i;
            ValueAnimator valueAnimator = lxbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                lxbVar.r = null;
            }
            lxbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(lxbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        ol2 ol2Var;
        if (z) {
            ni5 ni5Var = this.m1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            ni5 ni5Var2 = this.n1;
            if (ni5Var2 != null) {
                ni5Var2.f(true);
            }
            ni5 ni5Var3 = this.l1;
            if (ni5Var3 != null) {
                ni5Var3.f(true);
            }
            ni5 ni5Var4 = this.X0;
            if (ni5Var4 != null) {
                ni5Var4.f(true);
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
        if (z && (ol2Var = this.J0) != null && ol2Var.e) {
            ol2Var.a(false, z2);
        }
        m0(z2);
        neb nebVar = this.R0;
        ji5 ji5Var = this.V0;
        ji5 ji5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ji5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = hl.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ji5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ji5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = hl.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ji5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(nebVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = hl.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(nebVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(v43.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ji5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = hl.M(16.0f);
        }
        ji5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        ji5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = hl.M(16.0f);
        }
        ji5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        nebVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = hl.M(16.0f);
        }
        nebVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        p59 p59Var = this.g1;
        if (p59Var == null) {
            p59 p59Var2 = new p59(2131624089, hl.M(28.0f), hl.M(28.0f), true, null);
            this.g1 = p59Var2;
            p59Var2.G *= 1.5f;
            p59Var = p59Var2;
        }
        this.h1.setAnimation(p59Var);
        p59 p59Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            p59Var3.I(i, false, false);
        } else if (z) {
            if (p59Var3.b0 > 20) {
                p59Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = p59Var3.b0;
            if (i2 != 0 && i2 < 43) {
                p59Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        zbb zbbVar;
        Runnable runnable2;
        ffb ffbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        hc8 hc8Var = this.C1;
        if (hc8Var != null && (zbbVar = this.L1) != null) {
            zbbVar.j |= hc8Var.a();
            zbb zbbVar2 = this.L1;
            hc8 hc8Var2 = this.C1;
            File file = zbbVar2.Z0;
            if (file != null) {
                file.delete();
                zbbVar2.Z0 = null;
            }
            wq6 savedFilterState = hc8Var2.getSavedFilterState();
            zbbVar2.a1 = savedFilterState;
            if (!zbbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = hc8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = zbbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, zbbVar2.k0 / 2.0f, zbbVar2.l0 / 2.0f);
                        matrix.postRotate(-zbbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        zbbVar2.n0.preScale(zbbVar2.k0 / createBitmap.getWidth(), zbbVar2.l0 / createBitmap.getHeight());
                        zbbVar2.k0 = createBitmap.getWidth();
                        zbbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = zbbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            zbbVar2.Z0.delete();
                        }
                        String k = zbb.k(zbbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = zbbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        zbbVar2.Z0 = zbb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(zbbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ed4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new vd7(zbbVar2, createBitmap, z, runnable2, (byte) 17));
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
                zbb zbbVar3 = this.L1;
                if (!zbbVar3.K && (ffbVar = this.Y0) != null) {
                    ffbVar.set(zbbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new uo(this, (byte) 3));
    }

    public final void h() {
        if (this.L1 != null && this.E1 != null) {
            dfb dfbVar = this.i0;
            if (dfbVar.getMeasuredWidth() > 0 && dfbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, dfbVar.getMeasuredWidth() / 2.0f, dfbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(dfbVar.getMeasuredWidth() / dfbVar.getMeasuredHeight(), dfbVar.getMeasuredHeight() / dfbVar.getMeasuredWidth(), dfbVar.getMeasuredWidth() / 2.0f, dfbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / dfbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / dfbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(dfbVar.getMeasuredWidth() / this.L1.i0, dfbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(wx wxVar, boolean z) {
        if (this.B2) {
            return;
        }
        s66 s66Var = new s66(wxVar.b(), this.c, null, this.b, new web(this, (byte) 0));
        s66Var.S1 = A();
        s66Var.setOnDismissListener(new ow1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        s66Var.show();
    }

    public final void i() {
        z88 z88Var;
        if (this.K) {
            dfb dfbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(dfbVar.getLeft(), dfbVar.getTop(), dfbVar.getMeasuredWidth(), dfbVar.getMeasuredHeight());
            ifb ifbVar = this.r;
            rectF.offset(ifbVar.getX(), ifbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            hl.W1(f, rectF2, rectF, rectF3);
            dfbVar.setAlpha(this.J);
            dfbVar.setTranslationX((rectF3.left - dfbVar.getLeft()) - ifbVar.getX());
            dfbVar.setTranslationY((rectF3.top - dfbVar.getTop()) - ifbVar.getY());
            lfb lfbVar = this.G;
            if (lfbVar != null && (z88Var = lfbVar.f) != null) {
                z88Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            dfbVar.setScaleX(rectF3.width() / dfbVar.getMeasuredWidth());
            dfbVar.setScaleY(rectF3.height() / dfbVar.getMeasuredHeight());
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
            qkc qkcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = qkcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(v43.h).withEndAction(new beb(this, z, (byte) 2)).start();
                return;
            }
            qkcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        g8d g8dVar = this.W0;
        if (g8dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                hl.r(runnable);
            }
            zdb zdbVar = new zdb(this, (byte) 29);
            this.f2 = zdbVar;
            hl.e3(zdbVar, 2000L);
        } else if (g8dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            g8dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                g8dVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(g8dVar, property, f));
            this.g2.addListener(new a5a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                keb kebVar = new keb(this, (byte) 0);
                this.f2 = kebVar;
                hl.e3(kebVar, 2000L);
            }
        }
    }

    public final void k() {
        zbb zbbVar;
        boolean z;
        if (this.w1 != null && (zbbVar = this.L1) != null && zbbVar.u) {
            File file = zbbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                zbbVar = this.L1;
                zbbVar.W0 = null;
            }
            zbbVar.W0 = zbb.w(this.c, "webp");
            ueb uebVar = this.w1;
            zbb zbbVar2 = this.L1;
            ArrayList arrayList = zbbVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap q0 = uebVar.q0(arrayList, false, false, true, z, zbbVar2);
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
                ed4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    ed4.g(e3, true);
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
        udb udbVar = this.r0;
        if (udbVar != null) {
            udbVar.dismiss();
            this.r0 = null;
        }
        udb udbVar2 = new udb(this.b, 86400, this.a);
        udbVar2.Q0();
        udbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = ef7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        udbVar2.R0(inputPeer);
        udbVar2.z1 = this.N;
        udbVar2.O1 = new aeb(this, (byte) 19);
        udbVar2.F0(false);
        udbVar2.O0(1);
        udbVar2.M0(false);
        udbVar2.Q1 = new aeb(this, (byte) 20);
        udbVar2.N1 = new feb(this, (byte) 12);
        this.r0 = udbVar2;
        udbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.l0(int, boolean, boolean):void");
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
        j46 j46Var = this.E;
        if (j46Var != null) {
            j46Var.b(!z);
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
        veb vebVar;
        byte b = this.g0;
        ol2 ol2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !ol2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        efb efbVar = this.B0;
        boolean i = efbVar.i();
        pl2 pl2Var = this.H0;
        pl2Var.setSelected(i);
        if (ol2Var != null && ol2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !ol2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (vebVar = this.C0) != null && vebVar.a && !ol2Var.e && !efbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !ol2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(pl2Var, z6, z);
        c0(this.I0, ol2Var.e, z);
        if (efbVar.i()) {
            f = efbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = ol2Var.e;
        ni5 ni5Var = this.o1;
        if (z9) {
            ni5Var.w();
        } else {
            ni5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        hl.Q3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        hl.Q3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ef7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = ef7.e1().getFloat("frontflash_warmth", 0.9f);
            sl4 sl4Var = this.s;
            sl4Var.o = f;
            sl4Var.n = sl4.f(f);
            sl4Var.g();
            sl4Var.p = ef7.e1().getFloat("frontflash_intensity", 1.0f);
            sl4Var.i();
        }
    }

    public final void n0() {
        lxb lxbVar = this.I0;
        lxbVar.setTranslationX(-0.0f);
        float alpha = (lxbVar.getAlpha() * hl.M(46.0f)) + 0.0f;
        mxb mxbVar = this.G0;
        mxbVar.setTranslationX(-alpha);
        float alpha2 = (mxbVar.getAlpha() * hl.M(46.0f)) + alpha;
        pl2 pl2Var = this.H0;
        pl2Var.setTranslationX(-alpha2);
        float alpha3 = (pl2Var.getAlpha() * hl.M(46.0f)) + alpha2;
        lxb lxbVar2 = this.F0;
        lxbVar2.setTranslationX(-alpha3);
        float alpha4 = lxbVar2.getAlpha();
        ql4 ql4Var = this.o0;
        ql4Var.setTranslationX(0.0f);
        float alpha5 = ql4Var.getAlpha();
        float M = (alpha4 * hl.M(46.0f)) + alpha3 + hl.M(8.0f);
        hw hwVar = this.J0.a;
        hwVar.setPadding((int) ((alpha5 * hl.M(46.0f)) + 0.0f + hl.M(8.0f)), 0, (int) M, 0);
        hwVar.invalidate();
    }

    public final void o() {
        veb vebVar = this.C0;
        boolean z = false;
        if (vebVar != null && vebVar.getTextureView() != null) {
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
                    f += hl.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        p59 p59Var = this.i1;
        if (p59Var != null) {
            int[] iArr = p59Var.e;
            zbb zbbVar = this.L1;
            int i2 = 0;
            if (z) {
                if (zbbVar != null && zbbVar.y0) {
                    i2 = iArr[0];
                }
                p59Var.K(i2);
                p59 p59Var2 = this.i1;
                if (p59Var2 != null) {
                    p59Var2.start();
                    return;
                }
                return;
            }
            if (zbbVar != null && zbbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            p59Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            udb udbVar = this.r0;
            if (udbVar != null) {
                udbVar.dismiss();
                this.r0 = null;
            }
            zbb zbbVar = this.L1;
            long j = 0;
            if (zbbVar != null && !zbbVar.h) {
                if ((this.w && zbbVar.g) || zbbVar.b != 0) {
                    zbbVar.j = false;
                }
                zbbVar.i(false);
            }
            this.L1 = null;
            kgc kgcVar = this.S;
            ffb ffbVar = this.Y0;
            if (kgcVar != null && ffbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                jjc jjcVar = ffbVar.E;
                if (jjcVar != null) {
                    jjcVar.f0();
                    ffbVar.E.l0();
                    ffbVar.E = null;
                }
                jjc jjcVar2 = ffbVar.y;
                if (jjcVar2 != null) {
                    j = jjcVar2.S();
                    ffbVar.y.f0();
                    ffbVar.y.l0();
                    ffbVar.y = null;
                }
                jjc jjcVar3 = ffbVar.e;
                if (jjcVar3 != null) {
                    j = jjcVar3.S();
                    ffbVar.e.f0();
                    ffbVar.e.l0();
                    ffbVar.e = null;
                }
                kgcVar.a(Long.valueOf(j), new beb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (ffbVar != null && !z) {
                ffbVar.set(null);
            }
            e(0.0f, z, new zdb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            rv4.a().c(this.A2);
            int i = this.c;
            lq7.f(i).n(this, lq7.B5);
            lq7.f(i).n(this, lq7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        zdb zdbVar = new zdb(this, (byte) 3);
        ueb uebVar = this.w1;
        zbb zbbVar = this.L1;
        if (uebVar != null && zbbVar != null) {
            zbbVar.f();
            boolean r0 = uebVar.r0();
            boolean z = uebVar.E0.getPainting().E;
            Utilities.g.c(new t9a(this, uebVar, zbbVar.i0, zbbVar.j0, zbbVar, z, r0, zdbVar, (byte) 1));
            return;
        }
        zdbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new veb(this, activity, ef7.e1().getBoolean("stories_camera", false));
            i99 i99Var = this.P0;
            float f = 0.0f;
            if (i99Var != null) {
                i99Var.h0 = 0.0f;
                i99Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new feb(this, (byte) 0));
            mxb mxbVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(mxbVar, z, true);
            pl2 pl2Var = this.H0;
            if (!this.C0.a) {
                f = hl.M(46.0f);
            }
            pl2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (ef7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                ef7.e1().edit().putInt("storyhint2", ef7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!os3.g0(this.C0.getContext()) || !ef7.e1().getBoolean("dualcam", os3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ef7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            jc1 jc1Var = this.D0;
            if (jc1Var == null) {
                jc1Var = new jc1(activity, new aeb(this, (byte) 4));
                this.D0 = jc1Var;
            }
            jc1Var.a(this.C0);
            ux9 ux9Var = this.E0;
            if (ux9Var != null) {
                efb efbVar = this.B0;
                Object blurRenderNode = efbVar.getBlurRenderNode();
                ux9Var.G = efbVar;
                ux9Var.H = blurRenderNode;
                ux9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        veb vebVar;
        if ((this.Q1 || this.R1) && (vebVar = this.C0) != null && vebVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        zbb zbbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (zbbVar = this.L1) != null) {
            boolean z = zbbVar.K;
            ffb ffbVar = this.Y0;
            wq6 wq6Var = null;
            if (!z) {
                if (zbbVar.Z0 == null) {
                    q = ffbVar.getPhotoBitmap();
                } else {
                    feb febVar = new feb(this, (byte) 4);
                    Point point = hl.q;
                    q = zbb.q(febVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                jic textureView = ffbVar.getTextureView();
                int orientation = ffbVar.getOrientation();
                zbb zbbVar2 = this.L1;
                if (zbbVar2 != null) {
                    wq6Var = zbbVar2.a1;
                }
                hc8 hc8Var = new hc8(this.b, textureView, bitmap, null, orientation, wq6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = hc8Var;
                this.r.addView(hc8Var);
                gc8 gc8Var = this.D1;
                if (gc8Var != null) {
                    gc8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                ffbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                yb8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                dfb dfbVar = this.i0;
                if (blurControl != null) {
                    dfbVar.addView(blurControl);
                }
                ac8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    dfbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new heb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new heb(this, (byte) 1));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(hl.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        jv4 jv4Var = this.N0;
        efb efbVar = this.B0;
        if (jv4Var != null) {
            if (efbVar != null && efbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            jv4 jv4Var2 = this.N0;
            if (z3 != jv4Var2.Q) {
                jv4Var = jv4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (jv4Var != null) {
            v();
        }
        kq6 kq6Var = this.n2;
        boolean z4 = !z;
        if (efbVar != null && efbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jv4 jv4Var3 = new jv4(this, this.c, this.b, this.a, kq6Var, z, z4, z2);
        this.N0 = jv4Var3;
        jv4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(efbVar.i());
        this.N0.setMaxCount(Math.min(10, kl2.b() - efbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new zdb(this, (byte) 16));
        this.N0.setOnSelectListener(new yo2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new sj6(this, (byte) 2));
        d76 d76Var = this.m2;
        if (d76Var != null) {
            ar0 ar0Var = this.N0.e;
            ar0Var.B = d76Var;
            ar0Var.k0();
        }
        this.n.addView(this.N0, rwe.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qfb.t():void");
    }

    public final void u(boolean z) {
        jc1 jc1Var = this.D0;
        if (jc1Var != null) {
            jc1Var.f = null;
            Utilities.e.a((a29) jc1Var.h);
            this.D0 = null;
            efb efbVar = this.B0;
            if (efbVar != null) {
                efbVar.c.b(null);
            }
        }
        ux9 ux9Var = this.E0;
        if (ux9Var != null) {
            ux9Var.G = null;
            ux9Var.H = null;
            ux9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new zdb(this, (byte) 9));
                return;
            }
            b0(new zdb(this, (byte) 10));
            this.C0.destroy(true, null);
            hl.C2(this.C0);
            efb efbVar2 = this.B0;
            if (efbVar2 != null) {
                efbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        jv4 jv4Var = this.N0;
        if (jv4Var == null) {
            return;
        }
        this.n.removeView(jv4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        pta ptaVar = this.p2;
        if (ptaVar != null) {
            ptaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        hc8 hc8Var = this.C1;
        if (hc8Var == null) {
            return;
        }
        hc8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        dfb dfbVar = this.i0;
        if (textureView != null) {
            dfbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        yb8 yb8Var = this.F1;
        if (yb8Var != null) {
            dfbVar.removeView(yb8Var);
            this.F1 = null;
        }
        ac8 ac8Var = this.G1;
        if (ac8Var != null) {
            dfbVar.removeView(ac8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ueb uebVar = this.w1;
        if (uebVar != null) {
            uebVar.H0.removeAllViews();
            ueb uebVar2 = this.w1;
            ic1 ic1Var = uebVar2.a2;
            if (ic1Var != null) {
                ic1Var.b.c();
                jc1 jc1Var = ic1Var.c;
                if (jc1Var != null) {
                    jc1Var.e();
                    ic1Var.c = null;
                }
            }
            uebVar2.E0.h();
            uebVar2.H0.setVisibility(8);
            uebVar2.G0.setVisibility(8);
            uebVar2.u0.postRunnable(new zi6((byte) 12));
            wz7 wz7Var = uebVar2.e2;
            if (wz7Var != null) {
                wz7Var.dismiss();
            }
            cn2 cn2Var = uebVar2.J1;
            if (cn2Var != null) {
                cn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            ee9 ee9Var = this.x1;
            dfb dfbVar = this.i0;
            if (ee9Var != null) {
                dfbVar.removeView(ee9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                dfbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                dfbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                dfbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                dfbVar.removeView(view4);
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
