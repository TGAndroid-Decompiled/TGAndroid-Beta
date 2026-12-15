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
public final class ulb implements nv7 {
    public static ulb H2;
    public mn2 A0;
    public View A1;
    public final pkb A2;
    public final ilb B0;
    public View B1;
    public boolean B2;
    public zkb C0;
    public rh8 C1;
    public boolean C2;
    public ud1 D0;
    public final ph8 D1;
    public boolean D2;
    public final t86 E;
    public final a3a E0;
    public TextureView E1;
    public elb E2;
    public ValueAnimator F;
    public final v3c F0;
    public hh8 F1;
    public float F2;
    public plb G;
    public final w3c G0;
    public jh8 G1;
    public ValueAnimator G2;
    public float H;
    public final rn2 H0;
    public File H1;
    public final RectF I;
    public final v3c I0;
    public ArrayList I1;
    public float J;
    public final qn2 J0;
    public ArrayList J1;
    public boolean K;
    public final brc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public dib L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public hy4 N0;
    public long N1;
    public long O;
    public ut3 O0;
    public boolean O1;
    public boolean P;
    public final ve9 P0;
    public int P1;
    public final qo Q;
    public final o61 Q0;
    public boolean Q1;
    public Runnable R;
    public final rkb R0;
    public boolean R1;
    public umc S;
    public final mo4 S0;
    public boolean S1;
    public int T;
    public final mo4 T0;
    public boolean T1;
    public int U;
    public final qm5 U0;
    public float U1;
    public int V;
    public final qm5 V0;
    public int V1;
    public boolean W;
    public final qed W0;
    public boolean W1;
    public boolean X;
    public final um5 X0;
    public boolean X1;
    public boolean Y;
    public final jlb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final s83 a;
    public int a0;
    public final s2c a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final sqc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final ev8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final klb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final qkb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final et3 f1;
    public Runnable f2;
    public byte g0;
    public db9 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final gb9 h1;
    public seb h2;
    public final hlb i0;
    public db9 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final n91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final um5 l1;
    public boolean l2;
    public final iib m0;
    public final um5 m1;
    public mb6 m2;
    public final tlb n;
    public final FrameLayout n0;
    public final um5 n1;
    public iu6 n2;
    public final mo4 o0;
    public final um5 o1;
    public ValueAnimator o2;
    public final gba p0;
    public final fv8 p1;
    public mza p2;
    public final vva q0;
    public final rfc q1;
    public Boolean q2;
    public final mlb r;
    public yjb r0;
    public kd1 r1;
    public fkb r2;
    public final oo4 s;
    public final cn0 s0;
    public flb s1;
    public AnimatorSet s2;
    public final v10 t0;
    public glb t1;
    public boolean t2;
    public final pz8 u0;
    public final s2c u1;
    public int u2;
    public boolean v0;
    public final o61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ykb w1;
    public qlb w2;
    public long x;
    public String x0;
    public oj9 x1;
    public boolean x2;
    public llb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public dkb y2;
    public wjb z0;
    public View z1;
    public f33 z2;

    public ulb(Activity activity, int i) {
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
        this.z0 = new wjb();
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
        ukb ukbVar = new ukb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new oy4() {
            @Override
            public final void a(ly4 ly4Var, int[] iArr) {
                ve9 ve9Var = ulb.this.P0;
                if (ve9Var != null) {
                    ve9Var.h();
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
        tlb tlbVar = new tlb(this, activity);
        this.n = tlbVar;
        jkb jkbVar = new jkb(this, (byte) 7);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(tlbVar, jkbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        oo4 oo4Var = new oo4(activity, windowManager, this.n, layoutParams);
        this.s = oo4Var;
        oo4Var.a(new clb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        tlb tlbVar2 = this.n;
        mlb mlbVar = new mlb(this, activity);
        this.r = mlbVar;
        tlbVar2.addView(mlbVar);
        mlb mlbVar2 = this.r;
        hlb hlbVar = new hlb(this, activity);
        this.i0 = hlbVar;
        mlbVar2.addView(hlbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new cn0(this.i0);
        this.t0 = new Object();
        mlb mlbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        mlbVar3.addView(frameLayout);
        mlb mlbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        mlbVar4.addView(frameLayout2);
        mlb mlbVar5 = this.r;
        iib iibVar = new iib((byte) 1, activity, this);
        this.m0 = iibVar;
        mlbVar5.addView(iibVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        mlb mlbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        mlbVar6.addView(frameLayout3);
        e41.a(this.n, new zz((byte) 16));
        ilb ilbVar = new ilb(this, activity, this.s0, this.r, s83Var);
        this.B0 = ilbVar;
        tlb tlbVar3 = this.n;
        Objects.requireNonNull(tlbVar3);
        ilbVar.setCancelGestures(new x8b(tlbVar3, (byte) 20));
        this.B0.setResetState(new dkb(this, (byte) 21));
        this.i0.addView(this.B0, h3f.e(-1, -1, 119));
        this.B0.setOnClickListener(new lkb(this, (byte) 13));
        hlb hlbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        hlbVar2.setBackgroundColor(i2);
        hlb hlbVar3 = this.i0;
        sj sjVar = hsc.a;
        hlbVar3.setOutlineProvider(new fsc(0, bm.M(12.0f)));
        this.i0.setClipToOutline(true);
        dkb dkbVar = new dkb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        f73 f73Var = f73.h;
        view.s = new gn((View) view, 0L, 350L, f73Var);
        view.J = new i38(view, (byte) 20);
        view.y = dkbVar;
        this.D1 = view;
        jlb jlbVar = new jlb(this, activity, this.s0, this.t0);
        this.Y0 = jlbVar;
        jlbVar.setCollageView(this.B0);
        jlb jlbVar2 = this.Y0;
        jlbVar2.w = new dkb(this, (byte) 23);
        jlbVar2.setOnTapListener(new dkb(this, (byte) 24));
        this.Y0.setVisibility(8);
        jlb jlbVar3 = this.Y0;
        jlbVar3.O = new dkb(this, (byte) 25);
        this.i0.addView(jlbVar3, h3f.e(-1, -1, 119));
        this.i0.addView(this.D1, h3f.e(-1, -1, 119));
        tlb tlbVar4 = this.n;
        klb klbVar = new klb(this, activity, tlbVar4, tlbVar4, this.r, s83Var, this.s0);
        this.d1 = klbVar;
        klbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new jja((byte) 21));
        e41.a(this.m0, new dz(this, (byte) 23));
        this.d1.setOnHeightUpdate(new ekb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new ekb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new ekb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new ekb(this, (byte) 7));
        pz8 pz8Var = new pz8((byte) 13, activity, this);
        this.u0 = pz8Var;
        this.r.addView(pz8Var);
        s2c s2cVar = new s2c(activity, this.r, this.i0, s83Var, this.s0);
        this.a1 = s2cVar;
        s2cVar.setOnTimelineClick(new dkb(this, (byte) 17));
        this.a1.setOnHeightChange(new dkb(this, (byte) 18));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, h3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        sqc sqcVar = new sqc(activity);
        this.b1 = sqcVar;
        sqcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, h3f.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, h3f.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, h3f.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        s2c s2cVar2 = new s2c(activity, this.r, this.i0, s83Var, this.s0);
        this.u1 = s2cVar2;
        s2cVar2.Y0 = true;
        s2cVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, h3f.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        qkb qkbVar = new qkb(this, activity, s83Var, this.s0);
        this.e1 = qkbVar;
        qkbVar.setVisibility(8);
        this.m0.addView(this.e1, h3f.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(hi6.M0(2131754874, null));
        mo4 mo4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        mo4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232287);
        mo4 mo4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mo4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(cyb.c0(553648127, 1, -1));
        this.o0.setOnClickListener(new lkb(this, (byte) 2));
        this.j0.addView(this.o0, h3f.e(56, 56, 51));
        this.s.a(this.o0);
        gba gbaVar = new gba(activity, i);
        this.p0 = gbaVar;
        gbaVar.a(false, false);
        this.p0.setOnClickListener(new ky8(this, activity, (byte) 29));
        this.j0.addView(this.p0, h3f.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        vva vvaVar = new vva(activity);
        this.q0 = vvaVar;
        vvaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(bm.o());
        this.q0.l(hi6.M0(2131745995, null), false);
        this.q0.getPaint().setShadowLayer(bm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(bm.M(144.0f));
        this.j0.addView(this.q0, h3f.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, h3f.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ekb ekbVar = new ekb(this, (byte) 8);
        tlb tlbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = ekbVar;
        imageView2.a = i;
        imageView2.b = tlbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(cyb.c0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vh3(imageView2, (byte) 5));
        imageView2.f = new nk2(bm.M(18.0f), bm.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        um5 um5Var = new um5(activity, 1);
        um5Var.o(1.0f, -71.0f);
        um5Var.d = 2000L;
        um5Var.V = false;
        um5Var.I.r(true, false);
        this.l1 = um5Var;
        um5Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.l1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        gb9 gb9Var = this.h1;
        dib dibVar = this.L1;
        if (dibVar != null && dibVar.Y) {
            i3 = 2131231767;
        } else {
            i3 = 2131231758;
        }
        gb9Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(cyb.c0(553648127, 1, -1));
        this.h1.setOnClickListener(new lkb(this, (byte) 3));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        n91 n91Var = new n91(activity);
        this.k1 = n91Var;
        n91Var.setBackground(cyb.c0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new lkb(this, (byte) 4));
        this.k0.addView(this.k1, h3f.r(46, 56, 53));
        this.k0.addView(this.h1, h3f.r(46, 56, 53));
        this.k0.addView(this.f1, h3f.e(46, 56, 53));
        v3c v3cVar = new v3c(activity);
        this.F0 = v3cVar;
        v3cVar.setBackground(cyb.c0(553648127, 1, -1));
        this.F0.setOnClickListener(new lkb(this, (byte) 5));
        this.F0.setOnLongClickListener(new yt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, h3f.e(56, 56, 53));
        w3c w3cVar = new w3c(activity);
        this.G0 = w3cVar;
        w3cVar.setContentDescription(hi6.M0(2131754882, null));
        this.G0.setOnClickListener(new lkb(this, (byte) 6));
        boolean g0 = av3.g0(activity);
        w3c w3cVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        w3cVar2.setVisibility(i4);
        w3c w3cVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        w3cVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, h3f.e(56, 56, 53));
        ?? v3cVar2 = new v3c(activity);
        this.H0 = v3cVar2;
        v3cVar2.setContentDescription(hi6.M0(2131754891, null));
        this.H0.setBackground(cyb.c0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (mn2) mn2.a().get(6);
        }
        this.H0.setOnClickListener(new lkb(this, (byte) 7));
        this.H0.a(new nn2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, h3f.e(56, 56, 53));
        v3c v3cVar3 = new v3c(activity);
        this.I0 = v3cVar3;
        v3cVar3.setContentDescription(hi6.M0(2131754890, null));
        this.I0.setBackground(cyb.c0(553648127, 1, -1));
        this.I0.a(new nn2(new mn2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new lkb(this, (byte) 8));
        this.s.a(this.I0);
        this.j0.addView(this.I0, h3f.e(56, 56, 53));
        qn2 qn2Var = new qn2(activity, this.s);
        this.J0 = qn2Var;
        qn2Var.a.A0(6);
        this.J0.setSelected((mn2) null);
        this.J0.setOnLayoutClick(new ekb(this, (byte) 9));
        this.j0.addView(this.J0, h3f.e(-1, 56, 53));
        um5 um5Var2 = new um5(activity, 1);
        um5Var2.o(1.0f, -20.0f);
        um5Var2.d = 5000L;
        um5Var2.j(true);
        um5Var2.u(hi6.M0(2131744273, null));
        um5Var2.r0 = new gxa((byte) 6);
        this.m1 = um5Var2;
        um5Var2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.m1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        um5 um5Var3 = new um5(activity, 2);
        um5Var3.o(0.0f, 28.0f);
        um5Var3.d = 5000L;
        um5Var3.q(true);
        this.n1 = um5Var3;
        this.j0.addView(um5Var3, h3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        um5 um5Var4 = new um5(activity, 1);
        um5Var4.o(1.0f, -20.0f);
        um5Var4.d = 5000L;
        um5Var4.u(hi6.M0(2131744261, null));
        this.o1 = um5Var4;
        um5Var4.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        this.j0.addView(this.o1, h3f.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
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
        this.j0.addView(this.K0, h3f.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.M();
        ve9 ve9Var = new ve9(activity);
        this.P0 = ve9Var;
        ve9Var.setDelegate(ukbVar);
        ve9 ve9Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        ve9Var2.o0 = -1.0f;
        ve9Var2.p0 = z;
        ve9Var2.invalidate();
        this.l0.addView(this.P0, h3f.e(-1, 100, 87));
        this.s.a(this.P0);
        ve9 ve9Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        ve9Var3.e(true, f2);
        o61 o61Var = new o61(s83Var, activity, true);
        this.Q0 = o61Var;
        o61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(hi6.M0(2131748506, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, h3f.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new lkb(this, (byte) 9));
        um5 um5Var5 = new um5(activity, 3);
        um5Var5.q(true);
        um5Var5.u(hi6.M0(2131744271, null));
        um5Var5.h = bm.M(320.0f);
        um5Var5.d = 5000L;
        um5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = um5Var5;
        this.l0.addView(um5Var5, h3f.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        qed qedVar = new qed(activity);
        this.W0 = qedVar;
        qedVar.N = false;
        qedVar.setAlpha(0.0f);
        this.l0.addView(this.W0, h3f.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new jkb(this, (byte) 8));
        qed qedVar2 = this.W0;
        this.U1 = 0.0f;
        qedVar2.b(false, 0.0f);
        a3a a3aVar = new a3a(activity, i, new dkb(this, (byte) 20));
        this.E0 = a3aVar;
        a3aVar.c = new ekb(this, (byte) 10);
        this.l0.addView(a3aVar, h3f.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        rkb rkbVar = new rkb(this, activity);
        this.R0 = rkbVar;
        rkbVar.setOnSwitchModeListener(new ekb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new ekb(this, (byte) 12));
        this.n0.addView(this.R0, h3f.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(hi6.M0(2131754747, null));
        this.S0.setImageResource(2131232801);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(cyb.c0(553648127, 1, -1));
        this.n0.addView(this.S0, h3f.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new lkb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(hi6.M0(2131748508, null));
        this.T0.setImageResource(2131232802);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(cyb.c0(553648127, 1, -1));
        this.n0.addView(this.T0, h3f.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new lkb(this, (byte) 11));
        qm5 qm5Var = new qm5(activity);
        this.U0 = qm5Var;
        this.n0.addView(qm5Var, h3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        qm5 qm5Var2 = new qm5(activity);
        this.V0 = qm5Var2;
        qm5Var2.a.t(hi6.M0(2131744260, null), false, true);
        qm5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, h3f.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        o61 o61Var2 = new o61(s83Var, activity, true);
        o61Var2.setRoundRadius(24);
        this.v1 = o61Var2;
        o61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(hi6.M0(2131744246, null), false, true);
        this.v1.setOnClickListener(new lkb(this, (byte) 12));
        this.n0.addView(this.v1, h3f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, h3f.e(-1, -1, 119));
        frameLayout5.a(0, 2131231747, hi6.M0(2131754809, null));
        frameLayout5.a(2, 2131232294, hi6.M0(2131754751, null));
        frameLayout5.a(1, 2131232296, hi6.M0(2131754802, null));
        frameLayout5.a(3, 2131231737, hi6.M0(2131751658, null));
        frameLayout5.a(4, 2131232293, hi6.M0(2131754806, null));
        String M0 = hi6.M0(2131745274, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        dv8 dv8Var = new dv8(frameLayout5, activity, M0, true);
        frameLayout5.c = dv8Var;
        dv8Var.setContentDescription(hi6.M0(2131745274, null));
        frameLayout5.addView(frameLayout5.c, h3f.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new ekb(this, (byte) 13));
        this.n0.addView(this.c1, h3f.e(-1, 52, 23));
        rfc rfcVar = new rfc(activity);
        this.q1 = rfcVar;
        rfcVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, h3f.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        fv8 fv8Var = new fv8(activity, i, s83Var);
        this.p1 = fv8Var;
        this.i0.addView(fv8Var, h3f.e(-1, -1, 119));
        m0(false);
    }

    public static ulb D(Activity activity, int i) {
        ulb ulbVar = H2;
        if (ulbVar != null && (ulbVar.b != activity || ulbVar.c != i)) {
            ulbVar.p(false);
            ulbVar = null;
            H2 = null;
        }
        if (ulbVar == null) {
            ulb ulbVar2 = new ulb(activity, i);
            H2 = ulbVar2;
            return ulbVar2;
        }
        return ulbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = o40.e(context, 2131232799);
        int M = bm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new dlb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        ulb ulbVar = H2;
        if (ulbVar != null) {
            ulbVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        dib dibVar = this.L1;
        if (dibVar != null) {
            return dibVar.r();
        }
        return 1;
    }

    public final String B() {
        zkb zkbVar = this.C0;
        if (zkbVar != null && zkbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final ut3 C() {
        if (this.O0 == null) {
            ut3 ut3Var = new ut3(this.b);
            this.O0 = ut3Var;
            this.l0.addView(ut3Var, h3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        zkb zkbVar = this.C0;
        if (zkbVar != null && zkbVar.getCameraSession() != null) {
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
            db9 db9Var = new db9(2131624238, bm.M(28.0f), bm.M(28.0f), true, null);
            this.i1 = db9Var;
            db9Var.h = true;
            dib dibVar = this.L1;
            if (dibVar != null && dibVar.y0) {
                db9Var.I(35);
                this.i1.L(36);
            } else {
                db9Var.L(0);
                this.i1.I(0);
            }
            this.i1.a0 = true;
            int u0 = cyb.u0(cyb.D9, this.a);
            this.i1.M(u0, "Sunny");
            this.i1.M(u0, "Path 6");
            this.i1.M(u0, "Path");
            this.i1.M(u0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(cyb.c0(553648127, 1, -1));
            this.j1.setOnClickListener(new lkb(this, (byte) 14));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, h3f.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ykb ykbVar = this.w1;
        if (ykbVar == null) {
            return;
        }
        this.w2 = null;
        ykbVar.getTopLayout().setAlpha(0.0f);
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
        hy4 hy4Var;
        if (!this.X && (hy4Var = this.N0) != null) {
            if (hy4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            seb sebVar = this.h2;
            if (sebVar != null) {
                bm.r(sebVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new seb(this, runnable, (byte) 26);
            jlb jlbVar = this.Y0;
            jlbVar.setAlpha(0.0f);
            jlbVar.setVisibility(0);
            jlbVar.n(this.L1, this.h2, j);
            jlbVar.q(this.L1, false);
            bm.g3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.L():boolean");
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
        ve9 ve9Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            ve9Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        klb klbVar = this.d1;
        iib iibVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            iibVar.setVisibility(i8);
            klbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        sqc sqcVar = this.b1;
        jlb jlbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            iibVar.setVisibility(i5);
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
            jlbVar.setVisibility(i6);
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
            rfc rfcVar = this.q1;
            rfcVar.setAlpha(0.0f);
            rfcVar.setVisibility(8);
            sqcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        ph8 ph8Var = this.D1;
        if (i2 == 1) {
            dib dibVar = this.L1;
            if (dibVar == null || !dibVar.n) {
                t();
                G();
            }
            if (ph8Var != null) {
                ph8Var.setAllowTouch(false);
            }
            jlbVar.x(2, false);
            jlbVar.x(3, false);
            jlbVar.x(4, false);
            jlbVar.x(5, false);
            jlbVar.x(7, false);
            dib dibVar2 = this.L1;
            j = 0;
            if (dibVar2 != null && dibVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            sqcVar.setVisibility(i4);
            iibVar.setAlpha(1.0f);
            iibVar.setTranslationY(0.0f);
            dib dibVar3 = this.L1;
            if (dibVar3 == null || dibVar3.J0 == 0) {
                i9 = 0;
            }
            klbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            ut3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            xf3 xf3Var = C.h;
            if (xf3Var != null) {
                bm.r(xf3Var);
            }
            xf3 xf3Var2 = new xf3(C, (byte) 18);
            C.h = xf3Var2;
            bm.g3(xf3Var2, 3500L);
            ve9Var.h();
        }
        this.W1 = false;
        if (ph8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            ph8Var.setAllowTouch(z2);
        }
        if (klbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            klbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            py6.d0(i10).D(0);
            py6.d0(i10).Y0(false, true, false, 0);
            py6.d0(i10).Y0(false, true, false, 2);
            bgb O1 = lj7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            lj7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            hlb hlbVar = this.i0;
            hlbVar.setAlpha(1.0f);
            hlbVar.setTranslationX(0.0f);
            hlbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        dkb dkbVar = this.y2;
        if (dkbVar != null) {
            dkbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        dib dibVar = this.L1;
        if (dibVar != null) {
            if (dibVar.n) {
                t();
                G();
                r();
            } else if (dibVar.u) {
                if (dibVar.K) {
                    this.Y0.t(dibVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        mj9 mj9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new dkb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        klb klbVar = this.d1;
        if (klbVar != null) {
            klbVar.f.v();
        }
        ve9 ve9Var = this.P0;
        if (ve9Var != null) {
            ve9Var.h();
        }
        fv8 fv8Var = this.p1;
        if (fv8Var != null) {
            bgb O1 = lj7.s1(fv8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(dlc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            fv8Var.b = O1.b.m() + i + 1;
            fv8Var.c.invalidate();
        }
        ykb ykbVar = this.w1;
        if (ykbVar != null && (mj9Var = ykbVar.p0.d) != null) {
            mj9Var.postRunnable(mj9Var.x);
        }
        jlb jlbVar = this.Y0;
        if (jlbVar != null) {
            jlbVar.x(0, false);
        }
        zt3 zt3Var = lj7.s1(this.c).O1().w;
        if (!zt3Var.c && !zt3Var.d) {
            zt3Var.d = true;
            vt3 vt3Var = new vt3(zt3Var, (byte) 1);
            zl7 a0 = zl7.a0(zt3Var.a);
            a0.a.b(new pg7((Object) a0, false, (Object) vt3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        ykb ykbVar;
        flb flbVar;
        glb glbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ykb ykbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (ykbVar2 = this.w1) != null) {
            ykbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ykbVar = this.w1) != null) {
            ykbVar.E0.setLayerType(0, null);
        }
        ph8 ph8Var = this.D1;
        if (ph8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            ph8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            flb flbVar2 = this.s1;
            if (flbVar2 != null) {
                flbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (flbVar = this.s1) != null) {
            flbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            flb flbVar3 = this.s1;
            flbVar3.y = null;
            d63 d63Var = flbVar3.f;
            d63Var.M = null;
            d63Var.d = null;
            d63Var.K = false;
            flbVar3.d.setVisibility(8);
            flbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            glb glbVar2 = this.t1;
            if (glbVar2 != null) {
                glbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (glbVar = this.t1) != null) {
            glbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            glb glbVar3 = this.t1;
            glbVar3.b = null;
            d63 d63Var2 = glbVar3.h;
            d63Var2.M = null;
            d63Var2.d = null;
            d63Var2.K = false;
            glbVar3.e.setVisibility(8);
            glbVar3.setVisibility(8);
        }
    }

    public final void R(olb olbVar) {
        uy n;
        tlb tlbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (lj7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tlbVar = this.n) != null && tlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, tlbVar, layoutParams);
            windowManager.addView(tlbVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = lj7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (olbVar != null) {
            this.G = olbVar;
            this.K = olbVar.a;
            rectF.set(olbVar.c);
            this.H = olbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        e(1.0f, true, new dkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(nlb nlbVar, dib dibVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (lj7.s1(i2).x2()) {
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
        this.L1 = dibVar;
        this.P1 = dibVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (nlbVar != null) {
            this.G = nlbVar;
            this.K = nlbVar.a;
            rectF.set(nlbVar.c);
            this.H = nlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        dib dibVar2 = this.L1;
        if (dibVar2 != null) {
            this.d1.setText(dibVar2.C0);
        }
        K(new dkb(this, (byte) 2), j);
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
        s06 s06Var;
        jlb jlbVar = this.Y0;
        if (jlbVar != null) {
            jlbVar.x(4, true);
        }
        klb klbVar = this.d1;
        if (klbVar != null && (s06Var = klbVar.V0) != null) {
            s06Var.v();
            klbVar.V0 = null;
        }
        rt8 rt8Var = new rt8((e) new alb(this, (byte) 1), 14, false);
        rt8Var.setOnDismissListener(new nkb(this, (byte) 1));
        rt8Var.show();
    }

    public final void U(nlb nlbVar, dib dibVar) {
        int i;
        boolean z;
        int i2;
        uy n;
        tlb tlbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (lj7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (tlbVar = this.n) != null && tlbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            bm.v3(windowManager, tlbVar, layoutParams);
            windowManager.addView(tlbVar, layoutParams);
            g0();
        }
        this.L1 = dibVar;
        akb.a(i3, dibVar);
        dib dibVar2 = this.L1;
        if (dibVar2 != null && dibVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (dibVar2 != null && dibVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = lj7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (nlbVar != null) {
            this.G = nlbVar;
            this.K = nlbVar.a;
            rectF.set(nlbVar.c);
            this.H = nlbVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = bm.q;
            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
            this.H = bm.M(8.0f);
        }
        mlb mlbVar = this.r;
        mlbVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        mlbVar.setTranslationX(0.0f);
        mlbVar.setTranslationY(0.0f);
        mlbVar.b(0.0f);
        mlbVar.setScaleX(1.0f);
        mlbVar.setScaleY(1.0f);
        this.L = 0.0f;
        bm.h2(this.b);
        dib dibVar3 = this.L1;
        if (dibVar3 != null) {
            this.d1.setText(dibVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new dkb(this, (byte) 26));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        oj9 oj9Var = this.x1;
        if (oj9Var != null) {
            oj9Var.bringToFront();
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
        rfc rfcVar = this.q1;
        if (rfcVar != null) {
            rfcVar.bringToFront();
        }
        ph8 ph8Var = this.D1;
        if (ph8Var != null) {
            ph8Var.bringToFront();
        }
        hh8 hh8Var = this.F1;
        if (hh8Var != null) {
            hh8Var.bringToFront();
        }
        jh8 jh8Var = this.G1;
        if (jh8Var != null) {
            jh8Var.bringToFront();
        }
        fv8 fv8Var = this.p1;
        if (fv8Var != null) {
            fv8Var.bringToFront();
        }
        kd1 kd1Var = this.r1;
        if (kd1Var != null) {
            kd1Var.bringToFront();
        }
    }

    public final void W(dib dibVar, boolean z) {
        File file;
        View view;
        float f;
        dib dibVar2;
        boolean z2;
        int i;
        if (dibVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = dibVar.O0;
            } else {
                file = dibVar.N0;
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
            toc textureView = this.Y0.getTextureView();
            if (dibVar.K && !dibVar.u && textureView != null) {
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
            File file2 = dibVar.Q0;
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
                    bg4.g(e, true);
                }
            }
            File file3 = dibVar.P0;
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
                    bg4.g(e2, true);
                }
            }
            ykb ykbVar = this.w1;
            if (ykbVar != null && ykbVar.s0 != null) {
                canvas.save();
                canvas.scale(f, f);
                ykb ykbVar2 = this.w1;
                ykbVar2.j0 = true;
                m58 m58Var = ykbVar2.s0;
                m58Var.a = true;
                m58Var.draw(canvas);
                ykb ykbVar3 = this.w1;
                ykbVar3.s0.a = false;
                ykbVar3.j0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = dib.w(this.c, "jpg");
            if (z) {
                dibVar2 = dibVar;
                z2 = z;
                Utilities.g.b(new ih7(this, createBitmap, z2, w, dibVar2, (byte) 22));
            } else {
                dibVar2 = dibVar;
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
                    bg4.g(e3, true);
                }
            }
            if (!z2) {
                dibVar2.N0 = w;
            }
            dibVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        uy n;
        int size;
        char c;
        View[] viewPages;
        nic[] nicVarArr;
        yjb yjbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (yjbVar != null) {
            yjbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        gy0 gy0Var = gy0.APP_ERROR;
        if (z) {
            et3 et3Var = this.f1;
            et3Var.getClass();
            et3Var.c(hi6.N0("VideoConvertFail"));
            gy0Var.a();
            dv8 dv8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            bm.D3(i, dv8Var, null);
            return;
        }
        klb klbVar = this.d1;
        if (klbVar != null && klbVar.o()) {
            gy0Var.a();
            jo joVar = klbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            bm.D3(i2, joVar, null);
            klbVar.e();
            return;
        }
        dib dibVar = this.L1;
        int i3 = this.c;
        if ((dibVar == null || (!dibVar.g && dibVar.J0 == 0)) && (n = lj7.s1(i3).g0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = lj7.s1(i3).m5();
        s83 s83Var = this.a;
        char c2 = 1;
        if (klbVar != null && !this.L1.D0) {
            CharSequence text = klbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((wwb[]) spannable.getSpans(0, text.length(), wwb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new m41(this.n, s83Var).Q(2131624344, 36, bm.Q2(hi6.M0(2131744138, null), cyb.Rc, 0, new okb(this, (byte) 1), s83Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    bm.D3(i4, klbVar, null);
                    return;
                }
            }
        }
        dib dibVar2 = this.L1;
        if (!dibVar2.g && dibVar2.J0 == 0) {
            if (this.O != 0) {
                dibVar2.v0 = lj7.s1(i3).j1(this.O);
            }
            jlb jlbVar = this.Y0;
            jlbVar.x(3, true);
            yjb yjbVar2 = new yjb(this.b, this.L1.I0, s83Var);
            yjbVar2.M0(this.L1.E0);
            yjbVar2.L0(this.L1.v0);
            yjbVar2.v1 = this.N;
            yjbVar2.K1 = new ekb(this, (byte) 15);
            yjbVar2.z0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            yjbVar2.I0(size);
            yjbVar2.G0(false);
            CharSequence text2 = klbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (nic nicVar : (nic[]) ((Spanned) text2).getSpans(0, text2.length(), nic.class)) {
                    if (nicVar != null) {
                        try {
                            TLRPC.User X1 = lj7.s1(i3).X1(Long.valueOf(Long.parseLong(nicVar.getURL())));
                            if (X1 != null && !rlc.D(X1) && rlc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(rlc.p(X1));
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
                            TLObject c22 = lj7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !rlc.D(user) && user.id != 777000 && !rlc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = lj7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !rlc.D(user2) && user2.id != 777000 && !rlc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            yjbVar2.I1 = arrayList2;
            yjbVar2.M1 = new ekb(this, (byte) 16);
            yjbVar2.N1 = new ekb(this, (byte) 17);
            yjbVar2.J1 = new jkb(this, (byte) 11);
            this.r0 = yjbVar2;
            dib dibVar3 = this.L1;
            if (dibVar3.K) {
                if (jlbVar != null && !dibVar3.f0 && this.g0 != 2) {
                    dibVar3.e0 = jlbVar.getCurrentPosition();
                    xmc ekbVar = new ekb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = jlbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    jlbVar.g(ekbVar, viewArr);
                }
                yjb yjbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                dkb dkbVar = new dkb(this, (byte) 27);
                if (bitmap != null) {
                    yjbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                yjbVar3.R1 = bitmapDrawable;
                yjbVar3.S1 = dkbVar;
                rs1 rs1Var = yjbVar3.h1;
                if (rs1Var != null) {
                    for (View view3 : rs1Var.getViewPages()) {
                        if (view3 instanceof sjb) {
                            sjb sjbVar = (sjb) view3;
                            sjbVar.h(false);
                            sjbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new nkb(this, (byte) 0));
            this.r0.show();
            return;
        }
        dibVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(plb plbVar) {
        int i = 0;
        RectF rectF = this.I;
        if (plbVar != null) {
            this.G = plbVar;
            this.K = plbVar.a;
            rectF.set(plbVar.c);
            this.H = plbVar.b;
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
                        int i = cyb.F5;
                        alertDialog$Builder.l(2131624120, 72, cyb.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = bm.V2(hi6.M0(2131746950, null));
                        de deVar = alertDialog$Builder.a;
                        deVar.U = V2;
                        alertDialog$Builder.j(hi6.M0(2131746942, null), new jkb(this, (byte) 5));
                        alertDialog$Builder.g(hi6.M0(2131751731, null), null);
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
                    CameraController.getInstance().initCamera(new dkb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = py4.a().c;
        pkb pkbVar = this.A2;
        if (!arrayList.contains(pkbVar)) {
            arrayList.add(pkbVar);
        }
        int i = this.c;
        rv7.f(i).a(this, rv7.D5);
        rv7.f(i).a(this, rv7.e3);
    }

    public final void b0(Runnable runnable) {
        zkb zkbVar = this.C0;
        if (zkbVar != null && zkbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new jza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 27));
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
        mlb mlbVar = this.r;
        float f = mlbVar.a;
        float f2 = mlbVar.b;
        mlbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new nz1(this, f, f2, (byte) 8));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(f73.h);
        this.k2.addListener(new wkb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new xkb(this, (byte) 1)).setListener(new nx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(f73.h).start();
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
        ut3 ut3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            hy4 hy4Var = this.N0;
            if (hy4Var == null) {
                if (z) {
                    s(false);
                }
                hy4Var = this.N0;
                if (hy4Var == null) {
                    return;
                }
            }
            if (hy4Var.V) {
                this.r2 = new fkb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            mza mzaVar = this.p2;
            if (mzaVar != null) {
                mzaVar.d();
                this.p2 = null;
            }
            hy4 hy4Var2 = this.N0;
            if (hy4Var2 == null) {
                if (z) {
                    s(false);
                }
                hy4Var2 = this.N0;
                if (hy4Var2 == null) {
                    return;
                }
            }
            hy4Var2.L = false;
            if (z && (ut3Var = this.O0) != null) {
                ut3Var.a(false);
            }
            int i2 = 4;
            mlb mlbVar = this.r;
            if (mlbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                mlbVar.setImportantForAccessibility(i);
            }
            hy4 hy4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            hy4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            tlb tlbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (tlbVar.getHeight() - this.N0.h()) + (bm.n * 2.5f);
            }
            tlbVar.getHeight();
            hy4 hy4Var4 = this.N0;
            hy4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                mza mzaVar2 = new mza(hy4Var4, mza.p, height);
                this.p2 = mzaVar2;
                mzaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new s32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new kkb(this, (byte) 0));
                this.o2.addListener(new wkb(this, (byte) 1));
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
            bg4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        mlb mlbVar = this.r;
        if (z) {
            this.Q.d();
            rv7.e().k(rv7.l1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new kkb(this, (byte) 5));
            this.F.addListener(new lo4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(f73.h);
            } else if (f <= 0.0f && mlbVar.a >= bm.M(20.0f)) {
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
                this.F.setInterpolator(new ub4((byte) 1));
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        mlbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        v3c v3cVar = this.F0;
        v3cVar.clearAnimation();
        zkb zkbVar = this.C0;
        if ((zkbVar != null && zkbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(v3cVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    v3cVar.setContentDescription(hi6.M0(2131754911, null));
                    i = 2131231759;
                }
            } else {
                str.equals("off");
            }
            v3cVar.setContentDescription(hi6.M0(2131754910, null));
            i = 2131231760;
        } else {
            if (str.equals("on")) {
                v3cVar.setContentDescription(hi6.M0(2131754909, null));
                i = 2131231761;
            }
            v3cVar.setContentDescription(hi6.M0(2131754910, null));
            i = 2131231760;
        }
        if (v3cVar.n != i) {
            v3cVar.n = i;
            ValueAnimator valueAnimator = v3cVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                v3cVar.r = null;
            }
            v3cVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(v3cVar, z, true);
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
            um5 um5Var = this.m1;
            if (um5Var != null) {
                um5Var.f(true);
            }
            um5 um5Var2 = this.n1;
            if (um5Var2 != null) {
                um5Var2.f(true);
            }
            um5 um5Var3 = this.l1;
            if (um5Var3 != null) {
                um5Var3.f(true);
            }
            um5 um5Var4 = this.X0;
            if (um5Var4 != null) {
                um5Var4.f(true);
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
        rkb rkbVar = this.R0;
        qm5 qm5Var = this.V0;
        qm5 qm5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(qm5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(qm5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(qm5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(qm5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(rkbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = bm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(rkbVar, property2, f5));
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
        qm5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = bm.M(16.0f);
        }
        qm5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        qm5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(16.0f);
        }
        qm5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        rkbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = bm.M(16.0f);
        }
        rkbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        db9 db9Var = this.g1;
        if (db9Var == null) {
            db9 db9Var2 = new db9(2131624090, bm.M(28.0f), bm.M(28.0f), true, null);
            this.g1 = db9Var2;
            db9Var2.G *= 1.5f;
            db9Var = db9Var2;
        }
        this.h1.setAnimation(db9Var);
        db9 db9Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            db9Var3.J(i, false, false);
        } else if (z) {
            if (db9Var3.b0 > 20) {
                db9Var3.J(0, false, false);
            }
            this.g1.L(20);
            this.g1.start();
        } else {
            int i2 = db9Var3.b0;
            if (i2 != 0 && i2 < 43) {
                db9Var3.L(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        dib dibVar;
        Runnable runnable2;
        jlb jlbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        rh8 rh8Var = this.C1;
        if (rh8Var != null && (dibVar = this.L1) != null) {
            dibVar.j |= rh8Var.a();
            dib dibVar2 = this.L1;
            rh8 rh8Var2 = this.C1;
            File file = dibVar2.Z0;
            if (file != null) {
                file.delete();
                dibVar2.Z0 = null;
            }
            vu6 savedFilterState = rh8Var2.getSavedFilterState();
            dibVar2.a1 = savedFilterState;
            if (!dibVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = rh8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = dibVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, dibVar2.k0 / 2.0f, dibVar2.l0 / 2.0f);
                        matrix.postRotate(-dibVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        dibVar2.n0.preScale(dibVar2.k0 / createBitmap.getWidth(), dibVar2.l0 / createBitmap.getHeight());
                        dibVar2.k0 = createBitmap.getWidth();
                        dibVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = dibVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            dibVar2.Z0.delete();
                        }
                        String k = dib.k(dibVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = dibVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        dibVar2.Z0 = dib.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(dibVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new ni7(dibVar2, createBitmap, z, runnable2, (byte) 17));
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
                dib dibVar3 = this.L1;
                if (!dibVar3.K && (jlbVar = this.Y0) != null) {
                    jlbVar.set(dibVar3);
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
            hlb hlbVar = this.i0;
            if (hlbVar.getMeasuredWidth() > 0 && hlbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, hlbVar.getMeasuredWidth() / 2.0f, hlbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(hlbVar.getMeasuredWidth() / hlbVar.getMeasuredHeight(), hlbVar.getMeasuredHeight() / hlbVar.getMeasuredWidth(), hlbVar.getMeasuredWidth() / 2.0f, hlbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / hlbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / hlbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(hlbVar.getMeasuredWidth() / this.L1.i0, hlbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(uy uyVar, boolean z) {
        if (this.B2) {
            return;
        }
        bb6 bb6Var = new bb6(uyVar.b(), this.c, null, this.b, new alb(this, (byte) 0));
        bb6Var.O1 = A();
        bb6Var.setOnDismissListener(new tx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        bb6Var.show();
    }

    public final void i() {
        ke8 ke8Var;
        if (this.K) {
            hlb hlbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(hlbVar.getLeft(), hlbVar.getTop(), hlbVar.getMeasuredWidth(), hlbVar.getMeasuredHeight());
            mlb mlbVar = this.r;
            rectF.offset(mlbVar.getX(), mlbVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            bm.Y1(f, rectF2, rectF, rectF3);
            hlbVar.setAlpha(this.J);
            hlbVar.setTranslationX((rectF3.left - hlbVar.getLeft()) - mlbVar.getX());
            hlbVar.setTranslationY((rectF3.top - hlbVar.getTop()) - mlbVar.getY());
            plb plbVar = this.G;
            if (plbVar != null && (ke8Var = plbVar.f) != null) {
                ke8Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            hlbVar.setScaleX(rectF3.width() / hlbVar.getMeasuredWidth());
            hlbVar.setScaleY(rectF3.height() / hlbVar.getMeasuredHeight());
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
            brc brcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = brcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(f73.h).withEndAction(new fkb(this, z, (byte) 2)).start();
                return;
            }
            brcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        qed qedVar = this.W0;
        if (qedVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                bm.r(runnable);
            }
            dkb dkbVar = new dkb(this, (byte) 29);
            this.f2 = dkbVar;
            bm.g3(dkbVar, 2000L);
        } else if (qedVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            qedVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                qedVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(qedVar, property, f));
            this.g2.addListener(new haa((byte) 5, this, z));
            this.g2.start();
            if (z) {
                okb okbVar = new okb(this, (byte) 0);
                this.f2 = okbVar;
                bm.g3(okbVar, 2000L);
            }
        }
    }

    public final void k() {
        dib dibVar;
        boolean z;
        if (this.w1 != null && (dibVar = this.L1) != null && dibVar.u) {
            File file = dibVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                dibVar = this.L1;
                dibVar.W0 = null;
            }
            dibVar.W0 = dib.w(this.c, "webp");
            ykb ykbVar = this.w1;
            dib dibVar2 = this.L1;
            ArrayList arrayList = dibVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = ykbVar.k0(arrayList, false, false, true, z, dibVar2);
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
                bg4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    bg4.g(e3, true);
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
        yjb yjbVar = this.r0;
        if (yjbVar != null) {
            yjbVar.dismiss();
            this.r0 = null;
        }
        yjb yjbVar2 = new yjb(this.b, 86400, this.a);
        yjbVar2.K0();
        yjbVar2.M0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = lj7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        yjbVar2.L0(inputPeer);
        yjbVar2.v1 = this.N;
        yjbVar2.K1 = new ekb(this, (byte) 19);
        yjbVar2.z0(false);
        yjbVar2.I0(1);
        yjbVar2.G0(false);
        yjbVar2.M1 = new ekb(this, (byte) 20);
        yjbVar2.J1 = new jkb(this, (byte) 12);
        this.r0 = yjbVar2;
        yjbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.l0(int, boolean, boolean):void");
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
        t86 t86Var = this.E;
        if (t86Var != null) {
            t86Var.b(!z);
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
        zkb zkbVar;
        byte b = this.g0;
        qn2 qn2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !qn2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        ilb ilbVar = this.B0;
        boolean i = ilbVar.i();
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
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (zkbVar = this.C0) != null && zkbVar.a && !qn2Var.e && !ilbVar.i()) {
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
        if (ilbVar.i()) {
            f = ilbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = qn2Var.e;
        um5 um5Var = this.o1;
        if (z9) {
            um5Var.w();
        } else {
            um5Var.f(true);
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
            this.u2 = lj7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = lj7.e1().getFloat("frontflash_warmth", 0.9f);
            oo4 oo4Var = this.s;
            oo4Var.o = f;
            oo4Var.n = oo4.f(f);
            oo4Var.g();
            oo4Var.p = lj7.e1().getFloat("frontflash_intensity", 1.0f);
            oo4Var.i();
        }
    }

    public final void n0() {
        v3c v3cVar = this.I0;
        v3cVar.setTranslationX(-0.0f);
        float alpha = (v3cVar.getAlpha() * bm.M(46.0f)) + 0.0f;
        w3c w3cVar = this.G0;
        w3cVar.setTranslationX(-alpha);
        float alpha2 = (w3cVar.getAlpha() * bm.M(46.0f)) + alpha;
        rn2 rn2Var = this.H0;
        rn2Var.setTranslationX(-alpha2);
        float alpha3 = (rn2Var.getAlpha() * bm.M(46.0f)) + alpha2;
        v3c v3cVar2 = this.F0;
        v3cVar2.setTranslationX(-alpha3);
        float alpha4 = v3cVar2.getAlpha();
        mo4 mo4Var = this.o0;
        mo4Var.setTranslationX(0.0f);
        float alpha5 = mo4Var.getAlpha();
        float M = (alpha4 * bm.M(46.0f)) + alpha3 + bm.M(8.0f);
        ex exVar = this.J0.a;
        exVar.setPadding((int) ((alpha5 * bm.M(46.0f)) + 0.0f + bm.M(8.0f)), 0, (int) M, 0);
        exVar.invalidate();
    }

    public final void o() {
        zkb zkbVar = this.C0;
        boolean z = false;
        if (zkbVar != null && zkbVar.getTextureView() != null) {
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
        db9 db9Var = this.i1;
        if (db9Var != null) {
            int[] iArr = db9Var.e;
            dib dibVar = this.L1;
            int i2 = 0;
            if (z) {
                if (dibVar != null && dibVar.y0) {
                    i2 = iArr[0];
                }
                db9Var.L(i2);
                db9 db9Var2 = this.i1;
                if (db9Var2 != null) {
                    db9Var2.start();
                    return;
                }
                return;
            }
            if (dibVar != null && dibVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            db9Var.J(i, false, true);
            this.i1.L(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            yjb yjbVar = this.r0;
            if (yjbVar != null) {
                yjbVar.dismiss();
                this.r0 = null;
            }
            dib dibVar = this.L1;
            long j = 0;
            if (dibVar != null && !dibVar.h) {
                if ((this.w && dibVar.g) || dibVar.b != 0) {
                    dibVar.j = false;
                }
                dibVar.i(false);
            }
            this.L1 = null;
            umc umcVar = this.S;
            jlb jlbVar = this.Y0;
            if (umcVar != null && jlbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                tpc tpcVar = jlbVar.E;
                if (tpcVar != null) {
                    tpcVar.f0();
                    jlbVar.E.l0();
                    jlbVar.E = null;
                }
                tpc tpcVar2 = jlbVar.y;
                if (tpcVar2 != null) {
                    j = tpcVar2.S();
                    jlbVar.y.f0();
                    jlbVar.y.l0();
                    jlbVar.y = null;
                }
                tpc tpcVar3 = jlbVar.e;
                if (tpcVar3 != null) {
                    j = tpcVar3.S();
                    jlbVar.e.f0();
                    jlbVar.e.l0();
                    jlbVar.e = null;
                }
                umcVar.a(Long.valueOf(j), new fkb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (jlbVar != null && !z) {
                jlbVar.set(null);
            }
            e(0.0f, z, new dkb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            py4.a().c(this.A2);
            int i = this.c;
            rv7.f(i).n(this, rv7.D5);
            rv7.f(i).n(this, rv7.e3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        dkb dkbVar = new dkb(this, (byte) 3);
        ykb ykbVar = this.w1;
        dib dibVar = this.L1;
        if (ykbVar != null && dibVar != null) {
            dibVar.f();
            boolean l0 = ykbVar.l0();
            boolean z = ykbVar.p0.getPainting().E;
            Utilities.g.b(new afa(this, ykbVar, dibVar.i0, dibVar.j0, dibVar, z, l0, dkbVar, (byte) 1));
            return;
        }
        dkbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new zkb(this, activity, lj7.e1().getBoolean("stories_camera", false));
            ve9 ve9Var = this.P0;
            float f = 0.0f;
            if (ve9Var != null) {
                ve9Var.h0 = 0.0f;
                ve9Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new jkb(this, (byte) 0));
            w3c w3cVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(w3cVar, z, true);
            rn2 rn2Var = this.H0;
            if (!this.C0.a) {
                f = bm.M(46.0f);
            }
            rn2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (lj7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                lj7.e1().edit().putInt("storyhint2", lj7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!av3.g0(this.C0.getContext()) || !lj7.e1().getBoolean("dualcam", av3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && lj7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            ud1 ud1Var = this.D0;
            if (ud1Var == null) {
                ud1Var = new ud1(activity, new ekb(this, (byte) 4));
                this.D0 = ud1Var;
            }
            ud1Var.a(this.C0);
            a3a a3aVar = this.E0;
            if (a3aVar != null) {
                ilb ilbVar = this.B0;
                Object blurRenderNode = ilbVar.getBlurRenderNode();
                a3aVar.G = ilbVar;
                a3aVar.H = blurRenderNode;
                a3aVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        zkb zkbVar;
        if ((this.Q1 || this.R1) && (zkbVar = this.C0) != null && zkbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        dib dibVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (dibVar = this.L1) != null) {
            boolean z = dibVar.K;
            jlb jlbVar = this.Y0;
            vu6 vu6Var = null;
            if (!z) {
                if (dibVar.Z0 == null) {
                    q = jlbVar.getPhotoBitmap();
                } else {
                    jkb jkbVar = new jkb(this, (byte) 4);
                    Point point = bm.q;
                    q = dib.q(jkbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                toc textureView = jlbVar.getTextureView();
                int orientation = jlbVar.getOrientation();
                dib dibVar2 = this.L1;
                if (dibVar2 != null) {
                    vu6Var = dibVar2.a1;
                }
                rh8 rh8Var = new rh8(this.b, textureView, bitmap, null, orientation, vu6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = rh8Var;
                this.r.addView(rh8Var);
                ph8 ph8Var = this.D1;
                if (ph8Var != null) {
                    ph8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                jlbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                hh8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                hlb hlbVar = this.i0;
                if (blurControl != null) {
                    hlbVar.addView(blurControl);
                }
                jh8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    hlbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new lkb(this, (byte) 0));
                this.C1.getCancelTextView().setOnClickListener(new lkb(this, (byte) 1));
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
        hy4 hy4Var = this.N0;
        ilb ilbVar = this.B0;
        if (hy4Var != null) {
            if (ilbVar != null && ilbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            hy4 hy4Var2 = this.N0;
            if (z3 != hy4Var2.Q) {
                hy4Var = hy4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (hy4Var != null) {
            v();
        }
        iu6 iu6Var = this.n2;
        boolean z4 = !z;
        if (ilbVar != null && ilbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        hy4 hy4Var3 = new hy4(this, this.c, this.b, this.a, iu6Var, z, z4, z2);
        this.N0 = hy4Var3;
        hy4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(ilbVar.i());
        this.N0.setMaxCount(Math.min(10, mn2.b() - ilbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new dkb(this, (byte) 16));
        this.N0.setOnSelectListener(new zq2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new do6(this, (byte) 2));
        mb6 mb6Var = this.m2;
        if (mb6Var != null) {
            js0 js0Var = this.N0.e;
            js0Var.B = mb6Var;
            js0Var.k0();
        }
        this.n.addView(this.N0, h3f.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ulb.t():void");
    }

    public final void u(boolean z) {
        ud1 ud1Var = this.D0;
        if (ud1Var != null) {
            ud1Var.f = null;
            Utilities.e.a((p79) ud1Var.h);
            this.D0 = null;
            ilb ilbVar = this.B0;
            if (ilbVar != null) {
                ilbVar.c.b(null);
            }
        }
        a3a a3aVar = this.E0;
        if (a3aVar != null) {
            a3aVar.G = null;
            a3aVar.H = null;
            a3aVar.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new dkb(this, (byte) 9));
                return;
            }
            b0(new dkb(this, (byte) 10));
            this.C0.destroy(true, null);
            bm.E2(this.C0);
            ilb ilbVar2 = this.B0;
            if (ilbVar2 != null) {
                ilbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        hy4 hy4Var = this.N0;
        if (hy4Var == null) {
            return;
        }
        this.n.removeView(hy4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        mza mzaVar = this.p2;
        if (mzaVar != null) {
            mzaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        rh8 rh8Var = this.C1;
        if (rh8Var == null) {
            return;
        }
        rh8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        hlb hlbVar = this.i0;
        if (textureView != null) {
            hlbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        hh8 hh8Var = this.F1;
        if (hh8Var != null) {
            hlbVar.removeView(hh8Var);
            this.F1 = null;
        }
        jh8 jh8Var = this.G1;
        if (jh8Var != null) {
            hlbVar.removeView(jh8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ykb ykbVar = this.w1;
        if (ykbVar != null) {
            ykbVar.s0.removeAllViews();
            ykb ykbVar2 = this.w1;
            td1 td1Var = ykbVar2.L1;
            if (td1Var != null) {
                td1Var.b.f();
                ud1 ud1Var = td1Var.c;
                if (ud1Var != null) {
                    ud1Var.e();
                    td1Var.c = null;
                }
            }
            ykbVar2.p0.h();
            ykbVar2.s0.setVisibility(8);
            ykbVar2.r0.setVisibility(8);
            ykbVar2.f0.postRunnable(new kn6((byte) 12));
            g58 g58Var = ykbVar2.P1;
            if (g58Var != null) {
                g58Var.dismiss();
            }
            fp2 fp2Var = ykbVar2.u1;
            if (fp2Var != null) {
                fp2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            oj9 oj9Var = this.x1;
            hlb hlbVar = this.i0;
            if (oj9Var != null) {
                hlbVar.removeView(oj9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                hlbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                hlbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                hlbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                hlbVar.removeView(view4);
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
