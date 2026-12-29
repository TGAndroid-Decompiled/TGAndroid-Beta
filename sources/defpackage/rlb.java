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
public final class rlb implements ax7 {
    public static rlb K2;
    public String A0;
    public mk9 A1;
    public boolean A2;
    public g8c B0;
    public View B1;
    public bkb B2;
    public vjb C0;
    public View C1;
    public l23 C2;
    public vm2 D0;
    public View D1;
    public final nkb D2;
    public final glb E0;
    public View E1;
    public boolean E2;
    public xkb F0;
    public cj8 F1;
    public boolean F2;
    public w89 G0;
    public final aj8 G1;
    public boolean G2;
    public final d96 H;
    public final c4a H0;
    public TextureView H1;
    public clb H2;
    public ValueAnimator I;
    public final sre I0;
    public si8 I1;
    public float I2;
    public nlb J;
    public final tre J0;
    public ui8 J1;
    public ValueAnimator J2;
    public float K;
    public final an2 K0;
    public File K1;
    public final RectF L;
    public final sre L0;
    public ArrayList L1;
    public float M;
    public final zm2 M0;
    public ArrayList M1;
    public boolean N;
    public final lhf N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public fib O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public kz4 Q0;
    public long Q1;
    public long R;
    public lu3 R0;
    public boolean R1;
    public boolean S;
    public final vf9 S0;
    public int S1;
    public final cp T;
    public final w61 T0;
    public boolean T1;
    public Runnable U;
    public final pkb U0;
    public boolean U1;
    public rbf V;
    public final hp4 V0;
    public boolean V1;
    public int W;
    public final hp4 W0;
    public boolean W1;
    public int X;
    public final wm5 X0;
    public float X1;
    public int Y;
    public final wm5 Y0;
    public int Y1;
    public boolean Z;
    public final e5g Z0;
    public boolean Z1;
    public final y73 a;
    public boolean a0;
    public final an5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final hlb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final rqe d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final chf e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final pw8 f1;
    public boolean f2;
    public final RectF g0;
    public final ilb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final okb h1;
    public boolean h2;
    private final Path i0;
    public final vt3 i1;
    public Runnable i2;
    public byte j0;
    public ic9 j1;
    public AnimatorSet j2;
    public int k0;
    public final lc9 k1;
    public ufb k2;
    public final flb l0;
    public ic9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final qlb n;
    public final LinearLayout n0;
    public final u91 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final an5 o1;
    public boolean o2;
    public final c3b p0;
    public final an5 p1;
    public wb6 p2;
    public final FrameLayout q0;
    public final an5 q1;
    public rv6 q2;
    public final klb r;
    public final hp4 r0;
    public final an5 r1;
    public ValueAnimator r2;
    public final jp4 s;
    public final eca s0;
    public final qw8 s1;
    public sza s2;
    public final bwa t0;
    public final j4f t1;
    public Boolean t2;
    public xjb u0;
    public nd1 u1;
    public ekb u2;
    public final tn0 v0;
    public dlb v1;
    public AnimatorSet v2;
    public boolean w;
    public final p20 w0;
    public elb w1;
    public boolean w2;
    public long x;
    public final vv8 x0;
    public final rqe x1;
    public int x2;
    public jlb y;
    public boolean y0;
    public final w61 y1;
    public ArrayList y2;
    public long z0;
    public wkb z1;
    public olb z2;

    public rlb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        y73 y73Var = new y73();
        this.a = y73Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new cp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new vjb();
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
        skb skbVar = new skb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new rz4() {
            @Override
            public final void a(oz4 oz4Var, int[] iArr) {
                vf9 vf9Var = rlb.this.S0;
                if (vf9Var != null) {
                    vf9Var.h();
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
        nm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        qlb qlbVar = new qlb(this, activity);
        this.n = qlbVar;
        ikb ikbVar = new ikb(this, (byte) 7);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(qlbVar, ikbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        jp4 jp4Var = new jp4(activity, windowManager, this.n, layoutParams);
        this.s = jp4Var;
        jp4Var.a(new alb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        qlb qlbVar2 = this.n;
        klb klbVar = new klb(this, activity);
        this.r = klbVar;
        qlbVar2.addView(klbVar);
        klb klbVar2 = this.r;
        flb flbVar = new flb(this, activity);
        this.l0 = flbVar;
        klbVar2.addView(flbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new Object();
        klb klbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        klbVar3.addView(frameLayout);
        klb klbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        klbVar4.addView(frameLayout2);
        klb klbVar5 = this.r;
        c3b c3bVar = new c3b((byte) 5, activity, this);
        this.p0 = c3bVar;
        klbVar5.addView(c3bVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        klb klbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        klbVar6.addView(frameLayout3);
        o41.a(this.n, new o00((byte) 16));
        glb glbVar = new glb(this, activity, this.v0, this.r, y73Var);
        this.E0 = glbVar;
        qlb qlbVar3 = this.n;
        Objects.requireNonNull(qlbVar3);
        glbVar.setCancelGestures(new vib(qlbVar3, (byte) 4));
        this.E0.setResetState(new bkb(this, (byte) 22));
        this.l0.addView(this.E0, euh.e(-1, -1, 119));
        this.E0.setOnClickListener(new ckb(this, (byte) 14));
        flb flbVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        flbVar2.setBackgroundColor(i2);
        flb flbVar3 = this.l0;
        hk hkVar = uif.a;
        flbVar3.setOutlineProvider(new sif(0, nm.M(12.0f)));
        this.l0.setClipToOutline(true);
        bkb bkbVar = new bkb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        i63 i63Var = i63.h;
        view.s = new sn((View) view, 0L, 350L, i63Var);
        view.M = new zh8(view, (byte) 2);
        view.y = bkbVar;
        this.G1 = view;
        hlb hlbVar = new hlb(this, activity, this.v0, this.w0);
        this.b1 = hlbVar;
        hlbVar.setCollageView(this.E0);
        hlb hlbVar2 = this.b1;
        hlbVar2.w = new bkb(this, (byte) 24);
        hlbVar2.setOnTapListener(new bkb(this, (byte) 25));
        this.b1.setVisibility(8);
        hlb hlbVar3 = this.b1;
        hlbVar3.R = new bkb(this, (byte) 26);
        this.l0.addView(hlbVar3, euh.e(-1, -1, 119));
        this.l0.addView(this.G1, euh.e(-1, -1, 119));
        qlb qlbVar4 = this.n;
        ilb ilbVar = new ilb(this, activity, qlbVar4, qlbVar4, this.r, y73Var, this.v0);
        this.g1 = ilbVar;
        ilbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new xha((byte) 25));
        o41.a(this.p0, new tz(this, (byte) 24));
        this.g1.setOnHeightUpdate(new dkb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new dkb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new dkb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new dkb(this, (byte) 7));
        vv8 vv8Var = new vv8((byte) 14, activity, this);
        this.x0 = vv8Var;
        this.r.addView(vv8Var);
        rqe rqeVar = new rqe(activity, this.r, this.l0, y73Var, this.v0);
        this.d1 = rqeVar;
        rqeVar.setOnTimelineClick(new bkb(this, (byte) 18));
        this.d1.setOnHeightChange(new bkb(this, (byte) 19));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, euh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        chf chfVar = new chf(activity);
        this.e1 = chfVar;
        chfVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, euh.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, euh.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, euh.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        rqe rqeVar2 = new rqe(activity, this.r, this.l0, y73Var, this.v0);
        this.x1 = rqeVar2;
        rqeVar2.b1 = true;
        rqeVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, euh.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        okb okbVar = new okb(this, activity, y73Var, this.v0);
        this.h1 = okbVar;
        okbVar.setVisibility(8);
        this.p0.addView(this.h1, euh.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(fj6.M0(2131754874, null));
        hp4 hp4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        hp4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        hp4 hp4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hp4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(yle.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new ckb(this, (byte) 3));
        this.m0.addView(this.r0, euh.e(56, 56, 51));
        this.s.a(this.r0);
        eca ecaVar = new eca(activity, i);
        this.s0 = ecaVar;
        ecaVar.a(false, false);
        this.s0.setOnClickListener(new rz8(this, activity, (byte) 29));
        this.m0.addView(this.s0, euh.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        bwa bwaVar = new bwa(activity);
        this.t0 = bwaVar;
        bwaVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(nm.o());
        this.t0.l(fj6.M0(2131745884, null), false);
        this.t0.getPaint().setShadowLayer(nm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(nm.M(144.0f));
        this.m0.addView(this.t0, euh.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, euh.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        dkb dkbVar = new dkb(this, (byte) 8);
        qlb qlbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = dkbVar;
        imageView2.a = i;
        imageView2.b = qlbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(yle.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new uh3(imageView2, (byte) 6));
        imageView2.f = new yj2(nm.M(18.0f), nm.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        an5 an5Var = new an5(activity, 1);
        an5Var.p(1.0f, -71.0f);
        an5Var.d = 2000L;
        an5Var.b0 = false;
        an5Var.L.r(true, false);
        this.o1 = an5Var;
        an5Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.o1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        lc9 lc9Var = this.k1;
        fib fibVar = this.O1;
        if (fibVar != null && fibVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        lc9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(yle.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new ckb(this, (byte) 4));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        u91 u91Var = new u91(activity);
        this.n1 = u91Var;
        u91Var.setBackground(yle.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new ckb(this, (byte) 5));
        this.n0.addView(this.n1, euh.r(46, 56, 53));
        this.n0.addView(this.k1, euh.r(46, 56, 53));
        this.n0.addView(this.i1, euh.e(46, 56, 53));
        sre sreVar = new sre(activity);
        this.I0 = sreVar;
        sreVar.setBackground(yle.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new ckb(this, (byte) 6));
        this.I0.setOnLongClickListener(new ku(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, euh.e(56, 56, 53));
        tre treVar = new tre(activity);
        this.J0 = treVar;
        treVar.setContentDescription(fj6.M0(2131754882, null));
        this.J0.setOnClickListener(new ckb(this, (byte) 7));
        boolean g0 = qv3.g0(activity);
        tre treVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        treVar2.setVisibility(i4);
        tre treVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        treVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, euh.e(56, 56, 53));
        ?? sreVar2 = new sre(activity);
        this.K0 = sreVar2;
        sreVar2.setContentDescription(fj6.M0(2131754891, null));
        this.K0.setBackground(yle.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (vm2) vm2.a().get(6);
        }
        this.K0.setOnClickListener(new ckb(this, (byte) 8));
        this.K0.a(new wm2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, euh.e(56, 56, 53));
        sre sreVar3 = new sre(activity);
        this.L0 = sreVar3;
        sreVar3.setContentDescription(fj6.M0(2131754890, null));
        this.L0.setBackground(yle.d0(553648127, 1, -1));
        this.L0.a(new wm2(new vm2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new ckb(this, (byte) 9));
        this.s.a(this.L0);
        this.m0.addView(this.L0, euh.e(56, 56, 53));
        zm2 zm2Var = new zm2(activity, this.s);
        this.M0 = zm2Var;
        zm2Var.a.B0(6);
        this.M0.setSelected((vm2) null);
        this.M0.setOnLayoutClick(new dkb(this, (byte) 9));
        this.m0.addView(this.M0, euh.e(-1, 56, 53));
        an5 an5Var2 = new an5(activity, 1);
        an5Var2.p(1.0f, -20.0f);
        an5Var2.d = 5000L;
        an5Var2.j(true);
        an5Var2.v(fj6.M0(2131744133, null));
        an5Var2.u0 = new uua((byte) 8);
        this.p1 = an5Var2;
        an5Var2.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.p1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        an5 an5Var3 = new an5(activity, 2);
        an5Var3.p(0.0f, 28.0f);
        an5Var3.d = 5000L;
        an5Var3.r(true);
        this.q1 = an5Var3;
        this.m0.addView(an5Var3, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        an5 an5Var4 = new an5(activity, 1);
        an5Var4.p(1.0f, -20.0f);
        an5Var4.d = 5000L;
        an5Var4.v(fj6.M0(2131744120, null));
        this.r1 = an5Var4;
        an5Var4.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        this.m0.addView(this.r1, euh.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new sn((View) view2, 0L, 250L, i63Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        uo uoVar = new uo(false, true, true);
        view2.c = uoVar;
        uoVar.n(0.3f, 250L, i63Var);
        uoVar.w(nm.M(13.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.setCallback(view2);
        uoVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, euh.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        vf9 vf9Var = new vf9(activity);
        this.S0 = vf9Var;
        vf9Var.setDelegate(skbVar);
        vf9 vf9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        vf9Var2.r0 = -1.0f;
        vf9Var2.s0 = z;
        vf9Var2.invalidate();
        this.o0.addView(this.S0, euh.e(-1, 100, 87));
        this.s.a(this.S0);
        vf9 vf9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        vf9Var3.e(true, f2);
        w61 w61Var = new w61(y73Var, activity, true);
        this.T0 = w61Var;
        w61Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(fj6.M0(2131748424, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, euh.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new ckb(this, (byte) 10));
        an5 an5Var5 = new an5(activity, 3);
        an5Var5.r(true);
        an5Var5.v(fj6.M0(2131744131, null));
        an5Var5.h = nm.M(320.0f);
        an5Var5.d = 5000L;
        an5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = an5Var5;
        this.o0.addView(an5Var5, euh.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        e5g e5gVar = new e5g(activity);
        this.Z0 = e5gVar;
        e5gVar.Q = false;
        e5gVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, euh.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new ikb(this, (byte) 8));
        e5g e5gVar2 = this.Z0;
        this.X1 = 0.0f;
        e5gVar2.b(false, 0.0f);
        c4a c4aVar = new c4a(activity, i, new bkb(this, (byte) 21));
        this.H0 = c4aVar;
        c4aVar.c = new dkb(this, (byte) 10);
        this.o0.addView(c4aVar, euh.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pkb pkbVar = new pkb(this, activity);
        this.U0 = pkbVar;
        pkbVar.setOnSwitchModeListener(new dkb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new dkb(this, (byte) 12));
        this.q0.addView(this.U0, euh.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(fj6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(yle.d0(553648127, 1, -1));
        this.q0.addView(this.V0, euh.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new ckb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(fj6.M0(2131748426, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(yle.d0(553648127, 1, -1));
        this.q0.addView(this.W0, euh.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new ckb(this, (byte) 12));
        wm5 wm5Var = new wm5(activity);
        this.X0 = wm5Var;
        this.q0.addView(wm5Var, euh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        wm5 wm5Var2 = new wm5(activity);
        this.Y0 = wm5Var2;
        wm5Var2.a.t(fj6.M0(2131744119, null), false, true);
        wm5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, euh.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        w61 w61Var2 = new w61(y73Var, activity, true);
        w61Var2.setRoundRadius(24);
        this.y1 = w61Var2;
        w61Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(fj6.M0(2131744105, null), false, true);
        this.y1.setOnClickListener(new ckb(this, (byte) 13));
        this.q0.addView(this.y1, euh.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, euh.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, fj6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, fj6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, fj6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, fj6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, fj6.M0(2131754806, null));
        String M0 = fj6.M0(2131745163, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        ow8 ow8Var = new ow8(frameLayout5, activity, M0, true);
        frameLayout5.c = ow8Var;
        ow8Var.setContentDescription(fj6.M0(2131745163, null));
        frameLayout5.addView(frameLayout5.c, euh.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new dkb(this, (byte) 13));
        this.q0.addView(this.f1, euh.e(-1, 52, 23));
        j4f j4fVar = new j4f(activity);
        this.t1 = j4fVar;
        j4fVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, euh.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        qw8 qw8Var = new qw8(activity, i, y73Var);
        this.s1 = qw8Var;
        this.l0.addView(qw8Var, euh.e(-1, -1, 119));
        m0(false);
    }

    public static rlb D(Activity activity, int i) {
        rlb rlbVar = K2;
        if (rlbVar != null && (rlbVar.b != activity || rlbVar.c != i)) {
            rlbVar.p(false);
            rlbVar = null;
            K2 = null;
        }
        if (rlbVar == null) {
            rlb rlbVar2 = new rlb(activity, i);
            K2 = rlbVar2;
            return rlbVar2;
        }
        return rlbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = h50.e(context, 2131232804);
        int M = nm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new blb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        rlb rlbVar = K2;
        if (rlbVar != null) {
            rlbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        fib fibVar = this.O1;
        if (fibVar != null) {
            return fibVar.r();
        }
        return 1;
    }

    public final String B() {
        xkb xkbVar = this.F0;
        if (xkbVar != null && xkbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final lu3 C() {
        if (this.R0 == null) {
            lu3 lu3Var = new lu3(this.b);
            this.R0 = lu3Var;
            this.o0.addView(lu3Var, euh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        xkb xkbVar = this.F0;
        if (xkbVar != null && xkbVar.getCameraSession() != null) {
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
            ic9 ic9Var = new ic9(2131624252, nm.M(28.0f), nm.M(28.0f), true, null);
            this.l1 = ic9Var;
            ic9Var.h = true;
            fib fibVar = this.O1;
            if (fibVar != null && fibVar.y0) {
                ic9Var.I(35);
                this.l1.L(36);
            } else {
                ic9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = yle.u0(yle.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(yle.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new ckb(this, (byte) 0));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, euh.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        wkb wkbVar = this.z1;
        if (wkbVar == null) {
            return;
        }
        this.z2 = null;
        wkbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-nm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(nm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-nm.M(32.0f));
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
        kz4 kz4Var;
        if (!this.a0 && (kz4Var = this.Q0) != null) {
            if (kz4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (nm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            ufb ufbVar = this.k2;
            if (ufbVar != null) {
                nm.r(ufbVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new ufb(this, runnable, (byte) 22);
            hlb hlbVar = this.b1;
            hlbVar.setAlpha(0.0f);
            hlbVar.setVisibility(0);
            hlbVar.n(this.O1, this.k2, j);
            hlbVar.q(this.O1, false);
            nm.i3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.L():boolean");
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
        vf9 vf9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            vf9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ilb ilbVar = this.g1;
        c3b c3bVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            c3bVar.setVisibility(i8);
            ilbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        chf chfVar = this.e1;
        hlb hlbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            c3bVar.setVisibility(i5);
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
            hlbVar.setVisibility(i6);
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
            j4f j4fVar = this.t1;
            j4fVar.setAlpha(0.0f);
            j4fVar.setVisibility(8);
            chfVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        aj8 aj8Var = this.G1;
        if (i2 == 1) {
            fib fibVar = this.O1;
            if (fibVar == null || !fibVar.n) {
                t();
                G();
            }
            if (aj8Var != null) {
                aj8Var.setAllowTouch(false);
            }
            hlbVar.x(2, false);
            hlbVar.x(3, false);
            hlbVar.x(4, false);
            hlbVar.x(5, false);
            hlbVar.x(7, false);
            fib fibVar2 = this.O1;
            j = 0;
            if (fibVar2 != null && fibVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            chfVar.setVisibility(i4);
            c3bVar.setAlpha(1.0f);
            c3bVar.setTranslationY(0.0f);
            fib fibVar3 = this.O1;
            if (fibVar3 == null || fibVar3.J0 == 0) {
                i9 = 0;
            }
            ilbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            lu3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            fd3 fd3Var = C.h;
            if (fd3Var != null) {
                nm.r(fd3Var);
            }
            fd3 fd3Var2 = new fd3(C, (byte) 22);
            C.h = fd3Var2;
            nm.i3(fd3Var2, 3500L);
            vf9Var.h();
        }
        this.Z1 = false;
        if (aj8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            aj8Var.setAllowTouch(z2);
        }
        if (ilbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            ilbVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            zz6.e0(i10).E(0);
            zz6.e0(i10).Z0(false, true, false, 0);
            zz6.e0(i10).Z0(false, true, false, 2);
            xfb S1 = mk7.w1(i10).S1();
            if (S1.Q == j) {
                S1.R();
            }
            mk7.w1(i10).S1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            flb flbVar = this.l0;
            flbVar.setAlpha(1.0f);
            flbVar.setTranslationX(0.0f);
            flbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        bkb bkbVar = this.B2;
        if (bkbVar != null) {
            bkbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        fib fibVar = this.O1;
        if (fibVar != null) {
            if (fibVar.n) {
                t();
                G();
                r();
            } else if (fibVar.u) {
                if (fibVar.K) {
                    this.b1.t(fibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        kk9 kk9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new bkb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null) {
            ilbVar.f.v();
        }
        vf9 vf9Var = this.S0;
        if (vf9Var != null) {
            vf9Var.h();
        }
        qw8 qw8Var = this.s1;
        if (qw8Var != null) {
            xfb S1 = mk7.w1(qw8Var.a).S1();
            flc flcVar = (flc) S1.i.f(t9f.h(S1.a).n);
            if (flcVar != null) {
                i = flcVar.stories.size();
            } else {
                i = 0;
            }
            qw8Var.b = S1.b.m() + i + 1;
            qw8Var.c.invalidate();
        }
        wkb wkbVar = this.z1;
        if (wkbVar != null && (kk9Var = wkbVar.s0.d) != null) {
            kk9Var.postRunnable(kk9Var.x);
        }
        hlb hlbVar = this.b1;
        if (hlbVar != null) {
            hlbVar.x(0, false);
        }
        qu3 qu3Var = mk7.w1(this.c).S1().w;
        if (!qu3Var.c && !qu3Var.d) {
            qu3Var.d = true;
            mu3 mu3Var = new mu3(qu3Var, (byte) 1);
            cn7 c0 = cn7.c0(qu3Var.a);
            c0.a.b(new lh7((Object) c0, false, (Object) mu3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        wkb wkbVar;
        dlb dlbVar;
        elb elbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        wkb wkbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (wkbVar2 = this.z1) != null) {
            wkbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (wkbVar = this.z1) != null) {
            wkbVar.H0.setLayerType(0, null);
        }
        aj8 aj8Var = this.G1;
        if (aj8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            aj8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            dlb dlbVar2 = this.v1;
            if (dlbVar2 != null) {
                dlbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (dlbVar = this.v1) != null) {
            dlbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            dlb dlbVar3 = this.v1;
            dlbVar3.y = null;
            g53 g53Var = dlbVar3.f;
            g53Var.P = null;
            g53Var.d = null;
            g53Var.N = false;
            dlbVar3.d.setVisibility(8);
            dlbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            elb elbVar2 = this.w1;
            if (elbVar2 != null) {
                elbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (elbVar = this.w1) != null) {
            elbVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            elb elbVar3 = this.w1;
            elbVar3.b = null;
            g53 g53Var2 = elbVar3.h;
            g53Var2.P = null;
            g53Var2.d = null;
            g53Var2.N = false;
            elbVar3.e.setVisibility(8);
            elbVar3.setVisibility(8);
        }
    }

    public final void R(mlb mlbVar) {
        iz n;
        qlb qlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (mk7.w1(i).B2()) {
            csg.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qlbVar = this.n) != null && qlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, qlbVar, layoutParams);
            windowManager.addView(qlbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = mk7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (mlbVar != null) {
            this.J = mlbVar;
            this.N = mlbVar.a;
            rectF.set(mlbVar.c);
            this.K = mlbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        e(1.0f, true, new bkb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(llb llbVar, fib fibVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (mk7.w1(i2).B2()) {
            csg.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = fibVar;
        this.S1 = fibVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (llbVar != null) {
            this.J = llbVar;
            this.N = llbVar.a;
            rectF.set(llbVar.c);
            this.K = llbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        fib fibVar2 = this.O1;
        if (fibVar2 != null) {
            this.g1.setText(fibVar2.C0);
        }
        K(new bkb(this, (byte) 2), j);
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
        h16 h16Var;
        hlb hlbVar = this.b1;
        if (hlbVar != null) {
            hlbVar.x(4, true);
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null && (h16Var = ilbVar.Y0) != null) {
            h16Var.v();
            ilbVar.Y0 = null;
        }
        dv8 dv8Var = new dv8((e) new ykb(this, (byte) 1), 14, false);
        dv8Var.setOnDismissListener(new lkb(this, (byte) 1));
        dv8Var.show();
    }

    public final void U(llb llbVar, fib fibVar) {
        int i;
        boolean z;
        int i2;
        iz n;
        qlb qlbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (mk7.w1(i3).B2()) {
            csg.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (qlbVar = this.n) != null && qlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            nm.x3(windowManager, qlbVar, layoutParams);
            windowManager.addView(qlbVar, layoutParams);
            g0();
        }
        this.O1 = fibVar;
        gb1.a(i3, fibVar);
        fib fibVar2 = this.O1;
        if (fibVar2 != null && fibVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (fibVar2 != null && fibVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = mk7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (llbVar != null) {
            this.J = llbVar;
            this.N = llbVar.a;
            rectF.set(llbVar.c);
            this.K = llbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
        }
        klb klbVar = this.r;
        klbVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        klbVar.setTranslationX(0.0f);
        klbVar.setTranslationY(0.0f);
        klbVar.b(0.0f);
        klbVar.setScaleX(1.0f);
        klbVar.setScaleY(1.0f);
        this.O = 0.0f;
        nm.i2(this.b);
        fib fibVar3 = this.O1;
        if (fibVar3 != null) {
            this.g1.setText(fibVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bkb(this, (byte) 27));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        mk9 mk9Var = this.A1;
        if (mk9Var != null) {
            mk9Var.bringToFront();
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
        j4f j4fVar = this.t1;
        if (j4fVar != null) {
            j4fVar.bringToFront();
        }
        aj8 aj8Var = this.G1;
        if (aj8Var != null) {
            aj8Var.bringToFront();
        }
        si8 si8Var = this.I1;
        if (si8Var != null) {
            si8Var.bringToFront();
        }
        ui8 ui8Var = this.J1;
        if (ui8Var != null) {
            ui8Var.bringToFront();
        }
        qw8 qw8Var = this.s1;
        if (qw8Var != null) {
            qw8Var.bringToFront();
        }
        nd1 nd1Var = this.u1;
        if (nd1Var != null) {
            nd1Var.bringToFront();
        }
    }

    public final void W(fib fibVar, boolean z) {
        File file;
        View view;
        float f;
        fib fibVar2;
        boolean z2;
        int i;
        if (fibVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = fibVar.O0;
            } else {
                file = fibVar.N0;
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
            nm.n0 = true;
            view.draw(canvas);
            nm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            udf textureView = this.b1.getTextureView();
            if (fibVar.K && !fibVar.u && textureView != null) {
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
            File file2 = fibVar.Q0;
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
                    ug4.g(e, true);
                }
            }
            File file3 = fibVar.P0;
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
                    ug4.g(e2, true);
                }
            }
            wkb wkbVar = this.z1;
            if (wkbVar != null && wkbVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                wkb wkbVar2 = this.z1;
                wkbVar2.m0 = true;
                m78 m78Var = wkbVar2.v0;
                m78Var.a = true;
                m78Var.draw(canvas);
                wkb wkbVar3 = this.z1;
                wkbVar3.v0.a = false;
                wkbVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = fib.w(this.c, "jpg");
            if (z) {
                fibVar2 = fibVar;
                z2 = z;
                Utilities.g.b(new li7(this, createBitmap, z2, w, fibVar2, (byte) 23));
            } else {
                fibVar2 = fibVar;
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
                    ug4.g(e3, true);
                }
            }
            if (!z2) {
                fibVar2.N0 = w;
            }
            fibVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        iz n;
        int size;
        char c;
        View[] viewPages;
        int i;
        c7f[] c7fVarArr;
        xjb xjbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (xjbVar != null) {
            xjbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oy0 oy0Var = oy0.APP_ERROR;
        if (z) {
            vt3 vt3Var = this.i1;
            vt3Var.getClass();
            vt3Var.c(fj6.N0("VideoConvertFail"));
            oy0Var.a();
            ow8 ow8Var = this.f1.c;
            int i2 = -this.Y1;
            this.Y1 = i2;
            nm.F3(i2, ow8Var, null);
            return;
        }
        ilb ilbVar = this.g1;
        if (ilbVar != null && ilbVar.o()) {
            oy0Var.a();
            vo voVar = ilbVar.w;
            int i3 = -this.Y1;
            this.Y1 = i3;
            nm.F3(i3, voVar, null);
            ilbVar.e();
            return;
        }
        fib fibVar = this.O1;
        int i4 = this.c;
        if ((fibVar == null || (!fibVar.g && fibVar.J0 == 0)) && (n = mk7.w1(i4).j0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = mk7.w1(i4).q5();
        y73 y73Var = this.a;
        char c2 = 1;
        if (ilbVar != null && !this.O1.D0) {
            CharSequence text = ilbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((pke[]) spannable.getSpans(0, text.length(), pke.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new v41(this.n, y73Var).Q(2131624361, 36, nm.S2(fj6.M0(2131743997, null), yle.Rc, 0, new mkb(this, (byte) 2), y73Var)).k(true);
                    int i5 = -this.Y1;
                    this.Y1 = i5;
                    nm.F3(i5, ilbVar, null);
                    return;
                }
            }
        }
        fib fibVar2 = this.O1;
        if (!fibVar2.g && fibVar2.J0 == 0) {
            if (this.R != 0) {
                fibVar2.v0 = mk7.w1(i4).n1(this.R);
            }
            hlb hlbVar = this.b1;
            hlbVar.x(3, true);
            xjb xjbVar2 = new xjb(this.b, this.O1.I0, y73Var);
            xjbVar2.N0(this.O1.E0);
            xjbVar2.M0(this.O1.v0);
            xjbVar2.y1 = this.Q;
            xjbVar2.N1 = new dkb(this, (byte) 15);
            xjbVar2.A0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            xjbVar2.J0(size);
            xjbVar2.H0(false);
            CharSequence text2 = ilbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (c7f c7fVar : (c7f[]) ((Spanned) text2).getSpans(0, text2.length(), c7f.class)) {
                    if (c7fVar != null) {
                        try {
                            k2d b2 = mk7.w1(i4).b2(Long.valueOf(Long.parseLong(c7fVar.getURL())));
                            if (b2 != null && !faf.D(b2) && faf.p(b2) != null && !arrayList2.contains(b2)) {
                                arrayList2.add(faf.p(b2));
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
                            TLObject g2 = mk7.w1(i4).g2(charSequence);
                            if (g2 instanceof k2d) {
                                k2d k2dVar = (k2d) g2;
                                if (!k2dVar.bot && !faf.D(k2dVar)) {
                                    i = i4;
                                    if (k2dVar.id != 777000 && !faf.B(k2dVar) && !arrayList2.contains(charSequence)) {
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
                    TLObject g22 = mk7.w1(i8).g2(charSequence2);
                    if (g22 instanceof k2d) {
                        k2d k2dVar2 = (k2d) g22;
                        if (!k2dVar2.bot && !faf.D(k2dVar2) && k2dVar2.id != 777000 && !faf.B(k2dVar2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            xjbVar2.L1 = arrayList2;
            xjbVar2.P1 = new dkb(this, (byte) 16);
            xjbVar2.Q1 = new dkb(this, (byte) 17);
            xjbVar2.M1 = new ikb(this, (byte) 11);
            this.u0 = xjbVar2;
            fib fibVar3 = this.O1;
            if (fibVar3.K) {
                if (hlbVar != null && !fibVar3.f0 && this.j0 != 2) {
                    fibVar3.e0 = hlbVar.getCurrentPosition();
                    ubf dkbVar = new dkb(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = hlbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    hlbVar.g(dkbVar, viewArr);
                }
                xjb xjbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                bkb bkbVar = new bkb(this, (byte) 28);
                if (bitmap != null) {
                    xjbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                xjbVar3.U1 = bitmapDrawable;
                xjbVar3.V1 = bkbVar;
                os1 os1Var = xjbVar3.k1;
                if (os1Var != null) {
                    for (View view3 : os1Var.getViewPages()) {
                        if (view3 instanceof sjb) {
                            sjb sjbVar = (sjb) view3;
                            sjbVar.h(false);
                            sjbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new lkb(this, (byte) 0));
            this.u0.show();
            return;
        }
        fibVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(nlb nlbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (nlbVar != null) {
            this.J = nlbVar;
            this.N = nlbVar.a;
            rectF.set(nlbVar.c);
            this.K = nlbVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = nm.q;
            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
            this.K = nm.M(8.0f);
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
                    wo2 wo2Var = new wo2(new ColorDrawable(-14540254), mutate);
                    int M = nm.M(64.0f);
                    int M2 = nm.M(64.0f);
                    wo2Var.e = M;
                    wo2Var.f = M2;
                    this.E0.setCameraThumb(wo2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = yle.F5;
                        alertDialog$Builder.l(2131624137, 72, yle.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746840, null));
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = X2;
                        alertDialog$Builder.j(fj6.M0(2131746832, null), new ikb(this, (byte) 5));
                        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
                        zeVar.show();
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
                    CameraController.getInstance().initCamera(new bkb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = sz4.a().c;
        nkb nkbVar = this.D2;
        if (!arrayList.contains(nkbVar)) {
            arrayList.add(nkbVar);
        }
        int i = this.c;
        ex7.f(i).a(this, ex7.H5);
        ex7.f(i).a(this, ex7.e3);
    }

    public final void b0(Runnable runnable) {
        xkb xkbVar = this.F0;
        if (xkbVar != null && xkbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new bfb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 8));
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
        klb klbVar = this.r;
        float f = klbVar.a;
        float f2 = klbVar.b;
        klbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new jz1(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(i63.h);
        this.n2.addListener(new ukb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new vkb(this, (byte) 1)).setListener(new yx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(i63.h).start();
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
        lu3 lu3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            kz4 kz4Var = this.Q0;
            if (kz4Var == null) {
                if (z) {
                    s(false);
                }
                kz4Var = this.Q0;
                if (kz4Var == null) {
                    return;
                }
            }
            if (kz4Var.b0) {
                this.u2 = new ekb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            sza szaVar = this.s2;
            if (szaVar != null) {
                szaVar.d();
                this.s2 = null;
            }
            kz4 kz4Var2 = this.Q0;
            if (kz4Var2 == null) {
                if (z) {
                    s(false);
                }
                kz4Var2 = this.Q0;
                if (kz4Var2 == null) {
                    return;
                }
            }
            kz4Var2.O = false;
            if (z && (lu3Var = this.R0) != null) {
                lu3Var.a(false);
            }
            int i2 = 4;
            klb klbVar = this.r;
            if (klbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                klbVar.setImportantForAccessibility(i);
            }
            kz4 kz4Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            kz4Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            qlb qlbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (qlbVar.getHeight() - this.Q0.h()) + (nm.n * 2.5f);
            }
            qlbVar.getHeight();
            kz4 kz4Var4 = this.Q0;
            kz4Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                sza szaVar2 = new sza(kz4Var4, sza.p, height);
                this.s2 = szaVar2;
                szaVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new m32(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new jkb(this, (byte) 0));
                this.r2.addListener(new ukb(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(i63.h);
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
            ug4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        klb klbVar = this.r;
        if (z) {
            this.T.d();
            ex7.e().k(ex7.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new jkb(this, (byte) 5));
            this.I.addListener(new gp4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(i63.h);
            } else if (f <= 0.0f && klbVar.a >= nm.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(i63.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(i63.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new qc4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        klbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        sre sreVar = this.I0;
        sreVar.clearAnimation();
        xkb xkbVar = this.F0;
        if ((xkbVar != null && xkbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(sreVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    sreVar.setContentDescription(fj6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            sreVar.setContentDescription(fj6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                sreVar.setContentDescription(fj6.M0(2131754909, null));
                i = 2131231766;
            }
            sreVar.setContentDescription(fj6.M0(2131754910, null));
            i = 2131231765;
        }
        if (sreVar.n != i) {
            sreVar.n = i;
            ValueAnimator valueAnimator = sreVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                sreVar.r = null;
            }
            sreVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(sreVar, z, true);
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
            an5 an5Var = this.p1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            an5 an5Var2 = this.q1;
            if (an5Var2 != null) {
                an5Var2.f(true);
            }
            an5 an5Var3 = this.o1;
            if (an5Var3 != null) {
                an5Var3.f(true);
            }
            an5 an5Var4 = this.a1;
            if (an5Var4 != null) {
                an5Var4.f(true);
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
        if (z && (zm2Var = this.M0) != null && zm2Var.e) {
            zm2Var.a(false, z2);
        }
        m0(z2);
        pkb pkbVar = this.U0;
        wm5 wm5Var = this.Y0;
        wm5 wm5Var2 = this.X0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wm5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = nm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(wm5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(wm5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = nm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(wm5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(pkbVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = nm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(pkbVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(i63.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        wm5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = nm.M(16.0f);
        }
        wm5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        wm5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = nm.M(16.0f);
        }
        wm5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        pkbVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = nm.M(16.0f);
        }
        pkbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        ic9 ic9Var = this.j1;
        if (ic9Var == null) {
            ic9 ic9Var2 = new ic9(2131624107, nm.M(28.0f), nm.M(28.0f), true, null);
            this.j1 = ic9Var2;
            ic9Var2.J *= 1.5f;
            ic9Var = ic9Var2;
        }
        this.k1.setAnimation(ic9Var);
        ic9 ic9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            ic9Var3.J(i, false, false);
        } else if (z) {
            if (ic9Var3.e0 > 20) {
                ic9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = ic9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                ic9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        fib fibVar;
        Runnable runnable2;
        hlb hlbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        cj8 cj8Var = this.F1;
        if (cj8Var != null && (fibVar = this.O1) != null) {
            fibVar.j |= cj8Var.a();
            fib fibVar2 = this.O1;
            cj8 cj8Var2 = this.F1;
            File file = fibVar2.Z0;
            if (file != null) {
                file.delete();
                fibVar2.Z0 = null;
            }
            dw6 savedFilterState = cj8Var2.getSavedFilterState();
            fibVar2.a1 = savedFilterState;
            if (!fibVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = cj8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = fibVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, fibVar2.k0 / 2.0f, fibVar2.l0 / 2.0f);
                        matrix.postRotate(-fibVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        fibVar2.n0.preScale(fibVar2.k0 / createBitmap.getWidth(), fibVar2.l0 / createBitmap.getHeight());
                        fibVar2.k0 = createBitmap.getWidth();
                        fibVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = fibVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            fibVar2.Z0.delete();
                        }
                        String k = fib.k(fibVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = fibVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        fibVar2.Z0 = fib.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(fibVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new pj7(fibVar2, createBitmap, z, runnable2, (byte) 17));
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
                fib fibVar3 = this.O1;
                if (!fibVar3.K && (hlbVar = this.b1) != null) {
                    hlbVar.set(fibVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new gq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            flb flbVar = this.l0;
            if (flbVar.getMeasuredWidth() > 0 && flbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, flbVar.getMeasuredWidth() / 2.0f, flbVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(flbVar.getMeasuredWidth() / flbVar.getMeasuredHeight(), flbVar.getMeasuredHeight() / flbVar.getMeasuredWidth(), flbVar.getMeasuredWidth() / 2.0f, flbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / flbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / flbVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(flbVar.getMeasuredWidth() / this.O1.i0, flbVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(iz izVar, boolean z) {
        if (this.E2) {
            return;
        }
        kb6 kb6Var = new kb6(izVar.b(), this.c, null, this.b, new ykb(this, (byte) 0));
        kb6Var.R1 = A();
        kb6Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        kb6Var.show();
    }

    public final void i() {
        ag8 ag8Var;
        if (this.N) {
            flb flbVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(flbVar.getLeft(), flbVar.getTop(), flbVar.getMeasuredWidth(), flbVar.getMeasuredHeight());
            klb klbVar = this.r;
            rectF.offset(klbVar.getX(), klbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            nm.Z1(f, rectF2, rectF, rectF3);
            flbVar.setAlpha(this.M);
            flbVar.setTranslationX((rectF3.left - flbVar.getLeft()) - klbVar.getX());
            flbVar.setTranslationY((rectF3.top - flbVar.getTop()) - klbVar.getY());
            nlb nlbVar = this.J;
            if (nlbVar != null && (ag8Var = nlbVar.f) != null) {
                ag8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            flbVar.setScaleX(rectF3.width() / flbVar.getMeasuredWidth());
            flbVar.setScaleY(rectF3.height() / flbVar.getMeasuredHeight());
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
            lhf lhfVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = lhfVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(i63.h).withEndAction(new ekb(this, z, (byte) 2)).start();
                return;
            }
            lhfVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        e5g e5gVar = this.Z0;
        if (e5gVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                nm.r(runnable);
            }
            mkb mkbVar = new mkb(this, (byte) 0);
            this.i2 = mkbVar;
            nm.i3(mkbVar, 2000L);
        } else if (e5gVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            e5gVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                e5gVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(e5gVar, property, f));
            this.j2.addListener(new uqa(this, z, (byte) 3));
            this.j2.start();
            if (z) {
                mkb mkbVar2 = new mkb(this, (byte) 1);
                this.i2 = mkbVar2;
                nm.i3(mkbVar2, 2000L);
            }
        }
    }

    public final void k() {
        fib fibVar;
        boolean z;
        if (this.z1 != null && (fibVar = this.O1) != null && fibVar.u) {
            File file = fibVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                fibVar = this.O1;
                fibVar.W0 = null;
            }
            fibVar.W0 = fib.w(this.c, "webp");
            wkb wkbVar = this.z1;
            fib fibVar2 = this.O1;
            ArrayList arrayList = fibVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = wkbVar.k0(arrayList, false, false, true, z, fibVar2);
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
                ug4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    ug4.g(e3, true);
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
        xjb xjbVar = this.u0;
        if (xjbVar != null) {
            xjbVar.dismiss();
            this.u0 = null;
        }
        xjb xjbVar2 = new xjb(this.b, 86400, this.a);
        xjbVar2.L0();
        xjbVar2.N0(this.C0);
        g8c g8cVar = this.B0;
        g8c g8cVar2 = g8cVar;
        if (g8cVar == null) {
            if (this.R != 0) {
                g8cVar2 = mk7.w1(this.c).n1(this.R);
            } else {
                g8cVar2 = new TLObject();
            }
        }
        xjbVar2.M0(g8cVar2);
        xjbVar2.y1 = this.Q;
        xjbVar2.N1 = new dkb(this, (byte) 19);
        xjbVar2.A0(false);
        xjbVar2.J0(1);
        xjbVar2.H0(false);
        xjbVar2.P1 = new dkb(this, (byte) 20);
        xjbVar2.M1 = new ikb(this, (byte) 12);
        this.u0 = xjbVar2;
        xjbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.l0(int, boolean, boolean):void");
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
        d96 d96Var = this.H;
        if (d96Var != null) {
            d96Var.b(!z);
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
        xkb xkbVar;
        byte b = this.j0;
        zm2 zm2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !zm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        glb glbVar = this.E0;
        boolean i = glbVar.i();
        an2 an2Var = this.K0;
        an2Var.setSelected(i);
        if (zm2Var != null && zm2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !zm2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (xkbVar = this.F0) != null && xkbVar.a && !zm2Var.e && !glbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !zm2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(an2Var, z6, z);
        c0(this.L0, zm2Var.e, z);
        if (glbVar.i()) {
            f = glbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = zm2Var.e;
        an5 an5Var = this.r1;
        if (z9) {
            an5Var.y();
        } else {
            an5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        nm.U3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        nm.U3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = mk7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = mk7.g1().getFloat("frontflash_warmth", 0.9f);
            jp4 jp4Var = this.s;
            jp4Var.o = f;
            jp4Var.n = jp4.f(f);
            jp4Var.g();
            jp4Var.p = mk7.g1().getFloat("frontflash_intensity", 1.0f);
            jp4Var.i();
        }
    }

    public final void n0() {
        sre sreVar = this.L0;
        sreVar.setTranslationX(-0.0f);
        float alpha = (sreVar.getAlpha() * nm.M(46.0f)) + 0.0f;
        tre treVar = this.J0;
        treVar.setTranslationX(-alpha);
        float alpha2 = (treVar.getAlpha() * nm.M(46.0f)) + alpha;
        an2 an2Var = this.K0;
        an2Var.setTranslationX(-alpha2);
        float alpha3 = (an2Var.getAlpha() * nm.M(46.0f)) + alpha2;
        sre sreVar2 = this.I0;
        sreVar2.setTranslationX(-alpha3);
        float alpha4 = sreVar2.getAlpha();
        hp4 hp4Var = this.r0;
        hp4Var.setTranslationX(0.0f);
        float alpha5 = hp4Var.getAlpha();
        float M = (alpha4 * nm.M(46.0f)) + alpha3 + nm.M(8.0f);
        qx qxVar = this.M0.a;
        qxVar.setPadding((int) ((alpha5 * nm.M(46.0f)) + 0.0f + nm.M(8.0f)), 0, (int) M, 0);
        qxVar.invalidate();
    }

    public final void o() {
        xkb xkbVar = this.F0;
        boolean z = false;
        if (xkbVar != null && xkbVar.getTextureView() != null) {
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
                    f += nm.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        ic9 ic9Var = this.l1;
        if (ic9Var != null) {
            int[] iArr = ic9Var.e;
            fib fibVar = this.O1;
            int i2 = 0;
            if (z) {
                if (fibVar != null && fibVar.y0) {
                    i2 = iArr[0];
                }
                ic9Var.L(i2);
                ic9 ic9Var2 = this.l1;
                if (ic9Var2 != null) {
                    ic9Var2.start();
                    return;
                }
                return;
            }
            if (fibVar != null && fibVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            ic9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            xjb xjbVar = this.u0;
            if (xjbVar != null) {
                xjbVar.dismiss();
                this.u0 = null;
            }
            fib fibVar = this.O1;
            long j = 0;
            if (fibVar != null && !fibVar.h) {
                if ((this.w && fibVar.g) || fibVar.b != 0) {
                    fibVar.j = false;
                }
                fibVar.i(false);
            }
            this.O1 = null;
            rbf rbfVar = this.V;
            hlb hlbVar = this.b1;
            if (rbfVar != null && hlbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                yff yffVar = hlbVar.H;
                if (yffVar != null) {
                    yffVar.f0();
                    hlbVar.H.l0();
                    hlbVar.H = null;
                }
                yff yffVar2 = hlbVar.y;
                if (yffVar2 != null) {
                    j = yffVar2.S();
                    hlbVar.y.f0();
                    hlbVar.y.l0();
                    hlbVar.y = null;
                }
                yff yffVar3 = hlbVar.e;
                if (yffVar3 != null) {
                    j = yffVar3.S();
                    hlbVar.e.f0();
                    hlbVar.e.l0();
                    hlbVar.e = null;
                }
                rbfVar.a(Long.valueOf(j), new ekb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (hlbVar != null && !z) {
                hlbVar.set(null);
            }
            e(0.0f, z, new bkb(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            sz4.a().c(this.D2);
            int i = this.c;
            ex7.f(i).n(this, ex7.H5);
            ex7.f(i).n(this, ex7.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        bkb bkbVar = new bkb(this, (byte) 3);
        wkb wkbVar = this.z1;
        fib fibVar = this.O1;
        if (wkbVar != null && fibVar != null) {
            fibVar.f();
            boolean l0 = wkbVar.l0();
            boolean z = wkbVar.s0.getPainting().E;
            Utilities.g.b(new yfa(this, wkbVar, fibVar.i0, fibVar.j0, fibVar, z, l0, bkbVar, (byte) 1));
            return;
        }
        bkbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new xkb(this, activity, mk7.g1().getBoolean("stories_camera", false));
            vf9 vf9Var = this.S0;
            float f = 0.0f;
            if (vf9Var != null) {
                vf9Var.k0 = 0.0f;
                vf9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new ikb(this, (byte) 0));
            tre treVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(treVar, z, true);
            an2 an2Var = this.K0;
            if (!this.F0.a) {
                f = nm.M(46.0f);
            }
            an2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (mk7.g1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                mk7.g1().edit().putInt("storyhint2", mk7.g1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!qv3.g0(this.F0.getContext()) || !mk7.g1().getBoolean("dualcam", qv3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && mk7.g1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            w89 w89Var = this.G0;
            if (w89Var == null) {
                w89Var = new w89(activity, new dkb(this, (byte) 4));
                this.G0 = w89Var;
            }
            w89Var.a(this.F0);
            c4a c4aVar = this.H0;
            if (c4aVar != null) {
                glb glbVar = this.E0;
                Object blurRenderNode = glbVar.getBlurRenderNode();
                c4aVar.J = glbVar;
                c4aVar.K = blurRenderNode;
                c4aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        xkb xkbVar;
        if ((this.T1 || this.U1) && (xkbVar = this.F0) != null && xkbVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        fib fibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (fibVar = this.O1) != null) {
            boolean z = fibVar.K;
            hlb hlbVar = this.b1;
            dw6 dw6Var = null;
            if (!z) {
                if (fibVar.Z0 == null) {
                    q = hlbVar.getPhotoBitmap();
                } else {
                    ikb ikbVar = new ikb(this, (byte) 4);
                    Point point = nm.q;
                    q = fib.q(ikbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                udf textureView = hlbVar.getTextureView();
                int orientation = hlbVar.getOrientation();
                fib fibVar2 = this.O1;
                if (fibVar2 != null) {
                    dw6Var = fibVar2.a1;
                }
                cj8 cj8Var = new cj8(this.b, textureView, bitmap, null, orientation, dw6Var, null, 0, false, false, this.v0, this.a);
                this.F1 = cj8Var;
                this.r.addView(cj8Var);
                aj8 aj8Var = this.G1;
                if (aj8Var != null) {
                    aj8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                hlbVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                si8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                flb flbVar = this.l0;
                if (blurControl != null) {
                    flbVar.addView(blurControl);
                }
                ui8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    flbVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new ckb(this, (byte) 1));
                this.F1.getCancelTextView().setOnClickListener(new ckb(this, (byte) 2));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(nm.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        kz4 kz4Var = this.Q0;
        glb glbVar = this.E0;
        if (kz4Var != null) {
            if (glbVar != null && glbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            kz4 kz4Var2 = this.Q0;
            if (z3 != kz4Var2.T) {
                kz4Var = kz4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (kz4Var != null) {
            v();
        }
        rv6 rv6Var = this.q2;
        boolean z4 = !z;
        if (glbVar != null && glbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        kz4 kz4Var3 = new kz4(this, this.c, this.b, this.a, rv6Var, z, z4, z2);
        this.Q0 = kz4Var3;
        kz4Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(glbVar.i());
        this.Q0.setMaxCount(Math.min(10, vm2.b() - glbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new bkb(this, (byte) 17));
        this.Q0.setOnSelectListener(new mq2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new dp6(this, (byte) 2));
        wb6 wb6Var = this.p2;
        if (wb6Var != null) {
            s32 s32Var = this.Q0.e;
            s32Var.B = wb6Var;
            s32Var.k0();
        }
        this.n.addView(this.Q0, euh.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rlb.t():void");
    }

    public final void u(boolean z) {
        w89 w89Var = this.G0;
        if (w89Var != null) {
            w89Var.f = null;
            Utilities.e.a((t89) w89Var.h);
            this.G0 = null;
            glb glbVar = this.E0;
            if (glbVar != null) {
                glbVar.c.b(null);
            }
        }
        c4a c4aVar = this.H0;
        if (c4aVar != null) {
            c4aVar.J = null;
            c4aVar.K = null;
            c4aVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new bkb(this, (byte) 9));
                return;
            }
            b0(new bkb(this, (byte) 10));
            this.F0.destroy(true, null);
            nm.F2(this.F0);
            glb glbVar2 = this.E0;
            if (glbVar2 != null) {
                glbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        kz4 kz4Var = this.Q0;
        if (kz4Var == null) {
            return;
        }
        this.n.removeView(kz4Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        sza szaVar = this.s2;
        if (szaVar != null) {
            szaVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        cj8 cj8Var = this.F1;
        if (cj8Var == null) {
            return;
        }
        cj8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        flb flbVar = this.l0;
        if (textureView != null) {
            flbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        si8 si8Var = this.I1;
        if (si8Var != null) {
            flbVar.removeView(si8Var);
            this.I1 = null;
        }
        ui8 ui8Var = this.J1;
        if (ui8Var != null) {
            flbVar.removeView(ui8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        wkb wkbVar = this.z1;
        if (wkbVar != null) {
            wkbVar.v0.removeAllViews();
            wkb wkbVar2 = this.z1;
            wd1 wd1Var = wkbVar2.Q1;
            if (wd1Var != null) {
                wd1Var.b.f();
                xd1 xd1Var = wd1Var.c;
                if (xd1Var != null) {
                    xd1Var.b();
                    wd1Var.c = null;
                }
            }
            wkbVar2.s0.h();
            wkbVar2.v0.setVisibility(8);
            wkbVar2.u0.setVisibility(8);
            wkbVar2.i0.postRunnable(new ln6((byte) 14));
            g78 g78Var = wkbVar2.U1;
            if (g78Var != null) {
                g78Var.dismiss();
            }
            qo2 qo2Var = wkbVar2.z1;
            if (qo2Var != null) {
                qo2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            mk9 mk9Var = this.A1;
            flb flbVar = this.l0;
            if (mk9Var != null) {
                flbVar.removeView(mk9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                flbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                flbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                flbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                flbVar.removeView(view4);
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
