package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.Pair;
import android.util.SparseArray;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.PhotoViewer;
public class fc2 extends jf0 implements i2a, rp5, wq3, fqb, hq7, d94, sm5, iw5 {
    public static final float[] Jd = new float[8];
    public static TextPaint Kd;
    public static TextPaint Ld;
    public int A0;
    public long A1;
    public int A2;
    public StaticLayout A3;
    public CharacterStyle A4;
    public TLRPC.Message A5;
    public float A6;
    public final ImageReceiver A7;
    public di8 A8;
    public StaticLayout A9;
    public Object Aa;
    public o34 Ab;
    public Drawable Ac;
    private final Path Ad;
    public boolean B0;
    public boolean B1;
    public int B2;
    public long B3;
    private Path B4;
    public boolean B5;
    public long B6;
    public final rb0 B7;
    public boolean B8;
    public int B9;
    public long Ba;
    public boolean Bb;
    public final AtomicReference Bc;
    public ColorFilter[] Bd;
    public boolean C0;
    public boolean C1;
    public int C2;
    public int C3;
    public boolean C4;
    public int C5;
    public boolean C6;
    public boolean C7;
    public boolean C8;
    private Path C9;
    public String Ca;
    public final ub2 Cb;
    public long Cc;
    public int[] Cd;
    public final Rect D0;
    public byte D1;
    public int D2;
    public mob D3;
    public final vb2 D4;
    public int D5;
    public boolean D6;
    public boolean D7;
    public boolean D8;
    public final StaticLayout[] D9;
    public ul Da;
    public int Db;
    public int Dc;
    public Paint Dd;
    public final fm0 E;
    public int E0;
    public float E1;
    public boolean E2;
    public mob E3;
    public final p2a E4;
    public boolean E5;
    public boolean E6;
    public boolean E7;
    public boolean E8;
    public int E9;
    public ul Ea;
    public int Eb;
    public int Ec;
    public float Ed;
    public boolean F;
    public int F0;
    public boolean F1;
    public boolean F2;
    public mob F3;
    public final u7 F4;
    public boolean F5;
    public boolean F6;
    public final ImageReceiver F7;
    public int F8;
    public boolean F9;
    public TLRPC.User Fa;
    public float Fb;
    public int Fc;
    public float Fd;
    public boolean G;
    public int G0;
    public byte G1;
    public boolean G2;
    public boolean G3;
    public int G4;
    public float G5;
    public boolean G6;
    public int G7;
    public int G8;
    public float G9;
    public TLRPC.User Ga;
    public boolean Gb;
    public int Gc;
    public int Gd;
    public boolean H;
    public int H0;
    public float H1;
    public w41 H2;
    public boolean H3;
    public int H4;
    public boolean H5;
    public boolean H6;
    public Drawable[] H7;
    public int H8;
    public int H9;
    public TLRPC.Chat Ha;
    public ValueAnimator Hb;
    public float Hc;
    public int Hd;
    public boolean I;
    public int I0;
    public int I1;
    public int I2;
    public boolean I3;
    public boolean I4;
    public final ArrayList I5;
    public boolean I6;
    public int[] I7;
    public final Rect I8;
    public int I9;
    public String Ia;
    public byte Ib;
    public float Ic;
    public TL_stars.StarGift Id;
    public boolean J;
    public boolean J0;
    public int J1;
    public final Drawable[] J2;
    public boolean J3;
    public ob2 J4;
    public sb2 J5;
    public int J6;
    public Drawable J7;
    public final RectF J8;
    public final float[] J9;
    public String Ja;
    public final ub2 Jb;
    public o40 Jc;
    public boolean K;
    public boolean K0;
    public long K1;
    public final dc2[] K2;
    public int K3;
    public pb2 K4;
    public int K5;
    public boolean K6;
    public Drawable K7;
    private final Path K8;
    public float K9;
    public boolean Ka;
    public final SparseArray Kb;
    public nca Kc;
    public v67 L;
    public int L0;
    public long L1;
    public final int[] L2;
    public int L3;
    public StaticLayout L4;
    public boolean L5;
    public a67 L6;
    public int L7;
    public final float[] L8;
    public float L9;
    public boolean La;
    public boolean Lb;
    public boolean Lc;
    public s67 M;
    public int M0;
    public byte M1;
    public final RectF M2;
    public int M3;
    public double M4;
    public boolean M5;
    public a67 M6;
    public boolean M7;
    public mm M8;
    public StaticLayout M9;
    public boolean Ma;
    public boolean Mb;
    public boolean Mc;
    public boolean N;
    public float N0;
    public TLRPC.Document N1;
    public final int[] N2;
    public int N3;
    public int N4;
    public int N5;
    public int N6;
    public boolean N7;
    public l86 N8;
    public int N9;
    public dm Na;
    public float Nb;
    public gl7 Nc;
    public final l89 O;
    public boolean O0;
    public boolean O1;
    public float O2;
    public int O3;
    public int O4;
    public hta O5;
    public int O6;
    public boolean O7;
    public dd6 O8;
    public int O9;
    public dm Oa;
    public float Ob;
    public boolean Oc;
    public final vz4 P;
    public boolean P0;
    public cn3 P1;
    public SpannableStringBuilder P2;
    public boolean P3;
    public final ArrayList P4;
    public boolean P5;
    public int P6;
    public CheckBoxBase P7;
    public ArrayList P8;
    public int P9;
    public dm Pa;
    public float Pb;
    public final qb2 Pc;
    public final xz4 Q;
    public final RadialProgress2 Q0;
    public int Q1;
    public boolean Q2;
    public boolean Q3;
    public final ArrayList Q4;
    public a77 Q5;
    public int Q6;
    public StaticLayout Q7;
    public boolean Q8;
    public int Q9;
    public dm Qa;
    public float Qb;
    public Runnable Qc;
    public boolean R;
    public final RadialProgress2 R0;
    public boolean R1;
    public boolean R2;
    public boolean R3;
    public float R4;
    public a77 R5;
    public int R6;
    public StaticLayout R7;
    public byte R8;
    public CharSequence R9;
    public dm Ra;
    public long Rb;
    public Runnable Rc;
    public long S;
    public boolean S0;
    public boolean S1;
    public long S2;
    public int S3;
    public int S4;
    public v67 S5;
    public boolean S6;
    public final AtomicReference S7;
    public boolean S8;
    public boolean S9;
    public w41 Sa;
    public float Sb;
    public int Sc;
    public mob T;
    public final int[] T0;
    public boolean T1;
    public boolean T2;
    public int T3;
    public int T4;
    public boolean T5;
    public xbc T6;
    public final ImageReceiver T7;
    public byte T8;
    public boolean T9;
    public w41 Ta;
    public float Tb;
    public int Tc;
    public l86 U;
    public final nl U0;
    public boolean U1;
    public int U2;
    public int U3;
    public float U4;
    public boolean U5;
    public xbc U6;
    public int U7;
    public boolean U8;
    public Paint U9;
    public w41 Ua;
    public boolean Ub;
    public boolean Uc;
    public CornerPathEffect V;
    public final ImageReceiver V0;
    public boolean V1;
    public hf0 V2;
    public int V3;
    public boolean V4;
    public boolean V5;
    public int V6;
    public int V7;
    public boolean V8;
    Path V9;
    public float Va;
    public float Vb;
    public float Vc;
    public int W;
    public ColorMatrixColorFilter W0;
    public int W1;
    public boolean W2;
    public byte W3;
    public boolean W4;
    public boolean W5;
    public boolean W6;
    public float W7;
    public boolean W8;
    private Path W9;
    public float Wa;
    public float Wb;
    public Paint Wc;
    public final rb0 X0;
    public int X1;
    public boolean X2;
    public int X3;
    public boolean X4;
    public jf5 X5;
    public boolean X6;
    public int X7;
    public byte X8;
    public final float[] X9;
    public hf0 Xa;
    public float Xb;
    public Drawable Xc;
    public ic2 Y0;
    public int Y1;
    public int Y2;
    public boolean Y3;
    public boolean Y4;
    public AnimatorSet Y5;
    public boolean Y6;
    public int Y7;
    public boolean Y8;
    public hta Y9;
    private Path Ya;
    public int Yb;
    public boolean Yc;
    public rb1 Z0;
    public int Z1;
    public hf0 Z2;
    public boolean Z3;
    public boolean Z4;
    public final int Z5;
    public float Z6;
    public int Z7;
    private Path Z8;
    public float Z9;
    public final RectF Za;
    public boolean Zb;
    public ejb Zc;
    public long a0;
    public Paint a1;
    public int a2;
    public int a3;
    public boolean a4;
    public boolean a5;
    public final int a6;
    public int a7;
    public int a8;
    private Path a9;
    public float aa;
    public final RectF ab;
    public final z57 ac;
    public int ad;
    public mob b0;
    public p59 b1;
    public int b2;
    public hf0 b3;
    public final RectF b4;
    public boolean b5;
    public boolean b6;
    public int b7;
    public int b8;
    public float[] b9;
    public float ba;
    public int bb;
    public qic bc;
    public ac2 bd;
    public l86 c0;
    public Paint c1;
    public int c2;
    public boolean c3;
    public final RectF c4;
    public boolean c5;
    public int c6;
    public boolean c7;
    public boolean c8;
    public float[] c9;
    public float ca;
    public float cb;
    public wb2 cc;
    public StaticLayout cd;
    public CornerPathEffect d0;
    public Paint d1;
    public float d2;
    public final bs9 d3;
    public TLObject d4;
    public int d5;
    public byte[] d6;
    public int d7;
    public boolean d8;
    public float d9;
    public gta da;
    public float db;
    public trb dc;
    public String dd;
    public int e0;
    public Paint e1;
    public float e2;
    public StaticLayout e3;
    public TLRPC.PhotoSize e4;
    public float e5;
    public byte[] e6;
    public int e7;
    public boolean e8;
    public float e9;
    public Integer ea;
    public int eb;
    public final boolean ec;
    public l86 ed;
    public boolean f;
    public a2c f0;
    public n7b f1;
    public int f2;
    public int f3;
    public TLRPC.PhotoSize f4;
    public boolean f5;
    public boolean f6;
    public CheckBoxBase[] f7;
    public boolean f8;
    public float f9;
    private Path fa;
    public zb2 fb;
    public final wz6 fc;
    private final Path fd;
    public int g0;
    public boolean g1;
    public StaticLayout g2;
    public int g3;
    public BitmapDrawable g4;
    public boolean g5;
    public boolean g6;
    public rr5 g7;
    public boolean g8;
    public float g9;
    public float[] ga;
    public final s57 gb;
    public final ArrayList gc;
    public final RectF gd;
    public boolean h;
    public bjb h0;
    public float h1;
    public StaticLayout h2;
    public boolean h3;
    public String h4;
    public float h5;
    public boolean h6;
    public dd6 h7;
    public mm h8;
    public StaticLayout h9;
    public final float ha;
    public int hb;
    public final Stack hc;
    public Paint hd;
    public int i0;
    public float i1;
    public float i2;
    public kc2 i3;
    public String i4;
    public int i5;
    public boolean i6;
    public float i7;
    public float i8;
    public int i9;
    public float ia;
    public int ib;
    private final Path ic;
    public int id;
    public long j0;
    public boolean j1;
    public float j2;
    public int j3;
    public boolean j4;
    public TLRPC.Poll j5;
    public boolean j6;
    public long j7;
    public float j8;
    public boolean j9;
    public float ja;
    public int jb;
    public boolean jc;
    public y67 jd;
    public int k0;
    public boolean k1;
    public float k2;
    public int k3;
    public float k4;
    public ArrayList k5;
    public boolean k6;
    public ImageReceiver[] k7;
    public TLRPC.PhotoSize k8;
    public boolean k9;
    public StaticLayout ka;
    public int kb;
    public uh2 kc;
    public boolean kd;
    public w41 l0;
    public CheckBoxBase l1;
    public float l2;
    public int l3;
    public float l4;
    public int l5;
    public boolean l6;
    public rb0[] l7;
    public int l8;
    public boolean l9;
    public int la;
    public int lb;
    public final qb2 lc;
    public boolean ld;
    public ul m0;
    public CheckBoxBase m1;
    public boolean m2;
    public y67 m3;
    public long m4;
    public qwb m5;
    public boolean m6;
    public boolean[] m7;
    public Drawable m8;
    public StaticLayout m9;
    public String ma;
    public float mb;
    public final qb2 mc;
    public long md;
    public int n;
    public boolean n0;
    public boolean n1;
    public w41 n2;
    public y67 n3;
    public long n4;
    public mm n5;
    public boolean n6;
    public StaticLayout n7;
    public qe9 n8;
    public final RectF n9;
    public hta na;
    public boolean nb;
    public long nc;
    public long nd;
    public int o0;
    public boolean o1;
    public StaticLayout o2;
    public a59 o3;
    public boolean o4;
    public int o5;
    public boolean o6;
    public rm o7;
    public qe9 o8;
    public w41 o9;
    private Path oa;
    public float ob;
    public float oc;
    public long od;
    public int p0;
    public float p1;
    public StaticLayout p2;
    public CharSequence p3;
    public boolean p4;
    public int p5;
    public boolean p6;
    public boolean p7;
    public qe9 p8;
    public RectF p9;
    public final float[] pa;
    public int pb;
    public float pc;
    public final RectF pd;
    public int q0;
    public long q1;
    public StaticLayout q2;
    public y67 q3;
    public hm q4;
    public boolean q5;
    public boolean q6;
    public int q7;
    public qe9 q8;
    public lm0 q9;
    public StaticLayout qa;
    public int qb;
    public a67[] qc;
    public final RectF qd;
    public s74 r;
    public int r0;
    public int r1;
    public StaticLayout r2;
    public int r3;
    public w86 r4;
    public boolean r5;
    public boolean r6;
    public int r7;
    public qe9 r8;
    public int r9;
    public int ra;
    public int rb;
    public boolean rc;
    public Paint rd;
    public boolean s;
    public hc2 s0;
    public gc0 s1;
    public float s2;
    public float s3;
    public x67 s4;
    public float s5;
    public boolean s6;
    public boolean s7;
    public boolean s8;
    public float s9;
    public String sa;
    public boolean sb;
    public boolean sc;
    public Paint sd;
    public jc2 t0;
    public gn2 t1;
    public float t2;
    public float t3;
    public int t4;
    public int t5;
    public long t6;
    public int t7;
    public s3b t8;
    public float t9;
    public StaticLayout ta;
    public final boolean tb;
    public boolean tc;
    public float td;
    public int u0;
    public vp4 u1;
    public boolean u2;
    public int u3;
    public final s86 u4;
    public float u5;
    public boolean u6;
    public int u7;
    public int u8;
    public float u9;
    public int ua;
    public float ub;
    public ac2 uc;
    public int ud;
    public int v0;
    public boolean v1;
    public RectF v2;
    public int v3;
    public int v4;
    public float v5;
    public boolean v6;
    public int v7;
    public hf0 v8;
    public boolean v9;
    public String va;
    public final mc2 vb;
    public ac2 vc;
    public y67 vd;
    public oj1 w;
    public int w0;
    public boolean w1;
    public gc2 w2;
    public int w3;
    public final ArrayList w4;
    public int w5;
    public boolean w6;
    public int w7;
    public mob w8;
    public boolean w9;
    public TLRPC.User wa;
    public boolean wb;
    public boolean wc;
    public float wd;
    public final yj3 x;
    public int x0;
    public boolean x1;
    public lc2 x2;
    public StaticLayout x3;
    public final ArrayList x4;
    public int x5;
    public boolean x6;
    public boolean x7;
    public mob x8;
    public boolean x9;
    public TLRPC.Chat xa;
    public boolean xb;
    public boolean xc;
    public float xd;
    public boolean y;
    public int y0;
    public boolean y1;
    public byte y2;
    public hn y3;
    public dd6 y4;
    public boolean y5;
    public boolean y6;
    public final Rect y7;
    public int y8;
    public float y9;
    public TLRPC.FileLocation ya;
    public boolean yb;
    public int yc;
    public final sx1 yd;
    public int z0;
    public boolean z1;
    public CharSequence z2;
    public hn z3;
    public ArrayList z4;
    public String z5;
    public int z6;
    public boolean z7;
    public int z8;
    public float z9;
    public String za;
    public final mm zb;
    public ac2 zc;
    public RectF zd;

    public fc2(Context context, int i, boolean z, wz6 wz6Var, trb trbVar) {
        super(context);
        boolean z2;
        this.h = true;
        this.x = new yj3((byte) 29);
        v43 v43Var = v43.h;
        this.E = new fm0(0, this, v43Var, 380L, false);
        this.O = new l89(this);
        this.P = new vz4(this);
        this.Q = new xz4(this);
        this.D0 = new Rect();
        this.H0 = -1;
        this.I0 = -1;
        this.T0 = new int[4];
        this.J2 = new Drawable[2];
        this.K2 = new dc2[2];
        this.L2 = new int[2];
        this.M2 = new RectF();
        this.N2 = new int[]{16842910, 16842919};
        this.j3 = -1;
        this.k3 = -1;
        this.b4 = new RectF();
        this.c4 = new RectF();
        this.k4 = 1.0f;
        this.l4 = 1.0f;
        this.t4 = -1;
        this.u4 = new s86(this);
        this.w4 = new ArrayList();
        this.x4 = new ArrayList();
        this.B4 = new Path();
        this.P4 = new ArrayList();
        this.Q4 = new ArrayList();
        this.S4 = -1;
        this.T4 = -1;
        this.V4 = true;
        this.I5 = new ArrayList();
        this.c6 = -1;
        this.D6 = true;
        this.I6 = true;
        this.b7 = 100;
        this.y7 = new Rect();
        this.S7 = new AtomicReference();
        this.I8 = new Rect();
        this.J8 = new RectF();
        this.K8 = new Path();
        this.L8 = new float[8];
        this.n9 = new RectF();
        this.D9 = new StaticLayout[2];
        this.J9 = new float[2];
        this.S9 = true;
        this.W9 = new Path();
        this.X9 = new float[8];
        this.ha = 1.0f;
        this.oa = new Path();
        this.pa = new float[8];
        this.Za = new RectF();
        this.ab = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.tb = z2;
        this.ub = 1.0f;
        this.vb = new mc2(this);
        this.zb = new mm(200L, this, v43.g);
        this.Cb = new ub2(this, (byte) 0);
        this.Jb = new ub2(this, (byte) 1);
        this.Kb = new SparseArray();
        this.Yb = -1;
        this.ac = new z57();
        this.gc = new ArrayList();
        this.hc = new Stack();
        this.ic = new Path();
        this.lc = new qb2(this, (byte) 11);
        this.mc = new qb2(this, (byte) 2);
        this.tc = false;
        this.Bc = new AtomicReference();
        this.Cc = -1L;
        this.Oc = false;
        this.Pc = new qb2(this, (byte) 0);
        this.Yc = true;
        this.fd = new Path();
        this.gd = new RectF();
        this.id = -1;
        this.pd = new RectF();
        this.qd = new RectF();
        this.td = 1.0f;
        this.yd = new sx1(Float.class, "animationOffsetX", (byte) 1);
        this.Ad = new Path();
        this.a6 = i;
        this.dc = trbVar;
        this.ec = z;
        this.fc = wz6Var;
        if (wz6Var == null) {
            this.fc = new wz6(context, (byte) 20);
        }
        setClipChildren(false);
        setClipToPadding(false);
        ?? drawable = new Drawable();
        drawable.a = new Paint(1);
        drawable.b = null;
        drawable.h = -1.0f;
        drawable.i = -1.0f;
        drawable.j = -1.0f;
        drawable.k = -1.0f;
        drawable.m = this;
        this.gb = drawable;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.A7 = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(hl.M(21.0f));
        this.B7 = new rb0((trb) null);
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.T7 = imageReceiver2;
        imageReceiver2.A1 = true;
        imageReceiver2.q0(hl.M(4.0f));
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.F7 = imageReceiver3;
        imageReceiver3.A1 = true;
        imageReceiver3.q0(hl.M(26.1f));
        this.Z5 = yq3.q(i).k();
        this.X0 = new rb0((trb) null);
        nl nlVar = new nl(this, this, (byte) 3);
        this.U0 = nlVar;
        nlVar.A1 = true;
        nlVar.m0 = true;
        nlVar.h1 = this;
        ImageReceiver imageReceiver4 = new ImageReceiver(this);
        this.V0 = imageReceiver4;
        imageReceiver4.A1 = true;
        imageReceiver4.m0 = true;
        this.Q0 = new RadialProgress2(this, trbVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, trbVar);
        this.R0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(hl.M(15.0f));
        vb2 vb2Var = new vb2(this, this);
        this.D4 = vb2Var;
        vb2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        mm mmVar = new mm(125L, 600L, v43Var);
        obj.v = mmVar;
        obj.w = 1.0f;
        mm mmVar2 = new mm(150L, v43.f);
        obj.B = mmVar2;
        obj.J = false;
        if (p2a.N == null) {
            p2a.N = new Paint(1);
            p2a.O = new Paint(1);
            Paint paint = p2a.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            p2a.O.setStyle(style);
        }
        this.E4 = obj;
        obj.k = this;
        obj.n = this;
        mmVar2.a = this;
        mmVar.a = this;
        this.F4 = new u7(this, (byte) 1);
        ?? drawable2 = new Drawable();
        drawable2.a = 0L;
        drawable2.b = false;
        drawable2.c = new Paint(1);
        drawable2.d = 0.47f;
        drawable2.e = 0.0f;
        drawable2.f = 0.32f;
        drawable2.g = 1;
        drawable2.h = 1;
        drawable2.i = 1;
        drawable2.m = 255;
        drawable2.n = trbVar;
        drawable2.j = this;
        this.d3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static boolean F2(ac2 ac2Var, float f, float f2) {
        RectF rectF = ac2Var.d;
        if (f >= rectF.left - hl.M(6.0f) && f <= rectF.right + hl.M(6.0f) && f2 >= rectF.top - hl.M(4.0f) && f2 <= rectF.bottom + hl.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static StaticLayout K1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        int i5 = i;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            staticLayout.getLineDirections(i7);
            if (staticLayout.getLineLeft(i7) != 0.0f || staticLayout.isRtlCharAt(staticLayout.getLineStart(i7)) || staticLayout.isRtlCharAt(staticLayout.getLineEnd(i7))) {
                i5 = i2;
            }
            int lineEnd = staticLayout.getLineEnd(i7);
            if (lineEnd == charSequence.length()) {
                break;
            }
            int i8 = (lineEnd - 1) + i6;
            if (spannableStringBuilder.charAt(i8) == ' ') {
                spannableStringBuilder.replace(i8, i8 + 1, (CharSequence) "\n");
            } else if (spannableStringBuilder.charAt(i8) != '\n') {
                spannableStringBuilder.insert(i8, (CharSequence) "\n");
                i6++;
            }
            if (i7 == staticLayout.getLineCount() - 1 || i7 == i4 - 1) {
                break;
            }
        }
        int i9 = i5;
        return i4b.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, hl.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static int M1(s67 s67Var) {
        int i = 0;
        if (s67Var != null) {
            if ((s67Var.l & 2) == 0) {
                i = hl.M(4.0f);
            }
            if ((s67Var.l & 1) == 0) {
                return hl.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int N1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static String N3(a77 a77Var, a77 a77Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!a77Var.w1 && !a77Var.q4() && !a77.a4(a77Var.k) && !a77.c5(a77Var.k)) {
            if (!a77Var.r1 || a77Var.k.date != 2147483646) {
                if (a77Var.V != 0) {
                    return xd6.T(a77Var.V) + ", " + xd6.D0().o0().format(a77Var.V * 1000);
                } else if (a77Var.j2) {
                    return xd6.T(a77Var2.k.date) + ", " + xd6.D0().o0().format(a77Var2.k.date * 1000);
                } else if (z) {
                    if (ef7.s1(a77Var.K1).l4.f0.f) {
                        if (i == 0 && a77Var.Y2()) {
                            i = ConnectionsManager.getInstance(a77Var.K1).getCurrentTime();
                        }
                        return xd6.L(i);
                    }
                    return xd6.M0(2131751167, null) + " " + xd6.D0().o0().format(a77Var2.k.date * 1000);
                } else if (a77Var.n2 && (messageFwdHeader = (message = a77Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(a77.n1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = a77Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return xd6.O(i2);
                } else {
                    return xd6.D0().o0().format(a77Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder O3(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            char charAt = spannableStringBuilder.charAt(i);
            if (charAt == '\n' || charAt == '\r' || charAt == '\t' || charAt == 8232 || charAt == 8233) {
                spannableStringBuilder.replace(i, i + 1, (CharSequence) " ");
            }
        }
        return spannableStringBuilder;
    }

    public static boolean P2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static android.graphics.PointF S1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.S1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean W2() {
        return oa6.e(2);
    }

    public static StaticLayout X2(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder O3 = O3(charSequence);
        if (O3 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(O3, textPaint, i, truncateAt);
            int M = hl.M(2.0f) + Math.max(1, (int) Math.ceil(textPaint.measureText(ellipsize, 0, ellipsize.length())));
            return i4b.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void Y0(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((hl.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] Z1(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        pqb pqbVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof ccc) && (pqbVar = ((ccc) characterStyle).a) != null && (messageEntity = pqbVar.d) != null) {
            i = messageEntity.offset;
            i2 = messageEntity.length + i;
            z = true;
        } else {
            i = 0;
            i2 = 0;
            z = false;
        }
        if (!z) {
            i = spannable.getSpanStart(characterStyle);
            i2 = spannable.getSpanEnd(characterStyle);
        }
        return new int[]{i, i2};
    }

    private long getAuthorBotVerificationId() {
        a77 a77Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            return ig3.c(user);
        }
        if (this.xa != null && (a77Var = this.Q5) != null && a77.B0(a77Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = ig3.n(this.Q5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.a6;
            if (i >= 0) {
                TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                if (X1 != null) {
                    return ig3.c(X1);
                }
            } else {
                TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
                if (M0 != null) {
                    return ig3.c(M0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.wa;
        if (user != null) {
            return jfc.r(user);
        }
        TLRPC.Chat chat = this.xa;
        a77 a77Var = this.Q5;
        if (chat != null) {
            if (a77Var != null && a77.B0(a77Var.k) != 1271266957 && this.xa.signature_profiles) {
                long n = ig3.n(this.Q5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.a6;
                if (i >= 0) {
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                    if (X1 != null) {
                        return jfc.r(X1);
                    }
                } else {
                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
                    if (M0 != null) {
                        return M0.title;
                    }
                }
            }
            return this.xa.title;
        } else if (a77Var != null && a77Var.q4()) {
            return this.Q5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        a77 a77Var;
        TLRPC.User user = this.wa;
        if (user != null) {
            Long i = jfc.i(user);
            TLRPC.User user2 = this.wa;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232315).mutate();
            } else {
                return null;
            }
        } else if (this.xa != null && (a77Var = this.Q5) != null && a77.B0(a77Var.k) != 1271266957 && this.xa.signature_profiles) {
            long n = ig3.n(this.Q5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.a6;
            if (i2 >= 0) {
                TLRPC.User X1 = ef7.s1(i3).X1(Long.valueOf(n));
                if (X1 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = X1.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return jfc.i(X1);
            }
            TLRPC.Chat M0 = ef7.s1(i3).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = M0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Ca = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(ig3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (v2()) {
            return hl.M(24.0f);
        }
        if (I3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return hl.M(f);
    }

    private int getCompactHeaderColor() {
        return fn2.k(xrb.v0(xrb.Sa, this.dc), xrb.v0(xrb.ua, this.dc));
    }

    private int getCompactInShift() {
        if (v2()) {
            return (hl.M(16.0f) - hl.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (y2() && (i = this.N9) > 0) {
            return hl.M(6.0f) + i;
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.x9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Ba != 0) {
            compactLeft += hl.M(20.0f);
        }
        if (this.h9 != null) {
            compactLeft += this.i9;
        }
        if (this.Aa != null && this.R6 <= 0) {
            compactLeft += hl.M(20.0f);
        }
        if (this.m9 != null) {
            int i = 0;
            float lineWidth = this.m9.getLineWidth(0) + hl.M(8.0f);
            if (this.j9) {
                i = hl.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + hl.M(6.0f);
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.J) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = hl.M(f) + this.yc + this.vb.k0;
        StaticLayout staticLayout = this.h9;
        if (staticLayout != null && this.M9 != null && staticLayout.getLineCount() > 0 && this.M9.getLineCount() > 0) {
            M += this.h9.getLineBaseline(0) - this.M9.getLineBaseline(0);
        }
        v67 v67Var = this.L;
        if (v67Var != null) {
            u67 u67Var = v67Var.m;
            if (u67Var.j) {
                return (u67Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactSideButtonColumn() {
        a77 a77Var;
        if (this.Lb && this.R8 != 0 && (a77Var = this.Q5) != null && a77Var.S4()) {
            return hl.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (v2()) {
            return hl.M(71.0f) * this.Z6;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.Y6) {
            return hl.M(71.0f);
        }
        return 0;
    }

    private lv1 getDraftMessageMeasureController() {
        zb2 zb2Var = this.fb;
        if (zb2Var != null) {
            return zb2Var.S();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.W0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            hl.m2(colorMatrix, 0.9f);
            hl.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.W0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private gn2 getForwardVerifiedSpan() {
        gn2 gn2Var = this.t1;
        if (gn2Var == null) {
            jn2 jn2Var = new jn2(getContext().getResources().getDrawable(2131232818).mutate(), getContext().getResources().getDrawable(2131232819).mutate());
            jn2Var.x = true;
            gn2Var = new gn2(0, jn2Var);
            this.t1 = gn2Var;
            gn2Var.d = false;
        }
        jn2 jn2Var2 = (jn2) gn2Var.c;
        Drawable drawable = jn2Var2.a;
        int v0 = xrb.v0(xrb.z9, this.dc);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(v0, mode));
        jn2Var2.b.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.A9, this.dc), mode));
        this.t1.c((int) (xrb.X2.getTextSize() * 0.95f));
        return this.t1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.t1) {
            parentWidth = this.L0;
        }
        if (!hl.E && hl.P1()) {
            if (!hl.O1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - hl.l1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private float getNameAvatarOffset() {
        float f;
        if (w2()) {
            f = 21.0f;
        } else {
            f = 32.33f;
        }
        return hl.M(f);
    }

    private int getNameHeight() {
        if (this.x9 && !w2()) {
            if (this.m9 == null) {
                return hl.M(31.0f);
            }
            return hl.M(37.66f);
        }
        return (int) (xrb.W2.getTextSize() + hl.M(5.0f));
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        mc2 mc2Var = this.vb;
        boolean z = mc2Var.Q2;
        boolean z2 = this.x9;
        float f3 = 0.0f;
        if (z) {
            f = hl.U1(!z2, z2, mc2Var.L1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = xrb.W2.getTextSize() + hl.M(5.0f);
        if (this.m9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = hl.M(f2);
        if (!w2()) {
            f3 = f;
        }
        return hl.S1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        v67 v67Var = this.L;
        if (v67Var != null && !v67Var.d.isEmpty() && (messageReplies = ((a77) this.L.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.Q5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private int getSelectionOverlayColor() {
        int i;
        trb trbVar = this.dc;
        if (trbVar == null) {
            return 0;
        }
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.N3()) {
            i = xrb.Pc;
        } else {
            i = xrb.sa;
        }
        return trbVar.h(i);
    }

    private float getUseTranscribeButtonProgress() {
        mc2 mc2Var = this.vb;
        boolean z = mc2Var.o1;
        boolean z2 = this.I4;
        if (z) {
            float f = mc2Var.L1;
            if (z2) {
                return f;
            }
            return 1.0f - f;
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public static void q0(ImageReceiver imageReceiver) {
        Bitmap n;
        if (imageReceiver != null && (n = imageReceiver.n()) != null) {
            n.recycle();
            imageReceiver.g0(null);
        }
    }

    public static boolean q2(float f, float f2, float f3, float f4) {
        if (f <= f3) {
            if (f2 >= f3) {
                return true;
            }
            return false;
        } else if (f <= f4) {
            return true;
        } else {
            return false;
        }
    }

    public static bc2 x0(int i, String str, int i2, float f) {
        bc2 bc2Var = new bc2();
        bc2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, xrb.M2, i2, TextUtils.TruncateAt.END), xrb.M2, hl.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        bc2Var.d = staticLayout;
        bc2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            bc2Var.c = ((float) (bc2Var.b - Math.ceil(bc2Var.d.getLineWidth(0)))) / 2.0f;
            bc2Var.c -= (int) bc2Var.d.getLineLeft(0);
        }
        return bc2Var;
    }

    @Override
    public final void A(boolean z) {
        boolean z2;
        byte b = this.M1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        R3(true, z2, false);
    }

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = lp5.z().t(zc4.C(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.Q5.H0, document.size);
        }
    }

    public void A1(float r16, android.graphics.Canvas r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.A1(float, android.graphics.Canvas, boolean):void");
    }

    public boolean A2() {
        if (((isPressed() && this.D6) || ((!this.D6 && this.w6) || this.x6)) && !M3() && !n2()) {
            a77 a77Var = this.Q5;
            if (a77Var == null || !a77Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void A3(int i) {
        this.n = i;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            invalidate();
            r2();
        }
    }

    public final void B0(int i) {
        int i2;
        int v0;
        int i3;
        int i4;
        int i5;
        if (this.Q5.F4()) {
            if (this.Q5.O3()) {
                i5 = xrb.Ob;
            } else {
                i5 = xrb.Bd;
            }
            v0 = xrb.v0(i5, this.dc);
        } else {
            if (i == 0) {
                if (this.E5) {
                    if (this.Q5.O3()) {
                        i3 = xrb.Ib;
                    } else {
                        i3 = xrb.od;
                    }
                    v0 = xrb.v0(i3, this.dc);
                } else {
                    qe9 qe9Var = this.o8;
                    if (qe9Var != null) {
                        v0 = qe9Var.h();
                    } else {
                        qe9 qe9Var2 = this.q8;
                        if (qe9Var2 != null) {
                            v0 = qe9Var2.h();
                        }
                    }
                }
            }
            if (this.Q5.O3()) {
                i2 = xrb.Ob;
            } else {
                i2 = xrb.Bd;
            }
            v0 = xrb.v0(i2, this.dc);
        }
        Drawable[] drawableArr = this.J2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            xb2 xb2Var = new xb2(this, i);
            dc2[] dc2VarArr = this.K2;
            dc2VarArr[i] = xb2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.Q5.O3()) {
                i4 = xrb.Ob;
            } else {
                i4 = xrb.Bd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{xrb.v0(i4, this.dc) & 436207615}), null, dc2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            xrb.F1(drawable, v0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public final void B1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        RectF rectF;
        int i2;
        char c;
        char c2;
        char c3;
        int i3;
        int i4;
        int i5;
        float M;
        int i6;
        float f5;
        boolean z3;
        mc2 mc2Var;
        int i7;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        int i8;
        fc2 fc2Var;
        String str;
        float f8;
        float M2;
        mc2 mc2Var2;
        boolean z6;
        float f9;
        int i9;
        mc2 mc2Var3;
        boolean z7;
        float f10;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10;
        Paint c22;
        float f11;
        float f12;
        int M3;
        boolean z13;
        float photoBottom;
        int i11;
        int i12;
        float f13;
        boolean z14;
        mc2 mc2Var4;
        float f14;
        float f15;
        boolean z15;
        int i13;
        boolean z16;
        a77 a77Var;
        TextPaint textPaint;
        int i14;
        int i15;
        fc2 fc2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!fc2Var2.S9 || fc2Var2.N) && fc2Var2.I3()) || staticLayout == null) {
            return;
        }
        a77 a77Var2 = fc2Var2.Q5;
        if ((!a77Var2.Z || fc2Var2.M == null) && (i = a77Var2.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = xrb.T2;
                if (fc2Var2.v2()) {
                    i14 = fc2Var2.Q5.O3() ? xrb.jc : xrb.ee;
                } else {
                    i14 = xrb.Zc;
                }
                int v0 = xrb.v0(i14, fc2Var2.dc);
                boolean A2 = fc2Var2.A2();
                a77 a77Var3 = fc2Var2.Q5;
                if (A2) {
                    i15 = a77Var3.O3() ? xrb.ec : xrb.fe;
                } else {
                    i15 = a77Var3.O3() ? xrb.jc : xrb.ee;
                }
                textPaint2.setColor(fn2.f(fc2Var2.getVideoTranscriptionProgress(), v0, xrb.v0(i15, fc2Var2.dc)));
            } else {
                boolean I3 = fc2Var2.I3();
                a77 a77Var4 = fc2Var2.Q5;
                if (I3) {
                    if (a77Var4.O5()) {
                        xrb.T2.setColor(xrb.v0(xrb.Zc, fc2Var2.dc));
                    } else {
                        xrb.T2.setColor(xrb.v0(xrb.be, fc2Var2.dc));
                    }
                } else if (a77Var4.O3()) {
                    xrb.T2.setColor(xrb.v0(z2 ? xrb.ec : xrb.jc, fc2Var2.dc));
                } else {
                    xrb.T2.setColor(xrb.v0(z2 ? xrb.fe : xrb.ee, fc2Var2.dc));
                }
            }
            if (fc2Var2.y2()) {
                xrb.T2.setColor(xrb.v0(z2 ? xrb.de : xrb.ce, fc2Var2.dc));
            }
            float f16 = fc2Var2.getTransitionParams().K1 ? fc2Var2.getTransitionParams().L1 * f : f;
            if (f16 != 1.0f) {
                xrb.T2.setAlpha((int) (textPaint.getAlpha() * f16));
            }
            canvas2.save();
            if (fc2Var2.K && !fc2Var2.I3() && !fc2Var2.y2()) {
                canvas2.translate(0.0f, hl.M(2.0f));
            }
            float f17 = fc2Var2.e7;
            mc2 mc2Var5 = fc2Var2.vb;
            if (mc2Var5.x0) {
                f17 += mc2Var5.j0;
            }
            v67 v67Var = fc2Var2.L;
            if (v67Var == null || !v67Var.m.j) {
                f4 = f2;
            } else {
                f17 -= fc2Var2.getTranslationY();
                f4 = f2 + fc2Var2.L.m.g;
            }
            float f18 = f17;
            float f19 = f4;
            if (fc2Var2.K && fc2Var2.I3()) {
                f18 += hl.M(1.0f);
            }
            float f20 = f18;
            if (mc2Var5.x0) {
                float f21 = fc2Var2.xd;
                f4 += f21;
                f19 += f21;
            }
            float f22 = f4;
            boolean N5 = fc2Var2.Q5.N5();
            l89 l89Var = fc2Var2.O;
            if (N5) {
                l89Var.getClass();
            }
            if (mc2Var5.U0) {
                f19 = uv6.B(1.0f, mc2Var5.L1, mc2Var5.Z0, f19);
            }
            float f23 = f19;
            boolean I32 = fc2Var2.I3();
            RectF rectF2 = fc2Var2.c4;
            nl nlVar = fc2Var2.U0;
            if (I32) {
                if (fc2Var2.x7) {
                    i10 = fc2Var2.v2() ? fc2Var2.getCommentButtonHeight() : hl.M(41.3f);
                } else {
                    i10 = 0;
                }
                int i16 = -i10;
                if (fc2Var2.Q5.O5()) {
                    c22 = fc2Var2.c2("paintChatActionBackground");
                } else {
                    c22 = fc2Var2.c2("paintChatTimeBackground");
                }
                int alpha = c22.getAlpha();
                float f24 = f16;
                xrb.T2.setAlpha((int) (fc2Var2.k4 * 255.0f * f24));
                a77 a77Var5 = fc2Var2.Q5;
                if (a77Var5 == null || a77Var5.D != 4) {
                    f11 = f20;
                    f12 = f24;
                } else {
                    float f25 = nlVar.G() ? 1.0f : nlVar.i1;
                    if (!nlVar.E()) {
                        f25 = 0.0f;
                    }
                    f11 = f20;
                    f12 = hl.S1(0.35f, 1.0f, f25);
                }
                a77 a77Var6 = fc2Var2.Q5;
                if (a77Var6 != null && a77Var6.B0) {
                    ul ulVar = fc2Var2.m0;
                    f12 *= ulVar == null ? 0.0f : ulVar.e();
                }
                c22.setAlpha((int) irb.C(alpha, fc2Var2.k4, f12, 0.6f));
                if (fc2Var2.g4()) {
                    int M4 = hl.M(8.0f);
                    int i17 = qia.U0;
                    if (i17 > 2) {
                        i17 -= 2;
                    }
                    M3 = Math.min(M4, hl.M(i17));
                    z13 = qia.U0 >= 10;
                    i2 = 2;
                } else {
                    byte b = fc2Var2.M1;
                    if (b != 7 && b != 6 && fc2Var2.Q5.D != 19) {
                        int[] iArr = nlVar.X0;
                        i2 = 2;
                        M3 = Math.min(hl.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z13 = qia.U0 >= 10;
                    } else {
                        i2 = 2;
                        int M5 = hl.M(4.0f);
                        a77 a77Var7 = fc2Var2.Q5;
                        M3 = M5 + ((a77Var7 == null || !a77Var7.M2()) ? 0 : hl.M(8.0f));
                        z13 = false;
                    }
                }
                a77 a77Var8 = fc2Var2.Q5;
                float M6 = f22 + ((a77Var8 == null || !a77Var8.M2()) ? 0 : hl.M(-6.0f));
                if (fc2Var2.j0 != 0) {
                    M6 -= hl.M(18.0f);
                }
                float M7 = M6 - hl.M(z13 ? 6.0f : 4.0f);
                a77 a77Var9 = fc2Var2.Q5;
                float M8 = (a77Var9 == null || !a77Var9.M2()) ? 0.0f : hl.M(2.0f);
                float f26 = f12;
                float f27 = M6;
                if (fc2Var2.M1 != 7 || ((a77Var = fc2Var2.Q5) != null && a77Var.f4())) {
                    photoBottom = fc2Var2.getPhotoBottom() + fc2Var2.w0;
                } else {
                    photoBottom = f11 - ((1.0f - fc2Var2.getVideoTranscriptionProgress()) * (l89Var.i(mc2Var5.L1) + hl.M(fc2Var2.K ? 4.0f : 5.0f)));
                }
                float f28 = photoBottom;
                float M9 = f28 - hl.M(23.0f);
                float max = Math.max(hl.M(17.0f), xrb.T2.getTextSize() + hl.M(5.0f));
                float f29 = M7 - M8;
                float f30 = M8 + M7 + f3;
                int i18 = z13 ? 12 : 8;
                if (fc2Var2.Q5.O3()) {
                    i11 = i18;
                    i12 = (fc2Var2.Q5.D == 19 ? 4 : 0) + 20;
                } else {
                    i11 = i18;
                    i12 = 0;
                }
                rectF2.set(f29, M9, f30 + hl.M(i11 + i12), M9 + max);
                jf5 jf5Var = fc2Var2.X5;
                if (jf5Var != null) {
                    jf5Var.c(canvas2, rectF2, M3);
                } else if (!a77.a4(fc2Var2.Q5.k)) {
                    if (fc2Var2.Q5.t2() && fc2Var2.Q5.D != 5) {
                        fc2Var2.B4.rewind();
                        float f31 = M3;
                        fc2Var2.B4.addRoundRect(rectF2, f31, f31, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(fc2Var2.B4);
                        ImageReceiver imageReceiver = fc2Var2.Q5.l5() ? nlVar : fc2Var2.V0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint c23 = fc2Var2.c2("paintChatTimeBackground");
                        int alpha3 = c23.getAlpha();
                        c23.setAlpha((int) (alpha3 * fc2Var2.l4 * 0.4f));
                        canvas2.drawRoundRect(rectF2, f31, f31, c23);
                        c23.setAlpha(alpha3);
                    } else {
                        fc2Var2.z();
                        float f32 = M3;
                        canvas2.drawRoundRect(rectF2, f32, f32, c22);
                        if (c22 == fc2Var2.c2("paintChatActionBackground") && fc2Var2.i2()) {
                            int alpha4 = xrb.h2.getAlpha();
                            xrb.h2.setAlpha((int) (alpha4 * fc2Var2.k4 * f26));
                            canvas2.drawRoundRect(rectF2, f32, f32, xrb.h2);
                            xrb.h2.setAlpha(alpha4);
                        }
                    }
                }
                c22.setAlpha(alpha);
                float f33 = -staticLayout.getLineLeft(0);
                a77 a77Var10 = fc2Var2.Q5;
                float M10 = f33 + ((a77Var10 == null || !a77Var10.M2()) ? 0 : hl.M(-6.0f));
                if (fc2Var2.Q5.N5()) {
                    l89Var.getClass();
                }
                if ((!gd2.T(fc2Var2.xa) || fc2Var2.xa.megagroup) && (fc2Var2.Q5.k.flags & 1024) == 0 && fc2Var2.ta == null && !fc2Var2.q6) {
                    f13 = M10;
                    rectF = rectF2;
                    f16 = f24;
                    f20 = f11;
                    i5 = i16;
                    z14 = false;
                    c = 6;
                    c2 = 7;
                    c3 = 4;
                } else {
                    float lineWidth = (fc2Var2.N9 - staticLayout.getLineWidth(0)) + M10;
                    l89Var.getClass();
                    int b2 = mc2Var5.b();
                    int i19 = mc2Var5.b2;
                    if (i19 >= 0 && i19 != b2 && !fc2Var2.Gb) {
                        fc2Var2.C0(i19, b2, z);
                    }
                    boolean z17 = fc2Var2.Gb;
                    if (z17) {
                        b2 = fc2Var2.Db;
                    }
                    boolean z18 = (b2 & 4) != 0;
                    boolean z19 = (b2 & 8) != 0;
                    if (z17) {
                        int i20 = fc2Var2.Eb;
                        if ((i20 & 4) != 0) {
                            i13 = i20;
                            z16 = true;
                        } else {
                            i13 = i20;
                            z16 = false;
                        }
                        boolean z20 = (i13 & 8) != 0;
                        float f34 = i16;
                        mc2Var4 = mc2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        float f35 = f11;
                        c = 6;
                        c3 = 4;
                        z14 = false;
                        i5 = i16;
                        c2 = 7;
                        fc2Var2.T0(canvas2, z16, z20, f35, f24, f34, f27, 1.0f - fc2Var2.Fb, z2);
                        boolean z21 = z16;
                        boolean z22 = z20;
                        boolean z23 = z18;
                        boolean z24 = z19;
                        fc2Var2.T0(canvas, z23, z24, f35, f24, f34, f27, fc2Var2.Fb, z2);
                        f20 = f35;
                        f15 = f27;
                        z15 = z23;
                        f16 = f24;
                        if (!fc2Var2.Q5.O3()) {
                            if (!z21 && !z22) {
                                fc2Var2.D1(canvas, f16, f34, f15, 1.0f - fc2Var2.Fb, z2);
                            }
                            if (!z15 && !z24) {
                                fc2Var2.D1(canvas, f16, f34, f15, fc2Var2.Fb, z2);
                            }
                        }
                    } else {
                        mc2Var4 = mc2Var5;
                        f14 = lineWidth;
                        rectF = rectF2;
                        boolean z25 = z18;
                        boolean z26 = z19;
                        float f36 = f11;
                        i5 = i16;
                        c = 6;
                        c2 = 7;
                        c3 = 4;
                        z14 = false;
                        if (!fc2Var2.Q5.O3() && !z25 && !z26) {
                            fc2Var2.D1(canvas, f24, i5, f27, 1.0f, z2);
                        }
                        fc2Var2 = this;
                        fc2Var2.T0(canvas, z25, z26, f36, f24, i5, f27, 1.0f, z2);
                        f20 = f36;
                        f15 = f27;
                        z15 = z25;
                        f16 = f24;
                    }
                    if (fc2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        fc2Var2.D1(canvas2, f16, i5, f15, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    mc2Var5 = mc2Var4;
                    mc2Var5.b2 = mc2Var4.b();
                    if (z15 && z && fc2Var2.getParent() != null) {
                        ((View) fc2Var2.getParent()).invalidate();
                    }
                    f13 = f14;
                }
                canvas2.save();
                float f37 = f23 + f13;
                fc2Var2.K9 = f37;
                float M11 = (f28 - hl.M(7.3f)) - staticLayout.getHeight();
                fc2Var2.L9 = M11;
                canvas2.translate(f37, M11);
                hta.g(canvas2, staticLayout);
                canvas2.restore();
                xrb.T2.setAlpha(255);
                z3 = z13;
                i8 = z14;
            } else {
                rectF = rectF2;
                i2 = 2;
                c = 6;
                c2 = 7;
                c3 = 4;
                if (fc2Var2.Q5.q4()) {
                    i4 = -hl.M(48.0f);
                    if (fc2Var2.c7) {
                        i4 -= hl.M(4.0f);
                    }
                } else {
                    if (fc2Var2.x7) {
                        i3 = fc2Var2.v2() ? fc2Var2.getCommentButtonHeight() : hl.M(43.0f);
                    } else {
                        i3 = 0;
                    }
                    i4 = -i3;
                }
                i5 = i4;
                if (fc2Var2.y2()) {
                    M = fc2Var2.getCompactNameTimeY();
                } else {
                    M = ((f20 - hl.M((fc2Var2.G || fc2Var2.F) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i5;
                }
                float f38 = -staticLayout.getLineLeft(0);
                if (fc2Var2.Q5.N5()) {
                    l89Var.getClass();
                }
                if ((!gd2.T(fc2Var2.xa) || fc2Var2.xa.megagroup) && (fc2Var2.Q5.k.flags & 1024) == 0 && fc2Var2.ta == null && !mc2Var5.G && !fc2Var2.q6 && !mc2Var5.C) {
                    i6 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f38;
                    l89Var.getClass();
                    int b3 = mc2Var5.b();
                    int i21 = mc2Var5.b2;
                    if (i21 >= 0 && i21 != b3 && !fc2Var2.Gb) {
                        fc2Var2.C0(i21, b3, z);
                    }
                    boolean z27 = fc2Var2.Gb;
                    if (z27) {
                        b3 = fc2Var2.Db;
                    }
                    boolean z28 = (b3 & 4) != 0;
                    boolean z29 = (b3 & 8) != 0;
                    if (z27) {
                        int i22 = fc2Var2.Eb;
                        boolean z30 = (i22 & 4) != 0;
                        if ((i22 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f39 = i5;
                        mc2Var = mc2Var5;
                        i7 = 0;
                        f5 = f7;
                        float f40 = f16;
                        boolean z31 = z30;
                        fc2Var2.T0(canvas2, z31, z5, f20, f40, f39, f22, 1.0f - fc2Var2.Fb, z2);
                        boolean z32 = z5;
                        boolean z33 = z28;
                        boolean z34 = z29;
                        fc2Var2.T0(canvas, z33, z34, f20, f40, f39, f22, fc2Var2.Fb, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z33;
                        f16 = f40;
                        if (!fc2Var2.Q5.O3()) {
                            if (!z31 && !z32) {
                                fc2Var2.D1(canvas, f16, f39, f6, 1.0f - fc2Var2.Fb, z2);
                            }
                            if (!z4 && !z34) {
                                fc2Var2.D1(canvas, f16, f39, f6, fc2Var2.Fb, z2);
                            }
                        }
                    } else {
                        mc2Var = mc2Var5;
                        i7 = 0;
                        boolean z35 = z28;
                        boolean z36 = z29;
                        f5 = M;
                        if (!fc2Var2.Q5.O3() && !z35 && !z36) {
                            fc2Var2.D1(canvas, f16, i5, f22, 1.0f, z2);
                        }
                        fc2Var2 = this;
                        float f41 = f16;
                        fc2Var2.T0(canvas, z35, z36, f20, f41, i5, f22, 1.0f, z2);
                        f20 = f20;
                        f6 = f22;
                        z4 = z35;
                        f16 = f41;
                    }
                    if (fc2Var2.Q5.O3()) {
                        canvas2 = canvas;
                        fc2Var2.D1(canvas2, f16, i5, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    mc2Var5 = mc2Var;
                    mc2Var5.b2 = mc2Var.b();
                    if (z4 && z && fc2Var2.getParent() != null) {
                        ((View) fc2Var2.getParent()).invalidate();
                    }
                    f38 = lineWidth2;
                    i6 = i7;
                }
                canvas2.save();
                if (mc2Var5.U0 && mc2Var5.L1 != 1.0f) {
                    if (mc2Var5.V0 != null) {
                        canvas2.translate(f23 + f38, f5);
                        int alpha5 = xrb.T2.getAlpha();
                        xrb.T2.setAlpha((int) (alpha5 * mc2Var5.L1));
                        mc2Var5.V0.draw(canvas2);
                        xrb.T2.setAlpha(alpha5);
                        hta.g(canvas2, mc2Var5.W0);
                    } else {
                        int alpha6 = xrb.T2.getAlpha();
                        canvas2.save();
                        canvas2.translate(mc2Var5.h1 + f38, f5);
                        float f42 = alpha6;
                        xrb.T2.setAlpha((int) ((1.0f - mc2Var5.L1) * f42));
                        hta.g(canvas2, mc2Var5.W0);
                        canvas2.restore();
                        canvas2.translate(f23 + f38, f5);
                        xrb.T2.setAlpha((int) (f42 * mc2Var5.L1));
                        hta.g(canvas2, staticLayout);
                        xrb.T2.setAlpha(alpha6);
                    }
                } else {
                    float f43 = f23 + f38;
                    fc2Var2.K9 = f43;
                    fc2Var2.L9 = f5;
                    canvas2.translate(f43, f5);
                    hta.g(canvas2, staticLayout);
                }
                canvas2.restore();
                z3 = i6 == 1 ? 1 : 0;
                i8 = i6;
            }
            int i23 = i5;
            if (fc2Var2.Q5.O3()) {
                int b4 = mc2Var5.b();
                int i24 = mc2Var5.b2;
                if (i24 >= 0 && i24 != b4 && !fc2Var2.Gb) {
                    fc2Var2.C0(i24, b4, z);
                }
                if (fc2Var2.Gb) {
                    b4 = fc2Var2.Db;
                }
                int i25 = (b4 & 1) != 0 ? true : i8;
                int i26 = (b4 & 2) != 0 ? true : i8;
                if ((b4 & 4) != 0) {
                    mc2Var2 = mc2Var5;
                    z6 = true;
                } else {
                    mc2Var2 = mc2Var5;
                    z6 = i8;
                }
                boolean z37 = (b4 & 8) != 0 ? true : i8;
                if (fc2Var2.Vc != 0.0f) {
                    canvas2.save();
                    f9 = 0.0f;
                    canvas2.translate(0.0f, fc2Var2.Vc);
                    i9 = 1;
                } else {
                    f9 = 0.0f;
                    i9 = i8;
                }
                if (fc2Var2.Gb) {
                    int i27 = fc2Var2.Eb;
                    if ((i27 & 1) != 0) {
                        z7 = i26;
                        f10 = f16;
                        z8 = true;
                    } else {
                        z7 = i26;
                        f10 = f16;
                        z8 = i8;
                    }
                    boolean z38 = (i27 & 2) != 0 ? true : i8;
                    if ((i27 & 4) != 0) {
                        z9 = z6;
                        z10 = true;
                    } else {
                        z9 = z6;
                        z10 = i8;
                    }
                    if ((i27 & 8) != 0) {
                        z11 = z37;
                        z12 = true;
                    } else {
                        z11 = z37;
                        z12 = i8;
                    }
                    if (!z10 && z38 && z7 && !z8 && i25) {
                        mc2Var3 = mc2Var2;
                        f8 = f9;
                        z6 = z9;
                        str = "paintChatTimeBackground";
                        fc2Var2.z1(canvas2, i25, z7, z6, z11, f10, z3, i23, f20, fc2Var2.Fb, true, z2);
                    } else {
                        mc2Var3 = mc2Var2;
                        f8 = f9;
                        boolean z39 = z7;
                        boolean z40 = i25;
                        str = "paintChatTimeBackground";
                        float f44 = i23;
                        fc2Var2.z1(canvas, z8, z38, z10, z12, f10, z3, f44, f20, 1.0f - fc2Var2.Fb, false, z2);
                        z6 = z9;
                        fc2Var2.z1(canvas, z40, z39, z6, z11, f10, z3, f44, f20, fc2Var2.Fb, false, z2);
                    }
                    fc2Var = this;
                    canvas2 = canvas;
                } else {
                    mc2Var3 = mc2Var2;
                    f8 = f9;
                    str = "paintChatTimeBackground";
                    canvas2 = canvas;
                    z1(canvas2, i25, i26, z6, z37, f16, z3, i23, f20, 1.0f, false, z2);
                    fc2Var = this;
                }
                if (i9 != 0) {
                    canvas2.restore();
                }
                mc2Var3.b2 = mc2Var3.b();
                if (z && z6 && fc2Var.getParent() != null) {
                    ((View) fc2Var.getParent()).invalidate();
                }
            } else {
                fc2Var = fc2Var2;
                str = "paintChatTimeBackground";
                f8 = 0.0f;
            }
            canvas2.restore();
            if (fc2Var.ka != null) {
                if (fc2Var.ia == f8 || fc2Var.ja == f8) {
                    fc2Var.E();
                }
                fc2Var.oa.rewind();
                RectF rectF3 = hl.P;
                rectF3.set(nlVar.L0, nlVar.M0, nlVar.w(), nlVar.x());
                int[] iArr2 = nlVar.X0;
                float f45 = iArr2[i8];
                float[] fArr = fc2Var.pa;
                fArr[1] = f45;
                fArr[i8] = f45;
                float f46 = iArr2[1];
                fArr[3] = f46;
                fArr[i2] = f46;
                float f47 = iArr2[i2];
                fArr[5] = f47;
                fArr[c3] = f47;
                float f48 = iArr2[3];
                fArr[c2] = f48;
                fArr[c] = f48;
                Path path = fc2Var.oa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF3, fArr, direction);
                canvas2.save();
                canvas2.clipPath(fc2Var.oa);
                fc2Var.oa.rewind();
                rectF3.set(fc2Var.ia - hl.M(12.0f), fc2Var.ja - hl.M(8.0f), fc2Var.ia + xrb.L3.getIntrinsicWidth() + hl.M(14.0f) + fc2Var.ka.getWidth() + hl.M(12.0f), fc2Var.ja + fc2Var.ka.getHeight() + hl.M(8.0f));
                fc2Var.oa.addRoundRect(rectF3, hl.M(32.0f), hl.M(32.0f), direction);
                canvas2.clipPath(fc2Var.oa, Region.Op.DIFFERENCE);
                if (fc2Var.da == null) {
                    hta htaVar = fc2Var.na;
                    if (htaVar == null) {
                        htaVar = new hta();
                        fc2Var.na = htaVar;
                    }
                    htaVar.i(fn2.o(-1, 82));
                    fc2Var.na.setBounds((int) nlVar.L0, (int) nlVar.M0, (int) nlVar.w(), (int) nlVar.x());
                    fc2Var.na.draw(canvas2);
                }
                fc2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, fc2Var.getWidth(), fc2Var.getHeight(), (int) (fc2Var.ha * 255.0f), 31);
                int alpha7 = xrb.i2.getAlpha();
                xrb.i2.setAlpha((int) (alpha7 * 0.7f));
                canvas.drawRoundRect(rectF3, hl.M(32.0f), hl.M(32.0f), xrb.i2);
                xrb.i2.setAlpha(alpha7);
                canvas.translate(fc2Var.ia + hl.M(4.0f), fc2Var.ja);
                Drawable drawable = xrb.L3;
                int i28 = i8;
                drawable.setBounds(i28, i28, drawable.getIntrinsicWidth(), xrb.L3.getIntrinsicHeight());
                xrb.L3.draw(canvas);
                canvas.translate(xrb.L3.getIntrinsicWidth() + hl.M(6.0f), f8);
                hta.g(canvas, fc2Var.ka);
                canvas.restore();
                if (fc2Var.q2 != null && nlVar.R0 && fc2Var.A2 == 0) {
                    int i29 = qia.U0;
                    int i30 = i2;
                    if (i29 > i30) {
                        M2 = hl.M(i29 - i30);
                        z3 = qia.U0 < 10 ? i28 : true;
                    } else {
                        M2 = hl.M(i29);
                    }
                    int M12 = (int) (nlVar.L0 + hl.M(9.0f));
                    int M13 = (int) (nlVar.M0 + hl.M(6.0f));
                    RectF rectF4 = rectF;
                    rectF4.set(M12 - hl.M(4.0f), M13 - hl.M(1.5f), hl.M(z3 ? 2.0f : f8) + hl.M(4.0f) + fc2Var.Z1 + M12, hl.M(1.5f) + fc2Var.q2.getHeight() + M13);
                    canvas.drawRoundRect(rectF4, M2, M2, fc2Var.c2(str));
                    canvas.save();
                    if (!z3) {
                        i30 = i28;
                    }
                    canvas.translate(M12 + i30, M13);
                    hta.g(canvas, fc2Var.q2);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean B2() {
        if (!this.k1 && !this.y6 && !this.x6) {
            return false;
        }
        return true;
    }

    public final void B3(int i, int i2) {
        a67 a67Var;
        this.L0 = i;
        this.M0 = i2;
        this.pb = i2;
        if ((this.Q5 != null && i2() && this.Q5.O5()) || ((a67Var = this.L6) != null && a67Var.a != null)) {
            invalidate();
        }
    }

    public final void C(float f, float f2, int i, int i2) {
        trb trbVar = this.dc;
        int i3 = this.W;
        if (trbVar != null) {
            trbVar.b(f, f2 + i3 + this.g0 + this.i0, i, i2);
        } else {
            xrb.q(f, f2 + i3 + this.g0 + this.i0, i, i2);
        }
    }

    public final void C0(int i, int i2, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = false;
        if ((i2 & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 1) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((i & 4) == 0 && z5 && z3 && !z4 && z2) {
            z6 = true;
        }
        if (this.vb.i && !z6) {
            return;
        }
        this.Fb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Hb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Hb.setInterpolator(v43.f);
        this.Eb = i;
        this.Db = i2;
        this.Hb.addUpdateListener(new d20((byte) 2, this, z));
        this.Hb.addListener(new y7((byte) 18, this, z));
        this.Gb = true;
        this.Hb.start();
    }

    public final void C1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.C1(android.graphics.Canvas, int):void");
    }

    public final boolean C2() {
        if (this.R5 != null) {
            return this.V5;
        }
        return this.H;
    }

    public final void C3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.h != z) {
            this.h = z;
            Q();
            if (z) {
                invalidate();
            }
        }
        nl nlVar = this.U0;
        float f4 = f - nlVar.M0;
        float measuredHeight = f2 - (getMeasuredHeight() - nlVar.x());
        float f5 = nlVar.O0;
        if (f4 > 0.0f) {
            f3 = f5 - f4;
        } else {
            f3 = f5;
        }
        if (measuredHeight > 0.0f) {
            f3 -= measuredHeight;
        }
        if (f3 / f5 < 0.25f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.s = z2;
        nlVar.B1 = z2;
    }

    public final void D(int i, int i2, int i3) {
        int k1;
        boolean z;
        int i4;
        boolean z2;
        wo9 wo9Var;
        boolean z3;
        if (this.Q5.q4()) {
            this.b7 = hl.M(31.0f) + i3;
        } else if (g4()) {
            this.b7 = hl.M(31.0f) + i3;
        } else {
            l89 l89Var = this.O;
            if (!l89Var.p) {
                k1 = l89Var.r;
            } else {
                k1 = this.Q5.k1();
            }
            boolean z4 = false;
            if (!l89Var.p) {
                if (i - k1 >= i2 && !this.Q5.w2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.U1) {
                    this.v0 = hl.M(14.0f) + this.v0;
                }
            } else if ((this.v1 || ((!this.R1 || this.Q5.q4()) && !h2() && !this.S1 && !this.T1 && !this.U1)) && i - k1 >= i2 && !this.Q5.w2) {
                z = false;
            } else {
                z = true;
            }
            if (this.Q5.F4()) {
                z = true;
            }
            if (l89Var.p && (wo9Var = this.Q5.y2) != null) {
                ArrayList arrayList = wo9Var.h;
                ArrayList arrayList2 = wo9Var.g;
                if (!arrayList2.isEmpty() && !wo9Var.d && !wo9Var.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((pn9) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((sn9) b00.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            a77 a77Var = this.Q5;
            if ((a77Var.F2 && l89Var.p) || ((a77Var.J2 && l89Var.p) || a77Var.v3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (l89Var.p && R2() && !TextUtils.isEmpty(this.Q5.z) && !this.w1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!y2()) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.v0 = hl.M(i4) + this.v0;
                    this.c7 = true;
                }
                int M = hl.M(31.0f) + Math.max(i3, k1);
                this.b7 = M;
                boolean O3 = this.Q5.O3();
                int i6 = this.N9;
                if (O3) {
                    i6 += hl.M(17.0f);
                }
                this.b7 = uv6.e(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - k1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.b7 = hl.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.b7 = hl.M(31.0f) + Math.max(i3, k1 + i2);
                }
            }
            if (v2()) {
                this.b7 = hl.M(31.0f) + i;
            }
        }
    }

    public final void D0() {
        a77 a77Var;
        zb2 zb2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.Q5.t2() && !this.Q5.l5()) {
            a77 a77Var2 = this.Q5;
            if (!a77Var2.O0) {
                if (this.fb != null && a77Var2.o4()) {
                    this.fb.U0(this);
                    return;
                } else {
                    L3(this.h1, this.i1);
                    return;
                }
            }
        }
        a77 a77Var3 = this.Q5;
        int i = a77Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = a77Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.Q5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.fb.U1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !a77Var3.M2()) {
            a77 a77Var4 = this.Q5;
            int i3 = a77Var4.D;
            if (i3 == 12) {
                long j = a77.n1(a77Var4.k).user_id;
                if (j != 0) {
                    user = ef7.s1(this.a6).X1(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.fb.W(this, user, this.h1, this.i1);
            } else if (i3 == 5) {
                if (this.O3 != -1) {
                    E0(false);
                } else if (MediaController.z().H(this.Q5) && !MediaController.z().G()) {
                    MediaController.z().U(this.Q5, true);
                } else {
                    this.fb.j2(this, this.Q5);
                }
            } else if (i3 == 8) {
                int i4 = this.O3;
                if (i4 != -1 && (i4 != 1 || !this.C1 || !this.H5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.fb.q0(this, this.h1, this.i1, false);
            } else if (this.M1 != 4 && !a77Var4.D2(true)) {
                a77 a77Var5 = this.Q5;
                int i5 = a77Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.M1;
                    if (b == 1) {
                        if (this.O3 == -1) {
                            this.fb.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (a77Var5.a1 != null) {
                        zb2 zb2Var2 = this.fb;
                        if (zb2Var2 != null) {
                            zb2Var2.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.O3 == -1 && (webPage = a77.n1(a77Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.fb.t1(this.Q5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                n01.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.U1) {
                        if (this.O3 == -1) {
                            this.fb.q0(this, this.h1, this.i1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (zb2Var = this.fb) != null) {
                        if (i5 == 16) {
                            zb2Var.u(this, 0.0f, 0.0f);
                            return;
                        } else {
                            zb2Var.a2(this, this.S3, this.T3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.fb.q0(this, this.h1, this.i1, false);
            } else if (this.O3 != -1 && (!this.z1 || (!this.H5 && (((a77Var = this.Q5) == null || !a77Var.D2(true)) && (!qia.x0 || !this.C1))))) {
                if (this.z1) {
                    E0(true);
                    return;
                }
                int i6 = this.O3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.fb.q0(this, this.h1, this.i1, false);
            }
        } else {
            int i7 = this.O3;
            if (i7 == -1) {
                this.fb.q0(this, this.h1, this.i1, false);
            } else if (i7 == 0) {
                E0(false);
            }
        }
    }

    public final void D1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable b2;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable b22;
        float r;
        float f10;
        String str2;
        Drawable b23;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.O.getClass();
        int alpha = xrb.T2.getAlpha();
        float d2 = d2(f2);
        StaticLayout staticLayout = this.ta;
        mc2 mc2Var = this.vb;
        float f13 = 0.0f;
        if (staticLayout == null && !mc2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = mc2Var.i1;
            if (z8) {
                f5 = this.P9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = mc2Var.G;
            d = 1.0d;
            if (z9 && mc2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && mc2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && mc2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Lb || !mc2Var.m1) && z8 && !z3) {
                float f15 = mc2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = mc2Var.L1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            v67 v67Var = this.L;
            if (v67Var != null) {
                u67 u67Var = v67Var.m;
                if (u67Var.j) {
                    f14 += u67Var.g;
                }
            }
            if (mc2Var.x0) {
                f14 += this.xd;
            }
            boolean I3 = I3();
            a77 a77Var = this.Q5;
            if (I3) {
                if (a77Var.O5()) {
                    b2 = b2("drawableMsgStickerReplies");
                } else {
                    b2 = xrb.b4;
                }
            } else if (!a77Var.O3()) {
                if (z) {
                    b2 = xrb.R3;
                } else {
                    b2 = xrb.Q3;
                }
            } else {
                b2 = b2("drawableMsgOutReplies");
            }
            float r2 = jf0.r(b2, f14, d2, xrb.T2.getTextSize());
            if (z3) {
                f7 = mc2Var.L1 * f12;
            } else if (z4) {
                f7 = (1.0f - mc2Var.L1) * f12;
            } else {
                f7 = f12;
            }
            b2.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, se4.e(hl.M(3.0f) + r2, this.ua, 2.0f, f14), b2.getBounds().centerY());
            }
            b2.draw(canvas);
            b2.setAlpha(255);
            if (mc2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = r2;
                    xrb.T2.setAlpha((int) ((1.0d - mc2Var.L1) * alpha));
                    canvas.translate(f14 + f8 + hl.M(3.0f), d2);
                    mc2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = r2;
                }
                xrb.T2.setAlpha((int) (alpha * f7));
            } else {
                f8 = r2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + hl.M(3.0f), d2);
            StaticLayout staticLayout2 = this.ta;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = mc2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.ta != null) {
                f13 = f8 + this.ua + hl.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (mc2Var.G) {
                xrb.T2.setAlpha(alpha);
            }
            mc2Var.K = f14;
        }
        if (this.qa != null) {
            boolean z10 = mc2Var.i1;
            if (z10) {
                f10 = this.P9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Lb || !mc2Var.m1) && z10) {
                float f18 = mc2Var.L;
                float f19 = mc2Var.L1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            v67 v67Var2 = this.L;
            if (v67Var2 != null) {
                u67 u67Var2 = v67Var2.m;
                if (u67Var2.j) {
                    f17 += u67Var2.g;
                }
            }
            if (mc2Var.x0) {
                f17 += this.xd;
            }
            boolean I32 = I3();
            a77 a77Var2 = this.Q5;
            if (I32) {
                if (a77Var2.O5()) {
                    b23 = b2("drawableMsgStickerViews");
                } else {
                    b23 = xrb.a4;
                }
            } else if (!a77Var2.O3()) {
                if (z) {
                    b23 = xrb.N3;
                } else {
                    b23 = xrb.M3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                b23 = b2(str2);
            }
            float r3 = jf0.r(b23, f17, hl.M(1.5f) + d2, xrb.T2.getTextSize() - hl.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((hl.M(3.0f) + b23.getIntrinsicWidth()) + this.ra) / 2.0f) + f17, b23.getBounds().centerY());
            }
            b23.setAlpha((int) (f12 * 255.0f));
            b23.draw(canvas);
            b23.setAlpha(255);
            if (mc2Var.e2 != null) {
                canvas.save();
                xrb.T2.setAlpha((int) ((d - mc2Var.L1) * alpha));
                canvas.translate(f17 + r3 + hl.M(3.0f), d2);
                hta.g(canvas, mc2Var.e2);
                canvas.restore();
                xrb.T2.setAlpha((int) (alpha * mc2Var.L1));
            }
            canvas.save();
            canvas.translate(f17 + r3 + hl.M(3.0f), d2);
            hta.g(canvas, this.qa);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.ra + r3 + hl.M(f6) + f13;
            if (mc2Var.e2 != null) {
                xrb.T2.setAlpha(alpha);
            }
            mc2Var.M = f17;
        }
        boolean z11 = this.q6;
        if (!z11 && !mc2Var.C) {
            return;
        }
        boolean z12 = mc2Var.i1;
        if (z12) {
            f9 = this.P9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = mc2Var.C;
        if (z13 && z11) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z13 && !z11) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!this.Lb && z12 && !z6) {
            float f21 = mc2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f22 = mc2Var.L1;
                f20 = (f20 * f22) + ((1.0f - f22) * f21);
            }
        }
        v67 v67Var3 = this.L;
        if (v67Var3 != null) {
            u67 u67Var3 = v67Var3.m;
            if (u67Var3.j) {
                f20 += u67Var3.g;
            }
        }
        if (mc2Var.x0) {
            f20 += this.xd;
        }
        boolean I33 = I3();
        a77 a77Var3 = this.Q5;
        if (I33) {
            if (a77Var3.O5()) {
                b22 = b2("drawableMsgStickerPinned");
            } else {
                b22 = xrb.Z3;
            }
        } else if (!a77Var3.O3()) {
            if (z) {
                b22 = xrb.V3;
            } else {
                b22 = xrb.U3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            b22 = b2(str);
        }
        if (mc2Var.C) {
            boolean z14 = this.q6;
            float f23 = mc2Var.L1;
            float f24 = f12 * 255.0f;
            if (z14) {
                b22.setAlpha((int) (f24 * f23));
                r = jf0.r(b22, f20, d2, xrb.T2.getTextSize() + hl.M(1.0f));
            } else {
                b22.setAlpha((int) ((1.0f - f23) * f24));
                r = jf0.r(b22, f20, d2, xrb.T2.getTextSize() + hl.M(1.0f));
            }
        } else {
            b22.setAlpha((int) (f12 * 255.0f));
            r = jf0.r(b22, f20, d2, xrb.T2.getTextSize() + hl.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (r / 2.0f) + f20, b22.getBounds().centerY());
        }
        b22.draw(canvas);
        b22.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        mc2Var.D = f20;
    }

    public final boolean D2() {
        TLRPC.Chat chat = this.Ha;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Fa;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public final void D3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        wo9 wo9Var;
        mc2 mc2Var;
        x67 x67Var;
        a77 a77Var;
        this.Dc = i;
        this.Fc = i2;
        this.Gc = i3;
        this.L0 = i4;
        this.M0 = i5;
        this.Ic = f2;
        this.Hc = f;
        this.pb = i5;
        this.qb = i6;
        this.rb = i7;
        this.Ec = i8;
        if ((!this.I5.isEmpty() || (this.w != null && (a77Var = this.Q5) != null && a77Var.D == 27)) && this.ob != f2) {
            invalidate();
        }
        this.ob = f2;
        if (i3 != this.M0 || f != this.N0) {
            this.N0 = f;
            this.M0 = i3;
        }
        if (this.Q5 != null && i2() && this.Q5.O5()) {
            invalidate();
        }
        a77 a77Var2 = this.Q5;
        if (a77Var2 != null && a77Var2.B2 != null) {
            int i11 = i - this.u0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.Q5.B2.size();
                mc2Var = this.vb;
                if (i12 >= size || ((x67) this.Q5.B2.get(i12)).r(this.Q5.B2, mc2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.Q5.B2.size()) {
                float r = ((x67) this.Q5.B2.get(i13)).r(this.Q5.B2, mc2Var);
                float l = x67Var.f + r + x67Var.l(mc2Var) + x67Var.h;
                float f3 = i11;
                if (q2(r, l, f3, i11 + i2)) {
                    if (i15 == -1) {
                        i15 = i13;
                    }
                    i14++;
                    i16 = i13;
                } else if (r > f3) {
                    break;
                }
                i13++;
            }
            if (this.E0 == i16 && this.F0 == i15 && this.G0 == i14) {
                if (this.Na != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Na.a.size()) {
                            break;
                        }
                        cm cmVar = (cm) this.Na.a.get(i17);
                        if (cmVar != null && cmVar.n) {
                            float y = (0.0f - getY()) - cmVar.r;
                            float y2 = (this.n - getY()) - cmVar.r;
                            Rect rect = cmVar.e;
                            if (rect.bottom >= y && rect.top <= y2) {
                                invalidate();
                                break;
                            }
                        }
                        i17++;
                    }
                }
            } else {
                this.E0 = i16;
                this.F0 = i15;
                this.G0 = i14;
                invalidate();
            }
        }
        a77 a77Var3 = this.Q5;
        if (a77Var3 != null && (wo9Var = a77Var3.y2) != null) {
            ArrayList arrayList = wo9Var.g;
            int i18 = i - this.u0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                sn9 sn9Var = (sn9) arrayList.get(i21);
                if (sn9Var.T || sn9Var.U) {
                    float f4 = sn9Var.P;
                    float f5 = i18 + i2;
                    if (q2(f4, sn9Var.J() + f4, i18, f5)) {
                        if (i19 == -1) {
                            i19 = i21;
                        }
                        i20 = i21;
                    } else if (f4 > f5) {
                        break;
                    }
                }
            }
            if (this.H0 != i19 || this.I0 != i20) {
                this.H0 = i19;
                this.I0 = i20;
                invalidate();
            }
        }
        ArrayList arrayList2 = this.Q4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                ec2 ec2Var = (ec2) arrayList2.get(i24);
                int i25 = ec2Var.b + this.hb;
                if (q2(i25, i25 + ec2Var.c, this.Dc, i10 + this.Fc)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.T4 != i22 || this.S4 != i23) {
                this.T4 = i22;
                this.S4 = i23;
                invalidate();
            }
        }
        if (this.V8) {
            if (Math.abs(this.g9 - Math.max(Math.min(hl.M(4.0f) + (-this.Ec), this.e9 - hl.M(42.0f)), hl.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        l89 l89Var = this.O;
        int i26 = l89Var.c;
        boolean q2 = q2(i26, i26 + l89Var.m, this.Dc, i9 + this.Fc);
        if (this.V4 != q2) {
            this.V4 = q2;
            invalidate();
        }
    }

    public final void E() {
        StaticLayout staticLayout;
        if (this.Q5.D == 20 && (staticLayout = this.ka) != null) {
            nl nlVar = this.U0;
            this.ia = dp1.z(nlVar.N0, staticLayout.getWidth(), 2.0f, this.N6);
            this.ja = dp1.z(nlVar.O0, this.ka.getHeight(), 2.0f, this.P6 + nlVar.M0);
        }
    }

    public final void E0(boolean z) {
        float f;
        a77 a77Var;
        a77 a77Var2;
        TLRPC.PhotoSize photoSize;
        String str;
        int i;
        RadialProgress2 radialProgress2;
        int i2;
        a77 a77Var3;
        if (this.fb != null && this.Q5.o4() && this.Q5.t2() && !this.Q5.l5() && !this.Q5.O0) {
            this.fb.U0(this);
            return;
        }
        a77 a77Var4 = this.Q5;
        if (a77Var4 != null && !a77Var4.M2()) {
            this.Q5.P = true;
        }
        int i3 = this.O3;
        RadialProgress2 radialProgress22 = this.R0;
        int i4 = this.a6;
        nl nlVar = this.U0;
        RadialProgress2 radialProgress23 = this.Q0;
        if (i3 == 0 && (!this.z1 || z)) {
            byte b = this.M1;
            if (b != 3 && b != 5 && (b != 7 || (a77Var3 = this.Q5) == null || !a77Var3.S4() || !this.Q5.z0)) {
                if (z) {
                    radialProgress22.o(false, 0.0f);
                } else {
                    radialProgress23.o(false, 0.0f);
                }
                if (this.e4 != null && (nlVar.E() || this.f4 == null)) {
                    photoSize = this.e4;
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !"s".equals(photoSize.type)) {
                        str = this.h4;
                    } else {
                        str = this.i4;
                    }
                } else {
                    photoSize = this.f4;
                    str = this.i4;
                }
                if (a77.Q5(this.Q5.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                a77 a77Var5 = this.Q5;
                int i5 = a77Var5.D;
                if (i5 != 1 && i5 != 20) {
                    if (i5 == 8) {
                        zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                        if (this.Q5.H0 > 0) {
                            A0(this.N1);
                        }
                        radialProgress2 = radialProgress23;
                    } else if (this.Lb) {
                        if (a77Var5.k4()) {
                            zc4 H = zc4.H(i4);
                            TLRPC.Document F0 = this.Q5.F0();
                            a77 a77Var6 = this.Q5;
                            if (a77.Q5(a77Var6.k)) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            H.Y(F0, a77Var6, 2, i2);
                            radialProgress2 = radialProgress23;
                        } else {
                            a77 a77Var7 = this.Q5;
                            a77Var7.h0 = 2.0f;
                            TLRPC.Document F02 = a77Var7.F0();
                            nlVar.r = true;
                            String str2 = str;
                            radialProgress2 = radialProgress23;
                            nlVar.Z(mp5.b(F02), null, mp5.f(photoSize, F02), str2, null, F02.size, null, this.Q5, 0);
                        }
                        this.yb = true;
                        invalidate();
                    } else {
                        radialProgress2 = radialProgress23;
                        if (i5 == 9) {
                            zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                            if (this.Q5.H0 > 0) {
                                A0(this.N1);
                            }
                        } else {
                            byte b2 = this.M1;
                            if (b2 == 4) {
                                zc4.H(i4).Y(this.N1, this.Q5, 1, i);
                                a77 a77Var8 = this.Q5;
                                if (a77Var8.H0 > 0) {
                                    A0(a77Var8.F0());
                                }
                            } else if (i5 == 0 && b2 != 0) {
                                if (b2 == 2) {
                                    nlVar.r = true;
                                    nlVar.Z(mp5.b(this.N1), null, mp5.c(this.e4, this.N1), this.i4, null, this.N1.size, null, this.Q5, i);
                                    a77 a77Var9 = this.Q5;
                                    a77Var9.h0 = 2.0f;
                                    if (a77Var9.H0 > 0) {
                                        A0(a77Var9.F0());
                                    }
                                } else if (b2 == 1) {
                                    zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                                } else if (b2 == 8) {
                                    nlVar.Z(mp5.b(this.N1), this.h4, mp5.c(this.e4, this.N1), "b1", null, 0L, "jpg", this.Q5, 1);
                                }
                            } else {
                                nlVar.r = true;
                                nlVar.Z(mp5.f(this.e4, this.d4), this.h4, mp5.f(this.f4, this.d4), this.i4, this.g4, 0L, null, this.Q5, 0);
                            }
                        }
                    }
                } else {
                    radialProgress2 = radialProgress23;
                    nlVar.r = true;
                    nlVar.Z(mp5.f(this.e4, this.d4), this.h4, mp5.f(this.f4, this.d4), this.i4, this.g4, this.e4.size, null, this.Q5, i);
                }
                this.Q5.l1 = false;
                this.O3 = 1;
                if (z) {
                    radialProgress22.setIcon(14, false, true);
                } else {
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
                return;
            }
            if (this.X3 == 0) {
                zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
            }
            if (this.fb.j2(this, this.Q5)) {
                if (this.W3 == 2 && this.X3 != 1) {
                    this.X3 = 1;
                    radialProgress23.o(false, 0.0f);
                    radialProgress23.k(getMiniIconForCurrentState(), false, true);
                }
                W3();
                this.O3 = 1;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 1 && (!this.z1 || z)) {
            nlVar.r = false;
            byte b3 = this.M1;
            if (b3 != 3 && b3 != 5 && (b3 != 7 || (a77Var2 = this.Q5) == null || !a77Var2.S4())) {
                if (this.Q5.N3() && !this.z1 && (this.Q5.n4() || this.Q5.Y2())) {
                    if (radialProgress23.i.q != 6) {
                        this.fb.v1(this);
                        return;
                    }
                    return;
                }
                a77 a77Var10 = this.Q5;
                a77Var10.l1 = true;
                byte b4 = this.M1;
                if (b4 != 2 && b4 != 4 && b4 != 1 && b4 != 8) {
                    int i6 = a77Var10.D;
                    if (i6 != 0 && i6 != 1 && i6 != 20 && i6 != 8 && i6 != 5) {
                        if (i6 == 9) {
                            zc4.H(i4).g(this.Q5.F0());
                        }
                    } else {
                        lp5 z2 = lp5.z();
                        String str3 = nlVar.R;
                        if (str3 != null) {
                            z2.s.c(new po5(z2, str3, (byte) 3));
                        }
                        nlVar.c();
                    }
                } else {
                    zc4.H(i4).g(this.N1);
                }
                this.O3 = 0;
                if (z) {
                    radialProgress22.setIcon(2, false, true);
                } else {
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                }
                invalidate();
            } else if (MediaController.z().U(this.Q5, true)) {
                this.O3 = 0;
                radialProgress23.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (i3 == 2) {
            a77 a77Var11 = this.Q5;
            if (a77Var11 != null && a77Var11.D == 23) {
                this.fb.q0(this, 0.0f, 0.0f, false);
            } else if (this.M1 == 7 && a77Var11 != null && a77Var11.S4()) {
                if (this.X3 == 0) {
                    zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                    this.Q5.l1 = false;
                }
                if (this.fb.j2(this, this.Q5)) {
                    if (this.W3 == 2 && this.X3 != 1) {
                        this.X3 = 1;
                        radialProgress23.o(false, 0.0f);
                        radialProgress23.k(getMiniIconForCurrentState(), false, true);
                    }
                    W3();
                    this.O3 = 1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                if (this.Lb) {
                    this.yb = true;
                    invalidate();
                }
            } else {
                byte b5 = this.M1;
                if (b5 != 3 && b5 != 5) {
                    if (this.Lb) {
                        a77 a77Var12 = MediaController.z().v0;
                        if (a77Var12 == null || !a77Var12.g4()) {
                            nlVar.u0 = true;
                            nlVar.w0(false);
                        }
                    } else {
                        nlVar.u0 = true;
                        nlVar.w0(false);
                    }
                    this.Q5.h0 = 0.0f;
                    this.O3 = -1;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    return;
                }
                radialProgress23.o(false, 0.0f);
                zc4.H(i4).Y(this.N1, this.Q5, 2, 0);
                this.Q5.l1 = false;
                this.O3 = 4;
                radialProgress23.setIcon(getIconForCurrentState(), true, true);
                invalidate();
            }
        } else if (i3 != 3 && i3 != 0) {
            if (i3 == 4) {
                byte b6 = this.M1;
                if (b6 == 3 || b6 == 5 || (b6 == 7 && (a77Var = this.Q5) != null && a77Var.S4())) {
                    if ((this.Q5.N3() && (this.Q5.n4() || this.Q5.Y2())) || this.Q5.m4()) {
                        zb2 zb2Var = this.fb;
                        if (zb2Var != null && radialProgress23.i.q != 6) {
                            zb2Var.v1(this);
                            return;
                        }
                        return;
                    }
                    this.Q5.l1 = true;
                    zc4.H(i4).g(this.N1);
                    this.O3 = 2;
                    radialProgress23.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
            }
        } else {
            if (this.W3 == 2 && this.X3 != 1) {
                this.X3 = 1;
                f = 0.0f;
                radialProgress23.o(false, 0.0f);
                radialProgress23.k(getMiniIconForCurrentState(), false, true);
            } else {
                f = 0.0f;
            }
            zb2 zb2Var2 = this.fb;
            if (zb2Var2 != null) {
                zb2Var2.q0(this, f, f, false);
            }
        }
    }

    public final void E1(Canvas canvas, float f, Runnable runnable) {
        a67 a67Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.R4()) {
            RadialProgress2 radialProgress2 = this.Q0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            go6 go6Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((hl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * hl.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((hl.V1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * hl.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = hl.P;
            rectF3.set(rectF2);
            rectF3.inset(-hl.M(1.0f), -hl.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (A2()) {
                a67Var = this.M6;
            } else {
                a67Var = this.L6;
            }
            go6Var.B = a67Var;
            radialProgress2.j.B = a67Var;
            radialProgress2.I = f;
            runnable.run();
            if (this.a1 == null) {
                Paint paint2 = new Paint(1);
                this.a1 = paint2;
                f2 = 1.0f;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            } else {
                f2 = 1.0f;
            }
            if (f < f2) {
                canvas2.save();
                float f3 = f2 - f;
                float f4 = 0.7f * f3;
                canvas2.scale(f4, f4, rectF2.centerX(), hl.S1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.b1 == null) {
                    p59 p59Var = new p59(2131624022, hl.M(32.0f), hl.M(32.0f), true, null);
                    this.b1 = p59Var;
                    p59Var.M(this);
                    this.b1.E(true);
                    this.b1.F(1);
                    this.b1.start();
                }
                this.b1.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (this.c1 == null) {
                    i = 1;
                    this.c1 = new Paint(1);
                } else {
                    i = 1;
                }
                if (this.d1 == null) {
                    Paint paint3 = new Paint(i);
                    this.d1 = paint3;
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                if (this.e1 == null) {
                    Paint paint4 = new Paint(i);
                    this.e1 = paint4;
                    paint4.setStyle(Paint.Style.STROKE);
                }
                int i3 = radialProgress2.u;
                if (i3 >= 0) {
                    i2 = xrb.v0(i3, this.dc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.c1.setColor(i2);
                this.e1.setColor(i2);
                go6Var.a(false);
                this.c1.setShader(go6Var.d.getShader());
                this.e1.setShader(go6Var.d.getShader());
                rectF3.set(this.b1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.c1);
                this.b1.l(canvas, this.d1, false, 0L, 0);
                canvas.restore();
                canvas.restore();
                this.e1.setAlpha((int) (255.0f * f3));
                this.e1.setStrokeWidth(hl.M(1.66f));
                RectF rectF4 = this.c4;
                rectF4.set(rectF2);
                rectF4.inset(hl.M(3.0f), hl.M(3.0f));
                p2a p2aVar = this.E4;
                canvas.drawArc(rectF4, -90.0f, (1.0f - p2aVar.K) * (-360.0f), false, this.e1);
                qwb qwbVar = this.m5;
                if (qwbVar == null) {
                    qwbVar = new qwb();
                    this.m5 = qwbVar;
                }
                qwbVar.a((1.0f - p2aVar.K) * (-360.0f), f3, canvas, this.e1, rectF4);
                canvas2 = canvas;
            } else {
                p59 p59Var2 = this.b1;
                if (p59Var2 != null) {
                    p59Var2.x(true);
                    this.b1 = null;
                    if (this.m5 != null) {
                        this.m5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, hl.M((f * 1.5f) + 10.0f) * f, this.a1);
            canvas2.restore();
            if (this.Z0 == null) {
                rb1 rb1Var = new rb1(3);
                this.Z0 = rb1Var;
                z = false;
                rb1Var.g(-1, 0, 0);
                rb1 rb1Var2 = this.Z0;
                rb1Var2.i = 14.0f;
                rb1Var2.e(10.0f);
                this.Z0.a.setStrokeWidth(hl.O(1.5f));
                z2 = true;
                this.Z0.f(1, false, false);
                this.Z0.j = -hl.O(0.33f);
                this.Z0.k = hl.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            rb1 rb1Var3 = this.Z0;
            rb1Var3.i = f * 14.0f;
            rb1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - hl.M(10.0f), sin - hl.M(10.0f), hl.M(10.0f) + cos, hl.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, hl.M(10.0f) * f, paint);
            rb1 rb1Var4 = this.Z0;
            if (hl.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            rb1Var4.d(z2);
            rb1 rb1Var5 = this.Z0;
            rb1Var5.n = cos;
            rb1Var5.o = sin;
            rb1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean E2(float f) {
        if (this.L6 != null) {
            int i = this.N6;
            if (f >= i && f <= i + this.O6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void E3(int r21, defpackage.a77 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.E3(int, a77):void");
    }

    public final int F() {
        if (this.w1) {
            return 4;
        }
        return 8;
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.X3;
        int i4 = this.a6;
        RadialProgress2 radialProgress2 = this.Q0;
        if (i3 == 0) {
            this.X3 = 1;
            radialProgress2.o(false, 0.0f);
            a77 a77Var = this.Q5;
            if (a77Var != null && !a77Var.M2()) {
                this.Q5.P = true;
            }
            byte b = this.M1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.N1);
                    zc4 H = zc4.H(i4);
                    TLRPC.Document document = this.N1;
                    a77 a77Var2 = this.Q5;
                    if (a77.Q5(a77Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    H.Y(document, a77Var2, 2, i2);
                    this.Q5.l1 = false;
                }
            } else {
                zc4 H2 = zc4.H(i4);
                TLRPC.Document document2 = this.N1;
                a77 a77Var3 = this.Q5;
                if (a77.Q5(a77Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                H2.Y(document2, a77Var3, 2, i);
                this.Q5.l1 = false;
            }
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.M1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.z().H(this.Q5)) {
                MediaController.z().m(true, true, false, false);
            }
            this.X3 = 0;
            this.Q5.l1 = true;
            zc4.H(i4).g(this.N1);
            radialProgress2.k(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final pb2 F1() {
        pb2 pb2Var = this.K4;
        if (pb2Var == null) {
            pb2 pb2Var2 = new pb2(this);
            this.K4 = pb2Var2;
            return pb2Var2;
        }
        return pb2Var;
    }

    public final void F3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.Q5.O3()) {
            TextPaint textPaint = xrb.o2;
            int i5 = xrb.Wc;
            textPaint.setColor(xrb.v0(i5, this.dc));
            xrb.x2.setColor(xrb.v0(i5, this.dc));
            xrb.p2.setColor(xrb.v0(i5, this.dc));
            xrb.q2.setColor(xrb.v0(i5, this.dc));
            xrb.r2.setColor(xrb.v0(i5, this.dc));
            TextPaint textPaint2 = xrb.x2;
            TextPaint textPaint3 = xrb.Z2;
            TextPaint textPaint4 = xrb.a3;
            TextPaint textPaint5 = xrb.o2;
            TextPaint textPaint6 = xrb.p2;
            TextPaint textPaint7 = xrb.q2;
            TextPaint textPaint8 = xrb.r2;
            int v0 = xrb.v0(xrb.Yc, this.dc);
            textPaint8.linkColor = v0;
            textPaint7.linkColor = v0;
            textPaint6.linkColor = v0;
            textPaint5.linkColor = v0;
            textPaint4.linkColor = v0;
            textPaint3.linkColor = v0;
            textPaint2.linkColor = v0;
        } else {
            TextPaint textPaint9 = xrb.o2;
            int i6 = xrb.Vc;
            textPaint9.setColor(xrb.v0(i6, this.dc));
            xrb.x2.setColor(xrb.v0(i6, this.dc));
            xrb.p2.setColor(xrb.v0(i6, this.dc));
            xrb.q2.setColor(xrb.v0(i6, this.dc));
            xrb.r2.setColor(xrb.v0(i6, this.dc));
            TextPaint textPaint10 = xrb.x2;
            TextPaint textPaint11 = xrb.Z2;
            TextPaint textPaint12 = xrb.a3;
            TextPaint textPaint13 = xrb.o2;
            TextPaint textPaint14 = xrb.p2;
            TextPaint textPaint15 = xrb.q2;
            TextPaint textPaint16 = xrb.r2;
            int v02 = xrb.v0(xrb.Xc, this.dc);
            textPaint16.linkColor = v02;
            textPaint15.linkColor = v02;
            textPaint14.linkColor = v02;
            textPaint13.linkColor = v02;
            textPaint12.linkColor = v02;
            textPaint11.linkColor = v02;
            textPaint10.linkColor = v02;
        }
        if (this.N1 != null) {
            byte b = this.M1;
            vb2 vb2Var = this.D4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.Q5.O3()) {
                        int v03 = xrb.v0(xrb.nc, this.dc);
                        int v04 = xrb.v0(xrb.oc, this.dc);
                        int i7 = xrb.qc;
                        vb2Var.f(v03, v04, xrb.v0(i7, this.dc), xrb.v0(i7, this.dc), xrb.v0(xrb.pc, this.dc));
                    } else if (this.R1 && this.o8 != null) {
                        int b2 = xrb.b(xrb.v0(xrb.le, this.dc), this.o8.h());
                        int b3 = xrb.b(xrb.v0(xrb.me, this.dc), this.o8.h());
                        int i8 = xrb.oe;
                        vb2Var.f(b2, b3, xrb.b(xrb.v0(i8, this.dc), this.o8.h()), xrb.b(xrb.v0(i8, this.dc), this.o8.h()), xrb.b(xrb.v0(xrb.ne, this.dc), this.o8.h()));
                    } else {
                        int v05 = xrb.v0(xrb.le, this.dc);
                        int v06 = xrb.v0(xrb.me, this.dc);
                        int i9 = xrb.oe;
                        vb2Var.f(v05, v06, xrb.v0(i9, this.dc), xrb.v0(i9, this.dc), xrb.v0(xrb.ne, this.dc));
                    }
                }
            } else {
                boolean O3 = this.Q5.O3();
                p2a p2aVar = this.E4;
                if (O3) {
                    int v07 = xrb.v0(xrb.rc, this.dc);
                    int v08 = xrb.v0(xrb.tc, this.dc);
                    int v09 = xrb.v0(xrb.sc, this.dc);
                    p2aVar.p = v07;
                    p2aVar.q = v08;
                    p2aVar.r = v09;
                    int v010 = xrb.v0(xrb.nc, this.dc);
                    int v011 = xrb.v0(xrb.oc, this.dc);
                    int i10 = xrb.qc;
                    vb2Var.f(v010, v011, xrb.v0(i10, this.dc), xrb.v0(i10, this.dc), xrb.v0(xrb.pc, this.dc));
                } else if (this.R1 && this.o8 != null) {
                    int b4 = xrb.b(xrb.v0(xrb.pe, this.dc), this.o8.h());
                    int b5 = xrb.b(xrb.v0(xrb.re, this.dc), this.o8.h());
                    int b6 = xrb.b(xrb.v0(xrb.qe, this.dc), this.o8.h());
                    p2aVar.p = b4;
                    p2aVar.q = b5;
                    p2aVar.r = b6;
                    int b7 = xrb.b(xrb.v0(xrb.le, this.dc), this.o8.h());
                    int b8 = xrb.b(xrb.v0(xrb.me, this.dc), this.o8.h());
                    int i11 = xrb.oe;
                    vb2Var.f(b7, b8, xrb.b(xrb.v0(i11, this.dc), this.o8.h()), xrb.b(xrb.v0(i11, this.dc), this.o8.h()), xrb.b(xrb.v0(xrb.ne, this.dc), this.o8.h()));
                } else {
                    int v012 = xrb.v0(xrb.pe, this.dc);
                    int v013 = xrb.v0(xrb.re, this.dc);
                    int v014 = xrb.v0(xrb.qe, this.dc);
                    p2aVar.p = v012;
                    p2aVar.q = v013;
                    p2aVar.r = v014;
                    int v015 = xrb.v0(xrb.le, this.dc);
                    int v016 = xrb.v0(xrb.me, this.dc);
                    int i12 = xrb.oe;
                    vb2Var.f(v015, v016, xrb.v0(i12, this.dc), xrb.v0(i12, this.dc), xrb.v0(xrb.ne, this.dc));
                }
            }
        }
        a77 a77Var = this.Q5;
        if (a77Var.D == 5) {
            TextPaint textPaint17 = xrb.T2;
            if (v2()) {
                if (this.Q5.O3()) {
                    i3 = xrb.jc;
                } else {
                    i3 = xrb.ee;
                }
            } else {
                i3 = xrb.Zc;
            }
            int v017 = xrb.v0(i3, this.dc);
            boolean A2 = A2();
            a77 a77Var2 = this.Q5;
            if (A2) {
                if (a77Var2.O3()) {
                    i4 = xrb.ec;
                } else {
                    i4 = xrb.fe;
                }
            } else if (a77Var2.O3()) {
                i4 = xrb.jc;
            } else {
                i4 = xrb.ee;
            }
            textPaint17.setColor(fn2.f(getVideoTranscriptionProgress(), v017, xrb.v0(i4, this.dc)));
        } else if (this.C6) {
            if (a77Var.O5()) {
                xrb.T2.setColor(xrb.v0(xrb.Zc, this.dc));
            } else {
                xrb.T2.setColor(xrb.v0(xrb.be, this.dc));
            }
        } else if (a77Var.O3()) {
            TextPaint textPaint18 = xrb.T2;
            if (A2()) {
                i2 = xrb.ec;
            } else {
                i2 = xrb.jc;
            }
            textPaint18.setColor(xrb.v0(i2, this.dc));
        } else {
            TextPaint textPaint19 = xrb.T2;
            if (A2()) {
                i = xrb.fe;
            } else {
                i = xrb.ee;
            }
            textPaint19.setColor(xrb.v0(i, this.dc));
        }
    }

    public final void G0() {
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            a77Var.L0 = !a77Var.L0;
            zb2 zb2Var = this.fb;
            if (zb2Var != null) {
                zb2Var.l1(this, true);
            }
        }
    }

    public final ic2 G1() {
        ic2 ic2Var = this.Y0;
        if (ic2Var == null) {
            ic2 ic2Var2 = new ic2(this);
            this.Y0 = ic2Var2;
            return ic2Var2;
        }
        return ic2Var;
    }

    public final boolean G2() {
        if (this.R5 != null) {
            return this.W5;
        }
        return this.I;
    }

    public final boolean G3() {
        v67 v67Var;
        a77 a77Var = this.Q5;
        if (a77Var != null && !a77Var.t1 && !a77Var.q4()) {
            s67 s67Var = this.M;
            if ((s67Var == null || ((v67Var = this.L) != null && v67Var.i && (s67Var.l & 8) == 0)) && !this.vb.x0) {
                if (!this.y || !a77.Q4(this.Q5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean H(MotionEvent motionEvent) {
        RectF rectF;
        zb2 zb2Var;
        hf0 hf0Var;
        boolean z = false;
        if (this.m9 != null && (rectF = this.p9) != null && (this.wa != null || this.xa != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.m9.getText());
                lm0[] lm0VarArr = (lm0[]) spannableString.getSpans(0, spannableString.length(), lm0.class);
                if (contains && lm0VarArr != null && lm0VarArr.length > 0) {
                    z = true;
                }
                this.X2 = z;
                if (z && (hf0Var = this.Z2) != null) {
                    hf0Var.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.Z2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.X2 && (zb2Var = this.fb) != null) {
                    zb2Var.k(this);
                }
                hf0 hf0Var2 = this.Z2;
                if (hf0Var2 != null) {
                    hf0Var2.setState(StateSet.NOTHING);
                }
                this.X2 = false;
            }
            return this.X2;
        }
        this.X2 = false;
        return false;
    }

    public final void H0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.m3 == null) {
            return;
        }
        float f4 = this.t3;
        float f5 = this.s3;
        mc2 mc2Var = this.vb;
        if (mc2Var.x0) {
            if (mc2Var.D0) {
                f4 -= getTranslationY();
                f3 = mc2Var.h0;
            } else if (mc2Var.t0) {
                float f6 = mc2Var.L1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (mc2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * mc2Var.s0);
            } else if (!a77.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                f3 = mc2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (mc2Var.b1) {
            float f11 = mc2Var.L1;
            if (f11 != 1.0f) {
                y67 y67Var = mc2Var.c1;
                if (y67Var != null) {
                    arrayList = y67Var.e;
                } else {
                    arrayList = null;
                }
                dm dmVar = mc2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (y67Var != null) {
                    f2 = y67Var.d;
                } else {
                    f2 = 0.0f;
                }
                I0(f8, f9, canvas, arrayList, dmVar, false, f12, f2, true);
                y67 y67Var2 = this.m3;
                if (y67Var2 != null) {
                    arrayList2 = y67Var2.e;
                }
                ArrayList arrayList3 = arrayList2;
                dm dmVar2 = this.Na;
                float f13 = f * mc2Var.L1;
                if (y67Var2 != null) {
                    f10 = y67Var2.d;
                }
                I0(f8, f9, canvas, arrayList3, dmVar2, true, f13, f10, true);
                return;
            }
        }
        y67 y67Var3 = this.m3;
        if (y67Var3 != null) {
            arrayList2 = y67Var3.e;
        }
        ArrayList arrayList4 = arrayList2;
        dm dmVar3 = this.Na;
        if (y67Var3 != null) {
            f10 = y67Var3.d;
        }
        I0(f8, f9, canvas, arrayList4, dmVar3, true, f, f10, true);
    }

    public final boolean H1(cc2 cc2Var, l86 l86Var, Layout layout, int i) {
        if (layout == null || !(layout.getText() instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) layout.getText();
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
        if (characterStyleArr != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= characterStyleArr.length) {
                    break;
                } else if (characterStyleArr[i2] == this.A4) {
                    cc2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (cc2Var.b != i) {
            return false;
        }
        l86Var.rewind();
        int spanStart = spanned.getSpanStart(this.A4);
        int spanEnd = spanned.getSpanEnd(this.A4);
        l86Var.c = true;
        l86Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, l86Var);
        l86Var.a();
        this.y4.k();
        return true;
    }

    public final boolean H2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        a77 a77Var = this.Q5;
        if (!a77Var.l2) {
            if (a77.B0(a77Var.k) != 489000 || (message = this.Q5.k) == null || message.fwd_from == null) {
                if (!this.Q5.q4() && !this.Q5.v3()) {
                    if (!this.g6 || this.v6) {
                        TLRPC.Message message2 = this.Q5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || ig3.n(peer) != ig3.n(this.Q5.k.peer_id)) {
                            if (!x2()) {
                                if (!this.v6 || this.Q5.D != 0) {
                                    if (!this.F && this.v9 && this.f6) {
                                        if (this.Q5.O3()) {
                                            if ((this.Q5.z4() && this.Q5.o3()) || this.Q5.j2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.Q5.y3() || this.Q5.k.fwd_from.from_id != null) {
                                        return false;
                                    }
                                    return true;
                                }
                                return true;
                            }
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean H3() {
        if (!w2()) {
            if ((this.L == null || (this.M.l & 4) != 0) && !this.R1) {
                a77 a77Var = this.Q5;
                if (a77Var != null) {
                    if (!a77Var.j2 && !a77Var.q4()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I(MotionEvent motionEvent) {
        zb2 zb2Var;
        if (this.m9 == null || (zb2Var = this.fb) == null || !zb2Var.b()) {
            return false;
        }
        boolean contains = this.n9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.o9 == null) {
            this.o9 = new w41(this);
        }
        if (motionEvent.getAction() == 0) {
            this.o9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.o9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.o9.i) {
                this.fb.G1(this);
            }
            this.o9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.o9.c(false);
        }
        return this.o9.i;
    }

    public final void I0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.dm r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.I0(float, float, android.graphics.Canvas, java.util.ArrayList, dm, boolean, float, float, boolean):void");
    }

    public final boolean I1(cc2 cc2Var, l86 l86Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (H1(cc2Var, l86Var, ((x67) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean I2(a77 a77Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = a77Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            zb2 zb2Var = this.fb;
            if (zb2Var == null || zb2Var.M()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean I3() {
        a77 a77Var;
        a77 a77Var2;
        byte b = this.Ib;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!v2()) {
            if (!g4() && ((!this.C6 || ((this.m3 != null && !this.w1) || (!this.O.p && ((a77Var2 = this.Q5) == null || (!a77Var2.M2() && !this.Q5.g4()))))) && ((a77Var = this.Q5) == null || a77Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    public final boolean J(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.J(android.view.MotionEvent):boolean");
    }

    public final void J0(Canvas canvas, float f) {
        gl7 gl7Var;
        a77 a77Var = this.Q5;
        if (a77Var != null && !a77Var.q4()) {
            float f2 = this.u0;
            mc2 mc2Var = this.vb;
            if (mc2Var.m2) {
                float f3 = mc2Var.o2;
                float f4 = mc2Var.L1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (mc2Var.L1 != 1.0f && mc2Var.H0 && ((gl7Var = this.Nc) == null || !gl7Var.h)) {
                canvas.save();
                a67 a67Var = this.L6;
                if (a67Var != null) {
                    Rect bounds = a67Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(hl.M(4.0f) + bounds.left, hl.M(4.0f) + bounds.top, bounds.right - hl.M(10.0f), bounds.bottom - hl.M(4.0f));
                    } else {
                        canvas.clipRect(hl.M(4.0f) + bounds.left, hl.M(4.0f) + bounds.top, bounds.right - hl.M(4.0f), bounds.bottom - hl.M(4.0f));
                    }
                }
                I0(this.o0, f5, canvas, mc2Var.I0, mc2Var.P0, false, (1.0f - mc2Var.L1) * f, this.Q5.x2, false);
                a77 a77Var2 = this.Q5;
                I0(this.o0, f5, canvas, a77Var2.B2, this.Na, true, f * mc2Var.L1, a77Var2.x2, false);
                canvas.restore();
            } else {
                a77 a77Var3 = this.Q5;
                I0(this.o0, f5, canvas, a77Var3.B2, this.Na, true, f, a77Var3.x2, false);
            }
        }
        if (G3()) {
            H0(canvas, f);
        }
    }

    public final void J1() {
        a77 a77Var = this.R5;
        if (a77Var == null) {
            a77Var = this.Q5;
        }
        a77 a77Var2 = a77Var;
        this.Q5 = null;
        z3(a77Var2, this.L, this.G, this.F, this.H, false);
    }

    public final boolean J2(defpackage.a77 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.J2(a77):boolean");
    }

    public final void J3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.r5 != z) {
                this.r5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.s5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.F5 == z) {
            return;
        }
        this.F5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.G5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    public final boolean K(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.K(android.view.MotionEvent):boolean");
    }

    public final void K0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.K0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final boolean K2() {
        if (this.R5 != null) {
            return this.U5;
        }
        return this.G;
    }

    public final void K3() {
        nl nlVar = this.U0;
        L3((nlVar.N0 / 2.0f) + nlVar.L0, (nlVar.O0 / 2.0f) + nlVar.M0);
    }

    public final boolean L(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.x7) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            s67 s67Var = this.M;
            if (s67Var != null) {
                int i = s67Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof fc2)) {
                            fc2 fc2Var = (fc2) childAt;
                            if (fc2Var.x7 && fc2Var.L == this.L) {
                                int i3 = fc2Var.M.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - fc2Var.getLeft(), (P1(motionEvent) + getTop()) - fc2Var.getTop(), 0);
                                    boolean L = fc2Var.L(obtain);
                                    obtain.recycle();
                                    return L;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.J2;
            if (action == 0) {
                if (this.y7.contains(x, P1)) {
                    if (this.Q5.p4()) {
                        this.L2[1] = 2;
                        this.z7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, P1);
                            drawableArr[1].setState(this.N2);
                        }
                        t2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.z7) {
                    zb2 zb2Var = this.fb;
                    if (zb2Var != null) {
                        if (this.u6) {
                            zb2Var.a1(this);
                        } else {
                            zb2Var.C0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.z7 = false;
                    t2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.z7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, P1);
            }
        }
        return false;
    }

    public final boolean L0() {
        a77 a77Var;
        if (this.ec && (a77Var = this.Q5) != null && a77Var.O3() && xrb.v0(xrb.ub, this.dc) != 0) {
            return true;
        }
        return false;
    }

    public final ColorFilter L1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.Bd;
        if (colorFilterArr == null) {
            this.Cd = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.Bd = colorFilterArr;
        }
        if (i2 != this.Cd[i] || colorFilterArr[i] == null) {
            this.Cd[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.Bd[i];
    }

    public final boolean L2() {
        if (this.R5 != null) {
            return this.T5;
        }
        return this.F;
    }

    public final void L3(float f, float f2) {
        fc2 fc2Var;
        nl nlVar = this.U0;
        this.ca = (float) Math.sqrt(Math.pow(nlVar.O0, 2.0d) + Math.pow(nlVar.N0, 2.0d));
        a77 a77Var = this.Q5;
        if (!a77Var.O0 && this.Z9 == 0.0f) {
            if (a77Var.D == 3) {
                a77Var.M1 = true;
                a77Var.Q0 = true;
                fc2Var = this;
                fc2Var.y3(a77Var, this.L, this.G, this.F, this.H, this.I);
                a77 a77Var2 = fc2Var.Q5;
                a77Var2.Q0 = false;
                a77Var2.M1 = false;
                if (fc2Var.L != null) {
                    fc2Var.Q0.o(false, 0.0f);
                }
            } else {
                fc2Var = this;
            }
            fc2Var.aa = f;
            fc2Var.ba = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(xxe.a(fc2Var.ca * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(v43.j);
            duration.addUpdateListener(new dz1(fc2Var, (byte) 6));
            duration.addListener(new yb2(fc2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void M(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.M(java.lang.String):void");
    }

    public final boolean M0(android.graphics.Canvas r44, boolean r45, boolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.M0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean M2() {
        if (this.Lb && this.Mb) {
            return true;
        }
        return false;
    }

    public final boolean M3() {
        zb2 zb2Var;
        if (getCurrentMessagesGroup() == null && (zb2Var = this.fb) != null && zb2Var.l2() != null && this.fb.l2().y(this.Q5)) {
            return true;
        }
        return false;
    }

    public final boolean N(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.Q5.D == 12) {
            gc2 gc2Var = this.w2;
            if (gc2Var == null) {
                gc2Var = new gc2(this);
                this.w2 = gc2Var;
            }
            fc2 fc2Var = gc2Var.a;
            a77 a77Var = fc2Var.Q5;
            int[] iArr = fc2Var.N2;
            Drawable[] drawableArr = fc2Var.J2;
            if (a77Var.D == 12) {
                int x = (int) motionEvent.getX();
                int P1 = (int) fc2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = gc2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < gc2Var.g.size(); i++) {
                            bc2 bc2Var = (bc2) gc2Var.g.get(i);
                            float f = x;
                            float f2 = P1;
                            if (bc2Var.e.contains(f, f2)) {
                                w41 w41Var = bc2Var.f;
                                if (w41Var == null) {
                                    w41Var = new w41(fc2Var);
                                    bc2Var.f = w41Var;
                                }
                                w41Var.c(true);
                                hf0 hf0Var = bc2Var.g;
                                if (hf0Var != null) {
                                    hf0Var.setHotspot(f, f2);
                                    bc2Var.g.setState(iArr);
                                }
                                fc2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = P1;
                    if (fc2Var.v2.contains(f3, f4)) {
                        gc2Var.h = true;
                        fc2Var.Ta.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        fc2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (gc2Var.h) {
                        if (fc2Var.fb != null) {
                            ArrayList arrayList2 = gc2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                fc2Var.fb.q1(fc2Var, ((bc2) gc2Var.g.get(0)).a);
                            } else {
                                fc2Var.fb.q1(fc2Var, 5);
                            }
                        }
                        fc2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        gc2Var.h = false;
                        fc2Var.Ta.c(false);
                        fc2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = gc2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < gc2Var.g.size(); i2++) {
                            bc2 bc2Var2 = (bc2) gc2Var.g.get(i2);
                            w41 w41Var2 = bc2Var2.f;
                            if (w41Var2 != null && w41Var2.i) {
                                zb2 zb2Var = fc2Var.fb;
                                if (zb2Var != null) {
                                    zb2Var.q1(fc2Var, bc2Var2.a);
                                }
                                hf0 hf0Var2 = bc2Var2.g;
                                if (hf0Var2 != null) {
                                    hf0Var2.setState(StateSet.NOTHING);
                                }
                                bc2Var2.f.c(false);
                                fc2Var.playSoundEffect(0);
                                fc2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (gc2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, P1);
                        return false;
                    }
                    ArrayList arrayList4 = gc2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= gc2Var.g.size()) {
                                break;
                            }
                            bc2 bc2Var3 = (bc2) gc2Var.g.get(i3);
                            w41 w41Var3 = bc2Var3.f;
                            if (w41Var3 != null && w41Var3.i) {
                                hf0 hf0Var3 = bc2Var3.g;
                                if (hf0Var3 != null) {
                                    hf0Var3.setHotspot(x, P1);
                                    return false;
                                }
                            } else {
                                i3++;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public void N0(Canvas canvas) {
        if (!this.Q5.O0 && this.Z9 != 1.0f) {
            nl nlVar = this.U0;
            int[] iArr = nlVar.X0;
            float f = iArr[0];
            float[] fArr = this.X9;
            fArr[1] = f;
            fArr[0] = f;
            float f2 = iArr[1];
            fArr[3] = f2;
            fArr[2] = f2;
            float f3 = iArr[2];
            fArr[5] = f3;
            fArr[4] = f3;
            float f4 = iArr[3];
            fArr[7] = f4;
            fArr[6] = f4;
            this.W9.rewind();
            RectF rectF = hl.P;
            rectF.set(nlVar.L0, nlVar.M0, nlVar.w(), nlVar.x());
            Path path = this.W9;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.W9);
            if (this.Z9 != 0.0f) {
                this.W9.rewind();
                this.W9.addCircle(this.aa, this.ba, this.ca * this.Z9, direction);
                canvas.clipPath(this.W9, Region.Op.DIFFERENCE);
            }
            if (this.Q5.l5()) {
                nlVar.h(canvas, null);
            } else {
                float f5 = nlVar.L0;
                float f6 = nlVar.M0;
                float f7 = nlVar.N0;
                float f8 = nlVar.O0;
                ImageReceiver imageReceiver = this.V0;
                imageReceiver.i0(f5, f6, f7, f8);
                imageReceiver.s0(nlVar.X0);
                imageReceiver.h(canvas, null);
            }
            O0(canvas);
            canvas.restore();
        }
    }

    public final boolean N2() {
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.R4()) {
            return false;
        }
        return true;
    }

    public final boolean O(MotionEvent motionEvent) {
        float f;
        zb2 zb2Var;
        a77 a77Var = this.Q5;
        if (a77Var == null || a77Var.M0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.j0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - hl.M(f);
        float f3 = this.N9;
        if (this.Q5.B0) {
            f2 = 1.0f - this.k4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - hl.M(2.0f);
        int timeY = ((int) getTimeY()) - hl.M(2.0f);
        RectF rectF = hl.P;
        rectF.set(M2, timeY, hl.M(16.0f) + M2 + this.N9, hl.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), P1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.l0 == null) {
                    this.l0 = new w41(this);
                }
                this.tc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.tc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.tc && (zb2Var = this.fb) != null) {
                zb2Var.e2(this);
            }
            this.tc = false;
        } else if (motionEvent.getAction() == 3) {
            this.tc = false;
        }
        w41 w41Var = this.l0;
        if (w41Var != null) {
            w41Var.c(this.tc);
        }
        return this.tc;
    }

    public void O0(Canvas canvas) {
        if (this.da == null) {
            return;
        }
        canvas.save();
        nl nlVar = this.U0;
        canvas.translate(nlVar.L0, nlVar.M0);
        this.da.c(canvas, this, (int) nlVar.N0, (int) nlVar.O0, nlVar.getAlpha(), this.Uc);
        canvas.restore();
        invalidate();
    }

    public final a67 O1(boolean z) {
        boolean z2;
        if (z) {
            s67 s67Var = this.M;
            if (s67Var != null && (s67Var.l & 8) == 0 && this.L.i && !this.K) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean O3 = this.Q5.O3();
            boolean z3 = this.C6;
            if (O3) {
                if (!z3 && !this.K && !z2) {
                    this.L6 = d3("drawableMsgOut");
                } else {
                    this.L6 = d3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.K && !z2) {
                this.L6 = (a67) b2("drawableMsgIn");
            } else {
                this.L6 = (a67) b2("drawableMsgInMedia");
            }
        }
        this.L6.f();
        return this.L6;
    }

    public final boolean O2() {
        a77 a77Var;
        if (this.Y6 && (a77Var = this.Q5) != null && !a77Var.O3() && this.M == null && !v2()) {
            return true;
        }
        return false;
    }

    public final boolean P(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.T1) {
            ic2 G1 = G1();
            fc2 fc2Var = G1.a;
            boolean z = fc2Var.T1;
            ArrayList arrayList = fc2Var.I5;
            s86 s86Var = fc2Var.u4;
            if (z) {
                int x = (int) motionEvent.getX();
                int P1 = (int) fc2Var.P1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (fc2Var.O1 && fc2Var.y1 && fc2Var.O3 != -1 && x >= (i2 = fc2Var.K3) && x <= hl.M(48.0f) + i2 && P1 >= (i3 = fc2Var.L3) && P1 <= hl.M(48.0f) + i3 && fc2Var.Q0.i.q != 4) {
                        fc2Var.P3 = true;
                        fc2Var.invalidate();
                        return true;
                    } else if (fc2Var.O1 && fc2Var.U0.H(x, P1)) {
                        G1.v = true;
                        return true;
                    } else if (fc2Var.p2 == null || P1 < fc2Var.Y1) {
                        return false;
                    } else {
                        try {
                            int M = x - ((fc2Var.p0 + hl.M(10.0f)) + fc2Var.a2);
                            int i4 = P1 - fc2Var.Y1;
                            int lineForVertical = fc2Var.p2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = fc2Var.p2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = fc2Var.p2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + fc2Var.p2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) fc2Var.Q5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof bcc) && !bcc.h) || hl.B1()) {
                                return false;
                            }
                            w86 w86Var = fc2Var.r4;
                            if (w86Var == null || w86Var.i != clickableSpanArr[0]) {
                                s86Var.l(w86Var, true);
                                w86 w86Var2 = new w86(clickableSpanArr[0], fc2Var.dc, f, i4, 0);
                                fc2Var.r4 = w86Var2;
                                if (fc2Var.Q5.O3()) {
                                    i = xrb.Dc;
                                } else {
                                    i = xrb.Ce;
                                }
                                w86Var2.d(xrb.v0(i, fc2Var.dc));
                                fc2Var.y0 = -10;
                                fc2Var.v4 = 2;
                                try {
                                    l86 b = fc2Var.r4.b();
                                    int[] Z1 = Z1(spannable, fc2Var.r4.i);
                                    b.d(fc2Var.p2, Z1[0], 0.0f);
                                    fc2Var.p2.getSelectionPath(Z1[0], Z1[1], b);
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                s86Var.a(fc2Var.r4, 2);
                            }
                            fc2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (fc2Var.v4 != 2 && !G1.v && !fc2Var.P3) {
                        fc2Var.i3(2);
                        return false;
                    } else if (fc2Var.P3) {
                        fc2Var.P3 = false;
                        fc2Var.playSoundEffect(0);
                        fc2Var.E0(false);
                        fc2Var.invalidate();
                        return false;
                    } else {
                        w86 w86Var3 = fc2Var.r4;
                        if (w86Var3 != null) {
                            CharacterStyle characterStyle = w86Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                n01.u(fc2Var.getContext(), ((URLSpan) fc2Var.r4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(fc2Var);
                            }
                            fc2Var.i3(2);
                            return false;
                        }
                        G1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            wo0 wo0Var = (wo0) arrayList.get(i5);
                            if (blb.c(wo0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                fc2Var.playSoundEffect(0);
                                fc2Var.fb.I0(fc2Var, wo0Var.i);
                                fc2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        fc2Var.i3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean P0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        a77 a77Var;
        zb2 zb2Var;
        String str;
        boolean c = blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.a6;
        if (!c && !blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (blb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                kba B = kba.B(i2);
                a77 a77Var2 = this.Q5;
                if (a77Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(a77.B0(a77Var2.k));
                    sb.append("_");
                    sb.append(a77Var2.e1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) blb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (zb2Var = this.fb) != null && zb2Var.k1(this, 3) && TextUtils.equals(this.fb.M0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            kba B2 = kba.B(i2);
            if (this.Q5 != null && keyboardButtonProto != null) {
                if (blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (blb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(a77.B0(a77Var.k) + "_" + a77Var.e1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final float P1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.W) - this.g0) - this.i0;
    }

    public final void P3(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                ec2 ec2Var = (ec2) arrayList.get(i);
                if (this.fb.G0(this, ec2Var.t, !ec2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long B0 = a77.B0(this.Q5.k);
                    int i2 = this.a6;
                    long M = gd2.M(ef7.s1(i2).M0(Long.valueOf(B0)), ef7.s1(i2).N0(B0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) a77.m1(this.Q5);
                    int i3 = this.a6;
                    a77.Y5(i3, M, tL_messageMediaToDo, ec2Var.t.id, !ec2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!ec2Var.i) {
                        TLObject b2 = ef7.s1(i2).b2(M);
                        ec2Var.y.k(b2);
                        ec2Var.z.U(b2, ec2Var.y, null);
                        ec2Var.q = new mob(ig3.l(b2), 12.0f, null);
                    }
                    this.f7[i].f(-1, !ec2Var.i, true);
                    if (this.y3 != null) {
                        if (!this.Q5.O3() && a77.B0(this.Q5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.y3.t(xd6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(a77.z0(tL_messageMediaToDo)), ig3.k(wec.t0, this.Q5.Z0())), true, true);
                        } else {
                            this.y3.t(xd6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(a77.z0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    ec2Var.i = !ec2Var.i;
                    invalidate();
                    return;
                }
                this.Z4 = false;
            }
        }
    }

    public final void Q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.Q():void");
    }

    public final void Q0(float r8, android.graphics.Canvas r9, boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.Q0(float, android.graphics.Canvas, boolean):void");
    }

    public final String Q1(a77 a77Var) {
        if (this.B5) {
            return xd6.N0("PsaMessage_" + a77Var.k.fwd_from.psa_type);
        }
        return xd6.M0(2131750517, null);
    }

    public final boolean Q2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.Q2():boolean");
    }

    public final void Q3() {
        a77 a77Var;
        int i;
        boolean z;
        wo9 wo9Var;
        ArrayList arrayList;
        if (this.Lc && (a77Var = this.Q5) != null) {
            boolean z2 = false;
            if (a77Var.X1) {
                i = wl.f();
            } else {
                i = 0;
            }
            y67 y67Var = this.m3;
            if (y67Var != null && (arrayList = y67Var.e) != null) {
                this.Na = hm.update(i, (View) this, false, this.Na, (ArrayList<x67>) arrayList);
            } else {
                zb2 zb2Var = this.fb;
                if (zb2Var != null && zb2Var.h()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Na = hm.update(i, this, z, this.Na, this.Q5.B2);
            }
            a77 a77Var2 = this.Q5;
            if (a77Var2.D == 36 && (wo9Var = a77Var2.y2) != null) {
                zb2 zb2Var2 = this.fb;
                if (zb2Var2 == null || !zb2Var2.h()) {
                    z2 = true;
                }
                wo9Var.v = z2;
                this.Q5.y2.a0(i);
            }
        }
    }

    public final boolean R(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.R(android.view.MotionEvent):boolean");
    }

    public final void R0(android.graphics.Canvas r34, defpackage.y67 r35, boolean r36, boolean r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.R0(android.graphics.Canvas, y67, boolean, boolean, float):void");
    }

    public final float R1(boolean z) {
        float f;
        a59 a59Var;
        float f2;
        if (!this.k1 && this.y6) {
            int i = this.z6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (a59Var = this.o3) != null) {
            return (1.0f - a59Var.k.e(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean R2() {
        a77 a77Var = this.Q5;
        wo9 wo9Var = a77Var.y2;
        if (a77Var.D == 36 && wo9Var != null) {
            ArrayList arrayList = wo9Var.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof dq9)) {
                return true;
            }
        }
        return false;
    }

    public final void R3(boolean r22, boolean r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.R3(boolean, boolean, boolean):void");
    }

    public final boolean S(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.S(android.view.MotionEvent):boolean");
    }

    public final void S0(Canvas canvas) {
        a77 a77Var;
        float f;
        a77 a77Var2 = this.Q5;
        if ((a77Var2 == null || !a77Var2.q4()) && (a77Var = this.Q5) != null && !a77Var.n4()) {
            a77 a77Var3 = this.Q5;
            if (a77Var3.D != 27 && !a77Var3.m4() && this.m1 != null) {
                if (this.n1 || this.o1) {
                    s67 s67Var = this.M;
                    if (s67Var != null) {
                        int i = s67Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    v67 v67Var = this.L;
                    if (v67Var != null && v67Var.d.size() > 1) {
                        f = (getTop() + this.L.m.f) - getTranslationY();
                    } else {
                        f = y + this.vb.k0;
                    }
                    canvas.translate(this.a7 - getCompactSideMenuShift(), f + this.Vc);
                    this.m1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean S2() {
        dq9 f4 = f4();
        if (f4 != null) {
            long j = this.nc;
            long j2 = 0;
            if (j != 0) {
                k5d k5dVar = f4.g0;
                if (k5dVar != null) {
                    j2 = k5dVar.t;
                }
                if (j2 == j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void S3() {
        float f;
        float f2;
        float f3;
        float M;
        int i;
        float f4;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        a77 a77Var = this.Q5;
        int i9 = a77Var.D;
        float f5 = 0.0f;
        mc2 mc2Var = this.vb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.M1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.S1) {
                int i11 = this.N6;
                if (!a77Var.O3()) {
                    f7 = 17.0f;
                }
                this.s3 = hl.M(f7) + i11 + this.r3;
                int i12 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - hl.M(f6)) - this.W1) - hl.M(17.0f);
                if (this.x7 && this.R8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.t3 = hl.S1(M, hl.M(9.0f) + this.hb, a3());
            } else {
                if (this.Lb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.Q5.O3()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.s3 = hl.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.N6;
                    if (!a77Var.O3() && !this.C6 && !this.K) {
                        f7 = 17.0f;
                    }
                    this.s3 = hl.M(f7) + i13 + this.r3;
                }
                int i14 = this.v0 - this.u3;
                if (this.J) {
                    f6 = 9.0f;
                }
                int M3 = i14 - hl.M(f6);
                if (this.x7 && this.R8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                l89 l89Var = this.O;
                if (!l89Var.p) {
                    i6 = l89Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.t3 = hl.S1(M, hl.M(9.0f) + this.hb, a3());
            }
        } else {
            if (mc2Var.g0) {
                f2 = mc2Var.n0;
                f3 = mc2Var.o0;
                f = mc2Var.q0;
            } else {
                nl nlVar = this.U0;
                float f8 = nlVar.L0;
                float f9 = nlVar.M0;
                f = nlVar.O0;
                f2 = f8;
                f3 = f9;
            }
            this.s3 = f2 + hl.M(5.0f) + this.r3;
            if (v2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (u2()) {
                    f4 = this.Fd;
                } else if (this.L != null && this.M != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.s3 = compactLeft - f4;
            }
            M = f3 + f + hl.M(6.0f);
            float M4 = f + hl.M(6.0f);
            y67 y67Var = this.m3;
            if (y67Var == null) {
                i = 0;
            } else {
                i = -y67Var.b();
            }
            this.t3 = hl.S1(M4, i - hl.M(4.0f), a3()) + f3;
            z = false;
        }
        this.s3 += getExtraTextX();
        a77 a77Var2 = this.Q5;
        if (a77Var2 != null && (i2 = a77Var2.D) != 0 && i2 != 24 && !a77Var2.v3() && !this.Q5.q4()) {
            if (z && h2()) {
                this.t3 -= (1.0f - a3()) * (hl.M(16.0f) + this.s0.r);
            }
            if (z) {
                hc2 hc2Var = this.s0;
                if (hc2Var != null) {
                    i4 = hc2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = hl.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            y67 y67Var2 = this.m3;
            if (y67Var2 != null) {
                i10 = hl.M(4.0f) + y67Var2.c(mc2Var);
            }
            this.r0 = (int) ((f10 + hl.V1(a3(), i10, hl.M(6.0f))) - mc2Var.k0);
        }
        a77 a77Var3 = this.Q5;
        if (a77Var3 != null && a77Var3.D == 17) {
            float f11 = this.t3;
            lc2 lc2Var = this.x2;
            if (lc2Var != null) {
                f5 = lc2Var.q;
            }
            this.t3 = f11 + f5;
        }
    }

    public final boolean T() {
        return zc4.H(this.a6).l(getFilename());
    }

    public final void T0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float M;
        int i;
        int v0;
        float f6;
        float f7;
        float f8;
        int i2 = 0;
        if (f5 != 1.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        float f9 = (f5 * 0.5f) + 0.5f;
        float f10 = f2 * f5;
        mc2 mc2Var = this.vb;
        l89 l89Var = this.O;
        if (z) {
            if (!this.Q5.O3()) {
                sk7 sk7Var = xrb.E3;
                if (I3()) {
                    v0 = xrb.v0(xrb.kd, this.dc);
                } else {
                    if (z3) {
                        i = xrb.Fb;
                    } else {
                        i = xrb.kd;
                    }
                    v0 = xrb.v0(i, this.dc);
                }
                sk7Var.a(v0);
                if (I3()) {
                    f7 = (getPhotoBottom() + this.w0) - hl.M(9.0f);
                } else {
                    if (!this.G && !this.F) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - hl.M(f6)) + f3;
                    if (this.Lb && !v2()) {
                        if (this.K) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (l89Var.i(mc2Var.L1) + hl.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.Q5.r1) {
                    i2 = hl.M(11.0f);
                }
                jf0.u(sk7Var, f4 + i2, f7 - hl.M(12.0f));
                sk7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, sk7Var.getBounds().centerX(), sk7Var.getBounds().centerY());
                }
                sk7Var.draw(canvas);
                sk7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.Q5.O3()) {
            if (!this.Q5.r1) {
                i2 = hl.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (I3()) {
                M = (getPhotoBottom() + this.w0) - hl.M(21.5f);
            } else {
                if (!this.G && !this.F) {
                    f12 = 20.5f;
                }
                M = (f - hl.M(f12)) + f3;
                if (this.Lb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * l89Var.i(mc2Var.L1);
                }
            }
            RectF rectF = this.c4;
            rectF.set(f11, M, hl.M(14.0f) + f11, hl.M(14.0f) + M);
            int alpha = xrb.b2.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            xrb.b2.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, hl.M(1.0f), hl.M(1.0f), xrb.b2);
            xrb.b2.setAlpha(alpha);
            Drawable b2 = b2("drawableMsgError");
            jf0.u(b2, f11 + hl.M(6.0f), M + hl.M(2.0f));
            b2.setAlpha(i3);
            b2.draw(canvas);
            b2.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final String T1(long j) {
        TLRPC.Chat M0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.a6;
        if (i > 0) {
            TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
            if (X1 != null) {
                return jfc.r(X1);
            }
            return null;
        } else if (i < 0 && (M0 = ef7.s1(i2).M0(Long.valueOf(-j))) != null) {
            return M0.title;
        } else {
            return null;
        }
    }

    public final void T2(int i, int i2) {
        s67 s67Var = this.M;
        float f = s67Var.p;
        float f2 = s67Var.r;
        this.Ed = f - f2;
        this.Fd = f2;
        this.Gd = (int) s67Var.q;
        this.Hd = (int) ((i * s67Var.s) / (i2 / 1000.0f));
    }

    public final void T3() {
        TLRPC.Chat chat;
        if (this.Q5 != null) {
            int i = this.a6;
            ef7 s1 = ef7.s1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
            long e = wec.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (a77.B0(this.Q5.k) == e || a77.B0(this.Q5.k) == 1271266957)) {
                this.xa = ef7.s1(i).M0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (a77.B0(this.Q5.k) == 489000) {
                    long n = ig3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.wa = s1.X1(Long.valueOf(n));
                        return;
                    } else {
                        this.xa = s1.M0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.h6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.wa = s1.X1(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.Q5.j4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.xa = s1.M0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.wa = s1.X1(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.xa = s1.M0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || a77.B0(this.Q5.k) == e)) {
                    this.wa = s1.X1(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || a77.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.wa = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || a77.B0(this.Q5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.wa = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long B0 = a77.B0(this.Q5.k);
                long Z0 = this.Q5.Z0();
                TLRPC.Chat chat2 = null;
                if (ig3.y(Z0)) {
                    chat = s1.M0(Long.valueOf(-Z0));
                } else {
                    chat = null;
                }
                if (ig3.y(B0)) {
                    chat2 = s1.M0(Long.valueOf(-B0));
                }
                if (ig3.B(a77.B0(this.Q5.k))) {
                    if (this.Q5.O3()) {
                        this.wa = wec.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat a1 = s1.a1(Integer.valueOf((int) (a77.B0(this.Q5.k) & 4294967295L)));
                    if (a1 != null) {
                        this.wa = s1.X1(Long.valueOf(a1.user_id));
                    }
                } else if (ig3.D(Z0) && (!this.Q5.k.post || (chat != null && chat.signature_profiles))) {
                    this.wa = s1.X1(Long.valueOf(Z0));
                } else if (this.Q5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.xa = chat2;
                } else if (ig3.y(Z0)) {
                    this.xa = chat;
                } else {
                    TLRPC.Message message = this.Q5.k;
                    if (message.post) {
                        this.xa = s1.M0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    public final boolean U(MotionEvent motionEvent) {
        hf0 hf0Var;
        fc2 fc2Var;
        zb2 zb2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.w9 && this.h9 != null && (hf0Var = this.V2) != null && (this.wa != null || this.xa != null)) {
            boolean contains = hf0Var.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.W2 = contains;
                if (contains) {
                    this.V2.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.V2.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.W2 && (zb2Var = this.fb) != null) {
                    if (this.S6) {
                        TLRPC.User user = this.Ga;
                        if (user != null && user.bot_inline_placeholder == null) {
                            zb2Var.u0(this, user.id);
                        } else {
                            String p = jfc.p(user);
                            zb2 zb2Var2 = this.fb;
                            if (p == null) {
                                p = this.Q5.k.via_bot_name;
                            }
                            zb2Var2.g0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.wa;
                        if (user2 != null) {
                            zb2Var.W(this, user2, motionEvent.getX(), P1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.xa;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.Q5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ha;
                                    i = i2;
                                } else {
                                    chat = chat3;
                                    i = 0;
                                }
                                if (chat != null) {
                                    chat2 = chat;
                                } else {
                                    chat2 = chat3;
                                }
                                fc2Var = this;
                                zb2Var.T1(fc2Var, chat2, i, this.h1, this.i1, false);
                                fc2Var.V2.setState(StateSet.NOTHING);
                                fc2Var.W2 = false;
                                return fc2Var.W2;
                            }
                        }
                    }
                }
                fc2Var = this;
                fc2Var.V2.setState(StateSet.NOTHING);
                fc2Var.W2 = false;
                return fc2Var.W2;
            }
            fc2Var = this;
            return fc2Var.W2;
        }
        this.W2 = false;
        return false;
    }

    public final void U0(Canvas canvas, float f) {
        int i;
        if (this.R8 == 3) {
            int M = hl.M(32.0f);
            if (this.n7 != null) {
                this.e9 -= hl.M(18.0f);
                M += hl.M(18.0f);
            }
            float f2 = this.d9;
            float f3 = this.e9 + M;
            RectF rectF = this.c4;
            rectF.set(f2, this.e9, hl.M(32.0f) + f2, f3);
            z();
            int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            String str = "paintChatActionBackground";
            if (i2 != 0) {
                int alpha = c2("paintChatActionBackground").getAlpha();
                c2("paintChatActionBackground").setAlpha((int) (alpha * f));
                canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), c2("paintChatActionBackground"));
                c2("paintChatActionBackground").setAlpha(alpha);
            } else {
                float M2 = hl.M(16.0f);
                float M3 = hl.M(16.0f);
                if (this.U8) {
                    str = "paintChatActionBackgroundSelected";
                }
                canvas.drawRoundRect(rectF, M2, M3, c2(str));
            }
            if (i2()) {
                if (i2 != 0) {
                    int alpha2 = xrb.h2.getAlpha();
                    xrb.h2.setAlpha((int) (alpha2 * f));
                    canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.h2);
                    xrb.h2.setAlpha(alpha2);
                } else {
                    canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.h2);
                }
            }
            Drawable P0 = xrb.P0("drawableCommentSticker");
            if (v2()) {
                Drawable drawable = this.Xc;
                if (drawable == null) {
                    drawable = P0.getConstantState().newDrawable().mutate();
                    this.Xc = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.Ta, this.dc), PorterDuff.Mode.SRC_IN));
                P0 = this.Xc;
            }
            jf0.u(P0, this.d9 + hl.M(4.0f), this.e9 + hl.M(4.0f));
            if (i2 != 0) {
                P0.setAlpha((int) (f * 255.0f));
                P0.draw(canvas);
                P0.setAlpha(255);
            } else {
                P0.draw(canvas);
            }
            if (this.n7 != null) {
                TextPaint textPaint = xrb.E2;
                if (v2()) {
                    i = xrb.Ta;
                } else {
                    i = xrb.Od;
                }
                textPaint.setColor(xrb.v0(i, this.dc));
                xrb.E2.setAlpha((int) (f * 255.0f));
                mc2 mc2Var = this.vb;
                if (mc2Var.V) {
                    if (mc2Var.W != null) {
                        canvas.save();
                        xrb.E2.setAlpha((int) ((1.0d - mc2Var.L1) * 255.0d * f));
                        canvas.translate(this.d9 + ((hl.M(32.0f) - mc2Var.Y) / 2), this.e9 + hl.M(30.0f));
                        mc2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    xrb.E2.setAlpha((int) (mc2Var.L1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.d9 + ((hl.M(32.0f) - this.v7) / 2), this.e9 + hl.M(30.0f));
                this.n7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        v43 v43Var;
        float f = this.wd;
        a77 a77Var = this.Q5;
        if (a77Var != null && !a77Var.O3()) {
            int i = 0;
            if (z) {
                if (!this.n1) {
                    if (this.o1) {
                        v43Var = v43.i;
                    }
                } else {
                    v43Var = v43.g;
                }
                this.r1 = (int) Math.ceil(v43Var.getInterpolation(this.p1) * hl.M(35.0f));
                if (this.Q5.D == 36) {
                    if (hl.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.r1 = 0;
                    }
                }
            }
            f += this.r1;
            if (v2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.X6 && this.M != null) {
                if (b3()) {
                    i = 48;
                }
                return (hl.M(71 - i) * this.Z6) + f;
            }
        }
        return f;
    }

    public final int U2(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.U2(int):int");
    }

    public final void U3() {
        Window window;
        if (this.Ab == null) {
            Activity X = hl.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                o34 o34Var = new o34(window, new ce1(this, (byte) 23));
                this.Ab = o34Var;
                if (this.O0) {
                    o34Var.a();
                }
            }
        }
        o34 o34Var2 = this.Ab;
        if (o34Var2 != null) {
            o34Var2.i();
        }
    }

    public final boolean V(MotionEvent motionEvent) {
        zb2 zb2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.w9 && this.h9 != null && this.V2 != null && ((this.wa != null || this.xa != null) && this.Aa != null && this.Da != null)) {
            boolean contains = this.b3.getBounds().contains((int) motionEvent.getX(), (int) P1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) P1(motionEvent));
                    this.b3.setState(this.N2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (zb2Var = this.fb) != null && (user = this.wa) != null) {
                    Drawable drawable = this.Da.f[0];
                    if (drawable instanceof wl) {
                        document = ((wl) drawable).e;
                    } else {
                        document = null;
                    }
                    zb2Var.z(this, user, document, this.Ca);
                    r2();
                }
                this.b3.setState(StateSet.NOTHING);
                this.c3 = false;
            }
            return this.c3;
        }
        this.c3 = false;
        return false;
    }

    public final void V0(android.graphics.Canvas r38, float r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.V0(android.graphics.Canvas, float):void");
    }

    public final ImageReceiver V1(int i) {
        TLRPC.PollAnswer pollAnswer;
        xk8 xk8Var;
        xk8 xk8Var2;
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.D == 17) {
            if (i == -2) {
                lc2 lc2Var = this.x2;
                if (lc2Var != null && (xk8Var2 = lc2Var.m) != null) {
                    return xk8Var2.b;
                }
                return null;
            } else if (i == -3) {
                lc2 lc2Var2 = this.x2;
                if (lc2Var2 != null && (xk8Var = lc2Var2.n) != null) {
                    return xk8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.Q4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ec2 ec2Var = (ec2) obj;
                        vk8 vk8Var = ec2Var.x;
                        if (vk8Var != null && (pollAnswer = ec2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return vk8Var.c;
                        }
                    }
                }
            }
        }
        jf5 jf5Var = this.X5;
        if (jf5Var != null) {
            ArrayList arrayList2 = jf5Var.c;
            hf5 hf5Var = jf5Var.b;
            if (hf5Var != null && i >= 0 && i < hf5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) jf5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((if5) arrayList2.get(i3)).G == messageExtendedMedia) {
                        return ((if5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.U0;
    }

    public final void V2(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean O3 = this.Q5.O3();
        int i2 = 0;
        mc2 mc2Var = this.vb;
        if (O3) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.N6 + mc2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + hl.M(11.0f) + currentBackgroundLeft2;
            this.o0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.N6 + mc2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.Q5.D == 19) {
                M = 0;
            } else {
                if (!this.C6 && this.K) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = hl.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.o0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.T1) {
            this.o0 = hl.M(11.0f) + extraTextX;
            int M3 = hl.M(14.0f) + this.hb;
            this.u0 = M3;
            StaticLayout staticLayout = this.g2;
            if (staticLayout != null) {
                this.u0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.U1) {
            int M4 = hl.M(14.0f) + this.hb;
            this.u0 = M4;
            StaticLayout staticLayout2 = this.g2;
            if (staticLayout2 != null) {
                this.u0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.Q5.D == 19) {
            this.u0 = hl.M(6.0f) + this.hb;
            if (!this.Q5.N3()) {
                this.o0 = getCurrentBackgroundLeft();
            } else {
                this.o0 -= hl.M(4.0f);
            }
        } else {
            int M5 = hl.M(8.0f) + this.hb;
            this.u0 = M5;
            a77 a77Var = this.Q5;
            float f4 = 2.0f;
            if (a77Var.D == 36) {
                if (this.w1 && this.m3 != null && R2()) {
                    this.u0 = jl9.v(7.0f, this.m3.b(), this.u0);
                } else {
                    wo9 wo9Var = this.Q5.y2;
                    if (wo9Var != null && wo9Var.X()) {
                        int i3 = this.u0;
                        if (this.hb <= 0) {
                            f4 = -3.0f;
                        }
                        this.u0 = hl.M(f4) + i3;
                    }
                }
            } else {
                if (a77Var.E2 && (i = qia.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += hl.M(f4);
                    this.u0 = M5;
                }
                if (this.Q5.E2 && this.hb > 0) {
                    this.u0 = hl.M(5.0f) + M5;
                }
            }
        }
        if (this.Q5.q4()) {
            this.q0 = hl.M(14.0f) + this.u0;
        } else {
            boolean z2 = this.v1;
            int i4 = this.u0;
            if (z2) {
                this.q0 = hl.M(10.0f) + i4;
                this.u0 = jl9.v(13.0f, this.W1, this.u0);
                if (this.u2 && !this.U1 && !this.Q5.v3()) {
                    this.u0 = hl.M(44.0f) + this.u0;
                }
            } else {
                this.q0 = hl.M(10.0f) + this.Q5.V5(mc2Var) + i4;
            }
        }
        if (this.v1) {
            M2 = hl.M(10.0f) + this.Q5.V5(mc2Var) + this.u0;
        } else {
            int i5 = this.q0 + this.W1;
            if (this.u2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = hl.M(f2) + i5;
            if (this.W1 <= 0) {
                f3 = -8.0f;
            }
            M2 = hl.M(f3) + M6;
        }
        this.r0 = M2;
        this.p0 = this.o0;
        if (this.Q5.x2 != 0.0f && this.Q7 != null) {
            int M7 = this.b7 - hl.M(31.0f);
            a77 a77Var2 = this.Q5;
            int i6 = M7 - a77Var2.v2;
            if (!this.c7) {
                int i7 = this.N9;
                if (a77Var2.O3()) {
                    i2 = 20;
                }
                i6 = tn8.B(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.o0 = (i6 - getExtraTimeX()) + this.o0;
            }
        }
    }

    public final void V3(a77 a77Var) {
        boolean z;
        boolean z2;
        String C;
        int i = 0;
        this.B8 = false;
        if (a77Var.D == 9 && this.M1 == 1 && !this.O1 && this.L == null && this.M == null) {
            TLRPC.Document F0 = a77Var.F0();
            int i2 = this.a6;
            hp3 hp3Var = fi8.a;
            if (!ef7.s1(i2).l4.E0.f && F0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(F0.mime_type) || ((C = zc4.C(F0)) != null && C.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = F0.size;
                    if (j > 0 && j <= 2097152 && !fi8.c.containsKey(Long.valueOf(F0.id))) {
                        if (this.A8 == null) {
                            this.A8 = new di8();
                        }
                        this.H8 = this.b7 - hl.M(11.0f);
                        ai8 ai8Var = (ai8) fi8.b.get(Long.valueOf(F0.id));
                        if (ai8Var != null) {
                            try {
                                this.F8 = this.A8.f(ai8Var, this.H8);
                                z = true;
                            } catch (Throwable th) {
                                ed4.g(th, true);
                                long j2 = F0.id;
                                fi8.b.remove(Long.valueOf(j2));
                                fi8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.H8;
                            Paint paint = di8.B;
                            this.F8 = Math.round((i3 * 7.0f) / 5.0f);
                            e3(a77Var);
                            z = false;
                        }
                        this.D8 = z;
                        if (this.hb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.C8 = z2;
                        if (!z2) {
                            i = hl.M(6.0f);
                        }
                        this.hb += this.F8 + i;
                        this.B8 = true;
                    }
                }
            }
        }
    }

    public final boolean W(defpackage.a77 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.W(a77):boolean");
    }

    public final void W0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.W0(android.graphics.Canvas):void");
    }

    public final float W1(int i) {
        ec2 ec2Var;
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((ec2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                mc2 mc2Var = this.vb;
                if (mc2Var.u2) {
                    float f2 = mc2Var.L1;
                    f += ((1.0f - f2) * mc2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (mc2Var.x0) {
                    f += mc2Var.k0;
                }
                return f + ec2Var.c + hl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void W3() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        xk8 xk8Var;
        xk8 xk8Var2;
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            wb2 wb2Var = this.cc;
            if (wb2Var != null && wb2Var.rewindCount != 0 && wb2Var.rewindByBackSeek) {
                a77Var.b0 = wb2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.Q5.S3()) {
                lc2 lc2Var = this.x2;
                if (lc2Var != null && (xk8Var2 = lc2Var.m) != null) {
                    xk8Var2.p(true);
                }
                lc2 lc2Var2 = this.x2;
                if (lc2Var2 != null && (xk8Var = lc2Var2.n) != null) {
                    xk8Var.p(true);
                }
            }
            byte b = this.M1;
            vb2 vb2Var = this.D4;
            double d4 = 0.0d;
            int i = 0;
            if (b == 4) {
                if (vb2Var != null) {
                    vb2Var.a();
                }
                if (this.x3 != null) {
                    if (!PhotoViewer.N0(this.Q5)) {
                        if (MediaController.z().w0 == this.Q5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                lm m = this.U0.m();
                if (m != null) {
                    a77 a77Var2 = this.Q5;
                    int i2 = m.d[4] / 1000;
                    a77Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = a77Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !a77Var2.l5() && a77.K4(this.Q5.k) && m.s()) {
                        this.fb.d0(this.Q5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.Q5.L0();
                }
                if (MediaController.z().H(this.Q5)) {
                    d3 -= this.Q5.b0 * d3;
                } else if (m != null) {
                    if (d3 != 0.0d) {
                        d3 -= m.o() / 1000;
                    }
                    if (this.fb != null && m.o() >= 3000) {
                        this.fb.r0();
                    }
                }
                if (this.M4 != d3) {
                    String h0 = hl.h0((int) d3, false, false);
                    this.C3 = (int) Math.ceil(xrb.C2.measureText(h0));
                    this.x3 = new StaticLayout(h0, xrb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.M4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Lb;
            p2a p2aVar = this.E4;
            if (z3) {
                if (this.C4) {
                    if (!p2aVar.f) {
                        p2aVar.f(true, this.Q5.b0);
                    }
                } else {
                    if (!vb2Var.e) {
                        vb2Var.g(this.Q5.b0);
                        vb2Var.q = this.Q5.g0;
                    }
                    vb2Var.a();
                }
                TLRPC.Document F0 = this.Q5.F0();
                if (F0 != null) {
                    for (int i3 = 0; i3 < F0.attributes.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = F0.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                            d2 = documentAttribute.duration;
                            break;
                        }
                    }
                }
                d2 = 0.0d;
                long j = this.Cc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.z().H(this.Q5)) {
                    d2 = Math.max(0.0d, d2 - this.Q5.i0);
                }
                if (this.M4 != d2) {
                    this.M4 = d2;
                    String h02 = hl.h0((int) d2, true, false);
                    this.N4 = (int) Math.ceil(xrb.T2.measureText(h02));
                    this.L4 = new StaticLayout(h02, xrb.T2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.Q5.b0;
                if (f != 0.0f) {
                    this.Xb = f;
                    if (f > 0.9f) {
                        this.Xb = 1.0f;
                    }
                }
                invalidate();
            } else if (this.N1 != null) {
                if (this.C4) {
                    if (!p2aVar.f) {
                        p2aVar.f(true, this.Q5.b0);
                    }
                    z = true;
                } else {
                    if (!vb2Var.e) {
                        vb2Var.g(this.Q5.b0);
                        vb2Var.q = this.Q5.g0;
                    }
                    vb2Var.i(this.Q5);
                    z = false;
                }
                byte b2 = this.M1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Cc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.z().H(this.Q5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.N1.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute2 = this.N1.attributes.get(i4);
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = documentAttribute2.duration;
                                break;
                            }
                            i4++;
                        }
                        d = d4;
                    } else {
                        d = this.Q5.i0;
                    }
                    if (this.M4 != d) {
                        this.M4 = d;
                        String h03 = hl.h0((int) d, true, false);
                        this.N4 = (int) Math.ceil(xrb.N2.measureText(h03));
                        this.L4 = new StaticLayout(h03, xrb.N2, this.N4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double L0 = this.Q5.L0();
                    if (MediaController.z().H(this.Q5)) {
                        i = this.Q5.i0;
                    }
                    double d5 = i;
                    if (this.M4 != d5) {
                        this.M4 = d5;
                        this.L4 = new StaticLayout(hl.l0(i, (int) L0), xrb.N2, (int) Math.ceil(xrb.N2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final void X0(Canvas canvas) {
        float f;
        fc2 fc2Var;
        Canvas canvas2;
        if (this.wc || this.xc) {
            s67 s67Var = this.M;
            if (s67Var == null || (s67Var.c == 0 && s67Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Kd.setColor(compactHeaderColor);
                Ld.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                if (this.J) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float M = hl.M(f);
                if (this.wc) {
                    fc2Var = this;
                    canvas2 = canvas;
                    fc2Var.Z0(canvas2, this.uc, compactLeft, M, compactHeaderColor);
                    M += hl.M(24.0f);
                } else {
                    fc2Var = this;
                    canvas2 = canvas;
                }
                if (fc2Var.xc) {
                    fc2Var.Z0(canvas2, fc2Var.vc, compactLeft, M, compactHeaderColor);
                }
            }
        }
    }

    public final float X1(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                int i2 = ((ec2) arrayList.get(i)).b;
                int i3 = this.hb;
                float f = i2 + i3;
                mc2 mc2Var = this.vb;
                if (mc2Var.u2) {
                    float f2 = mc2Var.L1;
                    f += ((1.0f - f2) * mc2Var.v2) + (i3 * f2);
                    if (this.Q5.m5()) {
                        f -= this.hb;
                    }
                }
                if (mc2Var.x0) {
                    f += mc2Var.k0;
                }
                return f - hl.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void X3() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.S0) {
            return;
        }
        boolean z4 = true;
        if ((!this.x6 && !this.w6 && !isPressed()) || (this.O1 && this.U0.B())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.P3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.n(z2, false);
        if (this.W3 != 0) {
            if (!z && !this.R3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.n(z3, true);
        }
        if (!z && !this.Q3) {
            z4 = false;
        }
        this.R0.n(z4, false);
    }

    public final boolean Y(MotionEvent motionEvent) {
        byte b;
        s67 s67Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!w2() || this.Q5.D == 16) && (((b = this.M1) != 5 && b != 1) || (s67Var = this.M) == null || (s67Var.l & 4) != 0)) {
            int i3 = this.Q5.D;
            if (i3 == 16) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (!z) {
                if ((b == 1 || i3 == 12 || b == 5 || b == 4 || b == 2 || i3 == 8) && !this.T1 && !this.U1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.J2;
                if (action == 0) {
                    a77 a77Var = this.Q5;
                    if (a77Var.D == 16) {
                        boolean I4 = a77Var.I4();
                        int i4 = this.S3;
                        if (x >= i4) {
                            if (xd6.a0) {
                                M = 0;
                            } else {
                                M = this.b7 - hl.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!I4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= hl.M(i + 30) + i5 && P1 >= this.T3 - hl.M(14.0f)) {
                                if (P1 <= hl.M(50.0f) + this.T3) {
                                    this.Z3 = true;
                                    this.L2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.S3;
                                        if (xd6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.b7 - hl.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!I4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = hl.M(i2) + i7;
                                        Drawable[] drawableArr2 = xrb.G4;
                                        int w = dp1.w(2, M3, drawableArr2[I4 ? 1 : 0]);
                                        int i8 = dp1.i(2, this.T3, drawableArr2[I4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - hl.M(20.0f), i8 - hl.M(20.0f), hl.M(20.0f) + w, hl.M(20.0f) + i8);
                                        drawableArr[0].setHotspot(x, P1);
                                        drawableArr[0].setState(this.N2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.S3 - hl.M(20.0f)) {
                        if (x <= hl.M(20.0f) + this.S3 && P1 >= this.T3 - hl.M(4.0f)) {
                            if (P1 <= hl.M(30.0f) + this.T3) {
                                this.Z3 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.Z3) {
                        if (this.Q5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.Z3 = false;
                        playSoundEffect(0);
                        this.fb.a2(this, this.S3, this.T3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.Q5.D == 16 && this.Z3 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, P1);
                }
            }
        }
        return false;
    }

    public final int Y1(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((ec2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public gta Y2() {
        return gta.e(this);
    }

    public final void Y3() {
        a77 a77Var;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        if (!this.Q5.N5()) {
            return;
        }
        l89 l89Var = this.O;
        if (!l89Var.p) {
            s67 s67Var = this.M;
            if (s67Var != null) {
                int i4 = s67Var.l;
                if ((i4 & 8) == 0 || (i4 & 1) == 0) {
                    return;
                }
            }
            a77 a77Var2 = this.Q5;
            int i5 = 0;
            if (a77Var2.D != 19 && !a77Var2.G2() && !this.Q5.M2()) {
                float f3 = 11.0f;
                if (this.Q5.O3()) {
                    l89Var.b = hl.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Lb) {
                    int M = hl.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.K) {
                        i3 = 6;
                    } else {
                        i3 = 0;
                    }
                    int M2 = hl.M(hl.V1(getVideoTranscriptionProgress(), 0, i3)) + M;
                    l89Var.b = M2;
                    l89Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * hl.M(9.0f)));
                } else {
                    int M3 = hl.M((this.C6 || !this.K) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    l89Var.b = M3;
                    if (this.C6) {
                        l89Var.b = M3 - hl.M(9.0f);
                    }
                }
            } else if (this.Q5.O3()) {
                l89Var.b = (getMeasuredWidth() - l89Var.o) - hl.M(16.0f);
            } else {
                l89Var.b = getCurrentBackgroundLeft();
            }
            if (v2()) {
                float compactLeft = getCompactLeft();
                if (u2()) {
                    f2 = this.Fd;
                } else if (this.L != null && this.M != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                l89Var.b = (int) (compactLeft - f2);
            }
            if (!this.Q5.O3() && this.M != null && !v2()) {
                float f4 = l89Var.b;
                if (b3()) {
                    i2 = 48;
                } else {
                    i2 = 0;
                }
                l89Var.b = (int) (f4 - (hl.M(64 - i2) * this.Z6));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - hl.M(10.0f)) - l89Var.m;
            l89Var.c = backgroundDrawableBottom;
            if (this.x7) {
                if (v2()) {
                    i5 = getCommentButtonHeight();
                } else {
                    if (this.Q5.D == 29 && f2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i5 = hl.M(f);
                }
            }
            int i6 = backgroundDrawableBottom - i5;
            l89Var.c = i6;
            if (this.c7 && (!this.F9 || !this.R1 || this.M1 != 3)) {
                l89Var.c = i6 - hl.M(16.0f);
            }
            if (this.Q5.D != 9 && !R2() && this.m3 != null && (((i = (a77Var = this.Q5).D) != 2 && i != 17 && (!a77Var.N3() || !this.F9 || this.O1)) || ((this.M != null && this.L != null) || this.Q5.D == 29))) {
                l89Var.c -= hl.M(14.0f);
            }
            l89Var.c += l89Var.k;
        }
    }

    public final boolean Z(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.Z(android.view.MotionEvent):boolean");
    }

    public final void Z0(Canvas canvas, ac2 ac2Var, float f, float f2, int i) {
        int i2;
        int intrinsicWidth;
        int intrinsicHeight;
        boolean z;
        int M = hl.M(16.0f);
        RectF rectF = ac2Var.d;
        ImageReceiver imageReceiver = ac2Var.b;
        boolean z2 = ac2Var.a;
        float f3 = M;
        rectF.set(f, f2, ac2Var.j + f, f2 + f3);
        canvas.save();
        float a = ac2Var.e.a(0.02f);
        RectF rectF2 = ac2Var.d;
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        int p1 = xrb.p1(0.15f, i);
        hf0 hf0Var = ac2Var.k;
        if (hf0Var == null) {
            ac2Var.l = p1;
            hf0 Y = xrb.Y(p1, 6, 6);
            ac2Var.k = Y;
            Y.setCallback(this);
        } else if (ac2Var.l != p1) {
            ac2Var.l = p1;
            xrb.F1(hf0Var, p1, true);
        }
        ac2Var.k.setBounds((int) (rectF2.left - hl.M(6.0f)), (int) (rectF2.top - hl.M(4.0f)), (int) (rectF2.right + hl.M(6.0f)), (int) (rectF2.bottom + hl.M(4.0f)));
        ac2Var.k.draw(canvas);
        if (!z2) {
            zb2 zb2Var = this.fb;
            if (zb2Var != null && zb2Var.k1(this, 0)) {
                z = true;
            } else {
                z = false;
            }
            a1(canvas, ac2Var, i, z);
        }
        if (this.Ac == null) {
            this.Ac = getContext().getResources().getDrawable(2131232340).mutate();
        }
        if (z2) {
            i2 = xrb.v0(xrb.Fd, this.dc);
        } else {
            i2 = i;
        }
        this.Ac.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN));
        int i3 = (int) (((M - intrinsicWidth) / 2.0f) + f);
        int i4 = (int) (((M - intrinsicHeight) / 2.0f) + f2);
        this.Ac.setBounds(i3, i4, this.Ac.getIntrinsicWidth() + i3, this.Ac.getIntrinsicHeight() + i4);
        canvas.save();
        if (!z2) {
            float f4 = f3 / 2.0f;
            canvas.scale(-1.0f, 1.0f, f + f4, f4 + f2);
        }
        this.Ac.draw(canvas);
        canvas.restore();
        float M2 = f + f3 + hl.M(6.0f);
        if (ac2Var.f != null) {
            Kd.setColor(i2);
            Y0(canvas, ac2Var.f, M2, f2);
            Kd.setColor(i);
            M2 += hl.M(4.0f) + N1(ac2Var.f);
        }
        if (ac2Var.i) {
            imageReceiver.i0(M2, f2, f3, f3);
            imageReceiver.setAlpha(1.0f);
            imageReceiver.h(canvas, null);
            M2 += hl.M(5.0f) + M;
        }
        StaticLayout staticLayout = ac2Var.g;
        if (staticLayout != null) {
            if (z2) {
                staticLayout.getPaint().setColor(fn2.k(xrb.p1(0.7f, i2), xrb.v0(xrb.ua, this.dc)));
            }
            Y0(canvas, ac2Var.g, M2, f2);
            if (z2) {
                ac2Var.g.getPaint().setColor(i);
            }
            M2 += hl.M(4.0f) + N1(ac2Var.g);
        }
        if (ac2Var.h != null) {
            canvas.save();
            canvas.translate(M2 - ac2Var.h.getLineLeft(0), ((M - ac2Var.h.getHeight()) / 2.0f) + f2);
            if (z2) {
                ac2Var.h.draw(canvas);
            } else {
                StaticLayout staticLayout2 = ac2Var.h;
                AtomicReference atomicReference = this.Bc;
                ArrayList arrayList = this.gc;
                hta.h(this, this.n0, i, -hl.M(2.0f), atomicReference, 0, staticLayout2, arrayList, canvas, false);
                hm.drawAnimatedEmojis(canvas, ac2Var.h, this.Oa, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, L1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final void Z2(a77 a77Var) {
        long j;
        TLRPC.User X1;
        String replace;
        String str;
        int i;
        long j2;
        int length;
        boolean z;
        long j3;
        int i2;
        int M;
        boolean z2;
        long j4;
        boolean z3;
        String S;
        Locale locale;
        String S2;
        int i3;
        long j5;
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.Message message;
        boolean z4;
        v67 v67Var;
        TLRPC.Chat M0;
        a77 primaryMessageObject = getPrimaryMessageObject();
        long Z0 = a77Var.Z0();
        boolean z5 = a77Var.r1;
        int i4 = this.a6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User X12 = ef7.s1(a77Var.K1).X1(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (X12 == null) {
                    replace = null;
                } else {
                    replace = jfc.r(X12);
                }
            } else {
                TLRPC.Message message2 = a77Var.k;
                if (message2.post_author != null) {
                    if (this.k6 && a77Var.Z0() == a77.B0(a77Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = a77Var.k.post_author.replace("\n", "");
                    }
                } else {
                    TLRPC.MessageFwdHeader messageFwdHeader = message2.fwd_from;
                    if (messageFwdHeader != null) {
                        String str2 = messageFwdHeader.post_author;
                        if (str2 != null) {
                            replace = str2.replace("\n", "");
                        } else if (messageFwdHeader.imported) {
                            int i5 = messageFwdHeader.date;
                            if (i5 == message2.date) {
                                replace = xd6.M0(2131748966, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", xd6.D0().B0().format(date), xd6.D0().o0().format(date));
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + xd6.M0(2131748966, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!a77Var.O3() && Z0 > 0 && a77Var.k.post && (X1 = ef7.s1(i4).X1(Long.valueOf(Z0))) != null) {
                        replace = wv2.m(0, X1.first_name, X1.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (a77.B0(a77Var.k) < j && (M0 = ef7.s1(i4).M0(Long.valueOf(-a77.B0(a77Var.k)))) != null && M0.signature_profiles && (a77Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.Q5.p3()) {
            ef7.s1(i4).X1(Long.valueOf(Z0));
        }
        boolean x2 = a77Var.x2();
        if (!a77Var.r1 && !a77Var.k.edit_hide) {
            if (this.M != null && (v67Var = this.L) != null && !v67Var.d.isEmpty()) {
                this.wb = false;
                x2 = ((a77) this.L.d.get(0)).x2();
                if (!((a77) this.L.d.get(0)).k.edit_hide) {
                    int size = this.L.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        a77 a77Var2 = (a77) this.L.d.get(i6);
                        if ((a77Var2.k.flags & 32768) != 0 || a77Var2.Y2()) {
                            this.wb = true;
                            break;
                        }
                    }
                }
            } else {
                if ((a77Var.k.flags & 32768) == 0 && !a77Var.Y2()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.wb = z4;
            }
        } else {
            this.wb = false;
        }
        a77 a77Var3 = this.Q5;
        boolean z6 = this.wb;
        v67 v67Var2 = this.L;
        if (v67Var2 != null) {
            ArrayList arrayList = v67Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                a77 a77Var4 = (a77) arrayList.get(i7);
                if (a77Var4 != null && (message = a77Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = a77Var.k.edit_date;
        }
        String N3 = N3(a77Var3, a77Var, z6, i);
        if (this.Q5.k.video_processing_pending) {
            N3 = xd6.a0(null, null, 2131745566, N3);
        }
        if (replace != null) {
            TLRPC.Message message3 = a77Var.k;
            if (message3.via_business_bot_id != j) {
                this.R9 = se4.p(N3, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.R9 = b00.i(" ", N3);
                } else {
                    this.R9 = b00.i(", ", N3);
                }
            }
        } else {
            this.R9 = N3;
        }
        TLRPC.MessageMedia n1 = a77.n1(this.Q5.k);
        if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null) {
            TLRPC.MessageMedia n12 = a77.n1(this.Q5.k);
            if ((n12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", h3b.J0(j5), "  ", this.R9);
            this.R9 = concat;
            this.R9 = h3b.R0(concat, 0.55f, hl.M(-0.33f), 1.05f);
        }
        if (a77.B0(this.Q5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            CharSequence concat2 = TextUtils.concat("⭐️", hl.p0((int) j2, 0), "  ", this.R9);
            this.R9 = concat2;
            this.R9 = h3b.X0(false, concat2, 0.8f, null, hl.M(-0.33f), 0.94f);
        }
        TLRPC.Message message4 = this.Q5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.R9 = TextUtils.concat(xd6.M0(2131748240, null), ", ", this.R9);
            } else if (i3 == 15724800) {
                this.R9 = TextUtils.concat(xd6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 7862400) {
                this.R9 = TextUtils.concat(xd6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.R9);
            } else if (i3 == 2592000) {
                this.R9 = TextUtils.concat(xd6.M0(2131748256, null), ", ", this.R9);
            } else if (i3 == 1209600) {
                this.R9 = TextUtils.concat(xd6.M0(2131748272, null), ", ", this.R9);
            } else if (i3 == 604800) {
                this.R9 = TextUtils.concat(xd6.M0(2131748241, null), ", ", this.R9);
            } else if (i3 == 86400) {
                this.R9 = TextUtils.concat(xd6.M0(2131748271, null), ", ", this.R9);
            } else {
                this.R9 = TextUtils.concat(xd6.a0(null, null, 2131748242, Integer.valueOf(i3)), ", ", this.R9);
            }
        }
        TextPaint textPaint = xrb.T2;
        CharSequence charSequence2 = this.R9;
        if (charSequence2 == null) {
            length = 0;
        } else {
            length = charSequence2.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence2, 0, length));
        this.N9 = ceil;
        this.O9 = ceil;
        a77 a77Var5 = this.Q5;
        if ((a77Var5.r1 && a77Var5.k.date == 2147483646) || a77Var5.w1) {
            this.N9 = ceil - hl.M(8.0f);
        }
        zb2 zb2Var = this.fb;
        if (zb2Var != null && zb2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = a77Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.sa = xd6.S(null, Math.max(1, message5.views));
            this.ra = (int) Math.ceil(xrb.T2.measureText(S2));
            this.N9 = (int) (this.ra + (((xrb.T2.getTextSize() - hl.M(2.0f)) * xrb.M3.getIntrinsicWidth()) / xrb.M3.getIntrinsicHeight()) + hl.M(10.0f) + this.N9);
        }
        if (a77Var.D == 20) {
            xd6 D0 = xd6.D0();
            TLRPC.MessageMedia messageMedia = a77Var.k.media;
            String a0 = xd6.a0(null, null, 2131747130, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ma = a0;
            this.la = (int) Math.ceil(xrb.v2.measureText(a0));
        }
        if (this.f6 && this.k6 && ((!this.o6 || this.m6) && x2)) {
            this.va = xd6.S(null, getRepliesCount());
            this.ua = (int) Math.ceil(xrb.T2.measureText(S));
            this.N9 = (int) (this.ua + (((xrb.T2.getTextSize() - hl.M(2.0f)) * xrb.Q3.getIntrinsicWidth()) / xrb.Q3.getIntrinsicHeight()) + hl.M(10.0f) + this.N9);
        } else {
            this.va = null;
        }
        if (this.q6) {
            this.N9 = jl9.v(3.0f, xrb.U3.getIntrinsicWidth(), this.N9);
        }
        if (a77Var.r1) {
            if (a77Var.m4()) {
                this.N9 = hl.M(18.0f) + this.N9;
            } else if (a77Var.n4() && a77Var.k.peer_id.channel_id != j && !a77Var.z4()) {
                this.N9 = hl.M(18.0f) + this.N9;
            }
        }
        if (this.Q5.N5()) {
            this.O.getClass();
        }
        TLRPC.TL_availableEffect effect = getEffect();
        long j6 = this.j0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.m0 == null) {
                zb2 zb2Var2 = this.fb;
                if (zb2Var2 != null && zb2Var2.h()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.m0 = new ul(hl.M(14.0f), 23, this, z3);
            }
            if (this.k0 == this.Q5.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.m0.g(bw3.g(effect.emoticon), z2);
                } else if ((effect.flags & 1) != 0) {
                    this.m0.j(effect.static_icon_id, z2);
                }
            } else {
                this.m0.g(null, z2);
            }
            if (effect != null) {
                j4 = effect.id;
            } else {
                j4 = j;
            }
            this.j0 = j4;
            this.k0 = this.Q5.e1();
        }
        if (this.j0 != j && !this.Q5.w1) {
            this.N9 = hl.M(18.0f) + this.N9;
        }
        if (replace != null) {
            int i8 = this.V6;
            if (i8 == 0) {
                i8 = hl.M(1000.0f);
                this.V6 = i8;
            }
            int i9 = i8 - this.N9;
            if (a77Var.O3()) {
                if (a77Var.D == 5) {
                    M = hl.M(20.0f);
                } else {
                    M = hl.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = bw3.m(replace, xrb.T2.getFontMetricsInt(), false, null, 0);
            int ceil2 = (int) Math.ceil(xrb.T2.measureText(m, 0, m.length()));
            this.Q9 = Math.min(ceil2, i9);
            if (ceil2 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, xrb.T2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil2;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (a77Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.R9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.R9);
            }
            this.R9 = spannableStringBuilder;
            this.O9 += i2;
            this.N9 += i2;
            return;
        }
        this.Q9 = 0;
    }

    public final void Z3(a77 a77Var) {
        String str;
        CharSequence concat;
        int i;
        if (a77Var != null && a77Var.l5()) {
            int i2 = 0;
            if (!a77Var.k4()) {
                concat = null;
            } else {
                TLRPC.Message message = a77Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (a77Var.Y2 == null) {
                        a77Var.Y2 = new SpannableString("v");
                        gn2 gn2Var = new gn2(2131231986, 0);
                        gn2Var.r = -hl.M(3.0f);
                        gn2Var.F = hl.M(13.0f);
                        SpannableString spannableString = a77Var.Y2;
                        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(a77Var.Y2, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(a77Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = dp1.n(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (a77Var.Z2 == null) {
                        a77Var.Z2 = new SpannableString("p");
                        gn2 gn2Var2 = new gn2(2131232568, 0);
                        gn2Var2.r = hl.M(1.0f);
                        gn2Var2.F = hl.M(13.0f);
                        SpannableString spannableString2 = a77Var.Z2;
                        spannableString2.setSpan(gn2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(a77Var.Z2, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(xrb.C2.measureText((String) charSequence));
                    this.C3 = ceil;
                    this.x3 = new StaticLayout(TextUtils.ellipsize(charSequence, xrb.C2, ceil, TextUtils.TruncateAt.END), xrb.C2, this.C3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = xrb.D2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.x3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.x3.getLineWidth(0);
                    }
                    this.C3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final boolean a() {
        v67 v67Var = this.L;
        if ((v67Var == null || !v67Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        nh8 J1;
        zb2 zb2Var = this.fb;
        if (zb2Var == null) {
            J1 = null;
        } else {
            J1 = zb2Var.J1();
        }
        nh8 nh8Var = J1;
        int i = 0;
        if (this.Q5 != null) {
            nl nlVar = this.U0;
            if (nlVar.E() && nh8Var != null && !this.Q5.s4() && !this.Q5.G2() && ((!a77.K4(this.Q5.k) || this.H5) && !this.Lb && !this.Q5.J2() && ((!this.Q5.U2() || a77.t3(this.Q5.k)) && !this.Q5.l5()))) {
                a77 a77Var = this.Q5;
                gta gtaVar = this.da;
                if (gtaVar != null) {
                    Integer num = (Integer) gtaVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return nh8Var.b(motionEvent, this, nlVar, a77Var, i);
            }
        }
        return false;
    }

    public final void a1(Canvas canvas, ac2 ac2Var, int i, boolean z) {
        dd6 dd6Var;
        dd6 dd6Var2;
        dd6 dd6Var3;
        if (!z) {
            if (ac2Var.n && (dd6Var3 = ac2Var.m) != null) {
                dd6Var3.a();
            }
        } else if (!ac2Var.n && (dd6Var = ac2Var.m) != null) {
            dd6Var.c = -1L;
            dd6Var.b = -1L;
        }
        ac2Var.n = z;
        float[] fArr = ac2Var.o;
        RectF rectF = ac2Var.d;
        if (!z && ((dd6Var2 = ac2Var.m) == null || !dd6Var2.d())) {
            dd6 dd6Var4 = ac2Var.m;
            if (dd6Var4 != null) {
                dd6Var4.b = -1L;
                return;
            }
            return;
        }
        dd6 dd6Var5 = ac2Var.m;
        if (dd6Var5 == null) {
            dd6Var5 = new dd6();
            ac2Var.m = dd6Var5;
            dd6Var5.D = true;
            dd6Var5.t = 3.5f;
            dd6Var5.u = 0.5f;
        }
        dd6Var5.g(xrb.p1(0.1f, i), xrb.p1(0.3f, i), xrb.p1(0.3f, i), xrb.p1(1.25f, i));
        Arrays.fill(fArr, hl.M(6.0f));
        RectF rectF2 = hl.P;
        rectF2.set(rectF.left - hl.M(6.0f), rectF.top - hl.M(4.0f), rectF.right + hl.M(6.0f), rectF.bottom + hl.M(4.0f));
        ac2Var.m.e(rectF2);
        ac2Var.m.i(fArr);
        ac2Var.m.x.setStrokeWidth(hl.M(1.0f));
        ac2Var.m.draw(canvas);
        invalidate();
    }

    public final int a2(int i) {
        return xrb.v0(i, this.dc);
    }

    public final float a3() {
        mc2 mc2Var = this.vb;
        boolean z = mc2Var.G1;
        boolean z2 = this.w1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return hl.S1(f2, f, mc2Var.L1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void a4() {
        int i;
        int i2;
        int i3;
        float f;
        int i4;
        int i5;
        byte b;
        int i6;
        int i7;
        int i8;
        int i9;
        if (this.R1) {
            i = 10;
        } else {
            i = 0;
        }
        int i10 = -hl.M(i + 92);
        mc2 mc2Var = this.vb;
        boolean z = mc2Var.x0;
        vb2 vb2Var = this.D4;
        p2a p2aVar = this.E4;
        float f2 = 10.0f;
        if (z && ((b = this.M1) == 3 || b == 7)) {
            int i11 = this.b7;
            float f3 = i11;
            int i12 = (int) ((f3 - mc2Var.l0) + mc2Var.m0);
            int i13 = (int) ((f3 - mc2Var.h0) + mc2Var.i0);
            if (this.Lb && !this.I6) {
                i13 = (int) ((getVideoTranscriptionProgress() * hl.M(8.0f)) + i13);
                i12 += hl.M(8.0f);
            }
            if (mc2Var.l0 == 0.0f && mc2Var.m0 == 0.0f) {
                i12 = i13;
            }
            if (p2aVar != null) {
                if (mc2Var.o1) {
                    int M = (i13 + i10) - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - hl.M(f2);
                    int M3 = hl.M(30.0f);
                    int i14 = i11 + i10;
                    if (!this.I4) {
                        i8 = -hl.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i15 = i14 + i8;
                    int i16 = i12 + i10;
                    if (this.I4) {
                        i9 = -hl.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    p2aVar.g(M2, M3, i15, i16 + i9);
                } else {
                    int M4 = (i13 + i10) - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.R1) {
                        f2 = 0.0f;
                    }
                    p2aVar.g(M4 - hl.M(f2), hl.M(30.0f), (i11 + i10) - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress())), (i12 + i10) - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (vb2Var != null) {
                int useTranscribeButtonProgress = i13 - ((int) (getUseTranscribeButtonProgress() * hl.M(34.0f)));
                if (this.M1 == 5) {
                    i6 = 65;
                } else {
                    i6 = 72;
                }
                if (this.R1) {
                    i7 = 20;
                } else {
                    i7 = 0;
                }
                vb2Var.h(useTranscribeButtonProgress - hl.M(i6 + i7), hl.M(30.0f));
                return;
            }
            return;
        }
        if (p2aVar != null) {
            boolean z2 = mc2Var.o1;
            int i17 = this.b7 + i10;
            if (z2) {
                int M5 = i17 - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.R1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - hl.M(f);
                int M7 = hl.M(30.0f);
                int i18 = this.b7 + i10;
                if (!this.I4) {
                    i4 = -hl.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i19 = i18 + i4;
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M8 = i19 - hl.M(f2);
                int i20 = this.b7 + i10;
                if (this.I4) {
                    i5 = -hl.M(34.0f);
                } else {
                    i5 = 0;
                }
                p2aVar.g(M6, M7, M8, i20 + i5);
            } else {
                int M9 = i17 - ((int) (hl.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.R1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - hl.M(f2);
                p2aVar.g(M10, hl.M(30.0f), M10, M10);
            }
        }
        if (vb2Var != null) {
            int useTranscribeButtonProgress2 = this.b7 - ((int) (getUseTranscribeButtonProgress() * hl.M(34.0f)));
            if (this.M1 == 5) {
                i2 = 65;
            } else {
                i2 = 72;
            }
            if (this.R1) {
                i3 = 20;
            } else {
                i3 = 0;
            }
            vb2Var.h(useTranscribeButtonProgress2 - hl.M(i2 + i3), hl.M(30.0f));
        }
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.La = z;
        if (z) {
            this.Ma = z2;
        } else {
            this.Ma = false;
        }
    }

    public final void b0() {
        xk8 xk8Var;
        xk8 xk8Var2;
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.S3()) {
            lc2 lc2Var = this.x2;
            if (lc2Var != null && (xk8Var2 = lc2Var.n) != null) {
                xk8Var2.c();
            }
            lc2 lc2Var2 = this.x2;
            if (lc2Var2 != null && (xk8Var = lc2Var2.m) != null) {
                xk8Var.c();
            }
        }
    }

    public final void b1(Canvas canvas, float f) {
        y67 y67Var;
        l89 l89Var;
        Paint paint;
        ac2 ac2Var;
        ac2 ac2Var2;
        if (v2() && this.Q5 != null && f > 0.0f) {
            if (this.Dd == null) {
                this.Dd = new Paint(1);
            }
            float compactLeft = getCompactLeft();
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                compactLeft = Math.max(compactLeft, this.o0 + this.Q5.v2);
            }
            if (this.m3 != null) {
                compactLeft = Math.max(compactLeft, this.s3 + y67Var.c);
            }
            if (this.O1) {
                nl nlVar = this.U0;
                if (nlVar.R0) {
                    compactLeft = Math.max(compactLeft, nlVar.w());
                }
            }
            if (this.w9 && this.h9 != null) {
                compactLeft = Math.max(compactLeft, getCompactLeft() + this.r9);
            }
            if (this.wc && (ac2Var2 = this.uc) != null) {
                compactLeft = Math.max(compactLeft, ac2Var2.d.right);
            }
            if (this.xc && (ac2Var = this.vc) != null) {
                compactLeft = Math.max(compactLeft, ac2Var.d.right);
            }
            if (!this.O.p) {
                compactLeft = Math.max(compactLeft, l89Var.b + l89Var.o);
            }
            if (this.Q5.D != 0 && !this.O1) {
                compactLeft = Math.max(compactLeft, getBackgroundDrawableRight() - hl.M(10.0f));
            }
            if (this.M9 != null) {
                compactLeft = Math.max(compactLeft, this.P9 + this.N9);
            }
            float M = hl.M(8.0f);
            RectF rectF = hl.P;
            rectF.set(M, hl.M(2.0f) + getPaddingTop(), Math.min(compactLeft + M, getMeasuredWidth() - M), getMeasuredHeight() - hl.M(2.0f));
            this.Dd.setColor(xrb.v0(xrb.ua, this.dc));
            this.Dd.setAlpha((int) (paint.getAlpha() * f));
            float M2 = hl.M(qia.U0);
            canvas.drawRoundRect(rectF, M2, M2, this.Dd);
        }
    }

    public final Drawable b2(String str) {
        Drawable drawable;
        trb trbVar = this.dc;
        if (trbVar != null) {
            drawable = trbVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return xrb.P0(str);
    }

    public final boolean b3() {
        a77 a77Var;
        if (!v2()) {
            if (!this.f6 || this.i6 || ((this.H6 && !this.l6) || (a77Var = this.Q5) == null || a77Var.O3() || !this.Q5.j5())) {
                a77 a77Var2 = this.Q5;
                if (a77Var2 == null || a77.B0(a77Var2.k) != 489000) {
                    a77 a77Var3 = this.Q5;
                    if (a77Var3 != null) {
                        if (a77Var3.l2 || a77Var3.k.guestchat_via_from != null) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void b4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().l2() != null && getDelegate().l2().y(this.Q5)) {
            zpb l2 = getDelegate().l2();
            int i3 = 0;
            if (l2.q0) {
                c = 2;
            } else if (l2.s0) {
                c = 3;
            } else if (l2.u0) {
                c = 4;
            } else if (f2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.T1) {
                    i2 = this.p0 - hl.M(10.0f);
                } else {
                    boolean z = this.U1;
                    int i4 = this.p0;
                    if (z) {
                        M2 = hl.M(1.0f);
                    } else {
                        M2 = hl.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().l2().b0(hl.M(10.0f) + i2 + this.a2, this.Y1);
            } else if (c == 1) {
                S3();
                getDelegate().l2().b0((int) this.s3, (int) this.t3);
            } else if (c == 3) {
                v67 v67Var = this.L;
                if (v67Var != null && !v67Var.i) {
                    i = (int) this.s3;
                } else {
                    float f = 12.0f;
                    if (this.Q5.O3()) {
                        i = getExtraTextX() + hl.M(12.0f) + this.N6;
                        if (this.Q5.D == 19) {
                            i -= Math.max(0, (hl.M(14.0f) + (Math.max(this.X7, this.Z7) + i)) - hl.q.x);
                        }
                    } else {
                        boolean z2 = this.C6;
                        int i5 = this.N6;
                        if (z2) {
                            M = hl.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.K) {
                                f = 18.0f;
                            }
                            M = hl.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.vb.h0)) - hl.M(1.33f);
                int i6 = this.r0;
                S3();
                zpb l22 = getDelegate().l2();
                int M4 = hl.M(10.0f) + M3;
                hc2 hc2Var = this.s0;
                if (hc2Var != null) {
                    i3 = hc2Var.o;
                }
                l22.b0(M4 - i3, hl.M(22.0f) + i6);
            } else {
                getDelegate().l2().b0(this.o0, this.u0);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        zb2 zb2Var = this.fb;
        if (zb2Var != null) {
            zb2Var.V0(this, reactionCount, z, f, f2);
        }
    }

    public final void c0(boolean z) {
        a77 a77Var;
        boolean z2;
        a77 a77Var2;
        byte[] bArr;
        lc2 lc2Var = this.x2;
        if (lc2Var != null && lc2Var.k != null && (a77Var = this.Q5) != null && a77Var.S3()) {
            TLRPC.MessageMedia m1 = a77.m1(this.Q5);
            boolean z3 = false;
            if (m1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) m1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            ll8 ll8Var = this.x2.k;
            if (z2) {
                kba B = kba.B(this.a6);
                if (this.Q5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + a77Var2.D1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fm0 fm0Var = ll8Var.f;
            if (fm0Var.f != z3) {
                fm0Var.a(z3, z);
            }
        }
    }

    public final void c1(android.graphics.Canvas r46, boolean r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.c1(android.graphics.Canvas, boolean):void");
    }

    public Paint c2(String str) {
        Paint paint;
        trb trbVar = this.dc;
        if (trbVar != null) {
            paint = trbVar.d(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return xrb.T0(str);
    }

    public final l86 c3() {
        l86 l86Var;
        ArrayList arrayList = this.w4;
        if (!arrayList.isEmpty()) {
            l86Var = (l86) arrayList.get(0);
            arrayList.remove(0);
        } else {
            l86Var = new l86(true);
        }
        l86Var.reset();
        this.x4.add(l86Var);
        return l86Var;
    }

    public final void c4(int i, int i2) {
        ArrayList arrayList;
        y67 y67Var = this.m3;
        mc2 mc2Var = this.vb;
        if (y67Var != null && (arrayList = y67Var.e) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                x67 x67Var = (x67) obj;
                ArrayList arrayList2 = x67Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((hta) obj2).j((i - x67Var.r(this.m3.e, mc2Var)) - this.s3, getWidth(), (i2 - x67Var.r(this.m3.e, mc2Var)) - this.t3);
                }
            }
        }
        StaticLayout staticLayout = this.R7;
        if (staticLayout != null) {
            float height = (-this.V7) - staticLayout.getHeight();
            ArrayList arrayList3 = this.gc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((hta) obj3).j(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList4 = getMessageObject().B2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                x67 x67Var2 = (x67) obj4;
                ArrayList arrayList5 = x67Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((hta) obj5).j((i - x67Var2.r(getMessageObject().B2, mc2Var)) - this.u0, getWidth(), (i2 - x67Var2.r(getMessageObject().B2, mc2Var)) - this.u0);
                }
            }
        }
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        oj1 oj1Var = this.w;
        if (oj1Var != null) {
            oj1Var.b();
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        ac2 ac2Var;
        ac2 ac2Var2;
        ac2 ac2Var3;
        ac2 ac2Var4;
        zb2 zb2Var;
        int i;
        fc2 fc2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.wc && !this.xc) {
            if (this.Q7 != null && (zb2Var = this.fb) != null && zb2Var.c0()) {
                float x = motionEvent.getX();
                float P1 = P1(motionEvent);
                boolean O5 = this.Q5.O5();
                int i2 = this.U7;
                if (O5) {
                    i = Math.max(this.X7, this.Z7) + i2;
                } else {
                    i = this.O6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.U7 && x <= i) {
                        float f = this.V7;
                        if (P1 >= f && P1 <= f + this.W7) {
                            this.e8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.i8 = x;
                            this.j8 = getY() + P1;
                            hf0 hf0Var = this.Xa;
                            if (hf0Var != null) {
                                hf0Var.setHotspot(x, P1);
                                this.f8 = false;
                                this.g8 = true;
                                postDelayed(new qb2(this, (byte) 3), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            w41 w41Var = this.Sa;
                            if (w41Var != null) {
                                w41Var.c(true);
                                this.Va = x;
                                this.Wa = P1;
                            }
                            v();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.e8) {
                            o();
                            this.e8 = false;
                            hf0 hf0Var2 = this.Xa;
                            if (hf0Var2 != null) {
                                if (!this.f8) {
                                    hf0Var2.setState(new int[]{16842919, 16842910});
                                    post(new qb2(this, (byte) 4));
                                } else {
                                    hf0Var2.setState(new int[0]);
                                }
                                this.f8 = false;
                                this.g8 = false;
                                invalidate();
                            }
                            w41 w41Var2 = this.Sa;
                            if (w41Var2 != null) {
                                w41Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Ka;
                            zb2 zb2Var2 = this.fb;
                            if (z) {
                                if (zb2Var2 != null) {
                                    TLRPC.Chat chat = this.Ha;
                                    if (chat != null) {
                                        zb2Var2.T1(this, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                                        fc2Var = this;
                                    } else {
                                        fc2Var = this;
                                        TLRPC.User user = fc2Var.Fa;
                                        if (user != null) {
                                            zb2Var2.W(fc2Var, user, fc2Var.h1, fc2Var.i1);
                                        } else if (fc2Var.Ia != null) {
                                            zb2Var2.N0(fc2Var);
                                        }
                                    }
                                }
                            } else {
                                fc2Var = this;
                                if (zb2Var2 != null && (fc2Var.Q5.B2() || fc2Var.Q5.e4() || fc2Var.M7 || ((message = fc2Var.Q5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    fc2Var.fb.H(fc2Var, fc2Var.Q5.N1(), x, P1, false);
                                }
                            }
                        }
                    } else {
                        fc2Var = this;
                        if (motionEvent.getAction() == 3) {
                            fc2Var.e8 = false;
                            fc2Var.f8 = false;
                            hf0 hf0Var3 = fc2Var.Xa;
                            if (hf0Var3 != null) {
                                hf0Var3.setState(new int[0]);
                            }
                            fc2Var.invalidate();
                            w41 w41Var3 = fc2Var.Sa;
                            if (w41Var3 != null) {
                                w41Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= fc2Var.U7 && x <= i) {
                                float f2 = fc2Var.V7;
                                if (P1 >= f2 && P1 <= f2 + fc2Var.W7) {
                                    if (fc2Var.Xa != null && fc2Var.g8) {
                                        if (Math.sqrt(Math.pow((fc2Var.getY() + P1) - fc2Var.j8, 2.0d) + Math.pow(x - fc2Var.i8, 2.0d)) > 0.75d) {
                                            fc2Var.g8 = false;
                                        }
                                    }
                                }
                            }
                            fc2Var.e8 = false;
                            fc2Var.f8 = false;
                            fc2Var.g8 = false;
                            hf0 hf0Var4 = fc2Var.Xa;
                            if (hf0Var4 != null) {
                                hf0Var4.setState(new int[0]);
                            }
                            fc2Var.invalidate();
                            w41 w41Var4 = fc2Var.Sa;
                            if (w41Var4 != null) {
                                w41Var4.c(false);
                            }
                        }
                    }
                    return fc2Var.e8;
                }
                fc2Var = this;
                return fc2Var.e8;
            }
        } else {
            float x2 = motionEvent.getX();
            float P12 = P1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.fb != null) {
                    if (this.wc && (ac2Var4 = this.uc) != null && F2(ac2Var4, x2, P12)) {
                        ac2Var2 = this.uc;
                    } else if (this.xc && (ac2Var3 = this.vc) != null && F2(ac2Var3, x2, P12)) {
                        ac2Var2 = this.vc;
                    } else {
                        ac2Var2 = null;
                    }
                    if (ac2Var2 != null && (ac2Var2.a || this.fb.c0())) {
                        this.zc = ac2Var2;
                        ac2Var2.e.c(true);
                        hf0 hf0Var5 = ac2Var2.k;
                        if (hf0Var5 != null) {
                            hf0Var5.setHotspot(x2, P12);
                            ac2Var2.k.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        v();
                        return true;
                    }
                }
            } else if (action == 1) {
                ac2 ac2Var5 = this.zc;
                if (ac2Var5 != null) {
                    o();
                    g3();
                    playSoundEffect(0);
                    if (ac2Var5.a) {
                        TLRPC.Chat chat2 = this.Ha;
                        if (chat2 != null) {
                            this.fb.T1(this, chat2, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Fa;
                        zb2 zb2Var3 = this.fb;
                        if (user2 != null) {
                            zb2Var3.W(this, user2, this.h1, this.i1);
                            return true;
                        }
                        zb2Var3.N0(this);
                        return true;
                    }
                    this.fb.H(this, this.Q5.N1(), x2, P12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    g3();
                } else if (action == 2 && (ac2Var = this.zc) != null && !F2(ac2Var, x2, P12)) {
                    o();
                    g3();
                }
                if (this.zc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.d1(android.graphics.Canvas):void");
    }

    public final float d2(float f) {
        float f2;
        float f3;
        if (y2() && this.M9 != null) {
            return getCompactNameTimeY();
        }
        if (I3() && this.M1 != 7) {
            return ((getPhotoBottom() + this.w0) - hl.M(7.3f)) - this.M9.getHeight();
        }
        int i = this.e7;
        if (!this.G && !this.F) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - hl.M(f2)) - this.M9.getHeight()) + f;
        boolean z = this.Lb;
        mc2 mc2Var = this.vb;
        if (z && !v2()) {
            if (this.K) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.O.i(mc2Var.L1) + hl.M(f3));
        }
        v67 v67Var = this.L;
        if (v67Var != null) {
            u67 u67Var = v67Var.m;
            float f4 = M + u67Var.h;
            if (u67Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (mc2Var.j0 - mc2Var.k0) + M;
    }

    public final a67 d3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        a67 a67Var = (a67) b2(str);
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.O3() && R2()) {
            int i4 = 0;
            if (!"drawableMsgOutSelected".equals(str) && !"drawableMsgOutMediaSelected".equals(str)) {
                r1 = 0;
            } else {
                r1 = 1;
            }
            if (!"drawableMsgOutMedia".equals(str) && !"drawableMsgOutMediaSelected".equals(str)) {
                i = 0;
            } else {
                i = 1;
            }
            trb trbVar = this.dc;
            int i5 = r5d.c[0];
            if (trbVar != null) {
                i2 = trbVar.j(i5);
            } else {
                i2 = xrb.lm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (trbVar != null) {
                    o = trbVar.a();
                } else {
                    o = xrb.I.o();
                }
                int b = r5d.b(trbVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int v = xrb.v(i3, b);
                if (r1 != 0) {
                    v = xrb.v(v, xrb.v0(xrb.Sc, trbVar));
                }
                valueOf = Integer.valueOf(v);
            }
            if (valueOf != null) {
                a67[] a67VarArr = this.qc;
                if (a67VarArr == null) {
                    a67VarArr = new a67[4];
                    this.qc = a67VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (a67VarArr[i6] == null) {
                    a67VarArr[i6] = new a67(i, true, r1, this.dc);
                }
                a67 a67Var2 = this.qc[i6];
                a67Var2.w = valueOf;
                return a67Var2;
            }
        }
        return a67Var;
    }

    public void d4() {
        int i;
        a77 a77Var = this.Q5;
        if (a77Var == null) {
            return;
        }
        float f = this.wd + this.xd;
        if (!a77Var.O3() || this.Q5.D2) {
            f += this.r1;
        }
        if (v2()) {
            f += getCompactSideMenuShift();
        } else if (this.X6 && !this.Q5.O3() && this.M != null) {
            if (b3()) {
                i = 48;
            } else {
                i = 0;
            }
            f += hl.M(71 - i) * this.Z6;
        }
        setTranslationX(f);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a77 a77Var;
        if (i == lq7.m1) {
            setSpoilersSuppressed(false);
        } else if (i == lq7.l1) {
            setSpoilersSuppressed(true);
        } else if (i == lq7.E0) {
            TLRPC.User user = this.wa;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.Q5);
            }
        } else if (i == lq7.l4) {
            invalidate();
        } else if (i == lq7.X2 && (a77Var = this.Q5) != null) {
            TLRPC.MessageMedia messageMedia = a77Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                z3(a77Var, this.L, this.G, this.F, this.H, false);
            }
        }
    }

    @Override
    public final void e(RectF rectF) {
        RectF rectF2 = this.zd;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean e0(MotionEvent motionEvent) {
        a77 a77Var = this.Q5;
        if (a77Var == null || a77Var.y2 == null || a77Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
        motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
        wo9 wo9Var = this.Q5.y2;
        zb2 zb2Var = this.fb;
        wo9Var.E = this;
        wo9Var.F = zb2Var;
        boolean L = wo9Var.L(motionEvent);
        motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        return L;
    }

    public final void e1(Canvas canvas, float f) {
        if (!this.Q5.q4() && !this.Q5.F4() && !this.R1 && !this.T1 && !this.U1) {
            return;
        }
        G1().a(canvas, f);
    }

    public final int e2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.Q4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((ec2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void e3(a77 a77Var) {
        final int i = this.a6;
        ma2 ma2Var = new ma2(this, a77Var, (byte) 5);
        hp3 hp3Var = fi8.a;
        TLRPC.Document F0 = a77Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!ef7.s1(i).l4.E0.f && fi8.b.get(Long.valueOf(j)) == null && !fi8.c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = fi8.d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    arrayList.add(ma2Var);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(ma2Var);
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = a77Var.k;
                final String language = xd6.D0().y.getLanguage();
                final float f = hl.p;
                hp3 hp3Var2 = fi8.a;
                if (hp3Var2 == null) {
                    hp3Var2 = new hp3("pkpass", true);
                    fi8.a = hp3Var2;
                }
                hp3Var2.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ei8.run():void");
                    }
                });
            }
        }
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.e4():void");
    }

    @Override
    public final void f(Canvas canvas, float f) {
        if (this.zd == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.Ad.rewind();
        this.Ad.addRoundRect(this.zd, hl.M(8.0f), hl.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.Ad);
        if (L0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            M0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final boolean f0(int i, MotionEvent motionEvent) {
        int i2;
        hta htaVar;
        int i3;
        int i4;
        y67 y67Var;
        y67 y67Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        v67 v67Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.Q5.z2() && (v67Var = this.L) != null && !v67Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof fc2) {
                        fc2 fc2Var = (fc2) childAt;
                        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
                        s67 currentPosition = fc2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && fc2Var != this) {
                                motionEvent.offsetLocation(getLeft() - fc2Var.getLeft(), getTop() - fc2Var.getTop());
                                boolean f0 = fc2Var.f0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - fc2Var.getLeft()), -(getTop() - fc2Var.getTop()));
                                return f0;
                            }
                        }
                    }
                }
            }
            if (!this.P5) {
                int x = (int) motionEvent.getX();
                int P1 = (int) P1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                mc2 mc2Var = this.vb;
                if (actionMasked == 0) {
                    int i11 = this.o0;
                    if (x >= i11 && P1 >= (i7 = this.u0)) {
                        a77 a77Var = this.Q5;
                        if (x <= i11 + a77Var.v2 && P1 <= a77Var.V5(mc2Var) + i7) {
                            ArrayList arrayList = this.Q5.B2;
                            for (int i12 = 0; i12 < arrayList.size() && ((x67) arrayList.get(i12)).r(this.Q5.B2, mc2Var) <= P1; i12++) {
                                x67 x67Var = (x67) arrayList.get(i12);
                                if (x67Var.n()) {
                                    i8 = (int) this.Q5.x2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = x67Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    hta htaVar2 = (hta) obj;
                                    boolean z2 = z;
                                    if (htaVar2.getBounds().contains((x - this.o0) + i8, (int) ((P1 - this.u0) - x67Var.r(this.Q5.B2, mc2Var)))) {
                                        this.O5 = htaVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.m3 != null) {
                        float f = x;
                        float f2 = this.s3;
                        if (f >= f2) {
                            float f3 = P1;
                            float f4 = this.t3;
                            if (f3 >= f4 && f <= f2 + y67Var.c && f3 <= f4 + y67Var.c(mc2Var)) {
                                ArrayList arrayList3 = this.m3.e;
                                for (int i14 = 0; i14 < arrayList3.size() && ((x67) arrayList3.get(i14)).r(this.m3.e, mc2Var) <= f3; i14++) {
                                    x67 x67Var2 = (x67) arrayList3.get(i14);
                                    if (x67Var2.n()) {
                                        i6 = (int) this.m3.d;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = x67Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        hta htaVar3 = (hta) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (htaVar3.getBounds().contains((int) ((f - this.s3) + i6), (int) ((f3 - this.t3) - x67Var2.r(this.m3.e, mc2Var)))) {
                                            this.O5 = htaVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.q3 != null) {
                        float f6 = x;
                        float f7 = this.u5;
                        if (f6 >= f7) {
                            float f8 = P1;
                            float f9 = this.v5;
                            if (f8 > f9 && f6 <= f7 + y67Var2.c && f8 <= f9 + y67Var2.c(mc2Var)) {
                                ArrayList arrayList6 = this.q3.e;
                                for (int i16 = 0; i16 < arrayList6.size() && ((x67) arrayList6.get(i16)).r(this.q3.e, mc2Var) <= f8; i16++) {
                                    x67 x67Var3 = (x67) arrayList6.get(i16);
                                    if (x67Var3.n()) {
                                        i5 = (int) this.q3.d;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = x67Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        hta htaVar4 = (hta) obj3;
                                        if (htaVar4.getBounds().contains((int) ((f6 - this.u5) + i5), (int) ((f8 - this.v5) - x67Var3.r(this.q3.e, mc2Var)))) {
                                            this.O5 = htaVar4;
                                            return z3;
                                        }
                                    }
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                } else if (actionMasked == 1 && this.O5 != null) {
                    playSoundEffect(0);
                    this.ic.rewind();
                    y67 y67Var3 = this.q3;
                    if (y67Var3 != null) {
                        ArrayList arrayList8 = y67Var3.e;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            x67 x67Var4 = (x67) obj4;
                            ArrayList arrayList9 = x67Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((hta) obj5).getBounds();
                                this.ic.addRect(bounds.left, x67Var4.r(this.q3.e, mc2Var) + bounds.top, bounds.right, x67Var4.r(this.q3.e, mc2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    y67 y67Var4 = this.m3;
                    if (y67Var4 != null) {
                        ArrayList arrayList10 = y67Var4.e;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            x67 x67Var5 = (x67) obj6;
                            ArrayList arrayList11 = x67Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((hta) obj7).getBounds();
                                this.ic.addRect(bounds2.left, x67Var5.r(this.m3.e, mc2Var) + bounds2.top, bounds2.right, x67Var5.r(this.m3.e, mc2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.Q5.B2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                x67 x67Var6 = (x67) obj8;
                                ArrayList arrayList13 = x67Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((hta) obj9).getBounds();
                                    this.ic.addRect(bounds3.left, x67Var6.r(this.Q5.B2, mc2Var) + bounds3.top, bounds3.right, x67Var6.r(this.Q5.B2, mc2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.ic;
                    RectF rectF = this.c4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.P5 = true;
                    this.O5.q = new qb2(this, (byte) 9);
                    y67 y67Var5 = this.q3;
                    if (y67Var5 != null) {
                        ArrayList arrayList14 = y67Var5.e;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            x67 x67Var7 = (x67) obj10;
                            if (x67Var7.n()) {
                                i4 = (int) this.q3.d;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = x67Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((hta) obj11).k((x - this.u5) + i4, (P1 - x67Var7.r(this.q3.e, mc2Var)) - this.v5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    y67 y67Var6 = this.m3;
                    if (y67Var6 != null) {
                        ArrayList arrayList16 = y67Var6.e;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            x67 x67Var8 = (x67) obj12;
                            if (x67Var8.n()) {
                                i3 = (int) this.m3.d;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = x67Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((hta) obj13).k((x - this.s3) + i3, (P1 - x67Var8.r(this.m3.e, mc2Var)) - this.t3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.Q5.B2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                x67 x67Var9 = (x67) obj14;
                                if (x67Var9.n()) {
                                    i2 = (int) this.Q5.x2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = x67Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((hta) obj15).k((x - this.o0) + i2, (P1 - x67Var9.r(this.Q5.B2, mc2Var)) - this.u0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof ra9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof fc2) {
                                fc2 fc2Var2 = (fc2) childAt2;
                                ArrayList arrayList20 = fc2Var2.gc;
                                if (fc2Var2.getMessageObject() != null && fc2Var2.getMessageObject().N1() == getMessageObject().e1() && !arrayList20.isEmpty()) {
                                    ((hta) arrayList20.get(0)).q = new ma2(this, fc2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((hta) obj16).k(htaVar.getBounds().centerX(), htaVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.O5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void f1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.f1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final boolean f2() {
        if (this.m3 != null) {
            return true;
        }
        return false;
    }

    public final void f3() {
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.B2 != null) {
            for (int i = 0; i < this.Q5.B2.size(); i++) {
                x67 x67Var = (x67) this.Q5.B2.get(i);
                hf0 hf0Var = x67Var.T;
                if (hf0Var != null) {
                    hf0Var.setCallback(this);
                    x67Var.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.m3 != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                x67 x67Var2 = (x67) this.m3.e.get(i2);
                hf0 hf0Var2 = x67Var2.T;
                if (hf0Var2 != null) {
                    hf0Var2.setCallback(this);
                    x67Var2.T.setState(StateSet.NOTHING);
                }
            }
        }
        if (v2()) {
            invalidate();
        }
    }

    public final dq9 f4() {
        if (this.Q5 != null && R2()) {
            return (dq9) this.Q5.y2.g.get(0);
        }
        return null;
    }

    @Override
    public final void g(float f) {
        a77 a77Var = this.Q5;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        MediaController.z().k0(this.Q5, f);
        W3();
    }

    public final void g0() {
        byte b;
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            TLRPC.MessageMedia n1 = a77.n1(a77Var.k);
            if ((n1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) n1).game_outcome != null && !this.R) {
                Drawable t = this.U0.t();
                if (t instanceof o59) {
                    o59 o59Var = (o59) t;
                    if ((o59Var.n0 != null || o59Var.Z0) && !this.R && (b = o59Var.K) != 1 && b == 2) {
                        if (!o59Var.Y0) {
                            float o = o59Var.o();
                            if (o59Var.V0 != null) {
                                o = o59Var.b0 / o59Var.b1;
                            }
                            if (o <= 0.95f) {
                                return;
                            }
                        }
                        this.R = true;
                        zb2 zb2Var = this.fb;
                        if (zb2Var != null) {
                            zb2Var.l1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void g1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        a77 a77Var = this.Q5;
        if (a77Var != null && !a77Var.q4()) {
            float f3 = this.u0;
            mc2 mc2Var = this.vb;
            if (mc2Var.m2) {
                float f4 = mc2Var.o2;
                float f5 = mc2Var.L1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (mc2Var.L1 != 1.0f && mc2Var.H0) {
                canvas.save();
                a67 a67Var = this.L6;
                if (a67Var != null) {
                    Rect bounds = a67Var.getBounds();
                    if (this.Q5.O3() && !this.C6 && !this.G) {
                        canvas.clipRect(hl.M(4.0f) + bounds.left, hl.M(4.0f) + bounds.top, bounds.right - hl.M(10.0f), bounds.bottom - hl.M(4.0f));
                    } else {
                        canvas.clipRect(hl.M(4.0f) + bounds.left, hl.M(4.0f) + bounds.top, bounds.right - hl.M(4.0f), bounds.bottom - hl.M(4.0f));
                    }
                }
                gl7 gl7Var = this.Nc;
                if (gl7Var != null && gl7Var.h) {
                    a77 a77Var2 = this.Q5;
                    f1(this.o0, f, canvas, a77Var2.B2, a77Var2.x2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    f1(this.o0, f, canvas, mc2Var.I0, mc2Var.O0, false, 1.0f - mc2Var.L1, true, false, false, false);
                    a77 a77Var3 = this.Q5;
                    f1(this.o0, f, canvas, a77Var3.B2, a77Var3.x2, true, mc2Var.L1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = mc2Var.E1;
            if (z && this.L6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.v1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float A = se4.A(1.0f, mc2Var.L1, this.Q5.V5(mc2Var) * i2, f3);
                    float f6 = mc2Var.o2;
                    if (this.v1) {
                        i3 = 1;
                    }
                    f2 = A;
                    f = f6 - ((this.Q5.V5(mc2Var) * i3) * mc2Var.L1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = hl.P;
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += hl.M(4.0f);
                    M = rectF.right - hl.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += hl.M(4.0f);
                    M = rectF.right - hl.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = mc2Var.o2;
                canvas.clipRect(f7, f8, M, this.Q5.V5(mc2Var) + f8 + hl.M(4.0f));
                a77 a77Var4 = this.Q5;
                f1(this.o0, f, canvas, a77Var4.B2, a77Var4.x2, false, 1.0f - mc2Var.L1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.L6.getBounds());
                if (this.Q5.O3() && !this.C6 && !this.G) {
                    rectF.left += hl.M(4.0f);
                    M2 = rectF.right - hl.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += hl.M(4.0f);
                    M2 = rectF.right - hl.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.u0, M2, hl.M(4.0f) + this.Q5.V5(mc2Var) + i);
                a77 a77Var5 = this.Q5;
                f1(this.o0, f2, canvas, a77Var5.B2, a77Var5.x2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            a77 a77Var6 = this.Q5;
            f1(this.o0, f, canvas, a77Var6.B2, a77Var6.x2, true, 1.0f, true, false, false, false);
        }
    }

    public final boolean g2() {
        if (v2()) {
            a77 a77Var = this.Q5;
            if (a77Var.D != 27 && !a77Var.q4()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g3() {
        ac2 ac2Var = this.zc;
        if (ac2Var != null) {
            hf0 hf0Var = ac2Var.k;
            if (hf0Var != null) {
                hf0Var.setState(StateSet.NOTHING);
            }
            this.zc.e.c(false);
            this.zc = null;
            invalidate();
        }
    }

    public final boolean g4() {
        if (this.Q5 != null && R2() && !v2()) {
            if ((TextUtils.isEmpty(this.Q5.z) || this.w1) && this.O.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new nb2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.Sc;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.m9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.m9.getText());
        lm0[] lm0VarArr = (lm0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lm0.class);
        for (int length = lm0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(lm0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(lm0VarArr[length]);
            if (spanStart >= 0 && spanEnd >= spanStart) {
                spannableStringBuilder.delete(spanStart, spanEnd);
            }
        }
        String trim = spannableStringBuilder.toString().trim();
        if (TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public float getAlpha() {
        if (this.tb) {
            return this.ub;
        }
        return super.getAlpha();
    }

    public defpackage.hm[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.getAnimatedEmojiSpans():hm[]");
    }

    public float getAnimationOffsetX() {
        return this.xd;
    }

    public ImageReceiver getAvatarImage() {
        if (this.G6) {
            return this.A7;
        }
        return null;
    }

    public s57 getBackgroundDrawable() {
        return this.gb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        s67 s67Var = this.M;
        int i2 = 0;
        if (s67Var != null) {
            int i3 = 4;
            if ((s67Var.l & 4) == 0) {
                i = hl.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.M.l & 8) == 0) {
                a77 a77Var = this.Q5;
                if (a77Var != null && a77Var.O3()) {
                    i3 = 3;
                }
                i += hl.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.K;
        if (!z || !this.J) {
            if (z) {
                i2 = hl.M(1.0f);
            } else {
                i2 = hl.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.e7) - i2) + i;
        if (!this.C6) {
            if (this.J) {
                backgroundDrawableTop += hl.M(1.0f);
            }
            if (this.K) {
                return hl.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        a77 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.O3()) {
            boolean z = this.Lb;
            int i3 = this.d7 - this.b7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * hl.M(9.0f)));
            }
            if (this.C6) {
                i2 = hl.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Lb) {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || a77.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = hl.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * hl.M(6.0f)));
        } else {
            if (!O2()) {
                if ((this.f6 || ((messageObject != null && (messageObject.j2 || messageObject.l2 || messageObject.k.guestchat_via_from != null)) || a77.B0(messageObject.k) == 489000)) && this.G6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = hl.M(f2);
            if (!this.C6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + hl.M(f) + M;
        }
        v67 v67Var = this.L;
        if (v67Var != null && !v67Var.i && (i = this.M.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Lb) {
            if (this.K) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * hl.M(6.0f)));
            }
        } else if (!this.C6 && this.K) {
            return hl.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        a77 a77Var;
        a77 a77Var2;
        int i2 = this.b7;
        if (this.Lb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * hl.M(3.0f)));
            if (this.K && (a77Var2 = this.Q5) != null && a77Var2.O3()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * hl.M(6.0f)));
            }
            if (this.K && ((a77Var = this.Q5) == null || !a77Var.O3())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * hl.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.C6) {
                M = 0;
            } else {
                M = hl.M(3.0f);
            }
            i = i2 - M;
            if (!this.C6 && this.K) {
                i -= hl.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        s67 s67Var = this.M;
        int i2 = 0;
        if (s67Var != null && (s67Var.l & 4) == 0) {
            i = 0 - hl.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.J) {
            i2 = hl.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.C6 && this.J) {
            return i3 - hl.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.pb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.V0;
    }

    public int getBottomActionPadding() {
        mc2 mc2Var = this.vb;
        if (mc2Var.C1) {
            return hl.V1(mc2Var.L1, mc2Var.B1, this.e0);
        }
        return this.e0;
    }

    @Override
    public int getBoundsLeft() {
        boolean z;
        int i;
        int i2;
        float f;
        int M;
        int i3;
        float f2;
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.O3()) {
            z = true;
        } else {
            z = false;
        }
        if (b3()) {
            if (this.M != null) {
                f2 = 73.0f;
            } else {
                a77 a77Var2 = this.Q5;
                if (a77Var2 != null && a77Var2.j2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = hl.M(f2);
        } else {
            i = 0;
        }
        if (z && (W(this.Q5) || this.I4)) {
            i2 = hl.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            a77 a77Var3 = this.Q5;
            if (a77Var3 != null && a77Var3.O3()) {
                M = (getMeasuredWidth() - widthForButtons) - hl.M(10.0f);
            } else {
                int i4 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + hl.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((wo0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.T != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.T.j()) - hl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            backgroundDrawableLeft = Math.min(this.a7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        a77 a77Var = this.Q5;
        if (a77Var != null && !a77Var.O3() && (W(this.Q5) || this.I4)) {
            i = hl.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.I5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            a77 a77Var2 = this.Q5;
            if (a77Var2 != null && a77Var2.O3()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - hl.M(10.0f);
            } else {
                int i2 = this.N6;
                if (!this.C6 && !this.K) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + hl.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                wo0 wo0Var = (wo0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (wo0Var.c * f2)) + M + ((int) (wo0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.T != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.T.j() + getParentWidth()) + hl.M(18.0f))) / 2);
        }
        if (this.f0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public y67 getCaptionLayout() {
        return this.m3;
    }

    public float getCaptionX() {
        mc2 mc2Var = this.vb;
        if (mc2Var.x0) {
            if (mc2Var.D0) {
                this.s3 += mc2Var.h0;
            } else if (mc2Var.t0) {
                float f = this.s3;
                float f2 = mc2Var.L1;
                this.s3 = se4.A(1.0f, f2, mc2Var.r0, f * f2);
            } else if (!a77.Q4(this.Q5.k) || !TextUtils.isEmpty(this.Q5.z)) {
                this.s3 += mc2Var.h0;
            }
        }
        return this.s3;
    }

    public float getCaptionY() {
        float f = this.t3;
        mc2 mc2Var = this.vb;
        if (mc2Var.x0) {
            if (mc2Var.D0) {
                return f - getTranslationY();
            }
            if (mc2Var.t0) {
                float f2 = mc2Var.L1;
                return se4.A(1.0f, f2, mc2Var.s0, f * f2);
            }
        }
        return f;
    }

    @Override
    public float getCheckBoxTranslation() {
        return this.r1;
    }

    public int getChecksX() {
        float f;
        int i = this.d7;
        if (qia.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - hl.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean O5 = this.Q5.O5();
        float f = this.L9;
        if (O5) {
            intrinsicHeight = b2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = xrb.F3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (hl.P1()) {
            parentWidth = hl.Q0();
        } else {
            parentWidth = getParentWidth();
        }
        return (parentWidth - hl.M(32.0f)) - getCompactSideMenuWidth();
    }

    public int getCompactLeft() {
        return hl.M(16.0f);
    }

    public int getCompactRight() {
        return (getMeasuredWidth() - hl.M(16.0f)) - getCompactSideMenuWidth();
    }

    public int getCurrentBackgroundLeft() {
        a67 a67Var = this.L6;
        if (a67Var == null) {
            return 0;
        }
        int i = a67Var.getBounds().left;
        if (!this.Q5.O3() && this.vb.A0 != 1.0f) {
            boolean z = this.Lb;
            if ((z || !this.C6) && !this.K) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * hl.M(6.0f)));
                }
                return i - hl.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        a67 a67Var = this.L6;
        if (a67Var == null) {
            return getWidth();
        }
        int i = a67Var.getBounds().right;
        if (this.Q5.O3() && this.vb.A0 != 1.0f && (((z = this.Lb) || !this.C6) && !this.K)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * hl.M(6.0f)) + i);
            }
            return hl.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.xa;
    }

    public v67 getCurrentMessagesGroup() {
        return this.L;
    }

    public s67 getCurrentPosition() {
        return this.M;
    }

    public TLRPC.User getCurrentUser() {
        return this.wa;
    }

    public zb2 getDelegate() {
        return this.fb;
    }

    @Override
    public float getDeltaBottom() {
        return this.vb.j0;
    }

    public float getDeltaLeft() {
        return this.vb.h0;
    }

    public float getDeltaRight() {
        return this.vb.i0;
    }

    public float getDeltaTop() {
        return this.vb.k0;
    }

    public float getDescriptionLayoutX() {
        int M;
        int extraTextX;
        float f;
        float M2;
        int i;
        int M3;
        int i2;
        boolean z = this.T1;
        float f2 = 0.0f;
        mc2 mc2Var = this.vb;
        if (z) {
            Typeface typeface = hl.a;
            M2 = this.p0 - hl.M(10.0f);
        } else {
            if (this.U1) {
                Typeface typeface2 = hl.a;
                i = this.p0;
                M3 = hl.M(1.0f);
            } else if (this.Q5.q4()) {
                Typeface typeface3 = hl.a;
                i = this.p0;
                M3 = hl.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.Q5.O3()) {
                    f = getExtraTextX() + hl.M(12.0f) + this.N6;
                    if (this.Q5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.X7, this.Z7) + f) + hl.M(14.0f)) - hl.q.x);
                    }
                } else {
                    boolean z2 = this.C6;
                    int i3 = this.N6;
                    if (z2) {
                        M = hl.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.K) {
                            f3 = 18.0f;
                        }
                        M = hl.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + mc2Var.h0) - hl.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (mc2Var != null) {
            f2 = mc2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.Q5.O3() && !this.C6 && !this.K) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - hl.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + hl.M(10.0f);
        if (Math.abs(this.c2) > 1) {
            i4 = ((M4 - hl.M(20.0f)) - this.b2) - this.c2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.Y1;
        mc2 mc2Var = this.vb;
        if (!mc2Var.s2) {
            f = (-mc2Var.k0) + mc2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.p2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        a77 a77Var;
        s67 s67Var = this.M;
        if ((s67Var == null || s67Var.h) && (a77Var = this.Q5) != null) {
            return a77Var.M0();
        }
        return null;
    }

    public y67 getExplanationLayout() {
        return this.q3;
    }

    public float getExplanationX() {
        return this.u5;
    }

    public float getExplanationY() {
        return this.v5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.w3;
        boolean h2 = h2();
        l89 l89Var = this.O;
        if (h2) {
            if (l89Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += hl.M(i + 2) + this.s0.r;
        }
        if (this.x7) {
            i2 += getCommentButtonHeight();
        }
        if (!l89Var.p) {
            this.Q5.getClass();
            return i2 + l89Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = qia.U0;
        if (i >= 15) {
            return hl.M(2.0f);
        }
        if (i >= 11) {
            return hl.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!v2()) {
            if (!this.Q5.O3() && ((!this.C6 || this.m3 != null) && (i = qia.U0) > 11)) {
                return hl.M((i - 11) / 1.5f);
            }
            if (!this.Q5.O3() && this.Mb && this.G6 && this.Q5.D == 5) {
                return (int) ((hl.c3(this.X6, w2()) - hl.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        hc2 hc2Var = this.s0;
        if (hc2Var != null) {
            return hc2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            int i = a77Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.e4;
                if (photoSize != null) {
                    return zc4.s(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.M1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return zc4.s(null, this.N1);
                }
                TLRPC.PhotoSize photoSize2 = this.e4;
                if (photoSize2 != null) {
                    return zc4.s(null, photoSize2);
                }
            } else if (!a77Var.E0) {
                if (a77Var.y0 && !TextUtils.isEmpty(a77Var.k.attachPath)) {
                    return this.Q5.k.attachPath;
                }
                if (!this.Q5.m4() || (b = this.M1) == 3 || b == 5) {
                    return this.Q5.S0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        TLRPC.User user = this.wa;
        if (user != null && user.id == 0) {
            return (int) this.A7.r();
        }
        return (int) (this.G9 + this.J1);
    }

    public float getHighlightAlpha() {
        return R1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.h1;
    }

    public float getLastTouchY() {
        return this.i1;
    }

    public int getLayoutHeight() {
        return this.e7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        a77 a77Var;
        a77 a77Var2;
        int i2;
        int i3;
        float f;
        int M3;
        int parentWidth;
        s67 s67Var;
        if (v2() && this.L == null) {
            return getCompactContentWidth();
        }
        byte b = this.M1;
        if (b != 6 && b != 8 && (i2 = (a77Var2 = this.Q5).D) != 5) {
            v67 v67Var = this.L;
            int i4 = 0;
            if (v67Var != null && !v67Var.i) {
                if (hl.P1()) {
                    parentWidth = hl.Q0();
                } else {
                    parentWidth = getParentWidth();
                }
                i3 = 0;
                for (int i5 = 0; i5 < this.L.e.size(); i5++) {
                    if (((s67) this.L.e.get(i5)).c != 0) {
                        break;
                    }
                    i3 = (int) (Math.ceil(((s67Var.e + s67Var.j) / 1000.0f) * parentWidth) + i3);
                }
                if (this.X6) {
                    i4 = 71;
                } else if (b3()) {
                    i4 = 48;
                }
                M3 = hl.M(i4 + 31);
            } else if (i2 == 19) {
                int i6 = a77Var2.v2;
                int M4 = hl.q.x - hl.M(52.0f);
                if (this.G6) {
                    i4 = hl.M(48.0f);
                }
                return Math.max(i6, (int) ((M4 - i4) * 0.5f));
            } else {
                i3 = this.b7;
                if (a77Var2.n2 && a77Var2.O3() && W(this.Q5)) {
                    i3 -= hl.M(25.0f);
                }
                if (this.C6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                M3 = hl.M(f);
            }
            return i3 - M3;
        }
        float f2 = 0.0f;
        if (hl.P1()) {
            min = hl.Q0();
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = hl.M(f2);
        } else {
            min = Math.min(getParentWidth(), hl.q.y);
            if (this.X6) {
                f2 = 71.0f;
            } else if (b3()) {
                f2 = 42.0f;
            }
            M = hl.M(f2);
        }
        int i7 = min - M;
        a77 a77Var3 = this.Q5;
        if (a77Var3 != null && a77Var3.n2 && a77Var3.O3() && W(this.Q5)) {
            i7 -= hl.M(25.0f);
        }
        if (this.Mb && ((a77Var = this.Q5) == null || !a77Var.S4())) {
            i = i7 - (this.b7 - (hl.c3(this.X6, w2()) - hl.u));
            M2 = hl.M(57.0f);
        } else if (this.X6 && (this.Q5.D == 5 || this.M1 == 6)) {
            return this.b7 - hl.M(57.0f);
        } else {
            i = i7 - this.b7;
            M2 = hl.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        mc2 mc2Var = this.vb;
        if (mc2Var.a2) {
            return hl.V1(mc2Var.L1, mc2Var.Z1, this.X1);
        }
        return this.X1;
    }

    @Override
    public a77 getMessageObject() {
        a77 a77Var = this.R5;
        if (a77Var != null) {
            return a77Var;
        }
        return this.Q5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.X3;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    public int getNameStatusX() {
        int i;
        float f = this.t9 + this.s9;
        int i2 = this.R6;
        if (i2 > 0) {
            i = i2 - hl.M(32.0f);
        } else {
            i = this.i9;
        }
        return (int) (f + i + hl.M(2.0f) + (hl.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.u9;
        StaticLayout staticLayout = this.h9;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight();
        }
        return (int) (f + (height / 2));
    }

    public int getNoSoundIconCenterX() {
        return this.I1;
    }

    @Override
    public int getObserverTag() {
        return this.Z5;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.W + this.i0;
    }

    public int getParentWidth() {
        int i;
        a77 a77Var = this.Q5;
        if (a77Var == null) {
            a77Var = this.R5;
        }
        if (a77Var != null && a77Var.t1 && (i = this.L0) > 0) {
            return i;
        }
        return hl.q.x;
    }

    public float getPhotoBottom() {
        if (g4()) {
            float f = this.pc;
            if (f > 0.0f) {
                return f;
            }
            return this.e7 - hl.M(5.0f);
        }
        jf5 jf5Var = this.X5;
        if (jf5Var != null) {
            return jf5Var.e + jf5Var.h;
        }
        return this.U0.x();
    }

    public ImageReceiver getPhotoImage() {
        return this.U0;
    }

    public ArrayList<ec2> getPollButtons() {
        return this.Q4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().O3()) {
            return (hl.M(3.0f) + this.d7) - this.b7;
        }
        if (this.Y6) {
            return hl.M(82.0f);
        }
        if (b3()) {
            return hl.M(59.0f);
        }
        return hl.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.b7) - hl.M(15.0f);
    }

    public a77 getPrimaryMessageObject() {
        a77 a77Var;
        a77 a77Var2 = this.Q5;
        if (a77Var2 != null && this.L != null && a77Var2.z2()) {
            a77Var = this.L.c();
        } else {
            a77Var = null;
        }
        if (a77Var != null) {
            return a77Var;
        }
        return this.Q5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.Q0;
    }

    public l89 getReactionsLayout() {
        return this.O;
    }

    public int getRepliesCount() {
        v67 v67Var = this.L;
        if (v67Var != null && !v67Var.d.isEmpty()) {
            return ((a77) this.L.d.get(0)).M1();
        }
        return this.Q5.M1();
    }

    public trb getResourcesProvider() {
        return this.dc;
    }

    public RectF getScrimBlockBounds() {
        return this.zd;
    }

    public p2a getSeekBarWaveform() {
        return this.E4;
    }

    public float getSideButtonStartX() {
        return this.d9;
    }

    public float getSideButtonStartY() {
        return this.e9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.wd;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        v67 v67Var = this.L;
        if (v67Var != null) {
            ArrayList arrayList = v67Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a77 a77Var = (a77) obj;
                if (a77Var != null && (message2 = a77Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        a77 a77Var2 = this.Q5;
        if (a77Var2 == null || (message = a77Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        mc2 mc2Var = this.vb;
        if (mc2Var.z1) {
            return hl.V1(mc2Var.L1, mc2Var.y1, this.W);
        }
        return this.W;
    }

    public TLRPC.Document getStreamingMedia() {
        byte b = this.M1;
        if (b != 4 && b != 7 && b != 2) {
            return null;
        }
        return this.N1;
    }

    public int getTextX() {
        return this.o0;
    }

    public int getTextY() {
        return this.u0;
    }

    public float getTimeAlpha() {
        return this.k4;
    }

    public float getTimeX() {
        int i;
        mc2 mc2Var = this.vb;
        if (mc2Var.i1) {
            i = hl.V1(mc2Var.L1, mc2Var.h1, this.P9);
        } else {
            i = this.P9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (I3()) {
            if (this.x7) {
                i2 = v2() ? getCommentButtonHeight() : hl.M(41.3f);
            }
        } else if (this.Q5.q4()) {
            i = -hl.M(48.0f);
            if (this.c7) {
                i -= hl.M(4.0f);
            }
            return d2(i);
        } else if (this.x7) {
            i2 = v2() ? getCommentButtonHeight() : hl.M(43.0f);
        }
        i = -i2;
        return d2(i);
    }

    public int getTopMediaOffset() {
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.D == 14) {
            return this.X1 + this.hb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        mc2 mc2Var = this.vb;
        if (mc2Var.v1) {
            return hl.V1(mc2Var.L1, mc2Var.u1, this.g0);
        }
        return this.g0;
    }

    public mc2 getTransitionParams() {
        return this.vb;
    }

    public float getVideoTranscriptionProgress() {
        a77 a77Var;
        mc2 mc2Var = this.vb;
        if (mc2Var != null && (a77Var = this.Q5) != null && a77Var.g4()) {
            boolean z = mc2Var.m1;
            boolean z2 = this.I6;
            if (z) {
                float f = mc2Var.L1;
                if (z2) {
                    return f;
                }
                return 1.0f - f;
            } else if (!z2) {
                return 0.0f;
            }
        }
        return 1.0f;
    }

    public float getViewTop() {
        return this.ob;
    }

    public int getWidthForButtons() {
        mc2 mc2Var = this.vb;
        if (mc2Var.O1) {
            return hl.V1(mc2Var.L1, mc2Var.P1, this.K5);
        }
        return this.K5;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.Q5.H0 = j;
        z0(j, j2);
        if (this.z1) {
            this.R0.o(true, min);
        } else {
            this.Q0.o(true, min);
        }
        byte b = this.M1;
        if (b != 3 && b != 5) {
            if (this.W3 != 0) {
                if (this.X3 != 1) {
                    R3(false, false, false);
                }
            } else if (this.O3 != 1) {
                R3(false, false, false);
            }
        } else if (this.W3 != 0) {
            if (this.X3 != 1) {
                R3(false, false, false);
            }
        } else if (this.O3 != 4) {
            R3(false, false, false);
        }
    }

    public final boolean h0(MotionEvent motionEvent) {
        if (!this.s8 || this.w8 == null || this.Ua == null || this.fb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float P1 = P1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.ab;
        if (action == 0) {
            if (rectF.contains(x, P1)) {
                this.Ua.c(true);
                hf0 hf0Var = this.v8;
                if (hf0Var != null) {
                    hf0Var.setHotspot(x, P1);
                    this.v8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.Ua.i && !rectF.contains(x, P1)) {
                this.Ua.c(false);
                hf0 hf0Var2 = this.v8;
                if (hf0Var2 != null) {
                    hf0Var2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.Ua.i) {
                this.fb.G(this);
            }
            this.Ua.c(false);
            hf0 hf0Var3 = this.v8;
            if (hf0Var3 != null) {
                hf0Var3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.Ua.c(false);
            hf0 hf0Var4 = this.v8;
            if (hf0Var4 != null) {
                hf0Var4.setState(new int[0]);
            }
        }
        return this.Ua.i;
    }

    public final void h1(android.graphics.Canvas r63, float r64) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.h1(android.graphics.Canvas, float):void");
    }

    public final boolean h2() {
        hc2 hc2Var = this.s0;
        if (hc2Var != null && hc2Var.b) {
            return true;
        }
        return false;
    }

    public final void h3() {
        gc2 gc2Var = this.w2;
        if (gc2Var != null) {
            gc2Var.h = false;
        }
        w41 w41Var = this.Ta;
        if (w41Var != null) {
            w41Var.c(false);
        }
        Drawable drawable = this.J2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        gc2 gc2Var2 = this.w2;
        if (gc2Var2 != null && gc2Var2.g != null) {
            for (int i = 0; i < this.w2.g.size(); i++) {
                bc2 bc2Var = (bc2) this.w2.g.get(i);
                w41 w41Var2 = bc2Var.f;
                if (w41Var2 != null) {
                    w41Var2.c(false);
                }
                hf0 hf0Var = bc2Var.g;
                if (hf0Var != null) {
                    hf0Var.setState(StateSet.NOTHING);
                }
            }
        }
    }

    @Override
    public final void i(float f) {
        a77 a77Var = this.Q5;
        if (a77Var == null) {
            return;
        }
        a77Var.b0 = f;
        a77Var.i0 = (int) (a77Var.L0() * f);
        W3();
    }

    public final boolean i0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.i0(android.view.MotionEvent):boolean");
    }

    public final void i1(android.graphics.Canvas r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.i1(android.graphics.Canvas):void");
    }

    public final boolean i2() {
        trb trbVar = this.dc;
        if (trbVar != null) {
            return trbVar.g();
        }
        return xrb.b1();
    }

    public final void i3(int i) {
        s86 s86Var;
        s86 s86Var2 = this.u4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < s86Var2.a; i2++) {
                if (((Pair) ((ArrayList) s86Var2.e).get(i2)).second == valueOf) {
                    s86Var2.k(i2);
                }
            }
        } else {
            s86Var2.e(true);
        }
        hc2 hc2Var = this.s0;
        if (hc2Var != null && (s86Var = hc2Var.i) != null) {
            s86Var.e(true);
        }
        this.q4 = null;
        hc2 hc2Var2 = this.s0;
        if (hc2Var2 != null) {
            hc2Var2.j = null;
        }
        if (this.r4 != null) {
            if (this.v4 == i || i == -1) {
                this.r4 = null;
                this.v4 = -1;
                this.rc = false;
                this.sc = false;
                invalidate();
            }
        }
    }

    @Override
    public void invalidate() {
        zb2 zb2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.e;
            if (runnable != null) {
                runnable.run();
            }
            Runnable runnable2 = this.Qc;
            if (runnable2 != null) {
                runnable2.run();
                return;
            }
            Runnable runnable3 = this.Rc;
            if (runnable3 != null) {
                runnable3.run();
            }
            super.invalidate();
            if ((this.b6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.jc && (zb2Var = this.fb) != null) {
                zb2Var.d();
            }
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (this.L != null) {
            t2();
        }
    }

    @Override
    public final boolean j() {
        v67 v67Var = this.L;
        if (v67Var != null && v67Var.i) {
            s67 s67Var = this.M;
            if (s67Var != null && (s67Var.l & 4) != 0) {
                return this.F;
            }
            return true;
        }
        return this.F;
    }

    public final boolean j0(MotionEvent motionEvent) {
        zpb l2;
        boolean z;
        boolean z2;
        int M;
        int i;
        hc2 hc2Var;
        int M2;
        int extraTextX;
        int i2;
        v67 v67Var;
        zb2 zb2Var = this.fb;
        if (zb2Var != null && (l2 = zb2Var.l2()) != null && (l2.a() || l2.d())) {
            ArrayList arrayList = this.Q5.B2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            wo9 wo9Var = this.Q5.y2;
            if (wo9Var != null && !wo9Var.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || f2() || z2) && ((this.k1 || this.L != null) && (this.L == null || this.fb.K()))) {
                if (this.Q5.z2() && (v67Var = this.L) != null && !v67Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof fc2) {
                                fc2 fc2Var = (fc2) childAt;
                                v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
                                s67 currentPosition = fc2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.L.a && (currentPosition.l & F()) != 0 && (currentPosition.l & 1) != 0) {
                                    l2.c = (int) fc2Var.s3;
                                    l2.d = (int) fc2Var.t3;
                                    l2.a0(fc2Var);
                                    if (fc2Var == this) {
                                        return l2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - fc2Var.getLeft(), getTop() - fc2Var.getTop());
                                    boolean L = l2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - fc2Var.getLeft()), -(getTop() - fc2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    a77 a77Var = this.Q5;
                    if (a77Var != null && !a77Var.t1 && (hc2Var = this.s0) != null && hc2Var.g != null && P1(motionEvent) >= this.r0) {
                        l2.r0 = false;
                        l2.t0 = true;
                        l2.v0 = false;
                        v67 v67Var2 = this.L;
                        if (v67Var2 != null && !v67Var2.i) {
                            i2 = (int) this.s3;
                        } else {
                            float f = 12.0f;
                            if (this.Q5.O3()) {
                                int extraTextX2 = getExtraTextX() + hl.M(12.0f) + this.N6;
                                if (this.Q5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (hl.M(14.0f) + (Math.max(this.X7, this.Z7) + extraTextX2)) - hl.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.C6;
                                int i4 = this.N6;
                                if (z3) {
                                    M2 = hl.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.K) {
                                        f = 18.0f;
                                    }
                                    M2 = hl.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.vb.h0)) - hl.M(1.33f);
                        int i5 = this.r0;
                        l2.c = (hl.M(10.0f) + M3) - this.s0.o;
                        l2.d = hl.M(22.0f) + i5;
                    } else {
                        if (z2 && R2()) {
                            if (P1(motionEvent) < this.Q5.y2.t() + this.u0) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i6 = this.o0;
                                int i7 = this.u0;
                                l2.c = i6;
                                l2.d = i7;
                            }
                        }
                        if (f2()) {
                            l2.r0 = false;
                            l2.t0 = false;
                            l2.v0 = false;
                            l2.c = (int) this.s3;
                            l2.d = (int) this.t3;
                        } else {
                            a77 a77Var2 = this.Q5;
                            if (a77Var2 != null && !a77Var2.t1 && this.p2 != null && (!this.v1 ? P1(motionEvent) > this.Y1 : P1(motionEvent) < this.u0)) {
                                l2.r0 = true;
                                l2.t0 = false;
                                l2.v0 = false;
                                if (this.T1) {
                                    i = this.p0 - hl.M(10.0f);
                                } else {
                                    boolean z4 = this.U1;
                                    int i8 = this.p0;
                                    if (z4) {
                                        M = hl.M(1.0f);
                                    } else {
                                        M = hl.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = hl.M(10.0f) + i + this.a2;
                                int i9 = this.Y1;
                                l2.c = M4;
                                l2.d = i9;
                            } else if (z2) {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = true;
                                int i10 = this.o0;
                                int i11 = this.u0;
                                l2.c = i10;
                                l2.d = i11;
                            } else {
                                l2.r0 = false;
                                l2.t0 = false;
                                l2.v0 = false;
                                int i12 = this.o0;
                                int i13 = this.u0;
                                l2.c = i12;
                                l2.d = i13;
                            }
                        }
                    }
                    l2.a0(this);
                    return l2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public void j1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.j1(android.graphics.Canvas):void");
    }

    public final boolean j2() {
        a77 a77Var = this.Q5;
        if ((a77Var != null && a77Var.s2()) || this.M5) {
            return true;
        }
        return false;
    }

    public final void j3() {
        if (this.o3 != null) {
            this.o3 = null;
        }
        ArrayList arrayList = this.x4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.w4.addAll(arrayList);
        arrayList.clear();
    }

    public final boolean k0(MotionEvent motionEvent) {
        if (this.Q5.q4() && this.Q5.b1) {
            int x = (int) motionEvent.getX();
            int P1 = (int) P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.k2 - hl.M(6.0f) && f <= this.k2 + this.i2 + hl.M(6.0f)) {
                    float f2 = P1;
                    if (f2 >= this.l2 - hl.M(2.0f) && f2 <= this.l2 + this.j2 + hl.M(2.0f)) {
                        w41 w41Var = this.n2;
                        if (w41Var != null) {
                            w41Var.c(true);
                        }
                        this.m2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.m2) {
                zb2 zb2Var = this.fb;
                if (zb2Var != null) {
                    zb2Var.z1();
                }
                w41 w41Var2 = this.n2;
                if (w41Var2 != null) {
                    w41Var2.c(false);
                }
                playSoundEffect(0);
                this.m2 = false;
            }
        }
        return false;
    }

    public final void k1(Canvas canvas, RectF rectF) {
        float f;
        this.B4.rewind();
        this.B4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.B4);
        nl nlVar = this.U0;
        float alpha = nlVar.getAlpha();
        if (this.Q5.f4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        nlVar.setAlpha(f * alpha);
        nlVar.h(canvas, null);
        nlVar.setAlpha(alpha);
        canvas.restore();
        Paint c2 = c2("paintChatTimeBackground");
        int alpha2 = c2.getAlpha();
        c2.setAlpha((int) (alpha2 * this.l4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, c2);
        c2.setAlpha(alpha2);
    }

    public final boolean k2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.k2():boolean");
    }

    public final void k3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        qb2 qb2Var = this.lc;
        yj3 yj3Var = this.x;
        yj3Var.c(qb2Var);
        qb2 qb2Var2 = this.mc;
        yj3Var.c(qb2Var2);
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            boolean isEmpty = TextUtils.isEmpty(a77Var.z);
            a77 a77Var2 = this.Q5;
            if (!isEmpty) {
                charSequence = a77Var2.z;
            } else {
                charSequence = a77Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = qp4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    qp4[] qp4VarArr = (qp4[]) spanned.getSpans(0, spanned.length(), qp4.class);
                    for (qp4 qp4Var : qp4VarArr) {
                        if (qp4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(qp4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(qp4Var.b.date));
                        }
                    }
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int size = arrayList.size();
                    long j5 = Long.MAX_VALUE;
                    long j6 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        long intValue = ((Integer) obj).intValue() * 1000;
                        long abs = Math.abs(intValue - currentTimeMillis);
                        if (abs < j5) {
                            j6 = intValue;
                            j5 = abs;
                        }
                    }
                    long j7 = currentTimeMillis - j6;
                    if (j5 < 63000) {
                        if (j7 > 0) {
                            j = 1000 - (j7 % 1000);
                        } else {
                            j = (-j7) % 1000;
                        }
                    } else if (j5 < 3780000) {
                        j2 = 60000;
                        if (j7 > 0) {
                            j4 = j7 % 60000;
                            j = j2 - j4;
                        } else {
                            j3 = (-j7) % 60000;
                            j = j3;
                        }
                    } else if (j5 < 90720000) {
                        j2 = 3600000;
                        if (j7 > 0) {
                            j4 = j7 % 3600000;
                            j = j2 - j4;
                        } else {
                            j3 = (-j7) % 3600000;
                            j = j3;
                        }
                    } else {
                        j = -1;
                    }
                    if (j > 0) {
                        long j8 = j + 100;
                        yj3Var.c(qb2Var2);
                        i58 i58Var = new i58(yj3Var, qb2Var2, (byte) 22);
                        ((HashMap) yj3Var.b).put(qb2Var2, i58Var);
                        if (j8 > 0) {
                            hl.e3(i58Var, j8);
                        } else {
                            hl.d3(i58Var);
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void l(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.Q5.H0 = j;
        RadialProgress2 radialProgress2 = this.Q0;
        radialProgress2.o(true, min);
        if (j == j2 && ((this.M != null || ((message = this.Q5.k) != null && message.paid_message_stars > 0)) && kba.B(this.a6).I(this.Q5.e1()) && ((i = this.O3) == 1 || (i == 4 && this.M1 == 5)))) {
            this.S0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.A1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.A1 = j2;
        }
        z0(j, j2);
    }

    public final boolean l0(MotionEvent motionEvent) {
        ob2 ob2Var;
        hf0 hf0Var;
        if (this.I4 && ((!this.Mb || getVideoTranscriptionProgress() > 0.0f || this.T2) && (ob2Var = this.J4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float P1 = P1(motionEvent);
            if (action != 1 && action != 3) {
                if (ob2Var.v.contains((int) x, (int) P1)) {
                    if (action == 0) {
                        ob2Var.A = true;
                    }
                    if (ob2Var.A && (hf0Var = ob2Var.q) != null) {
                        hf0Var.setHotspot(x, P1);
                        ob2Var.q.setState(s6c.O);
                        ob2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (ob2Var.A && action == 1) {
                ob2Var.t();
                return true;
            } else {
                ob2Var.A = false;
            }
        }
        return false;
    }

    public boolean l1(Canvas canvas) {
        lm m;
        int i;
        boolean z;
        a77 a77Var = this.Q5;
        nl nlVar = this.U0;
        if (a77Var != null && a77Var.D3() && (m = nlVar.m()) != null && (i = m.d[4]) > 0) {
            float l = 1.0f - Utilities.l(((i - 90) - m.o()) / 500.0f);
            if (l > 0.0f) {
                if (l < 1.0f) {
                    z = nlVar.h(canvas, null);
                } else {
                    z = true;
                }
                nlVar.U0 = true;
                float alpha = nlVar.getAlpha();
                nlVar.setAlpha(l * alpha);
                nlVar.h(canvas, null);
                nlVar.setAlpha(alpha);
                nlVar.U0 = false;
                return z;
            }
        }
        return nlVar.h(canvas, null);
    }

    public final boolean l2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.l2():boolean");
    }

    public final void l3(int i, int i2, String str) {
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isTouchExplorationEnabled()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
            obtain.setPackageName(getContext().getPackageName());
            obtain.setSource(this, i);
            if (str != null) {
                obtain.getText().add(str);
            }
            if (getParent() != null) {
                getParent().requestSendAccessibilityEvent(this, obtain);
            }
        }
    }

    @Override
    public final boolean m() {
        return this.Ma;
    }

    public final boolean m0() {
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.D == 17) {
            TLRPC.MessageMedia n1 = a77.n1(a77Var.k);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) n1).results.has_unread_votes;
            }
        }
        return false;
    }

    public final void m1(Canvas canvas) {
        if (this.B8 && this.A8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                n1(canvas);
            } catch (Throwable th) {
                ed4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.B8 = false;
                long j = this.Q5.F0().id;
                fi8.b.remove(Long.valueOf(j));
                fi8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.fb != null) {
                    hl.d3(new qb2(this, (byte) 7));
                }
            }
        }
    }

    public final boolean m2() {
        a77 a77Var = this.Q5;
        if (a77Var != null && a77Var.N5()) {
            s67 s67Var = this.M;
            if (s67Var != null) {
                int i = s67Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.O.getClass();
            return true;
        }
        return false;
    }

    public final void m3(boolean z, boolean z2) {
        v67 v67Var;
        v67 v67Var2;
        a77 a77Var;
        if (!z2 || (a77Var = this.Q5) == null || !a77Var.a0) {
            if (z) {
                this.o3 = null;
                CheckBoxBase checkBoxBase = this.m1;
                trb trbVar = this.dc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, trbVar, this);
                    this.m1 = checkBoxBase2;
                    if (this.O0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.F != trbVar) {
                    checkBoxBase.F = trbVar;
                    checkBoxBase.b();
                }
            }
            if (z && (((v67Var = this.L) != null && v67Var.d.size() > 1) || ((v67Var2 = this.S5) != null && v67Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase3 = this.l1;
                trb trbVar2 = this.dc;
                if (checkBoxBase3 == null) {
                    CheckBoxBase checkBoxBase4 = new CheckBoxBase(21, trbVar2, this);
                    this.l1 = checkBoxBase4;
                    if (!checkBoxBase4.y) {
                        checkBoxBase4.y = true;
                        checkBoxBase4.b();
                    }
                    if (this.O0) {
                        this.l1.l = true;
                    }
                } else if (checkBoxBase3.F != trbVar2) {
                    checkBoxBase3.F = trbVar2;
                    checkBoxBase3.b();
                }
            }
            float f = 0.0f;
            if (this.n1 == z) {
                if (z2 != this.o1 && !z2) {
                    if (z) {
                        f = 1.0f;
                    }
                    this.p1 = f;
                    invalidate();
                    return;
                }
                return;
            }
            this.o1 = z2;
            this.n1 = z;
            if (z2) {
                this.q1 = SystemClock.elapsedRealtime();
            } else {
                if (z) {
                    f = 1.0f;
                }
                this.p1 = f;
            }
            invalidate();
        }
    }

    @Override
    public final boolean n() {
        v67 v67Var = this.L;
        if (v67Var != null && v67Var.i) {
            s67 s67Var = this.M;
            if (s67Var != null && (s67Var.l & 8) != 0) {
                return this.G;
            }
            return true;
        }
        return this.G;
    }

    public final boolean n0(float f, int i) {
        l89 l89Var = this.O;
        if (!l89Var.H) {
            return false;
        }
        float y = getY() + l89Var.c;
        if (y <= f || (y + l89Var.m) - hl.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void n1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.n1(android.graphics.Canvas):void");
    }

    public final boolean n2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void n3(boolean z, boolean z2) {
        this.D6 = z;
        this.w6 = z2;
        X3();
        if (this.C4) {
            this.E4.o = A2();
        } else {
            this.D4.p = A2();
        }
        invalidate();
    }

    public final boolean o0() {
        pe4 pe4Var;
        zc4 H = zc4.H(this.a6);
        String filename = getFilename();
        if (filename == null || (pe4Var = (pe4) H.h.get(filename)) == null || !pe4Var.T) {
            return false;
        }
        pe4Var.T = false;
        return true;
    }

    public final void o1(Canvas canvas, int i) {
        int i2;
        y67 y67Var;
        a77 a77Var;
        zb2 zb2Var = this.fb;
        int i3 = 0;
        if (zb2Var != null) {
            if (!zb2Var.k1(this, 1)) {
                this.A4 = null;
                ArrayList arrayList = this.z4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.z4.size(); i4++) {
                        cc2 cc2Var = (cc2) this.z4.get(i4);
                        if (!cc2Var.a.d()) {
                            cc2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle a0 = this.fb.a0(this);
                if (a0 != this.A4) {
                    this.A4 = a0;
                    dd6 dd6Var = this.y4;
                    if (dd6Var != null) {
                        dd6Var.a();
                        this.y4 = null;
                    }
                    dd6 dd6Var2 = new dd6();
                    this.y4 = dd6Var2;
                    dd6Var2.D = true;
                    l86 l86Var = new l86(true);
                    this.y4.l(l86Var);
                    this.y4.j(5.0f);
                    ?? obj = new Object();
                    obj.a = this.y4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.z4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.z4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.A4 != null && !H1(obj, l86Var, this.p2, -2) && (((y67Var = this.m3) == null || !I1(obj, l86Var, y67Var.e)) && (a77Var = this.Q5) != null)) {
                        I1(obj, l86Var, a77Var.B2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.z4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            a77 a77Var2 = this.Q5;
            if (a77Var2 != null && a77Var2.O3()) {
                i2 = xrb.Dc;
            } else {
                i2 = xrb.Ce;
            }
            int v0 = xrb.v0(i2, this.dc);
            while (i3 < this.z4.size()) {
                cc2 cc2Var2 = (cc2) this.z4.get(i3);
                if (cc2Var2.b == i) {
                    dd6 dd6Var3 = cc2Var2.a;
                    dd6Var3.g(xrb.p1(0.85f, v0), xrb.p1(2.0f, v0), xrb.p1(3.5f, v0), xrb.p1(6.0f, v0));
                    dd6Var3.draw(canvas);
                    invalidate();
                    if (dd6Var3.c()) {
                        this.z4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean o2() {
        ArrayList arrayList;
        y67 y67Var = this.m3;
        if (y67Var != null && (arrayList = y67Var.e) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((x67) obj).y.isEmpty()) {
                    return true;
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            ArrayList arrayList2 = getMessageObject().B2;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (!((x67) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o3(boolean z, boolean z2, boolean z3) {
        a77 a77Var;
        if (z || !z3 || (a77Var = this.Q5) == null || !a77Var.a0) {
            CheckBoxBase checkBoxBase = this.m1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.l1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            s57 s57Var = this.gb;
            float f = 0.0f;
            if (s57Var.e == z2) {
                if (s57Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    s57Var.d = f;
                    s57Var.f = false;
                    return;
                }
                return;
            }
            s57Var.e = z2;
            s57Var.f = z3;
            if (z3) {
                s57Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                s57Var.d = f;
            }
            s57Var.a();
            fc2 fc2Var = s57Var.m;
            if (fc2Var != null) {
                fc2Var.invalidate();
                if (fc2Var.getParent() != null) {
                    ((ViewGroup) fc2Var.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        fc2 fc2Var;
        float f;
        float f2;
        xk8 xk8Var;
        xk8 xk8Var2;
        ic0 ic0Var;
        super.onAttachedToWindow();
        nca ncaVar = this.Kc;
        if (ncaVar != null) {
            ncaVar.a();
            this.Kc = null;
        }
        nca ncaVar2 = new nca(lq7.f(this.a6), this);
        ncaVar2.b(lq7.E0);
        ncaVar2.g(lq7.m1);
        ncaVar2.g(lq7.l1);
        ncaVar2.g(lq7.l4);
        ncaVar2.g(lq7.X2);
        this.Kc = ncaVar2;
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            a77Var.k1 = false;
            wo9 wo9Var = a77Var.y2;
            if (wo9Var != null) {
                wo9Var.b(this);
            }
        }
        wo9 wo9Var2 = this.vb.M0;
        if (wo9Var2 != null) {
            wo9Var2.b(this);
        }
        kc2 kc2Var = this.i3;
        if (kc2Var != null && (ic0Var = kc2Var.b) != null) {
            ic0Var.e();
        }
        lc2 lc2Var = this.x2;
        if (lc2Var != null && (xk8Var2 = lc2Var.m) != null) {
            xk8Var2.a();
        }
        lc2 lc2Var2 = this.x2;
        if (lc2Var2 != null && (xk8Var = lc2Var2.n) != null) {
            xk8Var.a();
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ec2) obj).a();
        }
        a77 a77Var2 = this.R5;
        if (a77Var2 != null) {
            a77Var2.k1 = false;
            fc2Var = this;
            fc2Var.y3(a77Var2, this.S5, this.U5, this.T5, this.V5, this.W5);
            fc2Var.R5 = null;
            fc2Var.S5 = null;
        } else {
            fc2Var = this;
        }
        CheckBoxBase checkBoxBase = fc2Var.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = fc2Var.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        a2c a2cVar = fc2Var.f0;
        if (a2cVar != null) {
            a2cVar.a();
        }
        CheckBoxBase checkBoxBase3 = fc2Var.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (fc2Var.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = fc2Var.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        fc2Var.O0 = true;
        float f3 = 0.0f;
        fc2Var.xd = 0.0f;
        fc2Var.wd = 0.0f;
        fc2Var.r1 = 0;
        fc2Var.d4();
        ImageReceiver imageReceiver = fc2Var.A7;
        imageReceiver.p0((View) fc2Var.getParent());
        imageReceiver.I();
        ac2 ac2Var = fc2Var.uc;
        if (ac2Var != null) {
            ac2Var.b.I();
        }
        ac2 ac2Var2 = fc2Var.vc;
        if (ac2Var2 != null) {
            ac2Var2.b.I();
        }
        fc2Var.Q();
        a77 a77Var3 = fc2Var.Q5;
        if (a77Var3 != null) {
            fc2Var.setAvatar(a77Var3);
        }
        byte b = fc2Var.M1;
        if (b == 4 && fc2Var.H5) {
            boolean H = MediaController.z().H(fc2Var.Q5);
            fc2Var.F1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            fc2Var.H1 = f2;
            fc2Var.G1 = (byte) 0;
        } else {
            fc2Var.F1 = false;
            fc2Var.H1 = 0.0f;
            if ((b == 4 || b == 2) && fc2Var.B1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fc2Var.E1 = f;
        }
        if (fc2Var.getDelegate() != null && fc2Var.getDelegate().l2() != null) {
            zpb l2 = fc2Var.getDelegate().l2();
            l2.getClass();
            if (fc2Var.getMessageObject() != null && fc2Var.getMessageObject().e1() == l2.w) {
                l2.W = fc2Var;
            }
        }
        if (fc2Var.M1 == 5) {
            boolean H2 = MediaController.z().H(fc2Var.Q5);
            pb2 F1 = fc2Var.F1();
            if (H2) {
                f3 = 1.0f;
            }
            F1.h = f3;
        }
        l89 l89Var = fc2Var.O;
        ArrayList arrayList2 = l89Var.s;
        l89Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((i89) arrayList2.get(i3)).a();
        }
        o34 o34Var = fc2Var.Ab;
        if (o34Var != null) {
            o34Var.a();
        }
        jf5 jf5Var = fc2Var.X5;
        if (jf5Var != null) {
            ArrayList arrayList3 = jf5Var.c;
            if (!jf5Var.C) {
                jf5Var.C = true;
                gta gtaVar = jf5Var.l;
                if (gtaVar != null) {
                    gtaVar.b(jf5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    if5 if5Var = (if5) arrayList3.get(i4);
                    if (!if5Var.O) {
                        if5Var.O = true;
                        if5Var.f.I();
                    }
                }
            }
        }
        fc2Var.U3();
        a77 a77Var4 = fc2Var.Q5;
        if (a77Var4 != null && a77Var4.D == 20 && fc2Var.ka != null) {
            fc2Var.invalidate();
        }
        ul ulVar = fc2Var.Da;
        if (ulVar != null) {
            ulVar.a();
        }
        ul ulVar2 = fc2Var.Ea;
        if (ulVar2 != null) {
            ulVar2.a();
        }
        gta gtaVar2 = fc2Var.da;
        if (gtaVar2 != null) {
            if (gtaVar2.i) {
                gta Y2 = fc2Var.Y2();
                fc2Var.da = Y2;
                Integer num = fc2Var.ea;
                if (num != null) {
                    Y2.k.put(fc2Var, num);
                }
            } else {
                gtaVar2.a(fc2Var);
            }
        }
        oj1 oj1Var = fc2Var.w;
        if (oj1Var != null) {
            ArrayList arrayList4 = oj1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((nj1) arrayList4.get(i5)).a();
            }
        }
        n7b n7bVar = fc2Var.f1;
        if (n7bVar != null) {
            for (int i6 = 0; i6 < n7bVar.b; i6++) {
                n7bVar.c[i6].b(fc2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        jc2 jc2Var;
        ic0 ic0Var;
        my2 my2Var;
        xk8 xk8Var;
        xk8 xk8Var2;
        super.onDetachedFromWindow();
        nca ncaVar = this.Kc;
        if (ncaVar != null) {
            ncaVar.a();
            this.Kc = null;
        }
        AnimatorSet animatorSet = this.Y5;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.Y5 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.m1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        lc2 lc2Var = this.x2;
        if (lc2Var != null && (xk8Var2 = lc2Var.m) != null) {
            xk8Var2.b.K();
            xk8Var2.y.f();
        }
        lc2 lc2Var2 = this.x2;
        if (lc2Var2 != null && (xk8Var = lc2Var2.n) != null) {
            xk8Var.b.K();
            xk8Var.y.f();
        }
        lc2 lc2Var3 = this.x2;
        if (lc2Var3 != null && (my2Var = lc2Var3.j) != null) {
            my2Var.b();
            this.x2.j = null;
        }
        wo9 wo9Var = this.Q5.y2;
        if (wo9Var != null) {
            wo9Var.f(this);
        }
        mc2 mc2Var = this.vb;
        wo9 wo9Var2 = mc2Var.M0;
        if (wo9Var2 != null) {
            wo9Var2.f(this);
        }
        ArrayList arrayList = this.Q4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ec2) obj).b();
        }
        kc2 kc2Var = this.i3;
        if (kc2Var != null && (ic0Var = kc2Var.b) != null) {
            ic0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.l1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.f7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.f7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.P7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.O0 = false;
        jf5 jf5Var = this.X5;
        if (jf5Var != null) {
            jf5Var.f();
        }
        this.A7.K();
        ac2 ac2Var = this.uc;
        if (ac2Var != null) {
            ac2Var.b.K();
        }
        ac2 ac2Var2 = this.vc;
        if (ac2Var2 != null) {
            ac2Var2.b.K();
        }
        a2c a2cVar = this.f0;
        if (a2cVar != null) {
            a2cVar.b();
        }
        Q();
        if (this.G3 && (jc2Var = this.t0) != null && jc2Var.d != null && jc2Var.e != null) {
            lp5 z = lp5.z();
            String str = this.t0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.G3 = false;
        }
        n7b n7bVar = this.f1;
        if (n7bVar != null) {
            n7bVar.a(this);
        }
        yq3.q(this.a6).v(this);
        if (getDelegate() != null && getDelegate().l2() != null) {
            zpb l2 = getDelegate().l2();
            l2.getClass();
            if (getMessageObject() != null && getMessageObject().e1() == l2.w) {
                l2.W = null;
            }
        }
        mc2Var.w0 = false;
        if (MediaController.z().H(this.Q5)) {
            o40 o40Var = xrb.d5;
            if (o40Var == null) {
                o40Var = new o40();
                xrb.d5 = o40Var;
            }
            o40Var.i = null;
        }
        ValueAnimator valueAnimator = this.Hb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Hb.cancel();
        }
        this.O.p();
        this.Gb = false;
        o34 o34Var = this.Ab;
        if (o34Var != null) {
            o34Var.g();
        }
        ul ulVar = this.Da;
        if (ulVar != null) {
            ulVar.b();
        }
        ul ulVar2 = this.Ea;
        if (ulVar2 != null) {
            ulVar2.b();
        }
        gta gtaVar = this.da;
        if (gtaVar != null) {
            gtaVar.b(this);
        }
        oj1 oj1Var = this.w;
        if (oj1Var != null) {
            ArrayList arrayList2 = oj1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                nj1 nj1Var = (nj1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = nj1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].K();
                        i4++;
                    }
                }
            }
        }
        sh2.d().g(this.Pc);
    }

    @Override
    public void onDraw(Canvas canvas) {
        d1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        dq9 f4 = f4();
        int i = 0;
        if (f4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.i0 + this.u0;
            motionEvent.offsetLocation(-this.o0, -topicSeparatorTopPadding);
            Rect rect = f4.b;
            if (f4.g0 != null && f4.h0) {
                motionEvent.offsetLocation((-rect.left) + f4.m0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < f4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < f4.l0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f4.g0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - f4.m0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.o0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int P1 = (int) P1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Kb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, P1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.Yb) {
                        this.Yb = keyAt;
                        l3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.Yb = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        fc2 fc2Var;
        int i3;
        a77 a77Var = this.Q5;
        boolean z = true;
        if (a77Var != null && (a77Var.I() || this.V3 != hl.q.y)) {
            this.C0 = true;
            a77 a77Var2 = this.Q5;
            this.Q5 = null;
            fc2Var = this;
            fc2Var.z3(a77Var2, this.L, this.G, this.F, this.H, false);
            fc2Var.C0 = false;
        } else {
            fc2Var = this;
        }
        fc2Var.b4();
        int i4 = fc2Var.W + fc2Var.g0 + fc2Var.i0 + fc2Var.v0 + fc2Var.x0 + fc2Var.e0;
        lv1 draftMessageMeasureController = fc2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null && draftMessageMeasureController.a(fc2Var.Q5)) {
            int max = Math.max(0, (((draftMessageMeasureController.a.getHeight() - draftMessageMeasureController.a.getPaddingTop()) - draftMessageMeasureController.a.getPaddingBottom()) - draftMessageMeasureController.d) - i4);
            if (max <= 0) {
                z = false;
            }
            draftMessageMeasureController.e = z;
            if (draftMessageMeasureController.b > 0 && !z) {
                draftMessageMeasureController.b(0, 0L);
            }
            i3 = max + i4;
        } else {
            i3 = i4;
        }
        fc2Var.Sc = Math.max(0, i3 - i4);
        fc2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.K6) {
            a77 a77Var = this.Q5;
            if (a77Var != null && (charSequence2 = a77Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.Q5.v);
                return;
            }
            a77 a77Var2 = this.Q5;
            if (a77Var2 != null && (charSequence = a77Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.Q5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void p() {
        zb2 zb2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.Qc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Rc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if ((this.b6 || (this.L != null && s2())) && getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
            if (this.jc && (zb2Var = this.fb) != null) {
                zb2Var.d();
            }
        }
    }

    public final void p0(Bitmap bitmap, boolean z) {
        boolean K4 = a77.K4(this.Q5.k);
        nl nlVar = this.U0;
        if (K4) {
            if (MediaController.z().H(this.Q5)) {
                nlVar.u0 = false;
                nlVar.x0();
                return;
            }
            nlVar.u0 = true;
            nlVar.w0(false);
            return;
        }
        if (z) {
            a77 a77Var = MediaController.z().v0;
            if (a77Var != null && a77Var.g4()) {
                z = false;
            } else {
                z = true;
            }
        }
        nlVar.u0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            nlVar.Z = null;
            nlVar.b0 = null;
            nlVar.c0 = null;
            nlVar.d0 = null;
            nlVar.a1.setShader(null);
            nlVar.u0(bitmapDrawable);
            nlVar.n1 = true;
            nlVar.i1 = 0.0f;
            nlVar.y0(nlVar.n0);
        }
        if (z) {
            nlVar.w0(false);
        } else {
            nlVar.x0();
        }
    }

    public final void p1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.p1(android.graphics.Canvas):void");
    }

    public final void p2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            x67 x67Var = (x67) arrayList.get(i4);
            if (i >= x67Var.n && i < x67Var.r) {
                this.A0 = i4;
                j3();
                try {
                    l86 c3 = c3();
                    c3.c = true;
                    c3.d(x67Var.e, i, 0.0f);
                    x67Var.e.getSelectionPath(i, i2, c3);
                    c3.a();
                    float f = x67Var.w + x67Var.h;
                    if (i2 >= x67Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            x67 x67Var2 = (x67) arrayList.get(i5);
                            int i6 = x67Var2.r - x67Var2.n;
                            l86 c32 = c3();
                            c32.c = true;
                            float f2 = f + x67Var2.f;
                            c32.d(x67Var2.e, 0, f2);
                            f = f2 + x67Var2.w + x67Var2.h;
                            x67Var2.e.getSelectionPath(0, i2 - x67Var2.n, c32);
                            c32.a();
                            if (i2 < (x67Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.B0) {
                        this.y6 = true;
                        this.z6 = 2500;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.j3 = -1;
        this.k3 = -1;
    }

    public final boolean p3(boolean z) {
        oe7 oe7Var;
        fc2 fc2Var;
        if (this.Q5.T2()) {
            Drawable t = this.U0.t();
            if (t instanceof o59) {
                final o59 o59Var = (o59) t;
                String C0 = this.Q5.C0();
                TLRPC.TL_messages_stickerSet o0 = qu6.d0(this.a6).o0(C0);
                if (o0 == null) {
                    qu6.d0(this.a6).e1(C0, true, true);
                    return false;
                }
                int D0 = this.Q5.D0();
                if ("🎰".equals(this.Q5.C0())) {
                    if (D0 >= 0 && D0 <= 64) {
                        gra graVar = (gra) o59Var;
                        if (graVar.V0 == null && !graVar.W0) {
                            int i = D0 - 1;
                            int S = gra.S(i & 3);
                            int S2 = gra.S((i >> 2) & 3);
                            int S3 = gra.S(i >> 4);
                            if (S == 4 && S2 == 4 && S3 == 4) {
                                S = 5;
                                S3 = 5;
                                S2 = 5;
                            }
                            graVar.c1 = S;
                            graVar.d1 = S2;
                            graVar.e1 = S3;
                            a77 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            graVar.W0 = true;
                            fc2Var = this;
                            Utilities.e.c(new i45(graVar, o0, i2, messageObject, fc2Var, z, (byte) 5));
                        } else {
                            fc2Var = this;
                        }
                        if (fc2Var.Q5.N3()) {
                            o59Var.N(Integer.MAX_VALUE, fc2Var.Cb);
                        }
                        fc2Var.Q5.n1 = false;
                    } else {
                        fc2Var = this;
                    }
                    if (o59Var.n0 == null && !o59Var.Z0 && o0.documents.size() > 0) {
                        gra graVar2 = (gra) o59Var;
                        if (graVar2.n0 == null && !graVar2.Z0) {
                            graVar2.Z0 = true;
                            Utilities.e.c(new u97(graVar2, o0, fc2Var.getMessageObject().K1, fc2Var.getMessageObject(), fc2Var, (byte) 26));
                            return true;
                        }
                    }
                } else {
                    if (o59Var.n0 == null && !o59Var.Z0 && o0.documents.size() > 0) {
                        TLRPC.Document document = o0.documents.get(0);
                        zc4.H(this.a6);
                        File K = zc4.K(document, null, true, true);
                        if (o59Var.n0 == null && !o59Var.Z0) {
                            final String w2 = hl.w2(K, 0);
                            if (TextUtils.isEmpty(w2)) {
                                yq3.q(this.a6).a(zc4.s(null, document), this.Q5, this);
                                zc4.H(this.a6).Y(document, o0, 1, 1);
                            } else {
                                o59Var.Z0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final o59 o59Var2 = o59Var;
                                                String str = w2;
                                                if (o59Var2.X0) {
                                                    hl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            o59 o59Var3 = o59Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    o59Var3.Z0 = false;
                                                                    if (!o59Var3.W0 && o59Var3.X0) {
                                                                        o59Var3.x(true);
                                                                        return;
                                                                    }
                                                                    o59Var3.g();
                                                                    o59Var3.D();
                                                                    o59Var3.s();
                                                                    return;
                                                                default:
                                                                    o59Var3.W0 = false;
                                                                    if (!o59Var3.Z0 && o59Var3.X0) {
                                                                        o59Var3.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                o59Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (o59Var2.V0 != null) {
                                                    i3 = o59Var2.V0.a[0];
                                                }
                                                if (o59Var2.V0 != null) {
                                                    int i4 = o59Var2.V0.a[1];
                                                }
                                                hl.d3(new yg7(o59Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final o59 o59Var3 = o59Var;
                                                o59Var3.n0 = RLottieNative.b(w2, o59Var3.e, null, null);
                                                hl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        o59 o59Var32 = o59Var3;
                                                        switch (b) {
                                                            case 0:
                                                                o59Var32.Z0 = false;
                                                                if (!o59Var32.W0 && o59Var32.X0) {
                                                                    o59Var32.x(true);
                                                                    return;
                                                                }
                                                                o59Var32.g();
                                                                o59Var32.D();
                                                                o59Var32.s();
                                                                return;
                                                            default:
                                                                o59Var32.W0 = false;
                                                                if (!o59Var32.Z0 && o59Var32.X0) {
                                                                    o59Var32.x(true);
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        yq3.q(this.a6).v(this);
                    }
                    if (D0 >= 0 && D0 < o0.documents.size()) {
                        if (!z && this.Q5.N3() && (oe7Var = (oe7) ef7.s1(this.a6).B3.get(C0)) != null && oe7Var.b == D0) {
                            o59Var.N(oe7Var.a, this.Cb);
                        }
                        TLRPC.Document document2 = o0.documents.get(Math.max(D0, 0));
                        zc4.H(this.a6);
                        File K2 = zc4.K(document2, null, true, true);
                        if (o59Var.V0 == null && !o59Var.W0) {
                            final String w22 = hl.w2(K2, 0);
                            if (TextUtils.isEmpty(w22)) {
                                yq3.q(this.a6).a(zc4.s(null, document2), this.Q5, this);
                                zc4.H(this.a6).Y(document2, o0, 1, 1);
                                this.Q5.n1 = false;
                            } else {
                                if (z && o59Var.R == null && o59Var.S == null && o59Var.Q == null) {
                                    o59Var.K = (byte) 2;
                                    o59Var.Y0 = true;
                                }
                                o59Var.W0 = true;
                                Utilities.e.c(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final o59 o59Var2 = o59Var;
                                                String str = w22;
                                                if (o59Var2.X0) {
                                                    hl.d3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            o59 o59Var32 = o59Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    o59Var32.Z0 = false;
                                                                    if (!o59Var32.W0 && o59Var32.X0) {
                                                                        o59Var32.x(true);
                                                                        return;
                                                                    }
                                                                    o59Var32.g();
                                                                    o59Var32.D();
                                                                    o59Var32.s();
                                                                    return;
                                                                default:
                                                                    o59Var32.W0 = false;
                                                                    if (!o59Var32.Z0 && o59Var32.X0) {
                                                                        o59Var32.x(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                o59Var2.V0 = RLottieNative.b(str, null, null, null);
                                                if (o59Var2.V0 != null) {
                                                    i3 = o59Var2.V0.a[0];
                                                }
                                                if (o59Var2.V0 != null) {
                                                    int i4 = o59Var2.V0.a[1];
                                                }
                                                hl.d3(new yg7(o59Var2, i3, (byte) 12));
                                                return;
                                            default:
                                                final o59 o59Var3 = o59Var;
                                                o59Var3.n0 = RLottieNative.b(w22, o59Var3.e, null, null);
                                                hl.d3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        o59 o59Var32 = o59Var3;
                                                        switch (b) {
                                                            case 0:
                                                                o59Var32.Z0 = false;
                                                                if (!o59Var32.W0 && o59Var32.X0) {
                                                                    o59Var32.x(true);
                                                                    return;
                                                                }
                                                                o59Var32.g();
                                                                o59Var32.D();
                                                                o59Var32.s();
                                                                return;
                                                            default:
                                                                o59Var32.W0 = false;
                                                                if (!o59Var32.Z0 && o59Var32.X0) {
                                                                    o59Var32.x(true);
                                                                    return;
                                                                }
                                                                return;
                                                        }
                                                    }
                                                });
                                                return;
                                        }
                                    }
                                });
                            }
                        }
                        yq3.q(this.a6).v(this);
                        this.Q5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        fc2 fc2Var;
        ArrayList arrayList;
        zb2 zb2Var = this.fb;
        int i2 = 0;
        if (zb2Var != null && zb2Var.i2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.Q5.D == 16) {
                this.fb.a2(this, this.S3, this.T3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            zb2 zb2Var2 = this.fb;
            if (zb2Var2 != null) {
                if (this.Q5.D == 16) {
                    zb2Var2.u(this, 0.0f, 0.0f);
                } else {
                    zb2Var2.a2(this, this.S3, this.T3);
                }
            }
        } else {
            if (i == 2131296265) {
                zb2 zb2Var3 = this.fb;
                if (zb2Var3 != null) {
                    TLRPC.Chat chat = this.Ha;
                    if (chat != null) {
                        fc2Var = this;
                        zb2Var3.T1(fc2Var, chat, this.Q5.k.fwd_from.channel_post, this.h1, this.i1, false);
                    } else {
                        fc2Var = this;
                        TLRPC.User user = fc2Var.Fa;
                        if (user != null) {
                            zb2Var3.W(fc2Var, user, fc2Var.h1, fc2Var.i1);
                        } else if (fc2Var.Ia != null) {
                            zb2Var3.N0(fc2Var);
                        }
                    }
                }
            } else {
                fc2Var = this;
                if (i == 2131296270) {
                    zb2 zb2Var4 = fc2Var.fb;
                    if (zb2Var4 != null) {
                        zb2Var4.G(fc2Var);
                    }
                } else if (i == 2131296263 && fc2Var.fb != null && (arrayList = fc2Var.Q5.B2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        x67 x67Var = (x67) obj;
                        if (x67Var.O) {
                            fc2Var.fb.n1(x67Var);
                            break;
                        }
                    }
                }
            }
            if ((!a77.Q4(fc2Var.Q5.k) || fc2Var.Q5.g4() || (fc2Var.Q5.I3() && MediaController.z().H(fc2Var.Q5))) && fc2Var.F4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        fc2Var = this;
        if (!a77.Q4(fc2Var.Q5.k)) {
        }
        return true;
    }

    @Override
    public final boolean q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.q():boolean");
    }

    public void q1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Lb;
        float f2 = 1.0f;
        l89 l89Var = this.O;
        if (z2) {
            l89Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.V4 && m2()) {
            if (l89Var.a > 0.0f) {
                z();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (l89Var.a > 0.0f ? 1 : (l89Var.a == 0.0f ? 0 : -1));
            mc2 mc2Var = this.vb;
            if (i <= 0 && mc2Var.x0 && this.M == null && !this.Lb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + mc2Var.j0);
                l89Var.A = 0.0f;
                l89Var.B = false;
                if (mc2Var.h) {
                    f2 = mc2Var.L1;
                }
                l89Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                l89Var.A = 0.0f;
                l89Var.B = false;
                if (mc2Var.h) {
                    f2 = mc2Var.L1;
                }
                l89Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final void q3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            gl7 gl7Var = this.Nc;
            mc2 mc2Var = this.vb;
            if (gl7Var != null && gl7Var.h) {
                this.Vc = 0.0f;
            } else {
                float f = i2 + i4 + mc2Var.j0;
                this.Vc = f - ((int) f);
            }
            drawable.setBounds((int) (i + mc2Var.h0), (int) (i2 + mc2Var.k0), (int) (i + i3 + mc2Var.i0), (int) (i2 + i4 + mc2Var.j0));
            if (drawable == this.L6) {
                this.I8.set(drawable.getBounds());
            }
        }
    }

    public final int r0(a77 a77Var, v67 v67Var, boolean z) {
        v67 v67Var2 = v67Var;
        nl nlVar = this.U0;
        nlVar.p0 = true;
        ImageReceiver imageReceiver = this.A7;
        imageReceiver.p0 = true;
        ImageReceiver imageReceiver2 = this.T7;
        imageReceiver2.p0 = true;
        ImageReceiver imageReceiver3 = this.F7;
        imageReceiver3.p0 = true;
        int i = 0;
        if (v67Var2 != null) {
            ArrayList arrayList = v67Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != v67Var2.f.size()) {
                    v67Var2.a();
                }
                this.ud = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    a77 a77Var2 = (a77) arrayList.get(i);
                    s67 d = v67Var2.d(a77Var2);
                    if (d != null && (d.l & 1) != 0) {
                        y3(a77Var2, v67Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.p3)) {
                            S3();
                            this.ud = (int) (i2 + this.t3);
                            this.vd = this.m3;
                        }
                        i2 = this.v0 + this.x0 + i2;
                    }
                    i++;
                    v67Var2 = v67Var;
                }
                return i2;
            }
        }
        y3(a77Var, v67Var, false, false, false, false);
        nlVar.p0 = false;
        imageReceiver.p0 = false;
        imageReceiver2.p0 = false;
        imageReceiver3.p0 = false;
        S3();
        return this.v0 + this.x0;
    }

    public final boolean r1(Canvas canvas) {
        boolean z = this.Lb;
        float f = 1.0f;
        l89 l89Var = this.O;
        if (z) {
            l89Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.V4 || !m2()) {
            return false;
        }
        if (l89Var.a > 0.0f) {
            z();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (l89Var.a > 0.0f ? 1 : (l89Var.a == 0.0f ? 0 : -1));
        mc2 mc2Var = this.vb;
        if (i <= 0 && mc2Var.x0 && this.M == null && !this.Lb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + mc2Var.j0);
            if (mc2Var.h) {
                f = mc2Var.L1;
            }
            l89Var.e(canvas, f);
            canvas.restore();
        } else {
            if (mc2Var.h) {
                f = mc2Var.L1;
            }
            l89Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final void r2() {
        zb2 zb2Var = this.fb;
        if (zb2Var != null && zb2Var.h()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void r3() {
        this.y6 = true;
        this.z6 = 1000;
        this.B6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void requestLayout() {
        if (this.C0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(fc2 fc2Var) {
        if (fc2Var == null) {
            return;
        }
        fc2Var.f6 = this.f6;
        fc2Var.s6 = this.s6;
        fc2Var.h6 = this.h6;
        fc2Var.i6 = this.i6;
        fc2Var.j6 = this.j6;
        fc2Var.k6 = this.k6;
        fc2Var.l6 = this.l6;
        fc2Var.m6 = this.m6;
        fc2Var.n6 = this.n6;
        fc2Var.o6 = this.o6;
        fc2Var.p6 = this.p6;
        fc2Var.q6 = this.q6;
        fc2Var.t6 = this.t6;
        fc2Var.u6 = this.u6;
        fc2Var.v6 = this.v6;
        fc2Var.W6 = this.W6;
        fc2Var.X6 = this.X6;
        fc2Var.Y6 = this.Y6;
        fc2Var.Z6 = this.Z6;
        fc2Var.a7 = this.a7;
    }

    public final void s1(Canvas canvas, wo9 wo9Var, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (wo9Var != null && f > 0.0f && wo9Var.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.o0, this.u0);
            wo9Var.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean s2() {
        if (this.u4.a <= 0 && this.O.p) {
            a77 a77Var = this.Q5;
            if (a77Var == null || !a77Var.t1) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void s3(byte[] bArr) {
        a77 a77Var = this.R5;
        if (a77Var == null) {
            a77Var = this.Q5;
        }
        if (a77Var == null) {
            this.o3 = null;
            return;
        }
        a59 a59Var = this.o3;
        if (a59Var == null || !a59Var.f || !Arrays.equals(a59Var.g, bArr)) {
            this.o3 = new a59(this, a77Var.e1(), bArr);
        }
        this.B0 = true;
    }

    public void setAllowAssistant(boolean z) {
        this.K6 = z;
    }

    @Override
    public void setAlpha(float f) {
        boolean z;
        boolean z2 = false;
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (getAlpha() == 1.0f) {
            z2 = true;
        }
        if (z != z2) {
            invalidate();
        }
        if (this.tb) {
            this.ub = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        s67 s67Var = this.M;
        if ((s67Var != null && (s67Var.c != 0 || s67Var.a != 0)) || ((this.y && !a77.Q4(this.Q5.k)) || this.Q7 == null || this.R7 == null)) {
            s67 s67Var2 = this.M;
            if (s67Var2 != null) {
                int i = s67Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.O.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.xd != f) {
            this.xd = f;
            d4();
        }
    }

    public void setAvatar(a77 a77Var) {
        if (a77Var != null) {
            if (!this.G6 && !g2()) {
                this.ya = null;
                return;
            }
            Drawable drawable = a77Var.m2;
            ImageReceiver imageReceiver = this.A7;
            if (drawable != null) {
                imageReceiver.g0(drawable);
                return;
            }
            TLRPC.User user = this.wa;
            rb0 rb0Var = this.B7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.ya = userProfilePhoto.photo_small;
                } else {
                    this.ya = null;
                }
                rb0Var.q(user);
                imageReceiver.V(this.wa, rb0Var, null, oa6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.xa;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.ya = chatPhoto.photo_small;
                } else {
                    this.ya = null;
                }
                if (chat.signature_profiles && a77.B0(a77Var.k) != 1271266957) {
                    long n = ig3.n(a77Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = a77Var.K1;
                    if (i >= 0) {
                        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(n));
                        rb0Var.q(X1);
                        imageReceiver.U(X1, rb0Var, null);
                        return;
                    }
                    TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(-n));
                    rb0Var.p(M0);
                    imageReceiver.U(M0, rb0Var, null);
                    return;
                }
                rb0Var.p(this.xa);
                imageReceiver.U(this.xa, rb0Var, null);
            } else if (a77Var.q4()) {
                TLRPC.Photo photo = a77Var.V0;
                if (photo != null) {
                    imageReceiver.d0(mp5.i(zc4.x(photo.sizes, hl.M(50.0f), false, null, true), a77Var.V0), "50_50", rb0Var, null, null, 0);
                }
            } else {
                this.ya = null;
                rb0Var.j(a77Var.Z0(), null, null, null);
                imageReceiver.d0(null, null, rb0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.setBackgroundTopY(boolean):void");
    }

    public void setDelegate(zb2 zb2Var) {
        this.fb = zb2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.k1 != z) {
            this.k1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.y = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.K0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.Q8 != z) {
            this.Q8 = z;
            boolean z2 = this.b6;
            this.b6 = true;
            invalidate();
            this.b6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.x6 != z) {
            this.x6 = z;
            if (z) {
                this.o3 = null;
                this.y6 = false;
                this.z6 = 0;
            } else {
                this.B6 = System.currentTimeMillis();
                this.y6 = true;
                this.z6 = 300;
            }
            X3();
            if (this.C4) {
                this.E4.o = A2();
            } else {
                this.D4.p = A2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        x3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        w41 w41Var = this.H2;
        if (w41Var == null) {
            w41Var = new w41(this);
            this.H2 = w41Var;
        }
        this.G2 = z;
        w41Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.Rc = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.n0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.b6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.P0 = true;
    }

    public void setMessageObjectInternal(defpackage.a77 r67) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.setMessageObjectInternal(a77):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.Qc = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        X3();
        if (this.C4) {
            this.E4.o = A2();
        } else {
            this.D4.p = A2();
        }
        invalidate();
    }

    public void setResourcesProvider(trb trbVar) {
        this.dc = trbVar;
        RadialProgress2 radialProgress2 = this.Q0;
        if (radialProgress2 != null) {
            radialProgress2.F = trbVar;
        }
        RadialProgress2 radialProgress22 = this.R0;
        if (radialProgress22 != null) {
            radialProgress22.F = trbVar;
        }
        bs9 bs9Var = this.d3;
        if (bs9Var != null) {
            bs9Var.n = trbVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.zd = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        se4.a(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.O.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.mb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.Yc != z) {
            this.Yc = z;
            r2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.wd != f) {
            this.wd = f;
            d4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.gc;
            if (i >= arrayList.size()) {
                break;
            }
            ((hta) arrayList.get(i)).invalidateSelf();
            i++;
        }
        y67 y67Var = this.m3;
        if (y67Var != null && y67Var.e != null) {
            for (int i2 = 0; i2 < this.m3.e.size(); i2++) {
                x67 x67Var = (x67) this.m3.e.get(i2);
                for (int i3 = 0; i3 < x67Var.y.size(); i3++) {
                    ((hta) x67Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().B2 != null) {
            for (int i4 = 0; i4 < getMessageObject().B2.size(); i4++) {
                x67 x67Var2 = (x67) getMessageObject().B2.get(i4);
                for (int i5 = 0; i5 < x67Var2.y.size(); i5++) {
                    ((hta) x67Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.k4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        a77 a77Var = this.Q5;
        if (a77Var != null && imageReceiver == this.U0 && a77Var.J2()) {
            this.fb.T(this.Q5);
        }
    }

    public final void t0(fc2 fc2Var) {
        gta gtaVar;
        if (fc2Var != null && (gtaVar = fc2Var.da) != null) {
            int i = (Integer) gtaVar.k.get(fc2Var);
            if (i == null) {
                i = 0;
            }
            this.ea = i;
            gta gtaVar2 = this.da;
            if (gtaVar2 != null) {
                gtaVar2.k.put(this, i);
            }
        }
    }

    public final void t1(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i;
        float f7;
        float f8;
        float f9;
        float f10;
        if (this.Mb) {
            f = hl.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.z().H(this.Q5) && MediaController.z().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.Ub) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = this.Ob;
        if (z) {
            if (f11 != 1.0f) {
                float f12 = f11 + 0.07272727f;
                this.Ob = f12;
                if (f12 > 1.0f) {
                    this.Ob = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f11 != 0.0f) {
            float f13 = f11 - 0.10666667f;
            this.Ob = f13;
            if (f13 < 0.0f) {
                this.Ob = 0.0f;
            } else {
                invalidate();
            }
        }
        float f14 = this.Pb;
        if (z2) {
            if (f14 != 1.0f) {
                float f15 = f14 + 0.10666667f;
                this.Pb = f15;
                if (f15 > 1.0f) {
                    this.Pb = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f14 != 0.0f) {
            float f16 = f14 - 0.10666667f;
            this.Pb = f16;
            if (f16 < 0.0f) {
                this.Pb = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = hl.H.getInterpolation(this.Ob);
        } else {
            f2 = this.Ob;
        }
        mc2 mc2Var = this.vb;
        if (mc2Var.l2) {
            boolean z3 = this.Mb;
            float f17 = mc2Var.L1;
            if (!z3) {
                f17 = 1.0f - f17;
            }
            f = hl.M(4.0f) * f17;
        }
        float M = (hl.M(16.0f) * f2) + f;
        int i2 = (this.Ob > 0.0f ? 1 : (this.Ob == 0.0f ? 0 : -1));
        nl nlVar = this.U0;
        if (i2 > 0) {
            float f18 = nlVar.N0 / 2.0f;
            er9 er9Var = xrb.um;
            if (er9Var == null) {
                er9Var = new er9((byte) 1, false);
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, fn2.o(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                er9Var.b = radialGradient;
                Paint paint = new Paint();
                er9Var.c = paint;
                er9Var.d = new Matrix();
                paint.setShader(radialGradient);
                xrb.um = er9Var;
            }
            float r = nlVar.r();
            float s = nlVar.s();
            float f19 = this.Ob;
            Paint paint2 = (Paint) er9Var.c;
            f5 = 255.0f;
            Matrix matrix = (Matrix) er9Var.d;
            f3 = 2.0f;
            f4 = 0.10666667f;
            if (((int) r) + (((int) s) << 12) + (((int) f18) << 24) != 0) {
                matrix.reset();
                float f20 = f18 / 100.0f;
                matrix.setTranslate(r, s);
                matrix.preScale(f20, f20);
                ((RadialGradient) er9Var.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f19 * 255.0f));
            canvas.drawCircle(r, s, f18, paint2);
        } else {
            f3 = 2.0f;
            f4 = 0.10666667f;
            f5 = 255.0f;
        }
        float O = hl.O(1.5f) + nlVar.L0 + M;
        float O2 = hl.O(1.5f) + nlVar.M0 + M;
        float w = (nlVar.w() - hl.O(1.5f)) - M;
        float x = (nlVar.x() - hl.O(1.5f)) - M;
        RectF rectF = this.c4;
        rectF.set(O, O2, w, x);
        if (this.Nb == 1.0f && (this.R1 || getVideoTranscriptionProgress() <= 0.0f)) {
            i = -1;
        } else {
            int alpha = xrb.k2.getAlpha();
            Paint paint3 = xrb.k2;
            float f21 = this.Nb;
            if (!this.R1) {
                f6 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f6 = 1.0f;
            }
            paint3.setAlpha((int) (f21 * f6 * alpha));
            i = alpha;
        }
        qic qicVar = this.bc;
        if (qicVar != null && qicVar.j) {
            float f22 = nlVar.L0;
            float f23 = nlVar.M0;
            qicVar.setBounds((int) f22, (int) f23, (int) (f22 + nlVar.N0), (int) (f23 + nlVar.O0));
            this.bc.draw(canvas);
        }
        int alpha2 = xrb.k2.getAlpha();
        float strokeWidth = xrb.k2.getStrokeWidth();
        if (this.Nb == 1.0f) {
            f7 = this.Q5.b0;
        } else {
            f7 = this.Xb;
        }
        if (f2 > 0.0f) {
            float width = rectF.width() / f3;
            xrb.k2.setStrokeWidth((0.5f * strokeWidth * this.Ob) + strokeWidth);
            xrb.k2.setAlpha((int) (alpha2 * this.Ob * 0.3f));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, xrb.k2);
            xrb.k2.setAlpha(alpha2);
            double d = ((-360.0f) * f7) + 180.0f;
            f8 = 0.0f;
            float f24 = f2;
            double d2 = width;
            this.Sb = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
            this.Tb = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            xrb.m2.setColor(-1);
            Paint paint4 = xrb.m2;
            float min = Math.min(1.0f, f24) * f5;
            if (!this.R1) {
                f10 = 1.0f - getVideoTranscriptionProgress();
            } else {
                f10 = 1.0f;
            }
            paint4.setAlpha((int) (min * f10));
            canvas.drawCircle(this.Sb, this.Tb, (hl.M(3.0f) * this.Pb) + (hl.M(5.0f) * f24) + hl.M(3.0f), xrb.m2);
        } else {
            f8 = 0.0f;
        }
        float f25 = this.Wb;
        if (f25 != f8) {
            float f26 = f25 - f4;
            this.Wb = f26;
            if (f26 < f8) {
                f9 = f8;
                this.Wb = f9;
            } else {
                f9 = f8;
                invalidate();
            }
        } else {
            f9 = f8;
        }
        if (this.Wb != f9) {
            if (i == -1) {
                i = xrb.k2.getAlpha();
            }
            float f27 = alpha2;
            xrb.k2.setAlpha((int) ((1.0f - this.Wb) * f27));
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, xrb.k2);
            xrb.k2.setAlpha((int) (f27 * this.Wb));
            canvas.drawArc(rectF, -90.0f, this.Vb * 360.0f, false, xrb.k2);
            i = i;
        } else {
            canvas.drawArc(rectF, -90.0f, f7 * 360.0f, false, xrb.k2);
        }
        if (i != -1) {
            xrb.k2.setAlpha(i);
        }
        xrb.k2.setStrokeWidth(strokeWidth);
    }

    public final void t2() {
        if (this.L != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void t3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        a77 a77Var = this.R5;
        if (a77Var == null) {
            a77Var = this.Q5;
        }
        this.B0 = false;
        ArrayList arrayList = this.x4;
        if (a77Var != null && a77Var.k.message != null && characterStyle != null) {
            if (this.m3 != null && !TextUtils.isEmpty(a77Var.z)) {
                CharSequence charSequence = a77Var.z;
                if (charSequence instanceof Spannable) {
                    Spanned spanned = (Spanned) charSequence;
                    CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, spanned.length(), CharacterStyle.class);
                    if (characterStyleArr != null && characterStyleArr.length > 0) {
                        for (CharacterStyle characterStyle2 : characterStyleArr) {
                            if (characterStyle2 == characterStyle) {
                                i4 = spanned.getSpanStart(characterStyle);
                                i3 = spanned.getSpanEnd(characterStyle);
                                break;
                            }
                        }
                    }
                    i3 = -1;
                    i4 = -1;
                    if (i4 >= 0 && i3 >= 0) {
                        int i5 = i3 - i4;
                        for (int i6 = 0; i6 < this.m3.e.size(); i6++) {
                            x67 x67Var = (x67) this.m3.e.get(i6);
                            if (i4 >= x67Var.n && i4 < x67Var.r) {
                                this.A0 = i6;
                                this.B0 = false;
                                j3();
                                try {
                                    l86 c3 = c3();
                                    c3.d(x67Var.e, i4, 0.0f);
                                    x67Var.e.getSelectionPath(i4, i3, c3);
                                    if (i3 >= x67Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.m3.e.size(); i7++) {
                                            x67 x67Var2 = (x67) this.m3.e.get(i7);
                                            int i8 = x67Var2.r - x67Var2.n;
                                            l86 c32 = c3();
                                            c32.d(x67Var2.e, 0, x67Var2.w);
                                            x67Var2.e.getSelectionPath(0, i3 - x67Var2.n, c32);
                                            if (i3 < (x67Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = a77Var.v;
            if ((charSequence2 instanceof Spanned) && a77Var.B2 != null) {
                Spanned spanned2 = (Spanned) charSequence2;
                CharacterStyle[] characterStyleArr2 = (CharacterStyle[]) spanned2.getSpans(0, spanned2.length(), CharacterStyle.class);
                if (characterStyleArr2 != null && characterStyleArr2.length > 0) {
                    for (CharacterStyle characterStyle3 : characterStyleArr2) {
                        if (characterStyle3 == characterStyle) {
                            i2 = spanned2.getSpanStart(characterStyle);
                            i = spanned2.getSpanEnd(characterStyle);
                            break;
                        }
                    }
                }
                i = -1;
                i2 = -1;
                if (i2 >= 0 && i >= 0) {
                    int i9 = i - i2;
                    for (int i10 = 0; i10 < a77Var.B2.size(); i10++) {
                        x67 x67Var3 = (x67) a77Var.B2.get(i10);
                        if (i2 >= x67Var3.n && i2 < x67Var3.r) {
                            this.A0 = i10;
                            this.B0 = false;
                            j3();
                            try {
                                l86 c33 = c3();
                                c33.d(x67Var3.e, i2, 0.0f);
                                x67Var3.e.getSelectionPath(i2, i, c33);
                                if (i >= x67Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < a77Var.B2.size(); i11++) {
                                        x67 x67Var4 = (x67) a77Var.B2.get(i11);
                                        int i12 = x67Var4.r - x67Var4.n;
                                        l86 c34 = c3();
                                        c34.d(x67Var4.e, 0, x67Var4.w);
                                        x67Var4.e.getSelectionPath(0, i - x67Var4.n, c34);
                                        if (i < (x67Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                            invalidate();
                            return;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.A0 = -1;
                this.B0 = false;
                j3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.A0 = -1;
            this.B0 = false;
            j3();
            invalidate();
        }
    }

    public final void u0(fc2 fc2Var) {
        fc2Var.D3(this.Dc, this.Fc, this.Gc, this.Hc, this.Ic, this.L0, this.M0, this.qb, this.rb, this.Ec);
    }

    public final void u1(Canvas canvas, Integer num, float f, boolean z) {
        s67 s67Var = this.M;
        if (s67Var != null) {
            int i = s67Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        l89 l89Var = this.O;
        l89Var.getClass();
        l89Var.A = f;
        l89Var.B = z;
        l89Var.d(canvas, this.vb.L1, num);
    }

    public final boolean u2() {
        v67 v67Var;
        if (v2() && (v67Var = this.L) != null && this.M != null && !v67Var.b && !v67Var.i) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        a77 a77Var = this.R5;
        if (a77Var == null) {
            a77Var = this.Q5;
        }
        if (a77Var == null) {
            this.o3 = null;
            return;
        }
        a59 a59Var = this.o3;
        if (a59Var == null || !a59Var.e || a59Var.c != (-i)) {
            this.o3 = new a59(this, a77Var.e1(), i);
        }
        this.B0 = true;
    }

    public final void v0() {
        if (this.k7 == null) {
            this.k7 = new ImageReceiver[3];
            this.l7 = new rb0[3];
            this.m7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.k7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.k7[i].q0(hl.M(12.0f));
                    this.l7[i] = new rb0((trb) null);
                    this.l7[i].s(hl.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void v1(qt1 qt1Var, Canvas canvas, int i, Integer num, float f) {
        s67 s67Var = this.M;
        if (s67Var != null) {
            int i2 = s67Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        l89 l89Var = this.O;
        l89Var.getClass();
        l89Var.A = f;
        l89Var.f(qt1Var, canvas, i, num);
    }

    public final boolean v2() {
        a77 a77Var;
        if (w2() && (a77Var = this.Q5) != null && !a77Var.O3()) {
            return true;
        }
        return false;
    }

    public final void v3(String str) {
        w3(false, -1, str, false);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        hf0 hf0Var;
        vk8 vk8Var;
        gk8 gk8Var;
        ac2 ac2Var;
        ac2 ac2Var2;
        ac2 ac2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.J2;
            if (drawable != drawableArr[0] && drawable != this.y3 && drawable != drawableArr[1]) {
                ic2 ic2Var = this.Y0;
                if (ic2Var != null) {
                    hf0Var = ic2Var.x;
                } else {
                    hf0Var = null;
                }
                if (drawable == hf0Var || drawable == this.V2 || drawable == this.Xa || ((drawable != null && (((ac2Var = this.uc) != null && drawable == ac2Var.k) || (((ac2Var2 = this.vc) != null && drawable == ac2Var2.k) || ((ac2Var3 = this.bd) != null && drawable == ac2Var3.k)))) || ((this.O != null && (drawable instanceof hn)) || (drawable instanceof dd6)))) {
                    return true;
                }
                lc2 lc2Var = this.x2;
                if (lc2Var == null || (gk8Var = lc2Var.l) == null || (drawable != gk8Var && drawable != gk8Var.a)) {
                    ArrayList arrayList = this.Q4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ec2 ec2Var = (ec2) obj;
                        if (ec2Var.w != drawable && ((vk8Var = ec2Var.x) == null || (drawable != vk8Var && drawable != vk8Var.a && drawable != vk8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final void w(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.w(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final int w0(int i, a77 a77Var) {
        TLRPC.Document F0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        pb2 pb2Var;
        pb2 pb2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = a77Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            F0 = messageMedia.document;
            this.N1 = F0;
        } else if (a77Var.D == 0) {
            TLRPC.MessageMedia n1 = a77.n1(a77Var.k);
            if (n1 == null) {
                webPage = null;
            } else {
                webPage = n1.webpage;
            }
            if (webPage == null) {
                F0 = null;
            } else {
                F0 = webPage.document;
            }
            this.N1 = F0;
        } else {
            F0 = a77Var.F0();
            this.N1 = F0;
        }
        int i4 = 0;
        if (F0 != null) {
            double d = 0.0d;
            if (a77.P4(F0)) {
                F1();
                this.M1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.N1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.N1.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = hl.a;
                xrb.N2.measureText("00:00");
                this.V6 = i3 - hl.M(18.0f);
                Z2(a77Var);
                int M = hl.M(174.0f) + this.N9;
                if (!this.R1) {
                    this.b7 = Math.min(i3, M + ((int) Math.ceil(xrb.N2.measureText(hl.h0((int) d, true, false)))));
                }
                this.E4.m = a77Var;
                return 0;
            } else if (a77.J4(this.N1)) {
                this.M1 = (byte) 4;
                if (!a77Var.l5()) {
                    W3();
                    String j0 = hl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(xrb.C2.measureText(j0));
                    this.e3 = new StaticLayout(j0, xrb.C2, this.f3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (a77.J3(this.N1)) {
                F1();
                this.M1 = (byte) 5;
                int M2 = i3 - hl.M(92.0f);
                if (M2 < 0) {
                    M2 = hl.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(a77Var.y1(true).replace('\n', ' '), xrb.O2, i6 - hl.M(12.0f), truncateAt);
                pb2 pb2Var3 = this.K4;
                TextPaint textPaint = xrb.O2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                pb2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.d.getLineCount() > 0) {
                    this.K4.e = -((int) Math.ceil(pb2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.K4.d.getLineWidth(0);
                    if (hl.M(104.0f) + lineWidth > this.b7) {
                        this.b7 = hl.M(104.0f) + lineWidth;
                    }
                }
                this.K4.f = new StaticLayout(TextUtils.ellipsize(a77Var.w1(true).replace('\n', ' '), xrb.P2, i6, truncateAt), xrb.P2, i6, alignment, 1.0f, 0.0f, false);
                if (this.K4.f.getLineCount() > 0) {
                    this.K4.g = -((int) Math.ceil(pb2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.K4.f.getLineWidth(0);
                    if (hl.M(104.0f) + lineWidth2 > this.b7) {
                        this.b7 = hl.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.N1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.N1.attributes.get(i4);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(xrb.N2.measureText(hl.l0(i7, i7)));
                this.V6 = this.b7 - hl.M(28.0f);
                return ceil;
            } else if (a77.s3(this.N1, a77Var.z2())) {
                this.M1 = (byte) 2;
                if (!a77Var.l5()) {
                    String M0 = xd6.M0(2131753956, "AttachGif");
                    this.C3 = (int) Math.ceil(xrb.C2.measureText(M0));
                    TextPaint textPaint2 = xrb.C2;
                    int i8 = this.C3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.x3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = hl.j0(this.N1.size, false, false);
                    this.f3 = (int) Math.ceil(xrb.C2.measureText(j02));
                    this.e3 = new StaticLayout(j02, xrb.C2, this.f3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.N1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.N1.mime_type.toLowerCase().startsWith("video/mp4"))) || a77.W2(this.N1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.O1 = z;
                if (!z) {
                    i3 += hl.M(30.0f);
                }
                int i9 = i3;
                this.M1 = (byte) 1;
                String C = zc4.C(this.N1);
                if (C.length() == 0) {
                    C = xd6.M0(2131753960, "AttachDocument");
                }
                StaticLayout c = i4b.c(C, xrb.G2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.e3 = c;
                this.g3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.e3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.e3.getLineWidth(i11)));
                        this.g3 = Math.max(this.g3, (int) Math.ceil(-this.e3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.g3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - hl.M(30.0f), (int) Math.ceil(xrb.C2.measureText("000.0 mm / ".concat(hl.j0(this.N1.size, false, false)))));
                this.C3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(hl.j0(this.N1.size, false, false) + " " + zc4.B(this.N1), xrb.C2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.C3 < 0) {
                        this.C3 = hl.M(10.0f);
                    }
                    this.x3 = new StaticLayout(ellipsize2, xrb.C2, this.C3 + hl.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                if (this.O1) {
                    this.e4 = zc4.x(a77Var.p0, 320, false, null, false);
                    this.f4 = zc4.x(a77Var.p0, 40, false, null, false);
                    if (this.Q5.x3() || (yq3.q(this.a6).l() & 1) == 0) {
                        this.e4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.e4;
                    if (photoSize2 != null && photoSize2 != this.f4) {
                        BitmapDrawable bitmapDrawable = this.Q5.I1;
                        if (bitmapDrawable != null) {
                            this.f4 = null;
                            this.g4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.e4 = null;
                        nl nlVar = this.U0;
                        nlVar.G0 = true;
                        nlVar.H0 = true;
                    }
                    this.h4 = "86_86_b";
                    this.U0.Z(mp5.f(photoSize, a77Var.n0), "86_86", mp5.f(this.f4, a77Var.n0), this.h4, this.g4, 0L, null, a77Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, RectF rectF, float f) {
        String str;
        z();
        if (this.U8) {
            str = "paintChatActionBackgroundSelected";
        } else {
            str = "paintChatActionBackground";
        }
        canvas.drawRoundRect(rectF, f, f, c2(str));
        if (i2()) {
            canvas.drawRoundRect(rectF, f, f, xrb.h2);
        }
    }

    public final boolean w2() {
        a77 a77Var = this.Q5;
        if (a77Var != null) {
            return a77Var.P2();
        }
        return xrb.g1(this.dc);
    }

    public final boolean w3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.w3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean x() {
        if (this.Q5.t2() && !this.Q5.O0 && this.Z9 == 0.0f && this.V0.n() != null) {
            return false;
        }
        return true;
    }

    public final void x1(Canvas canvas, boolean z) {
        float f;
        float f2;
        boolean z2;
        int i;
        float f3;
        float M;
        float f4;
        v67 v67Var;
        if ((!this.Q8 || z) && this.R8 != 0) {
            s67 s67Var = this.M;
            if (s67Var == null || (v67Var = this.L) == null || !v67Var.i || s67Var.h) {
                boolean O3 = this.Q5.O3();
                mc2 mc2Var = this.vb;
                if (O3) {
                    float M2 = mc2Var.j1 - hl.M(40.0f);
                    this.d9 = M2;
                    v67 v67Var2 = this.L;
                    if (v67Var2 != null) {
                        this.d9 = (v67Var2.m.e - this.xd) + M2;
                    }
                } else {
                    float M3 = hl.M(8.0f) + mc2Var.k1;
                    this.d9 = M3;
                    v67 v67Var3 = this.L;
                    if (v67Var3 != null) {
                        this.d9 = (v67Var3.m.g - this.xd) + M3;
                    }
                    if (v2()) {
                        this.d9 = Math.min(this.d9, getCompactRight() - hl.M(32.0f));
                    }
                }
                float f5 = 0.0f;
                if (this.R8 == 4) {
                    this.e9 = hl.M(6.0f);
                } else {
                    float M4 = (this.e7 + mc2Var.j0) - hl.M(41.0f);
                    this.e9 = M4;
                    a77 a77Var = this.Q5;
                    if (a77Var.D == 19 && a77Var.v2 < this.O9) {
                        M4 -= hl.M(22.0f);
                        this.e9 = M4;
                    }
                    v67 v67Var4 = this.L;
                    if (v67Var4 != null) {
                        u67 u67Var = v67Var4.m;
                        float f6 = M4 + u67Var.h;
                        this.e9 = f6;
                        if (u67Var.j) {
                            this.e9 = f6 - getTranslationY();
                        }
                    }
                    if (this.Q5.N5()) {
                        l89 l89Var = this.O;
                        l89Var.getClass();
                        if (this.Lb) {
                            this.e9 -= (1.0f - getVideoTranscriptionProgress()) * l89Var.i(mc2Var.L1);
                        } else if (l89Var.a > 0.0f) {
                            this.e9 -= l89Var.i(mc2Var.L1);
                        }
                    }
                }
                if (this.R8 != 4) {
                    float M5 = ((this.e7 + mc2Var.j0) - hl.M(32.0f)) / 2.0f;
                    if (this.e9 < M5) {
                        this.e9 = M5;
                    }
                }
                if (this.Q5.D == 19) {
                    if (this.R8 == 3 && this.n7 != null) {
                        this.e9 = hl.M(18.0f);
                    } else {
                        this.e9 = 0.0f;
                    }
                }
                if (!this.Q5.O3() && this.Lb && !this.R1) {
                    if (this.G6) {
                        M = (hl.c3(this.X6, w2()) - hl.u) * 0.7f;
                    } else {
                        M = hl.M(50.0f);
                    }
                    if (this.Mb) {
                        f4 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f4 = 0.0f;
                    }
                    if (this.Mb) {
                        f5 = hl.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (mc2Var.l2) {
                        boolean z3 = this.Mb;
                        float f7 = mc2Var.L1;
                        if (!z3) {
                            f7 = 1.0f - f7;
                        }
                        f4 = (1.0f - getVideoTranscriptionProgress()) * f7 * M;
                        boolean z4 = this.Mb;
                        float f8 = mc2Var.L1;
                        if (!z4) {
                            f8 = 1.0f - f8;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f8 * hl.M(28.0f);
                    }
                    this.d9 -= f4;
                    this.e9 -= f5;
                    if (v2()) {
                        float compactRight = getCompactRight() - hl.M(32.0f);
                        this.d9 = hl.S1(Math.min(this.U0.w() + hl.M(8.0f), compactRight), Math.min(this.d9 + f4, compactRight), getVideoTranscriptionProgress());
                    }
                }
                this.S8 = true;
                if (this.R8 == 3) {
                    if (!this.y || a77.Q4(this.Q5.k)) {
                        U0(canvas, 1.0f);
                    }
                } else if (!rqa.l0) {
                    float f9 = this.d9;
                    float f10 = this.e9;
                    float M6 = hl.M(32.0f) + f9;
                    float f11 = this.e9;
                    if (this.T8 == 5) {
                        f = 64.0f;
                    } else {
                        f = 32.0f;
                    }
                    RectF rectF = this.c4;
                    rectF.set(f9, f10, M6, f11 + hl.M(f));
                    if (rectF.right >= getMeasuredWidth()) {
                        this.S8 = false;
                        return;
                    }
                    int i2 = (int) ((1.0f - this.E.e) * 255.0f);
                    if (i2 != 255) {
                        float f12 = this.d9;
                        f2 = 32.0f;
                        z2 = false;
                        i = canvas.saveLayerAlpha(f12, this.e9, hl.M(32.0f) + f12, this.e9 + hl.M(64.0f), i2);
                    } else {
                        f2 = 32.0f;
                        z2 = false;
                        i = -1;
                    }
                    z();
                    String str = "paintChatActionBackground";
                    if (this.R8 == 4 && this.T8 == 5 && this.U8) {
                        Path path = this.Z8;
                        if (path == null) {
                            this.Z8 = new Path();
                        } else {
                            path.rewind();
                        }
                        Path path2 = this.a9;
                        if (path2 == null) {
                            this.a9 = new Path();
                        } else {
                            path2.rewind();
                        }
                        boolean z5 = z2;
                        if (this.b9 == null) {
                            float[] fArr = new float[8];
                            this.b9 = fArr;
                            f3 = 2.0f;
                            float M7 = hl.M(16.0f);
                            fArr[3] = M7;
                            fArr[2] = M7;
                            fArr[1] = M7;
                            fArr[z5 ? 1 : 0] = M7;
                        } else {
                            f3 = 2.0f;
                        }
                        if (this.c9 == null) {
                            this.c9 = r3;
                            float M8 = hl.M(16.0f);
                            float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                        }
                        RectF rectF2 = hl.P;
                        float f13 = this.d9;
                        rectF2.set(f13, this.e9, hl.M(f2) + f13, this.e9 + hl.M(f2));
                        Path path3 = this.Z8;
                        float[] fArr3 = this.b9;
                        Path.Direction direction = Path.Direction.CW;
                        path3.addRoundRect(rectF2, fArr3, direction);
                        rectF2.set(this.d9, this.e9 + hl.M(f2), this.d9 + hl.M(f2), this.e9 + hl.M(64.0f));
                        this.a9.addRoundRect(rectF2, this.c9, direction);
                        byte b = this.X8;
                        Path path4 = this.Z8;
                        if (b == 4) {
                            canvas.drawPath(path4, c2("paintChatActionBackgroundSelected"));
                            canvas.drawPath(this.a9, c2("paintChatActionBackground"));
                        } else {
                            canvas.drawPath(path4, c2("paintChatActionBackground"));
                            canvas.drawPath(this.a9, c2("paintChatActionBackgroundSelected"));
                        }
                    } else {
                        f3 = 2.0f;
                        float M9 = hl.M(16.0f);
                        float M10 = hl.M(16.0f);
                        if (this.U8) {
                            str = "paintChatActionBackgroundSelected";
                        }
                        canvas.drawRoundRect(rectF, M9, M10, c2(str));
                    }
                    if (i2()) {
                        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), xrb.h2);
                    }
                    byte b2 = this.R8;
                    if (b2 == 2) {
                        Drawable b22 = b2("drawableGoIcon");
                        jf0.u(b22, (this.d9 + hl.M(16.0f)) - (b22.getIntrinsicWidth() / f3), (this.e9 + hl.M(16.0f)) - (b22.getIntrinsicHeight() / f3));
                        b22.draw(canvas);
                    } else {
                        float f14 = this.d9;
                        if (b2 == 4) {
                            int M11 = (int) (f14 + hl.M(16.0f));
                            int M12 = (int) (this.e9 + hl.M(16.0f));
                            Drawable b23 = b2("drawableCloseIcon");
                            int intrinsicWidth = b23.getIntrinsicWidth() / 2;
                            int intrinsicHeight = b23.getIntrinsicHeight() / 2;
                            b23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                            jf0.u(b23, this.d9 + hl.M(4.0f), this.e9 + hl.M(4.0f));
                            canvas.save();
                            canvas.scale(0.65f, 0.65f, b23.getBounds().centerX(), b23.getBounds().centerY());
                            b23.draw(canvas);
                            canvas.restore();
                            if (this.T8 == 5) {
                                Drawable b24 = b2("drawableMoreIcon");
                                int intrinsicWidth2 = b24.getIntrinsicWidth() / 2;
                                int intrinsicHeight2 = b24.getIntrinsicHeight() / 2;
                                b24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                                jf0.u(b24, this.d9 + hl.M(4.0f), this.e9 + hl.M(34.0f));
                                b24.draw(canvas);
                            }
                        } else {
                            int M13 = (int) (f14 + hl.M(16.0f));
                            int M14 = (int) (this.e9 + hl.M(16.0f));
                            Drawable b25 = b2("drawableShareIcon");
                            int intrinsicWidth3 = b25.getIntrinsicWidth() / 2;
                            int intrinsicHeight3 = b25.getIntrinsicHeight() / 2;
                            b25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                            jf0.u(b25, this.d9 + hl.M(4.0f), this.e9 + hl.M(4.0f));
                            b25.draw(canvas);
                        }
                    }
                    if (i != -1) {
                        canvas.restoreToCount(i);
                    }
                }
            }
        }
    }

    public final boolean x2() {
        a77 a77Var;
        int i;
        if (v2() && !this.F && (i = (a77Var = this.Q5).D) != 16 && i != 27 && !a77Var.g3() && !this.Q5.q4()) {
            a77 a77Var2 = this.Q5;
            if (a77Var2.G != null || a77Var2.Z0() != 0 || this.Q5.k.post) {
                s67 s67Var = this.M;
                if (s67Var == null || (s67Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void x3(float f, float f2, float f3, float f4) {
        nl nlVar = this.U0;
        nlVar.i0(f, f2, f3, f4);
        byte b = this.M1;
        if (b != 4 && b != 2) {
            return;
        }
        this.M3 = (int) (nlVar.L0 + hl.M(8.0f));
        int M = (int) (nlVar.M0 + hl.M(8.0f));
        this.N3 = M;
        int i = this.M3;
        int M2 = hl.M(24.0f) + this.N3;
        this.R0.p(i, M, hl.M(24.0f) + i, M2);
        this.K3 = (int) dp1.z(nlVar.N0, hl.M(48.0f), 2.0f, f);
        int z = (int) dp1.z(nlVar.O0, hl.M(48.0f), 2.0f, nlVar.M0);
        this.L3 = z;
        int i2 = this.K3;
        int i3 = this.L3;
        this.Q0.p(i2, z, hl.M(48.0f) + i2, hl.M(48.0f) + i3);
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.y():void");
    }

    public final void y0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.u2) {
            B0(0);
        }
        if (this.u2 && this.r2 == null) {
            this.D2 = hl.M(33.0f);
            CharSequence charSequence = this.z2;
            if (charSequence == null) {
                byte b = this.y2;
                if (b == 12) {
                    charSequence = xd6.M0(2131747527, null);
                } else if (b == 1) {
                    charSequence = xd6.M0(2131747531, null);
                } else if (b == 29) {
                    charSequence = xd6.M0(2131747528, null);
                } else if (b == 13) {
                    charSequence = xd6.M0(2131745321, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = xd6.M0(2131747505, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = xd6.M0(2131747535, null);
                } else if (b == 10) {
                    charSequence = xd6.M0(2131747532, null);
                } else if (b == 2) {
                    charSequence = xd6.M0(2131747519, null);
                } else if (b == 3) {
                    charSequence = xd6.M0(2131747506, null);
                } else if (b == 5) {
                    charSequence = xd6.M0(2131743200, null);
                } else if (b == 6) {
                    charSequence = xd6.M0(2131747533, null);
                } else if (b == 7) {
                    charSequence = xd6.M0(2131747503, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = xd6.M0(2131743011, null);
                    } else if (b == 14) {
                        charSequence = xd6.M0(2131743202, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = xd6.M0(2131752891, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = xd6.M0(2131747508, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = xd6.M0(2131743185, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = xd6.M0(2131753331, null);
                        } else if (b == 20) {
                            charSequence = xd6.M0(2131747523, null);
                        } else if (b == 21) {
                            charSequence = xd6.M0(2131754215, null);
                        } else if (b == 23) {
                            charSequence = xd6.M0(2131747504, null);
                        } else if (b == 24) {
                            charSequence = xd6.M0(2131747526, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.Id;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.a6).getCurrentTime()) {
                                    charSequence = xd6.M0(2131747520, null);
                                    z = false;
                                } else {
                                    if (this.Id.sold_out) {
                                        charSequence = xd6.M0(2131747521, null);
                                    } else {
                                        charSequence = xd6.M0(2131747522, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new gn2(2131231122, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = xd6.M0(2131747502, null);
                            }
                        } else if (b == 27) {
                            charSequence = xd6.M0(2131748826, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = xd6.M0(2131743201, null);
                        } else {
                            charSequence = xd6.M0(2131748939, null);
                        }
                    } else {
                        charSequence = xd6.M0(2131753601, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) a77.n1(this.Q5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = xd6.M0(2131743010, null);
                    } else {
                        charSequence = xd6.M0(2131743011, null);
                    }
                }
            }
            if (this.Q5.q4() && this.b7 < (measureText = (int) (xrb.M2.measureText(charSequence, 0, charSequence.length()) + hl.M(75.0f)))) {
                this.b7 = measureText;
            }
            int M = this.b7 - hl.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, xrb.M2, M, TextUtils.TruncateAt.END), xrb.M2, hl.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.r2 = staticLayout;
            int lineCount = staticLayout.getLineCount();
            float f3 = 0.0f;
            if (lineCount > 0) {
                f = this.r2.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.s2 = f;
            if (this.r2.getLineCount() > 0) {
                f3 = this.r2.getLineLeft(0);
            }
            this.t2 = f3;
            int i2 = this.b7;
            byte b2 = this.y2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.D2 = i2 - hl.M(f2);
            int M2 = hl.M(46.0f) + this.v0;
            this.v0 = M2;
            if (this.Q5.D == 12) {
                this.v0 = hl.M(14.0f) + M2;
            }
            if (this.Q5.q4()) {
                this.v0 = hl.M(2.0f) + this.v0;
            }
            StaticLayout staticLayout2 = this.r2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.D2 - Math.ceil(this.r2.getLineWidth(0)))) / 2;
                if (this.y2 == 0) {
                    i = hl.M(8.0f);
                } else {
                    i = 0;
                }
                this.B2 = ceil + i;
                int lineLeft = (int) this.r2.getLineLeft(0);
                this.C2 = lineLeft;
                this.B2 += -lineLeft;
            }
        }
    }

    public final void y1(Canvas canvas, Path path, float f, int i) {
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = this.gd;
        path.computeBounds(rectF, false);
        float f2 = (0.25f * f) + 0.75f;
        canvas.save();
        canvas.scale(f2, f2, rectF.centerX(), rectF.centerY());
        this.hd.setColor(xrb.p1(f * 0.2f, i));
        this.hd.setPathEffect(l86.c());
        canvas.drawPath(path, this.hd);
        canvas.restore();
    }

    public final boolean y2() {
        if (this.Q5 != null && this.L == null && !this.B5 && x2() && H2()) {
            return true;
        }
        return false;
    }

    public final void y3(defpackage.a77 r116, defpackage.v67 r117, boolean r118, boolean r119, boolean r120, boolean r121) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.y3(a77, v67, boolean, boolean, boolean, boolean):void");
    }

    public final void z() {
        C(getX(), this.ob, getMeasuredWidth(), this.pb);
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc2.z0(long, long):void");
    }

    public final void z1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable b2;
        Drawable drawable;
        int v0;
        float f8;
        a77 a77Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.M1 != 7 || ((a77Var = this.Q5) != null && a77Var.f4())) {
            photoBottom = getPhotoBottom() + this.w0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.O.i(this.vb.L1) + hl.M(this.K ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - hl.M(8.5f);
        a77 a77Var2 = this.Q5;
        float M4 = (a77Var2 == null || !a77Var2.M2()) ? 0.0f : hl.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            sk7 sk7Var = xrb.E3;
            if (I3()) {
                if (this.Q5.O5()) {
                    f5 = 1.0f;
                    v0 = xrb.v0(xrb.Zc, this.dc);
                    int i2 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    sk7Var.getClass();
                    f7 = 4.0f;
                    jf0.u(sk7Var, ((i2 - hl.M(f8)) - hl.M(12.0f)) + M4, (M3 - hl.M(12.0f)) + f2);
                    sk7Var.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    v0 = xrb.v0(xrb.kd, this.dc);
                    int i3 = this.d7;
                    f8 = z5 ? 24.0f : 22.0f;
                    sk7Var.getClass();
                    jf0.u(sk7Var, ((i3 - hl.M(f8)) - hl.M(12.0f)) + M4, (M3 - hl.M(12.0f)) + f2);
                    sk7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                v0 = xrb.v0(xrb.Eb, this.dc);
                sk7Var.getClass();
                f6 = 18.5f;
                jf0.u(sk7Var, (this.d7 - hl.M(18.5f)) - hl.M(12.0f), ((f3 - hl.M(8.5f)) - hl.M(12.0f)) + f2);
                sk7Var.setAlpha((int) (f10 * 255.0f));
            }
            sk7Var.a(v0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, sk7Var.getBounds().centerX(), sk7Var.getBounds().centerY());
            }
            sk7Var.draw(canvas);
            sk7Var.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
            invalidate();
        } else {
            f5 = 1.0f;
            f6 = 18.5f;
            f7 = 4.0f;
        }
        if (z2) {
            if (I3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.Q5.O5()) {
                    drawable = b2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(hl.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        jf0.u(drawable, ((this.d7 - hl.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        jf0.u(drawable, ((this.d7 - hl.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.k4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * hl.M(4.8f), 0.0f);
                        }
                        jf0.u(xrb.F3, (this.d7 - hl.M(z5 ? 28.3f : 26.3f)) - xrb.F3.getIntrinsicWidth(), (M3 - xrb.F3.getIntrinsicHeight()) + f2);
                    } else {
                        jf0.u(xrb.F3, (this.d7 - hl.M(z5 ? 23.5f : 21.5f)) - xrb.F3.getIntrinsicWidth(), (M3 - xrb.F3.getIntrinsicHeight()) + f2);
                    }
                    xrb.F3.setAlpha((int) (this.k4 * 255.0f * f10));
                    drawable = xrb.F3;
                }
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, drawable.getBounds().centerX(), drawable.getBounds().centerY());
                }
                drawable.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                drawable.setAlpha(255);
            } else {
                if (z6) {
                    canvas.save();
                }
                if (z) {
                    if (z6) {
                        canvas.translate((f5 - f4) * hl.M(f7), 0.0f);
                    }
                    b2 = b2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    jf0.u(b2, ((this.d7 - hl.M(22.5f)) - b2.getIntrinsicWidth()) + M4, ((f3 - hl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                } else {
                    b2 = b2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    jf0.u(b2, ((this.d7 - hl.M(f6)) - b2.getIntrinsicWidth()) + M4, ((f3 - hl.M((this.G || this.F) ? 9.0f : 8.0f)) - b2.getIntrinsicHeight()) + f2);
                }
                b2.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, b2.getBounds().centerX(), b2.getBounds().centerY());
                }
                b2.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                b2.setAlpha(255);
            }
        }
        if (z) {
            if (I3()) {
                Drawable b22 = this.Q5.O5() ? b2("drawableMsgStickerHalfCheck") : xrb.G3;
                jf0.u(b22, ((this.d7 - hl.M(z5 ? 23.5f : 21.5f)) - b22.getIntrinsicWidth()) + M4, (M3 - b22.getIntrinsicHeight()) + f2);
                b22.setAlpha((int) (this.k4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, b22.getBounds().centerX(), b22.getBounds().centerY());
                }
                b22.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                b22.setAlpha(255);
            } else {
                Drawable b23 = b2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                jf0.u(b23, (this.d7 - hl.M(18.0f)) - b23.getIntrinsicWidth(), ((f3 - hl.M((this.G || this.F) ? 9.0f : 8.0f)) - b23.getIntrinsicHeight()) + f2);
                b23.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, b23.getBounds().centerX(), b23.getBounds().centerY());
                }
                b23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                b23.setAlpha(255);
            }
        }
        if (z4) {
            boolean I3 = I3();
            int i4 = this.d7;
            if (I3) {
                M = i4 - hl.M(34.5f);
                M2 = hl.M(26.5f);
            } else {
                M = i4 - hl.M(32.0f);
                if (!this.G && !this.F) {
                    f11 = 21.0f;
                }
                M2 = hl.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.c4;
            rectF.set((int) (M + M4), f12, hl.M(14.0f) + i, hl.M(14.0f) + f12);
            int alpha = xrb.b2.getAlpha();
            xrb.b2.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, hl.M(f5), hl.M(f5), xrb.b2);
            xrb.b2.setAlpha(alpha);
            jf0.u(xrb.j4, hl.M(6.0f) + i, f12 + hl.M(2.0f));
            xrb.j4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, xrb.j4.getBounds().centerX(), xrb.j4.getBounds().centerY());
            }
            xrb.j4.draw(canvas);
            xrb.j4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean z2(a77 a77Var) {
        int i = a77.n1(this.Q5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.a6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - a77Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - a77Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public void z3(a77 a77Var, v67 v67Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.O0) {
            y3(a77Var, v67Var, z, z2, z3, z4);
            return;
        }
        this.R5 = a77Var;
        this.S5 = v67Var;
        this.U5 = z;
        this.T5 = z2;
        this.V5 = z3;
        this.W5 = z4;
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void X(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        zb2 zb2Var;
        if (this.Q5 != null) {
            Runnable runnable = this.Qc;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.Rc;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (this.b6 && getParent() != null) {
                ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
            }
            if (!this.jc || (zb2Var = this.fb) == null) {
                return;
            }
            zb2Var.d();
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        a67 a67Var = this.L6;
        int i4 = this.L0;
        int i5 = this.M0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = hl.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.N0;
                a67Var.p((int) (i + f), i3, i2, (int) f, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
                a67Var.u = j2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.N0;
        a67Var.p((int) (i + f2), i3, i2, (int) f2, this.qb, this.rb, this.F, (this.G && this.vb.A0 == 1.0f) ? false : true);
        a67Var.u = j2();
    }

    public fc2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
