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
public final class seb implements kp7 {
    public static seb H2;
    public hm2 A0;
    public View A1;
    public final ndb A2;
    public final geb B0;
    public View B1;
    public boolean B2;
    public xdb C0;
    public kb8 C1;
    public boolean C2;
    public d19 D0;
    public final jb8 D1;
    public boolean D2;
    public final b46 E;
    public final ww9 E0;
    public TextureView E1;
    public ceb E2;
    public ValueAnimator F;
    public final owb F0;
    public bb8 F1;
    public float F2;
    public neb G;
    public final pwb G0;
    public db8 G1;
    public ValueAnimator G2;
    public float H;
    public final mm2 H0;
    public File H1;
    public final RectF I;
    public final owb I0;
    public ArrayList I1;
    public float J;
    public final lm2 J0;
    public ArrayList J1;
    public boolean K;
    public final tjc K0;
    public ArrayList K1;
    public float L;
    public boolean L0;
    public zab L1;
    public Float M;
    public boolean M0;
    public boolean M1;
    public boolean N;
    public jv4 N0;
    public long N1;
    public long O;
    public cs3 O0;
    public boolean O1;
    public boolean P;
    public final k89 P0;
    public int P1;
    public final qo Q;
    public final c61 Q0;
    public boolean Q1;
    public Runnable R;
    public final pdb R0;
    public boolean R1;
    public ofc S;
    public final tl4 S0;
    public boolean S1;
    public int T;
    public final tl4 T0;
    public boolean T1;
    public int U;
    public final ai5 U0;
    public float U1;
    public int V;
    public final ai5 V0;
    public int V1;
    public boolean W;
    public final a7d W0;
    public boolean W1;
    public boolean X;
    public final ei5 X0;
    public boolean X1;
    public boolean Y;
    public final heb Y0;
    public boolean Y1;
    public int Z;
    public final FrameLayout Z0;
    public String Z1;
    public final f73 a;
    public int a0;
    public final mvb a1;
    public AnimatorSet a2;
    public final Activity b;
    public int b0;
    public final kjc b1;
    public boolean b2;
    public final int c;
    public int c0;
    public final wo8 c1;
    public boolean c2;
    public boolean d;
    public final RectF d0;
    public final ieb d1;
    public boolean d2;
    public boolean e;
    public final RectF e0;
    public final odb e1;
    public boolean e2;
    public final WindowManager f;
    private final Path f0;
    public final mr3 f1;
    public Runnable f2;
    public byte g0;
    public q49 g1;
    public AnimatorSet g2;
    public final WindowManager.LayoutParams h;
    public int h0;
    public final t49 h1;
    public wbb h2;
    public final feb i0;
    public q49 i1;
    public boolean i2;
    public final FrameLayout j0;
    public ImageView j1;
    public AnimatorSet j2;
    public final LinearLayout k0;
    public final b91 k1;
    public ValueAnimator k2;
    public final FrameLayout l0;
    public final ei5 l1;
    public boolean l2;
    public final ebb m0;
    public final ei5 m1;
    public u66 m2;
    public final reb n;
    public final FrameLayout n0;
    public final ei5 n1;
    public bq6 n2;
    public final tl4 o0;
    public final ei5 o1;
    public ValueAnimator o2;
    public final a5a p0;
    public final xo8 p1;
    public qsa p2;
    public final yoa q0;
    public final k8c q1;
    public Boolean q2;
    public final keb r;
    public wcb r0;
    public zc1 r1;
    public edb r2;
    public final vl4 s;
    public final tm0 s0;
    public deb s1;
    public AnimatorSet s2;
    public final n10 t0;
    public eeb t1;
    public boolean t2;
    public final fi9 u0;
    public final mvb u1;
    public int u2;
    public boolean v0;
    public final c61 v1;
    public ArrayList v2;
    public boolean w;
    public long w0;
    public wdb w1;
    public oeb w2;
    public long x;
    public String x0;
    public hd9 x1;
    public boolean x2;
    public jeb y;
    public TLRPC.InputPeer y0;
    public View y1;
    public bdb y2;
    public ucb z0;
    public View z1;
    public om3 z2;

    public seb(Activity activity, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        float f2;
        f73 f73Var = new f73();
        this.a = f73Var;
        this.x = 0L;
        this.I = new RectF();
        this.N = true;
        this.Q = new qo((int[]) null);
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = (byte) 0;
        this.h0 = -1;
        this.z0 = new ucb();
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
        sdb sdbVar = new sdb(this);
        this.e2 = true;
        this.l2 = true;
        this.u2 = -1;
        this.A2 = new qv4() {
            @Override
            public final void a(nv4 nv4Var, int[] iArr) {
                k89 k89Var = seb.this.P0;
                if (k89Var != null) {
                    k89Var.h();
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
        hm.m(layoutParams);
        layoutParams.flags = -2013200128;
        layoutParams.softInputMode = 16;
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        this.f = windowManager;
        reb rebVar = new reb(this, activity);
        this.n = rebVar;
        idb idbVar = new idb(this, (byte) 7);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(rebVar, idbVar);
        this.n.setFocusable(true);
        this.n.setImportantForAccessibility(2);
        vl4 vl4Var = new vl4(activity, windowManager, this.n, layoutParams);
        this.s = vl4Var;
        vl4Var.a(new aeb(this));
        this.n.addView(this.s.b, new ViewGroup.LayoutParams(-1, -1));
        reb rebVar2 = this.n;
        keb kebVar = new keb(this, activity);
        this.r = kebVar;
        rebVar2.addView(kebVar);
        keb kebVar2 = this.r;
        feb febVar = new feb(this, activity);
        this.i0 = febVar;
        kebVar2.addView(febVar);
        this.r.addView(this.s.c, new ViewGroup.LayoutParams(-1, -1));
        this.s0 = new tm0(this.i0);
        this.t0 = new Object();
        keb kebVar3 = this.r;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.j0 = frameLayout;
        kebVar3.addView(frameLayout);
        keb kebVar4 = this.r;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        this.l0 = frameLayout2;
        kebVar4.addView(frameLayout2);
        keb kebVar5 = this.r;
        ebb ebbVar = new ebb((byte) 1, activity, this);
        this.m0 = ebbVar;
        kebVar5.addView(ebbVar);
        this.m0.setVisibility(8);
        this.m0.setAlpha(0.0f);
        keb kebVar6 = this.r;
        FrameLayout frameLayout3 = new FrameLayout(activity);
        this.n0 = frameLayout3;
        kebVar6.addView(frameLayout3);
        v31.a(this.n, new oz((byte) 15));
        geb gebVar = new geb(this, activity, this.s0, this.r, f73Var);
        this.B0 = gebVar;
        reb rebVar3 = this.n;
        Objects.requireNonNull(rebVar3);
        gebVar.setCancelGestures(new bab(rebVar3, (byte) 6));
        this.B0.setResetState(new bdb(this, (byte) 22));
        this.i0.addView(this.B0, dve.e(-1, -1, 119));
        this.B0.setOnClickListener(new cdb(this, (byte) 14));
        feb febVar2 = this.i0;
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        febVar2.setBackgroundColor(i2);
        feb febVar3 = this.i0;
        yj yjVar = blc.a;
        febVar3.setOutlineProvider(new zkc(0, hm.L(12.0f)));
        this.i0.setClipToOutline(true);
        bdb bdbVar = new bdb(this, (byte) 23);
        ?? view = new View(activity);
        view.a = new TextPaint(1);
        view.b = new TextPaint(1);
        r53 r53Var = r53.h;
        view.s = new mn((View) view, 0L, 350L, r53Var);
        view.J = new z48(view, (byte) 9);
        view.y = bdbVar;
        this.D1 = view;
        heb hebVar = new heb(this, activity, this.s0, this.t0);
        this.Y0 = hebVar;
        hebVar.setCollageView(this.B0);
        heb hebVar2 = this.Y0;
        hebVar2.w = new bdb(this, (byte) 24);
        hebVar2.setOnTapListener(new bdb(this, (byte) 25));
        this.Y0.setVisibility(8);
        heb hebVar3 = this.Y0;
        hebVar3.O = new bdb(this, (byte) 26);
        this.i0.addView(hebVar3, dve.e(-1, -1, 119));
        this.i0.addView(this.D1, dve.e(-1, -1, 119));
        reb rebVar4 = this.n;
        ieb iebVar = new ieb(this, activity, rebVar4, rebVar4, this.r, f73Var, this.s0);
        this.d1 = iebVar;
        iebVar.setAccount(i);
        this.d1.setUiBlurBitmap(new vpa((byte) 10));
        v31.a(this.m0, new s20(this, (byte) 21));
        this.d1.setOnHeightUpdate(new ddb(this, (byte) 14));
        this.d1.setOnPeriodUpdate(new ddb(this, (byte) 5));
        long j = this.O;
        if (j != 0) {
            this.d1.setDialogId(j);
        }
        this.d1.setOnPremiumHint(new ddb(this, (byte) 6));
        this.d1.setOnKeyboardOpen(new ddb(this, (byte) 7));
        fi9 fi9Var = new fi9((byte) 12, activity, this);
        this.u0 = fi9Var;
        this.r.addView(fi9Var);
        mvb mvbVar = new mvb(activity, this.r, this.i0, f73Var, this.s0);
        this.a1 = mvbVar;
        mvbVar.setOnTimelineClick(new bdb(this, (byte) 18));
        this.a1.setOnHeightChange(new bdb(this, (byte) 19));
        this.Y0.setVideoTimelineView(this.a1);
        this.a1.setVisibility(8);
        this.a1.setAlpha(0.0f);
        this.a1.setMaxCount(1);
        FrameLayout frameLayout4 = new FrameLayout(activity);
        this.Z0 = frameLayout4;
        frameLayout4.addView(this.a1, dve.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        kjc kjcVar = new kjc(activity);
        this.b1 = kjcVar;
        kjcVar.setVisibility(8);
        this.b1.a(false);
        this.Z0.addView(this.b1, dve.d(-1, 25.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        this.m0.addView(this.Z0, dve.d(-1, 413.0f, 87, 0.0f, 0.0f, 0.0f, 68.0f));
        this.m0.addView(this.d1, dve.d(-1, -1.0f, 87, 0.0f, 200.0f, 0.0f, 0.0f));
        this.B0.setTimelineView(this.a1);
        this.B0.setPreviewView(this.Y0);
        mvb mvbVar2 = new mvb(activity, this.r, this.i0, f73Var, this.s0);
        this.u1 = mvbVar2;
        mvbVar2.Y0 = true;
        mvbVar2.setVisibility(8);
        this.u1.setAlpha(0.0f);
        this.m0.addView(this.u1, dve.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 6.0f));
        odb odbVar = new odb(this, activity, f73Var, this.s0);
        this.e1 = odbVar;
        odbVar.setVisibility(8);
        this.m0.addView(this.e1, dve.e(-1, -2, 85));
        ?? imageView = new ImageView(activity);
        this.o0 = imageView;
        imageView.setContentDescription(nd6.M0(2131754874, null));
        tl4 tl4Var = this.o0;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        tl4Var.setScaleType(scaleType);
        this.o0.setImageResource(2131232283);
        tl4 tl4Var2 = this.o0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        tl4Var2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.o0.setBackground(brb.f0(553648127, 1, -1));
        this.o0.setOnClickListener(new cdb(this, (byte) 3));
        this.j0.addView(this.o0, dve.e(56, 56, 51));
        this.s.a(this.o0);
        a5a a5aVar = new a5a(activity, i);
        this.p0 = a5aVar;
        a5aVar.a(false, false);
        this.p0.setOnClickListener(new y09(this, activity, (byte) 26));
        this.j0.addView(this.p0, dve.d(-1, 56.0f, 51, 50.0f, 0.0f, 50.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        this.q0 = yoaVar;
        yoaVar.setTextSize(20);
        this.q0.setGravity(19);
        this.q0.setTextColor(-1);
        this.q0.setTypeface(hm.o());
        this.q0.l(nd6.M0(2131746048, null), false);
        this.q0.getPaint().setShadowLayer(hm.N(1.0f), 0.0f, 1.0f, 1073741824);
        this.q0.setAlpha(0.0f);
        this.q0.setVisibility(8);
        this.q0.setEllipsizeByGradient(true);
        this.q0.setRightPadding(hm.L(144.0f));
        this.j0.addView(this.q0, dve.d(-1, 56.0f, 55, 71.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.k0 = linearLayout;
        linearLayout.setOrientation(0);
        this.k0.setGravity(5);
        this.j0.addView(this.k0, dve.d(-1, 56.0f, 7, 0.0f, 0.0f, 8.0f, 0.0f));
        ddb ddbVar = new ddb(this, (byte) 8);
        reb rebVar5 = this.n;
        ?? imageView2 = new ImageView(activity);
        imageView2.x = true;
        imageView2.y = true;
        imageView2.h = ddbVar;
        imageView2.a = i;
        imageView2.b = rebVar5;
        imageView2.setScaleType(scaleType);
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView2.setBackground(brb.f0(553648127, 1, -1));
        imageView2.setVisibility(8);
        imageView2.setAlpha(0.0f);
        imageView2.setOnClickListener(new jg3(imageView2, (byte) 5));
        imageView2.f = new kj2(hm.L(18.0f), hm.L(2.0f), -1);
        imageView2.d();
        this.f1 = imageView2;
        ei5 ei5Var = new ei5(activity, 1);
        ei5Var.o(1.0f, -71.0f);
        ei5Var.d = 2000L;
        ei5Var.V = false;
        ei5Var.I.r(true, false);
        this.l1 = ei5Var;
        ei5Var.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.l1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? imageView3 = new ImageView(activity);
        this.h1 = imageView3;
        imageView3.setScaleType(scaleType);
        t49 t49Var = this.h1;
        zab zabVar = this.L1;
        if (zabVar != null && zabVar.Y) {
            i3 = 2131231764;
        } else {
            i3 = 2131231755;
        }
        t49Var.setImageResource(i3);
        this.h1.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.h1.setBackground(brb.f0(553648127, 1, -1));
        this.h1.setOnClickListener(new cdb(this, (byte) 4));
        this.h1.setVisibility(8);
        this.h1.setAlpha(0.0f);
        b91 b91Var = new b91(activity);
        this.k1 = b91Var;
        b91Var.setBackground(brb.f0(553648127, 1, -1));
        this.k1.setVisibility(8);
        this.k1.setAlpha(0.0f);
        this.k1.setOnClickListener(new cdb(this, (byte) 5));
        this.k0.addView(this.k1, dve.r(46, 56, 53));
        this.k0.addView(this.h1, dve.r(46, 56, 53));
        this.k0.addView(this.f1, dve.e(46, 56, 53));
        owb owbVar = new owb(activity);
        this.F0 = owbVar;
        owbVar.setBackground(brb.f0(553648127, 1, -1));
        this.F0.setOnClickListener(new cdb(this, (byte) 6));
        this.F0.setOnLongClickListener(new zt(this, (byte) 18));
        this.F0.setVisibility(8);
        this.F0.setAlpha(0.0f);
        this.s.a(this.F0);
        this.j0.addView(this.F0, dve.e(56, 56, 53));
        pwb pwbVar = new pwb(activity);
        this.G0 = pwbVar;
        pwbVar.setContentDescription(nd6.M0(2131754882, null));
        this.G0.setOnClickListener(new cdb(this, (byte) 7));
        boolean g0 = jt3.g0(activity);
        pwb pwbVar2 = this.G0;
        if (g0) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        pwbVar2.setVisibility(i4);
        pwb pwbVar3 = this.G0;
        if (g0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        pwbVar3.setAlpha(f);
        this.s.a(this.G0);
        this.j0.addView(this.G0, dve.e(56, 56, 53));
        ?? owbVar2 = new owb(activity);
        this.H0 = owbVar2;
        owbVar2.setContentDescription(nd6.M0(2131754891, null));
        this.H0.setBackground(brb.f0(553648127, 1, -1));
        if (this.A0 == null) {
            this.A0 = (hm2) hm2.a().get(6);
        }
        this.H0.setOnClickListener(new cdb(this, (byte) 8));
        this.H0.a(new im2(this.A0, false), false);
        this.H0.setSelected(false);
        this.H0.setVisibility(0);
        this.H0.setAlpha(1.0f);
        this.s.a(this.H0);
        this.j0.addView(this.H0, dve.e(56, 56, 53));
        owb owbVar3 = new owb(activity);
        this.I0 = owbVar3;
        owbVar3.setContentDescription(nd6.M0(2131754890, null));
        this.I0.setBackground(brb.f0(553648127, 1, -1));
        this.I0.a(new im2(new hm2("../../.."), true), false);
        this.I0.setVisibility(8);
        this.I0.setAlpha(0.0f);
        this.I0.setOnClickListener(new cdb(this, (byte) 9));
        this.s.a(this.I0);
        this.j0.addView(this.I0, dve.e(56, 56, 53));
        lm2 lm2Var = new lm2(activity, this.s);
        this.J0 = lm2Var;
        lm2Var.a.x0(6);
        this.J0.setSelected((hm2) null);
        this.J0.setOnLayoutClick(new ddb(this, (byte) 9));
        this.j0.addView(this.J0, dve.e(-1, 56, 53));
        ei5 ei5Var2 = new ei5(activity, 1);
        ei5Var2.o(1.0f, -20.0f);
        ei5Var2.d = 5000L;
        ei5Var2.j(true);
        ei5Var2.u(nd6.M0(2131744338, null));
        ei5Var2.r0 = new jva((byte) 4);
        this.m1 = ei5Var2;
        ei5Var2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.m1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ei5 ei5Var3 = new ei5(activity, 2);
        ei5Var3.o(0.0f, 28.0f);
        ei5Var3.d = 5000L;
        ei5Var3.q(true);
        this.n1 = ei5Var3;
        this.j0.addView(ei5Var3, dve.d(-1, -1.0f, 48, 0.0f, 0.0f, 52.0f, 0.0f));
        ei5 ei5Var4 = new ei5(activity, 1);
        ei5Var4.o(1.0f, -20.0f);
        ei5Var4.d = 5000L;
        ei5Var4.u(nd6.M0(2131744326, null));
        this.o1 = ei5Var4;
        ei5Var4.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        this.j0.addView(this.o1, dve.d(-1, -1.0f, 48, 0.0f, 52.0f, 0.0f, 0.0f));
        ?? view2 = new View(activity);
        Paint paint = new Paint(1);
        view2.a = paint;
        Paint paint2 = new Paint(1);
        view2.b = paint2;
        view2.e = new mn((View) view2, 0L, 250L, r53Var);
        paint2.setColor(-907224);
        paint.setColor(1056964608);
        io ioVar = new io(false, true, true);
        view2.c = ioVar;
        ioVar.n(0.3f, 250L, r53Var);
        ioVar.w(hm.L(13.0f));
        ioVar.u(-1);
        ioVar.x(hm.o());
        ioVar.setCallback(view2);
        ioVar.b = 1;
        view2.a(0L, false);
        this.K0 = view2;
        i0(false, false);
        this.j0.addView(this.K0, dve.d(-1, 45.0f, 55, 56.0f, 0.0f, 56.0f, 0.0f));
        this.s.a(this.K0);
        MediaController.R();
        k89 k89Var = new k89(activity);
        this.P0 = k89Var;
        k89Var.setDelegate(sdbVar);
        k89 k89Var2 = this.P0;
        if (this.P1 == 1) {
            z = true;
        } else {
            z = false;
        }
        k89Var2.o0 = -1.0f;
        k89Var2.p0 = z;
        k89Var2.invalidate();
        this.l0.addView(this.P0, dve.e(-1, 100, 87));
        this.s.a(this.P0);
        k89 k89Var3 = this.P0;
        if (this.B0.i()) {
            f2 = this.B0.getFilledProgress();
        } else {
            f2 = 0.0f;
        }
        k89Var3.e(true, f2);
        c61 c61Var = new c61(f73Var, activity, true);
        this.Q0 = c61Var;
        c61Var.setRoundRadius(24);
        this.Q0.setColor(-2473124);
        this.Q0.i(nd6.M0(2131748510, null), false, true);
        this.Q0.setAlpha(0.0f);
        this.Q0.setScaleX(0.8f);
        this.Q0.setScaleY(0.8f);
        this.Q0.setVisibility(8);
        this.l0.addView(this.Q0, dve.d(-1, 48.0f, 87, 20.0f, 20.0f, 20.0f, 20.0f));
        this.Q0.setOnClickListener(new cdb(this, (byte) 10));
        ei5 ei5Var5 = new ei5(activity, 3);
        ei5Var5.q(true);
        ei5Var5.u(nd6.M0(2131744336, null));
        ei5Var5.h = hm.L(320.0f);
        ei5Var5.d = 5000L;
        ei5Var5.L = Layout.Alignment.ALIGN_CENTER;
        this.X0 = ei5Var5;
        this.l0.addView(ei5Var5, dve.d(-1, -1.0f, 80, 0.0f, 0.0f, 0.0f, 100.0f));
        a7d a7dVar = new a7d(activity);
        this.W0 = a7dVar;
        a7dVar.N = false;
        a7dVar.setAlpha(0.0f);
        this.l0.addView(this.W0, dve.d(-1, 50.0f, 81, 0.0f, 0.0f, 0.0f, 108.0f));
        this.W0.setDelegate(new idb(this, (byte) 8));
        a7d a7dVar2 = this.W0;
        this.U1 = 0.0f;
        a7dVar2.b(false, 0.0f);
        ww9 ww9Var = new ww9(activity, i, new bdb(this, (byte) 21));
        this.E0 = ww9Var;
        ww9Var.c = new ddb(this, (byte) 10);
        this.l0.addView(ww9Var, dve.d(-1, 80.0f, 87, 0.0f, 0.0f, 0.0f, 90.0f));
        pdb pdbVar = new pdb(this, activity);
        this.R0 = pdbVar;
        pdbVar.setOnSwitchModeListener(new ddb(this, (byte) 11));
        this.R0.setOnSwitchingModeListener(new ddb(this, (byte) 12));
        this.n0.addView(this.R0, dve.e(-1, 48, 55));
        this.s.a(this.R0);
        ?? imageView4 = new ImageView(activity);
        this.S0 = imageView4;
        imageView4.setContentDescription(nd6.M0(2131754747, null));
        this.S0.setImageResource(2131232791);
        this.S0.setScaleType(scaleType);
        this.S0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.S0.setBackground(brb.f0(553648127, 1, -1));
        this.n0.addView(this.S0, dve.d(24, 24.0f, 19, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.S0);
        this.S0.setOnClickListener(new cdb(this, (byte) 11));
        ?? imageView5 = new ImageView(activity);
        this.T0 = imageView5;
        imageView5.setContentDescription(nd6.M0(2131748512, null));
        this.T0.setImageResource(2131232792);
        this.T0.setScaleType(scaleType);
        this.T0.setColorFilter(new PorterDuffColorFilter(-1, mode));
        this.T0.setBackground(brb.f0(553648127, 1, -1));
        this.n0.addView(this.T0, dve.d(24, 24.0f, 21, 20.0f, 0.0f, 20.0f, 4.0f));
        this.s.a(this.T0);
        this.T0.setOnClickListener(new cdb(this, (byte) 12));
        ai5 ai5Var = new ai5(activity);
        this.U0 = ai5Var;
        this.n0.addView(ai5Var, dve.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.U0);
        ai5 ai5Var2 = new ai5(activity);
        this.V0 = ai5Var2;
        ai5Var2.a.t(nd6.M0(2131744325, null), false, true);
        ai5Var2.invalidate();
        this.V0.setAlpha(0.0f);
        this.n0.addView(this.V0, dve.d(-1, 32.0f, 17, 8.0f, 0.0f, 8.0f, 8.0f));
        this.s.a(this.V0);
        c61 c61Var2 = new c61(f73Var, activity, true);
        c61Var2.setRoundRadius(24);
        this.v1 = c61Var2;
        c61Var2.setVisibility(8);
        this.v1.setAlpha(0.0f);
        this.v1.i(nd6.M0(2131744311, null), false, true);
        this.v1.setOnClickListener(new cdb(this, (byte) 13));
        this.n0.addView(this.v1, dve.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        ?? frameLayout5 = new FrameLayout(activity);
        frameLayout5.b = new ArrayList();
        frameLayout5.e = true;
        frameLayout5.h = true;
        View view3 = new View(activity);
        frameLayout5.a = view3;
        view3.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1711276032, 0}));
        frameLayout5.addView(view3, dve.e(-1, -1, 119));
        frameLayout5.a(0, 2131231744, nd6.M0(2131754809, null));
        frameLayout5.a(2, 2131232290, nd6.M0(2131754751, null));
        frameLayout5.a(1, 2131232292, nd6.M0(2131754802, null));
        frameLayout5.a(3, 2131231734, nd6.M0(2131751632, null));
        frameLayout5.a(4, 2131232289, nd6.M0(2131754806, null));
        String M0 = nd6.M0(2131745336, null);
        frameLayout5.d = M0;
        frameLayout5.e = true;
        vo8 vo8Var = new vo8(frameLayout5, activity, M0, true);
        frameLayout5.c = vo8Var;
        vo8Var.setContentDescription(nd6.M0(2131745336, null));
        frameLayout5.addView(frameLayout5.c, dve.c(-2.0f, -2));
        frameLayout5.e();
        this.c1 = frameLayout5;
        frameLayout5.setVisibility(8);
        this.c1.setOnClickListener(new ddb(this, (byte) 13));
        this.n0.addView(this.c1, dve.e(-1, 52, 23));
        k8c k8cVar = new k8c(activity);
        this.q1 = k8cVar;
        k8cVar.setAlpha(0.0f);
        this.q1.setVisibility(8);
        this.i0.addView(this.q1, dve.d(-1, 120.0f, 81, 0.0f, 0.0f, 0.0f, 16.0f));
        xo8 xo8Var = new xo8(activity, i, f73Var);
        this.p1 = xo8Var;
        this.i0.addView(xo8Var, dve.e(-1, -1, 119));
        m0(false);
    }

    public static seb D(Activity activity, int i) {
        seb sebVar = H2;
        if (sebVar != null && (sebVar.b != activity || sebVar.c != i)) {
            sebVar.p(false);
            sebVar = null;
            H2 = null;
        }
        if (sebVar == null) {
            seb sebVar2 = new seb(activity, i);
            H2 = sebVar2;
            return sebVar2;
        }
        return sebVar;
    }

    public static SpannableString l(Context context) {
        SpannableString spannableString = new SpannableString("c");
        Drawable e = b10.e(context, 2131232789);
        int L = hm.L(35.0f);
        int i = -L;
        e.setBounds(i / 4, i, (L / 4) * 3, 0);
        spannableString.setSpan(new beb(e, e), 0, 1, 33);
        return spannableString;
    }

    public static void w() {
        seb sebVar = H2;
        if (sebVar != null) {
            sebVar.p(false);
        }
        H2 = null;
    }

    public final int A() {
        ArrayList arrayList = this.J1;
        if (arrayList != null) {
            return arrayList.size();
        }
        zab zabVar = this.L1;
        if (zabVar != null) {
            return zabVar.r();
        }
        return 1;
    }

    public final String B() {
        xdb xdbVar = this.C0;
        if (xdbVar != null && xdbVar.getCameraSession() != null) {
            if (this.C0.isFrontface() && !this.C0.getCameraSession().hasFlashModes()) {
                n();
                return (String) this.v2.get(this.u2);
            }
            return this.C0.getCameraSession().getCurrentFlashMode();
        }
        return null;
    }

    public final cs3 C() {
        if (this.O0 == null) {
            cs3 cs3Var = new cs3(this.b);
            this.O0 = cs3Var;
            this.l0.addView(cs3Var, dve.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 78.0f));
        }
        return this.O0;
    }

    public final String E() {
        int i;
        xdb xdbVar = this.C0;
        if (xdbVar != null && xdbVar.getCameraSession() != null) {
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
            q49 q49Var = new q49(2131624235, hm.L(28.0f), hm.L(28.0f), true, null);
            this.i1 = q49Var;
            q49Var.h = true;
            zab zabVar = this.L1;
            if (zabVar != null && zabVar.y0) {
                q49Var.H(35);
                this.i1.K(36);
            } else {
                q49Var.K(0);
                this.i1.H(0);
            }
            this.i1.a0 = true;
            int v0 = brb.v0(brb.J9, this.a);
            this.i1.L(v0, "Sunny");
            this.i1.L(v0, "Path 6");
            this.i1.L(v0, "Path");
            this.i1.L(v0, "Path 5");
            this.i1.j();
            ImageView imageView = new ImageView(this.b);
            this.j1 = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.j1.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
            this.j1.setBackground(brb.f0(553648127, 1, -1));
            this.j1.setOnClickListener(new cdb(this, (byte) 0));
            this.j1.setVisibility(8);
            this.j1.setImageDrawable(this.i1);
            this.j1.setAlpha(0.0f);
            this.k0.addView(this.j1, 0, dve.r(46, 56, 53));
        }
        return this.j1;
    }

    public final void G() {
        wdb wdbVar = this.w1;
        if (wdbVar == null) {
            return;
        }
        this.w2 = null;
        wdbVar.getTopLayout().setAlpha(0.0f);
        this.w1.getTopLayout().setTranslationY(-hm.L(16.0f));
        this.w1.getBottomLayout().setAlpha(0.0f);
        this.w1.getBottomLayout().setTranslationY(hm.L(48.0f));
        this.w1.getWeightChooserView().setTranslationX(-hm.L(32.0f));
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
            if (jv4Var.getTranslationY() < (this.n.getMeasuredHeight() - ((int) (hm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + hm.m)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J(int r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.J(int, boolean):void");
    }

    public final void K(Runnable runnable, long j) {
        if (!this.T1 && this.L1 != null) {
            wbb wbbVar = this.h2;
            if (wbbVar != null) {
                hm.r(wbbVar);
            }
            this.i2 = true;
            this.T1 = true;
            this.h2 = new wbb(this, runnable, (byte) 1);
            heb hebVar = this.Y0;
            hebVar.setAlpha(0.0f);
            hebVar.setVisibility(0);
            hebVar.n(this.L1, this.h2, j);
            hebVar.q(this.L1, false);
            hm.d3(this.h2, 800L);
        }
    }

    public final boolean L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.L():boolean");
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
        k89 k89Var = this.P0;
        int i9 = 8;
        if (i == 0) {
            u(false);
            k89Var.setVisibility(8);
            this.W0.setVisibility(8);
            this.R0.setVisibility(8);
            f(false, false);
            d0(false);
        }
        ieb iebVar = this.d1;
        ebb ebbVar = this.m0;
        if (i == 2) {
            this.u1.setVisibility(8);
            if (i2 == 1) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ebbVar.setVisibility(i8);
            iebVar.setVisibility(8);
            this.v1.setVisibility(8);
        }
        kjc kjcVar = this.b1;
        heb hebVar = this.Y0;
        if (i == 1) {
            this.c1.setVisibility(8);
            if (i2 == 2) {
                i5 = 0;
            } else {
                i5 = 8;
            }
            ebbVar.setVisibility(i5);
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
            hebVar.setVisibility(i6);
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
            k8c k8cVar = this.q1;
            k8cVar.setAlpha(0.0f);
            k8cVar.setVisibility(8);
            kjcVar.setVisibility(8);
            this.I1 = null;
            this.J1 = null;
            this.K1 = null;
        }
        jb8 jb8Var = this.D1;
        if (i2 == 1) {
            zab zabVar = this.L1;
            if (zabVar == null || !zabVar.n) {
                t();
                G();
            }
            if (jb8Var != null) {
                jb8Var.setAllowTouch(false);
            }
            hebVar.x(2, false);
            hebVar.x(3, false);
            hebVar.x(4, false);
            hebVar.x(5, false);
            hebVar.x(7, false);
            zab zabVar2 = this.L1;
            j = 0;
            if (zabVar2 != null && zabVar2.h0 >= 30000) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            kjcVar.setVisibility(i4);
            ebbVar.setAlpha(1.0f);
            ebbVar.setTranslationY(0.0f);
            zab zabVar3 = this.L1;
            if (zabVar3 == null || zabVar3.J0 == 0) {
                i9 = 0;
            }
            iebVar.setVisibility(i9);
        } else {
            j = 0;
        }
        if (i2 == 0 && this.W1) {
            C().setVisibility(0);
            cs3 C = C();
            C.r.e(true, 0.0f);
            C.a(true);
            ke3 ke3Var = C.h;
            if (ke3Var != null) {
                hm.r(ke3Var);
            }
            ke3 ke3Var2 = new ke3(C, (byte) 19);
            C.h = ke3Var2;
            hm.d3(ke3Var2, 3500L);
            k89Var.h();
        }
        this.W1 = false;
        if (jb8Var != null) {
            if (i2 == 1 && ((i3 = this.h0) == -1 || i3 == 1)) {
                z2 = true;
            } else {
                z2 = false;
            }
            jb8Var.setAllowTouch(z2);
        }
        if (iebVar != null) {
            if (i2 != 1) {
                z = true;
            } else {
                z = false;
            }
            iebVar.e0 = z;
        }
        if (i2 == 1) {
            int i10 = this.c;
            iu6.d0(i10).D(0);
            iu6.d0(i10).Y0(false, true, false, 0);
            iu6.d0(i10).Y0(false, true, false, 2);
            z8b P1 = ye7.t1(i10).P1();
            if (P1.Q == j) {
                P1.R();
            }
            ye7.t1(i10).P1().T();
        }
    }

    public final void N(int r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.N(int, int):void");
    }

    public final void O() {
        this.d = true;
        this.w = false;
        if (this.K) {
            feb febVar = this.i0;
            febVar.setAlpha(1.0f);
            febVar.setTranslationX(0.0f);
            febVar.setTranslationY(0.0f);
            this.j0.setAlpha(1.0f);
            this.l0.setAlpha(1.0f);
            this.n.setBackgroundColor(-16777216);
            if (this.g0 == 2) {
                this.v1.setAlpha(1.0f);
            }
        }
        bdb bdbVar = this.y2;
        if (bdbVar != null) {
            bdbVar.run();
            this.y2 = null;
        } else {
            P();
        }
        zab zabVar = this.L1;
        if (zabVar != null) {
            if (zabVar.n) {
                t();
                G();
                r();
            } else if (zabVar.u) {
                if (zabVar.K) {
                    this.Y0.t(zabVar, null, 0L);
                }
                r();
            }
        }
    }

    public final void P() {
        fd9 fd9Var;
        int i;
        if (this.g0 == 0) {
            ValueAnimator valueAnimator = this.F;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.y2 = new bdb(this, (byte) 8);
            } else {
                a0(false);
            }
        }
        ieb iebVar = this.d1;
        if (iebVar != null) {
            iebVar.f.s();
        }
        k89 k89Var = this.P0;
        if (k89Var != null) {
            k89Var.h();
        }
        xo8 xo8Var = this.p1;
        if (xo8Var != null) {
            z8b P1 = ye7.t1(xo8Var.a).P1();
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) P1.i.f(aec.h(P1.a).n);
            if (peerStories != null) {
                i = peerStories.stories.size();
            } else {
                i = 0;
            }
            xo8Var.b = P1.b.m() + i + 1;
            xo8Var.c.invalidate();
        }
        wdb wdbVar = this.w1;
        if (wdbVar != null && (fd9Var = wdbVar.E0.d) != null) {
            fd9Var.postRunnable(fd9Var.x);
        }
        heb hebVar = this.Y0;
        if (hebVar != null) {
            hebVar.x(0, false);
        }
        hs3 hs3Var = ye7.t1(this.c).P1().w;
        if (!hs3Var.c && !hs3Var.d) {
            hs3Var.d = true;
            ds3 ds3Var = new ds3(hs3Var, (byte) 1);
            nh7 a0 = nh7.a0(hs3Var.a);
            a0.a.c(new ec7((Object) a0, false, (Object) ds3Var, (byte) 17));
        }
    }

    public final void Q(int i, int i2) {
        boolean z;
        wdb wdbVar;
        deb debVar;
        eeb eebVar;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        wdb wdbVar2;
        if (i2 == 0) {
            this.o0.setVisibility(8);
        }
        if (i == 0 && (wdbVar2 = this.w1) != null) {
            wdbVar2.setVisibility(8);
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
        if ((i2 == 0 || i == 0) && (wdbVar = this.w1) != null) {
            wdbVar.T0.setLayerType(0, null);
        }
        jb8 jb8Var = this.D1;
        if (jb8Var != null) {
            if (i2 != 1 && i2 != -1) {
                z2 = false;
            }
            jb8Var.setAllowTouch(z2);
        }
        if (i2 == 3) {
            deb debVar2 = this.s1;
            if (debVar2 != null) {
                debVar2.setAppearProgress(1.0f);
            }
        } else if (i == 3 && (debVar = this.s1) != null) {
            debVar.setVisibility(8);
            this.s1.setAppearProgress(0.0f);
            deb debVar3 = this.s1;
            debVar3.y = null;
            p43 p43Var = debVar3.f;
            p43Var.M = null;
            p43Var.d = null;
            p43Var.K = false;
            debVar3.d.setVisibility(8);
            debVar3.a.setCropEditorDrawing(null);
        }
        if (i2 == 4) {
            eeb eebVar2 = this.t1;
            if (eebVar2 != null) {
                eebVar2.setAppearProgress(1.0f);
            }
        } else if (i == 4 && (eebVar = this.t1) != null) {
            eebVar.setVisibility(8);
            this.t1.setAppearProgress(0.0f);
            eeb eebVar3 = this.t1;
            eebVar3.b = null;
            p43 p43Var2 = eebVar3.h;
            p43Var2.M = null;
            p43Var2.d = null;
            p43Var2.K = false;
            eebVar3.e.setVisibility(8);
            eebVar3.setVisibility(8);
        }
    }

    public final void R(meb mebVar) {
        xy n;
        reb rebVar;
        if (this.d) {
            return;
        }
        int i = this.c;
        if (ye7.t1(i).y2()) {
            i5.b(i);
            return;
        }
        int i2 = 0;
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        this.t0.g = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rebVar = this.n) != null && rebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, rebVar, layoutParams);
            windowManager.addView(rebVar, layoutParams);
            g0();
        }
        this.B0.setCameraThumb(z());
        if (this.w0 == 0 && (n = ye7.t1(i).P1().n()) != null && n.a(i, 1)) {
            h0(n, true);
        }
        J(0, false);
        l0(-1, false, false);
        RectF rectF = this.I;
        if (mebVar != null) {
            this.G = mebVar;
            this.K = mebVar.a;
            rectF.set(mebVar.c);
            this.H = mebVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hm.q;
            rectF.set(0.0f, hm.L(100.0f), point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z = this.K;
        if (!z && z) {
            i2 = -14737633;
        }
        this.i0.setBackgroundColor(i2);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        e(1.0f, true, new bdb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void S(leb lebVar, zab zabVar, long j) {
        int i;
        View view;
        if (this.d) {
            return;
        }
        int i2 = this.c;
        if (ye7.t1(i2).y2()) {
            i5.b(i2);
            return;
        }
        this.v0 = false;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (view = this.n) != null && view.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, view, layoutParams);
            windowManager.addView(view, layoutParams);
            g0();
        }
        this.L1 = zabVar;
        this.P1 = zabVar.K ? 1 : 0;
        this.t0.g = false;
        RectF rectF = this.I;
        if (lebVar != null) {
            this.G = lebVar;
            this.K = lebVar.a;
            rectF.set(lebVar.c);
            this.H = lebVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hm.q;
            rectF.set(0.0f, hm.L(100.0f), point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z = this.K;
        int i3 = 1;
        if (!z && z) {
            i = -14737633;
        } else {
            i = 0;
        }
        this.i0.setBackgroundColor(i);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        zab zabVar2 = this.L1;
        if (zabVar2 != null) {
            this.d1.setText(zabVar2.C0);
        }
        K(new bdb(this, (byte) 2), j);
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
        bw5 bw5Var;
        heb hebVar = this.Y0;
        if (hebVar != null) {
            hebVar.x(4, true);
        }
        ieb iebVar = this.d1;
        if (iebVar != null && (bw5Var = iebVar.V0) != null) {
            bw5Var.u();
            iebVar.V0 = null;
        }
        jn8 jn8Var = new jn8((e) new ydb(this, (byte) 1), 14, false);
        jn8Var.setOnDismissListener(new ldb(this, (byte) 1));
        jn8Var.show();
    }

    public final void U(leb lebVar, zab zabVar) {
        int i;
        boolean z;
        int i2;
        xy n;
        reb rebVar;
        if (this.d) {
            return;
        }
        int i3 = this.c;
        if (ye7.t1(i3).y2()) {
            i5.b(i3);
            return;
        }
        this.v0 = true;
        this.e = false;
        this.D2 = false;
        WindowManager windowManager = this.f;
        if (windowManager != null && (rebVar = this.n) != null && rebVar.getParent() == null) {
            WindowManager.LayoutParams layoutParams = this.h;
            hm.s3(windowManager, rebVar, layoutParams);
            windowManager.addView(rebVar, layoutParams);
            g0();
        }
        this.L1 = zabVar;
        ycb.a(i3, zabVar);
        zab zabVar2 = this.L1;
        if (zabVar2 != null && zabVar2.K) {
            i = 1;
        } else {
            i = 0;
        }
        this.P1 = i;
        if (zabVar2 != null && zabVar2.u && i == 1) {
            z = true;
        } else {
            z = false;
        }
        this.t0.g = z;
        if (this.w0 == 0 && (n = ye7.t1(i3).P1().n()) != null && n.a(i3, 1)) {
            h0(n, true);
        }
        RectF rectF = this.I;
        if (lebVar != null) {
            this.G = lebVar;
            this.K = lebVar.a;
            rectF.set(lebVar.c);
            this.H = lebVar.b;
            this.G.e();
        } else {
            this.K = false;
            Point point = hm.q;
            rectF.set(0.0f, hm.L(100.0f), point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
        }
        keb kebVar = this.r;
        kebVar.c();
        boolean z2 = this.K;
        if (!z2 && z2) {
            i2 = -14737633;
        } else {
            i2 = 0;
        }
        this.i0.setBackgroundColor(i2);
        kebVar.setTranslationX(0.0f);
        kebVar.setTranslationY(0.0f);
        kebVar.b(0.0f);
        kebVar.setScaleX(1.0f);
        kebVar.setScaleY(1.0f);
        this.L = 0.0f;
        hm.e2(this.b);
        zab zabVar3 = this.L1;
        if (zabVar3 != null) {
            this.d1.setText(zabVar3.C0);
        }
        this.c1.b(true, false);
        J(1, false);
        l0(-1, false, false);
        e(1.0f, true, new bdb(this, (byte) 27));
        b();
        this.w0 = 0L;
        this.x0 = "";
    }

    public final void V() {
        hd9 hd9Var = this.x1;
        if (hd9Var != null) {
            hd9Var.bringToFront();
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
        k8c k8cVar = this.q1;
        if (k8cVar != null) {
            k8cVar.bringToFront();
        }
        jb8 jb8Var = this.D1;
        if (jb8Var != null) {
            jb8Var.bringToFront();
        }
        bb8 bb8Var = this.F1;
        if (bb8Var != null) {
            bb8Var.bringToFront();
        }
        db8 db8Var = this.G1;
        if (db8Var != null) {
            db8Var.bringToFront();
        }
        xo8 xo8Var = this.p1;
        if (xo8Var != null) {
            xo8Var.bringToFront();
        }
        zc1 zc1Var = this.r1;
        if (zc1Var != null) {
            zc1Var.bringToFront();
        }
    }

    public final void W(zab zabVar, boolean z) {
        File file;
        View view;
        float f;
        zab zabVar2;
        boolean z2;
        int i;
        if (zabVar != null && this.Y0.getWidth() > 0 && this.Y0.getHeight() > 0) {
            if (z) {
                file = zabVar.O0;
            } else {
                file = zabVar.N0;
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
            hm.m0 = true;
            view.draw(canvas);
            hm.m0 = false;
            canvas.restore();
            Paint paint = new Paint(2);
            mhc textureView = this.Y0.getTextureView();
            if (zabVar.K && !zabVar.u && textureView != null) {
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
            File file2 = zabVar.Q0;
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
                    fd4.g(e, true);
                }
            }
            File file3 = zabVar.P0;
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
                    fd4.g(e2, true);
                }
            }
            wdb wdbVar = this.w1;
            if (wdbVar != null && wdbVar.H0 != null) {
                canvas.save();
                canvas.scale(f, f);
                wdb wdbVar2 = this.w1;
                wdbVar2.y0 = true;
                hz7 hz7Var = wdbVar2.H0;
                hz7Var.a = true;
                hz7Var.draw(canvas);
                wdb wdbVar3 = this.w1;
                wdbVar3.H0.a = false;
                wdbVar3.y0 = false;
                canvas.restore();
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 40, 22, true);
            File w = zab.w(this.c, "jpg");
            if (z) {
                zabVar2 = zabVar;
                z2 = z;
                Utilities.g.c(new zc7(this, createBitmap, z2, w, zabVar2, (byte) 22));
            } else {
                zabVar2 = zabVar;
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
                    fd4.g(e3, true);
                }
            }
            if (!z2) {
                zabVar2.N0 = w;
            }
            zabVar2.b1 = createScaledBitmap;
        }
    }

    public final void X() {
        xy n;
        int size;
        char c;
        View[] viewPages;
        int i;
        lbc[] lbcVarArr;
        wcb wcbVar = this.r0;
        BitmapDrawable bitmapDrawable = null;
        if (wcbVar != null) {
            wcbVar.dismiss();
            this.r0 = null;
        }
        boolean z = this.O1;
        xx0 xx0Var = xx0.APP_ERROR;
        if (z) {
            mr3 mr3Var = this.f1;
            mr3Var.getClass();
            mr3Var.c(nd6.N0("VideoConvertFail"));
            xx0Var.a();
            vo8 vo8Var = this.c1.c;
            int i2 = -this.V1;
            this.V1 = i2;
            hm.A3(i2, vo8Var, null);
            return;
        }
        ieb iebVar = this.d1;
        if (iebVar != null && iebVar.o()) {
            xx0Var.a();
            jo joVar = iebVar.w;
            int i3 = -this.V1;
            this.V1 = i3;
            hm.A3(i3, joVar, null);
            iebVar.e();
            return;
        }
        zab zabVar = this.L1;
        int i4 = this.c;
        if ((zabVar == null || (!zabVar.g && zabVar.J0 == 0)) && (n = ye7.t1(i4).e0.n()) != null && n.a(i4, A())) {
            h0(n, false);
            return;
        }
        this.L1.D0 = ye7.t1(i4).m5();
        f73 f73Var = this.a;
        char c2 = 1;
        if (iebVar != null && !this.L1.D0) {
            CharSequence text = iebVar.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (((tpb[]) spannable.getSpans(0, text.length(), tpb.class)).length > 0 || ((URLSpan[]) spannable.getSpans(0, text.length(), URLSpan.class)).length > 0) {
                    new d41(this.n, f73Var).Q(2131624341, 36, hm.N2(nd6.M0(2131744203, null), brb.Xc, 0, new mdb(this, (byte) 2), f73Var)).k(true);
                    int i5 = -this.V1;
                    this.V1 = i5;
                    hm.A3(i5, iebVar, null);
                    return;
                }
            }
        }
        zab zabVar2 = this.L1;
        if (!zabVar2.g && zabVar2.J0 == 0) {
            if (this.O != 0) {
                zabVar2.v0 = ye7.t1(i4).k1(this.O);
            }
            heb hebVar = this.Y0;
            hebVar.x(3, true);
            wcb wcbVar2 = new wcb(this.b, this.L1.I0, f73Var);
            wcbVar2.S0(this.L1.E0);
            wcbVar2.R0(this.L1.v0);
            wcbVar2.z1 = this.N;
            wcbVar2.O1 = new ddb(this, (byte) 15);
            wcbVar2.F0(!this.B0.i());
            ArrayList arrayList = this.J1;
            if (arrayList == null) {
                size = this.L1.r();
            } else {
                size = arrayList.size();
            }
            wcbVar2.O0(size);
            wcbVar2.M0(false);
            CharSequence text2 = iebVar.getText();
            ArrayList arrayList2 = new ArrayList();
            if (text2 instanceof Spanned) {
                for (lbc lbcVar : (lbc[]) ((Spanned) text2).getSpans(0, text2.length(), lbc.class)) {
                    if (lbcVar != null) {
                        try {
                            TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(Long.parseLong(lbcVar.getURL())));
                            if (Y1 != null && !nec.D(Y1) && nec.p(Y1) != null && !arrayList2.contains(Y1)) {
                                arrayList2.add(nec.p(Y1));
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
                            TLObject d2 = ye7.t1(i4).d2(charSequence);
                            if (d2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) d2;
                                if (!user.bot && !nec.D(user)) {
                                    i = i4;
                                    if (user.id != 777000 && !nec.B(user) && !arrayList2.contains(charSequence)) {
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
                    TLObject d22 = ye7.t1(i8).d2(charSequence2);
                    if (d22 instanceof TLRPC.User) {
                        TLRPC.User user2 = (TLRPC.User) d22;
                        if (!user2.bot && !nec.D(user2) && user2.id != 777000 && !nec.B(user2) && !arrayList2.contains(charSequence2)) {
                            arrayList2.add(charSequence2);
                        }
                    }
                }
            } else {
                c = 1;
            }
            wcbVar2.M1 = arrayList2;
            wcbVar2.Q1 = new ddb(this, (byte) 16);
            wcbVar2.R1 = new ddb(this, (byte) 17);
            wcbVar2.N1 = new idb(this, (byte) 11);
            this.r0 = wcbVar2;
            zab zabVar3 = this.L1;
            if (zabVar3.K) {
                if (hebVar != null && !zabVar3.f0 && this.g0 != 2) {
                    zabVar3.e0 = hebVar.getCurrentPosition();
                    rfc ddbVar = new ddb(this, (byte) 18);
                    View view = this.x1;
                    View view2 = this.A1;
                    View[] viewArr = new View[3];
                    viewArr[0] = hebVar;
                    viewArr[c] = view;
                    viewArr[2] = view2;
                    hebVar.g(ddbVar, viewArr);
                }
                wcb wcbVar3 = this.r0;
                Bitmap bitmap = this.L1.g0;
                bdb bdbVar = new bdb(this, (byte) 28);
                if (bitmap != null) {
                    wcbVar3.getClass();
                    bitmapDrawable = new BitmapDrawable(bitmap);
                }
                wcbVar3.V1 = bitmapDrawable;
                wcbVar3.W1 = bdbVar;
                is1 is1Var = wcbVar3.l1;
                if (is1Var != null) {
                    for (View view3 : is1Var.getViewPages()) {
                        if (view3 instanceof rcb) {
                            rcb rcbVar = (rcb) view3;
                            rcbVar.h(false);
                            rcbVar.f(false);
                        }
                    }
                }
            }
            this.r0.setOnDismissListener(new ldb(this, (byte) 0));
            this.r0.show();
            return;
        }
        zabVar2.l = false;
        g(null);
        p0();
    }

    public final void Y(neb nebVar) {
        int i = 0;
        RectF rectF = this.I;
        if (nebVar != null) {
            this.G = nebVar;
            this.K = nebVar.a;
            rectF.set(nebVar.c);
            this.H = nebVar.b;
        } else {
            this.G = null;
            this.K = false;
            Point point = hm.q;
            rectF.set(0.0f, hm.L(100.0f), point.x, hm.L(100.0f) + point.y);
            this.H = hm.L(8.0f);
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
                    Drawable mutate = activity.getResources().getDrawable(2131232789).mutate();
                    mutate.setColorFilter(new PorterDuffColorFilter(1040187391, PorterDuff.Mode.MULTIPLY));
                    go2 go2Var = new go2(new ColorDrawable(-14540254), mutate);
                    int L = hm.L(64.0f);
                    int L2 = hm.L(64.0f);
                    go2Var.e = L;
                    go2Var.f = L2;
                    this.B0.setCameraThumb(go2Var);
                    if (activity.shouldShowRequestPermissionRationale("android.permission.CAMERA")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, activity);
                        int i = brb.L5;
                        alertDialog$Builder.l(2131624117, 72, brb.w0(null, i, false), null);
                        alertDialog$Builder.m(i, null);
                        SpannableStringBuilder S2 = hm.S2(nd6.M0(2131747003, null));
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.U = S2;
                        alertDialog$Builder.j(nd6.M0(2131746995, null), new idb(this, (byte) 5));
                        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
                        ieVar.show();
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
                    CameraController.getInstance().initCamera(new bdb(this, (byte) 15));
                }
            }
        }
    }

    public final void b() {
        ArrayList arrayList = rv4.a().c;
        ndb ndbVar = this.A2;
        if (!arrayList.contains(ndbVar)) {
            arrayList.add(ndbVar);
        }
        int i = this.c;
        op7.f(i).a(this, op7.B5);
        op7.f(i).a(this, op7.c3);
    }

    public final void b0(Runnable runnable) {
        xdb xdbVar = this.C0;
        if (xdbVar != null && xdbVar.getTextureView() != null) {
            try {
                Utilities.i.c(new kza(this, this.C0.getTextureView().getBitmap(), runnable, (byte) 16));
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
        keb kebVar = this.r;
        float f = kebVar.a;
        float f2 = kebVar.b;
        kebVar.getAlpha();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.k2 = ofFloat;
        ofFloat.addUpdateListener(new gz1(this, f, f2, (byte) 6));
        this.k2.setDuration(340L);
        this.k2.setInterpolator(r53.h);
        this.k2.addListener(new udb(this, (byte) 0));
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
            animate.alpha(f).setUpdateListener(new vdb(this, (byte) 1)).setListener(new qx(this, z, view, (byte) 14)).setDuration(320L).setInterpolator(r53.h).start();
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
        cs3 cs3Var;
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
                this.r2 = new edb(this, z, (byte) 1);
                return;
            }
            ValueAnimator valueAnimator = this.o2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.o2 = null;
            }
            qsa qsaVar = this.p2;
            if (qsaVar != null) {
                qsaVar.d();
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
            if (z && (cs3Var = this.O0) != null) {
                cs3Var.a(false);
            }
            int i2 = 4;
            keb kebVar = this.r;
            if (kebVar != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                kebVar.setImportantForAccessibility(i);
            }
            jv4 jv4Var3 = this.N0;
            if (z) {
                i2 = 0;
            }
            jv4Var3.setImportantForAccessibility(i2);
            this.q2 = Boolean.valueOf(z);
            float translationY = this.N0.getTranslationY();
            reb rebVar = this.n;
            if (z) {
                height = 0.0f;
            } else {
                height = (rebVar.getHeight() - this.N0.h()) + (hm.n * 2.5f);
            }
            rebVar.getHeight();
            jv4 jv4Var4 = this.N0;
            jv4Var4.L = !z;
            if (this.k2 == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.l2 = z2;
            if (z) {
                qsa qsaVar2 = new qsa(jv4Var4, qsa.p, height);
                this.p2 = qsaVar2;
                qsaVar2.m.a(0.75f);
                this.p2.m.b(350.0f);
                this.p2.a(new g32(this, height, (byte) 2));
                this.p2.h();
            } else {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, height);
                this.o2 = ofFloat;
                ofFloat.addUpdateListener(new jdb(this, (byte) 0));
                this.o2.addListener(new udb(this, (byte) 1));
                this.o2.setDuration(450L);
                this.o2.setInterpolator(r53.h);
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
            fd4.g(e, true);
        }
    }

    @Override
    public final void didReceivedNotification(int r5, int r6, java.lang.Object... r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.didReceivedNotification(int, int, java.lang.Object[]):void");
    }

    public final void e(float f, boolean z, Runnable runnable) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.F = null;
        }
        keb kebVar = this.r;
        if (z) {
            this.Q.d();
            op7.e().k(op7.j1, 512);
            this.M = Float.valueOf(this.L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.F = ofFloat;
            ofFloat.addUpdateListener(new jdb(this, (byte) 5));
            this.F.addListener(new sl4(this, f, runnable, (byte) 5));
            if (f < 1.0f && this.w) {
                this.F.setDuration(250L);
                this.F.setInterpolator(r53.h);
            } else if (f <= 0.0f && kebVar.a >= hm.L(20.0f)) {
                if (f < 0.0f && this.P) {
                    this.F.setDuration(200L);
                    this.F.setInterpolator(r53.h);
                    this.P = false;
                } else {
                    this.F.setDuration(400L);
                    this.F.setInterpolator(r53.h);
                }
            } else {
                this.F.setDuration(300L);
                this.F.setInterpolator(new aa4());
            }
            this.F.start();
            return;
        }
        this.M = null;
        this.J = f;
        i();
        kebVar.invalidate();
        this.n.invalidate();
        runnable.run();
        m();
    }

    public final void e0(String str) {
        int i;
        owb owbVar = this.F0;
        owbVar.clearAnimation();
        xdb xdbVar = this.C0;
        if ((xdbVar != null && xdbVar.isDual()) || this.b2) {
            str = null;
        }
        this.Z1 = str;
        boolean z = false;
        if (str == null) {
            c0(owbVar, false, true);
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode != 3551) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && str.equals("auto")) {
                    owbVar.setContentDescription(nd6.M0(2131754911, null));
                    i = 2131231756;
                }
            } else {
                str.equals("off");
            }
            owbVar.setContentDescription(nd6.M0(2131754910, null));
            i = 2131231757;
        } else {
            if (str.equals("on")) {
                owbVar.setContentDescription(nd6.M0(2131754909, null));
                i = 2131231758;
            }
            owbVar.setContentDescription(nd6.M0(2131754910, null));
            i = 2131231757;
        }
        if (owbVar.n != i) {
            owbVar.n = i;
            ValueAnimator valueAnimator = owbVar.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                owbVar.r = null;
            }
            owbVar.setDrawable(i);
        }
        if (this.g0 == 0 && !this.J0.e && this.Z1 != null && !H()) {
            z = true;
        }
        c0(owbVar, z, true);
    }

    public final void f(boolean z, boolean z2) {
        float f;
        float L;
        float L2;
        float f2;
        float L3;
        float L4;
        lm2 lm2Var;
        if (z) {
            ei5 ei5Var = this.m1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            ei5 ei5Var2 = this.n1;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
            }
            ei5 ei5Var3 = this.l1;
            if (ei5Var3 != null) {
                ei5Var3.f(true);
            }
            ei5 ei5Var4 = this.X0;
            if (ei5Var4 != null) {
                ei5Var4.f(true);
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
        if (z && (lm2Var = this.J0) != null && lm2Var.e) {
            lm2Var.a(false, z2);
        }
        m0(z2);
        pdb pdbVar = this.R0;
        ai5 ai5Var = this.V0;
        ai5 ai5Var2 = this.U0;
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
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ai5Var2, property, f2);
            Property property2 = View.TRANSLATION_Y;
            if (z && this.g0 == 0 && !H()) {
                L3 = 0.0f;
            } else {
                L3 = hm.L(16.0f);
            }
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ai5Var2, property2, L3);
            if (z || this.g0 != 0 || !H()) {
                f3 = 0.0f;
            }
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ai5Var, property, f3);
            if (!z && this.g0 == 0 && H()) {
                L4 = 0.0f;
            } else {
                L4 = hm.L(16.0f);
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ai5Var, property2, L4);
            if (z || this.g0 != 0 || H()) {
                f4 = 0.0f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(pdbVar, property, f4);
            if (z || this.g0 != 0 || H()) {
                f5 = hm.L(16.0f);
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(pdbVar, property2, f5));
            this.a2.setDuration(260L);
            this.a2.setInterpolator(r53.h);
            this.a2.start();
            return;
        }
        if (z && this.g0 == 0 && !H()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ai5Var2.setAlpha(f);
        if (z && this.g0 == 0 && !H()) {
            L = 0.0f;
        } else {
            L = hm.L(16.0f);
        }
        ai5Var2.setTranslationY(L);
        if (z || this.g0 != 0 || !H()) {
            f3 = 0.0f;
        }
        ai5Var.setAlpha(f3);
        if (!z && this.g0 == 0 && H()) {
            L2 = 0.0f;
        } else {
            L2 = hm.L(16.0f);
        }
        ai5Var.setTranslationY(L2);
        if (z || this.g0 != 0 || H()) {
            f4 = 0.0f;
        }
        pdbVar.setAlpha(f4);
        if (z || this.g0 != 0 || H()) {
            f5 = hm.L(16.0f);
        }
        pdbVar.setTranslationY(f5);
    }

    public final void f0(boolean z, boolean z2) {
        q49 q49Var = this.g1;
        if (q49Var == null) {
            q49 q49Var2 = new q49(2131624089, hm.L(28.0f), hm.L(28.0f), true, null);
            this.g1 = q49Var2;
            q49Var2.G *= 1.5f;
            q49Var = q49Var2;
        }
        this.h1.setAnimation(q49Var);
        q49 q49Var3 = this.g1;
        int i = 20;
        if (!z2) {
            if (!z) {
                i = 0;
            }
            q49Var3.I(i, false, false);
        } else if (z) {
            if (q49Var3.b0 > 20) {
                q49Var3.I(0, false, false);
            }
            this.g1.K(20);
            this.g1.start();
        } else {
            int i2 = q49Var3.b0;
            if (i2 != 0 && i2 < 43) {
                q49Var3.K(43);
                this.g1.start();
            }
        }
    }

    public final void g(Runnable runnable) {
        zab zabVar;
        Runnable runnable2;
        heb hebVar;
        float f;
        boolean z;
        Bitmap.CompressFormat compressFormat;
        kb8 kb8Var = this.C1;
        if (kb8Var != null && (zabVar = this.L1) != null) {
            zabVar.j |= kb8Var.a();
            zab zabVar2 = this.L1;
            kb8 kb8Var2 = this.C1;
            File file = zabVar2.Z0;
            if (file != null) {
                file.delete();
                zabVar2.Z0 = null;
            }
            nq6 savedFilterState = kb8Var2.getSavedFilterState();
            zabVar2.a1 = savedFilterState;
            if (!zabVar2.K) {
                if (savedFilterState.a()) {
                    if (runnable != null) {
                        runnable.run();
                    }
                } else {
                    Bitmap bitmap = kb8Var2.getBitmap();
                    if (bitmap == null) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    } else {
                        Matrix matrix = new Matrix();
                        int i = zabVar2.R;
                        float f2 = 1.0f;
                        if (i == 1) {
                            f = -1.0f;
                        } else {
                            f = 1.0f;
                        }
                        if (i == 2) {
                            f2 = -1.0f;
                        }
                        matrix.postScale(f, f2, zabVar2.k0 / 2.0f, zabVar2.l0 / 2.0f);
                        matrix.postRotate(-zabVar2.Q);
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                        zabVar2.n0.preScale(zabVar2.k0 / createBitmap.getWidth(), zabVar2.l0 / createBitmap.getHeight());
                        zabVar2.k0 = createBitmap.getWidth();
                        zabVar2.l0 = createBitmap.getHeight();
                        bitmap.recycle();
                        File file2 = zabVar2.Z0;
                        if (file2 != null && file2.exists()) {
                            zabVar2.Z0.delete();
                        }
                        String k = zab.k(zabVar2.L);
                        String str = "webp";
                        if (!"png".equals(k) && !"webp".equals(k)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int i2 = zabVar2.a;
                        if (!z) {
                            str = "jpg";
                        }
                        zabVar2.Z0 = zab.w(i2, str);
                        if (runnable == null) {
                            try {
                                FileOutputStream fileOutputStream = new FileOutputStream(zabVar2.Z0);
                                if (z) {
                                    compressFormat = Bitmap.CompressFormat.WEBP;
                                } else {
                                    compressFormat = Bitmap.CompressFormat.JPEG;
                                }
                                createBitmap.compress(compressFormat, 90, fileOutputStream);
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                            createBitmap.recycle();
                        } else {
                            runnable2 = runnable;
                            Utilities.i.c(new pd7(zabVar2, createBitmap, z, runnable2, (byte) 16));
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
                zab zabVar3 = this.L1;
                if (!zabVar3.K && (hebVar = this.Y0) != null) {
                    hebVar.set(zabVar3);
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
            feb febVar = this.i0;
            if (febVar.getMeasuredWidth() > 0 && febVar.getMeasuredHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.reset();
                int i = this.L1.Q;
                if (i != 0) {
                    matrix.postRotate(-i, febVar.getMeasuredWidth() / 2.0f, febVar.getMeasuredHeight() / 2.0f);
                    if ((this.L1.Q / 90) % 2 == 1) {
                        matrix.postScale(febVar.getMeasuredWidth() / febVar.getMeasuredHeight(), febVar.getMeasuredHeight() / febVar.getMeasuredWidth(), febVar.getMeasuredWidth() / 2.0f, febVar.getMeasuredHeight() / 2.0f);
                    }
                }
                matrix.postScale((1.0f / febVar.getMeasuredWidth()) * this.L1.k0, (1.0f / febVar.getMeasuredHeight()) * this.L1.l0);
                matrix.postConcat(this.L1.n0);
                matrix.postScale(febVar.getMeasuredWidth() / this.L1.i0, febVar.getMeasuredHeight() / this.L1.j0);
                this.E1.setTransform(matrix);
                this.E1.invalidate();
            }
        }
    }

    public final void h0(xy xyVar, boolean z) {
        if (this.B2) {
            return;
        }
        j66 j66Var = new j66(xyVar.b(), this.c, null, this.b, new ydb(this, (byte) 0));
        j66Var.S1 = A();
        j66Var.setOnDismissListener(new nx1(this, z, (byte) 1));
        this.Y0.x(7, true);
        this.B2 = true;
        j66Var.show();
    }

    public final void i() {
        c88 c88Var;
        if (this.K) {
            feb febVar = this.i0;
            RectF rectF = this.e0;
            rectF.set(febVar.getLeft(), febVar.getTop(), febVar.getMeasuredWidth(), febVar.getMeasuredHeight());
            keb kebVar = this.r;
            rectF.offset(kebVar.getX(), kebVar.getY());
            float f = this.J;
            RectF rectF2 = this.I;
            RectF rectF3 = this.d0;
            hm.X1(rectF2, rectF, f, rectF3);
            febVar.setAlpha(this.J);
            febVar.setTranslationX((rectF3.left - febVar.getLeft()) - kebVar.getX());
            febVar.setTranslationY((rectF3.top - febVar.getTop()) - kebVar.getY());
            neb nebVar = this.G;
            if (nebVar != null && (c88Var = nebVar.f) != null) {
                c88Var.setTranslationX((rectF.left - rectF2.left) * this.J);
                this.G.f.setTranslationY((rectF.top - rectF2.top) * this.J);
            }
            febVar.setScaleX(rectF3.width() / febVar.getMeasuredWidth());
            febVar.setScaleY(rectF3.height() / febVar.getMeasuredHeight());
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
            tjc tjcVar = this.K0;
            if (z2) {
                ViewPropertyAnimator animate = tjcVar.animate();
                if (z) {
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(350L).setInterpolator(r53.h).withEndAction(new edb(this, z, (byte) 2)).start();
                return;
            }
            tjcVar.clearAnimation();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.j():void");
    }

    public final void j0(boolean z) {
        Integer num;
        float f;
        a7d a7dVar = this.W0;
        if (a7dVar.getTag() != null && z) {
            Runnable runnable = this.f2;
            if (runnable != null) {
                hm.r(runnable);
            }
            mdb mdbVar = new mdb(this, (byte) 0);
            this.f2 = mdbVar;
            hm.d3(mdbVar, 2000L);
        } else if (a7dVar.getTag() != null || z) {
            AnimatorSet animatorSet = this.g2;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (z) {
                num = 1;
            } else {
                num = null;
            }
            a7dVar.setTag(num);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.g2 = animatorSet2;
            animatorSet2.setDuration(180L);
            if (z) {
                a7dVar.setVisibility(0);
            }
            AnimatorSet animatorSet3 = this.g2;
            Property property = View.ALPHA;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animatorSet3.playTogether(ObjectAnimator.ofFloat(a7dVar, property, f));
            this.g2.addListener(new b4a((byte) 5, this, z));
            this.g2.start();
            if (z) {
                mdb mdbVar2 = new mdb(this, (byte) 1);
                this.f2 = mdbVar2;
                hm.d3(mdbVar2, 2000L);
            }
        }
    }

    public final void k() {
        zab zabVar;
        boolean z;
        if (this.w1 != null && (zabVar = this.L1) != null && zabVar.u) {
            File file = zabVar.W0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                zabVar = this.L1;
                zabVar.W0 = null;
            }
            zabVar.W0 = zab.w(this.c, "webp");
            wdb wdbVar = this.w1;
            zab zabVar2 = this.L1;
            ArrayList arrayList = zabVar2.T0;
            if (this.P1 != 1) {
                z = true;
            } else {
                z = false;
            }
            Bitmap q0 = wdbVar.q0(arrayList, false, false, true, z, zabVar2);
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
                fd4.g(e2, true);
                try {
                    this.L1.W0.delete();
                } catch (Exception e3) {
                    fd4.g(e3, true);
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
        wcb wcbVar = this.r0;
        if (wcbVar != null) {
            wcbVar.dismiss();
            this.r0 = null;
        }
        wcb wcbVar2 = new wcb(this.b, 86400, this.a);
        wcbVar2.Q0();
        wcbVar2.S0(this.z0);
        TLRPC.InputPeer inputPeer = this.y0;
        if (inputPeer == null) {
            if (this.O != 0) {
                inputPeer = ye7.t1(this.c).k1(this.O);
            } else {
                inputPeer = new TLRPC.TL_inputPeerSelf();
            }
        }
        wcbVar2.R0(inputPeer);
        wcbVar2.z1 = this.N;
        wcbVar2.O1 = new ddb(this, (byte) 19);
        wcbVar2.F0(false);
        wcbVar2.O0(1);
        wcbVar2.M0(false);
        wcbVar2.Q1 = new ddb(this, (byte) 20);
        wcbVar2.N1 = new idb(this, (byte) 12);
        this.r0 = wcbVar2;
        wcbVar2.show();
    }

    public final void l0(int r25, boolean r26, boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.l0(int, boolean, boolean):void");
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
        b46 b46Var = this.E;
        if (b46Var != null) {
            b46Var.b(!z);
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
        xdb xdbVar;
        byte b = this.g0;
        lm2 lm2Var = this.J0;
        boolean z8 = false;
        if (b == 0 && this.P1 == 1 && !lm2Var.e && !H()) {
            z2 = true;
        } else {
            z2 = false;
        }
        i0(z2, z);
        geb gebVar = this.B0;
        boolean i = gebVar.i();
        mm2 mm2Var = this.H0;
        mm2Var.setSelected(i);
        if (lm2Var != null && lm2Var.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c0(this.o0, z3, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && this.Z1 != null && !lm2Var.e && !H()) {
            z4 = true;
        } else {
            z4 = false;
        }
        c0(this.F0, z4, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && (xdbVar = this.C0) != null && xdbVar.a && !lm2Var.e && !gebVar.i()) {
            z5 = true;
        } else {
            z5 = false;
        }
        c0(this.G0, z5, z);
        if (!this.b2 && this.P1 != -1 && this.g0 == 0 && !lm2Var.e) {
            z6 = true;
        } else {
            z6 = false;
        }
        c0(mm2Var, z6, z);
        c0(this.I0, lm2Var.e, z);
        if (gebVar.i()) {
            f = gebVar.getFilledProgress();
        } else {
            f = 0.0f;
        }
        this.P0.e(z, f);
        boolean z9 = lm2Var.e;
        ei5 ei5Var = this.o1;
        if (z9) {
            ei5Var.w();
        } else {
            ei5Var.f(true);
        }
        f(this.b2, z);
        if (this.P1 == -1 && this.g0 == 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        hm.P3(this.T0, z7, true);
        if (this.P1 == -1 && this.g0 == 0) {
            z8 = true;
        }
        hm.P3(this.S0, z8, true);
    }

    public final void n() {
        if (this.u2 < 0) {
            this.u2 = ye7.f1().getInt("frontflash", 1);
            ArrayList arrayList = new ArrayList();
            this.v2 = arrayList;
            arrayList.add("off");
            this.v2.add("auto");
            this.v2.add("on");
            float f = ye7.f1().getFloat("frontflash_warmth", 0.9f);
            vl4 vl4Var = this.s;
            vl4Var.o = f;
            vl4Var.n = vl4.f(f);
            vl4Var.g();
            vl4Var.p = ye7.f1().getFloat("frontflash_intensity", 1.0f);
            vl4Var.i();
        }
    }

    public final void n0() {
        owb owbVar = this.I0;
        owbVar.setTranslationX(-0.0f);
        float alpha = (owbVar.getAlpha() * hm.L(46.0f)) + 0.0f;
        pwb pwbVar = this.G0;
        pwbVar.setTranslationX(-alpha);
        float alpha2 = (pwbVar.getAlpha() * hm.L(46.0f)) + alpha;
        mm2 mm2Var = this.H0;
        mm2Var.setTranslationX(-alpha2);
        float alpha3 = (mm2Var.getAlpha() * hm.L(46.0f)) + alpha2;
        owb owbVar2 = this.F0;
        owbVar2.setTranslationX(-alpha3);
        float alpha4 = owbVar2.getAlpha();
        tl4 tl4Var = this.o0;
        tl4Var.setTranslationX(0.0f);
        float alpha5 = tl4Var.getAlpha();
        float L = (alpha4 * hm.L(46.0f)) + alpha3 + hm.L(8.0f);
        hx hxVar = this.J0.a;
        hxVar.setPadding((int) ((alpha5 * hm.L(46.0f)) + 0.0f + hm.L(8.0f)), 0, (int) L, 0);
        hxVar.invalidate();
    }

    public final void o() {
        xdb xdbVar = this.C0;
        boolean z = false;
        if (xdbVar != null && xdbVar.getTextureView() != null) {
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
                    f += hm.B(bitmap.getPixel((i + 1) * width, i2 * height));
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
        q49 q49Var = this.i1;
        if (q49Var != null) {
            int[] iArr = q49Var.e;
            zab zabVar = this.L1;
            int i2 = 0;
            if (z) {
                if (zabVar != null && zabVar.y0) {
                    i2 = iArr[0];
                }
                q49Var.K(i2);
                q49 q49Var2 = this.i1;
                if (q49Var2 != null) {
                    q49Var2.start();
                    return;
                }
                return;
            }
            if (zabVar != null && zabVar.y0) {
                i = iArr[0] - 1;
            } else {
                i = 0;
            }
            q49Var.I(i, false, true);
            this.i1.K(i);
            ImageView imageView = this.j1;
            if (imageView != null) {
                imageView.invalidate();
            }
        }
    }

    public final void p(boolean z) {
        if (this.d) {
            wcb wcbVar = this.r0;
            if (wcbVar != null) {
                wcbVar.dismiss();
                this.r0 = null;
            }
            zab zabVar = this.L1;
            long j = 0;
            if (zabVar != null && !zabVar.h) {
                if ((this.w && zabVar.g) || zabVar.b != 0) {
                    zabVar.j = false;
                }
                zabVar.i(false);
            }
            this.L1 = null;
            ofc ofcVar = this.S;
            heb hebVar = this.Y0;
            if (ofcVar != null && hebVar != null) {
                if (this.e) {
                    return;
                }
                this.e = true;
                mic micVar = hebVar.E;
                if (micVar != null) {
                    micVar.f0();
                    hebVar.E.l0();
                    hebVar.E = null;
                }
                mic micVar2 = hebVar.y;
                if (micVar2 != null) {
                    j = micVar2.S();
                    hebVar.y.f0();
                    hebVar.y.l0();
                    hebVar.y = null;
                }
                mic micVar3 = hebVar.e;
                if (micVar3 != null) {
                    j = micVar3.S();
                    hebVar.e.f0();
                    hebVar.e.l0();
                    hebVar.e = null;
                }
                ofcVar.a(Long.valueOf(j), new edb(this, z, (byte) 0), Boolean.valueOf(this.w), Long.valueOf(this.x));
                return;
            }
            if (hebVar != null && !z) {
                hebVar.set(null);
            }
            e(0.0f, z, new bdb(this, (byte) 7));
            boolean z2 = this.K;
            if (z2 || !z2) {
                this.n.setBackgroundColor(0);
                this.c1.b(false, true);
            }
            rv4.a().c(this.A2);
            int i = this.c;
            op7.f(i).n(this, op7.B5);
            op7.f(i).n(this, op7.c3);
        }
    }

    public final void p0() {
        if (this.X1) {
            return;
        }
        this.X1 = true;
        bdb bdbVar = new bdb(this, (byte) 3);
        wdb wdbVar = this.w1;
        zab zabVar = this.L1;
        if (wdbVar != null && zabVar != null) {
            zabVar.f();
            boolean r0 = wdbVar.r0();
            boolean z = wdbVar.E0.getPainting().E;
            Utilities.g.c(new t8a(this, wdbVar, zabVar.i0, zabVar.j0, zabVar, z, r0, bdbVar, (byte) 1));
            return;
        }
        bdbVar.run();
    }

    public final void q() {
        boolean z;
        Activity activity = this.b;
        if (this.C0 == null && activity != null) {
            this.C0 = new xdb(this, activity, ye7.f1().getBoolean("stories_camera", false));
            k89 k89Var = this.P0;
            float f = 0.0f;
            if (k89Var != null) {
                k89Var.h0 = 0.0f;
                k89Var.i0.e(true, 0.0f);
            }
            this.C0.recordHevc = !this.B0.i();
            this.C0.setThumbDrawable(z());
            this.C0.initTexture();
            this.C0.setDelegate(new idb(this, (byte) 0));
            pwb pwbVar = this.G0;
            if (this.C0.a && this.g0 == 0) {
                z = true;
            } else {
                z = false;
            }
            c0(pwbVar, z, true);
            mm2 mm2Var = this.H0;
            if (!this.C0.a) {
                f = hm.L(46.0f);
            }
            mm2Var.setTranslationX(f);
            this.B0.setCameraView(this.C0);
            if (ye7.f1().getInt("storyhint2", 0) < 1) {
                this.X0.w();
                ye7.f1().edit().putInt("storyhint2", ye7.f1().getInt("storyhint2", 0) + 1).apply();
            } else if ((!jt3.g0(this.C0.getContext()) || !ye7.f1().getBoolean("dualcam", jt3.f0(org.telegram.messenger.a.b, false))) && this.C0.a && ye7.f1().getInt("storydualhint", 0) < 2) {
                this.m1.w();
            }
            d19 d19Var = this.D0;
            if (d19Var == null) {
                d19Var = new d19(activity, new ddb(this, (byte) 4));
                this.D0 = d19Var;
            }
            d19Var.a(this.C0);
            ww9 ww9Var = this.E0;
            if (ww9Var != null) {
                geb gebVar = this.B0;
                Object blurRenderNode = gebVar.getBlurRenderNode();
                ww9Var.G = gebVar;
                ww9Var.H = blurRenderNode;
                ww9Var.invalidate();
            }
        }
    }

    public final boolean q0() {
        xdb xdbVar;
        if ((this.Q1 || this.R1) && (xdbVar = this.C0) != null && xdbVar.isFrontface()) {
            int i = this.u2;
            if (i == 2 || (i == 1 && this.d2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        zab zabVar;
        Bitmap bitmap;
        Bitmap q;
        if (this.C1 == null && (zabVar = this.L1) != null) {
            boolean z = zabVar.K;
            heb hebVar = this.Y0;
            nq6 nq6Var = null;
            if (!z) {
                if (zabVar.Z0 == null) {
                    q = hebVar.getPhotoBitmap();
                } else {
                    idb idbVar = new idb(this, (byte) 4);
                    Point point = hm.q;
                    q = zab.q(idbVar, point.x, point.y, 0, true);
                }
                bitmap = q;
            } else {
                bitmap = null;
            }
            if (bitmap != null || this.L1.K) {
                mhc textureView = hebVar.getTextureView();
                int orientation = hebVar.getOrientation();
                zab zabVar2 = this.L1;
                if (zabVar2 != null) {
                    nq6Var = zabVar2.a1;
                }
                kb8 kb8Var = new kb8(this.b, textureView, bitmap, null, orientation, nq6Var, null, 0, false, false, this.s0, this.a);
                this.C1 = kb8Var;
                this.r.addView(kb8Var);
                jb8 jb8Var = this.D1;
                if (jb8Var != null) {
                    jb8Var.setFilterView(this.C1);
                }
                TextureView myTextureView = this.C1.getMyTextureView();
                this.E1 = myTextureView;
                if (myTextureView != null) {
                    myTextureView.setOpaque(false);
                }
                hebVar.o(this.E1, this.C1);
                TextureView textureView2 = this.E1;
                if (textureView2 != null) {
                    textureView2.setAlpha(0.0f);
                    this.E1.animate().alpha(1.0f).setDuration(220L).start();
                }
                h();
                bb8 blurControl = this.C1.getBlurControl();
                this.F1 = blurControl;
                feb febVar = this.i0;
                if (blurControl != null) {
                    febVar.addView(blurControl);
                }
                db8 curveControl = this.C1.getCurveControl();
                this.G1 = curveControl;
                if (curveControl != null) {
                    febVar.addView(curveControl);
                }
                V();
                this.C1.getDoneTextView().setOnClickListener(new cdb(this, (byte) 1));
                this.C1.getCancelTextView().setOnClickListener(new cdb(this, (byte) 2));
                this.C1.getToolsView().setVisibility(8);
                this.C1.getToolsView().setAlpha(0.0f);
                this.C1.getToolsView().setTranslationY(hm.L(186.0f));
                this.C1.j0.setVisibility(0);
            }
        }
    }

    public final void s(boolean z) {
        boolean z2;
        boolean z3;
        jv4 jv4Var = this.N0;
        geb gebVar = this.B0;
        if (jv4Var != null) {
            if (gebVar != null && gebVar.i()) {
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
        bq6 bq6Var = this.n2;
        boolean z4 = !z;
        if (gebVar != null && gebVar.i()) {
            z2 = true;
        } else {
            z2 = false;
        }
        jv4 jv4Var3 = new jv4(this, this.c, this.b, this.a, bq6Var, z, z4, z2);
        this.N0 = jv4Var3;
        jv4Var3.H.setVisibility(8);
        this.N0.setMultipleOnClick(gebVar.i());
        this.N0.setMaxCount(Math.min(10, hm2.b() - gebVar.getFilledCount()));
        this.N0.setOnBackClickListener(new bdb(this, (byte) 17));
        this.N0.setOnSelectListener(new up2(this, z, (byte) 2));
        this.N0.setOnSelectMultipleListener(new kj6(this, (byte) 2));
        u66 u66Var = this.m2;
        if (u66Var != null) {
            as0 as0Var = this.N0.e;
            as0Var.B = u66Var;
            as0Var.k0();
        }
        this.n.addView(this.N0, dve.e(-1, -1, 119));
    }

    public final void t() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.seb.t():void");
    }

    public final void u(boolean z) {
        d19 d19Var = this.D0;
        if (d19Var != null) {
            d19Var.f = null;
            Utilities.e.a((a19) d19Var.h);
            this.D0 = null;
            geb gebVar = this.B0;
            if (gebVar != null) {
                gebVar.c.b(null);
            }
        }
        ww9 ww9Var = this.E0;
        if (ww9Var != null) {
            ww9Var.G = null;
            ww9Var.H = null;
            ww9Var.invalidate();
        }
        if (this.C0 != null) {
            if (z) {
                b0(new bdb(this, (byte) 9));
                return;
            }
            b0(new bdb(this, (byte) 10));
            this.C0.destroy(true, null);
            hm.B2(this.C0);
            geb gebVar2 = this.B0;
            if (gebVar2 != null) {
                gebVar2.setCameraView(null);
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
        qsa qsaVar = this.p2;
        if (qsaVar != null) {
            qsaVar.d();
            this.p2 = null;
        }
        this.q2 = null;
    }

    public final void x() {
        kb8 kb8Var = this.C1;
        if (kb8Var == null) {
            return;
        }
        kb8Var.b();
        this.D1.setFilterView(null);
        this.r.removeView(this.C1);
        TextureView textureView = this.E1;
        feb febVar = this.i0;
        if (textureView != null) {
            febVar.removeView(textureView);
            this.E1 = null;
        }
        this.Y0.o(null, null);
        bb8 bb8Var = this.F1;
        if (bb8Var != null) {
            febVar.removeView(bb8Var);
            this.F1 = null;
        }
        db8 db8Var = this.G1;
        if (db8Var != null) {
            febVar.removeView(db8Var);
            this.G1 = null;
        }
        this.C1 = null;
    }

    public final void y() {
        wdb wdbVar = this.w1;
        if (wdbVar != null) {
            wdbVar.H0.removeAllViews();
            wdb wdbVar2 = this.w1;
            id1 id1Var = wdbVar2.a2;
            if (id1Var != null) {
                id1Var.b.c();
                je4 je4Var = id1Var.c;
                if (je4Var != null) {
                    je4Var.f = null;
                    v31 v31Var = (v31) je4Var.g;
                    if (v31Var != null) {
                        v31Var.b();
                        je4Var.g = null;
                    }
                    id1Var.c = null;
                }
            }
            wdbVar2.E0.h();
            wdbVar2.H0.setVisibility(8);
            wdbVar2.G0.setVisibility(8);
            wdbVar2.u0.postRunnable(new qi6((byte) 12));
            az7 az7Var = wdbVar2.e2;
            if (az7Var != null) {
                az7Var.dismiss();
            }
            zn2 zn2Var = wdbVar2.J1;
            if (zn2Var != null) {
                zn2Var.dismiss();
            }
            this.r.removeView(this.w1);
            this.w1 = null;
            hd9 hd9Var = this.x1;
            feb febVar = this.i0;
            if (hd9Var != null) {
                febVar.removeView(hd9Var);
                this.x1 = null;
            }
            View view = this.z1;
            if (view != null) {
                febVar.removeView(view);
                this.z1 = null;
            }
            View view2 = this.y1;
            if (view2 != null) {
                febVar.removeView(view2);
                this.y1 = null;
            }
            View view3 = this.A1;
            if (view3 != null) {
                febVar.removeView(view3);
                this.A1 = null;
            }
            View view4 = this.B1;
            if (view4 != null) {
                febVar.removeView(view4);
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
        return this.b.getResources().getDrawable(2131231496);
    }
}
