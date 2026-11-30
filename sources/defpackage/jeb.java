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
public final class jeb implements ap7 {
    public static jeb G2;
    public jl2 A0;
    public View A1;
    public boolean A2;
    public final xdb B0;
    public View B1;
    public boolean B2;
    public odb C0;
    public ab8 C1;
    public boolean C2;
    public v09 D0;
    public final za8 D1;
    public tdb D2;
    public final g36 E;
    public final mw9 E0;
    public TextureView E1;
    public float E2;
    public ValueAnimator F;
    public final ewb F0;
    public ra8 F1;
    public ValueAnimator F2;
    public eeb G;
    public final fwb G0;
    public ta8 G1;
    public float H;
    public final ol2 H0;
    public File H1;
    public final RectF I;
    public final ewb I0;
    public ArrayList I1;
    public float J;
    public final nl2 J0;
    public ArrayList J1;
    public boolean K;
    public final ijc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public rab L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public wu4 N0;
    public long N1;
    public long O;
    public fr3 O0;
    public boolean O1;
    public boolean P;
    public final c89 P0;
    public int P1;
    public final on Q;
    public final d51 Q0;
    public boolean Q1;
    public Runnable R;
    public final gdb R0;
    public boolean R1;
    public dfc S;
    public final ll4 S0;
    public boolean S1;
    public int T;
    public final ll4 T0;
    public boolean T1;
    public int U;
    public final fh5 U0;
    public float U1;
    public int V;
    public final fh5 V0;
    public int V1;
    public boolean W;
    public final o6d W0;
    public boolean W1;
    public boolean X;
    public final jh5 X0;
    public boolean X1;
    public boolean Y;
    public final ydb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final g63 a;
    public int a0;
    public final avb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final zic b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final no8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final zdb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final fdb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final pq3 f1;
    public Runnable f2;
    public byte g0;
    public j49 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final m49 h1;
    public pbb h2;
    public final wdb i0;
    public j49 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b81 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final jh5 l1;
    public boolean l2;
    public final wab m0;
    public final jh5 m1;
    public z56 m2;
    public final ieb n;
    public final FrameLayout n0;
    public final jh5 n1;
    public hp6 n2;
    public final ll4 o0;
    public final jh5 o1;
    public ValueAnimator o2;
    public final t4a p0;
    public final oo8 p1;
    public hsa p2;
    public final qoa q0;
    public final a8c q1;
    public Boolean q2;
    public final beb r;
    public ocb r0;
    public zb1 r1;
    public cdb r2;
    public final nl4 s;
    public final tl0 s0;
    public udb s1;
    public AnimatorSet s2;
    public final n00 t0;
    public vdb t1;
    public boolean t2;
    public final vs8 u0;
    public final avb u1;
    public int u2;
    public boolean v0;
    public final d51 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public ndb w1;
    public feb w2;
    public long x;
    public String x0;
    public xc9 x1;
    public boolean x2;
    public aeb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public tcb y2;
    public mcb z0;
    public View z1;
    public rl3 z2;

    public jeb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        g63 g63Var = new g63();
        this.a = g63Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new on(null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new mcb();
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
        jdb jdbVar = new jdb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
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
        gl.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        ieb iebVar = new ieb(this, activity);
        this.n = iebVar;
        bdb bdbVar = new bdb(this, (byte) 1);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(iebVar, bdbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        nl4 nl4Var = new nl4(activity, windowManager, this.n, layoutParams);
        this.s = nl4Var;
        nl4Var.a(new rdb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        ieb iebVar2 = this.n;
        beb bebVar = new beb(this, activity);
        this.r = bebVar;
        iebVar2.addView(bebVar);
        beb bebVar2 = this.r;
        wdb wdbVar = new wdb(this, activity);
        this.i0 = wdbVar;
        bebVar2.addView(wdbVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tl0(this.i0);
        this.t0 = new Object();
        beb bebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        bebVar3.addView(frameLayout);
        beb bebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        bebVar4.addView(frameLayout2);
        beb bebVar5 = this.r;
        wab wabVar = new wab((byte) 1, activity, this);
        this.m0 = wabVar;
        bebVar5.addView(wabVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        beb bebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        bebVar6.addView(frameLayout3);
        w21.a(this.n, new oy((byte) 15));
        xdb xdbVar = new xdb(this, activity, this.s0, this.r, g63Var);
        this.B0 = xdbVar;
        ieb iebVar3 = this.n;
        Objects.requireNonNull(iebVar3);
        xdbVar.setCancelGestures(new ibb(iebVar3, (byte) 4));
        this.B0.setResetState(new tcb(this, (byte) 11));
        this.i0.addView(this.B0, que.e(-1, -1, 119));
        this.B0.setOnClickListener(new wcb(this, (byte) 12));
        wdb wdbVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        wdbVar2.setBackgroundColor(i2);
        wdb wdbVar3 = this.i0;
        xi xiVar = pkc.a;
        wdbVar3.setOutlineProvider(new nkc(0, gl.M(12.0f)));
        this.i0.setClipToOutline(true);
        tcb tcbVar = new tcb(this, (byte) 12);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        t43 t43Var = t43.h;
        view.s = new lm((View) view, 0L, 350L, t43Var);
        view.J = new h58(view, (byte) 7);
        view.y = tcbVar;
        this.D1 = view;
        ydb ydbVar = new ydb(this, activity, this.s0, this.t0);
        this.Y0 = ydbVar;
        ydbVar.setCollageView(this.B0);
        ydb ydbVar2 = this.Y0;
        ydbVar2.w = new tcb(this, (byte) 13);
        ydbVar2.setOnTapListener(new tcb(this, (byte) 14));
        this.Y0.setVisibility(8);
        ydb ydbVar3 = this.Y0;
        ydbVar3.O = new tcb(this, (byte) 15);
        this.i0.addView(ydbVar3, que.e(-1, -1, 119));
        this.i0.addView(this.D1, que.e(-1, -1, 119));
        ieb iebVar4 = this.n;
        zdb zdbVar = new zdb(this, activity, iebVar4, iebVar4, this.r, g63Var, this.s0);
        this.d1 = zdbVar;
        zdbVar.setAccount(i);
        this.d1.setUiBlurBitmap(new p0b((byte) 4));
        w21.a(this.m0, new s10(this, (byte) 21));
        this.d1.setOnHeightUpdate(new vcb(this, (byte) 12));
        this.d1.setOnPeriodUpdate(new vcb(this, (byte) 3));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new vcb(this, (byte) 4));
        this.d1.setOnKeyboardOpen(new vcb(this, (byte) 5));
        vs8 vs8Var = new vs8((byte) 13, activity, this);
        this.u0 = vs8Var;
        this.r.addView(vs8Var);
        avb avbVar = new avb(activity, this.r, this.i0, g63Var, this.s0);
        this.a1 = avbVar;
        avbVar.setOnTimelineClick(new tcb(this, (byte) 8));
        this.a1.setOnHeightChange(new tcb(this, (byte) 9));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, que.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        zic zicVar = new zic(activity);
        this.b1 = zicVar;
        zicVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, que.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, que.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, que.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        avb avbVar2 = new avb(activity, this.r, this.i0, g63Var, this.s0);
        this.u1 = avbVar2;
        avbVar2.Y0 = true;
        avbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, que.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        fdb fdbVar = new fdb(this, activity, g63Var, this.s0);
        this.e1 = fdbVar;
        fdbVar.setVisibility(8);
        this.m0.addView(this.e1, que.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(sc6.M0(2131754874, null));
        ll4 ll4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ll4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232285);
        ll4 ll4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ll4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(pqb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new wcb(this, (byte) 1));
        this.j0.addView(this.o0, que.e(56, 56, 51));
        this.s.a(this.o0);
        t4a t4aVar = new t4a(activity, i);
        this.p0 = t4aVar;
        t4aVar.a(false, false);
        this.p0.setOnClickListener(new sz8(this, activity, (byte) 27));
        this.j0.addView(this.p0, que.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        qoa qoaVar = new qoa(activity);
        this.q0 = qoaVar;
        qoaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(gl.o());
        this.q0.l(sc6.M0(2131746072, null), false);
        this.q0.getPaint().setShadowLayer(gl.O(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(gl.M(144.0f));
        this.j0.addView(this.q0, que.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, que.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        vcb vcbVar = new vcb(this, (byte) 6);
        ieb iebVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = vcbVar;
        imageView2.a = i;
        imageView2.b = iebVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(pqb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new vh3(imageView2, (byte) 4));
        imageView2.f = new li2(gl.M(18.0f), gl.M(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        jh5 jh5Var = new jh5(activity, 1);
        jh5Var.o(1.0f, -71.0f);
        jh5Var.d = 2000L;
        jh5Var.V = false;
        jh5Var.I.r(true, false);
        this.l1 = jh5Var;
        jh5Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.l1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        m49 m49Var = this.h1;
        rab rabVar = this.L1;
        if (rabVar != null && rabVar.Y) {
            i3 = 2131231766;
        } else {
            i3 = 2131231757;
        }
        m49Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(pqb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new wcb(this, (byte) 2));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b81 b81Var = new b81(activity);
        this.k1 = b81Var;
        b81Var.setBackground(pqb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new wcb(this, (byte) 3));
        this.k0.addView(this.k1, que.r(46, 56, 53));
        this.k0.addView(this.h1, que.r(46, 56, 53));
        this.k0.addView(this.f1, que.e(46, 56, 53));
        ewb ewbVar = new ewb(activity);
        this.F0 = ewbVar;
        ewbVar.setBackground(pqb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new wcb(this, (byte) 4));
        this.F0.setOnLongClickListener(new ys(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, que.e(56, 56, 53));
        fwb fwbVar = new fwb(activity);
        this.G0 = fwbVar;
        fwbVar.setContentDescription(sc6.M0(2131754882, null));
        this.G0.setOnClickListener(new wcb(this, (byte) 5));
        boolean g0 = ks3.g0(activity);
        fwb fwbVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        fwbVar2.setVisibility(i4);
        fwb fwbVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fwbVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, que.e(56, 56, 53));
        ?? ewbVar2 = new ewb(activity);
        this.H0 = ewbVar2;
        ewbVar2.setContentDescription(sc6.M0(2131754891, null));
        this.H0.setBackground(pqb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (jl2) jl2.a().get(6);
        }
        this.H0.setOnClickListener(new wcb(this, (byte) 6));
        this.H0.a(new kl2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, que.e(56, 56, 53));
        ewb ewbVar3 = new ewb(activity);
        this.I0 = ewbVar3;
        ewbVar3.setContentDescription(sc6.M0(2131754890, null));
        this.I0.setBackground(pqb.f0(553648127, 1, -1));
        this.I0.a(new kl2(new jl2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new wcb(this, (byte) 7));
        this.s.a(this.I0);
        this.j0.addView(this.I0, que.e(56, 56, 53));
        nl2 nl2Var = new nl2(activity, this.s);
        this.J0 = nl2Var;
        nl2Var.a.y0(6);
        this.J0.setSelected((jl2) null);
        this.J0.setOnLayoutClick(new vcb(this, (byte) 7));
        this.j0.addView(this.J0, que.e(-1, 56, 53));
        jh5 jh5Var2 = new jh5(activity, 1);
        jh5Var2.o(1.0f, -20.0f);
        jh5Var2.d = 5000L;
        jh5Var2.j(true);
        jh5Var2.u(sc6.M0(2131744362, null));
        jh5Var2.r0 = new bva((byte) 4);
        this.m1 = jh5Var2;
        jh5Var2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.m1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        jh5 jh5Var3 = new jh5(activity, 2);
        jh5Var3.o(0.0f, 28.0f);
        jh5Var3.d = 5000L;
        jh5Var3.q(true);
        this.n1 = jh5Var3;
        this.j0.addView(jh5Var3, que.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        jh5 jh5Var4 = new jh5(activity, 1);
        jh5Var4.o(1.0f, -20.0f);
        jh5Var4.d = 5000L;
        jh5Var4.u(sc6.M0(2131744350, null));
        this.o1 = jh5Var4;
        jh5Var4.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        this.j0.addView(this.o1, que.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new lm((View) view2, 0L, 250L, t43Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        gn gnVar = new gn(false, true, true);
        view2.c = gnVar;
        gnVar.n(0.3f, 250L, t43Var);
        gnVar.w(gl.M(13.0f));
        gnVar.u(-1);
        gnVar.x(gl.o());
        gnVar.setCallback(view2);
        gnVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, que.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R(0);
        c89 c89Var = new c89(activity);
        this.P0 = c89Var;
        c89Var.setDelegate(jdbVar);
        c89 c89Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        c89Var2.o0 = -1.0f;
        c89Var2.p0 = z;
        c89Var2.invalidate();
        this.l0.addView(this.P0, que.e(-1, 100, 87));
        this.s.a(this.P0);
        c89 c89Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        c89Var3.e(true, f2);
        d51 d51Var = new d51(g63Var, activity, true);
        this.Q0 = d51Var;
        d51Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(sc6.M0(2131748534, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, que.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new wcb(this, (byte) 8));
        jh5 jh5Var5 = new jh5(activity, 3);
        jh5Var5.q(true);
        jh5Var5.u(sc6.M0(2131744360, null));
        jh5Var5.h = gl.M(320.0f);
        jh5Var5.d = 5000L;
        jh5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = jh5Var5;
        this.l0.addView(jh5Var5, que.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        o6d o6dVar = new o6d(activity);
        this.W0 = o6dVar;
        o6dVar.N = false;
        o6dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, que.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new bdb(this, (byte) 4));
        o6d o6dVar2 = this.W0;
        this.U1 = 0.0f;
        o6dVar2.b(false, 0.0f);
        mw9 mw9Var = new mw9(activity, i, new tcb(this, (byte) 10));
        this.E0 = mw9Var;
        mw9Var.c = new vcb(this, (byte) 8);
        this.l0.addView(mw9Var, que.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        gdb gdbVar = new gdb(this, activity);
        this.R0 = gdbVar;
        gdbVar.setOnSwitchModeListener(new vcb(this, (byte) 9));
        this.R0.setOnSwitchingModeListener(new vcb(this, (byte) 10));
        this.n0.addView(this.R0, que.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(sc6.M0(2131754747, null));
        this.S0.setImageResource(2131232793);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(pqb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, que.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new wcb(this, (byte) 9));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(sc6.M0(2131748536, null));
        this.T0.setImageResource(2131232794);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(pqb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, que.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new wcb(this, (byte) 10));
        fh5 fh5Var = new fh5(activity);
        this.U0 = fh5Var;
        this.n0.addView(fh5Var, que.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        fh5 fh5Var2 = new fh5(activity);
        this.V0 = fh5Var2;
        fh5Var2.a.t(sc6.M0(2131744349, null), false, true);
        fh5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, que.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        d51 d51Var2 = new d51(g63Var, activity, true);
        d51Var2.setRoundRadius(24);
        this.v1 = d51Var2;
        d51Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(sc6.M0(2131744335, null), false, true);
        this.v1.setOnClickListener(new wcb(this, (byte) 11));
        this.n0.addView(this.v1, que.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, que.e(-1, -1, 119));
        frameLayout5.a(0, 2131231746, sc6.M0(2131754809, null));
        frameLayout5.a(2, 2131232292, sc6.M0(2131754751, null));
        frameLayout5.a(1, 2131232294, sc6.M0(2131754802, null));
        frameLayout5.a(3, 2131231736, sc6.M0(2131751656, null));
        frameLayout5.a(4, 2131232291, sc6.M0(2131754806, null));
        String M0 = sc6.M0(2131745360, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        mo8 mo8Var = new mo8(frameLayout5, activity, M0, true);
        frameLayout5.c = mo8Var;
        mo8Var.setContentDescription(sc6.M0(2131745360, null));
        frameLayout5.addView(frameLayout5.c, que.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new vcb(this, (byte) 11));
        this.n0.addView(this.c1, que.e(-1, 52, 23));
        a8c a8cVar = new a8c(activity);
        this.q1 = a8cVar;
        a8cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, que.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        oo8 oo8Var = new oo8(activity, i, g63Var);
        this.p1 = oo8Var;
        this.i0.addView(oo8Var, que.e(-1, -1, 119));
        m0(false);
    }

    public static jeb D(Activity activity, int i) {
        jeb jebVar = G2;
        if (jebVar != null && (jebVar.b != activity || jebVar.c != i)) {
            jebVar.p(false);
            jebVar = null;
            G2 = null;
        }
        if (jebVar == null) {
            jeb jebVar2 = new jeb(activity, i);
            G2 = jebVar2;
            return jebVar2;
        }
        return jebVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b00.e(context, 2131232791);
        int M = gl.M(35.0f);
        int i = -M;
        e.setBounds(i / 4, i, (M / 4) * 3, 0);
        spannableString.setSpan(new sdb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        jeb jebVar = G2;
        if (jebVar != null) {
            jebVar.p(false);
        }
        G2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        rab rabVar = this.L1;
        if (rabVar != null) {
            return rabVar.r();
        }
        return 1;
    }

    public final String B() {
        odb odbVar = this.C0;
        if (odbVar != null && odbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final fr3 C() {
        if (this.O0 == null) {
            fr3 fr3Var = new fr3(this.b);
            this.O0 = fr3Var;
            this.l0.addView(fr3Var, que.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        odb odbVar = this.C0;
        if (odbVar != null && odbVar.getCameraSession() != null) {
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
            j49 j49Var = new j49(2131624237, gl.M(28.0f), gl.M(28.0f), true, null);
            this.i1 = j49Var;
            j49Var.h = true;
            rab rabVar = this.L1;
            if (rabVar != null && rabVar.y0) {
                j49Var.H(35);
                this.i1.K(36);
            } else {
                j49Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = pqb.v0(pqb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(pqb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new wcb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, que.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        ndb ndbVar = this.w1;
        if (ndbVar == null) {
            return;
        }
        this.w2 = null;
        ndbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-gl.M(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(gl.M(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-gl.M(32.0f));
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
        wu4 wu4Var;
        if (!this.X && (wu4Var = this.N0) != null) {
            if (wu4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            pbb pbbVar = this.h2;
            if (pbbVar != null) {
                gl.r(pbbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new pbb(this, runnable, (byte) 3);
            ydb ydbVar = this.Y0;
            ydbVar.setAlpha(0.0f);
            ydbVar.setVisibility(0);
            ydbVar.n(this.L1, this.h2, j);
            ydbVar.q(this.L1, false);
            gl.e3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.L():boolean");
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
        c89 c89Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            c89Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        zdb zdbVar = this.d1;
        wab wabVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            wabVar.setVisibility(i8);
            zdbVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        zic zicVar = this.b1;
        ydb ydbVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            wabVar.setVisibility(i5);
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
            ydbVar.setVisibility(i6);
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
            a8c a8cVar = this.q1;
            a8cVar.setAlpha(0.0f);
            a8cVar.setVisibility(8);
            zicVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        za8 za8Var = this.D1;
        if (i2 == 1) {
            rab rabVar = this.L1;
            if (rabVar == null || !rabVar.n) {
                t();
                G();
            }
            if (za8Var != null) {
                za8Var.setAllowTouch(false);
            }
            ydbVar.x(2, false);
            ydbVar.x(3, false);
            ydbVar.x(4, false);
            ydbVar.x(5, false);
            ydbVar.x(7, false);
            rab rabVar2 = this.L1;
            j = 0;
            if (rabVar2 != null && rabVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            zicVar.setVisibility(i4);
            wabVar.setAlpha(1.0f);
            wabVar.setTranslationY(0.0f);
            rab rabVar3 = this.L1;
            if (rabVar3 == null || rabVar3.J0 == 0) {
                i9 = 0;
            }
            zdbVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            fr3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ih3 ih3Var = C.h;
            if (ih3Var != null) {
                gl.r(ih3Var);
            }
            ih3 ih3Var2 = new ih3(C, (byte) 17);
            C.h = ih3Var2;
            gl.e3(ih3Var2, 3500L);
            c89Var.h();
        }
        this.W1 = false;
        if (za8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            za8Var.setAllowTouch(z2);
        }
        if (zdbVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            zdbVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            ot6.d0(i10).D(0);
            ot6.d0(i10).Y0(false, true, false, 0);
            ot6.d0(i10).Y0(false, true, false, 2);
            s8b O1 = ce7.s1(i10).O1();
            if (O1.Q == j) {
                O1.R();
            }
            ce7.s1(i10).O1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            wdb wdbVar = this.i0;
            wdbVar.setAlpha(1.0f);
            wdbVar.setTranslationX(0.0f);
            wdbVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        tcb tcbVar = this.y2;
        if (tcbVar != null) {
            tcbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        rab rabVar = this.L1;
        if (rabVar != null) {
            if (rabVar.n) {
                t();
                G();
                r();
            } else if (rabVar.u) {
                if (rabVar.K) {
                    this.Y0.t(rabVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        vc9 vc9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new tcb(this, (byte) 5);
            } else {
                a0(false);
            }
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null) {
            zdbVar.f.s();
        }
        c89 c89Var = this.P0;
        if (c89Var != null) {
            c89Var.h();
        }
        oo8 oo8Var = this.p1;
        if (oo8Var != null) {
            s8b O1 = ce7.s1(oo8Var.a).O1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) O1.i.f(pdc.h(O1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            oo8Var.b = O1.b.m() + i + 1;
            oo8Var.c.invalidate();
        }
        ndb ndbVar = this.w1;
        if (ndbVar != null && (vc9Var = ndbVar.y0.d) != null) {
            vc9Var.postRunnable(vc9Var.x);
        }
        ydb ydbVar = this.Y0;
        if (ydbVar != null) {
            ydbVar.x(0, false);
        }
        kr3 kr3Var = ce7.s1(this.c).O1().w;
        if (!kr3Var.c && !kr3Var.d) {
            kr3Var.d = true;
            gr3 gr3Var = new gr3(kr3Var, (byte) 1);
            rg7 a0 = rg7.a0(kr3Var.a);
            a0.a.c(new hb7((Object) a0, false, (Object) gr3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        ndb ndbVar;
        udb udbVar;
        vdb vdbVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ndb ndbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (ndbVar2 = this.w1) != null) {
            ndbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (ndbVar = this.w1) != null) {
            ndbVar.N0.setLayerType(0, null);
        }
        za8 za8Var = this.D1;
        if (za8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            za8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            udb udbVar2 = this.s1;
            if (udbVar2 != null) {
                udbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (udbVar = this.s1) != null) {
            udbVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            udb udbVar3 = this.s1;
            udbVar3.y = null;
            r33 r33Var = udbVar3.f;
            r33Var.M = null;
            r33Var.d = null;
            r33Var.K = false;
            udbVar3.d.setVisibility(8);
            udbVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            vdb vdbVar2 = this.t1;
            if (vdbVar2 != null) {
                vdbVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (vdbVar = this.t1) != null) {
            vdbVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            vdb vdbVar3 = this.t1;
            vdbVar3.b = null;
            r33 r33Var2 = vdbVar3.h;
            r33Var2.M = null;
            r33Var2.d = null;
            r33Var2.K = false;
            vdbVar3.e.setVisibility(8);
            vdbVar3.setVisibility(8);
        }
    }

    public final void R(deb debVar) {
        wx n;
        ieb iebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ce7.s1(i).x2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.C2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (iebVar = this.n) != null && iebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, iebVar, layoutParams);
            windowManager.addView(iebVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ce7.s1(i).O1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (debVar != null) {
            this.G = debVar;
            this.K = debVar.a;
            rectF.set(debVar.c);
            this.H = debVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        e(1.0f, true, new tcb(this, (byte) 22));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(ceb cebVar, rab rabVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (ce7.s1(i2).x2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.C2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = rabVar;
        this.P1 = rabVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (cebVar != null) {
            this.G = cebVar;
            this.K = cebVar.a;
            rectF.set(cebVar.c);
            this.H = cebVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        rab rabVar2 = this.L1;
        if (rabVar2 != null) {
            this.d1.setText(rabVar2.C0);
        }
        K(new tcb(this, (byte) 1), j);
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
        gv5 gv5Var;
        ydb ydbVar = this.Y0;
        if (ydbVar != null) {
            ydbVar.x(4, true);
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null && (gv5Var = zdbVar.V0) != null) {
            gv5Var.v();
            zdbVar.V0 = null;
        }
        an8 an8Var = new an8((e) new pdb(this, (byte) 1), 14, false);
        an8Var.setOnDismissListener(new ucb(this, (byte) 0));
        an8Var.show();
    }

    public final void U(ceb cebVar, rab rabVar) {
        int i;
        boolean z;
        int i2;
        wx n;
        ieb iebVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (ce7.s1(i3).x2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.C2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (iebVar = this.n) != null && iebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            gl.t3(windowManager, iebVar, layoutParams);
            windowManager.addView(iebVar, layoutParams);
            g0();
        }
        this.L1 = rabVar;
        qcb.a(i3, rabVar);
        rab rabVar2 = this.L1;
        if (rabVar2 != null && rabVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (rabVar2 != null && rabVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = ce7.s1(i3).O1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (cebVar != null) {
            this.G = cebVar;
            this.K = cebVar.a;
            rectF.set(cebVar.c);
            this.H = cebVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
        }
        beb bebVar = this.r;
        bebVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        bebVar.setTranslationX(0.0f);
        bebVar.setTranslationY(0.0f);
        bebVar.b(0.0f);
        bebVar.setScaleX(1.0f);
        bebVar.setScaleY(1.0f);
        this.L = 0.0f;
        gl.f2(this.b);
        rab rabVar3 = this.L1;
        if (rabVar3 != null) {
            this.d1.setText(rabVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new tcb(this, (byte) 22));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        xc9 xc9Var = this.x1;
        if (xc9Var != null) {
            xc9Var.bringToFront();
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
        a8c a8cVar = this.q1;
        if (a8cVar != null) {
            a8cVar.bringToFront();
        }
        za8 za8Var = this.D1;
        if (za8Var != null) {
            za8Var.bringToFront();
        }
        ra8 ra8Var = this.F1;
        if (ra8Var != null) {
            ra8Var.bringToFront();
        }
        ta8 ta8Var = this.G1;
        if (ta8Var != null) {
            ta8Var.bringToFront();
        }
        oo8 oo8Var = this.p1;
        if (oo8Var != null) {
            oo8Var.bringToFront();
        }
        zb1 zb1Var = this.r1;
        if (zb1Var != null) {
            zb1Var.bringToFront();
        }
    }

    public final void W(rab rabVar, boolean z) {
        File file;
        View view;
        float f;
        rab rabVar2;
        boolean z2;
        int i;
        if (rabVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = rabVar.O0;
            } else {
                file = rabVar.N0;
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
            gl.m0 = true;
            view.draw(canvas);
            gl.m0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            bhc textureView = this.Y0.getTextureView();
            if (rabVar.K && !rabVar.u && textureView != null) {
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
            File file2 = rabVar.Q0;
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
                    yc4.g(e, true);
                }
            }
            File file3 = rabVar.P0;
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
                    yc4.g(e2, true);
                }
            }
            ndb ndbVar = this.w1;
            if (ndbVar != null && ndbVar.B0 != null) {
                canvas.save();
                canvas.scale(f, f);
                ndb ndbVar2 = this.w1;
                ndbVar2.s0 = true;
                vy7 vy7Var = ndbVar2.B0;
                vy7Var.a = true;
                vy7Var.draw(canvas);
                ndb ndbVar3 = this.w1;
                ndbVar3.B0.a = false;
                ndbVar3.s0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = rab.w(this.c, "jpg");
            if (z) {
                rabVar2 = rabVar;
                z2 = z;
                Utilities.g.c(new dc7(this, createBitmap, z2, w, rabVar2, (byte) 22));
            } else {
                rabVar2 = rabVar;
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
                    yc4.g(e3, true);
                }
            }
            if (!z2) {
                rabVar2.N0 = w;
            }
            rabVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        wx n;
        int size;
        View[] viewPages;
        abc[] abcVarArr;
        ocb ocbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (ocbVar != null) {
            ocbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        yw0 yw0Var = yw0.APP_ERROR;
        if (z) {
            pq3 pq3Var = this.f1;
            pq3Var.getClass();
            pq3Var.c(sc6.N0("VideoConvertFail"));
            yw0Var.a();
            mo8 mo8Var = this.c1.c;
            int i = -this.V1;
            this.V1 = i;
            gl.B3(i, mo8Var, null);
            return;
        }
        zdb zdbVar = this.d1;
        if (zdbVar != null && zdbVar.o()) {
            yw0Var.a();
            hn hnVar = zdbVar.w;
            int i2 = -this.V1;
            this.V1 = i2;
            gl.B3(i2, hnVar, null);
            zdbVar.e();
            return;
        }
        rab rabVar = this.L1;
        int i3 = this.c;
        if ((rabVar == null || (!rabVar.g && rabVar.J0 == 0)) && (n = ce7.s1(i3).e0.n()) != null && n.a(i3, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ce7.s1(i3).l5();
        g63 g63Var = this.a;
        if (zdbVar != null && !this.L1.D0) {
            CharSequence text = zdbVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((ipb[]) spannable.getSpans(0, text.length(), ipb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new e31(this.n, g63Var).Q(2131624343, 36, gl.O2(sc6.M0(2131744227, null), pqb.Xc, 0, new tcb(this, (byte) 26), g63Var)).k(true);
                    int i4 = -this.V1;
                    this.V1 = i4;
                    gl.B3(i4, zdbVar, null);
                    return;
                }
            }
        }
        rab rabVar2 = this.L1;
        if (!rabVar2.g && rabVar2.J0 == 0) {
            if (this.O != 0) {
                rabVar2.v0 = ce7.s1(i3).j1(this.O);
            }
            ydb ydbVar = this.Y0;
            ydbVar.x(3, true);
            ocb ocbVar2 = new ocb(this.b, this.L1.I0, g63Var);
            ocbVar2.S0(this.L1.E0);
            ocbVar2.R0(this.L1.v0);
            ocbVar2.z1 = this.N;
            ocbVar2.O1 = new vcb(this, (byte) 13);
            ocbVar2.F0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            ocbVar2.O0(size);
            ocbVar2.M0(false);
            CharSequence text2 = zdbVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (abc abcVar : (abc[]) ((Spanned) text2).getSpans(0, text2.length(), abc.class)) {
                    if (abcVar != null) {
                        try {
                            TLRPC.User X1 = ce7.s1(i3).X1(Long.valueOf(Long.parseLong(abcVar.getURL())));
                            if (X1 != null && !cec.D(X1) && cec.p(X1) != null && !arrayList2.contains(X1)) {
                                arrayList2.add(cec.p(X1));
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (text2 != null) {
                int i5 = -1;
                for (int i6 = 0; i6 < text2.length(); i6++) {
                    char charAt = text2.charAt(i6);
                    if (charAt == '@') {
                        i5 = i6 + 1;
                    } else if (charAt == ' ') {
                        if (i5 != -1) {
                            String charSequence = text2.subSequence(i5, i6).toString();
                            TLObject c2 = ce7.s1(i3).c2(charSequence);
                            if (c2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) c2;
                                if (!user.bot && !cec.D(user) && user.id != 777000 && !cec.B(user) && !arrayList2.contains(charSequence)) {
                                    arrayList2.add(charSequence);
                                }
                            }
                        }
                        i5 = -1;
                    }
                }
                if (i5 != -1) {
                    String charSequence2 = text2.subSequence(i5, text2.length()).toString();
                    TLObject c22 = ce7.s1(i3).c2(charSequence2);
                    if (c22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) c22;
                        if (!user2.bot && !cec.D(user2) && user2.id != 777000 && !cec.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            }
            ocbVar2.M1 = arrayList2;
            ocbVar2.Q1 = new vcb(this, (byte) 14);
            ocbVar2.R1 = new vcb(this, (byte) 15);
            ocbVar2.N1 = new bdb(this, (byte) 9);
            this.r0 = ocbVar2;
            rab rabVar3 = this.L1;
            if (rabVar3.K) {
                if (ydbVar != null && !rabVar3.f0 && this.g0 != 2) {
                    rabVar3.e0 = ydbVar.getCurrentPosition();
                    ydbVar.g(new vcb(this, (byte) 16), ydbVar, this.x1, this.A1);
                }
                ocb ocbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                tcb tcbVar = new tcb(this, (byte) 19);
                if (bitmap != null) {
                    ocbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                ocbVar3.V1 = bitmapDrawable;
                ocbVar3.W1 = tcbVar;
                kr1 kr1Var = ocbVar3.l1;
                if (kr1Var != null) {
                    for (View view : kr1Var.getViewPages()) {
                        if (view instanceof jcb) {
                            jcb jcbVar = (jcb) view;
                            jcbVar.h(false);
                            jcbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new ucb(this, (byte) 1));
            this.r0.show();
            return;
        }
        rabVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(eeb eebVar) {
        int i = 0;
        RectF rectF = this.I;
        if (eebVar != null) {
            this.G = eebVar;
            this.K = eebVar.a;
            rectF.set(eebVar.c);
            this.H = eebVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = gl.q;
            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
            this.H = gl.M(8.0f);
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
                    in2 in2Var = new in2(new ColorDrawable(-14540254), mutate);
                    int M = gl.M(64.0f);
                    int M2 = gl.M(64.0f);
                    in2Var.e = M;
                    in2Var.f = M2;
                    this.B0.setCameraThumb(in2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = pqb.L5;
                        alertDialog$Builder.l(2131624119, 72, pqb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder T2 = gl.T2(sc6.M0(2131747027, null));
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = T2;
                        alertDialog$Builder.j(sc6.M0(2131747019, null), new bdb(this, (byte) 12));
                        alertDialog$Builder.g(sc6.M0(2131751729, null), null);
                        hdVar.show();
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
                    CameraController.getInstance().initCamera(new tcb(this, (byte) 0));
                }
            }
        }
    }

    public final void b() {
        ep7.e().a(this, ep7.r2);
        int i = this.c;
        ep7.f(i).a(this, ep7.B5);
        ep7.f(i).a(this, ep7.d3);
    }

    public final void b0(Runnable runnable) {
        odb odbVar = this.C0;
        if (odbVar != null && odbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new dva((Object) this, (Object) this.C0.getTextureView().getBitmap(), runnable, (byte) 22));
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
        beb bebVar = this.r;
        float f = bebVar.a;
        float f2 = bebVar.b;
        bebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new jy1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(t43.h);
        this.k2.addListener(new ldb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new mdb(this, (byte) 1)).setListener(new qw(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(t43.h).start();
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
        fr3 fr3Var;
        this.L0 = z;
        Boolean bool = this.q2;
        if (bool == null || bool.booleanValue() != z) {
            wu4 wu4Var = this.N0;
            if (wu4Var == null) {
                if (z) {
                    s(false);
                }
                wu4Var = this.N0;
                if (wu4Var == null) {
                    return;
                }
            }
            if (wu4Var.V) {
                this.r2 = new cdb(this, z, (byte) 0);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            hsa hsaVar = this.p2;
            if (hsaVar != null) {
                hsaVar.d();
                this.p2 = null;
            }
            wu4 wu4Var2 = this.N0;
            if (wu4Var2 == null) {
                if (z) {
                    s(false);
                }
                wu4Var2 = this.N0;
                if (wu4Var2 == null) {
                    return;
                }
            }
            wu4Var2.L = false;
            if (z && (fr3Var = this.O0) != null) {
                fr3Var.a(false);
            }
            int i2 = 4;
            beb bebVar = this.r;
            if (bebVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                bebVar.setImportantForAccessibility(i);
            }
            wu4 wu4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            wu4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            ieb iebVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (iebVar.getHeight() - this.N0.g()) + (gl.n * 2.5f);
            }
            iebVar.getHeight();
            wu4 wu4Var4 = this.N0;
            wu4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                hsa hsaVar2 = new hsa(wu4Var4, hsa.p, height);
                this.p2 = hsaVar2;
                hsaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new k22(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new ddb(this, (byte) 0));
                this.o2.addListener(new ldb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(t43.h);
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
            yc4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wx n;
        rab rabVar;
        int i3 = ep7.r2;
        c89 c89Var = this.P0;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        if (i == i3) {
            if (c89Var != null) {
                c89Var.h();
            }
            if (this.n2 != null && MediaController.c2 != null) {
                for (int i4 = 0; i4 < MediaController.c2.size(); i4++) {
                    hp6 hp6Var = (hp6) MediaController.c2.get(i4);
                    int i5 = hp6Var.a;
                    hp6 hp6Var2 = this.n2;
                    if (i5 == hp6Var2.a && hp6Var.b == hp6Var2.b) {
                        this.n2 = hp6Var;
                        return;
                    }
                }
            }
        } else if (i == ep7.B5) {
            if (c89Var != null && !this.W1) {
                c89Var.h();
            }
        } else if (i == ep7.d3) {
            byte b = this.g0;
            int i6 = this.c;
            if (b == 1) {
                if (!this.O1 && !this.d1.o()) {
                    s8b O1 = ce7.s1(i6).O1();
                    int A = A();
                    wx n2 = O1.n();
                    if (n2 == null || !n2.a(O1.a, A) || ((rabVar = this.L1) != null && (rabVar.g || rabVar.J0 != 0))) {
                        z = true;
                    }
                }
                this.c1.setShareEnabled(z);
            } else if (b == 0 && (n = ce7.s1(i6).O1().n()) != null && n.a(i6, 1)) {
                rab rabVar2 = this.L1;
                if (rabVar2 == null || rabVar2.J0 == 0) {
                    h0(n, true);
                }
            }
        }
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        beb bebVar = this.r;
        if (z) {
            this.Q.d();
            ep7.e().k(ep7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new ddb(this, (byte) 5));
            this.F.addListener(new kl4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(t43.h);
            } else if (f <= 0.0f && bebVar.a >= gl.M(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(t43.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(t43.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new g94());
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        bebVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        ewb ewbVar = this.F0;
        ewbVar.clearAnimation();
        odb odbVar = this.C0;
        if ((odbVar != null && odbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(ewbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    ewbVar.setContentDescription(sc6.M0(2131754911, null));
                    i = 2131231758;
                }
            } else {
                str.equals("off");
            }
            ewbVar.setContentDescription(sc6.M0(2131754910, null));
            i = 2131231759;
        } else {
            if (str.equals("on")) {
                ewbVar.setContentDescription(sc6.M0(2131754909, null));
                i = 2131231760;
            }
            ewbVar.setContentDescription(sc6.M0(2131754910, null));
            i = 2131231759;
        }
        if (ewbVar.n != i) {
            ewbVar.n = i;
            ValueAnimator valueAnimator = ewbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                ewbVar.r = null;
            }
            ewbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(ewbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float M;
        float M2;
        float f2;
        float M3;
        float M4;
        nl2 nl2Var;
        if (z) {
            jh5 jh5Var = this.m1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            jh5 jh5Var2 = this.n1;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
            }
            jh5 jh5Var3 = this.l1;
            if (jh5Var3 != null) {
                jh5Var3.f(true);
            }
            jh5 jh5Var4 = this.X0;
            if (jh5Var4 != null) {
                jh5Var4.f(true);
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
        if (z && (nl2Var = this.J0) != null && nl2Var.e) {
            nl2Var.a(false, z2);
        }
        m0(z2);
        gdb gdbVar = this.R0;
        fh5 fh5Var = this.V0;
        fh5 fh5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(fh5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(fh5Var2, property2, M3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fh5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                M4 = 0.0f;
            } else {
                M4 = gl.M(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fh5Var, property2, M4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(gdbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = gl.M(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(gdbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(t43.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fh5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            M = 0.0f;
        } else {
            M = gl.M(16.0f);
        }
        fh5Var2.setTranslationY(M);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        fh5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(16.0f);
        }
        fh5Var.setTranslationY(M2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        gdbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = gl.M(16.0f);
        }
        gdbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        j49 j49Var = this.g1;
        if (j49Var == null) {
            j49 j49Var2 = new j49(2131624089, gl.M(28.0f), gl.M(28.0f), true, null);
            this.g1 = j49Var2;
            j49Var2.G *= 1.5f;
            j49Var = j49Var2;
        }
        this.h1.setAnimation(j49Var);
        j49 j49Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            j49Var3.I(i, false, false);
        } else if (z) {
            if (j49Var3.b0 > 20) {
                j49Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = j49Var3.b0;
            if (i2 != 0 && i2 < 43) {
                j49Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        rab rabVar;
        Runnable runnable2;
        ydb ydbVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        ab8 ab8Var = this.C1;
        if (ab8Var != null && (rabVar = this.L1) != null) {
            rabVar.j |= ab8Var.a();
            rab rabVar2 = this.L1;
            ab8 ab8Var2 = this.C1;
            File file = rabVar2.Z0;
            if (file != null) {
                file.delete();
                rabVar2.Z0 = null;
            }
            tp6 savedFilterState = ab8Var2.getSavedFilterState();
            rabVar2.a1 = savedFilterState;
            if (!rabVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = ab8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = rabVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, rabVar2.k0 / 2.0f, rabVar2.l0 / 2.0f);
                        matrix.postRotate(-rabVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        rabVar2.n0.preScale(rabVar2.k0 / createBitmap.getWidth(), rabVar2.l0 / createBitmap.getHeight());
                        rabVar2.k0 = createBitmap.getWidth();
                        rabVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = rabVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            rabVar2.Z0.delete();
                        }
                        String k = rab.k(rabVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = rabVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        rabVar2.Z0 = rab.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(rabVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                yc4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new tc7(rabVar2, createBitmap, z, runnable2, (byte) 17));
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
                rab rabVar3 = this.L1;
                if (!rabVar3.K && (ydbVar = this.Y0) != null) {
                    ydbVar.set(rabVar3);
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
            wdb wdbVar = this.i0;
            if (wdbVar.getMeasuredWidth() > 0 && wdbVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, wdbVar.getMeasuredWidth() / 2.0f, wdbVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(wdbVar.getMeasuredWidth() / wdbVar.getMeasuredHeight(), wdbVar.getMeasuredHeight() / wdbVar.getMeasuredWidth(), wdbVar.getMeasuredWidth() / 2.0f, wdbVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / wdbVar.getMeasuredWidth()) * this.L1.k0, (1.0f / wdbVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(wdbVar.getMeasuredWidth() / this.L1.i0, wdbVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(wx wxVar, boolean z) {
        if (this.A2) {
            return;
        }
        o56 o56Var = new o56(wxVar.b(), this.c, null, this.b, new pdb(this, (byte) 0));
        o56Var.S1 = A();
        o56Var.setOnDismissListener(new ow1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.A2 = true;
        o56Var.show();
    }

    public final void i() {
        s78 s78Var;
        if (this.K) {
            wdb wdbVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(wdbVar.getLeft(), wdbVar.getTop(), wdbVar.getMeasuredWidth(), wdbVar.getMeasuredHeight());
            beb bebVar = this.r;
            rectF.offset(bebVar.getX(), bebVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            gl.W1(f, rectF2, rectF, rectF3);
            wdbVar.setAlpha(this.J);
            wdbVar.setTranslationX((rectF3.left - wdbVar.getLeft()) - bebVar.getX());
            wdbVar.setTranslationY((rectF3.top - wdbVar.getTop()) - bebVar.getY());
            eeb eebVar = this.G;
            if (eebVar != null && (s78Var = eebVar.f) != null) {
                s78Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            wdbVar.setScaleX(rectF3.width() / wdbVar.getMeasuredWidth());
            wdbVar.setScaleY(rectF3.height() / wdbVar.getMeasuredHeight());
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
            ijc ijcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = ijcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(t43.h).withEndAction(new cdb(this, z, (byte) 1)).start();
                return;
            }
            ijcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        o6d o6dVar = this.W0;
        if (o6dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                gl.r(runnable);
            }
            tcb tcbVar = new tcb(this, (byte) 24);
            this.f2 = tcbVar;
            gl.e3(tcbVar, 2000L);
        } else if (o6dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            o6dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                o6dVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(o6dVar, property, f));
            this.g2.addListener(new t3a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                tcb tcbVar2 = new tcb(this, (byte) 25);
                this.f2 = tcbVar2;
                gl.e3(tcbVar2, 2000L);
            }
        }
    }

    public final void k() {
        rab rabVar;
        boolean z;
        if (this.w1 != null && (rabVar = this.L1) != null && rabVar.u) {
            File file = rabVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                rabVar = this.L1;
                rabVar.W0 = null;
            }
            rabVar.W0 = rab.w(this.c, "webp");
            ndb ndbVar = this.w1;
            rab rabVar2 = this.L1;
            ArrayList arrayList = rabVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap q0 = ndbVar.q0(arrayList, false, false, true, z, rabVar2);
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
                yc4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    yc4.g(e3, true);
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
        ocb ocbVar = this.r0;
        if (ocbVar != null) {
            ocbVar.dismiss();
            this.r0 = null;
        }
        ocb ocbVar2 = new ocb(this.b, 86400, this.a);
        ocbVar2.Q0();
        ocbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = ce7.s1(this.c).j1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        ocbVar2.R0(inputPeer);
        ocbVar2.z1 = this.N;
        ocbVar2.O1 = new vcb(this, (byte) 17);
        ocbVar2.F0(false);
        ocbVar2.O0(1);
        ocbVar2.M0(false);
        ocbVar2.Q1 = new vcb(this, (byte) 18);
        ocbVar2.N1 = new bdb(this, (byte) 11);
        this.r0 = ocbVar2;
        ocbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.l0(int, boolean, boolean):void");
    }

    public final void m() {
        boolean z;
        if (this.L == 0.0f && this.J >= 1.0f && !this.C2) {
            z = false;
        } else {
            z = true;
        }
        if (z == this.B2) {
            return;
        }
        g36 g36Var = this.E;
        if (g36Var != null) {
            g36Var.b(!z);
        }
        this.B2 = z;
    }

    public final void m0(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        float f;
        boolean z7;
        odb odbVar;
        byte b = this.g0;
        nl2 nl2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !nl2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        xdb xdbVar = this.B0;
        boolean i = xdbVar.i();
        ol2 ol2Var = this.H0;
        ol2Var.setSelected(i);
        if (nl2Var != null && nl2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !nl2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (odbVar = this.C0) != null && odbVar.a && !nl2Var.e && !xdbVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !nl2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(ol2Var, z6, z);
        c0(this.I0, nl2Var.e, z);
        if (xdbVar.i()) {
            f = xdbVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = nl2Var.e;
        jh5 jh5Var = this.o1;
        if (z9) {
            jh5Var.w();
        } else {
            jh5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        gl.Q3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        gl.Q3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ce7.e1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = ce7.e1().getFloat("frontflash_warmth", 0.9f);
            nl4 nl4Var = this.s;
            nl4Var.o = f;
            nl4Var.n = nl4.f(f);
            nl4Var.g();
            nl4Var.p = ce7.e1().getFloat("frontflash_intensity", 1.0f);
            nl4Var.i();
        }
    }

    public final void n0() {
        ewb ewbVar = this.I0;
        ewbVar.setTranslationX(-0.0f);
        float alpha = (ewbVar.getAlpha() * gl.M(46.0f)) + 0.0f;
        fwb fwbVar = this.G0;
        fwbVar.setTranslationX(-alpha);
        float alpha2 = (fwbVar.getAlpha() * gl.M(46.0f)) + alpha;
        ol2 ol2Var = this.H0;
        ol2Var.setTranslationX(-alpha2);
        float alpha3 = (ol2Var.getAlpha() * gl.M(46.0f)) + alpha2;
        ewb ewbVar2 = this.F0;
        ewbVar2.setTranslationX(-alpha3);
        float alpha4 = ewbVar2.getAlpha();
        ll4 ll4Var = this.o0;
        ll4Var.setTranslationX(0.0f);
        float alpha5 = ll4Var.getAlpha();
        float M = (alpha4 * gl.M(46.0f)) + alpha3 + gl.M(8.0f);
        hw hwVar = this.J0.a;
        hwVar.setPadding((int) ((alpha5 * gl.M(46.0f)) + 0.0f + gl.M(8.0f)), 0, (int) M, 0);
        hwVar.invalidate();
    }

    public final void o() {
        odb odbVar = this.C0;
        boolean z = false;
        if (odbVar != null && odbVar.getTextureView() != null) {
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
                    f += gl.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        j49 j49Var = this.i1;
        if (j49Var != null) {
            int[] iArr = j49Var.e;
            rab rabVar = this.L1;
            int i2 = 0;
            if (z) {
                if (rabVar != null && rabVar.y0) {
                    i2 = iArr[0];
                }
                j49Var.K(i2);
                j49 j49Var2 = this.i1;
                if (j49Var2 != null) {
                    j49Var2.start();
                    return;
                }
                return;
            }
            if (rabVar != null && rabVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            j49Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            ocb ocbVar = this.r0;
            if (ocbVar != null) {
                ocbVar.dismiss();
                this.r0 = null;
            }
            rab rabVar = this.L1;
            long j = 0;
            if (rabVar != null && !rabVar.h) {
                if ((this.w && rabVar.g) || rabVar.b != 0) {
                    rabVar.j = false;
                }
                rabVar.i(false);
            }
            this.L1 = null;
            dfc dfcVar = this.S;
            ydb ydbVar = this.Y0;
            if (dfcVar != null && ydbVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                bic bicVar = ydbVar.E;
                if (bicVar != null) {
                    bicVar.f0();
                    ydbVar.E.l0();
                    ydbVar.E = null;
                }
                bic bicVar2 = ydbVar.y;
                if (bicVar2 != null) {
                    j = bicVar2.S();
                    ydbVar.y.f0();
                    ydbVar.y.l0();
                    ydbVar.y = null;
                }
                bic bicVar3 = ydbVar.e;
                if (bicVar3 != null) {
                    j = bicVar3.S();
                    ydbVar.e.f0();
                    ydbVar.e.l0();
                    ydbVar.e = null;
                }
                dfcVar.a(Long.valueOf(j), new cdb(this, z, (byte) 2), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (ydbVar != null && !z) {
                ydbVar.set(null);
            }
            e(0.0f, z, new edb(this, (byte) 1));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            ep7.e().n(this, ep7.r2);
            int i = this.c;
            ep7.f(i).n(this, ep7.B5);
            ep7.f(i).n(this, ep7.d3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        edb edbVar = new edb(this, (byte) 0);
        ndb ndbVar = this.w1;
        rab rabVar = this.L1;
        if (ndbVar != null && rabVar != null) {
            rabVar.f();
            boolean r0 = ndbVar.r0();
            boolean z = ndbVar.y0.getPainting().E;
            Utilities.g.c(new m8a(this, ndbVar, rabVar.i0, rabVar.j0, rabVar, z, r0, edbVar, (byte) 1));
            return;
        }
        edbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new odb(this, activity, ce7.e1().getBoolean("stories_camera", false));
            c89 c89Var = this.P0;
            float f = 0.0f;
            if (c89Var != null) {
                c89Var.h0 = 0.0f;
                c89Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new bdb(this, (byte) 0));
            fwb fwbVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(fwbVar, z, true);
            ol2 ol2Var = this.H0;
            if (!this.C0.a) {
                f = gl.M(46.0f);
            }
            ol2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (ce7.e1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                ce7.e1().edit().putInt("storyhint2", ce7.e1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!ks3.g0(this.C0.getContext()) || !ce7.e1().getBoolean("dualcam", ks3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ce7.e1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            v09 v09Var = this.D0;
            if (v09Var == null) {
                v09Var = new v09(activity, new vcb(this, (byte) 2));
                this.D0 = v09Var;
            }
            v09Var.a(this.C0);
            mw9 mw9Var = this.E0;
            if (mw9Var != null) {
                xdb xdbVar = this.B0;
                Object blurRenderNode = xdbVar.getBlurRenderNode();
                mw9Var.G = xdbVar;
                mw9Var.H = blurRenderNode;
                mw9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        odb odbVar;
        if ((this.Q1 || this.R1) && (odbVar = this.C0) != null && odbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        rab rabVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (rabVar = this.L1) != null) {
            boolean z = rabVar.K;
            ydb ydbVar = this.Y0;
            tp6 tp6Var = null;
            if (!z) {
                if (rabVar.Z0 == null) {
                    q = ydbVar.getPhotoBitmap();
                } else {
                    bdb bdbVar = new bdb(this, (byte) 10);
                    Point point = gl.q;
                    q = rab.q(bdbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                bhc textureView = ydbVar.getTextureView();
                int orientation = ydbVar.getOrientation();
                rab rabVar2 = this.L1;
                if (rabVar2 != null) {
                    tp6Var = rabVar2.a1;
                }
                ab8 ab8Var = new ab8(this.b, textureView, bitmap, null, orientation, tp6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = ab8Var;
                this.r.addView(ab8Var);
                za8 za8Var = this.D1;
                if (za8Var != null) {
                    za8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                ydbVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                ra8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                wdb wdbVar = this.i0;
                if (blurControl != null) {
                    wdbVar.addView(blurControl);
                }
                ta8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    wdbVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new wcb(this, (byte) 13));
                this.C1.getCancelTextView().setOnClickListener(new wcb(this, (byte) 14));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(gl.M(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        wu4 wu4Var = this.N0;
        xdb xdbVar = this.B0;
        if (wu4Var != null) {
            if (xdbVar != null && xdbVar.i()) {
                z3 = true;
            } else {
                z3 = false;
            }
            wu4 wu4Var2 = this.N0;
            if (z3 != wu4Var2.Q) {
                wu4Var = wu4Var2;
            } else {
                return;
            }
        }
        if (this.b == null) {
            return;
        }
        if (wu4Var != null) {
            v();
        }
        hp6 hp6Var = this.n2;
        boolean z4 = !z;
        if (xdbVar != null && xdbVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        wu4 wu4Var3 = new wu4(this, this.c, this.b, this.a, hp6Var, z, z4, z2);
        this.N0 = wu4Var3;
        wu4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(xdbVar.i());
        this.N0.setMaxCount(Math.min(10, jl2.b() - xdbVar.getFilledCount()));
        this.N0.setOnBackClickListener(new tcb(this, (byte) 28));
        this.N0.setOnSelectListener(new xo2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new ni6(this, (byte) 2));
        z56 z56Var = this.m2;
        if (z56Var != null) {
            ar0 ar0Var = this.N0.e;
            ar0Var.B = z56Var;
            ar0Var.k0();
        }
        this.n.addView(this.N0, que.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jeb.t():void");
    }

    public final void u(boolean z) {
        v09 v09Var = this.D0;
        if (v09Var != null) {
            v09Var.f = null;
            Utilities.e.a((s09) v09Var.h);
            this.D0 = null;
            xdb xdbVar = this.B0;
            if (xdbVar != null) {
                xdbVar.c.b(null);
            }
        }
        mw9 mw9Var = this.E0;
        if (mw9Var != null) {
            mw9Var.G = null;
            mw9Var.H = null;
            mw9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new tcb(this, (byte) 6));
                return;
            }
            b0(new tcb(this, (byte) 7));
            this.C0.destroy(true, null);
            gl.C2(this.C0);
            xdb xdbVar2 = this.B0;
            if (xdbVar2 != null) {
                xdbVar2.setCameraView(null);
            }
            this.C0 = null;
        }
    }

    public final void v() {
        wu4 wu4Var = this.N0;
        if (wu4Var == null) {
            return;
        }
        this.n.removeView(wu4Var);
        this.N0 = null;
        ValueAnimator valueAnimator = this.o2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o2 = null;
        }
        hsa hsaVar = this.p2;
        if (hsaVar != null) {
            hsaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        ab8 ab8Var = this.C1;
        if (ab8Var == null) {
            return;
        }
        ab8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        wdb wdbVar = this.i0;
        if (textureView != null) {
            wdbVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        ra8 ra8Var = this.F1;
        if (ra8Var != null) {
            wdbVar.removeView(ra8Var);
            this.F1 = null;
        }
        ta8 ta8Var = this.G1;
        if (ta8Var != null) {
            wdbVar.removeView(ta8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        ndb ndbVar = this.w1;
        if (ndbVar != null) {
            ndbVar.B0.removeAllViews();
            ndb ndbVar2 = this.w1;
            ic1 ic1Var = ndbVar2.U1;
            if (ic1Var != null) {
                ic1Var.b.c();
                ce4 ce4Var = ic1Var.c;
                if (ce4Var != null) {
                    ce4Var.f = null;
                    w21 w21Var = (w21) ce4Var.g;
                    if (w21Var != null) {
                        w21Var.b();
                        ce4Var.g = null;
                    }
                    ic1Var.c = null;
                }
            }
            ndbVar2.y0.h();
            ndbVar2.B0.setVisibility(8);
            ndbVar2.A0.setVisibility(8);
            ndbVar2.o0.postRunnable(new uh6((byte) 12));
            py7 py7Var = ndbVar2.Y1;
            if (py7Var != null) {
                py7Var.dismiss();
            }
            bn2 bn2Var = ndbVar2.D1;
            if (bn2Var != null) {
                bn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            xc9 xc9Var = this.x1;
            wdb wdbVar = this.i0;
            if (xc9Var != null) {
                wdbVar.removeView(xc9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                wdbVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                wdbVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                wdbVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                wdbVar.removeView(view4);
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
