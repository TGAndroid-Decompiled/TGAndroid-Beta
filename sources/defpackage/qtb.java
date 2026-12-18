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
public final class qtb implements r18 {
    public static qtb K2;
    public String A0;
    public nq9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public zrb B2;
    public srb C0;
    public View C1;
    public k43 C2;
    public po2 D0;
    public View D1;
    public final msb D2;
    public final ftb E0;
    public View E1;
    public boolean E2;
    public wsb F0;
    public ko8 F1;
    public boolean F2;
    public le1 G0;
    public final io8 G1;
    public boolean G2;
    public final ae6 H;
    public final taa H0;
    public TextureView H1;
    public btb H2;
    public ValueAnimator I;
    public final hcc I0;
    public ao8 I1;
    public float I2;
    public mtb J;
    public final icc J0;
    public co8 J1;
    public ValueAnimator J2;
    public float K;
    public final uo2 K0;
    public File K1;
    public final RectF L;
    public final hcc L0;
    public ArrayList L1;
    public float M;
    public final to2 M0;
    public ArrayList M1;
    public boolean N;
    public final m1d N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public aqb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public l25 Q0;
    public long Q1;
    public long R;
    public lw3 R0;
    public boolean R1;
    public boolean S;
    public final tl9 S0;
    public int S1;
    public final ro T;
    public final f71 T0;
    public boolean T1;
    public Runnable U;
    public final osb U0;
    public boolean U1;
    public vvc V;
    public final fs4 V0;
    public boolean V1;
    public int W;
    public final fs4 W0;
    public boolean W1;
    public int X;
    public final lr5 X0;
    public float X1;
    public int Y;
    public final lr5 Y0;
    public int Y1;
    public boolean Z;
    public final fpd Z0;
    public boolean Z1;
    public final y93 a;
    public boolean a0;
    public final pr5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final gtb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final fbc d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final d1d e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final a29 f1;
    public boolean f2;
    public final RectF g0;
    public final htb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final nsb h1;
    public boolean h2;
    private final Path i0;
    public final vv3 i1;
    public Runnable i2;
    public byte j0;
    public bi9 j1;
    public AnimatorSet j2;
    public int k0;
    public final ei9 k1;
    public hob k2;
    public final etb l0;
    public bi9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final ptb n;
    public final LinearLayout n0;
    public final ea1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final pr5 o1;
    public boolean o2;
    public final ylb p0;
    public final pr5 p1;
    public tg6 p2;
    public final FrameLayout q0;
    public final pr5 q1;
    public f07 q2;
    public final jtb r;
    public final fs4 r0;
    public final pr5 r1;
    public ValueAnimator r2;
    public final hs4 s;
    public final cja s0;
    public final b29 s1;
    public j7b s2;
    public final t3b t0;
    public final koc t1;
    public Boolean t2;
    public urb u0;
    public be1 u1;
    public bsb u2;
    public final tn0 v0;
    public ctb v1;
    public AnimatorSet v2;
    public boolean w;
    public final f20 w0;
    public dtb w1;
    public boolean w2;
    public long x;
    public final l69 x0;
    public final fbc x1;
    public int x2;
    public itb y;
    public boolean y0;
    public final f71 y1;
    public ArrayList y2;
    public long z0;
    public vsb z1;
    public ntb z2;

    public qtb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        y93 y93Var = new y93();
        this.a = y93Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new ro((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new srb();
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
        rsb rsbVar = new rsb(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new s25() {
            @Override
            public final void a(p25 p25Var, int[] iArr) {
                tl9 tl9Var = qtb.this.S0;
                if (tl9Var != null) {
                    tl9Var.h();
                }
            }
        };
        this.b = activity;
        this.c = i;
        this.H = LaunchActivity.c0();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.h = layoutParams;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.gravity = 51;
        layoutParams.type = 99;
        cm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ptb ptbVar = new ptb(this, activity);
        this.n = ptbVar;
        fsb fsbVar = new fsb(this, (byte) 7);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ptbVar, fsbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        hs4 hs4Var = new hs4(activity, windowManager, this.n, layoutParams);
        this.s = hs4Var;
        hs4Var.a(new zsb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ptb ptbVar2 = this.n;
        jtb jtbVar = new jtb(this, activity);
        this.r = jtbVar;
        ptbVar2.addView(jtbVar);
        jtb jtbVar2 = this.r;
        etb etbVar = new etb(this, activity);
        this.l0 = etbVar;
        jtbVar2.addView(etbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new tn0(this.l0);
        this.w0 = new Object();
        jtb jtbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        jtbVar3.addView(frameLayout);
        jtb jtbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        jtbVar4.addView(frameLayout2);
        jtb jtbVar5 = this.r;
        ylb ylbVar = new ylb((byte) 2, activity, this);
        this.p0 = ylbVar;
        jtbVar5.addView(ylbVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        jtb jtbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        jtbVar6.addView(frameLayout3);
        w41.a(this.n, new f00((byte) 16));
        ftb ftbVar = new ftb(this, activity, this.v0, this.r, y93Var);
        this.E0 = ftbVar;
        ptb ptbVar3 = this.n;
        Objects.requireNonNull(ptbVar3);
        ftbVar.setCancelGestures(new ibb(ptbVar3, (byte) 26));
        this.E0.setResetState(new zrb(this, (byte) 21));
        this.l0.addView(this.E0, zdf.e(-1, -1, 119));
        this.E0.setOnClickListener(new isb(this, (byte) 13));
        etb etbVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        etbVar2.setBackgroundColor(i2);
        etb etbVar3 = this.l0;
        tj tjVar = t2d.a;
        etbVar3.setOutlineProvider(new r2d(0, cm.M(12.0f)));
        this.l0.setClipToOutline(true);
        zrb zrbVar = new zrb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        i83 i83Var = i83.h;
        view.s = new hn((View) view, 0L, 350L, i83Var);
        view.M = new p88(view, (byte) 22);
        view.y = zrbVar;
        this.G1 = view;
        gtb gtbVar = new gtb(this, activity, this.v0, this.w0);
        this.b1 = gtbVar;
        gtbVar.setCollageView(this.E0);
        gtb gtbVar2 = this.b1;
        gtbVar2.w = new zrb(this, (byte) 23);
        gtbVar2.setOnTapListener(new zrb(this, (byte) 24));
        this.b1.setVisibility(8);
        gtb gtbVar3 = this.b1;
        gtbVar3.R = new zrb(this, (byte) 25);
        this.l0.addView(gtbVar3, zdf.e(-1, -1, 119));
        this.l0.addView(this.G1, zdf.e(-1, -1, 119));
        ptb ptbVar4 = this.n;
        htb htbVar = new htb(this, activity, ptbVar4, ptbVar4, this.r, y93Var, this.v0);
        this.g1 = htbVar;
        htbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new ffa((byte) 26));
        w41.a(this.p0, new iz(this, (byte) 23));
        this.g1.setOnHeightUpdate(new asb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new asb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new asb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new asb(this, (byte) 7));
        l69 l69Var = new l69((byte) 13, activity, this);
        this.x0 = l69Var;
        this.r.addView(l69Var);
        fbc fbcVar = new fbc(activity, this.r, this.l0, y93Var, this.v0);
        this.d1 = fbcVar;
        fbcVar.setOnTimelineClick(new zrb(this, (byte) 17));
        this.d1.setOnHeightChange(new zrb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, zdf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        d1d d1dVar = new d1d(activity);
        this.e1 = d1dVar;
        d1dVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, zdf.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, zdf.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, zdf.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        fbc fbcVar2 = new fbc(activity, this.r, this.l0, y93Var, this.v0);
        this.x1 = fbcVar2;
        fbcVar2.b1 = true;
        fbcVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, zdf.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        nsb nsbVar = new nsb(this, activity, y93Var, this.v0);
        this.h1 = nsbVar;
        nsbVar.setVisibility(8);
        this.p0.addView(this.h1, zdf.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(on6.M0(2131754874, null));
        fs4 fs4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        fs4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232291);
        fs4 fs4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fs4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(j6c.c0(553648127, 1, -1));
        this.r0.setOnClickListener(new isb(this, (byte) 2));
        this.m0.addView(this.r0, zdf.e(56, 56, 51));
        this.s.a(this.r0);
        cja cjaVar = new cja(activity, i);
        this.s0 = cjaVar;
        cjaVar.a(false, false);
        this.s0.setOnClickListener(new g59(this, activity, (byte) 29));
        this.m0.addView(this.s0, zdf.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        this.t0 = t3bVar;
        t3bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(cm.o());
        this.t0.l(on6.M0(2131745959, null), false);
        this.t0.getPaint().setShadowLayer(cm.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(cm.M(144.0f));
        this.m0.addView(this.t0, zdf.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, zdf.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        asb asbVar = new asb(this, (byte) 8);
        ptb ptbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = asbVar;
        imageView2.a = i;
        imageView2.b = ptbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(j6c.c0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new kk3(imageView2, (byte) 5));
        imageView2.f = new ql2(cm.M(18.0f), cm.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        pr5 pr5Var = new pr5(activity, 1);
        pr5Var.p(1.0f, -71.0f);
        pr5Var.d = 2000L;
        pr5Var.b0 = false;
        pr5Var.L.r(true, false);
        this.o1 = pr5Var;
        pr5Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.o1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        ei9 ei9Var = this.k1;
        aqb aqbVar = this.O1;
        if (aqbVar != null && aqbVar.Y) {
            i3 = 2131231771;
        } else {
            i3 = 2131231762;
        }
        ei9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(j6c.c0(553648127, 1, -1));
        this.k1.setOnClickListener(new isb(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        ea1 ea1Var = new ea1(activity);
        this.n1 = ea1Var;
        ea1Var.setBackground(j6c.c0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new isb(this, (byte) 4));
        this.n0.addView(this.n1, zdf.r(46, 56, 53));
        this.n0.addView(this.k1, zdf.r(46, 56, 53));
        this.n0.addView(this.i1, zdf.e(46, 56, 53));
        hcc hccVar = new hcc(activity);
        this.I0 = hccVar;
        hccVar.setBackground(j6c.c0(553648127, 1, -1));
        this.I0.setOnClickListener(new isb(this, (byte) 5));
        this.I0.setOnLongClickListener(new au(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, zdf.e(56, 56, 53));
        icc iccVar = new icc(activity);
        this.J0 = iccVar;
        iccVar.setContentDescription(on6.M0(2131754882, null));
        this.J0.setOnClickListener(new isb(this, (byte) 6));
        boolean g0 = ox3.g0(activity);
        icc iccVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        iccVar2.setVisibility(i4);
        icc iccVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        iccVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, zdf.e(56, 56, 53));
        ?? hccVar2 = new hcc(activity);
        this.K0 = hccVar2;
        hccVar2.setContentDescription(on6.M0(2131754891, null));
        this.K0.setBackground(j6c.c0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (po2) po2.a().get(6);
        }
        this.K0.setOnClickListener(new isb(this, (byte) 7));
        this.K0.a(new qo2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, zdf.e(56, 56, 53));
        hcc hccVar3 = new hcc(activity);
        this.L0 = hccVar3;
        hccVar3.setContentDescription(on6.M0(2131754890, null));
        this.L0.setBackground(j6c.c0(553648127, 1, -1));
        this.L0.a(new qo2(new po2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new isb(this, (byte) 8));
        this.s.a(this.L0);
        this.m0.addView(this.L0, zdf.e(56, 56, 53));
        to2 to2Var = new to2(activity, this.s);
        this.M0 = to2Var;
        to2Var.a.B0(6);
        this.M0.setSelected((po2) null);
        this.M0.setOnLayoutClick(new asb(this, (byte) 9));
        this.m0.addView(this.M0, zdf.e(-1, 56, 53));
        pr5 pr5Var2 = new pr5(activity, 1);
        pr5Var2.p(1.0f, -20.0f);
        pr5Var2.d = 5000L;
        pr5Var2.j(true);
        pr5Var2.v(on6.M0(2131744237, null));
        pr5Var2.u0 = new f5b((byte) 6);
        this.p1 = pr5Var2;
        pr5Var2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.p1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        pr5 pr5Var3 = new pr5(activity, 2);
        pr5Var3.p(0.0f, 28.0f);
        pr5Var3.d = 5000L;
        pr5Var3.r(true);
        this.q1 = pr5Var3;
        this.m0.addView(pr5Var3, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        pr5 pr5Var4 = new pr5(activity, 1);
        pr5Var4.p(1.0f, -20.0f);
        pr5Var4.d = 5000L;
        pr5Var4.v(on6.M0(2131744225, null));
        this.r1 = pr5Var4;
        pr5Var4.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        this.m0.addView(this.r1, zdf.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new hn((View) view2, 0L, 250L, i83Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        jo joVar = new jo(false, true, true);
        view2.c = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.w(cm.M(13.0f));
        joVar.u(-1);
        joVar.x(cm.o());
        joVar.setCallback(view2);
        joVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, zdf.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        tl9 tl9Var = new tl9(activity);
        this.S0 = tl9Var;
        tl9Var.setDelegate(rsbVar);
        tl9 tl9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        tl9Var2.r0 = -1.0f;
        tl9Var2.s0 = z;
        tl9Var2.invalidate();
        this.o0.addView(this.S0, zdf.e(-1, 100, 87));
        this.s.a(this.S0);
        tl9 tl9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        tl9Var3.e(true, f2);
        f71 f71Var = new f71(y93Var, activity, true);
        this.T0 = f71Var;
        f71Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(on6.M0(2131748470, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, zdf.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new isb(this, (byte) 9));
        pr5 pr5Var5 = new pr5(activity, 3);
        pr5Var5.r(true);
        pr5Var5.v(on6.M0(2131744235, null));
        pr5Var5.h = cm.M(320.0f);
        pr5Var5.d = 5000L;
        pr5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = pr5Var5;
        this.o0.addView(pr5Var5, zdf.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        fpd fpdVar = new fpd(activity);
        this.Z0 = fpdVar;
        fpdVar.Q = false;
        fpdVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, zdf.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new fsb(this, (byte) 8));
        fpd fpdVar2 = this.Z0;
        this.X1 = 0.0f;
        fpdVar2.b(false, 0.0f);
        taa taaVar = new taa(activity, i, new zrb(this, (byte) 20));
        this.H0 = taaVar;
        taaVar.c = new asb(this, (byte) 10);
        this.o0.addView(taaVar, zdf.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        osb osbVar = new osb(this, activity);
        this.U0 = osbVar;
        osbVar.setOnSwitchModeListener(new asb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new asb(this, (byte) 12));
        this.q0.addView(this.U0, zdf.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(on6.M0(2131754747, null));
        this.V0.setImageResource(2131232805);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(j6c.c0(553648127, 1, -1));
        this.q0.addView(this.V0, zdf.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new isb(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(on6.M0(2131748472, null));
        this.W0.setImageResource(2131232806);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(j6c.c0(553648127, 1, -1));
        this.q0.addView(this.W0, zdf.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new isb(this, (byte) 11));
        lr5 lr5Var = new lr5(activity);
        this.X0 = lr5Var;
        this.q0.addView(lr5Var, zdf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        lr5 lr5Var2 = new lr5(activity);
        this.Y0 = lr5Var2;
        lr5Var2.a.t(on6.M0(2131744224, null), false, true);
        lr5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, zdf.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        f71 f71Var2 = new f71(y93Var, activity, true);
        f71Var2.setRoundRadius(24);
        this.y1 = f71Var2;
        f71Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(on6.M0(2131744210, null), false, true);
        this.y1.setOnClickListener(new isb(this, (byte) 12));
        this.q0.addView(this.y1, zdf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, zdf.e(-1, -1, 119));
        frameLayout5.a(0, 2131231751, on6.M0(2131754809, null));
        frameLayout5.a(2, 2131232298, on6.M0(2131754751, null));
        frameLayout5.a(1, 2131232300, on6.M0(2131754802, null));
        frameLayout5.a(3, 2131231741, on6.M0(2131751658, null));
        frameLayout5.a(4, 2131232297, on6.M0(2131754806, null));
        String M0 = on6.M0(2131745238, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        z19 z19Var = new z19(frameLayout5, activity, M0, true);
        frameLayout5.c = z19Var;
        z19Var.setContentDescription(on6.M0(2131745238, null));
        frameLayout5.addView(frameLayout5.c, zdf.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new asb(this, (byte) 13));
        this.q0.addView(this.f1, zdf.e(-1, 52, 23));
        koc kocVar = new koc(activity);
        this.t1 = kocVar;
        kocVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, zdf.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        b29 b29Var = new b29(activity, i, y93Var);
        this.s1 = b29Var;
        this.l0.addView(b29Var, zdf.e(-1, -1, 119));
        m0(false);
    }

    public static qtb D(Activity activity, int i) {
        qtb qtbVar = K2;
        if (qtbVar != null && (qtbVar.b != activity || qtbVar.c != i)) {
            qtbVar.p(false);
            qtbVar = null;
            K2 = null;
        }
        if (qtbVar == null) {
            qtb qtbVar2 = new qtb(activity, i);
            K2 = qtbVar2;
            return qtbVar2;
        }
        return qtbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = y40.e(context, 2131232803);
        int M = cm.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new atb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        qtb qtbVar = K2;
        if (qtbVar != null) {
            qtbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        aqb aqbVar = this.O1;
        if (aqbVar != null) {
            return aqbVar.r();
        }
        return 1;
    }

    public final String B() {
        wsb wsbVar = this.F0;
        if (wsbVar != null && wsbVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final lw3 C() {
        if (this.R0 == null) {
            lw3 lw3Var = new lw3(this.b);
            this.R0 = lw3Var;
            this.o0.addView(lw3Var, zdf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        wsb wsbVar = this.F0;
        if (wsbVar != null && wsbVar.getCameraSession() != null) {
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
            bi9 bi9Var = new bi9(2131624251, cm.M(28.0f), cm.M(28.0f), true, null);
            this.l1 = bi9Var;
            bi9Var.h = true;
            aqb aqbVar = this.O1;
            if (aqbVar != null && aqbVar.y0) {
                bi9Var.I(35);
                this.l1.L(36);
            } else {
                bi9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = j6c.u0(j6c.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(j6c.c0(553648127, 1, -1));
            this.m1.setOnClickListener(new isb(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, zdf.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        vsb vsbVar = this.z1;
        if (vsbVar == null) {
            return;
        }
        this.z2 = null;
        vsbVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-cm.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(cm.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-cm.M(32.0f));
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
        l25 l25Var;
        if (!this.a0 && (l25Var = this.Q0) != null) {
            if (l25Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (cm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            hob hobVar = this.k2;
            if (hobVar != null) {
                cm.r(hobVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new hob(this, runnable, (byte) 12);
            gtb gtbVar = this.b1;
            gtbVar.setAlpha(0.0f);
            gtbVar.setVisibility(0);
            gtbVar.n(this.O1, this.k2, j);
            gtbVar.q(this.O1, false);
            cm.g3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.L():boolean");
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
        tl9 tl9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            tl9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        htb htbVar = this.g1;
        ylb ylbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ylbVar.setVisibility(i8);
            htbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        d1d d1dVar = this.e1;
        gtb gtbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            ylbVar.setVisibility(i5);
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
            gtbVar.setVisibility(i6);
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
            koc kocVar = this.t1;
            kocVar.setAlpha(0.0f);
            kocVar.setVisibility(8);
            d1dVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        io8 io8Var = this.G1;
        if (i2 == 1) {
            aqb aqbVar = this.O1;
            if (aqbVar == null || !aqbVar.n) {
                t();
                G();
            }
            if (io8Var != null) {
                io8Var.setAllowTouch(false);
            }
            gtbVar.x(2, false);
            gtbVar.x(3, false);
            gtbVar.x(4, false);
            gtbVar.x(5, false);
            gtbVar.x(7, false);
            aqb aqbVar2 = this.O1;
            j = 0;
            if (aqbVar2 != null && aqbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            d1dVar.setVisibility(i4);
            ylbVar.setAlpha(1.0f);
            ylbVar.setTranslationY(0.0f);
            aqb aqbVar3 = this.O1;
            if (aqbVar3 == null || aqbVar3.J0 == 0) {
                i9 = 0;
            }
            htbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            lw3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            pi3 pi3Var = C.h;
            if (pi3Var != null) {
                cm.r(pi3Var);
            }
            pi3 pi3Var2 = new pi3(C, (byte) 17);
            C.h = pi3Var2;
            cm.g3(pi3Var2, 3500L);
            tl9Var.h();
        }
        this.Z1 = false;
        if (io8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            io8Var.setAllowTouch(z2);
        }
        if (htbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            htbVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            l47.d0(i10).D(0);
            l47.d0(i10).Y0(false, true, false, 0);
            l47.d0(i10).Y0(false, true, false, 2);
            vnb O1 = ep7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ep7.s1(i10).O1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            etb etbVar = this.l0;
            etbVar.setAlpha(1.0f);
            etbVar.setTranslationX(0.0f);
            etbVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        zrb zrbVar = this.B2;
        if (zrbVar != null) {
            zrbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        aqb aqbVar = this.O1;
        if (aqbVar != null) {
            if (aqbVar.n) {
                t();
                G();
                r();
            } else if (aqbVar.u) {
                if (aqbVar.K) {
                    this.b1.t(aqbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        lq9 lq9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new zrb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        htb htbVar = this.g1;
        if (htbVar != null) {
            htbVar.f.v();
        }
        tl9 tl9Var = this.S0;
        if (tl9Var != null) {
            tl9Var.h();
        }
        b29 b29Var = this.s1;
        if (b29Var != null) {
            vnb O1 = ep7.s1(b29Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(ztc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            b29Var.b = O1.b.m() + i + 1;
            b29Var.c.invalidate();
        }
        vsb vsbVar = this.z1;
        if (vsbVar != null && (lq9Var = vsbVar.s0.d) != null) {
            lq9Var.postRunnable(lq9Var.x);
        }
        gtb gtbVar = this.b1;
        if (gtbVar != null) {
            gtbVar.x(0, false);
        }
        qw3 qw3Var = ep7.s1(this.c).O1().w;
        if (!qw3Var.c && !qw3Var.d) {
            qw3Var.d = true;
            mw3 mw3Var = new mw3(qw3Var, (byte) 1);
            sr7 a0 = sr7.a0(qw3Var.a);
            a0.a.b(new hm7((Object) a0, false, (Object) mw3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        vsb vsbVar;
        ctb ctbVar;
        dtb dtbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vsb vsbVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (vsbVar2 = this.z1) != null) {
            vsbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (vsbVar = this.z1) != null) {
            vsbVar.H0.setLayerType(0, null);
        }
        io8 io8Var = this.G1;
        if (io8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            io8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            ctb ctbVar2 = this.v1;
            if (ctbVar2 != null) {
                ctbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (ctbVar = this.v1) != null) {
            ctbVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            ctb ctbVar3 = this.v1;
            ctbVar3.y = null;
            g73 g73Var = ctbVar3.f;
            g73Var.P = null;
            g73Var.d = null;
            g73Var.N = false;
            ctbVar3.d.setVisibility(8);
            ctbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            dtb dtbVar2 = this.w1;
            if (dtbVar2 != null) {
                dtbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (dtbVar = this.w1) != null) {
            dtbVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            dtb dtbVar3 = this.w1;
            dtbVar3.b = null;
            g73 g73Var2 = dtbVar3.h;
            g73Var2.P = null;
            g73Var2.d = null;
            g73Var2.N = false;
            dtbVar3.e.setVisibility(8);
            dtbVar3.setVisibility(8);
        }
    }

    public final void R(ltb ltbVar) {
        zy n;
        ptb ptbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ep7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ptbVar = this.n) != null && ptbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, ptbVar, layoutParams);
            windowManager.addView(ptbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = ep7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (ltbVar != null) {
            this.J = ltbVar;
            this.N = ltbVar.a;
            rectF.set(ltbVar.c);
            this.K = ltbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cm.q;
            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        e(1.0f, true, new zrb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(ktb ktbVar, aqb aqbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (ep7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = aqbVar;
        this.S1 = aqbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (ktbVar != null) {
            this.J = ktbVar;
            this.N = ktbVar.a;
            rectF.set(ktbVar.c);
            this.K = ktbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cm.q;
            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        aqb aqbVar2 = this.O1;
        if (aqbVar2 != null) {
            this.g1.setText(aqbVar2.C0);
        }
        K(new zrb(this, (byte) 2), j);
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
        y56 y56Var;
        gtb gtbVar = this.b1;
        if (gtbVar != null) {
            gtbVar.x(4, true);
        }
        htb htbVar = this.g1;
        if (htbVar != null && (y56Var = htbVar.Y0) != null) {
            y56Var.v();
            htbVar.Y0 = null;
        }
        m09 m09Var = new m09((e) new xsb(this, (byte) 1), 14, false);
        m09Var.setOnDismissListener(new ksb(this, (byte) 1));
        m09Var.show();
    }

    public final void U(ktb ktbVar, aqb aqbVar) {
        int i;
        boolean z;
        int i2;
        zy n;
        ptb ptbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (ep7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (ptbVar = this.n) != null && ptbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            cm.v3(windowManager, ptbVar, layoutParams);
            windowManager.addView(ptbVar, layoutParams);
            g0();
        }
        this.O1 = aqbVar;
        wrb.a(i3, aqbVar);
        aqb aqbVar2 = this.O1;
        if (aqbVar2 != null && aqbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (aqbVar2 != null && aqbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = ep7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (ktbVar != null) {
            this.J = ktbVar;
            this.N = ktbVar.a;
            rectF.set(ktbVar.c);
            this.K = ktbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = cm.q;
            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
        }
        jtb jtbVar = this.r;
        jtbVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        jtbVar.setTranslationX(0.0f);
        jtbVar.setTranslationY(0.0f);
        jtbVar.b(0.0f);
        jtbVar.setScaleX(1.0f);
        jtbVar.setScaleY(1.0f);
        this.O = 0.0f;
        cm.h2(this.b);
        aqb aqbVar3 = this.O1;
        if (aqbVar3 != null) {
            this.g1.setText(aqbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new zrb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        nq9 nq9Var = this.A1;
        if (nq9Var != null) {
            nq9Var.bringToFront();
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
        koc kocVar = this.t1;
        if (kocVar != null) {
            kocVar.bringToFront();
        }
        io8 io8Var = this.G1;
        if (io8Var != null) {
            io8Var.bringToFront();
        }
        ao8 ao8Var = this.I1;
        if (ao8Var != null) {
            ao8Var.bringToFront();
        }
        co8 co8Var = this.J1;
        if (co8Var != null) {
            co8Var.bringToFront();
        }
        b29 b29Var = this.s1;
        if (b29Var != null) {
            b29Var.bringToFront();
        }
        be1 be1Var = this.u1;
        if (be1Var != null) {
            be1Var.bringToFront();
        }
    }

    public final void W(aqb aqbVar, boolean z) {
        File file;
        View view;
        float f;
        aqb aqbVar2;
        boolean z2;
        int i;
        if (aqbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = aqbVar.O0;
            } else {
                file = aqbVar.N0;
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
            cm.n0 = true;
            view.draw(canvas);
            cm.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            xxc textureView = this.b1.getTextureView();
            if (aqbVar.K && !aqbVar.u && textureView != null) {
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
            File file2 = aqbVar.Q0;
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
                    pj4.g(e, true);
                }
            }
            File file3 = aqbVar.P0;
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
                    pj4.g(e2, true);
                }
            }
            vsb vsbVar = this.z1;
            if (vsbVar != null && vsbVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                vsb vsbVar2 = this.z1;
                vsbVar2.m0 = true;
                dc8 dc8Var = vsbVar2.v0;
                dc8Var.a = true;
                dc8Var.draw(canvas);
                vsb vsbVar3 = this.z1;
                vsbVar3.v0.a = false;
                vsbVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = aqb.w(this.c, "jpg");
            if (z) {
                aqbVar2 = aqbVar;
                z2 = z;
                Utilities.g.b(new bn7(this, createBitmap, z2, w, aqbVar2, (byte) 22));
            } else {
                aqbVar2 = aqbVar;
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
                    pj4.g(e3, true);
                }
            }
            if (!z2) {
                aqbVar2.N0 = w;
            }
            aqbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        zy n;
        int size;
        char c;
        View[] viewPages;
        grc[] grcVarArr;
        urb urbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (urbVar != null) {
            urbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        uy0 uy0Var = uy0.APP_ERROR;
        if (z) {
            vv3 vv3Var = this.i1;
            vv3Var.getClass();
            vv3Var.c(on6.N0("VideoConvertFail"));
            uy0Var.a();
            z19 z19Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            cm.D3(i, z19Var, null);
            return;
        }
        htb htbVar = this.g1;
        if (htbVar != null && htbVar.o()) {
            uy0Var.a();
            ko koVar = htbVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            cm.D3(i2, koVar, null);
            htbVar.e();
            return;
        }
        aqb aqbVar = this.O1;
        int i3 = this.c;
        if ((aqbVar == null || (!aqbVar.g && aqbVar.J0 == 0)) && (n = ep7.s1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = ep7.s1(i3).m5();
        y93 y93Var = this.a;
        char c2 = 1;
        if (htbVar != null && !this.O1.D0) {
            CharSequence text = htbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((b5c[]) spannable.getSpans(0, text.length(), b5c.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d51(this.n, y93Var).Q(2131624360, 36, cm.Q2(on6.M0(2131744102, null), j6c.Rc, 0, new lsb(this, (byte) 1), y93Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    cm.D3(i4, htbVar, null);
                    return;
                }
            }
        }
        aqb aqbVar2 = this.O1;
        if (!aqbVar2.g && aqbVar2.J0 == 0) {
            if (this.R != 0) {
                aqbVar2.v0 = ep7.s1(i3).j1(this.R);
            }
            gtb gtbVar = this.b1;
            gtbVar.x(3, true);
            urb urbVar2 = new urb(this.b, this.O1.I0, y93Var);
            urbVar2.M0(this.O1.E0);
            urbVar2.L0(this.O1.v0);
            urbVar2.y1 = this.Q;
            urbVar2.N1 = new asb(this, (byte) 15);
            urbVar2.y0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            urbVar2.I0(size);
            urbVar2.G0(false);
            CharSequence text2 = htbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (grc grcVar : (grc[]) ((Spanned) text2).getSpans(0, text2.length(), grc.class)) {
                    if (grcVar != null) {
                        try {
                            TLRPC.User X1 = ep7.s1(i3).X1(Long.valueOf(Long.parseLong(grcVar.getURL())));
                            if (X1 != null && !muc.D(X1) && muc.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(muc.p(X1));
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
                            TLObject c22 = ep7.s1(i3).c2(charSequence);
                            if (c22 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c22;
                                if (!user.bot && !muc.D(user) && user.id != 777000 && !muc.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject c23 = ep7.s1(i3).c2(charSequence2);
                    if (c23 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c23;
                        if (!user2.bot && !muc.D(user2) && user2.id != 777000 && !muc.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            urbVar2.L1 = arrayList2;
            urbVar2.P1 = new asb(this, (byte) 16);
            urbVar2.Q1 = new asb(this, (byte) 17);
            urbVar2.M1 = new fsb(this, (byte) 11);
            this.u0 = urbVar2;
            aqb aqbVar3 = this.O1;
            if (aqbVar3.K) {
                if (gtbVar != null && !aqbVar3.f0 && this.j0 != 2) {
                    aqbVar3.e0 = gtbVar.getCurrentPosition();
                    yvc asbVar = new asb(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = gtbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    gtbVar.g(asbVar, viewArr);
                }
                urb urbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                zrb zrbVar = new zrb(this, (byte) 27);
                if (bitmap != null) {
                    urbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                urbVar3.U1 = bitmapDrawable;
                urbVar3.V1 = zrbVar;
                jt1 jt1Var = urbVar3.k1;
                if (jt1Var != null) {
                    for (View view3 : jt1Var.getViewPages()) {
                        if (view3 instanceof prb) {
                            prb prbVar = (prb) view3;
                            prbVar.h(false);
                            prbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new ksb(this, (byte) 0));
            this.u0.show();
            return;
        }
        aqbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(mtb mtbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (mtbVar != null) {
            this.J = mtbVar;
            this.N = mtbVar.a;
            rectF.set(mtbVar.c);
            this.K = mtbVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = cm.q;
            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
            this.K = cm.M(8.0f);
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
                    Drawable mutate = activity.getResources().getDrawable(2131232803).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    pq2 pq2Var = new pq2(new ColorDrawable(-14540254), mutate);
                    int M = cm.M(64.0f);
                    int M2 = cm.M(64.0f);
                    pq2Var.e = M;
                    pq2Var.f = M2;
                    this.E0.setCameraThumb(pq2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = j6c.F5;
                        alertDialog$Builder.l(2131624136, 72, j6c.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder V2 = cm.V2(on6.M0(2131746914, null));
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.X = V2;
                        alertDialog$Builder.j(on6.M0(2131746906, null), new fsb(this, (byte) 5));
                        alertDialog$Builder.g(on6.M0(2131751731, null), null);
                        eeVar.show();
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
                    CameraController.getInstance().initCamera(new zrb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = t25.a().c;
        msb msbVar = this.D2;
        if (!arrayList.contains(msbVar)) {
            arrayList.add(msbVar);
        }
        int i = this.c;
        v18.f(i).a(this, v18.D5);
        v18.f(i).a(this, v18.e3);
    }

    public final void b0(Runnable runnable) {
        wsb wsbVar = this.F0;
        if (wsbVar != null && wsbVar.getTextureView() != null) {
            try {
                Utilities.i.b(new hsb(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 0));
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
        jtb jtbVar = this.r;
        float f = jtbVar.a;
        float f2 = jtbVar.b;
        jtbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new m02(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(i83.h);
        this.n2.addListener(new tsb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new usb(this, (byte) 1)).setListener(new px(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(i83.h).start();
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
        lw3 lw3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            l25 l25Var = this.Q0;
            if (l25Var == null) {
                if (z) {
                    s(false);
                }
                l25Var = this.Q0;
                if (l25Var == null) {
                    return;
                }
            }
            if (l25Var.b0) {
                this.u2 = new bsb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            j7b j7bVar = this.s2;
            if (j7bVar != null) {
                j7bVar.d();
                this.s2 = null;
            }
            l25 l25Var2 = this.Q0;
            if (l25Var2 == null) {
                if (z) {
                    s(false);
                }
                l25Var2 = this.Q0;
                if (l25Var2 == null) {
                    return;
                }
            }
            l25Var2.O = false;
            if (z && (lw3Var = this.R0) != null) {
                lw3Var.a(false);
            }
            int i2 = 4;
            jtb jtbVar = this.r;
            if (jtbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                jtbVar.setImportantForAccessibility(i);
            }
            l25 l25Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            l25Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            ptb ptbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (ptbVar.getHeight() - this.Q0.h()) + (cm.n * 2.5f);
            }
            ptbVar.getHeight();
            l25 l25Var4 = this.Q0;
            l25Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                j7b j7bVar2 = new j7b(l25Var4, j7b.p, height);
                this.s2 = j7bVar2;
                j7bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new t42(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new gsb(this, (byte) 0));
                this.r2.addListener(new tsb(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(i83.h);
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
            pj4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        jtb jtbVar = this.r;
        if (z) {
            this.T.d();
            v18.e().k(v18.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new gsb(this, (byte) 5));
            this.I.addListener(new es4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(i83.h);
            } else if (f <= 0.0f && jtbVar.a >= cm.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(i83.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(i83.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new if4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        jtbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        hcc hccVar = this.I0;
        hccVar.clearAnimation();
        wsb wsbVar = this.F0;
        if ((wsbVar != null && wsbVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(hccVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    hccVar.setContentDescription(on6.M0(2131754911, null));
                    i = 2131231763;
                }
            } else {
                str.equals("off");
            }
            hccVar.setContentDescription(on6.M0(2131754910, null));
            i = 2131231764;
        } else {
            if (str.equals("on")) {
                hccVar.setContentDescription(on6.M0(2131754909, null));
                i = 2131231765;
            }
            hccVar.setContentDescription(on6.M0(2131754910, null));
            i = 2131231764;
        }
        if (hccVar.n != i) {
            hccVar.n = i;
            ValueAnimator valueAnimator = hccVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                hccVar.r = null;
            }
            hccVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(hccVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        to2 to2Var;
        if (z) {
            pr5 pr5Var = this.p1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            pr5 pr5Var2 = this.q1;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
            }
            pr5 pr5Var3 = this.o1;
            if (pr5Var3 != null) {
                pr5Var3.f(true);
            }
            pr5 pr5Var4 = this.a1;
            if (pr5Var4 != null) {
                pr5Var4.f(true);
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
        if (z && (to2Var = this.M0) != null && to2Var.e) {
            to2Var.a(false, z2);
        }
        m0(z2);
        osb osbVar = this.U0;
        lr5 lr5Var = this.Y0;
        lr5 lr5Var2 = this.X0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(lr5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = cm.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lr5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(lr5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = cm.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lr5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(osbVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = cm.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(osbVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(i83.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        lr5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = cm.M(16.0f);
        }
        lr5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        lr5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = cm.M(16.0f);
        }
        lr5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        osbVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = cm.M(16.0f);
        }
        osbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        bi9 bi9Var = this.j1;
        if (bi9Var == null) {
            bi9 bi9Var2 = new bi9(2131624106, cm.M(28.0f), cm.M(28.0f), true, null);
            this.j1 = bi9Var2;
            bi9Var2.J *= 1.5f;
            bi9Var = bi9Var2;
        }
        this.k1.setAnimation(bi9Var);
        bi9 bi9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            bi9Var3.J(i, false, false);
        } else if (z) {
            if (bi9Var3.e0 > 20) {
                bi9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = bi9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                bi9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        aqb aqbVar;
        Runnable runnable2;
        gtb gtbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ko8 ko8Var = this.F1;
        if (ko8Var != null && (aqbVar = this.O1) != null) {
            aqbVar.j |= ko8Var.a();
            aqb aqbVar2 = this.O1;
            ko8 ko8Var2 = this.F1;
            File file = aqbVar2.Z0;
            if (file != null) {
                file.delete();
                aqbVar2.Z0 = null;
            }
            r07 savedFilterState = ko8Var2.getSavedFilterState();
            aqbVar2.a1 = savedFilterState;
            if (!aqbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ko8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = aqbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, aqbVar2.k0 / 2.0f, aqbVar2.l0 / 2.0f);
                        matrix.postRotate(-aqbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        aqbVar2.n0.preScale(aqbVar2.k0 / createBitmap.getWidth(), aqbVar2.l0 / createBitmap.getHeight());
                        aqbVar2.k0 = createBitmap.getWidth();
                        aqbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = aqbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            aqbVar2.Z0.delete();
                        }
                        String k = aqb.k(aqbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = aqbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        aqbVar2.Z0 = aqb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(aqbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new ho7(aqbVar2, createBitmap, z, runnable2, (byte) 17));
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
                aqb aqbVar3 = this.O1;
                if (!aqbVar3.K && (gtbVar = this.b1) != null) {
                    gtbVar.set(aqbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new vp(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            etb etbVar = this.l0;
            if (etbVar.getMeasuredWidth() > 0 && etbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, etbVar.getMeasuredWidth() / 2.0f, etbVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(etbVar.getMeasuredWidth() / etbVar.getMeasuredHeight(), etbVar.getMeasuredHeight() / etbVar.getMeasuredWidth(), etbVar.getMeasuredWidth() / 2.0f, etbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / etbVar.getMeasuredWidth()) * this.O1.k0, (1.0f / etbVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(etbVar.getMeasuredWidth() / this.O1.i0, etbVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(zy zyVar, boolean z) {
        if (this.E2) {
            return;
        }
        ig6 ig6Var = new ig6(zyVar.b(), this.c, null, this.b, new xsb(this, (byte) 0));
        ig6Var.R1 = A();
        ig6Var.setOnDismissListener(new oy1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        ig6Var.show();
    }

    public final void i() {
        el8 el8Var;
        if (this.N) {
            etb etbVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(etbVar.getLeft(), etbVar.getTop(), etbVar.getMeasuredWidth(), etbVar.getMeasuredHeight());
            jtb jtbVar = this.r;
            rectF.offset(jtbVar.getX(), jtbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            cm.Y1(f, rectF2, rectF, rectF3);
            etbVar.setAlpha(this.M);
            etbVar.setTranslationX((rectF3.left - etbVar.getLeft()) - jtbVar.getX());
            etbVar.setTranslationY((rectF3.top - etbVar.getTop()) - jtbVar.getY());
            mtb mtbVar = this.J;
            if (mtbVar != null && (el8Var = mtbVar.f) != null) {
                el8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            etbVar.setScaleX(rectF3.width() / etbVar.getMeasuredWidth());
            etbVar.setScaleY(rectF3.height() / etbVar.getMeasuredHeight());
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
            m1d m1dVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = m1dVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(i83.h).withEndAction(new bsb(this, z, (byte) 2)).start();
                return;
            }
            m1dVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        fpd fpdVar = this.Z0;
        if (fpdVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                cm.r(runnable);
            }
            zrb zrbVar = new zrb(this, (byte) 29);
            this.i2 = zrbVar;
            cm.g3(zrbVar, 2000L);
        } else if (fpdVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            fpdVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                fpdVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(fpdVar, property, f));
            this.j2.addListener(new tsa((byte) 4, this, z));
            this.j2.start();
            if (z) {
                lsb lsbVar = new lsb(this, (byte) 0);
                this.i2 = lsbVar;
                cm.g3(lsbVar, 2000L);
            }
        }
    }

    public final void k() {
        aqb aqbVar;
        boolean z;
        if (this.z1 != null && (aqbVar = this.O1) != null && aqbVar.u) {
            File file = aqbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                aqbVar = this.O1;
                aqbVar.W0 = null;
            }
            aqbVar.W0 = aqb.w(this.c, "webp");
            vsb vsbVar = this.z1;
            aqb aqbVar2 = this.O1;
            ArrayList arrayList = aqbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = vsbVar.k0(arrayList, false, false, true, z, aqbVar2);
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
                pj4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    pj4.g(e3, true);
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
        urb urbVar = this.u0;
        if (urbVar != null) {
            urbVar.dismiss();
            this.u0 = null;
        }
        urb urbVar2 = new urb(this.b, 86400, this.a);
        urbVar2.K0();
        urbVar2.M0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            if (this.R != 0) {
                inputPeer = ep7.s1(this.c).j1(this.R);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        urbVar2.L0(inputPeer);
        urbVar2.y1 = this.Q;
        urbVar2.N1 = new asb(this, (byte) 19);
        urbVar2.y0(false);
        urbVar2.I0(1);
        urbVar2.G0(false);
        urbVar2.P1 = new asb(this, (byte) 20);
        urbVar2.M1 = new fsb(this, (byte) 12);
        this.u0 = urbVar2;
        urbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.l0(int, boolean, boolean):void");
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
        ae6 ae6Var = this.H;
        if (ae6Var != null) {
            ae6Var.b(!z);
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
        wsb wsbVar;
        byte b = this.j0;
        to2 to2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !to2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        ftb ftbVar = this.E0;
        boolean i = ftbVar.i();
        uo2 uo2Var = this.K0;
        uo2Var.setSelected(i);
        if (to2Var != null && to2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !to2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (wsbVar = this.F0) != null && wsbVar.a && !to2Var.e && !ftbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !to2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(uo2Var, z6, z);
        c0(this.L0, to2Var.e, z);
        if (ftbVar.i()) {
            f = ftbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = to2Var.e;
        pr5 pr5Var = this.r1;
        if (z9) {
            pr5Var.x();
        } else {
            pr5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        cm.S3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        cm.S3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = ep7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = ep7.e1().getFloat("frontflash_warmth", 0.9f);
            hs4 hs4Var = this.s;
            hs4Var.o = f;
            hs4Var.n = hs4.f(f);
            hs4Var.g();
            hs4Var.p = ep7.e1().getFloat("frontflash_intensity", 1.0f);
            hs4Var.i();
        }
    }

    public final void n0() {
        hcc hccVar = this.L0;
        hccVar.setTranslationX(-0.0f);
        float alpha = (hccVar.getAlpha() * cm.M(46.0f)) + 0.0f;
        icc iccVar = this.J0;
        iccVar.setTranslationX(-alpha);
        float alpha2 = (iccVar.getAlpha() * cm.M(46.0f)) + alpha;
        uo2 uo2Var = this.K0;
        uo2Var.setTranslationX(-alpha2);
        float alpha3 = (uo2Var.getAlpha() * cm.M(46.0f)) + alpha2;
        hcc hccVar2 = this.I0;
        hccVar2.setTranslationX(-alpha3);
        float alpha4 = hccVar2.getAlpha();
        fs4 fs4Var = this.r0;
        fs4Var.setTranslationX(0.0f);
        float alpha5 = fs4Var.getAlpha();
        float M = (alpha4 * cm.M(46.0f)) + alpha3 + cm.M(8.0f);
        gx gxVar = this.M0.a;
        gxVar.setPadding((int) ((alpha5 * cm.M(46.0f)) + 0.0f + cm.M(8.0f)), 0, (int) M, 0);
        gxVar.invalidate();
    }

    public final void o() {
        wsb wsbVar = this.F0;
        boolean z = false;
        if (wsbVar != null && wsbVar.getTextureView() != null) {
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
                    f += cm.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        bi9 bi9Var = this.l1;
        if (bi9Var != null) {
            int[] iArr = bi9Var.e;
            aqb aqbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (aqbVar != null && aqbVar.y0) {
                    i2 = iArr[0];
                }
                bi9Var.L(i2);
                bi9 bi9Var2 = this.l1;
                if (bi9Var2 != null) {
                    bi9Var2.start();
                    return;
                }
                return;
            }
            if (aqbVar != null && aqbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            bi9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            urb urbVar = this.u0;
            if (urbVar != null) {
                urbVar.dismiss();
                this.u0 = null;
            }
            aqb aqbVar = this.O1;
            long j = 0;
            if (aqbVar != null && !aqbVar.h) {
                if ((this.w && aqbVar.g) || aqbVar.b != 0) {
                    aqbVar.j = false;
                }
                aqbVar.i(false);
            }
            this.O1 = null;
            vvc vvcVar = this.V;
            gtb gtbVar = this.b1;
            if (vvcVar != null && gtbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                b0d b0dVar = gtbVar.H;
                if (b0dVar != null) {
                    b0dVar.f0();
                    gtbVar.H.l0();
                    gtbVar.H = null;
                }
                b0d b0dVar2 = gtbVar.y;
                if (b0dVar2 != null) {
                    j = b0dVar2.S();
                    gtbVar.y.f0();
                    gtbVar.y.l0();
                    gtbVar.y = null;
                }
                b0d b0dVar3 = gtbVar.e;
                if (b0dVar3 != null) {
                    j = b0dVar3.S();
                    gtbVar.e.f0();
                    gtbVar.e.l0();
                    gtbVar.e = null;
                }
                vvcVar.a(Long.valueOf(j), new bsb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (gtbVar != null && !z) {
                gtbVar.set(null);
            }
            e(0.0f, z, new zrb(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            t25.a().c(this.D2);
            int i = this.c;
            v18.f(i).n(this, v18.D5);
            v18.f(i).n(this, v18.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        zrb zrbVar = new zrb(this, (byte) 3);
        vsb vsbVar = this.z1;
        aqb aqbVar = this.O1;
        if (vsbVar != null && aqbVar != null) {
            aqbVar.f();
            boolean l0 = vsbVar.l0();
            boolean z = vsbVar.s0.getPainting().E;
            Utilities.g.b(new xma(this, vsbVar, aqbVar.i0, aqbVar.j0, aqbVar, z, l0, zrbVar, (byte) 1));
            return;
        }
        zrbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new wsb(this, activity, ep7.e1().getBoolean("stories_camera", false));
            tl9 tl9Var = this.S0;
            float f = 0.0f;
            if (tl9Var != null) {
                tl9Var.k0 = 0.0f;
                tl9Var.l0.e(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new fsb(this, (byte) 0));
            icc iccVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(iccVar, z, true);
            uo2 uo2Var = this.K0;
            if (!this.F0.a) {
                f = cm.M(46.0f);
            }
            uo2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (ep7.e1().getInt("storyhint2", 0) < 1) {
                this.a1.x();
                ep7.e1().edit().putInt("storyhint2", ep7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!ox3.g0(this.F0.getContext()) || !ep7.e1().getBoolean("dualcam", ox3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && ep7.e1().getInt("storydualhint", 0) < 2) {
                this.p1.x();
            }
            le1 le1Var = this.G0;
            if (le1Var == null) {
                le1Var = new le1(activity, new asb(this, (byte) 4));
                this.G0 = le1Var;
            }
            le1Var.a(this.F0);
            taa taaVar = this.H0;
            if (taaVar != null) {
                ftb ftbVar = this.E0;
                Object blurRenderNode = ftbVar.getBlurRenderNode();
                taaVar.J = ftbVar;
                taaVar.K = blurRenderNode;
                taaVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        wsb wsbVar;
        if ((this.T1 || this.U1) && (wsbVar = this.F0) != null && wsbVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        aqb aqbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (aqbVar = this.O1) != null) {
            boolean z = aqbVar.K;
            gtb gtbVar = this.b1;
            r07 r07Var = null;
            if (!z) {
                if (aqbVar.Z0 == null) {
                    q = gtbVar.getPhotoBitmap();
                } else {
                    fsb fsbVar = new fsb(this, (byte) 4);
                    Point point = cm.q;
                    q = aqb.q(fsbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                xxc textureView = gtbVar.getTextureView();
                int orientation = gtbVar.getOrientation();
                aqb aqbVar2 = this.O1;
                if (aqbVar2 != null) {
                    r07Var = aqbVar2.a1;
                }
                ko8 ko8Var = new ko8(this.b, textureView, bitmap, null, orientation, r07Var, null, 0, false, false, this.v0, this.a);
                this.F1 = ko8Var;
                this.r.addView(ko8Var);
                io8 io8Var = this.G1;
                if (io8Var != null) {
                    io8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                gtbVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                ao8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                etb etbVar = this.l0;
                if (blurControl != null) {
                    etbVar.addView(blurControl);
                }
                co8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    etbVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new isb(this, (byte) 0));
                this.F1.getCancelTextView().setOnClickListener(new isb(this, (byte) 1));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(cm.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        l25 l25Var = this.Q0;
        ftb ftbVar = this.E0;
        if (l25Var != null) {
            if (ftbVar != null && ftbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            l25 l25Var2 = this.Q0;
            if (z3 != l25Var2.T) {
                l25Var = l25Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (l25Var != null) {
            v();
        }
        f07 f07Var = this.q2;
        boolean z4 = !z;
        if (ftbVar != null && ftbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        l25 l25Var3 = new l25(this, this.c, this.b, this.a, f07Var, z, z4, z2);
        this.Q0 = l25Var3;
        l25Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(ftbVar.i());
        this.Q0.setMaxCount(Math.min(10, po2.b() - ftbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new zrb(this, (byte) 16));
        this.Q0.setOnSelectListener(new es2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new nt6(this, (byte) 2));
        tg6 tg6Var = this.p2;
        if (tg6Var != null) {
            z42 z42Var = this.Q0.e;
            z42Var.B = tg6Var;
            z42Var.k0();
        }
        this.n.addView(this.Q0, zdf.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qtb.t():void");
    }

    public final void u(boolean z) {
        le1 le1Var = this.G0;
        if (le1Var != null) {
            le1Var.f = null;
            Utilities.e.a((me9) le1Var.h);
            this.G0 = null;
            ftb ftbVar = this.E0;
            if (ftbVar != null) {
                ftbVar.c.b(null);
            }
        }
        taa taaVar = this.H0;
        if (taaVar != null) {
            taaVar.J = null;
            taaVar.K = null;
            taaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new zrb(this, (byte) 9));
                return;
            }
            b0(new zrb(this, (byte) 10));
            this.F0.destroy(true, null);
            cm.E2(this.F0);
            ftb ftbVar2 = this.E0;
            if (ftbVar2 != null) {
                ftbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        l25 l25Var = this.Q0;
        if (l25Var == null) {
            return;
        }
        this.n.removeView(l25Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        j7b j7bVar = this.s2;
        if (j7bVar != null) {
            j7bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        ko8 ko8Var = this.F1;
        if (ko8Var == null) {
            return;
        }
        ko8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        etb etbVar = this.l0;
        if (textureView != null) {
            etbVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        ao8 ao8Var = this.I1;
        if (ao8Var != null) {
            etbVar.removeView(ao8Var);
            this.I1 = null;
        }
        co8 co8Var = this.J1;
        if (co8Var != null) {
            etbVar.removeView(co8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        vsb vsbVar = this.z1;
        if (vsbVar != null) {
            vsbVar.v0.removeAllViews();
            vsb vsbVar2 = this.z1;
            ke1 ke1Var = vsbVar2.O1;
            if (ke1Var != null) {
                ke1Var.b.f();
                le1 le1Var = ke1Var.c;
                if (le1Var != null) {
                    le1Var.e();
                    ke1Var.c = null;
                }
            }
            vsbVar2.s0.h();
            vsbVar2.v0.setVisibility(8);
            vsbVar2.u0.setVisibility(8);
            vsbVar2.i0.postRunnable(new us6((byte) 12));
            xb8 xb8Var = vsbVar2.S1;
            if (xb8Var != null) {
                xb8Var.dismiss();
            }
            jq2 jq2Var = vsbVar2.x1;
            if (jq2Var != null) {
                jq2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            nq9 nq9Var = this.A1;
            etb etbVar = this.l0;
            if (nq9Var != null) {
                etbVar.removeView(nq9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                etbVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                etbVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                etbVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                etbVar.removeView(view4);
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
        return this.b.getResources().getDrawable(2131231500);
    }
}
