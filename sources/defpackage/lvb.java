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
public final class lvb implements a38 {
    public static lvb K2;
    public String A0;
    public zr9 A1;
    public boolean A2;
    public TLRPC.InputPeer B0;
    public View B1;
    public utb B2;
    public ntb C0;
    public View C1;
    public f53 C2;
    public jp2 D0;
    public View D1;
    public final gub D2;
    public final avb E0;
    public View E1;
    public boolean E2;
    public rub F0;
    public sp8 F1;
    public boolean F2;
    public ff1 G0;
    public final qp8 G1;
    public boolean G2;
    public final bf6 H;
    public final zba H0;
    public TextureView H1;
    public wub H2;
    public ValueAnimator I;
    public final qxd I0;
    public ip8 I1;
    public float I2;
    public hvb J;
    public final rxd J0;
    public kp8 J1;
    public ValueAnimator J2;
    public float K;
    public final op2 K0;
    public File K1;
    public final RectF L;
    public final qxd L0;
    public ArrayList L1;
    public float M;
    public final np2 M0;
    public ArrayList M1;
    public boolean N;
    public final cne N0;
    public ArrayList N1;
    public float O;
    public boolean O0;
    public urb O1;
    public Float P;
    public boolean P0;
    public boolean P1;
    public boolean Q;
    public k35 Q0;
    public long Q1;
    public long R;
    public mx3 R0;
    public boolean R1;
    public boolean S;
    public final hn9 S0;
    public int S1;
    public final pp T;
    public final z71 T0;
    public boolean T1;
    public Runnable U;
    public final iub U0;
    public boolean U1;
    public nhe V;
    public final et4 V0;
    public boolean V1;
    public int W;
    public final et4 W0;
    public boolean W1;
    public int X;
    public final js5 X0;
    public float X1;
    public int Y;
    public final js5 Y0;
    public int Y1;
    public boolean Z;
    public final abf Z0;
    public boolean Z1;
    public final ua3 a;
    public boolean a0;
    public final ns5 a1;
    public boolean a2;
    public final Activity b;
    public boolean b0;
    public final bvb b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final FrameLayout c1;
    public String c2;
    public boolean d;
    public int d0;
    public final owd d1;
    public AnimatorSet d2;
    public boolean e;
    public int e0;
    public final tme e1;
    public boolean e2;
    public final WindowManager f;
    public int f0;
    public final j39 f1;
    public boolean f2;
    public final RectF g0;
    public final cvb g1;
    public boolean g2;
    public final WindowManager.LayoutParams h;
    public final RectF h0;
    public final hub h1;
    public boolean h2;
    private final Path i0;
    public final ww3 i1;
    public Runnable i2;
    public byte j0;
    public qj9 j1;
    public AnimatorSet j2;
    public int k0;
    public final tj9 k1;
    public lpb k2;
    public final zub l0;
    public qj9 l1;
    public boolean l2;
    public final FrameLayout m0;
    public ImageView m1;
    public AnimatorSet m2;
    public final kvb n;
    public final LinearLayout n0;
    public final ya1 n1;
    public ValueAnimator n2;
    public final FrameLayout o0;
    public final ns5 o1;
    public boolean o2;
    public final asb p0;
    public final ns5 p1;
    public wh6 p2;
    public final FrameLayout q0;
    public final ns5 q1;
    public j17 q2;
    public final evb r;
    public final et4 r0;
    public final ns5 r1;
    public ValueAnimator r2;
    public final gt4 s;
    public final nka s0;
    public final k39 s1;
    public z8b s2;
    public final i5b t0;
    public final u9e t1;
    public Boolean t2;
    public ptb u0;
    public ve1 u1;
    public wtb u2;
    public final po0 v0;
    public xub v1;
    public AnimatorSet v2;
    public boolean w;
    public final e30 w0;
    public yub w1;
    public boolean w2;
    public long x;
    public final u79 x0;
    public final owd x1;
    public int x2;
    public dvb y;
    public boolean y0;
    public final z71 y1;
    public ArrayList y2;
    public long z0;
    public qub z1;
    public ivb z2;

    public lvb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        ua3 ua3Var = new ua3();
        this.a = ua3Var;
        this.x = 0L;
        this.L = new RectF();
        this.Q = true;
        this.T = new pp((int[]) null);
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new Path();
        this.j0 = (byte) 0;
        this.k0 = -1;
        this.C0 = new ntb();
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
        lub lubVar = new lub(this);
        this.h2 = true;
        this.o2 = true;
        this.x2 = -1;
        this.D2 = new r35() {
            @Override
            public final void a(o35 o35Var, int[] iArr) {
                hn9 hn9Var = lvb.this.S0;
                if (hn9Var != null) {
                    hn9Var.h();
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
        an.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        kvb kvbVar = new kvb(this, activity);
        this.n = kvbVar;
        aub aubVar = new aub(this, (byte) 7);
        WeakHashMap weakHashMap = sne.a;
        kne.i(kvbVar, aubVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        gt4 gt4Var = new gt4(activity, windowManager, this.n, layoutParams);
        this.s = gt4Var;
        gt4Var.a(new uub(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        kvb kvbVar2 = this.n;
        evb evbVar = new evb(this, activity);
        this.r = evbVar;
        kvbVar2.addView(evbVar);
        evb evbVar2 = this.r;
        zub zubVar = new zub(this, activity);
        this.l0 = zubVar;
        evbVar2.addView(zubVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.v0 = new po0(this.l0);
        this.w0 = new Object();
        evb evbVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.m0 = frameLayout;
        evbVar3.addView(frameLayout);
        evb evbVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.o0 = frameLayout2;
        evbVar4.addView(frameLayout2);
        evb evbVar5 = this.r;
        asb asbVar = new asb((byte) 1, activity, this);
        this.p0 = asbVar;
        evbVar5.addView(asbVar);
        this.p0.setVisibility(8);
        this.p0.setAlpha(0.0f);
        evb evbVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.q0 = frameLayout3;
        evbVar6.addView(frameLayout3);
        q51.a(this.n, new d10((byte) 15));
        avb avbVar = new avb(this, activity, this.v0, this.r, ua3Var);
        this.E0 = avbVar;
        kvb kvbVar3 = this.n;
        Objects.requireNonNull(kvbVar3);
        avbVar.setCancelGestures(new tcb(kvbVar3, (byte) 29));
        this.E0.setResetState(new utb(this, (byte) 21));
        this.l0.addView(this.E0, tzg.e(-1, -1, 119));
        this.E0.setOnClickListener(new cub(this, (byte) 13));
        zub zubVar2 = this.l0;
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        zubVar2.setBackgroundColor(i2);
        zub zubVar3 = this.l0;
        sk skVar = joe.a;
        zubVar3.setOutlineProvider(new hoe(0, an.M(12.0f)));
        this.l0.setClipToOutline(true);
        utb utbVar = new utb(this, (byte) 22);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        d93 d93Var = d93.h;
        view.s = new go((View) view, 0L, 350L, d93Var);
        view.M = new s28(view, (byte) 28);
        view.y = utbVar;
        this.G1 = view;
        bvb bvbVar = new bvb(this, activity, this.v0, this.w0);
        this.b1 = bvbVar;
        bvbVar.setCollageView(this.E0);
        bvb bvbVar2 = this.b1;
        bvbVar2.w = new utb(this, (byte) 23);
        bvbVar2.setOnTapListener(new utb(this, (byte) 24));
        this.b1.setVisibility(8);
        bvb bvbVar3 = this.b1;
        bvbVar3.R = new utb(this, (byte) 25);
        this.l0.addView(bvbVar3, tzg.e(-1, -1, 119));
        this.l0.addView(this.G1, tzg.e(-1, -1, 119));
        kvb kvbVar4 = this.n;
        cvb cvbVar = new cvb(this, activity, kvbVar4, kvbVar4, this.r, ua3Var, this.v0);
        this.g1 = cvbVar;
        cvbVar.setAccount(i);
        this.g1.setUiBlurBitmap(new oga((byte) 26));
        q51.a(this.p0, new i00(this, (byte) 24));
        this.g1.setOnHeightUpdate(new vtb(this, (byte) 14));
        this.g1.setOnPeriodUpdate(new vtb(this, (byte) 5));
        long j = this.R;
        if (j != 0) {
            this.g1.setDialogId(j);
        }
        this.g1.setOnPremiumHint(new vtb(this, (byte) 6));
        this.g1.setOnKeyboardOpen(new vtb(this, (byte) 7));
        u79 u79Var = new u79((byte) 13, activity, this);
        this.x0 = u79Var;
        this.r.addView(u79Var);
        owd owdVar = new owd(activity, this.r, this.l0, ua3Var, this.v0);
        this.d1 = owdVar;
        owdVar.setOnTimelineClick(new utb(this, (byte) 17));
        this.d1.setOnHeightChange(new utb(this, (byte) 18));
        this.b1.setVideoTimelineView(this.d1);
        this.d1.setVisibility(8);
        this.d1.setAlpha(0.0f);
        this.d1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.c1 = frameLayout4;
        frameLayout4.addView(this.d1, tzg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        this.d1.setTimeHintContainer(this.c1);
        tme tmeVar = new tme(activity);
        this.e1 = tmeVar;
        tmeVar.setVisibility(8);
        this.e1.a(false);
        this.c1.addView(this.e1, tzg.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.p0.addView(this.c1, tzg.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.p0.addView(this.g1, tzg.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.E0.setTimelineView(this.d1);
        this.E0.setPreviewView(this.b1);
        owd owdVar2 = new owd(activity, this.r, this.l0, ua3Var, this.v0);
        this.x1 = owdVar2;
        owdVar2.b1 = true;
        owdVar2.setVisibility(8);
        this.x1.setAlpha(0.0f);
        this.p0.addView(this.x1, tzg.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        hub hubVar = new hub(this, activity, ua3Var, this.v0);
        this.h1 = hubVar;
        hubVar.setVisibility(8);
        this.p0.addView(this.h1, tzg.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.r0 = imageView;
        imageView.setContentDescription(qo6.M0(2131754874, null));
        et4 et4Var = this.r0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        et4Var.setScaleType(scaleType);
        this.r0.setImageResource(2131232292);
        et4 et4Var2 = this.r0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        et4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.r0.setBackground(ord.d0(553648127, 1, -1));
        this.r0.setOnClickListener(new cub(this, (byte) 2));
        this.m0.addView(this.r0, tzg.e(56, 56, 51));
        this.s.a(this.r0);
        nka nkaVar = new nka(activity, i);
        this.s0 = nkaVar;
        nkaVar.a(false, false);
        this.s0.setOnClickListener(new n69(this, activity, (byte) 29));
        this.m0.addView(this.s0, tzg.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        i5b i5bVar = new i5b(activity);
        this.t0 = i5bVar;
        i5bVar.setTextSize(20);
        this.t0.setGravity(19);
        this.t0.setTextColor(-1);
        this.t0.setTypeface(an.o());
        this.t0.l(qo6.M0(2131745917, null), false);
        this.t0.getPaint().setShadowLayer(an.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.t0.setAlpha(0.0f);
        this.t0.setVisibility(8);
        this.t0.setEllipsizeByGradient(true);
        this.t0.setRightPadding(an.M(144.0f));
        this.m0.addView(this.t0, tzg.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.n0 = linearLayout;
        linearLayout.setOrientation(0);
        this.n0.setGravity(5);
        this.m0.addView(this.n0, tzg.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vtb vtbVar = new vtb(this, (byte) 8);
        kvb kvbVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = vtbVar;
        imageView2.a = i;
        imageView2.b = kvbVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(ord.d0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new pk3(imageView2, (byte) 6));
        imageView2.f = new lm2(an.M(18.0f), an.M(2.0f), -1);
        imageView2.d();
        this.i1 = imageView2;
        ns5 ns5Var = new ns5(activity, 1);
        ns5Var.p(1.0f, -71.0f);
        ns5Var.d = 2000L;
        ns5Var.b0 = false;
        ns5Var.L.r(true, false);
        this.o1 = ns5Var;
        ns5Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.o1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.k1 = imageView3;
        imageView3.setScaleType(scaleType);
        tj9 tj9Var = this.k1;
        urb urbVar = this.O1;
        if (urbVar != null && urbVar.Y) {
            i3 = 2131231772;
        } else {
            i3 = 2131231763;
        }
        tj9Var.setImageResource(i3);
        this.k1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.k1.setBackground(ord.d0(553648127, 1, -1));
        this.k1.setOnClickListener(new cub(this, (byte) 3));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        ya1 ya1Var = new ya1(activity);
        this.n1 = ya1Var;
        ya1Var.setBackground(ord.d0(553648127, 1, -1));
        this.n1.setVisibility(8);
        this.n1.setAlpha(0.0f);
        this.n1.setOnClickListener(new cub(this, (byte) 4));
        this.n0.addView(this.n1, tzg.r(46, 56, 53));
        this.n0.addView(this.k1, tzg.r(46, 56, 53));
        this.n0.addView(this.i1, tzg.e(46, 56, 53));
        qxd qxdVar = new qxd(activity);
        this.I0 = qxdVar;
        qxdVar.setBackground(ord.d0(553648127, 1, -1));
        this.I0.setOnClickListener(new cub(this, (byte) 5));
        this.I0.setOnLongClickListener(new yu(this, (byte) 19));
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.s.a(this.I0);
        this.m0.addView(this.I0, tzg.e(56, 56, 53));
        rxd rxdVar = new rxd(activity);
        this.J0 = rxdVar;
        rxdVar.setContentDescription(qo6.M0(2131754882, null));
        this.J0.setOnClickListener(new cub(this, (byte) 6));
        boolean g0 = qy3.g0(activity);
        rxd rxdVar2 = this.J0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        rxdVar2.setVisibility(i4);
        rxd rxdVar3 = this.J0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        rxdVar3.setAlpha(f);
        this.s.a(this.J0);
        this.m0.addView(this.J0, tzg.e(56, 56, 53));
        ?? qxdVar2 = new qxd(activity);
        this.K0 = qxdVar2;
        qxdVar2.setContentDescription(qo6.M0(2131754891, null));
        this.K0.setBackground(ord.d0(553648127, 1, -1));
        if (this.D0 == null) {
            this.D0 = (jp2) jp2.a().get(6);
        }
        this.K0.setOnClickListener(new cub(this, (byte) 7));
        this.K0.a(new kp2(this.D0, false), false);
        this.K0.setSelected(false);
        this.K0.setVisibility(0);
        this.K0.setAlpha(1.0f);
        this.s.a(this.K0);
        this.m0.addView(this.K0, tzg.e(56, 56, 53));
        qxd qxdVar3 = new qxd(activity);
        this.L0 = qxdVar3;
        qxdVar3.setContentDescription(qo6.M0(2131754890, null));
        this.L0.setBackground(ord.d0(553648127, 1, -1));
        this.L0.a(new kp2(new jp2("../../.."), true), false);
        this.L0.setVisibility(8);
        this.L0.setAlpha(0.0f);
        this.L0.setOnClickListener(new cub(this, (byte) 8));
        this.s.a(this.L0);
        this.m0.addView(this.L0, tzg.e(56, 56, 53));
        np2 np2Var = new np2(activity, this.s);
        this.M0 = np2Var;
        np2Var.a.B0(6);
        this.M0.setSelected((jp2) null);
        this.M0.setOnLayoutClick(new vtb(this, (byte) 9));
        this.m0.addView(this.M0, tzg.e(-1, 56, 53));
        ns5 ns5Var2 = new ns5(activity, 1);
        ns5Var2.p(1.0f, -20.0f);
        ns5Var2.d = 5000L;
        ns5Var2.j(true);
        ns5Var2.v(qo6.M0(2131744166, null));
        ns5Var2.u0 = new wbb((byte) 4);
        this.p1 = ns5Var2;
        ns5Var2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.p1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ns5 ns5Var3 = new ns5(activity, 2);
        ns5Var3.p(0.0f, 28.0f);
        ns5Var3.d = 5000L;
        ns5Var3.r(true);
        this.q1 = ns5Var3;
        this.m0.addView(ns5Var3, tzg.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ns5 ns5Var4 = new ns5(activity, 1);
        ns5Var4.p(1.0f, -20.0f);
        ns5Var4.d = 5000L;
        ns5Var4.v(qo6.M0(2131744154, null));
        this.r1 = ns5Var4;
        ns5Var4.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        this.m0.addView(this.r1, tzg.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new go((View) view2, 0L, 250L, d93Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        hp hpVar = new hp(false, true, true);
        view2.c = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.w(an.M(13.0f));
        hpVar.u(-1);
        hpVar.x(an.o());
        hpVar.setCallback(view2);
        hpVar.b = 1;
        view2.a(0L, false);
        this.N0 = view2;
        i0(false, false);
        this.m0.addView(this.N0, tzg.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.N0);
        MediaController.M();
        hn9 hn9Var = new hn9(activity);
        this.S0 = hn9Var;
        hn9Var.setDelegate(lubVar);
        hn9 hn9Var2 = this.S0;
        if (this.S1 == 1) {
            z = true;
        } else {
            z = false;
        }
        hn9Var2.r0 = -1.0f;
        hn9Var2.s0 = z;
        hn9Var2.invalidate();
        this.o0.addView(this.S0, tzg.e(-1, 100, 87));
        this.s.a(this.S0);
        hn9 hn9Var3 = this.S0;
        if (this.E0.i()) {
            f2 = this.E0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        hn9Var3.e(true, f2);
        z71 z71Var = new z71(ua3Var, activity, true);
        this.T0 = z71Var;
        z71Var.setRoundRadius(24);
        this.T0.setColor(-2473124);
        this.T0.i(qo6.M0(2131748427, null), false, true);
        this.T0.setAlpha(0.0f);
        this.T0.setScaleX(0.8f);
        this.T0.setScaleY(0.8f);
        this.T0.setVisibility(8);
        this.o0.addView(this.T0, tzg.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.T0.setOnClickListener(new cub(this, (byte) 9));
        ns5 ns5Var5 = new ns5(activity, 3);
        ns5Var5.r(true);
        ns5Var5.v(qo6.M0(2131744164, null));
        ns5Var5.h = an.M(320.0f);
        ns5Var5.d = 5000L;
        ns5Var5.O = Layout.Alignment.ALIGN_CENTER;
        this.a1 = ns5Var5;
        this.o0.addView(ns5Var5, tzg.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        abf abfVar = new abf(activity);
        this.Z0 = abfVar;
        abfVar.Q = false;
        abfVar.setAlpha(0.0f);
        this.o0.addView(this.Z0, tzg.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.Z0.setDelegate(new aub(this, (byte) 8));
        abf abfVar2 = this.Z0;
        this.X1 = 0.0f;
        abfVar2.b(false, 0.0f);
        zba zbaVar = new zba(activity, i, new utb(this, (byte) 20));
        this.H0 = zbaVar;
        zbaVar.c = new vtb(this, (byte) 10);
        this.o0.addView(zbaVar, tzg.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        iub iubVar = new iub(this, activity);
        this.U0 = iubVar;
        iubVar.setOnSwitchModeListener(new vtb(this, (byte) 11));
        this.U0.setOnSwitchingModeListener(new vtb(this, (byte) 12));
        this.q0.addView(this.U0, tzg.e(-1, 48, 55));
        this.s.a(this.U0);
        ?? imageView4 = new ImageView(activity);
        this.V0 = imageView4;
        imageView4.setContentDescription(qo6.M0(2131754747, null));
        this.V0.setImageResource(2131232806);
        this.V0.setScaleType(scaleType);
        this.V0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.V0.setBackground(ord.d0(553648127, 1, -1));
        this.q0.addView(this.V0, tzg.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.V0);
        this.V0.setOnClickListener(new cub(this, (byte) 10));
        ?? imageView5 = new ImageView(activity);
        this.W0 = imageView5;
        imageView5.setContentDescription(qo6.M0(2131748429, null));
        this.W0.setImageResource(2131232807);
        this.W0.setScaleType(scaleType);
        this.W0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.W0.setBackground(ord.d0(553648127, 1, -1));
        this.q0.addView(this.W0, tzg.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.W0);
        this.W0.setOnClickListener(new cub(this, (byte) 11));
        js5 js5Var = new js5(activity);
        this.X0 = js5Var;
        this.q0.addView(js5Var, tzg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.X0);
        js5 js5Var2 = new js5(activity);
        this.Y0 = js5Var2;
        js5Var2.a.t(qo6.M0(2131744153, null), false, true);
        js5Var2.invalidate();
        this.Y0.setAlpha(0.0f);
        this.q0.addView(this.Y0, tzg.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.Y0);
        z71 z71Var2 = new z71(ua3Var, activity, true);
        z71Var2.setRoundRadius(24);
        this.y1 = z71Var2;
        z71Var2.setVisibility(8);
        this.y1.setAlpha(0.0f);
        this.y1.i(qo6.M0(2131744139, null), false, true);
        this.y1.setOnClickListener(new cub(this, (byte) 12));
        this.q0.addView(this.y1, tzg.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, tzg.e(-1, -1, 119));
        frameLayout5.a(0, 2131231752, qo6.M0(2131754809, null));
        frameLayout5.a(2, 2131232299, qo6.M0(2131754751, null));
        frameLayout5.a(1, 2131232301, qo6.M0(2131754802, null));
        frameLayout5.a(3, 2131231742, qo6.M0(2131751622, null));
        frameLayout5.a(4, 2131232298, qo6.M0(2131754806, null));
        String M0 = qo6.M0(2131745196, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        i39 i39Var = new i39(frameLayout5, activity, M0, true);
        frameLayout5.c = i39Var;
        i39Var.setContentDescription(qo6.M0(2131745196, null));
        frameLayout5.addView(frameLayout5.c, tzg.c(-2.0f, -2));
        frameLayout5.e();
        this.f1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.f1.setOnClickListener(new vtb(this, (byte) 13));
        this.q0.addView(this.f1, tzg.e(-1, 52, 23));
        u9e u9eVar = new u9e(activity);
        this.t1 = u9eVar;
        u9eVar.setAlpha(0.0f);
        this.t1.setVisibility(8);
        this.l0.addView(this.t1, tzg.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        k39 k39Var = new k39(activity, i, ua3Var);
        this.s1 = k39Var;
        this.l0.addView(k39Var, tzg.e(-1, -1, 119));
        m0(false);
    }

    public static lvb D(Activity activity, int i) {
        lvb lvbVar = K2;
        if (lvbVar != null && (lvbVar.b != activity || lvbVar.c != i)) {
            lvbVar.p(false);
            lvbVar = null;
            K2 = null;
        }
        if (lvbVar == null) {
            lvb lvbVar2 = new lvb(activity, i);
            K2 = lvbVar2;
            return lvbVar2;
        }
        return lvbVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = w50.e(context, 2131232804);
        int M = an.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new vub(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        lvb lvbVar = K2;
        if (lvbVar != null) {
            lvbVar.p(false);
        }
        K2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.M1;
        if (arrayList != null) {
            return arrayList.size();
        }
        urb urbVar = this.O1;
        if (urbVar != null) {
            return urbVar.r();
        }
        return 1;
    }

    public final String B() {
        rub rubVar = this.F0;
        if (rubVar != null && rubVar.getCameraSession() != null) {
            if (this.F0.isFrontface() && !this.F0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.y2.get(this.x2);
            }
            return this.F0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final mx3 C() {
        if (this.R0 == null) {
            mx3 mx3Var = new mx3(this.b);
            this.R0 = mx3Var;
            this.o0.addView(mx3Var, tzg.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.R0;
    }

    public final String E() {
        int i;
        rub rubVar = this.F0;
        if (rubVar != null && rubVar.getCameraSession() != null) {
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
            qj9 qj9Var = new qj9(2131624252, an.M(28.0f), an.M(28.0f), true, null);
            this.l1 = qj9Var;
            qj9Var.h = true;
            urb urbVar = this.O1;
            if (urbVar != null && urbVar.y0) {
                qj9Var.I(35);
                this.l1.L(36);
            } else {
                qj9Var.L(0);
                this.l1.I(0);
            }
            this.l1.d0 = true;
            int u0 = ord.u0(ord.D9, this.a);
            this.l1.M(u0, "Sunny");
            this.l1.M(u0, "Path 6");
            this.l1.M(u0, "Path");
            this.l1.M(u0, "Path 5");
            this.l1.j();
            ImageView imageView = new ImageView(this.b);
            this.m1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.m1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.m1.setBackground(ord.d0(553648127, 1, -1));
            this.m1.setOnClickListener(new cub(this, (byte) 14));
            this.m1.setVisibility(8);
            this.m1.setImageDrawable(this.l1);
            this.m1.setAlpha(0.0f);
            this.n0.addView(this.m1, 0, tzg.r(46, 56, 53));
        }
        return this.m1;
    }

    public final void G() {
        qub qubVar = this.z1;
        if (qubVar == null) {
            return;
        }
        this.z2 = null;
        qubVar.getTopLayout().setAlpha(0.0f);
        this.z1.getTopLayout().setTranslationY(-an.M(16.0f));
        this.z1.getBottomLayout().setAlpha(0.0f);
        this.z1.getBottomLayout().setTranslationY(an.M(48.0f));
        this.z1.getWeightChooserView().setTranslationX(-an.M(32.0f));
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
        k35 k35Var;
        if (!this.a0 && (k35Var = this.Q0) != null) {
            if (k35Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (an.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + an.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.W1 && this.O1 != null) {
            lpb lpbVar = this.k2;
            if (lpbVar != null) {
                an.r(lpbVar);
            }
            this.l2 = true;
            this.W1 = true;
            this.k2 = new lpb(this, runnable, (byte) 20);
            bvb bvbVar = this.b1;
            bvbVar.setAlpha(0.0f);
            bvbVar.setVisibility(0);
            bvbVar.n(this.O1, this.k2, j);
            bvbVar.q(this.O1, false);
            an.i3(this.k2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.L():boolean");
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
        hn9 hn9Var = this.S0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            hn9Var.setVisibility(8);
            this.Z0.setVisibility(8);
            this.U0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        cvb cvbVar = this.g1;
        asb asbVar = this.p0;
        if (i == 2) {
            this.x1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            asbVar.setVisibility(i8);
            cvbVar.setVisibility(8);
            this.y1.setVisibility(8);
        }
        tme tmeVar = this.e1;
        bvb bvbVar = this.b1;
        if (i == 1) {
            this.f1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            asbVar.setVisibility(i5);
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
            bvbVar.setVisibility(i6);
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
            u9e u9eVar = this.t1;
            u9eVar.setAlpha(0.0f);
            u9eVar.setVisibility(8);
            tmeVar.setVisibility(8);
            this.L1 = null;
            this.M1 = null;
            this.N1 = null;
        }
        qp8 qp8Var = this.G1;
        if (i2 == 1) {
            urb urbVar = this.O1;
            if (urbVar == null || !urbVar.n) {
                t();
                G();
            }
            if (qp8Var != null) {
                qp8Var.setAllowTouch(false);
            }
            bvbVar.x(2, false);
            bvbVar.x(3, false);
            bvbVar.x(4, false);
            bvbVar.x(5, false);
            bvbVar.x(7, false);
            urb urbVar2 = this.O1;
            j = 0;
            if (urbVar2 != null && urbVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            tmeVar.setVisibility(i4);
            asbVar.setAlpha(1.0f);
            asbVar.setTranslationY(0.0f);
            urb urbVar3 = this.O1;
            if (urbVar3 == null || urbVar3.J0 == 0) {
                i9 = 0;
            }
            cvbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.Z1) {
            C().setVisibility(0);
            mx3 C = C();
            C.r.f(true, 0.0f);
            C.a(true);
            bg3 bg3Var = C.h;
            if (bg3Var != null) {
                an.r(bg3Var);
            }
            bg3 bg3Var2 = new bg3(C, (byte) 20);
            C.h = bg3Var2;
            an.i3(bg3Var2, 3500L);
            hn9Var.h();
        }
        this.Z1 = false;
        if (qp8Var != null) {
            if (i2 == 1 && ((i3 = this.k0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            qp8Var.setAllowTouch(z2);
        }
        if (cvbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            cvbVar.h0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            q57.e0(i10).E(0);
            q57.e0(i10).Z0(false, true, false, 0);
            q57.e0(i10).Z0(false, true, false, 2);
            npb S1 = kq7.w1(i10).S1();
            if (S1.Q == j) {
                S1.R();
            }
            kq7.w1(i10).S1().T();
        }
    }

    public final void N(int r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.N) {
            zub zubVar = this.l0;
            zubVar.setAlpha(1.0f);
            zubVar.setTranslationX(0.0f);
            zubVar.setTranslationY(0.0f);
            this.m0.setAlpha(1.0f);
            this.o0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.j0 == 2) {
                this.y1.setAlpha(1.0f);
            }
        }
        utb utbVar = this.B2;
        if (utbVar != null) {
            utbVar.run();
            this.B2 = null;
        } else {
            P();
        }
        urb urbVar = this.O1;
        if (urbVar != null) {
            if (urbVar.n) {
                t();
                G();
                r();
            } else if (urbVar.u) {
                if (urbVar.K) {
                    this.b1.t(urbVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        xr9 xr9Var;
        int i;
        if (this.j0 == 0) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.B2 = new utb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null) {
            cvbVar.f.v();
        }
        hn9 hn9Var = this.S0;
        if (hn9Var != null) {
            hn9Var.h();
        }
        k39 k39Var = this.s1;
        if (k39Var != null) {
            npb S1 = kq7.w1(k39Var.a).S1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) S1.i.f(mfe.h(S1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            k39Var.b = S1.b.m() + i + 1;
            k39Var.c.invalidate();
        }
        qub qubVar = this.z1;
        if (qubVar != null && (xr9Var = qubVar.s0.d) != null) {
            xr9Var.postRunnable(xr9Var.x);
        }
        bvb bvbVar = this.b1;
        if (bvbVar != null) {
            bvbVar.x(0, false);
        }
        rx3 rx3Var = kq7.w1(this.c).S1().w;
        if (!rx3Var.c && !rx3Var.d) {
            rx3Var.d = true;
            nx3 nx3Var = new nx3(rx3Var, (byte) 1);
            at7 b0 = at7.b0(rx3Var.a);
            b0.a.b(new pn7((Object) b0, false, (Object) nx3Var, (byte) 18));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        qub qubVar;
        xub xubVar;
        yub yubVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        qub qubVar2;
        if (i2 == 0) {
            this.r0.setVisibility(8);
        }
        if (i == 0 && (qubVar2 = this.z1) != null) {
            qubVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (qubVar = this.z1) != null) {
            qubVar.H0.setLayerType(0, null);
        }
        qp8 qp8Var = this.G1;
        if (qp8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            qp8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            xub xubVar2 = this.v1;
            if (xubVar2 != null) {
                xubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (xubVar = this.v1) != null) {
            xubVar.setVisibility(8);
            this.v1.setAppearProgress(0.0f);
            xub xubVar3 = this.v1;
            xubVar3.y = null;
            b83 b83Var = xubVar3.f;
            b83Var.P = null;
            b83Var.d = null;
            b83Var.N = false;
            xubVar3.d.setVisibility(8);
            xubVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            yub yubVar2 = this.w1;
            if (yubVar2 != null) {
                yubVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (yubVar = this.w1) != null) {
            yubVar.setVisibility(8);
            this.w1.setAppearProgress(0.0f);
            yub yubVar3 = this.w1;
            yubVar3.b = null;
            b83 b83Var2 = yubVar3.h;
            b83Var2.P = null;
            b83Var2.d = null;
            b83Var2.N = false;
            yubVar3.e.setVisibility(8);
            yubVar3.setVisibility(8);
        }
    }

    public final void R(gvb gvbVar) {
        xz n;
        kvb kvbVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (kq7.w1(i).B2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        this.w0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (kvbVar = this.n) != null && kvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, kvbVar, layoutParams);
            windowManager.addView(kvbVar, layoutParams);
            g0();
        }
        this.E0.setCameraThumb(z());
        if (this.z0 == 0 && (n = kq7.w1(i).S1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.L;
        if (gvbVar != null) {
            this.J = gvbVar;
            this.N = gvbVar.a;
            rectF.set(gvbVar.c);
            this.K = gvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = an.q;
            rectF.set(0.0f, an.M(100.0f), point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z = this.N;
        if (!z && z) {
            i2 = -14737633;
        }
        this.l0.setBackgroundColor(i2);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        e(1.0f, true, new utb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void S(fvb fvbVar, urb urbVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (kq7.w1(i2).B2()) {
            i5.b(i2);
            return;
        }
        this.y0 = false;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.O1 = urbVar;
        this.S1 = urbVar.K ? 1 : 0;
        this.w0.g = false;
        RectF rectF = this.L;
        if (fvbVar != null) {
            this.J = fvbVar;
            this.N = fvbVar.a;
            rectF.set(fvbVar.c);
            this.K = fvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = an.q;
            rectF.set(0.0f, an.M(100.0f), point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z = this.N;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.l0.setBackgroundColor(i);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        urb urbVar2 = this.O1;
        if (urbVar2 != null) {
            this.g1.setText(urbVar2.C0);
        }
        K(new utb(this, (byte) 2), j);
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
        y66 y66Var;
        bvb bvbVar = this.b1;
        if (bvbVar != null) {
            bvbVar.x(4, true);
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null && (y66Var = cvbVar.Y0) != null) {
            y66Var.v();
            cvbVar.Y0 = null;
        }
        w19 w19Var = new w19((e) new sub(this, (byte) 1), 14, false);
        w19Var.setOnDismissListener(new eub(this, (byte) 1));
        w19Var.show();
    }

    public final void U(fvb fvbVar, urb urbVar) {
        int i;
        boolean z;
        int i2;
        xz n;
        kvb kvbVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (kq7.w1(i3).B2()) {
            i5.b(i3);
            return;
        }
        this.y0 = true;
        this.e = false;
        this.G2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (kvbVar = this.n) != null && kvbVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            an.x3(windowManager, kvbVar, layoutParams);
            windowManager.addView(kvbVar, layoutParams);
            g0();
        }
        this.O1 = urbVar;
        rtb.a(i3, urbVar);
        urb urbVar2 = this.O1;
        if (urbVar2 != null && urbVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.S1 = i;
        if (urbVar2 != null && urbVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.w0.g = z;
        if (this.z0 == 0 && (n = kq7.w1(i3).S1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.L;
        if (fvbVar != null) {
            this.J = fvbVar;
            this.N = fvbVar.a;
            rectF.set(fvbVar.c);
            this.K = fvbVar.b;
            this.J.e();
        } else {
            this.N = false;
            Point point = an.q;
            rectF.set(0.0f, an.M(100.0f), point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
        }
        evb evbVar = this.r;
        evbVar.c();
        boolean z2 = this.N;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.l0.setBackgroundColor(i2);
        evbVar.setTranslationX(0.0f);
        evbVar.setTranslationY(0.0f);
        evbVar.b(0.0f);
        evbVar.setScaleX(1.0f);
        evbVar.setScaleY(1.0f);
        this.O = 0.0f;
        an.i2(this.b);
        urb urbVar3 = this.O1;
        if (urbVar3 != null) {
            this.g1.setText(urbVar3.C0);
        }
        this.f1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new utb(this, (byte) 26));
        b();
        this.z0 = 0L;
        this.A0 = "";
    }

    public final void V() {
        zr9 zr9Var = this.A1;
        if (zr9Var != null) {
            zr9Var.bringToFront();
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
        u9e u9eVar = this.t1;
        if (u9eVar != null) {
            u9eVar.bringToFront();
        }
        qp8 qp8Var = this.G1;
        if (qp8Var != null) {
            qp8Var.bringToFront();
        }
        ip8 ip8Var = this.I1;
        if (ip8Var != null) {
            ip8Var.bringToFront();
        }
        kp8 kp8Var = this.J1;
        if (kp8Var != null) {
            kp8Var.bringToFront();
        }
        k39 k39Var = this.s1;
        if (k39Var != null) {
            k39Var.bringToFront();
        }
        ve1 ve1Var = this.u1;
        if (ve1Var != null) {
            ve1Var.bringToFront();
        }
    }

    public final void W(urb urbVar, boolean z) {
        File file;
        View view;
        float f;
        urb urbVar2;
        boolean z2;
        int i;
        if (urbVar != null && this.b1.getWidth() > 0 && this.b1.getHeight() > 0) {
            if (z) {
                file = urbVar.O0;
            } else {
                file = urbVar.N0;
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
            an.n0 = true;
            view.draw(canvas);
            an.n0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            oje textureView = this.b1.getTextureView();
            if (urbVar.K && !urbVar.u && textureView != null) {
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
            File file2 = urbVar.Q0;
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
                    mk4.g(e, true);
                }
            }
            File file3 = urbVar.P0;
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
                    mk4.g(e2, true);
                }
            }
            qub qubVar = this.z1;
            if (qubVar != null && qubVar.v0 != null) {
                canvas.save();
                canvas.scale(f, f);
                qub qubVar2 = this.z1;
                qubVar2.m0 = true;
                od8 od8Var = qubVar2.v0;
                od8Var.a = true;
                od8Var.draw(canvas);
                qub qubVar3 = this.z1;
                qubVar3.v0.a = false;
                qubVar3.m0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = urb.w(this.c, "jpg");
            if (z) {
                urbVar2 = urbVar;
                z2 = z;
                Utilities.g.b(new io7(this, createBitmap, z2, w, urbVar2, (byte) 23));
            } else {
                urbVar2 = urbVar;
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
                    mk4.g(e3, true);
                }
            }
            if (!z2) {
                urbVar2.N0 = w;
            }
            urbVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        xz n;
        int size;
        char c;
        View[] viewPages;
        sce[] sceVarArr;
        ptb ptbVar = this.u0;
        BitmapDrawable bitmapDrawable = null;
        if (ptbVar != null) {
            ptbVar.dismiss();
            this.u0 = null;
        }
        boolean z = this.R1;
        oz0 oz0Var = oz0.APP_ERROR;
        if (z) {
            ww3 ww3Var = this.i1;
            ww3Var.getClass();
            ww3Var.c(qo6.N0("VideoConvertFail"));
            oz0Var.a();
            i39 i39Var = this.f1.c;
            int i = -this.Y1;
            this.Y1 = i;
            an.F3(i, i39Var, null);
            return;
        }
        cvb cvbVar = this.g1;
        if (cvbVar != null && cvbVar.o()) {
            oz0Var.a();
            ip ipVar = cvbVar.w;
            int i2 = -this.Y1;
            this.Y1 = i2;
            an.F3(i2, ipVar, null);
            cvbVar.e();
            return;
        }
        urb urbVar = this.O1;
        int i3 = this.c;
        if ((urbVar == null || (!urbVar.g && urbVar.J0 == 0)) && (n = kq7.w1(i3).j0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.O1.D0 = kq7.w1(i3).s5();
        ua3 ua3Var = this.a;
        char c2 = 1;
        if (cvbVar != null && !this.O1.D0) {
            CharSequence text = cvbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((hqd[]) spannable.getSpans(0, text.length(), hqd.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new x51(this.n, ua3Var).Q(2131624361, 36, an.S2(qo6.M0(2131744031, null), ord.Rc, 0, new fub(this, (byte) 1), ua3Var)).k(true);
                    int i4 = -this.Y1;
                    this.Y1 = i4;
                    an.F3(i4, cvbVar, null);
                    return;
                }
            }
        }
        urb urbVar2 = this.O1;
        if (!urbVar2.g && urbVar2.J0 == 0) {
            if (this.R != 0) {
                urbVar2.v0 = kq7.w1(i3).n1(this.R);
            }
            bvb bvbVar = this.b1;
            bvbVar.x(3, true);
            ptb ptbVar2 = new ptb(this.b, this.O1.I0, ua3Var);
            ptbVar2.N0(this.O1.E0);
            ptbVar2.M0(this.O1.v0);
            ptbVar2.y1 = this.Q;
            ptbVar2.N1 = new vtb(this, (byte) 15);
            ptbVar2.A0(!this.E0.i());
            ArrayList arrayList = this.M1;
            if (arrayList == null) {
                size = this.O1.r();
            } else {
                size = arrayList.size();
            }
            ptbVar2.J0(size);
            ptbVar2.H0(false);
            CharSequence text2 = cvbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (sce sceVar : (sce[]) ((Spanned) text2).getSpans(0, text2.length(), sce.class)) {
                    if (sceVar != null) {
                        try {
                            TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(Long.parseLong(sceVar.getURL())));
                            if (b2 != null && !zfe.D(b2) && zfe.p(b2) != null && !arrayList2.contains(b2)) {
                                arrayList2.add(zfe.p(b2));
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
                            TLObject g2 = kq7.w1(i3).g2(charSequence);
                            if (g2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) g2;
                                if (!user.bot && !zfe.D(user) && user.id != 777000 && !zfe.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject g22 = kq7.w1(i3).g2(charSequence2);
                    if (g22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) g22;
                        if (!user2.bot && !zfe.D(user2) && user2.id != 777000 && !zfe.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            ptbVar2.L1 = arrayList2;
            ptbVar2.P1 = new vtb(this, (byte) 16);
            ptbVar2.Q1 = new vtb(this, (byte) 17);
            ptbVar2.M1 = new aub(this, (byte) 11);
            this.u0 = ptbVar2;
            urb urbVar3 = this.O1;
            if (urbVar3.K) {
                if (bvbVar != null && !urbVar3.f0 && this.j0 != 2) {
                    urbVar3.e0 = bvbVar.getCurrentPosition();
                    qhe vtbVar = new vtb(this, (byte) 18);
                    View view = this.A1;
                    View view2 = this.D1;
                    View[] viewArr = new View[3];
                    viewArr[0] = bvbVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    bvbVar.g(vtbVar, viewArr);
                }
                ptb ptbVar3 = this.u0;
                Bitmap bitmap = this.O1.g0;
                utb utbVar = new utb(this, (byte) 27);
                if (bitmap != null) {
                    ptbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                ptbVar3.U1 = bitmapDrawable;
                ptbVar3.V1 = utbVar;
                zt1 zt1Var = ptbVar3.k1;
                if (zt1Var != null) {
                    for (View view3 : zt1Var.getViewPages()) {
                        if (view3 instanceof ktb) {
                            ktb ktbVar = (ktb) view3;
                            ktbVar.h(false);
                            ktbVar.f(false);
                        }
                    }
                }
            }
            this.u0.setOnDismissListener(new eub(this, (byte) 0));
            this.u0.show();
            return;
        }
        urbVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(hvb hvbVar) {
        int i = 0;
        RectF rectF = this.L;
        if (hvbVar != null) {
            this.J = hvbVar;
            this.N = hvbVar.a;
            rectF.set(hvbVar.c);
            this.K = hvbVar.b;
        } else {
            this.J = null;
            this.N = false;
            Point point = an.q;
            rectF.set(0.0f, an.M(100.0f), point.x, an.M(100.0f) + point.y);
            this.K = an.M(8.0f);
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
                    kr2 kr2Var = new kr2(new ColorDrawable(-14540254), mutate);
                    int M = an.M(64.0f);
                    int M2 = an.M(64.0f);
                    kr2Var.e = M;
                    kr2Var.f = M2;
                    this.E0.setCameraThumb(kr2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = ord.F5;
                        alertDialog$Builder.l(2131624137, 72, ord.v0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder X2 = an.X2(qo6.M0(2131746873, null));
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = X2;
                        alertDialog$Builder.j(qo6.M0(2131746865, null), new aub(this, (byte) 5));
                        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
                        dfVar.show();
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
                    CameraController.getInstance().initCamera(new utb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = s35.a().c;
        gub gubVar = this.D2;
        if (!arrayList.contains(gubVar)) {
            arrayList.add(gubVar);
        }
        int i = this.c;
        e38.f(i).a(this, e38.H5);
        e38.f(i).a(this, e38.e3);
    }

    public final void b0(Runnable runnable) {
        rub rubVar = this.F0;
        if (rubVar != null && rubVar.getTextureView() != null) {
            try {
                Utilities.i.b(new yob(this, this.F0.getTextureView().getBitmap(), runnable, (byte) 7));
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
        evb evbVar = this.r;
        float f = evbVar.a;
        float f2 = evbVar.b;
        evbVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.n2 = ofFloat;
        ofFloat.addUpdateListener(new d12(this, f, f2, (byte) 9));
        this.n2.setDuration(340L);
        this.n2.setInterpolator(d93.h);
        this.n2.addListener(new nub(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new pub(this, (byte) 1)).setListener(new oy(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(d93.h).start();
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
        mx3 mx3Var;
        this.O0 = z;
        Boolean bool = this.t2;
        if (bool == null || bool.booleanValue() != z) {
            k35 k35Var = this.Q0;
            if (k35Var == null) {
                if (z) {
                    s(false);
                }
                k35Var = this.Q0;
                if (k35Var == null) {
                    return;
                }
            }
            if (k35Var.b0) {
                this.u2 = new wtb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.r2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r2 = null;
            }
            z8b z8bVar = this.s2;
            if (z8bVar != null) {
                z8bVar.d();
                this.s2 = null;
            }
            k35 k35Var2 = this.Q0;
            if (k35Var2 == null) {
                if (z) {
                    s(false);
                }
                k35Var2 = this.Q0;
                if (k35Var2 == null) {
                    return;
                }
            }
            k35Var2.O = false;
            if (z && (mx3Var = this.R0) != null) {
                mx3Var.a(false);
            }
            int i2 = 4;
            evb evbVar = this.r;
            if (evbVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                evbVar.setImportantForAccessibility(i);
            }
            k35 k35Var3 = this.Q0;
            if (z) {
                i2 = 0;
            }
            k35Var3.setImportantForAccessibility(i2);
            this.t2 = Boolean.valueOf(z);
            float translationY = this.Q0.getTranslationY();
            kvb kvbVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (kvbVar.getHeight() - this.Q0.h()) + (an.n * 2.5f);
            }
            kvbVar.getHeight();
            k35 k35Var4 = this.Q0;
            k35Var4.O = !z;
            if (this.n2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.o2 = z2;
            if (z) {
                z8b z8bVar2 = new z8b(k35Var4, z8b.p, height);
                this.s2 = z8bVar2;
                z8bVar2.m.a(0.75f);
                this.s2.m.b(350.0f);
                this.s2.a(new j52(this, height, (byte) 2));
                this.s2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.r2 = ofFloat;
                ofFloat.addUpdateListener(new bub(this, (byte) 0));
                this.r2.addListener(new nub(this, (byte) 1));
                this.r2.setDuration(450L);
                this.r2.setInterpolator(d93.h);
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
            mk4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.I = null;
        }
        evb evbVar = this.r;
        if (z) {
            this.T.d();
            e38.e().k(e38.l1, 512);
            this.P = Float.valueOf(this.O);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
            this.I = ofFloat;
            ofFloat.addUpdateListener(new bub(this, (byte) 5));
            this.I.addListener(new dt4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.I.setDuration(250L);
                this.I.setInterpolator(d93.h);
            } else if (f <= 0.0f && evbVar.a >= an.M(20.0f)) {
                if (f < 0.0f && this.S) {
                    this.I.setDuration(200L);
                    this.I.setInterpolator(d93.h);
                    this.S = false;
                } else {
                    this.I.setDuration(400L);
                    this.I.setInterpolator(d93.h);
                }
            } else {
                this.I.setDuration(300L);
                this.I.setInterpolator(new fg4((byte) 1));
            }
            this.I.start();
            return;
        }
        this.P = null;
        this.M = f;
        i();
        evbVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        qxd qxdVar = this.I0;
        qxdVar.clearAnimation();
        rub rubVar = this.F0;
        if ((rubVar != null && rubVar.isDual()) || this.e2) {
            str = null;
        }
        this.c2 = str;
        boolean z = false;
        if (str == null) {
            c0(qxdVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    qxdVar.setContentDescription(qo6.M0(2131754911, null));
                    i = 2131231764;
                }
            } else {
                str.equals("off");
            }
            qxdVar.setContentDescription(qo6.M0(2131754910, null));
            i = 2131231765;
        } else {
            if (str.equals("on")) {
                qxdVar.setContentDescription(qo6.M0(2131754909, null));
                i = 2131231766;
            }
            qxdVar.setContentDescription(qo6.M0(2131754910, null));
            i = 2131231765;
        }
        if (qxdVar.n != i) {
            qxdVar.n = i;
            ValueAnimator valueAnimator = qxdVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                qxdVar.r = null;
            }
            qxdVar.setDrawable(i);
        }
        if (this.j0 == 0 && !this.M0.e && this.c2 != null && !H()) {
            z = true;
        }
        c0(qxdVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        np2 np2Var;
        if (z) {
            ns5 ns5Var = this.p1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            ns5 ns5Var2 = this.q1;
            if (ns5Var2 != null) {
                ns5Var2.f(true);
            }
            ns5 ns5Var3 = this.o1;
            if (ns5Var3 != null) {
                ns5Var3.f(true);
            }
            ns5 ns5Var4 = this.a1;
            if (ns5Var4 != null) {
                ns5Var4.f(true);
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
        if (z && (np2Var = this.M0) != null && np2Var.e) {
            np2Var.a(false, z2);
        }
        m0(z2);
        iub iubVar = this.U0;
        js5 js5Var = this.Y0;
        js5 js5Var2 = this.X0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(js5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.j0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = an.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(js5Var2, property2, M3);
            if (z || this.j0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(js5Var, property, f3);
            if (!z && this.j0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = an.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(js5Var, property2, M4);
            if (z || this.j0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(iubVar, property, f4);
            if (z || this.j0 != 0 || H()) {
                f5 = an.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(iubVar, property2, f5));
            this.d2.setDuration(260L);
            this.d2.setInterpolator(d93.h);
            this.d2.start();
            return;
        }
        if (z && this.j0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        js5Var2.setAlpha(f);
        if (z && this.j0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = an.M(16.0f);
        }
        js5Var2.setTranslationY(M);
        if (z || this.j0 != 0 || !H()) {
            f3 = 0.0f;
        }
        js5Var.setAlpha(f3);
        if (!z && this.j0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = an.M(16.0f);
        }
        js5Var.setTranslationY(M2);
        if (z || this.j0 != 0 || H()) {
            f4 = 0.0f;
        }
        iubVar.setAlpha(f4);
        if (z || this.j0 != 0 || H()) {
            f5 = an.M(16.0f);
        }
        iubVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        qj9 qj9Var = this.j1;
        if (qj9Var == null) {
            qj9 qj9Var2 = new qj9(2131624107, an.M(28.0f), an.M(28.0f), true, null);
            this.j1 = qj9Var2;
            qj9Var2.J *= 1.5f;
            qj9Var = qj9Var2;
        }
        this.k1.setAnimation(qj9Var);
        qj9 qj9Var3 = this.j1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            qj9Var3.J(i, false, false);
        } else if (z) {
            if (qj9Var3.e0 > 20) {
                qj9Var3.J(0, false, false);
            }
            this.j1.L(20);
            this.j1.start();
        } else {
            int i2 = qj9Var3.e0;
            if (i2 != 0 && i2 < 43) {
                qj9Var3.L(43);
                this.j1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        urb urbVar;
        Runnable runnable2;
        bvb bvbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        sp8 sp8Var = this.F1;
        if (sp8Var != null && (urbVar = this.O1) != null) {
            urbVar.j |= sp8Var.a();
            urb urbVar2 = this.O1;
            sp8 sp8Var2 = this.F1;
            File file = urbVar2.Z0;
            if (file != null) {
                file.delete();
                urbVar2.Z0 = null;
            }
            v17 savedFilterState = sp8Var2.getSavedFilterState();
            urbVar2.a1 = savedFilterState;
            if (!urbVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = sp8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = urbVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, urbVar2.k0 / 2.0f, urbVar2.l0 / 2.0f);
                        matrix.postRotate(-urbVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        urbVar2.n0.preScale(urbVar2.k0 / createBitmap.getWidth(), urbVar2.l0 / createBitmap.getHeight());
                        urbVar2.k0 = createBitmap.getWidth();
                        urbVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = urbVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            urbVar2.Z0.delete();
                        }
                        String k = urb.k(urbVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = urbVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        urbVar2.Z0 = urb.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(urbVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.b(new np7(urbVar2, createBitmap, z, runnable2, (byte) 17));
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
                urb urbVar3 = this.O1;
                if (!urbVar3.K && (bvbVar = this.b1) != null) {
                    bvbVar.set(urbVar3);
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
        findOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, new tq(this, (byte) 3));
    }

    public final void h() {
        if (this.O1 != null && this.H1 != null) {
            zub zubVar = this.l0;
            if (zubVar.getMeasuredWidth() > 0 && zubVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.O1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, zubVar.getMeasuredWidth() / 2.0f, zubVar.getMeasuredHeight() / 2.0f);
                    if ((this.O1.Q / 90) % 2 == 1) {
                        matrix.postScale(zubVar.getMeasuredWidth() / zubVar.getMeasuredHeight(), zubVar.getMeasuredHeight() / zubVar.getMeasuredWidth(), zubVar.getMeasuredWidth() / 2.0f, zubVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / zubVar.getMeasuredWidth()) * this.O1.k0, (1.0f / zubVar.getMeasuredHeight()) * this.O1.l0);
                matrix.postConcat(this.O1.n0);
                matrix.postScale(zubVar.getMeasuredWidth() / this.O1.i0, zubVar.getMeasuredHeight() / this.O1.j0);
                this.H1.setTransform(matrix);
                this.H1.invalidate();
            }
        }
    }

    public final void h0(xz xzVar, boolean z) {
        if (this.E2) {
            return;
        }
        kh6 kh6Var = new kh6(xzVar.b(), this.c, null, this.b, new sub(this, (byte) 0));
        kh6Var.R1 = A();
        kh6Var.setOnDismissListener(new hz1(this, z, (byte) 1));
        this.b1.x(7, true);
        this.E2 = true;
        kh6Var.show();
    }

    public final void i() {
        mm8 mm8Var;
        if (this.N) {
            zub zubVar = this.l0;
            RectF rectF = this.h0;
            rectF.set(zubVar.getLeft(), zubVar.getTop(), zubVar.getMeasuredWidth(), zubVar.getMeasuredHeight());
            evb evbVar = this.r;
            rectF.offset(evbVar.getX(), evbVar.getY());
            float f = this.M;
            RectF rectF2 = this.L;
            RectF rectF3 = this.g0;
            an.Z1(f, rectF2, rectF, rectF3);
            zubVar.setAlpha(this.M);
            zubVar.setTranslationX((rectF3.left - zubVar.getLeft()) - evbVar.getX());
            zubVar.setTranslationY((rectF3.top - zubVar.getTop()) - evbVar.getY());
            hvb hvbVar = this.J;
            if (hvbVar != null && (mm8Var = hvbVar.f) != null) {
                mm8Var.setTranslationX((rectF.left - rectF2.left) * this.M);
                this.J.f.setTranslationY((rectF.top - rectF2.top) * this.M);
            }
            zubVar.setScaleX(rectF3.width() / zubVar.getMeasuredWidth());
            zubVar.setScaleY(rectF3.height() / zubVar.getMeasuredHeight());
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
            cne cneVar = this.N0;
            if (z2) {
                ViewPropertyAnimator animate = cneVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(d93.h).withEndAction(new wtb(this, z, (byte) 2)).start();
                return;
            }
            cneVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        abf abfVar = this.Z0;
        if (abfVar.getTag() != null && z) {
            Runnable runnable = this.i2;
            if (runnable != null) {
                an.r(runnable);
            }
            utb utbVar = new utb(this, (byte) 29);
            this.i2 = utbVar;
            an.i3(utbVar, 2000L);
        } else if (abfVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.j2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            abfVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.j2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                abfVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.j2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(abfVar, property, f));
            this.j2.addListener(new sza((byte) 3, this, z));
            this.j2.start();
            if (z) {
                fub fubVar = new fub(this, (byte) 0);
                this.i2 = fubVar;
                an.i3(fubVar, 2000L);
            }
        }
    }

    public final void k() {
        urb urbVar;
        boolean z;
        if (this.z1 != null && (urbVar = this.O1) != null && urbVar.u) {
            File file = urbVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                urbVar = this.O1;
                urbVar.W0 = null;
            }
            urbVar.W0 = urb.w(this.c, "webp");
            qub qubVar = this.z1;
            urb urbVar2 = this.O1;
            ArrayList arrayList = urbVar2.T0;
            if (this.S1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap k0 = qubVar.k0(arrayList, false, false, true, z, urbVar2);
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
                mk4.g(e2, true);
                try {
                    this.O1.W0.delete();
                } catch (Exception e3) {
                    mk4.g(e3, true);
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
        ptb ptbVar = this.u0;
        if (ptbVar != null) {
            ptbVar.dismiss();
            this.u0 = null;
        }
        ptb ptbVar2 = new ptb(this.b, 86400, this.a);
        ptbVar2.L0();
        ptbVar2.N0(this.C0);
        TLRPC.InputPeer inputPeer = this.B0;
        if (inputPeer == null) {
            if (this.R != 0) {
                inputPeer = kq7.w1(this.c).n1(this.R);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        ptbVar2.M0(inputPeer);
        ptbVar2.y1 = this.Q;
        ptbVar2.N1 = new vtb(this, (byte) 19);
        ptbVar2.A0(false);
        ptbVar2.J0(1);
        ptbVar2.H0(false);
        ptbVar2.P1 = new vtb(this, (byte) 20);
        ptbVar2.M1 = new aub(this, (byte) 12);
        this.u0 = ptbVar2;
        ptbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.l0(int, boolean, boolean):void");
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
        bf6 bf6Var = this.H;
        if (bf6Var != null) {
            bf6Var.b(!z);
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
        rub rubVar;
        byte b = this.j0;
        np2 np2Var = this.M0;
        boolean z8 = false;
        if (b == 0 && this.S1 == 1 && !np2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        avb avbVar = this.E0;
        boolean i = avbVar.i();
        op2 op2Var = this.K0;
        op2Var.setSelected(i);
        if (np2Var != null && np2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.r0, z3, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && this.c2 != null && !np2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.I0, z4, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && (rubVar = this.F0) != null && rubVar.a && !np2Var.e && !avbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.J0, z5, z);
        if (!this.e2 && this.S1 != -1 && this.j0 == 0 && !np2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(op2Var, z6, z);
        c0(this.L0, np2Var.e, z);
        if (avbVar.i()) {
            f = avbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.S0.e(z, f);
        boolean z9 = np2Var.e;
        ns5 ns5Var = this.r1;
        if (z9) {
            ns5Var.y();
        } else {
            ns5Var.f(true);
        }
        f(this.e2, z);
        if (this.S1 == -1 && this.j0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        an.U3(this.W0, z7, true);
        if (this.S1 == -1 && this.j0 == 0) {
            z8 = true;
        }
        an.U3(this.V0, z8, true);
    }

    public final void n() {
        if (this.x2 < 0) {
            this.x2 = kq7.g1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.y2 = arrayList;
            arrayList.add("off");
            this.y2.add("auto");
            this.y2.add("on");
            float f = kq7.g1().getFloat("frontflash_warmth", 0.9f);
            gt4 gt4Var = this.s;
            gt4Var.o = f;
            gt4Var.n = gt4.f(f);
            gt4Var.g();
            gt4Var.p = kq7.g1().getFloat("frontflash_intensity", 1.0f);
            gt4Var.i();
        }
    }

    public final void n0() {
        qxd qxdVar = this.L0;
        qxdVar.setTranslationX(-0.0f);
        float alpha = (qxdVar.getAlpha() * an.M(46.0f)) + 0.0f;
        rxd rxdVar = this.J0;
        rxdVar.setTranslationX(-alpha);
        float alpha2 = (rxdVar.getAlpha() * an.M(46.0f)) + alpha;
        op2 op2Var = this.K0;
        op2Var.setTranslationX(-alpha2);
        float alpha3 = (op2Var.getAlpha() * an.M(46.0f)) + alpha2;
        qxd qxdVar2 = this.I0;
        qxdVar2.setTranslationX(-alpha3);
        float alpha4 = qxdVar2.getAlpha();
        et4 et4Var = this.r0;
        et4Var.setTranslationX(0.0f);
        float alpha5 = et4Var.getAlpha();
        float M = (alpha4 * an.M(46.0f)) + alpha3 + an.M(8.0f);
        fy fyVar = this.M0.a;
        fyVar.setPadding((int) ((alpha5 * an.M(46.0f)) + 0.0f + an.M(8.0f)), 0, (int) M, 0);
        fyVar.invalidate();
    }

    public final void o() {
        rub rubVar = this.F0;
        boolean z = false;
        if (rubVar != null && rubVar.getTextureView() != null) {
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
                    f += an.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        qj9 qj9Var = this.l1;
        if (qj9Var != null) {
            int[] iArr = qj9Var.e;
            urb urbVar = this.O1;
            int i2 = 0;
            if (z) {
                if (urbVar != null && urbVar.y0) {
                    i2 = iArr[0];
                }
                qj9Var.L(i2);
                qj9 qj9Var2 = this.l1;
                if (qj9Var2 != null) {
                    qj9Var2.start();
                    return;
                }
                return;
            }
            if (urbVar != null && urbVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            qj9Var.J(i, false, true);
            this.l1.L(i);
            ImageView imageView = this.m1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ptb ptbVar = this.u0;
            if (ptbVar != null) {
                ptbVar.dismiss();
                this.u0 = null;
            }
            urb urbVar = this.O1;
            long j = 0;
            if (urbVar != null && !urbVar.h) {
                if ((this.w && urbVar.g) || urbVar.b != 0) {
                    urbVar.j = false;
                }
                urbVar.i(false);
            }
            this.O1 = null;
            nhe nheVar = this.V;
            bvb bvbVar = this.b1;
            if (nheVar != null && bvbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                rle rleVar = bvbVar.H;
                if (rleVar != null) {
                    rleVar.f0();
                    bvbVar.H.l0();
                    bvbVar.H = null;
                }
                rle rleVar2 = bvbVar.y;
                if (rleVar2 != null) {
                    j = rleVar2.S();
                    bvbVar.y.f0();
                    bvbVar.y.l0();
                    bvbVar.y = null;
                }
                rle rleVar3 = bvbVar.e;
                if (rleVar3 != null) {
                    j = rleVar3.S();
                    bvbVar.e.f0();
                    bvbVar.e.l0();
                    bvbVar.e = null;
                }
                nheVar.a(Long.valueOf(j), new wtb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (bvbVar != null && !z) {
                bvbVar.set(null);
            }
            e(0.0f, z, new utb(this, (byte) 7));
            boolean z2 = this.N;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.f1.b(false, true);
            }
            s35.a().c(this.D2);
            int i = this.c;
            e38.f(i).n(this, e38.H5);
            e38.f(i).n(this, e38.e3);
        }
    }

    public final void p0() {
        if (this.a2) {
            return;
        }
        this.a2 = true;
        utb utbVar = new utb(this, (byte) 3);
        qub qubVar = this.z1;
        urb urbVar = this.O1;
        if (qubVar != null && urbVar != null) {
            urbVar.f();
            boolean l0 = qubVar.l0();
            boolean z = qubVar.s0.getPainting().E;
            Utilities.g.b(new goa(this, qubVar, urbVar.i0, urbVar.j0, urbVar, z, l0, utbVar, (byte) 1));
            return;
        }
        utbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.F0 == null && activity != null) {
            this.F0 = new rub(this, activity, kq7.g1().getBoolean("stories_camera", false));
            hn9 hn9Var = this.S0;
            float f = 0.0f;
            if (hn9Var != null) {
                hn9Var.k0 = 0.0f;
                hn9Var.l0.f(true, 0.0f);
            }
            this.F0.recordHevc = !this.E0.i();
            this.F0.setThumbDrawable(z());
            this.F0.initTexture();
            this.F0.setDelegate(new aub(this, (byte) 0));
            rxd rxdVar = this.J0;
            if (this.F0.a && this.j0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(rxdVar, z, true);
            op2 op2Var = this.K0;
            if (!this.F0.a) {
                f = an.M(46.0f);
            }
            op2Var.setTranslationX(f);
            this.E0.setCameraView(this.F0);
            if (kq7.g1().getInt("storyhint2", 0) < 1) {
                this.a1.y();
                kq7.g1().edit().putInt("storyhint2", kq7.g1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!qy3.g0(this.F0.getContext()) || !kq7.g1().getBoolean("dualcam", qy3.f0(org.telegram.messenger.a.b, false))) && this.F0.a && kq7.g1().getInt("storydualhint", 0) < 2) {
                this.p1.y();
            }
            ff1 ff1Var = this.G0;
            if (ff1Var == null) {
                ff1Var = new ff1(activity, new vtb(this, (byte) 4));
                this.G0 = ff1Var;
            }
            ff1Var.a(this.F0);
            zba zbaVar = this.H0;
            if (zbaVar != null) {
                avb avbVar = this.E0;
                Object blurRenderNode = avbVar.getBlurRenderNode();
                zbaVar.J = avbVar;
                zbaVar.K = blurRenderNode;
                zbaVar.invalidate();
            }
        }
    }

    public final boolean q0() {
        rub rubVar;
        if ((this.T1 || this.U1) && (rubVar = this.F0) != null && rubVar.isFrontface()) {
            int i = this.x2;
            if (i == 2 || (i == 1 && this.g2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        urb urbVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.F1 == null && (urbVar = this.O1) != null) {
            boolean z = urbVar.K;
            bvb bvbVar = this.b1;
            v17 v17Var = null;
            if (!z) {
                if (urbVar.Z0 == null) {
                    q = bvbVar.getPhotoBitmap();
                } else {
                    aub aubVar = new aub(this, (byte) 4);
                    Point point = an.q;
                    q = urb.q(aubVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.O1.K) {
                oje textureView = bvbVar.getTextureView();
                int orientation = bvbVar.getOrientation();
                urb urbVar2 = this.O1;
                if (urbVar2 != null) {
                    v17Var = urbVar2.a1;
                }
                sp8 sp8Var = new sp8(this.b, textureView, bitmap, null, orientation, v17Var, null, 0, false, false, this.v0, this.a);
                this.F1 = sp8Var;
                this.r.addView(sp8Var);
                qp8 qp8Var = this.G1;
                if (qp8Var != null) {
                    qp8Var.setFilterView(this.F1);
                }
                TextureView myTextureView = this.F1.getMyTextureView();
                this.H1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                bvbVar.o(this.H1, this.F1);
                TextureView textureView2 = this.H1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.H1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                ip8 blurControl = this.F1.getBlurControl();
                this.I1 = blurControl;
                zub zubVar = this.l0;
                if (blurControl != null) {
                    zubVar.addView(blurControl);
                }
                kp8 curveControl = this.F1.getCurveControl();
                this.J1 = curveControl;
                if (curveControl != null) {
                    zubVar.addView(curveControl);
                }
                V();
                this.F1.getDoneTextView().setOnClickListener(new cub(this, (byte) 0));
                this.F1.getCancelTextView().setOnClickListener(new cub(this, (byte) 1));
                this.F1.getToolsView().setVisibility(8);
                this.F1.getToolsView().setAlpha(0.0f);
                this.F1.getToolsView().setTranslationY(an.M(186.0f));
                this.F1.m0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        k35 k35Var = this.Q0;
        avb avbVar = this.E0;
        if (k35Var != null) {
            if (avbVar != null && avbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            k35 k35Var2 = this.Q0;
            if (z3 != k35Var2.T) {
                k35Var = k35Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (k35Var != null) {
            v();
        }
        j17 j17Var = this.q2;
        boolean z4 = !z;
        if (avbVar != null && avbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        k35 k35Var3 = new k35(this, this.c, this.b, this.a, j17Var, z, z4, z2);
        this.Q0 = k35Var3;
        k35Var3.K.setVisibility(8);
        this.Q0.setMultipleOnClick(avbVar.i());
        this.Q0.setMaxCount(Math.min(10, jp2.b() - avbVar.getFilledCount()));
        this.Q0.setOnBackClickListener(new utb(this, (byte) 16));
        this.Q0.setOnSelectListener(new at2(this, z, (byte) 2));
        this.Q0.setOnSelectMultipleListener(new qu6(this, (byte) 2));
        wh6 wh6Var = this.p2;
        if (wh6Var != null) {
            p52 p52Var = this.Q0.e;
            p52Var.B = wh6Var;
            p52Var.k0();
        }
        this.n.addView(this.Q0, tzg.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lvb.t():void");
    }

    public final void u(boolean z) {
        ff1 ff1Var = this.G0;
        if (ff1Var != null) {
            ff1Var.f = null;
            Utilities.e.a((ag9) ff1Var.h);
            this.G0 = null;
            avb avbVar = this.E0;
            if (avbVar != null) {
                avbVar.c.b(null);
            }
        }
        zba zbaVar = this.H0;
        if (zbaVar != null) {
            zbaVar.J = null;
            zbaVar.K = null;
            zbaVar.invalidate();
        }
        if (this.F0 != null) {
            if (z) {
                b0(new utb(this, (byte) 9));
                return;
            }
            b0(new utb(this, (byte) 10));
            this.F0.destroy(true, null);
            an.F2(this.F0);
            avb avbVar2 = this.E0;
            if (avbVar2 != null) {
                avbVar2.setCameraView(null);
            }
            this.F0 = null;
        }
    }

    public final void v() {
        k35 k35Var = this.Q0;
        if (k35Var == null) {
            return;
        }
        this.n.removeView(k35Var);
        this.Q0 = null;
        ValueAnimator valueAnimator = this.r2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r2 = null;
        }
        z8b z8bVar = this.s2;
        if (z8bVar != null) {
            z8bVar.d();
            this.s2 = null;
        }
        this.t2 = null;
    }

    public final void x() {
        sp8 sp8Var = this.F1;
        if (sp8Var == null) {
            return;
        }
        sp8Var.b();
        this.G1.setFilterView(null);
        this.r.removeView(this.F1);
        TextureView textureView = this.H1;
        zub zubVar = this.l0;
        if (textureView != null) {
            zubVar.removeView(textureView);
            this.H1 = null;
        }
        this.b1.o(null, null);
        ip8 ip8Var = this.I1;
        if (ip8Var != null) {
            zubVar.removeView(ip8Var);
            this.I1 = null;
        }
        kp8 kp8Var = this.J1;
        if (kp8Var != null) {
            zubVar.removeView(kp8Var);
            this.J1 = null;
        }
        this.F1 = null;
    }

    public final void y() {
        qub qubVar = this.z1;
        if (qubVar != null) {
            qubVar.v0.removeAllViews();
            qub qubVar2 = this.z1;
            ef1 ef1Var = qubVar2.Q1;
            if (ef1Var != null) {
                ef1Var.b.e();
                ff1 ff1Var = ef1Var.c;
                if (ff1Var != null) {
                    ff1Var.e();
                    ef1Var.c = null;
                }
            }
            qubVar2.s0.h();
            qubVar2.v0.setVisibility(8);
            qubVar2.u0.setVisibility(8);
            qubVar2.i0.postRunnable(new w07((byte) 10));
            id8 id8Var = qubVar2.U1;
            if (id8Var != null) {
                id8Var.dismiss();
            }
            er2 er2Var = qubVar2.z1;
            if (er2Var != null) {
                er2Var.dismiss();
            }
            this.r.removeView(this.z1);
            this.z1 = null;
            zr9 zr9Var = this.A1;
            zub zubVar = this.l0;
            if (zr9Var != null) {
                zubVar.removeView(zr9Var);
                this.A1 = null;
            }
            View view = this.C1;
            if (view != null) {
                zubVar.removeView(view);
                this.C1 = null;
            }
            View view2 = this.B1;
            if (view2 != null) {
                zubVar.removeView(view2);
                this.B1 = null;
            }
            View view3 = this.D1;
            if (view3 != null) {
                zubVar.removeView(view3);
                this.D1 = null;
            }
            View view4 = this.E1;
            if (view4 != null) {
                zubVar.removeView(view4);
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
