package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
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
import android.text.style.ForegroundColorSpan;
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
public class eg2 extends di0 implements yga, b06, gx3, t6c, f38, hg4, ax5, f76 {
    public static final float[] Ee = new float[8];
    public static TextPaint Fe;
    public static TextPaint Ge;
    public static TextPaint He;
    public static TextPaint Ie;
    public static TextPaint Je;
    public int A0;
    public boolean A1;
    public kg2 A2;
    public int A3;
    public final sj6 A4;
    public float A5;
    public boolean A6;
    public boolean A7;
    public boolean A8;
    public float A9;
    private Path Aa;
    public float Ab;
    public float Ac;
    public String Ad;
    public int Ae;
    public int B0;
    public boolean B1;
    public byte B2;
    public int B3;
    public int B4;
    public float B5;
    public boolean B6;
    public int B7;
    public ojb B8;
    public float B9;
    public final float[] Ba;
    public int Bb;
    public fh7[] Bc;
    public lj6 Bd;
    public float Be;
    public int C0;
    public boolean C1;
    public CharSequence C2;
    public int C3;
    public final ArrayList C4;
    public int C5;
    public boolean C6;
    public int C7;
    public int C8;
    public float C9;
    public StaticLayout Ca;
    public int Cb;
    public boolean Cc;
    private final Path Cd;
    public final io Ce;
    public int D0;
    public long D1;
    public int D2;
    public StaticLayout D3;
    public final ArrayList D4;
    public int D5;
    public boolean D6;
    public int D7;
    public l4a D8;
    public boolean D9;
    public int Da;
    public int Db;
    public boolean Dc;
    public final RectF Dd;
    public TL_stars.StarGift De;
    public boolean E0;
    public boolean E1;
    public int E2;
    public jp E3;
    public do6 E4;
    public boolean E5;
    public boolean E6;
    public int E7;
    public z4c E8;
    public boolean E9;
    public String Ea;
    public boolean Eb;
    public int Ec;
    public Paint Ed;
    public boolean F0;
    public boolean F1;
    public int F2;
    public jp F3;
    public ArrayList F4;
    public String F5;
    public int F6;
    public boolean F7;
    public z4c F8;
    public boolean F9;
    public StaticLayout Fa;
    public final boolean Fb;
    public float Fc;
    private final Path Fd;
    public final Rect G0;
    public byte G1;
    public int G2;
    public StaticLayout G3;
    public CharacterStyle G4;
    public TLRPC.Message G5;
    public float G6;
    public final Rect G7;
    public int G8;
    public float G9;
    public int Ga;
    public float Gb;
    public float Gc;
    public float Gd;
    public boolean H;
    public int H0;
    public float H1;
    public boolean H2;
    public long H3;
    private Path H4;
    public boolean H5;
    public long H6;
    public boolean H7;
    public int H8;
    public float H9;
    public String Ha;
    public final lg2 Hb;
    public boolean Hc;
    public float Hd;
    public boolean I;
    public int I0;
    public boolean I1;
    public boolean I2;
    public int I3;
    public boolean I4;
    public int I5;
    public boolean I6;
    public final sf2 I7;
    public sv8 I8;
    public StaticLayout I9;
    public TLRPC.User Ia;
    public boolean Ib;
    public Drawable Ic;
    public float Id;
    public boolean J;
    public int J0;
    public byte J1;
    public boolean J2;
    public z4c J3;
    public final tf2 J4;
    public int J5;
    public boolean J6;
    public final le0 J7;
    public boolean J8;
    public int J9;
    public TLRPC.Chat Ja;
    public boolean Jb;
    public Paint Jc;
    public float Jd;
    public boolean K;
    public int K0;
    public float K1;
    public v71 K2;
    public z4c K3;
    public final gha K4;
    public boolean K5;
    public boolean K6;
    public boolean K7;
    public boolean K8;
    private Path K9;
    public TLRPC.FileLocation Ka;
    public boolean Kb;
    private final Path Kc;
    public int Kd;
    public boolean L;
    public int L0;
    public int L1;
    public int L2;
    public z4c L3;
    public final w7 L4;
    public boolean L5;
    public boolean L6;
    public boolean L7;
    public boolean L8;
    public final StaticLayout[] L9;
    public String La;
    public final io Lb;
    public boolean Lc;
    public int Ld;
    public boolean M;
    public boolean M0;
    public int M1;
    public final Drawable[] M2;
    public boolean M3;
    public int M4;
    public float M5;
    public boolean M6;
    public boolean M7;
    public boolean M8;
    public int M9;
    public Object Ma;
    public da4 Mb;
    public float Mc;
    public int Md;
    public ai7 N;
    public boolean N0;
    public long N1;
    public final bg2[] N2;
    public boolean N3;
    public int N4;
    public boolean N5;
    public boolean N6;
    public final ImageReceiver N7;
    public int N8;
    public boolean N9;
    public long Na;
    public boolean Nb;
    public float Nc;
    public di7 Nd;
    public xh7 O;
    public int O0;
    public long O1;
    public final int[] O2;
    public boolean O3;
    public boolean O4;
    public final ArrayList O5;
    public boolean O6;
    public int O7;
    public int O8;
    public float O9;
    public String Oa;
    public final rf2 Ob;
    public yf2 Oc;
    public boolean Od;
    public boolean P;
    public int P0;
    public byte P1;
    public final RectF P2;
    public boolean P3;
    public kf2 P4;
    public of2 P5;
    public int P6;
    public Drawable[] P7;
    public int P8;
    public int P9;
    public pn Pa;
    public int Pb;
    public yf2 Pc;
    public boolean Pd;
    public final ora Q;
    public float Q0;
    public TLRPC.Document Q1;
    public final int[] Q2;
    public int Q3;
    public lf2 Q4;
    public int Q5;
    public dg2 Q6;
    public int[] Q7;
    public final Rect Q8;
    public int Q9;
    public pn Qa;
    public int Qb;
    public CharSequence Qc;
    public long Qd;
    public final qm9 R;
    public boolean R0;
    public boolean R1;
    public float R2;
    public int R3;
    public StaticLayout R4;
    public boolean R5;
    public int R6;
    public Drawable R7;
    public final RectF R8;
    public final float[] R9;
    public TLRPC.User Ra;
    public float Rb;
    public boolean Rc;
    public long Rd;
    public final i95 S;
    public boolean S0;
    public b73 S1;
    public SpannableStringBuilder S2;
    public int S3;
    public double S4;
    public boolean S5;
    public boolean S6;
    public Drawable S7;
    private final Path S8;
    public float S9;
    public TLRPC.User Sa;
    public boolean Sb;
    public boolean Sc;
    public long Sd;
    public final k95 T;
    public final RadialProgress2 T0;
    public int T1;
    public boolean T2;
    public int T3;
    public int T4;
    public int T5;
    public fh7 T6;
    public int T7;
    public final float[] T8;
    public float T9;
    public TLRPC.Chat Ta;
    public ValueAnimator Tb;
    public int Tc;
    public final RectF Td;
    public boolean U;
    public final RadialProgress2 U0;
    public boolean U1;
    public boolean U2;
    public int U3;
    public int U4;
    public y8b U5;
    public fh7 U6;
    public boolean U7;
    public io U8;
    public StaticLayout U9;
    public String Ua;
    public byte Ub;
    public boolean Uc;
    public final RectF Ud;
    public long V;
    public boolean V0;
    public boolean V1;
    public long V2;
    public boolean V3;
    public final ArrayList V4;
    public boolean V5;
    public int V6;
    public boolean V7;
    public lj6 V8;
    public int V9;
    public String Va;
    public final rf2 Vb;
    public int Vc;
    public boolean Vd;
    public z4c W;
    public final int[] W0;
    public boolean W1;
    public boolean W2;
    public boolean W3;
    public final ArrayList W4;
    public fi7 W5;
    public int W6;
    public boolean W7;
    public do6 W8;
    public int W9;
    public boolean Wa;
    public final SparseArray Wb;
    public yf2 Wc;
    public final RectF Wd;
    public final sf2 X0;
    public boolean X1;
    public boolean X2;
    public boolean X3;
    public float X4;
    public fi7 X5;
    public int X6;
    public CheckBoxBase X7;
    public ArrayList X8;
    public int X9;
    public boolean Xa;
    public boolean Xb;
    public Drawable Xc;
    public boolean Xd;
    public final ImageReceiver Y0;
    public boolean Y1;
    public int Y2;
    public int Y3;
    public int Y4;
    public ai7 Y5;
    public int Y6;
    public StaticLayout Y7;
    public boolean Y8;
    public int Y9;
    public boolean Ya;
    public boolean Yb;
    public final AtomicReference Yc;
    public z4c Yd;
    public ColorMatrixColorFilter Z0;
    public int Z1;
    public uf2 Z2;
    public int Z3;
    public int Z4;
    public boolean Z5;
    public int Z6;
    public StaticLayout Z7;
    public byte Z8;
    public CharSequence Z9;
    public yn Za;
    public float Zb;
    public long Zc;
    public vj9 Zd;
    public lj6 a0;
    public final le0 a1;
    public int a2;
    public int a3;
    public int a4;
    public float a5;
    public boolean a6;
    public boolean a7;
    public final AtomicReference a8;
    public boolean a9;
    public boolean aa;
    public yn ab;
    public float ac;
    public int ad;
    public int ae;
    public CornerPathEffect b0;
    public hg2 b1;
    public int b2;
    public l4a b3;
    public int b4;
    public boolean b5;
    public boolean b6;
    public etc b7;
    public final ImageReceiver b8;
    public byte b9;
    public boolean ba;
    public yn bb;
    public float bc;
    public int bd;
    public Paint be;
    public int c0;
    public se1 c1;
    public int c2;
    public boolean c3;
    public byte c4;
    public boolean c5;
    public boolean c6;
    public etc c7;
    public int c8;
    public boolean c9;
    public Paint ca;
    public yn cb;
    public float cc;
    public int cd;
    public Paint ce;
    public long d0;
    public Paint d1;
    public int d2;
    public boolean d3;
    public int d4;
    public boolean d5;
    public sp5 d6;
    public int d7;
    public int d8;
    public boolean d9;
    Path da;
    public yn db;
    public long dc;
    public int dd;
    public final v71 de;
    public boolean e;
    public z4c e0;
    public vj9 e1;
    public int e2;
    public int e3;
    public boolean e4;
    public boolean e5;
    public AnimatorSet e6;
    public boolean e7;
    public float e8;
    public boolean e9;
    public p6a ea;
    public v71 eb;
    public float ec;
    public float ed;
    public float ee;
    public boolean f;
    public lj6 f0;
    public Paint f1;
    public int f2;
    public l4a f3;
    public boolean f4;
    public boolean f5;
    public final int f6;
    public boolean f7;
    public int f8;
    public byte f9;
    private Path fa;
    public v71 fb;
    public float fc;
    public float fd;
    public Paint fe;
    public CornerPathEffect g0;
    public Paint g1;
    public float g2;
    public int g3;
    public boolean g4;
    public boolean g5;
    public final int g6;
    public boolean g7;
    public int g8;
    public boolean g9;
    public final float[] ga;
    public v71 gb;
    public boolean gc;
    public i70 gd;
    public Paint ge;
    public int h;
    public int h0;
    public Paint h1;
    public float h2;
    public l4a h3;
    public final RectF h4;
    public boolean h5;
    public boolean h6;
    public float h7;
    public int h8;
    private Path h9;
    public final pf2 ha;
    public float hb;
    public float hc;
    public qra hd;
    public float he;
    public bjc i0;
    public inb i1;
    public int i2;
    public boolean i3;
    public final RectF i4;
    public boolean i5;
    public int i6;
    public int i7;
    public int i8;
    private Path i9;
    private Path ia;
    public float ib;
    public float ic;
    public boolean id;
    public int ie;
    public int j0;
    public boolean j1;
    public StaticLayout j2;
    public final h6a j3;
    public TLObject j4;
    public int j5;
    public byte[] j6;
    public int j7;
    public int j8;
    public float[] j9;
    public final float[] ja;
    public l4a jb;
    public float jc;
    public boolean jd;
    public di7 je;
    public nzb k0;
    public float k1;
    public StaticLayout k2;
    public StaticLayout k3;
    public TLRPC.PhotoSize k4;
    public float k5;
    public byte[] k6;
    public boolean k7;
    public boolean k8;
    public float[] k9;
    public y8b ka;
    private Path kb;
    public int kc;
    public pw7 kd;
    public float ke;
    public int l0;
    public float l1;
    public float l2;
    public int l3;
    public TLRPC.PhotoSize l4;
    public boolean l5;
    public boolean l6;
    public int l7;
    public boolean l8;
    public float l9;
    public float la;
    public final RectF lb;
    public boolean lc;
    public boolean ld;
    public float le;
    public long m0;
    public boolean m1;
    public float m2;
    public int m3;
    public BitmapDrawable m4;
    public boolean m5;
    public boolean m6;
    public int m7;
    public boolean m8;
    public float m9;
    public float ma;
    public final RectF mb;
    public final eh7 mc;
    public final mf2 md;
    public final s02 me;
    public qe4 n;
    public int n0;
    public boolean n1;
    public float n2;
    public boolean n3;
    public String n4;
    public float n5;
    public boolean n6;
    public CheckBoxBase[] n7;
    public boolean n8;
    public float n9;
    public float na;
    public int nb;
    public t0d nc;
    public Runnable nd;
    public RectF ne;
    public v71 o0;
    public CheckBoxBase o1;
    public float o2;
    public jg2 o3;
    public String o4;
    public int o5;
    public boolean o6;
    public c26 o7;
    public boolean o8;
    public float o9;
    public float oa;
    public float ob;
    public vf2 oc;
    public Runnable od;
    private final Path oe;
    public pn p0;
    public CheckBoxBase p1;
    public boolean p2;
    public int p3;
    public boolean p4;
    public TLRPC.Poll p5;
    public boolean p6;
    public do6 p7;
    public io p8;
    public StaticLayout p9;
    public x8b pa;
    public float pb;
    public h8c pc;
    public int pd;
    public ColorFilter[] pe;
    public boolean q0;
    public boolean q1;
    public v71 q2;
    public int q3;
    public float q4;
    public ArrayList q5;
    public boolean q6;
    public float q7;
    public float q8;
    public int q9;
    public Integer qa;
    public int qb;
    public final boolean qc;
    public int qd;
    public int[] qe;
    public boolean r;
    public int r0;
    public boolean r1;
    public StaticLayout r2;
    public int r3;
    public float r4;
    public int r5;
    public boolean r6;
    public long r7;
    public float r8;
    public boolean r9;
    private Path ra;
    public xf2 rb;
    public final bb7 rc;
    public boolean rd;
    public Paint re;
    public sm1 s;
    public int s0;
    public float s1;
    public StaticLayout s2;
    public di7 s3;
    public long s4;
    public tdc s5;
    public boolean s6;
    public ImageReceiver[] s7;
    public TLRPC.PhotoSize s8;
    public boolean s9;
    public float[] sa;
    public final xg7 sb;
    public final ArrayList sc;
    public float sd;
    public boolean se;
    public int t0;
    public long t1;
    public StaticLayout t2;
    public di7 t3;
    public long t4;
    public io t5;
    public boolean t6;
    public le0[] t7;
    public int t8;
    public boolean t9;
    public final float ta;
    public int tb;
    public final Stack tc;
    public Paint td;
    public boolean te;
    public int u0;
    public int u1;
    public StaticLayout u2;
    public gj9 u3;
    public boolean u4;
    public int u5;
    public boolean u6;
    public boolean[] u7;
    public Drawable u8;
    public StaticLayout u9;
    public float ua;
    public int ub;
    private final Path uc;
    public Drawable ud;
    public boolean ue;
    public gg2 v0;
    public af0 v1;
    public float v2;
    public CharSequence v3;
    public boolean v4;
    public int v5;
    public boolean v6;
    public StaticLayout v7;
    public ss9 v8;
    public final RectF v9;
    public float va;
    public int vb;
    public ab7 vc;
    public boolean vd;
    public final RectF ve;
    public final zp8 w;
    public ig2 w0;
    public pr2 w1;
    public float w2;
    public di7 w3;
    public co w4;
    public boolean w5;
    public boolean w6;
    public so w7;
    public ss9 w8;
    public v71 w9;
    public StaticLayout wa;
    public int wb;
    public final mf2 wc;
    public qzb wd;
    public boolean we;
    public boolean x;
    public int x0;
    public qx4 x1;
    public boolean x2;
    public int x3;
    public wj6 x4;
    public boolean x5;
    public boolean x6;
    public boolean x7;
    public ss9 x8;
    public RectF x9;
    public int xa;
    public int xb;
    public final mf2 xc;
    public int xd;
    public float xe;
    public final fp0 y;
    public int y0;
    public boolean y1;
    public RectF y2;
    public float y3;
    public ci7 y4;
    public float y5;
    public boolean y6;
    public int y7;
    public ss9 y8;
    public lp0 y9;
    public String ya;
    public float yb;
    public long yc;
    public yf2 yd;
    public float ye;
    public int z0;
    public boolean z1;
    public fg2 z2;
    public float z3;
    public int z4;
    public int z5;
    public long z6;
    public int z7;
    public ss9 z8;
    public int z9;
    public y8b za;
    public boolean zb;
    public float zc;
    public StaticLayout zd;
    public int ze;

    public eg2(Context context, int i, boolean z, bb7 bb7Var, h8c h8cVar) {
        super(context);
        boolean z2;
        this.f = true;
        this.w = new zp8((byte) 4);
        m93 m93Var = m93.h;
        this.y = new fp0(0, this, m93Var, 380L, false);
        ora oraVar = new ora(null);
        this.Q = oraVar;
        this.R = new qm9(this, oraVar);
        this.S = new i95(this);
        this.T = new k95(this);
        this.G0 = new Rect();
        this.K0 = -1;
        this.L0 = -1;
        this.W0 = new int[4];
        this.M2 = new Drawable[2];
        this.N2 = new bg2[2];
        this.O2 = new int[2];
        this.P2 = new RectF();
        this.Q2 = new int[]{16842910, 16842919};
        this.p3 = -1;
        this.q3 = -1;
        this.h4 = new RectF();
        this.i4 = new RectF();
        this.q4 = 1.0f;
        this.r4 = 1.0f;
        this.z4 = -1;
        this.A4 = new sj6(this);
        this.C4 = new ArrayList();
        this.D4 = new ArrayList();
        this.H4 = new Path();
        this.V4 = new ArrayList();
        this.W4 = new ArrayList();
        this.Y4 = -1;
        this.Z4 = -1;
        this.b5 = true;
        this.O5 = new ArrayList();
        this.i6 = -1;
        this.J6 = true;
        this.O6 = true;
        this.P6 = 511;
        this.j7 = 100;
        this.G7 = new Rect();
        this.a8 = new AtomicReference();
        this.Q8 = new Rect();
        this.R8 = new RectF();
        this.S8 = new Path();
        this.T8 = new float[8];
        this.v9 = new RectF();
        this.L9 = new StaticLayout[2];
        this.R9 = new float[2];
        this.aa = true;
        this.ga = new float[2];
        this.ha = new pf2(this);
        this.ia = new Path();
        this.ja = new float[8];
        this.ta = 1.0f;
        this.Aa = new Path();
        this.Ba = new float[8];
        this.lb = new RectF();
        this.mb = new RectF();
        if (Build.VERSION.SDK_INT == 28) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Fb = z2;
        this.Gb = 1.0f;
        this.Hb = new lg2(this);
        this.Lb = new io(200L, this, m93.g);
        this.Ob = new rf2(this, (byte) 0);
        this.Vb = new rf2(this, (byte) 1);
        this.Wb = new SparseArray();
        this.kc = -1;
        this.mc = new eh7();
        this.sc = new ArrayList();
        this.tc = new Stack();
        this.uc = new Path();
        this.wc = new mf2(this, (byte) 2);
        this.xc = new mf2(this, (byte) 3);
        this.Ec = -1;
        this.Hc = false;
        this.Kc = new Path();
        this.Yc = new AtomicReference();
        this.Zc = -1L;
        this.ld = false;
        this.md = new mf2(this, (byte) 0);
        this.vd = true;
        this.Cd = new Path();
        this.Dd = new RectF();
        this.Fd = new Path();
        this.Md = -1;
        this.Td = new RectF();
        this.Ud = new RectF();
        this.Wd = new RectF();
        this.de = new v71(this);
        this.he = 1.0f;
        this.me = new s02(Float.class, "animationOffsetX", (byte) 1);
        this.oe = new Path();
        this.ve = new RectF();
        this.Ce = new io(this, 0L, 240L, m93Var);
        this.g6 = i;
        this.pc = h8cVar;
        oraVar.b = h8cVar;
        this.qc = z;
        this.rc = bb7Var;
        if (bb7Var == null) {
            this.rc = new bb7(context, (byte) 24);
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
        this.sb = drawable;
        sf2 sf2Var = new sf2(this);
        this.I7 = sf2Var;
        sf2Var.C1 = true;
        sf2Var.p0(cn.M(21.0f));
        this.J7 = new le0((h8c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b8 = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(4.0f));
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.N7 = imageReceiver2;
        imageReceiver2.C1 = true;
        imageReceiver2.p0(cn.M(26.1f));
        this.f6 = ix3.q(i).k();
        this.a1 = new le0((h8c) null);
        sf2 sf2Var2 = new sf2(this, this);
        this.X0 = sf2Var2;
        sf2Var2.C1 = true;
        sf2Var2.p0 = true;
        sf2Var2.k1 = this;
        ImageReceiver imageReceiver3 = new ImageReceiver(this);
        this.Y0 = imageReceiver3;
        imageReceiver3.C1 = true;
        imageReceiver3.p0 = true;
        this.T0 = new RadialProgress2(this, h8cVar);
        RadialProgress2 radialProgress2 = new RadialProgress2(this, h8cVar);
        this.U0 = radialProgress2;
        radialProgress2.B = false;
        radialProgress2.setCircleRadius(cn.M(15.0f));
        tf2 tf2Var = new tf2(this, this);
        this.J4 = tf2Var;
        tf2Var.h = this;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = 0;
        obj.e = false;
        obj.f = false;
        obj.s = 1.0f;
        obj.t = 1.0f;
        io ioVar = new io(125L, 600L, m93Var);
        obj.v = ioVar;
        obj.w = 1.0f;
        io ioVar2 = new io(150L, m93.f);
        obj.B = ioVar2;
        obj.J = false;
        if (gha.N == null) {
            gha.N = new Paint(1);
            gha.O = new Paint(1);
            Paint paint = gha.N;
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            gha.O.setStyle(style);
        }
        this.K4 = obj;
        obj.k = this;
        obj.n = this;
        ioVar2.a = this;
        ioVar.a = this;
        this.L4 = new w7(this, (byte) 1);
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
        drawable2.n = h8cVar;
        drawable2.j = this;
        this.j3 = drawable2;
        setImportantForAccessibility(1);
    }

    public static StaticLayout N1(CharSequence charSequence, TextPaint textPaint, int i, int i2, int i3, int i4) {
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
        return ekb.c(spannableStringBuilder, textPaint, i9, Layout.Alignment.ALIGN_NORMAL, cn.M(1.0f), TextUtils.TruncateAt.END, i9, i4, true);
    }

    public static boolean O2(yf2 yf2Var, float f, float f2) {
        RectF rectF = yf2Var.d;
        if (f >= rectF.left - cn.M(6.0f) && f <= rectF.right + cn.M(6.0f) && f2 >= rectF.top - cn.M(4.0f) && f2 <= rectF.bottom + cn.M(4.0f)) {
            return true;
        }
        return false;
    }

    public static int P1(xh7 xh7Var) {
        int i = 0;
        if (xh7Var != null) {
            if ((xh7Var.l & 2) == 0) {
                i = cn.M(4.0f);
            }
            if ((xh7Var.l & 1) == 0) {
                return cn.M(4.0f) + i;
            }
        }
        return i;
    }

    public static int Q1(StaticLayout staticLayout) {
        if (staticLayout.getLineCount() <= 0) {
            return 0;
        }
        return (int) Math.ceil(staticLayout.getLineWidth(0));
    }

    public static void R3(uf2 uf2Var, di7 di7Var, int i, boolean z) {
        StaticLayout staticLayout;
        if (di7Var != null) {
            ArrayList arrayList = di7Var.f;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    uf2Var.f(((ci7) arrayList.get(0)).e, z);
                    return;
                }
                uf2Var.b = l8c.i2;
                CharSequence charSequence = di7Var.a;
                if (charSequence == null) {
                    charSequence = "";
                }
                CharSequence charSequence2 = charSequence;
                if (i <= 0) {
                    Point point = cn.q;
                    i = Math.min(point.x, point.y);
                }
                int i2 = i;
                TextPaint textPaint = uf2Var.b;
                if (textPaint == null) {
                    textPaint = uf2Var.a;
                }
                TextPaint textPaint2 = textPaint;
                if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint2, i2).setBreakStrategy(0).setHyphenationFrequency(0).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).build();
                } else {
                    staticLayout = new StaticLayout(charSequence2, textPaint2, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                uf2Var.f(staticLayout, z);
                return;
            }
        }
        uf2Var.f(null, z);
    }

    public static android.graphics.PointF V1(int r3, int r4, int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.V1(int, int, int, int):android.graphics.PointF");
    }

    public static boolean Z2(String str) {
        if (!"app".equals(str) && !"profile".equals(str) && !"article".equals(str) && !"telegram_bot".equals(str) && !"telegram_botinvite".equals(str) && !"telegram_user".equals(str) && !"telegram_channel".equals(str) && !"telegram_channel_direct".equals(str) && !"telegram_megagroup".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_aicomposetone".equals(str)) {
            return false;
        }
        return true;
    }

    public static void a1(Canvas canvas, StaticLayout staticLayout, float f, float f2) {
        canvas.save();
        canvas.translate(f - staticLayout.getLineLeft(0), ((cn.M(16.0f) - staticLayout.getHeight()) / 2.0f) + f2);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public static int[] c2(Spannable spannable, CharacterStyle characterStyle) {
        int i;
        int i2;
        boolean z;
        c7c c7cVar;
        TLRPC.MessageEntity messageEntity;
        if ((characterStyle instanceof jtc) && (c7cVar = ((jtc) characterStyle).a) != null && (messageEntity = c7cVar.d) != null) {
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

    public static String d4(fi7 fi7Var, fi7 fi7Var2, boolean z, int i) {
        TLRPC.Message message;
        TLRPC.MessageFwdHeader messageFwdHeader;
        if (!fi7Var.w1 && !fi7Var.C4() && !fi7.m4(fi7Var.k) && !fi7.p5(fi7Var.k)) {
            if (!fi7Var.r1 || fi7Var.k.date != 2147483646) {
                if (fi7Var.V != 0) {
                    return xo6.T(fi7Var.V) + ", " + xo6.D0().o0().format(fi7Var.V * 1000);
                } else if (fi7Var.k2) {
                    return xo6.T(fi7Var2.k.date) + ", " + xo6.D0().o0().format(fi7Var2.k.date * 1000);
                } else if (z) {
                    if (pq7.v1(fi7Var.K1).r4.m0.f) {
                        if (i == 0 && fi7Var.k3()) {
                            i = ConnectionsManager.getInstance(fi7Var.K1).getCurrentTime();
                        }
                        return xo6.L(i);
                    }
                    return xo6.M0(2131751133, null) + " " + xo6.D0().o0().format(fi7Var2.k.date * 1000);
                } else if (fi7Var.o2 && (messageFwdHeader = (message = fi7Var.k).fwd_from) != null && ((messageFwdHeader.date != 0 || messageFwdHeader.saved_date != 0) && !(fi7.r1(message) instanceof TLRPC.TL_messageMediaWidget))) {
                    TLRPC.MessageFwdHeader messageFwdHeader2 = fi7Var.k.fwd_from;
                    int i2 = messageFwdHeader2.saved_date;
                    if (i2 == 0) {
                        i2 = messageFwdHeader2.date;
                    }
                    return xo6.O(i2);
                } else {
                    return xo6.D0().o0().format(fi7Var2.k.date * 1000);
                }
            }
            return "";
        }
        return "";
    }

    public static SpannableStringBuilder e4(CharSequence charSequence) {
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

    private long getAuthorBotVerificationId() {
        fi7 fi7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            return km3.c(user);
        }
        if (this.Ja != null && (fi7Var = this.W5) != null && fi7.E0(fi7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = km3.n(this.W5.k.from_id);
            int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i2 = this.g6;
            if (i >= 0) {
                TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(n));
                if (a2 != null) {
                    return km3.c(a2);
                }
            } else {
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-n));
                if (N0 != null) {
                    return km3.c(N0);
                }
            }
        }
        return 0L;
    }

    private String getAuthorName() {
        TLRPC.User user = this.Ia;
        if (user != null) {
            return uwc.r(user);
        }
        TLRPC.Chat chat = this.Ja;
        fi7 fi7Var = this.W5;
        if (chat != null) {
            if (fi7Var != null && fi7.E0(fi7Var.k) != 1271266957 && this.Ja.signature_profiles) {
                long n = km3.n(this.W5.k.from_id);
                int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                int i2 = this.g6;
                if (i >= 0) {
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(n));
                    if (a2 != null) {
                        return uwc.r(a2);
                    }
                } else {
                    TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-n));
                    if (N0 != null) {
                        return N0.title;
                    }
                }
            }
            return this.Ja.title;
        } else if (fi7Var != null && fi7Var.C4()) {
            return this.W5.S0;
        } else {
            return "DELETED";
        }
    }

    private Object getAuthorStatus() {
        fi7 fi7Var;
        TLRPC.User user = this.Ia;
        if (user != null) {
            Long i = uwc.i(user);
            TLRPC.User user2 = this.Ia;
            if (i != null) {
                TLRPC.EmojiStatus emojiStatus = user2.emoji_status;
                if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus).slug;
                }
                return i;
            } else if (user2.premium) {
                return a.b.getDrawable(2131232322).mutate();
            } else {
                return null;
            }
        } else if (this.Ja != null && (fi7Var = this.W5) != null && fi7.E0(fi7Var.k) != 1271266957 && this.Ja.signature_profiles) {
            long n = km3.n(this.W5.k.from_id);
            int i2 = (n > 0L ? 1 : (n == 0L ? 0 : -1));
            int i3 = this.g6;
            if (i2 >= 0) {
                TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(n));
                if (a2 != null) {
                    TLRPC.EmojiStatus emojiStatus2 = a2.emoji_status;
                    if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                        this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).slug;
                    }
                }
                return uwc.i(a2);
            }
            TLRPC.Chat N0 = pq7.v1(i3).N0(Long.valueOf(-n));
            if (N0 != null) {
                TLRPC.EmojiStatus emojiStatus3 = N0.emoji_status;
                if (emojiStatus3 instanceof TLRPC.TL_emojiStatusCollectible) {
                    this.Oa = ((TLRPC.TL_emojiStatusCollectible) emojiStatus3).slug;
                }
                return Long.valueOf(km3.f(emojiStatus3));
            }
            return null;
        } else {
            return null;
        }
    }

    private int getCommentButtonHeight() {
        float f;
        if (B2()) {
            return cn.M(24.0f);
        }
        if (Y3()) {
            f = 41.3f;
        } else {
            f = 43.0f;
        }
        return cn.M(f);
    }

    private static TextPaint getCompactAdminPaint() {
        TextPaint textPaint = Je;
        if (textPaint == null) {
            textPaint = new TextPaint(l8c.O2);
            Je = textPaint;
        }
        textPaint.setTypeface(l8c.O2.getTypeface());
        Je.setTextSize(l8c.O2.getTextSize() - cn.M(1.5f));
        return Je;
    }

    private float getCompactAfterTextTimeX() {
        int M;
        int compactLeft = getCompactLeft();
        if (this.k7) {
            M = 0;
        } else {
            M = this.W5.v2 + cn.M(6.0f);
        }
        return compactLeft + M;
    }

    private float getCompactAfterTextTimeY() {
        int lineBaseline;
        ArrayList arrayList = this.W5.C2;
        ci7 ci7Var = (ci7) y50.g(1, arrayList);
        StaticLayout staticLayout = ci7Var.e;
        if (staticLayout != null && staticLayout.getLineCount() != 0 && this.U9.getLineCount() != 0) {
            int lineCount = ci7Var.e.getLineCount() - 1;
            lg2 lg2Var = this.Hb;
            float r = ci7Var.r(arrayList, lg2Var) + this.x0 + ci7Var.f + lg2Var.k0;
            boolean z = this.k7;
            StaticLayout staticLayout2 = ci7Var.e;
            if (z) {
                lineBaseline = cn.M(2.0f) + staticLayout2.getLineBottom(lineCount);
            } else {
                lineBaseline = staticLayout2.getLineBaseline(lineCount) - this.U9.getLineBaseline(0);
            }
            return r + lineBaseline;
        }
        return (this.m7 - cn.M(7.5f)) - this.U9.getHeight();
    }

    private int getCompactHeaderAboveNameHeight() {
        if (this.Uc) {
            return 0;
        }
        return this.Tc;
    }

    private int getCompactHeaderColor() {
        return l8c.u0(l8c.z6, this.pc);
    }

    private static int getCompactHeaderTextShrink() {
        return cn.M(1.0f);
    }

    private int getCompactInShift() {
        if (B2()) {
            return (((getCompactAvatarColumnWidth() + cn.M(12.0f)) + getCompactWideInset()) - cn.M(20.0f)) - getExtraTextX();
        }
        return 0;
    }

    private int getCompactNameLift() {
        if (m2()) {
            return cn.M(2.0f);
        }
        return 0;
    }

    private int getCompactNameTimeWidth() {
        int i;
        if (G2() && (i = this.V9) > 0) {
            return cn.M(8.0f) + i + getCompactPaidShift();
        }
        return 0;
    }

    private float getCompactNameTimeX() {
        float compactLeft = getCompactLeft();
        if (this.F9) {
            compactLeft += getNameAvatarOffset();
        }
        if (this.Na != 0) {
            compactLeft += cn.M(20.0f);
        }
        if (this.p9 != null) {
            compactLeft += this.q9;
        }
        if (this.Ma != null && this.Z6 <= 0) {
            compactLeft += cn.M(1.0f) + (cn.M(20.0f) - cn.M(2.0f));
        }
        if (this.u9 != null) {
            int i = 0;
            float lineWidth = this.u9.getLineWidth(0) + cn.M(8.0f);
            if (k2()) {
                i = cn.M(6.0f);
            }
            compactLeft += lineWidth + i;
        }
        return compactLeft + cn.M(8.0f) + getCompactPaidShift();
    }

    private float getCompactNameTimeY() {
        float f;
        if (this.L) {
            f = 9.0f;
        } else {
            f = 10.0f;
        }
        float M = ((cn.M(f) + getCompactHeaderAboveNameHeight()) - getCompactNameLift()) + this.Hb.k0;
        StaticLayout staticLayout = this.p9;
        if (staticLayout != null && this.U9 != null && staticLayout.getLineCount() > 0 && this.U9.getLineCount() > 0) {
            M += this.p9.getLineBaseline(0) - this.U9.getLineBaseline(0);
        }
        ai7 ai7Var = this.N;
        if (ai7Var != null) {
            zh7 zh7Var = ai7Var.m;
            if (zh7Var.j) {
                return (zh7Var.f - getTranslationY()) + M;
            }
        }
        return M;
    }

    private int getCompactPaidShift() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7.E0(fi7Var.k) < 0 && getStarsPrice() > 0) {
            return cn.M(2.0f);
        }
        return 0;
    }

    private int getCompactReactionsGap() {
        if (B2()) {
            return cn.M(6.0f);
        }
        return 0;
    }

    private int getCompactReactionsTrimDp() {
        if (B2() && this.W5 != null && this.N == null && !this.R.p && !this.F7) {
            return 1;
        }
        return 0;
    }

    private int getCompactSideButtonColumn() {
        fi7 fi7Var;
        if (this.Xb && this.Z8 != 0 && (fi7Var = this.W5) != null && fi7Var.f5()) {
            return cn.M(40.0f);
        }
        return 0;
    }

    private float getCompactSideMenuShift() {
        if (B2()) {
            return cn.M(71.0f) * this.h7;
        }
        return 0.0f;
    }

    private int getCompactSideMenuWidth() {
        if (this.g7) {
            return cn.M(71.0f);
        }
        return 0;
    }

    private float getCompactTextRight() {
        float left;
        if (this.N != null && this.O != null) {
            float compactContentWidth = getCompactContentWidth() + getCompactLeft();
            if (A2()) {
                left = this.ye;
            } else {
                left = getLeft();
            }
            return compactContentWidth - left;
        }
        return getCompactRight();
    }

    private int getCompactWideInset() {
        if (B2()) {
            return this.W5.B0();
        }
        return 0;
    }

    private iy1 getDraftMessageMeasureController() {
        xf2 xf2Var = this.rb;
        if (xf2Var != null) {
            return xf2Var.R();
        }
        return null;
    }

    private ColorMatrixColorFilter getFancyBlurFilter() {
        ColorMatrixColorFilter colorMatrixColorFilter = this.Z0;
        if (colorMatrixColorFilter == null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            cn.p2(colorMatrix, 0.9f);
            cn.i(colorMatrix, 0.6f);
            ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
            this.Z0 = colorMatrixColorFilter2;
            return colorMatrixColorFilter2;
        }
        return colorMatrixColorFilter;
    }

    private pr2 getForwardVerifiedSpan() {
        pr2 pr2Var = this.w1;
        if (pr2Var == null) {
            sr2 sr2Var = new sr2(getContext().getResources().getDrawable(2131232831).mutate(), getContext().getResources().getDrawable(2131232832).mutate());
            sr2Var.x = true;
            pr2Var = new pr2(0, sr2Var);
            this.w1 = pr2Var;
            pr2Var.d = false;
        }
        ((sr2) pr2Var.c).b.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.u9, this.pc), PorterDuff.Mode.MULTIPLY));
        this.w1.c((int) (l8c.R2.getTextSize() * 0.95f));
        return this.w1;
    }

    private int getGroupPhotosWidth() {
        int parentWidth = getParentWidth();
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.t1) {
            parentWidth = this.O0;
        }
        if (!cn.E && cn.S1()) {
            if (!cn.R1() || getResources().getConfiguration().orientation == 2) {
                return parentWidth - cn.o1(parentWidth, 0, 0);
            }
            return parentWidth;
        }
        return parentWidth;
    }

    private int getNameAvatarCompactSize() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.b3()) {
            return 20;
        }
        return 16;
    }

    private float getNameAvatarOffset() {
        float f;
        if (C2()) {
            f = getNameAvatarCompactSize() + 5;
        } else {
            f = 32.33f;
        }
        return cn.M(f);
    }

    private int getNameHeight() {
        int i;
        fi7 fi7Var;
        if (this.F9 && !C2()) {
            if (this.u9 == null) {
                return cn.M(31.0f);
            }
            return cn.M(37.66f);
        }
        if (B2() && (fi7Var = this.W5) != null && fi7Var.Z2()) {
            i = cn.M(2.0f);
        } else {
            i = 0;
        }
        return ((int) (l8c.Q2.getTextSize() + cn.M(5.0f))) + i;
    }

    private float getNameHeightAnimated() {
        float f;
        float f2;
        lg2 lg2Var = this.Hb;
        boolean z = lg2Var.S2;
        boolean z2 = this.F9;
        float f3 = 0.0f;
        if (z) {
            f = cn.X1(!z2, z2, lg2Var.N1);
        } else if (z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float textSize = l8c.Q2.getTextSize() + cn.M(5.0f);
        if (this.u9 == null) {
            f2 = 31.0f;
        } else {
            f2 = 35.0f;
        }
        float M = cn.M(f2);
        if (!C2()) {
            f3 = f;
        }
        return cn.V1(textSize, M, f3);
    }

    private ArrayList<TLRPC.Peer> getRecentRepliers() {
        TLRPC.MessageReplies messageReplies;
        ai7 ai7Var = this.N;
        if (ai7Var != null && !ai7Var.d.isEmpty() && (messageReplies = ((fi7) this.N.d.get(0)).k.replies) != null) {
            return messageReplies.recent_repliers;
        }
        TLRPC.MessageReplies messageReplies2 = this.W5.k.replies;
        if (messageReplies2 != null) {
            return messageReplies2.recent_repliers;
        }
        return null;
    }

    private n7a getRoundVideoTimeline() {
        TLRPC.Document document;
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            document = fi7Var.I0();
        } else {
            document = null;
        }
        if (document == null) {
            return null;
        }
        return this.W5.V1(m7a.a(document.id));
    }

    private int getSelectionOverlayColor() {
        int i;
        h8c h8cVar = this.pc;
        if (h8cVar == null) {
            return 0;
        }
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.Z3()) {
            i = l8c.Jc;
        } else {
            i = l8c.ma;
        }
        return h8cVar.h(i);
    }

    private int[] getSpokenWords() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.k != null && fi7Var.f5() && !fi7Var.M2) {
            return fi7Var.k.voiceTranscriptionWords;
        }
        return null;
    }

    private float getUseTranscribeButtonProgress() {
        lg2 lg2Var = this.Hb;
        boolean z = lg2Var.q1;
        boolean z2 = this.O4;
        if (z) {
            float f = lg2Var.N1;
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

    private float getVoiceHeaderShift() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && fi7Var.f5()) {
            float c = this.s3.c(this.Hb) - cn.M(48.0f);
            if (c > 0.0f && Q2()) {
                return xyb.z(-this.bd, getVoiceHeaderTop(), c, 0.0f);
            }
        }
        return 0.0f;
    }

    public static boolean h3() {
        return ol6.e(2);
    }

    public static StaticLayout i3(int i, TextPaint textPaint, CharSequence charSequence) {
        SpannableStringBuilder e4 = e4(charSequence);
        if (e4 != null && i > 0) {
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            CharSequence ellipsize = TextUtils.ellipsize(e4, textPaint, i, truncateAt);
            int M = cn.M(2.0f) + Math.max(1, (int) Math.ceil(Math.max(textPaint.measureText(ellipsize, 0, ellipsize.length()), Layout.getDesiredWidth(ellipsize, textPaint))));
            return ekb.c(ellipsize, textPaint, M, Layout.Alignment.ALIGN_NORMAL, 0.0f, truncateAt, M, 1, true);
        }
        return null;
    }

    public static void j4() {
        if (Fe == null) {
            TextPaint textPaint = new TextPaint(1);
            Fe = textPaint;
            Ge = xyb.h(textPaint, 1);
            TextPaint textPaint2 = new TextPaint(1);
            He = textPaint2;
            Ie = xyb.h(textPaint2, 1);
        }
        float textSize = l8c.i2.getTextSize() * 0.75f;
        Fe.setTextSize(textSize);
        Ge.setTextSize(textSize);
        He.setTextSize(l8c.S2.getTextSize() - getCompactHeaderTextShrink());
        Ie.setTextSize(l8c.T2.getTextSize() - getCompactHeaderTextShrink());
    }

    public static void p0(ImageReceiver imageReceiver) {
        Bitmap m;
        if (imageReceiver != null && (m = imageReceiver.m()) != null) {
            m.recycle();
            imageReceiver.f0(null);
        }
    }

    public static StaticLayout v(SpannableStringBuilder spannableStringBuilder, TextPaint textPaint, int i, int[] iArr, int[] iArr2) {
        return StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, i).setIndents(iArr, iArr2).setMaxLines(2).setBreakStrategy(0).setHyphenationFrequency(0).setEllipsize(TextUtils.TruncateAt.END).setIncludePad(false).build();
    }

    public static zf2 x0(int i, String str, int i2, float f) {
        zf2 zf2Var = new zf2();
        zf2Var.a = i;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(str, l8c.G2, i2, TextUtils.TruncateAt.END), l8c.G2, cn.M(2.0f) + i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        zf2Var.d = staticLayout;
        zf2Var.b = f;
        if (staticLayout.getLineCount() > 0) {
            zf2Var.c = ((float) (zf2Var.b - Math.ceil(zf2Var.d.getLineWidth(0)))) / 2.0f;
            zf2Var.c -= (int) zf2Var.d.getLineLeft(0);
        }
        return zf2Var;
    }

    public static boolean x2(float f, float f2, float f3, float f4) {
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

    public final void A0(TLRPC.Document document) {
        if (document == null) {
            return;
        }
        long[] t = wz5.z().t(ok4.D(document));
        if (t != null) {
            z0(t[0], t[1]);
        } else {
            z0(this.W5.H0, document.size);
        }
    }

    public final void A1(Canvas canvas, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, float f2, float f3, float f4, boolean z6, boolean z7) {
        float photoBottom;
        float f5;
        float f6;
        float f7;
        int M;
        int M2;
        int i;
        Drawable f22;
        Drawable drawable;
        int u0;
        float f8;
        fi7 fi7Var;
        boolean z8 = (f4 == 1.0f || z6) ? false : true;
        float f9 = (f4 * 0.5f) + 0.5f;
        float f10 = z8 ? f * f4 : f;
        if (this.P1 != 7 || ((fi7Var = this.W5) != null && fi7Var.r4())) {
            photoBottom = getPhotoBottom() + this.z0;
        } else {
            photoBottom = f3 - ((1.0f - getVideoTranscriptionProgress()) * (this.R.i(this.Hb.N1) + cn.M(this.M ? 4.0f : 5.0f)));
        }
        float M3 = photoBottom - cn.M(8.5f);
        fi7 fi7Var2 = this.W5;
        float M4 = (fi7Var2 == null || !fi7Var2.W2()) ? 0.0f : cn.M(-6.0f);
        float f11 = 22.0f;
        if (z3) {
            dw7 dw7Var = l8c.y3;
            if (Y3()) {
                if (this.W5.d6()) {
                    f5 = 1.0f;
                    u0 = l8c.u0(l8c.Tc, this.pc);
                    int i2 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    dw7Var.getClass();
                    f7 = 4.0f;
                    di0.p(dw7Var, ((i2 - cn.M(f8)) - cn.M(12.0f)) + M4, (M3 - cn.M(12.0f)) + f2);
                    dw7Var.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    f5 = 1.0f;
                    f7 = 4.0f;
                    u0 = l8c.u0(l8c.ed, this.pc);
                    int i3 = this.l7;
                    f8 = z5 ? 24.0f : 22.0f;
                    dw7Var.getClass();
                    di0.p(dw7Var, ((i3 - cn.M(f8)) - cn.M(12.0f)) + M4, (M3 - cn.M(12.0f)) + f2);
                    dw7Var.setAlpha((int) (f10 * 255.0f));
                }
                f6 = 18.5f;
            } else {
                f5 = 1.0f;
                f7 = 4.0f;
                u0 = l8c.u0(l8c.yb, this.pc);
                dw7Var.getClass();
                f6 = 18.5f;
                di0.p(dw7Var, (this.l7 - cn.M(18.5f)) - cn.M(12.0f), ((f3 - cn.M(8.5f)) - cn.M(12.0f)) + f2);
                dw7Var.setAlpha((int) (f10 * 255.0f));
            }
            dw7Var.a(u0);
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, dw7Var.getBounds().centerX(), dw7Var.getBounds().centerY());
            }
            dw7Var.draw(canvas);
            dw7Var.setAlpha(255);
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
            if (Y3()) {
                if (z6) {
                    canvas.save();
                }
                if (this.W5.d6()) {
                    drawable = f2("drawableMsgStickerCheck");
                    if (z) {
                        if (z6) {
                            canvas.translate(cn.M(4.8f) * (f5 - f4), 0.0f);
                        }
                        di0.p(drawable, ((this.l7 - cn.M(z5 ? 28.3f : 26.3f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    } else {
                        di0.p(drawable, ((this.l7 - cn.M(z5 ? 23.5f : 21.5f)) - drawable.getIntrinsicWidth()) + M4, (M3 - drawable.getIntrinsicHeight()) + f2);
                    }
                    drawable.setAlpha((int) (this.q4 * 255.0f * f10));
                } else {
                    if (z) {
                        if (z6) {
                            canvas.translate((f5 - f4) * cn.M(4.8f), 0.0f);
                        }
                        di0.p(l8c.z3, (this.l7 - cn.M(z5 ? 28.3f : 26.3f)) - l8c.z3.getIntrinsicWidth(), (M3 - l8c.z3.getIntrinsicHeight()) + f2);
                    } else {
                        di0.p(l8c.z3, (this.l7 - cn.M(z5 ? 23.5f : 21.5f)) - l8c.z3.getIntrinsicWidth(), (M3 - l8c.z3.getIntrinsicHeight()) + f2);
                    }
                    l8c.z3.setAlpha((int) (this.q4 * 255.0f * f10));
                    drawable = l8c.z3;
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
                        canvas.translate((f5 - f4) * cn.M(f7), 0.0f);
                    }
                    f22 = f2(z7 ? "drawableMsgOutCheckReadSelected" : "drawableMsgOutCheckRead");
                    di0.p(f22, ((this.l7 - cn.M(22.5f)) - f22.getIntrinsicWidth()) + M4, ((f3 - cn.M((this.I || this.H) ? 9.0f : 8.0f)) - f22.getIntrinsicHeight()) + f2);
                } else {
                    f22 = f2(z7 ? "drawableMsgOutCheckSelected" : "drawableMsgOutCheck");
                    di0.p(f22, ((this.l7 - cn.M(f6)) - f22.getIntrinsicWidth()) + M4, ((f3 - cn.M((this.I || this.H) ? 9.0f : 8.0f)) - f22.getIntrinsicHeight()) + f2);
                }
                f22.setAlpha((int) (f10 * 255.0f));
                if (z8) {
                    canvas.save();
                    canvas.scale(f9, f9, f22.getBounds().centerX(), f22.getBounds().centerY());
                }
                f22.draw(canvas);
                if (z8) {
                    canvas.restore();
                }
                if (z6) {
                    canvas.restore();
                }
                f22.setAlpha(255);
            }
        }
        if (z) {
            if (Y3()) {
                Drawable f23 = this.W5.d6() ? f2("drawableMsgStickerHalfCheck") : l8c.A3;
                di0.p(f23, ((this.l7 - cn.M(z5 ? 23.5f : 21.5f)) - f23.getIntrinsicWidth()) + M4, (M3 - f23.getIntrinsicHeight()) + f2);
                f23.setAlpha((int) (this.q4 * 255.0f * f10));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, f23.getBounds().centerX(), f23.getBounds().centerY());
                }
                f23.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                f23.setAlpha(255);
            } else {
                Drawable f24 = f2(z7 ? "drawableMsgOutHalfCheckSelected" : "drawableMsgOutHalfCheck");
                di0.p(f24, (this.l7 - cn.M(18.0f)) - f24.getIntrinsicWidth(), ((f3 - cn.M((this.I || this.H) ? 9.0f : 8.0f)) - f24.getIntrinsicHeight()) + f2);
                f24.setAlpha((int) (f10 * 255.0f));
                if (z8 || z6) {
                    canvas.save();
                    canvas.scale(f9, f9, f24.getBounds().centerX(), f24.getBounds().centerY());
                }
                f24.draw(canvas);
                if (z8 || z6) {
                    canvas.restore();
                }
                f24.setAlpha(255);
            }
        }
        if (z4) {
            boolean Y3 = Y3();
            int i4 = this.l7;
            if (Y3) {
                M = i4 - cn.M(34.5f);
                M2 = cn.M(26.5f);
            } else {
                M = i4 - cn.M(32.0f);
                if (!this.I && !this.H) {
                    f11 = 21.0f;
                }
                M2 = cn.M(f11);
            }
            float f12 = (f3 - M2) + f2;
            RectF rectF = this.i4;
            rectF.set((int) (M + M4), f12, cn.M(14.0f) + i, cn.M(14.0f) + f12);
            int alpha = l8c.Z1.getAlpha();
            l8c.Z1.setAlpha((int) (alpha * f10));
            canvas.drawRoundRect(rectF, cn.M(f5), cn.M(f5), l8c.Z1);
            l8c.Z1.setAlpha(alpha);
            di0.p(l8c.d4, cn.M(6.0f) + i, f12 + cn.M(2.0f));
            l8c.d4.setAlpha((int) (f10 * 255.0f));
            if (z8) {
                canvas.save();
                canvas.scale(f9, f9, l8c.d4.getBounds().centerX(), l8c.d4.getBounds().centerY());
            }
            l8c.d4.draw(canvas);
            l8c.d4.setAlpha(255);
            if (z8) {
                canvas.restore();
            }
        }
    }

    public final boolean A2() {
        ai7 ai7Var;
        if (B2() && (ai7Var = this.N) != null && this.O != null && !ai7Var.b && !ai7Var.i) {
            return true;
        }
        return false;
    }

    public final void A3(boolean z, boolean z2, boolean z3) {
        fi7 fi7Var;
        if (z || !z3 || (fi7Var = this.W5) == null || !fi7Var.a0) {
            CheckBoxBase checkBoxBase = this.p1;
            if (checkBoxBase != null) {
                checkBoxBase.f(-1, z2, z3);
            }
            CheckBoxBase checkBoxBase2 = this.o1;
            if (checkBoxBase2 != null) {
                checkBoxBase2.f(-1, z, z3);
            }
            xg7 xg7Var = this.sb;
            float f = 0.0f;
            if (xg7Var.e == z2) {
                if (xg7Var.f != z3 && !z3) {
                    if (z2) {
                        f = 1.0f;
                    }
                    xg7Var.d = f;
                    xg7Var.f = false;
                    return;
                }
                return;
            }
            xg7Var.e = z2;
            xg7Var.f = z3;
            if (z3) {
                xg7Var.c = SystemClock.elapsedRealtime();
            } else {
                if (z2) {
                    f = 1.0f;
                }
                xg7Var.d = f;
            }
            xg7Var.a();
            eg2 eg2Var = xg7Var.m;
            if (eg2Var != null) {
                eg2Var.invalidate();
                if (eg2Var.getParent() != null) {
                    ((ViewGroup) eg2Var.getParent()).invalidate();
                }
            }
        }
    }

    public final boolean B(MotionEvent motionEvent) {
        RectF rectF;
        xf2 xf2Var;
        l4a l4aVar;
        boolean z = false;
        if (this.u9 != null && (rectF = this.x9) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = rectF.contains((int) motionEvent.getX(), (int) S1(motionEvent));
            if (motionEvent.getAction() == 0) {
                SpannableString spannableString = new SpannableString(this.u9.getText());
                lp0[] lp0VarArr = (lp0[]) spannableString.getSpans(0, spannableString.length(), lp0.class);
                if (contains && lp0VarArr != null && lp0VarArr.length > 0) {
                    z = true;
                }
                this.d3 = z;
                if (z && (l4aVar = this.f3) != null) {
                    l4aVar.setHotspot((int) motionEvent.getX(), (int) S1(motionEvent));
                    this.f3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.d3 && (xf2Var = this.rb) != null) {
                    xf2Var.k(this);
                }
                l4a l4aVar2 = this.f3;
                if (l4aVar2 != null) {
                    l4aVar2.setState(StateSet.NOTHING);
                }
                this.d3 = false;
            }
            return this.d3;
        }
        this.d3 = false;
        return false;
    }

    public final void B0(int i) {
        int i2;
        int u0;
        int i3;
        int i4;
        int i5;
        if (this.W5.S4()) {
            if (this.W5.a4()) {
                i5 = l8c.Ib;
            } else {
                i5 = l8c.vd;
            }
            u0 = l8c.u0(i5, this.pc);
        } else {
            if (i == 0) {
                if (this.K5) {
                    if (this.W5.a4()) {
                        i3 = l8c.Cb;
                    } else {
                        i3 = l8c.id;
                    }
                    u0 = l8c.u0(i3, this.pc);
                } else {
                    ss9 ss9Var = this.w8;
                    if (ss9Var != null) {
                        u0 = ss9Var.h();
                    } else {
                        ss9 ss9Var2 = this.y8;
                        if (ss9Var2 != null) {
                            u0 = ss9Var2.h();
                        }
                    }
                }
            }
            if (this.W5.a4()) {
                i2 = l8c.Ib;
            } else {
                i2 = l8c.vd;
            }
            u0 = l8c.u0(i2, this.pc);
        }
        Drawable[] drawableArr = this.M2;
        Drawable drawable = drawableArr[i];
        if (drawable == null) {
            wf2 wf2Var = new wf2(this, i);
            bg2[] bg2VarArr = this.N2;
            bg2VarArr[i] = wf2Var;
            int[][] iArr = {StateSet.WILD_CARD};
            if (this.W5.a4()) {
                i4 = l8c.Ib;
            } else {
                i4 = l8c.vd;
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(iArr, new int[]{l8c.u0(i4, this.pc) & 436207615}), null, bg2VarArr[i]);
            drawableArr[i] = rippleDrawable;
            rippleDrawable.setCallback(this);
        } else {
            l8c.G1(drawable, u0 & 436207615, true);
        }
        drawableArr[i].setVisible(true, false);
    }

    public void B1(float r18, android.graphics.Canvas r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.B1(float, android.graphics.Canvas, boolean):void");
    }

    public final boolean B2() {
        fi7 fi7Var;
        if (C2() && (fi7Var = this.W5) != null && !fi7Var.a4()) {
            return true;
        }
        return false;
    }

    public final boolean B3(boolean z) {
        zp7 zp7Var;
        eg2 eg2Var;
        if (this.W5.f3()) {
            Drawable s = this.X0.s();
            if (s instanceof uj9) {
                final uj9 uj9Var = (uj9) s;
                String F0 = this.W5.F0();
                TLRPC.TL_messages_stickerSet p0 = x57.e0(this.g6).p0(F0);
                if (p0 == null) {
                    x57.e0(this.g6).f1(F0, true, true);
                    return false;
                }
                int G0 = this.W5.G0();
                if ("🎰".equals(this.W5.F0())) {
                    if (G0 >= 0 && G0 <= 64) {
                        w6b w6bVar = (w6b) uj9Var;
                        if (w6bVar.W0 == null && !w6bVar.X0) {
                            int i = G0 - 1;
                            int T = w6b.T(i & 3);
                            int T2 = w6b.T((i >> 2) & 3);
                            int T3 = w6b.T(i >> 4);
                            if (T == 4 && T2 == 4 && T3 == 4) {
                                T = 5;
                                T3 = 5;
                                T2 = 5;
                            }
                            w6bVar.d1 = T;
                            w6bVar.e1 = T2;
                            w6bVar.f1 = T3;
                            fi7 messageObject = getMessageObject();
                            int i2 = getMessageObject().K1;
                            w6bVar.X0 = true;
                            eg2Var = this;
                            Utilities.e.b(new me5(w6bVar, p0, i2, messageObject, eg2Var, z, (byte) 4));
                        } else {
                            eg2Var = this;
                        }
                        if (eg2Var.W5.Z3()) {
                            uj9Var.O(Integer.MAX_VALUE, eg2Var.Ob);
                        }
                        eg2Var.W5.n1 = false;
                    } else {
                        eg2Var = this;
                    }
                    if (uj9Var.o0 == null && !uj9Var.a1 && p0.documents.size() > 0) {
                        w6b w6bVar2 = (w6b) uj9Var;
                        if (w6bVar2.o0 == null && !w6bVar2.a1) {
                            w6bVar2.a1 = true;
                            Utilities.e.b(new fl7(w6bVar2, p0, eg2Var.getMessageObject().K1, eg2Var.getMessageObject(), eg2Var, (byte) 28));
                            return true;
                        }
                    }
                } else {
                    if (uj9Var.o0 == null && !uj9Var.a1 && p0.documents.size() > 0) {
                        TLRPC.Document document = p0.documents.get(0);
                        ok4.I(this.g6);
                        File M = ok4.M(document, null, true, true);
                        if (uj9Var.o0 == null && !uj9Var.a1) {
                            final String z2 = cn.z2(M, 0);
                            if (TextUtils.isEmpty(z2)) {
                                ix3.q(this.g6).a(ok4.t(null, document), this.W5, this);
                                ok4.I(this.g6).a0(document, p0, 1, 1);
                            } else {
                                uj9Var.a1 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final uj9 uj9Var2 = uj9Var;
                                                String str = z2;
                                                if (uj9Var2.Y0) {
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            uj9 uj9Var3 = uj9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    uj9Var3.a1 = false;
                                                                    if (!uj9Var3.X0 && uj9Var3.Y0) {
                                                                        uj9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    uj9Var3.g();
                                                                    uj9Var3.E();
                                                                    uj9Var3.t();
                                                                    return;
                                                                default:
                                                                    uj9Var3.X0 = false;
                                                                    if (!uj9Var3.a1 && uj9Var3.Y0) {
                                                                        uj9Var3.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                uj9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (uj9Var2.W0 != null) {
                                                    i3 = uj9Var2.W0.a[0];
                                                }
                                                if (uj9Var2.W0 != null) {
                                                    int i4 = uj9Var2.W0.a[1];
                                                }
                                                cn.g3(new ds7(uj9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final uj9 uj9Var3 = uj9Var;
                                                uj9Var3.o0 = RLottieNative.b(z2, uj9Var3.e, null, null);
                                                cn.g3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        uj9 uj9Var32 = uj9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                uj9Var32.a1 = false;
                                                                if (!uj9Var32.X0 && uj9Var32.Y0) {
                                                                    uj9Var32.y(true);
                                                                    return;
                                                                }
                                                                uj9Var32.g();
                                                                uj9Var32.E();
                                                                uj9Var32.t();
                                                                return;
                                                            default:
                                                                uj9Var32.X0 = false;
                                                                if (!uj9Var32.a1 && uj9Var32.Y0) {
                                                                    uj9Var32.y(true);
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
                        ix3.q(this.g6).v(this);
                    }
                    if (G0 >= 0 && G0 < p0.documents.size()) {
                        if (!z && this.W5.Z3() && (zp7Var = (zp7) pq7.v1(this.g6).G3.get(F0)) != null && zp7Var.b == G0) {
                            uj9Var.O(zp7Var.a, this.Ob);
                        }
                        TLRPC.Document document2 = p0.documents.get(Math.max(G0, 0));
                        ok4.I(this.g6);
                        File M2 = ok4.M(document2, null, true, true);
                        if (uj9Var.W0 == null && !uj9Var.X0) {
                            final String z22 = cn.z2(M2, 0);
                            if (TextUtils.isEmpty(z22)) {
                                ix3.q(this.g6).a(ok4.t(null, document2), this.W5, this);
                                ok4.I(this.g6).a0(document2, p0, 1, 1);
                                this.W5.n1 = false;
                            } else {
                                if (z && uj9Var.U == null && uj9Var.V == null && uj9Var.T == null) {
                                    uj9Var.N = (byte) 2;
                                    uj9Var.Z0 = true;
                                }
                                uj9Var.X0 = true;
                                Utilities.e.b(new Runnable() {
                                    @Override
                                    public final void run() {
                                        int i3 = 0;
                                        switch (r3) {
                                            case 0:
                                                final uj9 uj9Var2 = uj9Var;
                                                String str = z22;
                                                if (uj9Var2.Y0) {
                                                    cn.g3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b = r2;
                                                            uj9 uj9Var32 = uj9Var2;
                                                            switch (b) {
                                                                case 0:
                                                                    uj9Var32.a1 = false;
                                                                    if (!uj9Var32.X0 && uj9Var32.Y0) {
                                                                        uj9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    uj9Var32.g();
                                                                    uj9Var32.E();
                                                                    uj9Var32.t();
                                                                    return;
                                                                default:
                                                                    uj9Var32.X0 = false;
                                                                    if (!uj9Var32.a1 && uj9Var32.Y0) {
                                                                        uj9Var32.y(true);
                                                                        return;
                                                                    }
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                                uj9Var2.W0 = RLottieNative.b(str, null, null, null);
                                                if (uj9Var2.W0 != null) {
                                                    i3 = uj9Var2.W0.a[0];
                                                }
                                                if (uj9Var2.W0 != null) {
                                                    int i4 = uj9Var2.W0.a[1];
                                                }
                                                cn.g3(new ds7(uj9Var2, i3, (byte) 16));
                                                return;
                                            default:
                                                final uj9 uj9Var3 = uj9Var;
                                                uj9Var3.o0 = RLottieNative.b(z22, uj9Var3.e, null, null);
                                                cn.g3(new Runnable() {
                                                    @Override
                                                    public final void run() {
                                                        byte b = r2;
                                                        uj9 uj9Var32 = uj9Var3;
                                                        switch (b) {
                                                            case 0:
                                                                uj9Var32.a1 = false;
                                                                if (!uj9Var32.X0 && uj9Var32.Y0) {
                                                                    uj9Var32.y(true);
                                                                    return;
                                                                }
                                                                uj9Var32.g();
                                                                uj9Var32.E();
                                                                uj9Var32.t();
                                                                return;
                                                            default:
                                                                uj9Var32.X0 = false;
                                                                if (!uj9Var32.a1 && uj9Var32.Y0) {
                                                                    uj9Var32.y(true);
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
                        ix3.q(this.g6).v(this);
                        this.W5.n1 = false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean C(MotionEvent motionEvent) {
        xf2 xf2Var;
        if (this.u9 == null || (xf2Var = this.rb) == null || !xf2Var.b()) {
            return false;
        }
        boolean contains = this.v9.contains(motionEvent.getX(), motionEvent.getY());
        if (this.w9 == null) {
            this.w9 = new v71(this);
        }
        if (motionEvent.getAction() == 0) {
            this.w9.c(contains);
        } else if (motionEvent.getAction() == 2) {
            if (!contains) {
                this.w9.c(false);
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.w9.i) {
                this.rb.E1(this);
            }
            this.w9.c(false);
        } else if (motionEvent.getAction() == 3) {
            this.w9.c(false);
        }
        return this.w9.i;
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
        if (this.Hb.i && !z6) {
            return;
        }
        this.Rb = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Tb = ofFloat;
        if (z6) {
            ofFloat.setDuration(220L);
        } else {
            ofFloat.setDuration(150L);
        }
        this.Tb.setInterpolator(m93.f);
        this.Qb = i;
        this.Pb = i2;
        this.Tb.addUpdateListener(new v40((byte) 2, this, z));
        this.Tb.addListener(new a8((byte) 17, this, z));
        this.Sb = true;
        this.Tb.start();
    }

    public final void C1(Canvas canvas, float f, boolean z, float f2, StaticLayout staticLayout, float f3, boolean z2) {
        int i;
        float f4;
        lg2 lg2Var;
        sf2 sf2Var;
        String str;
        char c;
        char c2;
        char c3;
        int i2;
        int i3;
        int i4;
        float M;
        char c4;
        float f5;
        boolean z3;
        char c5;
        float f6;
        boolean z4;
        float f7;
        boolean z5;
        char c6;
        eg2 eg2Var;
        float f8;
        char c7;
        char c8;
        char c9;
        float M2;
        int i5;
        boolean z6;
        boolean z7;
        float f9;
        boolean z8;
        boolean z9;
        float f10;
        ?? r15;
        lg2 lg2Var2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i6;
        Paint g2;
        float f11;
        float f12;
        int M3;
        boolean z16;
        float photoBottom;
        qm9 qm9Var;
        int i7;
        float f13;
        int i8;
        boolean z17;
        float f14;
        lg2 lg2Var3;
        float f15;
        float f16;
        boolean z18;
        int i9;
        boolean z19;
        boolean z20;
        boolean z21;
        fi7 fi7Var;
        fi7 fi7Var2;
        TextPaint textPaint;
        int i10;
        int i11;
        eg2 eg2Var2 = this;
        Canvas canvas2 = canvas;
        if (((!eg2Var2.aa || eg2Var2.P) && eg2Var2.Y3()) || staticLayout == null) {
            return;
        }
        fi7 fi7Var3 = eg2Var2.W5;
        if ((!fi7Var3.Z || eg2Var2.O == null) && (i = fi7Var3.D) != 16) {
            if (i == 5) {
                TextPaint textPaint2 = l8c.N2;
                if (eg2Var2.B2()) {
                    i10 = eg2Var2.W5.a4() ? l8c.dc : l8c.Yd;
                } else {
                    i10 = l8c.Tc;
                }
                int u0 = l8c.u0(i10, eg2Var2.pc);
                boolean J2 = eg2Var2.J2();
                fi7 fi7Var4 = eg2Var2.W5;
                if (J2) {
                    i11 = fi7Var4.a4() ? l8c.Yb : l8c.Zd;
                } else {
                    i11 = fi7Var4.a4() ? l8c.dc : l8c.Yd;
                }
                textPaint2.setColor(or2.f(eg2Var2.getVideoTranscriptionProgress(), u0, l8c.u0(i11, eg2Var2.pc)));
            } else {
                boolean Y3 = eg2Var2.Y3();
                fi7 fi7Var5 = eg2Var2.W5;
                if (Y3) {
                    if (fi7Var5.d6()) {
                        l8c.N2.setColor(l8c.u0(l8c.Tc, eg2Var2.pc));
                    } else {
                        l8c.N2.setColor(l8c.u0(l8c.Vd, eg2Var2.pc));
                    }
                } else if (fi7Var5.a4()) {
                    l8c.N2.setColor(l8c.u0(z2 ? l8c.Yb : l8c.dc, eg2Var2.pc));
                } else {
                    l8c.N2.setColor(l8c.u0(z2 ? l8c.Zd : l8c.Yd, eg2Var2.pc));
                }
            }
            if (eg2Var2.G2() || eg2Var2.F2()) {
                l8c.N2.setColor(l8c.u0(z2 ? l8c.Zd : l8c.Yd, eg2Var2.pc));
            }
            float f17 = eg2Var2.getTransitionParams().M1 ? eg2Var2.getTransitionParams().N1 * f : f;
            if (f17 != 1.0f) {
                l8c.N2.setAlpha((int) (textPaint.getAlpha() * f17));
            }
            canvas2.save();
            if (eg2Var2.M && !eg2Var2.Y3() && !eg2Var2.G2() && !eg2Var2.F2()) {
                canvas2.translate(0.0f, cn.M(2.0f));
            }
            float f18 = eg2Var2.m7;
            lg2 lg2Var4 = eg2Var2.Hb;
            if (lg2Var4.x0) {
                f18 += lg2Var4.j0;
            }
            ai7 ai7Var = eg2Var2.N;
            if (ai7Var == null || !ai7Var.m.j) {
                f4 = f2;
            } else {
                f18 -= eg2Var2.getTranslationY();
                f4 = f2 + eg2Var2.N.m.g;
            }
            float f19 = f18;
            float f20 = f4;
            if (eg2Var2.M && eg2Var2.Y3()) {
                f19 += cn.M(1.0f);
            }
            float f21 = f19;
            if (lg2Var4.x0) {
                float f22 = eg2Var2.le;
                f4 += f22;
                f20 += f22;
            }
            float f23 = f4;
            boolean c62 = eg2Var2.W5.c6();
            qm9 qm9Var2 = eg2Var2.R;
            if (c62) {
                qm9Var2.getClass();
            }
            if (lg2Var4.U0) {
                f20 = dg9.d(1.0f, lg2Var4.N1, lg2Var4.Z0, f20);
            }
            float f24 = f20;
            boolean Y32 = eg2Var2.Y3();
            RectF rectF = eg2Var2.i4;
            sf2 sf2Var2 = eg2Var2.X0;
            if (Y32) {
                if (eg2Var2.F7) {
                    i6 = eg2Var2.B2() ? eg2Var2.getCommentButtonHeight() : cn.M(41.3f);
                } else {
                    i6 = 0;
                }
                int i12 = -i6;
                if (eg2Var2.W5.d6()) {
                    eg2Var2.P3();
                    g2 = eg2Var2.d2(1.0f, 1);
                } else {
                    g2 = eg2Var2.g2("paintChatTimeBackground");
                }
                int alpha = g2.getAlpha();
                float f25 = f17;
                l8c.N2.setAlpha((int) (eg2Var2.q4 * 255.0f * f25));
                fi7 fi7Var6 = eg2Var2.W5;
                if (fi7Var6 == null || fi7Var6.D != 4) {
                    f11 = f23;
                    f12 = f25;
                } else {
                    float f26 = sf2Var2.F() ? 1.0f : sf2Var2.l1;
                    if (!sf2Var2.D()) {
                        f26 = 0.0f;
                    }
                    f11 = f23;
                    f12 = cn.V1(0.35f, 1.0f, f26);
                }
                fi7 fi7Var7 = eg2Var2.W5;
                if (fi7Var7 != null && fi7Var7.B0) {
                    pn pnVar = eg2Var2.p0;
                    f12 *= pnVar == null ? 0.0f : pnVar.e();
                }
                g2.setAlpha((int) xyb.C(alpha, eg2Var2.q4, f12, 0.6f));
                if (eg2Var2.y4()) {
                    int M4 = cn.M(8.0f);
                    int i13 = yxa.U0;
                    if (i13 > 2) {
                        i13 -= 2;
                    }
                    M3 = Math.min(M4, cn.M(i13));
                    z16 = yxa.U0 >= 10;
                    c = 2;
                } else {
                    byte b = eg2Var2.P1;
                    if (b != 7 && b != 6 && eg2Var2.W5.D != 19) {
                        int[] iArr = sf2Var2.a1;
                        c = 2;
                        M3 = Math.min(cn.M(8.0f), Math.max(iArr[2], iArr[3]));
                        z16 = yxa.U0 >= 10;
                    } else {
                        c = 2;
                        int M5 = cn.M(4.0f);
                        fi7 fi7Var8 = eg2Var2.W5;
                        M3 = M5 + ((fi7Var8 == null || !fi7Var8.W2()) ? 0 : cn.M(8.0f));
                        z16 = false;
                    }
                }
                fi7 fi7Var9 = eg2Var2.W5;
                float M6 = f11 + ((fi7Var9 == null || !fi7Var9.W2()) ? 0 : cn.M(-6.0f));
                if (eg2Var2.m0 != 0) {
                    M6 -= cn.M(18.0f);
                }
                float M7 = M6 - cn.M(z16 ? 6.0f : 4.0f);
                fi7 fi7Var10 = eg2Var2.W5;
                float M8 = (fi7Var10 == null || !fi7Var10.W2()) ? 0.0f : cn.M(2.0f);
                int i14 = M3;
                if (eg2Var2.P1 != 7 || ((fi7Var2 = eg2Var2.W5) != null && fi7Var2.r4())) {
                    photoBottom = eg2Var2.getPhotoBottom() + eg2Var2.z0;
                } else {
                    photoBottom = f21 - ((1.0f - eg2Var2.getVideoTranscriptionProgress()) * (qm9Var2.i(lg2Var4.N1) + cn.M(eg2Var2.M ? 4.0f : 5.0f)));
                }
                float f27 = photoBottom;
                float M9 = f27 - cn.M(23.0f);
                float max = Math.max(cn.M(17.0f), l8c.N2.getTextSize() + cn.M(5.0f));
                if (eg2Var2.P1 != 7 || eg2Var2.B2() || eg2Var2.getVideoTranscriptionProgress() != 0.0f || (((fi7Var = eg2Var2.W5) != null && fi7Var.r4()) || !qm9Var2.p)) {
                    qm9Var = qm9Var2;
                    i7 = i14;
                } else {
                    max = cn.M(18.0f);
                    qm9Var = qm9Var2;
                    canvas2.translate(Math.min(sf2Var2.q() + cn.M(55.0f), (eg2Var2.l7 - cn.M(18.0f)) - ((M8 * 2.0f) + (f3 + cn.M((z16 ? 12 : 8) + (eg2Var2.W5.a4() ? 20 : 0))))) - M7, sf2Var2.w() - (M9 + max));
                    i7 = (int) (max / 2.0f);
                }
                float f28 = M7 - M8;
                float f29 = M8 + M7 + f3;
                int i15 = z16 ? 12 : 8;
                if (eg2Var2.W5.a4()) {
                    f13 = max;
                    i8 = (eg2Var2.W5.D == 19 ? 4 : 0) + 20;
                } else {
                    f13 = max;
                    i8 = 0;
                }
                rectF.set(f28, M9, f29 + cn.M(i15 + i8), M9 + f13);
                sp5 sp5Var = eg2Var2.d6;
                if (sp5Var != null) {
                    sp5Var.c(canvas2, rectF, i7);
                } else if (!fi7.m4(eg2Var2.W5.k)) {
                    if (eg2Var2.W5.C2() && eg2Var2.W5.D != 5) {
                        eg2Var2.H4.rewind();
                        float f30 = i7;
                        eg2Var2.H4.addRoundRect(rectF, f30, f30, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(eg2Var2.H4);
                        ImageReceiver imageReceiver = eg2Var2.W5.A5() ? sf2Var2 : eg2Var2.Y0;
                        float alpha2 = imageReceiver.getAlpha();
                        imageReceiver.setAlpha(0.5f * alpha2);
                        imageReceiver.g(canvas2);
                        imageReceiver.setAlpha(alpha2);
                        canvas2.restore();
                        Paint g22 = eg2Var2.g2("paintChatTimeBackground");
                        int alpha3 = g22.getAlpha();
                        g22.setAlpha((int) (alpha3 * eg2Var2.r4 * 0.4f));
                        canvas2.drawRoundRect(rectF, f30, f30, g22);
                        g22.setAlpha(alpha3);
                    } else {
                        eg2Var2.P3();
                        float f31 = i7;
                        canvas2.drawRoundRect(rectF, f31, f31, g2);
                    }
                }
                g2.setAlpha(alpha);
                float f32 = -staticLayout.getLineLeft(0);
                fi7 fi7Var11 = eg2Var2.W5;
                float M10 = f32 + ((fi7Var11 == null || !fi7Var11.W2()) ? 0 : cn.M(-6.0f));
                if (eg2Var2.W5.c6()) {
                    qm9Var.getClass();
                }
                if ((!hh2.T(eg2Var2.Ja) || eg2Var2.Ja.megagroup) && (eg2Var2.W5.k.flags & 1024) == 0 && eg2Var2.Fa == null && !eg2Var2.w6) {
                    i4 = i12;
                    lg2Var = lg2Var4;
                    str = "paintChatTimeBackground";
                    f21 = f21;
                    sf2Var = sf2Var2;
                    z17 = false;
                    c2 = 6;
                    f14 = M10;
                    f17 = f25;
                    c3 = 4;
                } else {
                    float lineWidth = (eg2Var2.V9 - staticLayout.getLineWidth(0)) + M10;
                    qm9Var.getClass();
                    int b2 = lg2Var4.b();
                    int i16 = lg2Var4.d2;
                    if (i16 >= 0 && i16 != b2 && !eg2Var2.Sb) {
                        eg2Var2.C0(i16, b2, z);
                    }
                    boolean z22 = eg2Var2.Sb;
                    if (z22) {
                        b2 = eg2Var2.Pb;
                    }
                    boolean z23 = (b2 & 4) != 0;
                    boolean z24 = (b2 & 8) != 0;
                    if (z22) {
                        int i17 = eg2Var2.Qb;
                        if ((i17 & 4) != 0) {
                            i9 = i17;
                            z19 = true;
                        } else {
                            i9 = i17;
                            z19 = false;
                        }
                        if ((i9 & 8) != 0) {
                            z21 = false;
                            z20 = true;
                        } else {
                            z20 = false;
                            z21 = false;
                        }
                        float f33 = i12;
                        lg2Var3 = lg2Var4;
                        f15 = lineWidth;
                        str = "paintChatTimeBackground";
                        sf2Var = sf2Var2;
                        c2 = 6;
                        i4 = i12;
                        boolean z25 = z20;
                        z17 = z21;
                        float f34 = M6;
                        c3 = 4;
                        eg2Var2.U0(canvas2, z19, z25, f21, f25, f33, f34, 1.0f - eg2Var2.Rb, z2);
                        boolean z26 = z19;
                        boolean z27 = z23;
                        boolean z28 = z24;
                        eg2Var2.U0(canvas, z27, z28, f21, f25, f33, f34, eg2Var2.Rb, z2);
                        f21 = f21;
                        f16 = f34;
                        z18 = z27;
                        f17 = f25;
                        if (!eg2Var2.W5.a4()) {
                            if (!z26 && !z25) {
                                eg2Var2.F1(canvas, f17, f33, f16, 1.0f - eg2Var2.Rb, z2);
                            }
                            if (!z18 && !z28) {
                                eg2Var2.F1(canvas, f17, f33, f16, eg2Var2.Rb, z2);
                            }
                        }
                    } else {
                        lg2Var3 = lg2Var4;
                        float f35 = M6;
                        f15 = lineWidth;
                        boolean z29 = z23;
                        str = "paintChatTimeBackground";
                        boolean z30 = z24;
                        sf2Var = sf2Var2;
                        c2 = 6;
                        c3 = 4;
                        i4 = i12;
                        z17 = false;
                        if (!eg2Var2.W5.a4() && !z29 && !z30) {
                            eg2Var2.F1(canvas, f25, i4, f35, 1.0f, z2);
                        }
                        eg2Var2 = this;
                        eg2Var2.U0(canvas, z29, z30, f21, f25, i4, f35, 1.0f, z2);
                        f21 = f21;
                        f16 = f35;
                        z18 = z29;
                        f17 = f25;
                    }
                    if (eg2Var2.W5.a4()) {
                        canvas2 = canvas;
                        eg2Var2.F1(canvas2, f17, i4, f16, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    lg2Var = lg2Var3;
                    lg2Var.d2 = lg2Var3.b();
                    if (z18 && z && eg2Var2.getParent() != null) {
                        ((View) eg2Var2.getParent()).invalidate();
                    }
                    f14 = f15;
                }
                canvas2.save();
                float f36 = f24 + f14;
                eg2Var2.S9 = f36;
                float M11 = (f27 - cn.M(7.3f)) - staticLayout.getHeight();
                eg2Var2.T9 = M11;
                canvas2.translate(f36, M11);
                o3(canvas);
                staticLayout.draw(canvas2);
                canvas2.restore();
                l8c.N2.setAlpha(255);
                c6 = z17;
                z3 = z16;
            } else {
                lg2Var = lg2Var4;
                sf2Var = sf2Var2;
                str = "paintChatTimeBackground";
                c = 2;
                c2 = 6;
                c3 = 4;
                if (eg2Var2.W5.C4()) {
                    i3 = -cn.M(48.0f);
                    if (eg2Var2.k7) {
                        i3 -= cn.M(4.0f);
                    }
                } else {
                    if (eg2Var2.F7) {
                        i2 = eg2Var2.B2() ? eg2Var2.getCommentButtonHeight() : cn.M(43.0f);
                    } else {
                        i2 = 0;
                    }
                    i3 = -i2;
                }
                i4 = i3;
                if (eg2Var2.G2()) {
                    M = eg2Var2.getCompactNameTimeY();
                } else if (eg2Var2.F2()) {
                    M = eg2Var2.getCompactAfterTextTimeY();
                } else {
                    M = ((f21 - cn.M((eg2Var2.I || eg2Var2.H) ? 7.5f : 6.5f)) - staticLayout.getHeight()) + i4;
                }
                float f37 = -staticLayout.getLineLeft(0);
                if (eg2Var2.W5.c6()) {
                    qm9Var2.getClass();
                }
                if ((!hh2.T(eg2Var2.Ja) || eg2Var2.Ja.megagroup) && (eg2Var2.W5.k.flags & 1024) == 0 && eg2Var2.Fa == null && !lg2Var.G && !eg2Var2.w6 && !lg2Var.C) {
                    c4 = 0;
                    f5 = M;
                } else {
                    float lineWidth2 = (f3 - staticLayout.getLineWidth(0)) + f37;
                    qm9Var2.getClass();
                    int b3 = lg2Var.b();
                    int i18 = lg2Var.d2;
                    if (i18 >= 0 && i18 != b3 && !eg2Var2.Sb) {
                        eg2Var2.C0(i18, b3, z);
                    }
                    boolean z31 = eg2Var2.Sb;
                    if (z31) {
                        b3 = eg2Var2.Pb;
                    }
                    boolean z32 = (b3 & 4) != 0;
                    boolean z33 = (b3 & 8) != 0;
                    if (z31) {
                        int i19 = eg2Var2.Qb;
                        boolean z34 = (i19 & 4) != 0;
                        if ((i19 & 8) != 0) {
                            f7 = M;
                            z5 = true;
                        } else {
                            f7 = M;
                            z5 = false;
                        }
                        float f38 = i4;
                        boolean z35 = z34;
                        float f39 = f17;
                        c5 = 0;
                        f5 = f7;
                        eg2Var2.U0(canvas2, z35, z5, f21, f39, f38, f23, 1.0f - eg2Var2.Rb, z2);
                        boolean z36 = z5;
                        boolean z37 = z32;
                        boolean z38 = z33;
                        eg2Var2.U0(canvas, z37, z38, f21, f39, f38, f23, eg2Var2.Rb, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z37;
                        f17 = f39;
                        if (!eg2Var2.W5.a4()) {
                            if (!z35 && !z36) {
                                eg2Var2.F1(canvas, f17, f38, f6, 1.0f - eg2Var2.Rb, z2);
                            }
                            if (!z4 && !z38) {
                                eg2Var2.F1(canvas, f17, f38, f6, eg2Var2.Rb, z2);
                            }
                        }
                    } else {
                        c5 = 0;
                        boolean z39 = z32;
                        boolean z40 = z33;
                        f5 = M;
                        if (!eg2Var2.W5.a4() && !z39 && !z40) {
                            eg2Var2.F1(canvas, f17, i4, f23, 1.0f, z2);
                        }
                        eg2Var2 = this;
                        float f40 = f17;
                        eg2Var2.U0(canvas, z39, z40, f21, f40, i4, f23, 1.0f, z2);
                        f21 = f21;
                        f6 = f23;
                        z4 = z39;
                        f17 = f40;
                    }
                    if (eg2Var2.W5.a4()) {
                        canvas2 = canvas;
                        eg2Var2.F1(canvas2, f17, i4, f6, 1.0f, z2);
                    } else {
                        canvas2 = canvas;
                    }
                    lg2Var.d2 = lg2Var.b();
                    if (z4 && z && eg2Var2.getParent() != null) {
                        ((View) eg2Var2.getParent()).invalidate();
                    }
                    f37 = lineWidth2;
                    c4 = c5;
                }
                canvas2.save();
                if (lg2Var.U0 && lg2Var.N1 != 1.0f) {
                    if (lg2Var.V0 != null) {
                        canvas2.translate(f24 + f37, f5);
                        int alpha4 = l8c.N2.getAlpha();
                        l8c.N2.setAlpha((int) (alpha4 * lg2Var.N1));
                        lg2Var.V0.draw(canvas2);
                        l8c.N2.setAlpha(alpha4);
                        lg2Var.W0.draw(canvas2);
                    } else {
                        int alpha5 = l8c.N2.getAlpha();
                        canvas2.save();
                        canvas2.translate(lg2Var.j1 + f37, f5);
                        float f41 = alpha5;
                        l8c.N2.setAlpha((int) ((1.0f - lg2Var.N1) * f41));
                        lg2Var.W0.draw(canvas2);
                        canvas2.restore();
                        canvas2.translate(f24 + f37, f5);
                        l8c.N2.setAlpha((int) (f41 * lg2Var.N1));
                        staticLayout.draw(canvas2);
                        l8c.N2.setAlpha(alpha5);
                    }
                } else {
                    float f42 = f24 + f37;
                    eg2Var2.S9 = f42;
                    eg2Var2.T9 = f5;
                    canvas2.translate(f42, f5);
                    o3(canvas);
                    staticLayout.draw(canvas2);
                }
                canvas2.restore();
                z3 = c4 == 1 ? 1 : 0;
                c6 = c4;
            }
            int i20 = i4;
            if (eg2Var2.W5.a4()) {
                int b4 = lg2Var.b();
                int i21 = lg2Var.d2;
                if (i21 >= 0 && i21 != b4 && !eg2Var2.Sb) {
                    eg2Var2.C0(i21, b4, z);
                }
                if (eg2Var2.Sb) {
                    b4 = eg2Var2.Pb;
                }
                boolean z41 = (b4 & 1) != 0 ? true : c6;
                boolean z42 = (b4 & 2) != 0 ? true : c6;
                if ((b4 & 4) != 0) {
                    i5 = b4;
                    z6 = true;
                } else {
                    i5 = b4;
                    z6 = c6;
                }
                if ((i5 & 8) != 0) {
                    z7 = z42;
                    f9 = f17;
                    z8 = z41;
                    z9 = true;
                } else {
                    z7 = z42;
                    f9 = f17;
                    z8 = z41;
                    z9 = c6;
                }
                if (eg2Var2.sd != 0.0f) {
                    canvas2.save();
                    f10 = 0.0f;
                    canvas2.translate(0.0f, eg2Var2.sd);
                    r15 = true;
                } else {
                    f10 = 0.0f;
                    r15 = c6;
                }
                if (eg2Var2.Sb) {
                    int i22 = eg2Var2.Qb;
                    if ((i22 & 1) != 0) {
                        z10 = z8;
                        z11 = true;
                    } else {
                        z10 = z8;
                        z11 = c6;
                    }
                    boolean z43 = (i22 & 2) != 0 ? true : c6;
                    if ((i22 & 4) != 0) {
                        z12 = z6;
                        z13 = true;
                    } else {
                        z12 = z6;
                        z13 = c6;
                    }
                    if ((i22 & 8) != 0) {
                        z14 = z9;
                        z15 = true;
                    } else {
                        z14 = z9;
                        z15 = c6;
                    }
                    if (!z13 && z43 && z7 && !z11 && z10) {
                        lg2Var2 = lg2Var;
                        f8 = f10;
                        z6 = z12;
                        c7 = 7;
                        c8 = 1;
                        eg2Var2.A1(canvas2, z10, z7, z6, z14, f9, z3, i20, f21, eg2Var2.Rb, true, z2);
                    } else {
                        f8 = f10;
                        lg2Var2 = lg2Var;
                        c7 = 7;
                        c8 = 1;
                        float f43 = i20;
                        eg2Var2.A1(canvas, z11, z43, z13, z15, f9, z3, f43, f21, 1.0f - eg2Var2.Rb, false, z2);
                        z6 = z12;
                        eg2Var2.A1(canvas, z10, z7, z6, z14, f9, z3, f43, f21, eg2Var2.Rb, false, z2);
                    }
                    eg2Var = this;
                    canvas2 = canvas;
                } else {
                    f8 = f10;
                    lg2Var2 = lg2Var;
                    c7 = 7;
                    c8 = 1;
                    canvas2 = canvas;
                    A1(canvas2, z8, z7, z6, z9, f9, z3, i20, f21, 1.0f, false, z2);
                    eg2Var = this;
                }
                if (r15 != false) {
                    canvas2.restore();
                }
                lg2Var2.d2 = lg2Var2.b();
                if (z && z6 && eg2Var.getParent() != null) {
                    ((View) eg2Var.getParent()).invalidate();
                }
            } else {
                eg2Var = eg2Var2;
                f8 = 0.0f;
                c7 = 7;
                c8 = 1;
            }
            canvas2.restore();
            if (eg2Var.wa != null) {
                if (eg2Var.ua == f8 || eg2Var.va == f8) {
                    eg2Var.y();
                }
                eg2Var.Aa.rewind();
                RectF rectF2 = cn.P;
                sf2 sf2Var3 = sf2Var;
                rectF2.set(sf2Var3.O0, sf2Var3.P0, sf2Var3.v(), sf2Var3.w());
                int[] iArr2 = sf2Var3.a1;
                float f44 = iArr2[c6];
                float[] fArr = eg2Var.Ba;
                fArr[c8] = f44;
                fArr[c6] = f44;
                float f45 = iArr2[c8];
                fArr[3] = f45;
                fArr[c] = f45;
                float f46 = iArr2[c];
                fArr[5] = f46;
                fArr[c3] = f46;
                float f47 = iArr2[3];
                fArr[c7] = f47;
                fArr[c2] = f47;
                Path path = eg2Var.Aa;
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF2, fArr, direction);
                canvas2.save();
                canvas2.clipPath(eg2Var.Aa);
                eg2Var.Aa.rewind();
                rectF2.set(eg2Var.ua - cn.M(12.0f), eg2Var.va - cn.M(8.0f), eg2Var.ua + l8c.F3.getIntrinsicWidth() + cn.M(14.0f) + eg2Var.wa.getWidth() + cn.M(12.0f), eg2Var.va + eg2Var.wa.getHeight() + cn.M(8.0f));
                eg2Var.Aa.addRoundRect(rectF2, cn.M(32.0f), cn.M(32.0f), direction);
                canvas2.clipPath(eg2Var.Aa, Region.Op.DIFFERENCE);
                if (eg2Var.pa == null) {
                    y8b y8bVar = eg2Var.za;
                    if (y8bVar == null) {
                        y8bVar = new y8b();
                        eg2Var.za = y8bVar;
                    }
                    y8bVar.h(or2.p(-1, 82));
                    eg2Var.za.setBounds((int) sf2Var3.O0, (int) sf2Var3.P0, (int) sf2Var3.v(), (int) sf2Var3.w());
                    eg2Var.za.draw(canvas2);
                }
                eg2Var.invalidate();
                canvas2.restore();
                canvas.saveLayerAlpha(0.0f, 0.0f, eg2Var.getWidth(), eg2Var.getHeight(), (int) (eg2Var.ta * 255.0f), 31);
                int alpha6 = l8c.c2.getAlpha();
                l8c.c2.setAlpha((int) (alpha6 * 0.7f));
                canvas.drawRoundRect(rectF2, cn.M(32.0f), cn.M(32.0f), l8c.c2);
                l8c.c2.setAlpha(alpha6);
                canvas.translate(eg2Var.ua + cn.M(4.0f), eg2Var.va);
                Drawable drawable = l8c.F3;
                char c10 = c6;
                drawable.setBounds(c10, c10, drawable.getIntrinsicWidth(), l8c.F3.getIntrinsicHeight());
                l8c.F3.draw(canvas);
                canvas.translate(l8c.F3.getIntrinsicWidth() + cn.M(6.0f), f8);
                eg2Var.wa.draw(canvas);
                canvas.restore();
                if (eg2Var.t2 != null && sf2Var3.U0 && eg2Var.D2 == 0) {
                    int i23 = yxa.U0;
                    if (i23 > c) {
                        M2 = cn.M(i23 - c9);
                        z3 = yxa.U0 >= 10 ? c8 : c10;
                    } else {
                        M2 = cn.M(i23);
                    }
                    int M12 = (int) (sf2Var3.O0 + cn.M(9.0f));
                    int M13 = (int) (sf2Var3.P0 + cn.M(6.0f));
                    float M14 = M12 - cn.M(4.0f);
                    float M15 = M13 - cn.M(1.5f);
                    int M16 = cn.M(4.0f) + eg2Var.c2 + M12;
                    if (z3) {
                        f8 = 2.0f;
                    }
                    rectF.set(M14, M15, cn.M(f8) + M16, cn.M(1.5f) + eg2Var.t2.getHeight() + M13);
                    canvas.drawRoundRect(rectF, M2, M2, eg2Var.g2(str));
                    canvas.save();
                    canvas.translate(M12 + (z3 ? c9 : c10), M13);
                    eg2Var.t2.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final boolean C2() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            fi7Var.getClass();
            return yxa.B0;
        }
        return l8c.h1(this.pc);
    }

    public final void C3(Drawable drawable, int i, int i2, int i3, int i4) {
        if (drawable != null) {
            pw7 pw7Var = this.kd;
            lg2 lg2Var = this.Hb;
            if (pw7Var != null && pw7Var.h) {
                this.sd = 0.0f;
            } else {
                float f = i2 + i4 + lg2Var.j0;
                this.sd = f - ((int) f);
            }
            drawable.setBounds((int) (i + lg2Var.h0), (int) (i2 + lg2Var.k0), (int) (i + i3 + lg2Var.i0), (int) (i2 + i4 + lg2Var.j0));
            if (drawable == this.T6) {
                this.Q8.set(drawable.getBounds());
            }
        }
    }

    public final boolean D(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.D(android.view.MotionEvent):boolean");
    }

    public final void D0() {
        fi7 fi7Var;
        xf2 xf2Var;
        TLRPC.WebPage webPage;
        TLRPC.User user;
        TLRPC.MessageMedia messageMedia;
        if (this.W5.C2() && !this.W5.A5()) {
            fi7 fi7Var2 = this.W5;
            if (!fi7Var2.O0) {
                if (this.rb != null && fi7Var2.A4()) {
                    this.rb.S0(this);
                    return;
                } else {
                    b4(this.k1, this.l1);
                    return;
                }
            }
        }
        fi7 fi7Var3 = this.W5;
        int i = fi7Var3.D;
        int i2 = 0;
        if (i == 20) {
            TLRPC.Message message = fi7Var3.k;
            if (message != null && (messageMedia = message.media) != null && !messageMedia.extended_media.isEmpty()) {
                TLRPC.ReplyMarkup replyMarkup = this.W5.k.reply_markup;
                if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                    ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
                    int size = arrayList.size();
                    while (i2 < size) {
                        TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList.get(i2);
                        i2++;
                        Iterator<TL_keyboard.KeyboardInlineButton> it = keyboardInlineButtonRow.buttons.iterator();
                        if (it.hasNext()) {
                            this.rb.S1(this, it.next());
                            return;
                        }
                    }
                }
            }
        } else if (i != 1 && !fi7Var3.W2()) {
            fi7 fi7Var4 = this.W5;
            int i3 = fi7Var4.D;
            if (i3 == 12) {
                long j = fi7.r1(fi7Var4.k).user_id;
                if (j != 0) {
                    user = pq7.v1(this.g6).a2(Long.valueOf(j));
                } else {
                    user = null;
                }
                this.rb.V(this, user, this.k1, this.l1);
            } else if (i3 == 5) {
                if (this.U3 != -1) {
                    E0(false);
                } else if (MediaController.x().H(this.W5) && !MediaController.x().G()) {
                    MediaController.x().P(this.W5, true);
                } else {
                    this.rb.f2(this, this.W5);
                }
            } else if (i3 == 8) {
                int i4 = this.U3;
                if (i4 != -1 && (i4 != 1 || !this.F1 || !this.N5)) {
                    if (i4 == 2 || i4 == 0) {
                        E0(false);
                        return;
                    }
                    return;
                }
                this.rb.n0(this, this.k1, this.l1, false);
            } else if (this.P1 != 4 && !fi7Var4.N2(true)) {
                fi7 fi7Var5 = this.W5;
                int i5 = fi7Var5.D;
                if (i5 != 4 && i5 != 17 && i5 != 23 && i5 != 24) {
                    byte b = this.P1;
                    if (b == 1) {
                        if (this.U3 == -1) {
                            this.rb.n0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (fi7Var5.a1 != null) {
                        xf2 xf2Var2 = this.rb;
                        if (xf2Var2 != null) {
                            xf2Var2.n0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (b == 2) {
                        if (this.U3 == -1 && (webPage = fi7.r1(fi7Var5.k).webpage) != null) {
                            String str = webPage.embed_url;
                            if (str != null && str.length() != 0) {
                                this.rb.q1(this.W5, webPage.embed_url, webPage.site_name, webPage.description, webPage.url, webPage.embed_width, webPage.embed_height);
                                return;
                            } else {
                                m31.u(getContext(), webPage.url);
                                return;
                            }
                        }
                        return;
                    } else if (this.X1) {
                        if (this.U3 == -1) {
                            this.rb.n0(this, this.k1, this.l1, false);
                            return;
                        }
                        return;
                    } else if (Build.VERSION.SDK_INT >= 26 && (xf2Var = this.rb) != null) {
                        if (i5 == 16) {
                            xf2Var.v(this, 0.0f, 0.0f);
                            return;
                        } else {
                            xf2Var.Z1(this, this.Y3, this.Z3);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.rb.n0(this, this.k1, this.l1, false);
            } else if (this.U3 != -1 && (!this.C1 || (!this.N5 && (((fi7Var = this.W5) == null || !fi7Var.N2(true)) && (!yxa.v0 || !this.F1))))) {
                if (this.C1) {
                    E0(true);
                    return;
                }
                int i6 = this.U3;
                if (i6 == 0 || i6 == 3) {
                    E0(false);
                }
            } else {
                this.rb.n0(this, this.k1, this.l1, false);
            }
        } else {
            int i7 = this.U3;
            if (i7 == -1) {
                this.rb.n0(this, this.k1, this.l1, false);
            } else if (i7 == 0) {
                E0(false);
            }
        }
    }

    public final void D1(float f, float f2, Canvas canvas, boolean z) {
        int i;
        float f3;
        fi7 fi7Var = this.W5;
        if (fi7Var == null) {
            return;
        }
        if (this.Yd == null) {
            this.Yd = new z4c(xo6.M0(2131742952, null), 14.0f, cn.o());
            this.be = new Paint(1);
            Paint paint = new Paint(1);
            this.ce = paint;
            paint.setColor(-16777216);
            this.ce.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            vj9 vj9Var = new vj9(2131624314, cn.M(26.0f), cn.M(26.0f));
            this.Zd = vj9Var;
            vj9Var.I(0);
            this.Zd.F(true);
            this.Zd.N(this);
        }
        if (fi7Var.a4()) {
            i = l8c.Dc;
        } else {
            i = l8c.lk;
        }
        int u0 = l8c.u0(i, this.pc);
        if (this.ae != u0) {
            this.ae = u0;
            vj9 vj9Var2 = this.Zd;
            vj9Var2.d0 = true;
            vj9Var2.M(u0, "Artboard Outlines");
            this.Zd.j();
            this.Zd.R(0L);
        }
        float M = cn.M(28.0f);
        float M2 = cn.M(22.0f);
        float M3 = cn.M(8.0f) + M2 + cn.M(3.0f) + this.Yd.c + cn.M(12.0f);
        float f4 = this.y3;
        di7 di7Var = this.s3;
        if (di7Var != null) {
            f3 = di7Var.c;
        } else {
            f3 = M3;
        }
        float max = (Math.max(M3, f3) / 2.0f) + f4;
        float f5 = M3 / 2.0f;
        float f6 = M / 2.0f;
        RectF rectF = this.Wd;
        rectF.set(max - f5, f - f6, f5 + max, f + f6);
        float a = this.de.a(0.04f);
        canvas.save();
        canvas.scale(a, a, max, f);
        if (z) {
            this.ce.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f6, f6, this.ce);
            canvas.restore();
            return;
        }
        this.be.setColor(l8c.q1(0.156f * f2, u0));
        canvas.drawRoundRect(rectF, f6, f6, this.be);
        int M4 = (int) ((rectF.left + cn.M(8.0f)) - cn.M(2.0f));
        int M5 = (int) (f - cn.M(13.0f));
        this.Zd.setBounds(M4, M5, cn.M(26.0f) + M4, cn.M(26.0f) + M5);
        this.Zd.setAlpha((int) (Color.alpha(u0) * f2));
        this.Zd.draw(canvas);
        this.Yd.c(rectF.left + cn.M(8.0f) + M2 + cn.M(3.0f), f, f2, u0, canvas);
        canvas.restore();
    }

    public final boolean D2() {
        fi7 fi7Var;
        int i;
        if (B2() && !this.H && (i = (fi7Var = this.W5).D) != 16 && i != 27 && !fi7Var.s3() && !this.W5.C4()) {
            fi7 fi7Var2 = this.W5;
            if (fi7Var2.G != null || fi7Var2.d1() != 0 || this.W5.k.post) {
                xh7 xh7Var = this.O;
                if (xh7Var == null || (xh7Var.l & 4) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void D3() {
        this.E6 = true;
        this.F6 = 1000;
        this.H6 = System.currentTimeMillis();
        invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    public final boolean E(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.E(android.view.MotionEvent):boolean");
    }

    public final void E0(boolean r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.E0(boolean):void");
    }

    public final void E1(android.graphics.Canvas r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.E1(android.graphics.Canvas, int):void");
    }

    public final boolean E2() {
        if (m2() && this.H && this.O == null && !this.E9 && this.Tc == 0) {
            return true;
        }
        return false;
    }

    public final void E3(byte[] bArr) {
        fi7 fi7Var = this.X5;
        if (fi7Var == null) {
            fi7Var = this.W5;
        }
        if (fi7Var == null) {
            this.u3 = null;
            return;
        }
        gj9 gj9Var = this.u3;
        if (gj9Var == null || !gj9Var.f || !Arrays.equals(gj9Var.g, bArr)) {
            this.u3 = new gj9(this, fi7Var.i1(), bArr);
        }
        this.E0 = true;
    }

    public final boolean F(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.F7) {
            int x = (int) motionEvent.getX();
            int S1 = (int) S1(motionEvent);
            xh7 xh7Var = this.O;
            if (xh7Var != null) {
                int i = xh7Var.l;
                if ((i & 1) == 0 || (i & 8) == 0) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    int childCount = viewGroup.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = viewGroup.getChildAt(i2);
                        if (childAt != this && (childAt instanceof eg2)) {
                            eg2 eg2Var = (eg2) childAt;
                            if (eg2Var.F7 && eg2Var.N == this.N) {
                                int i3 = eg2Var.O.l;
                                if ((i3 & 1) != 0 && (i3 & 8) != 0) {
                                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, motionEvent.getActionMasked(), (motionEvent.getX() + getLeft()) - eg2Var.getLeft(), (S1(motionEvent) + getTop()) - eg2Var.getTop(), 0);
                                    boolean F = eg2Var.F(obtain);
                                    obtain.recycle();
                                    return F;
                                }
                            }
                        }
                    }
                }
            }
            int action = motionEvent.getAction();
            Drawable[] drawableArr = this.M2;
            if (action == 0) {
                if (this.G7.contains(x, S1)) {
                    if (this.W5.B4()) {
                        this.O2[1] = 2;
                        this.H7 = true;
                        Drawable drawable2 = drawableArr[1];
                        if (drawable2 != null) {
                            drawable2.setHotspot(x, S1);
                            drawableArr[1].setState(this.Q2);
                        }
                        z2();
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.H7) {
                    xf2 xf2Var = this.rb;
                    if (xf2Var != null) {
                        if (this.A6) {
                            xf2Var.X0(this);
                        } else {
                            xf2Var.C0(this);
                        }
                    }
                    playSoundEffect(0);
                    Drawable drawable3 = drawableArr[1];
                    if (drawable3 != null) {
                        drawable3.setState(StateSet.NOTHING);
                    }
                    this.H7 = false;
                    z2();
                    return false;
                }
            } else if (motionEvent.getAction() == 2 && this.H7 && (drawable = drawableArr[1]) != null) {
                drawable.setHotspot(x, S1);
            }
        }
        return false;
    }

    public final void F0() {
        int i;
        int i2;
        int i3 = this.d4;
        int i4 = this.g6;
        RadialProgress2 radialProgress2 = this.T0;
        if (i3 == 0) {
            this.d4 = 1;
            radialProgress2.n(false, 0.0f);
            fi7 fi7Var = this.W5;
            if (fi7Var != null && !fi7Var.W2()) {
                this.W5.P = true;
            }
            byte b = this.P1;
            if (b != 3 && b != 5) {
                if (b == 4 || b == 7) {
                    A0(this.Q1);
                    ok4 I = ok4.I(i4);
                    TLRPC.Document document = this.Q1;
                    fi7 fi7Var2 = this.W5;
                    if (fi7.f6(fi7Var2.k)) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                    }
                    I.a0(document, fi7Var2, 2, i2);
                    this.W5.l1 = false;
                }
            } else {
                ok4 I2 = ok4.I(i4);
                TLRPC.Document document2 = this.Q1;
                fi7 fi7Var3 = this.W5;
                if (fi7.f6(fi7Var3.k)) {
                    i = 2;
                } else {
                    i = 0;
                }
                I2.a0(document2, fi7Var3, 2, i);
                this.W5.l1 = false;
            }
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        } else if (i3 == 1) {
            byte b2 = this.P1;
            if ((b2 == 3 || b2 == 5 || b2 == 7) && MediaController.x().H(this.W5)) {
                MediaController.x().l(true, true, false, false);
            }
            this.d4 = 0;
            this.W5.l1 = true;
            ok4.I(i4).g(this.Q1);
            radialProgress2.j(getMiniIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void F1(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        float f5;
        float f6;
        double d;
        boolean z3;
        boolean z4;
        boolean z5;
        Drawable f22;
        float f7;
        float f8;
        float f9;
        boolean z6;
        boolean z7;
        String str;
        Drawable f23;
        float m;
        float f10;
        String str2;
        Drawable f24;
        if (f4 != 1.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f11 = (f4 * 0.5f) + 0.5f;
        float f12 = f * f4;
        this.R.getClass();
        int alpha = l8c.N2.getAlpha();
        float h2 = h2(f2);
        StaticLayout staticLayout = this.Fa;
        lg2 lg2Var = this.Hb;
        float f13 = 0.0f;
        if (staticLayout == null && !lg2Var.G) {
            f6 = 10.0f;
            d = 1.0d;
        } else {
            boolean z8 = lg2Var.k1;
            if (z8) {
                f5 = this.X9;
            } else {
                f5 = f3;
            }
            float f14 = f5 + 0.0f;
            f6 = 10.0f;
            boolean z9 = lg2Var.G;
            d = 1.0d;
            if (z9 && lg2Var.I == null && staticLayout != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z9 && lg2Var.I != null && staticLayout == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z9 && lg2Var.I != null && staticLayout != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((!this.Xb || !lg2Var.o1) && z8 && !z3) {
                float f15 = lg2Var.J;
                if (z4) {
                    f14 = f15;
                } else {
                    float f16 = lg2Var.N1;
                    f14 = (f14 * f16) + ((1.0f - f16) * f15);
                }
            }
            ai7 ai7Var = this.N;
            if (ai7Var != null) {
                zh7 zh7Var = ai7Var.m;
                if (zh7Var.j) {
                    f14 += zh7Var.g;
                }
            }
            if (lg2Var.x0) {
                f14 += this.le;
            }
            boolean Y3 = Y3();
            fi7 fi7Var = this.W5;
            if (Y3) {
                if (fi7Var.d6()) {
                    f22 = f2("drawableMsgStickerReplies");
                } else {
                    f22 = l8c.V3;
                }
            } else if (!fi7Var.a4()) {
                if (z) {
                    f22 = l8c.L3;
                } else {
                    f22 = l8c.K3;
                }
            } else {
                f22 = f2("drawableMsgOutReplies");
            }
            float m2 = di0.m(f22, f14, h2, l8c.N2.getTextSize());
            if (z3) {
                f7 = lg2Var.N1 * f12;
            } else if (z4) {
                f7 = (1.0f - lg2Var.N1) * f12;
            } else {
                f7 = f12;
            }
            f22.setAlpha((int) (f7 * 255.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, rl4.x(cn.M(3.0f) + m2, this.Ga, 2.0f, f14), f22.getBounds().centerY());
            }
            f22.draw(canvas);
            f22.setAlpha(255);
            if (lg2Var.G) {
                if (z5) {
                    canvas.save();
                    f8 = m2;
                    l8c.N2.setAlpha((int) ((1.0d - lg2Var.N1) * alpha));
                    canvas.translate(f14 + f8 + cn.M(3.0f), h2);
                    lg2Var.I.draw(canvas);
                    canvas.restore();
                } else {
                    f8 = m2;
                }
                l8c.N2.setAlpha((int) (alpha * f7));
            } else {
                f8 = m2;
            }
            canvas.save();
            canvas.translate(f14 + f8 + cn.M(3.0f), h2);
            StaticLayout staticLayout2 = this.Fa;
            if (staticLayout2 != null) {
                staticLayout2.draw(canvas);
            } else {
                StaticLayout staticLayout3 = lg2Var.I;
                if (staticLayout3 != null) {
                    staticLayout3.draw(canvas);
                }
            }
            canvas.restore();
            if (this.Fa != null) {
                f13 = f8 + this.Ga + cn.M(10.0f) + 0.0f;
            }
            if (z2) {
                canvas.restore();
            }
            if (lg2Var.G) {
                l8c.N2.setAlpha(alpha);
            }
            lg2Var.K = f14;
        }
        if (this.Ca != null) {
            boolean z10 = lg2Var.k1;
            if (z10) {
                f10 = this.X9;
            } else {
                f10 = f3;
            }
            float f17 = f10 + f13;
            if ((!this.Xb || !lg2Var.o1) && z10) {
                float f18 = lg2Var.L;
                float f19 = lg2Var.N1;
                f17 = (f17 * f19) + ((1.0f - f19) * f18);
            }
            ai7 ai7Var2 = this.N;
            if (ai7Var2 != null) {
                zh7 zh7Var2 = ai7Var2.m;
                if (zh7Var2.j) {
                    f17 += zh7Var2.g;
                }
            }
            if (lg2Var.x0) {
                f17 += this.le;
            }
            boolean Y32 = Y3();
            fi7 fi7Var2 = this.W5;
            if (Y32) {
                if (fi7Var2.d6()) {
                    f24 = f2("drawableMsgStickerViews");
                } else {
                    f24 = l8c.U3;
                }
            } else if (!fi7Var2.a4()) {
                if (z) {
                    f24 = l8c.H3;
                } else {
                    f24 = l8c.G3;
                }
            } else {
                if (z) {
                    str2 = "drawableMsgOutViewsSelected";
                } else {
                    str2 = "drawableMsgOutViews";
                }
                f24 = f2(str2);
            }
            float m3 = di0.m(f24, f17, cn.M(1.5f) + h2, l8c.N2.getTextSize() - cn.M(2.0f));
            if (z2) {
                canvas.save();
                canvas.scale(f11, f11, (((cn.M(3.0f) + f24.getIntrinsicWidth()) + this.Da) / 2.0f) + f17, f24.getBounds().centerY());
            }
            f24.setAlpha((int) (f12 * 255.0f));
            f24.draw(canvas);
            f24.setAlpha(255);
            if (lg2Var.g2 != null) {
                canvas.save();
                l8c.N2.setAlpha((int) ((d - lg2Var.N1) * alpha));
                canvas.translate(f17 + m3 + cn.M(3.0f), h2);
                lg2Var.g2.draw(canvas);
                canvas.restore();
                l8c.N2.setAlpha((int) (alpha * lg2Var.N1));
            }
            canvas.save();
            canvas.translate(f17 + m3 + cn.M(3.0f), h2);
            this.Ca.draw(canvas);
            canvas.restore();
            if (z2) {
                canvas.restore();
            }
            f13 = this.Da + m3 + cn.M(f6) + f13;
            if (lg2Var.g2 != null) {
                l8c.N2.setAlpha(alpha);
            }
            lg2Var.M = f17;
        }
        boolean z11 = this.w6;
        if (!z11 && !lg2Var.C) {
            return;
        }
        boolean z12 = lg2Var.k1;
        if (z12) {
            f9 = this.X9;
        } else {
            f9 = f3;
        }
        float f20 = f9 + f13;
        boolean z13 = lg2Var.C;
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
        if (!this.Xb && z12 && !z6) {
            float f21 = lg2Var.E;
            if (z7) {
                f20 = f21;
            } else {
                float f25 = lg2Var.N1;
                f20 = (f20 * f25) + ((1.0f - f25) * f21);
            }
        }
        ai7 ai7Var3 = this.N;
        if (ai7Var3 != null) {
            zh7 zh7Var3 = ai7Var3.m;
            if (zh7Var3.j) {
                f20 += zh7Var3.g;
            }
        }
        if (lg2Var.x0) {
            f20 += this.le;
        }
        boolean Y33 = Y3();
        fi7 fi7Var3 = this.W5;
        if (Y33) {
            if (fi7Var3.d6()) {
                f23 = f2("drawableMsgStickerPinned");
            } else {
                f23 = l8c.T3;
            }
        } else if (!fi7Var3.a4()) {
            if (z) {
                f23 = l8c.P3;
            } else {
                f23 = l8c.O3;
            }
        } else {
            if (z) {
                str = "drawableMsgOutPinnedSelected";
            } else {
                str = "drawableMsgOutPinned";
            }
            f23 = f2(str);
        }
        if (lg2Var.C) {
            boolean z14 = this.w6;
            float f26 = lg2Var.N1;
            float f27 = f12 * 255.0f;
            if (z14) {
                f23.setAlpha((int) (f27 * f26));
                m = di0.m(f23, f20, h2, l8c.N2.getTextSize() + cn.M(1.0f));
            } else {
                f23.setAlpha((int) ((1.0f - f26) * f27));
                m = di0.m(f23, f20, h2, l8c.N2.getTextSize() + cn.M(1.0f));
            }
        } else {
            f23.setAlpha((int) (f12 * 255.0f));
            m = di0.m(f23, f20, h2, l8c.N2.getTextSize() + cn.M(1.0f));
        }
        if (z2) {
            canvas.save();
            canvas.scale(f11, f11, (m / 2.0f) + f20, f23.getBounds().centerY());
        }
        f23.draw(canvas);
        f23.setAlpha(255);
        if (z2) {
            canvas.restore();
        }
        lg2Var.D = f20;
    }

    public final boolean F2() {
        ArrayList arrayList;
        if (m2() && !D2() && this.N == null) {
            fi7 fi7Var = this.W5;
            int i = fi7Var.D;
            if ((i == 0 || i == 19) && !this.U1 && !this.W1 && !this.X1 && this.m0 == 0 && this.U9 != null && this.R.p && !fi7Var.x2 && (arrayList = fi7Var.C2) != null && !arrayList.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void F3(CharacterStyle characterStyle) {
        int i;
        int i2;
        int i3;
        int i4;
        fi7 fi7Var = this.X5;
        if (fi7Var == null) {
            fi7Var = this.W5;
        }
        this.E0 = false;
        ArrayList arrayList = this.D4;
        if (fi7Var != null && fi7Var.k.message != null && characterStyle != null) {
            if (this.s3 != null && !TextUtils.isEmpty(fi7Var.z)) {
                CharSequence charSequence = fi7Var.z;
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
                        for (int i6 = 0; i6 < this.s3.f.size(); i6++) {
                            ci7 ci7Var = (ci7) this.s3.f.get(i6);
                            if (i4 >= ci7Var.n && i4 < ci7Var.r) {
                                this.D0 = i6;
                                this.E0 = false;
                                v3();
                                try {
                                    lj6 p3 = p3();
                                    p3.d(ci7Var.e, i4, 0.0f);
                                    ci7Var.e.getSelectionPath(i4, i3, p3);
                                    if (i3 >= ci7Var.n + i5) {
                                        for (int i7 = i6 + 1; i7 < this.s3.f.size(); i7++) {
                                            ci7 ci7Var2 = (ci7) this.s3.f.get(i7);
                                            int i8 = ci7Var2.r - ci7Var2.n;
                                            lj6 p32 = p3();
                                            p32.d(ci7Var2.e, 0, ci7Var2.w);
                                            ci7Var2.e.getSelectionPath(0, i3 - ci7Var2.n, p32);
                                            if (i3 < (ci7Var.n + i8) - 1) {
                                                break;
                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                invalidate();
                                return;
                            }
                        }
                    }
                }
            }
            CharSequence charSequence2 = fi7Var.v;
            if ((charSequence2 instanceof Spanned) && fi7Var.C2 != null) {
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
                    for (int i10 = 0; i10 < fi7Var.C2.size(); i10++) {
                        ci7 ci7Var3 = (ci7) fi7Var.C2.get(i10);
                        if (i2 >= ci7Var3.n && i2 < ci7Var3.r) {
                            this.D0 = i10;
                            this.E0 = false;
                            v3();
                            try {
                                lj6 p33 = p3();
                                p33.d(ci7Var3.e, i2, 0.0f);
                                ci7Var3.e.getSelectionPath(i2, i, p33);
                                if (i >= ci7Var3.n + i9) {
                                    for (int i11 = i10 + 1; i11 < fi7Var.C2.size(); i11++) {
                                        ci7 ci7Var4 = (ci7) fi7Var.C2.get(i11);
                                        int i12 = ci7Var4.r - ci7Var4.n;
                                        lj6 p34 = p3();
                                        p34.d(ci7Var4.e, 0, ci7Var4.w);
                                        ci7Var4.e.getSelectionPath(0, i - ci7Var4.n, p34);
                                        if (i < (ci7Var3.n + i12) - 1) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                tk4.g(e2, true);
                            }
                            invalidate();
                            return;
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.D0 = -1;
                this.E0 = false;
                v3();
                invalidate();
            }
        } else if (!arrayList.isEmpty()) {
            this.D0 = -1;
            this.E0 = false;
            v3();
            invalidate();
        }
    }

    @Override
    public final void G(boolean z) {
        boolean z2;
        byte b = this.P1;
        if (b != 3 && b != 5) {
            z2 = false;
        } else {
            z2 = true;
        }
        h4(true, z2, false);
    }

    public final void G0() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            fi7Var.L0 = !fi7Var.L0;
            xf2 xf2Var = this.rb;
            if (xf2Var != null) {
                xf2Var.h1(this, true);
            }
        }
    }

    public final void G1(Canvas canvas, float f, Runnable runnable) {
        fh7 fh7Var;
        float f2;
        boolean z;
        boolean z2;
        int i;
        int i2;
        Canvas canvas2 = canvas;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.e5()) {
            RadialProgress2 radialProgress2 = this.T0;
            RectF rectF = radialProgress2.a;
            Paint paint = radialProgress2.g;
            a07 a07Var = radialProgress2.i;
            RectF rectF2 = radialProgress2.a;
            float cos = (((float) Math.cos((cn.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * cn.M(22.6274f)) + rectF.centerX();
            float sin = (((float) Math.sin((cn.Y1(f, 190, 45) / 180.0f) * 3.141592653589793d)) * cn.M(22.6274f)) + rectF2.centerY();
            RectF rectF3 = cn.P;
            rectF3.set(rectF2);
            rectF3.inset(-cn.M(1.0f), -cn.M(1.0f));
            canvas2.saveLayerAlpha(rectF3, 255, 31);
            if (J2()) {
                fh7Var = this.U6;
            } else {
                fh7Var = this.T6;
            }
            a07Var.B = fh7Var;
            radialProgress2.j.B = fh7Var;
            radialProgress2.I = f;
            runnable.run();
            if (this.d1 == null) {
                Paint paint2 = new Paint(1);
                this.d1 = paint2;
                f2 = 1.0f;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            } else {
                f2 = 1.0f;
            }
            if (f < f2) {
                canvas2.save();
                float f3 = f2 - f;
                float f4 = 0.7f * f3;
                canvas2.scale(f4, f4, rectF2.centerX(), cn.V1(rectF2.top, rectF2.bottom, 0.5f));
                if (this.e1 == null) {
                    vj9 vj9Var = new vj9(2131624022, cn.M(32.0f), cn.M(32.0f), true, null);
                    this.e1 = vj9Var;
                    vj9Var.N(this);
                    this.e1.F(true);
                    this.e1.G(1);
                    this.e1.start();
                }
                this.e1.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (this.f1 == null) {
                    i = 1;
                    this.f1 = new Paint(1);
                } else {
                    i = 1;
                }
                if (this.g1 == null) {
                    Paint paint3 = new Paint(i);
                    this.g1 = paint3;
                    paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                }
                if (this.h1 == null) {
                    Paint paint4 = new Paint(i);
                    this.h1 = paint4;
                    paint4.setStyle(Paint.Style.STROKE);
                }
                int i3 = radialProgress2.u;
                if (i3 >= 0) {
                    i2 = l8c.u0(i3, this.pc);
                } else {
                    i2 = radialProgress2.n;
                }
                this.f1.setColor(i2);
                this.h1.setColor(i2);
                a07Var.a(false);
                this.f1.setShader(a07Var.d.getShader());
                this.h1.setShader(a07Var.d.getShader());
                rectF3.set(this.e1.getBounds());
                canvas2.saveLayerAlpha(rectF3, 255, 31);
                float f5 = f2;
                rectF3.inset(f5, f5);
                canvas2.drawRect(rectF3, this.f1);
                this.e1.m(canvas2, this.g1, 0L);
                canvas2.restore();
                canvas2.restore();
                this.h1.setAlpha((int) (255.0f * f3));
                this.h1.setStrokeWidth(cn.M(1.66f));
                RectF rectF4 = this.i4;
                rectF4.set(rectF2);
                rectF4.inset(cn.M(3.0f), cn.M(3.0f));
                gha ghaVar = this.K4;
                canvas2.drawArc(rectF4, -90.0f, (1.0f - ghaVar.K) * (-360.0f), false, this.h1);
                tdc tdcVar = this.s5;
                if (tdcVar == null) {
                    tdcVar = new tdc();
                    this.s5 = tdcVar;
                }
                tdcVar.a((1.0f - ghaVar.K) * (-360.0f), f3, canvas, this.h1, rectF4);
                canvas2 = canvas;
            } else {
                vj9 vj9Var2 = this.e1;
                if (vj9Var2 != null) {
                    vj9Var2.y(true);
                    this.e1 = null;
                    if (this.s5 != null) {
                        this.s5 = null;
                    }
                }
            }
            canvas2.drawCircle(cos, sin, cn.M((f * 1.5f) + 10.0f) * f, this.d1);
            canvas2.restore();
            if (this.c1 == null) {
                se1 se1Var = new se1(3);
                this.c1 = se1Var;
                z = false;
                se1Var.g(-1, 0, 0);
                se1 se1Var2 = this.c1;
                se1Var2.i = 14.0f;
                se1Var2.e(10.0f);
                this.c1.a.setStrokeWidth(cn.O(1.5f));
                z2 = true;
                this.c1.f(1, false, false);
                this.c1.j = -cn.O(0.33f);
                this.c1.k = cn.O(0.33f);
            } else {
                z = false;
                z2 = true;
            }
            se1 se1Var3 = this.c1;
            se1Var3.i = f * 14.0f;
            se1Var3.e(f * 10.0f);
            canvas2.saveLayerAlpha(cos - cn.M(10.0f), sin - cn.M(10.0f), cn.M(10.0f) + cos, cn.M(10.0f) + sin, 255, 31);
            canvas2.drawCircle(cos, sin, cn.M(10.0f) * f, paint);
            se1 se1Var4 = this.c1;
            if (cn.B(paint.getColor()) <= 0.8f) {
                z2 = z;
            }
            se1Var4.d(z2);
            se1 se1Var5 = this.c1;
            se1Var5.n = cos;
            se1Var5.o = sin;
            se1Var5.b(canvas2, f);
            canvas2.restore();
            return;
        }
        runnable.run();
    }

    public final boolean G2() {
        if (this.W5 != null && this.N == null && !this.H5 && D2() && R2()) {
            return true;
        }
        return false;
    }

    public final void G3(int i) {
        fi7 fi7Var = this.X5;
        if (fi7Var == null) {
            fi7Var = this.W5;
        }
        if (fi7Var == null) {
            this.u3 = null;
            return;
        }
        gj9 gj9Var = this.u3;
        if (gj9Var == null || !gj9Var.e || gj9Var.c != (-i)) {
            this.u3 = new gj9(this, fi7Var.i1(), i);
        }
        this.E0 = true;
    }

    public final boolean H(MotionEvent motionEvent) {
        Drawable drawable;
        if (this.W5.D == 12) {
            fg2 fg2Var = this.z2;
            if (fg2Var == null) {
                fg2Var = new fg2(this);
                this.z2 = fg2Var;
            }
            eg2 eg2Var = fg2Var.a;
            fi7 fi7Var = eg2Var.W5;
            int[] iArr = eg2Var.Q2;
            Drawable[] drawableArr = eg2Var.M2;
            if (fi7Var.D == 12) {
                int x = (int) motionEvent.getX();
                int S1 = (int) eg2Var.S1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    ArrayList arrayList = fg2Var.g;
                    if (arrayList != null && arrayList.size() > 1) {
                        for (int i = 0; i < fg2Var.g.size(); i++) {
                            zf2 zf2Var = (zf2) fg2Var.g.get(i);
                            float f = x;
                            float f2 = S1;
                            if (zf2Var.e.contains(f, f2)) {
                                v71 v71Var = zf2Var.f;
                                if (v71Var == null) {
                                    v71Var = new v71(eg2Var);
                                    zf2Var.f = v71Var;
                                }
                                v71Var.c(true);
                                l4a l4aVar = zf2Var.g;
                                if (l4aVar != null) {
                                    l4aVar.setHotspot(f, f2);
                                    zf2Var.g.setState(iArr);
                                }
                                eg2Var.invalidate();
                                return true;
                            }
                        }
                    }
                    float f3 = x;
                    float f4 = S1;
                    if (eg2Var.y2.contains(f3, f4)) {
                        fg2Var.h = true;
                        eg2Var.fb.c(true);
                        Drawable drawable2 = drawableArr[0];
                        if (drawable2 != null) {
                            drawable2.setHotspot(f3, f4);
                            drawableArr[0].setState(iArr);
                        }
                        eg2Var.invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (fg2Var.h) {
                        if (eg2Var.rb != null) {
                            ArrayList arrayList2 = fg2Var.g;
                            if (arrayList2 != null && arrayList2.size() == 1) {
                                eg2Var.rb.o1(eg2Var, ((zf2) fg2Var.g.get(0)).a);
                            } else {
                                eg2Var.rb.o1(eg2Var, 5);
                            }
                        }
                        eg2Var.playSoundEffect(0);
                        Drawable drawable3 = drawableArr[0];
                        if (drawable3 != null) {
                            drawable3.setState(StateSet.NOTHING);
                        }
                        fg2Var.h = false;
                        eg2Var.fb.c(false);
                        eg2Var.invalidate();
                        return false;
                    }
                    ArrayList arrayList3 = fg2Var.g;
                    if (arrayList3 != null && arrayList3.size() > 1) {
                        for (int i2 = 0; i2 < fg2Var.g.size(); i2++) {
                            zf2 zf2Var2 = (zf2) fg2Var.g.get(i2);
                            v71 v71Var2 = zf2Var2.f;
                            if (v71Var2 != null && v71Var2.i) {
                                xf2 xf2Var = eg2Var.rb;
                                if (xf2Var != null) {
                                    xf2Var.o1(eg2Var, zf2Var2.a);
                                }
                                l4a l4aVar2 = zf2Var2.g;
                                if (l4aVar2 != null) {
                                    l4aVar2.setState(StateSet.NOTHING);
                                }
                                zf2Var2.f.c(false);
                                eg2Var.playSoundEffect(0);
                                eg2Var.invalidate();
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 2) {
                    if (fg2Var.h && (drawable = drawableArr[0]) != null) {
                        drawable.setHotspot(x, S1);
                        return false;
                    }
                    ArrayList arrayList4 = fg2Var.g;
                    if (arrayList4 != null && arrayList4.size() > 1) {
                        int i3 = 0;
                        while (true) {
                            if (i3 >= fg2Var.g.size()) {
                                break;
                            }
                            zf2 zf2Var3 = (zf2) fg2Var.g.get(i3);
                            v71 v71Var3 = zf2Var3.f;
                            if (v71Var3 != null && v71Var3.i) {
                                l4a l4aVar3 = zf2Var3.g;
                                if (l4aVar3 != null) {
                                    l4aVar3.setHotspot(x, S1);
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

    @Override
    public final void H0(float f) {
        fi7 fi7Var = this.W5;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        fi7Var.i0 = (int) (fi7Var.P0() * f);
        n4();
    }

    public final lf2 H1() {
        lf2 lf2Var = this.Q4;
        if (lf2Var == null) {
            lf2 lf2Var2 = new lf2(this);
            this.Q4 = lf2Var2;
            return lf2Var2;
        }
        return lf2Var;
    }

    public final boolean H2(fi7 fi7Var) {
        int i = fi7.r1(this.W5.k).period;
        int currentTime = ConnectionsManager.getInstance(this.g6).getCurrentTime();
        if (i == Integer.MAX_VALUE) {
            return false;
        }
        if (i % 60 == 0) {
            if (Math.abs(currentTime - fi7Var.k.date) <= i) {
                return false;
            }
            return true;
        } else if (Math.abs(currentTime - fi7Var.k.date) <= i - 5) {
            return false;
        } else {
            return true;
        }
    }

    public final void H3(String str) {
        I3(false, -1, str, false);
    }

    public final boolean I(MotionEvent motionEvent) {
        if (this.W5.K3()) {
            int x = (int) motionEvent.getX();
            int S1 = (int) S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                float f2 = this.S9;
                if (f >= f2 && f <= f2 + this.V9) {
                    float f3 = S1;
                    float f4 = this.T9;
                    if (f3 >= f4 && f3 <= f4 + cn.M(20.0f)) {
                        this.p4 = true;
                        invalidate();
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p4) {
                this.p4 = false;
                playSoundEffect(0);
                this.rb.R0();
                invalidate();
                return true;
            }
        }
        return false;
    }

    public final void I0(Canvas canvas, float f) {
        ArrayList arrayList;
        float f2;
        float f3;
        if (this.s3 == null) {
            return;
        }
        float f4 = this.z3;
        float f5 = this.y3;
        lg2 lg2Var = this.Hb;
        if (lg2Var.x0) {
            if (lg2Var.D0) {
                f4 -= getTranslationY();
                f3 = lg2Var.h0;
            } else if (lg2Var.t0) {
                float f6 = lg2Var.N1;
                float f7 = 1.0f - f6;
                f5 = (f5 * f6) + (lg2Var.r0 * f7);
                f4 = (f4 * f6) + (f7 * lg2Var.s0);
            } else if (!fi7.d5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                f3 = lg2Var.h0;
            }
            f5 += f3;
        }
        float f8 = f5;
        float f9 = f4;
        float f10 = 0.0f;
        ArrayList arrayList2 = null;
        if (lg2Var.b1) {
            float f11 = lg2Var.N1;
            if (f11 != 1.0f) {
                di7 di7Var = lg2Var.e1;
                if (di7Var != null) {
                    arrayList = di7Var.f;
                } else {
                    arrayList = null;
                }
                yn ynVar = lg2Var.P0;
                float f12 = (1.0f - f11) * f;
                if (di7Var != null) {
                    f2 = di7Var.e;
                } else {
                    f2 = 0.0f;
                }
                J0(f8, f9, canvas, arrayList, ynVar, false, f12, f2, true);
                di7 di7Var2 = this.s3;
                if (di7Var2 != null) {
                    arrayList2 = di7Var2.f;
                }
                ArrayList arrayList3 = arrayList2;
                yn ynVar2 = this.Za;
                float f13 = f * lg2Var.N1;
                if (di7Var2 != null) {
                    f10 = di7Var2.e;
                }
                J0(f8, f9, canvas, arrayList3, ynVar2, true, f13, f10, true);
                return;
            }
        }
        di7 di7Var3 = this.s3;
        if (di7Var3 != null) {
            arrayList2 = di7Var3.f;
        }
        ArrayList arrayList4 = arrayList2;
        yn ynVar3 = this.Za;
        if (di7Var3 != null) {
            f10 = di7Var3.e;
        }
        J0(f8, f9, canvas, arrayList4, ynVar3, true, f, f10, true);
    }

    public final hg2 I1() {
        hg2 hg2Var = this.b1;
        if (hg2Var == null) {
            hg2 hg2Var2 = new hg2(this);
            this.b1 = hg2Var2;
            return hg2Var2;
        }
        return hg2Var;
    }

    public final boolean I2() {
        h8c h8cVar = this.pc;
        if (h8cVar != null) {
            return h8cVar.a();
        }
        return l8c.I.o();
    }

    public final boolean I3(boolean r25, int r26, java.lang.String r27, boolean r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.I3(boolean, int, java.lang.String, boolean):boolean");
    }

    public final boolean J(MotionEvent motionEvent) {
        float f;
        xf2 xf2Var;
        fi7 fi7Var = this.W5;
        if (fi7Var == null || fi7Var.Q0() == null) {
            return false;
        }
        float timeX = getTimeX();
        float f2 = 0.0f;
        if (this.m0 == 0) {
            f = 0.0f;
        } else {
            f = 18.0f;
        }
        float M = timeX - cn.M(f);
        float f3 = this.V9;
        if (this.W5.B0) {
            f2 = 1.0f - this.q4;
        }
        int M2 = ((int) ((f3 * f2) + M)) - cn.M(2.0f);
        int timeY = ((int) getTimeY()) - cn.M(2.0f);
        RectF rectF = cn.P;
        rectF.set(M2, timeY, cn.M(16.0f) + M2 + this.V9, cn.M(16.0f) + timeY);
        boolean contains = rectF.contains(motionEvent.getX(), S1(motionEvent));
        if (motionEvent.getAction() == 0) {
            if (contains) {
                if (this.o0 == null) {
                    this.o0 = new v71(this);
                }
                this.Hc = true;
            }
        } else if (motionEvent.getAction() == 2) {
            this.Hc = contains;
        } else if (motionEvent.getAction() == 1) {
            if (this.Hc && (xf2Var = this.rb) != null) {
                xf2Var.b2(this);
            }
            this.Hc = false;
        } else if (motionEvent.getAction() == 3) {
            this.Hc = false;
        }
        v71 v71Var = this.o0;
        if (v71Var != null) {
            v71Var.c(this.Hc);
        }
        return this.Hc;
    }

    public final void J0(float r24, float r25, android.graphics.Canvas r26, java.util.ArrayList r27, defpackage.yn r28, boolean r29, float r30, float r31, boolean r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.J0(float, float, android.graphics.Canvas, java.util.ArrayList, yn, boolean, float, float, boolean):void");
    }

    public final boolean J1(ag2 ag2Var, lj6 lj6Var, Layout layout, int i) {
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
                } else if (characterStyleArr[i2] == this.G4) {
                    ag2Var.b = i;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (ag2Var.b != i) {
            return false;
        }
        lj6Var.rewind();
        int spanStart = spanned.getSpanStart(this.G4);
        int spanEnd = spanned.getSpanEnd(this.G4);
        lj6Var.c = true;
        lj6Var.d(layout, spanStart, 0.0f);
        layout.getSelectionPath(spanStart, spanEnd, lj6Var);
        lj6Var.a();
        this.E4.l();
        return true;
    }

    public boolean J2() {
        if (((isPressed() && this.J6) || ((!this.J6 && this.C6) || this.D6)) && !c4() && !u2()) {
            fi7 fi7Var = this.W5;
            if (fi7Var == null || !fi7Var.t1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J3(float f, float f2, float f3, float f4) {
        sf2 sf2Var = this.X0;
        sf2Var.h0(f, f2, f3, f4);
        byte b = this.P1;
        if (b != 4 && b != 2) {
            return;
        }
        this.S3 = (int) (sf2Var.O0 + cn.M(8.0f));
        int M = (int) (sf2Var.P0 + cn.M(8.0f));
        this.T3 = M;
        int i = this.S3;
        int M2 = cn.M(24.0f) + this.T3;
        this.U0.o(i, M, cn.M(24.0f) + i, M2);
        this.Q3 = (int) ds1.x(sf2Var.Q0, cn.M(48.0f), 2.0f, f);
        int x = (int) ds1.x(sf2Var.R0, cn.M(48.0f), 2.0f, sf2Var.P0);
        this.R3 = x;
        int i2 = this.Q3;
        int i3 = this.R3;
        this.T0.o(i2, x, cn.M(48.0f) + i2, cn.M(48.0f) + i3);
    }

    public final boolean K(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.W1) {
            hg2 I1 = I1();
            eg2 eg2Var = I1.a;
            boolean z = eg2Var.W1;
            ArrayList arrayList = eg2Var.O5;
            sj6 sj6Var = eg2Var.A4;
            if (z) {
                int x = (int) motionEvent.getX();
                int S1 = (int) eg2Var.S1(motionEvent);
                if (motionEvent.getAction() == 0) {
                    if (eg2Var.R1 && eg2Var.B1 && eg2Var.U3 != -1 && x >= (i2 = eg2Var.Q3) && x <= cn.M(48.0f) + i2 && S1 >= (i3 = eg2Var.R3) && S1 <= cn.M(48.0f) + i3 && eg2Var.T0.i.q != 4) {
                        eg2Var.V3 = true;
                        eg2Var.invalidate();
                        return true;
                    } else if (eg2Var.R1 && eg2Var.X0.G(x, S1)) {
                        I1.v = true;
                        return true;
                    } else if (eg2Var.s2 == null || S1 < eg2Var.b2) {
                        return false;
                    } else {
                        try {
                            int M = x - ((eg2Var.s0 + cn.M(10.0f)) + eg2Var.d2);
                            int i4 = S1 - eg2Var.b2;
                            int lineForVertical = eg2Var.s2.getLineForVertical(i4);
                            float f = M;
                            int offsetForHorizontal = eg2Var.s2.getOffsetForHorizontal(lineForVertical, f);
                            float lineLeft = eg2Var.s2.getLineLeft(lineForVertical);
                            if (lineLeft > f || lineLeft + eg2Var.s2.getLineWidth(lineForVertical) < f) {
                                return false;
                            }
                            Spannable spannable = (Spannable) eg2Var.W5.y;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            if (clickableSpanArr.length == 0) {
                                return false;
                            }
                            if (((clickableSpanArr[0] instanceof itc) && !itc.h) || cn.E1()) {
                                return false;
                            }
                            wj6 wj6Var = eg2Var.x4;
                            if (wj6Var == null || wj6Var.i != clickableSpanArr[0]) {
                                sj6Var.l(wj6Var, true);
                                wj6 wj6Var2 = new wj6(clickableSpanArr[0], eg2Var.pc, f, i4, 0);
                                eg2Var.x4 = wj6Var2;
                                if (eg2Var.W5.a4()) {
                                    i = l8c.xc;
                                } else {
                                    i = l8c.we;
                                }
                                wj6Var2.d(l8c.u0(i, eg2Var.pc));
                                eg2Var.B0 = -10;
                                eg2Var.B4 = 2;
                                try {
                                    lj6 b = eg2Var.x4.b();
                                    int[] c2 = c2(spannable, eg2Var.x4.i);
                                    b.d(eg2Var.s2, c2[0], 0.0f);
                                    eg2Var.s2.getSelectionPath(c2[0], c2[1], b);
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                sj6Var.a(eg2Var.x4, 2);
                            }
                            eg2Var.invalidate();
                            return true;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 1) {
                    return false;
                } else {
                    if (eg2Var.B4 != 2 && !I1.v && !eg2Var.V3) {
                        eg2Var.u3(2);
                        return false;
                    } else if (eg2Var.V3) {
                        eg2Var.V3 = false;
                        eg2Var.playSoundEffect(0);
                        eg2Var.E0(false);
                        eg2Var.invalidate();
                        return false;
                    } else {
                        wj6 wj6Var3 = eg2Var.x4;
                        if (wj6Var3 != null) {
                            CharacterStyle characterStyle = wj6Var3.i;
                            if (characterStyle instanceof URLSpan) {
                                m31.u(eg2Var.getContext(), ((URLSpan) eg2Var.x4.i).getURL());
                            } else if (characterStyle instanceof ClickableSpan) {
                                ((ClickableSpan) characterStyle).onClick(eg2Var);
                            }
                            eg2Var.u3(2);
                            return false;
                        }
                        I1.v = false;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                break;
                            }
                            vr0 vr0Var = (vr0) arrayList.get(i5);
                            if (p1c.c(vr0Var.i, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                                eg2Var.playSoundEffect(0);
                                eg2Var.rb.I0(eg2Var, vr0Var.i);
                                eg2Var.invalidate();
                                break;
                            }
                            i5++;
                        }
                        eg2Var.u3(2);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void K0(Canvas canvas, float f) {
        pw7 pw7Var;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && !fi7Var.C4()) {
            float f2 = this.x0;
            lg2 lg2Var = this.Hb;
            if (lg2Var.o2) {
                float f3 = lg2Var.q2;
                float f4 = lg2Var.N1;
                f2 = (f2 * f4) + ((1.0f - f4) * f3);
            }
            float f5 = f2;
            if (lg2Var.N1 != 1.0f && lg2Var.H0 && ((pw7Var = this.kd) == null || !pw7Var.h)) {
                canvas.save();
                fh7 fh7Var = this.T6;
                if (fh7Var != null) {
                    Rect bounds = fh7Var.getBounds();
                    if (this.W5.a4() && !this.I6 && !this.I) {
                        canvas.clipRect(cn.M(4.0f) + bounds.left, cn.M(4.0f) + bounds.top, bounds.right - cn.M(10.0f), bounds.bottom - cn.M(4.0f));
                    } else {
                        canvas.clipRect(cn.M(4.0f) + bounds.left, cn.M(4.0f) + bounds.top, bounds.right - cn.M(4.0f), bounds.bottom - cn.M(4.0f));
                    }
                }
                J0(this.r0, f5, canvas, lg2Var.I0, lg2Var.P0, false, (1.0f - lg2Var.N1) * f, this.W5.y2, false);
                fi7 fi7Var2 = this.W5;
                J0(this.r0, f5, canvas, fi7Var2.C2, this.Za, true, f * lg2Var.N1, fi7Var2.y2, false);
                canvas.restore();
            } else {
                fi7 fi7Var3 = this.W5;
                J0(this.r0, f5, canvas, fi7Var3.C2, this.Za, true, f, fi7Var3.y2, false);
            }
        }
        if (W3()) {
            I0(canvas, f);
        }
    }

    public final boolean K1(ag2 ag2Var, lj6 lj6Var, ArrayList arrayList) {
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (J1(ag2Var, lj6Var, ((ci7) arrayList.get(i)).e, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean K2() {
        if (!this.n1 && !this.E6 && !this.D6) {
            return false;
        }
        return true;
    }

    public final void K3(defpackage.fi7 r120, defpackage.ai7 r121, boolean r122, boolean r123, boolean r124, boolean r125) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.K3(fi7, ai7, boolean, boolean, boolean, boolean):void");
    }

    public final void L() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.L():void");
    }

    public final void L0(android.graphics.Canvas r18, int r19, int r20, int r21, int r22, boolean r23, boolean r24, boolean r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.L0(android.graphics.Canvas, int, int, int, int, boolean, boolean, boolean, int):void");
    }

    public final int L1(int[] iArr, float f, float f2) {
        di7 di7Var;
        int i = -1;
        if (this.s3 != null) {
            float f3 = this.y3;
            if (f >= f3) {
                float f4 = this.z3;
                if (f2 >= f4 && f <= f3 + di7Var.c) {
                    lg2 lg2Var = this.Hb;
                    if (f2 <= f4 + di7Var.c(lg2Var)) {
                        float voiceHeaderShift = getVoiceHeaderShift();
                        float f5 = 0.0f;
                        if (voiceHeaderShift > 0.0f && f2 < (this.z3 + voiceHeaderShift) - cn.M(4.0f)) {
                            return -1;
                        }
                        float f6 = f2 - this.z3;
                        ci7 ci7Var = null;
                        int i2 = 0;
                        while (i2 < this.s3.f.size()) {
                            ci7 ci7Var2 = (ci7) this.s3.f.get(i2);
                            if (ci7Var != null && ci7Var2.r(this.s3.f, lg2Var) > f6) {
                                break;
                            }
                            i2++;
                            ci7Var = ci7Var2;
                        }
                        if (ci7Var != null && ci7Var.e != null) {
                            float f7 = this.y3;
                            if (ci7Var.n()) {
                                f5 = this.s3.e;
                            }
                            float f8 = f - (f7 - f5);
                            int lineForVertical = ci7Var.e.getLineForVertical((int) (f6 - (ci7Var.r(this.s3.f, lg2Var) + ci7Var.f)));
                            float lineLeft = ci7Var.e.getLineLeft(lineForVertical);
                            if (f8 >= lineLeft && f8 <= ci7Var.e.getLineWidth(lineForVertical) + lineLeft) {
                                int offsetForHorizontal = ci7Var.e.getOffsetForHorizontal(lineForVertical, f8) + ci7Var.n;
                                for (int i3 = 0; i3 + 3 < iArr.length; i3 += 4) {
                                    if (iArr[i3] <= offsetForHorizontal && offsetForHorizontal < iArr[i3 + 1]) {
                                        return i3;
                                    }
                                    if (i < 0 && iArr[i3 + 1] == offsetForHorizontal) {
                                        i = i3;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return i;
    }

    public final boolean L2() {
        if (this.X5 != null) {
            return this.b6;
        }
        return this.J;
    }

    public void L3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3) {
        M3(fi7Var, ai7Var, z, z2, z3, false);
    }

    public final boolean M(android.view.MotionEvent r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.M(android.view.MotionEvent):boolean");
    }

    public final boolean M0() {
        fi7 fi7Var;
        if (this.qc && (fi7Var = this.W5) != null && fi7Var.a4() && l8c.u0(l8c.ob, this.pc) != 0) {
            return true;
        }
        return false;
    }

    public final void M1() {
        fi7 fi7Var = this.X5;
        if (fi7Var == null) {
            fi7Var = this.W5;
        }
        fi7 fi7Var2 = fi7Var;
        this.W5 = null;
        L3(fi7Var2, this.N, this.I, this.H, this.J);
    }

    public final boolean M2() {
        TLRPC.Chat chat = this.Ta;
        if (chat != null) {
            return chat.verified;
        }
        TLRPC.User user = this.Ra;
        if (user != null && user.verified) {
            return true;
        }
        return false;
    }

    public void M3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.R0) {
            K3(fi7Var, ai7Var, z, z2, z3, z4);
            return;
        }
        this.X5 = fi7Var;
        this.Y5 = ai7Var;
        this.a6 = z;
        this.Z5 = z2;
        this.b6 = z3;
        this.c6 = z4;
    }

    public final boolean N(android.view.MotionEvent r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.N(android.view.MotionEvent):boolean");
    }

    public final boolean N0(android.graphics.Canvas r31, boolean r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.N0(android.graphics.Canvas, boolean, boolean):boolean");
    }

    public final boolean N2(float f) {
        if (this.T6 != null) {
            int i = this.V6;
            if (f >= i && f <= i + this.W6) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void N3(int i) {
        this.h = i;
    }

    public final int O() {
        return ok4.I(this.g6).l(getFilename());
    }

    public void O0(Canvas canvas) {
        if (!this.W5.O0 && this.la != 1.0f) {
            sf2 sf2Var = this.X0;
            int[] iArr = sf2Var.a1;
            float f = iArr[0];
            float[] fArr = this.ja;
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
            this.ia.rewind();
            RectF rectF = cn.P;
            rectF.set(sf2Var.O0, sf2Var.P0, sf2Var.v(), sf2Var.w());
            Path path = this.ia;
            Path.Direction direction = Path.Direction.CW;
            path.addRoundRect(rectF, fArr, direction);
            canvas.save();
            canvas.clipPath(this.ia);
            if (this.la != 0.0f) {
                this.ia.rewind();
                this.ia.addCircle(this.ma, this.na, this.oa * this.la, direction);
                canvas.clipPath(this.ia, Region.Op.DIFFERENCE);
            }
            if (this.W5.A5()) {
                sf2Var.g(canvas);
            } else {
                float f5 = sf2Var.O0;
                float f6 = sf2Var.P0;
                float f7 = sf2Var.Q0;
                float f8 = sf2Var.R0;
                ImageReceiver imageReceiver = this.Y0;
                imageReceiver.h0(f5, f6, f7, f8);
                imageReceiver.r0(sf2Var.a1);
                imageReceiver.g(canvas);
            }
            P0(canvas);
            canvas.restore();
        }
    }

    public final ColorFilter O1(int i, int i2) {
        ColorFilter[] colorFilterArr = this.pe;
        if (colorFilterArr == null) {
            this.qe = new int[3];
            colorFilterArr = new ColorFilter[3];
            this.pe = colorFilterArr;
        }
        if (i2 != this.qe[i] || colorFilterArr[i] == null) {
            this.qe[i] = i2;
            colorFilterArr[i] = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
        }
        return this.pe[i];
    }

    public final void O3(int i, int i2) {
        fh7 fh7Var;
        this.O0 = i;
        this.P0 = i2;
        this.Bb = i2;
        if ((this.W5 != null && p2() && this.W5.d6()) || ((fh7Var = this.T6) != null && fh7Var.a != null)) {
            invalidate();
        }
    }

    public final boolean P(MotionEvent motionEvent) {
        l4a l4aVar;
        eg2 eg2Var;
        xf2 xf2Var;
        TLRPC.Chat chat;
        int i;
        TLRPC.Chat chat2;
        if (this.E9 && this.p9 != null && (l4aVar = this.b3) != null && (this.Ia != null || this.Ja != null)) {
            boolean contains = l4aVar.getBounds().contains((int) motionEvent.getX(), (int) S1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.c3 = contains;
                if (contains) {
                    this.b3.setHotspot((int) motionEvent.getX(), (int) S1(motionEvent));
                    this.b3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.c3 && (xf2Var = this.rb) != null) {
                    if (this.a7) {
                        TLRPC.User user = this.Sa;
                        if (user != null && user.bot_inline_placeholder == null) {
                            xf2Var.r0(this, user.id);
                        } else {
                            String p = uwc.p(user);
                            xf2 xf2Var2 = this.rb;
                            if (p == null) {
                                p = this.W5.k.via_bot_name;
                            }
                            xf2Var2.d0(p);
                        }
                    } else {
                        TLRPC.User user2 = this.Ia;
                        if (user2 != null) {
                            xf2Var.V(this, user2, motionEvent.getX(), S1(motionEvent));
                        } else {
                            TLRPC.Chat chat3 = this.Ja;
                            if (chat3 != null) {
                                TLRPC.MessageFwdHeader messageFwdHeader = this.W5.k.fwd_from;
                                if (messageFwdHeader != null) {
                                    int i2 = messageFwdHeader.channel_post;
                                    chat = this.Ta;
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
                                eg2Var = this;
                                xf2Var.R1(eg2Var, chat2, i, this.k1, this.l1, false);
                                eg2Var.b3.setState(StateSet.NOTHING);
                                eg2Var.c3 = false;
                                return eg2Var.c3;
                            }
                        }
                    }
                }
                eg2Var = this;
                eg2Var.b3.setState(StateSet.NOTHING);
                eg2Var.c3 = false;
                return eg2Var.c3;
            }
            eg2Var = this;
            return eg2Var.c3;
        }
        this.c3 = false;
        return false;
    }

    public void P0(Canvas canvas) {
        if (this.pa == null) {
            return;
        }
        canvas.save();
        sf2 sf2Var = this.X0;
        canvas.translate(sf2Var.O0, sf2Var.P0);
        this.pa.c(canvas, this, (int) sf2Var.Q0, (int) sf2Var.R0, sf2Var.getAlpha(), this.rd);
        canvas.restore();
        invalidate();
    }

    public final boolean P2() {
        if (this.X5 != null) {
            return this.c6;
        }
        return this.K;
    }

    public final void P3() {
        Q3(getX(), this.Ab, getMeasuredWidth(), this.Bb);
    }

    public final boolean Q(MotionEvent motionEvent) {
        xf2 xf2Var;
        TLRPC.User user;
        TLRPC.Document document;
        if (this.E9 && this.p9 != null && this.b3 != null && ((this.Ia != null || this.Ja != null) && this.Ma != null && this.Pa != null)) {
            boolean contains = this.h3.getBounds().contains((int) motionEvent.getX(), (int) S1(motionEvent));
            if (motionEvent.getAction() == 0) {
                this.i3 = contains;
                if (contains) {
                    this.h3.setHotspot((int) motionEvent.getX(), (int) S1(motionEvent));
                    this.h3.setState(this.Q2);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 1 && this.i3 && (xf2Var = this.rb) != null && (user = this.Ia) != null) {
                    Drawable drawable = this.Pa.f[0];
                    if (drawable instanceof rn) {
                        document = ((rn) drawable).e;
                    } else {
                        document = null;
                    }
                    xf2Var.y(this, user, document, this.Oa);
                    y2();
                }
                this.h3.setState(StateSet.NOTHING);
                this.i3 = false;
            }
            return this.i3;
        }
        this.i3 = false;
        return false;
    }

    public final boolean Q0(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        fi7 fi7Var;
        xf2 xf2Var;
        String str;
        boolean c = p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class);
        int i = 1;
        int i2 = this.g6;
        if (!c && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) && !p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
            if (p1c.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestGeoLocation.class)) {
                eqa B = eqa.B(i2);
                fi7 fi7Var2 = this.W5;
                if (fi7Var2 != null && keyboardButtonProto != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(fi7.E0(fi7Var2.k));
                    sb.append("_");
                    sb.append(fi7Var2.i1());
                    sb.append("_");
                    sb.append(Utilities.f(keyboardButtonProto.getData()));
                    sb.append("_");
                    if (p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                        str = "1";
                    } else {
                        str = "0";
                    }
                    sb.append(str);
                    return B.n.containsKey(sb.toString());
                }
            } else {
                TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) p1c.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
                if (tL_inlineButtonTypeUrl != null && (xf2Var = this.rb) != null && xf2Var.g1(this, 3) && TextUtils.equals(this.rb.O0(this), tL_inlineButtonTypeUrl.url)) {
                    return true;
                }
            }
        } else {
            eqa B2 = eqa.B(i2);
            if (this.W5 != null && keyboardButtonProto != null) {
                if (p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class)) {
                    i = 3;
                } else if (!p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class)) {
                    if (p1c.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                }
                return B2.r.containsKey(fi7.E0(fi7Var.k) + "_" + fi7Var.i1() + "_" + Utilities.f(keyboardButtonProto.getData()) + "_" + i);
            }
        }
        return false;
    }

    public final boolean Q2() {
        int i;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && this.P1 == 3 && this.s3 != null && !this.z1 && this.N == null && fi7Var.f5()) {
            xf2 xf2Var = this.rb;
            if (xf2Var != null) {
                i = xf2Var.t0();
            } else {
                i = 0;
            }
            if (i > 0 && getMeasuredHeight() >= i * 0.75f) {
                return true;
            }
        }
        return false;
    }

    public final void Q3(float f, float f2, int i, int i2) {
        this.Q.c(i, i2, f, f2 + this.c0 + this.j0 + this.l0);
    }

    public final boolean R(defpackage.fi7 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.R(fi7):boolean");
    }

    public final void R0(float f, Canvas canvas, boolean z) {
        di7 di7Var;
        yn ynVar = this.Za;
        lg2 lg2Var = this.Hb;
        if (ynVar != null && (this.s3 != null || lg2Var.e1 != null)) {
            ynVar.a();
        }
        if (lg2Var.c1 && lg2Var.N1 != 1.0f && (di7Var = this.s3) != null && lg2Var.e1 != null) {
            boolean z2 = this.Vd;
            boolean z3 = !z2;
            if (z2) {
                di7Var = lg2Var.e1;
            }
            S0(canvas, di7Var, z3, z, f);
        } else {
            if (lg2Var.b1) {
                float f2 = lg2Var.N1;
                if (f2 != 1.0f) {
                    S0(canvas, lg2Var.e1, false, z, (1.0f - f2) * f);
                    S0(canvas, this.s3, true, z, f * lg2Var.N1);
                }
            }
            S0(canvas, this.s3, true, z, f);
        }
        if (!z) {
            I0(canvas, f);
        }
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.k != null && fi7Var.f5()) {
            fi7 fi7Var2 = this.W5;
            if (!fi7Var2.k.voiceTranscriptionFinal && rnc.o(fi7Var2)) {
                invalidate();
            }
        }
    }

    public final fh7 R1(boolean z) {
        boolean z2;
        if (z) {
            xh7 xh7Var = this.O;
            if (xh7Var != null && (xh7Var.l & 8) == 0 && this.N.i && !this.M) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean a4 = this.W5.a4();
            boolean z3 = this.I6;
            if (a4) {
                if (!z3 && !this.M && !z2) {
                    this.T6 = q3("drawableMsgOut");
                } else {
                    this.T6 = q3("drawableMsgOutMedia");
                }
            } else if (!z3 && !this.M && !z2) {
                this.T6 = (fh7) f2("drawableMsgIn");
            } else {
                this.T6 = (fh7) f2("drawableMsgInMedia");
            }
        }
        this.T6.f();
        return this.T6;
    }

    public final boolean R2() {
        TLRPC.MessageFwdHeader messageFwdHeader;
        TLRPC.Peer peer;
        TLRPC.Message message;
        fi7 fi7Var = this.W5;
        if (!fi7Var.m2) {
            if (fi7.E0(fi7Var.k) != 489000 || (message = this.W5.k) == null || message.fwd_from == null) {
                if (!this.W5.C4() && !this.W5.H3()) {
                    if (!this.m6 || this.B6) {
                        TLRPC.Message message2 = this.W5.k;
                        if (message2 == null || (messageFwdHeader = message2.fwd_from) == null || (peer = messageFwdHeader.from_id) == null || message2.via_bot_id == 0 || km3.n(peer) != km3.n(this.W5.k.peer_id)) {
                            if (!D2()) {
                                if (!this.B6 || this.W5.D != 0) {
                                    if (!this.H && this.D9 && this.l6) {
                                        if (this.W5.a4()) {
                                            if ((this.W5.L4() && this.W5.A3()) || this.W5.k2) {
                                                return true;
                                            }
                                        } else {
                                            return true;
                                        }
                                    }
                                    if (!this.W5.K3() || this.W5.k.fwd_from.from_id != null) {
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

    @Override
    public final void S(java.lang.String r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.S(java.lang.String):void");
    }

    public final void S0(android.graphics.Canvas r45, defpackage.di7 r46, boolean r47, boolean r48, float r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.S0(android.graphics.Canvas, di7, boolean, boolean, float):void");
    }

    public final float S1(MotionEvent motionEvent) {
        return ((motionEvent.getY() - this.c0) - this.j0) - this.l0;
    }

    public final boolean S2(fi7 fi7Var) {
        TLRPC.MessageFwdHeader messageFwdHeader = fi7Var.k.fwd_from;
        if (messageFwdHeader != null && messageFwdHeader.saved_from_peer != null) {
            xf2 xf2Var = this.rb;
            if (xf2Var == null || xf2Var.I()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void S3(float f, float f2, boolean z) {
        float f3;
        boolean z2;
        if (this.f != z) {
            this.f = z;
            L();
            if (z) {
                invalidate();
            }
        }
        sf2 sf2Var = this.X0;
        float f4 = f - sf2Var.P0;
        float measuredHeight = f2 - (getMeasuredHeight() - sf2Var.w());
        float f5 = sf2Var.R0;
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
        this.r = z2;
        sf2Var.D1 = z2;
    }

    public final boolean T(MotionEvent motionEvent) {
        byte b;
        xh7 xh7Var;
        boolean z;
        Drawable drawable;
        Drawable drawable2;
        int M;
        int i;
        int M2;
        int i2;
        if ((!C2() || this.W5.D == 16) && (((b = this.P1) != 5 && b != 1) || (xh7Var = this.O) == null || (xh7Var.l & 4) != 0)) {
            int i3 = this.W5.D;
            if (i3 == 16) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = z;
            if (!z) {
                if ((b == 1 || i3 == 12 || b == 5 || b == 4 || b == 2 || i3 == 8) && !this.W1 && !this.X1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                int x = (int) motionEvent.getX();
                int S1 = (int) S1(motionEvent);
                int action = motionEvent.getAction();
                Drawable[] drawableArr = this.M2;
                if (action == 0) {
                    fi7 fi7Var = this.W5;
                    if (fi7Var.D == 16) {
                        boolean V4 = fi7Var.V4();
                        int i4 = this.Y3;
                        if (x >= i4) {
                            if (xo6.a0) {
                                M = 0;
                            } else {
                                M = this.j7 - cn.M(70.0f);
                            }
                            int i5 = i4 + M;
                            if (!V4) {
                                i = 2;
                            } else {
                                i = 0;
                            }
                            if (x <= cn.M(i + 30) + i5 && S1 >= this.Z3 - cn.M(14.0f)) {
                                if (S1 <= cn.M(50.0f) + this.Z3) {
                                    this.f4 = true;
                                    this.O2[0] = 4;
                                    if (drawableArr[0] != null) {
                                        int i6 = this.Y3;
                                        if (xo6.a0) {
                                            M2 = 0;
                                        } else {
                                            M2 = this.j7 - cn.M(70.0f);
                                        }
                                        int i7 = i6 + M2;
                                        if (!V4) {
                                            i2 = 2;
                                        } else {
                                            i2 = 0;
                                        }
                                        int M3 = cn.M(i2) + i7;
                                        Drawable[] drawableArr2 = l8c.A4;
                                        int w = ds1.w(2, M3, drawableArr2[V4 ? 1 : 0]);
                                        int j = ds1.j(2, this.Z3, drawableArr2[V4 ? 1 : 0]);
                                        drawableArr[0].setBounds(w - cn.M(20.0f), j - cn.M(20.0f), cn.M(20.0f) + w, cn.M(20.0f) + j);
                                        drawableArr[0].setHotspot(x, S1);
                                        drawableArr[0].setState(this.Q2);
                                    }
                                    invalidate();
                                    return true;
                                }
                            }
                        }
                    } else if (x >= this.Y3 - cn.M(20.0f)) {
                        if (x <= cn.M(20.0f) + this.Y3 && S1 >= this.Z3 - cn.M(4.0f)) {
                            if (S1 <= cn.M(30.0f) + this.Z3) {
                                this.f4 = true;
                                invalidate();
                                return true;
                            }
                        }
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (this.f4) {
                        if (this.W5.D == 16 && (drawable2 = drawableArr[0]) != null) {
                            drawable2.setState(StateSet.NOTHING);
                        }
                        this.f4 = false;
                        playSoundEffect(0);
                        this.rb.Z1(this, this.Y3, this.Z3);
                        invalidate();
                        return true;
                    }
                } else if (motionEvent.getAction() == 2 && this.W5.D == 16 && this.f4 && (drawable = drawableArr[0]) != null) {
                    drawable.setHotspot(x, S1);
                }
            }
        }
        return false;
    }

    public final void T0(Canvas canvas) {
        fi7 fi7Var;
        float f;
        fi7 fi7Var2 = this.W5;
        if ((fi7Var2 == null || !fi7Var2.C4()) && (fi7Var = this.W5) != null && !fi7Var.z4()) {
            fi7 fi7Var3 = this.W5;
            if (fi7Var3.D != 27 && !fi7Var3.y4() && this.p1 != null) {
                if (this.q1 || this.r1) {
                    xh7 xh7Var = this.O;
                    if (xh7Var != null) {
                        int i = xh7Var.l;
                        if ((i & 8) == 0 || (i & 1) == 0) {
                            return;
                        }
                    }
                    canvas.save();
                    float y = getY() + getPaddingTop();
                    ai7 ai7Var = this.N;
                    if (ai7Var != null && ai7Var.d.size() > 1) {
                        f = (getTop() + this.N.m.f) - getTranslationY();
                    } else {
                        f = y + this.Hb.k0;
                    }
                    canvas.translate(this.i7 - getCompactSideMenuShift(), f + this.sd);
                    this.p1.a(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public final String T1(fi7 fi7Var) {
        if (this.H5) {
            return xo6.N0("PsaMessage_" + fi7Var.k.fwd_from.psa_type);
        }
        return xo6.M0(2131750483, null);
    }

    public final boolean T2(defpackage.fi7 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.T2(fi7):boolean");
    }

    public final void T3(int i, int i2, int i3, float f, float f2, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        t2a t2aVar;
        lg2 lg2Var;
        ci7 ci7Var;
        fi7 fi7Var;
        this.ad = i;
        this.cd = i2;
        this.dd = i3;
        this.O0 = i4;
        this.P0 = i5;
        this.fd = f2;
        this.ed = f;
        this.Bb = i5;
        this.Cb = i6;
        this.Db = i7;
        this.bd = i8;
        if ((!this.O5.isEmpty() || (this.s != null && (fi7Var = this.W5) != null && fi7Var.D == 27)) && this.Ab != f2) {
            invalidate();
        }
        this.Ab = f2;
        if (i3 != this.P0 || f != this.Q0) {
            this.Q0 = f;
            this.P0 = i3;
        }
        if (this.W5 != null && p2() && this.W5.d6()) {
            invalidate();
        }
        fi7 fi7Var2 = this.W5;
        if (fi7Var2 != null && fi7Var2.C2 != null) {
            int i11 = i - this.x0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int size = this.W5.C2.size();
                lg2Var = this.Hb;
                if (i12 >= size || ((ci7) this.W5.C2.get(i12)).r(this.W5.C2, lg2Var) > i11) {
                    break;
                }
                i13 = i12;
                i12++;
            }
            int i14 = 0;
            int i15 = -1;
            int i16 = -1;
            while (i13 < this.W5.C2.size()) {
                float r = ((ci7) this.W5.C2.get(i13)).r(this.W5.C2, lg2Var);
                float l = ci7Var.f + r + ci7Var.l(lg2Var) + ci7Var.h;
                float f3 = i11;
                if (x2(r, l, f3, i11 + i2)) {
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
            if (this.H0 == i16 && this.I0 == i15 && this.J0 == i14) {
                if (this.Za != null) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= this.Za.a.size()) {
                            break;
                        }
                        xn xnVar = (xn) this.Za.a.get(i17);
                        if (xnVar != null && xnVar.n) {
                            float y = (0.0f - getY()) - xnVar.r;
                            float y2 = (this.h - getY()) - xnVar.r;
                            Rect rect = xnVar.e;
                            if (rect.bottom >= y && rect.top <= y2) {
                                invalidate();
                                break;
                            }
                        }
                        i17++;
                    }
                }
            } else {
                this.H0 = i16;
                this.I0 = i15;
                this.J0 = i14;
                invalidate();
            }
        }
        fi7 fi7Var3 = this.W5;
        if (fi7Var3 != null && (t2aVar = fi7Var3.z2) != null) {
            ArrayList arrayList = t2aVar.g;
            int i18 = i - this.x0;
            int i19 = -1;
            int i20 = -1;
            for (int i21 = 0; i21 < arrayList.size(); i21++) {
                p1a p1aVar = (p1a) arrayList.get(i21);
                if (p1aVar.W || p1aVar.X) {
                    float f4 = p1aVar.S;
                    float f5 = i18 + i2;
                    if (x2(f4, p1aVar.J() + f4, i18, f5)) {
                        if (i19 == -1) {
                            i19 = i21;
                        }
                        i20 = i21;
                    } else if (f4 > f5) {
                        break;
                    }
                }
            }
            if (this.K0 != i19 || this.L0 != i20) {
                this.K0 = i19;
                this.L0 = i20;
                invalidate();
            }
        }
        ArrayList arrayList2 = this.W4;
        if (!arrayList2.isEmpty()) {
            int i22 = -1;
            int i23 = -1;
            for (int i24 = 0; i24 < arrayList2.size(); i24++) {
                cg2 cg2Var = (cg2) arrayList2.get(i24);
                int i25 = cg2Var.b + this.tb;
                if (x2(i25, i25 + cg2Var.c, this.ad, i10 + this.cd)) {
                    if (i23 == -1) {
                        i23 = i24;
                    }
                    i22 = i24;
                }
            }
            if (this.Z4 != i22 || this.Y4 != i23) {
                this.Z4 = i22;
                this.Y4 = i23;
                invalidate();
            }
        }
        float voiceHeaderShift = getVoiceHeaderShift();
        if (Math.abs(voiceHeaderShift - this.ee) >= 0.5f) {
            this.ee = voiceHeaderShift;
            invalidate();
        }
        if (this.d9) {
            if (Math.abs(this.o9 - Math.max(Math.min(cn.M(4.0f) + (-this.bd), this.m9 - cn.M(42.0f)), cn.M(8.0f) + getPaddingTop())) >= 1.0f) {
                invalidate();
            }
        }
        qm9 qm9Var = this.R;
        int i26 = qm9Var.c;
        boolean x2 = x2(i26, i26 + qm9Var.m, this.ad, i9 + this.cd);
        if (this.b5 != x2) {
            this.b5 = x2;
            invalidate();
        }
    }

    public final boolean U(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.U(android.view.MotionEvent):boolean");
    }

    public final void U0(Canvas canvas, boolean z, boolean z2, float f, float f2, float f3, float f4, float f5, boolean z3) {
        boolean z4;
        float M;
        int i;
        int u0;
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
        lg2 lg2Var = this.Hb;
        qm9 qm9Var = this.R;
        if (z) {
            if (!this.W5.a4()) {
                dw7 dw7Var = l8c.y3;
                if (Y3()) {
                    u0 = l8c.u0(l8c.ed, this.pc);
                } else {
                    if (z3) {
                        i = l8c.zb;
                    } else {
                        i = l8c.ed;
                    }
                    u0 = l8c.u0(i, this.pc);
                }
                dw7Var.a(u0);
                if (Y3()) {
                    f7 = (getPhotoBottom() + this.z0) - cn.M(9.0f);
                } else {
                    if (!this.I && !this.H) {
                        f6 = 8.5f;
                    } else {
                        f6 = 9.5f;
                    }
                    float M2 = (f - cn.M(f6)) + f3;
                    if (this.Xb && !B2()) {
                        if (this.M) {
                            f8 = 4.0f;
                        } else {
                            f8 = 5.0f;
                        }
                        f7 = M2 - ((1.0f - getVideoTranscriptionProgress()) * (qm9Var.i(lg2Var.N1) + cn.M(f8)));
                    } else {
                        f7 = M2;
                    }
                }
                if (!this.W5.r1) {
                    i2 = cn.M(11.0f);
                }
                di0.p(dw7Var, f4 + i2, f7 - cn.M(12.0f));
                dw7Var.setAlpha((int) (f10 * 255.0f));
                if (z4) {
                    canvas.save();
                    canvas.scale(f9, f9, dw7Var.getBounds().centerX(), dw7Var.getBounds().centerY());
                }
                dw7Var.draw(canvas);
                dw7Var.setAlpha(255);
                invalidate();
                if (z4) {
                    canvas.restore();
                }
            }
        } else if (z2 && !this.W5.a4()) {
            if (!this.W5.r1) {
                i2 = cn.M(11.0f);
            }
            float f11 = f4 + i2;
            float f12 = 21.5f;
            if (Y3()) {
                M = (getPhotoBottom() + this.z0) - cn.M(21.5f);
            } else {
                if (!this.I && !this.H) {
                    f12 = 20.5f;
                }
                M = (f - cn.M(f12)) + f3;
                if (this.Xb) {
                    M -= (1.0f - getVideoTranscriptionProgress()) * qm9Var.i(lg2Var.N1);
                }
            }
            RectF rectF = this.i4;
            rectF.set(f11, M, cn.M(14.0f) + f11, cn.M(14.0f) + M);
            int alpha = l8c.Z1.getAlpha();
            int i3 = (int) (f10 * 255.0f);
            l8c.Z1.setAlpha(i3);
            if (z4) {
                canvas.save();
                canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            }
            canvas.drawRoundRect(rectF, cn.M(1.0f), cn.M(1.0f), l8c.Z1);
            l8c.Z1.setAlpha(alpha);
            Drawable f22 = f2("drawableMsgError");
            di0.p(f22, f11 + cn.M(6.0f), M + cn.M(2.0f));
            f22.setAlpha(i3);
            f22.draw(canvas);
            f22.setAlpha(255);
            if (z4) {
                canvas.restore();
            }
        }
    }

    public final float U1(boolean z) {
        float f;
        gj9 gj9Var;
        float f2;
        if (!this.n1 && this.E6) {
            int i = this.F6;
            if (i >= 300) {
                f2 = 1.0f;
            } else {
                f2 = i / 300.0f;
            }
            f = f2 * 1.0f;
        } else {
            f = 1.0f;
        }
        if (!z && (gj9Var = this.u3) != null) {
            return (1.0f - gj9Var.k.f(false, 1.0f)) * f;
        }
        return f;
    }

    public final boolean U2() {
        if (this.X5 != null) {
            return this.a6;
        }
        return this.I;
    }

    public final void U3(int r21, defpackage.fi7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.U3(int, fi7):void");
    }

    public final boolean V(MotionEvent motionEvent) {
        cv8 H1;
        xf2 xf2Var = this.rb;
        if (xf2Var == null) {
            H1 = null;
        } else {
            H1 = xf2Var.H1();
        }
        cv8 cv8Var = H1;
        int i = 0;
        if (this.W5 != null) {
            sf2 sf2Var = this.X0;
            if (sf2Var.D() && cv8Var != null && !this.W5.E4() && !this.W5.Q2() && ((!fi7.X4(this.W5.k) || this.N5) && !this.Xb && !this.W5.T2() && ((!this.W5.g3() || fi7.F3(this.W5.k)) && !this.W5.A5()))) {
                fi7 fi7Var = this.W5;
                x8b x8bVar = this.pa;
                if (x8bVar != null) {
                    Integer num = (Integer) x8bVar.k.get(this);
                    if (num == null) {
                        num = 0;
                    }
                    i = num.intValue();
                }
                return cv8Var.b(motionEvent, this, sf2Var, fi7Var, i);
            }
        }
        return false;
    }

    public final void V0(Canvas canvas, float f) {
        int i;
        int i2;
        if (this.Z8 == 3) {
            int M = cn.M(32.0f);
            if (this.v7 != null) {
                this.m9 -= cn.M(18.0f);
                M += cn.M(18.0f);
            }
            float f2 = this.l9;
            float f3 = this.m9 + M;
            RectF rectF = this.i4;
            rectF.set(f2, this.m9, cn.M(32.0f) + f2, f3);
            P3();
            float M2 = cn.M(16.0f);
            float M3 = cn.M(16.0f);
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            if (i3 == 0 && this.c9) {
                i = 2;
            } else {
                i = 1;
            }
            canvas.drawRoundRect(rectF, M2, M3, d2(f, i));
            Drawable R0 = l8c.R0("drawableCommentSticker");
            if (B2()) {
                Drawable drawable = this.ud;
                if (drawable == null) {
                    drawable = R0.getConstantState().newDrawable().mutate();
                    this.ud = drawable;
                }
                drawable.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.Na, this.pc), PorterDuff.Mode.SRC_IN));
                R0 = this.ud;
            }
            di0.p(R0, this.l9 + cn.M(4.0f), this.m9 + cn.M(4.0f));
            if (i3 != 0) {
                R0.setAlpha((int) (f * 255.0f));
                R0.draw(canvas);
                R0.setAlpha(255);
            } else {
                R0.draw(canvas);
            }
            if (this.v7 != null) {
                TextPaint textPaint = l8c.y2;
                if (B2()) {
                    i2 = l8c.Na;
                } else {
                    i2 = l8c.Id;
                }
                textPaint.setColor(l8c.u0(i2, this.pc));
                l8c.y2.setAlpha((int) (f * 255.0f));
                lg2 lg2Var = this.Hb;
                if (lg2Var.V) {
                    if (lg2Var.W != null) {
                        canvas.save();
                        l8c.y2.setAlpha((int) ((1.0d - lg2Var.N1) * 255.0d * f));
                        canvas.translate(this.l9 + ((cn.M(32.0f) - lg2Var.Y) / 2), this.m9 + cn.M(30.0f));
                        lg2Var.W.draw(canvas);
                        canvas.restore();
                    }
                    l8c.y2.setAlpha((int) (lg2Var.N1 * 255.0f));
                }
                canvas.save();
                canvas.translate(this.l9 + ((cn.M(32.0f) - this.D7) / 2), this.m9 + cn.M(30.0f));
                this.v7.draw(canvas);
                canvas.restore();
            }
        }
    }

    public final boolean V2() {
        if (this.X5 != null) {
            return this.Z5;
        }
        return this.H;
    }

    public final void V3() {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.W5.a4()) {
            TextPaint textPaint = l8c.i2;
            int i5 = l8c.Qc;
            textPaint.setColor(l8c.u0(i5, this.pc));
            l8c.r2.setColor(l8c.u0(i5, this.pc));
            l8c.j2.setColor(l8c.u0(i5, this.pc));
            l8c.k2.setColor(l8c.u0(i5, this.pc));
            l8c.l2.setColor(l8c.u0(i5, this.pc));
            TextPaint textPaint2 = l8c.r2;
            TextPaint textPaint3 = l8c.T2;
            TextPaint textPaint4 = l8c.U2;
            TextPaint textPaint5 = l8c.i2;
            TextPaint textPaint6 = l8c.j2;
            TextPaint textPaint7 = l8c.k2;
            TextPaint textPaint8 = l8c.l2;
            int u0 = l8c.u0(l8c.Sc, this.pc);
            textPaint8.linkColor = u0;
            textPaint7.linkColor = u0;
            textPaint6.linkColor = u0;
            textPaint5.linkColor = u0;
            textPaint4.linkColor = u0;
            textPaint3.linkColor = u0;
            textPaint2.linkColor = u0;
        } else {
            TextPaint textPaint9 = l8c.i2;
            int i6 = l8c.Pc;
            textPaint9.setColor(l8c.u0(i6, this.pc));
            l8c.r2.setColor(l8c.u0(i6, this.pc));
            l8c.j2.setColor(l8c.u0(i6, this.pc));
            l8c.k2.setColor(l8c.u0(i6, this.pc));
            l8c.l2.setColor(l8c.u0(i6, this.pc));
            TextPaint textPaint10 = l8c.r2;
            TextPaint textPaint11 = l8c.T2;
            TextPaint textPaint12 = l8c.U2;
            TextPaint textPaint13 = l8c.i2;
            TextPaint textPaint14 = l8c.j2;
            TextPaint textPaint15 = l8c.k2;
            TextPaint textPaint16 = l8c.l2;
            int u02 = l8c.u0(l8c.Rc, this.pc);
            textPaint16.linkColor = u02;
            textPaint15.linkColor = u02;
            textPaint14.linkColor = u02;
            textPaint13.linkColor = u02;
            textPaint12.linkColor = u02;
            textPaint11.linkColor = u02;
            textPaint10.linkColor = u02;
        }
        if (this.Q1 != null) {
            byte b = this.P1;
            tf2 tf2Var = this.J4;
            if (b != 3 && b != 7) {
                if (b == 5) {
                    if (this.W5.a4()) {
                        int u03 = l8c.u0(l8c.hc, this.pc);
                        int u04 = l8c.u0(l8c.ic, this.pc);
                        int i7 = l8c.kc;
                        tf2Var.f(u03, u04, l8c.u0(i7, this.pc), l8c.u0(i7, this.pc), l8c.u0(l8c.jc, this.pc));
                    } else if (this.U1 && this.w8 != null) {
                        int b2 = l8c.b(l8c.u0(l8c.fe, this.pc), this.w8.h());
                        int b3 = l8c.b(l8c.u0(l8c.ge, this.pc), this.w8.h());
                        int i8 = l8c.ie;
                        tf2Var.f(b2, b3, l8c.b(l8c.u0(i8, this.pc), this.w8.h()), l8c.b(l8c.u0(i8, this.pc), this.w8.h()), l8c.b(l8c.u0(l8c.he, this.pc), this.w8.h()));
                    } else {
                        int u05 = l8c.u0(l8c.fe, this.pc);
                        int u06 = l8c.u0(l8c.ge, this.pc);
                        int i9 = l8c.ie;
                        tf2Var.f(u05, u06, l8c.u0(i9, this.pc), l8c.u0(i9, this.pc), l8c.u0(l8c.he, this.pc));
                    }
                }
            } else {
                boolean a4 = this.W5.a4();
                gha ghaVar = this.K4;
                if (a4) {
                    ghaVar.e(l8c.u0(l8c.lc, this.pc), l8c.u0(l8c.nc, this.pc), l8c.u0(l8c.mc, this.pc));
                    int u07 = l8c.u0(l8c.hc, this.pc);
                    int u08 = l8c.u0(l8c.ic, this.pc);
                    int i10 = l8c.kc;
                    tf2Var.f(u07, u08, l8c.u0(i10, this.pc), l8c.u0(i10, this.pc), l8c.u0(l8c.jc, this.pc));
                } else if (this.U1 && this.w8 != null) {
                    ghaVar.e(l8c.b(l8c.u0(l8c.je, this.pc), this.w8.h()), l8c.b(l8c.u0(l8c.le, this.pc), this.w8.h()), l8c.b(l8c.u0(l8c.ke, this.pc), this.w8.h()));
                    int b4 = l8c.b(l8c.u0(l8c.fe, this.pc), this.w8.h());
                    int b5 = l8c.b(l8c.u0(l8c.ge, this.pc), this.w8.h());
                    int i11 = l8c.ie;
                    tf2Var.f(b4, b5, l8c.b(l8c.u0(i11, this.pc), this.w8.h()), l8c.b(l8c.u0(i11, this.pc), this.w8.h()), l8c.b(l8c.u0(l8c.he, this.pc), this.w8.h()));
                } else if (B2()) {
                    int u09 = l8c.u0(l8c.je, this.pc);
                    ghaVar.e(u09, l8c.u0(l8c.le, this.pc), l8c.q1(2.2f, u09));
                    int u010 = l8c.u0(l8c.fe, this.pc);
                    int u011 = l8c.u0(l8c.ge, this.pc);
                    int i12 = l8c.ie;
                    tf2Var.f(u010, u011, l8c.u0(i12, this.pc), l8c.u0(i12, this.pc), l8c.u0(l8c.he, this.pc));
                } else {
                    ghaVar.e(l8c.u0(l8c.je, this.pc), l8c.u0(l8c.le, this.pc), l8c.u0(l8c.ke, this.pc));
                    int u012 = l8c.u0(l8c.fe, this.pc);
                    int u013 = l8c.u0(l8c.ge, this.pc);
                    int i13 = l8c.ie;
                    tf2Var.f(u012, u013, l8c.u0(i13, this.pc), l8c.u0(i13, this.pc), l8c.u0(l8c.he, this.pc));
                }
            }
        }
        fi7 fi7Var = this.W5;
        if (fi7Var.D == 5) {
            TextPaint textPaint17 = l8c.N2;
            if (B2()) {
                if (this.W5.a4()) {
                    i3 = l8c.dc;
                } else {
                    i3 = l8c.Yd;
                }
            } else {
                i3 = l8c.Tc;
            }
            int u014 = l8c.u0(i3, this.pc);
            boolean J2 = J2();
            fi7 fi7Var2 = this.W5;
            if (J2) {
                if (fi7Var2.a4()) {
                    i4 = l8c.Yb;
                } else {
                    i4 = l8c.Zd;
                }
            } else if (fi7Var2.a4()) {
                i4 = l8c.dc;
            } else {
                i4 = l8c.Yd;
            }
            textPaint17.setColor(or2.f(getVideoTranscriptionProgress(), u014, l8c.u0(i4, this.pc)));
        } else if (this.I6) {
            if (fi7Var.d6()) {
                l8c.N2.setColor(l8c.u0(l8c.Tc, this.pc));
            } else {
                l8c.N2.setColor(l8c.u0(l8c.Vd, this.pc));
            }
        } else if (fi7Var.a4()) {
            TextPaint textPaint18 = l8c.N2;
            if (J2()) {
                i2 = l8c.Yb;
            } else {
                i2 = l8c.dc;
            }
            textPaint18.setColor(l8c.u0(i2, this.pc));
        } else {
            TextPaint textPaint19 = l8c.N2;
            if (J2()) {
                i = l8c.Zd;
            } else {
                i = l8c.Yd;
            }
            textPaint19.setColor(l8c.u0(i, this.pc));
        }
    }

    public final void W() {
        ny8 ny8Var;
        ny8 ny8Var2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.e4()) {
            kg2 kg2Var = this.A2;
            if (kg2Var != null && (ny8Var2 = kg2Var.n) != null) {
                ny8Var2.c();
            }
            kg2 kg2Var2 = this.A2;
            if (kg2Var2 != null && (ny8Var = kg2Var2.m) != null) {
                ny8Var.c();
            }
        }
    }

    public final void W0(android.graphics.Canvas r37, float r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.W0(android.graphics.Canvas, float):void");
    }

    public final String W1(long j) {
        TLRPC.Chat N0;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.g6;
        if (i > 0) {
            TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
            if (a2 != null) {
                return uwc.r(a2);
            }
            return null;
        } else if (i < 0 && (N0 = pq7.v1(i2).N0(Long.valueOf(-j))) != null) {
            return N0.title;
        } else {
            return null;
        }
    }

    public final boolean W2() {
        if (this.Xb && this.Yb) {
            return true;
        }
        return false;
    }

    public final boolean W3() {
        ai7 ai7Var;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && !fi7Var.t1 && !fi7Var.C4()) {
            xh7 xh7Var = this.O;
            if ((xh7Var == null || ((ai7Var = this.N) != null && ai7Var.i && (xh7Var.l & 8) == 0)) && !this.Hb.x0) {
                if (!this.x || !fi7.d5(this.W5.k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void X(boolean z) {
        fi7 fi7Var;
        boolean z2;
        fi7 fi7Var2;
        byte[] bArr;
        kg2 kg2Var = this.A2;
        if (kg2Var != null && kg2Var.k != null && (fi7Var = this.W5) != null && fi7Var.e4()) {
            TLRPC.MessageMedia q1 = fi7.q1(this.W5);
            boolean z3 = false;
            if (q1 instanceof TLRPC.TL_messageMediaPoll) {
                z2 = ((TLRPC.TL_messageMediaPoll) q1).poll.multiple_choice;
            } else {
                z2 = false;
            }
            bz8 bz8Var = this.A2.k;
            if (z2) {
                eqa B = eqa.B(this.g6);
                if (this.W5 == null) {
                    bArr = null;
                } else {
                    bArr = (byte[]) B.w.get("poll_" + fi7Var2.H1());
                }
                if (bArr != null) {
                    z3 = true;
                }
            }
            fp0 fp0Var = bz8Var.f;
            if (fp0Var.f != z3) {
                fp0Var.a(z3, z);
            }
        }
    }

    public final void X0(Canvas canvas, float f, float f2, float f3) {
        this.we = false;
        if (m2() && D2() && this.p9 != null && f3 > 0.0f) {
            float M = cn.M(40.0f);
            float compactAvatarColumnWidth = f - getCompactAvatarColumnWidth();
            float height = ((this.p9.getHeight() / 2.0f) + f2) - cn.M(11.0f);
            this.ve.set(compactAvatarColumnWidth, height, compactAvatarColumnWidth + M, height + M);
            sf2 sf2Var = this.I7;
            float f4 = sf2Var.O0;
            float f5 = sf2Var.P0;
            float f6 = sf2Var.Q0;
            float f7 = sf2Var.R0;
            float alpha = sf2Var.getAlpha();
            boolean z = sf2Var.U0;
            sf2Var.u0(true, false);
            sf2Var.h0(compactAvatarColumnWidth, height, M, M);
            sf2Var.setAlpha(f3);
            sf2Var.g(canvas);
            sf2Var.h0(f4, f5, f6, f7);
            sf2Var.setAlpha(alpha);
            sf2Var.u0(z, false);
            this.we = true;
            float f8 = (M / 2.0f) + compactAvatarColumnWidth;
            if (this.Lc) {
                this.Lc = false;
                float f9 = this.Nc;
                dg2 dg2Var = this.Q6;
                if (dg2Var != null) {
                    dg2Var.f.set(f8, f9, this.Mc, height - cn.M(4.0f));
                    dg2 dg2Var2 = this.Q6;
                    RectF rectF = dg2Var2.f;
                    Matrix matrix = dg2Var2.j;
                    canvas.getMatrix(matrix);
                    matrix.mapRect(rectF);
                    this.Q6.g = this.Jc.getColor();
                    if (this.P6 != 511) {
                        return;
                    }
                }
                Path path = this.Kc;
                float f10 = this.Mc;
                float M2 = cn.M(7.0f);
                path.rewind();
                path.moveTo(f8, height - cn.M(4.0f));
                path.lineTo(f8, f9 + M2);
                path.quadTo(f8, f9, M2 + f8, f9);
                path.lineTo(f10, f9);
                canvas.drawPath(this.Kc, this.Jc);
            }
        }
    }

    public final float X1(boolean z) {
        int compactAvatarColumnDp;
        m93 m93Var;
        float f = this.ke;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && !fi7Var.a4()) {
            if (z) {
                if (!this.q1) {
                    if (this.r1) {
                        m93Var = m93.i;
                    }
                } else {
                    m93Var = m93.g;
                }
                this.u1 = (int) Math.ceil(m93Var.getInterpolation(this.s1) * cn.M(35.0f));
                if (this.W5.D == 36) {
                    if (cn.M(35.0f) + getCurrentBackgroundRight() > getWidth()) {
                        this.u1 = 0;
                    }
                }
            }
            f += this.u1;
            if (B2()) {
                return f + getCompactSideMenuShift();
            }
            if (this.f7 && this.O != null) {
                if (n3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return (cn.M(71 - compactAvatarColumnDp) * this.h7) + f;
            }
        }
        return f;
    }

    public final boolean X2() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.e5()) {
            return false;
        }
        return true;
    }

    public final boolean X3() {
        if (!C2()) {
            if ((this.N == null || (this.O.l & 4) != 0) && !this.U1) {
                fi7 fi7Var = this.W5;
                if (fi7Var != null) {
                    if (!fi7Var.k2 && !fi7Var.C4()) {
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

    public final boolean Y(MotionEvent motionEvent) {
        xf2 xf2Var;
        if (!this.g9) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            if (action == 2 && (xf2Var = this.rb) != null) {
                xf2Var.c1(this, motionEvent.getX(), S1(motionEvent));
                return true;
            }
        } else {
            this.g9 = false;
            xf2 xf2Var2 = this.rb;
            if (xf2Var2 != null) {
                motionEvent.getX();
                S1(motionEvent);
                xf2Var2.V0(this);
            }
        }
        return true;
    }

    public final void Y0(android.graphics.Canvas r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.Y0(android.graphics.Canvas):void");
    }

    public final ImageReceiver Y1(int i) {
        TLRPC.PollAnswer pollAnswer;
        ny8 ny8Var;
        ny8 ny8Var2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.D == 17) {
            if (i == -2) {
                kg2 kg2Var = this.A2;
                if (kg2Var != null && (ny8Var2 = kg2Var.m) != null) {
                    return ny8Var2.b;
                }
                return null;
            } else if (i == -3) {
                kg2 kg2Var2 = this.A2;
                if (kg2Var2 != null && (ny8Var = kg2Var2.n) != null) {
                    return ny8Var.b;
                }
                return null;
            } else {
                ArrayList arrayList = this.W4;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        cg2 cg2Var = (cg2) obj;
                        ly8 ly8Var = cg2Var.x;
                        if (ly8Var != null && (pollAnswer = cg2Var.s) != null && pollAnswer.unshuffled_index == i) {
                            return ly8Var.c;
                        }
                    }
                }
            }
        }
        sp5 sp5Var = this.d6;
        if (sp5Var != null) {
            ArrayList arrayList2 = sp5Var.c;
            qp5 qp5Var = sp5Var.b;
            if (qp5Var != null && i >= 0 && i < qp5Var.a.size()) {
                TLRPC.MessageExtendedMedia messageExtendedMedia = (TLRPC.MessageExtendedMedia) sp5Var.b.a.get(i);
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (((rp5) arrayList2.get(i3)).J == messageExtendedMedia) {
                        return ((rp5) arrayList2.get(i3)).f;
                    }
                }
                return null;
            }
            return null;
        }
        return this.X0;
    }

    public final boolean Y2() {
        fi7 fi7Var;
        if (this.g7 && (fi7Var = this.W5) != null && !fi7Var.a4() && this.O == null && !B2()) {
            return true;
        }
        return false;
    }

    public final boolean Y3() {
        fi7 fi7Var;
        fi7 fi7Var2;
        byte b = this.Ub;
        if (b != 0) {
            if (b != 1) {
                return false;
            }
        } else if (!B2()) {
            if (!y4() && ((!this.I6 || ((this.s3 != null && !this.z1) || (!this.R.p && ((fi7Var2 = this.W5) == null || (!fi7Var2.W2() && !this.W5.s4()))))) && ((fi7Var = this.W5) == null || fi7Var.D != 29))) {
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    @Override
    public final void Z(float f) {
        fi7 fi7Var = this.W5;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(this.W5, f);
        n4();
    }

    public final void Z0(Canvas canvas) {
        float f;
        float f2;
        eg2 eg2Var;
        Canvas canvas2;
        int i = 0;
        this.Lc = false;
        if (this.Rc || this.Sc) {
            xh7 xh7Var = this.O;
            if (xh7Var == null || (xh7Var.c == 0 && xh7Var.a == 0)) {
                int compactHeaderColor = getCompactHeaderColor();
                Fe.setColor(compactHeaderColor);
                Ge.setColor(compactHeaderColor);
                float compactLeft = getCompactLeft();
                float f3 = 10.0f;
                if (this.L) {
                    f = 9.0f;
                } else {
                    f = 10.0f;
                }
                float compactHeaderTextShrink = (getCompactHeaderTextShrink() * 0.6f) + cn.M(f);
                if (m2() && this.H && !D2()) {
                    f2 = cn.M(2.0f);
                } else {
                    float O = cn.O(-0.5f);
                    if (m2()) {
                        i = cn.M(1.0f);
                    }
                    f2 = i + O;
                }
                float M = (compactHeaderTextShrink - f2) - cn.M(2.33f);
                if (this.Uc) {
                    if (this.L) {
                        f3 = 9.0f;
                    }
                    M = cn.M(f3) + this.Vc;
                }
                float f4 = M;
                if (this.Rc) {
                    eg2Var = this;
                    canvas2 = canvas;
                    eg2Var.b1(canvas2, this.Oc, compactLeft, f4, compactHeaderColor);
                    f4 += cn.M(24.0f);
                } else {
                    eg2Var = this;
                    canvas2 = canvas;
                }
                if (eg2Var.Sc) {
                    eg2Var.b1(canvas2, eg2Var.Pc, compactLeft, f4, compactHeaderColor);
                }
            }
        }
    }

    public final float Z1(int i) {
        cg2 cg2Var;
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((cg2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                lg2 lg2Var = this.Hb;
                if (lg2Var.w2) {
                    float f2 = lg2Var.N1;
                    f += ((1.0f - f2) * lg2Var.x2) + (i3 * f2);
                    if (this.W5.B5()) {
                        f -= this.tb;
                    }
                }
                if (lg2Var.x0) {
                    f += lg2Var.k0;
                }
                return f + cg2Var.c + cn.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final void Z3(int i, boolean z, boolean z2) {
        float f;
        float f2 = 0.0f;
        if (i == -1 || i == 0) {
            if (this.x5 != z) {
                this.x5 = z;
                if (!z2) {
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    this.y5 = f;
                } else {
                    invalidate();
                }
            } else {
                return;
            }
        }
        if ((i != -1 && i != 1) || this.L5 == z) {
            return;
        }
        this.L5 = z;
        if (!z2) {
            if (z) {
                f2 = 1.0f;
            }
            this.M5 = f2;
            return;
        }
        setInvalidatesParent(true);
        invalidate();
    }

    @Override
    public final boolean a() {
        ai7 ai7Var = this.N;
        if ((ai7Var == null || !ai7Var.m.j) && getAlpha() != 1.0f) {
            return true;
        }
        return false;
    }

    public final boolean a0(MotionEvent motionEvent) {
        yf2 yf2Var;
        yf2 yf2Var2;
        yf2 yf2Var3;
        yf2 yf2Var4;
        xf2 xf2Var;
        int i;
        eg2 eg2Var;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        if (!this.Rc && !this.Sc) {
            if (this.Y7 != null && (xf2Var = this.rb) != null && xf2Var.b0()) {
                float x = motionEvent.getX();
                float S1 = S1(motionEvent);
                boolean d6 = this.W5.d6();
                int i2 = this.c8;
                if (d6) {
                    i = Math.max(this.f8, this.h8) + i2;
                } else {
                    i = this.W6 + i2;
                }
                if (motionEvent.getAction() == 0) {
                    if (x >= this.c8 && x <= i) {
                        float f = this.d8;
                        if (S1 >= f && S1 <= f + this.e8) {
                            this.m8 = true;
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.q8 = x;
                            this.r8 = getY() + S1;
                            l4a l4aVar = this.jb;
                            if (l4aVar != null) {
                                l4aVar.setHotspot(x, S1);
                                this.n8 = false;
                                this.o8 = true;
                                postDelayed(new mf2(this, (byte) 4), ViewConfiguration.getTapTimeout() / 6);
                                invalidate();
                            }
                            v71 v71Var = this.eb;
                            if (v71Var != null) {
                                v71Var.c(true);
                                this.hb = x;
                                this.ib = S1;
                            }
                            q();
                            return true;
                        }
                    }
                } else {
                    if (motionEvent.getAction() == 1) {
                        if (this.m8) {
                            k();
                            this.m8 = false;
                            l4a l4aVar2 = this.jb;
                            if (l4aVar2 != null) {
                                if (!this.n8) {
                                    l4aVar2.setState(new int[]{16842919, 16842910});
                                    post(new mf2(this, (byte) 5));
                                } else {
                                    l4aVar2.setState(new int[0]);
                                }
                                this.n8 = false;
                                this.o8 = false;
                                invalidate();
                            }
                            v71 v71Var2 = this.eb;
                            if (v71Var2 != null) {
                                v71Var2.c(false);
                            }
                            playSoundEffect(0);
                            boolean z = this.Wa;
                            xf2 xf2Var2 = this.rb;
                            if (z) {
                                if (xf2Var2 != null) {
                                    TLRPC.Chat chat = this.Ta;
                                    if (chat != null) {
                                        xf2Var2.R1(this, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                                        eg2Var = this;
                                    } else {
                                        eg2Var = this;
                                        TLRPC.User user = eg2Var.Ra;
                                        if (user != null) {
                                            xf2Var2.V(eg2Var, user, eg2Var.k1, eg2Var.l1);
                                        } else if (eg2Var.Ua != null) {
                                            xf2Var2.P0(eg2Var);
                                        }
                                    }
                                }
                            } else {
                                eg2Var = this;
                                if (xf2Var2 != null && (eg2Var.W5.L2() || eg2Var.W5.q4() || eg2Var.U7 || ((message = eg2Var.W5.k) != null && (messageReplyHeader = message.reply_to) != null && messageReplyHeader.reply_from != null))) {
                                    eg2Var.rb.F(eg2Var, eg2Var.W5.R1(), x, S1, false);
                                }
                            }
                        }
                    } else {
                        eg2Var = this;
                        if (motionEvent.getAction() == 3) {
                            eg2Var.m8 = false;
                            eg2Var.n8 = false;
                            l4a l4aVar3 = eg2Var.jb;
                            if (l4aVar3 != null) {
                                l4aVar3.setState(new int[0]);
                            }
                            eg2Var.invalidate();
                            v71 v71Var3 = eg2Var.eb;
                            if (v71Var3 != null) {
                                v71Var3.c(false);
                            }
                        } else if (motionEvent.getAction() == 2) {
                            if (x >= eg2Var.c8 && x <= i) {
                                float f2 = eg2Var.d8;
                                if (S1 >= f2 && S1 <= f2 + eg2Var.e8) {
                                    if (eg2Var.jb != null && eg2Var.o8) {
                                        if (Math.sqrt(Math.pow((eg2Var.getY() + S1) - eg2Var.r8, 2.0d) + Math.pow(x - eg2Var.q8, 2.0d)) > 0.75d) {
                                            eg2Var.o8 = false;
                                        }
                                    }
                                }
                            }
                            eg2Var.m8 = false;
                            eg2Var.n8 = false;
                            eg2Var.o8 = false;
                            l4a l4aVar4 = eg2Var.jb;
                            if (l4aVar4 != null) {
                                l4aVar4.setState(new int[0]);
                            }
                            eg2Var.invalidate();
                            v71 v71Var4 = eg2Var.eb;
                            if (v71Var4 != null) {
                                v71Var4.c(false);
                            }
                        }
                    }
                    return eg2Var.m8;
                }
                eg2Var = this;
                return eg2Var.m8;
            }
        } else {
            float x2 = motionEvent.getX();
            float S12 = S1(motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.rb != null) {
                    if (this.Rc && (yf2Var4 = this.Oc) != null && O2(yf2Var4, x2, S12)) {
                        yf2Var2 = this.Oc;
                    } else if (this.Sc && (yf2Var3 = this.Pc) != null && O2(yf2Var3, x2, S12)) {
                        yf2Var2 = this.Pc;
                    } else {
                        yf2Var2 = null;
                    }
                    if (yf2Var2 != null && (yf2Var2.a || this.rb.b0())) {
                        this.Wc = yf2Var2;
                        yf2Var2.e.c(true);
                        l4a l4aVar5 = yf2Var2.r;
                        if (l4aVar5 != null) {
                            l4aVar5.setHotspot(x2, S12);
                            yf2Var2.r.setState(new int[]{16842919, 16842910});
                        }
                        invalidate();
                        q();
                        return true;
                    }
                }
            } else if (action == 1) {
                yf2 yf2Var5 = this.Wc;
                if (yf2Var5 != null) {
                    k();
                    s3();
                    playSoundEffect(0);
                    if (yf2Var5.a) {
                        TLRPC.Chat chat2 = this.Ta;
                        if (chat2 != null) {
                            this.rb.R1(this, chat2, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                            return true;
                        }
                        TLRPC.User user2 = this.Ra;
                        xf2 xf2Var3 = this.rb;
                        if (user2 != null) {
                            xf2Var3.V(this, user2, this.k1, this.l1);
                            return true;
                        }
                        xf2Var3.P0(this);
                        return true;
                    }
                    this.rb.F(this, this.W5.R1(), x2, S12, false);
                    return true;
                }
            } else {
                if (action == 3) {
                    s3();
                } else if (action == 2 && (yf2Var = this.Wc) != null && !O2(yf2Var, x2, S12)) {
                    k();
                    s3();
                }
                if (this.Wc != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float a2(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                int i2 = ((cg2) arrayList.get(i)).b;
                int i3 = this.tb;
                float f = i2 + i3;
                lg2 lg2Var = this.Hb;
                if (lg2Var.w2) {
                    float f2 = lg2Var.N1;
                    f += ((1.0f - f2) * lg2Var.x2) + (i3 * f2);
                    if (this.W5.B5()) {
                        f -= this.tb;
                    }
                }
                if (lg2Var.x0) {
                    f += lg2Var.k0;
                }
                return f - cn.M(13.0f);
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final boolean a3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.a3():boolean");
    }

    public final void a4() {
        sf2 sf2Var = this.X0;
        b4((sf2Var.Q0 / 2.0f) + sf2Var.O0, (sf2Var.R0 / 2.0f) + sf2Var.P0);
    }

    @Override
    public final void b(boolean z, boolean z2) {
        this.Xa = z;
        if (z) {
            this.Ya = z2;
        } else {
            this.Ya = false;
        }
    }

    public final boolean b0(MotionEvent motionEvent) {
        fi7 fi7Var = this.W5;
        if (fi7Var == null || fi7Var.z2 == null || fi7Var.D != 36) {
            return false;
        }
        float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
        motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
        t2a t2aVar = this.W5.z2;
        xf2 xf2Var = this.rb;
        t2aVar.E = this;
        t2aVar.F = xf2Var;
        boolean L = t2aVar.L(motionEvent);
        motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        return L;
    }

    public final void b1(Canvas canvas, yf2 yf2Var, float f, float f2, int i) {
        boolean z;
        float f3;
        float f4;
        int i2;
        int q1;
        float f5;
        int intrinsicHeight;
        RectF rectF;
        float M;
        StaticLayout staticLayout;
        float centerX;
        StaticLayout staticLayout2;
        StaticLayout staticLayout3;
        Paint.FontMetricsInt fontMetricsInt;
        int i3;
        Layout layout;
        float f6;
        dg2 dg2Var;
        boolean z2;
        StaticLayout staticLayout4;
        float f7 = f2;
        int M2 = cn.M(16.0f);
        boolean z3 = yf2Var.a;
        ImageReceiver imageReceiver = yf2Var.b;
        RectF rectF2 = yf2Var.d;
        if (!z3 && !this.Uc && m2() && D2() && this.p9 != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f7 -= cn.M(1.0f);
            f4 = 4.0f;
            f3 = 1.0f;
            float f8 = M2;
            rectF2.set(f - cn.M(4.0f), f7, (((f - cn.M(4.0f)) + yf2Var.p) - f8) - cn.M(6.0f), f8 + f7);
        } else {
            f3 = 1.0f;
            f4 = 4.0f;
            rectF2.set(f, f7, yf2Var.p + f, M2 + f7);
        }
        if (yf2Var.i != null && (staticLayout4 = yf2Var.h) != null) {
            rectF2.bottom += staticLayout4.getLineBaseline(1) - staticLayout4.getLineBaseline(0);
        }
        canvas.save();
        float a = yf2Var.e.a(0.02f);
        canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
        if (!z3) {
            i2 = i;
        } else {
            i2 = yf2Var.o;
            if (i2 == 0) {
                i2 = l8c.u0(l8c.h8, this.pc);
            }
        }
        if (this.Q6 != null) {
            q1 = l8c.q1(0.15f, i);
        } else if (z3) {
            if (I2()) {
                f5 = 0.16f;
            } else {
                f5 = 0.11f;
            }
            q1 = l8c.q1(f5, i2);
        } else {
            q1 = l8c.q1(0.83f, l8c.u0(l8c.sd, this.pc));
        }
        l4a l4aVar = yf2Var.r;
        if (l4aVar == null) {
            yf2Var.s = q1;
            l4a W = l8c.W(q1, 12, 12);
            yf2Var.r = W;
            W.setCallback(this);
        } else if (yf2Var.s != q1) {
            yf2Var.s = q1;
            l8c.G1(l4aVar, q1, true);
        }
        yf2Var.r.setBounds((int) (rectF2.left - cn.M(8.0f)), (int) (rectF2.top - cn.M(f4)), (int) (rectF2.right + cn.M(8.0f)), (int) (rectF2.bottom + cn.M(f4)));
        if (z3 || m3(2)) {
            yf2Var.r.draw(canvas);
        }
        if (!z3 && m3(2)) {
            xf2 xf2Var = this.rb;
            if (xf2Var != null && xf2Var.g1(this, 0)) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1(canvas, yf2Var, i, z2);
        }
        Drawable drawable = this.Xc;
        if (drawable == null) {
            drawable = getContext().getResources().getDrawable(2131232347).mutate();
            this.Xc = drawable;
        }
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        drawable.setColorFilter(new PorterDuffColorFilter(i2, mode));
        int intrinsicWidth = this.Xc.getIntrinsicWidth();
        float f9 = M2;
        float f10 = f9 / 2.0f;
        float f11 = f + f10;
        int i4 = (int) (f11 - (intrinsicWidth / 2.0f));
        int i5 = (int) (((M2 - intrinsicHeight) / 2.0f) + f7);
        int i6 = i4 + intrinsicWidth;
        boolean z4 = z;
        int intrinsicHeight2 = i5 + this.Xc.getIntrinsicHeight();
        this.Xc.setBounds(i4, i5, i6, intrinsicHeight2);
        if (!z3 && (dg2Var = this.Q6) != null) {
            dg2Var.a.set(rectF2);
            dg2 dg2Var2 = this.Q6;
            rectF = rectF2;
            RectF rectF3 = dg2Var2.a;
            Matrix matrix = dg2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF3);
            if (!z4) {
                this.Q6.d.set(i4, i5, i6, intrinsicHeight2);
                dg2 dg2Var3 = this.Q6;
                RectF rectF4 = dg2Var3.d;
                Matrix matrix2 = dg2Var3.j;
                canvas.getMatrix(matrix2);
                matrix2.mapRect(rectF4);
            }
        } else {
            rectF = rectF2;
        }
        canvas.save();
        if (!z3) {
            float f12 = f3 / a;
            canvas.scale(f12, f12, rectF.centerX(), rectF.centerY());
            canvas.scale(-1.0f, f3, f11, f7 + f10);
            if (m3(16) && !z4) {
                this.Xc.draw(canvas);
            }
        } else {
            Drawable drawable2 = this.Ic;
            if (drawable2 == null) {
                drawable2 = getContext().getResources().getDrawable(2131231118).mutate();
                this.Ic = drawable2;
            }
            drawable2.setColorFilter(new PorterDuffColorFilter(i2, mode));
            int M3 = cn.M(15.0f);
            int i7 = (int) (f11 - (M3 / 2.0f));
            int i8 = (int) (((M2 - M3) / 2.0f) + f7);
            this.Ic.setBounds(i7, i8, i7 + M3, M3 + i8);
            this.Ic.draw(canvas);
        }
        canvas.restore();
        if (z4) {
            float f13 = f7 + f10;
            if (this.Jc == null) {
                Paint paint = new Paint(1);
                this.Jc = paint;
                paint.setStyle(Paint.Style.STROKE);
                this.Jc.setStrokeCap(Paint.Cap.ROUND);
                this.Jc.setStrokeJoin(Paint.Join.ROUND);
            }
            this.Jc.setStrokeWidth(cn.M(2.0f));
            boolean I2 = I2();
            Paint paint2 = this.Jc;
            int u0 = l8c.u0(l8c.z6, this.pc);
            if (I2) {
                f6 = 0.45f;
            } else {
                f6 = 0.35f;
            }
            paint2.setColor(l8c.q1(f6, u0));
            this.Lc = true;
            this.Mc = f - cn.M(f4);
            this.Nc = f13;
        }
        if (z4) {
            M = f;
        } else {
            M = f + f9 + cn.M(1.0f);
        }
        StaticLayout staticLayout5 = yf2Var.f;
        if (staticLayout5 != null) {
            staticLayout5.getPaint().setColor(i2);
            a1(canvas, yf2Var.f, M, f7);
            M += cn.M(f4) + Q1(yf2Var.f);
        }
        if (yf2Var.n) {
            imageReceiver.h0(M, f7, f9, f9);
            imageReceiver.setAlpha(1.0f);
            if (z3 || m3(4)) {
                imageReceiver.g(canvas);
            }
            M += cn.M(f4) + M2;
        }
        if (yf2Var.g != null) {
            centerX = (Q1(staticLayout) / 2.0f) + M;
        } else {
            centerX = rectF.centerX();
        }
        yf2Var.q = centerX;
        StaticLayout staticLayout6 = yf2Var.g;
        if (staticLayout6 != null) {
            if (z3) {
                staticLayout6.getPaint().setColor(i2);
            } else if (yf2Var.o != 0) {
                staticLayout6.getPaint().setColor(yf2Var.o);
            }
            if (!z3 && this.Q6 != null) {
                float height = ((M2 - yf2Var.g.getHeight()) / 2.0f) + f7;
                this.Q6.b.set(M, height, yf2Var.g.getLineWidth(0) + M, yf2Var.g.getHeight() + height);
                dg2 dg2Var4 = this.Q6;
                RectF rectF5 = dg2Var4.b;
                Matrix matrix3 = dg2Var4.j;
                canvas.getMatrix(matrix3);
                matrix3.mapRect(rectF5);
                this.Q6.h = yf2Var.g;
            }
            if (z3 || m3(4)) {
                a1(canvas, yf2Var.g, M, f7);
            }
            if (z3 || yf2Var.o != 0) {
                yf2Var.g.getPaint().setColor(i);
            }
            M += cn.M(f4) + Q1(yf2Var.g);
        }
        if (yf2Var.h != null) {
            if (!z3 && this.Q6 != null) {
                float height2 = ((M2 - staticLayout2.getHeight()) / 2.0f) + f7;
                this.Q6.c.set(M, height2, yf2Var.h.getLineWidth(0) + M, yf2Var.h.getHeight() + height2);
                dg2 dg2Var5 = this.Q6;
                RectF rectF6 = dg2Var5.c;
                Matrix matrix4 = dg2Var5.j;
                canvas.getMatrix(matrix4);
                matrix4.mapRect(rectF6);
            }
            canvas.save();
            int i9 = yf2Var.k;
            float f14 = i9;
            if (i9 <= 0) {
                f14 = yf2Var.h.getLineLeft(0);
                StaticLayout staticLayout7 = yf2Var.i;
                if (staticLayout7 != null) {
                    f14 = Math.min(f14, staticLayout7.getLineLeft(1));
                }
            }
            canvas.translate(M - f14, (((((M2 - fontMetricsInt.descent) + i3) / 2.0f) - yf2Var.h.getPaint().getFontMetricsInt().ascent) - staticLayout3.getLineBaseline(0)) + f7);
            if (z3) {
                int color = yf2Var.h.getPaint().getColor();
                yf2Var.h.getPaint().setColor(i2);
                yf2Var.h.draw(canvas);
                yf2Var.h.getPaint().setColor(color);
            } else if (m3(8)) {
                yf2Var.h.getPaint().setColor(i);
                boolean z5 = yf2Var.j;
                AtomicReference atomicReference = this.Yc;
                ArrayList arrayList = this.sc;
                if (z5 && yf2Var.h != null && yf2Var.l != null && !arrayList.isEmpty() && ((layout = (Layout) atomicReference.get()) == null || !layout.getText().toString().equals(yf2Var.h.getText().toString()) || layout.getWidth() != yf2Var.h.getWidth() || layout.getHeight() != yf2Var.h.getHeight())) {
                    CharSequence text = yf2Var.h.getText();
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
                    if (text instanceof Spanned) {
                        Spanned spanned = (Spanned) text;
                        int i10 = 0;
                        d7c[] d7cVarArr = (d7c[]) spanned.getSpans(0, spanned.length(), d7c.class);
                        int length = d7cVarArr.length;
                        int i11 = 0;
                        while (i11 < length) {
                            d7c d7cVar = d7cVarArr[i11];
                            if (d7cVar.b()) {
                                spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), spanned.getSpanStart(d7cVar), spanned.getSpanEnd(d7cVar), spanned.getSpanFlags(d7cVar));
                                spannableStringBuilder.removeSpan(d7cVar);
                            }
                            i11++;
                            i10 = 0;
                        }
                    }
                    atomicReference.set(v(spannableStringBuilder, yf2Var.h.getPaint(), yf2Var.h.getWidth(), yf2Var.l, yf2Var.m));
                }
                y8b.g(this, this.q0, i, -cn.M(2.0f), atomicReference, 0, yf2Var.h, arrayList, canvas, false);
                co.drawAnimatedEmojis(canvas, yf2Var.h, this.ab, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, O1(2, i));
            }
            canvas.restore();
        }
        canvas.restore();
    }

    public final int b2(byte[] bArr) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                TLRPC.PollAnswer pollAnswer = ((cg2) arrayList.get(i)).s;
                if (pollAnswer != null && Arrays.equals(pollAnswer.option, bArr)) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final boolean b3() {
        fi7 fi7Var = this.W5;
        t2a t2aVar = fi7Var.z2;
        if (fi7Var.D == 36 && t2aVar != null) {
            ArrayList arrayList = t2aVar.g;
            if (arrayList.size() == 1 && (arrayList.get(0) instanceof z3a)) {
                return true;
            }
        }
        return false;
    }

    public final void b4(float f, float f2) {
        eg2 eg2Var;
        sf2 sf2Var = this.X0;
        this.oa = (float) Math.sqrt(Math.pow(sf2Var.R0, 2.0d) + Math.pow(sf2Var.Q0, 2.0d));
        fi7 fi7Var = this.W5;
        if (!fi7Var.O0 && this.la == 0.0f) {
            if (fi7Var.D == 3) {
                fi7Var.M1 = true;
                fi7Var.Q0 = true;
                eg2Var = this;
                eg2Var.K3(fi7Var, this.N, this.I, this.H, this.J, this.K);
                fi7 fi7Var2 = eg2Var.W5;
                fi7Var2.Q0 = false;
                fi7Var2.M1 = false;
                if (eg2Var.N != null) {
                    eg2Var.T0.n(false, 0.0f);
                }
            } else {
                eg2Var = this;
            }
            eg2Var.ma = f;
            eg2Var.na = f2;
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(qhf.a(eg2Var.oa * 0.3f, 250.0f, 550.0f));
            duration.setInterpolator(m93.j);
            duration.addUpdateListener(new cv1(eg2Var, (byte) 10));
            duration.addListener(new qf2(eg2Var, (byte) 0));
            duration.start();
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        xf2 xf2Var = this.rb;
        if (xf2Var != null) {
            xf2Var.T0(this, reactionCount, z, f, f2);
        }
    }

    public final boolean c0(int i, MotionEvent motionEvent) {
        int i2;
        y8b y8bVar;
        int i3;
        int i4;
        di7 di7Var;
        di7 di7Var2;
        int i5;
        int i6;
        int i7;
        int i8;
        ai7 ai7Var;
        if (i <= 15 && getParent() != null) {
            boolean z = true;
            if (this.W5.J2() && (ai7Var = this.N) != null && !ai7Var.i) {
                ViewGroup viewGroup = (ViewGroup) getParent();
                for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                    View childAt = viewGroup.getChildAt(i9);
                    if (childAt instanceof eg2) {
                        eg2 eg2Var = (eg2) childAt;
                        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
                        xh7 currentPosition = eg2Var.getCurrentPosition();
                        if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a) {
                            int i10 = currentPosition.l;
                            if ((i10 & 8) != 0 && (i10 & 1) != 0 && eg2Var != this) {
                                motionEvent.offsetLocation(getLeft() - eg2Var.getLeft(), getTop() - eg2Var.getTop());
                                boolean c0 = eg2Var.c0(i + 1, motionEvent);
                                motionEvent.offsetLocation(-(getLeft() - eg2Var.getLeft()), -(getTop() - eg2Var.getTop()));
                                return c0;
                            }
                        }
                    }
                }
            }
            if (!this.V5) {
                int x = (int) motionEvent.getX();
                int S1 = (int) S1(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                lg2 lg2Var = this.Hb;
                if (actionMasked == 0) {
                    int i11 = this.r0;
                    if (x >= i11 && S1 >= (i7 = this.x0)) {
                        fi7 fi7Var = this.W5;
                        if (x <= i11 + fi7Var.w2 && S1 <= fi7Var.k6(lg2Var) + i7) {
                            ArrayList arrayList = this.W5.C2;
                            for (int i12 = 0; i12 < arrayList.size() && ((ci7) arrayList.get(i12)).r(this.W5.C2, lg2Var) <= S1; i12++) {
                                ci7 ci7Var = (ci7) arrayList.get(i12);
                                if (ci7Var.n()) {
                                    i8 = (int) this.W5.y2;
                                } else {
                                    i8 = 0;
                                }
                                ArrayList arrayList2 = ci7Var.y;
                                int size = arrayList2.size();
                                int i13 = 0;
                                while (i13 < size) {
                                    Object obj = arrayList2.get(i13);
                                    i13++;
                                    y8b y8bVar2 = (y8b) obj;
                                    boolean z2 = z;
                                    if (y8bVar2.getBounds().contains((x - this.r0) + i8, (int) ((S1 - this.x0) - ci7Var.r(this.W5.C2, lg2Var)))) {
                                        this.U5 = y8bVar2;
                                        return z2;
                                    }
                                    z = z2;
                                }
                            }
                        }
                    }
                    boolean z3 = z;
                    if (this.s3 != null) {
                        float f = x;
                        float f2 = this.y3;
                        if (f >= f2) {
                            float f3 = S1;
                            float f4 = this.z3;
                            if (f3 >= f4 && f <= f2 + di7Var.c && f3 <= f4 + di7Var.c(lg2Var)) {
                                ArrayList arrayList3 = this.s3.f;
                                for (int i14 = 0; i14 < arrayList3.size() && ((ci7) arrayList3.get(i14)).r(this.s3.f, lg2Var) <= f3; i14++) {
                                    ci7 ci7Var2 = (ci7) arrayList3.get(i14);
                                    if (ci7Var2.n()) {
                                        i6 = (int) this.s3.e;
                                    } else {
                                        i6 = 0;
                                    }
                                    ArrayList arrayList4 = ci7Var2.y;
                                    int size2 = arrayList4.size();
                                    int i15 = 0;
                                    while (i15 < size2) {
                                        Object obj2 = arrayList4.get(i15);
                                        i15++;
                                        y8b y8bVar3 = (y8b) obj2;
                                        ArrayList arrayList5 = arrayList3;
                                        float f5 = f;
                                        if (y8bVar3.getBounds().contains((int) ((f - this.y3) + i6), (int) ((f3 - this.z3) - ci7Var2.r(this.s3.f, lg2Var)))) {
                                            this.U5 = y8bVar3;
                                            return z3;
                                        }
                                        arrayList3 = arrayList5;
                                        f = f5;
                                    }
                                }
                            }
                        }
                    }
                    if (this.w3 != null) {
                        float f6 = x;
                        float f7 = this.A5;
                        if (f6 >= f7) {
                            float f8 = S1;
                            float f9 = this.B5;
                            if (f8 > f9 && f6 <= f7 + di7Var2.c && f8 <= f9 + di7Var2.c(lg2Var)) {
                                ArrayList arrayList6 = this.w3.f;
                                for (int i16 = 0; i16 < arrayList6.size() && ((ci7) arrayList6.get(i16)).r(this.w3.f, lg2Var) <= f8; i16++) {
                                    ci7 ci7Var3 = (ci7) arrayList6.get(i16);
                                    if (ci7Var3.n()) {
                                        i5 = (int) this.w3.e;
                                    } else {
                                        i5 = 0;
                                    }
                                    ArrayList arrayList7 = ci7Var3.y;
                                    int size3 = arrayList7.size();
                                    int i17 = 0;
                                    while (i17 < size3) {
                                        Object obj3 = arrayList7.get(i17);
                                        i17++;
                                        y8b y8bVar4 = (y8b) obj3;
                                        if (y8bVar4.getBounds().contains((int) ((f6 - this.A5) + i5), (int) ((f8 - this.B5) - ci7Var3.r(this.w3.f, lg2Var)))) {
                                            this.U5 = y8bVar4;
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
                } else if (actionMasked == 1 && this.U5 != null) {
                    playSoundEffect(0);
                    this.uc.rewind();
                    di7 di7Var3 = this.w3;
                    if (di7Var3 != null) {
                        ArrayList arrayList8 = di7Var3.f;
                        int size4 = arrayList8.size();
                        int i18 = 0;
                        while (i18 < size4) {
                            Object obj4 = arrayList8.get(i18);
                            i18++;
                            ci7 ci7Var4 = (ci7) obj4;
                            ArrayList arrayList9 = ci7Var4.y;
                            int size5 = arrayList9.size();
                            int i19 = 0;
                            while (i19 < size5) {
                                Object obj5 = arrayList9.get(i19);
                                i19++;
                                Rect bounds = ((y8b) obj5).getBounds();
                                this.uc.addRect(bounds.left, ci7Var4.r(this.w3.f, lg2Var) + bounds.top, bounds.right, ci7Var4.r(this.w3.f, lg2Var) + bounds.bottom, Path.Direction.CW);
                            }
                        }
                    }
                    di7 di7Var4 = this.s3;
                    if (di7Var4 != null) {
                        ArrayList arrayList10 = di7Var4.f;
                        int size6 = arrayList10.size();
                        int i20 = 0;
                        while (i20 < size6) {
                            Object obj6 = arrayList10.get(i20);
                            i20++;
                            ci7 ci7Var5 = (ci7) obj6;
                            ArrayList arrayList11 = ci7Var5.y;
                            int size7 = arrayList11.size();
                            int i21 = 0;
                            while (i21 < size7) {
                                Object obj7 = arrayList11.get(i21);
                                i21++;
                                Rect bounds2 = ((y8b) obj7).getBounds();
                                this.uc.addRect(bounds2.left, ci7Var5.r(this.s3.f, lg2Var) + bounds2.top, bounds2.right, ci7Var5.r(this.s3.f, lg2Var) + bounds2.bottom, Path.Direction.CW);
                            }
                        }
                    } else {
                        ArrayList arrayList12 = this.W5.C2;
                        if (arrayList12 != null) {
                            int size8 = arrayList12.size();
                            int i22 = 0;
                            while (i22 < size8) {
                                Object obj8 = arrayList12.get(i22);
                                i22++;
                                ci7 ci7Var6 = (ci7) obj8;
                                ArrayList arrayList13 = ci7Var6.y;
                                int size9 = arrayList13.size();
                                int i23 = 0;
                                while (i23 < size9) {
                                    Object obj9 = arrayList13.get(i23);
                                    i23++;
                                    Rect bounds3 = ((y8b) obj9).getBounds();
                                    this.uc.addRect(bounds3.left, ci7Var6.r(this.W5.C2, lg2Var) + bounds3.top, bounds3.right, ci7Var6.r(this.W5.C2, lg2Var) + bounds3.bottom, Path.Direction.CW);
                                }
                            }
                        }
                    }
                    Path path = this.uc;
                    RectF rectF = this.i4;
                    path.computeBounds(rectF, false);
                    float sqrt = (float) Math.sqrt(Math.pow(rectF.height(), 2.0d) + Math.pow(rectF.width(), 2.0d));
                    this.V5 = true;
                    this.U5.q = new mf2(this, (byte) 11);
                    di7 di7Var5 = this.w3;
                    if (di7Var5 != null) {
                        ArrayList arrayList14 = di7Var5.f;
                        int size10 = arrayList14.size();
                        int i24 = 0;
                        while (i24 < size10) {
                            Object obj10 = arrayList14.get(i24);
                            i24++;
                            ci7 ci7Var7 = (ci7) obj10;
                            if (ci7Var7.n()) {
                                i4 = (int) this.w3.e;
                            } else {
                                i4 = 0;
                            }
                            ArrayList arrayList15 = ci7Var7.y;
                            int size11 = arrayList15.size();
                            int i25 = 0;
                            while (i25 < size11) {
                                Object obj11 = arrayList15.get(i25);
                                i25++;
                                ((y8b) obj11).j((x - this.A5) + i4, (S1 - ci7Var7.r(this.w3.f, lg2Var)) - this.B5, sqrt, false);
                                arrayList14 = arrayList14;
                            }
                        }
                    }
                    di7 di7Var6 = this.s3;
                    if (di7Var6 != null) {
                        ArrayList arrayList16 = di7Var6.f;
                        int size12 = arrayList16.size();
                        int i26 = 0;
                        while (i26 < size12) {
                            Object obj12 = arrayList16.get(i26);
                            i26++;
                            ci7 ci7Var8 = (ci7) obj12;
                            if (ci7Var8.n()) {
                                i3 = (int) this.s3.e;
                            } else {
                                i3 = 0;
                            }
                            ArrayList arrayList17 = ci7Var8.y;
                            int size13 = arrayList17.size();
                            int i27 = 0;
                            while (i27 < size13) {
                                Object obj13 = arrayList17.get(i27);
                                i27++;
                                ((y8b) obj13).j((x - this.y3) + i3, (S1 - ci7Var8.r(this.s3.f, lg2Var)) - this.z3, sqrt, false);
                                x = x;
                            }
                        }
                    } else {
                        ArrayList arrayList18 = this.W5.C2;
                        if (arrayList18 != null) {
                            int size14 = arrayList18.size();
                            int i28 = 0;
                            while (i28 < size14) {
                                Object obj14 = arrayList18.get(i28);
                                i28++;
                                ci7 ci7Var9 = (ci7) obj14;
                                if (ci7Var9.n()) {
                                    i2 = (int) this.W5.y2;
                                } else {
                                    i2 = 0;
                                }
                                ArrayList arrayList19 = ci7Var9.y;
                                int size15 = arrayList19.size();
                                int i29 = 0;
                                while (i29 < size15) {
                                    Object obj15 = arrayList19.get(i29);
                                    i29++;
                                    ((y8b) obj15).j((x - this.r0) + i2, (S1 - ci7Var9.r(this.W5.C2, lg2Var)) - this.x0, sqrt, false);
                                }
                            }
                        }
                    }
                    if (getParent() instanceof uo9) {
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        for (int i30 = 0; i30 < viewGroup2.getChildCount(); i30++) {
                            View childAt2 = viewGroup2.getChildAt(i30);
                            if (childAt2 instanceof eg2) {
                                eg2 eg2Var2 = (eg2) childAt2;
                                ArrayList arrayList20 = eg2Var2.sc;
                                if (eg2Var2.getMessageObject() != null && eg2Var2.getMessageObject().R1() == getMessageObject().i1() && !arrayList20.isEmpty()) {
                                    ((y8b) arrayList20.get(0)).q = new ke2(this, eg2Var2, (byte) 7);
                                    int size16 = arrayList20.size();
                                    int i31 = 0;
                                    while (i31 < size16) {
                                        Object obj16 = arrayList20.get(i31);
                                        i31++;
                                        ((y8b) obj16).j(y8bVar.getBounds().centerX(), y8bVar.getBounds().centerY(), sqrt, false);
                                    }
                                }
                            }
                        }
                    }
                    this.U5 = null;
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void c1(Canvas canvas, yf2 yf2Var, int i, boolean z) {
        do6 do6Var;
        do6 do6Var2;
        do6 do6Var3;
        if (!z) {
            if (yf2Var.u && (do6Var3 = yf2Var.t) != null) {
                do6Var3.a();
            }
        } else if (!yf2Var.u && (do6Var = yf2Var.t) != null) {
            do6Var.c = -1L;
            do6Var.b = -1L;
        }
        yf2Var.u = z;
        float[] fArr = yf2Var.v;
        RectF rectF = yf2Var.d;
        if (!z && ((do6Var2 = yf2Var.t) == null || !do6Var2.d())) {
            do6 do6Var4 = yf2Var.t;
            if (do6Var4 != null) {
                do6Var4.b = -1L;
                return;
            }
            return;
        }
        do6 do6Var5 = yf2Var.t;
        if (do6Var5 == null) {
            do6Var5 = new do6();
            yf2Var.t = do6Var5;
            do6Var5.D = true;
            do6Var5.t = 3.5f;
            do6Var5.u = 0.5f;
        }
        do6Var5.h(l8c.q1(0.1f, i), l8c.q1(0.3f, i), l8c.q1(0.3f, i), l8c.q1(1.25f, i));
        Arrays.fill(fArr, cn.M(12.0f));
        RectF rectF2 = cn.P;
        rectF2.set(rectF.left - cn.M(6.0f), rectF.top - cn.M(4.0f), rectF.right + cn.M(6.0f), rectF.bottom + cn.M(4.0f));
        yf2Var.t.f(rectF2);
        yf2Var.t.j(fArr);
        yf2Var.t.x.setStrokeWidth(cn.M(1.0f));
        yf2Var.t.draw(canvas);
        invalidate();
    }

    public final boolean c3() {
        z3a x4 = x4();
        if (x4 != null) {
            long j = this.yc;
            long j2 = 0;
            if (j != 0) {
                bpd bpdVar = x4.j0;
                if (bpdVar != null) {
                    j2 = bpdVar.t;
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

    public final boolean c4() {
        xf2 xf2Var;
        if (getCurrentMessagesGroup() == null && (xf2Var = this.rb) != null && xf2Var.h2() != null && this.rb.h2().y(this.W5)) {
            return true;
        }
        return false;
    }

    @Override
    public final void computeScroll() {
        super.computeScroll();
        sm1 sm1Var = this.s;
        if (sm1Var != null) {
            sm1Var.b();
        }
    }

    @Override
    public final void d(RectF rectF) {
        RectF rectF2 = this.ne;
        if (rectF2 != null) {
            rectF.set(rectF2);
        } else {
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        }
    }

    public final boolean d0(MotionEvent motionEvent) {
        int[] spokenWords = getSpokenWords();
        if (spokenWords != null && this.s3 != null && !this.Vd && !this.q1 && !c4()) {
            float x = motionEvent.getX();
            float S1 = S1(motionEvent);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        this.Ec = -1;
                        return false;
                    }
                    if (this.Ec >= 0) {
                        float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                        if (Math.abs(x - this.Fc) > scaledTouchSlop || Math.abs(S1 - this.Gc) > scaledTouchSlop) {
                            this.Ec = -1;
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                int i = this.Ec;
                if (i >= 0) {
                    this.Ec = -1;
                    if (L1(spokenWords, x, S1) == i) {
                        playSoundEffect(0);
                        fi7 fi7Var = this.W5;
                        if (fi7Var != null) {
                            long j = spokenWords[i + 2];
                            MediaController x2 = MediaController.x();
                            if (x2.H(fi7Var)) {
                                x2.g0(fi7Var, j);
                            } else if (this.U3 == 0) {
                                long j2 = fi7Var.f0;
                                if (j2 <= 0) {
                                    j2 = (long) (fi7Var.P0() * 1000.0d);
                                }
                                if (j2 > 0) {
                                    fi7Var.c0 = Utilities.l(((float) j) / ((float) j2));
                                }
                                E0(false);
                            }
                            invalidate();
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            }
            int L1 = L1(spokenWords, x, S1);
            this.Ec = L1;
            this.Fc = x;
            this.Gc = S1;
            if (L1 < 0) {
                return false;
            }
            return true;
        }
        this.Ec = -1;
        return false;
    }

    public final void d1(android.graphics.Canvas r52, boolean r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.d1(android.graphics.Canvas, boolean):void");
    }

    public Paint d2(float f, int i) {
        return this.Q.b(f, i);
    }

    public final void d3(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        p6a p6aVar = this.ea;
        if (p6aVar == null) {
            return;
        }
        p6aVar.f(getRoundVideoTimeline(), Math.max(0, i));
        p6a p6aVar2 = this.ea;
        sf2 sf2Var = this.X0;
        p6aVar2.a(canvas, bitmap, bitmapShader, sf2Var.O0, sf2Var.P0, sf2Var.Q0, f, i2, i3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fi7 fi7Var;
        if (i == j38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == j38.n1) {
            setSpoilersSuppressed(true);
        } else if (i == j38.G0) {
            TLRPC.User user = this.Ia;
            if (user != null && user.id == ((Long) objArr[0]).longValue()) {
                setAvatar(this.W5);
            }
        } else if (i == j38.r4) {
            invalidate();
        } else if (i == j38.Z2 && (fi7Var = this.W5) != null) {
            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaGiveaway) || (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults)) {
                L3(fi7Var, this.N, this.I, this.H, this.J);
            }
        }
    }

    @Override
    public final void e(Canvas canvas, float f) {
        if (this.ne == null) {
            draw(canvas);
            return;
        }
        canvas.save();
        this.oe.rewind();
        this.oe.addRoundRect(this.ne, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
        canvas.clipPath(this.oe);
        if (M0()) {
            canvas.save();
            canvas.translate(0.0f, getPaddingTop());
            N0(canvas, true, false);
            canvas.restore();
        }
        draw(canvas);
        canvas.restore();
    }

    public final void e0() {
        byte b;
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            TLRPC.MessageMedia r1 = fi7.r1(fi7Var.k);
            if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null && !this.U) {
                Drawable s = this.X0.s();
                if (s instanceof uj9) {
                    uj9 uj9Var = (uj9) s;
                    if ((uj9Var.o0 != null || uj9Var.a1) && !this.U && (b = uj9Var.N) != 1 && b == 2) {
                        if (!uj9Var.Z0) {
                            float p = uj9Var.p();
                            if (uj9Var.W0 != null) {
                                p = uj9Var.e0 / uj9Var.c1;
                            }
                            if (p <= 0.95f) {
                                return;
                            }
                        }
                        this.U = true;
                        xf2 xf2Var = this.rb;
                        if (xf2Var != null) {
                            xf2Var.h1(this, false);
                        }
                    }
                }
            }
        }
    }

    public final void e1(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.e1(android.graphics.Canvas):void");
    }

    public final int e2(int i) {
        return l8c.u0(i, this.pc);
    }

    public final void e3(int i, int i2) {
        xh7 xh7Var = this.O;
        float f = xh7Var.p;
        float f2 = xh7Var.r;
        this.xe = f - f2;
        this.ye = f2;
        this.ze = (int) xh7Var.q;
        this.Ae = (int) ((i * xh7Var.s) / (i2 / 1000.0f));
    }

    @Override
    public final boolean f() {
        ai7 ai7Var = this.N;
        if (ai7Var != null && ai7Var.i) {
            xh7 xh7Var = this.O;
            if (xh7Var != null && (xh7Var.l & 4) != 0) {
                return this.H;
            }
            return true;
        }
        return this.H;
    }

    public final boolean f0(MotionEvent motionEvent) {
        if (!this.A8 || this.E8 == null || this.gb == null || this.rb == null) {
            return false;
        }
        float x = motionEvent.getX();
        float S1 = S1(motionEvent);
        int action = motionEvent.getAction();
        RectF rectF = this.mb;
        if (action == 0) {
            if (rectF.contains(x, S1)) {
                this.gb.c(true);
                l4a l4aVar = this.D8;
                if (l4aVar != null) {
                    l4aVar.setHotspot(x, S1);
                    this.D8.setState(new int[]{16842919, 16842910});
                }
            }
        } else if (motionEvent.getAction() == 2) {
            if (this.gb.i && !rectF.contains(x, S1)) {
                this.gb.c(false);
                l4a l4aVar2 = this.D8;
                if (l4aVar2 != null) {
                    l4aVar2.setState(new int[0]);
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.gb.i) {
                this.rb.E(this);
            }
            this.gb.c(false);
            l4a l4aVar3 = this.D8;
            if (l4aVar3 != null) {
                l4aVar3.setState(new int[0]);
            }
        } else if (motionEvent.getAction() == 3) {
            this.gb.c(false);
            l4a l4aVar4 = this.D8;
            if (l4aVar4 != null) {
                l4aVar4.setState(new int[0]);
            }
        }
        return this.gb.i;
    }

    public final void f1(Canvas canvas, float f) {
        if (!this.W5.C4() && !this.W5.S4() && !this.U1 && !this.W1 && !this.X1) {
            return;
        }
        I1().a(canvas, f);
    }

    public final Drawable f2(String str) {
        Drawable drawable;
        h8c h8cVar = this.pc;
        if (h8cVar != null) {
            drawable = h8cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return l8c.R0(str);
    }

    public final int f3(int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.f3(int):int");
    }

    public final void f4(int i, boolean z) {
        if (i >= 0) {
            ArrayList arrayList = this.W4;
            if (i < arrayList.size()) {
                cg2 cg2Var = (cg2) arrayList.get(i);
                if (this.rb.G0(this, cg2Var.t, !cg2Var.i)) {
                    if (z) {
                        try {
                            performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                    }
                    long E0 = fi7.E0(this.W5.k);
                    int i2 = this.g6;
                    long M = hh2.M(pq7.v1(i2).N0(Long.valueOf(E0)), pq7.v1(i2).O0(E0), true);
                    TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) fi7.q1(this.W5);
                    int i3 = this.g6;
                    fi7.n6(i3, M, tL_messageMediaToDo, cg2Var.t.id, !cg2Var.i, ConnectionsManager.getInstance(i3).getCurrentTime());
                    if (!cg2Var.i) {
                        TLObject e2 = pq7.v1(i2).e2(M);
                        cg2Var.y.k(e2);
                        cg2Var.z.T(e2, cg2Var.y, null);
                        cg2Var.q = new z4c(km3.l(e2), 12.0f, null);
                    }
                    this.n7[i].f(-1, !cg2Var.i, true);
                    if (this.E3 != null) {
                        if (!this.W5.a4() && fi7.E0(this.W5.k) >= 0 && !tL_messageMediaToDo.todo.others_can_complete) {
                            this.E3.t(xo6.K("TodoCompletedBy", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(fi7.C0(tL_messageMediaToDo)), km3.k(hwc.w0, this.W5.d1())), true, true);
                        } else {
                            this.E3.t(xo6.K("TodoCompleted", tL_messageMediaToDo.todo.list.size(), ',', Integer.valueOf(fi7.C0(tL_messageMediaToDo))), true, true);
                        }
                    }
                    cg2Var.i = !cg2Var.i;
                    invalidate();
                    return;
                }
                this.f5 = false;
            }
        }
    }

    public final boolean g0(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.g0(android.view.MotionEvent):boolean");
    }

    public final void g1(float r45, float r46, android.graphics.Canvas r47, java.util.ArrayList r48, float r49, boolean r50, float r51, boolean r52, boolean r53, boolean r54, boolean r55) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.g1(float, float, android.graphics.Canvas, java.util.ArrayList, float, boolean, float, boolean, boolean, boolean, boolean):void");
    }

    public final Paint g2(String str) {
        Paint paint;
        h8c h8cVar = this.pc;
        if (h8cVar != null) {
            paint = h8cVar.c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return l8c.W0(str);
    }

    public final void g3(boolean z) {
        int currentBackgroundLeft;
        float f;
        int M;
        int extraTextX;
        int i;
        float f2;
        int M2;
        int currentBackgroundLeft2;
        boolean a4 = this.W5.a4();
        int i2 = 0;
        lg2 lg2Var = this.Hb;
        if (a4) {
            if (z) {
                currentBackgroundLeft2 = (int) (this.V6 + lg2Var.h0);
            } else {
                currentBackgroundLeft2 = getCurrentBackgroundLeft();
            }
            extraTextX = getExtraTextX() + cn.M(11.0f) + currentBackgroundLeft2;
            this.r0 = extraTextX;
        } else {
            if (z) {
                currentBackgroundLeft = (int) (this.V6 + lg2Var.h0);
            } else {
                currentBackgroundLeft = getCurrentBackgroundLeft();
            }
            if (this.W5.D == 19) {
                M = 0;
            } else {
                if (!this.I6 && this.M) {
                    f = 11.0f;
                } else {
                    f = 17.0f;
                }
                M = cn.M(f);
            }
            extraTextX = currentBackgroundLeft + M + getExtraTextX();
            this.r0 = extraTextX;
        }
        float f3 = 4.0f;
        if (this.W1) {
            this.r0 = cn.M(11.0f) + extraTextX;
            int M3 = cn.M(14.0f) + this.tb;
            this.x0 = M3;
            StaticLayout staticLayout = this.j2;
            if (staticLayout != null) {
                this.x0 = staticLayout.getLineBottom(staticLayout.getLineCount() - 1) + M3;
            }
        } else if (this.X1) {
            int M4 = cn.M(14.0f) + this.tb;
            this.x0 = M4;
            StaticLayout staticLayout2 = this.j2;
            if (staticLayout2 != null) {
                this.x0 = staticLayout2.getLineBottom(staticLayout2.getLineCount() - 1) + M4;
            }
        } else if (this.W5.D == 19) {
            this.x0 = cn.M(6.0f) + this.tb;
            if (!this.W5.Z3()) {
                this.r0 = getCurrentBackgroundLeft();
            } else {
                this.r0 -= cn.M(4.0f);
            }
        } else {
            int M5 = cn.M(8.0f) + this.tb;
            this.x0 = M5;
            fi7 fi7Var = this.W5;
            float f4 = 2.0f;
            if (fi7Var.D == 36) {
                if (this.z1 && this.s3 != null && b3()) {
                    this.x0 = dg9.w(7.0f, this.s3.b(), this.x0);
                } else {
                    t2a t2aVar = this.W5.z2;
                    if (t2aVar != null && t2aVar.X()) {
                        int i3 = this.x0;
                        if (this.tb <= 0) {
                            f4 = -3.0f;
                        }
                        this.x0 = cn.M(f4) + i3;
                    }
                }
            } else {
                if (fi7Var.F2 && (i = yxa.U0) > 10) {
                    if (i < 15) {
                        f4 = 1.0f;
                    }
                    M5 += cn.M(f4);
                    this.x0 = M5;
                }
                if (this.W5.F2 && this.tb > 0) {
                    this.x0 = cn.M(5.0f) + M5;
                }
            }
        }
        if (this.W5.C4()) {
            this.t0 = cn.M(14.0f) + this.x0;
        } else {
            boolean z2 = this.y1;
            int i4 = this.x0;
            if (z2) {
                this.t0 = cn.M(10.0f) + i4;
                this.x0 = dg9.w(13.0f, this.Z1, this.x0);
                if (this.x2 && !this.X1 && !this.W5.H3()) {
                    this.x0 = cn.M(44.0f) + this.x0;
                }
            } else {
                this.t0 = cn.M(10.0f) + this.W5.k6(lg2Var) + i4;
            }
        }
        if (this.y1) {
            M2 = cn.M(10.0f) + this.W5.k6(lg2Var) + this.x0;
        } else {
            int i5 = this.t0 + this.Z1;
            if (this.x2) {
                f2 = 46.0f;
            } else {
                f2 = 0.0f;
            }
            int M6 = cn.M(f2) + i5;
            if (this.Z1 <= 0) {
                f3 = -8.0f;
            }
            M2 = cn.M(f3) + M6;
        }
        this.u0 = M2;
        this.s0 = this.r0;
        if (this.W5.y2 != 0.0f && this.Y7 != null) {
            int M7 = this.j7 - cn.M(31.0f);
            fi7 fi7Var2 = this.W5;
            int i6 = M7 - fi7Var2.w2;
            if (!this.k7) {
                int i7 = this.V9;
                if (fi7Var2.a4()) {
                    i2 = 20;
                }
                i6 = j19.C(i2 + 4, i7, i6);
            }
            if (i6 > 0) {
                this.r0 = (i6 - getExtraTimeX()) + this.r0;
            }
        }
    }

    public final void g4() {
        fi7 fi7Var;
        int i;
        boolean z;
        t2a t2aVar;
        ArrayList arrayList;
        if (this.id && (fi7Var = this.W5) != null) {
            boolean z2 = false;
            if (fi7Var.Y1) {
                i = rn.f();
            } else {
                i = 0;
            }
            di7 di7Var = this.s3;
            if (di7Var != null && (arrayList = di7Var.f) != null) {
                this.Za = co.update(i, (View) this, false, this.Za, (ArrayList<ci7>) arrayList);
            } else {
                xf2 xf2Var = this.rb;
                if (xf2Var != null && xf2Var.f()) {
                    z = false;
                } else {
                    z = true;
                }
                this.Za = co.update(i, this, z, this.Za, this.W5.C2);
            }
            fi7 fi7Var2 = this.W5;
            if (fi7Var2.D == 36 && (t2aVar = fi7Var2.z2) != null) {
                xf2 xf2Var2 = this.rb;
                if (xf2Var2 == null || !xf2Var2.f()) {
                    z2 = true;
                }
                t2aVar.v = z2;
                this.W5.z2.a0(i);
            }
        }
    }

    @Override
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return new jf2(this);
    }

    public int getAdditionalPaddingHeight() {
        return this.pd;
    }

    public CharSequence getAdminAccessibilityText() {
        StaticLayout staticLayout = this.u9;
        if (staticLayout == null || TextUtils.isEmpty(staticLayout.getText())) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.u9.getText());
        lp0[] lp0VarArr = (lp0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), lp0.class);
        for (int length = lp0VarArr.length - 1; length >= 0; length--) {
            int spanStart = spannableStringBuilder.getSpanStart(lp0VarArr[length]);
            int spanEnd = spannableStringBuilder.getSpanEnd(lp0VarArr[length]);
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
        if (this.Fb) {
            return this.Gb;
        }
        return super.getAlpha();
    }

    public defpackage.co[] getAnimatedEmojiSpans() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.getAnimatedEmojiSpans():co[]");
    }

    public float getAnimationOffsetX() {
        return this.le;
    }

    public ImageReceiver getAvatarImage() {
        if (this.M6) {
            return this.I7;
        }
        return null;
    }

    public xg7 getBackgroundDrawable() {
        return this.sb;
    }

    public int getBackgroundDrawableBottom() {
        int i;
        xh7 xh7Var = this.O;
        int i2 = 0;
        if (xh7Var != null) {
            int i3 = 4;
            if ((xh7Var.l & 4) == 0) {
                i = cn.M(3.0f);
            } else {
                i = 0;
            }
            if ((this.O.l & 8) == 0) {
                fi7 fi7Var = this.W5;
                if (fi7Var != null && fi7Var.a4()) {
                    i3 = 3;
                }
                i += cn.M(i3);
            }
        } else {
            i = 0;
        }
        boolean z = this.M;
        if (!z || !this.L) {
            if (z) {
                i2 = cn.M(1.0f);
            } else {
                i2 = cn.M(2.0f);
            }
        }
        int backgroundDrawableTop = ((getBackgroundDrawableTop() + this.m7) - i2) + i;
        if (!this.I6) {
            if (this.L) {
                backgroundDrawableTop += cn.M(1.0f);
            }
            if (this.M) {
                return cn.M(1.0f) + backgroundDrawableTop;
            }
        }
        return backgroundDrawableTop;
    }

    public int getBackgroundDrawableLeft() {
        int compactInShift;
        int i;
        fi7 messageObject = getMessageObject();
        int i2 = 0;
        float f = 9.0f;
        if (messageObject != null && messageObject.a4()) {
            boolean z = this.Xb;
            int i3 = this.l7 - this.j7;
            if (z) {
                return i3 - ((int) ((1.0f - getVideoTranscriptionProgress()) * cn.M(9.0f)));
            }
            if (this.I6) {
                i2 = cn.M(9.0f);
            }
            return i3 - i2;
        }
        float f2 = 71.0f;
        if (this.Xb) {
            if (!Y2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || fi7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2 + 3;
            }
            compactInShift = cn.M(f2) + ((int) ((1.0f - getVideoTranscriptionProgress()) * cn.M(6.0f)));
        } else {
            if (!Y2()) {
                if ((this.l6 || ((messageObject != null && (messageObject.k2 || messageObject.m2 || messageObject.k.guestchat_via_from != null)) || fi7.E0(messageObject.k) == 489000)) && this.M6) {
                    i2 = 48;
                }
                f2 = i2;
            }
            int M = cn.M(f2);
            if (!this.I6) {
                f = 3.0f;
            }
            compactInShift = getCompactInShift() + cn.M(f) + M;
        }
        ai7 ai7Var = this.N;
        if (ai7Var != null && !ai7Var.i && (i = this.O.j) != 0) {
            compactInShift += (int) Math.ceil((i / 1000.0f) * getGroupPhotosWidth());
        }
        if (this.Xb) {
            if (this.M) {
                return compactInShift + ((int) ((1.0f - getVideoTranscriptionProgress()) * cn.M(6.0f)));
            }
        } else if (!this.I6 && this.M) {
            return cn.M(6.0f) + compactInShift;
        }
        return compactInShift;
    }

    public int getBackgroundDrawableRight() {
        int M;
        int i;
        int backgroundDrawableLeft;
        fi7 fi7Var;
        fi7 fi7Var2;
        int i2 = this.j7;
        if (this.Xb) {
            i = i2 - ((int) (getVideoTranscriptionProgress() * cn.M(3.0f)));
            if (this.M && (fi7Var2 = this.W5) != null && fi7Var2.a4()) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * cn.M(6.0f)));
            }
            if (this.M && ((fi7Var = this.W5) == null || !fi7Var.a4())) {
                i = (int) (i - ((1.0f - getVideoTranscriptionProgress()) * cn.M(6.0f)));
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        } else {
            if (this.I6) {
                M = 0;
            } else {
                M = cn.M(3.0f);
            }
            i = i2 - M;
            if (!this.I6 && this.M) {
                i -= cn.M(6.0f);
            }
            backgroundDrawableLeft = getBackgroundDrawableLeft();
        }
        return backgroundDrawableLeft + i;
    }

    public int getBackgroundDrawableTop() {
        int i;
        xh7 xh7Var = this.O;
        int i2 = 0;
        if (xh7Var != null && (xh7Var.l & 4) == 0) {
            i = 0 - cn.M(3.0f);
        } else {
            i = 0;
        }
        if (!this.L) {
            i2 = cn.M(1.0f);
        }
        int i3 = i + i2;
        if (!this.I6 && this.L) {
            return i3 - cn.M(1.0f);
        }
        return i3;
    }

    public int getBackgroundHeight() {
        return this.Bb;
    }

    public ImageReceiver getBlurredPhotoImage() {
        return this.Y0;
    }

    public int getBottomActionPadding() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.E1) {
            return cn.Y1(lg2Var.N1, lg2Var.D1, this.h0);
        }
        return this.h0;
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
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.a4()) {
            z = true;
        } else {
            z = false;
        }
        if (n3()) {
            if (this.O != null) {
                f2 = 73.0f;
            } else {
                fi7 fi7Var2 = this.W5;
                if (fi7Var2 != null && fi7Var2.k2) {
                    i3 = 42;
                } else {
                    i3 = 63;
                }
                f2 = i3;
            }
            i = cn.M(f2);
        } else {
            i = 0;
        }
        if (z && (R(this.W5) || this.O4)) {
            i2 = cn.M(48.0f);
        } else {
            i2 = 0;
        }
        int backgroundDrawableLeft = (getBackgroundDrawableLeft() - i) - i2;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            fi7 fi7Var3 = this.W5;
            if (fi7Var3 != null && fi7Var3.a4()) {
                M = (getMeasuredWidth() - widthForButtons) - cn.M(10.0f);
            } else {
                int i4 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i4 + cn.M(f);
            }
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                i5 = Math.max(i5, ((int) (((vr0) arrayList.get(i6)).c * widthForButtons)) + M);
            }
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, i5);
        }
        if (this.W != null) {
            backgroundDrawableLeft = Math.min(backgroundDrawableLeft, ((int) ((getParentWidth() - this.W.j()) - cn.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            backgroundDrawableLeft = Math.min(this.i7 - ((int) getCompactSideMenuShift()), backgroundDrawableLeft);
        }
        return Math.max(0, backgroundDrawableLeft);
    }

    @Override
    public int getBoundsRight() {
        int i;
        float f;
        int M;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && !fi7Var.a4() && (R(this.W5) || this.O4)) {
            i = cn.M(48.0f);
        } else {
            i = 0;
        }
        int backgroundDrawableRight = getBackgroundDrawableRight() + i;
        ArrayList arrayList = this.O5;
        if (arrayList != null) {
            int widthForButtons = getWidthForButtons();
            fi7 fi7Var2 = this.W5;
            if (fi7Var2 != null && fi7Var2.a4()) {
                M = (getMeasuredWidth() - getWidthForButtons()) - cn.M(10.0f);
            } else {
                int i2 = this.V6;
                if (!this.I6 && !this.M) {
                    f = 7.0f;
                } else {
                    f = 1.0f;
                }
                M = i2 + cn.M(f);
            }
            int i3 = 0;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                vr0 vr0Var = (vr0) arrayList.get(i4);
                float f2 = widthForButtons;
                i3 = Math.max(i3, ((int) (vr0Var.c * f2)) + M + ((int) (vr0Var.e * f2)));
            }
            backgroundDrawableRight = Math.max(backgroundDrawableRight, i3);
        }
        if (this.W != null) {
            backgroundDrawableRight = Math.max(backgroundDrawableRight, ((int) ((this.W.j() + getParentWidth()) + cn.M(18.0f))) / 2);
        }
        if (this.i0 != null) {
            return Math.max(backgroundDrawableRight, getWidth());
        }
        return backgroundDrawableRight;
    }

    public di7 getCaptionLayout() {
        return this.s3;
    }

    public float getCaptionX() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.x0) {
            if (lg2Var.D0) {
                this.y3 += lg2Var.h0;
            } else if (lg2Var.t0) {
                float f = this.y3;
                float f2 = lg2Var.N1;
                this.y3 = rl4.z(1.0f, f2, lg2Var.r0, f * f2);
            } else if (!fi7.d5(this.W5.k) || !TextUtils.isEmpty(this.W5.z)) {
                this.y3 += lg2Var.h0;
            }
        }
        return this.y3;
    }

    public float getCaptionY() {
        float f = this.z3;
        lg2 lg2Var = this.Hb;
        if (lg2Var.x0) {
            if (lg2Var.D0) {
                return f - getTranslationY();
            }
            if (lg2Var.t0) {
                float f2 = lg2Var.N1;
                return rl4.z(1.0f, f2, lg2Var.s0, f * f2);
            }
        }
        return f;
    }

    @Override
    public float getCheckBoxTranslation() {
        return this.u1;
    }

    public int getChecksX() {
        float f;
        int i = this.l7;
        if (yxa.U0 >= 10) {
            f = 27.3f;
        } else {
            f = 25.3f;
        }
        return i - cn.M(f);
    }

    public int getChecksY() {
        int intrinsicHeight;
        boolean d6 = this.W5.d6();
        float f = this.T9;
        if (d6) {
            intrinsicHeight = f2("drawableMsgStickerCheck").getIntrinsicHeight();
        } else {
            intrinsicHeight = l8c.z3.getIntrinsicHeight();
        }
        return (int) (f - intrinsicHeight);
    }

    public int getCompactAvatarColumnDp() {
        if (m2()) {
            return 52;
        }
        return 0;
    }

    public int getCompactAvatarColumnWidth() {
        if (m2()) {
            return cn.M(52.0f);
        }
        return 0;
    }

    public int getCompactContentWidth() {
        int parentWidth;
        if (cn.S1()) {
            parentWidth = cn.S0();
        } else {
            parentWidth = getParentWidth();
        }
        return (((parentWidth - cn.M(24.0f)) - getCompactSideMenuWidth()) - getCompactAvatarColumnWidth()) - (getCompactWideInset() << 1);
    }

    public float getCompactForwardHintTop() {
        float f;
        yf2 yf2Var;
        if (this.Rc && (yf2Var = this.Oc) != null) {
            f = yf2Var.d.top;
        } else if (this.we && m2() && D2() && this.p9 != null) {
            f = this.ve.top;
        } else {
            return Float.NaN;
        }
        return f + this.c0 + this.j0 + this.l0;
    }

    public int getCompactLeft() {
        return getCompactAvatarColumnWidth() + cn.M(12.0f) + getCompactWideInset();
    }

    public int getCompactMessageSpacing() {
        xh7 xh7Var;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (this.W5 == null || !C2() || ((xh7Var = this.O) != null && (xh7Var.l & 4) == 0)) {
            return 0;
        }
        if (!this.W5.a4() && !this.se) {
            i = cn.M(-1.0f);
        } else {
            i = 0;
        }
        if (B2() && this.W5.a3() && !this.te) {
            i2 = cn.M(8.0f);
        } else {
            i2 = 0;
        }
        if (B2() && !this.H && !this.se) {
            i3 = cn.M(5.33f);
        } else {
            i3 = 0;
        }
        int i5 = i + i3;
        if (this.ue) {
            i2 /= 2;
        }
        int i6 = i5 + i2;
        if (this.W5.Z2()) {
            i4 = cn.M(4.0f);
        }
        return i6 + i4;
    }

    public int getCompactRight() {
        return ((getMeasuredWidth() - cn.M(12.0f)) - getCompactSideMenuWidth()) - getCompactWideInset();
    }

    public int getCurrentBackgroundLeft() {
        fh7 fh7Var = this.T6;
        if (fh7Var == null) {
            return 0;
        }
        int i = fh7Var.getBounds().left;
        if (!this.W5.a4() && this.Hb.A0 != 1.0f) {
            boolean z = this.Xb;
            if ((z || !this.I6) && !this.M) {
                if (z) {
                    return (int) (i - (getVideoTranscriptionProgress() * cn.M(6.0f)));
                }
                return i - cn.M(6.0f);
            }
            return i;
        }
        return i;
    }

    public int getCurrentBackgroundRight() {
        boolean z;
        fh7 fh7Var = this.T6;
        if (fh7Var == null) {
            return getWidth();
        }
        int i = fh7Var.getBounds().right;
        if (this.W5.a4() && this.Hb.A0 != 1.0f && (((z = this.Xb) || !this.I6) && !this.M)) {
            if (z) {
                return (int) ((getVideoTranscriptionProgress() * cn.M(6.0f)) + i);
            }
            return cn.M(6.0f) + i;
        }
        return i;
    }

    public TLRPC.Chat getCurrentChat() {
        return this.Ja;
    }

    public ai7 getCurrentMessagesGroup() {
        return this.N;
    }

    public xh7 getCurrentPosition() {
        return this.O;
    }

    public TLRPC.User getCurrentUser() {
        return this.Ia;
    }

    public xf2 getDelegate() {
        return this.rb;
    }

    @Override
    public float getDeltaBottom() {
        return this.Hb.j0;
    }

    public float getDeltaLeft() {
        return this.Hb.h0;
    }

    public float getDeltaRight() {
        return this.Hb.i0;
    }

    public float getDeltaTop() {
        return this.Hb.k0;
    }

    public float getDescriptionLayoutX() {
        int M;
        int extraTextX;
        float f;
        float M2;
        int i;
        int M3;
        int i2;
        boolean z = this.W1;
        float f2 = 0.0f;
        lg2 lg2Var = this.Hb;
        if (z) {
            Typeface typeface = cn.a;
            M2 = this.s0 - cn.M(10.0f);
        } else {
            if (this.X1) {
                Typeface typeface2 = cn.a;
                i = this.s0;
                M3 = cn.M(1.0f);
            } else if (this.W5.C4()) {
                Typeface typeface3 = cn.a;
                i = this.s0;
                M3 = cn.M(1.0f);
            } else {
                float f3 = 12.0f;
                if (this.W5.a4()) {
                    f = getExtraTextX() + cn.M(12.0f) + this.V6;
                    if (this.W5.D == 19) {
                        f -= Math.max(0.0f, ((Math.max(this.f8, this.h8) + f) + cn.M(14.0f)) - cn.q.x);
                    }
                } else {
                    boolean z2 = this.I6;
                    int i3 = this.V6;
                    if (z2) {
                        M = cn.M(12.0f) + i3;
                        extraTextX = getExtraTextX();
                    } else {
                        if (!this.M) {
                            f3 = 18.0f;
                        }
                        M = cn.M(f3) + i3;
                        extraTextX = getExtraTextX();
                    }
                    f = extraTextX + M;
                }
                M2 = (f + lg2Var.h0) - cn.M(1.33f);
            }
            M2 = M3 + i;
        }
        float backgroundDrawableRight = getBackgroundDrawableRight();
        if (lg2Var != null) {
            f2 = lg2Var.i0;
        }
        float f4 = backgroundDrawableRight + f2;
        int i4 = 0;
        if (this.W5.a4() && !this.I6 && !this.M) {
            i2 = 6;
        } else {
            i2 = 0;
        }
        int M4 = (int) (((f4 - cn.M(10 + i2)) - getExtraTextX()) - M2);
        float M5 = M2 + cn.M(10.0f);
        if (Math.abs(this.f2) > 1) {
            i4 = ((M4 - cn.M(20.0f)) - this.e2) - this.f2;
        }
        return M5 + i4;
    }

    public float getDescriptionLayoutY() {
        float f;
        float f2 = this.b2;
        lg2 lg2Var = this.Hb;
        if (!lg2Var.u2) {
            f = (-lg2Var.k0) + lg2Var.j0;
        } else {
            f = 0.0f;
        }
        return f2 + f;
    }

    public StaticLayout getDescriptionlayout() {
        return this.s2;
    }

    public TLRPC.TL_availableEffect getEffect() {
        fi7 fi7Var;
        xh7 xh7Var = this.O;
        if ((xh7Var == null || xh7Var.h) && (fi7Var = this.W5) != null) {
            return fi7Var.Q0();
        }
        return null;
    }

    public di7 getExplanationLayout() {
        return this.w3;
    }

    public float getExplanationX() {
        return this.A5;
    }

    public float getExplanationY() {
        return this.B5;
    }

    public int getExtraInsetHeight() {
        int i;
        int i2 = this.C3;
        boolean o2 = o2();
        qm9 qm9Var = this.R;
        if (o2) {
            if (qm9Var.p) {
                i = 18;
            } else {
                i = 0;
            }
            i2 += cn.M(i + 2) + this.v0.r;
        }
        if (this.F7) {
            i2 += getCommentButtonHeight();
        }
        if (!qm9Var.p) {
            this.W5.getClass();
            return i2 + qm9Var.n;
        }
        return i2;
    }

    public int getExtraTextX() {
        int i = yxa.U0;
        if (i >= 15) {
            return cn.M(2.0f);
        }
        if (i >= 11) {
            return cn.M(1.0f);
        }
        return 0;
    }

    public int getExtraTimeX() {
        int i;
        if (!B2()) {
            if (!this.W5.a4() && ((!this.I6 || this.s3 != null) && (i = yxa.U0) > 11)) {
                return cn.M((i - 11) / 1.5f);
            }
            if (!this.W5.a4() && this.Yb && this.M6 && this.W5.D == 5) {
                return (int) ((cn.f3(this.f7, C2()) - cn.u) * 0.7f);
            }
            return 0;
        }
        return 0;
    }

    public StaticLayout getFactCheckLayout() {
        gg2 gg2Var = this.v0;
        if (gg2Var != null) {
            return gg2Var.g;
        }
        return null;
    }

    public String getFilename() {
        byte b;
        byte b2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            int i = fi7Var.D;
            if (i == 1) {
                TLRPC.PhotoSize photoSize = this.k4;
                if (photoSize != null) {
                    return ok4.t(null, photoSize);
                }
            } else if (i != 8 && (b2 = this.P1) != 7 && b2 != 4 && b2 != 8 && i != 9 && b2 != 3 && b2 != 5) {
                if (b2 != 0) {
                    return ok4.t(null, this.Q1);
                }
                TLRPC.PhotoSize photoSize2 = this.k4;
                if (photoSize2 != null) {
                    return ok4.t(null, photoSize2);
                }
            } else if (!fi7Var.E0) {
                if (fi7Var.y0 && !TextUtils.isEmpty(fi7Var.k.attachPath)) {
                    return this.W5.k.attachPath;
                }
                if (!this.W5.y4() || (b = this.P1) == 3 || b == 5) {
                    return this.W5.W0();
                }
            }
        }
        return null;
    }

    public int getForwardNameCenterX() {
        yf2 yf2Var;
        if (this.Rc && (yf2Var = this.Oc) != null) {
            return (int) yf2Var.q;
        }
        if (this.we && m2() && D2() && this.p9 != null) {
            return (int) this.ve.centerX();
        }
        TLRPC.User user = this.Ia;
        if (user != null && user.id == 0) {
            return (int) this.I7.q();
        }
        return (int) (this.O9 + this.M1);
    }

    public float getHighlightAlpha() {
        return U1(false);
    }

    public int getIconForCurrentState() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.getIconForCurrentState():int");
    }

    public float getLastTouchX() {
        return this.k1;
    }

    public float getLastTouchY() {
        return this.l1;
    }

    public int getLayoutHeight() {
        return this.m7;
    }

    public int getMaxNameWidth() {
        int min;
        int M;
        int i;
        int M2;
        fi7 fi7Var;
        fi7 fi7Var2;
        int i2;
        float f;
        int parentWidth;
        int compactAvatarColumnDp;
        xh7 xh7Var;
        if (B2() && this.N == null) {
            return getCompactContentWidth();
        }
        byte b = this.P1;
        if (b != 6 && b != 8 && (i2 = (fi7Var2 = this.W5).D) != 5) {
            ai7 ai7Var = this.N;
            int i3 = 0;
            if (ai7Var != null && !ai7Var.i) {
                if (cn.S1()) {
                    parentWidth = cn.S0();
                } else {
                    parentWidth = getParentWidth();
                }
                int i4 = 0;
                while (i3 < this.N.e.size()) {
                    if (((xh7) this.N.e.get(i3)).c != 0) {
                        break;
                    }
                    i4 = (int) (Math.ceil(((xh7Var.e + xh7Var.j) / 1000.0f) * parentWidth) + i4);
                    i3++;
                }
                if (this.f7) {
                    compactAvatarColumnDp = 71;
                } else if (n3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                return i4 - cn.M(compactAvatarColumnDp + 31);
            } else if (i2 == 19) {
                int i5 = fi7Var2.w2;
                int M3 = cn.q.x - cn.M(52.0f);
                if (this.M6) {
                    i3 = cn.M(48.0f);
                }
                return Math.max(i5, (int) ((M3 - i3) * 0.5f));
            } else {
                int i6 = this.j7;
                if (fi7Var2.o2 && fi7Var2.a4() && R(this.W5)) {
                    i6 -= cn.M(25.0f);
                }
                if (this.I6) {
                    f = 22.0f;
                } else {
                    f = 31.0f;
                }
                return i6 - cn.M(f);
            }
        }
        float f2 = 42.0f;
        if (cn.S1()) {
            min = cn.S0();
            if (this.f7) {
                f2 = 71.0f;
            } else if (!n3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = cn.M(f2);
        } else {
            min = Math.min(getParentWidth(), cn.q.y);
            if (this.f7) {
                f2 = 71.0f;
            } else if (!n3()) {
                f2 = getCompactAvatarColumnDp();
            }
            M = cn.M(f2);
        }
        int i7 = min - M;
        fi7 fi7Var3 = this.W5;
        if (fi7Var3 != null && fi7Var3.o2 && fi7Var3.a4() && R(this.W5)) {
            i7 -= cn.M(25.0f);
        }
        if (this.Yb && ((fi7Var = this.W5) == null || !fi7Var.f5())) {
            i = i7 - (this.j7 - (cn.f3(this.f7, C2()) - cn.u));
            M2 = cn.M(57.0f);
        } else if (this.f7 && (this.W5.D == 5 || this.P1 == 6)) {
            return this.j7 - cn.M(57.0f);
        } else {
            i = i7 - this.j7;
            M2 = cn.M(57.0f);
        }
        return i - M2;
    }

    public int getMediaOffsetY() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.c2) {
            return cn.Y1(lg2Var.N1, lg2Var.b2, this.a2);
        }
        return this.a2;
    }

    @Override
    public fi7 getMessageObject() {
        fi7 fi7Var = this.X5;
        if (fi7Var != null) {
            return fi7Var;
        }
        return this.W5;
    }

    public int getMiniIconForCurrentState() {
        int i = this.d4;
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
        float f = this.B9 + this.A9;
        int i2 = this.Z6;
        if (i2 > 0) {
            i = i2 - cn.M(32.0f);
        } else {
            i = this.q9;
        }
        return (int) (f + i + cn.M(2.0f) + (cn.M(20.0f) / 2));
    }

    public int getNameStatusY() {
        int height;
        float f = this.C9;
        StaticLayout staticLayout = this.p9;
        if (staticLayout == null) {
            height = 0;
        } else {
            height = staticLayout.getHeight();
        }
        return (int) (f + (height / 2));
    }

    public int getNoSoundIconCenterX() {
        return this.L1;
    }

    @Override
    public int getObserverTag() {
        return this.f6;
    }

    public float getPaddingTopAnimated() {
        return getTopicSeparatorTopPadding() + this.c0 + this.l0;
    }

    public int getParentWidth() {
        int i;
        fi7 fi7Var = this.W5;
        if (fi7Var == null) {
            fi7Var = this.X5;
        }
        if (fi7Var != null && fi7Var.t1 && (i = this.O0) > 0) {
            return i;
        }
        return cn.q.x;
    }

    public float getPhotoBottom() {
        if (y4()) {
            float f = this.Ac;
            if (f > 0.0f) {
                return f;
            }
            return this.m7 - cn.M(5.0f);
        }
        sp5 sp5Var = this.d6;
        if (sp5Var != null) {
            return sp5Var.e + sp5Var.h;
        }
        return this.X0.w();
    }

    public ImageReceiver getPhotoImage() {
        return this.X0;
    }

    public ArrayList<cg2> getPollButtons() {
        return this.W4;
    }

    public float getPollButtonsLeft() {
        if (getMessageObject() != null && getMessageObject().a4()) {
            return (cn.M(3.0f) + this.l7) - this.j7;
        }
        if (this.g7) {
            return cn.M(82.0f);
        }
        if (n3()) {
            return cn.M(59.0f);
        }
        return getCompactAvatarColumnWidth() + cn.M(11.0f);
    }

    public float getPollButtonsRight() {
        return (getPollButtonsLeft() + this.j7) - cn.M(15.0f);
    }

    public fi7 getPrimaryMessageObject() {
        fi7 fi7Var;
        fi7 fi7Var2 = this.W5;
        if (fi7Var2 != null && this.N != null && fi7Var2.J2()) {
            fi7Var = this.N.c();
        } else {
            fi7Var = null;
        }
        if (fi7Var != null) {
            return fi7Var;
        }
        return this.W5;
    }

    public RadialProgress2 getRadialProgress() {
        return this.T0;
    }

    public int getReactionHeight() {
        float f;
        if (B2()) {
            f = 30.0f;
        } else {
            f = 26.0f;
        }
        return cn.M(f);
    }

    public qm9 getReactionsLayout() {
        return this.R;
    }

    public int getRepliesCount() {
        ai7 ai7Var = this.N;
        if (ai7Var != null && !ai7Var.d.isEmpty()) {
            return ((fi7) this.N.d.get(0)).Q1();
        }
        return this.W5.Q1();
    }

    public h8c getResourcesProvider() {
        return this.pc;
    }

    public RectF getScrimBlockBounds() {
        return this.ne;
    }

    public gha getSeekBarWaveform() {
        return this.K4;
    }

    public ora getServiceFill() {
        return this.Q;
    }

    public float getSideButtonStartX() {
        return this.l9;
    }

    public float getSideButtonStartY() {
        return this.m9;
    }

    @Override
    public float getSlidingOffsetX() {
        return this.ke;
    }

    public long getStarsPrice() {
        TLRPC.Message message;
        long j;
        TLRPC.Message message2;
        ai7 ai7Var = this.N;
        if (ai7Var != null) {
            ArrayList arrayList = ai7Var.d;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                fi7 fi7Var = (fi7) obj;
                if (fi7Var != null && (message2 = fi7Var.k) != null) {
                    j = message2.paid_message_stars;
                } else {
                    j = 0;
                }
                j2 += j;
            }
            return j2;
        }
        fi7 fi7Var2 = this.W5;
        if (fi7Var2 == null || (message = fi7Var2.k) == null) {
            return 0L;
        }
        return message.paid_message_stars;
    }

    public int getStarsPriceTopPadding() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.B1) {
            return cn.Y1(lg2Var.N1, lg2Var.A1, this.c0);
        }
        return this.c0;
    }

    public TLRPC.Document getStreamingMedia() {
        byte b = this.P1;
        if (b != 4 && b != 7 && b != 2) {
            return null;
        }
        return this.Q1;
    }

    public int getTextX() {
        return this.r0;
    }

    public int getTextY() {
        return this.x0;
    }

    public float getTimeAlpha() {
        return this.q4;
    }

    public float getTimeX() {
        int i;
        lg2 lg2Var = this.Hb;
        if (lg2Var.k1) {
            i = cn.Y1(lg2Var.N1, lg2Var.j1, this.X9);
        } else {
            i = this.X9;
        }
        return i;
    }

    public float getTimeY() {
        int i;
        int i2 = 0;
        if (Y3()) {
            if (this.F7) {
                i2 = B2() ? getCommentButtonHeight() : cn.M(41.3f);
            }
        } else if (this.W5.C4()) {
            i = -cn.M(48.0f);
            if (this.k7) {
                i -= cn.M(4.0f);
            }
            return h2(i);
        } else if (this.F7) {
            i2 = B2() ? getCommentButtonHeight() : cn.M(43.0f);
        }
        i = -i2;
        return h2(i);
    }

    public int getTopMediaOffset() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.D == 14) {
            return this.a2 + this.tb;
        }
        return 0;
    }

    public int getTopicSeparatorTopPadding() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.x1) {
            return cn.Y1(lg2Var.N1, lg2Var.w1, this.j0);
        }
        return this.j0;
    }

    public lg2 getTransitionParams() {
        return this.Hb;
    }

    public float getVideoTranscriptionProgress() {
        fi7 fi7Var;
        lg2 lg2Var = this.Hb;
        if (lg2Var != null && (fi7Var = this.W5) != null && fi7Var.s4()) {
            boolean z = lg2Var.o1;
            boolean z2 = this.O6;
            if (z) {
                float f = lg2Var.N1;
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
        return this.Ab;
    }

    public float getVoiceHeaderTop() {
        return this.R3 - cn.M(10.0f);
    }

    public int getWidthForButtons() {
        lg2 lg2Var = this.Hb;
        if (lg2Var.Q1) {
            return cn.Y1(lg2Var.N1, lg2Var.R1, this.Q5);
        }
        return this.Q5;
    }

    @Override
    public final boolean h() {
        return this.Ya;
    }

    public final boolean h0(MotionEvent motionEvent) {
        n6c h2;
        boolean z;
        boolean z2;
        int M;
        int i;
        gg2 gg2Var;
        int M2;
        int extraTextX;
        int i2;
        ai7 ai7Var;
        xf2 xf2Var = this.rb;
        if (xf2Var != null && (h2 = xf2Var.h2()) != null && (h2.a() || h2.d())) {
            ArrayList arrayList = this.W5.C2;
            if (arrayList != null && !arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            t2a t2aVar = this.W5.z2;
            if (t2aVar != null && !t2aVar.n.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((z || l2() || z2) && ((this.n1 || this.N != null) && (this.N == null || this.rb.G()))) {
                if (this.W5.J2() && (ai7Var = this.N) != null && !ai7Var.i) {
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                            View childAt = viewGroup.getChildAt(i3);
                            if (childAt instanceof eg2) {
                                eg2 eg2Var = (eg2) childAt;
                                ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
                                xh7 currentPosition = eg2Var.getCurrentPosition();
                                if (currentMessagesGroup != null && currentMessagesGroup.a == this.N.a && (currentPosition.l & z()) != 0 && (currentPosition.l & 1) != 0) {
                                    h2.c = (int) eg2Var.y3;
                                    h2.d = (int) eg2Var.z3;
                                    h2.a0(eg2Var);
                                    if (eg2Var == this) {
                                        return h2.L(motionEvent);
                                    }
                                    motionEvent.offsetLocation(getLeft() - eg2Var.getLeft(), getTop() - eg2Var.getTop());
                                    boolean L = h2.L(motionEvent);
                                    motionEvent.offsetLocation(-(getLeft() - eg2Var.getLeft()), -(getTop() - eg2Var.getTop()));
                                    return L;
                                }
                            }
                        }
                    }
                } else {
                    fi7 fi7Var = this.W5;
                    if (fi7Var != null && !fi7Var.t1 && (gg2Var = this.v0) != null && gg2Var.g != null && S1(motionEvent) >= this.u0) {
                        h2.r0 = false;
                        h2.t0 = true;
                        h2.v0 = false;
                        ai7 ai7Var2 = this.N;
                        if (ai7Var2 != null && !ai7Var2.i) {
                            i2 = (int) this.y3;
                        } else {
                            float f = 12.0f;
                            if (this.W5.a4()) {
                                int extraTextX2 = getExtraTextX() + cn.M(12.0f) + this.V6;
                                if (this.W5.D == 19) {
                                    i2 = extraTextX2 - Math.max(0, (cn.M(14.0f) + (Math.max(this.f8, this.h8) + extraTextX2)) - cn.q.x);
                                } else {
                                    i2 = extraTextX2;
                                }
                            } else {
                                boolean z3 = this.I6;
                                int i4 = this.V6;
                                if (z3) {
                                    M2 = cn.M(12.0f) + i4;
                                    extraTextX = getExtraTextX();
                                } else {
                                    if (!this.M) {
                                        f = 18.0f;
                                    }
                                    M2 = cn.M(f) + i4;
                                    extraTextX = getExtraTextX();
                                }
                                i2 = M2 + extraTextX;
                            }
                        }
                        int M3 = ((int) (i2 + this.Hb.h0)) - cn.M(1.33f);
                        int i5 = this.u0;
                        h2.c = (cn.M(10.0f) + M3) - this.v0.o;
                        h2.d = cn.M(22.0f) + i5;
                    } else {
                        if (z2 && b3()) {
                            if (S1(motionEvent) < this.W5.z2.t() + this.x0) {
                                h2.r0 = false;
                                h2.t0 = false;
                                h2.v0 = true;
                                int i6 = this.r0;
                                int i7 = this.x0;
                                h2.c = i6;
                                h2.d = i7;
                            }
                        }
                        if (l2()) {
                            h2.r0 = false;
                            h2.t0 = false;
                            h2.v0 = false;
                            h2.c = (int) this.y3;
                            h2.d = (int) this.z3;
                        } else {
                            fi7 fi7Var2 = this.W5;
                            if (fi7Var2 != null && !fi7Var2.t1 && this.s2 != null && (!this.y1 ? S1(motionEvent) > this.b2 : S1(motionEvent) < this.x0)) {
                                h2.r0 = true;
                                h2.t0 = false;
                                h2.v0 = false;
                                if (this.W1) {
                                    i = this.s0 - cn.M(10.0f);
                                } else {
                                    boolean z4 = this.X1;
                                    int i8 = this.s0;
                                    if (z4) {
                                        M = cn.M(1.0f);
                                    } else {
                                        M = cn.M(1.0f);
                                    }
                                    i = M + i8;
                                }
                                int M4 = cn.M(10.0f) + i + this.d2;
                                int i9 = this.b2;
                                h2.c = M4;
                                h2.d = i9;
                            } else if (z2) {
                                h2.r0 = false;
                                h2.t0 = false;
                                h2.v0 = true;
                                int i10 = this.r0;
                                int i11 = this.x0;
                                h2.c = i10;
                                h2.d = i11;
                            } else {
                                h2.r0 = false;
                                h2.t0 = false;
                                h2.v0 = false;
                                int i12 = this.r0;
                                int i13 = this.x0;
                                h2.c = i12;
                                h2.d = i13;
                            }
                        }
                    }
                    h2.a0(this);
                    return h2.L(motionEvent);
                }
            }
        }
        return false;
    }

    public final void h1(Canvas canvas) {
        float f;
        float f2;
        float M;
        float M2;
        int i;
        int i2;
        Canvas canvas2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null && !fi7Var.C4()) {
            float f3 = this.x0;
            lg2 lg2Var = this.Hb;
            if (lg2Var.o2) {
                float f4 = lg2Var.q2;
                float f5 = lg2Var.N1;
                f = (f5 * f3) + ((1.0f - f5) * f4);
            } else {
                f = f3;
            }
            if (lg2Var.N1 != 1.0f && lg2Var.H0) {
                canvas.save();
                fh7 fh7Var = this.T6;
                if (fh7Var != null) {
                    Rect bounds = fh7Var.getBounds();
                    if (this.W5.a4() && !this.I6 && !this.I) {
                        canvas.clipRect(cn.M(4.0f) + bounds.left, cn.M(4.0f) + bounds.top, bounds.right - cn.M(10.0f), bounds.bottom - cn.M(4.0f));
                    } else {
                        canvas.clipRect(cn.M(4.0f) + bounds.left, cn.M(4.0f) + bounds.top, bounds.right - cn.M(4.0f), bounds.bottom - cn.M(4.0f));
                    }
                }
                pw7 pw7Var = this.kd;
                if (pw7Var != null && pw7Var.h) {
                    fi7 fi7Var2 = this.W5;
                    g1(this.r0, f, canvas, fi7Var2.C2, fi7Var2.y2, true, 1.0f, true, false, false, false);
                    canvas2 = canvas;
                } else {
                    g1(this.r0, f, canvas, lg2Var.I0, lg2Var.O0, false, 1.0f - lg2Var.N1, true, false, false, false);
                    fi7 fi7Var3 = this.W5;
                    g1(this.r0, f, canvas, fi7Var3.C2, fi7Var3.y2, true, lg2Var.N1, true, false, false, false);
                    canvas2 = canvas;
                }
                canvas2.restore();
                return;
            }
            boolean z = lg2Var.G1;
            if (z && this.T6 != null) {
                if (z) {
                    int i3 = -1;
                    if (this.y1) {
                        i2 = 1;
                    } else {
                        i2 = -1;
                    }
                    float z2 = rl4.z(1.0f, lg2Var.N1, this.W5.k6(lg2Var) * i2, f3);
                    float f6 = lg2Var.q2;
                    if (this.y1) {
                        i3 = 1;
                    }
                    f2 = z2;
                    f = f6 - ((this.W5.k6(lg2Var) * i3) * lg2Var.N1);
                } else {
                    f2 = f;
                }
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(this.T6.getBounds());
                if (this.W5.a4() && !this.I6 && !this.I) {
                    rectF.left += cn.M(4.0f);
                    M = rectF.right - cn.M(10.0f);
                    rectF.right = M;
                } else {
                    rectF.left += cn.M(4.0f);
                    M = rectF.right - cn.M(4.0f);
                    rectF.right = M;
                }
                float f7 = rectF.left;
                float f8 = lg2Var.q2;
                canvas.clipRect(f7, f8, M, this.W5.k6(lg2Var) + f8 + cn.M(4.0f));
                fi7 fi7Var4 = this.W5;
                g1(this.r0, f, canvas, fi7Var4.C2, fi7Var4.y2, false, 1.0f - lg2Var.N1, true, false, false, false);
                canvas.restore();
                canvas.save();
                rectF.set(this.T6.getBounds());
                if (this.W5.a4() && !this.I6 && !this.I) {
                    rectF.left += cn.M(4.0f);
                    M2 = rectF.right - cn.M(10.0f);
                    rectF.right = M2;
                } else {
                    rectF.left += cn.M(4.0f);
                    M2 = rectF.right - cn.M(4.0f);
                    rectF.right = M2;
                }
                canvas.clipRect(rectF.left, this.x0, M2, cn.M(4.0f) + this.W5.k6(lg2Var) + i);
                fi7 fi7Var5 = this.W5;
                g1(this.r0, f2, canvas, fi7Var5.C2, fi7Var5.y2, true, 1.0f, true, false, false, false);
                canvas.restore();
                return;
            }
            fi7 fi7Var6 = this.W5;
            g1(this.r0, f, canvas, fi7Var6.C2, fi7Var6.y2, true, 1.0f, true, false, false, false);
        }
    }

    public final float h2(float f) {
        float f2;
        float f3;
        if (G2() && this.U9 != null) {
            return getCompactNameTimeY();
        }
        if (F2() && this.U9 != null) {
            return getCompactAfterTextTimeY();
        }
        if (Y3() && this.P1 != 7) {
            return ((getPhotoBottom() + this.z0) - cn.M(7.3f)) - this.U9.getHeight();
        }
        int i = this.m7;
        if (!this.I && !this.H) {
            f2 = 6.5f;
        } else {
            f2 = 7.5f;
        }
        float M = ((i - cn.M(f2)) - this.U9.getHeight()) + f;
        boolean z = this.Xb;
        lg2 lg2Var = this.Hb;
        if (z && !B2()) {
            if (this.M) {
                f3 = 4.0f;
            } else {
                f3 = 5.0f;
            }
            M -= (1.0f - getVideoTranscriptionProgress()) * (this.R.i(lg2Var.N1) + cn.M(f3));
        }
        ai7 ai7Var = this.N;
        if (ai7Var != null) {
            zh7 zh7Var = ai7Var.m;
            float f4 = M + zh7Var.h;
            if (zh7Var.j) {
                return f4 - getTranslationY();
            }
            return f4;
        }
        return (lg2Var.j0 - lg2Var.k0) + M;
    }

    public final void h4(boolean r23, boolean r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.h4(boolean, boolean, boolean):void");
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        z0(j, j2);
        if (this.C1) {
            this.U0.n(true, min);
        } else {
            this.T0.n(true, min);
        }
        byte b = this.P1;
        if (b != 3 && b != 5) {
            if (this.c4 != 0) {
                if (this.d4 != 1) {
                    h4(false, false, false);
                }
            } else if (this.U3 != 1) {
                h4(false, false, false);
            }
        } else if (this.c4 != 0) {
            if (this.d4 != 1) {
                h4(false, false, false);
            }
        } else if (this.U3 != 4) {
            h4(false, false, false);
        }
    }

    public final boolean i0(MotionEvent motionEvent) {
        if (this.W5.C4() && this.W5.b1) {
            int x = (int) motionEvent.getX();
            int S1 = (int) S1(motionEvent);
            if (motionEvent.getAction() == 0) {
                float f = x;
                if (f >= this.n2 - cn.M(6.0f) && f <= this.n2 + this.l2 + cn.M(6.0f)) {
                    float f2 = S1;
                    if (f2 >= this.o2 - cn.M(2.0f) && f2 <= this.o2 + this.m2 + cn.M(2.0f)) {
                        v71 v71Var = this.q2;
                        if (v71Var != null) {
                            v71Var.c(true);
                        }
                        this.p2 = true;
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1 && this.p2) {
                xf2 xf2Var = this.rb;
                if (xf2Var != null) {
                    xf2Var.x1();
                }
                v71 v71Var2 = this.q2;
                if (v71Var2 != null) {
                    v71Var2.c(false);
                }
                playSoundEffect(0);
                this.p2 = false;
            }
        }
        return false;
    }

    public final void i1(android.graphics.Canvas r59, float r60) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.i1(android.graphics.Canvas, float):void");
    }

    public final int i2(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.W4;
            if (i2 < arrayList.size()) {
                TLRPC.TodoItem todoItem = ((cg2) arrayList.get(i2)).t;
                if (todoItem != null && todoItem.id == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final void i4() {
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
        fi7 fi7Var = this.W5;
        int i9 = fi7Var.D;
        float f5 = 0.0f;
        lg2 lg2Var = this.Hb;
        int i10 = 0;
        boolean z = true;
        if (i9 != 1 && i9 != 20 && this.P1 != 4 && i9 != 8 && i9 != 23) {
            float f6 = 10.0f;
            float f7 = 11.0f;
            if (this.V1) {
                int i11 = this.V6;
                if (!fi7Var.a4()) {
                    f7 = 17.0f;
                }
                this.y3 = cn.M(f7) + i11 + this.x3;
                int i12 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M2 = ((i12 - cn.M(f6)) - this.Z1) - cn.M(17.0f);
                if (this.F7 && this.Z8 != 3) {
                    i8 = getCommentButtonHeight();
                } else {
                    i8 = 0;
                }
                M = M2 - i8;
                this.z3 = cn.V1(M, cn.M(9.0f) + this.tb, l3());
            } else {
                if (this.Xb) {
                    int backgroundDrawableLeft = getBackgroundDrawableLeft();
                    if (this.W5.a4()) {
                        i7 = 0;
                    } else {
                        i7 = 6;
                    }
                    this.y3 = cn.M(i7 + 11) + backgroundDrawableLeft;
                } else {
                    int i13 = this.V6;
                    if (!fi7Var.a4() && !this.I6 && !this.M) {
                        f7 = 17.0f;
                    }
                    this.y3 = cn.M(f7) + i13 + this.x3;
                }
                int i14 = this.y0 - this.A3;
                if (this.L) {
                    f6 = 9.0f;
                }
                int M3 = i14 - cn.M(f6);
                if (this.F7 && this.Z8 != 3) {
                    i5 = getCommentButtonHeight();
                } else {
                    i5 = 0;
                }
                int i15 = M3 - i5;
                qm9 qm9Var = this.R;
                if (!qm9Var.p) {
                    i6 = qm9Var.n;
                } else {
                    i6 = 0;
                }
                M = i15 - i6;
                this.z3 = cn.V1(M, cn.M(9.0f) + this.tb, l3());
            }
        } else {
            if (lg2Var.g0) {
                f2 = lg2Var.n0;
                f3 = lg2Var.o0;
                f = lg2Var.q0;
            } else {
                sf2 sf2Var = this.X0;
                float f8 = sf2Var.O0;
                float f9 = sf2Var.P0;
                f = sf2Var.R0;
                f2 = f8;
                f3 = f9;
            }
            this.y3 = f2 + cn.M(5.0f) + this.x3;
            if (B2()) {
                float compactLeft = getCompactLeft() - getExtraTextX();
                if (A2()) {
                    f4 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f4 = getLeft();
                } else {
                    f4 = 0.0f;
                }
                this.y3 = compactLeft - f4;
            }
            M = f3 + f + cn.M(6.0f);
            float M4 = f + cn.M(6.0f);
            di7 di7Var = this.s3;
            if (di7Var == null) {
                i = 0;
            } else {
                i = -di7Var.b();
            }
            this.z3 = cn.V1(M4, i - cn.M(4.0f), l3()) + f3;
            z = false;
        }
        this.y3 += getExtraTextX();
        fi7 fi7Var2 = this.W5;
        if (fi7Var2 != null && (i2 = fi7Var2.D) != 0 && i2 != 24 && !fi7Var2.H3() && !this.W5.C4()) {
            if (z && o2()) {
                this.z3 -= (1.0f - l3()) * (cn.M(16.0f) + this.v0.r);
            }
            if (z) {
                gg2 gg2Var = this.v0;
                if (gg2Var != null) {
                    i4 = gg2Var.r;
                } else {
                    i4 = 0;
                }
                i3 = cn.M(14.0f) + i4;
            } else {
                i3 = 0;
            }
            float f10 = M - i3;
            di7 di7Var2 = this.s3;
            if (di7Var2 != null) {
                i10 = cn.M(4.0f) + di7Var2.c(lg2Var);
            }
            this.u0 = (int) ((f10 + cn.Y1(l3(), i10, cn.M(6.0f))) - lg2Var.k0);
        }
        fi7 fi7Var3 = this.W5;
        if (fi7Var3 != null && fi7Var3.D == 17) {
            float f11 = this.z3;
            kg2 kg2Var = this.A2;
            if (kg2Var != null) {
                f5 = kg2Var.q;
            }
            this.z3 = f11 + f5;
        }
    }

    @Override
    public void invalidate() {
        fi7 fi7Var;
        if (this.W5 != null) {
            Runnable runnable = this.nd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.od;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate();
            if (!this.h6) {
                if (this.N != null) {
                    if (this.A4.a <= 0 && this.R.p && ((fi7Var = this.W5) == null || !fi7Var.t1)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (getParent() != null) {
                View view = (View) getParent();
                if (view.getParent() != null) {
                    view.invalidate();
                    ((View) view.getParent()).invalidate();
                }
            }
        }
    }

    @Override
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (this.N != null) {
            z2();
        }
    }

    @Override
    public final boolean j() {
        ai7 ai7Var = this.N;
        if (ai7Var != null && ai7Var.i) {
            xh7 xh7Var = this.O;
            if (xh7Var != null && (xh7Var.l & 8) != 0) {
                return this.I;
            }
            return true;
        }
        return this.I;
    }

    public final boolean j0(MotionEvent motionEvent) {
        kf2 kf2Var;
        l4a l4aVar;
        if (this.O4 && ((!this.Yb || getVideoTranscriptionProgress() > 0.0f || this.W2) && (kf2Var = this.P4) != null)) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float S1 = S1(motionEvent);
            if (action != 1 && action != 3) {
                if (kf2Var.v.contains((int) x, (int) S1)) {
                    if (action == 0) {
                        kf2Var.A = true;
                    }
                    if (kf2Var.A && (l4aVar = kf2Var.q) != null) {
                        l4aVar.setHotspot(x, S1);
                        kf2Var.q.setState(rnc.P);
                        kf2Var.r.invalidate();
                    }
                    return true;
                }
            } else if (kf2Var.A && action == 1) {
                kf2Var.t();
                return true;
            } else {
                kf2Var.A = false;
            }
        }
        return false;
    }

    public final void j1(android.graphics.Canvas r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.j1(android.graphics.Canvas):void");
    }

    public final int j2(int i) {
        if (B2() && this.P1 == 3 && getMeasuredWidth() != 0) {
            return cn.M(77.0f) + (getCompactRight() - i);
        }
        return Integer.MAX_VALUE;
    }

    public x8b j3() {
        return x8b.e(this);
    }

    public final boolean k0(MotionEvent motionEvent) {
        boolean z;
        fi7 fi7Var;
        TLRPC.Message message;
        boolean z2 = this.Vd;
        v71 v71Var = this.de;
        if (z2 && this.s3 != null) {
            RectF rectF = this.Wd;
            if (!rectF.isEmpty() && this.W5 != null && !this.q1 && !c4()) {
                float x = motionEvent.getX();
                float S1 = S1(motionEvent);
                if (x >= rectF.left - cn.M(6.0f) && x <= rectF.right + cn.M(6.0f) && S1 >= rectF.top - cn.M(8.0f) && S1 <= rectF.bottom + cn.M(8.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                if (motionEvent.getAction() == 0) {
                    if (z) {
                        this.Xd = true;
                        v71Var.c(true);
                        return true;
                    }
                } else if (this.Xd) {
                    if (motionEvent.getAction() == 2) {
                        if (!z) {
                            this.Xd = false;
                            v71Var.c(false);
                            return true;
                        }
                    } else {
                        this.Xd = false;
                        v71Var.c(false);
                        if (motionEvent.getAction() == 1 && z && (message = (fi7Var = this.W5).k) != null) {
                            message.voiceTranscriptionExpanded = true;
                            int i = this.g6;
                            et7.a0(i).h2(fi7.E0(fi7Var.k), fi7Var.i1(), fi7Var.k);
                            j38 f = j38.f(i);
                            Boolean bool = Boolean.TRUE;
                            f.k(j38.C1, fi7Var, null, null, bool, bool);
                        }
                    }
                    return true;
                }
                return false;
            }
        }
        if (this.Xd) {
            this.Xd = false;
            v71Var.c(false);
        }
        return false;
    }

    public void k1(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.k1(android.graphics.Canvas):void");
    }

    public final boolean k2() {
        if (!this.r9) {
            if (!this.t9 || !B2()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void k3(fi7 fi7Var) {
        long j;
        TLRPC.User a2;
        String replace;
        String str;
        int i;
        float f;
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
        float f2;
        long j5;
        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome;
        TLRPC.Message message;
        boolean z4;
        ai7 ai7Var;
        TLRPC.Chat N0;
        fi7 primaryMessageObject = getPrimaryMessageObject();
        long d1 = fi7Var.d1();
        boolean z5 = fi7Var.r1;
        int i4 = this.g6;
        CharSequence charSequence = "";
        if (z5) {
            replace = null;
            j = 0;
        } else {
            if (primaryMessageObject.k.via_business_bot_id != 0) {
                TLRPC.User a22 = pq7.v1(fi7Var.K1).a2(Long.valueOf(primaryMessageObject.k.via_business_bot_id));
                if (a22 == null) {
                    replace = null;
                } else {
                    replace = uwc.r(a22);
                }
            } else {
                TLRPC.Message message2 = fi7Var.k;
                if (message2.post_author != null) {
                    if (this.q6 && fi7Var.d1() == fi7.E0(fi7Var.k)) {
                        j = 0;
                        replace = null;
                    } else {
                        replace = fi7Var.k.post_author.replace("\n", "");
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
                                replace = xo6.M0(2131748859, "ImportedMessage");
                            } else {
                                j = 0;
                                try {
                                    Date date = new Date(i5 * 1000);
                                    str = String.format("%1$s, %2$s", xo6.D0().B0().format(date), xo6.D0().o0().format(date));
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    str = "LOC_ERR";
                                }
                                replace = str + " " + xo6.M0(2131748859, "ImportedMessage");
                            }
                        }
                    }
                    j = 0;
                    if (!fi7Var.a4() && d1 > 0 && fi7Var.k.post && (a2 = pq7.v1(i4).a2(Long.valueOf(d1))) != null) {
                        replace = j03.m(0, a2.first_name, a2.last_name).replace('\n', ' ');
                    }
                    replace = null;
                }
            }
            j = 0;
        }
        if (fi7.E0(fi7Var.k) < j && (N0 = pq7.v1(i4).N0(Long.valueOf(-fi7.E0(fi7Var.k)))) != null && N0.signature_profiles && (fi7Var.k.flags & 256) != 0) {
            replace = null;
        }
        if (this.W5.B3()) {
            pq7.v1(i4).a2(Long.valueOf(d1));
        }
        boolean G2 = fi7Var.G2();
        if (!fi7Var.r1 && !fi7Var.k.edit_hide) {
            if (this.O != null && (ai7Var = this.N) != null && !ai7Var.d.isEmpty()) {
                this.Ib = false;
                G2 = ((fi7) this.N.d.get(0)).G2();
                if (!((fi7) this.N.d.get(0)).k.edit_hide) {
                    int size = this.N.d.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        fi7 fi7Var2 = (fi7) this.N.d.get(i6);
                        if ((fi7Var2.k.flags & 32768) != 0 || fi7Var2.k3()) {
                            this.Ib = true;
                            break;
                        }
                    }
                }
            } else {
                if ((fi7Var.k.flags & 32768) == 0 && !fi7Var.k3()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.Ib = z4;
            }
        } else {
            this.Ib = false;
        }
        fi7 fi7Var3 = this.W5;
        boolean z6 = this.Ib;
        ai7 ai7Var2 = this.N;
        if (ai7Var2 != null) {
            ArrayList arrayList = ai7Var2.d;
            i = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                fi7 fi7Var4 = (fi7) arrayList.get(i7);
                if (fi7Var4 != null && (message = fi7Var4.k) != null) {
                    i = Math.max(i, message.edit_date);
                }
            }
        } else {
            i = fi7Var.k.edit_date;
        }
        String d4 = d4(fi7Var3, fi7Var, z6, i);
        if (this.W5.k.video_processing_pending) {
            d4 = xo6.a0(null, null, 2131745405, d4);
        }
        if (replace != null) {
            TLRPC.Message message3 = fi7Var.k;
            if (message3.via_business_bot_id != j) {
                this.Z9 = rl4.q(d4, ", ");
            } else {
                TLRPC.MessageFwdHeader messageFwdHeader2 = message3.fwd_from;
                if (messageFwdHeader2 != null && messageFwdHeader2.imported) {
                    this.Z9 = y50.i(" ", d4);
                } else {
                    this.Z9 = y50.i(", ", d4);
                }
            }
        } else {
            this.Z9 = d4;
        }
        TLRPC.MessageMedia r1 = fi7.r1(this.W5.k);
        if ((r1 instanceof TLRPC.TL_messageMediaDice) && ((TLRPC.TL_messageMediaDice) r1).game_outcome != null) {
            TLRPC.MessageMedia r12 = fi7.r1(this.W5.k);
            if ((r12 instanceof TLRPC.TL_messageMediaDice) && (tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) r12).game_outcome) != null) {
                j5 = tL_messages_emojiGameOutcome.stake_ton_amount;
            } else {
                j5 = j;
            }
            CharSequence concat = TextUtils.concat("💎", djb.S0(j5), "  ", this.Z9);
            this.Z9 = concat;
            f = -0.33f;
            this.Z9 = djb.a1(concat, 0.55f, cn.M(-0.33f), 1.05f);
        } else {
            f = -0.33f;
        }
        if (fi7.E0(this.W5.k) < j) {
            j2 = getStarsPrice();
        } else {
            j2 = j;
        }
        if (j2 > j) {
            this.Z9 = TextUtils.concat("⭐️", cn.p0((int) j2, 0), "  ", this.Z9);
            pr2[] pr2VarArr = new pr2[1];
            boolean C2 = C2();
            CharSequence charSequence2 = this.Z9;
            if (C2) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            this.Z9 = djb.g1(false, charSequence2, 0.8f, pr2VarArr, f2, cn.M(f) - (C2 ? 1 : 0), 0.94f);
            if (pr2VarArr[0] != null && C2() && !I2()) {
                pr2VarArr[0].x = 0.9f;
            }
        }
        TLRPC.Message message4 = this.W5.k;
        if (message4 != null && (i3 = message4.schedule_repeat_period) != 0) {
            if (i3 == 31536000) {
                this.Z9 = TextUtils.concat(xo6.M0(2131748130, null), ", ", this.Z9);
            } else if (i3 == 15724800) {
                this.Z9 = TextUtils.concat(xo6.G(6, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 7862400) {
                this.Z9 = TextUtils.concat(xo6.G(3, "MessageScheduledRepeatMonthlyMany", new Object[0]), ", ", this.Z9);
            } else if (i3 == 2592000) {
                this.Z9 = TextUtils.concat(xo6.M0(2131748146, null), ", ", this.Z9);
            } else if (i3 == 1209600) {
                this.Z9 = TextUtils.concat(xo6.M0(2131748162, null), ", ", this.Z9);
            } else if (i3 == 604800) {
                this.Z9 = TextUtils.concat(xo6.M0(2131748131, null), ", ", this.Z9);
            } else if (i3 == 86400) {
                this.Z9 = TextUtils.concat(xo6.M0(2131748161, null), ", ", this.Z9);
            } else {
                this.Z9 = TextUtils.concat(xo6.a0(null, null, 2131748132, Integer.valueOf(i3)), ", ", this.Z9);
            }
        }
        TextPaint textPaint = l8c.N2;
        CharSequence charSequence3 = this.Z9;
        if (charSequence3 == null) {
            length = 0;
        } else {
            length = charSequence3.length();
        }
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence3, 0, length));
        this.V9 = ceil;
        this.W9 = ceil;
        fi7 fi7Var5 = this.W5;
        if ((fi7Var5.r1 && fi7Var5.k.date == 2147483646) || fi7Var5.w1) {
            this.V9 = ceil - cn.M(8.0f);
        }
        xf2 xf2Var = this.rb;
        if (xf2Var != null && xf2Var.N() == 9) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.Message message5 = fi7Var.k;
        if ((message5.flags & 1024) != 0 && !z) {
            this.Ea = xo6.S(null, Math.max(1, message5.views));
            this.Da = (int) Math.ceil(l8c.N2.measureText(S2));
            this.V9 = (int) (this.Da + (((l8c.N2.getTextSize() - cn.M(2.0f)) * l8c.G3.getIntrinsicWidth()) / l8c.G3.getIntrinsicHeight()) + cn.M(10.0f) + this.V9);
        }
        if (fi7Var.D == 20) {
            xo6 D0 = xo6.D0();
            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
            String a0 = xo6.a0(null, null, 2131746973, D0.p(messageMedia.total_amount, messageMedia.currency).toUpperCase(Locale.ROOT));
            if (a0.length() >= 2) {
                a0 = a0.substring(0, 1).toUpperCase(locale) + a0.substring(1).toLowerCase(locale);
            }
            this.ya = a0;
            this.xa = (int) Math.ceil(l8c.p2.measureText(a0));
        }
        if (this.l6 && this.q6 && ((!this.u6 || this.s6) && G2 && !B2())) {
            this.Ha = xo6.S(null, getRepliesCount());
            this.Ga = (int) Math.ceil(l8c.N2.measureText(S));
            this.V9 = (int) (this.Ga + (((l8c.N2.getTextSize() - cn.M(2.0f)) * l8c.K3.getIntrinsicWidth()) / l8c.K3.getIntrinsicHeight()) + cn.M(10.0f) + this.V9);
        } else {
            this.Ha = null;
        }
        if (this.w6) {
            this.V9 = dg9.w(3.0f, l8c.O3.getIntrinsicWidth(), this.V9);
        }
        if (fi7Var.r1) {
            if (fi7Var.y4()) {
                this.V9 = cn.M(18.0f) + this.V9;
            } else if (fi7Var.z4() && fi7Var.k.peer_id.channel_id != j && !fi7Var.L4()) {
                this.V9 = cn.M(18.0f) + this.V9;
            }
        }
        if (this.W5.c6()) {
            this.R.getClass();
        }
        TLRPC.TL_availableEffect effect = getEffect();
        long j6 = this.m0;
        if (effect != null) {
            j3 = effect.id;
        } else {
            j3 = j;
        }
        if (j6 != j3) {
            if (this.p0 == null) {
                xf2 xf2Var2 = this.rb;
                if (xf2Var2 != null && xf2Var2.f()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                this.p0 = new pn(cn.M(14.0f), 23, this, z3);
            }
            if (this.n0 == this.W5.i1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (effect != null) {
                if (!TextUtils.isEmpty(effect.emoticon)) {
                    this.p0.g(u24.g(effect.emoticon), z2);
                } else if ((effect.flags & 1) != 0) {
                    this.p0.j(effect.static_icon_id, z2);
                }
            } else {
                this.p0.g(null, z2);
            }
            if (effect != null) {
                j4 = effect.id;
            } else {
                j4 = j;
            }
            this.m0 = j4;
            this.n0 = this.W5.i1();
        }
        if (this.m0 != j && !this.W5.w1) {
            this.V9 = cn.M(18.0f) + this.V9;
        }
        if (replace != null) {
            int i8 = this.d7;
            if (i8 == 0) {
                i8 = cn.M(1000.0f);
                this.d7 = i8;
            }
            int i9 = i8 - this.V9;
            if (B2() && (i9 = Math.min(i9, Math.min(cn.M(72.0f), (getCompactContentWidth() - this.V9) - cn.M(160.0f)))) < cn.M(40.0f)) {
                int indexOf = TextUtils.indexOf(this.Z9, y50.i(", ", d4));
                if (indexOf >= 0) {
                    int ceil2 = (int) Math.ceil(l8c.N2.measureText(", "));
                    this.Z9 = new SpannableStringBuilder(this.Z9).delete(indexOf, indexOf + 2);
                    this.W9 -= ceil2;
                    this.V9 -= ceil2;
                }
                i9 = 0;
            }
            if (fi7Var.a4()) {
                if (fi7Var.D == 5) {
                    M = cn.M(20.0f);
                } else {
                    M = cn.M(96.0f);
                }
                i9 -= M;
            }
            CharSequence m = u24.m(replace, l8c.N2.getFontMetricsInt(), false, null, 0);
            int ceil3 = (int) Math.ceil(l8c.N2.measureText(m, 0, m.length()));
            this.Y9 = Math.min(ceil3, i9);
            if (ceil3 > i9) {
                if (i9 <= 0) {
                    i2 = 0;
                } else {
                    charSequence = TextUtils.ellipsize(m, l8c.N2, i9, TextUtils.TruncateAt.END);
                    i2 = i9;
                }
            } else {
                charSequence = m;
                i2 = ceil3;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (fi7Var.k.via_business_bot_id != j) {
                spannableStringBuilder.append(this.Z9);
                spannableStringBuilder.append(charSequence);
            } else {
                spannableStringBuilder.append(charSequence);
                spannableStringBuilder.append(this.Z9);
            }
            this.Z9 = spannableStringBuilder;
            this.W9 += i2;
            this.V9 += i2;
            return;
        }
        this.Y9 = 0;
    }

    public final void k4() {
        TLRPC.Chat chat;
        if (this.W5 != null) {
            int i = this.g6;
            pq7 v1 = pq7.v1(i);
            TLRPC.MessageFwdHeader messageFwdHeader = this.W5.k.fwd_from;
            long e = hwc.h(i).e();
            if (messageFwdHeader != null && (messageFwdHeader.from_id instanceof TLRPC.TL_peerChannel) && (fi7.E0(this.W5.k) == e || fi7.E0(this.W5.k) == 1271266957)) {
                this.Ja = pq7.v1(i).N0(Long.valueOf(messageFwdHeader.from_id.channel_id));
                return;
            }
            if (messageFwdHeader != null) {
                if (fi7.E0(this.W5.k) == 489000) {
                    long n = km3.n(messageFwdHeader.from_id);
                    if (n >= 0) {
                        this.Ia = v1.a2(Long.valueOf(n));
                        return;
                    } else {
                        this.Ja = v1.N0(Long.valueOf(-n));
                        return;
                    }
                }
                TLRPC.Peer peer = messageFwdHeader.saved_from_peer;
                if (peer != null) {
                    long j = peer.user_id;
                    if (j != 0) {
                        if (!this.n6) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 instanceof TLRPC.TL_peerUser) {
                                this.Ia = v1.a2(Long.valueOf(peer2.user_id));
                                return;
                            }
                        }
                        this.Ia = v1.a2(Long.valueOf(j));
                        return;
                    } else if (peer.channel_id != 0) {
                        if (this.W5.v4()) {
                            TLRPC.Peer peer3 = messageFwdHeader.from_id;
                            if (peer3 instanceof TLRPC.TL_peerUser) {
                                this.Ia = v1.a2(Long.valueOf(peer3.user_id));
                                return;
                            }
                        }
                        this.Ja = v1.N0(Long.valueOf(messageFwdHeader.saved_from_peer.channel_id));
                        return;
                    } else {
                        long j2 = peer.chat_id;
                        if (j2 != 0) {
                            TLRPC.Peer peer4 = messageFwdHeader.from_id;
                            if (peer4 instanceof TLRPC.TL_peerUser) {
                                this.Ia = v1.a2(Long.valueOf(peer4.user_id));
                                return;
                            } else {
                                this.Ja = v1.N0(Long.valueOf(j2));
                                return;
                            }
                        }
                        return;
                    }
                } else if ((messageFwdHeader.from_id instanceof TLRPC.TL_peerUser) && (messageFwdHeader.imported || fi7.E0(this.W5.k) == e)) {
                    this.Ia = v1.a2(Long.valueOf(messageFwdHeader.from_id.user_id));
                    return;
                }
            }
            if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.saved_from_name) && (messageFwdHeader.imported || fi7.E0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user = new TLRPC.TL_user();
                this.Ia = tL_user;
                tL_user.first_name = messageFwdHeader.saved_from_name;
            } else if (messageFwdHeader != null && !TextUtils.isEmpty(messageFwdHeader.from_name) && (messageFwdHeader.imported || fi7.E0(this.W5.k) == e)) {
                TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
                this.Ia = tL_user2;
                tL_user2.first_name = messageFwdHeader.from_name;
            } else {
                long E0 = fi7.E0(this.W5.k);
                long d1 = this.W5.d1();
                TLRPC.Chat chat2 = null;
                if (km3.y(d1)) {
                    chat = v1.N0(Long.valueOf(-d1));
                } else {
                    chat = null;
                }
                if (km3.y(E0)) {
                    chat2 = v1.N0(Long.valueOf(-E0));
                }
                if (km3.B(fi7.E0(this.W5.k))) {
                    if (this.W5.a4()) {
                        this.Ia = hwc.h(i).f();
                        return;
                    }
                    TLRPC.EncryptedChat b1 = v1.b1(Integer.valueOf((int) (fi7.E0(this.W5.k) & 4294967295L)));
                    if (b1 != null) {
                        this.Ia = v1.a2(Long.valueOf(b1.user_id));
                    }
                } else if (km3.D(d1) && (!this.W5.k.post || (chat != null && chat.signature_profiles))) {
                    this.Ia = v1.a2(Long.valueOf(d1));
                } else if (this.W5.k.post && chat2 != null && !chat2.signature_profiles) {
                    this.Ja = chat2;
                } else if (km3.y(d1)) {
                    this.Ja = chat;
                } else {
                    TLRPC.Message message = this.W5.k;
                    if (message.post) {
                        this.Ja = v1.N0(Long.valueOf(message.peer_id.channel_id));
                    }
                }
            }
        }
    }

    @Override
    public final boolean l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.l():boolean");
    }

    public final boolean l0() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.D == 17) {
            TLRPC.MessageMedia r1 = fi7.r1(fi7Var.k);
            if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                return ((TLRPC.TL_messageMediaPoll) r1).results.has_unread_votes;
            }
        }
        return false;
    }

    public final void l1(Canvas canvas, RectF rectF) {
        float f;
        this.H4.rewind();
        this.H4.addRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.H4);
        sf2 sf2Var = this.X0;
        float alpha = sf2Var.getAlpha();
        if (this.W5.r4()) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        sf2Var.setAlpha(f * alpha);
        sf2Var.g(canvas);
        sf2Var.setAlpha(alpha);
        canvas.restore();
        Paint g2 = g2("paintChatTimeBackground");
        int alpha2 = g2.getAlpha();
        g2.setAlpha((int) (alpha2 * this.r4 * 0.4f));
        canvas.drawRoundRect(rectF, rectF.width() / 2.0f, rectF.height() / 2.0f, g2);
        g2.setAlpha(alpha2);
    }

    public final boolean l2() {
        if (this.s3 != null) {
            return true;
        }
        return false;
    }

    public final float l3() {
        lg2 lg2Var = this.Hb;
        boolean z = lg2Var.I1;
        boolean z2 = this.z1;
        float f = 1.0f;
        float f2 = 0.0f;
        if (z) {
            if (!z2) {
                f2 = 1.0f;
                f = 0.0f;
            }
            return cn.V1(f2, f, lg2Var.N1);
        } else if (z2) {
            return 1.0f;
        } else {
            return 0.0f;
        }
    }

    public final void l4() {
        Window window;
        if (this.Mb == null) {
            Activity X = cn.X(getContext());
            if (X == null) {
                window = null;
            } else {
                window = X.getWindow();
            }
            if (window != null) {
                da4 da4Var = new da4(window, new pf2(this));
                this.Mb = da4Var;
                if (this.R0) {
                    da4Var.a();
                }
            }
        }
        da4 da4Var2 = this.Mb;
        if (da4Var2 != null) {
            da4Var2.j();
        }
    }

    public final boolean m0(float f, int i) {
        qm9 qm9Var = this.R;
        if (!qm9Var.H) {
            return false;
        }
        float y = getY() + qm9Var.c;
        if (y <= f || (y + qm9Var.m) - cn.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public boolean m1(Canvas canvas) {
        pf2 pf2Var;
        fi7 fi7Var;
        int i;
        ho l;
        int i2;
        boolean z;
        ho l2;
        File file;
        p6a q4 = q4();
        if (q4 != null) {
            pf2Var = this.ha;
        } else {
            pf2Var = null;
        }
        sf2 sf2Var = this.X0;
        sf2Var.H1 = pf2Var;
        if (q4 != null && (l2 = sf2Var.l()) != null && (file = l2.K) != null) {
            m7a.b(this.W5.I0().id, file, new mf2(this, (byte) 6));
        }
        fi7 fi7Var2 = this.W5;
        boolean z2 = false;
        if (fi7Var2 != null && fi7Var2.P3() && (l = sf2Var.l()) != null && (i2 = l.d[4]) > 0) {
            float l3 = 1.0f - Utilities.l(((i2 - 90) - l.o()) / 500.0f);
            if (l3 > 0.0f) {
                if (l3 < 1.0f) {
                    z = sf2Var.g(canvas);
                } else {
                    z = true;
                }
                sf2Var.X0 = true;
                float alpha = sf2Var.getAlpha();
                sf2Var.setAlpha(l3 * alpha);
                sf2Var.g(canvas);
                sf2Var.setAlpha(alpha);
                sf2Var.X0 = false;
                return z;
            }
        }
        boolean g = sf2Var.g(canvas);
        if (this.P1 == 4 && this.N5 && (fi7Var = this.W5) != null && fi7.X4(fi7Var.k) && !this.Xb && !fi7.F3(this.W5.k) && !this.W5.P3() && !this.W5.A5() && !PhotoViewer.O0(this.W5)) {
            ho l4 = sf2Var.l();
            if (l4 != null) {
                CharSequence charSequence = this.W5.z;
                if (charSequence != null && charSequence.length() > 0) {
                    z2 = true;
                }
                fi7 fi7Var3 = this.W5;
                if (z2) {
                    i = 10;
                } else {
                    i = 30;
                }
                vb2.a(this, canvas, this.g6, fi7Var3, l4, sf2Var, i);
                return g;
            }
            vb2.e(this);
            return g;
        }
        vb2.e(this);
        return g;
    }

    public final boolean m2() {
        if (B2() && this.W5.x2()) {
            return true;
        }
        return false;
    }

    public final boolean m3(int i) {
        if ((this.P6 & i) != 0) {
            return true;
        }
        return false;
    }

    public final void m4(fi7 fi7Var) {
        boolean z;
        boolean z2;
        String D;
        int i = 0;
        this.J8 = false;
        if (fi7Var.D == 9 && this.P1 == 1 && !this.R1 && this.N == null && this.O == null) {
            TLRPC.Document I0 = fi7Var.I0();
            int i2 = this.g6;
            qv3 qv3Var = uv8.a;
            if (!pq7.v1(i2).r4.K0.f && I0 != null) {
                if ("application/vnd.apple.pkpass".equalsIgnoreCase(I0.mime_type) || ((D = ok4.D(I0)) != null && D.toLowerCase(Locale.ROOT).endsWith(".pkpass"))) {
                    long j = I0.size;
                    if (j > 0 && j <= 2097152 && !uv8.c.containsKey(Long.valueOf(I0.id))) {
                        if (this.I8 == null) {
                            this.I8 = new sv8();
                        }
                        this.P8 = this.j7 - cn.M(11.0f);
                        pv8 pv8Var = (pv8) uv8.b.get(Long.valueOf(I0.id));
                        if (pv8Var != null) {
                            try {
                                this.N8 = this.I8.f(pv8Var, this.P8);
                                z = true;
                            } catch (Throwable th) {
                                tk4.g(th, true);
                                long j2 = I0.id;
                                uv8.b.remove(Long.valueOf(j2));
                                uv8.c.put(Long.valueOf(j2), Boolean.TRUE);
                                return;
                            }
                        } else {
                            int i3 = this.P8;
                            Paint paint = sv8.B;
                            this.N8 = Math.round((i3 * 7.0f) / 5.0f);
                            uv8.b(this.g6, fi7Var, new ke2(this, fi7Var, (byte) 5));
                            z = false;
                        }
                        this.L8 = z;
                        if (this.tb == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.K8 = z2;
                        if (!z2) {
                            i = cn.M(6.0f);
                        }
                        this.tb += this.N8 + i;
                        this.J8 = true;
                    }
                }
            }
        }
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        int i;
        TLRPC.Message message;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.W5.H0 = j;
        RadialProgress2 radialProgress2 = this.T0;
        radialProgress2.n(true, min);
        if (j == j2 && ((this.O != null || ((message = this.W5.k) != null && message.paid_message_stars > 0)) && eqa.B(this.g6).I(this.W5.i1()) && ((i = this.U3) == 1 || (i == 4 && this.P1 == 5)))) {
            this.V0 = true;
            getIconForCurrentState();
            radialProgress2.setIcon(6, false, true);
        }
        long j3 = this.D1;
        if (j3 > 0 && Math.abs(j3 - j2) > 1048576) {
            this.D1 = j2;
        }
        z0(j, j2);
    }

    public final int n0() {
        return ok4.I(this.g6).n(getFilename());
    }

    public final void n1(Canvas canvas) {
        if (this.J8 && this.I8 != null) {
            int saveCount = canvas.getSaveCount();
            try {
                o1(canvas);
            } catch (Throwable th) {
                tk4.g(th, true);
                canvas.restoreToCount(saveCount);
                this.J8 = false;
                long j = this.W5.I0().id;
                uv8.b.remove(Long.valueOf(j));
                uv8.c.put(Long.valueOf(j), Boolean.TRUE);
                if (this.rb != null) {
                    cn.g3(new mf2(this, (byte) 9));
                }
            }
        }
    }

    public final boolean n2() {
        if (B2()) {
            fi7 fi7Var = this.W5;
            if (fi7Var.D != 27 && !fi7Var.C4() && !m2()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean n3() {
        fi7 fi7Var;
        if (!B2()) {
            if (!this.l6 || this.o6 || ((this.N6 && !this.r6) || (fi7Var = this.W5) == null || fi7Var.a4() || !this.W5.y5())) {
                fi7 fi7Var2 = this.W5;
                if (fi7Var2 == null || fi7.E0(fi7Var2.k) != 489000) {
                    fi7 fi7Var3 = this.W5;
                    if (fi7Var3 != null) {
                        if (fi7Var3.m2 || fi7Var3.k.guestchat_via_from != null) {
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

    public final void n4() {
        boolean z;
        String l0;
        double d;
        double d2;
        double d3;
        ny8 ny8Var;
        ny8 ny8Var2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            vf2 vf2Var = this.oc;
            if (vf2Var != null && vf2Var.rewindCount != 0 && vf2Var.rewindByBackSeek) {
                fi7Var.b0 = vf2Var.getVideoProgress();
            }
            boolean z2 = true;
            if (this.W5.e4()) {
                kg2 kg2Var = this.A2;
                if (kg2Var != null && (ny8Var2 = kg2Var.m) != null) {
                    ny8Var2.m(true);
                }
                kg2 kg2Var2 = this.A2;
                if (kg2Var2 != null && (ny8Var = kg2Var2.n) != null) {
                    ny8Var.m(true);
                }
            }
            byte b = this.P1;
            tf2 tf2Var = this.J4;
            int i = 0;
            double d4 = 0.0d;
            if (b == 4) {
                if (tf2Var != null) {
                    tf2Var.a();
                }
                if (this.D3 != null) {
                    if (!PhotoViewer.O0(this.W5)) {
                        if (MediaController.x().z0 == this.W5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ho l = this.X0.l();
                if (l != null) {
                    fi7 fi7Var2 = this.W5;
                    int i2 = l.d[4] / 1000;
                    fi7Var2.j0 = i2;
                    d3 = i2;
                    TLRPC.Message message = fi7Var2.k;
                    if (message.ttl > 0 && message.destroyTime == 0 && !fi7Var2.A5() && fi7.X4(this.W5.k) && l.s()) {
                        this.rb.c0(this.W5);
                    }
                } else {
                    d3 = 0.0d;
                }
                if (d3 == 0.0d) {
                    d3 = this.W5.P0();
                }
                if (MediaController.x().H(this.W5)) {
                    d3 -= this.W5.b0 * d3;
                } else if (l != null) {
                    if (d3 != 0.0d) {
                        d3 = Math.max(0.0d, d3 - (l.o() / 1000));
                    }
                    if (this.rb != null && l.o() >= 3000) {
                        this.rb.o0();
                    }
                }
                if (this.S4 != d3) {
                    String h0 = cn.h0((int) d3, false, false);
                    this.I3 = (int) Math.ceil(l8c.w2.measureText(h0));
                    this.D3 = new StaticLayout(h0, l8c.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.S4 = d3;
                    return;
                }
                return;
            }
            boolean z3 = this.Xb;
            gha ghaVar = this.K4;
            if (z3) {
                if (this.I4) {
                    if (!ghaVar.f) {
                        ghaVar.g(true, this.W5.b0);
                    }
                } else {
                    if (!tf2Var.e) {
                        tf2Var.g(this.W5.b0);
                        tf2Var.q = this.W5.g0;
                    }
                    tf2Var.a();
                }
                TLRPC.Document I0 = this.W5.I0();
                if (I0 != null) {
                    for (int i3 = 0; i3 < I0.attributes.size(); i3++) {
                        TLRPC.DocumentAttribute documentAttribute = I0.attributes.get(i3);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                            d2 = documentAttribute.duration;
                            break;
                        }
                    }
                }
                d2 = 0.0d;
                long j = this.Zc;
                if (j >= 0) {
                    d2 = j;
                } else if (MediaController.x().H(this.W5)) {
                    d2 = Math.max(0.0d, d2 - this.W5.i0);
                }
                if (this.S4 != d2) {
                    this.S4 = d2;
                    String h02 = cn.h0((int) d2, true, false);
                    this.T4 = (int) Math.ceil(l8c.N2.measureText(h02));
                    this.R4 = new StaticLayout(h02, l8c.N2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                }
                float f = this.W5.b0;
                if (f != 0.0f) {
                    this.jc = f;
                    if (f > 0.9f) {
                        this.jc = 1.0f;
                    }
                }
                invalidate();
            } else if (this.Q1 != null) {
                if (this.I4) {
                    if (!ghaVar.f) {
                        ghaVar.g(true, this.W5.b0);
                    }
                    z = true;
                } else {
                    if (!tf2Var.e) {
                        tf2Var.g(this.W5.b0);
                        tf2Var.q = this.W5.g0;
                    }
                    tf2Var.i(this.W5);
                    z = false;
                }
                byte b2 = this.P1;
                if (b2 == 5) {
                    z = true;
                }
                if (b2 == 3) {
                    long j2 = this.Zc;
                    if (j2 >= 0) {
                        d = j2;
                    } else if (!MediaController.x().H(this.W5)) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= this.Q1.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute2 = this.Q1.attributes.get(i4);
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                d4 = documentAttribute2.duration;
                                break;
                            }
                            i4++;
                        }
                        d = d4;
                    } else {
                        d = this.W5.i0;
                    }
                    if (this.S4 != d) {
                        this.S4 = d;
                        String h03 = cn.h0((int) d, true, false);
                        this.T4 = (int) Math.ceil(l8c.H2.measureText(h03));
                        this.R4 = new StaticLayout(h03, l8c.H2, this.T4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                } else {
                    double P0 = this.W5.P0();
                    if (MediaController.x().H(this.W5)) {
                        i = this.W5.i0;
                    }
                    double d5 = i;
                    if (this.S4 != d5) {
                        this.S4 = d5;
                        this.R4 = new StaticLayout(cn.l0(i, (int) P0), l8c.H2, (int) Math.ceil(l8c.H2.measureText(l0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                    z2 = z;
                }
                if (z2) {
                    invalidate();
                }
            }
        }
    }

    public final void o0(Bitmap bitmap, boolean z) {
        boolean X4 = fi7.X4(this.W5.k);
        sf2 sf2Var = this.X0;
        if (X4) {
            if (MediaController.x().H(this.W5)) {
                sf2Var.x0 = false;
                sf2Var.w0();
                return;
            }
            sf2Var.x0 = true;
            sf2Var.v0(false);
            return;
        }
        if (z) {
            fi7 fi7Var = MediaController.x().y0;
            if (fi7Var != null && fi7Var.s4()) {
                z = false;
            } else {
                z = true;
            }
        }
        sf2Var.x0 = z;
        if (bitmap != null) {
            BitmapDrawable bitmapDrawable = new BitmapDrawable((Resources) null, bitmap);
            sf2Var.c0 = null;
            sf2Var.e0 = null;
            sf2Var.f0 = null;
            sf2Var.g0 = null;
            sf2Var.d1.setShader(null);
            sf2Var.t0(bitmapDrawable);
            sf2Var.p1 = true;
            sf2Var.l1 = 0.0f;
            sf2Var.x0(sf2Var.q0);
        }
        if (z) {
            sf2Var.v0(false);
        } else {
            sf2Var.w0();
        }
    }

    public final void o1(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.o1(android.graphics.Canvas):void");
    }

    public final boolean o2() {
        gg2 gg2Var = this.v0;
        if (gg2Var != null && gg2Var.b) {
            return true;
        }
        return false;
    }

    public final void o3(Canvas canvas) {
        dg2 dg2Var = this.Q6;
        if (dg2Var != null && this.U9 != null) {
            dg2Var.e.set(-cn.M(4.0f), -cn.M(4.0f), cn.M(4.0f) + this.V9, cn.M(6.0f) + this.U9.getHeight());
            dg2 dg2Var2 = this.Q6;
            RectF rectF = dg2Var2.e;
            Matrix matrix = dg2Var2.j;
            canvas.getMatrix(matrix);
            matrix.mapRect(rectF);
        }
    }

    public final void o4() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.V0) {
            return;
        }
        boolean z4 = true;
        if ((!this.D6 && !this.C6 && !isPressed()) || (this.R1 && this.X0.A())) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !this.V3) {
            z2 = false;
        } else {
            z2 = true;
        }
        RadialProgress2 radialProgress2 = this.T0;
        radialProgress2.m(z2, false);
        if (this.c4 != 0) {
            if (!z && !this.X3) {
                z3 = false;
            } else {
                z3 = true;
            }
            radialProgress2.m(z3, true);
        }
        if (!z && !this.W3) {
            z4 = false;
        }
        this.U0.m(z4, false);
    }

    @Override
    public final void onAttachedToWindow() {
        eg2 eg2Var;
        float f;
        Integer num;
        float f2;
        ny8 ny8Var;
        ny8 ny8Var2;
        cf0 cf0Var;
        super.onAttachedToWindow();
        qra qraVar = this.hd;
        if (qraVar != null) {
            qraVar.a();
            this.hd = null;
        }
        qra qraVar2 = new qra(j38.f(this.g6), this);
        qraVar2.b(j38.G0);
        qraVar2.d(j38.o1);
        qraVar2.d(j38.n1);
        qraVar2.d(j38.r4);
        qraVar2.d(j38.Z2);
        this.hd = qraVar2;
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            fi7Var.k1 = false;
            t2a t2aVar = fi7Var.z2;
            if (t2aVar != null) {
                t2aVar.b(this);
            }
        }
        t2a t2aVar2 = this.Hb.M0;
        if (t2aVar2 != null) {
            t2aVar2.b(this);
        }
        jg2 jg2Var = this.o3;
        if (jg2Var != null && (cf0Var = jg2Var.b) != null) {
            cf0Var.e();
        }
        kg2 kg2Var = this.A2;
        if (kg2Var != null && (ny8Var2 = kg2Var.m) != null) {
            ny8Var2.a();
        }
        kg2 kg2Var2 = this.A2;
        if (kg2Var2 != null && (ny8Var = kg2Var2.n) != null) {
            ny8Var.a();
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cg2) obj).a();
        }
        fi7 fi7Var2 = this.X5;
        if (fi7Var2 != null) {
            fi7Var2.k1 = false;
            eg2Var = this;
            eg2Var.K3(fi7Var2, this.Y5, this.a6, this.Z5, this.b6, this.c6);
            eg2Var.X5 = null;
            eg2Var.Y5 = null;
        } else {
            eg2Var = this;
        }
        CheckBoxBase checkBoxBase = eg2Var.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        CheckBoxBase checkBoxBase2 = eg2Var.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = true;
        }
        bjc bjcVar = eg2Var.i0;
        if (bjcVar != null) {
            bjcVar.a();
        }
        CheckBoxBase checkBoxBase3 = eg2Var.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = true;
        }
        if (eg2Var.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = eg2Var.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = true;
                i2++;
            }
        }
        eg2Var.R0 = true;
        float f3 = 0.0f;
        eg2Var.le = 0.0f;
        eg2Var.ke = 0.0f;
        eg2Var.u1 = 0;
        eg2Var.v4();
        sf2 sf2Var = eg2Var.I7;
        sf2Var.o0((View) eg2Var.getParent());
        sf2Var.H();
        yf2 yf2Var = eg2Var.Oc;
        if (yf2Var != null) {
            yf2Var.b.H();
        }
        yf2 yf2Var2 = eg2Var.Pc;
        if (yf2Var2 != null) {
            yf2Var2.b.H();
        }
        eg2Var.L();
        fi7 fi7Var3 = eg2Var.W5;
        if (fi7Var3 != null) {
            eg2Var.setAvatar(fi7Var3);
        }
        byte b = eg2Var.P1;
        if (b == 4 && eg2Var.N5) {
            boolean H = MediaController.x().H(eg2Var.W5);
            eg2Var.I1 = H;
            if (H) {
                f2 = 0.0f;
            } else {
                f2 = 1.0f;
            }
            eg2Var.K1 = f2;
            eg2Var.J1 = (byte) 0;
        } else {
            eg2Var.I1 = false;
            eg2Var.K1 = 0.0f;
            if ((b == 4 || b == 2) && eg2Var.E1) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            eg2Var.H1 = f;
        }
        if (eg2Var.getDelegate() != null && eg2Var.getDelegate().h2() != null) {
            n6c h2 = eg2Var.getDelegate().h2();
            h2.getClass();
            if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == h2.w) {
                h2.W = eg2Var;
            }
        }
        if (eg2Var.P1 == 5) {
            boolean H2 = MediaController.x().H(eg2Var.W5);
            lf2 H1 = eg2Var.H1();
            if (H2) {
                f3 = 1.0f;
            }
            H1.h = f3;
        }
        qm9 qm9Var = eg2Var.R;
        ArrayList arrayList2 = qm9Var.s;
        qm9Var.D = true;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            ((nm9) arrayList2.get(i3)).a();
        }
        da4 da4Var = eg2Var.Mb;
        if (da4Var != null) {
            da4Var.a();
        }
        sp5 sp5Var = eg2Var.d6;
        if (sp5Var != null) {
            ArrayList arrayList3 = sp5Var.c;
            if (!sp5Var.C) {
                sp5Var.C = true;
                x8b x8bVar = sp5Var.l;
                if (x8bVar != null) {
                    x8bVar.b(sp5Var.a);
                }
                for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                    rp5 rp5Var = (rp5) arrayList3.get(i4);
                    if (!rp5Var.R) {
                        rp5Var.R = true;
                        rp5Var.f.H();
                    }
                }
            }
        }
        eg2Var.l4();
        fi7 fi7Var4 = eg2Var.W5;
        if (fi7Var4 != null && fi7Var4.D == 20 && eg2Var.wa != null) {
            eg2Var.invalidate();
        }
        pn pnVar = eg2Var.Pa;
        if (pnVar != null) {
            pnVar.a();
        }
        pn pnVar2 = eg2Var.Qa;
        if (pnVar2 != null) {
            pnVar2.a();
        }
        x8b x8bVar2 = eg2Var.pa;
        if (x8bVar2 != null) {
            if (x8bVar2.i) {
                x8b j3 = eg2Var.j3();
                eg2Var.pa = j3;
                Integer num2 = eg2Var.qa;
                if (num2 != null) {
                    j3.k.put(eg2Var, num2);
                }
            } else {
                x8bVar2.a(eg2Var);
            }
        } else {
            fi7 fi7Var5 = eg2Var.W5;
            if (fi7Var5 != null && fi7Var5.C2()) {
                x8b j32 = eg2Var.j3();
                eg2Var.pa = j32;
                if (j32 != null && (num = eg2Var.qa) != null) {
                    j32.k.put(eg2Var, num);
                }
            }
        }
        sm1 sm1Var = eg2Var.s;
        if (sm1Var != null) {
            ArrayList arrayList4 = sm1Var.p;
            for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                ((rm1) arrayList4.get(i5)).a();
            }
        }
        inb inbVar = eg2Var.i1;
        if (inbVar != null) {
            for (int i6 = 0; i6 < inbVar.b; i6++) {
                inbVar.c[i6].b(eg2Var);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        ig2 ig2Var;
        cf0 cf0Var;
        z23 z23Var;
        ny8 ny8Var;
        ny8 ny8Var2;
        super.onDetachedFromWindow();
        vb2.e(this);
        qra qraVar = this.hd;
        if (qraVar != null) {
            qraVar.a();
            this.hd = null;
        }
        AnimatorSet animatorSet = this.e6;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e6 = null;
            setScaleX(1.0f);
            setScaleY(1.0f);
            setRotation(0.0f);
        }
        CheckBoxBase checkBoxBase = this.p1;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        kg2 kg2Var = this.A2;
        if (kg2Var != null && (ny8Var2 = kg2Var.m) != null) {
            ny8Var2.b.J();
            ny8Var2.y.e();
        }
        kg2 kg2Var2 = this.A2;
        if (kg2Var2 != null && (ny8Var = kg2Var2.n) != null) {
            ny8Var.b.J();
            ny8Var.y.e();
        }
        kg2 kg2Var3 = this.A2;
        if (kg2Var3 != null && (z23Var = kg2Var3.j) != null) {
            z23Var.b();
            this.A2.j = null;
        }
        t2a t2aVar = this.W5.z2;
        if (t2aVar != null) {
            t2aVar.f(this);
        }
        lg2 lg2Var = this.Hb;
        t2a t2aVar2 = lg2Var.M0;
        if (t2aVar2 != null) {
            t2aVar2.f(this);
        }
        ArrayList arrayList = this.W4;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cg2) obj).b();
        }
        jg2 jg2Var = this.o3;
        if (jg2Var != null && (cf0Var = jg2Var.b) != null) {
            cf0Var.f();
        }
        CheckBoxBase checkBoxBase2 = this.o1;
        if (checkBoxBase2 != null) {
            checkBoxBase2.l = false;
        }
        if (this.n7 != null) {
            int i2 = 0;
            while (true) {
                CheckBoxBase[] checkBoxBaseArr = this.n7;
                if (i2 >= checkBoxBaseArr.length) {
                    break;
                }
                checkBoxBaseArr[i2].l = false;
                i2++;
            }
        }
        CheckBoxBase checkBoxBase3 = this.X7;
        if (checkBoxBase3 != null) {
            checkBoxBase3.l = false;
        }
        this.R0 = false;
        sp5 sp5Var = this.d6;
        if (sp5Var != null) {
            sp5Var.f();
        }
        this.I7.J();
        yf2 yf2Var = this.Oc;
        if (yf2Var != null) {
            yf2Var.b.J();
        }
        yf2 yf2Var2 = this.Pc;
        if (yf2Var2 != null) {
            yf2Var2.b.J();
        }
        bjc bjcVar = this.i0;
        if (bjcVar != null) {
            bjcVar.b();
        }
        L();
        if (this.M3 && (ig2Var = this.w0) != null && ig2Var.d != null && ig2Var.e != null) {
            wz5 z = wz5.z();
            String str = this.w0.d;
            if (str != null) {
                z.A.remove(str);
            }
            this.M3 = false;
        }
        inb inbVar = this.i1;
        if (inbVar != null) {
            inbVar.a(this);
        }
        ix3.q(this.g6).v(this);
        if (getDelegate() != null && getDelegate().h2() != null) {
            n6c h2 = getDelegate().h2();
            h2.getClass();
            if (getMessageObject() != null && getMessageObject().i1() == h2.w) {
                h2.W = null;
            }
        }
        lg2Var.w0 = false;
        if (MediaController.x().H(this.W5)) {
            i70 i70Var = l8c.X4;
            if (i70Var == null) {
                i70Var = new i70();
                l8c.X4 = i70Var;
            }
            i70Var.i = null;
        }
        ValueAnimator valueAnimator = this.Tb;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.Tb.cancel();
        }
        this.R.p();
        this.Sb = false;
        da4 da4Var = this.Mb;
        if (da4Var != null) {
            da4Var.h();
        }
        pn pnVar = this.Pa;
        if (pnVar != null) {
            pnVar.b();
        }
        pn pnVar2 = this.Qa;
        if (pnVar2 != null) {
            pnVar2.b();
        }
        x8b x8bVar = this.pa;
        if (x8bVar != null) {
            x8bVar.b(this);
        }
        sm1 sm1Var = this.s;
        if (sm1Var != null) {
            ArrayList arrayList2 = sm1Var.p;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                rm1 rm1Var = (rm1) arrayList2.get(i3);
                int i4 = 0;
                while (true) {
                    ImageReceiver[] imageReceiverArr = rm1Var.c;
                    if (i4 < imageReceiverArr.length) {
                        imageReceiverArr[i4].J();
                        i4++;
                    }
                }
            }
        }
        zl2.e().h(this.md);
    }

    @Override
    public void onDraw(Canvas canvas) {
        e1(canvas);
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean z;
        z3a x4 = x4();
        int i = 0;
        if (x4 != null && motionEvent.isFromSource(8194)) {
            float topicSeparatorTopPadding = getTopicSeparatorTopPadding() + getStarsPriceTopPadding() + this.l0 + this.x0;
            motionEvent.offsetLocation(-this.r0, -topicSeparatorTopPadding);
            Rect rect = x4.b;
            if (x4.j0 != null && x4.k0) {
                motionEvent.offsetLocation((-rect.left) + x4.p0, -rect.top);
                try {
                    if (motionEvent.getX() >= 0.0f && motionEvent.getX() < x4.v0() && motionEvent.getY() >= 0.0f && motionEvent.getY() < x4.o0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    x4.j0.m(motionEvent, z);
                } finally {
                    motionEvent.offsetLocation(rect.left - x4.p0, rect.top);
                }
            }
            motionEvent.offsetLocation(this.r0, topicSeparatorTopPadding);
        }
        int x = (int) motionEvent.getX();
        int S1 = (int) S1(motionEvent);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            while (true) {
                SparseArray sparseArray = this.Wb;
                if (i >= sparseArray.size()) {
                    break;
                } else if (((Rect) sparseArray.valueAt(i)).contains(x, S1)) {
                    int keyAt = sparseArray.keyAt(i);
                    if (keyAt != this.kc) {
                        this.kc = keyAt;
                        x3(keyAt, 32768, null);
                    }
                    return true;
                } else {
                    i++;
                }
            }
        } else if (motionEvent.getAction() == 10) {
            this.kc = 0;
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public void onLayout(boolean r28, int r29, int r30, int r31, int r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public void onMeasure(int i, int i2) {
        eg2 eg2Var;
        int i3;
        fi7 fi7Var = this.W5;
        boolean z = true;
        if (fi7Var != null && (fi7Var.J() || this.b4 != cn.q.y)) {
            this.F0 = true;
            fi7 fi7Var2 = this.W5;
            this.W5 = null;
            eg2Var = this;
            eg2Var.L3(fi7Var2, this.N, this.I, this.H, this.J);
            eg2Var.F0 = false;
        } else {
            eg2Var = this;
        }
        eg2Var.t4();
        int M = (((((eg2Var.c0 + eg2Var.j0) + eg2Var.l0) + eg2Var.y0) + eg2Var.A0) + eg2Var.h0) - cn.M(eg2Var.getCompactReactionsTrimDp());
        iy1 draftMessageMeasureController = eg2Var.getDraftMessageMeasureController();
        if (draftMessageMeasureController != null) {
            fi7 fi7Var3 = eg2Var.W5;
            int compactMessageSpacing = eg2Var.getCompactMessageSpacing();
            if (draftMessageMeasureController.a(fi7Var3)) {
                int height = (draftMessageMeasureController.a.getHeight() - draftMessageMeasureController.a.getPaddingTop()) - draftMessageMeasureController.a.getPaddingBottom();
                int i4 = draftMessageMeasureController.e;
                int i5 = height - i4;
                if (i4 <= 0) {
                    compactMessageSpacing = 0;
                }
                int max = Math.max(0, (i5 - compactMessageSpacing) - M);
                if (max <= 0) {
                    z = false;
                }
                draftMessageMeasureController.f = z;
                if (draftMessageMeasureController.b > 0 && !z) {
                    draftMessageMeasureController.b(0, 0L);
                }
                i3 = max + M;
                eg2Var.pd = Math.max(0, i3 - M);
                eg2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
            }
        }
        i3 = M;
        eg2Var.pd = Math.max(0, i3 - M);
        eg2Var.setMeasuredDimension(View.MeasureSpec.getSize(i), i3);
    }

    @Override
    public final void onProvideStructure(ViewStructure viewStructure) {
        CharSequence charSequence;
        CharSequence charSequence2;
        super.onProvideStructure(viewStructure);
        if (this.S6) {
            fi7 fi7Var = this.W5;
            if (fi7Var != null && (charSequence2 = fi7Var.v) != null && charSequence2.length() > 0) {
                viewStructure.setText(this.W5.v);
                return;
            }
            fi7 fi7Var2 = this.W5;
            if (fi7Var2 != null && (charSequence = fi7Var2.z) != null && charSequence.length() > 0) {
                viewStructure.setText(this.W5.z);
            }
        }
    }

    @Override
    public boolean onTouchEvent(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p1(Canvas canvas, int i) {
        int i2;
        di7 di7Var;
        fi7 fi7Var;
        xf2 xf2Var = this.rb;
        int i3 = 0;
        if (xf2Var != null) {
            if (!xf2Var.g1(this, 1)) {
                this.G4 = null;
                ArrayList arrayList = this.F4;
                if (arrayList != null && !arrayList.isEmpty()) {
                    for (int i4 = 0; i4 < this.F4.size(); i4++) {
                        ag2 ag2Var = (ag2) this.F4.get(i4);
                        if (!ag2Var.a.d()) {
                            ag2Var.a.a();
                        }
                    }
                }
            } else {
                CharacterStyle Y = this.rb.Y(this);
                if (Y != this.G4) {
                    this.G4 = Y;
                    do6 do6Var = this.E4;
                    if (do6Var != null) {
                        do6Var.a();
                        this.E4 = null;
                    }
                    do6 do6Var2 = new do6();
                    this.E4 = do6Var2;
                    do6Var2.D = true;
                    lj6 lj6Var = new lj6(true);
                    this.E4.m(lj6Var);
                    this.E4.k(5.0f);
                    ?? obj = new Object();
                    obj.a = this.E4;
                    obj.b = -3;
                    ArrayList arrayList2 = this.F4;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        this.F4 = arrayList2;
                    }
                    arrayList2.add(obj);
                    if (this.G4 != null && !J1(obj, lj6Var, this.s2, -2) && (((di7Var = this.s3) == null || !K1(obj, lj6Var, di7Var.f)) && (fi7Var = this.W5) != null)) {
                        K1(obj, lj6Var, fi7Var.C2);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.F4;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            fi7 fi7Var2 = this.W5;
            if (fi7Var2 != null && fi7Var2.a4()) {
                i2 = l8c.xc;
            } else {
                i2 = l8c.we;
            }
            int u0 = l8c.u0(i2, this.pc);
            while (i3 < this.F4.size()) {
                ag2 ag2Var2 = (ag2) this.F4.get(i3);
                if (ag2Var2.b == i) {
                    do6 do6Var3 = ag2Var2.a;
                    do6Var3.h(l8c.q1(0.85f, u0), l8c.q1(2.0f, u0), l8c.q1(3.5f, u0), l8c.q1(6.0f, u0));
                    do6Var3.draw(canvas);
                    invalidate();
                    if (do6Var3.c()) {
                        this.F4.remove(i3);
                        i3--;
                    }
                }
                i3++;
            }
        }
    }

    public final boolean p2() {
        h8c h8cVar = this.pc;
        if (h8cVar != null) {
            return h8cVar.g();
        }
        return l8c.X.e();
    }

    public final lj6 p3() {
        lj6 lj6Var;
        ArrayList arrayList = this.C4;
        if (!arrayList.isEmpty()) {
            lj6Var = (lj6) arrayList.get(0);
            arrayList.remove(0);
        } else {
            lj6Var = new lj6(true);
        }
        lj6Var.reset();
        this.D4.add(lj6Var);
        return lj6Var;
    }

    public final void p4() {
        fi7 fi7Var;
        int i;
        float f;
        int compactAvatarColumnDp;
        float f2;
        int i2;
        if (!this.W5.c6()) {
            return;
        }
        qm9 qm9Var = this.R;
        if (!qm9Var.p) {
            xh7 xh7Var = this.O;
            if (xh7Var != null) {
                int i3 = xh7Var.l;
                if ((i3 & 8) == 0 || (i3 & 1) == 0) {
                    return;
                }
            }
            fi7 fi7Var2 = this.W5;
            int i4 = 0;
            if (fi7Var2.D != 19 && !fi7Var2.Q2() && !this.W5.W2()) {
                float f3 = 11.0f;
                if (this.W5.a4()) {
                    qm9Var.b = cn.M(11.0f) + getCurrentBackgroundLeft();
                } else if (this.Xb) {
                    int M = cn.M(11.0f) + getCurrentBackgroundLeft();
                    if (!this.M) {
                        i2 = 6;
                    } else {
                        i2 = 0;
                    }
                    int M2 = cn.M(cn.Y1(getVideoTranscriptionProgress(), 0, i2)) + M;
                    qm9Var.b = M2;
                    qm9Var.b = M2 - ((int) ((1.0f - getVideoTranscriptionProgress()) * cn.M(9.0f)));
                } else {
                    int M3 = cn.M((this.I6 || !this.M) ? 17.0f : 17.0f) + getCurrentBackgroundLeft();
                    qm9Var.b = M3;
                    if (this.I6) {
                        qm9Var.b = M3 - cn.M(9.0f);
                    }
                }
            } else if (this.W5.a4()) {
                qm9Var.b = (getMeasuredWidth() - qm9Var.o) - cn.M(16.0f);
            } else {
                qm9Var.b = getCurrentBackgroundLeft();
            }
            if (B2()) {
                float compactLeft = getCompactLeft();
                if (A2()) {
                    f2 = this.ye;
                } else if (this.N != null && this.O != null) {
                    f2 = getLeft();
                } else {
                    f2 = 0.0f;
                }
                qm9Var.b = (int) (compactLeft - f2);
            }
            if (!this.W5.a4() && this.O != null && !B2()) {
                float f4 = qm9Var.b;
                if (n3()) {
                    compactAvatarColumnDp = 48;
                } else {
                    compactAvatarColumnDp = getCompactAvatarColumnDp();
                }
                qm9Var.b = (int) (f4 - (cn.M(64 - compactAvatarColumnDp) * this.h7));
            }
            int backgroundDrawableBottom = (getBackgroundDrawableBottom() - cn.M(10 - getCompactReactionsTrimDp())) - qm9Var.m;
            qm9Var.c = backgroundDrawableBottom;
            if (this.F7) {
                if (B2()) {
                    i4 = getCommentButtonHeight();
                } else {
                    if (this.W5.D == 29 && l2()) {
                        f = 28.0f;
                    } else {
                        f = 43.0f;
                    }
                    i4 = cn.M(f);
                }
            }
            int i5 = backgroundDrawableBottom - i4;
            qm9Var.c = i5;
            if (this.k7 && (!this.N9 || !this.U1 || this.P1 != 3)) {
                qm9Var.c = i5 - cn.M(16.0f);
            }
            if (this.W5.D != 9 && !b3() && this.s3 != null && (((i = (fi7Var = this.W5).D) != 2 && i != 17 && (!fi7Var.Z3() || !this.N9 || this.R1)) || ((this.O != null && this.N != null) || this.W5.D == 29))) {
                qm9Var.c -= cn.M(14.0f);
            }
            qm9Var.c += qm9Var.k;
            if (B2()) {
                qm9Var.c -= cn.M(4.0f);
            }
        }
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        eg2 eg2Var;
        ArrayList arrayList;
        xf2 xf2Var = this.rb;
        int i2 = 0;
        if (xf2Var != null && xf2Var.e2(i)) {
            return false;
        }
        if (i == 16) {
            int iconForCurrentState = getIconForCurrentState();
            if (iconForCurrentState != 4 && iconForCurrentState != 5) {
                E0(false);
                return true;
            } else if (this.W5.D == 16) {
                this.rb.Z1(this, this.Y3, this.Z3);
                return true;
            } else {
                D0();
                return true;
            }
        }
        if (i == 2131296267) {
            F0();
        } else if (i == 2131296264) {
            xf2 xf2Var2 = this.rb;
            if (xf2Var2 != null) {
                if (this.W5.D == 16) {
                    xf2Var2.v(this, 0.0f, 0.0f);
                } else {
                    xf2Var2.Z1(this, this.Y3, this.Z3);
                }
            }
        } else {
            if (i == 2131296265) {
                xf2 xf2Var3 = this.rb;
                if (xf2Var3 != null) {
                    TLRPC.Chat chat = this.Ta;
                    if (chat != null) {
                        eg2Var = this;
                        xf2Var3.R1(eg2Var, chat, this.W5.k.fwd_from.channel_post, this.k1, this.l1, false);
                    } else {
                        eg2Var = this;
                        TLRPC.User user = eg2Var.Ra;
                        if (user != null) {
                            xf2Var3.V(eg2Var, user, eg2Var.k1, eg2Var.l1);
                        } else if (eg2Var.Ua != null) {
                            xf2Var3.P0(eg2Var);
                        }
                    }
                }
            } else {
                eg2Var = this;
                if (i == 2131296270) {
                    xf2 xf2Var4 = eg2Var.rb;
                    if (xf2Var4 != null) {
                        xf2Var4.E(eg2Var);
                    }
                } else if (i == 2131296263 && eg2Var.rb != null && (arrayList = eg2Var.W5.C2) != null) {
                    int size = arrayList.size();
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        ci7 ci7Var = (ci7) obj;
                        if (ci7Var.R) {
                            eg2Var.rb.j1(ci7Var);
                            break;
                        }
                    }
                }
            }
            if ((!fi7.d5(eg2Var.W5.k) || eg2Var.W5.s4() || (eg2Var.W5.U3() && MediaController.x().H(eg2Var.W5))) && eg2Var.L4.g(null, i, bundle)) {
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
        eg2Var = this;
        if (!fi7.d5(eg2Var.W5.k)) {
        }
        return true;
    }

    public final int q0(fi7 fi7Var, ai7 ai7Var, boolean z) {
        ai7 ai7Var2 = ai7Var;
        sf2 sf2Var = this.X0;
        sf2Var.s0 = true;
        sf2 sf2Var2 = this.I7;
        sf2Var2.s0 = true;
        ImageReceiver imageReceiver = this.b8;
        imageReceiver.s0 = true;
        ImageReceiver imageReceiver2 = this.N7;
        imageReceiver2.s0 = true;
        int i = 0;
        if (ai7Var2 != null) {
            ArrayList arrayList = ai7Var2.d;
            if (arrayList.size() != 1) {
                if (arrayList.size() != ai7Var2.f.size()) {
                    ai7Var2.a();
                }
                this.ie = 0;
                int i2 = 0;
                while (i < arrayList.size()) {
                    fi7 fi7Var2 = (fi7) arrayList.get(i);
                    xh7 e = ai7Var2.e(fi7Var2);
                    if (e != null && (e.l & 1) != 0) {
                        K3(fi7Var2, ai7Var2, false, false, false, false);
                        if (z && !TextUtils.isEmpty(this.v3)) {
                            i4();
                            this.ie = (int) (i2 + this.z3);
                            this.je = this.s3;
                        }
                        i2 = this.y0 + this.A0 + i2;
                    }
                    i++;
                    ai7Var2 = ai7Var;
                }
                return i2;
            }
        }
        K3(fi7Var, ai7Var, false, false, false, false);
        sf2Var.s0 = false;
        sf2Var2.s0 = false;
        imageReceiver.s0 = false;
        imageReceiver2.s0 = false;
        i4();
        return this.y0 + this.A0;
    }

    public final void q1(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.q1(android.graphics.Canvas):void");
    }

    public final boolean q2() {
        fi7 fi7Var = this.W5;
        if ((fi7Var != null && fi7Var.B2()) || this.S5) {
            return true;
        }
        return false;
    }

    public final fh7 q3(String str) {
        ?? r1;
        int i;
        int i2;
        boolean o;
        int i3;
        Integer valueOf;
        fh7 fh7Var = (fh7) f2(str);
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.a4() && b3()) {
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
            h8c h8cVar = this.pc;
            int i5 = hpd.c[0];
            if (h8cVar != null) {
                i2 = h8cVar.j(i5);
            } else {
                i2 = l8c.dm.get(i5);
            }
            if (i2 == 0) {
                valueOf = null;
            } else {
                if (h8cVar != null) {
                    o = h8cVar.a();
                } else {
                    o = l8c.I.o();
                }
                int b = hpd.b(h8cVar, true);
                if (o) {
                    i3 = -16777216;
                } else {
                    i3 = -1;
                }
                int s = l8c.s(i3, b);
                if (r1 != 0) {
                    s = l8c.s(s, l8c.u0(l8c.Mc, h8cVar));
                }
                valueOf = Integer.valueOf(s);
            }
            if (valueOf != null) {
                fh7[] fh7VarArr = this.Bc;
                if (fh7VarArr == null) {
                    fh7VarArr = new fh7[4];
                    this.Bc = fh7VarArr;
                }
                if (i != 0) {
                    i4 = 2;
                }
                int i6 = i4 + r1;
                if (fh7VarArr[i6] == null) {
                    fh7VarArr[i6] = new fh7(i, true, r1, this.pc);
                }
                fh7 fh7Var2 = this.Bc[i6];
                fh7Var2.w = valueOf;
                return fh7Var2;
            }
        }
        return fh7Var;
    }

    public final p6a q4() {
        n7a roundVideoTimeline;
        long j;
        int i;
        iz izVar;
        if (!this.Xb || (roundVideoTimeline = getRoundVideoTimeline()) == null) {
            return null;
        }
        if (this.ea == null) {
            this.ea = new p6a();
        }
        if (MediaController.x().H(this.W5) && (izVar = MediaController.x().P0) != null && izVar.d && (!this.W5.f5() || this.Lb.c >= 1.0f)) {
            j = MediaController.x().A(this.W5);
        } else {
            j = -1;
        }
        if (j < 0) {
            ho l = this.X0.l();
            if (l != null) {
                eo eoVar = l.n;
                if (eoVar != null) {
                    i = eoVar.e;
                } else {
                    i = -1;
                }
                j = i;
            } else {
                j = 0;
            }
        }
        this.ea.f(roundVideoTimeline, Math.max(0L, j));
        return this.ea;
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && imageReceiver == this.X0 && fi7Var.T2()) {
            this.rb.S(this.W5);
        }
    }

    public final void r0(eg2 eg2Var) {
        if (eg2Var == null) {
            return;
        }
        eg2Var.l6 = this.l6;
        eg2Var.y6 = this.y6;
        eg2Var.n6 = this.n6;
        eg2Var.o6 = this.o6;
        eg2Var.p6 = this.p6;
        eg2Var.q6 = this.q6;
        eg2Var.r6 = this.r6;
        eg2Var.s6 = this.s6;
        eg2Var.t6 = this.t6;
        eg2Var.u6 = this.u6;
        eg2Var.v6 = this.v6;
        eg2Var.w6 = this.w6;
        eg2Var.z6 = this.z6;
        eg2Var.A6 = this.A6;
        eg2Var.B6 = this.B6;
        eg2Var.e7 = this.e7;
        eg2Var.f7 = this.f7;
        eg2Var.g7 = this.g7;
        eg2Var.h7 = this.h7;
        eg2Var.i7 = this.i7;
    }

    public void r1(Canvas canvas, float f, Integer num) {
        boolean z;
        boolean z2 = this.Xb;
        float f2 = 1.0f;
        qm9 qm9Var = this.R;
        if (z2) {
            qm9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        if (this.b5 && t2()) {
            if (qm9Var.a > 0.0f) {
                P3();
            }
            if (getAlpha() * f != 1.0f) {
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas.saveLayerAlpha(rectF, (int) (getAlpha() * f * 255.0f), 31);
                z = true;
            } else {
                z = false;
            }
            int i = (qm9Var.a > 0.0f ? 1 : (qm9Var.a == 0.0f ? 0 : -1));
            lg2 lg2Var = this.Hb;
            if (i <= 0 && lg2Var.x0 && this.O == null && !this.Xb) {
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + lg2Var.j0);
                qm9Var.A = 0.0f;
                qm9Var.B = false;
                if (lg2Var.h) {
                    f2 = lg2Var.N1;
                }
                qm9Var.d(canvas, f2, num);
                canvas.restore();
            } else {
                qm9Var.A = 0.0f;
                qm9Var.B = false;
                if (lg2Var.h) {
                    f2 = lg2Var.N1;
                }
                qm9Var.d(canvas, f2, num);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public final boolean r2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.r2():boolean");
    }

    public final void r3() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.C2 != null) {
            for (int i = 0; i < this.W5.C2.size(); i++) {
                ci7 ci7Var = (ci7) this.W5.C2.get(i);
                l4a l4aVar = ci7Var.W;
                if (l4aVar != null) {
                    l4aVar.setCallback(this);
                    ci7Var.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (this.s3 != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                ci7 ci7Var2 = (ci7) this.s3.f.get(i2);
                l4a l4aVar2 = ci7Var2.W;
                if (l4aVar2 != null) {
                    l4aVar2.setCallback(this);
                    ci7Var2.W.setState(StateSet.NOTHING);
                }
            }
        }
        if (B2()) {
            invalidate();
        }
    }

    public final void r4(fi7 fi7Var) {
        String str;
        CharSequence concat;
        int i;
        if (fi7Var != null && fi7Var.A5()) {
            int i2 = 0;
            if (!fi7Var.w4()) {
                concat = null;
            } else {
                TLRPC.Message message = fi7Var.k;
                int i3 = message.ttl;
                if (i3 == Integer.MAX_VALUE) {
                    if (fi7Var.d3 == null) {
                        fi7Var.d3 = new SpannableString("v");
                        pr2 pr2Var = new pr2(2131231993, 0);
                        pr2Var.r = -cn.M(3.0f);
                        pr2Var.I = cn.M(13.0f);
                        SpannableString spannableString = fi7Var.d3;
                        spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
                    }
                    concat = TextUtils.concat(fi7Var.d3, "1");
                } else {
                    int i4 = message.destroyTime;
                    if (i4 != 0) {
                        i3 = Math.max(0, i4 - ConnectionsManager.getInstance(fi7Var.K1).getCurrentTime());
                    }
                    if (i3 < 60) {
                        str = ds1.o(i3, "s");
                    } else {
                        str = (i3 / 60) + "m";
                    }
                    if (fi7Var.e3 == null) {
                        fi7Var.e3 = new SpannableString("p");
                        pr2 pr2Var2 = new pr2(2131232580, 0);
                        pr2Var2.r = cn.M(1.0f);
                        pr2Var2.I = cn.M(13.0f);
                        SpannableString spannableString2 = fi7Var.e3;
                        spannableString2.setSpan(pr2Var2, 0, spannableString2.length(), 33);
                    }
                    concat = TextUtils.concat(fi7Var.e3, str);
                }
            }
            CharSequence charSequence = concat;
            if (charSequence != null) {
                if (charSequence instanceof String) {
                    int ceil = (int) Math.ceil(l8c.w2.measureText((String) charSequence));
                    this.I3 = ceil;
                    this.D3 = new StaticLayout(TextUtils.ellipsize(charSequence, l8c.w2, ceil, TextUtils.TruncateAt.END), l8c.w2, this.I3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    TextPaint textPaint = l8c.x2;
                    if (getMeasuredWidth() > 0) {
                        i = getMeasuredWidth();
                    } else {
                        i = 9999;
                    }
                    StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    this.D3 = staticLayout;
                    if (staticLayout.getLineCount() > 0) {
                        i2 = (int) this.D3.getLineWidth(0);
                    }
                    this.I3 = i2;
                }
                invalidate();
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.F0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void s(org.telegram.messenger.ImageReceiver r5, boolean r6, boolean r7, boolean r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.s(org.telegram.messenger.ImageReceiver, boolean, boolean, boolean):void");
    }

    public final void s0(eg2 eg2Var) {
        x8b x8bVar;
        if (eg2Var != null && (x8bVar = eg2Var.pa) != null) {
            int i = (Integer) x8bVar.k.get(eg2Var);
            if (i == null) {
                i = 0;
            }
            this.qa = i;
            x8b x8bVar2 = this.pa;
            if (x8bVar2 != null) {
                x8bVar2.k.put(this, i);
            }
        }
    }

    public final boolean s1(Canvas canvas) {
        boolean z = this.Xb;
        float f = 1.0f;
        qm9 qm9Var = this.R;
        if (z) {
            qm9Var.a = 1.0f - getVideoTranscriptionProgress();
        }
        boolean z2 = false;
        if (!this.b5 || !t2()) {
            return false;
        }
        if (qm9Var.a > 0.0f) {
            P3();
        }
        if (getAlpha() * 1.0f != 1.0f) {
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.saveLayerAlpha(rectF, (int) (getAlpha() * 255.0f), 31);
            z2 = true;
        }
        int i = (qm9Var.a > 0.0f ? 1 : (qm9Var.a == 0.0f ? 0 : -1));
        lg2 lg2Var = this.Hb;
        if (i <= 0 && lg2Var.x0 && this.O == null && !this.Xb) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), getBackgroundDrawableBottom() + lg2Var.j0);
            if (lg2Var.h) {
                f = lg2Var.N1;
            }
            qm9Var.e(canvas, f);
            canvas.restore();
        } else {
            if (lg2Var.h) {
                f = lg2Var.N1;
            }
            qm9Var.e(canvas, f);
        }
        if (z2) {
            canvas.restore();
        }
        return true;
    }

    public final boolean s2() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.s2():boolean");
    }

    public final void s3() {
        yf2 yf2Var = this.Wc;
        if (yf2Var != null) {
            l4a l4aVar = yf2Var.r;
            if (l4aVar != null) {
                l4aVar.setState(StateSet.NOTHING);
            }
            this.Wc.e.c(false);
            this.Wc = null;
            invalidate();
        }
    }

    public final void s4() {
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
        if (this.U1) {
            i = 10;
        } else {
            i = 0;
        }
        int i10 = -cn.M(i + 92);
        int j2 = j2(this.M4);
        lg2 lg2Var = this.Hb;
        boolean z = lg2Var.x0;
        tf2 tf2Var = this.J4;
        gha ghaVar = this.K4;
        float f2 = 10.0f;
        if (z && ((b = this.P1) == 3 || b == 7)) {
            int min = Math.min(j2, this.j7);
            int min2 = Math.min(j2, (int) ((this.j7 - lg2Var.l0) + lg2Var.m0));
            int min3 = Math.min(j2, (int) ((this.j7 - lg2Var.h0) + lg2Var.i0));
            if (this.Xb && !this.O6) {
                min3 = (int) ((getVideoTranscriptionProgress() * cn.M(8.0f)) + min3);
                min2 += cn.M(8.0f);
            }
            if (lg2Var.l0 == 0.0f && lg2Var.m0 == 0.0f) {
                min2 = min3;
            }
            if (ghaVar != null) {
                if (lg2Var.q1) {
                    int M = (min3 + i10) - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    int M2 = M - cn.M(f2);
                    int M3 = cn.M(30.0f);
                    int i11 = min + i10;
                    if (!this.O4) {
                        i8 = -cn.M(34.0f);
                    } else {
                        i8 = 0;
                    }
                    int i12 = i11 + i8;
                    int i13 = min2 + i10;
                    if (this.O4) {
                        i9 = -cn.M(34.0f);
                    } else {
                        i9 = 0;
                    }
                    ghaVar.h(M2, M3, i12, i13 + i9);
                } else {
                    int M4 = (min3 + i10) - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress()));
                    if (!this.U1) {
                        f2 = 0.0f;
                    }
                    ghaVar.h(M4 - cn.M(f2), cn.M(30.0f), (min + i10) - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress())), (min2 + i10) - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress())));
                }
            }
            if (tf2Var != null) {
                int useTranscribeButtonProgress = min3 - ((int) (getUseTranscribeButtonProgress() * cn.M(34.0f)));
                if (this.P1 == 5) {
                    i6 = 65;
                } else {
                    i6 = 72;
                }
                if (this.U1) {
                    i7 = 20;
                } else {
                    i7 = 0;
                }
                tf2Var.h(useTranscribeButtonProgress - cn.M(i6 + i7), cn.M(30.0f));
                return;
            }
            return;
        }
        int min4 = Math.min(j2, this.j7);
        if (ghaVar != null) {
            int i14 = i10 + min4;
            if (lg2Var.q1) {
                int M5 = i14 - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress()));
                if (this.U1) {
                    f = 10.0f;
                } else {
                    f = 0.0f;
                }
                int M6 = M5 - cn.M(f);
                int M7 = cn.M(30.0f);
                if (!this.O4) {
                    i4 = -cn.M(34.0f);
                } else {
                    i4 = 0;
                }
                int i15 = i4 + i14;
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M8 = i15 - cn.M(f2);
                if (this.O4) {
                    i5 = -cn.M(34.0f);
                } else {
                    i5 = 0;
                }
                ghaVar.h(M6, M7, M8, i14 + i5);
            } else {
                int M9 = i14 - ((int) (cn.M(34.0f) * getUseTranscribeButtonProgress()));
                if (!this.U1) {
                    f2 = 0.0f;
                }
                int M10 = M9 - cn.M(f2);
                ghaVar.h(M10, cn.M(30.0f), M10, M10);
            }
        }
        if (tf2Var != null) {
            int useTranscribeButtonProgress2 = min4 - ((int) (getUseTranscribeButtonProgress() * cn.M(34.0f)));
            if (this.P1 == 5) {
                i2 = 65;
            } else {
                i2 = 72;
            }
            if (this.U1) {
                i3 = 20;
            } else {
                i3 = 0;
            }
            tf2Var.h(useTranscribeButtonProgress2 - cn.M(i2 + i3), cn.M(30.0f));
        }
    }

    public void setAllowAssistant(boolean z) {
        this.S6 = z;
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
        if (this.Fb) {
            this.Gb = f;
            invalidate();
        } else {
            super.setAlpha(f);
        }
        xh7 xh7Var = this.O;
        if ((xh7Var != null && (xh7Var.c != 0 || xh7Var.a != 0)) || ((this.x && !fi7.d5(this.W5.k)) || this.Y7 == null || this.Z7 == null)) {
            xh7 xh7Var2 = this.O;
            if (xh7Var2 != null) {
                int i = xh7Var2.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return;
                }
            }
            this.R.getClass();
        }
        invalidate();
    }

    public void setAnimationOffsetX(float f) {
        if (this.le != f) {
            this.le = f;
            v4();
        }
    }

    public void setAvatar(fi7 fi7Var) {
        if (fi7Var != null) {
            if (!this.M6 && !n2() && !m2()) {
                this.Ka = null;
                return;
            }
            Drawable drawable = fi7Var.n2;
            sf2 sf2Var = this.I7;
            if (drawable != null) {
                sf2Var.f0(drawable);
                return;
            }
            TLRPC.User user = this.Ia;
            le0 le0Var = this.J7;
            if (user != null) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                if (userProfilePhoto != null) {
                    this.Ka = userProfilePhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                le0Var.q(user);
                sf2Var.U(this.Ia, le0Var, null, ol6.e(360928), 1, false);
                return;
            }
            TLRPC.Chat chat = this.Ja;
            if (chat != null) {
                TLRPC.ChatPhoto chatPhoto = chat.photo;
                if (chatPhoto != null) {
                    this.Ka = chatPhoto.photo_small;
                } else {
                    this.Ka = null;
                }
                if (chat.signature_profiles && fi7.E0(fi7Var.k) != 1271266957) {
                    long n = km3.n(fi7Var.k.from_id);
                    int i = (n > 0L ? 1 : (n == 0L ? 0 : -1));
                    int i2 = fi7Var.K1;
                    if (i >= 0) {
                        TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(n));
                        le0Var.q(a2);
                        sf2Var.T(a2, le0Var, null);
                        return;
                    }
                    TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-n));
                    le0Var.p(N0);
                    sf2Var.T(N0, le0Var, null);
                    return;
                }
                le0Var.p(this.Ja);
                sf2Var.T(this.Ja, le0Var, null);
            } else if (fi7Var.C4()) {
                TLRPC.Photo photo = fi7Var.V0;
                if (photo != null) {
                    sf2Var.c0(xz5.i(ok4.y(photo.sizes, cn.M(50.0f), false, null, true), fi7Var.V0), "50_50", le0Var, null, null, 0);
                }
            } else {
                this.Ka = null;
                le0Var.j(fi7Var.d1(), null, null, null);
                sf2Var.c0(null, null, le0Var, null, null, 0);
            }
        }
    }

    public void setBackgroundTopY(boolean r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.setBackgroundTopY(boolean):void");
    }

    public void setCompactAfterOwn(boolean z) {
        this.se = z;
    }

    public void setCompactAfterService(boolean z) {
        this.te = z;
    }

    public void setCompactAfterUnread(boolean z) {
        this.ue = z;
    }

    public void setDelegate(xf2 xf2Var) {
        this.rb = xf2Var;
    }

    public void setDrawSelectionBackground(boolean z) {
        if (this.n1 != z) {
            this.n1 = z;
            invalidate();
        }
    }

    public void setEnterTransitionInProgress(boolean z) {
        this.x = z;
        invalidate();
    }

    public void setFullyDraw(boolean z) {
        this.N0 = z;
    }

    public void setHideSideButtonByQuickShare(boolean z) {
        if (this.Y8 != z) {
            this.Y8 = z;
            boolean z2 = this.h6;
            this.h6 = true;
            invalidate();
            this.h6 = z2;
        }
    }

    public void setHighlighted(boolean z) {
        if (this.D6 != z) {
            this.D6 = z;
            if (z) {
                this.u3 = null;
                this.E6 = false;
                this.F6 = 0;
            } else {
                this.H6 = System.currentTimeMillis();
                this.E6 = true;
                this.F6 = 300;
            }
            o4();
            if (this.I4) {
                this.K4.o = J2();
            } else {
                this.J4.p = J2();
            }
            invalidate();
            if (getParent() != null) {
                ((View) getParent()).invalidate();
            }
        }
    }

    public void setImageCoords(RectF rectF) {
        J3(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public void setInstantButtonPressed(boolean z) {
        v71 v71Var = this.K2;
        if (v71Var == null) {
            v71Var = new v71(this);
            this.K2 = v71Var;
        }
        this.J2 = z;
        v71Var.c(z);
    }

    public void setInvalidateListener(Runnable runnable) {
        this.od = runnable;
    }

    public void setInvalidateSpoilersParent(boolean z) {
        this.q0 = z;
    }

    public void setInvalidatesParent(boolean z) {
        this.h6 = z;
    }

    public void setIsUpdating(boolean z) {
        this.S0 = true;
    }

    public void setMessageObjectInternal(defpackage.fi7 r66) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.setMessageObjectInternal(fi7):void");
    }

    public void setOverrideInvalidate(Runnable runnable) {
        this.nd = runnable;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        o4();
        if (this.I4) {
            this.K4.o = J2();
        } else {
            this.J4.p = J2();
        }
        invalidate();
    }

    public void setResourcesProvider(h8c h8cVar) {
        this.pc = h8cVar;
        this.Q.b = h8cVar;
        RadialProgress2 radialProgress2 = this.T0;
        if (radialProgress2 != null) {
            radialProgress2.F = h8cVar;
        }
        RadialProgress2 radialProgress22 = this.U0;
        if (radialProgress22 != null) {
            radialProgress22.F = h8cVar;
        }
        h6a h6aVar = this.j3;
        if (h6aVar != null) {
            h6aVar.n = h8cVar;
        }
    }

    public void setScrimBlockBounds(RectF rectF) {
        this.ne = rectF;
    }

    @Override
    public void setScrimHidden(boolean z) {
        rl4.b(this, z);
    }

    public void setScrimReaction(Integer num) {
        this.R.z = num;
    }

    public void setSelectedBackgroundProgress(float f) {
        this.yb = f;
        invalidate();
    }

    public void setShowTopic(boolean z) {
        if (this.vd != z) {
            this.vd = z;
            y2();
            invalidate();
        }
    }

    public void setSlidingOffset(float f) {
        if (this.ke != f) {
            this.ke = f;
            v4();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.sc;
            if (i >= arrayList.size()) {
                break;
            }
            ((y8b) arrayList.get(i)).invalidateSelf();
            i++;
        }
        di7 di7Var = this.s3;
        if (di7Var != null && di7Var.f != null) {
            for (int i2 = 0; i2 < this.s3.f.size(); i2++) {
                ci7 ci7Var = (ci7) this.s3.f.get(i2);
                for (int i3 = 0; i3 < ci7Var.y.size(); i3++) {
                    ((y8b) ci7Var.y.get(i3)).invalidateSelf();
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            for (int i4 = 0; i4 < getMessageObject().C2.size(); i4++) {
                ci7 ci7Var2 = (ci7) getMessageObject().C2.get(i4);
                for (int i5 = 0; i5 < ci7Var2.y.size(); i5++) {
                    ((y8b) ci7Var2.y.get(i5)).invalidateSelf();
                }
            }
        }
    }

    public void setTimeAlpha(float f) {
        this.q4 = f;
    }

    @Override
    public void setTranslationX(float f) {
        super.setTranslationX(f);
    }

    public final boolean t() {
        if (this.W5.C2() && !this.W5.O0 && this.la == 0.0f && this.Y0.m() != null) {
            return false;
        }
        return true;
    }

    public final void t0(eg2 eg2Var) {
        eg2Var.T3(this.ad, this.cd, this.dd, this.ed, this.fd, this.O0, this.P0, this.Cb, this.Db, this.bd);
    }

    public final void t1(Canvas canvas, t2a t2aVar, float f, ColorFilter colorFilter) {
        Canvas canvas2;
        int save;
        if (t2aVar != null && f > 0.0f && t2aVar.B()) {
            if (f < 1.0f) {
                canvas2 = canvas;
                save = canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
            } else {
                canvas2 = canvas;
                save = canvas2.save();
            }
            canvas2.translate(this.r0, this.x0);
            t2aVar.i(canvas2, colorFilter);
            canvas2.restoreToCount(save);
        }
    }

    public final boolean t2() {
        fi7 fi7Var = this.W5;
        if (fi7Var != null && fi7Var.c6()) {
            xh7 xh7Var = this.O;
            if (xh7Var != null) {
                int i = xh7Var.l;
                if ((i & 8) == 0 || (i & 1) == 0) {
                    return false;
                }
            }
            this.R.getClass();
            return true;
        }
        return false;
    }

    public final void t3() {
        fg2 fg2Var = this.z2;
        if (fg2Var != null) {
            fg2Var.h = false;
        }
        v71 v71Var = this.fb;
        if (v71Var != null) {
            v71Var.c(false);
        }
        Drawable drawable = this.M2[0];
        if (drawable != null) {
            drawable.setState(StateSet.NOTHING);
        }
        fg2 fg2Var2 = this.z2;
        if (fg2Var2 != null && fg2Var2.g != null) {
            for (int i = 0; i < this.z2.g.size(); i++) {
                zf2 zf2Var = (zf2) this.z2.g.get(i);
                v71 v71Var2 = zf2Var.f;
                if (v71Var2 != null) {
                    v71Var2.c(false);
                }
                l4a l4aVar = zf2Var.g;
                if (l4aVar != null) {
                    l4aVar.setState(StateSet.NOTHING);
                }
            }
        }
    }

    public final void t4() {
        char c;
        int M;
        int extraTextX;
        int i;
        int M2;
        int i2;
        if (getDelegate() != null && getDelegate().h2() != null && getDelegate().h2().y(this.W5)) {
            n6c h2 = getDelegate().h2();
            int i3 = 0;
            if (h2.q0) {
                c = 2;
            } else if (h2.s0) {
                c = 3;
            } else if (h2.u0) {
                c = 4;
            } else if (l2()) {
                c = 1;
            } else {
                c = 0;
            }
            if (c == 2) {
                if (this.W1) {
                    i2 = this.s0 - cn.M(10.0f);
                } else {
                    boolean z = this.X1;
                    int i4 = this.s0;
                    if (z) {
                        M2 = cn.M(1.0f);
                    } else {
                        M2 = cn.M(1.0f);
                    }
                    i2 = M2 + i4;
                }
                getDelegate().h2().b0(cn.M(10.0f) + i2 + this.d2, this.b2);
            } else if (c == 1) {
                i4();
                getDelegate().h2().b0((int) this.y3, (int) this.z3);
            } else if (c == 3) {
                ai7 ai7Var = this.N;
                if (ai7Var != null && !ai7Var.i) {
                    i = (int) this.y3;
                } else {
                    float f = 12.0f;
                    if (this.W5.a4()) {
                        i = getExtraTextX() + cn.M(12.0f) + this.V6;
                        if (this.W5.D == 19) {
                            i -= Math.max(0, (cn.M(14.0f) + (Math.max(this.f8, this.h8) + i)) - cn.q.x);
                        }
                    } else {
                        boolean z2 = this.I6;
                        int i5 = this.V6;
                        if (z2) {
                            M = cn.M(12.0f) + i5;
                            extraTextX = getExtraTextX();
                        } else {
                            if (!this.M) {
                                f = 18.0f;
                            }
                            M = cn.M(f) + i5;
                            extraTextX = getExtraTextX();
                        }
                        i = M + extraTextX;
                    }
                }
                int M3 = ((int) (i + this.Hb.h0)) - cn.M(1.33f);
                int i6 = this.u0;
                i4();
                n6c h22 = getDelegate().h2();
                int M4 = cn.M(10.0f) + M3;
                gg2 gg2Var = this.v0;
                if (gg2Var != null) {
                    i3 = gg2Var.o;
                }
                h22.b0(M4 - i3, cn.M(22.0f) + i6);
            } else {
                getDelegate().h2().b0(this.r0, this.x0);
            }
        }
    }

    public final void u() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.u():void");
    }

    public final void u0() {
        if (this.s7 == null) {
            this.s7 = new ImageReceiver[3];
            this.t7 = new le0[3];
            this.u7 = new boolean[3];
            int i = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = this.s7;
                if (i < imageReceiverArr.length) {
                    imageReceiverArr[i] = new ImageReceiver(this);
                    this.s7[i].p0(cn.M(12.0f));
                    this.t7[i] = new le0((h8c) null);
                    this.t7[i].s(cn.M(18.0f));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void u1(Canvas canvas) {
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        char c;
        char c2;
        float f4;
        float f5;
        float f6;
        float f7;
        int alpha;
        float f8;
        float f9;
        float f10;
        float f11;
        sf2 sf2Var;
        float f12;
        Path path;
        u8g u8gVar;
        if (this.Yb) {
            f = cn.M(4.0f);
        } else {
            f = 0.0f;
        }
        if (MediaController.x().H(this.W5) && MediaController.x().G()) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.gc) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f13 = this.ac;
        if (z) {
            if (f13 != 1.0f) {
                float f14 = f13 + 0.07272727f;
                this.ac = f14;
                if (f14 > 1.0f) {
                    this.ac = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f13 != 0.0f) {
            float f15 = f13 - 0.10666667f;
            this.ac = f15;
            if (f15 < 0.0f) {
                this.ac = 0.0f;
            } else {
                invalidate();
            }
        }
        float f16 = this.bc;
        if (z2) {
            if (f16 != 1.0f) {
                float f17 = f16 + 0.10666667f;
                this.bc = f17;
                if (f17 > 1.0f) {
                    this.bc = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f16 != 0.0f) {
            float f18 = f16 - 0.10666667f;
            this.bc = f18;
            if (f18 < 0.0f) {
                this.bc = 0.0f;
            } else {
                invalidate();
            }
        }
        if (z) {
            f2 = cn.H.getInterpolation(this.ac);
        } else {
            f2 = this.ac;
        }
        lg2 lg2Var = this.Hb;
        if (lg2Var.n2) {
            boolean z3 = this.Yb;
            float f19 = lg2Var.N1;
            if (!z3) {
                f19 = 1.0f - f19;
            }
            f = cn.M(4.0f) * f19;
        }
        float M = (cn.M(16.0f) * f2) + f;
        p6a q4 = q4();
        float O = cn.O(1.5f) + M;
        int i = (this.ac > 0.0f ? 1 : (this.ac == 0.0f ? 0 : -1));
        sf2 sf2Var2 = this.X0;
        if (i > 0) {
            float f20 = sf2Var2.Q0;
            float f21 = f20 / 2.0f;
            if (q4 != null) {
                c2 = 1;
                path = q4.e(sf2Var2.O0, sf2Var2.P0, f20);
            } else {
                c2 = 1;
                path = null;
            }
            u8g u8gVar2 = l8c.mm;
            if (u8gVar2 == null) {
                ?? obj = new Object();
                f4 = 1.5f;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 100.0f, new int[]{0, 0, or2.p(-16777216, 40)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
                obj.b = radialGradient;
                Paint paint = new Paint();
                obj.c = paint;
                c = 0;
                obj.d = new Matrix();
                paint.setShader(radialGradient);
                l8c.mm = obj;
                u8gVar = obj;
            } else {
                c = 0;
                f4 = 1.5f;
                u8gVar = u8gVar2;
            }
            float q = sf2Var2.q();
            float r = sf2Var2.r();
            float f22 = this.ac;
            f5 = 0.10666667f;
            Paint paint2 = (Paint) u8gVar.c;
            f7 = 2.0f;
            Matrix matrix = (Matrix) u8gVar.d;
            f3 = 0.0f;
            f6 = 1.0f;
            int i2 = ((int) q) + (((int) r) << 12) + (((int) f21) << 24);
            if (i2 != u8gVar.a) {
                u8gVar.a = i2;
                matrix.reset();
                float f23 = f21 / 100.0f;
                matrix.setTranslate(q, r);
                matrix.preScale(f23, f23);
                ((RadialGradient) u8gVar.b).setLocalMatrix(matrix);
            }
            paint2.setAlpha((int) (f22 * 255.0f));
            if (path != null) {
                canvas.drawPath(path, paint2);
            } else {
                canvas.drawCircle(q, r, f21, paint2);
            }
        } else {
            f3 = 0.0f;
            c = 0;
            c2 = 1;
            f4 = 1.5f;
            f5 = 0.10666667f;
            f6 = 1.0f;
            f7 = 2.0f;
        }
        float O2 = cn.O(f4) + sf2Var2.O0 + M;
        float O3 = cn.O(f4) + sf2Var2.P0 + M;
        float v = (sf2Var2.v() - cn.O(f4)) - M;
        float w = (sf2Var2.w() - cn.O(f4)) - M;
        RectF rectF = this.i4;
        rectF.set(O2, O3, v, w);
        if (this.Zb == f6 && (this.U1 || getVideoTranscriptionProgress() <= f3)) {
            alpha = -1;
        } else {
            alpha = l8c.e2.getAlpha();
            Paint paint3 = l8c.e2;
            float f24 = this.Zb;
            if (!this.U1) {
                f8 = f6 - getVideoTranscriptionProgress();
            } else {
                f8 = f6;
            }
            paint3.setAlpha((int) (f24 * f8 * alpha));
        }
        t0d t0dVar = this.nc;
        if (t0dVar != null && t0dVar.j) {
            float f25 = sf2Var2.O0;
            float f26 = sf2Var2.P0;
            t0dVar.setBounds((int) f25, (int) f26, (int) (f25 + sf2Var2.Q0), (int) (f26 + sf2Var2.R0));
            this.nc.draw(canvas);
        }
        int alpha2 = l8c.e2.getAlpha();
        float strokeWidth = l8c.e2.getStrokeWidth();
        if (this.Zb == f6) {
            f9 = this.W5.b0;
        } else {
            f9 = this.jc;
        }
        if (f2 > f3) {
            float width = rectF.width() / f7;
            l8c.e2.setStrokeWidth((0.5f * strokeWidth * this.ac) + strokeWidth);
            l8c.e2.setAlpha((int) (alpha2 * this.ac * 0.3f));
            if (q4 != null) {
                float f27 = sf2Var2.O0;
                float f28 = sf2Var2.P0;
                float f29 = sf2Var2.Q0;
                o6a o6aVar = q4.k;
                sf2Var = sf2Var2;
                o6aVar.a(q4.a.a, f27, f28, f29, O);
                canvas.drawPath(o6aVar.a, l8c.e2);
            } else {
                sf2Var = sf2Var2;
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), width, l8c.e2);
            }
            l8c.e2.setAlpha(alpha2);
            if (q4 != null) {
                o6a o6aVar2 = q4.k;
                o6aVar2.a(q4.a.a, sf2Var.O0, sf2Var.P0, sf2Var.Q0, O);
                f10 = O;
                float[] fArr = o6aVar2.b;
                float floor = (f9 - ((float) Math.floor(f9))) * 512.0f;
                int i3 = (int) floor;
                float f30 = floor - i3;
                int i4 = (i3 + 384) % 512;
                int i5 = i4 << 1;
                float f31 = fArr[i5];
                int i6 = ((i4 + 1) % 512) << 1;
                float z4 = rl4.z(fArr[i6], f31, f30, f31);
                float[] fArr2 = this.ga;
                fArr2[c] = z4;
                float f32 = fArr[i5 + 1];
                float z5 = rl4.z(fArr[i6 + 1], f32, f30, f32);
                fArr2[c2] = z5;
                this.ec = z4;
                this.fc = z5;
            } else {
                f10 = O;
                double d = ((-360.0f) * f9) + 180.0f;
                double d2 = width;
                this.ec = (float) ((Math.sin(Math.toRadians(d)) * d2) + rectF.centerX());
                this.fc = (float) ((Math.cos(Math.toRadians(d)) * d2) + rectF.centerY());
            }
            l8c.g2.setColor(-1);
            Paint paint4 = l8c.g2;
            float f33 = f6;
            float min = Math.min(f33, f2) * 255.0f;
            if (!this.U1) {
                f12 = f33 - getVideoTranscriptionProgress();
            } else {
                f12 = 1.0f;
            }
            paint4.setAlpha((int) (min * f12));
            canvas.drawCircle(this.ec, this.fc, (cn.M(3.0f) * this.bc) + (cn.M(5.0f) * f2) + cn.M(3.0f), l8c.g2);
        } else {
            f10 = O;
        }
        float f34 = this.ic;
        if (f34 != f3) {
            float f35 = f34 - f5;
            this.ic = f35;
            if (f35 < f3) {
                f11 = f3;
                this.ic = f11;
            } else {
                f11 = f3;
                invalidate();
            }
        } else {
            f11 = f3;
        }
        if (this.ic != f11) {
            if (alpha == -1) {
                alpha = l8c.e2.getAlpha();
            }
            float f36 = alpha2;
            l8c.e2.setAlpha((int) ((1.0f - this.ic) * f36));
            v1(canvas, q4, f10, f9);
            l8c.e2.setAlpha((int) (f36 * this.ic));
            v1(canvas, q4, f10, this.hc);
        } else {
            v1(canvas, q4, f10, f9);
        }
        if (alpha != -1) {
            l8c.e2.setAlpha(alpha);
        }
        l8c.e2.setStrokeWidth(strokeWidth);
    }

    public final boolean u2() {
        int selectionOverlayColor = getSelectionOverlayColor();
        if (selectionOverlayColor != 0 && selectionOverlayColor != -65536) {
            return true;
        }
        return false;
    }

    public final void u3(int i) {
        sj6 sj6Var;
        sj6 sj6Var2 = this.A4;
        if (i != -1) {
            Integer valueOf = Integer.valueOf(i);
            for (int i2 = 0; i2 < sj6Var2.a; i2++) {
                if (((Pair) ((ArrayList) sj6Var2.e).get(i2)).second == valueOf) {
                    sj6Var2.k(i2);
                }
            }
        } else {
            sj6Var2.e(true);
        }
        gg2 gg2Var = this.v0;
        if (gg2Var != null && (sj6Var = gg2Var.i) != null) {
            sj6Var.e(true);
        }
        this.w4 = null;
        gg2 gg2Var2 = this.v0;
        if (gg2Var2 != null) {
            gg2Var2.j = null;
        }
        if (this.x4 != null) {
            if (this.B4 == i || i == -1) {
                this.x4 = null;
                this.B4 = -1;
                this.Cc = false;
                this.Dc = false;
                invalidate();
            }
        }
    }

    public final void u4(int i, int i2) {
        ArrayList arrayList;
        di7 di7Var = this.s3;
        lg2 lg2Var = this.Hb;
        if (di7Var != null && (arrayList = di7Var.f) != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ci7 ci7Var = (ci7) obj;
                ArrayList arrayList2 = ci7Var.y;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    ((y8b) obj2).i((i - ci7Var.r(this.s3.f, lg2Var)) - this.y3, getWidth(), (i2 - ci7Var.r(this.s3.f, lg2Var)) - this.z3);
                }
            }
        }
        StaticLayout staticLayout = this.Z7;
        if (staticLayout != null) {
            float height = (-this.d8) - staticLayout.getHeight();
            ArrayList arrayList3 = this.sc;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((y8b) obj3).i(i + height, getWidth(), i2 + height);
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList4 = getMessageObject().C2;
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList4.get(i6);
                i6++;
                ci7 ci7Var2 = (ci7) obj4;
                ArrayList arrayList5 = ci7Var2.y;
                int size5 = arrayList5.size();
                int i7 = 0;
                while (i7 < size5) {
                    Object obj5 = arrayList5.get(i7);
                    i7++;
                    ((y8b) obj5).i((i - ci7Var2.r(getMessageObject().C2, lg2Var)) - this.x0, getWidth(), (i2 - ci7Var2.r(getMessageObject().C2, lg2Var)) - this.x0);
                }
            }
        }
    }

    public final void v1(Canvas canvas, p6a p6aVar, float f, float f2) {
        if (p6aVar == null) {
            Paint paint = l8c.e2;
            canvas.drawArc(this.i4, -90.0f, f2 * 360.0f, false, paint);
            return;
        }
        Path path = this.fa;
        if (path == null) {
            path = new Path();
            this.fa = path;
        }
        Path path2 = path;
        sf2 sf2Var = this.X0;
        p6aVar.h(sf2Var.O0, sf2Var.P0, sf2Var.Q0, f, f2, path2);
        canvas.drawPath(this.fa, l8c.e2);
    }

    public final boolean v2() {
        ArrayList arrayList;
        di7 di7Var = this.s3;
        if (di7Var != null && (arrayList = di7Var.f) != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!((ci7) obj).y.isEmpty()) {
                    return true;
                }
            }
        }
        if (getMessageObject() != null && getMessageObject().C2 != null) {
            ArrayList arrayList2 = getMessageObject().C2;
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                if (!((ci7) obj2).y.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void v3() {
        if (this.u3 != null) {
            this.u3 = null;
        }
        ArrayList arrayList = this.D4;
        if (arrayList.isEmpty()) {
            return;
        }
        this.C4.addAll(arrayList);
        arrayList.clear();
    }

    public void v4() {
        int compactAvatarColumnDp;
        fi7 fi7Var = this.W5;
        if (fi7Var == null) {
            return;
        }
        float f = this.ke + this.le;
        if (!fi7Var.a4() || this.W5.E2) {
            f += this.u1;
        }
        if (B2()) {
            f += getCompactSideMenuShift();
        } else if (this.f7 && !this.W5.a4() && this.O != null) {
            if (n3()) {
                compactAvatarColumnDp = 48;
            } else {
                compactAvatarColumnDp = getCompactAvatarColumnDp();
            }
            f += cn.M(71 - compactAvatarColumnDp) * this.h7;
        }
        setTranslationX(f);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        l4a l4aVar;
        ly8 ly8Var;
        xx8 xx8Var;
        yf2 yf2Var;
        yf2 yf2Var2;
        yf2 yf2Var3;
        if (!super.verifyDrawable(drawable)) {
            Drawable[] drawableArr = this.M2;
            if (drawable != drawableArr[0] && drawable != this.E3 && drawable != drawableArr[1]) {
                hg2 hg2Var = this.b1;
                if (hg2Var != null) {
                    l4aVar = hg2Var.x;
                } else {
                    l4aVar = null;
                }
                if (drawable == l4aVar || drawable == this.b3 || drawable == this.jb || ((drawable != null && (((yf2Var = this.Oc) != null && drawable == yf2Var.r) || (((yf2Var2 = this.Pc) != null && drawable == yf2Var2.r) || ((yf2Var3 = this.yd) != null && drawable == yf2Var3.r)))) || ((this.R != null && (drawable instanceof jp)) || (drawable instanceof do6)))) {
                    return true;
                }
                kg2 kg2Var = this.A2;
                if (kg2Var == null || (xx8Var = kg2Var.l) == null || (drawable != xx8Var && drawable != xx8Var.a)) {
                    ArrayList arrayList = this.W4;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        cg2 cg2Var = (cg2) obj;
                        if (cg2Var.w != drawable && ((ly8Var = cg2Var.x) == null || (drawable != ly8Var && drawable != ly8Var.a && drawable != ly8Var.b))) {
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            invalidate();
            y2();
        }
    }

    public final int w0(int i, fi7 fi7Var) {
        TLRPC.Document I0;
        TLRPC.WebPage webPage;
        boolean z;
        int i2;
        lf2 lf2Var;
        lf2 lf2Var2;
        int i3 = i;
        TLRPC.MessageMedia messageMedia = fi7Var.a1;
        TLRPC.PhotoSize photoSize = null;
        if (messageMedia != null) {
            I0 = messageMedia.document;
            this.Q1 = I0;
        } else if (fi7Var.D == 0) {
            TLRPC.MessageMedia r1 = fi7.r1(fi7Var.k);
            if (r1 == null) {
                webPage = null;
            } else {
                webPage = r1.webpage;
            }
            if (webPage == null) {
                I0 = null;
            } else {
                I0 = webPage.document;
            }
            this.Q1 = I0;
        } else {
            I0 = fi7Var.I0();
            this.Q1 = I0;
        }
        int i4 = 0;
        if (I0 != null) {
            double d = 0.0d;
            if (fi7.c5(I0)) {
                H1();
                this.P1 = (byte) 3;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.Q1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = this.Q1.attributes.get(i5);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute.duration;
                        break;
                    }
                    i5++;
                }
                Typeface typeface = cn.a;
                l8c.H2.measureText("00:00");
                this.d7 = i3 - cn.M(18.0f);
                k3(fi7Var);
                int M = cn.M(174.0f) + this.V9;
                if (!this.U1) {
                    this.j7 = Math.min(i3, M + ((int) Math.ceil(l8c.H2.measureText(cn.h0((int) d, true, false)))));
                }
                this.K4.m = fi7Var;
                return 0;
            } else if (fi7.W4(this.Q1)) {
                this.P1 = (byte) 4;
                if (!fi7Var.A5()) {
                    n4();
                    String j0 = cn.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(l8c.w2.measureText(j0));
                    this.k3 = new StaticLayout(j0, l8c.w2, this.l3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    return 0;
                }
            } else if (fi7.V3(this.Q1)) {
                H1();
                this.P1 = (byte) 5;
                int M2 = i3 - cn.M(92.0f);
                if (M2 < 0) {
                    M2 = cn.M(100.0f);
                }
                int i6 = M2;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                CharSequence ellipsize = TextUtils.ellipsize(fi7Var.C1(true).replace('\n', ' '), l8c.I2, i6 - cn.M(12.0f), truncateAt);
                lf2 lf2Var3 = this.Q4;
                TextPaint textPaint = l8c.I2;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                lf2Var3.d = new StaticLayout(ellipsize, textPaint, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.d.getLineCount() > 0) {
                    this.Q4.e = -((int) Math.ceil(lf2Var2.d.getLineLeft(0)));
                    int lineWidth = (int) this.Q4.d.getLineWidth(0);
                    if (cn.M(104.0f) + lineWidth > this.j7) {
                        this.j7 = cn.M(104.0f) + lineWidth;
                    }
                }
                this.Q4.f = new StaticLayout(TextUtils.ellipsize(fi7Var.A1(true).replace('\n', ' '), l8c.J2, i6, truncateAt), l8c.J2, i6, alignment, 1.0f, 0.0f, false);
                if (this.Q4.f.getLineCount() > 0) {
                    this.Q4.g = -((int) Math.ceil(lf2Var.f.getLineLeft(0)));
                    int lineWidth2 = (int) this.Q4.f.getLineWidth(0);
                    if (cn.M(104.0f) + lineWidth2 > this.j7) {
                        this.j7 = cn.M(104.0f) + lineWidth2;
                    }
                }
                while (true) {
                    if (i4 >= this.Q1.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute2 = this.Q1.attributes.get(i4);
                    if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                        d = documentAttribute2.duration;
                        break;
                    }
                    i4++;
                }
                int i7 = (int) d;
                int ceil = (int) Math.ceil(l8c.H2.measureText(cn.l0(i7, i7)));
                this.d7 = this.j7 - cn.M(28.0f);
                return ceil;
            } else if (fi7.E3(this.Q1, fi7Var.J2())) {
                this.P1 = (byte) 2;
                if (!fi7Var.A5()) {
                    String M0 = xo6.M0(2131753924, "AttachGif");
                    this.I3 = (int) Math.ceil(l8c.w2.measureText(M0));
                    TextPaint textPaint2 = l8c.w2;
                    int i8 = this.I3;
                    Layout.Alignment alignment2 = Layout.Alignment.ALIGN_NORMAL;
                    this.D3 = new StaticLayout(M0, textPaint2, i8, alignment2, 1.0f, 0.0f, false);
                    String j02 = cn.j0(this.Q1.size, false, false);
                    this.l3 = (int) Math.ceil(l8c.w2.measureText(j02));
                    this.k3 = new StaticLayout(j02, l8c.w2, this.l3, alignment2, 1.0f, 0.0f, false);
                }
            } else {
                String str = this.Q1.mime_type;
                if ((str != null && (str.toLowerCase().startsWith("image/") || this.Q1.mime_type.toLowerCase().startsWith("video/mp4"))) || fi7.i3(this.Q1)) {
                    z = true;
                } else {
                    z = false;
                }
                this.R1 = z;
                if (!z) {
                    i3 += cn.M(30.0f);
                }
                int i9 = i3;
                this.P1 = (byte) 1;
                String D = ok4.D(this.Q1);
                if (D.length() == 0) {
                    D = xo6.M0(2131753928, "AttachDocument");
                }
                StaticLayout c = ekb.c(D, l8c.A2, i9, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.MIDDLE, i9, 2, false);
                this.k3 = c;
                this.m3 = Integer.MIN_VALUE;
                if (c != null && c.getLineCount() > 0) {
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.k3.getLineCount(); i11++) {
                        i10 = Math.max(i10, (int) Math.ceil(this.k3.getLineWidth(i11)));
                        this.m3 = Math.max(this.m3, (int) Math.ceil(-this.k3.getLineLeft(i11)));
                    }
                    i2 = Math.min(i9, i10);
                } else {
                    this.m3 = 0;
                    i2 = i9;
                }
                int min = Math.min(i9 - cn.M(30.0f), (int) Math.ceil(l8c.w2.measureText("000.0 mm / ".concat(cn.j0(this.Q1.size, false, false)))));
                this.I3 = min;
                CharSequence ellipsize2 = TextUtils.ellipsize(cn.j0(this.Q1.size, false, false) + " " + ok4.C(this.Q1), l8c.w2, min, TextUtils.TruncateAt.END);
                try {
                    if (this.I3 < 0) {
                        this.I3 = cn.M(10.0f);
                    }
                    this.D3 = new StaticLayout(ellipsize2, l8c.w2, this.I3 + cn.M(6.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                if (this.R1) {
                    this.k4 = ok4.y(fi7Var.p0, 320, false, null, false);
                    this.l4 = ok4.y(fi7Var.p0, 40, false, null, false);
                    if (this.W5.J3() || (ix3.q(this.g6).l() & 1) == 0) {
                        this.k4 = null;
                    }
                    TLRPC.PhotoSize photoSize2 = this.k4;
                    if (photoSize2 != null && photoSize2 != this.l4) {
                        BitmapDrawable bitmapDrawable = this.W5.I1;
                        if (bitmapDrawable != null) {
                            this.l4 = null;
                            this.m4 = bitmapDrawable;
                        }
                        photoSize = photoSize2;
                    } else {
                        this.k4 = null;
                        sf2 sf2Var = this.X0;
                        sf2Var.J0 = true;
                        sf2Var.K0 = true;
                    }
                    this.n4 = "86_86_b";
                    this.X0.Y(xz5.f(photoSize, fi7Var.n0), "86_86", xz5.f(this.l4, fi7Var.n0), this.n4, this.m4, 0L, null, fi7Var, 1);
                }
                return i2;
            }
        }
        return 0;
    }

    public final void w1(Canvas canvas, Integer num, float f, boolean z) {
        xh7 xh7Var = this.O;
        if (xh7Var != null) {
            int i = xh7Var.l;
            if ((i & 8) == 0 || (i & 1) == 0) {
                return;
            }
        }
        qm9 qm9Var = this.R;
        qm9Var.getClass();
        qm9Var.A = f;
        qm9Var.B = z;
        qm9Var.d(canvas, this.Hb.N1, num);
    }

    public final void w2(int i, int i2, ArrayList arrayList) {
        if (arrayList == null) {
            return;
        }
        int i3 = i2 - i;
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                break;
            }
            ci7 ci7Var = (ci7) arrayList.get(i4);
            if (i >= ci7Var.n && i < ci7Var.r) {
                this.D0 = i4;
                v3();
                try {
                    lj6 p3 = p3();
                    p3.c = true;
                    p3.d(ci7Var.e, i, 0.0f);
                    ci7Var.e.getSelectionPath(i, i2, p3);
                    p3.a();
                    float f = ci7Var.w + ci7Var.h;
                    if (i2 >= ci7Var.n + i3) {
                        for (int i5 = i4 + 1; i5 < arrayList.size(); i5++) {
                            ci7 ci7Var2 = (ci7) arrayList.get(i5);
                            int i6 = ci7Var2.r - ci7Var2.n;
                            lj6 p32 = p3();
                            p32.c = true;
                            float f2 = f + ci7Var2.f;
                            p32.d(ci7Var2.e, 0, f2);
                            f = f2 + ci7Var2.w + ci7Var2.h;
                            ci7Var2.e.getSelectionPath(0, i2 - ci7Var2.n, p32);
                            p32.a();
                            if (i2 < (ci7Var.n + i6) - 1) {
                                break;
                            }
                        }
                    }
                    if (this.E0) {
                        this.E6 = true;
                        this.F6 = 2500;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                invalidate();
            } else {
                i4++;
            }
        }
        this.p3 = -1;
        this.q3 = -1;
    }

    public final void w3() {
        CharSequence charSequence;
        long j;
        long j2;
        long j3;
        long j4;
        mf2 mf2Var = this.wc;
        zp8 zp8Var = this.w;
        zp8Var.K(mf2Var);
        mf2 mf2Var2 = this.xc;
        zp8Var.K(mf2Var2);
        fi7 fi7Var = this.W5;
        if (fi7Var != null) {
            boolean isEmpty = TextUtils.isEmpty(fi7Var.z);
            fi7 fi7Var2 = this.W5;
            if (!isEmpty) {
                charSequence = fi7Var2.z;
            } else {
                charSequence = fi7Var2.v;
            }
            if (!TextUtils.isEmpty(charSequence)) {
                int i = lx4.e;
                int i2 = 0;
                ArrayList arrayList = null;
                if (charSequence instanceof Spanned) {
                    Spanned spanned = (Spanned) charSequence;
                    lx4[] lx4VarArr = (lx4[]) spanned.getSpans(0, spanned.length(), lx4.class);
                    for (lx4 lx4Var : lx4VarArr) {
                        if (lx4Var.b.relative) {
                            if (arrayList == null) {
                                arrayList = new ArrayList(lx4VarArr.length);
                            }
                            arrayList.add(Integer.valueOf(lx4Var.b.date));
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
                        zp8Var.K(mf2Var2);
                        bj8 bj8Var = new bj8(zp8Var, mf2Var2, (byte) 23);
                        ((HashMap) zp8Var.b).put(mf2Var2, bj8Var);
                        if (j8 > 0) {
                            cn.h3(bj8Var, j8);
                        } else {
                            cn.g3(bj8Var);
                        }
                    }
                }
            }
        }
    }

    public final void w4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.w4():void");
    }

    public final void x(int i, int i2, int i3) {
        int o1;
        boolean z;
        int i4;
        boolean z2;
        t2a t2aVar;
        boolean z3;
        if (this.W5.C4()) {
            this.j7 = cn.M(31.0f) + i3;
        } else if (y4()) {
            this.j7 = cn.M(31.0f) + i3;
        } else {
            qm9 qm9Var = this.R;
            if (!qm9Var.p) {
                o1 = qm9Var.r;
            } else {
                o1 = this.W5.o1();
            }
            boolean z4 = false;
            if (!qm9Var.p) {
                if (i - o1 >= i2 && !this.W5.x2) {
                    z = false;
                } else {
                    z = true;
                }
                if (this.X1) {
                    this.y0 = cn.M(14.0f) + this.y0;
                }
            } else if ((this.y1 || ((!this.U1 || this.W5.C4()) && !o2() && !this.V1 && !this.W1 && !this.X1)) && i - o1 >= i2 && !this.W5.x2) {
                z = false;
            } else {
                z = true;
            }
            if (this.W5.S4()) {
                z = true;
            }
            if (qm9Var.p && (t2aVar = this.W5.z2) != null) {
                ArrayList arrayList = t2aVar.h;
                ArrayList arrayList2 = t2aVar.g;
                if (!arrayList2.isEmpty() && !t2aVar.d && !t2aVar.H()) {
                    if (!arrayList.isEmpty()) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            if (((m1a) obj).b >= arrayList2.size() - 1) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    z3 = ((p1a) y50.g(1, arrayList2)).w();
                } else {
                    z3 = true;
                    break;
                }
                if (z3) {
                    z = true;
                }
            }
            fi7 fi7Var = this.W5;
            if ((fi7Var.G2 && qm9Var.p) || ((fi7Var.K2 && qm9Var.p) || fi7Var.H3())) {
                i4 = 18;
                z = true;
            } else {
                i4 = 14;
            }
            if (qm9Var.p && b3() && !TextUtils.isEmpty(this.W5.z) && !this.z1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!G2() && (!m2() || !this.H || D2())) {
                z4 = z;
            }
            if (z4) {
                if (!z2) {
                    this.y0 = cn.M(i4) + this.y0;
                    this.k7 = true;
                }
                int M = cn.M(31.0f) + Math.max(i3, o1);
                this.j7 = M;
                boolean a4 = this.W5.a4();
                int i6 = this.V9;
                if (a4) {
                    i6 += cn.M(17.0f);
                }
                this.j7 = yz6.c(31.0f, i6, M);
            } else {
                int extraTextX = (i3 - getExtraTextX()) - o1;
                if (extraTextX >= 0 && extraTextX <= i2) {
                    this.j7 = cn.M(31.0f) + ((i3 + i2) - extraTextX);
                } else {
                    this.j7 = cn.M(31.0f) + Math.max(i3, o1 + i2);
                }
            }
            if (B2()) {
                this.j7 = cn.M(31.0f) + i;
            }
        }
    }

    public final void x1(lw1 lw1Var, Canvas canvas, int i, Integer num, float f) {
        xh7 xh7Var = this.O;
        if (xh7Var != null) {
            int i2 = xh7Var.l;
            if ((i2 & 8) == 0 || (i2 & 1) == 0) {
                return;
            }
        }
        qm9 qm9Var = this.R;
        qm9Var.getClass();
        qm9Var.A = f;
        qm9Var.f(lw1Var, canvas, i, num);
    }

    public final void x3(int i, int i2, String str) {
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

    public final z3a x4() {
        if (this.W5 != null && b3()) {
            return (z3a) this.W5.z2.g.get(0);
        }
        return null;
    }

    public final void y() {
        StaticLayout staticLayout;
        if (this.W5.D == 20 && (staticLayout = this.wa) != null) {
            sf2 sf2Var = this.X0;
            this.ua = ds1.x(sf2Var.Q0, staticLayout.getWidth(), 2.0f, this.V6);
            this.va = ds1.x(sf2Var.R0, this.wa.getHeight(), 2.0f, this.X6 + sf2Var.P0);
        }
    }

    public final void y0() {
        float f;
        float f2;
        int i;
        int measureText;
        boolean z;
        if (this.x2) {
            B0(0);
        }
        if (this.x2 && this.u2 == null) {
            this.G2 = cn.M(33.0f);
            CharSequence charSequence = this.C2;
            if (charSequence == null) {
                byte b = this.B2;
                if (b == 12) {
                    charSequence = xo6.M0(2131747370, null);
                } else if (b == 1) {
                    charSequence = xo6.M0(2131747374, null);
                } else if (b == 29) {
                    charSequence = xo6.M0(2131747371, null);
                } else if (b == 13) {
                    charSequence = xo6.M0(2131745154, null).toUpperCase();
                } else if (b == 32) {
                    charSequence = xo6.M0(2131747348, null).toUpperCase();
                } else if (b == 85) {
                    charSequence = xo6.M0(2131747378, null);
                } else if (b == 10) {
                    charSequence = xo6.M0(2131747375, null);
                } else if (b == 2) {
                    charSequence = xo6.M0(2131747362, null);
                } else if (b == 3) {
                    charSequence = xo6.M0(2131747349, null);
                } else if (b == 5) {
                    charSequence = xo6.M0(2131742999, null);
                } else if (b == 6) {
                    charSequence = xo6.M0(2131747376, null);
                } else if (b == 7) {
                    charSequence = xo6.M0(2131747346, null);
                } else if (b != 9 && b != 11) {
                    if (b == 25) {
                        charSequence = xo6.M0(2131742809, null);
                    } else if (b == 14) {
                        charSequence = xo6.M0(2131743001, null).toUpperCase();
                    } else if (b == 15) {
                        charSequence = xo6.M0(2131752861, null).toUpperCase();
                    } else if (b == 16) {
                        charSequence = xo6.M0(2131747351, null).toUpperCase();
                    } else if (b == 17) {
                        charSequence = xo6.M0(2131742984, null).toUpperCase();
                    } else if (b != 18 && b != 22) {
                        if (b == 19) {
                            charSequence = xo6.M0(2131753301, null);
                        } else if (b == 20) {
                            charSequence = xo6.M0(2131747366, null);
                        } else if (b == 21) {
                            charSequence = xo6.M0(2131754183, null);
                        } else if (b == 23) {
                            charSequence = xo6.M0(2131747347, null);
                        } else if (b == 24) {
                            charSequence = xo6.M0(2131747369, null);
                        } else if (b == 26) {
                            TL_stars.StarGift starGift = this.De;
                            if (starGift != null) {
                                if (starGift.auction_start_date > ConnectionsManager.getInstance(this.g6).getCurrentTime()) {
                                    charSequence = xo6.M0(2131747363, null);
                                    z = false;
                                } else {
                                    if (this.De.sold_out) {
                                        charSequence = xo6.M0(2131747364, null);
                                    } else {
                                        charSequence = xo6.M0(2131747365, null);
                                    }
                                    z = true;
                                }
                                if (z) {
                                    SpannableString spannableString = new SpannableString("*");
                                    spannableString.setSpan(new pr2(2131231123, 0), 0, spannableString.length(), 33);
                                    charSequence = TextUtils.concat(spannableString, " ", charSequence);
                                }
                            } else {
                                charSequence = xo6.M0(2131747345, null);
                            }
                        } else if (b == 27) {
                            charSequence = xo6.M0(2131748719, null).toUpperCase();
                        } else if (b == 28) {
                            charSequence = xo6.M0(2131743000, null);
                        } else {
                            charSequence = xo6.M0(2131748832, null);
                        }
                    } else {
                        charSequence = xo6.M0(2131753571, null);
                    }
                } else {
                    TLRPC.TL_webPage tL_webPage = (TLRPC.TL_webPage) fi7.r1(this.W5.k).webpage;
                    if (tL_webPage != null && tL_webPage.url.contains("voicechat=")) {
                        charSequence = xo6.M0(2131742808, null);
                    } else {
                        charSequence = xo6.M0(2131742809, null);
                    }
                }
            }
            if (this.W5.C4() && this.j7 < (measureText = (int) (l8c.G2.measureText(charSequence, 0, charSequence.length()) + cn.M(75.0f)))) {
                this.j7 = measureText;
            }
            int M = this.j7 - cn.M(75.0f);
            StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, l8c.G2, M, TextUtils.TruncateAt.END), l8c.G2, cn.M(2.0f) + M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.u2 = staticLayout;
            int lineCount = staticLayout.getLineCount();
            float f3 = 0.0f;
            if (lineCount > 0) {
                f = this.u2.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.v2 = f;
            if (this.u2.getLineCount() > 0) {
                f3 = this.u2.getLineLeft(0);
            }
            this.w2 = f3;
            int i2 = this.j7;
            byte b2 = this.B2;
            if (b2 != 82 && b2 != 81 && b2 != 80 && b2 != 84 && b2 != 83) {
                f2 = 34.0f;
            } else {
                f2 = 13.0f;
            }
            this.G2 = i2 - cn.M(f2);
            int M2 = cn.M(46.0f) + this.y0;
            this.y0 = M2;
            if (this.W5.D == 12) {
                this.y0 = cn.M(14.0f) + M2;
            }
            if (this.W5.C4()) {
                this.y0 = cn.M(2.0f) + this.y0;
            }
            StaticLayout staticLayout2 = this.u2;
            if (staticLayout2 != null && staticLayout2.getLineCount() > 0) {
                int ceil = ((int) (this.G2 - Math.ceil(this.u2.getLineWidth(0)))) / 2;
                if (this.B2 == 0) {
                    i = cn.M(8.0f);
                } else {
                    i = 0;
                }
                this.E2 = ceil + i;
                int lineLeft = (int) this.u2.getLineLeft(0);
                this.F2 = lineLeft;
                this.E2 += -lineLeft;
            }
        }
    }

    public final void y1(Canvas canvas, boolean z) {
        float f;
        char c;
        float f2;
        int i;
        int i2;
        float f3;
        float f4;
        float M;
        float f5;
        float f6;
        ai7 ai7Var;
        if ((!this.Y8 || z) && this.Z8 != 0) {
            xh7 xh7Var = this.O;
            if (xh7Var == null || (ai7Var = this.N) == null || !ai7Var.i || xh7Var.h) {
                boolean a4 = this.W5.a4();
                lg2 lg2Var = this.Hb;
                if (a4) {
                    float M2 = lg2Var.l1 - cn.M(40.0f);
                    this.l9 = M2;
                    ai7 ai7Var2 = this.N;
                    if (ai7Var2 != null) {
                        this.l9 = (ai7Var2.m.e - this.le) + M2;
                    }
                } else {
                    float M3 = cn.M(8.0f) + lg2Var.m1;
                    this.l9 = M3;
                    ai7 ai7Var3 = this.N;
                    if (ai7Var3 != null) {
                        this.l9 = (ai7Var3.m.g - this.le) + M3;
                    }
                    if (B2()) {
                        this.l9 = Math.min(this.l9, getCompactRight() - cn.M(32.0f));
                    }
                }
                float f7 = 0.0f;
                if (this.Z8 == 4) {
                    this.m9 = cn.M(6.0f);
                } else {
                    float M4 = (this.m7 + lg2Var.j0) - cn.M(41.0f);
                    this.m9 = M4;
                    fi7 fi7Var = this.W5;
                    if (fi7Var.D == 19 && fi7Var.w2 < this.W9) {
                        M4 -= cn.M(22.0f);
                        this.m9 = M4;
                    }
                    ai7 ai7Var4 = this.N;
                    if (ai7Var4 != null) {
                        zh7 zh7Var = ai7Var4.m;
                        float f8 = M4 + zh7Var.h;
                        this.m9 = f8;
                        if (zh7Var.j) {
                            this.m9 = f8 - getTranslationY();
                        }
                    }
                    if (this.W5.c6()) {
                        qm9 qm9Var = this.R;
                        qm9Var.getClass();
                        if (this.Xb) {
                            this.m9 -= (1.0f - getVideoTranscriptionProgress()) * qm9Var.i(lg2Var.N1);
                        } else if (qm9Var.a > 0.0f) {
                            this.m9 -= qm9Var.i(lg2Var.N1);
                        }
                    }
                }
                if (this.Z8 != 4) {
                    float M5 = ((this.m7 + lg2Var.j0) - cn.M(32.0f)) / 2.0f;
                    if (this.m9 < M5) {
                        this.m9 = M5;
                    }
                }
                if (this.W5.D == 19) {
                    if (this.Z8 == 3 && this.v7 != null) {
                        f6 = cn.M(18.0f);
                        this.m9 = f6;
                    } else {
                        this.m9 = 0.0f;
                        f6 = 0.0f;
                    }
                    this.m9 = f6 + this.tb;
                }
                if (!this.W5.a4() && this.Xb && !this.U1) {
                    if (this.M6) {
                        M = (cn.f3(this.f7, C2()) - cn.u) * 0.7f;
                    } else {
                        M = cn.M(50.0f);
                    }
                    if (this.Yb) {
                        f5 = (1.0f - getVideoTranscriptionProgress()) * M;
                    } else {
                        f5 = 0.0f;
                    }
                    if (this.Yb) {
                        f7 = cn.M(28.0f) * (1.0f - getVideoTranscriptionProgress());
                    }
                    if (lg2Var.n2) {
                        boolean z2 = this.Yb;
                        float f9 = lg2Var.N1;
                        if (!z2) {
                            f9 = 1.0f - f9;
                        }
                        f5 = (1.0f - getVideoTranscriptionProgress()) * f9 * M;
                        boolean z3 = this.Yb;
                        float f10 = lg2Var.N1;
                        if (!z3) {
                            f10 = 1.0f - f10;
                        }
                        f7 = (1.0f - getVideoTranscriptionProgress()) * f10 * cn.M(28.0f);
                    }
                    this.l9 -= f5;
                    this.m9 -= f7;
                    if (B2()) {
                        float compactRight = getCompactRight() - cn.M(32.0f);
                        this.l9 = cn.V1(Math.min(this.X0.v() + cn.M(8.0f), compactRight), Math.min(this.l9 + f5, compactRight), getVideoTranscriptionProgress());
                    }
                }
                int i3 = 1;
                this.a9 = true;
                if (this.Z8 == 3) {
                    if (!this.x || fi7.d5(this.W5.k)) {
                        V0(canvas, 1.0f);
                        return;
                    }
                    return;
                }
                float f11 = this.l9;
                float f12 = this.m9;
                float M6 = cn.M(32.0f) + f11;
                float f13 = this.m9;
                if (this.b9 == 5) {
                    f = 64.0f;
                } else {
                    f = 32.0f;
                }
                RectF rectF = this.i4;
                rectF.set(f11, f12, M6, f13 + cn.M(f));
                if (rectF.right >= getMeasuredWidth()) {
                    this.a9 = false;
                    return;
                }
                int i4 = (int) ((1.0f - this.y.e) * 255.0f);
                if (i4 != 255) {
                    float f14 = this.l9;
                    f2 = 32.0f;
                    i = -1;
                    c = 0;
                    i2 = canvas.saveLayerAlpha(f14, this.m9, cn.M(32.0f) + f14, this.m9 + cn.M(64.0f), i4);
                } else {
                    c = 0;
                    f2 = 32.0f;
                    i = -1;
                    i2 = -1;
                }
                P3();
                if (this.Z8 == 4 && this.b9 == 5 && this.c9) {
                    Path path = this.h9;
                    if (path == null) {
                        this.h9 = new Path();
                    } else {
                        path.rewind();
                    }
                    Path path2 = this.i9;
                    if (path2 == null) {
                        this.i9 = new Path();
                    } else {
                        path2.rewind();
                    }
                    if (this.j9 == null) {
                        float[] fArr = new float[8];
                        this.j9 = fArr;
                        float M7 = cn.M(16.0f);
                        fArr[3] = M7;
                        fArr[2] = M7;
                        fArr[1] = M7;
                        fArr[c] = M7;
                    }
                    if (this.k9 == null) {
                        this.k9 = r2;
                        float M8 = cn.M(16.0f);
                        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f, M8, M8, M8, M8};
                    }
                    RectF rectF2 = cn.P;
                    float f15 = this.l9;
                    f3 = 16.0f;
                    f4 = 2.0f;
                    rectF2.set(f15, this.m9, cn.M(f2) + f15, this.m9 + cn.M(f2));
                    Path path3 = this.h9;
                    float[] fArr3 = this.j9;
                    Path.Direction direction = Path.Direction.CW;
                    path3.addRoundRect(rectF2, fArr3, direction);
                    rectF2.set(this.l9, this.m9 + cn.M(f2), this.l9 + cn.M(f2), this.m9 + cn.M(64.0f));
                    this.i9.addRoundRect(rectF2, this.k9, direction);
                    byte b = this.f9;
                    Path path4 = this.h9;
                    if (b == 4) {
                        canvas.drawPath(path4, d2(1.0f, 2));
                        canvas.drawPath(this.i9, d2(1.0f, 1));
                    } else {
                        canvas.drawPath(path4, d2(1.0f, 1));
                        canvas.drawPath(this.i9, d2(1.0f, 2));
                    }
                } else {
                    f3 = 16.0f;
                    f4 = 2.0f;
                    float M9 = cn.M(16.0f);
                    float M10 = cn.M(16.0f);
                    if (this.c9) {
                        i3 = 2;
                    }
                    canvas.drawRoundRect(rectF, M9, M10, d2(1.0f, i3));
                }
                byte b2 = this.Z8;
                if (b2 == 2) {
                    Drawable f22 = f2("drawableGoIcon");
                    di0.p(f22, (this.l9 + cn.M(f3)) - (f22.getIntrinsicWidth() / f4), (this.m9 + cn.M(f3)) - (f22.getIntrinsicHeight() / f4));
                    f22.draw(canvas);
                } else {
                    float f16 = this.l9;
                    if (b2 == 4) {
                        int M11 = (int) (f16 + cn.M(f3));
                        int M12 = (int) (this.m9 + cn.M(f3));
                        Drawable f23 = f2("drawableCloseIcon");
                        int intrinsicWidth = f23.getIntrinsicWidth() / 2;
                        int intrinsicHeight = f23.getIntrinsicHeight() / 2;
                        f23.setBounds(M11 - intrinsicWidth, M12 - intrinsicHeight, intrinsicWidth + M11, intrinsicHeight + M12);
                        di0.p(f23, this.l9 + cn.M(4.0f), this.m9 + cn.M(4.0f));
                        canvas.save();
                        canvas.scale(0.65f, 0.65f, f23.getBounds().centerX(), f23.getBounds().centerY());
                        f23.draw(canvas);
                        canvas.restore();
                        if (this.b9 == 5) {
                            Drawable f24 = f2("drawableMoreIcon");
                            int intrinsicWidth2 = f24.getIntrinsicWidth() / 2;
                            int intrinsicHeight2 = f24.getIntrinsicHeight() / 2;
                            f24.setBounds(M11 - intrinsicWidth2, M12 - intrinsicHeight2, M11 + intrinsicWidth2, M12 + intrinsicHeight2);
                            di0.p(f24, this.l9 + cn.M(4.0f), this.m9 + cn.M(34.0f));
                            f24.draw(canvas);
                        }
                    } else {
                        int M13 = (int) (f16 + cn.M(f3));
                        int M14 = (int) (this.m9 + cn.M(f3));
                        Drawable f25 = f2("drawableShareIcon");
                        int intrinsicWidth3 = f25.getIntrinsicWidth() / 2;
                        int intrinsicHeight3 = f25.getIntrinsicHeight() / 2;
                        f25.setBounds(M13 - intrinsicWidth3, M14 - intrinsicHeight3, M13 + intrinsicWidth3, M14 + intrinsicHeight3);
                        di0.p(f25, this.l9 + cn.M(4.0f), this.m9 + cn.M(4.0f));
                        f25.draw(canvas);
                    }
                }
                if (i2 != i) {
                    canvas.restoreToCount(i2);
                }
            }
        }
    }

    public final void y2() {
        xf2 xf2Var = this.rb;
        if (xf2Var != null && xf2Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public final void y3(boolean z, boolean z2) {
        ai7 ai7Var;
        ai7 ai7Var2;
        int i;
        fi7 fi7Var;
        if (!z2 || (fi7Var = this.W5) == null || !fi7Var.a0) {
            if (z) {
                this.u3 = null;
                CheckBoxBase checkBoxBase = this.p1;
                h8c h8cVar = this.pc;
                if (checkBoxBase == null) {
                    CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, h8cVar, this);
                    this.p1 = checkBoxBase2;
                    if (this.R0) {
                        checkBoxBase2.l = true;
                    }
                } else if (checkBoxBase.H != h8cVar) {
                    checkBoxBase.H = h8cVar;
                    checkBoxBase.b();
                }
                CheckBoxBase checkBoxBase3 = this.p1;
                if (C2()) {
                    i = l8c.a7;
                } else {
                    i = -1;
                }
                checkBoxBase3.A = i;
            }
            if (z && (((ai7Var = this.N) != null && ai7Var.d.size() > 1) || ((ai7Var2 = this.Y5) != null && ai7Var2.d.size() > 1))) {
                CheckBoxBase checkBoxBase4 = this.o1;
                h8c h8cVar2 = this.pc;
                if (checkBoxBase4 == null) {
                    CheckBoxBase checkBoxBase5 = new CheckBoxBase(21, h8cVar2, this);
                    this.o1 = checkBoxBase5;
                    if (!checkBoxBase5.y) {
                        checkBoxBase5.y = true;
                        checkBoxBase5.b();
                    }
                    if (this.R0) {
                        this.o1.l = true;
                    }
                } else if (checkBoxBase4.H != h8cVar2) {
                    checkBoxBase4.H = h8cVar2;
                    checkBoxBase4.b();
                }
            }
            float f = 0.0f;
            if (this.q1 == z) {
                if (z2 != this.r1 && !z2) {
                    if (z) {
                        f = 1.0f;
                    }
                    this.s1 = f;
                    invalidate();
                    return;
                }
                return;
            }
            this.r1 = z2;
            this.q1 = z;
            if (z2) {
                this.t1 = SystemClock.elapsedRealtime();
            } else {
                if (z) {
                    f = 1.0f;
                }
                this.s1 = f;
            }
            invalidate();
        }
    }

    public final boolean y4() {
        if (this.W5 != null && b3() && !B2()) {
            if ((TextUtils.isEmpty(this.W5.z) || this.z1) && this.R.p) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int z() {
        if (this.z1) {
            return 4;
        }
        return 8;
    }

    public final void z0(long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg2.z0(long, long):void");
    }

    public final void z1(Canvas canvas, di7 di7Var, Path path, boolean z, float f, float f2, float f3) {
        CornerPathEffect cornerPathEffect;
        float f4;
        int i;
        if (!path.isEmpty() && f2 > 0.0f) {
            RectF rectF = this.Dd;
            path.computeBounds(rectF, false);
            canvas.save();
            canvas.scale(f, f, rectF.centerX(), rectF.centerY());
            this.Ed.setColor(l8c.q1(f2 * f3, this.Kd));
            Paint paint = this.Ed;
            if (z) {
                cornerPathEffect = lj6.c();
            } else {
                cornerPathEffect = null;
            }
            paint.setPathEffect(cornerPathEffect);
            canvas.drawPath(path, this.Ed);
            canvas.clipRect(rectF);
            canvas.clipPath(path);
            float f5 = 1.0f / f;
            canvas.scale(f5, f5, rectF.centerX(), rectF.centerY());
            ArrayList arrayList = di7Var.f;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ci7 ci7Var = (ci7) obj;
                StaticLayout staticLayout = ci7Var.e;
                if (staticLayout != null) {
                    TextPaint paint2 = staticLayout.getPaint();
                    int color = paint2.getColor();
                    paint2.setColor(l8c.q1(f3, or2.f(f2, or2.p(color, 255), this.Ld)));
                    canvas.save();
                    if (ci7Var.n()) {
                        float f6 = di7Var.e;
                        if (ci7Var.M) {
                            i = cn.M(10.0f);
                        } else {
                            i = 0;
                        }
                        f4 = f6 - i;
                    } else {
                        f4 = 0.0f;
                    }
                    canvas.translate(-f4, ci7Var.r(di7Var.f, this.Hb) + this.sd + ci7Var.f);
                    ci7Var.e.draw(canvas);
                    canvas.restore();
                    paint2.setColor(color);
                }
            }
            canvas.restore();
        }
    }

    public final void z2() {
        if (this.N != null && getParent() != null) {
            ((ViewGroup) getParent()).invalidate();
        }
        invalidate();
    }

    public final void z3(boolean z, boolean z2) {
        this.J6 = z;
        this.C6 = z2;
        o4();
        if (this.I4) {
            this.K4.o = J2();
        } else {
            this.J4.p = J2();
        }
        invalidate();
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public void invalidate(int i, int i2, int i3, int i4) {
        if (this.W5 != null) {
            Runnable runnable = this.nd;
            if (runnable != null) {
                runnable.run();
                return;
            }
            Runnable runnable2 = this.od;
            if (runnable2 != null) {
                runnable2.run();
            }
            super.invalidate(i, i2, i3, i4);
            if (!this.h6 || getParent() == null) {
                return;
            }
            ((View) getParent()).invalidate(((int) getX()) + i, ((int) getY()) + i2, ((int) getX()) + i3, ((int) getY()) + i4);
        }
    }

    public void setBackgroundTopY(int i) {
        int i2;
        int i3;
        fh7 fh7Var = this.T6;
        int i4 = this.O0;
        int i5 = this.P0;
        if (i5 == 0) {
            i4 = getParentWidth();
            i5 = cn.q.y;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                i3 = view.getMeasuredWidth();
                i2 = view.getMeasuredHeight();
                float f = this.Q0;
                fh7Var.p((int) (i + f), i3, i2, (int) f, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
                fh7Var.u = q2();
            }
        }
        i2 = i5;
        i3 = i4;
        float f2 = this.Q0;
        fh7Var.p((int) (i + f2), i3, i2, (int) f2, this.Cb, this.Db, this.H, (this.I && this.Hb.A0 == 1.0f) ? false : true);
        fh7Var.u = q2();
    }

    public eg2(Context context, int i) {
        this(context, i, false, null, null);
    }
}
